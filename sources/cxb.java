// default package

import android.util.Pair;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class cxb {
    public static final ywb a = new ywb();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = jhc.a;
        b = "0";
        c = "1";
        d = "2";
    }

    public int a(boolean z) {
        return p() ? -1 : 0;
    }

    public int b(Object obj) {
        return obj == qo6.h ? 0 : -1;
    }

    public int c(boolean z) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i, zwb zwbVar, bxb bxbVar, int i2, boolean z) {
        int i3 = f(i, zwbVar, false).c;
        if (m(i3, bxbVar, 0L).n != i) {
            return i + 1;
        }
        int e = e(i3, i2, z);
        if (e == -1) {
            return -1;
        }
        return m(e, bxbVar, 0L).m;
    }

    public int e(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                qmb.c();
                return 0;
            }
            if (i == c(z)) {
                return a(z);
            }
        } else if (i == c(z)) {
            return -1;
        }
        return i + 1;
    }

    public final boolean equals(Object obj) {
        int c2;
        if (this != obj) {
            if (obj instanceof cxb) {
                cxb cxbVar = (cxb) obj;
                if (cxbVar.o() == o() && cxbVar.h() == h()) {
                    bxb bxbVar = new bxb();
                    zwb zwbVar = new zwb();
                    bxb bxbVar2 = new bxb();
                    zwb zwbVar2 = new zwb();
                    int i = 0;
                    while (true) {
                        if (i >= o()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 >= h()) {
                                    int a2 = a(true);
                                    if (a2 == cxbVar.a(true) && (c2 = c(true)) == cxbVar.c(true)) {
                                        while (a2 != c2) {
                                            int e = e(a2, 0, true);
                                            if (e == cxbVar.e(a2, 0, true)) {
                                                a2 = e;
                                            }
                                        }
                                    }
                                } else {
                                    if (!f(i2, zwbVar, true).equals(cxbVar.f(i2, zwbVar2, true))) {
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        } else {
                            if (!m(i, bxbVar, 0L).equals(cxbVar.m(i, bxbVar2, 0L))) {
                                break;
                            }
                            i++;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public zwb f(int i, zwb zwbVar, boolean z) {
        Integer num;
        Object obj;
        if (z) {
            num = 0;
            obj = qo6.h;
        } else {
            num = null;
            obj = null;
        }
        da daVar = da.c;
        zwbVar.h(num, obj, 0, -9223372036854775807L, 0L, true);
        return zwbVar;
    }

    public zwb g(Object obj, zwb zwbVar) {
        return f(b(obj), zwbVar, true);
    }

    public int h() {
        return 1;
    }

    public final int hashCode() {
        int i;
        bxb bxbVar = new bxb();
        zwb zwbVar = new zwb();
        int o = o() + nr7.t3;
        int i2 = 0;
        while (true) {
            i = o * 31;
            if (i2 >= o()) {
                break;
            }
            o = i + m(i2, bxbVar, 0L).hashCode();
            i2++;
        }
        int h = h() + i;
        for (int i3 = 0; i3 < h(); i3++) {
            h = (h * 31) + f(i3, zwbVar, true).hashCode();
        }
        int a2 = a(true);
        while (a2 != -1) {
            h = (h * 31) + a2;
            a2 = e(a2, 0, true);
        }
        return h;
    }

    public final Pair i(bxb bxbVar, zwb zwbVar, int i, long j) {
        Pair j2 = j(bxbVar, zwbVar, i, j, 0L);
        j2.getClass();
        return j2;
    }

    public final Pair j(bxb bxbVar, zwb zwbVar, int i, long j, long j2) {
        x1f.j(i, o());
        m(i, bxbVar, j2);
        if (j == -9223372036854775807L) {
            j = bxbVar.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = bxbVar.m;
        f(i2, zwbVar, false);
        while (i2 < bxbVar.n && zwbVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, zwbVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, zwbVar, true);
        long j3 = j - zwbVar.e;
        long j4 = zwbVar.d;
        if (j4 != -9223372036854775807L) {
            j3 = Math.min(j3, j4 - 1);
        }
        long max = Math.max(0L, j3);
        Object obj = zwbVar.b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(max));
    }

    public int k(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                qmb.c();
                return 0;
            }
            if (i == a(z)) {
                return c(z);
            }
        } else if (i == a(z)) {
            return -1;
        }
        return i - 1;
    }

    public Object l(int i) {
        return qo6.h;
    }

    public bxb m(int i, bxb bxbVar, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i, bxb bxbVar) {
        m(i, bxbVar, 0L);
    }

    public int o() {
        return 1;
    }

    public final boolean p() {
        return o() == 0;
    }
}
