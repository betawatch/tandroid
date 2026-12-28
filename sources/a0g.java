// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class a0g extends zzf {
    public dx5 o;
    public dx5 p;
    public dx5 q;

    public a0g(g0g g0gVar, WindowInsets windowInsets) {
        super(g0gVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // d0g
    public dx5 h() {
        dx5 dx5Var = this.p;
        if (dx5Var != null) {
            return dx5Var;
        }
        dx5 c = dx5.c(this.c.getMandatorySystemGestureInsets());
        this.p = c;
        return c;
    }

    @Override // d0g
    public dx5 j() {
        dx5 dx5Var = this.o;
        if (dx5Var != null) {
            return dx5Var;
        }
        dx5 c = dx5.c(this.c.getSystemGestureInsets());
        this.o = c;
        return c;
    }

    @Override // d0g
    public dx5 l() {
        dx5 dx5Var = this.q;
        if (dx5Var != null) {
            return dx5Var;
        }
        dx5 c = dx5.c(this.c.getTappableElementInsets());
        this.q = c;
        return c;
    }

    @Override // xzf, d0g
    public g0g m(int i, int i2, int i3, int i4) {
        return g0g.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // yzf, d0g
    public void s(dx5 dx5Var) {
    }
}
