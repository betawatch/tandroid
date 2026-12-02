// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
