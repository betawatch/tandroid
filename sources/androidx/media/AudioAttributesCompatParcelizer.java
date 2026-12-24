package androidx.media;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(orc orcVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        qrc qrcVar = audioAttributesCompat.a;
        if (orcVar.e(1)) {
            qrcVar = orcVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) qrcVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, orc orcVar) {
        orcVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        orcVar.i(1);
        orcVar.l(audioAttributesImpl);
    }
}
