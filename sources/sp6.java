// default package

import android.util.Pair;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sp6 extends lcg {
    public final boolean l;
    public final yye m;
    public final wye n;
    public qp6 o;
    public pp6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public sp6(li0 li0Var, boolean z) {
        super(li0Var);
        this.l = z && li0Var.j();
        this.m = new yye();
        this.n = new wye();
        zye h = li0Var.h();
        if (h == null) {
            this.o = new qp6(new rp6(li0Var.i()), yye.p, qp6.h);
        } else {
            this.o = new qp6(h, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // lcg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(zye zyeVar) {
        long j;
        qp6 qp6Var;
        pp6 pp6Var;
        Object obj;
        k37 a;
        qp6 qp6Var2;
        if (this.r) {
            qp6 qp6Var3 = this.o;
            this.o = new qp6(zyeVar, qp6Var3.f, qp6Var3.g);
            pp6 pp6Var2 = this.p;
            if (pp6Var2 != null) {
                D(pp6Var2.h);
            }
        } else if (zyeVar.p()) {
            if (this.s) {
                qp6 qp6Var4 = this.o;
                qp6Var2 = new qp6(zyeVar, qp6Var4.f, qp6Var4.g);
            } else {
                qp6Var2 = new qp6(zyeVar, yye.p, qp6.h);
            }
            this.o = qp6Var2;
        } else {
            yye yyeVar = this.m;
            zyeVar.n(0, yyeVar);
            long j2 = yyeVar.k;
            Object obj2 = yyeVar.a;
            pp6 pp6Var3 = this.p;
            wye wyeVar = this.n;
            if (pp6Var3 != null) {
                long j3 = pp6Var3.b;
                this.o.g(pp6Var3.a.a, wyeVar);
                long j4 = wyeVar.e + j3;
                this.o.m(0, yyeVar, 0L);
                if (j4 != yyeVar.k) {
                    j = j4;
                    Pair i = zyeVar.i(yyeVar, wyeVar, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        qp6Var = new qp6(zyeVar, obj2, obj3);
                    } else {
                        qp6 qp6Var5 = this.o;
                        qp6Var = new qp6(zyeVar, qp6Var5.f, qp6Var5.g);
                    }
                    this.o = qp6Var;
                    pp6Var = this.p;
                    if (pp6Var != null && D(longValue)) {
                        k37 k37Var = pp6Var.a;
                        obj = k37Var.a;
                        if (this.o.g != null && obj.equals(qp6.h)) {
                            obj = this.o.g;
                        }
                        a = k37Var.a(obj);
                        this.s = true;
                        this.r = true;
                        n(this.o);
                        if (a != null) {
                            pp6 pp6Var4 = this.p;
                            pp6Var4.getClass();
                            pp6Var4.a(a);
                            return;
                        }
                        return;
                    }
                }
            }
            j = j2;
            Pair i2 = zyeVar.i(yyeVar, wyeVar, 0, j);
            Object obj32 = i2.first;
            long longValue2 = ((Long) i2.second).longValue();
            if (this.s) {
            }
            this.o = qp6Var;
            pp6Var = this.p;
            if (pp6Var != null) {
                k37 k37Var2 = pp6Var.a;
                obj = k37Var2.a;
                if (this.o.g != null) {
                    obj = this.o.g;
                }
                a = k37Var2.a(obj);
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

    @Override // lcg
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // li0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final pp6 c(k37 k37Var, oh2 oh2Var, long j) {
        pp6 pp6Var = new pp6(k37Var, oh2Var, j);
        a7i.q(pp6Var.d == null);
        li0 li0Var = this.k;
        pp6Var.d = li0Var;
        if (!this.r) {
            this.p = pp6Var;
            if (!this.q) {
                this.q = true;
                y(null, li0Var);
            }
            return pp6Var;
        }
        Object obj = k37Var.a;
        if (this.o.g != null && obj.equals(qp6.h)) {
            obj = this.o.g;
        }
        pp6Var.a(k37Var.a(obj));
        return pp6Var;
    }

    public final boolean D(long j) {
        pp6 pp6Var = this.p;
        int b = this.o.b(pp6Var.a.a);
        if (b == -1) {
            return false;
        }
        qp6 qp6Var = this.o;
        wye wyeVar = this.n;
        qp6Var.f(b, wyeVar, false);
        long j2 = wyeVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        pp6Var.h = j;
        return true;
    }

    @Override // lcg, li0
    public final boolean a(ww6 ww6Var) {
        return this.k.a(ww6Var);
    }

    @Override // li0
    public final void o(px6 px6Var) {
        pp6 pp6Var = (pp6) px6Var;
        if (pp6Var.e != null) {
            li0 li0Var = pp6Var.d;
            li0Var.getClass();
            li0Var.o(pp6Var.e);
        }
        if (px6Var == this.p) {
            this.p = null;
        }
    }

    @Override // or2, li0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // lcg, li0
    public final void t(ww6 ww6Var) {
        if (this.s) {
            qp6 qp6Var = this.o;
            zye zyeVar = qp6Var.e;
            this.o = new qp6(zyeVar instanceof pze ? new pze(((pze) zyeVar).e, ww6Var) : new pze(zyeVar, ww6Var), qp6Var.f, qp6Var.g);
        } else {
            this.o = new qp6(new rp6(ww6Var), yye.p, qp6.h);
        }
        this.k.t(ww6Var);
    }

    @Override // lcg
    public final k37 z(k37 k37Var) {
        Object obj = k37Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = qp6.h;
        }
        return k37Var.a(obj);
    }
}
