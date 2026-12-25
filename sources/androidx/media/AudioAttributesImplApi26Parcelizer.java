package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(lyc lycVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) lycVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = lycVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, lyc lycVar) {
        lycVar.getClass();
        lycVar.k(audioAttributesImplApi26.a, 1);
        lycVar.j(audioAttributesImplApi26.b, 2);
    }
}
