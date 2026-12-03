package androidx.media;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
