// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class a8a extends jwa {
    public final /* synthetic */ f8a T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8a(f8a f8aVar, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.T2 = f8aVar;
    }

    @Override // jwa
    public final void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = jv6Var.m();
            UndoView undoView = this.T2.M;
            if (m == 1) {
                undoView.m(((TLRPC.Dialog) jv6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(jv6Var.m()), null, null);
            }
        }
    }
}
