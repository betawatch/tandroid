// default package

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class uy6 {
    public String a;
    public Uri b;
    public final vy6 c = new vy6();
    public final yy6 d = new yy6();
    public final List e = Collections.EMPTY_LIST;
    public final wu5 f;
    public final long g;
    public final az6 h;
    public dz6 i;

    public uy6() {
        uu5 uu5Var = wu5.b;
        this.f = fi9.e;
        this.h = new az6();
        this.i = dz6.d;
        this.g = -9223372036854775807L;
    }

    public final hz6 a() {
        cz6 cz6Var;
        yy6 yy6Var = this.d;
        a7f.p(yy6Var.b == null || yy6Var.a != null);
        Uri uri = this.b;
        if (uri != null) {
            cz6Var = new cz6(uri, null, yy6Var.a != null ? new zy6(yy6Var) : null, null, this.e, null, this.f, this.g);
        } else {
            cz6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        vy6 vy6Var = this.c;
        vy6Var.getClass();
        xy6 xy6Var = new xy6(vy6Var);
        az6 az6Var = this.h;
        az6Var.getClass();
        return new hz6(str2, xy6Var, cz6Var, new bz6(az6Var), pz6.M, this.i);
    }
}
