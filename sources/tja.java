// default package

import android.media.session.MediaSession;
import android.os.Bundle;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class tja {
    public static final String b;
    public static final String c;
    public final uja a;

    static {
        oz6.a("media3.session");
        String str = smc.a;
        b = "0";
        c = "1";
    }

    public tja(int i, String str, z57 z57Var, Bundle bundle, MediaSession.Token token) {
        this.a = new uja(i, str, z57Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tja) {
            return this.a.equals(((tja) obj).a);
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
