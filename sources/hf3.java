// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class hf3 {
    public static final o60 h = new o60(2);
    public static final Random i = new Random();
    public k17 d;
    public String f;
    public final cqe a = new cqe();
    public final aqe b = new aqe();
    public final HashMap c = new HashMap();
    public dqe e = dqe.a;
    public long g = -1;

    public final void a(gf3 gf3Var) {
        long j = gf3Var.c;
        if (j != -1 && gf3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(al alVar) {
        k17 k17Var;
        String str = this.f;
        if (str != null) {
            gf3 gf3Var = (gf3) this.c.get(str);
            gf3Var.getClass();
            a(gf3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            gf3 gf3Var2 = (gf3) it.next();
            it.remove();
            if (gf3Var2.e && (k17Var = this.d) != null) {
                k17Var.p(alVar, gf3Var2.a);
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
    public final gf3 c(int i2, h77 h77Var) {
        long j;
        long j2;
        long j3;
        HashMap hashMap = this.c;
        gf3 gf3Var = null;
        long j4 = Long.MAX_VALUE;
        for (gf3 gf3Var2 : hashMap.values()) {
            long j5 = gf3Var2.c;
            h77 h77Var2 = gf3Var2.d;
            if (j5 == -1 && i2 == gf3Var2.b && h77Var != null) {
                long j6 = h77Var.d;
                hf3 hf3Var = gf3Var2.g;
                j = -1;
                gf3 gf3Var3 = (gf3) hf3Var.c.get(hf3Var.f);
                if (gf3Var3 != null) {
                    j3 = gf3Var3.c;
                }
                j3 = hf3Var.g + 1;
                if (j6 >= j3) {
                    gf3Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (h77Var != null) {
                long j7 = h77Var.d;
                if (j7 != j) {
                    if (h77Var2 == null) {
                        if (!h77Var.c() && j7 == gf3Var2.c) {
                            j2 = gf3Var2.c;
                            if (j2 == j || j2 < j4) {
                                gf3Var = gf3Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = lbf.a;
                                if (gf3Var.d != null && h77Var2 != null) {
                                    gf3Var = gf3Var2;
                                }
                            }
                        }
                    } else if (j7 == h77Var2.d && h77Var.b == h77Var2.b && h77Var.c == h77Var2.c) {
                        j2 = gf3Var2.c;
                        if (j2 == j) {
                        }
                        gf3Var = gf3Var2;
                        j4 = j2;
                    }
                }
            }
            if (i2 == gf3Var2.b) {
                j2 = gf3Var2.c;
                if (j2 == j) {
                }
                gf3Var = gf3Var2;
                j4 = j2;
            }
        }
        if (gf3Var != null) {
            return gf3Var;
        }
        String str2 = (String) h.get();
        gf3 gf3Var4 = new gf3(this, str2, i2, h77Var);
        hashMap.put(str2, gf3Var4);
        return gf3Var4;
    }

    public final synchronized String d(dqe dqeVar, h77 h77Var) {
        return c(dqeVar.g(h77Var.a, this.b).c, h77Var).a;
    }

    public final void e(al alVar) {
        h77 h77Var;
        dqe dqeVar = alVar.b;
        int i2 = alVar.c;
        h77 h77Var2 = alVar.d;
        boolean p = dqeVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                gf3 gf3Var = (gf3) hashMap.get(str);
                gf3Var.getClass();
                a(gf3Var);
                return;
            }
            return;
        }
        gf3 gf3Var2 = (gf3) hashMap.get(str);
        this.f = c(i2, h77Var2).a;
        f(alVar);
        if (h77Var2 != null) {
            long j = h77Var2.d;
            if (h77Var2.c()) {
                if (gf3Var2 != null && gf3Var2.c == j && (h77Var = gf3Var2.d) != null && h77Var.b == h77Var2.b && h77Var.c == h77Var2.c) {
                    return;
                }
                c(i2, new h77(j, h77Var2.a));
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
    public final synchronized void f(al alVar) {
        long j;
        this.d.getClass();
        if (alVar.b.p()) {
            return;
        }
        h77 h77Var = alVar.d;
        if (h77Var != null) {
            long j2 = h77Var.d;
            if (j2 != -1) {
                gf3 gf3Var = (gf3) this.c.get(this.f);
                if (gf3Var != null) {
                    j = gf3Var.c;
                }
                j = this.g + 1;
                if (j2 < j) {
                    return;
                }
            }
            gf3 gf3Var2 = (gf3) this.c.get(this.f);
            if (gf3Var2 != null && gf3Var2.c == -1 && gf3Var2.b != alVar.c) {
                return;
            }
        }
        gf3 c = c(alVar.c, alVar.d);
        if (this.f == null) {
            this.f = c.a;
        }
        h77 h77Var2 = alVar.d;
        if (h77Var2 != null && h77Var2.c()) {
            h77 h77Var3 = alVar.d;
            gf3 c2 = c(alVar.c, new h77(h77Var3.a, h77Var3.d, h77Var3.b));
            if (!c2.e) {
                c2.e = true;
                alVar.b.g(alVar.d.a, this.b);
                this.b.d(alVar.d.b);
                String str = lbf.a;
                this.d.getClass();
            }
        }
        if (!c.e) {
            c.e = true;
            this.d.getClass();
        }
        if (c.a.equals(this.f) && !c.f) {
            c.f = true;
            this.d.o(alVar, c.a);
        }
    }

    public final synchronized void g(al alVar, int i2) {
        this.d.getClass();
        boolean z = i2 == 0;
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            gf3 gf3Var = (gf3) it.next();
            if (gf3Var.a(alVar)) {
                it.remove();
                boolean equals = gf3Var.a.equals(this.f);
                if (equals) {
                    a(gf3Var);
                }
                if (gf3Var.e) {
                    if (z && equals) {
                        boolean z2 = gf3Var.f;
                    }
                    this.d.p(alVar, gf3Var.a);
                }
            }
        }
        e(alVar);
    }
}
