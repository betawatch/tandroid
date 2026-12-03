package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(zjc zjcVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) zjcVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = zjcVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, zjc zjcVar) {
        zjcVar.getClass();
        zjcVar.k(audioAttributesImplApi21.a, 1);
        zjcVar.j(audioAttributesImplApi21.b, 2);
    }
}
