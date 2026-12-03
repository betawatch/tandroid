package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(zjc zjcVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) zjcVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = zjcVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, zjc zjcVar) {
        zjcVar.getClass();
        zjcVar.k(audioAttributesImplApi21.a, 1);
        zjcVar.j(audioAttributesImplApi21.b, 2);
    }
}
