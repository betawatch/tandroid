// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class be8 extends rma {
    public final /* synthetic */ bf8 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be8(bf8 bf8Var, Context context, String str, String str2, boolean z, gw0 gw0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, gw0Var);
        this.T2 = bf8Var;
    }

    @Override // rma, dz0
    public final void C() {
        super.C();
        this.T2.D2 = null;
    }

    @Override // rma
    public final void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            bf8 bf8Var = this.T2;
            u41 u41Var = new u41(bf8Var.G0, this.K0);
            if (xo6Var.m() == 1) {
                long j = xo6Var.j(0);
                if (j == b6f.h(this.a).n) {
                    n41 G = u41Var.G(R.raw.saved_messages, 5000, nm.X2(ki6.a0(null, null, 2131743913, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        n41 G2 = u41Var.G(R.raw.forward, 5000, nm.X2(ki6.a0(null, null, 2131743926, tL_forumTopic != null ? tL_forumTopic.title : gj7.w1(i2).O0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        n41 G3 = u41Var.G(R.raw.forward, 5000, nm.X2(ki6.a0(null, null, 2131743926, gj7.w1(i2).b2(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                n41 Q = u41Var.Q(R.raw.forward, 36, nm.X2(ki6.G(xo6Var.m(), "StorySharedToManyChats", Integer.valueOf(xo6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                bf8Var.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }

    @Override // rma
    public final void I0(View view) {
        this.T2.V0();
    }
}
