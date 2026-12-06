// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class po6 extends qla {
    public final /* synthetic */ qo6 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public po6(qo6 qo6Var, Context context, String str, String str2, nvb nvbVar) {
        super(context, null, str, false, str2, false, nvbVar);
        this.Q2 = qo6Var;
    }

    @Override // qla
    public final void G0(qm6 qm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        to6 to6Var = this.Q2.L;
        if (z) {
            if (qm6Var == null || qm6Var.m() != 1) {
                a0 = fg6.a0(null, null, 2131748934, fg6.G(i, "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) qm6Var.n(0)).id;
                a0 = (j == 0 || j == to6Var.getUserConfig().e()) ? fg6.M0(2131748932, null) : fg6.a0(null, null, 2131748931, to6Var.getMessagesController().A1(j, true));
            }
            z31 Q = h41.b0(to6Var).Q(R.raw.forward, 36, ul.U2(a0));
            Q.s = false;
            Q.k(true);
        }
    }
}
