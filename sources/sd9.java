// default package

import java.io.IOException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class sd9 implements cba {
    public final int a;
    public final boolean b;
    public final /* synthetic */ ud9 c;

    public sd9(ud9 ud9Var, int i, boolean z) {
        this.c = ud9Var;
        this.a = i;
        this.b = z;
    }

    @Override // cba
    public final int a() {
        return this.b ? 4 : 0;
    }

    @Override // cba
    public final void g() {
        int i = this.a;
        ud9 ud9Var = this.c;
        ud9Var.P[i].C();
        bb7 bb7Var = ud9Var.y;
        int e = ud9Var.d.e(ud9Var.Z);
        IOException iOException = (IOException) bb7Var.d;
        if (iOException != null) {
            throw iOException;
        }
        vn6 vn6Var = (vn6) bb7Var.c;
        if (vn6Var != null) {
            if (e == Integer.MIN_VALUE) {
                e = vn6Var.a;
            }
            IOException iOException2 = vn6Var.e;
            if (iOException2 != null && vn6Var.f > e) {
                throw iOException2;
            }
        }
    }

    @Override // cba
    public final boolean j() {
        ud9 ud9Var = this.c;
        return !ud9Var.D() && ud9Var.P[this.a].A(ud9Var.m0);
    }

    @Override // cba
    public final int o(long j) {
        ud9 ud9Var = this.c;
        if (ud9Var.D()) {
            return 0;
        }
        int i = this.a;
        ud9Var.y(i);
        aba abaVar = ud9Var.P[i];
        int x = abaVar.x(j, ud9Var.m0);
        abaVar.L(x);
        if (x == 0) {
            ud9Var.z(i);
        }
        return x;
    }

    @Override // cba
    public final int r(aj4 aj4Var, bf3 bf3Var, int i) {
        ud9 ud9Var = this.c;
        if (ud9Var.D()) {
            return -3;
        }
        int i2 = this.a;
        ud9Var.y(i2);
        int F = ud9Var.P[i2].F(aj4Var, bf3Var, i, ud9Var.m0);
        if (F == -3) {
            ud9Var.z(i2);
        }
        return F;
    }
}
