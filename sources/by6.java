// default package

import android.util.Pair;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class by6 extends xod {
    public final boolean l;
    public final tac m;
    public final rac n;
    public zx6 o;
    public yx6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public by6(ni0 ni0Var, boolean z) {
        super(ni0Var);
        this.l = z && ni0Var.j();
        this.m = new tac();
        this.n = new rac();
        uac h = ni0Var.h();
        if (h == null) {
            this.o = new zx6(new ay6(ni0Var.i()), tac.p, zx6.h);
        } else {
            this.o = new zx6(h, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // xod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(uac uacVar) {
        long j;
        zx6 zx6Var;
        yx6 yx6Var;
        Object obj;
        sb7 a;
        zx6 zx6Var2;
        if (this.r) {
            zx6 zx6Var3 = this.o;
            this.o = new zx6(uacVar, zx6Var3.f, zx6Var3.g);
            yx6 yx6Var2 = this.p;
            if (yx6Var2 != null) {
                D(yx6Var2.h);
            }
        } else if (uacVar.p()) {
            if (this.s) {
                zx6 zx6Var4 = this.o;
                zx6Var2 = new zx6(uacVar, zx6Var4.f, zx6Var4.g);
            } else {
                zx6Var2 = new zx6(uacVar, tac.p, zx6.h);
            }
            this.o = zx6Var2;
        } else {
            tac tacVar = this.m;
            uacVar.n(0, tacVar);
            long j2 = tacVar.k;
            Object obj2 = tacVar.a;
            yx6 yx6Var3 = this.p;
            rac racVar = this.n;
            if (yx6Var3 != null) {
                long j3 = yx6Var3.b;
                this.o.g(yx6Var3.a.a, racVar);
                long j4 = racVar.e + j3;
                this.o.m(0, tacVar, 0L);
                if (j4 != tacVar.k) {
                    j = j4;
                    Pair i = uacVar.i(tacVar, racVar, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        zx6Var = new zx6(uacVar, obj2, obj3);
                    } else {
                        zx6 zx6Var5 = this.o;
                        zx6Var = new zx6(uacVar, zx6Var5.f, zx6Var5.g);
                    }
                    this.o = zx6Var;
                    yx6Var = this.p;
                    if (yx6Var != null && D(longValue)) {
                        sb7 sb7Var = yx6Var.a;
                        obj = sb7Var.a;
                        if (this.o.g != null && obj.equals(zx6.h)) {
                            obj = this.o.g;
                        }
                        a = sb7Var.a(obj);
                        this.s = true;
                        this.r = true;
                        n(this.o);
                        if (a != null) {
                            yx6 yx6Var4 = this.p;
                            yx6Var4.getClass();
                            yx6Var4.a(a);
                            return;
                        }
                        return;
                    }
                }
            }
            j = j2;
            Pair i2 = uacVar.i(tacVar, racVar, 0, j);
            Object obj32 = i2.first;
            long longValue2 = ((Long) i2.second).longValue();
            if (this.s) {
            }
            this.o = zx6Var;
            yx6Var = this.p;
            if (yx6Var != null) {
                sb7 sb7Var2 = yx6Var.a;
                obj = sb7Var2.a;
                if (this.o.g != null) {
                    obj = this.o.g;
                }
                a = sb7Var2.a(obj);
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

    @Override // xod
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // ni0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final yx6 c(sb7 sb7Var, re3 re3Var, long j) {
        yx6 yx6Var = new yx6(sb7Var, re3Var, j);
        nif.q(yx6Var.d == null);
        ni0 ni0Var = this.k;
        yx6Var.d = ni0Var;
        if (!this.r) {
            this.p = yx6Var;
            if (!this.q) {
                this.q = true;
                y(null, ni0Var);
            }
            return yx6Var;
        }
        Object obj = sb7Var.a;
        if (this.o.g != null && obj.equals(zx6.h)) {
            obj = this.o.g;
        }
        yx6Var.a(sb7Var.a(obj));
        return yx6Var;
    }

    public final boolean D(long j) {
        yx6 yx6Var = this.p;
        int b = this.o.b(yx6Var.a.a);
        if (b == -1) {
            return false;
        }
        zx6 zx6Var = this.o;
        rac racVar = this.n;
        zx6Var.f(b, racVar, false);
        long j2 = racVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        yx6Var.h = j;
        return true;
    }

    @Override // xod, ni0
    public final boolean a(g57 g57Var) {
        return this.k.a(g57Var);
    }

    @Override // ni0
    public final void o(x57 x57Var) {
        yx6 yx6Var = (yx6) x57Var;
        if (yx6Var.e != null) {
            ni0 ni0Var = yx6Var.d;
            ni0Var.getClass();
            ni0Var.o(yx6Var.e);
        }
        if (x57Var == this.p) {
            this.p = null;
        }
    }

    @Override // xu2, ni0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // xod, ni0
    public final void t(g57 g57Var) {
        if (this.s) {
            zx6 zx6Var = this.o;
            uac uacVar = zx6Var.e;
            this.o = new zx6(uacVar instanceof gbc ? new gbc(((gbc) uacVar).e, g57Var) : new gbc(uacVar, g57Var), zx6Var.f, zx6Var.g);
        } else {
            this.o = new zx6(new ay6(g57Var), tac.p, zx6.h);
        }
        this.k.t(g57Var);
    }

    @Override // xod
    public final sb7 z(sb7 sb7Var) {
        Object obj = sb7Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = zx6.h;
        }
        return sb7Var.a(obj);
    }
}
