package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val ShadowDarkColorScheme =
  darkColorScheme(
    primary = ShadowCyan,
    onPrimary = ShadowBg,
    secondary = ShadowViolet,
    onSecondary = ShadowTextPrimary,
    background = ShadowBg,
    onBackground = ShadowTextPrimary,
    surface = ShadowSurface,
    onSurface = ShadowTextPrimary,
    surfaceContainer = ShadowSurface,
    surfaceContainerHigh = ShadowSurfaceHigh,
    onSurfaceVariant = ShadowTextSecondary,
    error = ShadowError,
    onError = ShadowBg,
  )

@Composable
fun MyApplicationTheme(
  content: @Composable () -> Unit,
) {
  MaterialTheme(colorScheme = ShadowDarkColorScheme, typography = Typography, content = content)
}
