// default package

import android.util.Pair;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class nud {
    public static final jud a = new jud();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = ufe.a;
        b = "0";
        c = "1";
        d = "2";
    }

    public int a(boolean z) {
        return p() ? -1 : 0;
    }

    public int b(Object obj) {
        return obj == oy6.h ? 0 : -1;
    }

    public int c(boolean z) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i, kud kudVar, mud mudVar, int i2, boolean z) {
        int i3 = f(i, kudVar, false).c;
        if (m(i3, mudVar, 0L).n != i) {
            return i + 1;
        }
        int e = e(i3, i2, z);
        if (e == -1) {
            return -1;
        }
        return m(e, mudVar, 0L).m;
    }

    public int e(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                ujd.a();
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
            if (obj instanceof nud) {
                nud nudVar = (nud) obj;
                if (nudVar.o() == o() && nudVar.h() == h()) {
                    mud mudVar = new mud();
                    kud kudVar = new kud();
                    mud mudVar2 = new mud();
                    kud kudVar2 = new kud();
                    int i = 0;
                    while (true) {
                        if (i >= o()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 >= h()) {
                                    int a2 = a(true);
                                    if (a2 == nudVar.a(true) && (c2 = c(true)) == nudVar.c(true)) {
                                        while (a2 != c2) {
                                            int e = e(a2, 0, true);
                                            if (e == nudVar.e(a2, 0, true)) {
                                                a2 = e;
                                            }
                                        }
                                    }
                                } else {
                                    if (!f(i2, kudVar, true).equals(nudVar.f(i2, kudVar2, true))) {
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        } else {
                            if (!m(i, mudVar, 0L).equals(nudVar.m(i, mudVar2, 0L))) {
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

    public kud f(int i, kud kudVar, boolean z) {
        Integer num;
        Object obj;
        if (z) {
            num = 0;
            obj = oy6.h;
        } else {
            num = null;
            obj = null;
        }
        ha haVar = ha.c;
        kudVar.h(num, obj, 0, -9223372036854775807L, 0L, true);
        return kudVar;
    }

    public kud g(Object obj, kud kudVar) {
        return f(b(obj), kudVar, true);
    }

    public int h() {
        return 1;
    }

    public final int hashCode() {
        int i;
        mud mudVar = new mud();
        kud kudVar = new kud();
        int o = o() + q28.t3;
        int i2 = 0;
        while (true) {
            i = o * 31;
            if (i2 >= o()) {
                break;
            }
            o = i + m(i2, mudVar, 0L).hashCode();
            i2++;
        }
        int h = h() + i;
        for (int i3 = 0; i3 < h(); i3++) {
            h = (h * 31) + f(i3, kudVar, true).hashCode();
        }
        int a2 = a(true);
        while (a2 != -1) {
            h = (h * 31) + a2;
            a2 = e(a2, 0, true);
        }
        return h;
    }

    public final Pair i(mud mudVar, kud kudVar, int i, long j) {
        Pair j2 = j(mudVar, kudVar, i, j, 0L);
        j2.getClass();
        return j2;
    }

    public final Pair j(mud mudVar, kud kudVar, int i, long j, long j2) {
        v2h.j(i, o());
        m(i, mudVar, j2);
        if (j == -9223372036854775807L) {
            j = mudVar.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = mudVar.m;
        f(i2, kudVar, false);
        while (i2 < mudVar.n && kudVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, kudVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, kudVar, true);
        long j3 = j - kudVar.e;
        long j4 = kudVar.d;
        if (j4 != -9223372036854775807L) {
            j3 = Math.min(j3, j4 - 1);
        }
        long max = Math.max(0L, j3);
        Object obj = kudVar.b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(max));
    }

    public int k(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                ujd.a();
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
        return oy6.h;
    }

    public mud m(int i, mud mudVar, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i, mud mudVar) {
        m(i, mudVar, 0L);
    }

    public int o() {
        return 1;
    }

    public final boolean p() {
        return o() == 0;
    }
}
