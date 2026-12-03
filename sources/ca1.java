// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ca1 extends zja {
    public final /* synthetic */ ly0 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca1(Context context, String str, String str2, stb stbVar, ly0 ly0Var) {
        super(context, null, str, false, str2, false, stbVar);
        this.Q2 = ly0Var;
    }

    @Override // zja
    public final void G0(bm6 bm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (z) {
            if (bm6Var == null || bm6Var.m() != 1) {
                a0 = qf6.a0(null, null, 2131748933, qf6.G(bm6Var == null ? 1 : bm6Var.m(), "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) bm6Var.n(0)).id;
                a0 = (j == 0 || j == ygc.h(this.a).e()) ? qf6.M0(2131748931, null) : qf6.a0(null, null, 2131748930, ah7.s1(this.a).A1(j, true));
            }
            u31 Q = new c41(this.Q2.E, this.H0).Q(R.raw.forward, 36, pl.U2(a0));
            Q.s = false;
            Q.j();
        }
    }
}
