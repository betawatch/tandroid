// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dw8 extends dha {
    public final /* synthetic */ e U2;
    public final /* synthetic */ xia V2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dw8(xia xiaVar, Context context, String str, String str2, wqb wqbVar, e eVar) {
        super(context, null, str, false, str2, false, wqbVar);
        this.V2 = xiaVar;
        this.U2 = eVar;
    }

    @Override // dha
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        d41 b0;
        if (!z || (b0 = d41.b0(this.U2)) == null) {
            return;
        }
        if (zj6Var.m() == 1) {
            long j = zj6Var.j(0);
            if (j == aec.h(this.a).n) {
                v31 G = b0.G(R.raw.saved_messages, 5000, hm.S2(nd6.a0(null, null, 2131749716, new Object[0])));
                G.s = false;
                G.j();
            } else {
                int i2 = this.a;
                if (j < 0) {
                    v31 G2 = b0.G(R.raw.forward, 5000, hm.S2(nd6.a0(null, null, 2131749720, tL_forumTopic != null ? tL_forumTopic.title : ye7.t1(i2).N0(Long.valueOf(-j)).title)));
                    G2.s = false;
                    G2.j();
                } else {
                    v31 G3 = b0.G(R.raw.forward, 5000, hm.S2(nd6.a0(null, null, 2131749720, ye7.t1(i2).Y1(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            v31 Q = b0.Q(R.raw.forward, 36, hm.S2(nd6.G(zj6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(zj6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            this.V2.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }
}
