// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class c76 extends dha {
    public final /* synthetic */ g76 U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c76(g76 g76Var, Context context, String str, String str2, wqb wqbVar) {
        super(context, null, str, false, str2, false, wqbVar);
        this.U2 = g76Var;
    }

    @Override // dha
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (z) {
            if (zj6Var == null || zj6Var.m() != 1) {
                a0 = nd6.a0(null, null, 2131748909, nd6.G(i, "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) zj6Var.n(0)).id;
                a0 = (j == 0 || j == aec.h(this.a).e()) ? nd6.M0(2131748907, null) : nd6.a0(null, null, 2131748906, ye7.t1(this.a).B1(j, true));
            }
            this.U2.e(hm.S2(a0));
        }
    }
}
