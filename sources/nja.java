// default package

import android.media.session.MediaSession;
import android.os.Bundle;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class nja {
    public static final String b;
    public static final String c;
    public final oja a;

    static {
        iz6.a("media3.session");
        String str = gmc.a;
        b = "0";
        c = "1";
    }

    public nja(int i, String str, t57 t57Var, Bundle bundle, MediaSession.Token token) {
        this.a = new oja(i, str, t57Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nja) {
            return this.a.equals(((nja) obj).a);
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
