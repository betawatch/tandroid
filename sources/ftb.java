// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ftb extends dha {
    public final /* synthetic */ htb U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ftb(htb htbVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.U2 = htbVar;
    }

    @Override // dha
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = zj6Var.m();
            stb stbVar = this.U2.a;
            if (m == 1) {
                stbVar.n0.m(((TLRPC.Dialog) zj6Var.n(0)).id, Integer.valueOf(i), 61);
            } else {
                stbVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(zj6Var.m()), null, null);
            }
        }
    }
}
