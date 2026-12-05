// default package

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ax6 {
    public String a;
    public Uri b;
    public final bx6 c = new bx6();
    public final ex6 d = new ex6();
    public final List e = Collections.EMPTY_LIST;
    public final rs5 f;
    public final long g;
    public final gx6 h;
    public jx6 i;

    public ax6() {
        ps5 ps5Var = rs5.b;
        this.f = yf9.e;
        this.h = new gx6();
        this.i = jx6.d;
        this.g = -9223372036854775807L;
    }

    public final nx6 a() {
        ix6 ix6Var;
        ex6 ex6Var = this.d;
        q4f.p(ex6Var.b == null || ex6Var.a != null);
        Uri uri = this.b;
        if (uri != null) {
            ix6Var = new ix6(uri, null, ex6Var.a != null ? new fx6(ex6Var) : null, null, this.e, null, this.f, this.g);
        } else {
            ix6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        bx6 bx6Var = this.c;
        bx6Var.getClass();
        dx6 dx6Var = new dx6(bx6Var);
        gx6 gx6Var = this.h;
        gx6Var.getClass();
        return new nx6(str2, dx6Var, ix6Var, new hx6(gx6Var), vx6.M, this.i);
    }
}
