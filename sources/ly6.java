// default package

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ly6 {
    public String a;
    public Uri b;
    public final my6 c = new my6();
    public final py6 d = new py6();
    public final List e = Collections.EMPTY_LIST;
    public final cu5 f;
    public final long g;
    public final ry6 h;
    public uy6 i;

    public ly6() {
        au5 au5Var = cu5.b;
        this.f = mh9.e;
        this.h = new ry6();
        this.i = uy6.d;
        this.g = -9223372036854775807L;
    }

    public final yy6 a() {
        ty6 ty6Var;
        py6 py6Var = this.d;
        p5f.p(py6Var.b == null || py6Var.a != null);
        Uri uri = this.b;
        if (uri != null) {
            ty6Var = new ty6(uri, null, py6Var.a != null ? new qy6(py6Var) : null, null, this.e, null, this.f, this.g);
        } else {
            ty6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        my6 my6Var = this.c;
        my6Var.getClass();
        oy6 oy6Var = new oy6(my6Var);
        ry6 ry6Var = this.h;
        ry6Var.getClass();
        return new yy6(str2, oy6Var, ty6Var, new sy6(ry6Var), gz6.M, this.i);
    }
}
