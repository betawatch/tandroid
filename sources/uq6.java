// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class uq6 extends wna {
    public final /* synthetic */ vq6 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uq6(vq6 vq6Var, Context context, String str, String str2, cyb cybVar) {
        super(context, null, str, false, str2, false, cybVar);
        this.Q2 = vq6Var;
    }

    @Override // wna
    public final void G0(wo6 wo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        yq6 yq6Var = this.Q2.L;
        if (z) {
            if (wo6Var == null || wo6Var.m() != 1) {
                a0 = ki6.a0(null, null, 2131748908, ki6.G(i, "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) wo6Var.n(0)).id;
                a0 = (j == 0 || j == yq6Var.getUserConfig().e()) ? ki6.M0(2131748906, null) : ki6.a0(null, null, 2131748905, yq6Var.getMessagesController().A1(j, true));
            }
            e41 Q = m41.b0(yq6Var).Q(R.raw.forward, 36, bm.V2(a0));
            Q.s = false;
            Q.k(true);
        }
    }
}
