// default package

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class c07 {
    public String a;
    public Uri b;
    public final d07 c = new d07();
    public final g07 d = new g07();
    public final List e = Collections.EMPTY_LIST;
    public final lv5 f;
    public final long g;
    public final i07 h;
    public l07 i;

    public c07() {
        jv5 jv5Var = lv5.b;
        this.f = gk9.e;
        this.h = new i07();
        this.i = l07.d;
        this.g = -9223372036854775807L;
    }

    public final p07 a() {
        k07 k07Var;
        g07 g07Var = this.d;
        vaf.p(g07Var.b == null || g07Var.a != null);
        Uri uri = this.b;
        if (uri != null) {
            k07Var = new k07(uri, null, g07Var.a != null ? new h07(g07Var) : null, null, this.e, null, this.f, this.g);
        } else {
            k07Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        d07 d07Var = this.c;
        d07Var.getClass();
        f07 f07Var = new f07(d07Var);
        i07 i07Var = this.h;
        i07Var.getClass();
        return new p07(str2, f07Var, k07Var, new j07(i07Var), x07.M, this.i);
    }
}
