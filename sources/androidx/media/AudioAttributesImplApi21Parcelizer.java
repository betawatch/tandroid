package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(olc olcVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) olcVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = olcVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, olc olcVar) {
        olcVar.getClass();
        olcVar.k(audioAttributesImplApi21.a, 1);
        olcVar.j(audioAttributesImplApi21.b, 2);
    }
}
