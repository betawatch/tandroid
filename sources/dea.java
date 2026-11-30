// default package

import android.media.session.MediaSession;
import android.os.Bundle;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class dea {
    public static final String b;
    public static final String c;
    public final eea a;

    static {
        mv6.a("media3.session");
        String str = egc.a;
        b = "0";
        c = "1";
    }

    public dea(int i, String str, x17 x17Var, Bundle bundle, MediaSession.Token token) {
        this.a = new eea(i, str, x17Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dea) {
            return this.a.equals(((dea) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
