// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ma1 extends nma {
    public final /* synthetic */ vy0 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma1(Context context, String str, String str2, iwb iwbVar, vy0 vy0Var) {
        super(context, null, str, false, str2, false, iwbVar);
        this.Q2 = vy0Var;
    }

    @Override // nma
    public final void G0(wn6 wn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (z) {
            if (wn6Var == null || wn6Var.m() != 1) {
                a0 = kh6.a0(null, null, 2131748925, kh6.G(wn6Var == null ? 1 : wn6Var.m(), "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) wn6Var.n(0)).id;
                a0 = (j == 0 || j == njc.h(this.a).e()) ? kh6.M0(2131748923, null) : kh6.a0(null, null, 2131748922, xi7.s1(this.a).A1(j, true));
            }
            e41 Q = new m41(this.Q2.E, this.H0).Q(R.raw.forward, 36, bm.V2(a0));
            Q.s = false;
            Q.j();
        }
    }
}
