// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class v extends jxa {
    public final /* synthetic */ a1 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(a1 a1Var, Context context, String str, String str2, h8c h8cVar) {
        super(context, null, str, false, str2, false, h8cVar);
        this.T2 = a1Var;
    }

    @Override // jxa
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        FrameLayout frameLayout = this.T2.C2;
        if (z) {
            d61 d61Var = new d61(frameLayout, this.K0);
            if (mv6Var.m() == 1) {
                long j = mv6Var.j(0);
                if (j == hwc.h(this.a).n) {
                    w51 G = d61Var.G(R.raw.saved_messages, 5000, cn.W2(xo6.a0(null, null, 2131754964, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        w51 G2 = d61Var.G(R.raw.forward, 5000, cn.W2(xo6.a0(null, null, 2131754968, tL_forumTopic != null ? tL_forumTopic.title : pq7.v1(i2).N0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        w51 G3 = d61Var.G(R.raw.forward, 5000, cn.W2(xo6.a0(null, null, 2131754968, pq7.v1(i2).a2(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                w51 Q = d61Var.Q(R.raw.forward, 36, cn.W2(xo6.G(mv6Var.m(), "AIEditorStyleSharedToManyChats", Integer.valueOf(mv6Var.m()))));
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
