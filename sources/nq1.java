// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class nq1 implements i80 {
    public final /* synthetic */ zv1 a;

    public nq1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override // i80
    public final void dismiss() {
        o8 o8Var = this.a.k9;
        if (o8Var != null) {
            o8Var.dismiss();
        }
    }

    @Override // i80
    public final void j(int i, int i2) {
        zv1 zv1Var = this.a;
        zv1Var.getMessagesController().Y4(i, zv1Var.m6);
        if (zv1Var.v8 == null && zv1Var.u8 == null) {
            return;
        }
        zv1Var.h6();
        UndoView undoView = zv1Var.O3;
        if (undoView == null) {
            return;
        }
        long j = zv1Var.m6;
        TLRPC.User user = zv1Var.f;
        TLRPC.UserFull userFull = zv1Var.v8;
        undoView.k(j, i2, user, Integer.valueOf(userFull != null ? userFull.ttl_period : zv1Var.u8.ttl_period), null, null);
    }

    @Override // i80
    public final void I() {
    }
}
