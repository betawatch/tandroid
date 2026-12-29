// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ta1 extends noa {
    public final /* synthetic */ dz0 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta1(Context context, String str, String str2, ule uleVar, dz0 dz0Var) {
        super(context, null, str, false, str2, false, uleVar);
        this.T2 = dz0Var;
    }

    @Override // noa
    public final void H0(sp6 sp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (z) {
            if (sp6Var == null || sp6Var.m() != 1) {
                a0 = fj6.a0(null, null, 2131748829, fj6.G(sp6Var == null ? 1 : sp6Var.m(), "Chats", new Object[0]));
            } else {
                long j = ((g0c) sp6Var.n(0)).id;
                a0 = (j == 0 || j == t9f.h(this.a).e()) ? fj6.M0(2131748827, null) : fj6.a0(null, null, 2131748826, mk7.w1(this.a).E1(j, true));
            }
            o41 Q = new v41(this.T2.H, this.K0).Q(R.raw.forward, 36, nm.X2(a0));
            Q.s = false;
            Q.j();
        }
    }
}
