package androidx.media;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(loc locVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        noc nocVar = audioAttributesCompat.a;
        if (locVar.e(1)) {
            nocVar = locVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) nocVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, loc locVar) {
        locVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        locVar.i(1);
        locVar.l(audioAttributesImpl);
    }
}
