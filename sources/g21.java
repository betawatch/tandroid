// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class g21 implements qxf {
    public Object a = j21.p;
    public xb1 b;
    public final /* synthetic */ h21 c;

    public g21(h21 h21Var) {
        this.c = h21Var;
    }

    @Override // qxf
    public final void a(j3a j3aVar, int i) {
        xb1 xb1Var = this.b;
        if (xb1Var != null) {
            xb1Var.a(j3aVar, i);
        }
    }

    public final Object b(ix2 ix2Var) {
        nk1 nk1Var;
        nk1 nk1Var2;
        Object obj = this.a;
        boolean z = true;
        if (obj == j21.p || obj == j21.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h21.f;
            h21 h21Var = this.c;
            nk1 nk1Var3 = (nk1) atomicReferenceFieldUpdater.get(h21Var);
            while (true) {
                if (h21Var.s()) {
                    this.a = j21.l;
                    Throwable k = h21Var.k();
                    if (k != null) {
                        int i = qta.a;
                        throw k;
                    }
                    z = false;
                } else {
                    long andIncrement = h21.c.getAndIncrement(h21Var);
                    long j = j21.b;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (nk1Var3.d != j2) {
                        nk1 h = h21Var.h(j2, nk1Var3);
                        if (h != null) {
                            nk1Var = h;
                        } else {
                            continue;
                        }
                    } else {
                        nk1Var = nk1Var3;
                    }
                    Object C = h21Var.C(nk1Var, i2, andIncrement, null);
                    xt2 xt2Var = j21.m;
                    if (C == xt2Var) {
                        une.b("unreachable");
                        return null;
                    }
                    xt2 xt2Var2 = j21.o;
                    if (C == xt2Var2) {
                        if (andIncrement < h21Var.o()) {
                            nk1Var.b();
                        }
                        nk1Var3 = nk1Var;
                    } else {
                        if (C == j21.n) {
                            xb1 a = m6h.a(c1i.a(ix2Var));
                            try {
                                this.b = a;
                                Object C2 = h21Var.C(nk1Var, i2, andIncrement, this);
                                if (C2 == xt2Var) {
                                    a(nk1Var, i2);
                                } else {
                                    if (C2 == xt2Var2) {
                                        if (andIncrement < h21Var.o()) {
                                            nk1Var.b();
                                        }
                                        nk1 nk1Var4 = (nk1) h21.f.get(h21Var);
                                        while (true) {
                                            if (h21Var.s()) {
                                                xb1 xb1Var = this.b;
                                                xb1Var.getClass();
                                                this.b = null;
                                                this.a = j21.l;
                                                Throwable k2 = h21Var.k();
                                                if (k2 == null) {
                                                    xb1Var.resumeWith(Boolean.FALSE);
                                                } else {
                                                    xb1Var.resumeWith(new oi9(k2));
                                                }
                                            } else {
                                                long andIncrement2 = h21.c.getAndIncrement(h21Var);
                                                long j3 = j21.b;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (nk1Var4.d != j4) {
                                                    nk1 h2 = h21Var.h(j4, nk1Var4);
                                                    if (h2 != null) {
                                                        nk1Var2 = h2;
                                                    } else {
                                                        continue;
                                                    }
                                                } else {
                                                    nk1Var2 = nk1Var4;
                                                }
                                                C2 = h21Var.C(nk1Var2, i3, andIncrement2, this);
                                                nk1 nk1Var5 = nk1Var2;
                                                if (C2 == j21.m) {
                                                    a(nk1Var5, i3);
                                                    break;
                                                }
                                                if (C2 == j21.o) {
                                                    if (andIncrement2 < h21Var.o()) {
                                                        nk1Var5.b();
                                                    }
                                                    nk1Var4 = nk1Var5;
                                                } else {
                                                    if (C2 == j21.n) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    nk1Var5.b();
                                                }
                                            }
                                        }
                                    } else {
                                        nk1Var.b();
                                    }
                                    this.a = C2;
                                    this.b = null;
                                    a.A(Boolean.TRUE, null);
                                }
                                return a.q();
                            } catch (Throwable th) {
                                a.z();
                                throw th;
                            }
                        }
                        nk1Var.b();
                        this.a = C;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
