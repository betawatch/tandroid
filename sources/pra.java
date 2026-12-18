// default package

import android.media.session.MediaSession;
import android.os.Bundle;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pra {
    public static final String b;
    public static final String c;
    public final qra a;

    static {
        h57.a("media3.session");
        String str = ovc.a;
        b = "0";
        c = "1";
    }

    public pra(int i, String str, pb7 pb7Var, Bundle bundle, MediaSession.Token token) {
        this.a = new qra(i, str, pb7Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pra) {
            return this.a.equals(((pra) obj).a);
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
