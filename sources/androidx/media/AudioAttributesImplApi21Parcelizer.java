package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(pmc pmcVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) pmcVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = pmcVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, pmc pmcVar) {
        pmcVar.getClass();
        pmcVar.k(audioAttributesImplApi21.a, 1);
        pmcVar.j(audioAttributesImplApi21.b, 2);
    }
}
