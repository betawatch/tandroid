package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(goc gocVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) gocVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = gocVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, goc gocVar) {
        gocVar.getClass();
        gocVar.k(audioAttributesImplApi21.a, 1);
        gocVar.j(audioAttributesImplApi21.b, 2);
    }
}
