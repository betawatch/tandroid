package androidx.media;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(m9f m9fVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        o9f o9fVar = audioAttributesCompat.a;
        if (m9fVar.e(1)) {
            o9fVar = m9fVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) o9fVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, m9f m9fVar) {
        m9fVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        m9fVar.i(1);
        m9fVar.l(audioAttributesImpl);
    }
}
