package androidx.media;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(m9f m9fVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = m9fVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = m9fVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = m9fVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = m9fVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, m9f m9fVar) {
        m9fVar.getClass();
        m9fVar.j(audioAttributesImplBase.a, 1);
        m9fVar.j(audioAttributesImplBase.b, 2);
        m9fVar.j(audioAttributesImplBase.c, 3);
        m9fVar.j(audioAttributesImplBase.d, 4);
    }
}
