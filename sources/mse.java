// default package

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class mse {
    public static ia3 a(wk9 wk9Var, String str, qb9 qb9Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = qdf.d(str, qb9Var.c);
        long j = qb9Var.a;
        long j2 = qb9Var.b;
        String a = wk9Var.a();
        if (a == null) {
            a = qdf.d(((gi0) wk9Var.b.get(0)).a, qb9Var.c).toString();
        }
        String str2 = a;
        m7f.l(d, "The uri must be set.");
        return new ia3(d, 1, null, oi9.h, j, j2, str2, i);
    }
}
