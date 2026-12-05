// default package

import android.media.session.MediaSession;
import android.os.Bundle;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class eha {
    public static final String b;
    public static final String c;
    public final fha a;

    static {
        ox6.a("media3.session");
        String str = wjc.a;
        b = "0";
        c = "1";
    }

    public eha(int i, String str, a47 a47Var, Bundle bundle, MediaSession.Token token) {
        this.a = new fha(i, str, a47Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof eha) {
            return this.a.equals(((eha) obj).a);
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
