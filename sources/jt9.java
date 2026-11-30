// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jt9 extends xga {
    public final /* synthetic */ ot9 U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jt9(ot9 ot9Var, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.U2 = ot9Var;
    }

    @Override // xga
    public final void M0(ej6 ej6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = ej6Var.m();
            UndoView undoView = this.U2.J;
            if (m == 1) {
                undoView.m(((TLRPC.Dialog) ej6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(ej6Var.m()), null, null);
            }
        }
    }
}
