// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ew8 {
    public static final ew8 c;
    public final String a;
    public final dw8 b;

    static {
        new ew8("");
        c = new ew8("preload");
    }

    public ew8(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new dw8() : null;
    }

    public final synchronized LogSessionId a() {
        dw8 dw8Var;
        dw8Var = this.b;
        dw8Var.getClass();
        return dw8Var.a;
    }
}
