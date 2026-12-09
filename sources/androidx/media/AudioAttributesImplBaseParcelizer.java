package androidx.media;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(pmc pmcVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = pmcVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = pmcVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = pmcVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = pmcVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, pmc pmcVar) {
        pmcVar.getClass();
        pmcVar.j(audioAttributesImplBase.a, 1);
        pmcVar.j(audioAttributesImplBase.b, 2);
        pmcVar.j(audioAttributesImplBase.c, 3);
        pmcVar.j(audioAttributesImplBase.d, 4);
    }
}
