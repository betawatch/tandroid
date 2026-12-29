// default package

import android.media.session.MediaSession;
import android.os.Bundle;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class kka {
    public static final String b;
    public static final String c;
    public final lka a;

    static {
        v07.a("media3.session");
        String str = lbf.a;
        b = "0";
        c = "1";
    }

    public kka(int i, String str, f77 f77Var, Bundle bundle, MediaSession.Token token) {
        this.a = new lka(i, str, f77Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kka) {
            return this.a.equals(((kka) obj).a);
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
