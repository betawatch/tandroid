// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class pj2 implements c0a {
    public final qj2 a;
    public final a0a b;
    public final int c;
    public boolean d;
    public final /* synthetic */ qj2 e;

    public pj2(qj2 qj2Var, qj2 qj2Var2, a0a a0aVar, int i) {
        this.e = qj2Var;
        this.a = qj2Var2;
        this.b = a0aVar;
        this.c = i;
    }

    @Override // c0a
    public final int a() {
        return 0;
    }

    public final void b() {
        if (this.d) {
            return;
        }
        qj2 qj2Var = this.e;
        cq cqVar = qj2Var.h;
        int[] iArr = qj2Var.b;
        int i = this.c;
        cqVar.i(iArr[i], qj2Var.c[i], 0, null, qj2Var.K);
        this.d = true;
    }

    @Override // c0a
    public final boolean i() {
        qj2 qj2Var = this.e;
        return !qj2Var.y() && this.b.A(qj2Var.S);
    }

    @Override // c0a
    public final int m(long j) {
        qj2 qj2Var = this.e;
        if (qj2Var.y()) {
            return 0;
        }
        boolean z = qj2Var.S;
        a0a a0aVar = this.b;
        int x = a0aVar.x(j, z);
        sh0 sh0Var = qj2Var.M;
        if (sh0Var != null) {
            x = Math.min(x, sh0Var.e(this.c + 1) - a0aVar.v());
        }
        a0aVar.L(x);
        if (x > 0) {
            b();
        }
        return x;
    }

    @Override // c0a
    public final int q(xp4 xp4Var, wb3 wb3Var, int i) {
        qj2 qj2Var = this.e;
        if (qj2Var.y()) {
            return -3;
        }
        sh0 sh0Var = qj2Var.M;
        a0a a0aVar = this.b;
        if (sh0Var != null && sh0Var.e(this.c + 1) <= a0aVar.v()) {
            return -3;
        }
        b();
        return a0aVar.F(xp4Var, wb3Var, i, qj2Var.S);
    }

    @Override // c0a
    public final void f() {
    }
}
