// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ok5 extends bwa {
    public final /* synthetic */ nl5 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ok5(nl5 nl5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.T2 = nl5Var;
    }

    @Override // bwa
    public final void H0(dv6 dv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = dv6Var.m();
            nl5 nl5Var = this.T2;
            if (m == 1) {
                nl5Var.Y0().m(((TLRPC.Dialog) dv6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                nl5Var.Y0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(dv6Var.m()), null, null);
            }
        }
    }
}
