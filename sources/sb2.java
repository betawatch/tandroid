// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sb2 implements r90 {
    public final /* synthetic */ o8[] a;
    public final /* synthetic */ vb2 b;

    public sb2(vb2 vb2Var, o8[] o8VarArr) {
        this.b = vb2Var;
        this.a = o8VarArr;
    }

    @Override // r90
    public final void dismiss() {
        o8 o8Var = this.a[0];
        if (o8Var != null) {
            o8Var.dismiss();
        }
    }

    @Override // r90
    public final void o(int i, int i2) {
        qx1 qx1Var = this.b.K;
        if (qx1Var != null) {
            qx1Var.getMessagesController().c5(i, qx1Var.a());
            TLRPC.ChatFull chatFull = qx1Var.y8;
            TLRPC.UserFull userFull = qx1Var.z8;
            if (userFull == null && chatFull == null) {
                return;
            }
            qx1Var.o6();
            UndoView undoView = qx1Var.R3;
            if (undoView != null) {
                undoView.k(qx1Var.a(), i2, qx1Var.j(), Integer.valueOf(userFull != null ? userFull.ttl_period : chatFull.ttl_period), null, null);
            }
        }
    }

    @Override // r90
    public final void r() {
    }
}
