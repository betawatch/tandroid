// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class i82 implements z60 {
    public final /* synthetic */ m8[] a;
    public final /* synthetic */ l82 b;

    public i82(l82 l82Var, m8[] m8VarArr) {
        this.b = l82Var;
        this.a = m8VarArr;
    }

    @Override // z60
    public final void H(int i, int i2) {
        cv1 cv1Var = this.b.H;
        if (cv1Var != null) {
            cv1Var.getMessagesController().V4(i, cv1Var.a());
            TLRPC.ChatFull chatFull = cv1Var.r8;
            TLRPC.UserFull userFull = cv1Var.s8;
            if (userFull == null && chatFull == null) {
                return;
            }
            cv1Var.h6();
            UndoView undoView = cv1Var.N3;
            if (undoView != null) {
                undoView.k(cv1Var.a(), i2, cv1Var.h(), Integer.valueOf(userFull != null ? userFull.ttl_period : chatFull.ttl_period), null, null);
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
    public final void N() {
    }
}
