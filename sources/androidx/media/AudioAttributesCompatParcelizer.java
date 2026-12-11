package androidx.media;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(gmc gmcVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        imc imcVar = audioAttributesCompat.a;
        if (gmcVar.e(1)) {
            imcVar = gmcVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) imcVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, gmc gmcVar) {
        gmcVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        gmcVar.i(1);
        gmcVar.l(audioAttributesImpl);
    }
}
