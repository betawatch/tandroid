// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class oq1 implements c80 {
    public final /* synthetic */ gw1 a;

    public oq1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override // c80
    public final void dismiss() {
        o8 o8Var = this.a.i9;
        if (o8Var != null) {
            o8Var.dismiss();
        }
    }

    @Override // c80
    public final void p(int i, int i2) {
        gw1 gw1Var = this.a;
        gw1Var.getMessagesController().W4(i, gw1Var.l6);
        if (gw1Var.t8 == null && gw1Var.s8 == null) {
            return;
        }
        gw1Var.i6();
        UndoView undoView = gw1Var.N3;
        if (undoView == null) {
            return;
        }
        long j = gw1Var.l6;
        TLRPC.User user = gw1Var.f;
        TLRPC.UserFull userFull = gw1Var.t8;
        undoView.k(j, i2, user, Integer.valueOf(userFull != null ? userFull.ttl_period : gw1Var.s8.ttl_period), null, null);
    }

    @Override // c80
    public final void x() {
    }
}
