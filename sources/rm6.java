// default package

import android.util.Pair;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rm6 extends f6d {
    public final boolean l;
    public final pub m;
    public final nub n;
    public pm6 o;
    public om6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public rm6(rg0 rg0Var, boolean z) {
        super(rg0Var);
        this.l = z && rg0Var.j();
        this.m = new pub();
        this.n = new nub();
        qub h = rg0Var.h();
        if (h == null) {
            this.o = new pm6(new qm6(rg0Var.i()), pub.p, pm6.h);
        } else {
            this.o = new pm6(h, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // f6d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(qub qubVar) {
        long j;
        pm6 pm6Var;
        om6 om6Var;
        Object obj;
        z07 a;
        pm6 pm6Var2;
        if (this.r) {
            pm6 pm6Var3 = this.o;
            this.o = new pm6(qubVar, pm6Var3.f, pm6Var3.g);
            om6 om6Var2 = this.p;
            if (om6Var2 != null) {
                D(om6Var2.h);
            }
        } else if (qubVar.p()) {
            if (this.s) {
                pm6 pm6Var4 = this.o;
                pm6Var2 = new pm6(qubVar, pm6Var4.f, pm6Var4.g);
            } else {
                pm6Var2 = new pm6(qubVar, pub.p, pm6.h);
            }
            this.o = pm6Var2;
        } else {
            pub pubVar = this.m;
            qubVar.n(0, pubVar);
            long j2 = pubVar.k;
            Object obj2 = pubVar.a;
            om6 om6Var3 = this.p;
            nub nubVar = this.n;
            if (om6Var3 != null) {
                long j3 = om6Var3.b;
                this.o.g(om6Var3.a.a, nubVar);
                long j4 = nubVar.e + j3;
                this.o.m(0, pubVar, 0L);
                if (j4 != pubVar.k) {
                    j = j4;
                    Pair i = qubVar.i(pubVar, nubVar, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        pm6Var = new pm6(qubVar, obj2, obj3);
                    } else {
                        pm6 pm6Var5 = this.o;
                        pm6Var = new pm6(qubVar, pm6Var5.f, pm6Var5.g);
                    }
                    this.o = pm6Var;
                    om6Var = this.p;
                    if (om6Var != null && D(longValue)) {
                        z07 z07Var = om6Var.a;
                        obj = z07Var.a;
                        if (this.o.g != null && obj.equals(pm6.h)) {
                            obj = this.o.g;
                        }
                        a = z07Var.a(obj);
                        this.s = true;
                        this.r = true;
                        n(this.o);
                        if (a != null) {
                            om6 om6Var4 = this.p;
                            om6Var4.getClass();
                            om6Var4.b(a);
                            return;
                        }
                        return;
                    }
                }
            }
            j = j2;
            Pair i2 = qubVar.i(pubVar, nubVar, 0, j);
            Object obj32 = i2.first;
            long longValue2 = ((Long) i2.second).longValue();
            if (this.s) {
            }
            this.o = pm6Var;
            om6Var = this.p;
            if (om6Var != null) {
                z07 z07Var2 = om6Var.a;
                obj = z07Var2.a;
                if (this.o.g != null) {
                    obj = this.o.g;
                }
                a = z07Var2.a(obj);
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

    @Override // f6d
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // rg0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final om6 c(z07 z07Var, vy6 vy6Var, long j) {
        om6 om6Var = new om6(z07Var, vy6Var, j);
        yye.p(om6Var.d == null);
        rg0 rg0Var = this.k;
        om6Var.d = rg0Var;
        if (!this.r) {
            this.p = om6Var;
            if (!this.q) {
                this.q = true;
                y(null, rg0Var);
            }
            return om6Var;
        }
        Object obj = z07Var.a;
        if (this.o.g != null && obj.equals(pm6.h)) {
            obj = this.o.g;
        }
        om6Var.b(z07Var.a(obj));
        return om6Var;
    }

    public final boolean D(long j) {
        om6 om6Var = this.p;
        int b = this.o.b(om6Var.a.a);
        if (b == -1) {
            return false;
        }
        pm6 pm6Var = this.o;
        nub nubVar = this.n;
        pm6Var.f(b, nubVar, false);
        long j2 = nubVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        om6Var.h = j;
        return true;
    }

    @Override // f6d, rg0
    public final boolean a(ju6 ju6Var) {
        return this.k.a(ju6Var);
    }

    @Override // rg0
    public final void o(bv6 bv6Var) {
        om6 om6Var = (om6) bv6Var;
        if (om6Var.e != null) {
            rg0 rg0Var = om6Var.d;
            rg0Var.getClass();
            rg0Var.o(om6Var.e);
        }
        if (bv6Var == this.p) {
            this.p = null;
        }
    }

    @Override // lr2, rg0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // f6d, rg0
    public final void t(ju6 ju6Var) {
        if (this.s) {
            pm6 pm6Var = this.o;
            qub qubVar = pm6Var.e;
            this.o = new pm6(qubVar instanceof bvb ? new bvb(((bvb) qubVar).e, ju6Var) : new bvb(qubVar, ju6Var), pm6Var.f, pm6Var.g);
        } else {
            this.o = new pm6(new qm6(ju6Var), pub.p, pm6.h);
        }
        this.k.t(ju6Var);
    }

    @Override // f6d
    public final z07 z(z07 z07Var) {
        Object obj = z07Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = pm6.h;
        }
        return z07Var.a(obj);
    }
}
