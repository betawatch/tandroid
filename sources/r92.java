// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class r92 implements x70 {
    public final /* synthetic */ m8[] a;
    public final /* synthetic */ u92 b;

    public r92(u92 u92Var, m8[] m8VarArr) {
        this.b = u92Var;
        this.a = m8VarArr;
    }

    @Override // x70
    public final void N(int i, int i2) {
        cw1 cw1Var = this.b.H;
        if (cw1Var != null) {
            cw1Var.getMessagesController().W4(i, cw1Var.a());
            TLRPC.ChatFull chatFull = cw1Var.s8;
            TLRPC.UserFull userFull = cw1Var.t8;
            if (userFull == null && chatFull == null) {
                return;
            }
            cw1Var.i6();
            UndoView undoView = cw1Var.N3;
            if (undoView != null) {
                undoView.k(cw1Var.a(), i2, cw1Var.i(), Integer.valueOf(userFull != null ? userFull.ttl_period : chatFull.ttl_period), null, null);
            }
        }
    }

    @Override // x70
    public final void dismiss() {
        m8 m8Var = this.a[0];
        if (m8Var != null) {
            m8Var.dismiss();
        }
    }

    @Override // x70
    public final void Q() {
    }
}
