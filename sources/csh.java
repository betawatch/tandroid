// default package

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class csh {
    public static v63 a(pc9 pc9Var, String str, z39 z39Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = yei.d(str, z39Var.c);
        long j = z39Var.a;
        long j2 = z39Var.b;
        String a = pc9Var.a();
        if (a == null) {
            a = yei.d(((pi0) pc9Var.b.get(0)).a, z39Var.c).toString();
        }
        String str2 = a;
        d7i.l(d, "The uri must be set.");
        return new v63(d, 1, null, ia9.h, j, j2, str2, i);
    }
}
