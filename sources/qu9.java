// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qu9 extends dia {
    public final /* synthetic */ vu9 U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu9(vu9 vu9Var, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.U2 = vu9Var;
    }

    @Override // dia
    public final void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = ik6Var.m();
            UndoView undoView = this.U2.J;
            if (m == 1) {
                undoView.m(((TLRPC.Dialog) ik6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(ik6Var.m()), null, null);
            }
        }
    }
}
