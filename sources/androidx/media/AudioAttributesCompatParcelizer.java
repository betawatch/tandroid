package androidx.media;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
