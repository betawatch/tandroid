package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(wzc wzcVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) wzcVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = wzcVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, wzc wzcVar) {
        wzcVar.getClass();
        wzcVar.k(audioAttributesImplApi21.a, 1);
        wzcVar.j(audioAttributesImplApi21.b, 2);
    }
}
