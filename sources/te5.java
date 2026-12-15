// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class te5 extends qna {
    public final /* synthetic */ sf5 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te5(sf5 sf5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.Q2 = sf5Var;
    }

    @Override // qna
    public final void G0(ro6 ro6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = ro6Var.m();
            sf5 sf5Var = this.Q2;
            if (m == 1) {
                sf5Var.X0().m(((TLRPC.Dialog) ro6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                sf5Var.X0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(ro6Var.m()), null, null);
            }
        }
    }
}
