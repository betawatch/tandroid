package androidx.media;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(kxc kxcVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = kxcVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = kxcVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = kxcVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = kxcVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, kxc kxcVar) {
        kxcVar.getClass();
        kxcVar.j(audioAttributesImplBase.a, 1);
        kxcVar.j(audioAttributesImplBase.b, 2);
        kxcVar.j(audioAttributesImplBase.c, 3);
        kxcVar.j(audioAttributesImplBase.d, 4);
    }
}
