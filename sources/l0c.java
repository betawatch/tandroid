// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class l0c extends una {
    public final /* synthetic */ n0c Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0c(n0c n0cVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = n0cVar;
    }

    @Override // una
    public final void G0(uo6 uo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = uo6Var.m();
            y0c y0cVar = this.Q2.a;
            if (m == 1) {
                y0cVar.n0.m(((TLRPC.Dialog) uo6Var.n(0)).id, Integer.valueOf(i), 61);
            } else {
                y0cVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(uo6Var.m()), null, null);
            }
        }
    }
}
