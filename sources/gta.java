// default package

import android.media.session.MediaSession;
import android.os.Bundle;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class gta {
    public static final String b;
    public static final String c;
    public final hta a;

    static {
        t67.a("media3.session");
        String str = ayc.a;
        b = "0";
        c = "1";
    }

    public gta(int i, String str, cd7 cd7Var, Bundle bundle, MediaSession.Token token) {
        this.a = new hta(i, str, cd7Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gta) {
            return this.a.equals(((gta) obj).a);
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
