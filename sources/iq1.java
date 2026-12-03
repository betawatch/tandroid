// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class iq1 implements w70 {
    public final /* synthetic */ bw1 a;

    public iq1(bw1 bw1Var) {
        this.a = bw1Var;
    }

    @Override // w70
    public final void N(int i, int i2) {
        bw1 bw1Var = this.a;
        bw1Var.getMessagesController().U4(i, bw1Var.l6);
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

    @Override // w70
    public final void dismiss() {
        m8 m8Var = this.a.i9;
        if (m8Var != null) {
            m8Var.dismiss();
        }
    }

    @Override // w70
    public final void Q() {
    }
}
