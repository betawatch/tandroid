// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class tf8 extends noa {
    public final /* synthetic */ tg8 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tf8(tg8 tg8Var, Context context, String str, String str2, boolean z, gw0 gw0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, gw0Var);
        this.T2 = tg8Var;
    }

    @Override // noa, dz0
    public final void C() {
        super.C();
        this.T2.D2 = null;
    }

    @Override // noa
    public final void H0(sp6 sp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            tg8 tg8Var = this.T2;
            v41 v41Var = new v41(tg8Var.G0, this.K0);
            if (sp6Var.m() == 1) {
                long j = sp6Var.j(0);
                if (j == t9f.h(this.a).n) {
                    o41 G = v41Var.G(R.raw.saved_messages, 5000, nm.X2(fj6.a0(null, null, 2131743879, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        o41 G2 = v41Var.G(R.raw.forward, 5000, nm.X2(fj6.a0(null, null, 2131743892, tL_forumTopic != null ? tL_forumTopic.title : mk7.w1(i2).O0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        o41 G3 = v41Var.G(R.raw.forward, 5000, nm.X2(fj6.a0(null, null, 2131743892, mk7.w1(i2).b2(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                o41 Q = v41Var.Q(R.raw.forward, 36, nm.X2(fj6.G(sp6Var.m(), "StorySharedToManyChats", Integer.valueOf(sp6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                tg8Var.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }

    @Override // noa
    public final void I0(View view) {
        this.T2.V0();
    }
}
