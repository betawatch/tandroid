package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(cjc cjcVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) cjcVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = cjcVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, cjc cjcVar) {
        cjcVar.getClass();
        cjcVar.k(audioAttributesImplApi21.a, 1);
        cjcVar.j(audioAttributesImplApi21.b, 2);
    }
}
