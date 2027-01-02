package org.webrtc;

import org.jni_zero.GEN_JNI;
import org.jni_zero.JniTestInstanceHolder;
import org.webrtc.Environment;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
class EnvironmentJni implements Environment.Natives {
    private static JniTestInstanceHolder sOverride;

    public static Environment.Natives get() {
        Object obj;
        JniTestInstanceHolder jniTestInstanceHolder = sOverride;
        return (jniTestInstanceHolder == null || (obj = jniTestInstanceHolder.value) == null) ? new EnvironmentJni() : (Environment.Natives) obj;
    }

    public static void setInstanceForTesting(Environment.Natives natives) {
        JniTestInstanceHolder jniTestInstanceHolder = sOverride;
        if (jniTestInstanceHolder == null) {
            jniTestInstanceHolder = JniTestInstanceHolder.create();
            sOverride = jniTestInstanceHolder;
        }
        jniTestInstanceHolder.value = natives;
    }

    @Override // org.webrtc.Environment.Natives
    public long create(String str) {
        return GEN_JNI.org_webrtc_Environment_create(str);
    }

    @Override // org.webrtc.Environment.Natives
    public long currentTimeNanos(long j) {
        return GEN_JNI.org_webrtc_Environment_currentTimeNanos(j);
    }

    @Override // org.webrtc.Environment.Natives
    public void free(long j) {
        GEN_JNI.org_webrtc_Environment_free(j);
    }
}
