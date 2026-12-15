package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(goc gocVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) gocVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = gocVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, goc gocVar) {
        gocVar.getClass();
        gocVar.k(audioAttributesImplApi26.a, 1);
        gocVar.j(audioAttributesImplApi26.b, 2);
    }
}
