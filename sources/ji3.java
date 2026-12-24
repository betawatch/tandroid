// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ji3 {
    public static final f70 h = new f70(2);
    public static final Random i = new Random();
    public h77 d;
    public String f;
    public final vcc a = new vcc();
    public final tcc b = new tcc();
    public final HashMap c = new HashMap();
    public wcc e = wcc.a;
    public long g = -1;

    public final void a(ii3 ii3Var) {
        long j = ii3Var.c;
        if (j != -1 && ii3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(pl plVar) {
        h77 h77Var;
        String str = this.f;
        if (str != null) {
            ii3 ii3Var = (ii3) this.c.get(str);
            ii3Var.getClass();
            a(ii3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            ii3 ii3Var2 = (ii3) it.next();
            it.remove();
            if (ii3Var2.e && (h77Var = this.d) != null) {
                h77Var.q(plVar, ii3Var2.a);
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
    public final ii3 c(int i2, fd7 fd7Var) {
        long j;
        long j2;
        long j3;
        HashMap hashMap = this.c;
        ii3 ii3Var = null;
        long j4 = Long.MAX_VALUE;
        for (ii3 ii3Var2 : hashMap.values()) {
            long j5 = ii3Var2.c;
            fd7 fd7Var2 = ii3Var2.d;
            if (j5 == -1 && i2 == ii3Var2.b && fd7Var != null) {
                long j6 = fd7Var.d;
                ji3 ji3Var = ii3Var2.g;
                j = -1;
                ii3 ii3Var3 = (ii3) ji3Var.c.get(ji3Var.f);
                if (ii3Var3 != null) {
                    j3 = ii3Var3.c;
                }
                j3 = ji3Var.g + 1;
                if (j6 >= j3) {
                    ii3Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (fd7Var != null) {
                long j7 = fd7Var.d;
                if (j7 != j) {
                    if (fd7Var2 == null) {
                        if (!fd7Var.c() && j7 == ii3Var2.c) {
                            j2 = ii3Var2.c;
                            if (j2 == j || j2 < j4) {
                                ii3Var = ii3Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = ayc.a;
                                if (ii3Var.d != null && fd7Var2 != null) {
                                    ii3Var = ii3Var2;
                                }
                            }
                        }
                    } else if (j7 == fd7Var2.d && fd7Var.b == fd7Var2.b && fd7Var.c == fd7Var2.c) {
                        j2 = ii3Var2.c;
                        if (j2 == j) {
                        }
                        ii3Var = ii3Var2;
                        j4 = j2;
                    }
                }
            }
            if (i2 == ii3Var2.b) {
                j2 = ii3Var2.c;
                if (j2 == j) {
                }
                ii3Var = ii3Var2;
                j4 = j2;
            }
        }
        if (ii3Var != null) {
            return ii3Var;
        }
        String str2 = (String) h.get();
        ii3 ii3Var4 = new ii3(this, str2, i2, fd7Var);
        hashMap.put(str2, ii3Var4);
        return ii3Var4;
    }

    public final synchronized String d(wcc wccVar, fd7 fd7Var) {
        return c(wccVar.g(fd7Var.a, this.b).c, fd7Var).a;
    }

    public final void e(pl plVar) {
        fd7 fd7Var;
        wcc wccVar = plVar.b;
        int i2 = plVar.c;
        fd7 fd7Var2 = plVar.d;
        boolean p = wccVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                ii3 ii3Var = (ii3) hashMap.get(str);
                ii3Var.getClass();
                a(ii3Var);
                return;
            }
            return;
        }
        ii3 ii3Var2 = (ii3) hashMap.get(str);
        this.f = c(i2, fd7Var2).a;
        f(plVar);
        if (fd7Var2 != null) {
            long j = fd7Var2.d;
            if (fd7Var2.c()) {
                if (ii3Var2 != null && ii3Var2.c == j && (fd7Var = ii3Var2.d) != null && fd7Var.b == fd7Var2.b && fd7Var.c == fd7Var2.c) {
                    return;
                }
                c(i2, new fd7(j, fd7Var2.a));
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
        fd7 fd7Var = plVar.d;
        if (fd7Var != null) {
            long j2 = fd7Var.d;
            if (j2 != -1) {
                ii3 ii3Var = (ii3) this.c.get(this.f);
                if (ii3Var != null) {
                    j = ii3Var.c;
                }
                j = this.g + 1;
                if (j2 < j) {
                    return;
                }
            }
            ii3 ii3Var2 = (ii3) this.c.get(this.f);
            if (ii3Var2 != null && ii3Var2.c == -1 && ii3Var2.b != plVar.c) {
                return;
            }
        }
        ii3 c = c(plVar.c, plVar.d);
        if (this.f == null) {
            this.f = c.a;
        }
        fd7 fd7Var2 = plVar.d;
        if (fd7Var2 != null && fd7Var2.c()) {
            fd7 fd7Var3 = plVar.d;
            ii3 c2 = c(plVar.c, new fd7(fd7Var3.a, fd7Var3.d, fd7Var3.b));
            if (!c2.e) {
                c2.e = true;
                plVar.b.g(plVar.d.a, this.b);
                this.b.d(plVar.d.b);
                String str = ayc.a;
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
            ii3 ii3Var = (ii3) it.next();
            if (ii3Var.a(plVar)) {
                it.remove();
                boolean equals = ii3Var.a.equals(this.f);
                if (equals) {
                    a(ii3Var);
                }
                if (ii3Var.e) {
                    if (z && equals) {
                        boolean z2 = ii3Var.f;
                    }
                    this.d.q(plVar, ii3Var.a);
                }
            }
        }
        e(plVar);
    }
}
