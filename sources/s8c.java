// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class s8c extends tva {
    public final /* synthetic */ u8c T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8c(u8c u8cVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.T2 = u8cVar;
    }

    @Override // tva
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = cu6Var.m();
            f9c f9cVar = this.T2.a;
            if (m == 1) {
                f9cVar.q0.m(((TLRPC.Dialog) cu6Var.n(0)).id, Integer.valueOf(i), 61);
            } else {
                f9cVar.q0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(cu6Var.m()), null, null);
            }
        }
    }
}
