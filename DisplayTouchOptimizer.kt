package com.nexora.optimizer.optimizer

import com.nexora.optimizer.shizuku.ShizukuRunner

object DisplayTouchOptimizer {

    fun setMaxPointerSpeed(speed: Int = 7): Result<String> {
        val clamped = speed.coerceIn(-7, 7)
        return ShizukuRunner.execShell("settings put system pointer_speed $clamped")
    }

    fun applyTouchOptimization(): Result<String> {
        val cmd = """
            settings put secure long_press_timeout 250 &&
            settings put secure multi_press_timeout 250
        """.trimIndent()
        return ShizukuRunner.execShell(cmd)
    }

    fun lockFps60(): Result<String> {
        val cmd = """
            settings put system min_refresh_rate 60 &&
            settings put system peak_refresh_rate 60 &&
            settings put global refresh_rate_mode 0
        """.trimIndent()
        return ShizukuRunner.execShell(cmd)
    }

    fun setCustomDpi(dpi: Int): Result<String> {
        val safeDpi = dpi.coerceIn(240, 720)
        return ShizukuRunner.execShell("wm density $safeDpi")
    }

    fun resetDpi(): Result<String> = ShizukuRunner.execShell("wm density reset")
}
