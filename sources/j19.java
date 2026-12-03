// default package

import java.io.IOException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class j19 implements jy9 {
    public final int a;
    public final boolean b;
    public final /* synthetic */ l19 c;

    public j19(l19 l19Var, int i, boolean z) {
        this.c = l19Var;
        this.a = i;
        this.b = z;
    }

    @Override // jy9
    public final int a() {
        return this.b ? 4 : 0;
    }

    @Override // jy9
    public final void g() {
        int i = this.a;
        l19 l19Var = this.c;
        l19Var.M[i].C();
        n17 n17Var = l19Var.y;
        int v3 = l19Var.d.v3(l19Var.W);
        IOException iOException = (IOException) n17Var.d;
        if (iOException != null) {
            throw iOException;
        }
        me6 me6Var = (me6) n17Var.c;
        if (me6Var != null) {
            if (v3 == Integer.MIN_VALUE) {
                v3 = me6Var.a;
            }
            IOException iOException2 = me6Var.e;
            if (iOException2 != null && me6Var.f > v3) {
                throw iOException2;
            }
        }
    }

    @Override // jy9
    public final boolean i() {
        l19 l19Var = this.c;
        return !l19Var.C() && l19Var.M[this.a].A(l19Var.j0);
    }

    @Override // jy9
    public final int m(long j) {
        l19 l19Var = this.c;
        if (l19Var.C()) {
            return 0;
        }
        int i = this.a;
        l19Var.v(i);
        hy9 hy9Var = l19Var.M[i];
        int x = hy9Var.x(j, l19Var.j0);
        hy9Var.L(x);
        if (x == 0) {
            l19Var.x(i);
        }
        return x;
    }

    @Override // jy9
    public final int p(dm4 dm4Var, rb3 rb3Var, int i) {
        l19 l19Var = this.c;
        if (l19Var.C()) {
            return -3;
        }
        int i2 = this.a;
        l19Var.v(i2);
        int F = l19Var.M[i2].F(dm4Var, rb3Var, i, l19Var.j0);
        if (F == -3) {
            l19Var.x(i2);
        }
        return F;
    }
}
