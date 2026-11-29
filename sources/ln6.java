// default package

import android.util.Pair;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ln6 extends s6d {
    public final boolean l;
    public final bvb m;
    public final zub n;
    public jn6 o;
    public in6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public ln6(sh0 sh0Var, boolean z) {
        super(sh0Var);
        this.l = z && sh0Var.j();
        this.m = new bvb();
        this.n = new zub();
        cvb h = sh0Var.h();
        if (h == null) {
            this.o = new jn6(new kn6(sh0Var.i()), bvb.p, jn6.h);
        } else {
            this.o = new jn6(h, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // s6d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(cvb cvbVar) {
        long j;
        jn6 jn6Var;
        in6 in6Var;
        Object obj;
        s17 a;
        jn6 jn6Var2;
        if (this.r) {
            jn6 jn6Var3 = this.o;
            this.o = new jn6(cvbVar, jn6Var3.f, jn6Var3.g);
            in6 in6Var2 = this.p;
            if (in6Var2 != null) {
                D(in6Var2.h);
            }
        } else if (cvbVar.p()) {
            if (this.s) {
                jn6 jn6Var4 = this.o;
                jn6Var2 = new jn6(cvbVar, jn6Var4.f, jn6Var4.g);
            } else {
                jn6Var2 = new jn6(cvbVar, bvb.p, jn6.h);
            }
            this.o = jn6Var2;
        } else {
            bvb bvbVar = this.m;
            cvbVar.n(0, bvbVar);
            long j2 = bvbVar.k;
            Object obj2 = bvbVar.a;
            in6 in6Var3 = this.p;
            zub zubVar = this.n;
            if (in6Var3 != null) {
                long j3 = in6Var3.b;
                this.o.g(in6Var3.a.a, zubVar);
                long j4 = zubVar.e + j3;
                this.o.m(0, bvbVar, 0L);
                if (j4 != bvbVar.k) {
                    j = j4;
                    Pair i = cvbVar.i(bvbVar, zubVar, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        jn6Var = new jn6(cvbVar, obj2, obj3);
                    } else {
                        jn6 jn6Var5 = this.o;
                        jn6Var = new jn6(cvbVar, jn6Var5.f, jn6Var5.g);
                    }
                    this.o = jn6Var;
                    in6Var = this.p;
                    if (in6Var != null && D(longValue)) {
                        s17 s17Var = in6Var.a;
                        obj = s17Var.a;
                        if (this.o.g != null && obj.equals(jn6.h)) {
                            obj = this.o.g;
                        }
                        a = s17Var.a(obj);
                        this.s = true;
                        this.r = true;
                        n(this.o);
                        if (a != null) {
                            in6 in6Var4 = this.p;
                            in6Var4.getClass();
                            in6Var4.b(a);
                            return;
                        }
                        return;
                    }
                }
            }
            j = j2;
            Pair i2 = cvbVar.i(bvbVar, zubVar, 0, j);
            Object obj32 = i2.first;
            long longValue2 = ((Long) i2.second).longValue();
            if (this.s) {
            }
            this.o = jn6Var;
            in6Var = this.p;
            if (in6Var != null) {
                s17 s17Var2 = in6Var.a;
                obj = s17Var2.a;
                if (this.o.g != null) {
                    obj = this.o.g;
                }
                a = s17Var2.a(obj);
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

    @Override // s6d
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // sh0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final in6 c(s17 s17Var, oz6 oz6Var, long j) {
        in6 in6Var = new in6(s17Var, oz6Var, j);
        kze.p(in6Var.d == null);
        sh0 sh0Var = this.k;
        in6Var.d = sh0Var;
        if (!this.r) {
            this.p = in6Var;
            if (!this.q) {
                this.q = true;
                y(null, sh0Var);
            }
            return in6Var;
        }
        Object obj = s17Var.a;
        if (this.o.g != null && obj.equals(jn6.h)) {
            obj = this.o.g;
        }
        in6Var.b(s17Var.a(obj));
        return in6Var;
    }

    public final boolean D(long j) {
        in6 in6Var = this.p;
        int b = this.o.b(in6Var.a.a);
        if (b == -1) {
            return false;
        }
        jn6 jn6Var = this.o;
        zub zubVar = this.n;
        jn6Var.f(b, zubVar, false);
        long j2 = zubVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        in6Var.h = j;
        return true;
    }

    @Override // s6d, sh0
    public final boolean a(dv6 dv6Var) {
        return this.k.a(dv6Var);
    }

    @Override // sh0
    public final void o(vv6 vv6Var) {
        in6 in6Var = (in6) vv6Var;
        if (in6Var.e != null) {
            sh0 sh0Var = in6Var.d;
            sh0Var.getClass();
            sh0Var.o(in6Var.e);
        }
        if (vv6Var == this.p) {
            this.p = null;
        }
    }

    @Override // is2, sh0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // s6d, sh0
    public final void t(dv6 dv6Var) {
        if (this.s) {
            jn6 jn6Var = this.o;
            cvb cvbVar = jn6Var.e;
            this.o = new jn6(cvbVar instanceof nvb ? new nvb(((nvb) cvbVar).e, dv6Var) : new nvb(cvbVar, dv6Var), jn6Var.f, jn6Var.g);
        } else {
            this.o = new jn6(new kn6(dv6Var), bvb.p, jn6.h);
        }
        this.k.t(dv6Var);
    }

    @Override // s6d
    public final s17 z(s17 s17Var) {
        Object obj = s17Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = jn6.h;
        }
        return s17Var.a(obj);
    }
}
