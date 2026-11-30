// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class s88 extends dia {
    public final /* synthetic */ t98 U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s88(t98 t98Var, Context context, String str, String str2, boolean z, pu0 pu0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, pu0Var);
        this.U2 = t98Var;
    }

    @Override // dia, nx0
    public final void H() {
        super.H();
        this.U2.P2 = null;
    }

    @Override // dia
    public final void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            t98 t98Var = this.U2;
            e31 e31Var = new e31(t98Var.S0, this.J0);
            if (ik6Var.m() == 1) {
                long j = ik6Var.j(0);
                if (j == wec.h(this.a).n) {
                    w21 G = e31Var.G(R.raw.saved_messages, 5000, hl.T2(xd6.a0(null, null, 2131744109, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        w21 G2 = e31Var.G(R.raw.forward, 5000, hl.T2(xd6.a0(null, null, 2131744122, tL_forumTopic != null ? tL_forumTopic.title : ef7.s1(i2).M0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        w21 G3 = e31Var.G(R.raw.forward, 5000, hl.T2(xd6.a0(null, null, 2131744122, ef7.s1(i2).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                w21 Q = e31Var.Q(R.raw.forward, 36, hl.T2(xd6.G(ik6Var.m(), "StorySharedToManyChats", Integer.valueOf(ik6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                t98Var.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }

    @Override // dia
    public final void N0(View view) {
        this.U2.b1();
    }
}
