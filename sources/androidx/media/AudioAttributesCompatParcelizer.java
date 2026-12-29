package androidx.media;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(gdf gdfVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        idf idfVar = audioAttributesCompat.a;
        if (gdfVar.e(1)) {
            idfVar = gdfVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) idfVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, gdf gdfVar) {
        gdfVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        gdfVar.i(1);
        gdfVar.l(audioAttributesImpl);
    }
}
