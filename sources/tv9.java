// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class tv9 extends jja {
    public final /* synthetic */ yv9 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv9(yv9 yv9Var, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.Q2 = yv9Var;
    }

    @Override // jja
    public final void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = fl6Var.m();
            UndoView undoView = this.Q2.J;
            if (m == 1) {
                undoView.m(((TLRPC.Dialog) fl6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(fl6Var.m()), null, null);
            }
        }
    }
}
