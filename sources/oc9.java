// default package

import java.io.IOException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class oc9 implements v9a {
    public final int a;
    public final boolean b;
    public final /* synthetic */ qc9 c;

    public oc9(qc9 qc9Var, int i, boolean z) {
        this.c = qc9Var;
        this.a = i;
        this.b = z;
    }

    @Override // v9a
    public final int a() {
        return this.b ? 4 : 0;
    }

    @Override // v9a
    public final void b() {
        int i = this.a;
        qc9 qc9Var = this.c;
        qc9Var.P[i].C();
        fa7 fa7Var = qc9Var.y;
        int f = qc9Var.d.f(qc9Var.Z);
        IOException iOException = (IOException) fa7Var.d;
        if (iOException != null) {
            throw iOException;
        }
        mn6 mn6Var = (mn6) fa7Var.c;
        if (mn6Var != null) {
            if (f == Integer.MIN_VALUE) {
                f = mn6Var.a;
            }
            IOException iOException2 = mn6Var.e;
            if (iOException2 != null && mn6Var.f > f) {
                throw iOException2;
            }
        }
    }

    @Override // v9a
    public final boolean j() {
        qc9 qc9Var = this.c;
        return !qc9Var.C() && qc9Var.P[this.a].A(qc9Var.m0);
    }

    @Override // v9a
    public final int n(long j) {
        qc9 qc9Var = this.c;
        if (qc9Var.C()) {
            return 0;
        }
        int i = this.a;
        qc9Var.x(i);
        t9a t9aVar = qc9Var.P[i];
        int x = t9aVar.x(j, qc9Var.m0);
        t9aVar.L(x);
        if (x == 0) {
            qc9Var.y(i);
        }
        return x;
    }

    @Override // v9a
    public final int u(si4 si4Var, se3 se3Var, int i) {
        qc9 qc9Var = this.c;
        if (qc9Var.C()) {
            return -3;
        }
        int i2 = this.a;
        qc9Var.x(i2);
        int F = qc9Var.P[i2].F(si4Var, se3Var, i, qc9Var.m0);
        if (F == -3) {
            qc9Var.y(i2);
        }
        return F;
    }
}
