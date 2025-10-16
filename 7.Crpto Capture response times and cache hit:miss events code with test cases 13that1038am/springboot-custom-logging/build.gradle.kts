plugins {
    java
    id("org.springframework.boot") version "3.5.6"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "com.adcb.custom-logging"
version = "0.0.1-SNAPSHOT"
description = "Demo project forspringboot-custom-logging"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
}
dependencies {
    // --- Core Spring Boot ---
    implementation("org.springframework.boot:spring-boot-starter-web")
    //implementation("org.springframework.boot:spring-boot-starter-aop")

    // --- Redisson (Exclude old logback) ---
    implementation("org.redisson:redisson-spring-boot-starter:3.27.2")/* {
        exclude(group = "org.springframework.boot", module = "spring-boot-starter-logging")
        exclude(group = "ch.qos.logback")
        exclude(group = "org.slf4j", module = "slf4j-log4j12")
    }*/

    // ✅ Correct Logback (includes StatusPrinter2)
    //implementation("ch.qos.logback:logback-core:1.4.14")
    //implementation("ch.qos.logback:logback-classic:1.4.14")

    // --- Test ---
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

}

tasks.withType<Test> {
    useJUnitPlatform()
    jvmArgs(
        "--add-opens=java.base/java.lang=ALL-UNNAMED",
        "--add-opens=java.base/sun.nio.ch=ALL-UNNAMED",
        "-XX:+EnableDynamicAgentLoading"
    )
}

tasks.withType<Test> {
    useJUnitPlatform()
    jvmArgs(
        "-XX:+EnableDynamicAgentLoading",
        "-XX:+IgnoreUnrecognizedVMOptions"
    )
    // optionally suppress CDS warnings:
    systemProperty("jdk.disableClassSharingWarnings", "true")
}
tasks.withType<Test> {
    useJUnitPlatform()
}

tasks.withType<Test> {
    useJUnitPlatform()
    jvmArgs("-Xshare:off")
}


configurations.all {
    resolutionStrategy {
        force("ch.qos.logback:logback-core:1.4.14")
        force("ch.qos.logback:logback-classic:1.4.14")
    }
}