// default package

import android.media.session.MediaSession;
import android.os.Bundle;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class p9a {
    public static final String b;
    public static final String c;
    public final q9a a;

    static {
        qu6.a("media3.session");
        String str = ojf.a;
        b = "0";
        c = "1";
    }

    public p9a(int i, String str, a17 a17Var, Bundle bundle, MediaSession.Token token) {
        this.a = new q9a(i, str, a17Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p9a) {
            return this.a.equals(((p9a) obj).a);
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
