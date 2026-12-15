// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class j0c extends tna {
    public final /* synthetic */ l0c Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0c(l0c l0cVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = l0cVar;
    }

    @Override // tna
    public final void G0(to6 to6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = to6Var.m();
            w0c w0cVar = this.Q2.a;
            if (m == 1) {
                w0cVar.n0.m(((TLRPC.Dialog) to6Var.n(0)).id, Integer.valueOf(i), 61);
            } else {
                w0cVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(to6Var.m()), null, null);
            }
        }
    }
}
