package androidx.media;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
