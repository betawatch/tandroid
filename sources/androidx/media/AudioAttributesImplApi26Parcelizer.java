package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(loc locVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) locVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = locVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, loc locVar) {
        locVar.getClass();
        locVar.k(audioAttributesImplApi26.a, 1);
        locVar.j(audioAttributesImplApi26.b, 2);
    }
}
