// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jo8 {
    public static final jo8 c;
    public final String a;
    public final io8 b;

    static {
        new jo8("");
        c = new jo8("preload");
    }

    public jo8(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new io8() : null;
    }

    public final synchronized LogSessionId a() {
        io8 io8Var;
        io8Var = this.b;
        io8Var.getClass();
        return io8Var.a;
    }
}
