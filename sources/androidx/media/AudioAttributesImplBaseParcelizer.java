package androidx.media;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(cjc cjcVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = cjcVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = cjcVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = cjcVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = cjcVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, cjc cjcVar) {
        cjcVar.getClass();
        cjcVar.j(audioAttributesImplBase.a, 1);
        cjcVar.j(audioAttributesImplBase.b, 2);
        cjcVar.j(audioAttributesImplBase.c, 3);
        cjcVar.j(audioAttributesImplBase.d, 4);
    }
}
