// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hi3 {
    public static final f70 h = new f70(2);
    public static final Random i = new Random();
    public s67 d;
    public String f;
    public final kbc a = new kbc();
    public final ibc b = new ibc();
    public final HashMap c = new HashMap();
    public lbc e = lbc.a;
    public long g = -1;

    public final void a(gi3 gi3Var) {
        long j = gi3Var.c;
        if (j != -1 && gi3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(pl plVar) {
        s67 s67Var;
        String str = this.f;
        if (str != null) {
            gi3 gi3Var = (gi3) this.c.get(str);
            gi3Var.getClass();
            a(gi3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            gi3 gi3Var2 = (gi3) it.next();
            it.remove();
            if (gi3Var2.e && (s67Var = this.d) != null) {
                s67Var.q(plVar, gi3Var2.a);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0048, code lost:
    
        if (r12 == (-1)) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009d A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final gi3 c(int i2, qc7 qc7Var) {
        long j;
        long j2;
        long j3;
        HashMap hashMap = this.c;
        gi3 gi3Var = null;
        long j4 = Long.MAX_VALUE;
        for (gi3 gi3Var2 : hashMap.values()) {
            long j5 = gi3Var2.c;
            qc7 qc7Var2 = gi3Var2.d;
            if (j5 == -1 && i2 == gi3Var2.b && qc7Var != null) {
                long j6 = qc7Var.d;
                hi3 hi3Var = gi3Var2.g;
                j = -1;
                gi3 gi3Var3 = (gi3) hi3Var.c.get(hi3Var.f);
                if (gi3Var3 != null) {
                    j3 = gi3Var3.c;
                }
                j3 = hi3Var.g + 1;
                if (j6 >= j3) {
                    gi3Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (qc7Var != null) {
                long j7 = qc7Var.d;
                if (j7 != j) {
                    if (qc7Var2 == null) {
                        if (!qc7Var.c() && j7 == gi3Var2.c) {
                            j2 = gi3Var2.c;
                            if (j2 == j || j2 < j4) {
                                gi3Var = gi3Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = swc.a;
                                if (gi3Var.d != null && qc7Var2 != null) {
                                    gi3Var = gi3Var2;
                                }
                            }
                        }
                    } else if (j7 == qc7Var2.d && qc7Var.b == qc7Var2.b && qc7Var.c == qc7Var2.c) {
                        j2 = gi3Var2.c;
                        if (j2 == j) {
                        }
                        gi3Var = gi3Var2;
                        j4 = j2;
                    }
                }
            }
            if (i2 == gi3Var2.b) {
                j2 = gi3Var2.c;
                if (j2 == j) {
                }
                gi3Var = gi3Var2;
                j4 = j2;
            }
        }
        if (gi3Var != null) {
            return gi3Var;
        }
        String str2 = (String) h.get();
        gi3 gi3Var4 = new gi3(this, str2, i2, qc7Var);
        hashMap.put(str2, gi3Var4);
        return gi3Var4;
    }

    public final synchronized String d(lbc lbcVar, qc7 qc7Var) {
        return c(lbcVar.g(qc7Var.a, this.b).c, qc7Var).a;
    }

    public final void e(pl plVar) {
        qc7 qc7Var;
        lbc lbcVar = plVar.b;
        int i2 = plVar.c;
        qc7 qc7Var2 = plVar.d;
        boolean p = lbcVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                gi3 gi3Var = (gi3) hashMap.get(str);
                gi3Var.getClass();
                a(gi3Var);
                return;
            }
            return;
        }
        gi3 gi3Var2 = (gi3) hashMap.get(str);
        this.f = c(i2, qc7Var2).a;
        f(plVar);
        if (qc7Var2 != null) {
            long j = qc7Var2.d;
            if (qc7Var2.c()) {
                if (gi3Var2 != null && gi3Var2.c == j && (qc7Var = gi3Var2.d) != null && qc7Var.b == qc7Var2.b && qc7Var.c == qc7Var2.c) {
                    return;
                }
                c(i2, new qc7(j, qc7Var2.a));
                this.d.getClass();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
    
        if (r4 == (-1)) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void f(pl plVar) {
        long j;
        this.d.getClass();
        if (plVar.b.p()) {
            return;
        }
        qc7 qc7Var = plVar.d;
        if (qc7Var != null) {
            long j2 = qc7Var.d;
            if (j2 != -1) {
                gi3 gi3Var = (gi3) this.c.get(this.f);
                if (gi3Var != null) {
                    j = gi3Var.c;
                }
                j = this.g + 1;
                if (j2 < j) {
                    return;
                }
            }
            gi3 gi3Var2 = (gi3) this.c.get(this.f);
            if (gi3Var2 != null && gi3Var2.c == -1 && gi3Var2.b != plVar.c) {
                return;
            }
        }
        gi3 c = c(plVar.c, plVar.d);
        if (this.f == null) {
            this.f = c.a;
        }
        qc7 qc7Var2 = plVar.d;
        if (qc7Var2 != null && qc7Var2.c()) {
            qc7 qc7Var3 = plVar.d;
            gi3 c2 = c(plVar.c, new qc7(qc7Var3.a, qc7Var3.d, qc7Var3.b));
            if (!c2.e) {
                c2.e = true;
                plVar.b.g(plVar.d.a, this.b);
                this.b.d(plVar.d.b);
                String str = swc.a;
                this.d.getClass();
            }
        }
        if (!c.e) {
            c.e = true;
            this.d.getClass();
        }
        if (c.a.equals(this.f) && !c.f) {
            c.f = true;
            this.d.p(plVar, c.a);
        }
    }

    public final synchronized void g(pl plVar, int i2) {
        this.d.getClass();
        boolean z = i2 == 0;
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            gi3 gi3Var = (gi3) it.next();
            if (gi3Var.a(plVar)) {
                it.remove();
                boolean equals = gi3Var.a.equals(this.f);
                if (equals) {
                    a(gi3Var);
                }
                if (gi3Var.e) {
                    if (z && equals) {
                        boolean z2 = gi3Var.f;
                    }
                    this.d.q(plVar, gi3Var.a);
                }
            }
        }
        e(plVar);
    }
}
