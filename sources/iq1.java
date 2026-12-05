// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class iq1 implements x70 {
    public final /* synthetic */ bw1 a;

    public iq1(bw1 bw1Var) {
        this.a = bw1Var;
    }

    @Override // x70
    public final void dismiss() {
        n8 n8Var = this.a.i9;
        if (n8Var != null) {
            n8Var.dismiss();
        }
    }

    @Override // x70
    public final void x(int i, int i2) {
        bw1 bw1Var = this.a;
        bw1Var.getMessagesController().W4(i, bw1Var.l6);
        if (bw1Var.t8 == null && bw1Var.s8 == null) {
            return;
        }
        bw1Var.i6();
        UndoView undoView = bw1Var.N3;
        if (undoView == null) {
            return;
        }
        long j = bw1Var.l6;
        TLRPC.User user = bw1Var.f;
        TLRPC.UserFull userFull = bw1Var.t8;
        undoView.k(j, i2, user, Integer.valueOf(userFull != null ? userFull.ttl_period : bw1Var.s8.ttl_period), null, null);
    }

    @Override // x70
    public final void L() {
    }
}
