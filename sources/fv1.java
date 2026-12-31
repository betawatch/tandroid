// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fv1 {
    public jr1 a;
    public int b;
    public long c;
    public fac d;
    public int e;
    public boolean f;

    public final boolean a(z77 z77Var) {
        if (z77Var == null) {
            return false;
        }
        if (z77Var.j1() == this.b) {
            return true;
        }
        fac facVar = this.d;
        if (facVar == null || z77Var.k != facVar) {
            return this.c != 0 && z77Var.h1() == this.c;
        }
        return true;
    }

    public final boolean b(int i, long j) {
        this.d = null;
        if (this.b == i && this.c == j) {
            return false;
        }
        this.b = i;
        this.c = j;
        if (i != 0) {
            return true;
        }
        this.f = false;
        return true;
    }

    public final void c(z77 z77Var) {
        b(z77Var.j1(), z77Var.h1());
        this.d = z77Var.k;
    }
}
