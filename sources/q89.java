// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class q89 extends rc9 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ rtb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ x89 h;

    public q89(x89 x89Var, int i, Context context, rtb rtbVar, boolean z) {
        this.h = x89Var;
        this.c = i;
        this.d = context;
        this.e = rtbVar;
        this.f = z;
    }

    @Override // rc9
    public final int b() {
        x89 x89Var = this.h;
        return x89Var.n.size() + ((x89Var.I.isEmpty() || yg7.s1(this.c).L3()) ? 0 : 1);
    }

    @Override // rc9
    public final int d(int i) {
        return i < this.h.n.size() ? 0 : 1;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        if (od9Var.f == 0) {
            ((m89) od9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        FrameLayout m89Var;
        if (i != 0) {
            x89 x89Var = this.h;
            n77 n77Var = x89Var.K;
            if (n77Var == null) {
                x89Var.e();
            } else if (n77Var.getParent() != null) {
                ((ViewGroup) x89Var.K.getParent()).removeView(x89Var.K);
            }
            Context context = this.d;
            m89Var = new FrameLayout(context);
            View view = new View(context);
            uub.i(view, uub.K(0.06f, wtb.E8), this.e);
            m89Var.addView(view, sye.c(8.0f, -1));
            m89Var.addView(x89Var.K, sye.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            m89Var = new m89(0, this.c, this.e, this.d, true, this.f);
        }
        return new vb9(m89Var);
    }
}
