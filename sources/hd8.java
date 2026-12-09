// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hd8 extends nma {
    public final /* synthetic */ ie8 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd8(ie8 ie8Var, Context context, String str, String str2, boolean z, yv0 yv0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, yv0Var);
        this.Q2 = ie8Var;
    }

    @Override // nma, vy0
    public final void F() {
        super.F();
        this.Q2.z2 = null;
    }

    @Override // nma
    public final void G0(wn6 wn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            ie8 ie8Var = this.Q2;
            m41 m41Var = new m41(ie8Var.C0, this.H0);
            if (wn6Var.m() == 1) {
                long j = wn6Var.j(0);
                if (j == njc.h(this.a).n) {
                    e41 G = m41Var.G(R.raw.saved_messages, 5000, bm.V2(kh6.a0(null, null, 2131744050, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        e41 G2 = m41Var.G(R.raw.forward, 5000, bm.V2(kh6.a0(null, null, 2131744063, tL_forumTopic != null ? tL_forumTopic.title : xi7.s1(i2).M0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        e41 G3 = m41Var.G(R.raw.forward, 5000, bm.V2(kh6.a0(null, null, 2131744063, xi7.s1(i2).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                e41 Q = m41Var.Q(R.raw.forward, 36, bm.V2(kh6.G(wn6Var.m(), "StorySharedToManyChats", Integer.valueOf(wn6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                ie8Var.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }

    @Override // nma
    public final void H0(View view) {
        this.Q2.V0();
    }
}
