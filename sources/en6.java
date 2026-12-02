// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class en6 extends jja {
    public final /* synthetic */ fn6 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public en6(fn6 fn6Var, Context context, String str, String str2, atb atbVar) {
        super(context, null, str, false, str2, false, atbVar);
        this.Q2 = fn6Var;
    }

    @Override // jja
    public final void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        in6 in6Var = this.Q2.L;
        if (z) {
            if (fl6Var == null || fl6Var.m() != 1) {
                a0 = ue6.a0(null, null, 2131748933, ue6.G(i, "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) fl6Var.n(0)).id;
                a0 = (j == 0 || j == in6Var.getUserConfig().e()) ? ue6.M0(2131748931, null) : ue6.a0(null, null, 2131748930, in6Var.getMessagesController().A1(j, true));
            }
            h31 Q = p31.b0(in6Var).Q(R.raw.forward, 36, gl.T2(a0));
            Q.s = false;
            Q.k(true);
        }
    }
}
