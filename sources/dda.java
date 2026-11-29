// default package

import android.media.session.MediaSession;
import android.os.Bundle;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class dda {
    public static final String b;
    public static final String c;
    public final eda a;

    static {
        ev6.a("media3.session");
        String str = ifc.a;
        b = "0";
        c = "1";
    }

    public dda(int i, String str, p17 p17Var, Bundle bundle, MediaSession.Token token) {
        this.a = new eda(i, str, p17Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dda) {
            return this.a.equals(((dda) obj).a);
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
