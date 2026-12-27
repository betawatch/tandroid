package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(cje cjeVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) cjeVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = cjeVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, cje cjeVar) {
        cjeVar.getClass();
        cjeVar.k(audioAttributesImplApi21.a, 1);
        cjeVar.j(audioAttributesImplApi21.b, 2);
    }
}
