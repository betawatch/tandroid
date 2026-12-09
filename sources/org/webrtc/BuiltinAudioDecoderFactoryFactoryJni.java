package org.webrtc;

import org.jni_zero.GEN_JNI;
import org.jni_zero.JniTestInstanceHolder;
import org.webrtc.BuiltinAudioDecoderFactoryFactory;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
class BuiltinAudioDecoderFactoryFactoryJni implements BuiltinAudioDecoderFactoryFactory.Natives {
    private static JniTestInstanceHolder sOverride;

    public static BuiltinAudioDecoderFactoryFactory.Natives get() {
        Object obj;
        JniTestInstanceHolder jniTestInstanceHolder = sOverride;
        return (jniTestInstanceHolder == null || (obj = jniTestInstanceHolder.value) == null) ? new BuiltinAudioDecoderFactoryFactoryJni() : (BuiltinAudioDecoderFactoryFactory.Natives) obj;
    }

    public static void setInstanceForTesting(BuiltinAudioDecoderFactoryFactory.Natives natives) {
        JniTestInstanceHolder jniTestInstanceHolder = sOverride;
        if (jniTestInstanceHolder == null) {
            jniTestInstanceHolder = JniTestInstanceHolder.create();
            sOverride = jniTestInstanceHolder;
        }
        jniTestInstanceHolder.value = natives;
    }

    @Override // org.webrtc.BuiltinAudioDecoderFactoryFactory.Natives
    public long createBuiltinAudioDecoderFactory() {
        return GEN_JNI.org_webrtc_BuiltinAudioDecoderFactoryFactory_createBuiltinAudioDecoderFactory();
    }
}
