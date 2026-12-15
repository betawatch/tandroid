package org.webrtc;

import org.jni_zero.GEN_JNI;
import org.jni_zero.JniTestInstanceHolder;
import org.webrtc.TurnCustomizer;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public class TurnCustomizerJni implements TurnCustomizer.Natives {
    private static JniTestInstanceHolder sOverride;

    public static TurnCustomizer.Natives get() {
        Object obj;
        JniTestInstanceHolder jniTestInstanceHolder = sOverride;
        return (jniTestInstanceHolder == null || (obj = jniTestInstanceHolder.value) == null) ? new TurnCustomizerJni() : (TurnCustomizer.Natives) obj;
    }

    public static void setInstanceForTesting(TurnCustomizer.Natives natives) {
        JniTestInstanceHolder jniTestInstanceHolder = sOverride;
        if (jniTestInstanceHolder == null) {
            jniTestInstanceHolder = JniTestInstanceHolder.create();
            sOverride = jniTestInstanceHolder;
        }
        jniTestInstanceHolder.value = natives;
    }

    @Override // org.webrtc.TurnCustomizer.Natives
    public void freeTurnCustomizer(long j) {
        GEN_JNI.org_webrtc_TurnCustomizer_freeTurnCustomizer(j);
    }
}
