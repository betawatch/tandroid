// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mq8 {
    public static final mq8 c;
    public final String a;
    public final lq8 b;

    static {
        new mq8("");
        c = new mq8("preload");
    }

    public mq8(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new lq8() : null;
    }

    public final synchronized LogSessionId a() {
        lq8 lq8Var;
        lq8Var = this.b;
        lq8Var.getClass();
        return lq8Var.a;
    }
}
