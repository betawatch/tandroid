// default package

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.util.Pair;
import android.view.accessibility.CaptioningManager;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class my6 {
    public final zp6 a;
    public final Object b;
    public final c0a[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public ny6 g;
    public final boolean[] h;
    public final boolean[] i;
    public final yh0[] j;
    public final rf3 k;
    public final w47 l;
    public my6 m;
    public m9c n;
    public v9c o;
    public long p;

    public my6(yh0[] yh0VarArr, long j, rf3 rf3Var, f27 f27Var, w47 w47Var, ny6 ny6Var, v9c v9cVar) {
        this.j = yh0VarArr;
        this.p = j;
        this.k = rf3Var;
        this.l = w47Var;
        j47 j47Var = ny6Var.a;
        Object obj = j47Var.a;
        this.b = obj;
        this.g = ny6Var;
        this.n = m9c.d;
        this.o = v9cVar;
        this.c = new c0a[yh0VarArr.length];
        this.h = new boolean[yh0VarArr.length];
        this.i = new boolean[yh0VarArr.length];
        long j2 = ny6Var.b;
        w47Var.getClass();
        int i = ln8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        j47 a = j47Var.a(pair.second);
        v47 v47Var = (v47) w47Var.e.get(obj2);
        v47Var.getClass();
        w47Var.h.add(v47Var);
        u47 u47Var = (u47) w47Var.g.get(v47Var);
        if (u47Var != null) {
            u47Var.a.f(u47Var.b);
        }
        v47Var.c.add(a);
        zp6 c = v47Var.a.c(a, f27Var, j2);
        w47Var.d.put(c, v47Var);
        w47Var.c();
        this.a = c;
    }

    public final long a(v9c v9cVar, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        yh0[] yh0VarArr;
        boolean[] zArr3;
        c0a[] c0aVarArr;
        j94[] j94VarArr = (j94[]) v9cVar.d;
        int i = 0;
        while (true) {
            int i2 = v9cVar.b;
            zArr2 = this.i;
            boolean z2 = true;
            if (i >= i2) {
                break;
            }
            if (z || !v9cVar.p(this.o, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        int i3 = 0;
        while (true) {
            yh0VarArr = this.j;
            int length = yh0VarArr.length;
            zArr3 = zArr2;
            c0aVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (yh0VarArr[i3].b == -2) {
                c0aVarArr[i3] = null;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = v9cVar;
        c();
        long c = this.a.c(j94VarArr, zArr3, c0aVarArr, zArr, j);
        for (int i4 = 0; i4 < yh0VarArr.length; i4++) {
            if (yh0VarArr[i4].b == -2 && this.o.q(i4)) {
                c0aVarArr[i4] = new h54();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < c0aVarArr.length; i5++) {
            if (c0aVarArr[i5] != null) {
                u4f.p(v9cVar.q(i5));
                if (yh0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                u4f.p(j94VarArr[i5] == null);
            }
        }
        return c;
    }

    public final void b() {
        if (this.m != null) {
            return;
        }
        int i = 0;
        while (true) {
            v9c v9cVar = this.o;
            if (i >= v9cVar.b) {
                return;
            }
            boolean q = v9cVar.q(i);
            j94 j94Var = ((j94[]) this.o.d)[i];
            if (q && j94Var != null) {
                j94Var.l();
            }
            i++;
        }
    }

    public final void c() {
        if (this.m != null) {
            return;
        }
        int i = 0;
        while (true) {
            v9c v9cVar = this.o;
            if (i >= v9cVar.b) {
                return;
            }
            boolean q = v9cVar.q(i);
            j94 j94Var = ((j94[]) this.o.d)[i];
            if (q && j94Var != null) {
                j94Var.enable();
            }
            i++;
        }
    }

    public final long d() {
        if (!this.e) {
            return this.g.b;
        }
        long s = this.f ? this.a.s() : Long.MIN_VALUE;
        return s == Long.MIN_VALUE ? this.g.e : s;
    }

    public final long e() {
        return this.g.b + this.p;
    }

    public final void f(float f, uzb uzbVar, boolean z) {
        this.e = true;
        this.n = this.a.p();
        v9c j = j(f, uzbVar, z);
        ny6 ny6Var = this.g;
        long j2 = ny6Var.b;
        long j3 = ny6Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        ny6 ny6Var2 = this.g;
        this.p = (ny6Var2.b - a) + j4;
        this.g = ny6Var2.b(a, ny6Var2.c);
    }

    public final boolean g() {
        if (this.e) {
            return !this.f || this.a.s() == Long.MIN_VALUE;
        }
        return false;
    }

    public final boolean h() {
        if (this.e) {
            return g() || d() - this.g.b >= -9223372036854775807L;
        }
        return false;
    }

    public final void i() {
        b();
        w47 w47Var = this.l;
        zp6 zp6Var = this.a;
        try {
            IdentityHashMap identityHashMap = w47Var.d;
            v47 v47Var = (v47) identityHashMap.remove(zp6Var);
            v47Var.getClass();
            v47Var.a.o(zp6Var);
            v47Var.c.remove(zp6Var.a);
            if (!identityHashMap.isEmpty()) {
                w47Var.c();
            }
            w47Var.d(v47Var);
        } catch (RuntimeException e) {
            vnd.d("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final v9c j(float f, uzb uzbVar, boolean z) {
        int i;
        mf3 mf3Var;
        boolean z2;
        int i2;
        int[] iArr;
        Context context;
        String str;
        mf3 mf3Var2;
        int i3;
        i94[] i94VarArr;
        String str2;
        int[] iArr2;
        m9c[] m9cVarArr;
        int[][][] iArr3;
        int i4;
        int i5;
        int[] iArr4;
        pc3 pc3Var;
        ig9 f2;
        ig9 ig9Var;
        int i6;
        int[] iArr5;
        String str3;
        Pair l;
        CaptioningManager captioningManager;
        Locale locale;
        Pair l2;
        int i7;
        boolean z3;
        Context context2;
        int[] iArr6;
        rf3 rf3Var = this.k;
        yh0[] yh0VarArr = this.j;
        m9c m9cVar = this.n;
        rf3Var.getClass();
        int i8 = 1;
        int[] iArr7 = new int[yh0VarArr.length + 1];
        int length = yh0VarArr.length + 1;
        l9c[][] l9cVarArr = new l9c[length][];
        int[][][] iArr8 = new int[yh0VarArr.length + 1][][];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = m9cVar.a;
            l9cVarArr[i9] = new l9c[i10];
            iArr8[i9] = new int[i10][];
        }
        int length2 = yh0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i11 = 0; i11 < length2; i11++) {
            iArr9[i11] = yh0VarArr[i11].H();
        }
        int i12 = 0;
        while (i12 < m9cVar.a) {
            l9c a = m9cVar.a(i12);
            int i13 = a.c == 5 ? i8 : 0;
            int length3 = yh0VarArr.length;
            int i14 = i8;
            int i15 = 0;
            int i16 = 0;
            while (i15 < yh0VarArr.length) {
                yh0 yh0Var = yh0VarArr[i15];
                m9c m9cVar2 = m9cVar;
                int[] iArr10 = iArr7;
                int i17 = 0;
                for (int i18 = 0; i18 < a.a; i18++) {
                    i17 = Math.max(i17, yh0Var.G(a.d[i18]) & 7);
                }
                int i19 = iArr10[i15] == 0 ? i14 : 0;
                if (i17 > i16 || (i17 == i16 && i13 != 0 && i14 == 0 && i19 != 0)) {
                    i16 = i17;
                    i14 = i19;
                    length3 = i15;
                }
                i15++;
                m9cVar = m9cVar2;
                iArr7 = iArr10;
            }
            m9c m9cVar3 = m9cVar;
            int[] iArr11 = iArr7;
            if (length3 == yh0VarArr.length) {
                iArr6 = new int[a.a];
            } else {
                yh0 yh0Var2 = yh0VarArr[length3];
                int[] iArr12 = new int[a.a];
                for (int i20 = 0; i20 < a.a; i20++) {
                    iArr12[i20] = yh0Var2.G(a.d[i20]);
                }
                iArr6 = iArr12;
            }
            int i21 = iArr11[length3];
            l9cVarArr[length3][i21] = a;
            iArr8[length3][i21] = iArr6;
            iArr11[length3] = i21 + 1;
            i12++;
            m9cVar = m9cVar3;
            iArr7 = iArr11;
            i8 = i14;
        }
        int[] iArr13 = iArr7;
        int i22 = i8;
        m9c[] m9cVarArr2 = new m9c[yh0VarArr.length];
        String[] strArr = new String[yh0VarArr.length];
        int[] iArr14 = new int[yh0VarArr.length];
        for (int i23 = 0; i23 < yh0VarArr.length; i23++) {
            int i24 = iArr13[i23];
            m9cVarArr2[i23] = new m9c((l9c[]) dkc.V(i24, l9cVarArr[i23]));
            iArr8[i23] = (int[][]) dkc.V(i24, iArr8[i23]);
            strArr[i23] = yh0VarArr[i23].i();
            iArr14[i23] = yh0VarArr[i23].b;
        }
        int[] iArr15 = iArr14;
        yx4 yx4Var = new yx4(iArr15, m9cVarArr2, iArr9, iArr8, new m9c((l9c[]) dkc.V(iArr13[yh0VarArr.length], l9cVarArr[yh0VarArr.length])));
        rf3Var.h = Thread.currentThread();
        Boolean bool = rf3Var.k;
        if (bool == null && (context2 = rf3Var.d) != null) {
            bool = Boolean.valueOf(dkc.Q(context2));
            rf3Var.k = bool;
        }
        if (rf3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && rf3Var.i == null) {
            rf3Var.i = new awa(rf3Var.d, new hf3(rf3Var, (byte) 0), bool);
        }
        int i25 = yx4Var.a;
        i94[] i94VarArr2 = new i94[i25];
        rf3.c(yx4Var, rf3Var.g, i94VarArr2);
        rf3.a(yx4Var, rf3Var.g, i94VarArr2);
        rf3.b(yx4Var, rf3Var.g, i94VarArr2);
        mf3 mf3Var3 = rf3Var.g;
        Context context3 = rf3Var.d;
        int i26 = yx4Var.a;
        Pair e = rf3.e(i94VarArr2, i22);
        if (e == null) {
            int i27 = 0;
            while (true) {
                if (i27 >= i26) {
                    i7 = 2;
                    z3 = false;
                    break;
                }
                if (2 == iArr15[i27] && m9cVarArr2[i27].a > 0) {
                    i7 = 2;
                    z3 = true;
                    break;
                }
                i27++;
            }
            i = i26;
            mf3Var = mf3Var3;
            i2 = i7;
            context = context3;
            iArr = iArr9;
            z2 = 7;
            Pair l3 = rf3.l(1, yx4Var, iArr8, new og((Object) rf3Var, (Object) mf3Var, z3, (Object) iArr9, (byte) 3), new g23((byte) 7));
            if (l3 != null) {
                i94VarArr2[((Integer) l3.second).intValue()] = (i94) l3.first;
            }
            e = l3;
        } else {
            i = i26;
            mf3Var = mf3Var3;
            z2 = 7;
            i2 = 2;
            iArr = iArr9;
            context = context3;
        }
        if (e == null) {
            str = null;
        } else {
            i94 i94Var = (i94) e.first;
            str = i94Var.a.d[i94Var.b[0]].d;
        }
        Pair e2 = rf3.e(i94VarArr2, i2);
        Pair e3 = rf3.e(i94VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (mf3Var.w.a == i2) {
                int i28 = i;
                mf3Var2 = mf3Var;
                i3 = i28;
                i94VarArr = i94VarArr2;
                str2 = str;
                l2 = null;
            } else {
                Point y = (!mf3Var.k || context == null) ? null : dkc.y(context);
                i94VarArr = i94VarArr2;
                int i29 = i;
                mf3Var2 = mf3Var;
                i3 = i29;
                str2 = str;
                l2 = rf3.l(i2, yx4Var, iArr8, new gu((Object) mf3Var2, (Object) str, (Object) iArr, (Object) y, (byte) 11), new g23((byte) 6));
            }
            Pair l4 = ((mf3Var2.E || l2 == null) && mf3Var2.w.a != i2) ? rf3.l(4, yx4Var, iArr8, new yv2(mf3Var2, (byte) 19), new g23((byte) 5)) : null;
            if (l4 != null) {
                i94VarArr[((Integer) l4.second).intValue()] = (i94) l4.first;
            } else if (l2 != null) {
                i94VarArr[((Integer) l2.second).intValue()] = (i94) l2.first;
            }
        } else {
            int i30 = i;
            mf3Var2 = mf3Var;
            i3 = i30;
            i94VarArr = i94VarArr2;
            str2 = str;
        }
        if (rf3.e(i94VarArr, 3) == null) {
            if (mf3Var2.w.a == 2) {
                l = null;
            } else {
                if (!mf3Var2.B || context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                    str3 = null;
                } else {
                    String str4 = dkc.a;
                    str3 = locale.toLanguageTag();
                }
                l = rf3.l(3, yx4Var, iArr8, new gw2((Object) mf3Var2, (Object) str2, (Object) str3, (byte) 5), new g23((byte) 8));
            }
            if (l != null) {
                i94VarArr[((Integer) l.second).intValue()] = (i94) l.first;
            }
        }
        int a2 = ez6.a(0, 0, 0, 0);
        if (mf3Var2.w.a == 2) {
            iArr2 = iArr15;
            m9cVarArr = m9cVarArr2;
            iArr3 = iArr8;
        } else {
            int i31 = kt5.c;
            jt5 jt5Var = new jt5(4);
            int i32 = 0;
            while (i32 < i25) {
                i94 i94Var2 = i94VarArr[i32];
                if (i94Var2 != null) {
                    l9c l9cVar = i94Var2.a;
                    if (!mf3Var2.E0.get(i32)) {
                        i5 = i32;
                        if (!mf3Var2.I.contains(Integer.valueOf(l9cVar.c))) {
                            jt5Var.f(l9cVar.b);
                            int i33 = 0;
                            while (true) {
                                int[] iArr16 = i94Var2.b;
                                iArr4 = iArr15;
                                if (i33 < iArr16.length) {
                                    String str5 = l9cVar.d[iArr16[i33]].n;
                                    if (str5 != null) {
                                        jt5Var.c(str5);
                                    }
                                    i33++;
                                    iArr15 = iArr4;
                                }
                            }
                            i32 = i5 + 1;
                            iArr15 = iArr4;
                        }
                        iArr4 = iArr15;
                        i32 = i5 + 1;
                        iArr15 = iArr4;
                    }
                }
                i5 = i32;
                iArr4 = iArr15;
                i32 = i5 + 1;
                iArr15 = iArr4;
            }
            iArr2 = iArr15;
            kt5 g = jt5Var.g();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i34 = 0;
            while (i34 < i3) {
                if (iArr2[i34] != 5) {
                    i4 = i34;
                } else {
                    m9c m9cVar4 = m9cVarArr2[i34];
                    i4 = i34;
                    int i35 = 0;
                    while (i35 < m9cVar4.a) {
                        l9c a3 = m9cVar4.a(i35);
                        arrayList.add(a3);
                        m9c[] m9cVarArr3 = m9cVarArr2;
                        int[] iArr17 = (int[]) iArr8[i4][i35].clone();
                        m9c m9cVar5 = m9cVar4;
                        int[][][] iArr18 = iArr8;
                        for (int i36 = 0; i36 < iArr17.length; i36++) {
                            String str6 = a3.d[i36].n;
                            if (str6 != null && !g.contains(str6)) {
                                iArr17[i36] = a2;
                            }
                        }
                        arrayList2.add(iArr17);
                        i35++;
                        m9cVar4 = m9cVar5;
                        m9cVarArr2 = m9cVarArr3;
                        iArr8 = iArr18;
                    }
                }
                i34 = i4 + 1;
                m9cVarArr2 = m9cVarArr2;
                iArr8 = iArr8;
            }
            m9cVarArr = m9cVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            l9c[] l9cVarArr2 = new l9c[size];
            u4f.p(arrayList.size() == size);
            arrayList.toArray(l9cVarArr2);
            m9c m9cVar6 = new m9c(l9cVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2][];
            u4f.p(arrayList2.size() == size2);
            arrayList2.toArray(iArr19);
            for (int i37 = 0; i37 < i3; i37++) {
                if (iArr2[i37] == 5) {
                    i94 k = rf3.k(m9cVar6, iArr19, mf3Var2);
                    i94VarArr[i37] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[m9cVar6.b(k.a)], a2);
                }
            }
        }
        for (int i38 = 0; i38 < i3; i38++) {
            int i39 = iArr2[i38];
            if (i39 != 2 && i39 != 1 && i39 != 3 && i39 != 4 && i39 != 5 && i94VarArr[i38] == null) {
                i94VarArr[i38] = rf3.k(m9cVarArr[i38], iArr3[i38], mf3Var2);
            }
        }
        rf3.c(yx4Var, rf3Var.g, i94VarArr);
        rf3.a(yx4Var, rf3Var.g, i94VarArr);
        rf3.b(yx4Var, rf3Var.g, i94VarArr);
        rif rifVar = rf3Var.e;
        pc3 pc3Var2 = rf3Var.b;
        pc3Var2.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (i94 i94Var3 : i94VarArr) {
            if (i94Var3 == null || i94Var3.b.length <= 1) {
                arrayList3.add(null);
            } else {
                vs5 p = ys5.p();
                p.c(new oa(0L, 0L));
                arrayList3.add(p);
            }
        }
        int length4 = i94VarArr.length;
        long[][] jArr = new long[length4][];
        for (int i40 = 0; i40 < i94VarArr.length; i40++) {
            i94 i94Var4 = i94VarArr[i40];
            if (i94Var4 == null) {
                jArr[i40] = new long[0];
            } else {
                int[] iArr20 = i94Var4.b;
                jArr[i40] = new long[iArr20.length];
                for (int i41 = 0; i41 < iArr20.length; i41++) {
                    long j = i94Var4.a.d[iArr20[i41]].k;
                    long[] jArr2 = jArr[i40];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr2[i41] = j;
                }
                Arrays.sort(jArr[i40]);
            }
        }
        int[] iArr21 = new int[length4];
        long[] jArr3 = new long[length4];
        for (int i42 = 0; i42 < length4; i42++) {
            long[] jArr4 = jArr[i42];
            jArr3[i42] = jArr4.length == 0 ? 0L : jArr4[0];
        }
        pa.v(arrayList3, jArr3);
        z4e.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(jp7.b);
        xn7 xn7Var = new xn7();
        z4e.b(2, "expectedValuesPerKey");
        yn7 yn7Var = new yn7(treeMap);
        yn7Var.h = xn7Var;
        int i43 = 0;
        loop13: while (true) {
            if (i43 < length4) {
                long[] jArr5 = jArr[i43];
                if (jArr5.length <= 1) {
                    pc3Var = pc3Var2;
                    i6 = length4;
                    iArr5 = iArr21;
                } else {
                    int length5 = jArr5.length;
                    double[] dArr = new double[length5];
                    pc3Var = pc3Var2;
                    int i44 = 0;
                    while (true) {
                        long[] jArr6 = jArr[i43];
                        i6 = length4;
                        double d = 0.0d;
                        iArr5 = iArr21;
                        if (i44 >= jArr6.length) {
                            break;
                        }
                        long j2 = jArr6[i44];
                        if (j2 != -1) {
                            d = Math.log(j2);
                        }
                        dArr[i44] = d;
                        i44++;
                        length4 = i6;
                        iArr21 = iArr5;
                    }
                    int i45 = length5 - 1;
                    double d2 = dArr[i45] - dArr[0];
                    int i46 = 0;
                    while (i46 < i45) {
                        double d3 = dArr[i46];
                        int i47 = i46 + 1;
                        Double valueOf = Double.valueOf(d2 == 0.0d ? 1.0d : (((d3 + dArr[i47]) * 0.5d) - dArr[0]) / d2);
                        Integer valueOf2 = Integer.valueOf(i43);
                        double d4 = d2;
                        Map map = yn7Var.e;
                        Collection collection = (Collection) map.get(valueOf);
                        if (collection == null) {
                            Collection m = yn7Var.m();
                            if (!m.add(valueOf2)) {
                                s37.b("New Collection violated the Collection spec");
                                f2 = null;
                                break loop13;
                            }
                            yn7Var.f++;
                            map.put(valueOf, m);
                        } else if (collection.add(valueOf2)) {
                            yn7Var.f++;
                        }
                        i46 = i47;
                        d2 = d4;
                    }
                }
                i43++;
                length4 = i6;
                iArr21 = iArr5;
                pc3Var2 = pc3Var;
            } else {
                pc3Var = pc3Var2;
                int[] iArr22 = iArr21;
                Collection collection2 = yn7Var.c;
                if (collection2 == null) {
                    collection2 = new q3(yn7Var, (byte) 1);
                    yn7Var.c = collection2;
                }
                ys5 q = ys5.q(collection2);
                for (int i48 = 0; i48 < q.size(); i48++) {
                    int intValue = ((Integer) q.get(i48)).intValue();
                    int i49 = iArr22[intValue] + 1;
                    iArr22[intValue] = i49;
                    jArr3[intValue] = jArr[intValue][i49];
                    pa.v(arrayList3, jArr3);
                }
                for (int i50 = 0; i50 < i94VarArr.length; i50++) {
                    if (arrayList3.get(i50) != null) {
                        jArr3[i50] = jArr3[i50] << 1;
                    }
                }
                pa.v(arrayList3, jArr3);
                vs5 p2 = ys5.p();
                for (int i51 = 0; i51 < arrayList3.size(); i51++) {
                    vs5 vs5Var = (vs5) arrayList3.get(i51);
                    p2.c(vs5Var == null ? ig9.e : vs5Var.f());
                }
                f2 = p2.f();
            }
        }
        j94[] j94VarArr = new j94[i94VarArr.length];
        for (int i52 = 0; i52 < i94VarArr.length; i52++) {
            i94 i94Var5 = i94VarArr[i52];
            if (i94Var5 != null) {
                int[] iArr23 = i94Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    l9c l9cVar2 = i94Var5.a;
                    j94VarArr[i52] = length6 == 1 ? new gn4(0, l9cVar2, new int[]{iArr23[0]}) : new pa(l9cVar2, iArr23, pc3Var, 10000L, 25000L, 25000L, (ys5) f2.get(i52));
                }
            }
        }
        qh9[] qh9VarArr = new qh9[i25];
        for (int i53 = 0; i53 < i25; i53++) {
            qh9VarArr[i53] = (rf3Var.g.E0.get(i53) || rf3Var.g.I.contains(Integer.valueOf(((int[]) yx4Var.b)[i53])) || (((int[]) yx4Var.b)[i53] != -2 && j94VarArr[i53] == null)) ? null : qh9.c;
        }
        rf3Var.g.getClass();
        mf3 mf3Var4 = rf3Var.g;
        if (mf3Var4.w.a != 0) {
            int i54 = 0;
            int i55 = 0;
            int i56 = -1;
            while (true) {
                if (i54 < yx4Var.a) {
                    int i57 = ((int[]) yx4Var.b)[i54];
                    j94 j94Var = j94VarArr[i54];
                    if (i57 != 1) {
                        if (j94Var != null) {
                            break;
                        }
                    } else if (j94Var != null && j94Var.length() == 1) {
                        if (rf3.j(mf3Var4, iArr3[i54][((m9c[]) yx4Var.c)[i54].b(j94Var.c())][j94Var.j(0)], j94Var.n())) {
                            i55++;
                            i56 = i54;
                        }
                    }
                    i54++;
                } else if (i55 == 1) {
                    int i58 = mf3Var4.w.b ? 1 : 2;
                    qh9 qh9Var = qh9VarArr[i56];
                    qh9VarArr[i56] = new qh9(i58, qh9Var != null && qh9Var.b);
                }
            }
        }
        Pair create = Pair.create(qh9VarArr, j94VarArr);
        j94[] j94VarArr2 = (j94[]) create.second;
        int length7 = j94VarArr2.length;
        List[] listArr = new List[length7];
        for (int i59 = 0; i59 < j94VarArr2.length; i59++) {
            j94 j94Var2 = j94VarArr2[i59];
            if (j94Var2 != null) {
                ig9Var = ys5.u(j94Var2);
            } else {
                ws5 ws5Var = ys5.b;
                ig9Var = ig9.e;
            }
            listArr[i59] = ig9Var;
        }
        vs5 vs5Var2 = new vs5(4);
        int i60 = 0;
        while (true) {
            int i61 = yx4Var.a;
            m9c[] m9cVarArr4 = (m9c[]) yx4Var.c;
            if (i60 >= i61) {
                break;
            }
            m9c m9cVar7 = m9cVarArr4[i60];
            int i62 = 0;
            while (i62 < m9cVar7.a) {
                l9c a4 = m9cVar7.a(i62);
                int i63 = m9cVarArr4[i60].a(i62).a;
                int[] iArr24 = new int[i63];
                int i64 = 0;
                int i65 = 0;
                while (i65 < i63) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) yx4Var.e)[i60][i62][i65] & 7) == 4) {
                        iArr24[i64] = i65;
                        i64++;
                    }
                    i65++;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                int[] copyOf = Arrays.copyOf(iArr24, i64);
                int i66 = 16;
                int i67 = i60;
                String str7 = null;
                int i68 = 0;
                boolean z4 = false;
                int i69 = 0;
                while (i68 < copyOf.length) {
                    int[] iArr25 = copyOf;
                    String str8 = m9cVarArr4[i67].a(i62).d[copyOf[i68]].t;
                    int i70 = i69 + 1;
                    if (i69 == 0) {
                        str7 = str8;
                    } else {
                        z4 |= !Objects.equals(str7, str8);
                    }
                    i66 = Math.min(i66, ((int[][][]) yx4Var.e)[i67][i62][i68] & 24);
                    i68++;
                    i69 = i70;
                    copyOf = iArr25;
                }
                if (z4) {
                    i66 = Math.min(i66, ((int[]) yx4Var.d)[i67]);
                }
                boolean z5 = i66 != 0;
                int i71 = a4.a;
                int[] iArr26 = new int[i71];
                boolean[] zArr = new boolean[i71];
                int i72 = 0;
                while (i72 < a4.a) {
                    iArr26[i72] = ((int[][][]) yx4Var.e)[i67][i62][i72] & 7;
                    int i73 = 0;
                    boolean z6 = false;
                    while (i73 < length7) {
                        List list = listArr3[i73];
                        int i74 = length7;
                        m9c m9cVar8 = m9cVar7;
                        int i75 = 0;
                        while (true) {
                            if (i75 < list.size()) {
                                j94 j94Var3 = (j94) list.get(i75);
                                int i76 = i75;
                                if (j94Var3.c().equals(a4) && j94Var3.u(i72) != -1) {
                                    z6 = true;
                                    break;
                                }
                                i75 = i76 + 1;
                            }
                        }
                        i73++;
                        length7 = i74;
                        m9cVar7 = m9cVar8;
                    }
                    zArr[i72] = z6;
                    i72++;
                    m9cVar7 = m9cVar7;
                }
                vs5Var2.c(new w9c(a4, z5, iArr26, zArr));
                i62++;
                listArr = listArr3;
                i60 = i67;
                length7 = length7;
                m9cVar7 = m9cVar7;
            }
            i60++;
        }
        m9c m9cVar9 = (m9c) yx4Var.f;
        for (int i77 = 0; i77 < m9cVar9.a; i77++) {
            l9c a5 = m9cVar9.a(i77);
            int[] iArr27 = new int[a5.a];
            Arrays.fill(iArr27, 0);
            vs5Var2.c(new w9c(a5, false, iArr27, new boolean[a5.a]));
        }
        v9c v9cVar = new v9c((qh9[]) create.first, (j94[]) create.second, new x9c(vs5Var2.f()), yx4Var);
        for (int i78 = 0; i78 < v9cVar.b; i78++) {
            boolean q2 = v9cVar.q(i78);
            j94[] j94VarArr3 = (j94[]) v9cVar.d;
            if (q2) {
                u4f.p(j94VarArr3[i78] != null || this.j[i78].b == -2);
            } else {
                u4f.p(j94VarArr3[i78] == null);
            }
        }
        for (j94 j94Var4 : (j94[]) v9cVar.d) {
            if (j94Var4 != null) {
                j94Var4.q(f);
                j94Var4.h(z);
            }
        }
        return v9cVar;
    }
}
