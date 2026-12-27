// default package

import android.util.Pair;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qy6 extends c9f {
    public final boolean l;
    public final mud m;
    public final kud n;
    public oy6 o;
    public ny6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public qy6(kj0 kj0Var, boolean z) {
        super(kj0Var);
        this.l = z && kj0Var.j();
        this.m = new mud();
        this.n = new kud();
        nud h = kj0Var.h();
        if (h == null) {
            this.o = new oy6(new py6(kj0Var.i()), mud.p, oy6.h);
        } else {
            this.o = new oy6(h, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // c9f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(nud nudVar) {
        long j;
        oy6 oy6Var;
        ny6 ny6Var;
        Object obj;
        jc7 a;
        oy6 oy6Var2;
        if (this.r) {
            oy6 oy6Var3 = this.o;
            this.o = new oy6(nudVar, oy6Var3.f, oy6Var3.g);
            ny6 ny6Var2 = this.p;
            if (ny6Var2 != null) {
                D(ny6Var2.h);
            }
        } else if (nudVar.p()) {
            if (this.s) {
                oy6 oy6Var4 = this.o;
                oy6Var2 = new oy6(nudVar, oy6Var4.f, oy6Var4.g);
            } else {
                oy6Var2 = new oy6(nudVar, mud.p, oy6.h);
            }
            this.o = oy6Var2;
        } else {
            mud mudVar = this.m;
            nudVar.n(0, mudVar);
            long j2 = mudVar.k;
            Object obj2 = mudVar.a;
            ny6 ny6Var3 = this.p;
            kud kudVar = this.n;
            if (ny6Var3 != null) {
                long j3 = ny6Var3.b;
                this.o.g(ny6Var3.a.a, kudVar);
                long j4 = kudVar.e + j3;
                this.o.m(0, mudVar, 0L);
                if (j4 != mudVar.k) {
                    j = j4;
                    Pair i = nudVar.i(mudVar, kudVar, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        oy6Var = new oy6(nudVar, obj2, obj3);
                    } else {
                        oy6 oy6Var5 = this.o;
                        oy6Var = new oy6(nudVar, oy6Var5.f, oy6Var5.g);
                    }
                    this.o = oy6Var;
                    ny6Var = this.p;
                    if (ny6Var != null && D(longValue)) {
                        jc7 jc7Var = ny6Var.a;
                        obj = jc7Var.a;
                        if (this.o.g != null && obj.equals(oy6.h)) {
                            obj = this.o.g;
                        }
                        a = jc7Var.a(obj);
                        this.s = true;
                        this.r = true;
                        n(this.o);
                        if (a != null) {
                            ny6 ny6Var4 = this.p;
                            ny6Var4.getClass();
                            ny6Var4.a(a);
                            return;
                        }
                        return;
                    }
                }
            }
            j = j2;
            Pair i2 = nudVar.i(mudVar, kudVar, 0, j);
            Object obj32 = i2.first;
            long longValue2 = ((Long) i2.second).longValue();
            if (this.s) {
            }
            this.o = oy6Var;
            ny6Var = this.p;
            if (ny6Var != null) {
                jc7 jc7Var2 = ny6Var.a;
                obj = jc7Var2.a;
                if (this.o.g != null) {
                    obj = this.o.g;
                }
                a = jc7Var2.a(obj);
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

    @Override // c9f
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // kj0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final ny6 c(jc7 jc7Var, s63 s63Var, long j) {
        ny6 ny6Var = new ny6(jc7Var, s63Var, j);
        v2h.q(ny6Var.d == null);
        kj0 kj0Var = this.k;
        ny6Var.d = kj0Var;
        if (!this.r) {
            this.p = ny6Var;
            if (!this.q) {
                this.q = true;
                y(null, kj0Var);
            }
            return ny6Var;
        }
        Object obj = jc7Var.a;
        if (this.o.g != null && obj.equals(oy6.h)) {
            obj = this.o.g;
        }
        ny6Var.a(jc7Var.a(obj));
        return ny6Var;
    }

    public final boolean D(long j) {
        ny6 ny6Var = this.p;
        int b = this.o.b(ny6Var.a.a);
        if (b == -1) {
            return false;
        }
        oy6 oy6Var = this.o;
        kud kudVar = this.n;
        oy6Var.f(b, kudVar, false);
        long j2 = kudVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        ny6Var.h = j;
        return true;
    }

    @Override // c9f, kj0
    public final boolean a(x57 x57Var) {
        return this.k.a(x57Var);
    }

    @Override // kj0
    public final void o(o67 o67Var) {
        ny6 ny6Var = (ny6) o67Var;
        if (ny6Var.e != null) {
            kj0 kj0Var = ny6Var.d;
            kj0Var.getClass();
            kj0Var.o(ny6Var.e);
        }
        if (o67Var == this.p) {
            this.p = null;
        }
    }

    @Override // rv2, kj0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // c9f, kj0
    public final void t(x57 x57Var) {
        if (this.s) {
            oy6 oy6Var = this.o;
            nud nudVar = oy6Var.e;
            this.o = new oy6(nudVar instanceof cvd ? new cvd(((cvd) nudVar).e, x57Var) : new cvd(nudVar, x57Var), oy6Var.f, oy6Var.g);
        } else {
            this.o = new oy6(new py6(x57Var), mud.p, oy6.h);
        }
        this.k.t(x57Var);
    }

    @Override // c9f
    public final jc7 z(jc7 jc7Var) {
        Object obj = jc7Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = oy6.h;
        }
        return jc7Var.a(obj);
    }
}
