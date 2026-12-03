package androidx.media;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(zjc zjcVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        bkc bkcVar = audioAttributesCompat.a;
        if (zjcVar.e(1)) {
            bkcVar = zjcVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) bkcVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, zjc zjcVar) {
        zjcVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        zjcVar.i(1);
        zjcVar.l(audioAttributesImpl);
    }
}
