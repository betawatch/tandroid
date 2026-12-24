// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class jx8 {
    public static final jx8 c;
    public final String a;
    public final ix8 b;

    static {
        new jx8("");
        c = new jx8("preload");
    }

    public jx8(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new ix8() : null;
    }

    public final synchronized LogSessionId a() {
        ix8 ix8Var;
        ix8Var = this.b;
        ix8Var.getClass();
        return ix8Var.a;
    }
}
