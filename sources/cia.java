// default package

import android.media.session.MediaSession;
import android.os.Bundle;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class cia {
    public static final String b;
    public static final String c;
    public final dia a;

    static {
        ny6.a("media3.session");
        String str = nkc.a;
        b = "0";
        c = "1";
    }

    public cia(int i, String str, y47 y47Var, Bundle bundle, MediaSession.Token token) {
        this.a = new dia(i, str, y47Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cia) {
            return this.a.equals(((cia) obj).a);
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
