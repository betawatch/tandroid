package androidx.media;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(cje cjeVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = cjeVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = cjeVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = cjeVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = cjeVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, cje cjeVar) {
        cjeVar.getClass();
        cjeVar.j(audioAttributesImplBase.a, 1);
        cjeVar.j(audioAttributesImplBase.b, 2);
        cjeVar.j(audioAttributesImplBase.c, 3);
        cjeVar.j(audioAttributesImplBase.d, 4);
    }
}
