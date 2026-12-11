// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class h21 implements ywc {
    public Object a = k21.p;
    public gc1 b;
    public final /* synthetic */ i21 c;

    public h21(i21 i21Var) {
        this.c = i21Var;
    }

    @Override // ywc
    public final void a(y6a y6aVar, int i) {
        gc1 gc1Var = this.b;
        if (gc1Var != null) {
            gc1Var.a(y6aVar, i);
        }
    }

    public final Object b(wp4 wp4Var) {
        zk1 zk1Var;
        zk1 zk1Var2;
        Object obj = this.a;
        boolean z = true;
        if (obj == k21.p || obj == k21.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i21.f;
            i21 i21Var = this.c;
            zk1 zk1Var3 = (zk1) atomicReferenceFieldUpdater.get(i21Var);
            while (true) {
                if (i21Var.s()) {
                    this.a = k21.l;
                    Throwable k = i21Var.k();
                    if (k != null) {
                        int i = pya.a;
                        throw k;
                    }
                    z = false;
                } else {
                    long andIncrement = i21.c.getAndIncrement(i21Var);
                    long j = k21.b;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (zk1Var3.d != j2) {
                        zk1 h = i21Var.h(j2, zk1Var3);
                        if (h != null) {
                            zk1Var = h;
                        } else {
                            continue;
                        }
                    } else {
                        zk1Var = zk1Var3;
                    }
                    Object C = i21Var.C(zk1Var, i2, andIncrement, null);
                    qv2 qv2Var = k21.m;
                    if (C == qv2Var) {
                        xpb.d("unreachable");
                        return null;
                    }
                    qv2 qv2Var2 = k21.o;
                    if (C == qv2Var2) {
                        if (andIncrement < i21Var.o()) {
                            zk1Var.b();
                        }
                        zk1Var3 = zk1Var;
                    } else {
                        if (C == k21.n) {
                            gc1 a = h4e.a(zye.a(wp4Var));
                            try {
                                this.b = a;
                                Object C2 = i21Var.C(zk1Var, i2, andIncrement, this);
                                if (C2 == qv2Var) {
                                    a(zk1Var, i2);
                                } else {
                                    if (C2 == qv2Var2) {
                                        if (andIncrement < i21Var.o()) {
                                            zk1Var.b();
                                        }
                                        zk1 zk1Var4 = (zk1) i21.f.get(i21Var);
                                        while (true) {
                                            if (i21Var.s()) {
                                                gc1 gc1Var = this.b;
                                                gc1Var.getClass();
                                                this.b = null;
                                                this.a = k21.l;
                                                Throwable k2 = i21Var.k();
                                                if (k2 == null) {
                                                    gc1Var.resumeWith(Boolean.FALSE);
                                                } else {
                                                    gc1Var.resumeWith(new ul9(k2));
                                                }
                                            } else {
                                                long andIncrement2 = i21.c.getAndIncrement(i21Var);
                                                long j3 = k21.b;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (zk1Var4.d != j4) {
                                                    zk1 h2 = i21Var.h(j4, zk1Var4);
                                                    if (h2 != null) {
                                                        zk1Var2 = h2;
                                                    } else {
                                                        continue;
                                                    }
                                                } else {
                                                    zk1Var2 = zk1Var4;
                                                }
                                                C2 = i21Var.C(zk1Var2, i3, andIncrement2, this);
                                                zk1 zk1Var5 = zk1Var2;
                                                if (C2 == k21.m) {
                                                    a(zk1Var5, i3);
                                                    break;
                                                }
                                                if (C2 == k21.o) {
                                                    if (andIncrement2 < i21Var.o()) {
                                                        zk1Var5.b();
                                                    }
                                                    zk1Var4 = zk1Var5;
                                                } else {
                                                    if (C2 == k21.n) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    zk1Var5.b();
                                                }
                                            }
                                        }
                                    } else {
                                        zk1Var.b();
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
                        zk1Var.b();
                        this.a = C;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
