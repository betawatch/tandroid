// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class tpe implements m17, l17 {
    public final m17 a;
    public final long b;
    public l17 c;

    public tpe(m17 m17Var, long j) {
        this.a = m17Var;
        this.b = j;
    }

    @Override // m17
    public final long b(long j) {
        long j2 = this.b;
        long b = this.a.b(j == Long.MIN_VALUE ? Long.MIN_VALUE : j - j2);
        if (b == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return b + j2;
    }

    @Override // l17
    public final void d(m17 m17Var) {
        l17 l17Var = this.c;
        l17Var.getClass();
        l17Var.d(this);
    }

    @Override // iia
    public final boolean f() {
        return this.a.f();
    }

    @Override // m17
    public final long g(sa4[] sa4VarArr, boolean[] zArr, y2a[] y2aVarArr, boolean[] zArr2, long j) {
        y2a[] y2aVarArr2 = new y2a[y2aVarArr.length];
        int i = 0;
        while (true) {
            y2a y2aVar = null;
            if (i >= y2aVarArr.length) {
                break;
            }
            spe speVar = (spe) y2aVarArr[i];
            if (speVar != null) {
                y2aVar = speVar.a;
            }
            y2aVarArr2[i] = y2aVar;
            i++;
        }
        m17 m17Var = this.a;
        long j2 = this.b;
        long g = m17Var.g(sa4VarArr, zArr, y2aVarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < y2aVarArr.length; i2++) {
            y2a y2aVar2 = y2aVarArr2[i2];
            if (y2aVar2 == null) {
                y2aVarArr[i2] = null;
            } else {
                y2a y2aVar3 = y2aVarArr[i2];
                if (y2aVar3 == null || ((spe) y2aVar3).a != y2aVar2) {
                    y2aVarArr[i2] = new spe(y2aVar2, j2);
                }
            }
        }
        return g + j2;
    }

    @Override // m17
    public final void h() {
        String str = lbf.a;
        this.a.h();
    }

    @Override // iia
    public final long j() {
        long j = this.a.j();
        if (j == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return j + this.b;
    }

    @Override // m17
    public final long k(long j, c9a c9aVar) {
        long j2 = this.b;
        return this.a.k(j - j2, c9aVar) + j2;
    }

    @Override // m17
    public final void l() {
        this.a.l();
    }

    @Override // m17
    public final long m(long j) {
        long j2 = this.b;
        return this.a.m(j - j2) + j2;
    }

    @Override // m17
    public final void n(long j) {
        this.a.n(j - this.b);
    }

    @Override // hia
    public final void p(iia iiaVar) {
        l17 l17Var = this.c;
        l17Var.getClass();
        l17Var.p(this);
    }

    @Override // m17
    public final long q() {
        long q = this.a.q();
        if (q == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return q + this.b;
    }

    @Override // m17
    public final void r(l17 l17Var, long j) {
        this.c = l17Var;
        this.a.r(this, j - this.b);
    }

    @Override // m17
    public final b0f s() {
        return this.a.s();
    }

    @Override // iia
    public final boolean t(wh6 wh6Var) {
        vh6 vh6Var = new vh6();
        long j = wh6Var.a;
        vh6Var.b = wh6Var.b;
        vh6Var.c = wh6Var.c;
        vh6Var.a = j - this.b;
        return this.a.t(new wh6(vh6Var));
    }

    @Override // iia
    public final long u() {
        long u = this.a.u();
        if (u == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return u + this.b;
    }

    @Override // iia
    public final void v(long j) {
        this.a.v(j - this.b);
    }
}
