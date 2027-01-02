// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class r49 extends d89 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ ave e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ w49 h;

    public r49(w49 w49Var, int i, Context context, ave aveVar, boolean z) {
        this.h = w49Var;
        this.c = i;
        this.d = context;
        this.e = aveVar;
        this.f = z;
    }

    @Override // d89
    public final int b() {
        w49 w49Var = this.h;
        return w49Var.n.size() + ((w49Var.L.isEmpty() || rd7.w1(this.c).R3()) ? 0 : 1);
    }

    @Override // d89
    public final int d(int i) {
        return i < this.h.n.size() ? 0 : 1;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        if (z89Var.f == 0) {
            ((p49) z89Var.a).setUserReaction((lfc) this.h.n.get(i));
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        FrameLayout p49Var;
        if (i != 0) {
            w49 w49Var = this.h;
            n47 n47Var = w49Var.N;
            if (n47Var == null) {
                w49Var.e();
            } else if (n47Var.getParent() != null) {
                ((ViewGroup) w49Var.N.getParent()).removeView(w49Var.N);
            }
            Context context = this.d;
            p49Var = new FrameLayout(context);
            View view = new View(context);
            fwe.i(view, fwe.K(0.06f, eve.y8), this.e);
            p49Var.addView(view, f2i.c(8.0f, -1));
            p49Var.addView(w49Var.N, f2i.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            p49Var = new p49(0, this.c, this.e, this.d, true, this.f);
        }
        return new k79(p49Var);
    }
}
