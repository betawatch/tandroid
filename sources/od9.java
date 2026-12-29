// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class od9 extends gh9 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ ule e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ vd9 h;

    public od9(vd9 vd9Var, int i, Context context, ule uleVar, boolean z) {
        this.h = vd9Var;
        this.c = i;
        this.d = context;
        this.e = uleVar;
        this.f = z;
    }

    @Override // gh9
    public final int b() {
        vd9 vd9Var = this.h;
        return vd9Var.n.size() + ((vd9Var.L.isEmpty() || mk7.w1(this.c).R3()) ? 0 : 1);
    }

    @Override // gh9
    public final int d(int i) {
        return i < this.h.n.size() ? 0 : 1;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        if (ci9Var.f == 0) {
            ((ld9) ci9Var.a).setUserReaction((cic) this.h.n.get(i));
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        FrameLayout ld9Var;
        if (i != 0) {
            vd9 vd9Var = this.h;
            za7 za7Var = vd9Var.N;
            if (za7Var == null) {
                vd9Var.e();
            } else if (za7Var.getParent() != null) {
                ((ViewGroup) vd9Var.N.getParent()).removeView(vd9Var.N);
            }
            Context context = this.d;
            ld9Var = new FrameLayout(context);
            View view = new View(context);
            ane.i(view, ane.K(0.06f, yle.y8), this.e);
            ld9Var.addView(view, euh.c(8.0f, -1));
            ld9Var.addView(vd9Var.N, euh.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            ld9Var = new ld9(0, this.c, this.e, this.d, true, this.f);
        }
        return new mg9(ld9Var);
    }
}
