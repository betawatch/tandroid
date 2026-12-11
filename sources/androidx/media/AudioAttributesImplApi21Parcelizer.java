package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(gmc gmcVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) gmcVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = gmcVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, gmc gmcVar) {
        gmcVar.getClass();
        gmcVar.k(audioAttributesImplApi21.a, 1);
        gmcVar.j(audioAttributesImplApi21.b, 2);
    }
}
