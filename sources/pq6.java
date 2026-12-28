// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pq6 implements af9, re {
    public final /* synthetic */ xq6 a;

    public /* synthetic */ pq6(xq6 xq6Var) {
        this.a = xq6Var;
    }

    @Override // af9
    public final boolean f(int i, View view) {
        xq6 xq6Var = this.a;
        if ((i < xq6Var.H || i >= xq6Var.I) && (i < xq6Var.L || i >= xq6Var.M)) {
            return false;
        }
        ((wq6) view).y.callOnClick();
        try {
            view.performHapticFeedback(0, 2);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        owd owdVar = new owd();
        xq6 xq6Var = this.a;
        owdVar.peer = xq6Var.getMessagesController().n1(-xq6Var.n);
        long j = xq6Var.f;
        if (j == xq6Var.getUserConfig().e()) {
            owdVar.admin_id = xq6Var.getMessagesController().u1(xq6Var.getUserConfig().f());
        } else {
            owdVar.admin_id = xq6Var.getMessagesController().s1(j);
        }
        xq6Var.g0 = true;
        xq6Var.getConnectionsManager().sendRequest(owdVar, new lq6(xq6Var, (byte) 0));
    }
}
