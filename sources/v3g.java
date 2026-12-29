// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class v3g extends u3g {
    public ex5 o;
    public ex5 p;
    public ex5 q;

    public v3g(b4g b4gVar, WindowInsets windowInsets) {
        super(b4gVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // y3g
    public ex5 h() {
        ex5 ex5Var = this.p;
        if (ex5Var != null) {
            return ex5Var;
        }
        ex5 c = ex5.c(this.c.getMandatorySystemGestureInsets());
        this.p = c;
        return c;
    }

    @Override // y3g
    public ex5 j() {
        ex5 ex5Var = this.o;
        if (ex5Var != null) {
            return ex5Var;
        }
        ex5 c = ex5.c(this.c.getSystemGestureInsets());
        this.o = c;
        return c;
    }

    @Override // y3g
    public ex5 l() {
        ex5 ex5Var = this.q;
        if (ex5Var != null) {
            return ex5Var;
        }
        ex5 c = ex5.c(this.c.getTappableElementInsets());
        this.q = c;
        return c;
    }

    @Override // s3g, y3g
    public b4g m(int i, int i2, int i3, int i4) {
        return b4g.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // t3g, y3g
    public void s(ex5 ex5Var) {
    }
}
