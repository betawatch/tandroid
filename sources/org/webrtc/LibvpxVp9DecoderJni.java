package org.webrtc;

import org.jni_zero.GEN_JNI;
import org.jni_zero.JniTestInstanceHolder;
import org.webrtc.LibvpxVp9Decoder;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
class LibvpxVp9DecoderJni implements LibvpxVp9Decoder.Natives {
    private static JniTestInstanceHolder sOverride;

    public static LibvpxVp9Decoder.Natives get() {
        Object obj;
        JniTestInstanceHolder jniTestInstanceHolder = sOverride;
        return (jniTestInstanceHolder == null || (obj = jniTestInstanceHolder.value) == null) ? new LibvpxVp9DecoderJni() : (LibvpxVp9Decoder.Natives) obj;
    }

    public static void setInstanceForTesting(LibvpxVp9Decoder.Natives natives) {
        JniTestInstanceHolder jniTestInstanceHolder = sOverride;
        if (jniTestInstanceHolder == null) {
            jniTestInstanceHolder = JniTestInstanceHolder.create();
            sOverride = jniTestInstanceHolder;
        }
        jniTestInstanceHolder.value = natives;
    }

    @Override // org.webrtc.LibvpxVp9Decoder.Natives
    public long createDecoder() {
        return GEN_JNI.org_webrtc_LibvpxVp9Decoder_createDecoder();
    }

    @Override // org.webrtc.LibvpxVp9Decoder.Natives
    public boolean isSupported() {
        return GEN_JNI.org_webrtc_LibvpxVp9Decoder_isSupported();
    }
}
