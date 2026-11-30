// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ma5 extends dia {
    public final /* synthetic */ lb5 U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma5(lb5 lb5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.U2 = lb5Var;
    }

    @Override // dia
    public final void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = ik6Var.m();
            lb5 lb5Var = this.U2;
            if (m == 1) {
                lb5Var.d1().m(((TLRPC.Dialog) ik6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                lb5Var.d1().k(0L, 41, Integer.valueOf(i), Integer.valueOf(ik6Var.m()), null, null);
            }
        }
    }
}
