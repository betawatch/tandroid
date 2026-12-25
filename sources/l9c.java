// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class l9c extends jwa {
    public final /* synthetic */ n9c T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9c(n9c n9cVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.T2 = n9cVar;
    }

    @Override // jwa
    public final void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = jv6Var.m();
            y9c y9cVar = this.T2.a;
            if (m == 1) {
                y9cVar.q0.m(((TLRPC.Dialog) jv6Var.n(0)).id, Integer.valueOf(i), 61);
            } else {
                y9cVar.q0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(jv6Var.m()), null, null);
            }
        }
    }
}
