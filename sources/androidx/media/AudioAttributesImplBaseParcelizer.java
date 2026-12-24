package androidx.media;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(wzc wzcVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = wzcVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = wzcVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = wzcVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = wzcVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, wzc wzcVar) {
        wzcVar.getClass();
        wzcVar.j(audioAttributesImplBase.a, 1);
        wzcVar.j(audioAttributesImplBase.b, 2);
        wzcVar.j(audioAttributesImplBase.c, 3);
        wzcVar.j(audioAttributesImplBase.d, 4);
    }
}
