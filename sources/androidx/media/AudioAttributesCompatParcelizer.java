package androidx.media;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(znc zncVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        boc bocVar = audioAttributesCompat.a;
        if (zncVar.e(1)) {
            bocVar = zncVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) bocVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, znc zncVar) {
        zncVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        zncVar.i(1);
        zncVar.l(audioAttributesImpl);
    }
}
