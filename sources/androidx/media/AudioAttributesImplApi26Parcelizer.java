package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(kxc kxcVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) kxcVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = kxcVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, kxc kxcVar) {
        kxcVar.getClass();
        kxcVar.k(audioAttributesImplApi26.a, 1);
        kxcVar.j(audioAttributesImplApi26.b, 2);
    }
}
