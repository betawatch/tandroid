package androidx.media;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(olc olcVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = olcVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = olcVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = olcVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = olcVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, olc olcVar) {
        olcVar.getClass();
        olcVar.j(audioAttributesImplBase.a, 1);
        olcVar.j(audioAttributesImplBase.b, 2);
        olcVar.j(audioAttributesImplBase.c, 3);
        olcVar.j(audioAttributesImplBase.d, 4);
    }
}
