package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
