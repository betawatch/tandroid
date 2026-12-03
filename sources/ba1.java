// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ba1 extends zja {
    public final /* synthetic */ ky0 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba1(Context context, String str, String str2, stb stbVar, ky0 ky0Var) {
        super(context, null, str, false, str2, false, stbVar);
        this.Q2 = ky0Var;
    }

    @Override // zja
    public final void G0(am6 am6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (z) {
            if (am6Var == null || am6Var.m() != 1) {
                a0 = pf6.a0(null, null, 2131748933, pf6.G(am6Var == null ? 1 : am6Var.m(), "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) am6Var.n(0)).id;
                a0 = (j == 0 || j == ygc.h(this.a).e()) ? pf6.M0(2131748931, null) : pf6.a0(null, null, 2131748930, zg7.s1(this.a).A1(j, true));
            }
            t31 Q = new b41(this.Q2.E, this.H0).Q(R.raw.forward, 36, ol.T2(a0));
            Q.s = false;
            Q.j();
        }
    }
}
