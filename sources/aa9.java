// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class aa9 extends bwa {
    public final /* synthetic */ e T2;
    public final /* synthetic */ vxa U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa9(vxa vxaVar, Context context, String str, String str2, bqd bqdVar, e eVar) {
        super(context, null, str, false, str2, false, bqdVar);
        this.U2 = vxaVar;
        this.T2 = eVar;
    }

    @Override // bwa
    public final void H0(dv6 dv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        w51 b0;
        if (!z || (b0 = w51.b0(this.T2)) == null) {
            return;
        }
        if (dv6Var.m() == 1) {
            long j = dv6Var.j(0);
            if (j == aee.h(this.a).n) {
                p51 G = b0.G(R.raw.saved_messages, 5000, an.X2(oo6.a0(null, null, 2131749668, new Object[0])));
                G.s = false;
                G.j();
            } else {
                int i2 = this.a;
                if (j < 0) {
                    p51 G2 = b0.G(R.raw.forward, 5000, an.X2(oo6.a0(null, null, 2131749672, tL_forumTopic != null ? tL_forumTopic.title : wp7.w1(i2).O0(Long.valueOf(-j)).title)));
                    G2.s = false;
                    G2.j();
                } else {
                    p51 G3 = b0.G(R.raw.forward, 5000, an.X2(oo6.a0(null, null, 2131749672, wp7.w1(i2).b2(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            p51 Q = b0.Q(R.raw.forward, 36, an.X2(oo6.G(dv6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(dv6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            this.U2.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }
}
