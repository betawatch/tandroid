// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class pq6 extends qna {
    public final /* synthetic */ qq6 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pq6(qq6 qq6Var, Context context, String str, String str2, rxb rxbVar) {
        super(context, null, str, false, str2, false, rxbVar);
        this.Q2 = qq6Var;
    }

    @Override // qna
    public final void G0(ro6 ro6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        tq6 tq6Var = this.Q2.L;
        if (z) {
            if (ro6Var == null || ro6Var.m() != 1) {
                a0 = fi6.a0(null, null, 2131748908, fi6.G(i, "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) ro6Var.n(0)).id;
                a0 = (j == 0 || j == tq6Var.getUserConfig().e()) ? fi6.M0(2131748906, null) : fi6.a0(null, null, 2131748905, tq6Var.getMessagesController().A1(j, true));
            }
            e41 Q = m41.b0(tq6Var).Q(R.raw.forward, 36, bm.V2(a0));
            Q.s = false;
            Q.k(true);
        }
    }
}
