// default package

import android.util.Pair;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class cne {
    public static final yme a = new yme();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = t7f.a;
        b = "0";
        c = "1";
        d = "2";
    }

    public int a(boolean z) {
        return p() ? -1 : 0;
    }

    public int b(Object obj) {
        return obj == es6.h ? 0 : -1;
    }

    public int c(boolean z) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i, zme zmeVar, bne bneVar, int i2, boolean z) {
        int i3 = f(i, zmeVar, false).c;
        if (m(i3, bneVar, 0L).n != i) {
            return i + 1;
        }
        int e = e(i3, i2, z);
        if (e == -1) {
            return -1;
        }
        return m(e, bneVar, 0L).m;
    }

    public int e(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                vce.a();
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
            if (obj instanceof cne) {
                cne cneVar = (cne) obj;
                if (cneVar.o() == o() && cneVar.h() == h()) {
                    bne bneVar = new bne();
                    zme zmeVar = new zme();
                    bne bneVar2 = new bne();
                    zme zmeVar2 = new zme();
                    int i = 0;
                    while (true) {
                        if (i >= o()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 >= h()) {
                                    int a2 = a(true);
                                    if (a2 == cneVar.a(true) && (c2 = c(true)) == cneVar.c(true)) {
                                        while (a2 != c2) {
                                            int e = e(a2, 0, true);
                                            if (e == cneVar.e(a2, 0, true)) {
                                                a2 = e;
                                            }
                                        }
                                    }
                                } else {
                                    if (!f(i2, zmeVar, true).equals(cneVar.f(i2, zmeVar2, true))) {
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        } else {
                            if (!m(i, bneVar, 0L).equals(cneVar.m(i, bneVar2, 0L))) {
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

    public zme f(int i, zme zmeVar, boolean z) {
        Integer num;
        Object obj;
        if (z) {
            num = 0;
            obj = es6.h;
        } else {
            num = null;
            obj = null;
        }
        fa faVar = fa.c;
        zmeVar.h(num, obj, 0, -9223372036854775807L, 0L, true);
        return zmeVar;
    }

    public zme g(Object obj, zme zmeVar) {
        return f(b(obj), zmeVar, true);
    }

    public int h() {
        return 1;
    }

    public final int hashCode() {
        int i;
        bne bneVar = new bne();
        zme zmeVar = new zme();
        int o = o() + yv7.t3;
        int i2 = 0;
        while (true) {
            i = o * 31;
            if (i2 >= o()) {
                break;
            }
            o = i + m(i2, bneVar, 0L).hashCode();
            i2++;
        }
        int h = h() + i;
        for (int i3 = 0; i3 < h(); i3++) {
            h = (h * 31) + f(i3, zmeVar, true).hashCode();
        }
        int a2 = a(true);
        while (a2 != -1) {
            h = (h * 31) + a2;
            a2 = e(a2, 0, true);
        }
        return h;
    }

    public final Pair i(bne bneVar, zme zmeVar, int i, long j) {
        Pair j2 = j(bneVar, zmeVar, i, j, 0L);
        j2.getClass();
        return j2;
    }

    public final Pair j(bne bneVar, zme zmeVar, int i, long j, long j2) {
        evh.j(i, o());
        m(i, bneVar, j2);
        if (j == -9223372036854775807L) {
            j = bneVar.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = bneVar.m;
        f(i2, zmeVar, false);
        while (i2 < bneVar.n && zmeVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, zmeVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, zmeVar, true);
        long j3 = j - zmeVar.e;
        long j4 = zmeVar.d;
        if (j4 != -9223372036854775807L) {
            j3 = Math.min(j3, j4 - 1);
        }
        long max = Math.max(0L, j3);
        Object obj = zmeVar.b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(max));
    }

    public int k(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                vce.a();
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
        return es6.h;
    }

    public bne m(int i, bne bneVar, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i, bne bneVar) {
        m(i, bneVar, 0L);
    }

    public int o() {
        return 1;
    }

    public final boolean p() {
        return o() == 0;
    }
}
