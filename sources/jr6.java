// default package

import android.util.Pair;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jr6 extends ocd {
    public final boolean l;
    public final n0c m;
    public final l0c n;
    public hr6 o;
    public gr6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public jr6(ai0 ai0Var, boolean z) {
        super(ai0Var);
        this.l = z && ai0Var.j();
        this.m = new n0c();
        this.n = new l0c();
        o0c h = ai0Var.h();
        if (h == null) {
            this.o = new hr6(new ir6(ai0Var.i()), n0c.p, hr6.h);
        } else {
            this.o = new hr6(h, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // ocd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(o0c o0cVar) {
        long j;
        hr6 hr6Var;
        gr6 gr6Var;
        Object obj;
        n57 a;
        hr6 hr6Var2;
        if (this.r) {
            hr6 hr6Var3 = this.o;
            this.o = new hr6(o0cVar, hr6Var3.f, hr6Var3.g);
            gr6 gr6Var2 = this.p;
            if (gr6Var2 != null) {
                D(gr6Var2.h);
            }
        } else if (o0cVar.p()) {
            if (this.s) {
                hr6 hr6Var4 = this.o;
                hr6Var2 = new hr6(o0cVar, hr6Var4.f, hr6Var4.g);
            } else {
                hr6Var2 = new hr6(o0cVar, n0c.p, hr6.h);
            }
            this.o = hr6Var2;
        } else {
            n0c n0cVar = this.m;
            o0cVar.n(0, n0cVar);
            long j2 = n0cVar.k;
            Object obj2 = n0cVar.a;
            gr6 gr6Var3 = this.p;
            l0c l0cVar = this.n;
            if (gr6Var3 != null) {
                long j3 = gr6Var3.b;
                this.o.g(gr6Var3.a.a, l0cVar);
                long j4 = l0cVar.e + j3;
                this.o.m(0, n0cVar, 0L);
                if (j4 != n0cVar.k) {
                    j = j4;
                    Pair i = o0cVar.i(n0cVar, l0cVar, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        hr6Var = new hr6(o0cVar, obj2, obj3);
                    } else {
                        hr6 hr6Var5 = this.o;
                        hr6Var = new hr6(o0cVar, hr6Var5.f, hr6Var5.g);
                    }
                    this.o = hr6Var;
                    gr6Var = this.p;
                    if (gr6Var != null && D(longValue)) {
                        n57 n57Var = gr6Var.a;
                        obj = n57Var.a;
                        if (this.o.g != null && obj.equals(hr6.h)) {
                            obj = this.o.g;
                        }
                        a = n57Var.a(obj);
                        this.s = true;
                        this.r = true;
                        n(this.o);
                        if (a != null) {
                            gr6 gr6Var4 = this.p;
                            gr6Var4.getClass();
                            gr6Var4.b(a);
                            return;
                        }
                        return;
                    }
                }
            }
            j = j2;
            Pair i2 = o0cVar.i(n0cVar, l0cVar, 0, j);
            Object obj32 = i2.first;
            long longValue2 = ((Long) i2.second).longValue();
            if (this.s) {
            }
            this.o = hr6Var;
            gr6Var = this.p;
            if (gr6Var != null) {
                n57 n57Var2 = gr6Var.a;
                obj = n57Var2.a;
                if (this.o.g != null) {
                    obj = this.o.g;
                }
                a = n57Var2.a(obj);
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

    @Override // ocd
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // ai0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final gr6 c(n57 n57Var, j37 j37Var, long j) {
        gr6 gr6Var = new gr6(n57Var, j37Var, j);
        p5f.p(gr6Var.d == null);
        ai0 ai0Var = this.k;
        gr6Var.d = ai0Var;
        if (!this.r) {
            this.p = gr6Var;
            if (!this.q) {
                this.q = true;
                y(null, ai0Var);
            }
            return gr6Var;
        }
        Object obj = n57Var.a;
        if (this.o.g != null && obj.equals(hr6.h)) {
            obj = this.o.g;
        }
        gr6Var.b(n57Var.a(obj));
        return gr6Var;
    }

    public final boolean D(long j) {
        gr6 gr6Var = this.p;
        int b = this.o.b(gr6Var.a.a);
        if (b == -1) {
            return false;
        }
        hr6 hr6Var = this.o;
        l0c l0cVar = this.n;
        hr6Var.f(b, l0cVar, false);
        long j2 = l0cVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        gr6Var.h = j;
        return true;
    }

    @Override // ocd, ai0
    public final boolean a(yy6 yy6Var) {
        return this.k.a(yy6Var);
    }

    @Override // ai0
    public final void o(qz6 qz6Var) {
        gr6 gr6Var = (gr6) qz6Var;
        if (gr6Var.e != null) {
            ai0 ai0Var = gr6Var.d;
            ai0Var.getClass();
            ai0Var.o(gr6Var.e);
        }
        if (qz6Var == this.p) {
            this.p = null;
        }
    }

    @Override // ht2, ai0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // ocd, ai0
    public final void t(yy6 yy6Var) {
        if (this.s) {
            hr6 hr6Var = this.o;
            o0c o0cVar = hr6Var.e;
            this.o = new hr6(o0cVar instanceof z0c ? new z0c(((z0c) o0cVar).e, yy6Var) : new z0c(o0cVar, yy6Var), hr6Var.f, hr6Var.g);
        } else {
            this.o = new hr6(new ir6(yy6Var), n0c.p, hr6.h);
        }
        this.k.t(yy6Var);
    }

    @Override // ocd
    public final n57 z(n57 n57Var) {
        Object obj = n57Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = hr6.h;
        }
        return n57Var.a(obj);
    }
}
