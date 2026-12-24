package androidx.media;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(wzc wzcVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        yzc yzcVar = audioAttributesCompat.a;
        if (wzcVar.e(1)) {
            yzcVar = wzcVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) yzcVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, wzc wzcVar) {
        wzcVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        wzcVar.i(1);
        wzcVar.l(audioAttributesImpl);
    }
}
