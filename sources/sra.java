// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class sra extends xc9 {
    public boolean m;
    public boolean n;

    public sra() {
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

    @Override // xc9
    public boolean a(pd9 pd9Var, w59 w59Var, w59 w59Var2) {
        int i;
        int i2;
        if (w59Var != null && ((i = w59Var.b) != (i2 = w59Var2.b) || w59Var.c != w59Var2.c || this.n)) {
            return r(pd9Var, w59Var, i, w59Var.c, i2, w59Var2.c);
        }
        p(pd9Var);
        return true;
    }

    public abstract void p(pd9 pd9Var);

    public abstract boolean q(pd9 pd9Var, pd9 pd9Var2, w59 w59Var, int i, int i2, int i3, int i4);

    public abstract boolean r(pd9 pd9Var, w59 w59Var, int i, int i2, int i3, int i4);

    public abstract void s(pd9 pd9Var, w59 w59Var);

    public boolean t(pd9 pd9Var) {
        return !this.m || pd9Var.h();
    }

    public final void u(pd9 pd9Var) {
        w(pd9Var);
        d(pd9Var);
    }

    public final void v(pd9 pd9Var) {
        x(pd9Var);
        d(pd9Var);
    }

    public abstract void y();

    public void w(pd9 pd9Var) {
    }

    public void x(pd9 pd9Var) {
    }
}
