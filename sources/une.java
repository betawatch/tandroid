// default package

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class une {
    public static n93 a(fh9 fh9Var, String str, x79 x79Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = z8f.d(str, x79Var.c);
        long j = x79Var.a;
        long j2 = x79Var.b;
        String a = fh9Var.a();
        if (a == null) {
            a = z8f.d(((vh0) fh9Var.b.get(0)).a, x79Var.c).toString();
        }
        String str2 = a;
        v2f.l(d, "The uri must be set.");
        return new n93(d, 1, null, ye9.h, j, j2, str2, i);
    }
}
