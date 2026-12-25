// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class jl8 extends jwa {
    public final /* synthetic */ jm8 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl8(jm8 jm8Var, Context context, String str, String str2, boolean z, kx0 kx0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, kx0Var);
        this.T2 = jm8Var;
    }

    @Override // jwa, h01
    public final void D() {
        super.D();
        this.T2.D2 = null;
    }

    @Override // jwa
    public final void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            jm8 jm8Var = this.T2;
            b61 b61Var = new b61(jm8Var.G0, this.K0);
            if (jv6Var.m() == 1) {
                long j = jv6Var.j(0);
                if (j == yuc.h(this.a).n) {
                    u51 G = b61Var.G(R.raw.saved_messages, 5000, cn.W2(uo6.a0(null, null, 2131743913, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        u51 G2 = b61Var.G(R.raw.forward, 5000, cn.W2(uo6.a0(null, null, 2131743926, tL_forumTopic != null ? tL_forumTopic.title : cq7.w1(i2).O0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        u51 G3 = b61Var.G(R.raw.forward, 5000, cn.W2(uo6.a0(null, null, 2131743926, cq7.w1(i2).b2(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                u51 Q = b61Var.Q(R.raw.forward, 36, cn.W2(uo6.G(jv6Var.m(), "StorySharedToManyChats", Integer.valueOf(jv6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                jm8Var.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }

    @Override // jwa
    public final void I0(View view) {
        this.T2.V0();
    }
}
