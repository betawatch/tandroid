// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class me3 {
    public static final i50 h = new i50((byte) 2);
    public static final Random i = new Random();
    public rx6 d;
    public String f;
    public final vxb a = new vxb();
    public final txb b = new txb();
    public final HashMap c = new HashMap();
    public wxb e = wxb.a;
    public long g = -1;

    public final void a(le3 le3Var) {
        long j = le3Var.c;
        if (j != -1 && le3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(bk bkVar) {
        rx6 rx6Var;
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
            if (le3Var2.e && (rx6Var = this.d) != null) {
                rx6Var.p(bkVar, le3Var2.a);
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
    public final le3 c(int i2, r37 r37Var) {
        long j;
        long j2;
        long j3;
        HashMap hashMap = this.c;
        le3 le3Var = null;
        long j4 = Long.MAX_VALUE;
        for (le3 le3Var2 : hashMap.values()) {
            long j5 = le3Var2.c;
            r37 r37Var2 = le3Var2.d;
            if (j5 == -1 && i2 == le3Var2.b && r37Var != null) {
                long j6 = r37Var.d;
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
            if (r37Var != null) {
                long j7 = r37Var.d;
                if (j7 != j) {
                    if (r37Var2 == null) {
                        if (!r37Var.c() && j7 == le3Var2.c) {
                            j2 = le3Var2.c;
                            if (j2 == j || j2 < j4) {
                                le3Var = le3Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = gic.a;
                                if (le3Var.d != null && r37Var2 != null) {
                                    le3Var = le3Var2;
                                }
                            }
                        }
                    } else if (j7 == r37Var2.d && r37Var.b == r37Var2.b && r37Var.c == r37Var2.c) {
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
        le3 le3Var4 = new le3(this, str2, i2, r37Var);
        hashMap.put(str2, le3Var4);
        return le3Var4;
    }

    public final synchronized String d(wxb wxbVar, r37 r37Var) {
        return c(wxbVar.g(r37Var.a, this.b).c, r37Var).a;
    }

    public final void e(bk bkVar) {
        r37 r37Var;
        wxb wxbVar = bkVar.b;
        int i2 = bkVar.c;
        r37 r37Var2 = bkVar.d;
        boolean p = wxbVar.p();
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
        this.f = c(i2, r37Var2).a;
        f(bkVar);
        if (r37Var2 != null) {
            long j = r37Var2.d;
            if (r37Var2.c()) {
                if (le3Var2 != null && le3Var2.c == j && (r37Var = le3Var2.d) != null && r37Var.b == r37Var2.b && r37Var.c == r37Var2.c) {
                    return;
                }
                c(i2, new r37(j, r37Var2.a));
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
        r37 r37Var = bkVar.d;
        if (r37Var != null) {
            long j2 = r37Var.d;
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
        r37 r37Var2 = bkVar.d;
        if (r37Var2 != null && r37Var2.c()) {
            r37 r37Var3 = bkVar.d;
            le3 c2 = c(bkVar.c, new r37(r37Var3.a, r37Var3.d, r37Var3.b));
            if (!c2.e) {
                c2.e = true;
                bkVar.b.g(bkVar.d.a, this.b);
                this.b.d(bkVar.d.b);
                String str = gic.a;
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
