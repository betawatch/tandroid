// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class jm8 extends jxa {
    public final /* synthetic */ jn8 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jm8(jn8 jn8Var, Context context, String str, String str2, boolean z, lx0 lx0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, lx0Var);
        this.T2 = jn8Var;
    }

    @Override // jxa, i01
    public final void D() {
        super.D();
        this.T2.D2 = null;
    }

    @Override // jxa
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            jn8 jn8Var = this.T2;
            d61 d61Var = new d61(jn8Var.G0, this.K0);
            if (mv6Var.m() == 1) {
                long j = mv6Var.j(0);
                if (j == hwc.h(this.a).n) {
                    w51 G = d61Var.G(R.raw.saved_messages, 5000, cn.W2(xo6.a0(null, null, 2131743910, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        w51 G2 = d61Var.G(R.raw.forward, 5000, cn.W2(xo6.a0(null, null, 2131743923, tL_forumTopic != null ? tL_forumTopic.title : pq7.v1(i2).N0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        w51 G3 = d61Var.G(R.raw.forward, 5000, cn.W2(xo6.a0(null, null, 2131743923, pq7.v1(i2).a2(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                w51 Q = d61Var.Q(R.raw.forward, 36, cn.W2(xo6.G(mv6Var.m(), "StorySharedToManyChats", Integer.valueOf(mv6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                jn8Var.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }

    @Override // jxa
    public final void I0(View view) {
        this.T2.V0();
    }
}
