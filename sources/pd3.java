// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pd3 {
    public static final j60 h = new j60(2);
    public static final Random i = new Random();
    public nx6 d;
    public String f;
    public final yye a = new yye();
    public final wye b = new wye();
    public final HashMap c = new HashMap();
    public zye e = zye.a;
    public long g = -1;

    public final void a(od3 od3Var) {
        long j = od3Var.c;
        if (j != -1 && od3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(cl clVar) {
        nx6 nx6Var;
        String str = this.f;
        if (str != null) {
            od3 od3Var = (od3) this.c.get(str);
            od3Var.getClass();
            a(od3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            od3 od3Var2 = (od3) it.next();
            it.remove();
            if (od3Var2.e && (nx6Var = this.d) != null) {
                nx6Var.p(clVar, od3Var2.a);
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
    public final od3 c(int i2, k37 k37Var) {
        long j;
        long j2;
        long j3;
        HashMap hashMap = this.c;
        od3 od3Var = null;
        long j4 = Long.MAX_VALUE;
        for (od3 od3Var2 : hashMap.values()) {
            long j5 = od3Var2.c;
            k37 k37Var2 = od3Var2.d;
            if (j5 == -1 && i2 == od3Var2.b && k37Var != null) {
                long j6 = k37Var.d;
                pd3 pd3Var = od3Var2.g;
                j = -1;
                od3 od3Var3 = (od3) pd3Var.c.get(pd3Var.f);
                if (od3Var3 != null) {
                    j3 = od3Var3.c;
                }
                j3 = pd3Var.g + 1;
                if (j6 >= j3) {
                    od3Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (k37Var != null) {
                long j7 = k37Var.d;
                if (j7 != j) {
                    if (k37Var2 == null) {
                        if (!k37Var.c() && j7 == od3Var2.c) {
                            j2 = od3Var2.c;
                            if (j2 == j || j2 < j4) {
                                od3Var = od3Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = pjf.a;
                                if (od3Var.d != null && k37Var2 != null) {
                                    od3Var = od3Var2;
                                }
                            }
                        }
                    } else if (j7 == k37Var2.d && k37Var.b == k37Var2.b && k37Var.c == k37Var2.c) {
                        j2 = od3Var2.c;
                        if (j2 == j) {
                        }
                        od3Var = od3Var2;
                        j4 = j2;
                    }
                }
            }
            if (i2 == od3Var2.b) {
                j2 = od3Var2.c;
                if (j2 == j) {
                }
                od3Var = od3Var2;
                j4 = j2;
            }
        }
        if (od3Var != null) {
            return od3Var;
        }
        String str2 = (String) h.get();
        od3 od3Var4 = new od3(this, str2, i2, k37Var);
        hashMap.put(str2, od3Var4);
        return od3Var4;
    }

    public final synchronized String d(zye zyeVar, k37 k37Var) {
        return c(zyeVar.g(k37Var.a, this.b).c, k37Var).a;
    }

    public final void e(cl clVar) {
        k37 k37Var;
        zye zyeVar = clVar.b;
        int i2 = clVar.c;
        k37 k37Var2 = clVar.d;
        boolean p = zyeVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                od3 od3Var = (od3) hashMap.get(str);
                od3Var.getClass();
                a(od3Var);
                return;
            }
            return;
        }
        od3 od3Var2 = (od3) hashMap.get(str);
        this.f = c(i2, k37Var2).a;
        f(clVar);
        if (k37Var2 != null) {
            long j = k37Var2.d;
            if (k37Var2.c()) {
                if (od3Var2 != null && od3Var2.c == j && (k37Var = od3Var2.d) != null && k37Var.b == k37Var2.b && k37Var.c == k37Var2.c) {
                    return;
                }
                c(i2, new k37(j, k37Var2.a));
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
    public final synchronized void f(cl clVar) {
        long j;
        this.d.getClass();
        if (clVar.b.p()) {
            return;
        }
        k37 k37Var = clVar.d;
        if (k37Var != null) {
            long j2 = k37Var.d;
            if (j2 != -1) {
                od3 od3Var = (od3) this.c.get(this.f);
                if (od3Var != null) {
                    j = od3Var.c;
                }
                j = this.g + 1;
                if (j2 < j) {
                    return;
                }
            }
            od3 od3Var2 = (od3) this.c.get(this.f);
            if (od3Var2 != null && od3Var2.c == -1 && od3Var2.b != clVar.c) {
                return;
            }
        }
        od3 c = c(clVar.c, clVar.d);
        if (this.f == null) {
            this.f = c.a;
        }
        k37 k37Var2 = clVar.d;
        if (k37Var2 != null && k37Var2.c()) {
            k37 k37Var3 = clVar.d;
            od3 c2 = c(clVar.c, new k37(k37Var3.a, k37Var3.d, k37Var3.b));
            if (!c2.e) {
                c2.e = true;
                clVar.b.g(clVar.d.a, this.b);
                this.b.d(clVar.d.b);
                String str = pjf.a;
                this.d.getClass();
            }
        }
        if (!c.e) {
            c.e = true;
            this.d.getClass();
        }
        if (c.a.equals(this.f) && !c.f) {
            c.f = true;
            this.d.o(clVar, c.a);
        }
    }

    public final synchronized void g(cl clVar, int i2) {
        this.d.getClass();
        boolean z = i2 == 0;
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            od3 od3Var = (od3) it.next();
            if (od3Var.a(clVar)) {
                it.remove();
                boolean equals = od3Var.a.equals(this.f);
                if (equals) {
                    a(od3Var);
                }
                if (od3Var.e) {
                    if (z && equals) {
                        boolean z2 = od3Var.f;
                    }
                    this.d.p(clVar, od3Var.a);
                }
            }
        }
        e(clVar);
    }
}
