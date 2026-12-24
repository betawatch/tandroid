// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ie9 extends gi9 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ k0c e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ pe9 h;

    public ie9(pe9 pe9Var, int i, Context context, k0c k0cVar, boolean z) {
        this.h = pe9Var;
        this.c = i;
        this.d = context;
        this.e = k0cVar;
        this.f = z;
    }

    @Override // gi9
    public final int b() {
        pe9 pe9Var = this.h;
        return pe9Var.n.size() + ((pe9Var.I.isEmpty() || pk7.u1(this.c).P3()) ? 0 : 1);
    }

    @Override // gi9
    public final int d(int i) {
        return i < this.h.n.size() ? 0 : 1;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        if (cj9Var.f == 0) {
            ((ee9) cj9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        FrameLayout ee9Var;
        if (i != 0) {
            pe9 pe9Var = this.h;
            ab7 ab7Var = pe9Var.K;
            if (ab7Var == null) {
                pe9Var.e();
            } else if (ab7Var.getParent() != null) {
                ((ViewGroup) pe9Var.K.getParent()).removeView(pe9Var.K);
            }
            Context context = this.d;
            ee9Var = new FrameLayout(context);
            View view = new View(context);
            r1c.i(view, r1c.K(0.06f, p0c.y8), this.e);
            ee9Var.addView(view, o6f.c(8.0f, -1));
            ee9Var.addView(pe9Var.K, o6f.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            ee9Var = new ee9(0, this.c, this.e, this.d, true, this.f);
        }
        return new lh9(ee9Var);
    }
}
