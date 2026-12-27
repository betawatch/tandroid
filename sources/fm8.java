// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class fm8 extends bxa {
    public final /* synthetic */ fn8 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fm8(fn8 fn8Var, Context context, String str, String str2, boolean z, gx0 gx0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, gx0Var);
        this.T2 = fn8Var;
    }

    @Override // bxa, d01
    public final void C() {
        super.C();
        this.T2.D2 = null;
    }

    @Override // bxa
    public final void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            fn8 fn8Var = this.T2;
            x51 x51Var = new x51(fn8Var.G0, this.K0);
            if (fv6Var.m() == 1) {
                long j = fv6Var.j(0);
                if (j == mfe.h(this.a).n) {
                    q51 G = x51Var.G(R.raw.saved_messages, 5000, an.X2(qo6.a0(null, null, 2131743913, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        q51 G2 = x51Var.G(R.raw.forward, 5000, an.X2(qo6.a0(null, null, 2131743926, tL_forumTopic != null ? tL_forumTopic.title : kq7.w1(i2).O0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        q51 G3 = x51Var.G(R.raw.forward, 5000, an.X2(qo6.a0(null, null, 2131743926, kq7.w1(i2).b2(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                q51 Q = x51Var.Q(R.raw.forward, 36, an.X2(qo6.G(fv6Var.m(), "StorySharedToManyChats", Integer.valueOf(fv6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                fn8Var.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }

    @Override // bxa
    public final void I0(View view) {
        this.T2.V0();
    }
}
