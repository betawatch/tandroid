package androidx.media;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(pgc pgcVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        rgc rgcVar = audioAttributesCompat.a;
        if (pgcVar.e(1)) {
            rgcVar = pgcVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) rgcVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, pgc pgcVar) {
        pgcVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        pgcVar.i(1);
        pgcVar.l(audioAttributesImpl);
    }
}
