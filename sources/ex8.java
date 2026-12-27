// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ex8 {
    public static final ex8 c;
    public final String a;
    public final dx8 b;

    static {
        new ex8("");
        c = new ex8("preload");
    }

    public ex8(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new dx8() : null;
    }

    public final synchronized LogSessionId a() {
        dx8 dx8Var;
        dx8Var = this.b;
        dx8Var.getClass();
        return dx8Var.a;
    }
}
