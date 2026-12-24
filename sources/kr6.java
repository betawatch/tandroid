// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class kr6 extends tpa {
    public final /* synthetic */ lr6 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kr6(lr6 lr6Var, Context context, String str, String str2, k0c k0cVar) {
        super(context, null, str, false, str2, false, k0cVar);
        this.Q2 = lr6Var;
    }

    @Override // tpa
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        or6 or6Var = this.Q2.L;
        if (z) {
            if (kp6Var == null || kp6Var.m() != 1) {
                a0 = wi6.a0(null, null, 2131748859, wi6.G(i, "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) kp6Var.n(0)).id;
                a0 = (j == 0 || j == or6Var.getUserConfig().e()) ? wi6.M0(2131748857, null) : wi6.a0(null, null, 2131748856, or6Var.getMessagesController().C1(j, true));
            }
            b41 Q = j41.b0(or6Var).Q(R.raw.forward, 36, bm.W2(a0));
            Q.s = false;
            Q.k(true);
        }
    }
}
