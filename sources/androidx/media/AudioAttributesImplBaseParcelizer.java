package androidx.media;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(xhc xhcVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = xhcVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = xhcVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = xhcVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = xhcVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, xhc xhcVar) {
        xhcVar.getClass();
        xhcVar.j(audioAttributesImplBase.a, 1);
        xhcVar.j(audioAttributesImplBase.b, 2);
        xhcVar.j(audioAttributesImplBase.c, 3);
        xhcVar.j(audioAttributesImplBase.d, 4);
    }
}
