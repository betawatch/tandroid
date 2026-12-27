// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class h4b extends zn9 {
    public boolean m;
    public boolean n;

    public h4b() {
        this.a = null;
        this.b = new ArrayList();
        this.c = (short) 120;
        this.d = (short) 120;
        this.e = (short) 250;
        this.f = (short) 250;
        this.g = (short) 250;
        this.l = (short) 0;
        this.m = true;
    }

    @Override // zn9
    public boolean a(qo9 qo9Var, bh9 bh9Var, bh9 bh9Var2) {
        int i;
        int i2;
        if (bh9Var != null && ((i = bh9Var.b) != (i2 = bh9Var2.b) || bh9Var.c != bh9Var2.c || this.n)) {
            return r(qo9Var, bh9Var, i, bh9Var.c, i2, bh9Var2.c);
        }
        p(qo9Var);
        return true;
    }

    public abstract void p(qo9 qo9Var);

    public abstract boolean q(qo9 qo9Var, qo9 qo9Var2, bh9 bh9Var, int i, int i2, int i3, int i4);

    public abstract boolean r(qo9 qo9Var, bh9 bh9Var, int i, int i2, int i3, int i4);

    public abstract void s(qo9 qo9Var, bh9 bh9Var);

    public boolean t(qo9 qo9Var) {
        return !this.m || qo9Var.h();
    }

    public final void u(qo9 qo9Var) {
        w(qo9Var);
        d(qo9Var);
    }

    public final void v(qo9 qo9Var) {
        x(qo9Var);
        d(qo9Var);
    }

    public abstract void y();

    public void w(qo9 qo9Var) {
    }

    public void x(qo9 qo9Var) {
    }
}
