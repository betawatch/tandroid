// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jx6 extends jwa {
    public final /* synthetic */ kx6 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jx6(kx6 kx6Var, Context context, String str, String str2, z6c z6cVar) {
        super(context, null, str, false, str2, false, z6cVar);
        this.T2 = kx6Var;
    }

    @Override // jwa
    public final void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        nx6 nx6Var = this.T2.O;
        if (z) {
            if (jv6Var == null || jv6Var.m() != 1) {
                a0 = uo6.a0(null, null, 2131748829, uo6.G(i, "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) jv6Var.n(0)).id;
                a0 = (j == 0 || j == nx6Var.getUserConfig().e()) ? uo6.M0(2131748827, null) : uo6.a0(null, null, 2131748826, nx6Var.getMessagesController().E1(j, true));
            }
            u51 Q = b61.b0(nx6Var).Q(R.raw.forward, 36, cn.W2(a0));
            Q.s = false;
            Q.k(true);
        }
    }
}
