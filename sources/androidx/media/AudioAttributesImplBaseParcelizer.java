package androidx.media;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(gmc gmcVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = gmcVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = gmcVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = gmcVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = gmcVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, gmc gmcVar) {
        gmcVar.getClass();
        gmcVar.j(audioAttributesImplBase.a, 1);
        gmcVar.j(audioAttributesImplBase.b, 2);
        gmcVar.j(audioAttributesImplBase.c, 3);
        gmcVar.j(audioAttributesImplBase.d, 4);
    }
}
