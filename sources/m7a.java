// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class m7a extends tva {
    public final /* synthetic */ r7a T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m7a(r7a r7aVar, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.T2 = r7aVar;
    }

    @Override // tva
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = cu6Var.m();
            UndoView undoView = this.T2.M;
            if (m == 1) {
                undoView.m(((TLRPC.Dialog) cu6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(cu6Var.m()), null, null);
            }
        }
    }
}
