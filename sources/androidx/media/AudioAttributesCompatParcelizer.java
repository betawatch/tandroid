package androidx.media;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(kxc kxcVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        mxc mxcVar = audioAttributesCompat.a;
        if (kxcVar.e(1)) {
            mxcVar = kxcVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) mxcVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, kxc kxcVar) {
        kxcVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        kxcVar.i(1);
        kxcVar.l(audioAttributesImpl);
    }
}
