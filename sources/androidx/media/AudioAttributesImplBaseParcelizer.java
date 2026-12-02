package androidx.media;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(zjc zjcVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = zjcVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = zjcVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = zjcVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = zjcVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, zjc zjcVar) {
        zjcVar.getClass();
        zjcVar.j(audioAttributesImplBase.a, 1);
        zjcVar.j(audioAttributesImplBase.b, 2);
        zjcVar.j(audioAttributesImplBase.c, 3);
        zjcVar.j(audioAttributesImplBase.d, 4);
    }
}
