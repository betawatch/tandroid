// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lc3 {
    public static final i60 h = new i60(2);
    public static final Random i = new Random();
    public fv6 d;
    public String f;
    public final cze a = new cze();
    public final aze b = new aze();
    public final HashMap c = new HashMap();
    public dze e = dze.a;
    public long g = -1;

    public final void a(kc3 kc3Var) {
        long j = kc3Var.c;
        if (j != -1 && kc3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(cl clVar) {
        fv6 fv6Var;
        String str = this.f;
        if (str != null) {
            kc3 kc3Var = (kc3) this.c.get(str);
            kc3Var.getClass();
            a(kc3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            kc3 kc3Var2 = (kc3) it.next();
            it.remove();
            if (kc3Var2.e && (fv6Var = this.d) != null) {
                fv6Var.q(clVar, kc3Var2.a);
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
    public final kc3 c(int i2, c17 c17Var) {
        long j;
        long j2;
        long j3;
        HashMap hashMap = this.c;
        kc3 kc3Var = null;
        long j4 = Long.MAX_VALUE;
        for (kc3 kc3Var2 : hashMap.values()) {
            long j5 = kc3Var2.c;
            c17 c17Var2 = kc3Var2.d;
            if (j5 == -1 && i2 == kc3Var2.b && c17Var != null) {
                long j6 = c17Var.d;
                lc3 lc3Var = kc3Var2.g;
                j = -1;
                kc3 kc3Var3 = (kc3) lc3Var.c.get(lc3Var.f);
                if (kc3Var3 != null) {
                    j3 = kc3Var3.c;
                }
                j3 = lc3Var.g + 1;
                if (j6 >= j3) {
                    kc3Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (c17Var != null) {
                long j7 = c17Var.d;
                if (j7 != j) {
                    if (c17Var2 == null) {
                        if (!c17Var.c() && j7 == kc3Var2.c) {
                            j2 = kc3Var2.c;
                            if (j2 == j || j2 < j4) {
                                kc3Var = kc3Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = ojf.a;
                                if (kc3Var.d != null && c17Var2 != null) {
                                    kc3Var = kc3Var2;
                                }
                            }
                        }
                    } else if (j7 == c17Var2.d && c17Var.b == c17Var2.b && c17Var.c == c17Var2.c) {
                        j2 = kc3Var2.c;
                        if (j2 == j) {
                        }
                        kc3Var = kc3Var2;
                        j4 = j2;
                    }
                }
            }
            if (i2 == kc3Var2.b) {
                j2 = kc3Var2.c;
                if (j2 == j) {
                }
                kc3Var = kc3Var2;
                j4 = j2;
            }
        }
        if (kc3Var != null) {
            return kc3Var;
        }
        String str2 = (String) h.get();
        kc3 kc3Var4 = new kc3(this, str2, i2, c17Var);
        hashMap.put(str2, kc3Var4);
        return kc3Var4;
    }

    public final synchronized String d(dze dzeVar, c17 c17Var) {
        return c(dzeVar.g(c17Var.a, this.b).c, c17Var).a;
    }

    public final void e(cl clVar) {
        c17 c17Var;
        dze dzeVar = clVar.b;
        int i2 = clVar.c;
        c17 c17Var2 = clVar.d;
        boolean p = dzeVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                kc3 kc3Var = (kc3) hashMap.get(str);
                kc3Var.getClass();
                a(kc3Var);
                return;
            }
            return;
        }
        kc3 kc3Var2 = (kc3) hashMap.get(str);
        this.f = c(i2, c17Var2).a;
        f(clVar);
        if (c17Var2 != null) {
            long j = c17Var2.d;
            if (c17Var2.c()) {
                if (kc3Var2 != null && kc3Var2.c == j && (c17Var = kc3Var2.d) != null && c17Var.b == c17Var2.b && c17Var.c == c17Var2.c) {
                    return;
                }
                c(i2, new c17(j, c17Var2.a));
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
        c17 c17Var = clVar.d;
        if (c17Var != null) {
            long j2 = c17Var.d;
            if (j2 != -1) {
                kc3 kc3Var = (kc3) this.c.get(this.f);
                if (kc3Var != null) {
                    j = kc3Var.c;
                }
                j = this.g + 1;
                if (j2 < j) {
                    return;
                }
            }
            kc3 kc3Var2 = (kc3) this.c.get(this.f);
            if (kc3Var2 != null && kc3Var2.c == -1 && kc3Var2.b != clVar.c) {
                return;
            }
        }
        kc3 c = c(clVar.c, clVar.d);
        if (this.f == null) {
            this.f = c.a;
        }
        c17 c17Var2 = clVar.d;
        if (c17Var2 != null && c17Var2.c()) {
            c17 c17Var3 = clVar.d;
            kc3 c2 = c(clVar.c, new c17(c17Var3.a, c17Var3.d, c17Var3.b));
            if (!c2.e) {
                c2.e = true;
                clVar.b.g(clVar.d.a, this.b);
                this.b.d(clVar.d.b);
                String str = ojf.a;
                this.d.getClass();
            }
        }
        if (!c.e) {
            c.e = true;
            this.d.getClass();
        }
        if (c.a.equals(this.f) && !c.f) {
            c.f = true;
            this.d.p(clVar, c.a);
        }
    }

    public final synchronized void g(cl clVar, int i2) {
        this.d.getClass();
        boolean z = i2 == 0;
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            kc3 kc3Var = (kc3) it.next();
            if (kc3Var.a(clVar)) {
                it.remove();
                boolean equals = kc3Var.a.equals(this.f);
                if (equals) {
                    a(kc3Var);
                }
                if (kc3Var.e) {
                    if (z && equals) {
                        boolean z2 = kc3Var.f;
                    }
                    this.d.q(clVar, kc3Var.a);
                }
            }
        }
        e(clVar);
    }
}
