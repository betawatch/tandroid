package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(znc zncVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) zncVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = zncVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, znc zncVar) {
        zncVar.getClass();
        zncVar.k(audioAttributesImplApi26.a, 1);
        zncVar.j(audioAttributesImplApi26.b, 2);
    }
}
