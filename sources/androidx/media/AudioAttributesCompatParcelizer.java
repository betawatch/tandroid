package androidx.media;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(ioc iocVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        koc kocVar = audioAttributesCompat.a;
        if (iocVar.e(1)) {
            kocVar = iocVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) kocVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, ioc iocVar) {
        iocVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        iocVar.i(1);
        iocVar.l(audioAttributesImpl);
    }
}
