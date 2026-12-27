// default package

import android.util.Pair;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ez6 extends raf {
    public final boolean l;
    public final zvd m;
    public final xvd n;
    public cz6 o;
    public bz6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public ez6(kj0 kj0Var, boolean z) {
        super(kj0Var);
        this.l = z && kj0Var.j();
        this.m = new zvd();
        this.n = new xvd();
        awd h = kj0Var.h();
        if (h == null) {
            this.o = new cz6(new dz6(kj0Var.i()), zvd.p, cz6.h);
        } else {
            this.o = new cz6(h, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // raf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(awd awdVar) {
        long j;
        cz6 cz6Var;
        bz6 bz6Var;
        Object obj;
        xc7 a;
        cz6 cz6Var2;
        if (this.r) {
            cz6 cz6Var3 = this.o;
            this.o = new cz6(awdVar, cz6Var3.f, cz6Var3.g);
            bz6 bz6Var2 = this.p;
            if (bz6Var2 != null) {
                D(bz6Var2.h);
            }
        } else if (awdVar.p()) {
            if (this.s) {
                cz6 cz6Var4 = this.o;
                cz6Var2 = new cz6(awdVar, cz6Var4.f, cz6Var4.g);
            } else {
                cz6Var2 = new cz6(awdVar, zvd.p, cz6.h);
            }
            this.o = cz6Var2;
        } else {
            zvd zvdVar = this.m;
            awdVar.n(0, zvdVar);
            long j2 = zvdVar.k;
            Object obj2 = zvdVar.a;
            bz6 bz6Var3 = this.p;
            xvd xvdVar = this.n;
            if (bz6Var3 != null) {
                long j3 = bz6Var3.b;
                this.o.g(bz6Var3.a.a, xvdVar);
                long j4 = xvdVar.e + j3;
                this.o.m(0, zvdVar, 0L);
                if (j4 != zvdVar.k) {
                    j = j4;
                    Pair i = awdVar.i(zvdVar, xvdVar, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        cz6Var = new cz6(awdVar, obj2, obj3);
                    } else {
                        cz6 cz6Var5 = this.o;
                        cz6Var = new cz6(awdVar, cz6Var5.f, cz6Var5.g);
                    }
                    this.o = cz6Var;
                    bz6Var = this.p;
                    if (bz6Var != null && D(longValue)) {
                        xc7 xc7Var = bz6Var.a;
                        obj = xc7Var.a;
                        if (this.o.g != null && obj.equals(cz6.h)) {
                            obj = this.o.g;
                        }
                        a = xc7Var.a(obj);
                        this.s = true;
                        this.r = true;
                        n(this.o);
                        if (a != null) {
                            bz6 bz6Var4 = this.p;
                            bz6Var4.getClass();
                            bz6Var4.a(a);
                            return;
                        }
                        return;
                    }
                }
            }
            j = j2;
            Pair i2 = awdVar.i(zvdVar, xvdVar, 0, j);
            Object obj32 = i2.first;
            long longValue2 = ((Long) i2.second).longValue();
            if (this.s) {
            }
            this.o = cz6Var;
            bz6Var = this.p;
            if (bz6Var != null) {
                xc7 xc7Var2 = bz6Var.a;
                obj = xc7Var2.a;
                if (this.o.g != null) {
                    obj = this.o.g;
                }
                a = xc7Var2.a(obj);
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

    @Override // raf
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // kj0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final bz6 c(xc7 xc7Var, t63 t63Var, long j) {
        bz6 bz6Var = new bz6(xc7Var, t63Var, j);
        i4h.q(bz6Var.d == null);
        kj0 kj0Var = this.k;
        bz6Var.d = kj0Var;
        if (!this.r) {
            this.p = bz6Var;
            if (!this.q) {
                this.q = true;
                y(null, kj0Var);
            }
            return bz6Var;
        }
        Object obj = xc7Var.a;
        if (this.o.g != null && obj.equals(cz6.h)) {
            obj = this.o.g;
        }
        bz6Var.a(xc7Var.a(obj));
        return bz6Var;
    }

    public final boolean D(long j) {
        bz6 bz6Var = this.p;
        int b = this.o.b(bz6Var.a.a);
        if (b == -1) {
            return false;
        }
        cz6 cz6Var = this.o;
        xvd xvdVar = this.n;
        cz6Var.f(b, xvdVar, false);
        long j2 = xvdVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        bz6Var.h = j;
        return true;
    }

    @Override // raf, kj0
    public final boolean a(l67 l67Var) {
        return this.k.a(l67Var);
    }

    @Override // kj0
    public final void o(c77 c77Var) {
        bz6 bz6Var = (bz6) c77Var;
        if (bz6Var.e != null) {
            kj0 kj0Var = bz6Var.d;
            kj0Var.getClass();
            kj0Var.o(bz6Var.e);
        }
        if (c77Var == this.p) {
            this.p = null;
        }
    }

    @Override // sv2, kj0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // raf, kj0
    public final void t(l67 l67Var) {
        if (this.s) {
            cz6 cz6Var = this.o;
            awd awdVar = cz6Var.e;
            this.o = new cz6(awdVar instanceof pwd ? new pwd(((pwd) awdVar).e, l67Var) : new pwd(awdVar, l67Var), cz6Var.f, cz6Var.g);
        } else {
            this.o = new cz6(new dz6(l67Var), zvd.p, cz6.h);
        }
        this.k.t(l67Var);
    }

    @Override // raf
    public final xc7 z(xc7 xc7Var) {
        Object obj = xc7Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = cz6.h;
        }
        return xc7Var.a(obj);
    }
}
