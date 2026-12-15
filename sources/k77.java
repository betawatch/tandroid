// default package

import android.location.Location;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class k77 implements jga {
    public final /* synthetic */ t77 a;

    public k77(t77 t77Var) {
        this.a = t77Var;
    }

    @Override // jga
    public final void g1() {
        this.a.Q();
    }

    @Override // jga
    public final void q1(Location location) {
        t77 t77Var = this.a;
        TLRPC.User user = t77Var.x0;
        if (user == null || !user.bot_inline_geo) {
            return;
        }
        t77Var.A0 = location;
        t77Var.T(true, user, t77Var.s0, "");
    }
}
