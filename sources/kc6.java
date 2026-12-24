// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class kc6 extends tpa {
    public final /* synthetic */ oc6 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc6(oc6 oc6Var, Context context, String str, String str2, k0c k0cVar) {
        super(context, null, str, false, str2, false, k0cVar);
        this.Q2 = oc6Var;
    }

    @Override // tpa
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (z) {
            if (kp6Var == null || kp6Var.m() != 1) {
                a0 = wi6.a0(null, null, 2131748859, wi6.G(i, "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) kp6Var.n(0)).id;
                a0 = (j == 0 || j == znc.h(this.a).e()) ? wi6.M0(2131748857, null) : wi6.a0(null, null, 2131748856, pk7.u1(this.a).C1(j, true));
            }
            this.Q2.f(bm.W2(a0));
        }
    }
}
