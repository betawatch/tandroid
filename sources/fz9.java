// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fz9 extends rma {
    public final /* synthetic */ kz9 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz9(kz9 kz9Var, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.T2 = kz9Var;
    }

    @Override // rma
    public final void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = xo6Var.m();
            UndoView undoView = this.T2.M;
            if (m == 1) {
                undoView.m(((yxb) xo6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(xo6Var.m()), null, null);
            }
        }
    }
}
