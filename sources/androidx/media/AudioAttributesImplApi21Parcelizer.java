package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(yjc yjcVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) yjcVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = yjcVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, yjc yjcVar) {
        yjcVar.getClass();
        yjcVar.k(audioAttributesImplApi21.a, 1);
        yjcVar.j(audioAttributesImplApi21.b, 2);
    }
}
