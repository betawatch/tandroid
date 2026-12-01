package androidx.media;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(cjc cjcVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        ejc ejcVar = audioAttributesCompat.a;
        if (cjcVar.e(1)) {
            ejcVar = cjcVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) ejcVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, cjc cjcVar) {
        cjcVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        cjcVar.i(1);
        cjcVar.l(audioAttributesImpl);
    }
}
