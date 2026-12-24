// default package

import android.media.session.MediaSession;
import android.os.Bundle;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class qla {
    public static final String b;
    public static final String c;
    public final rla a;

    static {
        q07.a("media3.session");
        String str = spc.a;
        b = "0";
        c = "1";
    }

    public qla(int i, String str, c77 c77Var, Bundle bundle, MediaSession.Token token) {
        this.a = new rla(i, str, c77Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qla) {
            return this.a.equals(((qla) obj).a);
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
