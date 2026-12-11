// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rq1 implements h80 {
    public final /* synthetic */ hw1 a;

    public rq1(hw1 hw1Var) {
        this.a = hw1Var;
    }

    @Override // h80
    public final void dismiss() {
        o8 o8Var = this.a.i9;
        if (o8Var != null) {
            o8Var.dismiss();
        }
    }

    @Override // h80
    public final void p(int i, int i2) {
        hw1 hw1Var = this.a;
        hw1Var.getMessagesController().W4(i, hw1Var.l6);
        if (hw1Var.t8 == null && hw1Var.s8 == null) {
            return;
        }
        hw1Var.j6();
        UndoView undoView = hw1Var.N3;
        if (undoView == null) {
            return;
        }
        long j = hw1Var.l6;
        TLRPC.User user = hw1Var.f;
        TLRPC.UserFull userFull = hw1Var.t8;
        undoView.k(j, i2, user, Integer.valueOf(userFull != null ? userFull.ttl_period : hw1Var.s8.ttl_period), null, null);
    }

    @Override // h80
    public final void v() {
    }
}
