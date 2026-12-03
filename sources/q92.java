// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class q92 implements w70 {
    public final /* synthetic */ m8[] a;
    public final /* synthetic */ t92 b;

    public q92(t92 t92Var, m8[] m8VarArr) {
        this.b = t92Var;
        this.a = m8VarArr;
    }

    @Override // w70
    public final void N(int i, int i2) {
        bw1 bw1Var = this.b.H;
        if (bw1Var != null) {
            bw1Var.getMessagesController().U4(i, bw1Var.a());
            TLRPC.ChatFull chatFull = bw1Var.s8;
            TLRPC.UserFull userFull = bw1Var.t8;
            if (userFull == null && chatFull == null) {
                return;
            }
            bw1Var.i6();
            UndoView undoView = bw1Var.N3;
            if (undoView != null) {
                undoView.k(bw1Var.a(), i2, bw1Var.i(), Integer.valueOf(userFull != null ? userFull.ttl_period : chatFull.ttl_period), null, null);
            }
        }
    }

    @Override // w70
    public final void dismiss() {
        m8 m8Var = this.a[0];
        if (m8Var != null) {
            m8Var.dismiss();
        }
    }

    @Override // w70
    public final void Q() {
    }
}
