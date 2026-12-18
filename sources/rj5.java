// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rj5 extends tva {
    public final /* synthetic */ rk5 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj5(rk5 rk5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.T2 = rk5Var;
    }

    @Override // tva
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = cu6Var.m();
            rk5 rk5Var = this.T2;
            if (m == 1) {
                rk5Var.X0().m(((TLRPC.Dialog) cu6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                rk5Var.X0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(cu6Var.m()), null, null);
            }
        }
    }
}
