// default package

import android.location.Location;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class n77 implements mga {
    public final /* synthetic */ w77 a;

    public n77(w77 w77Var) {
        this.a = w77Var;
    }

    @Override // mga
    public final void g1() {
        this.a.Q();
    }

    @Override // mga
    public final void q1(Location location) {
        w77 w77Var = this.a;
        TLRPC.User user = w77Var.x0;
        if (user == null || !user.bot_inline_geo) {
            return;
        }
        w77Var.A0 = location;
        w77Var.T(true, user, w77Var.s0, "");
    }
}
