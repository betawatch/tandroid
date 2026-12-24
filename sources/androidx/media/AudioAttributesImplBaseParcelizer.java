package androidx.media;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(orc orcVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = orcVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = orcVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = orcVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = orcVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, orc orcVar) {
        orcVar.getClass();
        orcVar.j(audioAttributesImplBase.a, 1);
        orcVar.j(audioAttributesImplBase.b, 2);
        orcVar.j(audioAttributesImplBase.c, 3);
        orcVar.j(audioAttributesImplBase.d, 4);
    }
}
