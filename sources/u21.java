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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class u21 {
    public static final long[] Q = {300000, 1000000, 3300000};
    public final boolean F;
    public HashMap I;
    public o21 L;
    public boolean M;
    public int N;
    public i21 O;
    public final j21 a;
    public int b;
    public long e;
    public boolean h;
    public int i;
    public long j;
    public long k;
    public i21 l;
    public i21 m;
    public i21 n;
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
    public final lc4[] z = new lc4[2];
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

    public u21(j21 j21Var, boolean z) {
        this.a = j21Var;
        this.F = z;
    }

    public static void d(i21 i21Var) {
        if (i21Var != null) {
            i21Var.cancel();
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
        this.n = this.a.j(new d21(this, (byte) 4), 100L);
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
            f((p21) obj);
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
        j21 j21Var = this.a;
        long h = (j <= 0 || this.p < 0) ? -1L : ((j21Var.h() - this.k) + this.j) - this.p;
        float f = 1.0f;
        if (!this.F && this.c == 2 && this.q && !this.h && this.g < 0 && h >= 0 && this.f - this.p > 1000) {
            if (h - (Math.min(this.i * 1000, 1000L) + 3000) > (this.r > 1.0f ? 100L : 500L)) {
                if (j21Var.h() - this.k > 10000) {
                    if (!this.s) {
                        this.s = true;
                        j21Var.e(new a21(this, this.b, (byte) 0));
                    }
                    f = this.r;
                } else {
                    f = 1.05f;
                }
            }
        }
        if (f != this.r) {
            this.r = f;
            j21Var.a("playback rate " + f + ", latency " + h + " ms, target " + (Math.min(this.i * 1000, 1000L) + 3000) + " ms");
            j21Var.b(f);
        }
    }

    public final int a(lc4 lc4Var, long j, long j2, int i, int i2, long j3) {
        double b = lc4Var.b();
        double max = j - Math.max(j2, this.w);
        if (max <= Math.max(b, 500.0d)) {
            return -1;
        }
        double c = c();
        double a = lc4Var.a();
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
        if (lc4Var.a() * 0.7d > s2) {
            this.z[this.y ? 1 : 0] = new lc4(s2);
            this.A[this.y ? 1 : 0] = true;
        }
        this.a.a("abandon " + j3 + " q" + i + " -> q" + i3 + ", loading " + ((long) max) + " ms, buffer " + String.format("%.2f", Double.valueOf(c)) + " s");
        return i3;
    }

    public final long b() {
        long j = this.g;
        long m = j >= 0 ? m(j) : Math.max(this.f, 0L);
        while (true) {
            k21 k21Var = (k21) this.d.get(Long.valueOf(m));
            if (k21Var == null || !k21Var.a()) {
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
            k21 k21Var = (k21) ((Map.Entry) it.next()).getValue();
            i21 i21Var = k21Var.c;
            if (i21Var != null) {
                i21Var.cancel();
                k21Var.c = null;
                k21Var.e++;
                this.v--;
            }
            d(k21Var.d);
            k21Var.d = null;
            Iterator it2 = k21Var.k.values().iterator();
            while (it2.hasNext()) {
                g((s21) it2.next());
            }
            if (z || !k21Var.a()) {
                it.remove();
            }
        }
        this.e = b();
    }

    public final void f(p21 p21Var) {
        i21 i21Var = p21Var.e;
        if (i21Var != null) {
            i21Var.cancel();
            p21Var.e = null;
            this.v--;
        }
        p21Var.g++;
        d(p21Var.f);
        p21Var.f = null;
    }

    public final void g(s21 s21Var) {
        i21 i21Var = s21Var.d;
        if (i21Var != null) {
            i21Var.cancel();
            s21Var.d = null;
            this.v--;
        }
        s21Var.f++;
        d(s21Var.e);
        s21Var.e = null;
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
            iArr2[i4] = ((r21) arrayList.get(i4)).b;
        }
        lc4 lc4Var = this.z[this.y ? 1 : 0];
        if (!o(lc4Var) || size == 0) {
            return iArr2;
        }
        Integer[] numArr = new Integer[size];
        for (int i5 = 0; i5 < size; i5++) {
            numArr[i5] = Integer.valueOf(i5);
        }
        Arrays.sort(numArr, new g21(this, (byte) 0));
        double a = lc4Var.a();
        double b = lc4Var.b() / 1000.0d;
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
                    r21 r21Var = (r21) arrayList.get(i3);
                    r21Var.getClass();
                    iArr4[i3] = i7;
                    int i8 = i7;
                    j2 += s(i8);
                    Integer num = (Integer) hashMap.get(r21Var.a);
                    j3 = s(num != null ? num.intValue() : r21Var.b) + j3;
                    i3++;
                    i7 = i8;
                }
                int i9 = i7;
                if (j2 < j3) {
                    return iArr4;
                }
                for (int i10 = i9; i10 < size; i10++) {
                    Integer num2 = (Integer) hashMap.get(((r21) arrayList.get(i10)).a);
                    iArr3[i10] = num2 != null ? num2.intValue() : ((r21) arrayList.get(i10)).b;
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
                    Integer num3 = (Integer) hashMap.get(((r21) arrayList.get(i11)).a);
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
                    ((r21) arrayList.get(intValue)).getClass();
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

    public final void i(k21 k21Var, long j) {
        boolean a = k21Var.a();
        LinkedHashMap linkedHashMap = k21Var.k;
        if (a) {
            if (linkedHashMap.isEmpty() && k21Var.j == 0) {
                this.w = j;
                j();
                w();
                return;
            }
            lc4 k = k();
            long j2 = k21Var.f;
            boolean z = k21Var.g;
            for (s21 s21Var : linkedHashMap.values()) {
                long j3 = s21Var.g;
                if (j3 < j2) {
                    z = s21Var.h;
                    j2 = j3;
                }
            }
            double max = j - Math.max(j2, this.w);
            if (z) {
                max -= k.b();
            }
            k.c(max, k21Var.l);
            this.w = j;
            j();
            w();
        }
    }

    public final void j() {
        boolean z = this.F;
        j21 j21Var = this.a;
        if (!z) {
            if (this.g >= 0) {
                long b = b();
                long j = this.g;
                if (b - j >= 2000) {
                    this.g = -1L;
                    this.h = false;
                    j21Var.a("player starts at " + j);
                    this.u = true;
                    j21Var.d(j);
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
                    j21Var.a("resume buffer loaded ahead of " + j2);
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
            k21 k21Var = (k21) treeMap.get(Long.valueOf(m));
            if (k21Var == null || !k21Var.a()) {
                return;
            }
            this.N = (int) (this.g - m);
            this.f = m;
            this.g = -1L;
        }
        if (this.f >= 0) {
            while (true) {
                k21 k21Var2 = (k21) treeMap.get(Long.valueOf(this.f));
                if (k21Var2 == null) {
                    break;
                }
                LinkedHashMap linkedHashMap = k21Var2.k;
                if (!k21Var2.a()) {
                    break;
                }
                treeMap.remove(Long.valueOf(this.f));
                this.f += 1000;
                q21 q21Var = new q21(k21Var2.a, 0, k21Var2.h, k21Var2.i, linkedHashMap.isEmpty() ? k21Var2.j : 1000);
                for (s21 s21Var : linkedHashMap.values()) {
                    String str = s21Var.a;
                    q21Var.f.add(new t21(str, s21Var.b, s21Var.c, s21Var.i, s21Var.j));
                    Integer num = (Integer) this.K.put(str, Integer.valueOf(s21Var.c));
                    if (num == null || num.intValue() != s21Var.c) {
                        j21Var.a("video " + str + " quality " + num + " -> " + s21Var.c + " at " + k21Var2.a);
                    }
                }
                j21Var.c(q21Var);
                this.G.addLast(q21Var);
            }
            u();
        }
    }

    public final lc4 k() {
        boolean z = this.y;
        lc4[] lc4VarArr = this.z;
        lc4 lc4Var = lc4VarArr[z ? 1 : 0];
        if (lc4Var != null) {
            return lc4Var;
        }
        lc4 lc4Var2 = new lc4(500000.0d);
        lc4VarArr[z ? 1 : 0] = lc4Var2;
        return lc4Var2;
    }

    public final r21 l(String str) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            r21 r21Var = (r21) obj;
            if (r21Var.a.equals(str)) {
                return r21Var;
            }
        }
        return null;
    }

    public final void n() {
        while (true) {
            Long valueOf = Long.valueOf(this.f);
            TreeMap treeMap = this.d;
            k21 k21Var = (k21) treeMap.get(valueOf);
            if (k21Var == null || k21Var.h == null) {
                return;
            }
            treeMap.remove(Long.valueOf(this.f));
            this.f += 1000;
            this.a.c(new q21(k21Var.a, k21Var.b, k21Var.h, k21Var.i, k21Var.j));
        }
    }

    public final boolean o(lc4 lc4Var) {
        if (lc4Var != null) {
            return lc4Var.c.c >= 0.001d || this.A[this.y ? 1 : 0];
        }
        return false;
    }

    public final void p(k21 k21Var) {
        k21Var.d = null;
        j21 j21Var = this.a;
        k21Var.f = j21Var.h();
        int i = this.v;
        k21Var.g = i == 0;
        this.v = i + 1;
        int i2 = this.b;
        int i3 = k21Var.e + 1;
        k21Var.e = i3;
        long j = k21Var.a;
        n21 n21Var = this.F ? new n21(j, 0, 0) : new n21(j, 1, k21Var.b);
        k21Var.c = new oo0((byte) 14);
        ri i4 = j21Var.i(n21Var, new b21(this, i2, k21Var, i3, (byte) 0));
        if (k21Var.e != i3 || k21Var.c == null) {
            return;
        }
        k21Var.c = i4;
    }

    public final void q(p21 p21Var) {
        p21Var.f = null;
        j21 j21Var = this.a;
        p21Var.h = j21Var.h();
        int i = this.v;
        p21Var.i = i == 0;
        this.v = i + 1;
        int i2 = this.b;
        int i3 = p21Var.g + 1;
        p21Var.g = i3;
        p21Var.e = new oo0((byte) 14);
        ri i4 = j21Var.i(new n21(p21Var.a.a, p21Var.c, p21Var.d), new b21(this, i2, p21Var, i3, (byte) 1));
        if (p21Var.g != i3 || p21Var.e == null) {
            return;
        }
        p21Var.e = i4;
    }

    public final void r(final k21 k21Var, final s21 s21Var) {
        s21Var.e = null;
        j21 j21Var = this.a;
        s21Var.g = j21Var.h();
        int i = this.v;
        s21Var.h = i == 0;
        this.v = i + 1;
        final int i2 = this.b;
        final int i3 = s21Var.f + 1;
        s21Var.f = i3;
        s21Var.d = new oo0((byte) 14);
        ri i4 = j21Var.i(new n21(k21Var.a, s21Var.b, s21Var.c), new m21() { // from class: h21
            @Override // m21
            public final void b(l21 l21Var) {
                u21 u21Var = u21.this;
                u21Var.a.j(new f21(u21Var, i2, s21Var, i3, k21Var, l21Var), 0L);
            }
        });
        if (s21Var.f != i3 || s21Var.d == null) {
            return;
        }
        s21Var.d = i4;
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
        o21 o21Var = this.L;
        if (o21Var == null || !this.M) {
            return D;
        }
        return Math.max(0L, (Math.max(1000 - o21Var.c, 0L) + o21Var.b) - this.a.h()) + D;
    }

    public final void u() {
        long j;
        if (this.c != 4) {
            d(this.O);
            this.O = null;
            j21 j21Var = this.a;
            long h = j21Var.h();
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
                q21 q21Var = (q21) arrayDeque.pollFirst();
                this.L = new o21(q21Var, h, i);
                j21Var.g(q21Var.a, i, h);
                j = h;
                this.M = true;
                if (!this.t) {
                    this.t = true;
                    B();
                }
            }
            long j3 = this.L.b;
            if (j3 > j) {
                this.O = j21Var.j(new d21(this, (byte) 1), j3 - j);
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
                    q21 q21Var2 = (q21) arrayDeque.pollFirst();
                    this.L = new o21(q21Var2, max2, 0);
                    j21Var.g(q21Var2.a, 0, max2);
                    this.O = j21Var.j(new d21(this, (byte) 2), max2 - j);
                    return;
                }
            }
            if (j < max) {
                this.O = j21Var.j(new d21(this, (byte) 3), max - j);
                return;
            }
            this.M = false;
            this.i++;
            j21Var.a("stall after " + this.L.a + ", buffered to " + this.f);
            u();
        }
    }

    public final void v(k21 k21Var, HashMap hashMap) {
        if (hashMap != null) {
            ArrayList arrayList = this.H;
            if (arrayList.isEmpty()) {
                return;
            }
            int[] h = h();
            for (int i = 0; i < arrayList.size(); i++) {
                String str = ((r21) arrayList.get(i)).a;
                Integer num = (Integer) hashMap.get(str);
                LinkedHashMap linkedHashMap = k21Var.k;
                s21 s21Var = (s21) linkedHashMap.get(str);
                if (num == null) {
                    if (s21Var != null) {
                        g(s21Var);
                        linkedHashMap.remove(str);
                    }
                } else if (s21Var == null) {
                    s21 s21Var2 = new s21(str, num.intValue(), h[i]);
                    linkedHashMap.put(str, s21Var2);
                    r(k21Var, s21Var2);
                } else if (s21Var.b != num.intValue()) {
                    g(s21Var);
                    s21Var.b = num.intValue();
                    s21Var.i = null;
                    r(k21Var, s21Var);
                }
            }
        }
    }

    public final void w() {
        j21 j21Var;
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
                if (!((k21) it.next()).a()) {
                    i4++;
                }
            }
            if (i4 >= i3) {
                return;
            }
            j21 j21Var2 = this.a;
            boolean z = this.F;
            if (!z || this.g >= 0 || this.f < 0) {
                long j4 = this.e;
                if (z) {
                    j2 = this.g;
                    if (j2 >= 0) {
                        j21Var = j21Var2;
                        j = 1000;
                    } else {
                        long h = j21Var2.h();
                        o21 o21Var = this.L;
                        if (o21Var == null || !this.M) {
                            j21Var = j21Var2;
                            j = 1000;
                        } else {
                            j = 1000;
                            long j5 = o21Var.b;
                            if (j5 <= h) {
                                long j6 = o21Var.a;
                                j21Var = j21Var2;
                                long j7 = o21Var.c;
                                j2 = Math.min(h - j5, 1000 - j7) + j6 + j7;
                            } else {
                                j21Var = j21Var2;
                            }
                        }
                        ArrayDeque arrayDeque = this.G;
                        j2 = !arrayDeque.isEmpty() ? ((q21) arrayDeque.peekFirst()).a : Math.max(this.f, 0L);
                    }
                } else {
                    j21Var = j21Var2;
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
                j21Var = j21Var2;
                j = 1000;
            }
            if (j3 >= 30000) {
                return;
            }
            long h2 = (j21Var.h() - this.k) + this.j;
            long j8 = this.e;
            long j9 = j8 + j;
            if (j9 > h2) {
                this.l = j21Var.j(new d21(this, (byte) 5), j9 - h2);
                return;
            }
            j21 j21Var3 = j21Var;
            k21 k21Var = new k21(j8);
            treeMap.put(Long.valueOf(k21Var.a), k21Var);
            this.e += j;
            if (z) {
                i2 = 0;
            } else {
                lc4 lc4Var = this.z[this.y ? 1 : 0];
                if (o(lc4Var)) {
                    double a = lc4Var.a();
                    double b = lc4Var.b() / 1000.0d;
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
            k21Var.b = i2;
            j21Var3.h();
            p(k21Var);
            if (z) {
                v(k21Var, this.I);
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
        this.a.e(new a21(this, this.b, (byte) 1));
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
        j21 j21Var = this.a;
        this.k = j21Var.h();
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
                    f((p21) obj);
                }
                arrayList.clear();
                this.h = false;
                this.f = m;
                this.e = m;
            } else {
                this.e = b;
            }
        }
        StringBuilder o = k09.o(j, "listener resync at server time ", ", fetching from ");
        o.append(this.e);
        j21Var.a(o.toString());
        w();
    }
}
