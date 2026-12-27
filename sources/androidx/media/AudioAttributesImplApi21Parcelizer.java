package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(nhe nheVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) nheVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = nheVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, nhe nheVar) {
        nheVar.getClass();
        nheVar.k(audioAttributesImplApi21.a, 1);
        nheVar.j(audioAttributesImplApi21.b, 2);
    }
}
