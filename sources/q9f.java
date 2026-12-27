// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class q9f extends p9f {
    public t26 o;
    public t26 p;
    public t26 q;

    public q9f(w9f w9fVar, WindowInsets windowInsets) {
        super(w9fVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // t9f
    public t26 h() {
        t26 t26Var = this.p;
        if (t26Var != null) {
            return t26Var;
        }
        t26 c = t26.c(this.c.getMandatorySystemGestureInsets());
        this.p = c;
        return c;
    }

    @Override // t9f
    public t26 j() {
        t26 t26Var = this.o;
        if (t26Var != null) {
            return t26Var;
        }
        t26 c = t26.c(this.c.getSystemGestureInsets());
        this.o = c;
        return c;
    }

    @Override // t9f
    public t26 l() {
        t26 t26Var = this.q;
        if (t26Var != null) {
            return t26Var;
        }
        t26 c = t26.c(this.c.getTappableElementInsets());
        this.q = c;
        return c;
    }

    @Override // n9f, t9f
    public w9f m(int i, int i2, int i3, int i4) {
        return w9f.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // o9f, t9f
    public void s(t26 t26Var) {
    }
}
