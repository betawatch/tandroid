// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class me3 {
    public static final i50 h = new i50((byte) 2);
    public static final Random i = new Random();
    public sx6 d;
    public String f;
    public final wxb a = new wxb();
    public final uxb b = new uxb();
    public final HashMap c = new HashMap();
    public xxb e = xxb.a;
    public long g = -1;

    public final void a(le3 le3Var) {
        long j = le3Var.c;
        if (j != -1 && le3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(bk bkVar) {
        sx6 sx6Var;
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
            if (le3Var2.e && (sx6Var = this.d) != null) {
                sx6Var.p(bkVar, le3Var2.a);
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
    public final le3 c(int i2, s37 s37Var) {
        long j;
        long j2;
        long j3;
        HashMap hashMap = this.c;
        le3 le3Var = null;
        long j4 = Long.MAX_VALUE;
        for (le3 le3Var2 : hashMap.values()) {
            long j5 = le3Var2.c;
            s37 s37Var2 = le3Var2.d;
            if (j5 == -1 && i2 == le3Var2.b && s37Var != null) {
                long j6 = s37Var.d;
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
            if (s37Var != null) {
                long j7 = s37Var.d;
                if (j7 != j) {
                    if (s37Var2 == null) {
                        if (!s37Var.c() && j7 == le3Var2.c) {
                            j2 = le3Var2.c;
                            if (j2 == j || j2 < j4) {
                                le3Var = le3Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = hic.a;
                                if (le3Var.d != null && s37Var2 != null) {
                                    le3Var = le3Var2;
                                }
                            }
                        }
                    } else if (j7 == s37Var2.d && s37Var.b == s37Var2.b && s37Var.c == s37Var2.c) {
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
        le3 le3Var4 = new le3(this, str2, i2, s37Var);
        hashMap.put(str2, le3Var4);
        return le3Var4;
    }

    public final synchronized String d(xxb xxbVar, s37 s37Var) {
        return c(xxbVar.g(s37Var.a, this.b).c, s37Var).a;
    }

    public final void e(bk bkVar) {
        s37 s37Var;
        xxb xxbVar = bkVar.b;
        int i2 = bkVar.c;
        s37 s37Var2 = bkVar.d;
        boolean p = xxbVar.p();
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
        this.f = c(i2, s37Var2).a;
        f(bkVar);
        if (s37Var2 != null) {
            long j = s37Var2.d;
            if (s37Var2.c()) {
                if (le3Var2 != null && le3Var2.c == j && (s37Var = le3Var2.d) != null && s37Var.b == s37Var2.b && s37Var.c == s37Var2.c) {
                    return;
                }
                c(i2, new s37(j, s37Var2.a));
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
    public final synchronized void f(bk bkVar) {
        long j;
        this.d.getClass();
        if (bkVar.b.p()) {
            return;
        }
        s37 s37Var = bkVar.d;
        if (s37Var != null) {
            long j2 = s37Var.d;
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
            if (le3Var2 != null && le3Var2.c == -1 && le3Var2.b != bkVar.c) {
                return;
            }
        }
        le3 c = c(bkVar.c, bkVar.d);
        if (this.f == null) {
            this.f = c.a;
        }
        s37 s37Var2 = bkVar.d;
        if (s37Var2 != null && s37Var2.c()) {
            s37 s37Var3 = bkVar.d;
            le3 c2 = c(bkVar.c, new s37(s37Var3.a, s37Var3.d, s37Var3.b));
            if (!c2.e) {
                c2.e = true;
                bkVar.b.g(bkVar.d.a, this.b);
                this.b.d(bkVar.d.b);
                String str = hic.a;
                this.d.getClass();
            }
        }
        if (!c.e) {
            c.e = true;
            this.d.getClass();
        }
        if (c.a.equals(this.f) && !c.f) {
            c.f = true;
            this.d.o(bkVar, c.a);
        }
    }

    public final synchronized void g(bk bkVar, int i2) {
        this.d.getClass();
        boolean z = i2 == 0;
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            le3 le3Var = (le3) it.next();
            if (le3Var.a(bkVar)) {
                it.remove();
                boolean equals = le3Var.a.equals(this.f);
                if (equals) {
                    a(le3Var);
                }
                if (le3Var.e) {
                    if (z && equals) {
                        boolean z2 = le3Var.f;
                    }
                    this.d.p(bkVar, le3Var.a);
                }
            }
        }
        e(bkVar);
    }
}
