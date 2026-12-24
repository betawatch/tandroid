package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(orc orcVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) orcVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = orcVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, orc orcVar) {
        orcVar.getClass();
        orcVar.k(audioAttributesImplApi21.a, 1);
        orcVar.j(audioAttributesImplApi21.b, 2);
    }
}
