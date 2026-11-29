// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class da5 extends dha {
    public final /* synthetic */ db5 U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da5(db5 db5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.U2 = db5Var;
    }

    @Override // dha
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = zj6Var.m();
            db5 db5Var = this.U2;
            if (m == 1) {
                db5Var.d1().m(((TLRPC.Dialog) zj6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                db5Var.d1().k(0L, 41, Integer.valueOf(i), Integer.valueOf(zj6Var.m()), null, null);
            }
        }
    }
}
