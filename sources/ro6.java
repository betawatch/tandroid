// default package

import android.util.Pair;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ro6 extends c9d {
    public final boolean l;
    public final dxb m;
    public final bxb n;
    public po6 o;
    public oo6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public ro6(ch0 ch0Var, boolean z) {
        super(ch0Var);
        this.l = z && ch0Var.j();
        this.m = new dxb();
        this.n = new bxb();
        exb h = ch0Var.h();
        if (h == null) {
            this.o = new po6(new qo6(ch0Var.i()), dxb.p, po6.h);
        } else {
            this.o = new po6(h, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // c9d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(exb exbVar) {
        long j;
        po6 po6Var;
        oo6 oo6Var;
        Object obj;
        y27 a;
        po6 po6Var2;
        if (this.r) {
            po6 po6Var3 = this.o;
            this.o = new po6(exbVar, po6Var3.f, po6Var3.g);
            oo6 oo6Var2 = this.p;
            if (oo6Var2 != null) {
                D(oo6Var2.h);
            }
        } else if (exbVar.p()) {
            if (this.s) {
                po6 po6Var4 = this.o;
                po6Var2 = new po6(exbVar, po6Var4.f, po6Var4.g);
            } else {
                po6Var2 = new po6(exbVar, dxb.p, po6.h);
            }
            this.o = po6Var2;
        } else {
            dxb dxbVar = this.m;
            exbVar.n(0, dxbVar);
            long j2 = dxbVar.k;
            Object obj2 = dxbVar.a;
            oo6 oo6Var3 = this.p;
            bxb bxbVar = this.n;
            if (oo6Var3 != null) {
                long j3 = oo6Var3.b;
                this.o.g(oo6Var3.a.a, bxbVar);
                long j4 = bxbVar.e + j3;
                this.o.m(0, dxbVar, 0L);
                if (j4 != dxbVar.k) {
                    j = j4;
                    Pair i = exbVar.i(dxbVar, bxbVar, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        po6Var = new po6(exbVar, obj2, obj3);
                    } else {
                        po6 po6Var5 = this.o;
                        po6Var = new po6(exbVar, po6Var5.f, po6Var5.g);
                    }
                    this.o = po6Var;
                    oo6Var = this.p;
                    if (oo6Var != null && D(longValue)) {
                        y27 y27Var = oo6Var.a;
                        obj = y27Var.a;
                        if (this.o.g != null && obj.equals(po6.h)) {
                            obj = this.o.g;
                        }
                        a = y27Var.a(obj);
                        this.s = true;
                        this.r = true;
                        n(this.o);
                        if (a != null) {
                            oo6 oo6Var4 = this.p;
                            oo6Var4.getClass();
                            oo6Var4.b(a);
                            return;
                        }
                        return;
                    }
                }
            }
            j = j2;
            Pair i2 = exbVar.i(dxbVar, bxbVar, 0, j);
            Object obj32 = i2.first;
            long longValue2 = ((Long) i2.second).longValue();
            if (this.s) {
            }
            this.o = po6Var;
            oo6Var = this.p;
            if (oo6Var != null) {
                y27 y27Var2 = oo6Var.a;
                obj = y27Var2.a;
                if (this.o.g != null) {
                    obj = this.o.g;
                }
                a = y27Var2.a(obj);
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

    @Override // c9d
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // ch0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final oo6 c(y27 y27Var, u07 u07Var, long j) {
        oo6 oo6Var = new oo6(y27Var, u07Var, j);
        y1f.p(oo6Var.d == null);
        ch0 ch0Var = this.k;
        oo6Var.d = ch0Var;
        if (!this.r) {
            this.p = oo6Var;
            if (!this.q) {
                this.q = true;
                y(null, ch0Var);
            }
            return oo6Var;
        }
        Object obj = y27Var.a;
        if (this.o.g != null && obj.equals(po6.h)) {
            obj = this.o.g;
        }
        oo6Var.b(y27Var.a(obj));
        return oo6Var;
    }

    public final boolean D(long j) {
        oo6 oo6Var = this.p;
        int b = this.o.b(oo6Var.a.a);
        if (b == -1) {
            return false;
        }
        po6 po6Var = this.o;
        bxb bxbVar = this.n;
        po6Var.f(b, bxbVar, false);
        long j2 = bxbVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        oo6Var.h = j;
        return true;
    }

    @Override // c9d, ch0
    public final boolean a(iw6 iw6Var) {
        return this.k.a(iw6Var);
    }

    @Override // ch0
    public final void o(bx6 bx6Var) {
        oo6 oo6Var = (oo6) bx6Var;
        if (oo6Var.e != null) {
            ch0 ch0Var = oo6Var.d;
            ch0Var.getClass();
            ch0Var.o(oo6Var.e);
        }
        if (bx6Var == this.p) {
            this.p = null;
        }
    }

    @Override // fs2, ch0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // c9d, ch0
    public final void t(iw6 iw6Var) {
        if (this.s) {
            po6 po6Var = this.o;
            exb exbVar = po6Var.e;
            this.o = new po6(exbVar instanceof qxb ? new qxb(((qxb) exbVar).e, iw6Var) : new qxb(exbVar, iw6Var), po6Var.f, po6Var.g);
        } else {
            this.o = new po6(new qo6(iw6Var), dxb.p, po6.h);
        }
        this.k.t(iw6Var);
    }

    @Override // c9d
    public final y27 z(y27 y27Var) {
        Object obj = y27Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = po6.h;
        }
        return y27Var.a(obj);
    }
}
