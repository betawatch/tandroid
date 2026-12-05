// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class n96 extends fla {
    public final /* synthetic */ r96 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n96(r96 r96Var, Context context, String str, String str2, hvb hvbVar) {
        super(context, null, str, false, str2, false, hvbVar);
        this.Q2 = r96Var;
    }

    @Override // fla
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (z) {
            if (lm6Var == null || lm6Var.m() != 1) {
                a0 = ag6.a0(null, null, 2131748933, ag6.G(i, "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) lm6Var.n(0)).id;
                a0 = (j == 0 || j == nic.h(this.a).e()) ? ag6.M0(2131748931, null) : ag6.a0(null, null, 2131748930, kh7.s1(this.a).A1(j, true));
            }
            this.Q2.e(pl.U2(a0));
        }
    }
}
