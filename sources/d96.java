// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class d96 extends zja {
    public final /* synthetic */ h96 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d96(h96 h96Var, Context context, String str, String str2, stb stbVar) {
        super(context, null, str, false, str2, false, stbVar);
        this.Q2 = h96Var;
    }

    @Override // zja
    public final void G0(bm6 bm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (z) {
            if (bm6Var == null || bm6Var.m() != 1) {
                a0 = qf6.a0(null, null, 2131748933, qf6.G(i, "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) bm6Var.n(0)).id;
                a0 = (j == 0 || j == ygc.h(this.a).e()) ? qf6.M0(2131748931, null) : qf6.a0(null, null, 2131748930, ah7.s1(this.a).A1(j, true));
            }
            this.Q2.e(pl.U2(a0));
        }
    }
}
