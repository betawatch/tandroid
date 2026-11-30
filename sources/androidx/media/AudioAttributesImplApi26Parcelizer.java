package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(xhc xhcVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) xhcVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = xhcVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, xhc xhcVar) {
        xhcVar.getClass();
        xhcVar.k(audioAttributesImplApi26.a, 1);
        xhcVar.j(audioAttributesImplApi26.b, 2);
    }
}
