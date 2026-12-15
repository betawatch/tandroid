// default package

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class ase {
    public static ia3 a(sk9 sk9Var, String str, mb9 mb9Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = edf.d(str, mb9Var.c);
        long j = mb9Var.a;
        long j2 = mb9Var.b;
        String a = sk9Var.a();
        if (a == null) {
            a = edf.d(((gi0) sk9Var.b.get(0)).a, mb9Var.c).toString();
        }
        String str2 = a;
        a7f.l(d, "The uri must be set.");
        return new ia3(d, 1, null, ki9.h, j, j2, str2, i);
    }
}
