package androidx.media;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(loc locVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = locVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = locVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = locVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = locVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, loc locVar) {
        locVar.getClass();
        locVar.j(audioAttributesImplBase.a, 1);
        locVar.j(audioAttributesImplBase.b, 2);
        locVar.j(audioAttributesImplBase.c, 3);
        locVar.j(audioAttributesImplBase.d, 4);
    }
}
