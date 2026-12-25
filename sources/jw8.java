// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class jw8 {
    public static final jw8 c;
    public final String a;
    public final iw8 b;

    static {
        new jw8("");
        c = new jw8("preload");
    }

    public jw8(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new iw8() : null;
    }

    public final synchronized LogSessionId a() {
        iw8 iw8Var;
        iw8Var = this.b;
        iw8Var.getClass();
        return iw8Var.a;
    }
}
