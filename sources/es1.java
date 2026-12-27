// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class es1 implements r90 {
    public final /* synthetic */ qx1 a;

    public es1(qx1 qx1Var) {
        this.a = qx1Var;
    }

    @Override // r90
    public final void dismiss() {
        o8 o8Var = this.a.p9;
        if (o8Var != null) {
            o8Var.dismiss();
        }
    }

    @Override // r90
    public final void o(int i, int i2) {
        qx1 qx1Var = this.a;
        qx1Var.getMessagesController().c5(i, qx1Var.q6);
        if (qx1Var.z8 == null && qx1Var.y8 == null) {
            return;
        }
        qx1Var.o6();
        UndoView undoView = qx1Var.R3;
        if (undoView == null) {
            return;
        }
        long j = qx1Var.q6;
        TLRPC.User user = qx1Var.f;
        TLRPC.UserFull userFull = qx1Var.z8;
        undoView.k(j, i2, user, Integer.valueOf(userFull != null ? userFull.ttl_period : qx1Var.y8.ttl_period), null, null);
    }

    @Override // r90
    public final void r() {
    }
}
