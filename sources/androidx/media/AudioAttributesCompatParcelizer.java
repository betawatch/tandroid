package androidx.media;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
