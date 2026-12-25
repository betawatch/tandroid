// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class v extends jwa {
    public final /* synthetic */ a1 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(a1 a1Var, Context context, String str, String str2, z6c z6cVar) {
        super(context, null, str, false, str2, false, z6cVar);
        this.T2 = a1Var;
    }

    @Override // jwa
    public final void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        FrameLayout frameLayout = this.T2.C2;
        if (z) {
            b61 b61Var = new b61(frameLayout, this.K0);
            if (jv6Var.m() == 1) {
                long j = jv6Var.j(0);
                if (j == yuc.h(this.a).n) {
                    u51 G = b61Var.G(R.raw.saved_messages, 5000, cn.W2(uo6.a0(null, null, 2131754964, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        u51 G2 = b61Var.G(R.raw.forward, 5000, cn.W2(uo6.a0(null, null, 2131754968, tL_forumTopic != null ? tL_forumTopic.title : cq7.w1(i2).O0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        u51 G3 = b61Var.G(R.raw.forward, 5000, cn.W2(uo6.a0(null, null, 2131754968, cq7.w1(i2).b2(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                u51 Q = b61Var.Q(R.raw.forward, 36, cn.W2(uo6.G(jv6Var.m(), "AIEditorStyleSharedToManyChats", Integer.valueOf(jv6Var.m()))));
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
