// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class f89 extends vb9 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ wue e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ k89 h;

    public f89(k89 k89Var, int i, Context context, wue wueVar, boolean z) {
        this.h = k89Var;
        this.c = i;
        this.d = context;
        this.e = wueVar;
        this.f = z;
    }

    @Override // vb9
    public final int b() {
        k89 k89Var = this.h;
        return k89Var.n.size() + ((k89Var.L.isEmpty() || gg7.w1(this.c).R3()) ? 0 : 1);
    }

    @Override // vb9
    public final int d(int i) {
        return i < this.h.n.size() ? 0 : 1;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        if (rc9Var.f == 0) {
            ((d89) rc9Var.a).setUserReaction((rgc) this.h.n.get(i));
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        FrameLayout d89Var;
        if (i != 0) {
            k89 k89Var = this.h;
            y67 y67Var = k89Var.N;
            if (y67Var == null) {
                k89Var.e();
            } else if (y67Var.getParent() != null) {
                ((ViewGroup) k89Var.N.getParent()).removeView(k89Var.N);
            }
            Context context = this.d;
            d89Var = new FrameLayout(context);
            View view = new View(context);
            bwe.i(view, bwe.K(0.06f, ave.y8), this.e);
            d89Var.addView(view, g2i.c(8.0f, -1));
            d89Var.addView(k89Var.N, g2i.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            d89Var = new d89(0, this.c, this.e, this.d, true, this.f);
        }
        return new bb9(d89Var);
    }
}
