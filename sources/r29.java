// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class r29 extends qna {
    public final /* synthetic */ e Q2;
    public final /* synthetic */ ipa R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r29(ipa ipaVar, Context context, String str, String str2, rxb rxbVar, e eVar) {
        super(context, null, str, false, str2, false, rxbVar);
        this.R2 = ipaVar;
        this.Q2 = eVar;
    }

    @Override // qna
    public final void G0(ro6 ro6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        m41 b0;
        if (!z || (b0 = m41.b0(this.Q2)) == null) {
            return;
        }
        if (ro6Var.m() == 1) {
            long j = ro6Var.j(0);
            if (j == wkc.h(this.a).n) {
                e41 G = b0.G(R.raw.saved_messages, 5000, bm.V2(fi6.a0(null, null, 2131749739, new Object[0])));
                G.s = false;
                G.j();
            } else {
                int i2 = this.a;
                if (j < 0) {
                    e41 G2 = b0.G(R.raw.forward, 5000, bm.V2(fi6.a0(null, null, 2131749743, tL_forumTopic != null ? tL_forumTopic.title : ij7.s1(i2).M0(Long.valueOf(-j)).title)));
                    G2.s = false;
                    G2.j();
                } else {
                    e41 G3 = b0.G(R.raw.forward, 5000, bm.V2(fi6.a0(null, null, 2131749743, ij7.s1(i2).X1(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            e41 Q = b0.Q(R.raw.forward, 36, bm.V2(fi6.G(ro6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(ro6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            this.R2.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }
}
