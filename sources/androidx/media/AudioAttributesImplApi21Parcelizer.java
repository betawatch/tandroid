package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(gdf gdfVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) gdfVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = gdfVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, gdf gdfVar) {
        gdfVar.getClass();
        gdfVar.k(audioAttributesImplApi21.a, 1);
        gdfVar.j(audioAttributesImplApi21.b, 2);
    }
}
