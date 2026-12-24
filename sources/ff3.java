// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ff3 {
    public static final u50 h = new u50((byte) 2);
    public static final Random i = new Random();
    public f17 d;
    public String f;
    public final x4c a = new x4c();
    public final v4c b = new v4c();
    public final HashMap c = new HashMap();
    public y4c e = y4c.a;
    public long g = -1;

    public final void a(ef3 ef3Var) {
        long j = ef3Var.c;
        if (j != -1 && ef3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(ok okVar) {
        f17 f17Var;
        String str = this.f;
        if (str != null) {
            ef3 ef3Var = (ef3) this.c.get(str);
            ef3Var.getClass();
            a(ef3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            ef3 ef3Var2 = (ef3) it.next();
            it.remove();
            if (ef3Var2.e && (f17Var = this.d) != null) {
                f17Var.p(okVar, ef3Var2.a);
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
    public final ef3 c(int i2, f77 f77Var) {
        long j;
        long j2;
        long j3;
        HashMap hashMap = this.c;
        ef3 ef3Var = null;
        long j4 = Long.MAX_VALUE;
        for (ef3 ef3Var2 : hashMap.values()) {
            long j5 = ef3Var2.c;
            f77 f77Var2 = ef3Var2.d;
            if (j5 == -1 && i2 == ef3Var2.b && f77Var != null) {
                long j6 = f77Var.d;
                ff3 ff3Var = ef3Var2.g;
                j = -1;
                ef3 ef3Var3 = (ef3) ff3Var.c.get(ff3Var.f);
                if (ef3Var3 != null) {
                    j3 = ef3Var3.c;
                }
                j3 = ff3Var.g + 1;
                if (j6 >= j3) {
                    ef3Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (f77Var != null) {
                long j7 = f77Var.d;
                if (j7 != j) {
                    if (f77Var2 == null) {
                        if (!f77Var.c() && j7 == ef3Var2.c) {
                            j2 = ef3Var2.c;
                            if (j2 == j || j2 < j4) {
                                ef3Var = ef3Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = spc.a;
                                if (ef3Var.d != null && f77Var2 != null) {
                                    ef3Var = ef3Var2;
                                }
                            }
                        }
                    } else if (j7 == f77Var2.d && f77Var.b == f77Var2.b && f77Var.c == f77Var2.c) {
                        j2 = ef3Var2.c;
                        if (j2 == j) {
                        }
                        ef3Var = ef3Var2;
                        j4 = j2;
                    }
                }
            }
            if (i2 == ef3Var2.b) {
                j2 = ef3Var2.c;
                if (j2 == j) {
                }
                ef3Var = ef3Var2;
                j4 = j2;
            }
        }
        if (ef3Var != null) {
            return ef3Var;
        }
        String str2 = (String) h.get();
        ef3 ef3Var4 = new ef3(this, str2, i2, f77Var);
        hashMap.put(str2, ef3Var4);
        return ef3Var4;
    }

    public final synchronized String d(y4c y4cVar, f77 f77Var) {
        return c(y4cVar.g(f77Var.a, this.b).c, f77Var).a;
    }

    public final void e(ok okVar) {
        f77 f77Var;
        y4c y4cVar = okVar.b;
        int i2 = okVar.c;
        f77 f77Var2 = okVar.d;
        boolean p = y4cVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                ef3 ef3Var = (ef3) hashMap.get(str);
                ef3Var.getClass();
                a(ef3Var);
                return;
            }
            return;
        }
        ef3 ef3Var2 = (ef3) hashMap.get(str);
        this.f = c(i2, f77Var2).a;
        f(okVar);
        if (f77Var2 != null) {
            long j = f77Var2.d;
            if (f77Var2.c()) {
                if (ef3Var2 != null && ef3Var2.c == j && (f77Var = ef3Var2.d) != null && f77Var.b == f77Var2.b && f77Var.c == f77Var2.c) {
                    return;
                }
                c(i2, new f77(j, f77Var2.a));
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
    public final synchronized void f(ok okVar) {
        long j;
        this.d.getClass();
        if (okVar.b.p()) {
            return;
        }
        f77 f77Var = okVar.d;
        if (f77Var != null) {
            long j2 = f77Var.d;
            if (j2 != -1) {
                ef3 ef3Var = (ef3) this.c.get(this.f);
                if (ef3Var != null) {
                    j = ef3Var.c;
                }
                j = this.g + 1;
                if (j2 < j) {
                    return;
                }
            }
            ef3 ef3Var2 = (ef3) this.c.get(this.f);
            if (ef3Var2 != null && ef3Var2.c == -1 && ef3Var2.b != okVar.c) {
                return;
            }
        }
        ef3 c = c(okVar.c, okVar.d);
        if (this.f == null) {
            this.f = c.a;
        }
        f77 f77Var2 = okVar.d;
        if (f77Var2 != null && f77Var2.c()) {
            f77 f77Var3 = okVar.d;
            ef3 c2 = c(okVar.c, new f77(f77Var3.a, f77Var3.d, f77Var3.b));
            if (!c2.e) {
                c2.e = true;
                okVar.b.g(okVar.d.a, this.b);
                this.b.d(okVar.d.b);
                String str = spc.a;
                this.d.getClass();
            }
        }
        if (!c.e) {
            c.e = true;
            this.d.getClass();
        }
        if (c.a.equals(this.f) && !c.f) {
            c.f = true;
            this.d.o(okVar, c.a);
        }
    }

    public final synchronized void g(ok okVar, int i2) {
        this.d.getClass();
        boolean z = i2 == 0;
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            ef3 ef3Var = (ef3) it.next();
            if (ef3Var.a(okVar)) {
                it.remove();
                boolean equals = ef3Var.a.equals(this.f);
                if (equals) {
                    a(ef3Var);
                }
                if (ef3Var.e) {
                    if (z && equals) {
                        boolean z2 = ef3Var.f;
                    }
                    this.d.p(okVar, ef3Var.a);
                }
            }
        }
        e(okVar);
    }
}
