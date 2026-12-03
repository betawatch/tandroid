// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ne3 {
    public static final j50 h = new j50((byte) 2);
    public static final Random i = new Random();
    public tx6 d;
    public String f;
    public final vxb a = new vxb();
    public final txb b = new txb();
    public final HashMap c = new HashMap();
    public wxb e = wxb.a;
    public long g = -1;

    public final void a(me3 me3Var) {
        long j = me3Var.c;
        if (j != -1 && me3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(ck ckVar) {
        tx6 tx6Var;
        String str = this.f;
        if (str != null) {
            me3 me3Var = (me3) this.c.get(str);
            me3Var.getClass();
            a(me3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            me3 me3Var2 = (me3) it.next();
            it.remove();
            if (me3Var2.e && (tx6Var = this.d) != null) {
                tx6Var.p(ckVar, me3Var2.a);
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
    public final me3 c(int i2, t37 t37Var) {
        long j;
        long j2;
        long j3;
        HashMap hashMap = this.c;
        me3 me3Var = null;
        long j4 = Long.MAX_VALUE;
        for (me3 me3Var2 : hashMap.values()) {
            long j5 = me3Var2.c;
            t37 t37Var2 = me3Var2.d;
            if (j5 == -1 && i2 == me3Var2.b && t37Var != null) {
                long j6 = t37Var.d;
                ne3 ne3Var = me3Var2.g;
                j = -1;
                me3 me3Var3 = (me3) ne3Var.c.get(ne3Var.f);
                if (me3Var3 != null) {
                    j3 = me3Var3.c;
                }
                j3 = ne3Var.g + 1;
                if (j6 >= j3) {
                    me3Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (t37Var != null) {
                long j7 = t37Var.d;
                if (j7 != j) {
                    if (t37Var2 == null) {
                        if (!t37Var.c() && j7 == me3Var2.c) {
                            j2 = me3Var2.c;
                            if (j2 == j || j2 < j4) {
                                me3Var = me3Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = hic.a;
                                if (me3Var.d != null && t37Var2 != null) {
                                    me3Var = me3Var2;
                                }
                            }
                        }
                    } else if (j7 == t37Var2.d && t37Var.b == t37Var2.b && t37Var.c == t37Var2.c) {
                        j2 = me3Var2.c;
                        if (j2 == j) {
                        }
                        me3Var = me3Var2;
                        j4 = j2;
                    }
                }
            }
            if (i2 == me3Var2.b) {
                j2 = me3Var2.c;
                if (j2 == j) {
                }
                me3Var = me3Var2;
                j4 = j2;
            }
        }
        if (me3Var != null) {
            return me3Var;
        }
        String str2 = (String) h.get();
        me3 me3Var4 = new me3(this, str2, i2, t37Var);
        hashMap.put(str2, me3Var4);
        return me3Var4;
    }

    public final synchronized String d(wxb wxbVar, t37 t37Var) {
        return c(wxbVar.g(t37Var.a, this.b).c, t37Var).a;
    }

    public final void e(ck ckVar) {
        t37 t37Var;
        wxb wxbVar = ckVar.b;
        int i2 = ckVar.c;
        t37 t37Var2 = ckVar.d;
        boolean p = wxbVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                me3 me3Var = (me3) hashMap.get(str);
                me3Var.getClass();
                a(me3Var);
                return;
            }
            return;
        }
        me3 me3Var2 = (me3) hashMap.get(str);
        this.f = c(i2, t37Var2).a;
        f(ckVar);
        if (t37Var2 != null) {
            long j = t37Var2.d;
            if (t37Var2.c()) {
                if (me3Var2 != null && me3Var2.c == j && (t37Var = me3Var2.d) != null && t37Var.b == t37Var2.b && t37Var.c == t37Var2.c) {
                    return;
                }
                c(i2, new t37(j, t37Var2.a));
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
    public final synchronized void f(ck ckVar) {
        long j;
        this.d.getClass();
        if (ckVar.b.p()) {
            return;
        }
        t37 t37Var = ckVar.d;
        if (t37Var != null) {
            long j2 = t37Var.d;
            if (j2 != -1) {
                me3 me3Var = (me3) this.c.get(this.f);
                if (me3Var != null) {
                    j = me3Var.c;
                }
                j = this.g + 1;
                if (j2 < j) {
                    return;
                }
            }
            me3 me3Var2 = (me3) this.c.get(this.f);
            if (me3Var2 != null && me3Var2.c == -1 && me3Var2.b != ckVar.c) {
                return;
            }
        }
        me3 c = c(ckVar.c, ckVar.d);
        if (this.f == null) {
            this.f = c.a;
        }
        t37 t37Var2 = ckVar.d;
        if (t37Var2 != null && t37Var2.c()) {
            t37 t37Var3 = ckVar.d;
            me3 c2 = c(ckVar.c, new t37(t37Var3.a, t37Var3.d, t37Var3.b));
            if (!c2.e) {
                c2.e = true;
                ckVar.b.g(ckVar.d.a, this.b);
                this.b.d(ckVar.d.b);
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
            this.d.o(ckVar, c.a);
        }
    }

    public final synchronized void g(ck ckVar, int i2) {
        this.d.getClass();
        boolean z = i2 == 0;
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            me3 me3Var = (me3) it.next();
            if (me3Var.a(ckVar)) {
                it.remove();
                boolean equals = me3Var.a.equals(this.f);
                if (equals) {
                    a(me3Var);
                }
                if (me3Var.e) {
                    if (z && equals) {
                        boolean z2 = me3Var.f;
                    }
                    this.d.p(ckVar, me3Var.a);
                }
            }
        }
        e(ckVar);
    }
}
