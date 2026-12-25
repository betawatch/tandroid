package androidx.media;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(lyc lycVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        nyc nycVar = audioAttributesCompat.a;
        if (lycVar.e(1)) {
            nycVar = lycVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) nycVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, lyc lycVar) {
        lycVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        lycVar.i(1);
        lycVar.l(audioAttributesImpl);
    }
}
