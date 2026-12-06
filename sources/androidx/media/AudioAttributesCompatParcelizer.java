package androidx.media;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(vlc vlcVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        xlc xlcVar = audioAttributesCompat.a;
        if (vlcVar.e(1)) {
            xlcVar = vlcVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) xlcVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, vlc vlcVar) {
        vlcVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        vlcVar.i(1);
        vlcVar.l(audioAttributesImpl);
    }
}
