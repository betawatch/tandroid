// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class s31 implements ste {
    public Object a = v31.p;
    public sd1 b;
    public final /* synthetic */ t31 c;

    public s31(t31 t31Var) {
        this.c = t31Var;
    }

    @Override // ste
    public final void a(kga kgaVar, int i) {
        sd1 sd1Var = this.b;
        if (sd1Var != null) {
            sd1Var.a(kgaVar, i);
        }
    }

    public final Object b(p13 p13Var) {
        pm1 pm1Var;
        pm1 pm1Var2;
        Object obj = this.a;
        boolean z = true;
        if (obj == v31.p || obj == v31.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t31.f;
            t31 t31Var = this.c;
            pm1 pm1Var3 = (pm1) atomicReferenceFieldUpdater.get(t31Var);
            while (true) {
                if (t31Var.s()) {
                    this.a = v31.l;
                    Throwable k = t31Var.k();
                    if (k != null) {
                        int i = q8b.a;
                        throw k;
                    }
                    z = false;
                } else {
                    long andIncrement = t31.c.getAndIncrement(t31Var);
                    long j = v31.b;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (pm1Var3.d != j2) {
                        pm1 h = t31Var.h(j2, pm1Var3);
                        if (h != null) {
                            pm1Var = h;
                        } else {
                            continue;
                        }
                    } else {
                        pm1Var = pm1Var3;
                    }
                    Object C = t31Var.C(pm1Var, i2, andIncrement, null);
                    cy2 cy2Var = v31.m;
                    if (C == cy2Var) {
                        ujd.b("unreachable");
                        return null;
                    }
                    cy2 cy2Var2 = v31.o;
                    if (C == cy2Var2) {
                        if (andIncrement < t31Var.o()) {
                            pm1Var.b();
                        }
                        pm1Var3 = pm1Var;
                    } else {
                        if (C == v31.n) {
                            sd1 a = q1g.a(hwg.a(p13Var));
                            try {
                                this.b = a;
                                Object C2 = t31Var.C(pm1Var, i2, andIncrement, this);
                                if (C2 == cy2Var) {
                                    a(pm1Var, i2);
                                } else {
                                    if (C2 == cy2Var2) {
                                        if (andIncrement < t31Var.o()) {
                                            pm1Var.b();
                                        }
                                        pm1 pm1Var4 = (pm1) t31.f.get(t31Var);
                                        while (true) {
                                            if (t31Var.s()) {
                                                sd1 sd1Var = this.b;
                                                sd1Var.getClass();
                                                this.b = null;
                                                this.a = v31.l;
                                                Throwable k2 = t31Var.k();
                                                if (k2 == null) {
                                                    sd1Var.resumeWith(Boolean.FALSE);
                                                } else {
                                                    sd1Var.resumeWith(new pu9(k2));
                                                }
                                            } else {
                                                long andIncrement2 = t31.c.getAndIncrement(t31Var);
                                                long j3 = v31.b;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (pm1Var4.d != j4) {
                                                    pm1 h2 = t31Var.h(j4, pm1Var4);
                                                    if (h2 != null) {
                                                        pm1Var2 = h2;
                                                    } else {
                                                        continue;
                                                    }
                                                } else {
                                                    pm1Var2 = pm1Var4;
                                                }
                                                C2 = t31Var.C(pm1Var2, i3, andIncrement2, this);
                                                pm1 pm1Var5 = pm1Var2;
                                                if (C2 == v31.m) {
                                                    a(pm1Var5, i3);
                                                    break;
                                                }
                                                if (C2 == v31.o) {
                                                    if (andIncrement2 < t31Var.o()) {
                                                        pm1Var5.b();
                                                    }
                                                    pm1Var4 = pm1Var5;
                                                } else {
                                                    if (C2 == v31.n) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    pm1Var5.b();
                                                }
                                            }
                                        }
                                    } else {
                                        pm1Var.b();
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
                        pm1Var.b();
                        this.a = C;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
