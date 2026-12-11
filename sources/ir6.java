// default package

import android.util.Pair;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ir6 extends gcd {
    public final boolean l;
    public final i0c m;
    public final g0c n;
    public gr6 o;
    public fr6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public ir6(bi0 bi0Var, boolean z) {
        super(bi0Var);
        this.l = z && bi0Var.j();
        this.m = new i0c();
        this.n = new g0c();
        j0c h = bi0Var.h();
        if (h == null) {
            this.o = new gr6(new hr6(bi0Var.i()), i0c.p, gr6.h);
        } else {
            this.o = new gr6(h, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // gcd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(j0c j0cVar) {
        long j;
        gr6 gr6Var;
        fr6 fr6Var;
        Object obj;
        b57 a;
        gr6 gr6Var2;
        if (this.r) {
            gr6 gr6Var3 = this.o;
            this.o = new gr6(j0cVar, gr6Var3.f, gr6Var3.g);
            fr6 fr6Var2 = this.p;
            if (fr6Var2 != null) {
                D(fr6Var2.h);
            }
        } else if (j0cVar.p()) {
            if (this.s) {
                gr6 gr6Var4 = this.o;
                gr6Var2 = new gr6(j0cVar, gr6Var4.f, gr6Var4.g);
            } else {
                gr6Var2 = new gr6(j0cVar, i0c.p, gr6.h);
            }
            this.o = gr6Var2;
        } else {
            i0c i0cVar = this.m;
            j0cVar.n(0, i0cVar);
            long j2 = i0cVar.k;
            Object obj2 = i0cVar.a;
            fr6 fr6Var3 = this.p;
            g0c g0cVar = this.n;
            if (fr6Var3 != null) {
                long j3 = fr6Var3.b;
                this.o.g(fr6Var3.a.a, g0cVar);
                long j4 = g0cVar.e + j3;
                this.o.m(0, i0cVar, 0L);
                if (j4 != i0cVar.k) {
                    j = j4;
                    Pair i = j0cVar.i(i0cVar, g0cVar, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        gr6Var = new gr6(j0cVar, obj2, obj3);
                    } else {
                        gr6 gr6Var5 = this.o;
                        gr6Var = new gr6(j0cVar, gr6Var5.f, gr6Var5.g);
                    }
                    this.o = gr6Var;
                    fr6Var = this.p;
                    if (fr6Var != null && D(longValue)) {
                        b57 b57Var = fr6Var.a;
                        obj = b57Var.a;
                        if (this.o.g != null && obj.equals(gr6.h)) {
                            obj = this.o.g;
                        }
                        a = b57Var.a(obj);
                        this.s = true;
                        this.r = true;
                        n(this.o);
                        if (a != null) {
                            fr6 fr6Var4 = this.p;
                            fr6Var4.getClass();
                            fr6Var4.b(a);
                            return;
                        }
                        return;
                    }
                }
            }
            j = j2;
            Pair i2 = j0cVar.i(i0cVar, g0cVar, 0, j);
            Object obj32 = i2.first;
            long longValue2 = ((Long) i2.second).longValue();
            if (this.s) {
            }
            this.o = gr6Var;
            fr6Var = this.p;
            if (fr6Var != null) {
                b57 b57Var2 = fr6Var.a;
                obj = b57Var2.a;
                if (this.o.g != null) {
                    obj = this.o.g;
                }
                a = b57Var2.a(obj);
                this.s = true;
                this.r = true;
                n(this.o);
                if (a != null) {
                }
            }
        }
        a = null;
        this.s = true;
        this.r = true;
        n(this.o);
        if (a != null) {
        }
    }

    @Override // gcd
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // bi0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final fr6 c(b57 b57Var, x27 x27Var, long j) {
        fr6 fr6Var = new fr6(b57Var, x27Var, j);
        g5f.p(fr6Var.d == null);
        bi0 bi0Var = this.k;
        fr6Var.d = bi0Var;
        if (!this.r) {
            this.p = fr6Var;
            if (!this.q) {
                this.q = true;
                y(null, bi0Var);
            }
            return fr6Var;
        }
        Object obj = b57Var.a;
        if (this.o.g != null && obj.equals(gr6.h)) {
            obj = this.o.g;
        }
        fr6Var.b(b57Var.a(obj));
        return fr6Var;
    }

    public final boolean D(long j) {
        fr6 fr6Var = this.p;
        int b = this.o.b(fr6Var.a.a);
        if (b == -1) {
            return false;
        }
        gr6 gr6Var = this.o;
        g0c g0cVar = this.n;
        gr6Var.f(b, g0cVar, false);
        long j2 = g0cVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        fr6Var.h = j;
        return true;
    }

    @Override // gcd, bi0
    public final boolean a(my6 my6Var) {
        return this.k.a(my6Var);
    }

    @Override // bi0
    public final void o(ez6 ez6Var) {
        fr6 fr6Var = (fr6) ez6Var;
        if (fr6Var.e != null) {
            bi0 bi0Var = fr6Var.d;
            bi0Var.getClass();
            bi0Var.o(fr6Var.e);
        }
        if (ez6Var == this.p) {
            this.p = null;
        }
    }

    @Override // gt2, bi0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // gcd, bi0
    public final void t(my6 my6Var) {
        if (this.s) {
            gr6 gr6Var = this.o;
            j0c j0cVar = gr6Var.e;
            this.o = new gr6(j0cVar instanceof u0c ? new u0c(((u0c) j0cVar).e, my6Var) : new u0c(j0cVar, my6Var), gr6Var.f, gr6Var.g);
        } else {
            this.o = new gr6(new hr6(my6Var), i0c.p, gr6.h);
        }
        this.k.t(my6Var);
    }

    @Override // gcd
    public final b57 z(b57 b57Var) {
        Object obj = b57Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = gr6.h;
        }
        return b57Var.a(obj);
    }
}
