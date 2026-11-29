// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hq1 implements z70 {
    public final /* synthetic */ zv1 a;

    public hq1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override // z70
    public final void D(int i, int i2) {
        zv1 zv1Var = this.a;
        zv1Var.getMessagesController().W4(i, zv1Var.l6);
        if (zv1Var.s8 == null && zv1Var.r8 == null) {
            return;
        }
        zv1Var.i6();
        UndoView undoView = zv1Var.N3;
        if (undoView == null) {
            return;
        }
        long j = zv1Var.l6;
        TLRPC.User user = zv1Var.f;
        TLRPC.UserFull userFull = zv1Var.s8;
        undoView.k(j, i2, user, Integer.valueOf(userFull != null ? userFull.ttl_period : zv1Var.r8.ttl_period), null, null);
    }

    @Override // z70
    public final void dismiss() {
        m8 m8Var = this.a.h9;
        if (m8Var != null) {
            m8Var.dismiss();
        }
    }

    @Override // z70
    public final void G() {
    }
}
