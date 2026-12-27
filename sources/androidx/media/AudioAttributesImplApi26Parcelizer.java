package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(cje cjeVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) cjeVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = cjeVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, cje cjeVar) {
        cjeVar.getClass();
        cjeVar.k(audioAttributesImplApi26.a, 1);
        cjeVar.j(audioAttributesImplApi26.b, 2);
    }
}
