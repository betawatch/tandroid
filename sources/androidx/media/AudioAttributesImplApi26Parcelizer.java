package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(jlf jlfVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) jlfVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = jlfVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, jlf jlfVar) {
        jlfVar.getClass();
        jlfVar.k(audioAttributesImplApi26.a, 1);
        jlfVar.j(audioAttributesImplApi26.b, 2);
    }
}
