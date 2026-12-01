package androidx.media;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
