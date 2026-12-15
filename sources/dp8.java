// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class dp8 {
    public static final dp8 c;
    public final String a;
    public final cp8 b;

    static {
        new dp8("");
        c = new dp8("preload");
    }

    public dp8(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new cp8() : null;
    }

    public final synchronized LogSessionId a() {
        cp8 cp8Var;
        cp8Var = this.b;
        cp8Var.getClass();
        return cp8Var.a;
    }
}
