package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(gmc gmcVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) gmcVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = gmcVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, gmc gmcVar) {
        gmcVar.getClass();
        gmcVar.k(audioAttributesImplApi26.a, 1);
        gmcVar.j(audioAttributesImplApi26.b, 2);
    }
}
