// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class n0c extends wna {
    public final /* synthetic */ p0c Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0c(p0c p0cVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = p0cVar;
    }

    @Override // wna
    public final void G0(wo6 wo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = wo6Var.m();
            a1c a1cVar = this.Q2.a;
            if (m == 1) {
                a1cVar.n0.m(((TLRPC.Dialog) wo6Var.n(0)).id, Integer.valueOf(i), 61);
            } else {
                a1cVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(wo6Var.m()), null, null);
            }
        }
    }
}
