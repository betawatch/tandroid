package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(fjc fjcVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) fjcVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = fjcVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, fjc fjcVar) {
        fjcVar.getClass();
        fjcVar.k(audioAttributesImplApi21.a, 1);
        fjcVar.j(audioAttributesImplApi21.b, 2);
    }
}
