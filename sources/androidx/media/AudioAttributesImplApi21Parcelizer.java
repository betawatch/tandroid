package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(lyc lycVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) lycVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = lycVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, lyc lycVar) {
        lycVar.getClass();
        lycVar.k(audioAttributesImplApi21.a, 1);
        lycVar.j(audioAttributesImplApi21.b, 2);
    }
}
