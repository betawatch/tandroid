package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(ioc iocVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) iocVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = iocVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, ioc iocVar) {
        iocVar.getClass();
        iocVar.k(audioAttributesImplApi26.a, 1);
        iocVar.j(audioAttributesImplApi26.b, 2);
    }
}
