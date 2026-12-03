package androidx.media;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
