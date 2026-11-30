package androidx.media;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(xhc xhcVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        zhc zhcVar = audioAttributesCompat.a;
        if (xhcVar.e(1)) {
            zhcVar = xhcVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) zhcVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, xhc xhcVar) {
        xhcVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        xhcVar.i(1);
        xhcVar.l(audioAttributesImpl);
    }
}
