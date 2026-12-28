package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(m9f m9fVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) m9fVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = m9fVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, m9f m9fVar) {
        m9fVar.getClass();
        m9fVar.k(audioAttributesImplApi21.a, 1);
        m9fVar.j(audioAttributesImplApi21.b, 2);
    }
}
