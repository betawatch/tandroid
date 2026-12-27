package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(nhe nheVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) nheVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = nheVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, nhe nheVar) {
        nheVar.getClass();
        nheVar.k(audioAttributesImplApi26.a, 1);
        nheVar.j(audioAttributesImplApi26.b, 2);
    }
}
