package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(pmc pmcVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) pmcVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = pmcVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, pmc pmcVar) {
        pmcVar.getClass();
        pmcVar.k(audioAttributesImplApi26.a, 1);
        pmcVar.j(audioAttributesImplApi26.b, 2);
    }
}
