package androidx.media;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(goc gocVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = gocVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = gocVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = gocVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = gocVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, goc gocVar) {
        gocVar.getClass();
        gocVar.j(audioAttributesImplBase.a, 1);
        gocVar.j(audioAttributesImplBase.b, 2);
        gocVar.j(audioAttributesImplBase.c, 3);
        gocVar.j(audioAttributesImplBase.d, 4);
    }
}
