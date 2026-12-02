package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(fjc fjcVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) fjcVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = fjcVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, fjc fjcVar) {
        fjcVar.getClass();
        fjcVar.k(audioAttributesImplApi26.a, 1);
        fjcVar.j(audioAttributesImplApi26.b, 2);
    }
}
