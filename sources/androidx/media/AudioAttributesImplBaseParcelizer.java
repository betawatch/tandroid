package androidx.media;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(ahc ahcVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = ahcVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = ahcVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = ahcVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = ahcVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, ahc ahcVar) {
        ahcVar.getClass();
        ahcVar.j(audioAttributesImplBase.a, 1);
        ahcVar.j(audioAttributesImplBase.b, 2);
        ahcVar.j(audioAttributesImplBase.c, 3);
        ahcVar.j(audioAttributesImplBase.d, 4);
    }
}
