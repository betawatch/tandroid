// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class sj8 {
    public static final sj8 c;
    public final String a;
    public final rj8 b;

    static {
        new sj8("");
        c = new sj8("preload");
    }

    public sj8(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new rj8() : null;
    }

    public final synchronized LogSessionId a() {
        rj8 rj8Var;
        rj8Var = this.b;
        rj8Var.getClass();
        return rj8Var.a;
    }
}
