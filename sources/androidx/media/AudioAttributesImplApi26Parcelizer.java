package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(ilf ilfVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) ilfVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = ilfVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, ilf ilfVar) {
        ilfVar.getClass();
        ilfVar.k(audioAttributesImplApi26.a, 1);
        ilfVar.j(audioAttributesImplApi26.b, 2);
    }
}
