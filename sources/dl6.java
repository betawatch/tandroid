// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dl6 extends xga {
    public final /* synthetic */ el6 U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl6(el6 el6Var, Context context, String str, String str2, kqb kqbVar) {
        super(context, null, str, false, str2, false, kqbVar);
        this.U2 = el6Var;
    }

    @Override // xga
    public final void M0(ej6 ej6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        hl6 hl6Var = this.U2.L;
        if (z) {
            if (ej6Var == null || ej6Var.m() != 1) {
                a0 = sc6.a0(null, null, 2131748933, sc6.G(i, "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) ej6Var.n(0)).id;
                a0 = (j == 0 || j == hl6Var.getUserConfig().e()) ? sc6.M0(2131748931, null) : sc6.a0(null, null, 2131748930, hl6Var.getMessagesController().A1(j, true));
            }
            w21 Q = e31.b0(hl6Var).Q(R.raw.forward, 36, gl.T2(a0));
            Q.s = false;
            Q.k(true);
        }
    }
}
