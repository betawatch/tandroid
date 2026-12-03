// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class jq1 implements x70 {
    public final /* synthetic */ cw1 a;

    public jq1(cw1 cw1Var) {
        this.a = cw1Var;
    }

    @Override // x70
    public final void N(int i, int i2) {
        cw1 cw1Var = this.a;
        cw1Var.getMessagesController().W4(i, cw1Var.l6);
        if (cw1Var.t8 == null && cw1Var.s8 == null) {
            return;
        }
        cw1Var.i6();
        UndoView undoView = cw1Var.N3;
        if (undoView == null) {
            return;
        }
        long j = cw1Var.l6;
        TLRPC.User user = cw1Var.f;
        TLRPC.UserFull userFull = cw1Var.t8;
        undoView.k(j, i2, user, Integer.valueOf(userFull != null ? userFull.ttl_period : cw1Var.s8.ttl_period), null, null);
    }

    @Override // x70
    public final void dismiss() {
        m8 m8Var = this.a.i9;
        if (m8Var != null) {
            m8Var.dismiss();
        }
    }

    @Override // x70
    public final void Q() {
    }
}
