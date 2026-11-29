package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(ahc ahcVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) ahcVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = ahcVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, ahc ahcVar) {
        ahcVar.getClass();
        ahcVar.k(audioAttributesImplApi21.a, 1);
        ahcVar.j(audioAttributesImplApi21.b, 2);
    }
}
