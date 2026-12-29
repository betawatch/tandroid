package androidx.media;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(gdf gdfVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = gdfVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = gdfVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = gdfVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = gdfVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, gdf gdfVar) {
        gdfVar.getClass();
        gdfVar.j(audioAttributesImplBase.a, 1);
        gdfVar.j(audioAttributesImplBase.b, 2);
        gdfVar.j(audioAttributesImplBase.c, 3);
        gdfVar.j(audioAttributesImplBase.d, 4);
    }
}
