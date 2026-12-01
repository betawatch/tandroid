package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(fjc fjcVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) fjcVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = fjcVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, fjc fjcVar) {
        fjcVar.getClass();
        fjcVar.k(audioAttributesImplApi21.a, 1);
        fjcVar.j(audioAttributesImplApi21.b, 2);
    }
}
