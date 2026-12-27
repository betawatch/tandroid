// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qk5 extends bxa {
    public final /* synthetic */ pl5 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk5(pl5 pl5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.T2 = pl5Var;
    }

    @Override // bxa
    public final void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = fv6Var.m();
            pl5 pl5Var = this.T2;
            if (m == 1) {
                pl5Var.Y0().m(((TLRPC.Dialog) fv6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                pl5Var.Y0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(fv6Var.m()), null, null);
            }
        }
    }
}
