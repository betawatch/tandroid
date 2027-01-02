// default package

import java.io.IOException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tx8 implements ss9 {
    public final int a;
    public final boolean b;
    public final /* synthetic */ vx8 c;

    public tx8(vx8 vx8Var, int i, boolean z) {
        this.c = vx8Var;
        this.a = i;
        this.b = z;
    }

    @Override // ss9
    public final int a() {
        return this.b ? 4 : 0;
    }

    @Override // ss9
    public final void e() {
        int i = this.a;
        vx8 vx8Var = this.c;
        vx8Var.P[i].C();
        yy6 yy6Var = vx8Var.y;
        int e = vx8Var.d.e(vx8Var.Z);
        IOException iOException = (IOException) yy6Var.d;
        if (iOException != null) {
            throw iOException;
        }
        wb6 wb6Var = (wb6) yy6Var.c;
        if (wb6Var != null) {
            if (e == Integer.MIN_VALUE) {
                e = wb6Var.a;
            }
            IOException iOException2 = wb6Var.e;
            if (iOException2 != null && wb6Var.f > e) {
                throw iOException2;
            }
        }
    }

    @Override // ss9
    public final boolean j() {
        vx8 vx8Var = this.c;
        return !vx8Var.C() && vx8Var.P[this.a].A(vx8Var.m0);
    }

    @Override // ss9
    public final int n(long j) {
        vx8 vx8Var = this.c;
        if (vx8Var.C()) {
            return 0;
        }
        int i = this.a;
        vx8Var.x(i);
        qs9 qs9Var = vx8Var.P[i];
        int x = qs9Var.x(j, vx8Var.m0);
        qs9Var.L(x);
        if (x == 0) {
            vx8Var.y(i);
        }
        return x;
    }

    @Override // ss9
    public final int o(nf3 nf3Var, d93 d93Var, int i) {
        vx8 vx8Var = this.c;
        if (vx8Var.C()) {
            return -3;
        }
        int i2 = this.a;
        vx8Var.x(i2);
        int F = vx8Var.P[i2].F(nf3Var, d93Var, i, vx8Var.m0);
        if (F == -3) {
            vx8Var.y(i2);
        }
        return F;
    }
}
