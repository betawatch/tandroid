// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pq1 implements i80 {
    public final /* synthetic */ gw1 a;

    public pq1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override // i80
    public final void dismiss() {
        o8 o8Var = this.a.i9;
        if (o8Var != null) {
            o8Var.dismiss();
        }
    }

    @Override // i80
    public final void v(int i, int i2) {
        gw1 gw1Var = this.a;
        gw1Var.getMessagesController().W4(i, gw1Var.l6);
        if (gw1Var.t8 == null && gw1Var.s8 == null) {
            return;
        }
        gw1Var.h6();
        UndoView undoView = gw1Var.N3;
        if (undoView == null) {
            return;
        }
        long j = gw1Var.l6;
        TLRPC.User user = gw1Var.f;
        TLRPC.UserFull userFull = gw1Var.t8;
        undoView.k(j, i2, user, Integer.valueOf(userFull != null ? userFull.ttl_period : gw1Var.s8.ttl_period), null, null);
    }

    @Override // i80
    public final void w() {
    }
}
