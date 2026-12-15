// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class cp8 {
    public static final cp8 c;
    public final String a;
    public final bp8 b;

    static {
        new cp8("");
        c = new cp8("preload");
    }

    public cp8(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new bp8() : null;
    }

    public final synchronized LogSessionId a() {
        bp8 bp8Var;
        bp8Var = this.b;
        bp8Var.getClass();
        return bp8Var.a;
    }
}
