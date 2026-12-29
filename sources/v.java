// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class v extends noa {
    public final /* synthetic */ a1 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(a1 a1Var, Context context, String str, String str2, ule uleVar) {
        super(context, null, str, false, str2, false, uleVar);
        this.T2 = a1Var;
    }

    @Override // noa
    public final void H0(sp6 sp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        FrameLayout frameLayout = this.T2.C2;
        if (z) {
            v41 v41Var = new v41(frameLayout, this.K0);
            if (sp6Var.m() == 1) {
                long j = sp6Var.j(0);
                if (j == t9f.h(this.a).n) {
                    o41 G = v41Var.G(R.raw.saved_messages, 5000, nm.X2(fj6.a0(null, null, 2131754964, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        o41 G2 = v41Var.G(R.raw.forward, 5000, nm.X2(fj6.a0(null, null, 2131754968, tL_forumTopic != null ? tL_forumTopic.title : mk7.w1(i2).O0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        o41 G3 = v41Var.G(R.raw.forward, 5000, nm.X2(fj6.a0(null, null, 2131754968, mk7.w1(i2).b2(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                o41 Q = v41Var.Q(R.raw.forward, 36, nm.X2(fj6.G(sp6Var.m(), "AIEditorStyleSharedToManyChats", Integer.valueOf(sp6Var.m()))));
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
