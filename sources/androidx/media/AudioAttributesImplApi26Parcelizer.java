package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(wzc wzcVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) wzcVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = wzcVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, wzc wzcVar) {
        wzcVar.getClass();
        wzcVar.k(audioAttributesImplApi26.a, 1);
        wzcVar.j(audioAttributesImplApi26.b, 2);
    }
}
