// default package

import java.lang.reflect.Array;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class p11 {
    public static final long[] Q = {300000, 1000000, 3300000};
    public final boolean F;
    public HashMap I;
    public j11 L;
    public boolean M;
    public int N;
    public d11 O;
    public final e11 a;
    public int b;
    public long e;
    public boolean h;
    public int i;
    public long j;
    public long k;
    public d11 l;
    public d11 m;
    public d11 n;
    public long o;
    public boolean q;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public long w;
    public byte c = 0;
    public final TreeMap d = new TreeMap();
    public long f = -1;
    public long g = -1;
    public long p = -1;
    public float r = 1.0f;
    public int x = -1;
    public boolean y = false;
    public final s84[] z = new s84[2];
    public final boolean[] A = new boolean[2];
    public final long[][] B = (long[][]) Array.newInstance((Class<?>) Long.TYPE, 3, 10);
    public final int[] C = new int[3];
    public final int[] D = new int[3];
    public byte E = 2;
    public final ArrayDeque G = new ArrayDeque();
    public final ArrayList H = new ArrayList();
    public final HashMap J = new HashMap();
    public final HashMap K = new HashMap();
    public final ArrayList P = new ArrayList();

    public p11(e11 e11Var, boolean z) {
        this.a = e11Var;
        this.F = z;
    }

    public static void d(d11 d11Var) {
        if (d11Var != null) {
            d11Var.cancel();
        }
    }

    public static long m(long j) {
        long j2 = j / 1000;
        if (j - (1000 * j2) != 0 && (((j ^ 1000) >> 63) | 1) < 0) {
            j2--;
        }
        return j2 * 1000;
    }

    public final void A(long j, long j2, boolean z) {
        if (z && this.v == 0) {
            double d = j2 - j;
            k().d.b(Math.exp((-Math.pow(d / 1000.0d, 2.0d)) / 2.0d) * 1.4142135623730951d, Math.max(d, 5.0d));
        }
    }

    public final void B() {
        d(this.n);
        this.n = this.a.j(new y01(this, (byte) 4), 100L);
    }

    public final void C() {
        if (this.c == 4) {
            return;
        }
        this.a.a("stop");
        this.c = (byte) 4;
        this.b++;
        e(true);
        d(this.l);
        d(this.m);
        d(this.n);
        d(this.O);
        this.O = null;
        this.n = null;
        this.m = null;
        this.l = null;
        this.G.clear();
        this.L = null;
        int i = 0;
        this.M = false;
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            f((k11) obj);
        }
        arrayList.clear();
    }

    public final long D() {
        if (this.G.isEmpty()) {
            return 0L;
        }
        return (r0.size() * 1000) - (this.L == null ? this.N : 0);
    }

    public final void E() {
        long j = this.k;
        e11 e11Var = this.a;
        long h = (j <= 0 || this.p < 0) ? -1L : ((e11Var.h() - this.k) + this.j) - this.p;
        float f = 1.0f;
        if (!this.F && this.c == 2 && this.q && !this.h && this.g < 0 && h >= 0 && this.f - this.p > 1000) {
            if (h - (Math.min(this.i * 1000, 1000L) + 3000) > (this.r > 1.0f ? 100L : 500L)) {
                if (e11Var.h() - this.k > 10000) {
                    if (!this.s) {
                        this.s = true;
                        e11Var.e(new v01(this, this.b, (byte) 0));
                    }
                    f = this.r;
                } else {
                    f = 1.05f;
                }
            }
        }
        if (f != this.r) {
            this.r = f;
            e11Var.a("playback rate " + f + ", latency " + h + " ms, target " + (Math.min(this.i * 1000, 1000L) + 3000) + " ms");
            e11Var.b(f);
        }
    }

    public final int a(s84 s84Var, long j, long j2, int i, int i2, long j3) {
        double b = s84Var.b();
        double max = j - Math.max(j2, this.w);
        if (max <= Math.max(b, 500.0d)) {
            return -1;
        }
        double c = c();
        double a = s84Var.a();
        double d = b / 1000.0d;
        double s = ((s(i) * 1.0d) / a) + d;
        if (s <= c) {
            return -1;
        }
        int i3 = i - 1;
        double d2 = Double.POSITIVE_INFINITY;
        int i4 = i;
        while (true) {
            if (i3 < i2) {
                i3 = i4;
                break;
            }
            double d3 = d;
            d2 = ((s(i3) * 1.0d) / a) + d3;
            if (d2 < Math.min(c, d3 + 1.0d)) {
                break;
            }
            i4 = i3;
            i3--;
            d = d3;
        }
        if (i3 == i || d2 >= s || d2 > 10.0d) {
            return -1;
        }
        double s2 = s(i3);
        if (s84Var.a() * 0.7d > s2) {
            this.z[this.y ? 1 : 0] = new s84(s2);
            this.A[this.y ? 1 : 0] = true;
        }
        this.a.a("abandon " + j3 + " q" + i + " -> q" + i3 + ", loading " + ((long) max) + " ms, buffer " + String.format("%.2f", Double.valueOf(c)) + " s");
        return i3;
    }

    public final long b() {
        long j = this.g;
        long m = j >= 0 ? m(j) : Math.max(this.f, 0L);
        while (true) {
            f11 f11Var = (f11) this.d.get(Long.valueOf(m));
            if (f11Var == null || !f11Var.a()) {
                break;
            }
            m += 1000;
        }
        if (this.g >= 0 || this.f >= 0) {
            return m;
        }
        return 0L;
    }

    public final double c() {
        long max;
        if (this.g >= 0) {
            return 0.0d;
        }
        long j = this.f;
        if (j < 0) {
            return 0.0d;
        }
        if (this.F) {
            max = t();
        } else {
            long j2 = this.p;
            if (j2 >= 0) {
                j = j2;
            }
            max = Math.max(0L, b() - j);
        }
        return max / 1000.0d;
    }

    public final void e(boolean z) {
        Iterator it = this.d.entrySet().iterator();
        while (it.hasNext()) {
            f11 f11Var = (f11) ((Map.Entry) it.next()).getValue();
            d11 d11Var = f11Var.c;
            if (d11Var != null) {
                d11Var.cancel();
                f11Var.c = null;
                f11Var.e++;
                this.v--;
            }
            d(f11Var.d);
            f11Var.d = null;
            Iterator it2 = f11Var.k.values().iterator();
            while (it2.hasNext()) {
                g((n11) it2.next());
            }
            if (z || !f11Var.a()) {
                it.remove();
            }
        }
        this.e = b();
    }

    public final void f(k11 k11Var) {
        d11 d11Var = k11Var.e;
        if (d11Var != null) {
            d11Var.cancel();
            k11Var.e = null;
            this.v--;
        }
        k11Var.g++;
        d(k11Var.f);
        k11Var.f = null;
    }

    public final void g(n11 n11Var) {
        d11 d11Var = n11Var.d;
        if (d11Var != null) {
            d11Var.cancel();
            n11Var.d = null;
            this.v--;
        }
        n11Var.f++;
        d(n11Var.e);
        n11Var.e = null;
    }

    public final int[] h() {
        int[] iArr;
        int i;
        int i2;
        int intValue;
        long j;
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iArr2[i4] = ((m11) arrayList.get(i4)).b;
        }
        s84 s84Var = this.z[this.y ? 1 : 0];
        if (!o(s84Var) || size == 0) {
            return iArr2;
        }
        Integer[] numArr = new Integer[size];
        for (int i5 = 0; i5 < size; i5++) {
            numArr[i5] = Integer.valueOf(i5);
        }
        Arrays.sort(numArr, new b11(this, (byte) 0));
        double a = s84Var.a();
        double b = s84Var.b() / 1000.0d;
        double t = ((this.g >= 0 || this.f < 0) ? 0L : t()) / 1000.0d;
        int i6 = 0;
        while (true) {
            HashMap hashMap = this.J;
            if (i6 >= 2) {
                int[] iArr3 = iArr2;
                int i7 = i3;
                int[] iArr4 = new int[size];
                long j2 = 0;
                long j3 = 0;
                while (i3 < size) {
                    m11 m11Var = (m11) arrayList.get(i3);
                    m11Var.getClass();
                    iArr4[i3] = i7;
                    int i8 = i7;
                    j2 += s(i8);
                    Integer num = (Integer) hashMap.get(m11Var.a);
                    j3 = s(num != null ? num.intValue() : m11Var.b) + j3;
                    i3++;
                    i7 = i8;
                }
                int i9 = i7;
                if (j2 < j3) {
                    return iArr4;
                }
                for (int i10 = i9; i10 < size; i10++) {
                    Integer num2 = (Integer) hashMap.get(((m11) arrayList.get(i10)).a);
                    iArr3[i10] = num2 != null ? num2.intValue() : ((m11) arrayList.get(i10)).b;
                }
                return iArr3;
            }
            double d = i6 == 0 ? t : t + 1.0d;
            int[] iArr5 = (int[]) iArr2.clone();
            while (true) {
                iArr = iArr2;
                int i11 = i3;
                i = i11;
                i2 = i6;
                long j4 = 100000;
                while (i11 < iArr5.length) {
                    long s = s(iArr5[i11]) + j4;
                    Integer num3 = (Integer) hashMap.get(((m11) arrayList.get(i11)).a);
                    if (num3 != null) {
                        j = s;
                        if (iArr5[i11] > num3.intValue()) {
                            i = 1;
                        }
                    } else {
                        j = s;
                    }
                    i11++;
                    j4 = j;
                }
                double d2 = j4;
                if (d2 <= (i != 0 ? 0.7d : 0.95d) * a && ((d2 * 1.0d) / a) + b <= d) {
                    return iArr5;
                }
                for (int i12 = i; i12 < size; i12++) {
                    intValue = numArr[i12].intValue();
                    int i13 = iArr5[intValue];
                    ((m11) arrayList.get(intValue)).getClass();
                    if (i13 > 0) {
                        break;
                    }
                }
                iArr5[intValue] = iArr5[intValue] - 1;
                i3 = i;
                i6 = i2;
                iArr2 = iArr;
            }
            i6 = i2 + 1;
            i3 = i;
            iArr2 = iArr;
        }
    }

    public final void i(f11 f11Var, long j) {
        boolean a = f11Var.a();
        LinkedHashMap linkedHashMap = f11Var.k;
        if (a) {
            if (linkedHashMap.isEmpty() && f11Var.j == 0) {
                this.w = j;
                j();
                w();
                return;
            }
            s84 k = k();
            long j2 = f11Var.f;
            boolean z = f11Var.g;
            for (n11 n11Var : linkedHashMap.values()) {
                long j3 = n11Var.g;
                if (j3 < j2) {
                    z = n11Var.h;
                    j2 = j3;
                }
            }
            double max = j - Math.max(j2, this.w);
            if (z) {
                max -= k.b();
            }
            k.c(max, f11Var.l);
            this.w = j;
            j();
            w();
        }
    }

    public final void j() {
        boolean z = this.F;
        e11 e11Var = this.a;
        if (!z) {
            if (this.g >= 0) {
                long b = b();
                long j = this.g;
                if (b - j >= 2000) {
                    this.g = -1L;
                    this.h = false;
                    e11Var.a("player starts at " + j);
                    this.u = true;
                    e11Var.d(j);
                    this.f = m(j);
                    n();
                    return;
                }
                return;
            }
            long j2 = this.f;
            if (j2 >= 0) {
                if (this.h) {
                    long j3 = this.p;
                    if (j3 >= 0) {
                        j2 = j3;
                    }
                    if (b() - j2 < 2000) {
                        return;
                    }
                    e11Var.a("resume buffer loaded ahead of " + j2);
                    this.h = false;
                    this.u = true;
                }
                n();
                return;
            }
            return;
        }
        long j4 = this.g;
        TreeMap treeMap = this.d;
        if (j4 >= 0) {
            long m = m(j4);
            f11 f11Var = (f11) treeMap.get(Long.valueOf(m));
            if (f11Var == null || !f11Var.a()) {
                return;
            }
            this.N = (int) (this.g - m);
            this.f = m;
            this.g = -1L;
        }
        if (this.f >= 0) {
            while (true) {
                f11 f11Var2 = (f11) treeMap.get(Long.valueOf(this.f));
                if (f11Var2 == null) {
                    break;
                }
                LinkedHashMap linkedHashMap = f11Var2.k;
                if (!f11Var2.a()) {
                    break;
                }
                treeMap.remove(Long.valueOf(this.f));
                this.f += 1000;
                l11 l11Var = new l11(f11Var2.a, 0, f11Var2.h, f11Var2.i, linkedHashMap.isEmpty() ? f11Var2.j : 1000);
                for (n11 n11Var : linkedHashMap.values()) {
                    String str = n11Var.a;
                    l11Var.f.add(new o11(str, n11Var.b, n11Var.c, n11Var.i, n11Var.j));
                    Integer num = (Integer) this.K.put(str, Integer.valueOf(n11Var.c));
                    if (num == null || num.intValue() != n11Var.c) {
                        e11Var.a("video " + str + " quality " + num + " -> " + n11Var.c + " at " + f11Var2.a);
                    }
                }
                e11Var.c(l11Var);
                this.G.addLast(l11Var);
            }
            u();
        }
    }

    public final s84 k() {
        boolean z = this.y;
        s84[] s84VarArr = this.z;
        s84 s84Var = s84VarArr[z ? 1 : 0];
        if (s84Var != null) {
            return s84Var;
        }
        s84 s84Var2 = new s84(500000.0d);
        s84VarArr[z ? 1 : 0] = s84Var2;
        return s84Var2;
    }

    public final m11 l(String str) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m11 m11Var = (m11) obj;
            if (m11Var.a.equals(str)) {
                return m11Var;
            }
        }
        return null;
    }

    public final void n() {
        while (true) {
            Long valueOf = Long.valueOf(this.f);
            TreeMap treeMap = this.d;
            f11 f11Var = (f11) treeMap.get(valueOf);
            if (f11Var == null || f11Var.h == null) {
                return;
            }
            treeMap.remove(Long.valueOf(this.f));
            this.f += 1000;
            this.a.c(new l11(f11Var.a, f11Var.b, f11Var.h, f11Var.i, f11Var.j));
        }
    }

    public final boolean o(s84 s84Var) {
        if (s84Var != null) {
            return s84Var.c.c >= 0.001d || this.A[this.y ? 1 : 0];
        }
        return false;
    }

    public final void p(f11 f11Var) {
        f11Var.d = null;
        e11 e11Var = this.a;
        f11Var.f = e11Var.h();
        int i = this.v;
        f11Var.g = i == 0;
        this.v = i + 1;
        int i2 = this.b;
        int i3 = f11Var.e + 1;
        f11Var.e = i3;
        long j = f11Var.a;
        i11 i11Var = this.F ? new i11(j, 0, 0) : new i11(j, 1, f11Var.b);
        f11Var.c = new pn0((byte) 14);
        oi i4 = e11Var.i(i11Var, new w01(this, i2, f11Var, i3, (byte) 0));
        if (f11Var.e != i3 || f11Var.c == null) {
            return;
        }
        f11Var.c = i4;
    }

    public final void q(k11 k11Var) {
        k11Var.f = null;
        e11 e11Var = this.a;
        k11Var.h = e11Var.h();
        int i = this.v;
        k11Var.i = i == 0;
        this.v = i + 1;
        int i2 = this.b;
        int i3 = k11Var.g + 1;
        k11Var.g = i3;
        k11Var.e = new pn0((byte) 14);
        oi i4 = e11Var.i(new i11(k11Var.a.a, k11Var.c, k11Var.d), new w01(this, i2, k11Var, i3, (byte) 1));
        if (k11Var.g != i3 || k11Var.e == null) {
            return;
        }
        k11Var.e = i4;
    }

    public final void r(final f11 f11Var, final n11 n11Var) {
        n11Var.e = null;
        e11 e11Var = this.a;
        n11Var.g = e11Var.h();
        int i = this.v;
        n11Var.h = i == 0;
        this.v = i + 1;
        final int i2 = this.b;
        final int i3 = n11Var.f + 1;
        n11Var.f = i3;
        n11Var.d = new pn0((byte) 14);
        oi i4 = e11Var.i(new i11(f11Var.a, n11Var.b, n11Var.c), new h11() { // from class: c11
            @Override // h11
            public final void b(g11 g11Var) {
                p11 p11Var = p11.this;
                p11Var.a.j(new a11(p11Var, i2, n11Var, i3, f11Var, g11Var), 0L);
            }
        });
        if (n11Var.f != i3 || n11Var.d == null) {
            return;
        }
        n11Var.d = i4;
    }

    public final long s(int i) {
        int i2 = this.C[i];
        if (i2 == 0) {
            return Q[i];
        }
        long j = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j += this.B[i][i3];
        }
        return j / i2;
    }

    public final long t() {
        long D = D();
        j11 j11Var = this.L;
        if (j11Var == null || !this.M) {
            return D;
        }
        return Math.max(0L, (Math.max(1000 - j11Var.c, 0L) + j11Var.b) - this.a.h()) + D;
    }

    public final void u() {
        long j;
        if (this.c != 4) {
            d(this.O);
            this.O = null;
            e11 e11Var = this.a;
            long h = e11Var.h();
            boolean z = this.M;
            ArrayDeque arrayDeque = this.G;
            if (z) {
                j = h;
            } else {
                long j2 = this.L == null ? 1000L : 2000L;
                if (arrayDeque.isEmpty() || D() < j2) {
                    return;
                }
                int i = this.L == null ? this.N : 0;
                l11 l11Var = (l11) arrayDeque.pollFirst();
                this.L = new j11(l11Var, h, i);
                e11Var.g(l11Var.a, i, h);
                j = h;
                this.M = true;
                if (!this.t) {
                    this.t = true;
                    B();
                }
            }
            long j3 = this.L.b;
            if (j3 > j) {
                this.O = e11Var.j(new y01(this, (byte) 1), j3 - j);
                return;
            }
            long max = Math.max(1000 - r1.c, 0L) + j3;
            if (!arrayDeque.isEmpty()) {
                long min = Math.min(this.L.b + Math.max(r1.d - r1.c, 0), max);
                if (min < max && (arrayDeque.size() - 1) * 1000 < 1000) {
                    min = max;
                }
                long max2 = Math.max(min, j);
                if (max2 <= max) {
                    l11 l11Var2 = (l11) arrayDeque.pollFirst();
                    this.L = new j11(l11Var2, max2, 0);
                    e11Var.g(l11Var2.a, 0, max2);
                    this.O = e11Var.j(new y01(this, (byte) 2), max2 - j);
                    return;
                }
            }
            if (j < max) {
                this.O = e11Var.j(new y01(this, (byte) 3), max - j);
                return;
            }
            this.M = false;
            this.i++;
            e11Var.a("stall after " + this.L.a + ", buffered to " + this.f);
            u();
        }
    }

    public final void v(f11 f11Var, HashMap hashMap) {
        if (hashMap != null) {
            ArrayList arrayList = this.H;
            if (arrayList.isEmpty()) {
                return;
            }
            int[] h = h();
            for (int i = 0; i < arrayList.size(); i++) {
                String str = ((m11) arrayList.get(i)).a;
                Integer num = (Integer) hashMap.get(str);
                LinkedHashMap linkedHashMap = f11Var.k;
                n11 n11Var = (n11) linkedHashMap.get(str);
                if (num == null) {
                    if (n11Var != null) {
                        g(n11Var);
                        linkedHashMap.remove(str);
                    }
                } else if (n11Var == null) {
                    n11 n11Var2 = new n11(str, num.intValue(), h[i]);
                    linkedHashMap.put(str, n11Var2);
                    r(f11Var, n11Var2);
                } else if (n11Var.b != num.intValue()) {
                    g(n11Var);
                    n11Var.b = num.intValue();
                    n11Var.i = null;
                    r(f11Var, n11Var);
                }
            }
        }
    }

    public final void w() {
        e11 e11Var;
        long j;
        long j2;
        long j3;
        int i;
        int i2;
        int i3 = 2;
        if (this.c != 2) {
            return;
        }
        d(this.l);
        this.l = null;
        while (true) {
            TreeMap treeMap = this.d;
            Iterator it = treeMap.values().iterator();
            int i4 = 0;
            while (it.hasNext()) {
                if (!((f11) it.next()).a()) {
                    i4++;
                }
            }
            if (i4 >= i3) {
                return;
            }
            e11 e11Var2 = this.a;
            boolean z = this.F;
            if (!z || this.g >= 0 || this.f < 0) {
                long j4 = this.e;
                if (z) {
                    j2 = this.g;
                    if (j2 >= 0) {
                        e11Var = e11Var2;
                        j = 1000;
                    } else {
                        long h = e11Var2.h();
                        j11 j11Var = this.L;
                        if (j11Var == null || !this.M) {
                            e11Var = e11Var2;
                            j = 1000;
                        } else {
                            j = 1000;
                            long j5 = j11Var.b;
                            if (j5 <= h) {
                                long j6 = j11Var.a;
                                e11Var = e11Var2;
                                long j7 = j11Var.c;
                                j2 = Math.min(h - j5, 1000 - j7) + j6 + j7;
                            } else {
                                e11Var = e11Var2;
                            }
                        }
                        ArrayDeque arrayDeque = this.G;
                        j2 = !arrayDeque.isEmpty() ? ((l11) arrayDeque.peekFirst()).a : Math.max(this.f, 0L);
                    }
                } else {
                    e11Var = e11Var2;
                    j = 1000;
                    j2 = this.g;
                    if (j2 < 0) {
                        j2 = this.p;
                        if (j2 < 0) {
                            j2 = Math.max(this.f, 0L);
                        }
                    }
                }
                j3 = j4 - j2;
            } else {
                j3 = (this.e - this.f) + t();
                e11Var = e11Var2;
                j = 1000;
            }
            if (j3 >= 30000) {
                return;
            }
            long h2 = (e11Var.h() - this.k) + this.j;
            long j8 = this.e;
            long j9 = j8 + j;
            if (j9 > h2) {
                this.l = e11Var.j(new y01(this, (byte) 5), j9 - h2);
                return;
            }
            e11 e11Var3 = e11Var;
            f11 f11Var = new f11(j8);
            treeMap.put(Long.valueOf(f11Var.a), f11Var);
            this.e += j;
            if (z) {
                i2 = 0;
            } else {
                s84 s84Var = this.z[this.y ? 1 : 0];
                if (o(s84Var)) {
                    double a = s84Var.a();
                    double b = s84Var.b() / 1000.0d;
                    double c = c();
                    int i5 = 0;
                    while (true) {
                        i = 1;
                        if (i5 < 2) {
                            double d = 1.0d;
                            double d2 = i5 == 0 ? c : c + 1.0d;
                            int i6 = this.E;
                            while (i6 >= 1) {
                                double d3 = d;
                                long s = s(i6);
                                int i7 = this.x;
                                double d4 = s;
                                if (d4 <= ((i7 < 0 || i6 <= i7) ? 0.95d : 0.7d) * a && ((d4 * d3) / a) + b <= d2) {
                                    i = i6;
                                    break;
                                } else {
                                    i6--;
                                    d = d3;
                                }
                            }
                            i5++;
                        } else {
                            int i8 = this.x;
                            int i9 = this.E;
                            if (i8 >= 0) {
                                i9 = Math.min(i8, i9);
                            }
                            if (s(1) >= s(i9)) {
                                i = i9;
                            }
                        }
                    }
                } else {
                    i = this.E;
                }
                i2 = i;
            }
            f11Var.b = i2;
            e11Var3.h();
            p(f11Var);
            if (z) {
                v(f11Var, this.I);
            }
            i3 = 2;
        }
    }

    public final void x(int i, int i2) {
        long[] jArr = this.B[i];
        int[] iArr = this.D;
        int i3 = iArr[i];
        jArr[i3] = ((i2 << 3) * 1000) / 1000;
        iArr[i] = (i3 + 1) % 10;
        int[] iArr2 = this.C;
        iArr2[i] = Math.min(iArr2[i] + 1, 10);
    }

    public final void y() {
        this.c = (byte) 1;
        this.a.e(new v01(this, this.b, (byte) 1));
    }

    public final void z(long j) {
        e(false);
        d(this.l);
        this.l = null;
        if (j <= 0) {
            y();
            return;
        }
        this.j = j;
        e11 e11Var = this.a;
        this.k = e11Var.h();
        long min = Math.min(Math.max(j - 30000, j - (Math.min(this.i * 1000, 1000L) + 3000)), j - 1000);
        if (this.f < 0) {
            this.g = min;
            this.e = m(min);
        } else {
            long m = m(min);
            long b = b();
            if (m > b) {
                e(true);
                ArrayList arrayList = this.P;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    f((k11) obj);
                }
                arrayList.clear();
                this.h = false;
                this.f = m;
                this.e = m;
            } else {
                this.e = b;
            }
        }
        StringBuilder o = nu8.o(j, "listener resync at server time ", ", fetching from ");
        o.append(this.e);
        e11Var.a(o.toString());
        w();
    }
}
