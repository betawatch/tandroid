// default package

import android.media.session.MediaSession;
import android.os.Bundle;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qia {
    public static final String b;
    public static final String c;
    public final ria a;

    static {
        oz6.a("media3.session");
        String str = t7f.a;
        b = "0";
        c = "1";
    }

    public qia(int i, String str, x57 x57Var, Bundle bundle, MediaSession.Token token) {
        this.a = new ria(i, str, x57Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qia) {
            return this.a.equals(((qia) obj).a);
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
