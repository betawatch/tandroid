// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sf5 extends noa {
    public final /* synthetic */ og5 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sf5(og5 og5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.T2 = og5Var;
    }

    @Override // noa
    public final void H0(sp6 sp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = sp6Var.m();
            og5 og5Var = this.T2;
            if (m == 1) {
                og5Var.Y0().m(((g0c) sp6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                og5Var.Y0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(sp6Var.m()), null, null);
            }
        }
    }
}
