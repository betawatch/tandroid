package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(kxc kxcVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) kxcVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = kxcVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, kxc kxcVar) {
        kxcVar.getClass();
        kxcVar.k(audioAttributesImplApi21.a, 1);
        kxcVar.j(audioAttributesImplApi21.b, 2);
    }
}
