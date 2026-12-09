// default package

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class iqe {
    public static w93 a(ak9 ak9Var, String str, ua9 ua9Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = tbf.d(str, ua9Var.c);
        long j = ua9Var.a;
        long j2 = ua9Var.b;
        String a = ak9Var.a();
        if (a == null) {
            a = tbf.d(((fi0) ak9Var.b.get(0)).a, ua9Var.c).toString();
        }
        String str2 = a;
        p5f.l(d, "The uri must be set.");
        return new w93(d, 1, null, rh9.h, j, j2, str2, i);
    }
}
