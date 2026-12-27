// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tb2 implements r90 {
    public final /* synthetic */ o8[] a;
    public final /* synthetic */ wb2 b;

    public tb2(wb2 wb2Var, o8[] o8VarArr) {
        this.b = wb2Var;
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
        rx1 rx1Var = this.b.K;
        if (rx1Var != null) {
            rx1Var.getMessagesController().c5(i, rx1Var.a());
            TLRPC.ChatFull chatFull = rx1Var.y8;
            TLRPC.UserFull userFull = rx1Var.z8;
            if (userFull == null && chatFull == null) {
                return;
            }
            rx1Var.o6();
            UndoView undoView = rx1Var.R3;
            if (undoView != null) {
                undoView.k(rx1Var.a(), i2, rx1Var.j(), Integer.valueOf(userFull != null ? userFull.ttl_period : chatFull.ttl_period), null, null);
            }
        }
    }

    @Override // r90
    public final void r() {
    }
}
