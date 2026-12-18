// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class v extends tva {
    public final /* synthetic */ a1 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(a1 a1Var, Context context, String str, String str2, f6c f6cVar) {
        super(context, null, str, false, str2, false, f6cVar);
        this.T2 = a1Var;
    }

    @Override // tva
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        FrameLayout frameLayout = this.T2.C2;
        if (z) {
            d51 d51Var = new d51(frameLayout, this.K0);
            if (cu6Var.m() == 1) {
                long j = cu6Var.j(0);
                if (j == ztc.h(this.a).n) {
                    w41 G = d51Var.G(R.raw.saved_messages, 5000, cm.V2(on6.a0(null, null, 2131754964, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        w41 G2 = d51Var.G(R.raw.forward, 5000, cm.V2(on6.a0(null, null, 2131754968, tL_forumTopic != null ? tL_forumTopic.title : ep7.s1(i2).M0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        w41 G3 = d51Var.G(R.raw.forward, 5000, cm.V2(on6.a0(null, null, 2131754968, ep7.s1(i2).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                w41 Q = d51Var.Q(R.raw.forward, 36, cm.V2(on6.G(cu6Var.m(), "AIEditorStyleSharedToManyChats", Integer.valueOf(cu6Var.m()))));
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
