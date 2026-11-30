package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(pgc pgcVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) pgcVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = pgcVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, pgc pgcVar) {
        pgcVar.getClass();
        pgcVar.k(audioAttributesImplApi26.a, 1);
        pgcVar.j(audioAttributesImplApi26.b, 2);
    }
}
