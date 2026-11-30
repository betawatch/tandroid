// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class jp1 implements z60 {
    public final /* synthetic */ cv1 a;

    public jp1(cv1 cv1Var) {
        this.a = cv1Var;
    }

    @Override // z60
    public final void A(int i, int i2) {
        cv1 cv1Var = this.a;
        cv1Var.getMessagesController().V4(i, cv1Var.l6);
        if (cv1Var.t8 == null && cv1Var.s8 == null) {
            return;
        }
        cv1Var.h6();
        UndoView undoView = cv1Var.N3;
        if (undoView == null) {
            return;
        }
        long j = cv1Var.l6;
        TLRPC.User user = cv1Var.f;
        TLRPC.UserFull userFull = cv1Var.t8;
        undoView.k(j, i2, user, Integer.valueOf(userFull != null ? userFull.ttl_period : cv1Var.s8.ttl_period), null, null);
    }

    @Override // z60
    public final void dismiss() {
        m8 m8Var = this.a.i9;
        if (m8Var != null) {
            m8Var.dismiss();
        }
    }

    @Override // z60
    public final void G() {
    }
}
