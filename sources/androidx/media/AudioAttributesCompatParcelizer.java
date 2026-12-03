package androidx.media;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(yjc yjcVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        akc akcVar = audioAttributesCompat.a;
        if (yjcVar.e(1)) {
            akcVar = yjcVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) akcVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, yjc yjcVar) {
        yjcVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        yjcVar.i(1);
        yjcVar.l(audioAttributesImpl);
    }
}
