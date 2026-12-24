// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class db9 extends jxa {
    public final /* synthetic */ e T2;
    public final /* synthetic */ dza U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db9(dza dzaVar, Context context, String str, String str2, h8c h8cVar, e eVar) {
        super(context, null, str, false, str2, false, h8cVar);
        this.U2 = dzaVar;
        this.T2 = eVar;
    }

    @Override // jxa
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        d61 b0;
        if (!z || (b0 = d61.b0(this.T2)) == null) {
            return;
        }
        if (mv6Var.m() == 1) {
            long j = mv6Var.j(0);
            if (j == hwc.h(this.a).n) {
                w51 G = b0.G(R.raw.saved_messages, 5000, cn.W2(xo6.a0(null, null, 2131749669, new Object[0])));
                G.s = false;
                G.j();
            } else {
                int i2 = this.a;
                if (j < 0) {
                    w51 G2 = b0.G(R.raw.forward, 5000, cn.W2(xo6.a0(null, null, 2131749673, tL_forumTopic != null ? tL_forumTopic.title : pq7.v1(i2).N0(Long.valueOf(-j)).title)));
                    G2.s = false;
                    G2.j();
                } else {
                    w51 G3 = b0.G(R.raw.forward, 5000, cn.W2(xo6.a0(null, null, 2131749673, pq7.v1(i2).a2(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            w51 Q = b0.Q(R.raw.forward, 36, cn.W2(xo6.G(mv6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(mv6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            this.U2.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }
}
