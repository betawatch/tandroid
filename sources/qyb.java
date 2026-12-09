// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qyb extends nma {
    public final /* synthetic */ syb Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qyb(syb sybVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = sybVar;
    }

    @Override // nma
    public final void G0(wn6 wn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = wn6Var.m();
            dzb dzbVar = this.Q2.a;
            if (m == 1) {
                dzbVar.n0.m(((TLRPC.Dialog) wn6Var.n(0)).id, Integer.valueOf(i), 61);
            } else {
                dzbVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(wn6Var.m()), null, null);
            }
        }
    }
}
