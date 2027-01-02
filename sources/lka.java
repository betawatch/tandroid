// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class lka extends i89 {
    public boolean m;
    public boolean n;

    public lka() {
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

    @Override // i89
    public boolean a(z89 z89Var, a29 a29Var, a29 a29Var2) {
        int i;
        int i2;
        if (a29Var != null && ((i = a29Var.b) != (i2 = a29Var2.b) || a29Var.c != a29Var2.c || this.n)) {
            return r(z89Var, a29Var, i, a29Var.c, i2, a29Var2.c);
        }
        p(z89Var);
        return true;
    }

    public abstract void p(z89 z89Var);

    public abstract boolean q(z89 z89Var, z89 z89Var2, a29 a29Var, int i, int i2, int i3, int i4);

    public abstract boolean r(z89 z89Var, a29 a29Var, int i, int i2, int i3, int i4);

    public abstract void s(z89 z89Var, a29 a29Var);

    public boolean t(z89 z89Var) {
        return !this.m || z89Var.h();
    }

    public final void u(z89 z89Var) {
        w(z89Var);
        d(z89Var);
    }

    public final void v(z89 z89Var) {
        x(z89Var);
        d(z89Var);
    }

    public abstract void y();

    public void w(z89 z89Var) {
    }

    public void x(z89 z89Var) {
    }
}
