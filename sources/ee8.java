// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ee8 extends una {
    public final /* synthetic */ ff8 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee8(ff8 ff8Var, Context context, String str, String str2, boolean z, yv0 yv0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, yv0Var);
        this.Q2 = ff8Var;
    }

    @Override // una, vy0
    public final void F() {
        super.F();
        this.Q2.A2 = null;
    }

    @Override // una
    public final void G0(uo6 uo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            ff8 ff8Var = this.Q2;
            m41 m41Var = new m41(ff8Var.D0, this.H0);
            if (uo6Var.m() == 1) {
                long j = uo6Var.j(0);
                if (j == glc.h(this.a).n) {
                    e41 G = m41Var.G(R.raw.saved_messages, 5000, bm.V2(ii6.a0(null, null, 2131744020, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        e41 G2 = m41Var.G(R.raw.forward, 5000, bm.V2(ii6.a0(null, null, 2131744033, tL_forumTopic != null ? tL_forumTopic.title : mj7.s1(i2).M0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        e41 G3 = m41Var.G(R.raw.forward, 5000, bm.V2(ii6.a0(null, null, 2131744033, mj7.s1(i2).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                e41 Q = m41Var.Q(R.raw.forward, 36, bm.V2(ii6.G(uo6Var.m(), "StorySharedToManyChats", Integer.valueOf(uo6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                ff8Var.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }

    @Override // una
    public final void H0(View view) {
        this.Q2.V0();
    }
}
