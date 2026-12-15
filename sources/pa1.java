// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pa1 extends una {
    public final /* synthetic */ vy0 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa1(Context context, String str, String str2, ayb aybVar, vy0 vy0Var) {
        super(context, null, str, false, str2, false, aybVar);
        this.Q2 = vy0Var;
    }

    @Override // una
    public final void G0(uo6 uo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (z) {
            if (uo6Var == null || uo6Var.m() != 1) {
                a0 = ii6.a0(null, null, 2131748908, ii6.G(uo6Var == null ? 1 : uo6Var.m(), "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) uo6Var.n(0)).id;
                a0 = (j == 0 || j == glc.h(this.a).e()) ? ii6.M0(2131748906, null) : ii6.a0(null, null, 2131748905, mj7.s1(this.a).A1(j, true));
            }
            e41 Q = new m41(this.Q2.E, this.H0).Q(R.raw.forward, 36, bm.V2(a0));
            Q.s = false;
            Q.j();
        }
    }
}
