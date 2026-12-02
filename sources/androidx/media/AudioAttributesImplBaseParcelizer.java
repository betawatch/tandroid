package androidx.media;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
