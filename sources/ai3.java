// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ai3 {
    public static final d70 h = new d70(2);
    public static final Random i = new Random();
    public a77 d;
    public String f;
    public final zvd a = new zvd();
    public final xvd b = new xvd();
    public final HashMap c = new HashMap();
    public awd e = awd.a;
    public long g = -1;

    public final void a(zh3 zh3Var) {
        long j = zh3Var.c;
        if (j != -1 && zh3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(nl nlVar) {
        a77 a77Var;
        String str = this.f;
        if (str != null) {
            zh3 zh3Var = (zh3) this.c.get(str);
            zh3Var.getClass();
            a(zh3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            zh3 zh3Var2 = (zh3) it.next();
            it.remove();
            if (zh3Var2.e && (a77Var = this.d) != null) {
                a77Var.q(nlVar, zh3Var2.a);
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
    public final zh3 c(int i2, xc7 xc7Var) {
        long j;
        long j2;
        long j3;
        HashMap hashMap = this.c;
        zh3 zh3Var = null;
        long j4 = Long.MAX_VALUE;
        for (zh3 zh3Var2 : hashMap.values()) {
            long j5 = zh3Var2.c;
            xc7 xc7Var2 = zh3Var2.d;
            if (j5 == -1 && i2 == zh3Var2.b && xc7Var != null) {
                long j6 = xc7Var.d;
                ai3 ai3Var = zh3Var2.g;
                j = -1;
                zh3 zh3Var3 = (zh3) ai3Var.c.get(ai3Var.f);
                if (zh3Var3 != null) {
                    j3 = zh3Var3.c;
                }
                j3 = ai3Var.g + 1;
                if (j6 >= j3) {
                    zh3Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (xc7Var != null) {
                long j7 = xc7Var.d;
                if (j7 != j) {
                    if (xc7Var2 == null) {
                        if (!xc7Var.c() && j7 == zh3Var2.c) {
                            j2 = zh3Var2.c;
                            if (j2 == j || j2 < j4) {
                                zh3Var = zh3Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = ghe.a;
                                if (zh3Var.d != null && xc7Var2 != null) {
                                    zh3Var = zh3Var2;
                                }
                            }
                        }
                    } else if (j7 == xc7Var2.d && xc7Var.b == xc7Var2.b && xc7Var.c == xc7Var2.c) {
                        j2 = zh3Var2.c;
                        if (j2 == j) {
                        }
                        zh3Var = zh3Var2;
                        j4 = j2;
                    }
                }
            }
            if (i2 == zh3Var2.b) {
                j2 = zh3Var2.c;
                if (j2 == j) {
                }
                zh3Var = zh3Var2;
                j4 = j2;
            }
        }
        if (zh3Var != null) {
            return zh3Var;
        }
        String str2 = (String) h.get();
        zh3 zh3Var4 = new zh3(this, str2, i2, xc7Var);
        hashMap.put(str2, zh3Var4);
        return zh3Var4;
    }

    public final synchronized String d(awd awdVar, xc7 xc7Var) {
        return c(awdVar.g(xc7Var.a, this.b).c, xc7Var).a;
    }

    public final void e(nl nlVar) {
        xc7 xc7Var;
        awd awdVar = nlVar.b;
        int i2 = nlVar.c;
        xc7 xc7Var2 = nlVar.d;
        boolean p = awdVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                zh3 zh3Var = (zh3) hashMap.get(str);
                zh3Var.getClass();
                a(zh3Var);
                return;
            }
            return;
        }
        zh3 zh3Var2 = (zh3) hashMap.get(str);
        this.f = c(i2, xc7Var2).a;
        f(nlVar);
        if (xc7Var2 != null) {
            long j = xc7Var2.d;
            if (xc7Var2.c()) {
                if (zh3Var2 != null && zh3Var2.c == j && (xc7Var = zh3Var2.d) != null && xc7Var.b == xc7Var2.b && xc7Var.c == xc7Var2.c) {
                    return;
                }
                c(i2, new xc7(j, xc7Var2.a));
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
    public final synchronized void f(nl nlVar) {
        long j;
        this.d.getClass();
        if (nlVar.b.p()) {
            return;
        }
        xc7 xc7Var = nlVar.d;
        if (xc7Var != null) {
            long j2 = xc7Var.d;
            if (j2 != -1) {
                zh3 zh3Var = (zh3) this.c.get(this.f);
                if (zh3Var != null) {
                    j = zh3Var.c;
                }
                j = this.g + 1;
                if (j2 < j) {
                    return;
                }
            }
            zh3 zh3Var2 = (zh3) this.c.get(this.f);
            if (zh3Var2 != null && zh3Var2.c == -1 && zh3Var2.b != nlVar.c) {
                return;
            }
        }
        zh3 c = c(nlVar.c, nlVar.d);
        if (this.f == null) {
            this.f = c.a;
        }
        xc7 xc7Var2 = nlVar.d;
        if (xc7Var2 != null && xc7Var2.c()) {
            xc7 xc7Var3 = nlVar.d;
            zh3 c2 = c(nlVar.c, new xc7(xc7Var3.a, xc7Var3.d, xc7Var3.b));
            if (!c2.e) {
                c2.e = true;
                nlVar.b.g(nlVar.d.a, this.b);
                this.b.d(nlVar.d.b);
                String str = ghe.a;
                this.d.getClass();
            }
        }
        if (!c.e) {
            c.e = true;
            this.d.getClass();
        }
        if (c.a.equals(this.f) && !c.f) {
            c.f = true;
            this.d.p(nlVar, c.a);
        }
    }

    public final synchronized void g(nl nlVar, int i2) {
        this.d.getClass();
        boolean z = i2 == 0;
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            zh3 zh3Var = (zh3) it.next();
            if (zh3Var.a(nlVar)) {
                it.remove();
                boolean equals = zh3Var.a.equals(this.f);
                if (equals) {
                    a(zh3Var);
                }
                if (zh3Var.e) {
                    if (z && equals) {
                        boolean z2 = zh3Var.f;
                    }
                    this.d.q(nlVar, zh3Var.a);
                }
            }
        }
        e(nlVar);
    }
}
