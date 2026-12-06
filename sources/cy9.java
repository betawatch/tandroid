// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cy9 extends qla {
    public final /* synthetic */ hy9 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cy9(hy9 hy9Var, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.Q2 = hy9Var;
    }

    @Override // qla
    public final void G0(qm6 qm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = qm6Var.m();
            UndoView undoView = this.Q2.J;
            if (m == 1) {
                undoView.m(((TLRPC.Dialog) qm6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(qm6Var.m()), null, null);
            }
        }
    }
}
