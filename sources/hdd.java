// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class hdd extends gdd {
    public uw5 o;
    public uw5 p;
    public uw5 q;

    public hdd(ndd nddVar, WindowInsets windowInsets) {
        super(nddVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // kdd
    public uw5 h() {
        uw5 uw5Var = this.p;
        if (uw5Var != null) {
            return uw5Var;
        }
        uw5 c = uw5.c(this.c.getMandatorySystemGestureInsets());
        this.p = c;
        return c;
    }

    @Override // kdd
    public uw5 j() {
        uw5 uw5Var = this.o;
        if (uw5Var != null) {
            return uw5Var;
        }
        uw5 c = uw5.c(this.c.getSystemGestureInsets());
        this.o = c;
        return c;
    }

    @Override // kdd
    public uw5 l() {
        uw5 uw5Var = this.q;
        if (uw5Var != null) {
            return uw5Var;
        }
        uw5 c = uw5.c(this.c.getTappableElementInsets());
        this.q = c;
        return c;
    }

    @Override // edd, kdd
    public ndd m(int i, int i2, int i3, int i4) {
        return ndd.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // fdd, kdd
    public void s(uw5 uw5Var) {
    }
}
