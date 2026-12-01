// default package

import java.io.IOException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class s09 implements tx9 {
    public final int a;
    public final boolean b;
    public final /* synthetic */ u09 c;

    public s09(u09 u09Var, int i, boolean z) {
        this.c = u09Var;
        this.a = i;
        this.b = z;
    }

    @Override // tx9
    public final int a() {
        return this.b ? 4 : 0;
    }

    @Override // tx9
    public final void g() {
        int i = this.a;
        u09 u09Var = this.c;
        u09Var.M[i].C();
        v07 v07Var = u09Var.y;
        int v3 = u09Var.d.v3(u09Var.W);
        IOException iOException = (IOException) v07Var.d;
        if (iOException != null) {
            throw iOException;
        }
        td6 td6Var = (td6) v07Var.c;
        if (td6Var != null) {
            if (v3 == Integer.MIN_VALUE) {
                v3 = td6Var.a;
            }
            IOException iOException2 = td6Var.e;
            if (iOException2 != null && td6Var.f > v3) {
                throw iOException2;
            }
        }
    }

    @Override // tx9
    public final boolean i() {
        u09 u09Var = this.c;
        return !u09Var.C() && u09Var.M[this.a].A(u09Var.j0);
    }

    @Override // tx9
    public final int m(long j) {
        u09 u09Var = this.c;
        if (u09Var.C()) {
            return 0;
        }
        int i = this.a;
        u09Var.v(i);
        rx9 rx9Var = u09Var.M[i];
        int x = rx9Var.x(j, u09Var.j0);
        rx9Var.L(x);
        if (x == 0) {
            u09Var.x(i);
        }
        return x;
    }

    @Override // tx9
    public final int p(jl4 jl4Var, ya3 ya3Var, int i) {
        u09 u09Var = this.c;
        if (u09Var.C()) {
            return -3;
        }
        int i2 = this.a;
        u09Var.v(i2);
        int F = u09Var.M[i2].F(jl4Var, ya3Var, i, u09Var.j0);
        if (F == -3) {
            u09Var.x(i2);
        }
        return F;
    }
}
