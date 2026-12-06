package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(vlc vlcVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) vlcVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = vlcVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, vlc vlcVar) {
        vlcVar.getClass();
        vlcVar.k(audioAttributesImplApi21.a, 1);
        vlcVar.j(audioAttributesImplApi21.b, 2);
    }
}
