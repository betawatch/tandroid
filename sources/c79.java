// default package

import java.io.IOException;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class c79 implements t3a {
    public final int a;
    public final boolean b;
    public final /* synthetic */ e79 c;

    public c79(e79 e79Var, int i, boolean z) {
        this.c = e79Var;
        this.a = i;
        this.b = z;
    }

    @Override // t3a
    public final int a() {
        return this.b ? 4 : 0;
    }

    @Override // t3a
    public final void f() {
        int i = this.a;
        e79 e79Var = this.c;
        e79Var.M[i].C();
        b57 b57Var = e79Var.y;
        int v3 = e79Var.d.v3(e79Var.W);
        IOException iOException = (IOException) b57Var.d;
        if (iOException != null) {
            throw iOException;
        }
        uh6 uh6Var = (uh6) b57Var.c;
        if (uh6Var != null) {
            if (v3 == Integer.MIN_VALUE) {
                v3 = uh6Var.a;
            }
            IOException iOException2 = uh6Var.e;
            if (iOException2 != null && uh6Var.f > v3) {
                throw iOException2;
            }
        }
    }

    @Override // t3a
    public final boolean j() {
        e79 e79Var = this.c;
        return !e79Var.D() && e79Var.M[this.a].A(e79Var.j0);
    }

    @Override // t3a
    public final int o(long j) {
        e79 e79Var = this.c;
        if (e79Var.D()) {
            return 0;
        }
        int i = this.a;
        e79Var.y(i);
        r3a r3aVar = e79Var.M[i];
        int x = r3aVar.x(j, e79Var.j0);
        r3aVar.L(x);
        if (x == 0) {
            e79Var.z(i);
        }
        return x;
    }

    @Override // t3a
    public final int r(fn4 fn4Var, ic3 ic3Var, int i) {
        e79 e79Var = this.c;
        if (e79Var.D()) {
            return -3;
        }
        int i2 = this.a;
        e79Var.y(i2);
        int F = e79Var.M[i2].F(fn4Var, ic3Var, i, e79Var.j0);
        if (F == -3) {
            e79Var.z(i2);
        }
        return F;
    }
}
