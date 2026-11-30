// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class u6d extends t6d {
    public os5 o;
    public os5 p;
    public os5 q;

    public u6d(a7d a7dVar, WindowInsets windowInsets) {
        super(a7dVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // x6d
    public os5 h() {
        os5 os5Var = this.p;
        if (os5Var != null) {
            return os5Var;
        }
        os5 c = os5.c(this.c.getMandatorySystemGestureInsets());
        this.p = c;
        return c;
    }

    @Override // x6d
    public os5 j() {
        os5 os5Var = this.o;
        if (os5Var != null) {
            return os5Var;
        }
        os5 c = os5.c(this.c.getSystemGestureInsets());
        this.o = c;
        return c;
    }

    @Override // x6d
    public os5 l() {
        os5 os5Var = this.q;
        if (os5Var != null) {
            return os5Var;
        }
        os5 c = os5.c(this.c.getTappableElementInsets());
        this.q = c;
        return c;
    }

    @Override // r6d, x6d
    public a7d m(int i, int i2, int i3, int i4) {
        return a7d.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // s6d, x6d
    public void s(os5 os5Var) {
    }
}
