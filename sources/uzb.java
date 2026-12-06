// default package

import android.util.Pair;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class uzb {
    public static final qzb a = new qzb();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = dkc.a;
        b = "0";
        c = "1";
        d = "2";
    }

    public int a(boolean z) {
        return p() ? -1 : 0;
    }

    public int b(Object obj) {
        return obj == aq6.h ? 0 : -1;
    }

    public int c(boolean z) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i, rzb rzbVar, tzb tzbVar, int i2, boolean z) {
        int i3 = f(i, rzbVar, false).c;
        if (m(i3, tzbVar, 0L).n != i) {
            return i + 1;
        }
        int e = e(i3, i2, z);
        if (e == -1) {
            return -1;
        }
        return m(e, tzbVar, 0L).m;
    }

    public int e(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                fpb.b();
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
            if (obj instanceof uzb) {
                uzb uzbVar = (uzb) obj;
                if (uzbVar.o() == o() && uzbVar.h() == h()) {
                    tzb tzbVar = new tzb();
                    rzb rzbVar = new rzb();
                    tzb tzbVar2 = new tzb();
                    rzb rzbVar2 = new rzb();
                    int i = 0;
                    while (true) {
                        if (i >= o()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 >= h()) {
                                    int a2 = a(true);
                                    if (a2 == uzbVar.a(true) && (c2 = c(true)) == uzbVar.c(true)) {
                                        while (a2 != c2) {
                                            int e = e(a2, 0, true);
                                            if (e == uzbVar.e(a2, 0, true)) {
                                                a2 = e;
                                            }
                                        }
                                    }
                                } else {
                                    if (!f(i2, rzbVar, true).equals(uzbVar.f(i2, rzbVar2, true))) {
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        } else {
                            if (!m(i, tzbVar, 0L).equals(uzbVar.m(i, tzbVar2, 0L))) {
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

    public rzb f(int i, rzb rzbVar, boolean z) {
        Integer num;
        Object obj;
        if (z) {
            num = 0;
            obj = aq6.h;
        } else {
            num = null;
            obj = null;
        }
        ga gaVar = ga.c;
        rzbVar.h(num, obj, 0, -9223372036854775807L, 0L, true);
        return rzbVar;
    }

    public rzb g(Object obj, rzb rzbVar) {
        return f(b(obj), rzbVar, true);
    }

    public int h() {
        return 1;
    }

    public final int hashCode() {
        int i;
        tzb tzbVar = new tzb();
        rzb rzbVar = new rzb();
        int o = o() + yt7.t3;
        int i2 = 0;
        while (true) {
            i = o * 31;
            if (i2 >= o()) {
                break;
            }
            o = i + m(i2, tzbVar, 0L).hashCode();
            i2++;
        }
        int h = h() + i;
        for (int i3 = 0; i3 < h(); i3++) {
            h = (h * 31) + f(i3, rzbVar, true).hashCode();
        }
        int a2 = a(true);
        while (a2 != -1) {
            h = (h * 31) + a2;
            a2 = e(a2, 0, true);
        }
        return h;
    }

    public final Pair i(tzb tzbVar, rzb rzbVar, int i, long j) {
        Pair j2 = j(tzbVar, rzbVar, i, j, 0L);
        j2.getClass();
        return j2;
    }

    public final Pair j(tzb tzbVar, rzb rzbVar, int i, long j, long j2) {
        u4f.j(i, o());
        m(i, tzbVar, j2);
        if (j == -9223372036854775807L) {
            j = tzbVar.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = tzbVar.m;
        f(i2, rzbVar, false);
        while (i2 < tzbVar.n && rzbVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, rzbVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, rzbVar, true);
        long j3 = j - rzbVar.e;
        long j4 = rzbVar.d;
        if (j4 != -9223372036854775807L) {
            j3 = Math.min(j3, j4 - 1);
        }
        long max = Math.max(0L, j3);
        Object obj = rzbVar.b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(max));
    }

    public int k(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                fpb.b();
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
        return aq6.h;
    }

    public tzb m(int i, tzb tzbVar, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i, tzb tzbVar) {
        m(i, tzbVar, 0L);
    }

    public int o() {
        return 1;
    }

    public final boolean p() {
        return o() == 0;
    }
}
