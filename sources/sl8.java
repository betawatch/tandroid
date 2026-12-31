// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sl8 {
    public static final sl8 c;
    public final String a;
    public final rl8 b;

    static {
        new sl8("");
        c = new sl8("preload");
    }

    public sl8(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new rl8() : null;
    }

    public final synchronized LogSessionId a() {
        rl8 rl8Var;
        rl8Var = this.b;
        rl8Var.getClass();
        return rl8Var.a;
    }
}
