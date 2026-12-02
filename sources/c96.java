// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class c96 extends zja {
    public final /* synthetic */ g96 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c96(g96 g96Var, Context context, String str, String str2, stb stbVar) {
        super(context, null, str, false, str2, false, stbVar);
        this.Q2 = g96Var;
    }

    @Override // zja
    public final void G0(am6 am6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (z) {
            if (am6Var == null || am6Var.m() != 1) {
                a0 = pf6.a0(null, null, 2131748933, pf6.G(i, "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) am6Var.n(0)).id;
                a0 = (j == 0 || j == ygc.h(this.a).e()) ? pf6.M0(2131748931, null) : pf6.a0(null, null, 2131748930, zg7.s1(this.a).A1(j, true));
            }
            this.Q2.e(ol.T2(a0));
        }
    }
}
