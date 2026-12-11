// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class o19 extends gma {
    public final /* synthetic */ e Q2;
    public final /* synthetic */ aoa R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o19(aoa aoaVar, Context context, String str, String str2, ewb ewbVar, e eVar) {
        super(context, null, str, false, str2, false, ewbVar);
        this.R2 = aoaVar;
        this.Q2 = eVar;
    }

    @Override // gma
    public final void G0(vn6 vn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        m41 b0;
        if (!z || (b0 = m41.b0(this.Q2)) == null) {
            return;
        }
        if (vn6Var.m() == 1) {
            long j = vn6Var.j(0);
            if (j == djc.h(this.a).n) {
                e41 G = b0.G(R.raw.saved_messages, 5000, am.V2(jh6.a0(null, null, 2131749743, new Object[0])));
                G.s = false;
                G.j();
            } else {
                int i2 = this.a;
                if (j < 0) {
                    e41 G2 = b0.G(R.raw.forward, 5000, am.V2(jh6.a0(null, null, 2131749747, tL_forumTopic != null ? tL_forumTopic.title : li7.s1(i2).M0(Long.valueOf(-j)).title)));
                    G2.s = false;
                    G2.j();
                } else {
                    e41 G3 = b0.G(R.raw.forward, 5000, am.V2(jh6.a0(null, null, 2131749747, li7.s1(i2).X1(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            e41 Q = b0.Q(R.raw.forward, 36, am.V2(jh6.G(vn6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(vn6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            this.R2.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }
}
