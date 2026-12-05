package androidx.media;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(olc olcVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        qlc qlcVar = audioAttributesCompat.a;
        if (olcVar.e(1)) {
            qlcVar = olcVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) qlcVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, olc olcVar) {
        olcVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        olcVar.i(1);
        olcVar.l(audioAttributesImpl);
    }
}
