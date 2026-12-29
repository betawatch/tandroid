// default package

import android.util.Pair;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class nt6 extends w4g {
    public final boolean l;
    public final cqe m;
    public final aqe n;
    public lt6 o;
    public kt6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public nt6(ri0 ri0Var, boolean z) {
        super(ri0Var);
        this.l = z && ri0Var.j();
        this.m = new cqe();
        this.n = new aqe();
        dqe h = ri0Var.h();
        if (h == null) {
            this.o = new lt6(new mt6(ri0Var.i()), cqe.p, lt6.h);
        } else {
            this.o = new lt6(h, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // w4g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(dqe dqeVar) {
        long j;
        lt6 lt6Var;
        kt6 kt6Var;
        Object obj;
        h77 a;
        lt6 lt6Var2;
        if (this.r) {
            lt6 lt6Var3 = this.o;
            this.o = new lt6(dqeVar, lt6Var3.f, lt6Var3.g);
            kt6 kt6Var2 = this.p;
            if (kt6Var2 != null) {
                D(kt6Var2.h);
            }
        } else if (dqeVar.p()) {
            if (this.s) {
                lt6 lt6Var4 = this.o;
                lt6Var2 = new lt6(dqeVar, lt6Var4.f, lt6Var4.g);
            } else {
                lt6Var2 = new lt6(dqeVar, cqe.p, lt6.h);
            }
            this.o = lt6Var2;
        } else {
            cqe cqeVar = this.m;
            dqeVar.n(0, cqeVar);
            long j2 = cqeVar.k;
            Object obj2 = cqeVar.a;
            kt6 kt6Var3 = this.p;
            aqe aqeVar = this.n;
            if (kt6Var3 != null) {
                long j3 = kt6Var3.b;
                this.o.g(kt6Var3.a.a, aqeVar);
                long j4 = aqeVar.e + j3;
                this.o.m(0, cqeVar, 0L);
                if (j4 != cqeVar.k) {
                    j = j4;
                    Pair i = dqeVar.i(cqeVar, aqeVar, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        lt6Var = new lt6(dqeVar, obj2, obj3);
                    } else {
                        lt6 lt6Var5 = this.o;
                        lt6Var = new lt6(dqeVar, lt6Var5.f, lt6Var5.g);
                    }
                    this.o = lt6Var;
                    kt6Var = this.p;
                    if (kt6Var != null && D(longValue)) {
                        h77 h77Var = kt6Var.a;
                        obj = h77Var.a;
                        if (this.o.g != null && obj.equals(lt6.h)) {
                            obj = this.o.g;
                        }
                        a = h77Var.a(obj);
                        this.s = true;
                        this.r = true;
                        n(this.o);
                        if (a != null) {
                            kt6 kt6Var4 = this.p;
                            kt6Var4.getClass();
                            kt6Var4.a(a);
                            return;
                        }
                        return;
                    }
                }
            }
            j = j2;
            Pair i2 = dqeVar.i(cqeVar, aqeVar, 0, j);
            Object obj32 = i2.first;
            long longValue2 = ((Long) i2.second).longValue();
            if (this.s) {
            }
            this.o = lt6Var;
            kt6Var = this.p;
            if (kt6Var != null) {
                h77 h77Var2 = kt6Var.a;
                obj = h77Var2.a;
                if (this.o.g != null) {
                    obj = this.o.g;
                }
                a = h77Var2.a(obj);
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

    @Override // w4g
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // ri0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final kt6 c(h77 h77Var, cl2 cl2Var, long j) {
        kt6 kt6Var = new kt6(h77Var, cl2Var, j);
        wyh.q(kt6Var.d == null);
        ri0 ri0Var = this.k;
        kt6Var.d = ri0Var;
        if (!this.r) {
            this.p = kt6Var;
            if (!this.q) {
                this.q = true;
                y(null, ri0Var);
            }
            return kt6Var;
        }
        Object obj = h77Var.a;
        if (this.o.g != null && obj.equals(lt6.h)) {
            obj = this.o.g;
        }
        kt6Var.a(h77Var.a(obj));
        return kt6Var;
    }

    public final boolean D(long j) {
        kt6 kt6Var = this.p;
        int b = this.o.b(kt6Var.a.a);
        if (b == -1) {
            return false;
        }
        lt6 lt6Var = this.o;
        aqe aqeVar = this.n;
        lt6Var.f(b, aqeVar, false);
        long j2 = aqeVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        kt6Var.h = j;
        return true;
    }

    @Override // w4g, ri0
    public final boolean a(u07 u07Var) {
        return this.k.a(u07Var);
    }

    @Override // ri0
    public final void o(m17 m17Var) {
        kt6 kt6Var = (kt6) m17Var;
        if (kt6Var.e != null) {
            ri0 ri0Var = kt6Var.d;
            ri0Var.getClass();
            ri0Var.o(kt6Var.e);
        }
        if (m17Var == this.p) {
            this.p = null;
        }
    }

    @Override // et2, ri0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // w4g, ri0
    public final void t(u07 u07Var) {
        if (this.s) {
            lt6 lt6Var = this.o;
            dqe dqeVar = lt6Var.e;
            this.o = new lt6(dqeVar instanceof sqe ? new sqe(((sqe) dqeVar).e, u07Var) : new sqe(dqeVar, u07Var), lt6Var.f, lt6Var.g);
        } else {
            this.o = new lt6(new mt6(u07Var), cqe.p, lt6.h);
        }
        this.k.t(u07Var);
    }

    @Override // w4g
    public final h77 z(h77 h77Var) {
        Object obj = h77Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = lt6.h;
        }
        return h77Var.a(obj);
    }
}
