// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class la8 extends yja {
    public final /* synthetic */ nb8 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la8(nb8 nb8Var, Context context, String str, String str2, boolean z, nv0 nv0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, nv0Var);
        this.Q2 = nb8Var;
    }

    @Override // yja, ky0
    public final void E() {
        super.E();
        this.Q2.T2 = null;
    }

    @Override // yja
    public final void G0(zl6 zl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            nb8 nb8Var = this.Q2;
            b41 b41Var = new b41(nb8Var.W0, this.H0);
            if (zl6Var.m() == 1) {
                long j = zl6Var.j(0);
                if (j == xgc.h(this.a).n) {
                    t31 G = b41Var.G(R.raw.saved_messages, 5000, ol.T2(of6.a0(null, null, 2131744103, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        t31 G2 = b41Var.G(R.raw.forward, 5000, ol.T2(of6.a0(null, null, 2131744116, tL_forumTopic != null ? tL_forumTopic.title : yg7.s1(i2).M0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        t31 G3 = b41Var.G(R.raw.forward, 5000, ol.T2(of6.a0(null, null, 2131744116, yg7.s1(i2).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                t31 Q = b41Var.Q(R.raw.forward, 36, ol.T2(of6.G(zl6Var.m(), "StorySharedToManyChats", Integer.valueOf(zl6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                nb8Var.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }

    @Override // yja
    public final void H0(View view) {
        this.Q2.d1();
    }
}
