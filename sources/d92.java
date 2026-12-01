// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class d92 implements j70 {
    public final /* synthetic */ m8[] a;
    public final /* synthetic */ g92 b;

    public d92(g92 g92Var, m8[] m8VarArr) {
        this.b = g92Var;
        this.a = m8VarArr;
    }

    @Override // j70
    public final void E(int i, int i2) {
        ov1 ov1Var = this.b.H;
        if (ov1Var != null) {
            ov1Var.getMessagesController().V4(i, ov1Var.a());
            TLRPC.ChatFull chatFull = ov1Var.s8;
            TLRPC.UserFull userFull = ov1Var.t8;
            if (userFull == null && chatFull == null) {
                return;
            }
            ov1Var.h6();
            UndoView undoView = ov1Var.N3;
            if (undoView != null) {
                undoView.k(ov1Var.a(), i2, ov1Var.i(), Integer.valueOf(userFull != null ? userFull.ttl_period : chatFull.ttl_period), null, null);
            }
        }
    }

    @Override // j70
    public final void dismiss() {
        m8 m8Var = this.a[0];
        if (m8Var != null) {
            m8Var.dismiss();
        }
    }

    @Override // j70
    public final void G() {
    }
}
