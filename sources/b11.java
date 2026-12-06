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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class b11 {
    public static final long[] Q = {300000, 1000000, 3300000};
    public final boolean F;
    public HashMap I;
    public v01 L;
    public boolean M;
    public int N;
    public p01 O;
    public final q01 a;
    public int b;
    public long e;
    public boolean h;
    public int i;
    public long j;
    public long k;
    public p01 l;
    public p01 m;
    public p01 n;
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
    public final q74[] z = new q74[2];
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

    public b11(q01 q01Var, boolean z) {
        this.a = q01Var;
        this.F = z;
    }

    public static void d(p01 p01Var) {
        if (p01Var != null) {
            p01Var.cancel();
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
        this.n = this.a.j(new k01(this, (byte) 4), 100L);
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
            f((w01) obj);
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
        q01 q01Var = this.a;
        long h = (j <= 0 || this.p < 0) ? -1L : ((q01Var.h() - this.k) + this.j) - this.p;
        float f = 1.0f;
        if (!this.F && this.c == 2 && this.q && !this.h && this.g < 0 && h >= 0 && this.f - this.p > 1000) {
            if (h - (Math.min(this.i * 1000, 1000L) + 3000) > (this.r > 1.0f ? 100L : 500L)) {
                if (q01Var.h() - this.k > 10000) {
                    if (!this.s) {
                        this.s = true;
                        q01Var.e(new h01(this, this.b, (byte) 0));
                    }
                    f = this.r;
                } else {
                    f = 1.05f;
                }
            }
        }
        if (f != this.r) {
            this.r = f;
            q01Var.a("playback rate " + f + ", latency " + h + " ms, target " + (Math.min(this.i * 1000, 1000L) + 3000) + " ms");
            q01Var.b(f);
        }
    }

    public final int a(q74 q74Var, long j, long j2, int i, int i2, long j3) {
        double b = q74Var.b();
        double max = j - Math.max(j2, this.w);
        if (max <= Math.max(b, 500.0d)) {
            return -1;
        }
        double c = c();
        double a = q74Var.a();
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
        if (q74Var.a() * 0.7d > s2) {
            this.z[this.y ? 1 : 0] = new q74(s2);
            this.A[this.y ? 1 : 0] = true;
        }
        this.a.a("abandon " + j3 + " q" + i + " -> q" + i3 + ", loading " + ((long) max) + " ms, buffer " + String.format("%.2f", Double.valueOf(c)) + " s");
        return i3;
    }

    public final long b() {
        long j = this.g;
        long m = j >= 0 ? m(j) : Math.max(this.f, 0L);
        while (true) {
            r01 r01Var = (r01) this.d.get(Long.valueOf(m));
            if (r01Var == null || !r01Var.a()) {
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
            r01 r01Var = (r01) ((Map.Entry) it.next()).getValue();
            p01 p01Var = r01Var.c;
            if (p01Var != null) {
                p01Var.cancel();
                r01Var.c = null;
                r01Var.e++;
                this.v--;
            }
            d(r01Var.d);
            r01Var.d = null;
            Iterator it2 = r01Var.k.values().iterator();
            while (it2.hasNext()) {
                g((z01) it2.next());
            }
            if (z || !r01Var.a()) {
                it.remove();
            }
        }
        this.e = b();
    }

    public final void f(w01 w01Var) {
        p01 p01Var = w01Var.e;
        if (p01Var != null) {
            p01Var.cancel();
            w01Var.e = null;
            this.v--;
        }
        w01Var.g++;
        d(w01Var.f);
        w01Var.f = null;
    }

    public final void g(z01 z01Var) {
        p01 p01Var = z01Var.d;
        if (p01Var != null) {
            p01Var.cancel();
            z01Var.d = null;
            this.v--;
        }
        z01Var.f++;
        d(z01Var.e);
        z01Var.e = null;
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
            iArr2[i4] = ((y01) arrayList.get(i4)).b;
        }
        q74 q74Var = this.z[this.y ? 1 : 0];
        if (!o(q74Var) || size == 0) {
            return iArr2;
        }
        Integer[] numArr = new Integer[size];
        for (int i5 = 0; i5 < size; i5++) {
            numArr[i5] = Integer.valueOf(i5);
        }
        Arrays.sort(numArr, new n01(this, (byte) 0));
        double a = q74Var.a();
        double b = q74Var.b() / 1000.0d;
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
                    y01 y01Var = (y01) arrayList.get(i3);
                    y01Var.getClass();
                    iArr4[i3] = i7;
                    int i8 = i7;
                    j2 += s(i8);
                    Integer num = (Integer) hashMap.get(y01Var.a);
                    j3 = s(num != null ? num.intValue() : y01Var.b) + j3;
                    i3++;
                    i7 = i8;
                }
                int i9 = i7;
                if (j2 < j3) {
                    return iArr4;
                }
                for (int i10 = i9; i10 < size; i10++) {
                    Integer num2 = (Integer) hashMap.get(((y01) arrayList.get(i10)).a);
                    iArr3[i10] = num2 != null ? num2.intValue() : ((y01) arrayList.get(i10)).b;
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
                    Integer num3 = (Integer) hashMap.get(((y01) arrayList.get(i11)).a);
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
                    ((y01) arrayList.get(intValue)).getClass();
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

    public final void i(r01 r01Var, long j) {
        boolean a = r01Var.a();
        LinkedHashMap linkedHashMap = r01Var.k;
        if (a) {
            if (linkedHashMap.isEmpty() && r01Var.j == 0) {
                this.w = j;
                j();
                w();
                return;
            }
            q74 k = k();
            long j2 = r01Var.f;
            boolean z = r01Var.g;
            for (z01 z01Var : linkedHashMap.values()) {
                long j3 = z01Var.g;
                if (j3 < j2) {
                    z = z01Var.h;
                    j2 = j3;
                }
            }
            double max = j - Math.max(j2, this.w);
            if (z) {
                max -= k.b();
            }
            k.c(max, r01Var.l);
            this.w = j;
            j();
            w();
        }
    }

    public final void j() {
        boolean z = this.F;
        q01 q01Var = this.a;
        if (!z) {
            if (this.g >= 0) {
                long b = b();
                long j = this.g;
                if (b - j >= 2000) {
                    this.g = -1L;
                    this.h = false;
                    q01Var.a("player starts at " + j);
                    this.u = true;
                    q01Var.d(j);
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
                    q01Var.a("resume buffer loaded ahead of " + j2);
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
            r01 r01Var = (r01) treeMap.get(Long.valueOf(m));
            if (r01Var == null || !r01Var.a()) {
                return;
            }
            this.N = (int) (this.g - m);
            this.f = m;
            this.g = -1L;
        }
        if (this.f >= 0) {
            while (true) {
                r01 r01Var2 = (r01) treeMap.get(Long.valueOf(this.f));
                if (r01Var2 == null) {
                    break;
                }
                LinkedHashMap linkedHashMap = r01Var2.k;
                if (!r01Var2.a()) {
                    break;
                }
                treeMap.remove(Long.valueOf(this.f));
                this.f += 1000;
                x01 x01Var = new x01(r01Var2.a, 0, r01Var2.h, r01Var2.i, linkedHashMap.isEmpty() ? r01Var2.j : 1000);
                for (z01 z01Var : linkedHashMap.values()) {
                    String str = z01Var.a;
                    x01Var.f.add(new a11(str, z01Var.b, z01Var.c, z01Var.i, z01Var.j));
                    Integer num = (Integer) this.K.put(str, Integer.valueOf(z01Var.c));
                    if (num == null || num.intValue() != z01Var.c) {
                        q01Var.a("video " + str + " quality " + num + " -> " + z01Var.c + " at " + r01Var2.a);
                    }
                }
                q01Var.c(x01Var);
                this.G.addLast(x01Var);
            }
            u();
        }
    }

    public final q74 k() {
        boolean z = this.y;
        q74[] q74VarArr = this.z;
        q74 q74Var = q74VarArr[z ? 1 : 0];
        if (q74Var != null) {
            return q74Var;
        }
        q74 q74Var2 = new q74(500000.0d);
        q74VarArr[z ? 1 : 0] = q74Var2;
        return q74Var2;
    }

    public final y01 l(String str) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            y01 y01Var = (y01) obj;
            if (y01Var.a.equals(str)) {
                return y01Var;
            }
        }
        return null;
    }

    public final void n() {
        while (true) {
            Long valueOf = Long.valueOf(this.f);
            TreeMap treeMap = this.d;
            r01 r01Var = (r01) treeMap.get(valueOf);
            if (r01Var == null || r01Var.h == null) {
                return;
            }
            treeMap.remove(Long.valueOf(this.f));
            this.f += 1000;
            this.a.c(new x01(r01Var.a, r01Var.b, r01Var.h, r01Var.i, r01Var.j));
        }
    }

    public final boolean o(q74 q74Var) {
        if (q74Var != null) {
            return q74Var.c.c >= 0.001d || this.A[this.y ? 1 : 0];
        }
        return false;
    }

    public final void p(r01 r01Var) {
        r01Var.d = null;
        q01 q01Var = this.a;
        r01Var.f = q01Var.h();
        int i = this.v;
        r01Var.g = i == 0;
        this.v = i + 1;
        int i2 = this.b;
        int i3 = r01Var.e + 1;
        r01Var.e = i3;
        long j = r01Var.a;
        u01 u01Var = this.F ? new u01(j, 0, 0) : new u01(j, 1, r01Var.b);
        r01Var.c = new un0((byte) 12);
        kh i4 = q01Var.i(u01Var, new i01(this, i2, r01Var, i3, (byte) 0));
        if (r01Var.e != i3 || r01Var.c == null) {
            return;
        }
        r01Var.c = i4;
    }

    public final void q(w01 w01Var) {
        w01Var.f = null;
        q01 q01Var = this.a;
        w01Var.h = q01Var.h();
        int i = this.v;
        w01Var.i = i == 0;
        this.v = i + 1;
        int i2 = this.b;
        int i3 = w01Var.g + 1;
        w01Var.g = i3;
        w01Var.e = new un0((byte) 12);
        kh i4 = q01Var.i(new u01(w01Var.a.a, w01Var.c, w01Var.d), new i01(this, i2, w01Var, i3, (byte) 1));
        if (w01Var.g != i3 || w01Var.e == null) {
            return;
        }
        w01Var.e = i4;
    }

    public final void r(final r01 r01Var, final z01 z01Var) {
        z01Var.e = null;
        q01 q01Var = this.a;
        z01Var.g = q01Var.h();
        int i = this.v;
        z01Var.h = i == 0;
        this.v = i + 1;
        final int i2 = this.b;
        final int i3 = z01Var.f + 1;
        z01Var.f = i3;
        z01Var.d = new un0((byte) 12);
        kh i4 = q01Var.i(new u01(r01Var.a, z01Var.b, z01Var.c), new t01() { // from class: o01
            @Override // t01
            public final void b(s01 s01Var) {
                b11 b11Var = b11.this;
                b11Var.a.j(new m01(b11Var, i2, z01Var, i3, r01Var, s01Var), 0L);
            }
        });
        if (z01Var.f != i3 || z01Var.d == null) {
            return;
        }
        z01Var.d = i4;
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
        v01 v01Var = this.L;
        if (v01Var == null || !this.M) {
            return D;
        }
        return Math.max(0L, (Math.max(1000 - v01Var.c, 0L) + v01Var.b) - this.a.h()) + D;
    }

    public final void u() {
        long j;
        if (this.c != 4) {
            d(this.O);
            this.O = null;
            q01 q01Var = this.a;
            long h = q01Var.h();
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
                x01 x01Var = (x01) arrayDeque.pollFirst();
                this.L = new v01(x01Var, h, i);
                q01Var.g(x01Var.a, i, h);
                j = h;
                this.M = true;
                if (!this.t) {
                    this.t = true;
                    B();
                }
            }
            long j3 = this.L.b;
            if (j3 > j) {
                this.O = q01Var.j(new k01(this, (byte) 1), j3 - j);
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
                    x01 x01Var2 = (x01) arrayDeque.pollFirst();
                    this.L = new v01(x01Var2, max2, 0);
                    q01Var.g(x01Var2.a, 0, max2);
                    this.O = q01Var.j(new k01(this, (byte) 2), max2 - j);
                    return;
                }
            }
            if (j < max) {
                this.O = q01Var.j(new k01(this, (byte) 3), max - j);
                return;
            }
            this.M = false;
            this.i++;
            q01Var.a("stall after " + this.L.a + ", buffered to " + this.f);
            u();
        }
    }

    public final void v(r01 r01Var, HashMap hashMap) {
        if (hashMap != null) {
            ArrayList arrayList = this.H;
            if (arrayList.isEmpty()) {
                return;
            }
            int[] h = h();
            for (int i = 0; i < arrayList.size(); i++) {
                String str = ((y01) arrayList.get(i)).a;
                Integer num = (Integer) hashMap.get(str);
                LinkedHashMap linkedHashMap = r01Var.k;
                z01 z01Var = (z01) linkedHashMap.get(str);
                if (num == null) {
                    if (z01Var != null) {
                        g(z01Var);
                        linkedHashMap.remove(str);
                    }
                } else if (z01Var == null) {
                    z01 z01Var2 = new z01(str, num.intValue(), h[i]);
                    linkedHashMap.put(str, z01Var2);
                    r(r01Var, z01Var2);
                } else if (z01Var.b != num.intValue()) {
                    g(z01Var);
                    z01Var.b = num.intValue();
                    z01Var.i = null;
                    r(r01Var, z01Var);
                }
            }
        }
    }

    public final void w() {
        q01 q01Var;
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
                if (!((r01) it.next()).a()) {
                    i4++;
                }
            }
            if (i4 >= i3) {
                return;
            }
            q01 q01Var2 = this.a;
            boolean z = this.F;
            if (!z || this.g >= 0 || this.f < 0) {
                long j4 = this.e;
                if (z) {
                    j2 = this.g;
                    if (j2 >= 0) {
                        q01Var = q01Var2;
                        j = 1000;
                    } else {
                        long h = q01Var2.h();
                        v01 v01Var = this.L;
                        if (v01Var == null || !this.M) {
                            q01Var = q01Var2;
                            j = 1000;
                        } else {
                            j = 1000;
                            long j5 = v01Var.b;
                            if (j5 <= h) {
                                long j6 = v01Var.a;
                                q01Var = q01Var2;
                                long j7 = v01Var.c;
                                j2 = Math.min(h - j5, 1000 - j7) + j6 + j7;
                            } else {
                                q01Var = q01Var2;
                            }
                        }
                        ArrayDeque arrayDeque = this.G;
                        j2 = !arrayDeque.isEmpty() ? ((x01) arrayDeque.peekFirst()).a : Math.max(this.f, 0L);
                    }
                } else {
                    q01Var = q01Var2;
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
                q01Var = q01Var2;
                j = 1000;
            }
            if (j3 >= 30000) {
                return;
            }
            long h2 = (q01Var.h() - this.k) + this.j;
            long j8 = this.e;
            long j9 = j8 + j;
            if (j9 > h2) {
                this.l = q01Var.j(new k01(this, (byte) 5), j9 - h2);
                return;
            }
            q01 q01Var3 = q01Var;
            r01 r01Var = new r01(j8);
            treeMap.put(Long.valueOf(r01Var.a), r01Var);
            this.e += j;
            if (z) {
                i2 = 0;
            } else {
                q74 q74Var = this.z[this.y ? 1 : 0];
                if (o(q74Var)) {
                    double a = q74Var.a();
                    double b = q74Var.b() / 1000.0d;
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
            r01Var.b = i2;
            q01Var3.h();
            p(r01Var);
            if (z) {
                v(r01Var, this.I);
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
        this.a.e(new h01(this, this.b, (byte) 1));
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
        q01 q01Var = this.a;
        this.k = q01Var.h();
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
                    f((w01) obj);
                }
                arrayList.clear();
                this.h = false;
                this.f = m;
                this.e = m;
            } else {
                this.e = b;
            }
        }
        StringBuilder o = er8.o(j, "listener resync at server time ", ", fetching from ");
        o.append(this.e);
        q01Var.a(o.toString());
        w();
    }
}
