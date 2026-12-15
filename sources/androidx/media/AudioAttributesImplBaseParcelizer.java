package androidx.media;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(ioc iocVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = iocVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = iocVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = iocVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = iocVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, ioc iocVar) {
        iocVar.getClass();
        iocVar.j(audioAttributesImplBase.a, 1);
        iocVar.j(audioAttributesImplBase.b, 2);
        iocVar.j(audioAttributesImplBase.c, 3);
        iocVar.j(audioAttributesImplBase.d, 4);
    }
}
