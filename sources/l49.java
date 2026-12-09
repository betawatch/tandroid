// default package

import java.io.IOException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class l49 implements x0a {
    public final int a;
    public final boolean b;
    public final /* synthetic */ n49 c;

    public l49(n49 n49Var, int i, boolean z) {
        this.c = n49Var;
        this.a = i;
        this.b = z;
    }

    @Override // x0a
    public final int a() {
        return this.b ? 4 : 0;
    }

    @Override // x0a
    public final void f() {
        int i = this.a;
        n49 n49Var = this.c;
        n49Var.M[i].C();
        j37 j37Var = n49Var.y;
        int u3 = n49Var.d.u3(n49Var.W);
        IOException iOException = (IOException) j37Var.d;
        if (iOException != null) {
            throw iOException;
        }
        ig6 ig6Var = (ig6) j37Var.c;
        if (ig6Var != null) {
            if (u3 == Integer.MIN_VALUE) {
                u3 = ig6Var.a;
            }
            IOException iOException2 = ig6Var.e;
            if (iOException2 != null && ig6Var.f > u3) {
                throw iOException2;
            }
        }
    }

    @Override // x0a
    public final boolean j() {
        n49 n49Var = this.c;
        return !n49Var.C() && n49Var.M[this.a].A(n49Var.j0);
    }

    @Override // x0a
    public final int n(long j) {
        n49 n49Var = this.c;
        if (n49Var.C()) {
            return 0;
        }
        int i = this.a;
        n49Var.w(i);
        v0a v0aVar = n49Var.M[i];
        int x = v0aVar.x(j, n49Var.j0);
        v0aVar.L(x);
        if (x == 0) {
            n49Var.x(i);
        }
        return x;
    }

    @Override // x0a
    public final int o(dq4 dq4Var, bc3 bc3Var, int i) {
        n49 n49Var = this.c;
        if (n49Var.C()) {
            return -3;
        }
        int i2 = this.a;
        n49Var.w(i2);
        int F = n49Var.M[i2].F(dq4Var, bc3Var, i, n49Var.j0);
        if (F == -3) {
            n49Var.x(i2);
        }
        return F;
    }
}
