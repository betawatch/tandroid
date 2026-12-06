package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(vlc vlcVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) vlcVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = vlcVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, vlc vlcVar) {
        vlcVar.getClass();
        vlcVar.k(audioAttributesImplApi26.a, 1);
        vlcVar.j(audioAttributesImplApi26.b, 2);
    }
}
