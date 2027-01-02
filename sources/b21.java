// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class b21 implements oxf {
    public Object a = e21.p;
    public rb1 b;
    public final /* synthetic */ c21 c;

    public b21(c21 c21Var) {
        this.c = c21Var;
    }

    @Override // oxf
    public final void a(zy9 zy9Var, int i) {
        rb1 rb1Var = this.b;
        if (rb1Var != null) {
            rb1Var.a(zy9Var, i);
        }
    }

    public final Object b(jw2 jw2Var) {
        gk1 gk1Var;
        gk1 gk1Var2;
        Object obj = this.a;
        boolean z = true;
        if (obj == e21.p || obj == e21.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c21.f;
            c21 c21Var = this.c;
            gk1 gk1Var3 = (gk1) atomicReferenceFieldUpdater.get(c21Var);
            while (true) {
                if (c21Var.s()) {
                    this.a = e21.l;
                    Throwable k = c21Var.k();
                    if (k != null) {
                        int i = uoa.a;
                        throw k;
                    }
                    z = false;
                } else {
                    long andIncrement = c21.c.getAndIncrement(c21Var);
                    long j = e21.b;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (gk1Var3.d != j2) {
                        gk1 h = c21Var.h(j2, gk1Var3);
                        if (h != null) {
                            gk1Var = h;
                        } else {
                            continue;
                        }
                    } else {
                        gk1Var = gk1Var3;
                    }
                    Object C = c21Var.C(gk1Var, i2, andIncrement, null);
                    za4 za4Var = e21.m;
                    if (C == za4Var) {
                        fce.b("unreachable");
                        return null;
                    }
                    za4 za4Var2 = e21.o;
                    if (C == za4Var2) {
                        if (andIncrement < c21Var.o()) {
                            gk1Var.b();
                        }
                        gk1Var3 = gk1Var;
                    } else {
                        if (C == e21.n) {
                            rb1 a = w6h.a(f1i.a(jw2Var));
                            try {
                                this.b = a;
                                Object C2 = c21Var.C(gk1Var, i2, andIncrement, this);
                                if (C2 == za4Var) {
                                    a(gk1Var, i2);
                                } else {
                                    if (C2 == za4Var2) {
                                        if (andIncrement < c21Var.o()) {
                                            gk1Var.b();
                                        }
                                        gk1 gk1Var4 = (gk1) c21.f.get(c21Var);
                                        while (true) {
                                            if (c21Var.s()) {
                                                rb1 rb1Var = this.b;
                                                rb1Var.getClass();
                                                this.b = null;
                                                this.a = e21.l;
                                                Throwable k2 = c21Var.k();
                                                if (k2 == null) {
                                                    rb1Var.resumeWith(Boolean.FALSE);
                                                } else {
                                                    rb1Var.resumeWith(new te9(k2));
                                                }
                                            } else {
                                                long andIncrement2 = c21.c.getAndIncrement(c21Var);
                                                long j3 = e21.b;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (gk1Var4.d != j4) {
                                                    gk1 h2 = c21Var.h(j4, gk1Var4);
                                                    if (h2 != null) {
                                                        gk1Var2 = h2;
                                                    } else {
                                                        continue;
                                                    }
                                                } else {
                                                    gk1Var2 = gk1Var4;
                                                }
                                                C2 = c21Var.C(gk1Var2, i3, andIncrement2, this);
                                                gk1 gk1Var5 = gk1Var2;
                                                if (C2 == e21.m) {
                                                    a(gk1Var5, i3);
                                                    break;
                                                }
                                                if (C2 == e21.o) {
                                                    if (andIncrement2 < c21Var.o()) {
                                                        gk1Var5.b();
                                                    }
                                                    gk1Var4 = gk1Var5;
                                                } else {
                                                    if (C2 == e21.n) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    gk1Var5.b();
                                                }
                                            }
                                        }
                                    } else {
                                        gk1Var.b();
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
                        gk1Var.b();
                        this.a = C;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
