package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(loc locVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) locVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = locVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, loc locVar) {
        locVar.getClass();
        locVar.k(audioAttributesImplApi21.a, 1);
        locVar.j(audioAttributesImplApi21.b, 2);
    }
}
