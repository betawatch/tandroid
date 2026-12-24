// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fc1 extends jxa {
    public final /* synthetic */ i01 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc1(Context context, String str, String str2, h8c h8cVar, i01 i01Var) {
        super(context, null, str, false, str2, false, h8cVar);
        this.T2 = i01Var;
    }

    @Override // jxa
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (z) {
            if (mv6Var == null || mv6Var.m() != 1) {
                a0 = xo6.a0(null, null, 2131748826, xo6.G(mv6Var == null ? 1 : mv6Var.m(), "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) mv6Var.n(0)).id;
                a0 = (j == 0 || j == hwc.h(this.a).e()) ? xo6.M0(2131748824, null) : xo6.a0(null, null, 2131748823, pq7.v1(this.a).D1(j, true));
            }
            w51 Q = new d61(this.T2.H, this.K0).Q(R.raw.forward, 36, cn.W2(a0));
            Q.s = false;
            Q.j();
        }
    }
}
