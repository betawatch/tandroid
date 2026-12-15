package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(ioc iocVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) iocVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = iocVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, ioc iocVar) {
        iocVar.getClass();
        iocVar.k(audioAttributesImplApi21.a, 1);
        iocVar.j(audioAttributesImplApi21.b, 2);
    }
}
