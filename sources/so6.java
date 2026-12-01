// default package

import android.util.Pair;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class so6 extends b9d {
    public final boolean l;
    public final bxb m;
    public final zwb n;
    public qo6 o;
    public po6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public so6(ch0 ch0Var, boolean z) {
        super(ch0Var);
        this.l = z && ch0Var.j();
        this.m = new bxb();
        this.n = new zwb();
        cxb h = ch0Var.h();
        if (h == null) {
            this.o = new qo6(new ro6(ch0Var.i()), bxb.p, qo6.h);
        } else {
            this.o = new qo6(h, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // b9d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(cxb cxbVar) {
        long j;
        qo6 qo6Var;
        po6 po6Var;
        Object obj;
        z27 a;
        qo6 qo6Var2;
        if (this.r) {
            qo6 qo6Var3 = this.o;
            this.o = new qo6(cxbVar, qo6Var3.f, qo6Var3.g);
            po6 po6Var2 = this.p;
            if (po6Var2 != null) {
                D(po6Var2.h);
            }
        } else if (cxbVar.p()) {
            if (this.s) {
                qo6 qo6Var4 = this.o;
                qo6Var2 = new qo6(cxbVar, qo6Var4.f, qo6Var4.g);
            } else {
                qo6Var2 = new qo6(cxbVar, bxb.p, qo6.h);
            }
            this.o = qo6Var2;
        } else {
            bxb bxbVar = this.m;
            cxbVar.n(0, bxbVar);
            long j2 = bxbVar.k;
            Object obj2 = bxbVar.a;
            po6 po6Var3 = this.p;
            zwb zwbVar = this.n;
            if (po6Var3 != null) {
                long j3 = po6Var3.b;
                this.o.g(po6Var3.a.a, zwbVar);
                long j4 = zwbVar.e + j3;
                this.o.m(0, bxbVar, 0L);
                if (j4 != bxbVar.k) {
                    j = j4;
                    Pair i = cxbVar.i(bxbVar, zwbVar, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        qo6Var = new qo6(cxbVar, obj2, obj3);
                    } else {
                        qo6 qo6Var5 = this.o;
                        qo6Var = new qo6(cxbVar, qo6Var5.f, qo6Var5.g);
                    }
                    this.o = qo6Var;
                    po6Var = this.p;
                    if (po6Var != null && D(longValue)) {
                        z27 z27Var = po6Var.a;
                        obj = z27Var.a;
                        if (this.o.g != null && obj.equals(qo6.h)) {
                            obj = this.o.g;
                        }
                        a = z27Var.a(obj);
                        this.s = true;
                        this.r = true;
                        n(this.o);
                        if (a != null) {
                            po6 po6Var4 = this.p;
                            po6Var4.getClass();
                            po6Var4.b(a);
                            return;
                        }
                        return;
                    }
                }
            }
            j = j2;
            Pair i2 = cxbVar.i(bxbVar, zwbVar, 0, j);
            Object obj32 = i2.first;
            long longValue2 = ((Long) i2.second).longValue();
            if (this.s) {
            }
            this.o = qo6Var;
            po6Var = this.p;
            if (po6Var != null) {
                z27 z27Var2 = po6Var.a;
                obj = z27Var2.a;
                if (this.o.g != null) {
                    obj = this.o.g;
                }
                a = z27Var2.a(obj);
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

    @Override // b9d
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // ch0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final po6 c(z27 z27Var, v07 v07Var, long j) {
        po6 po6Var = new po6(z27Var, v07Var, j);
        x1f.p(po6Var.d == null);
        ch0 ch0Var = this.k;
        po6Var.d = ch0Var;
        if (!this.r) {
            this.p = po6Var;
            if (!this.q) {
                this.q = true;
                y(null, ch0Var);
            }
            return po6Var;
        }
        Object obj = z27Var.a;
        if (this.o.g != null && obj.equals(qo6.h)) {
            obj = this.o.g;
        }
        po6Var.b(z27Var.a(obj));
        return po6Var;
    }

    public final boolean D(long j) {
        po6 po6Var = this.p;
        int b = this.o.b(po6Var.a.a);
        if (b == -1) {
            return false;
        }
        qo6 qo6Var = this.o;
        zwb zwbVar = this.n;
        qo6Var.f(b, zwbVar, false);
        long j2 = zwbVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        po6Var.h = j;
        return true;
    }

    @Override // b9d, ch0
    public final boolean a(jw6 jw6Var) {
        return this.k.a(jw6Var);
    }

    @Override // ch0
    public final void o(cx6 cx6Var) {
        po6 po6Var = (po6) cx6Var;
        if (po6Var.e != null) {
            ch0 ch0Var = po6Var.d;
            ch0Var.getClass();
            ch0Var.o(po6Var.e);
        }
        if (cx6Var == this.p) {
            this.p = null;
        }
    }

    @Override // fs2, ch0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // b9d, ch0
    public final void t(jw6 jw6Var) {
        if (this.s) {
            qo6 qo6Var = this.o;
            cxb cxbVar = qo6Var.e;
            this.o = new qo6(cxbVar instanceof oxb ? new oxb(((oxb) cxbVar).e, jw6Var) : new oxb(cxbVar, jw6Var), qo6Var.f, qo6Var.g);
        } else {
            this.o = new qo6(new ro6(jw6Var), bxb.p, qo6.h);
        }
        this.k.t(jw6Var);
    }

    @Override // b9d
    public final z27 z(z27 z27Var) {
        Object obj = z27Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = qo6.h;
        }
        return z27Var.a(obj);
    }
}
