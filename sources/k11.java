// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class k11 implements wtc {
    public Object a = n11.p;
    public jb1 b;
    public final /* synthetic */ l11 c;

    public k11(l11 l11Var) {
        this.c = l11Var;
    }

    @Override // wtc
    public final void a(c4a c4aVar, int i) {
        jb1 jb1Var = this.b;
        if (jb1Var != null) {
            jb1Var.a(c4aVar, i);
        }
    }

    public final Object b(no4 no4Var) {
        ek1 ek1Var;
        ek1 ek1Var2;
        Object obj = this.a;
        boolean z = true;
        if (obj == n11.p || obj == n11.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l11.f;
            l11 l11Var = this.c;
            ek1 ek1Var3 = (ek1) atomicReferenceFieldUpdater.get(l11Var);
            while (true) {
                if (l11Var.s()) {
                    this.a = n11.l;
                    Throwable k = l11Var.k();
                    if (k != null) {
                        int i = kva.a;
                        throw k;
                    }
                    z = false;
                } else {
                    long andIncrement = l11.c.getAndIncrement(l11Var);
                    long j = n11.b;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (ek1Var3.d != j2) {
                        ek1 h = l11Var.h(j2, ek1Var3);
                        if (h != null) {
                            ek1Var = h;
                        } else {
                            continue;
                        }
                    } else {
                        ek1Var = ek1Var3;
                    }
                    Object C = l11Var.C(ek1Var, i2, andIncrement, null);
                    yd3 yd3Var = n11.m;
                    if (C == yd3Var) {
                        rmb.g("unreachable");
                        return null;
                    }
                    yd3 yd3Var2 = n11.o;
                    if (C == yd3Var2) {
                        if (andIncrement < l11Var.o()) {
                            ek1Var.b();
                        }
                        ek1Var3 = ek1Var;
                    } else {
                        if (C == n11.n) {
                            jb1 a = b1e.a(tve.a(no4Var));
                            try {
                                this.b = a;
                                Object C2 = l11Var.C(ek1Var, i2, andIncrement, this);
                                if (C2 == yd3Var) {
                                    a(ek1Var, i2);
                                } else {
                                    if (C2 == yd3Var2) {
                                        if (andIncrement < l11Var.o()) {
                                            ek1Var.b();
                                        }
                                        ek1 ek1Var4 = (ek1) l11.f.get(l11Var);
                                        while (true) {
                                            if (l11Var.s()) {
                                                jb1 jb1Var = this.b;
                                                jb1Var.getClass();
                                                this.b = null;
                                                this.a = n11.l;
                                                Throwable k2 = l11Var.k();
                                                if (k2 == null) {
                                                    jb1Var.resumeWith(Boolean.FALSE);
                                                } else {
                                                    jb1Var.resumeWith(new bj9(k2));
                                                }
                                            } else {
                                                long andIncrement2 = l11.c.getAndIncrement(l11Var);
                                                long j3 = n11.b;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (ek1Var4.d != j4) {
                                                    ek1 h2 = l11Var.h(j4, ek1Var4);
                                                    if (h2 != null) {
                                                        ek1Var2 = h2;
                                                    } else {
                                                        continue;
                                                    }
                                                } else {
                                                    ek1Var2 = ek1Var4;
                                                }
                                                C2 = l11Var.C(ek1Var2, i3, andIncrement2, this);
                                                ek1 ek1Var5 = ek1Var2;
                                                if (C2 == n11.m) {
                                                    a(ek1Var5, i3);
                                                    break;
                                                }
                                                if (C2 == n11.o) {
                                                    if (andIncrement2 < l11Var.o()) {
                                                        ek1Var5.b();
                                                    }
                                                    ek1Var4 = ek1Var5;
                                                } else {
                                                    if (C2 == n11.n) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    ek1Var5.b();
                                                }
                                            }
                                        }
                                    } else {
                                        ek1Var.b();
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
                        ek1Var.b();
                        this.a = C;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
