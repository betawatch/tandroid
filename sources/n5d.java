// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class n5d extends m5d {
    public gs5 o;
    public gs5 p;
    public gs5 q;

    public n5d(t5d t5dVar, WindowInsets windowInsets) {
        super(t5dVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // q5d
    public gs5 h() {
        gs5 gs5Var = this.p;
        if (gs5Var != null) {
            return gs5Var;
        }
        gs5 c = gs5.c(this.c.getMandatorySystemGestureInsets());
        this.p = c;
        return c;
    }

    @Override // q5d
    public gs5 j() {
        gs5 gs5Var = this.o;
        if (gs5Var != null) {
            return gs5Var;
        }
        gs5 c = gs5.c(this.c.getSystemGestureInsets());
        this.o = c;
        return c;
    }

    @Override // q5d
    public gs5 l() {
        gs5 gs5Var = this.q;
        if (gs5Var != null) {
            return gs5Var;
        }
        gs5 c = gs5.c(this.c.getTappableElementInsets());
        this.q = c;
        return c;
    }

    @Override // k5d, q5d
    public t5d m(int i, int i2, int i3, int i4) {
        return t5d.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // l5d, q5d
    public void s(gs5 gs5Var) {
    }
}
