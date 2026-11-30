package androidx.media;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(pgc pgcVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = pgcVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = pgcVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = pgcVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = pgcVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, pgc pgcVar) {
        pgcVar.getClass();
        pgcVar.j(audioAttributesImplBase.a, 1);
        pgcVar.j(audioAttributesImplBase.b, 2);
        pgcVar.j(audioAttributesImplBase.c, 3);
        pgcVar.j(audioAttributesImplBase.d, 4);
    }
}
