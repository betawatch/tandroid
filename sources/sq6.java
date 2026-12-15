// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class sq6 extends una {
    public final /* synthetic */ tq6 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sq6(tq6 tq6Var, Context context, String str, String str2, ayb aybVar) {
        super(context, null, str, false, str2, false, aybVar);
        this.Q2 = tq6Var;
    }

    @Override // una
    public final void G0(uo6 uo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        wq6 wq6Var = this.Q2.L;
        if (z) {
            if (uo6Var == null || uo6Var.m() != 1) {
                a0 = ii6.a0(null, null, 2131748908, ii6.G(i, "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) uo6Var.n(0)).id;
                a0 = (j == 0 || j == wq6Var.getUserConfig().e()) ? ii6.M0(2131748906, null) : ii6.a0(null, null, 2131748905, wq6Var.getMessagesController().A1(j, true));
            }
            e41 Q = m41.b0(wq6Var).Q(R.raw.forward, 36, bm.V2(a0));
            Q.s = false;
            Q.k(true);
        }
    }
}
