package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(orc orcVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) orcVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = orcVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, orc orcVar) {
        orcVar.getClass();
        orcVar.k(audioAttributesImplApi26.a, 1);
        orcVar.j(audioAttributesImplApi26.b, 2);
    }
}
