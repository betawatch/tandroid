// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
