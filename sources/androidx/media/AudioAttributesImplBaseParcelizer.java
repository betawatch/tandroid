package androidx.media;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(nhe nheVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = nheVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = nheVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = nheVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = nheVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, nhe nheVar) {
        nheVar.getClass();
        nheVar.j(audioAttributesImplBase.a, 1);
        nheVar.j(audioAttributesImplBase.b, 2);
        nheVar.j(audioAttributesImplBase.c, 3);
        nheVar.j(audioAttributesImplBase.d, 4);
    }
}
