// default package

import android.util.Pair;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class qub {
    public static final mub a = new mub();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = xec.a;
        b = "0";
        c = "1";
        d = "2";
    }

    public int a(boolean z) {
        return p() ? -1 : 0;
    }

    public int b(Object obj) {
        return obj == pm6.h ? 0 : -1;
    }

    public int c(boolean z) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i, nub nubVar, pub pubVar, int i2, boolean z) {
        int i3 = f(i, nubVar, false).c;
        if (m(i3, pubVar, 0L).n != i) {
            return i + 1;
        }
        int e = e(i3, i2, z);
        if (e == -1) {
            return -1;
        }
        return m(e, pubVar, 0L).m;
    }

    public int e(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                wtb.g();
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
            if (obj instanceof qub) {
                qub qubVar = (qub) obj;
                if (qubVar.o() == o() && qubVar.h() == h()) {
                    pub pubVar = new pub();
                    nub nubVar = new nub();
                    pub pubVar2 = new pub();
                    nub nubVar2 = new nub();
                    int i = 0;
                    while (true) {
                        if (i >= o()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 >= h()) {
                                    int a2 = a(true);
                                    if (a2 == qubVar.a(true) && (c2 = c(true)) == qubVar.c(true)) {
                                        while (a2 != c2) {
                                            int e = e(a2, 0, true);
                                            if (e == qubVar.e(a2, 0, true)) {
                                                a2 = e;
                                            }
                                        }
                                    }
                                } else {
                                    if (!f(i2, nubVar, true).equals(qubVar.f(i2, nubVar2, true))) {
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        } else {
                            if (!m(i, pubVar, 0L).equals(qubVar.m(i, pubVar2, 0L))) {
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

    public nub f(int i, nub nubVar, boolean z) {
        Integer num;
        Object obj;
        if (z) {
            num = 0;
            obj = pm6.h;
        } else {
            num = null;
            obj = null;
        }
        da daVar = da.c;
        nubVar.h(num, obj, 0, -9223372036854775807L, 0L, true);
        return nubVar;
    }

    public nub g(Object obj, nub nubVar) {
        return f(b(obj), nubVar, true);
    }

    public int h() {
        return 1;
    }

    public final int hashCode() {
        int i;
        pub pubVar = new pub();
        nub nubVar = new nub();
        int o = o() + ep7.t3;
        int i2 = 0;
        while (true) {
            i = o * 31;
            if (i2 >= o()) {
                break;
            }
            o = i + m(i2, pubVar, 0L).hashCode();
            i2++;
        }
        int h = h() + i;
        for (int i3 = 0; i3 < h(); i3++) {
            h = (h * 31) + f(i3, nubVar, true).hashCode();
        }
        int a2 = a(true);
        while (a2 != -1) {
            h = (h * 31) + a2;
            a2 = e(a2, 0, true);
        }
        return h;
    }

    public final Pair i(pub pubVar, nub nubVar, int i, long j) {
        Pair j2 = j(pubVar, nubVar, i, j, 0L);
        j2.getClass();
        return j2;
    }

    public final Pair j(pub pubVar, nub nubVar, int i, long j, long j2) {
        yye.j(i, o());
        m(i, pubVar, j2);
        if (j == -9223372036854775807L) {
            j = pubVar.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = pubVar.m;
        f(i2, nubVar, false);
        while (i2 < pubVar.n && nubVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, nubVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, nubVar, true);
        long j3 = j - nubVar.e;
        long j4 = nubVar.d;
        if (j4 != -9223372036854775807L) {
            j3 = Math.min(j3, j4 - 1);
        }
        long max = Math.max(0L, j3);
        Object obj = nubVar.b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(max));
    }

    public int k(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                wtb.g();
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
        return pm6.h;
    }

    public pub m(int i, pub pubVar, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i, pub pubVar) {
        m(i, pubVar, 0L);
    }

    public int o() {
        return 1;
    }

    public final boolean p() {
        return o() == 0;
    }
}
