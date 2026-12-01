// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fvb extends ija {
    public final /* synthetic */ hvb Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fvb(hvb hvbVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = hvbVar;
    }

    @Override // ija
    public final void G0(gl6 gl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = gl6Var.m();
            svb svbVar = this.Q2.a;
            if (m == 1) {
                svbVar.n0.m(((TLRPC.Dialog) gl6Var.n(0)).id, Integer.valueOf(i), 61);
            } else {
                svbVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(gl6Var.m()), null, null);
            }
        }
    }
}
