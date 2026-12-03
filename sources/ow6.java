// default package

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ow6 {
    public String a;
    public Uri b;
    public final pw6 c = new pw6();
    public final sw6 d = new sw6();
    public final List e = Collections.EMPTY_LIST;
    public final is5 f;
    public final long g;
    public final uw6 h;
    public xw6 i;

    public ow6() {
        gs5 gs5Var = is5.b;
        this.f = se9.e;
        this.h = new uw6();
        this.i = xw6.d;
        this.g = -9223372036854775807L;
    }

    public final bx6 a() {
        ww6 ww6Var;
        sw6 sw6Var = this.d;
        v2f.p(sw6Var.b == null || sw6Var.a != null);
        Uri uri = this.b;
        if (uri != null) {
            ww6Var = new ww6(uri, null, sw6Var.a != null ? new tw6(sw6Var) : null, null, this.e, null, this.f, this.g);
        } else {
            ww6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        pw6 pw6Var = this.c;
        pw6Var.getClass();
        rw6 rw6Var = new rw6(pw6Var);
        uw6 uw6Var = this.h;
        uw6Var.getClass();
        return new bx6(str2, rw6Var, ww6Var, new vw6(uw6Var), jx6.M, this.i);
    }
}
