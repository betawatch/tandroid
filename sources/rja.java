// default package

import android.media.session.MediaSession;
import android.os.Bundle;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class rja {
    public static final String b;
    public static final String c;
    public final sja a;

    static {
        mz6.a("media3.session");
        String str = pmc.a;
        b = "0";
        c = "1";
    }

    public rja(int i, String str, x57 x57Var, Bundle bundle, MediaSession.Token token) {
        this.a = new sja(i, str, x57Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rja) {
            return this.a.equals(((rja) obj).a);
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
