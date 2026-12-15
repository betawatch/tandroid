// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class tb6 extends qna {
    public final /* synthetic */ xb6 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb6(xb6 xb6Var, Context context, String str, String str2, rxb rxbVar) {
        super(context, null, str, false, str2, false, rxbVar);
        this.Q2 = xb6Var;
    }

    @Override // qna
    public final void G0(ro6 ro6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (z) {
            if (ro6Var == null || ro6Var.m() != 1) {
                a0 = fi6.a0(null, null, 2131748908, fi6.G(i, "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) ro6Var.n(0)).id;
                a0 = (j == 0 || j == wkc.h(this.a).e()) ? fi6.M0(2131748906, null) : fi6.a0(null, null, 2131748905, ij7.s1(this.a).A1(j, true));
            }
            this.Q2.f(bm.V2(a0));
        }
    }
}
