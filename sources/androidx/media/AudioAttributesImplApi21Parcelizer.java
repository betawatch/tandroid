package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
