package androidx.media;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(znc zncVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = zncVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = zncVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = zncVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = zncVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, znc zncVar) {
        zncVar.getClass();
        zncVar.j(audioAttributesImplBase.a, 1);
        zncVar.j(audioAttributesImplBase.b, 2);
        zncVar.j(audioAttributesImplBase.c, 3);
        zncVar.j(audioAttributesImplBase.d, 4);
    }
}
