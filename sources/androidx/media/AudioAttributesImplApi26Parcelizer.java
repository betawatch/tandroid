package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(gdf gdfVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) gdfVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = gdfVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, gdf gdfVar) {
        gdfVar.getClass();
        gdfVar.k(audioAttributesImplApi26.a, 1);
        gdfVar.j(audioAttributesImplApi26.b, 2);
    }
}
