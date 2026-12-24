// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mx6 extends jxa {
    public final /* synthetic */ nx6 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx6(nx6 nx6Var, Context context, String str, String str2, h8c h8cVar) {
        super(context, null, str, false, str2, false, h8cVar);
        this.T2 = nx6Var;
    }

    @Override // jxa
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        qx6 qx6Var = this.T2.O;
        if (z) {
            if (mv6Var == null || mv6Var.m() != 1) {
                a0 = xo6.a0(null, null, 2131748826, xo6.G(i, "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) mv6Var.n(0)).id;
                a0 = (j == 0 || j == qx6Var.getUserConfig().e()) ? xo6.M0(2131748824, null) : xo6.a0(null, null, 2131748823, qx6Var.getMessagesController().D1(j, true));
            }
            w51 Q = d61.b0(qx6Var).Q(R.raw.forward, 36, cn.W2(a0));
            Q.s = false;
            Q.k(true);
        }
    }
}
