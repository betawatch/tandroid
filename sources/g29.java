// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class g29 extends rma {
    public final /* synthetic */ e T2;
    public final /* synthetic */ loa U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g29(loa loaVar, Context context, String str, String str2, wie wieVar, e eVar) {
        super(context, null, str, false, str2, false, wieVar);
        this.U2 = loaVar;
        this.T2 = eVar;
    }

    @Override // rma
    public final void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        u41 b0;
        if (!z || (b0 = u41.b0(this.T2)) == null) {
            return;
        }
        if (xo6Var.m() == 1) {
            long j = xo6Var.j(0);
            if (j == b6f.h(this.a).n) {
                n41 G = b0.G(R.raw.saved_messages, 5000, nm.X2(ki6.a0(null, null, 2131749668, new Object[0])));
                G.s = false;
                G.j();
            } else {
                int i2 = this.a;
                if (j < 0) {
                    n41 G2 = b0.G(R.raw.forward, 5000, nm.X2(ki6.a0(null, null, 2131749672, tL_forumTopic != null ? tL_forumTopic.title : gj7.w1(i2).O0(Long.valueOf(-j)).title)));
                    G2.s = false;
                    G2.j();
                } else {
                    n41 G3 = b0.G(R.raw.forward, 5000, nm.X2(ki6.a0(null, null, 2131749672, gj7.w1(i2).b2(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            n41 Q = b0.Q(R.raw.forward, 36, nm.X2(ki6.G(xo6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(xo6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            this.U2.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }
}
