// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ti8 {
    public static final ti8 c;
    public final String a;
    public final si8 b;

    static {
        new ti8("");
        c = new ti8("preload");
    }

    public ti8(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new si8() : null;
    }

    public final synchronized LogSessionId a() {
        si8 si8Var;
        si8Var = this.b;
        si8Var.getClass();
        return si8Var.a;
    }
}
