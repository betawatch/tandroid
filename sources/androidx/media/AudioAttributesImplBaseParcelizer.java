package androidx.media;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(fjc fjcVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = fjcVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = fjcVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = fjcVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = fjcVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, fjc fjcVar) {
        fjcVar.getClass();
        fjcVar.j(audioAttributesImplBase.a, 1);
        fjcVar.j(audioAttributesImplBase.b, 2);
        fjcVar.j(audioAttributesImplBase.c, 3);
        fjcVar.j(audioAttributesImplBase.d, 4);
    }
}
