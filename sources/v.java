// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v extends bwa {
    public final /* synthetic */ a1 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(a1 a1Var, Context context, String str, String str2, bqd bqdVar) {
        super(context, null, str, false, str2, false, bqdVar);
        this.T2 = a1Var;
    }

    @Override // bwa
    public final void H0(dv6 dv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        FrameLayout frameLayout = this.T2.C2;
        if (z) {
            w51 w51Var = new w51(frameLayout, this.K0);
            if (dv6Var.m() == 1) {
                long j = dv6Var.j(0);
                if (j == aee.h(this.a).n) {
                    p51 G = w51Var.G(R.raw.saved_messages, 5000, an.X2(oo6.a0(null, null, 2131754964, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        p51 G2 = w51Var.G(R.raw.forward, 5000, an.X2(oo6.a0(null, null, 2131754968, tL_forumTopic != null ? tL_forumTopic.title : wp7.w1(i2).O0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        p51 G3 = w51Var.G(R.raw.forward, 5000, an.X2(oo6.a0(null, null, 2131754968, wp7.w1(i2).b2(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                p51 Q = w51Var.Q(R.raw.forward, 36, an.X2(oo6.G(dv6Var.m(), "AIEditorStyleSharedToManyChats", Integer.valueOf(dv6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                frameLayout.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }
}
