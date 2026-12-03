package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(zjc zjcVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) zjcVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = zjcVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, zjc zjcVar) {
        zjcVar.getClass();
        zjcVar.k(audioAttributesImplApi26.a, 1);
        zjcVar.j(audioAttributesImplApi26.b, 2);
    }
}
