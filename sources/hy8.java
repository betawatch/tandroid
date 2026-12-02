// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class hy8 extends jja {
    public final /* synthetic */ e Q2;
    public final /* synthetic */ cla R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hy8(cla claVar, Context context, String str, String str2, atb atbVar, e eVar) {
        super(context, null, str, false, str2, false, atbVar);
        this.R2 = claVar;
        this.Q2 = eVar;
    }

    @Override // jja
    public final void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        p31 b0;
        if (!z || (b0 = p31.b0(this.Q2)) == null) {
            return;
        }
        if (fl6Var.m() == 1) {
            long j = fl6Var.j(0);
            if (j == dgc.h(this.a).n) {
                h31 G = b0.G(R.raw.saved_messages, 5000, gl.T2(ue6.a0(null, null, 2131749740, new Object[0])));
                G.s = false;
                G.j();
            } else {
                int i2 = this.a;
                if (j < 0) {
                    h31 G2 = b0.G(R.raw.forward, 5000, gl.T2(ue6.a0(null, null, 2131749744, tL_forumTopic != null ? tL_forumTopic.title : fg7.s1(i2).M0(Long.valueOf(-j)).title)));
                    G2.s = false;
                    G2.j();
                } else {
                    h31 G3 = b0.G(R.raw.forward, 5000, gl.T2(ue6.a0(null, null, 2131749744, fg7.s1(i2).X1(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            h31 Q = b0.Q(R.raw.forward, 36, gl.T2(ue6.G(fl6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(fl6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            this.R2.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }
}
