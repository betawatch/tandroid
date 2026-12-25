package org.webrtc;

import org.jni_zero.GEN_JNI;
import org.jni_zero.JniTestInstanceHolder;
import org.webrtc.LibvpxVp9Encoder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
class LibvpxVp9EncoderJni implements LibvpxVp9Encoder.Natives {
    private static JniTestInstanceHolder sOverride;

    public static LibvpxVp9Encoder.Natives get() {
        Object obj;
        JniTestInstanceHolder jniTestInstanceHolder = sOverride;
        return (jniTestInstanceHolder == null || (obj = jniTestInstanceHolder.value) == null) ? new LibvpxVp9EncoderJni() : (LibvpxVp9Encoder.Natives) obj;
    }

    public static void setInstanceForTesting(LibvpxVp9Encoder.Natives natives) {
        JniTestInstanceHolder jniTestInstanceHolder = sOverride;
        if (jniTestInstanceHolder == null) {
            jniTestInstanceHolder = JniTestInstanceHolder.create();
            sOverride = jniTestInstanceHolder;
        }
        jniTestInstanceHolder.value = natives;
    }

    @Override // org.webrtc.LibvpxVp9Encoder.Natives
    public long create(long j) {
        return GEN_JNI.org_webrtc_LibvpxVp9Encoder_create(j);
    }

    @Override // org.webrtc.LibvpxVp9Encoder.Natives
    public boolean isSupported() {
        return GEN_JNI.org_webrtc_LibvpxVp9Encoder_isSupported();
    }
}
