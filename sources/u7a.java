// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class u7a extends bwa {
    public final /* synthetic */ z7a T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u7a(z7a z7aVar, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.T2 = z7aVar;
    }

    @Override // bwa
    public final void H0(dv6 dv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = dv6Var.m();
            UndoView undoView = this.T2.M;
            if (m == 1) {
                undoView.m(((TLRPC.Dialog) dv6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(dv6Var.m()), null, null);
            }
        }
    }
}
