// default package

import java.io.IOException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class r49 implements f1a {
    public final int a;
    public final boolean b;
    public final /* synthetic */ t49 c;

    public r49(t49 t49Var, int i, boolean z) {
        this.c = t49Var;
        this.a = i;
        this.b = z;
    }

    @Override // f1a
    public final int a() {
        return this.b ? 4 : 0;
    }

    @Override // f1a
    public final boolean d() {
        t49 t49Var = this.c;
        return !t49Var.C() && t49Var.P[this.a].A(t49Var.m0);
    }

    @Override // f1a
    public final void e() {
        int i = this.a;
        t49 t49Var = this.c;
        t49Var.P[i].C();
        w37 w37Var = t49Var.y;
        int f = t49Var.d.f(t49Var.Z);
        IOException iOException = (IOException) w37Var.d;
        if (iOException != null) {
            throw iOException;
        }
        ih6 ih6Var = (ih6) w37Var.c;
        if (ih6Var != null) {
            if (f == Integer.MIN_VALUE) {
                f = ih6Var.a;
            }
            IOException iOException2 = ih6Var.e;
            if (iOException2 != null && ih6Var.f > f) {
                throw iOException2;
            }
        }
    }

    @Override // f1a
    public final int o(long j) {
        t49 t49Var = this.c;
        if (t49Var.C()) {
            return 0;
        }
        int i = this.a;
        t49Var.x(i);
        d1a d1aVar = t49Var.P[i];
        int x = d1aVar.x(j, t49Var.m0);
        d1aVar.L(x);
        if (x == 0) {
            t49Var.y(i);
        }
        return x;
    }

    @Override // f1a
    public final int p(dy3 dy3Var, wb3 wb3Var, int i) {
        t49 t49Var = this.c;
        if (t49Var.C()) {
            return -3;
        }
        int i2 = this.a;
        t49Var.x(i2);
        int F = t49Var.P[i2].F(dy3Var, wb3Var, i, t49Var.m0);
        if (F == -3) {
            t49Var.y(i2);
        }
        return F;
    }
}
