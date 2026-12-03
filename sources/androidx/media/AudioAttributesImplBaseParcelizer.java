package androidx.media;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(zjc zjcVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = zjcVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = zjcVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = zjcVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = zjcVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, zjc zjcVar) {
        zjcVar.getClass();
        zjcVar.j(audioAttributesImplBase.a, 1);
        zjcVar.j(audioAttributesImplBase.b, 2);
        zjcVar.j(audioAttributesImplBase.c, 3);
        zjcVar.j(audioAttributesImplBase.d, 4);
    }
}
