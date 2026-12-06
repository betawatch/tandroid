// default package

import android.media.session.MediaSession;
import android.os.Bundle;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class pha {
    public static final String b;
    public static final String c;
    public final qha a;

    static {
        ux6.a("media3.session");
        String str = dkc.a;
        b = "0";
        c = "1";
    }

    public pha(int i, String str, g47 g47Var, Bundle bundle, MediaSession.Token token) {
        this.a = new qha(i, str, g47Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pha) {
            return this.a.equals(((pha) obj).a);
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
