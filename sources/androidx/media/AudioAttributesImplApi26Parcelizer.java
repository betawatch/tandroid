package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(cjc cjcVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) cjcVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = cjcVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, cjc cjcVar) {
        cjcVar.getClass();
        cjcVar.k(audioAttributesImplApi26.a, 1);
        cjcVar.j(audioAttributesImplApi26.b, 2);
    }
}
