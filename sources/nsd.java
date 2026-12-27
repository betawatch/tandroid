// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nsd extends bwa {
    public final /* synthetic */ psd T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nsd(psd psdVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.T2 = psdVar;
    }

    @Override // bwa
    public final void H0(dv6 dv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = dv6Var.m();
            atd atdVar = this.T2.a;
            if (m == 1) {
                atdVar.q0.m(((TLRPC.Dialog) dv6Var.n(0)).id, Integer.valueOf(i), 61);
            } else {
                atdVar.q0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(dv6Var.m()), null, null);
            }
        }
    }
}
