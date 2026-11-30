// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ki8 {
    public static final ki8 c;
    public final String a;
    public final ji8 b;

    static {
        new ki8("");
        c = new ki8("preload");
    }

    public ki8(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new ji8() : null;
    }

    public final synchronized LogSessionId a() {
        ji8 ji8Var;
        ji8Var = this.b;
        ji8Var.getClass();
        return ji8Var.a;
    }
}
