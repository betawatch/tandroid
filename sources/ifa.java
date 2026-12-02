// default package

import android.media.session.MediaSession;
import android.os.Bundle;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ifa {
    public static final String b;
    public static final String c;
    public final jfa a;

    static {
        jw6.a("media3.session");
        String str = mhc.a;
        b = "0";
        c = "1";
    }

    public ifa(int i, String str, v27 v27Var, Bundle bundle, MediaSession.Token token) {
        this.a = new jfa(i, str, v27Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ifa) {
            return this.a.equals(((ifa) obj).a);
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
