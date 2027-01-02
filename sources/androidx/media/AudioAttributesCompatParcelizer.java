package androidx.media;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(ilf ilfVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        klf klfVar = audioAttributesCompat.a;
        if (ilfVar.e(1)) {
            klfVar = ilfVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) klfVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, ilf ilfVar) {
        ilfVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        ilfVar.i(1);
        ilfVar.l(audioAttributesImpl);
    }
}
