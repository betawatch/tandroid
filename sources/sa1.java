// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class sa1 extends rma {
    public final /* synthetic */ dz0 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa1(Context context, String str, String str2, wie wieVar, dz0 dz0Var) {
        super(context, null, str, false, str2, false, wieVar);
        this.T2 = dz0Var;
    }

    @Override // rma
    public final void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (z) {
            if (xo6Var == null || xo6Var.m() != 1) {
                a0 = ki6.a0(null, null, 2131748829, ki6.G(xo6Var == null ? 1 : xo6Var.m(), "Chats", new Object[0]));
            } else {
                long j = ((yxb) xo6Var.n(0)).id;
                a0 = (j == 0 || j == b6f.h(this.a).e()) ? ki6.M0(2131748827, null) : ki6.a0(null, null, 2131748826, gj7.w1(this.a).E1(j, true));
            }
            n41 Q = new u41(this.T2.H, this.K0).Q(R.raw.forward, 36, nm.X2(a0));
            Q.s = false;
            Q.j();
        }
    }
}
