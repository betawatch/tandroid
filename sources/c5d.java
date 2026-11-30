// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class c5d extends b5d {
    public lr5 o;
    public lr5 p;
    public lr5 q;

    public c5d(i5d i5dVar, WindowInsets windowInsets) {
        super(i5dVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // f5d
    public lr5 h() {
        lr5 lr5Var = this.p;
        if (lr5Var != null) {
            return lr5Var;
        }
        lr5 c = lr5.c(this.c.getMandatorySystemGestureInsets());
        this.p = c;
        return c;
    }

    @Override // f5d
    public lr5 j() {
        lr5 lr5Var = this.o;
        if (lr5Var != null) {
            return lr5Var;
        }
        lr5 c = lr5.c(this.c.getSystemGestureInsets());
        this.o = c;
        return c;
    }

    @Override // f5d
    public lr5 l() {
        lr5 lr5Var = this.q;
        if (lr5Var != null) {
            return lr5Var;
        }
        lr5 c = lr5.c(this.c.getTappableElementInsets());
        this.q = c;
        return c;
    }

    @Override // z4d, f5d
    public i5d m(int i, int i2, int i3, int i4) {
        return i5d.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // a5d, f5d
    public void s(lr5 lr5Var) {
    }
}
