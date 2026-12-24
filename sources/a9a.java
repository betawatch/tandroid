// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class a9a extends jxa {
    public final /* synthetic */ f9a T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9a(f9a f9aVar, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.T2 = f9aVar;
    }

    @Override // jxa
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = mv6Var.m();
            UndoView undoView = this.T2.M;
            if (m == 1) {
                undoView.m(((TLRPC.Dialog) mv6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(mv6Var.m()), null, null);
            }
        }
    }
}
