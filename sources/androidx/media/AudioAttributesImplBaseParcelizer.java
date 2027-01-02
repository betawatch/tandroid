package androidx.media;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(ilf ilfVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = ilfVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = ilfVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = ilfVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = ilfVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, ilf ilfVar) {
        ilfVar.getClass();
        ilfVar.j(audioAttributesImplBase.a, 1);
        ilfVar.j(audioAttributesImplBase.b, 2);
        ilfVar.j(audioAttributesImplBase.c, 3);
        ilfVar.j(audioAttributesImplBase.d, 4);
    }
}
