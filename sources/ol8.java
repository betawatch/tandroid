// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ol8 {
    public static final ol8 c;
    public final String a;
    public final nl8 b;

    static {
        new ol8("");
        c = new ol8("preload");
    }

    public ol8(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new nl8() : null;
    }

    public final synchronized LogSessionId a() {
        nl8 nl8Var;
        nl8Var = this.b;
        nl8Var.getClass();
        return nl8Var.a;
    }
}
