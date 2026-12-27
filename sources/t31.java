// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class t31 implements gve {
    public Object a = w31.p;
    public td1 b;
    public final /* synthetic */ u31 c;

    public t31(u31 u31Var) {
        this.c = u31Var;
    }

    @Override // gve
    public final void a(jha jhaVar, int i) {
        td1 td1Var = this.b;
        if (td1Var != null) {
            td1Var.a(jhaVar, i);
        }
    }

    public final Object b(q13 q13Var) {
        qm1 qm1Var;
        qm1 qm1Var2;
        Object obj = this.a;
        boolean z = true;
        if (obj == w31.p || obj == w31.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = u31.f;
            u31 u31Var = this.c;
            qm1 qm1Var3 = (qm1) atomicReferenceFieldUpdater.get(u31Var);
            while (true) {
                if (u31Var.s()) {
                    this.a = w31.l;
                    Throwable k = u31Var.k();
                    if (k != null) {
                        int i = p9b.a;
                        throw k;
                    }
                    z = false;
                } else {
                    long andIncrement = u31.c.getAndIncrement(u31Var);
                    long j = w31.b;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (qm1Var3.d != j2) {
                        qm1 h = u31Var.h(j2, qm1Var3);
                        if (h != null) {
                            qm1Var = h;
                        } else {
                            continue;
                        }
                    } else {
                        qm1Var = qm1Var3;
                    }
                    Object C = u31Var.C(qm1Var, i2, andIncrement, null);
                    dy2 dy2Var = w31.m;
                    if (C == dy2Var) {
                        dld.b("unreachable");
                        return null;
                    }
                    dy2 dy2Var2 = w31.o;
                    if (C == dy2Var2) {
                        if (andIncrement < u31Var.o()) {
                            qm1Var.b();
                        }
                        qm1Var3 = qm1Var;
                    } else {
                        if (C == w31.n) {
                            td1 a = a3g.a(uxg.a(q13Var));
                            try {
                                this.b = a;
                                Object C2 = u31Var.C(qm1Var, i2, andIncrement, this);
                                if (C2 == dy2Var) {
                                    a(qm1Var, i2);
                                } else {
                                    if (C2 == dy2Var2) {
                                        if (andIncrement < u31Var.o()) {
                                            qm1Var.b();
                                        }
                                        qm1 qm1Var4 = (qm1) u31.f.get(u31Var);
                                        while (true) {
                                            if (u31Var.s()) {
                                                td1 td1Var = this.b;
                                                td1Var.getClass();
                                                this.b = null;
                                                this.a = w31.l;
                                                Throwable k2 = u31Var.k();
                                                if (k2 == null) {
                                                    td1Var.resumeWith(Boolean.FALSE);
                                                } else {
                                                    td1Var.resumeWith(new ov9(k2));
                                                }
                                            } else {
                                                long andIncrement2 = u31.c.getAndIncrement(u31Var);
                                                long j3 = w31.b;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (qm1Var4.d != j4) {
                                                    qm1 h2 = u31Var.h(j4, qm1Var4);
                                                    if (h2 != null) {
                                                        qm1Var2 = h2;
                                                    } else {
                                                        continue;
                                                    }
                                                } else {
                                                    qm1Var2 = qm1Var4;
                                                }
                                                C2 = u31Var.C(qm1Var2, i3, andIncrement2, this);
                                                qm1 qm1Var5 = qm1Var2;
                                                if (C2 == w31.m) {
                                                    a(qm1Var5, i3);
                                                    break;
                                                }
                                                if (C2 == w31.o) {
                                                    if (andIncrement2 < u31Var.o()) {
                                                        qm1Var5.b();
                                                    }
                                                    qm1Var4 = qm1Var5;
                                                } else {
                                                    if (C2 == w31.n) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    qm1Var5.b();
                                                }
                                            }
                                        }
                                    } else {
                                        qm1Var.b();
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
                        qm1Var.b();
                        this.a = C;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
