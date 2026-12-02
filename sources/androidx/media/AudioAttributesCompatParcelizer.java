package androidx.media;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(fjc fjcVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        hjc hjcVar = audioAttributesCompat.a;
        if (fjcVar.e(1)) {
            hjcVar = fjcVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) hjcVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, fjc fjcVar) {
        fjcVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        fjcVar.i(1);
        fjcVar.l(audioAttributesImpl);
    }
}
