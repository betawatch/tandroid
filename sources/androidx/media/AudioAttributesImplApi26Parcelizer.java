package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(m9f m9fVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) m9fVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = m9fVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, m9f m9fVar) {
        m9fVar.getClass();
        m9fVar.k(audioAttributesImplApi26.a, 1);
        m9fVar.j(audioAttributesImplApi26.b, 2);
    }
}
