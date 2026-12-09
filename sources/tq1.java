// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class tq1 implements h80 {
    public final /* synthetic */ kw1 a;

    public tq1(kw1 kw1Var) {
        this.a = kw1Var;
    }

    @Override // h80
    public final void dismiss() {
        o8 o8Var = this.a.i9;
        if (o8Var != null) {
            o8Var.dismiss();
        }
    }

    @Override // h80
    public final void l(int i, int i2) {
        kw1 kw1Var = this.a;
        kw1Var.getMessagesController().W4(i, kw1Var.l6);
        if (kw1Var.t8 == null && kw1Var.s8 == null) {
            return;
        }
        kw1Var.i6();
        UndoView undoView = kw1Var.N3;
        if (undoView == null) {
            return;
        }
        long j = kw1Var.l6;
        TLRPC.User user = kw1Var.f;
        TLRPC.UserFull userFull = kw1Var.t8;
        undoView.k(j, i2, user, Integer.valueOf(userFull != null ? userFull.ttl_period : kw1Var.s8.ttl_period), null, null);
    }

    @Override // h80
    public final void B() {
    }
}
