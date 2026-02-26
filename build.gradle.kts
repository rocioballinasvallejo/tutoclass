plugins {
    id("com.android.application") version "8.2.2" apply false
    id("org.jetbrains.kotlin.android") version "1.9.0" apply false
    // Esta línea es la que falta para que encuentre el plugin de Hilt
    id("com.google.dagger.hilt.android") version "2.48" apply false
}