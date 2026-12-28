// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class uo8 {
    public static final uo8 c;
    public final String a;
    public final to8 b;

    static {
        new uo8("");
        c = new uo8("preload");
    }

    public uo8(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new to8() : null;
    }

    public final synchronized LogSessionId a() {
        to8 to8Var;
        to8Var = this.b;
        to8Var.getClass();
        return to8Var.a;
    }
}
