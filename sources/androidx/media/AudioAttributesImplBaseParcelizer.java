package androidx.media;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(jlf jlfVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = jlfVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = jlfVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = jlfVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = jlfVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, jlf jlfVar) {
        jlfVar.getClass();
        jlfVar.j(audioAttributesImplBase.a, 1);
        jlfVar.j(audioAttributesImplBase.b, 2);
        jlfVar.j(audioAttributesImplBase.c, 3);
        jlfVar.j(audioAttributesImplBase.d, 4);
    }
}
