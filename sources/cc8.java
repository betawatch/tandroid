// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cc8 extends qla {
    public final /* synthetic */ dd8 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc8(dd8 dd8Var, Context context, String str, String str2, boolean z, tv0 tv0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, tv0Var);
        this.Q2 = dd8Var;
    }

    @Override // qla, qy0
    public final void E() {
        super.E();
        this.Q2.z2 = null;
    }

    @Override // qla
    public final void G0(qm6 qm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            dd8 dd8Var = this.Q2;
            h41 h41Var = new h41(dd8Var.C0, this.H0);
            if (qm6Var.m() == 1) {
                long j = qm6Var.j(0);
                if (j == uic.h(this.a).n) {
                    z31 G = h41Var.G(R.raw.saved_messages, 5000, ul.U2(fg6.a0(null, null, 2131744059, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        z31 G2 = h41Var.G(R.raw.forward, 5000, ul.U2(fg6.a0(null, null, 2131744072, tL_forumTopic != null ? tL_forumTopic.title : qh7.s1(i2).M0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        z31 G3 = h41Var.G(R.raw.forward, 5000, ul.U2(fg6.a0(null, null, 2131744072, qh7.s1(i2).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                z31 Q = h41Var.Q(R.raw.forward, 36, ul.U2(fg6.G(qm6Var.m(), "StorySharedToManyChats", Integer.valueOf(qm6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                dd8Var.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }

    @Override // qla
    public final void H0(View view) {
        this.Q2.V0();
    }
}
