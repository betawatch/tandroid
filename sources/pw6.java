// default package

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class pw6 {
    public String a;
    public Uri b;
    public final qw6 c = new qw6();
    public final tw6 d = new tw6();
    public final List e = Collections.EMPTY_LIST;
    public final js5 f;
    public final long g;
    public final vw6 h;
    public yw6 i;

    public pw6() {
        hs5 hs5Var = js5.b;
        this.f = te9.e;
        this.h = new vw6();
        this.i = yw6.d;
        this.g = -9223372036854775807L;
    }

    public final cx6 a() {
        xw6 xw6Var;
        tw6 tw6Var = this.d;
        w2f.p(tw6Var.b == null || tw6Var.a != null);
        Uri uri = this.b;
        if (uri != null) {
            xw6Var = new xw6(uri, null, tw6Var.a != null ? new uw6(tw6Var) : null, null, this.e, null, this.f, this.g);
        } else {
            xw6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        qw6 qw6Var = this.c;
        qw6Var.getClass();
        sw6 sw6Var = new sw6(qw6Var);
        vw6 vw6Var = this.h;
        vw6Var.getClass();
        return new cx6(str2, sw6Var, xw6Var, new ww6(vw6Var), kx6.M, this.i);
    }
}
