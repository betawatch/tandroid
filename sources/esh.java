// default package

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class esh {
    public static z73 a(ig9 ig9Var, String str, n79 n79Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = eei.d(str, n79Var.c);
        long j = n79Var.a;
        long j2 = n79Var.b;
        String b = ig9Var.b();
        if (b == null) {
            b = eei.d(((qi0) ig9Var.b.get(0)).a, n79Var.c).toString();
        }
        String str2 = b;
        a7i.l(d, "The uri must be set.");
        return new z73(d, 1, null, be9.h, j, j2, str2, i);
    }
}
