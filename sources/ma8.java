// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ma8 extends zja {
    public final /* synthetic */ ob8 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma8(ob8 ob8Var, Context context, String str, String str2, boolean z, nv0 nv0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, nv0Var);
        this.Q2 = ob8Var;
    }

    @Override // zja, ky0
    public final void E() {
        super.E();
        this.Q2.T2 = null;
    }

    @Override // zja
    public final void G0(am6 am6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            ob8 ob8Var = this.Q2;
            b41 b41Var = new b41(ob8Var.W0, this.H0);
            if (am6Var.m() == 1) {
                long j = am6Var.j(0);
                if (j == ygc.h(this.a).n) {
                    t31 G = b41Var.G(R.raw.saved_messages, 5000, ol.T2(pf6.a0(null, null, 2131744103, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        t31 G2 = b41Var.G(R.raw.forward, 5000, ol.T2(pf6.a0(null, null, 2131744116, tL_forumTopic != null ? tL_forumTopic.title : zg7.s1(i2).M0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        t31 G3 = b41Var.G(R.raw.forward, 5000, ol.T2(pf6.a0(null, null, 2131744116, zg7.s1(i2).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                t31 Q = b41Var.Q(R.raw.forward, 36, ol.T2(pf6.G(am6Var.m(), "StorySharedToManyChats", Integer.valueOf(am6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                ob8Var.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }

    @Override // zja
    public final void H0(View view) {
        this.Q2.d1();
    }
}
