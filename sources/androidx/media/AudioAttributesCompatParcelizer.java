package androidx.media;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(jlf jlfVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        llf llfVar = audioAttributesCompat.a;
        if (jlfVar.e(1)) {
            llfVar = jlfVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) llfVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, jlf jlfVar) {
        jlfVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        jlfVar.i(1);
        jlfVar.l(audioAttributesImpl);
    }
}
