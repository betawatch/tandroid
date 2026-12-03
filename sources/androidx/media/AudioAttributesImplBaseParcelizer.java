package androidx.media;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(yjc yjcVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = yjcVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = yjcVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = yjcVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = yjcVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, yjc yjcVar) {
        yjcVar.getClass();
        yjcVar.j(audioAttributesImplBase.a, 1);
        yjcVar.j(audioAttributesImplBase.b, 2);
        yjcVar.j(audioAttributesImplBase.c, 3);
        yjcVar.j(audioAttributesImplBase.d, 4);
    }
}
