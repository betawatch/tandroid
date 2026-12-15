// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fp8 {
    public static final fp8 c;
    public final String a;
    public final ep8 b;

    static {
        new fp8("");
        c = new fp8("preload");
    }

    public fp8(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new ep8() : null;
    }

    public final synchronized LogSessionId a() {
        ep8 ep8Var;
        ep8Var = this.b;
        ep8Var.getClass();
        return ep8Var.a;
    }
}
