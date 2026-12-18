// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fh3 {
    public static final f60 h = new f60(2);
    public static final Random i = new Random();
    public v57 d;
    public String f;
    public final tac a = new tac();
    public final rac b = new rac();
    public final HashMap c = new HashMap();
    public uac e = uac.a;
    public long g = -1;

    public final void a(eh3 eh3Var) {
        long j = eh3Var.c;
        if (j != -1 && eh3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(pk pkVar) {
        v57 v57Var;
        String str = this.f;
        if (str != null) {
            eh3 eh3Var = (eh3) this.c.get(str);
            eh3Var.getClass();
            a(eh3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            eh3 eh3Var2 = (eh3) it.next();
            it.remove();
            if (eh3Var2.e && (v57Var = this.d) != null) {
                v57Var.q(pkVar, eh3Var2.a);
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
    public final eh3 c(int i2, sb7 sb7Var) {
        long j;
        long j2;
        long j3;
        HashMap hashMap = this.c;
        eh3 eh3Var = null;
        long j4 = Long.MAX_VALUE;
        for (eh3 eh3Var2 : hashMap.values()) {
            long j5 = eh3Var2.c;
            sb7 sb7Var2 = eh3Var2.d;
            if (j5 == -1 && i2 == eh3Var2.b && sb7Var != null) {
                long j6 = sb7Var.d;
                fh3 fh3Var = eh3Var2.g;
                j = -1;
                eh3 eh3Var3 = (eh3) fh3Var.c.get(fh3Var.f);
                if (eh3Var3 != null) {
                    j3 = eh3Var3.c;
                }
                j3 = fh3Var.g + 1;
                if (j6 >= j3) {
                    eh3Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (sb7Var != null) {
                long j7 = sb7Var.d;
                if (j7 != j) {
                    if (sb7Var2 == null) {
                        if (!sb7Var.c() && j7 == eh3Var2.c) {
                            j2 = eh3Var2.c;
                            if (j2 == j || j2 < j4) {
                                eh3Var = eh3Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = ovc.a;
                                if (eh3Var.d != null && sb7Var2 != null) {
                                    eh3Var = eh3Var2;
                                }
                            }
                        }
                    } else if (j7 == sb7Var2.d && sb7Var.b == sb7Var2.b && sb7Var.c == sb7Var2.c) {
                        j2 = eh3Var2.c;
                        if (j2 == j) {
                        }
                        eh3Var = eh3Var2;
                        j4 = j2;
                    }
                }
            }
            if (i2 == eh3Var2.b) {
                j2 = eh3Var2.c;
                if (j2 == j) {
                }
                eh3Var = eh3Var2;
                j4 = j2;
            }
        }
        if (eh3Var != null) {
            return eh3Var;
        }
        String str2 = (String) h.get();
        eh3 eh3Var4 = new eh3(this, str2, i2, sb7Var);
        hashMap.put(str2, eh3Var4);
        return eh3Var4;
    }

    public final synchronized String d(uac uacVar, sb7 sb7Var) {
        return c(uacVar.g(sb7Var.a, this.b).c, sb7Var).a;
    }

    public final void e(pk pkVar) {
        sb7 sb7Var;
        uac uacVar = pkVar.b;
        int i2 = pkVar.c;
        sb7 sb7Var2 = pkVar.d;
        boolean p = uacVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                eh3 eh3Var = (eh3) hashMap.get(str);
                eh3Var.getClass();
                a(eh3Var);
                return;
            }
            return;
        }
        eh3 eh3Var2 = (eh3) hashMap.get(str);
        this.f = c(i2, sb7Var2).a;
        f(pkVar);
        if (sb7Var2 != null) {
            long j = sb7Var2.d;
            if (sb7Var2.c()) {
                if (eh3Var2 != null && eh3Var2.c == j && (sb7Var = eh3Var2.d) != null && sb7Var.b == sb7Var2.b && sb7Var.c == sb7Var2.c) {
                    return;
                }
                c(i2, new sb7(j, sb7Var2.a));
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
    public final synchronized void f(pk pkVar) {
        long j;
        this.d.getClass();
        if (pkVar.b.p()) {
            return;
        }
        sb7 sb7Var = pkVar.d;
        if (sb7Var != null) {
            long j2 = sb7Var.d;
            if (j2 != -1) {
                eh3 eh3Var = (eh3) this.c.get(this.f);
                if (eh3Var != null) {
                    j = eh3Var.c;
                }
                j = this.g + 1;
                if (j2 < j) {
                    return;
                }
            }
            eh3 eh3Var2 = (eh3) this.c.get(this.f);
            if (eh3Var2 != null && eh3Var2.c == -1 && eh3Var2.b != pkVar.c) {
                return;
            }
        }
        eh3 c = c(pkVar.c, pkVar.d);
        if (this.f == null) {
            this.f = c.a;
        }
        sb7 sb7Var2 = pkVar.d;
        if (sb7Var2 != null && sb7Var2.c()) {
            sb7 sb7Var3 = pkVar.d;
            eh3 c2 = c(pkVar.c, new sb7(sb7Var3.a, sb7Var3.d, sb7Var3.b));
            if (!c2.e) {
                c2.e = true;
                pkVar.b.g(pkVar.d.a, this.b);
                this.b.d(pkVar.d.b);
                String str = ovc.a;
                this.d.getClass();
            }
        }
        if (!c.e) {
            c.e = true;
            this.d.getClass();
        }
        if (c.a.equals(this.f) && !c.f) {
            c.f = true;
            this.d.p(pkVar, c.a);
        }
    }

    public final synchronized void g(pk pkVar, int i2) {
        this.d.getClass();
        boolean z = i2 == 0;
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            eh3 eh3Var = (eh3) it.next();
            if (eh3Var.a(pkVar)) {
                it.remove();
                boolean equals = eh3Var.a.equals(this.f);
                if (equals) {
                    a(eh3Var);
                }
                if (eh3Var.e) {
                    if (z && equals) {
                        boolean z2 = eh3Var.f;
                    }
                    this.d.q(pkVar, eh3Var.a);
                }
            }
        }
        e(pkVar);
    }
}
