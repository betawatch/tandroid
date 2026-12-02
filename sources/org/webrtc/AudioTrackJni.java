package org.webrtc;

import org.jni_zero.GEN_JNI;
import org.jni_zero.JniTestInstanceHolder;
import org.webrtc.AudioTrack;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
class AudioTrackJni implements AudioTrack.Natives {
    private static JniTestInstanceHolder sOverride;

    public static AudioTrack.Natives get() {
        Object obj;
        JniTestInstanceHolder jniTestInstanceHolder = sOverride;
        return (jniTestInstanceHolder == null || (obj = jniTestInstanceHolder.value) == null) ? new AudioTrackJni() : (AudioTrack.Natives) obj;
    }

    public static void setInstanceForTesting(AudioTrack.Natives natives) {
        JniTestInstanceHolder jniTestInstanceHolder = sOverride;
        if (jniTestInstanceHolder == null) {
            jniTestInstanceHolder = JniTestInstanceHolder.create();
            sOverride = jniTestInstanceHolder;
        }
        jniTestInstanceHolder.value = natives;
    }

    @Override // org.webrtc.AudioTrack.Natives
    public void setVolume(long j, double d) {
        GEN_JNI.org_webrtc_AudioTrack_setVolume(j, d);
    }
}
