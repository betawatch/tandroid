// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class jb5 extends jja {
    public final /* synthetic */ jc5 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb5(jc5 jc5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.Q2 = jc5Var;
    }

    @Override // jja
    public final void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = fl6Var.m();
            jc5 jc5Var = this.Q2;
            if (m == 1) {
                jc5Var.X0().m(((TLRPC.Dialog) fl6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                jc5Var.X0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(fl6Var.m()), null, null);
            }
        }
    }
}
