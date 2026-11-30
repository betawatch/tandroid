// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dx8 extends dia {
    public final /* synthetic */ e U2;
    public final /* synthetic */ wja V2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dx8(wja wjaVar, Context context, String str, String str2, trb trbVar, e eVar) {
        super(context, null, str, false, str2, false, trbVar);
        this.V2 = wjaVar;
        this.U2 = eVar;
    }

    @Override // dia
    public final void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        e31 b0;
        if (!z || (b0 = e31.b0(this.U2)) == null) {
            return;
        }
        if (ik6Var.m() == 1) {
            long j = ik6Var.j(0);
            if (j == wec.h(this.a).n) {
                w21 G = b0.G(R.raw.saved_messages, 5000, hl.T2(xd6.a0(null, null, 2131749740, new Object[0])));
                G.s = false;
                G.j();
            } else {
                int i2 = this.a;
                if (j < 0) {
                    w21 G2 = b0.G(R.raw.forward, 5000, hl.T2(xd6.a0(null, null, 2131749744, tL_forumTopic != null ? tL_forumTopic.title : ef7.s1(i2).M0(Long.valueOf(-j)).title)));
                    G2.s = false;
                    G2.j();
                } else {
                    w21 G3 = b0.G(R.raw.forward, 5000, hl.T2(xd6.a0(null, null, 2131749744, ef7.s1(i2).X1(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            w21 Q = b0.Q(R.raw.forward, 36, hl.T2(xd6.G(ik6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(ik6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            this.V2.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }
}
