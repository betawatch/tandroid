package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(xhc xhcVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) xhcVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = xhcVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, xhc xhcVar) {
        xhcVar.getClass();
        xhcVar.k(audioAttributesImplApi21.a, 1);
        xhcVar.j(audioAttributesImplApi21.b, 2);
    }
}
