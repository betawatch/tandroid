// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class se3 {
    public static final o50 h = new o50((byte) 2);
    public static final Random i = new Random();
    public jy6 d;
    public String f;
    public final tzb a = new tzb();
    public final rzb b = new rzb();
    public final HashMap c = new HashMap();
    public uzb e = uzb.a;
    public long g = -1;

    public final void a(re3 re3Var) {
        long j = re3Var.c;
        if (j != -1 && re3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(ik ikVar) {
        jy6 jy6Var;
        String str = this.f;
        if (str != null) {
            re3 re3Var = (re3) this.c.get(str);
            re3Var.getClass();
            a(re3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            re3 re3Var2 = (re3) it.next();
            it.remove();
            if (re3Var2.e && (jy6Var = this.d) != null) {
                jy6Var.p(ikVar, re3Var2.a);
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
    public final re3 c(int i2, j47 j47Var) {
        long j;
        long j2;
        long j3;
        HashMap hashMap = this.c;
        re3 re3Var = null;
        long j4 = Long.MAX_VALUE;
        for (re3 re3Var2 : hashMap.values()) {
            long j5 = re3Var2.c;
            j47 j47Var2 = re3Var2.d;
            if (j5 == -1 && i2 == re3Var2.b && j47Var != null) {
                long j6 = j47Var.d;
                se3 se3Var = re3Var2.g;
                j = -1;
                re3 re3Var3 = (re3) se3Var.c.get(se3Var.f);
                if (re3Var3 != null) {
                    j3 = re3Var3.c;
                }
                j3 = se3Var.g + 1;
                if (j6 >= j3) {
                    re3Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (j47Var != null) {
                long j7 = j47Var.d;
                if (j7 != j) {
                    if (j47Var2 == null) {
                        if (!j47Var.c() && j7 == re3Var2.c) {
                            j2 = re3Var2.c;
                            if (j2 == j || j2 < j4) {
                                re3Var = re3Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = dkc.a;
                                if (re3Var.d != null && j47Var2 != null) {
                                    re3Var = re3Var2;
                                }
                            }
                        }
                    } else if (j7 == j47Var2.d && j47Var.b == j47Var2.b && j47Var.c == j47Var2.c) {
                        j2 = re3Var2.c;
                        if (j2 == j) {
                        }
                        re3Var = re3Var2;
                        j4 = j2;
                    }
                }
            }
            if (i2 == re3Var2.b) {
                j2 = re3Var2.c;
                if (j2 == j) {
                }
                re3Var = re3Var2;
                j4 = j2;
            }
        }
        if (re3Var != null) {
            return re3Var;
        }
        String str2 = (String) h.get();
        re3 re3Var4 = new re3(this, str2, i2, j47Var);
        hashMap.put(str2, re3Var4);
        return re3Var4;
    }

    public final synchronized String d(uzb uzbVar, j47 j47Var) {
        return c(uzbVar.g(j47Var.a, this.b).c, j47Var).a;
    }

    public final void e(ik ikVar) {
        j47 j47Var;
        uzb uzbVar = ikVar.b;
        int i2 = ikVar.c;
        j47 j47Var2 = ikVar.d;
        boolean p = uzbVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                re3 re3Var = (re3) hashMap.get(str);
                re3Var.getClass();
                a(re3Var);
                return;
            }
            return;
        }
        re3 re3Var2 = (re3) hashMap.get(str);
        this.f = c(i2, j47Var2).a;
        f(ikVar);
        if (j47Var2 != null) {
            long j = j47Var2.d;
            if (j47Var2.c()) {
                if (re3Var2 != null && re3Var2.c == j && (j47Var = re3Var2.d) != null && j47Var.b == j47Var2.b && j47Var.c == j47Var2.c) {
                    return;
                }
                c(i2, new j47(j, j47Var2.a));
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
    public final synchronized void f(ik ikVar) {
        long j;
        this.d.getClass();
        if (ikVar.b.p()) {
            return;
        }
        j47 j47Var = ikVar.d;
        if (j47Var != null) {
            long j2 = j47Var.d;
            if (j2 != -1) {
                re3 re3Var = (re3) this.c.get(this.f);
                if (re3Var != null) {
                    j = re3Var.c;
                }
                j = this.g + 1;
                if (j2 < j) {
                    return;
                }
            }
            re3 re3Var2 = (re3) this.c.get(this.f);
            if (re3Var2 != null && re3Var2.c == -1 && re3Var2.b != ikVar.c) {
                return;
            }
        }
        re3 c = c(ikVar.c, ikVar.d);
        if (this.f == null) {
            this.f = c.a;
        }
        j47 j47Var2 = ikVar.d;
        if (j47Var2 != null && j47Var2.c()) {
            j47 j47Var3 = ikVar.d;
            re3 c2 = c(ikVar.c, new j47(j47Var3.a, j47Var3.d, j47Var3.b));
            if (!c2.e) {
                c2.e = true;
                ikVar.b.g(ikVar.d.a, this.b);
                this.b.d(ikVar.d.b);
                String str = dkc.a;
                this.d.getClass();
            }
        }
        if (!c.e) {
            c.e = true;
            this.d.getClass();
        }
        if (c.a.equals(this.f) && !c.f) {
            c.f = true;
            this.d.o(ikVar, c.a);
        }
    }

    public final synchronized void g(ik ikVar, int i2) {
        this.d.getClass();
        boolean z = i2 == 0;
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            re3 re3Var = (re3) it.next();
            if (re3Var.a(ikVar)) {
                it.remove();
                boolean equals = re3Var.a.equals(this.f);
                if (equals) {
                    a(re3Var);
                }
                if (re3Var.e) {
                    if (z && equals) {
                        boolean z2 = re3Var.f;
                    }
                    this.d.p(ikVar, re3Var.a);
                }
            }
        }
        e(ikVar);
    }
}
