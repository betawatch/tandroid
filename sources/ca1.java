// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ca1 extends fla {
    public final /* synthetic */ ly0 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca1(Context context, String str, String str2, hvb hvbVar, ly0 ly0Var) {
        super(context, null, str, false, str2, false, hvbVar);
        this.Q2 = ly0Var;
    }

    @Override // fla
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (z) {
            if (lm6Var == null || lm6Var.m() != 1) {
                a0 = ag6.a0(null, null, 2131748933, ag6.G(lm6Var == null ? 1 : lm6Var.m(), "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) lm6Var.n(0)).id;
                a0 = (j == 0 || j == nic.h(this.a).e()) ? ag6.M0(2131748931, null) : ag6.a0(null, null, 2131748930, kh7.s1(this.a).A1(j, true));
            }
            u31 Q = new c41(this.Q2.E, this.H0).Q(R.raw.forward, 36, pl.U2(a0));
            Q.s = false;
            Q.j();
        }
    }
}
