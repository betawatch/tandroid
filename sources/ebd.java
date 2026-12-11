// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class ebd extends dbd {
    public xv5 o;
    public xv5 p;
    public xv5 q;

    public ebd(kbd kbdVar, WindowInsets windowInsets) {
        super(kbdVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // hbd
    public xv5 h() {
        xv5 xv5Var = this.p;
        if (xv5Var != null) {
            return xv5Var;
        }
        xv5 c = xv5.c(this.c.getMandatorySystemGestureInsets());
        this.p = c;
        return c;
    }

    @Override // hbd
    public xv5 j() {
        xv5 xv5Var = this.o;
        if (xv5Var != null) {
            return xv5Var;
        }
        xv5 c = xv5.c(this.c.getSystemGestureInsets());
        this.o = c;
        return c;
    }

    @Override // hbd
    public xv5 l() {
        xv5 xv5Var = this.q;
        if (xv5Var != null) {
            return xv5Var;
        }
        xv5 c = xv5.c(this.c.getTappableElementInsets());
        this.q = c;
        return c;
    }

    @Override // bbd, hbd
    public kbd m(int i, int i2, int i3, int i4) {
        return kbd.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // cbd, hbd
    public void s(xv5 xv5Var) {
    }
}
