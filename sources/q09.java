// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q09 extends qla {
    public final /* synthetic */ e Q2;
    public final /* synthetic */ mna R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q09(mna mnaVar, Context context, String str, String str2, nvb nvbVar, e eVar) {
        super(context, null, str, false, str2, false, nvbVar);
        this.R2 = mnaVar;
        this.Q2 = eVar;
    }

    @Override // qla
    public final void G0(qm6 qm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        h41 b0;
        if (!z || (b0 = h41.b0(this.Q2)) == null) {
            return;
        }
        if (qm6Var.m() == 1) {
            long j = qm6Var.j(0);
            if (j == uic.h(this.a).n) {
                z31 G = b0.G(R.raw.saved_messages, 5000, ul.U2(fg6.a0(null, null, 2131749741, new Object[0])));
                G.s = false;
                G.j();
            } else {
                int i2 = this.a;
                if (j < 0) {
                    z31 G2 = b0.G(R.raw.forward, 5000, ul.U2(fg6.a0(null, null, 2131749745, tL_forumTopic != null ? tL_forumTopic.title : qh7.s1(i2).M0(Long.valueOf(-j)).title)));
                    G2.s = false;
                    G2.j();
                } else {
                    z31 G3 = b0.G(R.raw.forward, 5000, ul.U2(fg6.a0(null, null, 2131749745, qh7.s1(i2).X1(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            z31 Q = b0.Q(R.raw.forward, 36, ul.U2(fg6.G(qm6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(qm6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            this.R2.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }
}
