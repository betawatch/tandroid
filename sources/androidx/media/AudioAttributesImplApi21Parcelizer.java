package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(jlf jlfVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) jlfVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = jlfVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, jlf jlfVar) {
        jlfVar.getClass();
        jlfVar.k(audioAttributesImplApi21.a, 1);
        jlfVar.j(audioAttributesImplApi21.b, 2);
    }
}
