// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rt9 extends dha {
    public final /* synthetic */ wt9 U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rt9(wt9 wt9Var, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.U2 = wt9Var;
    }

    @Override // dha
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = zj6Var.m();
            UndoView undoView = this.U2.J;
            if (m == 1) {
                undoView.m(((TLRPC.Dialog) zj6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(zj6Var.m()), null, null);
            }
        }
    }
}
