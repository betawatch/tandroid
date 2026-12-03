package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(yjc yjcVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) yjcVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = yjcVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, yjc yjcVar) {
        yjcVar.getClass();
        yjcVar.k(audioAttributesImplApi26.a, 1);
        yjcVar.j(audioAttributesImplApi26.b, 2);
    }
}
