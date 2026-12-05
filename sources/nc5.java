// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class nc5 extends fla {
    public final /* synthetic */ nd5 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc5(nd5 nd5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.Q2 = nd5Var;
    }

    @Override // fla
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = lm6Var.m();
            nd5 nd5Var = this.Q2;
            if (m == 1) {
                nd5Var.X0().m(((TLRPC.Dialog) lm6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                nd5Var.X0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(lm6Var.m()), null, null);
            }
        }
    }
}
