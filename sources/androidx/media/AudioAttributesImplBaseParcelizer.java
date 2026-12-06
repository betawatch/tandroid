package androidx.media;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(vlc vlcVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = vlcVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = vlcVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = vlcVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = vlcVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, vlc vlcVar) {
        vlcVar.getClass();
        vlcVar.j(audioAttributesImplBase.a, 1);
        vlcVar.j(audioAttributesImplBase.b, 2);
        vlcVar.j(audioAttributesImplBase.c, 3);
        vlcVar.j(audioAttributesImplBase.d, 4);
    }
}
