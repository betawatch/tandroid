// default package

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class az6 {
    public String a;
    public Uri b;
    public final bz6 c = new bz6();
    public final ez6 d = new ez6();
    public final List e = Collections.EMPTY_LIST;
    public final bv5 f;
    public final long g;
    public final gz6 h;
    public jz6 i;

    public az6() {
        zu5 zu5Var = bv5.b;
        this.f = li9.e;
        this.h = new gz6();
        this.i = jz6.d;
        this.g = -9223372036854775807L;
    }

    public final nz6 a() {
        iz6 iz6Var;
        ez6 ez6Var = this.d;
        o7f.p(ez6Var.b == null || ez6Var.a != null);
        Uri uri = this.b;
        if (uri != null) {
            iz6Var = new iz6(uri, null, ez6Var.a != null ? new fz6(ez6Var) : null, null, this.e, null, this.f, this.g);
        } else {
            iz6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        bz6 bz6Var = this.c;
        bz6Var.getClass();
        dz6 dz6Var = new dz6(bz6Var);
        gz6 gz6Var = this.h;
        gz6Var.getClass();
        return new nz6(str2, dz6Var, iz6Var, new hz6(gz6Var), vz6.M, this.i);
    }
}
