package androidx.media;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(ahc ahcVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        chc chcVar = audioAttributesCompat.a;
        if (ahcVar.e(1)) {
            chcVar = ahcVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) chcVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, ahc ahcVar) {
        ahcVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        ahcVar.i(1);
        ahcVar.l(audioAttributesImpl);
    }
}
