// default package

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qu6 {
    public String a;
    public Uri b;
    public final ru6 c = new ru6();
    public final uu6 d = new uu6();
    public final List e = Collections.EMPTY_LIST;
    public final kq5 f;
    public final long g;
    public final wu6 h;
    public zu6 i;

    public qu6() {
        iq5 iq5Var = kq5.b;
        this.f = bc9.e;
        this.h = new wu6();
        this.i = zu6.d;
        this.g = -9223372036854775807L;
    }

    public final dv6 a() {
        yu6 yu6Var;
        uu6 uu6Var = this.d;
        kze.p(uu6Var.b == null || uu6Var.a != null);
        Uri uri = this.b;
        if (uri != null) {
            yu6Var = new yu6(uri, null, uu6Var.a != null ? new vu6(uu6Var) : null, null, this.e, null, this.f, this.g);
        } else {
            yu6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        ru6 ru6Var = this.c;
        ru6Var.getClass();
        tu6 tu6Var = new tu6(ru6Var);
        wu6 wu6Var = this.h;
        wu6Var.getClass();
        return new dv6(str2, tu6Var, yu6Var, new xu6(wu6Var), lv6.M, this.i);
    }
}
