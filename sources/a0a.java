// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class a0a extends wna {
    public final /* synthetic */ f0a Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0a(f0a f0aVar, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.Q2 = f0aVar;
    }

    @Override // wna
    public final void G0(wo6 wo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = wo6Var.m();
            UndoView undoView = this.Q2.J;
            if (m == 1) {
                undoView.m(((TLRPC.Dialog) wo6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(wo6Var.m()), null, null);
            }
        }
    }
}
