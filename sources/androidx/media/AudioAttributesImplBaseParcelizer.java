package androidx.media;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(lyc lycVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = lycVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = lycVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = lycVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = lycVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, lyc lycVar) {
        lycVar.getClass();
        lycVar.j(audioAttributesImplBase.a, 1);
        lycVar.j(audioAttributesImplBase.b, 2);
        lycVar.j(audioAttributesImplBase.c, 3);
        lycVar.j(audioAttributesImplBase.d, 4);
    }
}
