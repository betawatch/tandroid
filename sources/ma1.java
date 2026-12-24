// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ma1 extends tpa {
    public final /* synthetic */ ry0 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma1(Context context, String str, String str2, k0c k0cVar, ry0 ry0Var) {
        super(context, null, str, false, str2, false, k0cVar);
        this.Q2 = ry0Var;
    }

    @Override // tpa
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (z) {
            if (kp6Var == null || kp6Var.m() != 1) {
                a0 = wi6.a0(null, null, 2131748859, wi6.G(kp6Var == null ? 1 : kp6Var.m(), "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) kp6Var.n(0)).id;
                a0 = (j == 0 || j == znc.h(this.a).e()) ? wi6.M0(2131748857, null) : wi6.a0(null, null, 2131748856, pk7.u1(this.a).C1(j, true));
            }
            b41 Q = new j41(this.Q2.E, this.H0).Q(R.raw.forward, 36, bm.W2(a0));
            Q.s = false;
            Q.j();
        }
    }
}
