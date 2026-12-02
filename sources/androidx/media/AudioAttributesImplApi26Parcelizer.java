package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(zjc zjcVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) zjcVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = zjcVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, zjc zjcVar) {
        zjcVar.getClass();
        zjcVar.k(audioAttributesImplApi26.a, 1);
        zjcVar.j(audioAttributesImplApi26.b, 2);
    }
}
