// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class p91 extends jja {
    public final /* synthetic */ yx0 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p91(Context context, String str, String str2, atb atbVar, yx0 yx0Var) {
        super(context, null, str, false, str2, false, atbVar);
        this.Q2 = yx0Var;
    }

    @Override // jja
    public final void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (z) {
            if (fl6Var == null || fl6Var.m() != 1) {
                a0 = ue6.a0(null, null, 2131748933, ue6.G(fl6Var == null ? 1 : fl6Var.m(), "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) fl6Var.n(0)).id;
                a0 = (j == 0 || j == dgc.h(this.a).e()) ? ue6.M0(2131748931, null) : ue6.a0(null, null, 2131748930, fg7.s1(this.a).A1(j, true));
            }
            h31 Q = new p31(this.Q2.E, this.H0).Q(R.raw.forward, 36, gl.T2(a0));
            Q.s = false;
            Q.j();
        }
    }
}
