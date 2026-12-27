// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fs1 implements r90 {
    public final /* synthetic */ rx1 a;

    public fs1(rx1 rx1Var) {
        this.a = rx1Var;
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
        rx1 rx1Var = this.a;
        rx1Var.getMessagesController().c5(i, rx1Var.q6);
        if (rx1Var.z8 == null && rx1Var.y8 == null) {
            return;
        }
        rx1Var.o6();
        UndoView undoView = rx1Var.R3;
        if (undoView == null) {
            return;
        }
        long j = rx1Var.q6;
        TLRPC.User user = rx1Var.f;
        TLRPC.UserFull userFull = rx1Var.z8;
        undoView.k(j, i2, user, Integer.valueOf(userFull != null ? userFull.ttl_period : rx1Var.y8.ttl_period), null, null);
    }

    @Override // r90
    public final void r() {
    }
}
