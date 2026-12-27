package androidx.media;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(nhe nheVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        phe pheVar = audioAttributesCompat.a;
        if (nheVar.e(1)) {
            pheVar = nheVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) pheVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, nhe nheVar) {
        nheVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        nheVar.i(1);
        nheVar.l(audioAttributesImpl);
    }
}
