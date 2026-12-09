// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class mbd extends lbd {
    public yv5 o;
    public yv5 p;
    public yv5 q;

    public mbd(sbd sbdVar, WindowInsets windowInsets) {
        super(sbdVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // pbd
    public yv5 h() {
        yv5 yv5Var = this.p;
        if (yv5Var != null) {
            return yv5Var;
        }
        yv5 c = yv5.c(this.c.getMandatorySystemGestureInsets());
        this.p = c;
        return c;
    }

    @Override // pbd
    public yv5 j() {
        yv5 yv5Var = this.o;
        if (yv5Var != null) {
            return yv5Var;
        }
        yv5 c = yv5.c(this.c.getSystemGestureInsets());
        this.o = c;
        return c;
    }

    @Override // pbd
    public yv5 l() {
        yv5 yv5Var = this.q;
        if (yv5Var != null) {
            return yv5Var;
        }
        yv5 c = yv5.c(this.c.getTappableElementInsets());
        this.q = c;
        return c;
    }

    @Override // jbd, pbd
    public sbd m(int i, int i2, int i3, int i4) {
        return sbd.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // kbd, pbd
    public void s(yv5 yv5Var) {
    }
}
