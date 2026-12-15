// default package

import android.util.Pair;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class cs6 extends zdd {
    public final boolean l;
    public final z1c m;
    public final x1c n;
    public as6 o;
    public zr6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public cs6(bi0 bi0Var, boolean z) {
        super(bi0Var);
        this.l = z && bi0Var.j();
        this.m = new z1c();
        this.n = new x1c();
        a2c h = bi0Var.h();
        if (h == null) {
            this.o = new as6(new bs6(bi0Var.i()), z1c.p, as6.h);
        } else {
            this.o = new as6(h, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // zdd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(a2c a2cVar) {
        long j;
        as6 as6Var;
        zr6 zr6Var;
        Object obj;
        w57 a;
        as6 as6Var2;
        if (this.r) {
            as6 as6Var3 = this.o;
            this.o = new as6(a2cVar, as6Var3.f, as6Var3.g);
            zr6 zr6Var2 = this.p;
            if (zr6Var2 != null) {
                D(zr6Var2.h);
            }
        } else if (a2cVar.p()) {
            if (this.s) {
                as6 as6Var4 = this.o;
                as6Var2 = new as6(a2cVar, as6Var4.f, as6Var4.g);
            } else {
                as6Var2 = new as6(a2cVar, z1c.p, as6.h);
            }
            this.o = as6Var2;
        } else {
            z1c z1cVar = this.m;
            a2cVar.n(0, z1cVar);
            long j2 = z1cVar.k;
            Object obj2 = z1cVar.a;
            zr6 zr6Var3 = this.p;
            x1c x1cVar = this.n;
            if (zr6Var3 != null) {
                long j3 = zr6Var3.b;
                this.o.g(zr6Var3.a.a, x1cVar);
                long j4 = x1cVar.e + j3;
                this.o.m(0, z1cVar, 0L);
                if (j4 != z1cVar.k) {
                    j = j4;
                    Pair i = a2cVar.i(z1cVar, x1cVar, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        as6Var = new as6(a2cVar, obj2, obj3);
                    } else {
                        as6 as6Var5 = this.o;
                        as6Var = new as6(a2cVar, as6Var5.f, as6Var5.g);
                    }
                    this.o = as6Var;
                    zr6Var = this.p;
                    if (zr6Var != null && D(longValue)) {
                        w57 w57Var = zr6Var.a;
                        obj = w57Var.a;
                        if (this.o.g != null && obj.equals(as6.h)) {
                            obj = this.o.g;
                        }
                        a = w57Var.a(obj);
                        this.s = true;
                        this.r = true;
                        n(this.o);
                        if (a != null) {
                            zr6 zr6Var4 = this.p;
                            zr6Var4.getClass();
                            zr6Var4.b(a);
                            return;
                        }
                        return;
                    }
                }
            }
            j = j2;
            Pair i2 = a2cVar.i(z1cVar, x1cVar, 0, j);
            Object obj32 = i2.first;
            long longValue2 = ((Long) i2.second).longValue();
            if (this.s) {
            }
            this.o = as6Var;
            zr6Var = this.p;
            if (zr6Var != null) {
                w57 w57Var2 = zr6Var.a;
                obj = w57Var2.a;
                if (this.o.g != null) {
                    obj = this.o.g;
                }
                a = w57Var2.a(obj);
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

    @Override // zdd
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // bi0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final zr6 c(w57 w57Var, s37 s37Var, long j) {
        zr6 zr6Var = new zr6(w57Var, s37Var, j);
        a7f.p(zr6Var.d == null);
        bi0 bi0Var = this.k;
        zr6Var.d = bi0Var;
        if (!this.r) {
            this.p = zr6Var;
            if (!this.q) {
                this.q = true;
                y(null, bi0Var);
            }
            return zr6Var;
        }
        Object obj = w57Var.a;
        if (this.o.g != null && obj.equals(as6.h)) {
            obj = this.o.g;
        }
        zr6Var.b(w57Var.a(obj));
        return zr6Var;
    }

    public final boolean D(long j) {
        zr6 zr6Var = this.p;
        int b = this.o.b(zr6Var.a.a);
        if (b == -1) {
            return false;
        }
        as6 as6Var = this.o;
        x1c x1cVar = this.n;
        as6Var.f(b, x1cVar, false);
        long j2 = x1cVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        zr6Var.h = j;
        return true;
    }

    @Override // zdd, bi0
    public final boolean a(hz6 hz6Var) {
        return this.k.a(hz6Var);
    }

    @Override // bi0
    public final void o(zz6 zz6Var) {
        zr6 zr6Var = (zr6) zz6Var;
        if (zr6Var.e != null) {
            bi0 bi0Var = zr6Var.d;
            bi0Var.getClass();
            bi0Var.o(zr6Var.e);
        }
        if (zz6Var == this.p) {
            this.p = null;
        }
    }

    @Override // st2, bi0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // zdd, bi0
    public final void t(hz6 hz6Var) {
        if (this.s) {
            as6 as6Var = this.o;
            a2c a2cVar = as6Var.e;
            this.o = new as6(a2cVar instanceof l2c ? new l2c(((l2c) a2cVar).e, hz6Var) : new l2c(a2cVar, hz6Var), as6Var.f, as6Var.g);
        } else {
            this.o = new as6(new bs6(hz6Var), z1c.p, as6.h);
        }
        this.k.t(hz6Var);
    }

    @Override // zdd
    public final w57 z(w57 w57Var) {
        Object obj = w57Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = as6.h;
        }
        return w57Var.a(obj);
    }
}
