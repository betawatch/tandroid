// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ha1 extends qla {
    public final /* synthetic */ qy0 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha1(Context context, String str, String str2, nvb nvbVar, qy0 qy0Var) {
        super(context, null, str, false, str2, false, nvbVar);
        this.Q2 = qy0Var;
    }

    @Override // qla
    public final void G0(qm6 qm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (z) {
            if (qm6Var == null || qm6Var.m() != 1) {
                a0 = fg6.a0(null, null, 2131748934, fg6.G(qm6Var == null ? 1 : qm6Var.m(), "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) qm6Var.n(0)).id;
                a0 = (j == 0 || j == uic.h(this.a).e()) ? fg6.M0(2131748932, null) : fg6.a0(null, null, 2131748931, qh7.s1(this.a).A1(j, true));
            }
            z31 Q = new h41(this.Q2.E, this.H0).Q(R.raw.forward, 36, ul.U2(a0));
            Q.s = false;
            Q.j();
        }
    }
}
