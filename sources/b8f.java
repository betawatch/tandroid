// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class b8f extends a8f {
    public r26 o;
    public r26 p;
    public r26 q;

    public b8f(h8f h8fVar, WindowInsets windowInsets) {
        super(h8fVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // e8f
    public r26 h() {
        r26 r26Var = this.p;
        if (r26Var != null) {
            return r26Var;
        }
        r26 c = r26.c(this.c.getMandatorySystemGestureInsets());
        this.p = c;
        return c;
    }

    @Override // e8f
    public r26 j() {
        r26 r26Var = this.o;
        if (r26Var != null) {
            return r26Var;
        }
        r26 c = r26.c(this.c.getSystemGestureInsets());
        this.o = c;
        return c;
    }

    @Override // e8f
    public r26 l() {
        r26 r26Var = this.q;
        if (r26Var != null) {
            return r26Var;
        }
        r26 c = r26.c(this.c.getTappableElementInsets());
        this.q = c;
        return c;
    }

    @Override // y7f, e8f
    public h8f m(int i, int i2, int i3, int i4) {
        return h8f.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // z7f, e8f
    public void s(r26 r26Var) {
    }
}
