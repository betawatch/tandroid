// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class ldd extends kdd {
    public xw5 o;
    public xw5 p;
    public xw5 q;

    public ldd(rdd rddVar, WindowInsets windowInsets) {
        super(rddVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // odd
    public xw5 h() {
        xw5 xw5Var = this.p;
        if (xw5Var != null) {
            return xw5Var;
        }
        xw5 c = xw5.c(this.c.getMandatorySystemGestureInsets());
        this.p = c;
        return c;
    }

    @Override // odd
    public xw5 j() {
        xw5 xw5Var = this.o;
        if (xw5Var != null) {
            return xw5Var;
        }
        xw5 c = xw5.c(this.c.getSystemGestureInsets());
        this.o = c;
        return c;
    }

    @Override // odd
    public xw5 l() {
        xw5 xw5Var = this.q;
        if (xw5Var != null) {
            return xw5Var;
        }
        xw5 c = xw5.c(this.c.getTappableElementInsets());
        this.q = c;
        return c;
    }

    @Override // idd, odd
    public rdd m(int i, int i2, int i3, int i4) {
        return rdd.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // jdd, odd
    public void s(xw5 xw5Var) {
    }
}
