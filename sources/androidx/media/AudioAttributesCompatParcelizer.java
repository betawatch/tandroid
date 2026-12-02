package androidx.media;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(fjc fjcVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        hjc hjcVar = audioAttributesCompat.a;
        if (fjcVar.e(1)) {
            hjcVar = fjcVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) hjcVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, fjc fjcVar) {
        fjcVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        fjcVar.i(1);
        fjcVar.l(audioAttributesImpl);
    }
}
