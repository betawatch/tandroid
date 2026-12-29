// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class kr6 implements sg9, re {
    public final /* synthetic */ sr6 a;

    public /* synthetic */ kr6(sr6 sr6Var) {
        this.a = sr6Var;
    }

    @Override // sg9
    public final boolean f(int i, View view) {
        sr6 sr6Var = this.a;
        if ((i < sr6Var.H || i >= sr6Var.I) && (i < sr6Var.L || i >= sr6Var.M)) {
            return false;
        }
        ((rr6) view).y.callOnClick();
        try {
            view.performHapticFeedback(0, 2);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        jzd jzdVar = new jzd();
        sr6 sr6Var = this.a;
        jzdVar.peer = sr6Var.getMessagesController().n1(-sr6Var.n);
        long j = sr6Var.f;
        if (j == sr6Var.getUserConfig().e()) {
            jzdVar.admin_id = sr6Var.getMessagesController().u1(sr6Var.getUserConfig().f());
        } else {
            jzdVar.admin_id = sr6Var.getMessagesController().s1(j);
        }
        sr6Var.g0 = true;
        sr6Var.getConnectionsManager().sendRequest(jzdVar, new gr6(sr6Var, (byte) 0));
    }
}
