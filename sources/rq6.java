// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class rq6 extends tna {
    public final /* synthetic */ sq6 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rq6(sq6 sq6Var, Context context, String str, String str2, yxb yxbVar) {
        super(context, null, str, false, str2, false, yxbVar);
        this.Q2 = sq6Var;
    }

    @Override // tna
    public final void G0(to6 to6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        vq6 vq6Var = this.Q2.L;
        if (z) {
            if (to6Var == null || to6Var.m() != 1) {
                a0 = hi6.a0(null, null, 2131748908, hi6.G(i, "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) to6Var.n(0)).id;
                a0 = (j == 0 || j == vq6Var.getUserConfig().e()) ? hi6.M0(2131748906, null) : hi6.a0(null, null, 2131748905, vq6Var.getMessagesController().A1(j, true));
            }
            e41 Q = m41.b0(vq6Var).Q(R.raw.forward, 36, bm.V2(a0));
            Q.s = false;
            Q.k(true);
        }
    }
}
