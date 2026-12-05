package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(olc olcVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) olcVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = olcVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, olc olcVar) {
        olcVar.getClass();
        olcVar.k(audioAttributesImplApi26.a, 1);
        olcVar.j(audioAttributesImplApi26.b, 2);
    }
}
