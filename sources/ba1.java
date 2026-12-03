// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ba1 extends yja {
    public final /* synthetic */ ky0 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba1(Context context, String str, String str2, rtb rtbVar, ky0 ky0Var) {
        super(context, null, str, false, str2, false, rtbVar);
        this.Q2 = ky0Var;
    }

    @Override // yja
    public final void G0(zl6 zl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (z) {
            if (zl6Var == null || zl6Var.m() != 1) {
                a0 = of6.a0(null, null, 2131748933, of6.G(zl6Var == null ? 1 : zl6Var.m(), "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) zl6Var.n(0)).id;
                a0 = (j == 0 || j == xgc.h(this.a).e()) ? of6.M0(2131748931, null) : of6.a0(null, null, 2131748930, yg7.s1(this.a).A1(j, true));
            }
            t31 Q = new b41(this.Q2.E, this.H0).Q(R.raw.forward, 36, ol.T2(a0));
            Q.s = false;
            Q.j();
        }
    }
}
