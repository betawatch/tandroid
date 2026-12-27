// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class fl8 extends bwa {
    public final /* synthetic */ fm8 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl8(fm8 fm8Var, Context context, String str, String str2, boolean z, gx0 gx0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, gx0Var);
        this.T2 = fm8Var;
    }

    @Override // bwa, d01
    public final void C() {
        super.C();
        this.T2.D2 = null;
    }

    @Override // bwa
    public final void H0(dv6 dv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            fm8 fm8Var = this.T2;
            w51 w51Var = new w51(fm8Var.G0, this.K0);
            if (dv6Var.m() == 1) {
                long j = dv6Var.j(0);
                if (j == aee.h(this.a).n) {
                    p51 G = w51Var.G(R.raw.saved_messages, 5000, an.X2(oo6.a0(null, null, 2131743913, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        p51 G2 = w51Var.G(R.raw.forward, 5000, an.X2(oo6.a0(null, null, 2131743926, tL_forumTopic != null ? tL_forumTopic.title : wp7.w1(i2).O0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        p51 G3 = w51Var.G(R.raw.forward, 5000, an.X2(oo6.a0(null, null, 2131743926, wp7.w1(i2).b2(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                p51 Q = w51Var.Q(R.raw.forward, 36, an.X2(oo6.G(dv6Var.m(), "StorySharedToManyChats", Integer.valueOf(dv6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                fm8Var.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }

    @Override // bwa
    public final void I0(View view) {
        this.T2.V0();
    }
}
