// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class me3 {
    public static final j50 h = new j50((byte) 2);
    public static final Random i = new Random();
    public ey6 d;
    public String f;
    public final mzb a = new mzb();
    public final kzb b = new kzb();
    public final HashMap c = new HashMap();
    public nzb e = nzb.a;
    public long g = -1;

    public final void a(le3 le3Var) {
        long j = le3Var.c;
        if (j != -1 && le3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(ck ckVar) {
        ey6 ey6Var;
        String str = this.f;
        if (str != null) {
            le3 le3Var = (le3) this.c.get(str);
            le3Var.getClass();
            a(le3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            le3 le3Var2 = (le3) it.next();
            it.remove();
            if (le3Var2.e && (ey6Var = this.d) != null) {
                ey6Var.p(ckVar, le3Var2.a);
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
    public final le3 c(int i2, d47 d47Var) {
        long j;
        long j2;
        long j3;
        HashMap hashMap = this.c;
        le3 le3Var = null;
        long j4 = Long.MAX_VALUE;
        for (le3 le3Var2 : hashMap.values()) {
            long j5 = le3Var2.c;
            d47 d47Var2 = le3Var2.d;
            if (j5 == -1 && i2 == le3Var2.b && d47Var != null) {
                long j6 = d47Var.d;
                me3 me3Var = le3Var2.g;
                j = -1;
                le3 le3Var3 = (le3) me3Var.c.get(me3Var.f);
                if (le3Var3 != null) {
                    j3 = le3Var3.c;
                }
                j3 = me3Var.g + 1;
                if (j6 >= j3) {
                    le3Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (d47Var != null) {
                long j7 = d47Var.d;
                if (j7 != j) {
                    if (d47Var2 == null) {
                        if (!d47Var.c() && j7 == le3Var2.c) {
                            j2 = le3Var2.c;
                            if (j2 == j || j2 < j4) {
                                le3Var = le3Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = wjc.a;
                                if (le3Var.d != null && d47Var2 != null) {
                                    le3Var = le3Var2;
                                }
                            }
                        }
                    } else if (j7 == d47Var2.d && d47Var.b == d47Var2.b && d47Var.c == d47Var2.c) {
                        j2 = le3Var2.c;
                        if (j2 == j) {
                        }
                        le3Var = le3Var2;
                        j4 = j2;
                    }
                }
            }
            if (i2 == le3Var2.b) {
                j2 = le3Var2.c;
                if (j2 == j) {
                }
                le3Var = le3Var2;
                j4 = j2;
            }
        }
        if (le3Var != null) {
            return le3Var;
        }
        String str2 = (String) h.get();
        le3 le3Var4 = new le3(this, str2, i2, d47Var);
        hashMap.put(str2, le3Var4);
        return le3Var4;
    }

    public final synchronized String d(nzb nzbVar, d47 d47Var) {
        return c(nzbVar.g(d47Var.a, this.b).c, d47Var).a;
    }

    public final void e(ck ckVar) {
        d47 d47Var;
        nzb nzbVar = ckVar.b;
        int i2 = ckVar.c;
        d47 d47Var2 = ckVar.d;
        boolean p = nzbVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                le3 le3Var = (le3) hashMap.get(str);
                le3Var.getClass();
                a(le3Var);
                return;
            }
            return;
        }
        le3 le3Var2 = (le3) hashMap.get(str);
        this.f = c(i2, d47Var2).a;
        f(ckVar);
        if (d47Var2 != null) {
            long j = d47Var2.d;
            if (d47Var2.c()) {
                if (le3Var2 != null && le3Var2.c == j && (d47Var = le3Var2.d) != null && d47Var.b == d47Var2.b && d47Var.c == d47Var2.c) {
                    return;
                }
                c(i2, new d47(j, d47Var2.a));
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
    public final synchronized void f(ck ckVar) {
        long j;
        this.d.getClass();
        if (ckVar.b.p()) {
            return;
        }
        d47 d47Var = ckVar.d;
        if (d47Var != null) {
            long j2 = d47Var.d;
            if (j2 != -1) {
                le3 le3Var = (le3) this.c.get(this.f);
                if (le3Var != null) {
                    j = le3Var.c;
                }
                j = this.g + 1;
                if (j2 < j) {
                    return;
                }
            }
            le3 le3Var2 = (le3) this.c.get(this.f);
            if (le3Var2 != null && le3Var2.c == -1 && le3Var2.b != ckVar.c) {
                return;
            }
        }
        le3 c = c(ckVar.c, ckVar.d);
        if (this.f == null) {
            this.f = c.a;
        }
        d47 d47Var2 = ckVar.d;
        if (d47Var2 != null && d47Var2.c()) {
            d47 d47Var3 = ckVar.d;
            le3 c2 = c(ckVar.c, new d47(d47Var3.a, d47Var3.d, d47Var3.b));
            if (!c2.e) {
                c2.e = true;
                ckVar.b.g(ckVar.d.a, this.b);
                this.b.d(ckVar.d.b);
                String str = wjc.a;
                this.d.getClass();
            }
        }
        if (!c.e) {
            c.e = true;
            this.d.getClass();
        }
        if (c.a.equals(this.f) && !c.f) {
            c.f = true;
            this.d.o(ckVar, c.a);
        }
    }

    public final synchronized void g(ck ckVar, int i2) {
        this.d.getClass();
        boolean z = i2 == 0;
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            le3 le3Var = (le3) it.next();
            if (le3Var.a(ckVar)) {
                it.remove();
                boolean equals = le3Var.a.equals(this.f);
                if (equals) {
                    a(le3Var);
                }
                if (le3Var.e) {
                    if (z && equals) {
                        boolean z2 = le3Var.f;
                    }
                    this.d.p(ckVar, le3Var.a);
                }
            }
        }
        e(ckVar);
    }
}
