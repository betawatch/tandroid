// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class jf3 {
    public static final u50 h = new u50((byte) 2);
    public static final Random i = new Random();
    public xz6 d;
    public String f;
    public final z1c a = new z1c();
    public final x1c b = new x1c();
    public final HashMap c = new HashMap();
    public a2c e = a2c.a;
    public long g = -1;

    public final void a(if3 if3Var) {
        long j = if3Var.c;
        if (j != -1 && if3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(ok okVar) {
        xz6 xz6Var;
        String str = this.f;
        if (str != null) {
            if3 if3Var = (if3) this.c.get(str);
            if3Var.getClass();
            a(if3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            if3 if3Var2 = (if3) it.next();
            it.remove();
            if (if3Var2.e && (xz6Var = this.d) != null) {
                xz6Var.p(okVar, if3Var2.a);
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
    public final if3 c(int i2, w57 w57Var) {
        long j;
        long j2;
        long j3;
        HashMap hashMap = this.c;
        if3 if3Var = null;
        long j4 = Long.MAX_VALUE;
        for (if3 if3Var2 : hashMap.values()) {
            long j5 = if3Var2.c;
            w57 w57Var2 = if3Var2.d;
            if (j5 == -1 && i2 == if3Var2.b && w57Var != null) {
                long j6 = w57Var.d;
                jf3 jf3Var = if3Var2.g;
                j = -1;
                if3 if3Var3 = (if3) jf3Var.c.get(jf3Var.f);
                if (if3Var3 != null) {
                    j3 = if3Var3.c;
                }
                j3 = jf3Var.g + 1;
                if (j6 >= j3) {
                    if3Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (w57Var != null) {
                long j7 = w57Var.d;
                if (j7 != j) {
                    if (w57Var2 == null) {
                        if (!w57Var.c() && j7 == if3Var2.c) {
                            j2 = if3Var2.c;
                            if (j2 == j || j2 < j4) {
                                if3Var = if3Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = gmc.a;
                                if (if3Var.d != null && w57Var2 != null) {
                                    if3Var = if3Var2;
                                }
                            }
                        }
                    } else if (j7 == w57Var2.d && w57Var.b == w57Var2.b && w57Var.c == w57Var2.c) {
                        j2 = if3Var2.c;
                        if (j2 == j) {
                        }
                        if3Var = if3Var2;
                        j4 = j2;
                    }
                }
            }
            if (i2 == if3Var2.b) {
                j2 = if3Var2.c;
                if (j2 == j) {
                }
                if3Var = if3Var2;
                j4 = j2;
            }
        }
        if (if3Var != null) {
            return if3Var;
        }
        String str2 = (String) h.get();
        if3 if3Var4 = new if3(this, str2, i2, w57Var);
        hashMap.put(str2, if3Var4);
        return if3Var4;
    }

    public final synchronized String d(a2c a2cVar, w57 w57Var) {
        return c(a2cVar.g(w57Var.a, this.b).c, w57Var).a;
    }

    public final void e(ok okVar) {
        w57 w57Var;
        a2c a2cVar = okVar.b;
        int i2 = okVar.c;
        w57 w57Var2 = okVar.d;
        boolean p = a2cVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                if3 if3Var = (if3) hashMap.get(str);
                if3Var.getClass();
                a(if3Var);
                return;
            }
            return;
        }
        if3 if3Var2 = (if3) hashMap.get(str);
        this.f = c(i2, w57Var2).a;
        f(okVar);
        if (w57Var2 != null) {
            long j = w57Var2.d;
            if (w57Var2.c()) {
                if (if3Var2 != null && if3Var2.c == j && (w57Var = if3Var2.d) != null && w57Var.b == w57Var2.b && w57Var.c == w57Var2.c) {
                    return;
                }
                c(i2, new w57(j, w57Var2.a));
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
        w57 w57Var = okVar.d;
        if (w57Var != null) {
            long j2 = w57Var.d;
            if (j2 != -1) {
                if3 if3Var = (if3) this.c.get(this.f);
                if (if3Var != null) {
                    j = if3Var.c;
                }
                j = this.g + 1;
                if (j2 < j) {
                    return;
                }
            }
            if3 if3Var2 = (if3) this.c.get(this.f);
            if (if3Var2 != null && if3Var2.c == -1 && if3Var2.b != okVar.c) {
                return;
            }
        }
        if3 c = c(okVar.c, okVar.d);
        if (this.f == null) {
            this.f = c.a;
        }
        w57 w57Var2 = okVar.d;
        if (w57Var2 != null && w57Var2.c()) {
            w57 w57Var3 = okVar.d;
            if3 c2 = c(okVar.c, new w57(w57Var3.a, w57Var3.d, w57Var3.b));
            if (!c2.e) {
                c2.e = true;
                okVar.b.g(okVar.d.a, this.b);
                this.b.d(okVar.d.b);
                String str = gmc.a;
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
            if3 if3Var = (if3) it.next();
            if (if3Var.a(okVar)) {
                it.remove();
                boolean equals = if3Var.a.equals(this.f);
                if (equals) {
                    a(if3Var);
                }
                if (if3Var.e) {
                    if (z && equals) {
                        boolean z2 = if3Var.f;
                    }
                    this.d.p(okVar, if3Var.a);
                }
            }
        }
        e(okVar);
    }
}
