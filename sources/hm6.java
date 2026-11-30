// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hm6 extends dia {
    public final /* synthetic */ im6 U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hm6(im6 im6Var, Context context, String str, String str2, trb trbVar) {
        super(context, null, str, false, str2, false, trbVar);
        this.U2 = im6Var;
    }

    @Override // dia
    public final void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        lm6 lm6Var = this.U2.L;
        if (z) {
            if (ik6Var == null || ik6Var.m() != 1) {
                a0 = xd6.a0(null, null, 2131748933, xd6.G(i, "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) ik6Var.n(0)).id;
                a0 = (j == 0 || j == lm6Var.getUserConfig().e()) ? xd6.M0(2131748931, null) : xd6.a0(null, null, 2131748930, lm6Var.getMessagesController().A1(j, true));
            }
            w21 Q = e31.b0(lm6Var).Q(R.raw.forward, 36, hl.T2(a0));
            Q.s = false;
            Q.k(true);
        }
    }
}
