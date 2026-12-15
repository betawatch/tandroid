// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class mc9 extends lg9 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ cyb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ tc9 h;

    public mc9(tc9 tc9Var, int i, Context context, cyb cybVar, boolean z) {
        this.h = tc9Var;
        this.c = i;
        this.d = context;
        this.e = cybVar;
        this.f = z;
    }

    @Override // lg9
    public final int b() {
        tc9 tc9Var = this.h;
        return tc9Var.n.size() + ((tc9Var.I.isEmpty() || oj7.s1(this.c).N3()) ? 0 : 1);
    }

    @Override // lg9
    public final int d(int i) {
        return i < this.h.n.size() ? 0 : 1;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        if (hh9Var.f == 0) {
            ((ic9) hh9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        FrameLayout ic9Var;
        if (i != 0) {
            tc9 tc9Var = this.h;
            y97 y97Var = tc9Var.K;
            if (y97Var == null) {
                tc9Var.e();
            } else if (y97Var.getParent() != null) {
                ((ViewGroup) tc9Var.K.getParent()).removeView(tc9Var.K);
            }
            Context context = this.d;
            ic9Var = new FrameLayout(context);
            View view = new View(context);
            izb.i(view, izb.K(0.06f, gyb.y8), this.e);
            ic9Var.addView(view, l3f.c(8.0f, -1));
            ic9Var.addView(tc9Var.K, l3f.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            ic9Var = new ic9(0, this.c, this.e, this.d, true, this.f);
        }
        return new qf9(ic9Var);
    }
}
