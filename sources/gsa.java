// default package

import android.media.session.MediaSession;
import android.os.Bundle;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class gsa {
    public static final String b;
    public static final String c;
    public final hsa a;

    static {
        e67.a("media3.session");
        String str = swc.a;
        b = "0";
        c = "1";
    }

    public gsa(int i, String str, nc7 nc7Var, Bundle bundle, MediaSession.Token token) {
        this.a = new hsa(i, str, nc7Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gsa) {
            return this.a.equals(((gsa) obj).a);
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
