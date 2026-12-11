// default package

import java.io.IOException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class a49 implements o0a {
    public final int a;
    public final boolean b;
    public final /* synthetic */ c49 c;

    public a49(c49 c49Var, int i, boolean z) {
        this.c = c49Var;
        this.a = i;
        this.b = z;
    }

    @Override // o0a
    public final int a() {
        return this.b ? 4 : 0;
    }

    @Override // o0a
    public final void f() {
        int i = this.a;
        c49 c49Var = this.c;
        c49Var.M[i].C();
        x27 x27Var = c49Var.y;
        int v3 = c49Var.d.v3(c49Var.W);
        IOException iOException = (IOException) x27Var.d;
        if (iOException != null) {
            throw iOException;
        }
        hg6 hg6Var = (hg6) x27Var.c;
        if (hg6Var != null) {
            if (v3 == Integer.MIN_VALUE) {
                v3 = hg6Var.a;
            }
            IOException iOException2 = hg6Var.e;
            if (iOException2 != null && hg6Var.f > v3) {
                throw iOException2;
            }
        }
    }

    @Override // o0a
    public final boolean j() {
        c49 c49Var = this.c;
        return !c49Var.C() && c49Var.M[this.a].A(c49Var.j0);
    }

    @Override // o0a
    public final int n(long j) {
        c49 c49Var = this.c;
        if (c49Var.C()) {
            return 0;
        }
        int i = this.a;
        c49Var.w(i);
        m0a m0aVar = c49Var.M[i];
        int x = m0aVar.x(j, c49Var.j0);
        m0aVar.L(x);
        if (x == 0) {
            c49Var.x(i);
        }
        return x;
    }

    @Override // o0a
    public final int r(bq4 bq4Var, zb3 zb3Var, int i) {
        c49 c49Var = this.c;
        if (c49Var.C()) {
            return -3;
        }
        int i2 = this.a;
        c49Var.w(i2);
        int F = c49Var.M[i2].F(bq4Var, zb3Var, i, c49Var.j0);
        if (F == -3) {
            c49Var.x(i2);
        }
        return F;
    }
}
