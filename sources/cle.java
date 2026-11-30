// default package

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class cle {
    public static z73 a(lf9 lf9Var, String str, b69 b69Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = w6f.d(str, b69Var.c);
        long j = b69Var.a;
        long j2 = b69Var.b;
        String a = lf9Var.a();
        if (a == null) {
            a = w6f.d(((xg0) lf9Var.b.get(0)).a, b69Var.c).toString();
        }
        String str2 = a;
        u0f.l(d, "The uri must be set.");
        return new z73(d, 1, null, dd9.h, j, j2, str2, i);
    }
}
