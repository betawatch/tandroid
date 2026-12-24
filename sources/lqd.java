// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class lqd extends kqd {
    public b36 o;
    public b36 p;
    public b36 q;

    public lqd(rqd rqdVar, WindowInsets windowInsets) {
        super(rqdVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // oqd
    public b36 h() {
        b36 b36Var = this.p;
        if (b36Var != null) {
            return b36Var;
        }
        b36 c = b36.c(this.c.getMandatorySystemGestureInsets());
        this.p = c;
        return c;
    }

    @Override // oqd
    public b36 j() {
        b36 b36Var = this.o;
        if (b36Var != null) {
            return b36Var;
        }
        b36 c = b36.c(this.c.getSystemGestureInsets());
        this.o = c;
        return c;
    }

    @Override // oqd
    public b36 l() {
        b36 b36Var = this.q;
        if (b36Var != null) {
            return b36Var;
        }
        b36 c = b36.c(this.c.getTappableElementInsets());
        this.q = c;
        return c;
    }

    @Override // iqd, oqd
    public rqd m(int i, int i2, int i3, int i4) {
        return rqd.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // jqd, oqd
    public void s(b36 b36Var) {
    }
}
