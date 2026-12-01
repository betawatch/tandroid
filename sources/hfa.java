// default package

import android.media.session.MediaSession;
import android.os.Bundle;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class hfa {
    public static final String b;
    public static final String c;
    public final ifa a;

    static {
        kw6.a("media3.session");
        String str = jhc.a;
        b = "0";
        c = "1";
    }

    public hfa(int i, String str, w27 w27Var, Bundle bundle, MediaSession.Token token) {
        this.a = new ifa(i, str, w27Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hfa) {
            return this.a.equals(((hfa) obj).a);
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
