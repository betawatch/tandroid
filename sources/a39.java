// default package

import java.io.IOException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class a39 implements c0a {
    public final int a;
    public final boolean b;
    public final /* synthetic */ c39 c;

    public a39(c39 c39Var, int i, boolean z) {
        this.c = c39Var;
        this.a = i;
        this.b = z;
    }

    @Override // c0a
    public final int a() {
        return this.b ? 4 : 0;
    }

    @Override // c0a
    public final void f() {
        int i = this.a;
        c39 c39Var = this.c;
        c39Var.M[i].C();
        f27 f27Var = c39Var.y;
        int u3 = c39Var.d.u3(c39Var.W);
        IOException iOException = (IOException) f27Var.d;
        if (iOException != null) {
            throw iOException;
        }
        df6 df6Var = (df6) f27Var.c;
        if (df6Var != null) {
            if (u3 == Integer.MIN_VALUE) {
                u3 = df6Var.a;
            }
            IOException iOException2 = df6Var.e;
            if (iOException2 != null && df6Var.f > u3) {
                throw iOException2;
            }
        }
    }

    @Override // c0a
    public final boolean i() {
        c39 c39Var = this.c;
        return !c39Var.C() && c39Var.M[this.a].A(c39Var.j0);
    }

    @Override // c0a
    public final int m(long j) {
        c39 c39Var = this.c;
        if (c39Var.C()) {
            return 0;
        }
        int i = this.a;
        c39Var.v(i);
        a0a a0aVar = c39Var.M[i];
        int x = a0aVar.x(j, c39Var.j0);
        a0aVar.L(x);
        if (x == 0) {
            c39Var.x(i);
        }
        return x;
    }

    @Override // c0a
    public final int q(xp4 xp4Var, wb3 wb3Var, int i) {
        c39 c39Var = this.c;
        if (c39Var.C()) {
            return -3;
        }
        int i2 = this.a;
        c39Var.v(i2);
        int F = c39Var.M[i2].F(xp4Var, wb3Var, i, c39Var.j0);
        if (F == -3) {
            c39Var.x(i2);
        }
        return F;
    }
}
