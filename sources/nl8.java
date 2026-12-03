// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class nl8 {
    public static final nl8 c;
    public final String a;
    public final ml8 b;

    static {
        new nl8("");
        c = new nl8("preload");
    }

    public nl8(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new ml8() : null;
    }

    public final synchronized LogSessionId a() {
        ml8 ml8Var;
        ml8Var = this.b;
        ml8Var.getClass();
        return ml8Var.a;
    }
}
