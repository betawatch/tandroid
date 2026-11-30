// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class d91 extends dia {
    public final /* synthetic */ nx0 U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d91(Context context, String str, String str2, trb trbVar, nx0 nx0Var) {
        super(context, null, str, false, str2, false, trbVar);
        this.U2 = nx0Var;
    }

    @Override // dia
    public final void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (z) {
            if (ik6Var == null || ik6Var.m() != 1) {
                a0 = xd6.a0(null, null, 2131748933, xd6.G(ik6Var == null ? 1 : ik6Var.m(), "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) ik6Var.n(0)).id;
                a0 = (j == 0 || j == wec.h(this.a).e()) ? xd6.M0(2131748931, null) : xd6.a0(null, null, 2131748930, ef7.s1(this.a).A1(j, true));
            }
            w21 Q = new e31(this.U2.F, this.J0).Q(R.raw.forward, 36, hl.T2(a0));
            Q.s = false;
            Q.j();
        }
    }
}
