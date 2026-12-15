package androidx.media;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(goc gocVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        ioc iocVar = audioAttributesCompat.a;
        if (gocVar.e(1)) {
            iocVar = gocVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) iocVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, goc gocVar) {
        gocVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        gocVar.i(1);
        gocVar.l(audioAttributesImpl);
    }
}
