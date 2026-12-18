// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gb1 extends tva {
    public final /* synthetic */ jz0 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb1(Context context, String str, String str2, f6c f6cVar, jz0 jz0Var) {
        super(context, null, str, false, str2, false, f6cVar);
        this.T2 = jz0Var;
    }

    @Override // tva
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (z) {
            if (cu6Var == null || cu6Var.m() != 1) {
                a0 = on6.a0(null, null, 2131748872, on6.G(cu6Var == null ? 1 : cu6Var.m(), "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) cu6Var.n(0)).id;
                a0 = (j == 0 || j == ztc.h(this.a).e()) ? on6.M0(2131748870, null) : on6.a0(null, null, 2131748869, ep7.s1(this.a).A1(j, true));
            }
            w41 Q = new d51(this.T2.H, this.K0).Q(R.raw.forward, 36, cm.V2(a0));
            Q.s = false;
            Q.j();
        }
    }
}
