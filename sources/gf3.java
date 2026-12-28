// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class gf3 {
    public static final o60 h = new o60(2);
    public static final Random i = new Random();
    public d07 d;
    public String f;
    public final bne a = new bne();
    public final zme b = new zme();
    public final HashMap c = new HashMap();
    public cne e = cne.a;
    public long g = -1;

    public final void a(ff3 ff3Var) {
        long j = ff3Var.c;
        if (j != -1 && ff3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(al alVar) {
        d07 d07Var;
        String str = this.f;
        if (str != null) {
            ff3 ff3Var = (ff3) this.c.get(str);
            ff3Var.getClass();
            a(ff3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            ff3 ff3Var2 = (ff3) it.next();
            it.remove();
            if (ff3Var2.e && (d07Var = this.d) != null) {
                d07Var.p(alVar, ff3Var2.a);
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
    public final ff3 c(int i2, a67 a67Var) {
        long j;
        long j2;
        long j3;
        HashMap hashMap = this.c;
        ff3 ff3Var = null;
        long j4 = Long.MAX_VALUE;
        for (ff3 ff3Var2 : hashMap.values()) {
            long j5 = ff3Var2.c;
            a67 a67Var2 = ff3Var2.d;
            if (j5 == -1 && i2 == ff3Var2.b && a67Var != null) {
                long j6 = a67Var.d;
                gf3 gf3Var = ff3Var2.g;
                j = -1;
                ff3 ff3Var3 = (ff3) gf3Var.c.get(gf3Var.f);
                if (ff3Var3 != null) {
                    j3 = ff3Var3.c;
                }
                j3 = gf3Var.g + 1;
                if (j6 >= j3) {
                    ff3Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (a67Var != null) {
                long j7 = a67Var.d;
                if (j7 != j) {
                    if (a67Var2 == null) {
                        if (!a67Var.c() && j7 == ff3Var2.c) {
                            j2 = ff3Var2.c;
                            if (j2 == j || j2 < j4) {
                                ff3Var = ff3Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = t7f.a;
                                if (ff3Var.d != null && a67Var2 != null) {
                                    ff3Var = ff3Var2;
                                }
                            }
                        }
                    } else if (j7 == a67Var2.d && a67Var.b == a67Var2.b && a67Var.c == a67Var2.c) {
                        j2 = ff3Var2.c;
                        if (j2 == j) {
                        }
                        ff3Var = ff3Var2;
                        j4 = j2;
                    }
                }
            }
            if (i2 == ff3Var2.b) {
                j2 = ff3Var2.c;
                if (j2 == j) {
                }
                ff3Var = ff3Var2;
                j4 = j2;
            }
        }
        if (ff3Var != null) {
            return ff3Var;
        }
        String str2 = (String) h.get();
        ff3 ff3Var4 = new ff3(this, str2, i2, a67Var);
        hashMap.put(str2, ff3Var4);
        return ff3Var4;
    }

    public final synchronized String d(cne cneVar, a67 a67Var) {
        return c(cneVar.g(a67Var.a, this.b).c, a67Var).a;
    }

    public final void e(al alVar) {
        a67 a67Var;
        cne cneVar = alVar.b;
        int i2 = alVar.c;
        a67 a67Var2 = alVar.d;
        boolean p = cneVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                ff3 ff3Var = (ff3) hashMap.get(str);
                ff3Var.getClass();
                a(ff3Var);
                return;
            }
            return;
        }
        ff3 ff3Var2 = (ff3) hashMap.get(str);
        this.f = c(i2, a67Var2).a;
        f(alVar);
        if (a67Var2 != null) {
            long j = a67Var2.d;
            if (a67Var2.c()) {
                if (ff3Var2 != null && ff3Var2.c == j && (a67Var = ff3Var2.d) != null && a67Var.b == a67Var2.b && a67Var.c == a67Var2.c) {
                    return;
                }
                c(i2, new a67(j, a67Var2.a));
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
        a67 a67Var = alVar.d;
        if (a67Var != null) {
            long j2 = a67Var.d;
            if (j2 != -1) {
                ff3 ff3Var = (ff3) this.c.get(this.f);
                if (ff3Var != null) {
                    j = ff3Var.c;
                }
                j = this.g + 1;
                if (j2 < j) {
                    return;
                }
            }
            ff3 ff3Var2 = (ff3) this.c.get(this.f);
            if (ff3Var2 != null && ff3Var2.c == -1 && ff3Var2.b != alVar.c) {
                return;
            }
        }
        ff3 c = c(alVar.c, alVar.d);
        if (this.f == null) {
            this.f = c.a;
        }
        a67 a67Var2 = alVar.d;
        if (a67Var2 != null && a67Var2.c()) {
            a67 a67Var3 = alVar.d;
            ff3 c2 = c(alVar.c, new a67(a67Var3.a, a67Var3.d, a67Var3.b));
            if (!c2.e) {
                c2.e = true;
                alVar.b.g(alVar.d.a, this.b);
                this.b.d(alVar.d.b);
                String str = t7f.a;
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
            ff3 ff3Var = (ff3) it.next();
            if (ff3Var.a(alVar)) {
                it.remove();
                boolean equals = ff3Var.a.equals(this.f);
                if (equals) {
                    a(ff3Var);
                }
                if (ff3Var.e) {
                    if (z && equals) {
                        boolean z2 = ff3Var.f;
                    }
                    this.d.p(alVar, ff3Var.a);
                }
            }
        }
        e(alVar);
    }
}
