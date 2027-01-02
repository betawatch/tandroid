package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(ilf ilfVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) ilfVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = ilfVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, ilf ilfVar) {
        ilfVar.getClass();
        ilfVar.k(audioAttributesImplApi21.a, 1);
        ilfVar.j(audioAttributesImplApi21.b, 2);
    }
}
