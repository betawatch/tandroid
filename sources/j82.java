// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class j82 implements z60 {
    public final /* synthetic */ m8[] a;
    public final /* synthetic */ m82 b;

    public j82(m82 m82Var, m8[] m8VarArr) {
        this.b = m82Var;
        this.a = m8VarArr;
    }

    @Override // z60
    public final void A(int i, int i2) {
        cv1 cv1Var = this.b.H;
        if (cv1Var != null) {
            cv1Var.getMessagesController().V4(i, cv1Var.a());
            TLRPC.ChatFull chatFull = cv1Var.s8;
            TLRPC.UserFull userFull = cv1Var.t8;
            if (userFull == null && chatFull == null) {
                return;
            }
            cv1Var.h6();
            UndoView undoView = cv1Var.N3;
            if (undoView != null) {
                undoView.k(cv1Var.a(), i2, cv1Var.i(), Integer.valueOf(userFull != null ? userFull.ttl_period : chatFull.ttl_period), null, null);
            }
        }
    }

    @Override // z60
    public final void dismiss() {
        m8 m8Var = this.a[0];
        if (m8Var != null) {
            m8Var.dismiss();
        }
    }

    @Override // z60
    public final void G() {
    }
}
