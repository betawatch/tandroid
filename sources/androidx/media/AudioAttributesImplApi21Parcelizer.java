package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(pgc pgcVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) pgcVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = pgcVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, pgc pgcVar) {
        pgcVar.getClass();
        pgcVar.k(audioAttributesImplApi21.a, 1);
        pgcVar.j(audioAttributesImplApi21.b, 2);
    }
}
