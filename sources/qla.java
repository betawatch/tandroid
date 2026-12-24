// default package

import android.media.session.MediaSession;
import android.os.Bundle;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
