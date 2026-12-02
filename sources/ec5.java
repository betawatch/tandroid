// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ec5 extends zja {
    public final /* synthetic */ ed5 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec5(ed5 ed5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.Q2 = ed5Var;
    }

    @Override // zja
    public final void G0(am6 am6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = am6Var.m();
            ed5 ed5Var = this.Q2;
            if (m == 1) {
                ed5Var.X0().m(((TLRPC.Dialog) am6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                ed5Var.X0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(am6Var.m()), null, null);
            }
        }
    }
}
