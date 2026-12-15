// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pa1 extends tna {
    public final /* synthetic */ vy0 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa1(Context context, String str, String str2, yxb yxbVar, vy0 vy0Var) {
        super(context, null, str, false, str2, false, yxbVar);
        this.Q2 = vy0Var;
    }

    @Override // tna
    public final void G0(to6 to6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (z) {
            if (to6Var == null || to6Var.m() != 1) {
                a0 = hi6.a0(null, null, 2131748908, hi6.G(to6Var == null ? 1 : to6Var.m(), "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) to6Var.n(0)).id;
                a0 = (j == 0 || j == dlc.h(this.a).e()) ? hi6.M0(2131748906, null) : hi6.a0(null, null, 2131748905, lj7.s1(this.a).A1(j, true));
            }
            e41 Q = new m41(this.Q2.E, this.H0).Q(R.raw.forward, 36, bm.V2(a0));
            Q.s = false;
            Q.j();
        }
    }
}
