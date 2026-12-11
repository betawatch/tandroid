// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class a0c implements ez6, dz6 {
    public final ez6 a;
    public final long b;
    public dz6 c;

    public a0c(ez6 ez6Var, long j) {
        this.a = ez6Var;
        this.b = j;
    }

    @Override // dz6
    public final void a(ez6 ez6Var) {
        dz6 dz6Var = this.c;
        dz6Var.getClass();
        dz6Var.a(this);
    }

    @Override // ez6
    public final long c(m94[] m94VarArr, boolean[] zArr, o0a[] o0aVarArr, boolean[] zArr2, long j) {
        o0a[] o0aVarArr2 = new o0a[o0aVarArr.length];
        int i = 0;
        while (true) {
            o0a o0aVar = null;
            if (i >= o0aVarArr.length) {
                break;
            }
            zzb zzbVar = (zzb) o0aVarArr[i];
            if (zzbVar != null) {
                o0aVar = zzbVar.a;
            }
            o0aVarArr2[i] = o0aVar;
            i++;
        }
        ez6 ez6Var = this.a;
        long j2 = this.b;
        long c = ez6Var.c(m94VarArr, zArr, o0aVarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < o0aVarArr.length; i2++) {
            o0a o0aVar2 = o0aVarArr2[i2];
            if (o0aVar2 == null) {
                o0aVarArr[i2] = null;
            } else {
                o0a o0aVar3 = o0aVarArr[i2];
                if (o0aVar3 == null || ((zzb) o0aVar3).a != o0aVar2) {
                    o0aVarArr[i2] = new zzb(o0aVar2, j2);
                }
            }
        }
        return c + j2;
    }

    @Override // ez6
    public final void d() {
        String str = nkc.a;
        this.a.d();
    }

    @Override // aga
    public final long e() {
        long e = this.a.e();
        if (e == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return e + this.b;
    }

    @Override // zfa
    public final void f(aga agaVar) {
        dz6 dz6Var = this.c;
        dz6Var.getClass();
        dz6Var.f(this);
    }

    @Override // aga
    public final boolean g() {
        return this.a.g();
    }

    @Override // ez6
    public final long i(long j, r6a r6aVar) {
        long j2 = this.b;
        return this.a.i(j - j2, r6aVar) + j2;
    }

    @Override // ez6
    public final void k() {
        this.a.k();
    }

    @Override // ez6
    public final long l(long j) {
        long j2 = this.b;
        return this.a.l(j - j2) + j2;
    }

    @Override // ez6
    public final void m(long j) {
        this.a.m(j - this.b);
    }

    @Override // ez6
    public final long o() {
        long o = this.a.o();
        if (o == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return o + this.b;
    }

    @Override // ez6
    public final void p(dz6 dz6Var, long j) {
        this.c = dz6Var;
        this.a.p(this, j - this.b);
    }

    @Override // ez6
    public final aac q() {
        return this.a.q();
    }

    @Override // aga
    public final boolean s(rg6 rg6Var) {
        qg6 qg6Var = new qg6();
        long j = rg6Var.a;
        qg6Var.b = rg6Var.b;
        qg6Var.c = rg6Var.c;
        qg6Var.a = j - this.b;
        return this.a.s(new rg6(qg6Var));
    }

    @Override // aga
    public final long t() {
        long t = this.a.t();
        if (t == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return t + this.b;
    }

    @Override // aga
    public final void u(long j) {
        this.a.u(j - this.b);
    }
}
