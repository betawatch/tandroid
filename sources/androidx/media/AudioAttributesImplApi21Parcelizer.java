package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(znc zncVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) zncVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = zncVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, znc zncVar) {
        zncVar.getClass();
        zncVar.k(audioAttributesImplApi21.a, 1);
        zncVar.j(audioAttributesImplApi21.b, 2);
    }
}
