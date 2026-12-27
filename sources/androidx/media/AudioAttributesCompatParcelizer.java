package androidx.media;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(cje cjeVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        eje ejeVar = audioAttributesCompat.a;
        if (cjeVar.e(1)) {
            ejeVar = cjeVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) ejeVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, cje cjeVar) {
        cjeVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        cjeVar.i(1);
        cjeVar.l(audioAttributesImpl);
    }
}
