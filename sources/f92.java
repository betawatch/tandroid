// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class f92 implements z70 {
    public final /* synthetic */ m8[] a;
    public final /* synthetic */ i92 b;

    public f92(i92 i92Var, m8[] m8VarArr) {
        this.b = i92Var;
        this.a = m8VarArr;
    }

    @Override // z70
    public final void D(int i, int i2) {
        zv1 zv1Var = this.b.H;
        if (zv1Var != null) {
            zv1Var.getMessagesController().W4(i, zv1Var.a());
            TLRPC.ChatFull chatFull = zv1Var.r8;
            TLRPC.UserFull userFull = zv1Var.s8;
            if (userFull == null && chatFull == null) {
                return;
            }
            zv1Var.i6();
            UndoView undoView = zv1Var.N3;
            if (undoView != null) {
                undoView.k(zv1Var.a(), i2, zv1Var.i(), Integer.valueOf(userFull != null ? userFull.ttl_period : chatFull.ttl_period), null, null);
            }
        }
    }

    @Override // z70
    public final void dismiss() {
        m8 m8Var = this.a[0];
        if (m8Var != null) {
            m8Var.dismiss();
        }
    }

    @Override // z70
    public final void G() {
    }
}
