package org.webrtc;

import org.jni_zero.GEN_JNI;
import org.jni_zero.JniTestInstanceHolder;
import org.webrtc.EglBase10Impl;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
class EglBase10ImplJni implements EglBase10Impl.Natives {
    private static JniTestInstanceHolder sOverride;

    public static EglBase10Impl.Natives get() {
        Object obj;
        JniTestInstanceHolder jniTestInstanceHolder = sOverride;
        return (jniTestInstanceHolder == null || (obj = jniTestInstanceHolder.value) == null) ? new EglBase10ImplJni() : (EglBase10Impl.Natives) obj;
    }

    public static void setInstanceForTesting(EglBase10Impl.Natives natives) {
        JniTestInstanceHolder jniTestInstanceHolder = sOverride;
        if (jniTestInstanceHolder == null) {
            jniTestInstanceHolder = JniTestInstanceHolder.create();
            sOverride = jniTestInstanceHolder;
        }
        jniTestInstanceHolder.value = natives;
    }

    @Override // org.webrtc.EglBase10Impl.Natives
    public long getCurrentNativeEGLContext() {
        return GEN_JNI.org_webrtc_EglBase10Impl_getCurrentNativeEGLContext();
    }
}
