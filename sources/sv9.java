// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class sv9 extends ija {
    public final /* synthetic */ xv9 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv9(xv9 xv9Var, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.Q2 = xv9Var;
    }

    @Override // ija
    public final void G0(gl6 gl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = gl6Var.m();
            UndoView undoView = this.Q2.J;
            if (m == 1) {
                undoView.m(((TLRPC.Dialog) gl6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(gl6Var.m()), null, null);
            }
        }
    }
}
