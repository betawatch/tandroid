package androidx.media;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(pmc pmcVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        rmc rmcVar = audioAttributesCompat.a;
        if (pmcVar.e(1)) {
            rmcVar = pmcVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) rmcVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, pmc pmcVar) {
        pmcVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        pmcVar.i(1);
        pmcVar.l(audioAttributesImpl);
    }
}
