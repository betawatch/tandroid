package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(ahc ahcVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) ahcVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = ahcVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, ahc ahcVar) {
        ahcVar.getClass();
        ahcVar.k(audioAttributesImplApi26.a, 1);
        ahcVar.j(audioAttributesImplApi26.b, 2);
    }
}
