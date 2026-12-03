// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ma8 extends zja {
    public final /* synthetic */ ob8 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma8(ob8 ob8Var, Context context, String str, String str2, boolean z, ov0 ov0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, ov0Var);
        this.Q2 = ob8Var;
    }

    @Override // zja, ly0
    public final void E() {
        super.E();
        this.Q2.T2 = null;
    }

    @Override // zja
    public final void G0(bm6 bm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            ob8 ob8Var = this.Q2;
            c41 c41Var = new c41(ob8Var.W0, this.H0);
            if (bm6Var.m() == 1) {
                long j = bm6Var.j(0);
                if (j == ygc.h(this.a).n) {
                    u31 G = c41Var.G(R.raw.saved_messages, 5000, pl.U2(qf6.a0(null, null, 2131744100, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        u31 G2 = c41Var.G(R.raw.forward, 5000, pl.U2(qf6.a0(null, null, 2131744113, tL_forumTopic != null ? tL_forumTopic.title : ah7.s1(i2).M0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        u31 G3 = c41Var.G(R.raw.forward, 5000, pl.U2(qf6.a0(null, null, 2131744113, ah7.s1(i2).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                u31 Q = c41Var.Q(R.raw.forward, 36, pl.U2(qf6.G(bm6Var.m(), "StorySharedToManyChats", Integer.valueOf(bm6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                ob8Var.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }

    @Override // zja
    public final void H0(View view) {
        this.Q2.d1();
    }
}
