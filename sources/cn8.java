// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cn8 {
    public static final cn8 c;
    public final String a;
    public final bn8 b;

    static {
        new cn8("");
        c = new cn8("preload");
    }

    public cn8(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new bn8() : null;
    }

    public final synchronized LogSessionId a() {
        bn8 bn8Var;
        bn8Var = this.b;
        bn8Var.getClass();
        return bn8Var.a;
    }
}
