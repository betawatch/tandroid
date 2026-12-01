// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class td3 {
    public static final v40 h = new v40((byte) 2);
    public static final Random i = new Random();
    public ax6 d;
    public String f;
    public final bxb a = new bxb();
    public final zwb b = new zwb();
    public final HashMap c = new HashMap();
    public cxb e = cxb.a;
    public long g = -1;

    public final void a(sd3 sd3Var) {
        long j = sd3Var.c;
        if (j != -1 && sd3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(tj tjVar) {
        ax6 ax6Var;
        String str = this.f;
        if (str != null) {
            sd3 sd3Var = (sd3) this.c.get(str);
            sd3Var.getClass();
            a(sd3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            sd3 sd3Var2 = (sd3) it.next();
            it.remove();
            if (sd3Var2.e && (ax6Var = this.d) != null) {
                ax6Var.p(tjVar, sd3Var2.a);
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
    public final sd3 c(int i2, z27 z27Var) {
        long j;
        long j2;
        long j3;
        HashMap hashMap = this.c;
        sd3 sd3Var = null;
        long j4 = Long.MAX_VALUE;
        for (sd3 sd3Var2 : hashMap.values()) {
            long j5 = sd3Var2.c;
            z27 z27Var2 = sd3Var2.d;
            if (j5 == -1 && i2 == sd3Var2.b && z27Var != null) {
                long j6 = z27Var.d;
                td3 td3Var = sd3Var2.g;
                j = -1;
                sd3 sd3Var3 = (sd3) td3Var.c.get(td3Var.f);
                if (sd3Var3 != null) {
                    j3 = sd3Var3.c;
                }
                j3 = td3Var.g + 1;
                if (j6 >= j3) {
                    sd3Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (z27Var != null) {
                long j7 = z27Var.d;
                if (j7 != j) {
                    if (z27Var2 == null) {
                        if (!z27Var.c() && j7 == sd3Var2.c) {
                            j2 = sd3Var2.c;
                            if (j2 == j || j2 < j4) {
                                sd3Var = sd3Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = jhc.a;
                                if (sd3Var.d != null && z27Var2 != null) {
                                    sd3Var = sd3Var2;
                                }
                            }
                        }
                    } else if (j7 == z27Var2.d && z27Var.b == z27Var2.b && z27Var.c == z27Var2.c) {
                        j2 = sd3Var2.c;
                        if (j2 == j) {
                        }
                        sd3Var = sd3Var2;
                        j4 = j2;
                    }
                }
            }
            if (i2 == sd3Var2.b) {
                j2 = sd3Var2.c;
                if (j2 == j) {
                }
                sd3Var = sd3Var2;
                j4 = j2;
            }
        }
        if (sd3Var != null) {
            return sd3Var;
        }
        String str2 = (String) h.get();
        sd3 sd3Var4 = new sd3(this, str2, i2, z27Var);
        hashMap.put(str2, sd3Var4);
        return sd3Var4;
    }

    public final synchronized String d(cxb cxbVar, z27 z27Var) {
        return c(cxbVar.g(z27Var.a, this.b).c, z27Var).a;
    }

    public final void e(tj tjVar) {
        z27 z27Var;
        cxb cxbVar = tjVar.b;
        int i2 = tjVar.c;
        z27 z27Var2 = tjVar.d;
        boolean p = cxbVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                sd3 sd3Var = (sd3) hashMap.get(str);
                sd3Var.getClass();
                a(sd3Var);
                return;
            }
            return;
        }
        sd3 sd3Var2 = (sd3) hashMap.get(str);
        this.f = c(i2, z27Var2).a;
        f(tjVar);
        if (z27Var2 != null) {
            long j = z27Var2.d;
            if (z27Var2.c()) {
                if (sd3Var2 != null && sd3Var2.c == j && (z27Var = sd3Var2.d) != null && z27Var.b == z27Var2.b && z27Var.c == z27Var2.c) {
                    return;
                }
                c(i2, new z27(j, z27Var2.a));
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
    public final synchronized void f(tj tjVar) {
        long j;
        this.d.getClass();
        if (tjVar.b.p()) {
            return;
        }
        z27 z27Var = tjVar.d;
        if (z27Var != null) {
            long j2 = z27Var.d;
            if (j2 != -1) {
                sd3 sd3Var = (sd3) this.c.get(this.f);
                if (sd3Var != null) {
                    j = sd3Var.c;
                }
                j = this.g + 1;
                if (j2 < j) {
                    return;
                }
            }
            sd3 sd3Var2 = (sd3) this.c.get(this.f);
            if (sd3Var2 != null && sd3Var2.c == -1 && sd3Var2.b != tjVar.c) {
                return;
            }
        }
        sd3 c = c(tjVar.c, tjVar.d);
        if (this.f == null) {
            this.f = c.a;
        }
        z27 z27Var2 = tjVar.d;
        if (z27Var2 != null && z27Var2.c()) {
            z27 z27Var3 = tjVar.d;
            sd3 c2 = c(tjVar.c, new z27(z27Var3.a, z27Var3.d, z27Var3.b));
            if (!c2.e) {
                c2.e = true;
                tjVar.b.g(tjVar.d.a, this.b);
                this.b.d(tjVar.d.b);
                String str = jhc.a;
                this.d.getClass();
            }
        }
        if (!c.e) {
            c.e = true;
            this.d.getClass();
        }
        if (c.a.equals(this.f) && !c.f) {
            c.f = true;
            this.d.o(tjVar, c.a);
        }
    }

    public final synchronized void g(tj tjVar, int i2) {
        this.d.getClass();
        boolean z = i2 == 0;
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            sd3 sd3Var = (sd3) it.next();
            if (sd3Var.a(tjVar)) {
                it.remove();
                boolean equals = sd3Var.a.equals(this.f);
                if (equals) {
                    a(sd3Var);
                }
                if (sd3Var.e) {
                    if (z && equals) {
                        boolean z2 = sd3Var.f;
                    }
                    this.d.p(tjVar, sd3Var.a);
                }
            }
        }
        e(tjVar);
    }
}
