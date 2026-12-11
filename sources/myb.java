// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class myb extends gma {
    public final /* synthetic */ oyb Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public myb(oyb oybVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = oybVar;
    }

    @Override // gma
    public final void G0(vn6 vn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = vn6Var.m();
            zyb zybVar = this.Q2.a;
            if (m == 1) {
                zybVar.n0.m(((TLRPC.Dialog) vn6Var.n(0)).id, Integer.valueOf(i), 61);
            } else {
                zybVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(vn6Var.m()), null, null);
            }
        }
    }
}
