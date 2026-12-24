// default package

import android.util.Pair;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class mz6 extends mrd {
    public final boolean l;
    public final vcc m;
    public final tcc n;
    public kz6 o;
    public jz6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public mz6(nj0 nj0Var, boolean z) {
        super(nj0Var);
        this.l = z && nj0Var.j();
        this.m = new vcc();
        this.n = new tcc();
        wcc h = nj0Var.h();
        if (h == null) {
            this.o = new kz6(new lz6(nj0Var.i()), vcc.p, kz6.h);
        } else {
            this.o = new kz6(h, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // mrd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(wcc wccVar) {
        long j;
        kz6 kz6Var;
        jz6 jz6Var;
        Object obj;
        fd7 a;
        kz6 kz6Var2;
        if (this.r) {
            kz6 kz6Var3 = this.o;
            this.o = new kz6(wccVar, kz6Var3.f, kz6Var3.g);
            jz6 jz6Var2 = this.p;
            if (jz6Var2 != null) {
                D(jz6Var2.h);
            }
        } else if (wccVar.p()) {
            if (this.s) {
                kz6 kz6Var4 = this.o;
                kz6Var2 = new kz6(wccVar, kz6Var4.f, kz6Var4.g);
            } else {
                kz6Var2 = new kz6(wccVar, vcc.p, kz6.h);
            }
            this.o = kz6Var2;
        } else {
            vcc vccVar = this.m;
            wccVar.n(0, vccVar);
            long j2 = vccVar.k;
            Object obj2 = vccVar.a;
            jz6 jz6Var3 = this.p;
            tcc tccVar = this.n;
            if (jz6Var3 != null) {
                long j3 = jz6Var3.b;
                this.o.g(jz6Var3.a.a, tccVar);
                long j4 = tccVar.e + j3;
                this.o.m(0, vccVar, 0L);
                if (j4 != vccVar.k) {
                    j = j4;
                    Pair i = wccVar.i(vccVar, tccVar, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        kz6Var = new kz6(wccVar, obj2, obj3);
                    } else {
                        kz6 kz6Var5 = this.o;
                        kz6Var = new kz6(wccVar, kz6Var5.f, kz6Var5.g);
                    }
                    this.o = kz6Var;
                    jz6Var = this.p;
                    if (jz6Var != null && D(longValue)) {
                        fd7 fd7Var = jz6Var.a;
                        obj = fd7Var.a;
                        if (this.o.g != null && obj.equals(kz6.h)) {
                            obj = this.o.g;
                        }
                        a = fd7Var.a(obj);
                        this.s = true;
                        this.r = true;
                        n(this.o);
                        if (a != null) {
                            jz6 jz6Var4 = this.p;
                            jz6Var4.getClass();
                            jz6Var4.a(a);
                            return;
                        }
                        return;
                    }
                }
            }
            j = j2;
            Pair i2 = wccVar.i(vccVar, tccVar, 0, j);
            Object obj32 = i2.first;
            long longValue2 = ((Long) i2.second).longValue();
            if (this.s) {
            }
            this.o = kz6Var;
            jz6Var = this.p;
            if (jz6Var != null) {
                fd7 fd7Var2 = jz6Var.a;
                obj = fd7Var2.a;
                if (this.o.g != null) {
                    obj = this.o.g;
                }
                a = fd7Var2.a(obj);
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

    @Override // mrd
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // nj0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final jz6 c(fd7 fd7Var, b73 b73Var, long j) {
        jz6 jz6Var = new jz6(fd7Var, b73Var, j);
        alf.q(jz6Var.d == null);
        nj0 nj0Var = this.k;
        jz6Var.d = nj0Var;
        if (!this.r) {
            this.p = jz6Var;
            if (!this.q) {
                this.q = true;
                y(null, nj0Var);
            }
            return jz6Var;
        }
        Object obj = fd7Var.a;
        if (this.o.g != null && obj.equals(kz6.h)) {
            obj = this.o.g;
        }
        jz6Var.a(fd7Var.a(obj));
        return jz6Var;
    }

    public final boolean D(long j) {
        jz6 jz6Var = this.p;
        int b = this.o.b(jz6Var.a.a);
        if (b == -1) {
            return false;
        }
        kz6 kz6Var = this.o;
        tcc tccVar = this.n;
        kz6Var.f(b, tccVar, false);
        long j2 = tccVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        jz6Var.h = j;
        return true;
    }

    @Override // mrd, nj0
    public final boolean a(s67 s67Var) {
        return this.k.a(s67Var);
    }

    @Override // nj0
    public final void o(j77 j77Var) {
        jz6 jz6Var = (jz6) j77Var;
        if (jz6Var.e != null) {
            nj0 nj0Var = jz6Var.d;
            nj0Var.getClass();
            nj0Var.o(jz6Var.e);
        }
        if (j77Var == this.p) {
            this.p = null;
        }
    }

    @Override // aw2, nj0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // mrd, nj0
    public final void t(s67 s67Var) {
        if (this.s) {
            kz6 kz6Var = this.o;
            wcc wccVar = kz6Var.e;
            this.o = new kz6(wccVar instanceof ldc ? new ldc(((ldc) wccVar).e, s67Var) : new ldc(wccVar, s67Var), kz6Var.f, kz6Var.g);
        } else {
            this.o = new kz6(new lz6(s67Var), vcc.p, kz6.h);
        }
        this.k.t(s67Var);
    }

    @Override // mrd
    public final fd7 z(fd7 fd7Var) {
        Object obj = fd7Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = kz6.h;
        }
        return fd7Var.a(obj);
    }
}
