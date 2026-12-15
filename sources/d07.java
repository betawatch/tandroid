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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class d07 {
    public final bs6 a;
    public final Object b;
    public final x1a[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public e07 g;
    public final boolean[] h;
    public final boolean[] i;
    public final ei0[] j;
    public final hg3 k;
    public final m67 l;
    public d07 m;
    public acc n;
    public jcc o;
    public long p;

    public d07(ei0[] ei0VarArr, long j, hg3 hg3Var, v37 v37Var, m67 m67Var, e07 e07Var, jcc jccVar) {
        this.j = ei0VarArr;
        this.p = j;
        this.k = hg3Var;
        this.l = m67Var;
        z57 z57Var = e07Var.a;
        Object obj = z57Var.a;
        this.b = obj;
        this.g = e07Var;
        this.n = acc.d;
        this.o = jccVar;
        this.c = new x1a[ei0VarArr.length];
        this.h = new boolean[ei0VarArr.length];
        this.i = new boolean[ei0VarArr.length];
        long j2 = e07Var.b;
        m67Var.getClass();
        int i = lp8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        z57 a = z57Var.a(pair.second);
        l67 l67Var = (l67) m67Var.e.get(obj2);
        l67Var.getClass();
        m67Var.h.add(l67Var);
        k67 k67Var = (k67) m67Var.g.get(l67Var);
        if (k67Var != null) {
            k67Var.a.f(k67Var.b);
        }
        l67Var.c.add(a);
        bs6 c = l67Var.a.c(a, v37Var, j2);
        m67Var.d.put(c, l67Var);
        m67Var.c();
        this.a = c;
    }

    public final long a(jcc jccVar, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        ei0[] ei0VarArr;
        boolean[] zArr3;
        x1a[] x1aVarArr;
        ca4[] ca4VarArr = (ca4[]) jccVar.d;
        int i = 0;
        while (true) {
            int i2 = jccVar.b;
            zArr2 = this.i;
            boolean z2 = true;
            if (i >= i2) {
                break;
            }
            if (z || !jccVar.p(this.o, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        int i3 = 0;
        while (true) {
            ei0VarArr = this.j;
            int length = ei0VarArr.length;
            zArr3 = zArr2;
            x1aVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (ei0VarArr[i3].b == -2) {
                x1aVarArr[i3] = null;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = jccVar;
        c();
        long e = this.a.e(ca4VarArr, zArr3, x1aVarArr, zArr, j);
        for (int i4 = 0; i4 < ei0VarArr.length; i4++) {
            if (ei0VarArr[i4].b == -2 && this.o.q(i4)) {
                x1aVarArr[i4] = new z54();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < x1aVarArr.length; i5++) {
            if (x1aVarArr[i5] != null) {
                k7f.p(jccVar.q(i5));
                if (ei0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                k7f.p(ca4VarArr[i5] == null);
            }
        }
        return e;
    }

    public final void b() {
        if (this.m != null) {
            return;
        }
        int i = 0;
        while (true) {
            jcc jccVar = this.o;
            if (i >= jccVar.b) {
                return;
            }
            boolean q = jccVar.q(i);
            ca4 ca4Var = ((ca4[]) this.o.d)[i];
            if (q && ca4Var != null) {
                ca4Var.l();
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
            jcc jccVar = this.o;
            if (i >= jccVar.b) {
                return;
            }
            boolean q = jccVar.q(i);
            ca4 ca4Var = ((ca4[]) this.o.d)[i];
            if (q && ca4Var != null) {
                ca4Var.enable();
            }
            i++;
        }
    }

    public final long d() {
        if (!this.e) {
            return this.g.b;
        }
        long v = this.f ? this.a.v() : Long.MIN_VALUE;
        return v == Long.MIN_VALUE ? this.g.e : v;
    }

    public final long e() {
        return this.g.b + this.p;
    }

    public final void f(float f, h2c h2cVar, boolean z) {
        this.e = true;
        this.n = this.a.s();
        jcc j = j(f, h2cVar, z);
        e07 e07Var = this.g;
        long j2 = e07Var.b;
        long j3 = e07Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        e07 e07Var2 = this.g;
        this.p = (e07Var2.b - a) + j4;
        this.g = e07Var2.b(a, e07Var2.c);
    }

    public final boolean g() {
        if (this.e) {
            return !this.f || this.a.v() == Long.MIN_VALUE;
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
        m67 m67Var = this.l;
        bs6 bs6Var = this.a;
        try {
            IdentityHashMap identityHashMap = m67Var.d;
            l67 l67Var = (l67) identityHashMap.remove(bs6Var);
            l67Var.getClass();
            l67Var.a.o(bs6Var);
            l67Var.c.remove(bs6Var.a);
            if (!identityHashMap.isEmpty()) {
                m67Var.c();
            }
            m67Var.d(l67Var);
        } catch (RuntimeException e) {
            jqd.d("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final jcc j(float f, h2c h2cVar, boolean z) {
        int i;
        cg3 cg3Var;
        boolean z2;
        int i2;
        int[] iArr;
        Context context;
        String str;
        cg3 cg3Var2;
        int i3;
        ba4[] ba4VarArr;
        String str2;
        int[] iArr2;
        acc[] accVarArr;
        int[][][] iArr3;
        int i4;
        int i5;
        int[] iArr4;
        gd3 gd3Var;
        ii9 f2;
        ii9 ii9Var;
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
        hg3 hg3Var = this.k;
        ei0[] ei0VarArr = this.j;
        acc accVar = this.n;
        hg3Var.getClass();
        int i8 = 1;
        int[] iArr7 = new int[ei0VarArr.length + 1];
        int length = ei0VarArr.length + 1;
        zbc[][] zbcVarArr = new zbc[length][];
        int[][][] iArr8 = new int[ei0VarArr.length + 1][][];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = accVar.a;
            zbcVarArr[i9] = new zbc[i10];
            iArr8[i9] = new int[i10][];
        }
        int length2 = ei0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i11 = 0; i11 < length2; i11++) {
            iArr9[i11] = ei0VarArr[i11].H();
        }
        int i12 = 0;
        while (i12 < accVar.a) {
            zbc a = accVar.a(i12);
            int i13 = a.c == 5 ? i8 : 0;
            int length3 = ei0VarArr.length;
            int i14 = i8;
            int i15 = 0;
            int i16 = 0;
            while (i15 < ei0VarArr.length) {
                ei0 ei0Var = ei0VarArr[i15];
                acc accVar2 = accVar;
                int[] iArr10 = iArr7;
                int i17 = 0;
                for (int i18 = 0; i18 < a.a; i18++) {
                    i17 = Math.max(i17, ei0Var.G(a.d[i18]) & 7);
                }
                int i19 = iArr10[i15] == 0 ? i14 : 0;
                if (i17 > i16 || (i17 == i16 && i13 != 0 && i14 == 0 && i19 != 0)) {
                    i16 = i17;
                    i14 = i19;
                    length3 = i15;
                }
                i15++;
                accVar = accVar2;
                iArr7 = iArr10;
            }
            acc accVar3 = accVar;
            int[] iArr11 = iArr7;
            if (length3 == ei0VarArr.length) {
                iArr6 = new int[a.a];
            } else {
                ei0 ei0Var2 = ei0VarArr[length3];
                int[] iArr12 = new int[a.a];
                for (int i20 = 0; i20 < a.a; i20++) {
                    iArr12[i20] = ei0Var2.G(a.d[i20]);
                }
                iArr6 = iArr12;
            }
            int i21 = iArr11[length3];
            zbcVarArr[length3][i21] = a;
            iArr8[length3][i21] = iArr6;
            iArr11[length3] = i21 + 1;
            i12++;
            accVar = accVar3;
            iArr7 = iArr11;
            i8 = i14;
        }
        int[] iArr13 = iArr7;
        int i22 = i8;
        acc[] accVarArr2 = new acc[ei0VarArr.length];
        String[] strArr = new String[ei0VarArr.length];
        int[] iArr14 = new int[ei0VarArr.length];
        for (int i23 = 0; i23 < ei0VarArr.length; i23++) {
            int i24 = iArr13[i23];
            accVarArr2[i23] = new acc((zbc[]) nmc.V(i24, zbcVarArr[i23]));
            iArr8[i23] = (int[][]) nmc.V(i24, iArr8[i23]);
            strArr[i23] = ei0VarArr[i23].l();
            iArr14[i23] = ei0VarArr[i23].b;
        }
        int[] iArr15 = iArr14;
        qy4 qy4Var = new qy4(iArr15, accVarArr2, iArr9, iArr8, new acc((zbc[]) nmc.V(iArr13[ei0VarArr.length], zbcVarArr[ei0VarArr.length])));
        hg3Var.h = Thread.currentThread();
        Boolean bool = hg3Var.k;
        if (bool == null && (context2 = hg3Var.d) != null) {
            bool = Boolean.valueOf(nmc.Q(context2));
            hg3Var.k = bool;
        }
        if (hg3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && hg3Var.i == null) {
            hg3Var.i = new cya(hg3Var.d, new xf3(hg3Var, (byte) 0), bool);
        }
        int i25 = qy4Var.a;
        ba4[] ba4VarArr2 = new ba4[i25];
        hg3.c(qy4Var, hg3Var.g, ba4VarArr2);
        hg3.a(qy4Var, hg3Var.g, ba4VarArr2);
        hg3.b(qy4Var, hg3Var.g, ba4VarArr2);
        cg3 cg3Var3 = hg3Var.g;
        Context context3 = hg3Var.d;
        int i26 = qy4Var.a;
        Pair e = hg3.e(ba4VarArr2, i22);
        if (e == null) {
            int i27 = 0;
            while (true) {
                if (i27 >= i26) {
                    i7 = 2;
                    z3 = false;
                    break;
                }
                if (2 == iArr15[i27] && accVarArr2[i27].a > 0) {
                    i7 = 2;
                    z3 = true;
                    break;
                }
                i27++;
            }
            i = i26;
            cg3Var = cg3Var3;
            i2 = i7;
            context = context3;
            iArr = iArr9;
            z2 = 7;
            Pair l3 = hg3.l(1, qy4Var, iArr8, new ug((Object) hg3Var, (Object) cg3Var, z3, (Object) iArr9, (byte) 3), new v23((byte) 7));
            if (l3 != null) {
                ba4VarArr2[((Integer) l3.second).intValue()] = (ba4) l3.first;
            }
            e = l3;
        } else {
            i = i26;
            cg3Var = cg3Var3;
            z2 = 7;
            i2 = 2;
            iArr = iArr9;
            context = context3;
        }
        if (e == null) {
            str = null;
        } else {
            ba4 ba4Var = (ba4) e.first;
            str = ba4Var.a.d[ba4Var.b[0]].d;
        }
        Pair e2 = hg3.e(ba4VarArr2, i2);
        Pair e3 = hg3.e(ba4VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (cg3Var.w.a == i2) {
                int i28 = i;
                cg3Var2 = cg3Var;
                i3 = i28;
                ba4VarArr = ba4VarArr2;
                str2 = str;
                l2 = null;
            } else {
                Point y = (!cg3Var.k || context == null) ? null : nmc.y(context);
                ba4VarArr = ba4VarArr2;
                int i29 = i;
                cg3Var2 = cg3Var;
                i3 = i29;
                str2 = str;
                l2 = hg3.l(i2, qy4Var, iArr8, new mu((Object) cg3Var2, (Object) str, (Object) iArr, (Object) y, (byte) 11), new v23((byte) 6));
            }
            Pair l4 = ((cg3Var2.E || l2 == null) && cg3Var2.w.a != i2) ? hg3.l(4, qy4Var, iArr8, new ow2(cg3Var2, (byte) 19), new v23((byte) 5)) : null;
            if (l4 != null) {
                ba4VarArr[((Integer) l4.second).intValue()] = (ba4) l4.first;
            } else if (l2 != null) {
                ba4VarArr[((Integer) l2.second).intValue()] = (ba4) l2.first;
            }
        } else {
            int i30 = i;
            cg3Var2 = cg3Var;
            i3 = i30;
            ba4VarArr = ba4VarArr2;
            str2 = str;
        }
        if (hg3.e(ba4VarArr, 3) == null) {
            if (cg3Var2.w.a == 2) {
                l = null;
            } else {
                if (!cg3Var2.B || context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                    str3 = null;
                } else {
                    String str4 = nmc.a;
                    str3 = locale.toLanguageTag();
                }
                l = hg3.l(3, qy4Var, iArr8, new ww2((Object) cg3Var2, (Object) str2, (Object) str3, (byte) 5), new v23((byte) 8));
            }
            if (l != null) {
                ba4VarArr[((Integer) l.second).intValue()] = (ba4) l.first;
            }
        }
        int a2 = d37.a(0, 0, 0, 0);
        if (cg3Var2.w.a == 2) {
            iArr2 = iArr15;
            accVarArr = accVarArr2;
            iArr3 = iArr8;
        } else {
            int i31 = kv5.c;
            jv5 jv5Var = new jv5(4);
            int i32 = 0;
            while (i32 < i25) {
                ba4 ba4Var2 = ba4VarArr[i32];
                if (ba4Var2 != null) {
                    zbc zbcVar = ba4Var2.a;
                    if (!cg3Var2.E0.get(i32)) {
                        i5 = i32;
                        if (!cg3Var2.I.contains(Integer.valueOf(zbcVar.c))) {
                            jv5Var.f(zbcVar.b);
                            int i33 = 0;
                            while (true) {
                                int[] iArr16 = ba4Var2.b;
                                iArr4 = iArr15;
                                if (i33 < iArr16.length) {
                                    String str5 = zbcVar.d[iArr16[i33]].n;
                                    if (str5 != null) {
                                        jv5Var.c(str5);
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
            kv5 g = jv5Var.g();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i34 = 0;
            while (i34 < i3) {
                if (iArr2[i34] != 5) {
                    i4 = i34;
                } else {
                    acc accVar4 = accVarArr2[i34];
                    i4 = i34;
                    int i35 = 0;
                    while (i35 < accVar4.a) {
                        zbc a3 = accVar4.a(i35);
                        arrayList.add(a3);
                        acc[] accVarArr3 = accVarArr2;
                        int[] iArr17 = (int[]) iArr8[i4][i35].clone();
                        acc accVar5 = accVar4;
                        int[][][] iArr18 = iArr8;
                        for (int i36 = 0; i36 < iArr17.length; i36++) {
                            String str6 = a3.d[i36].n;
                            if (str6 != null && !g.contains(str6)) {
                                iArr17[i36] = a2;
                            }
                        }
                        arrayList2.add(iArr17);
                        i35++;
                        accVar4 = accVar5;
                        accVarArr2 = accVarArr3;
                        iArr8 = iArr18;
                    }
                }
                i34 = i4 + 1;
                accVarArr2 = accVarArr2;
                iArr8 = iArr8;
            }
            accVarArr = accVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            zbc[] zbcVarArr2 = new zbc[size];
            k7f.p(arrayList.size() == size);
            arrayList.toArray(zbcVarArr2);
            acc accVar6 = new acc(zbcVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2][];
            k7f.p(arrayList2.size() == size2);
            arrayList2.toArray(iArr19);
            for (int i37 = 0; i37 < i3; i37++) {
                if (iArr2[i37] == 5) {
                    ba4 k = hg3.k(accVar6, iArr19, cg3Var2);
                    ba4VarArr[i37] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[accVar6.b(k.a)], a2);
                }
            }
        }
        for (int i38 = 0; i38 < i3; i38++) {
            int i39 = iArr2[i38];
            if (i39 != 2 && i39 != 1 && i39 != 3 && i39 != 4 && i39 != 5 && ba4VarArr[i38] == null) {
                ba4VarArr[i38] = hg3.k(accVarArr[i38], iArr3[i38], cg3Var2);
            }
        }
        hg3.c(qy4Var, hg3Var.g, ba4VarArr);
        hg3.a(qy4Var, hg3Var.g, ba4VarArr);
        hg3.b(qy4Var, hg3Var.g, ba4VarArr);
        elf elfVar = hg3Var.e;
        gd3 gd3Var2 = hg3Var.b;
        gd3Var2.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (ba4 ba4Var3 : ba4VarArr) {
            if (ba4Var3 == null || ba4Var3.b.length <= 1) {
                arrayList3.add(null);
            } else {
                vu5 p = yu5.p();
                p.c(new pa(0L, 0L));
                arrayList3.add(p);
            }
        }
        int length4 = ba4VarArr.length;
        long[][] jArr = new long[length4][];
        for (int i40 = 0; i40 < ba4VarArr.length; i40++) {
            ba4 ba4Var4 = ba4VarArr[i40];
            if (ba4Var4 == null) {
                jArr[i40] = new long[0];
            } else {
                int[] iArr20 = ba4Var4.b;
                jArr[i40] = new long[iArr20.length];
                for (int i41 = 0; i41 < iArr20.length; i41++) {
                    long j = ba4Var4.a.d[iArr20[i41]].k;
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
        qa.v(arrayList3, jArr3);
        s7e.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(dr7.b);
        qp7 qp7Var = new qp7();
        s7e.b(2, "expectedValuesPerKey");
        rp7 rp7Var = new rp7(treeMap);
        rp7Var.h = qp7Var;
        int i43 = 0;
        loop13: while (true) {
            if (i43 < length4) {
                long[] jArr5 = jArr[i43];
                if (jArr5.length <= 1) {
                    gd3Var = gd3Var2;
                    i6 = length4;
                    iArr5 = iArr21;
                } else {
                    int length5 = jArr5.length;
                    double[] dArr = new double[length5];
                    gd3Var = gd3Var2;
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
                        Map map = rp7Var.e;
                        Collection collection = (Collection) map.get(valueOf);
                        if (collection == null) {
                            Collection m = rp7Var.m();
                            if (!m.add(valueOf2)) {
                                i57.a("New Collection violated the Collection spec");
                                f2 = null;
                                break loop13;
                            }
                            rp7Var.f++;
                            map.put(valueOf, m);
                        } else if (collection.add(valueOf2)) {
                            rp7Var.f++;
                        }
                        i46 = i47;
                        d2 = d4;
                    }
                }
                i43++;
                length4 = i6;
                iArr21 = iArr5;
                gd3Var2 = gd3Var;
            } else {
                gd3Var = gd3Var2;
                int[] iArr22 = iArr21;
                Collection collection2 = rp7Var.c;
                if (collection2 == null) {
                    collection2 = new q3(rp7Var, (byte) 1);
                    rp7Var.c = collection2;
                }
                yu5 q = yu5.q(collection2);
                for (int i48 = 0; i48 < q.size(); i48++) {
                    int intValue = ((Integer) q.get(i48)).intValue();
                    int i49 = iArr22[intValue] + 1;
                    iArr22[intValue] = i49;
                    jArr3[intValue] = jArr[intValue][i49];
                    qa.v(arrayList3, jArr3);
                }
                for (int i50 = 0; i50 < ba4VarArr.length; i50++) {
                    if (arrayList3.get(i50) != null) {
                        jArr3[i50] = jArr3[i50] << 1;
                    }
                }
                qa.v(arrayList3, jArr3);
                vu5 p2 = yu5.p();
                for (int i51 = 0; i51 < arrayList3.size(); i51++) {
                    vu5 vu5Var = (vu5) arrayList3.get(i51);
                    p2.c(vu5Var == null ? ii9.e : vu5Var.f());
                }
                f2 = p2.f();
            }
        }
        ca4[] ca4VarArr = new ca4[ba4VarArr.length];
        for (int i52 = 0; i52 < ba4VarArr.length; i52++) {
            ba4 ba4Var5 = ba4VarArr[i52];
            if (ba4Var5 != null) {
                int[] iArr23 = ba4Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    zbc zbcVar2 = ba4Var5.a;
                    ca4VarArr[i52] = length6 == 1 ? new zn4(0, zbcVar2, new int[]{iArr23[0]}) : new qa(zbcVar2, iArr23, gd3Var, 10000L, 25000L, 25000L, (yu5) f2.get(i52));
                }
            }
        }
        pj9[] pj9VarArr = new pj9[i25];
        for (int i53 = 0; i53 < i25; i53++) {
            pj9VarArr[i53] = (hg3Var.g.E0.get(i53) || hg3Var.g.I.contains(Integer.valueOf(((int[]) qy4Var.b)[i53])) || (((int[]) qy4Var.b)[i53] != -2 && ca4VarArr[i53] == null)) ? null : pj9.c;
        }
        hg3Var.g.getClass();
        cg3 cg3Var4 = hg3Var.g;
        if (cg3Var4.w.a != 0) {
            int i54 = 0;
            int i55 = 0;
            int i56 = -1;
            while (true) {
                if (i54 < qy4Var.a) {
                    int i57 = ((int[]) qy4Var.b)[i54];
                    ca4 ca4Var = ca4VarArr[i54];
                    if (i57 != 1) {
                        if (ca4Var != null) {
                            break;
                        }
                    } else if (ca4Var != null && ca4Var.length() == 1) {
                        if (hg3.j(cg3Var4, iArr3[i54][((acc[]) qy4Var.c)[i54].b(ca4Var.c())][ca4Var.j(0)], ca4Var.n())) {
                            i55++;
                            i56 = i54;
                        }
                    }
                    i54++;
                } else if (i55 == 1) {
                    int i58 = cg3Var4.w.b ? 1 : 2;
                    pj9 pj9Var = pj9VarArr[i56];
                    pj9VarArr[i56] = new pj9(i58, pj9Var != null && pj9Var.b);
                }
            }
        }
        Pair create = Pair.create(pj9VarArr, ca4VarArr);
        ca4[] ca4VarArr2 = (ca4[]) create.second;
        int length7 = ca4VarArr2.length;
        List[] listArr = new List[length7];
        for (int i59 = 0; i59 < ca4VarArr2.length; i59++) {
            ca4 ca4Var2 = ca4VarArr2[i59];
            if (ca4Var2 != null) {
                ii9Var = yu5.u(ca4Var2);
            } else {
                wu5 wu5Var = yu5.b;
                ii9Var = ii9.e;
            }
            listArr[i59] = ii9Var;
        }
        vu5 vu5Var2 = new vu5(4);
        int i60 = 0;
        while (true) {
            int i61 = qy4Var.a;
            acc[] accVarArr4 = (acc[]) qy4Var.c;
            if (i60 >= i61) {
                break;
            }
            acc accVar7 = accVarArr4[i60];
            int i62 = 0;
            while (i62 < accVar7.a) {
                zbc a4 = accVar7.a(i62);
                int i63 = accVarArr4[i60].a(i62).a;
                int[] iArr24 = new int[i63];
                int i64 = 0;
                int i65 = 0;
                while (i65 < i63) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) qy4Var.e)[i60][i62][i65] & 7) == 4) {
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
                    String str8 = accVarArr4[i67].a(i62).d[copyOf[i68]].t;
                    int i70 = i69 + 1;
                    if (i69 == 0) {
                        str7 = str8;
                    } else {
                        z4 |= !Objects.equals(str7, str8);
                    }
                    i66 = Math.min(i66, ((int[][][]) qy4Var.e)[i67][i62][i68] & 24);
                    i68++;
                    i69 = i70;
                    copyOf = iArr25;
                }
                if (z4) {
                    i66 = Math.min(i66, ((int[]) qy4Var.d)[i67]);
                }
                boolean z5 = i66 != 0;
                int i71 = a4.a;
                int[] iArr26 = new int[i71];
                boolean[] zArr = new boolean[i71];
                int i72 = 0;
                while (i72 < a4.a) {
                    iArr26[i72] = ((int[][][]) qy4Var.e)[i67][i62][i72] & 7;
                    int i73 = 0;
                    boolean z6 = false;
                    while (i73 < length7) {
                        List list = listArr3[i73];
                        int i74 = length7;
                        acc accVar8 = accVar7;
                        int i75 = 0;
                        while (true) {
                            if (i75 < list.size()) {
                                ca4 ca4Var3 = (ca4) list.get(i75);
                                int i76 = i75;
                                if (ca4Var3.c().equals(a4) && ca4Var3.u(i72) != -1) {
                                    z6 = true;
                                    break;
                                }
                                i75 = i76 + 1;
                            }
                        }
                        i73++;
                        length7 = i74;
                        accVar7 = accVar8;
                    }
                    zArr[i72] = z6;
                    i72++;
                    accVar7 = accVar7;
                }
                vu5Var2.c(new kcc(a4, z5, iArr26, zArr));
                i62++;
                listArr = listArr3;
                i60 = i67;
                length7 = length7;
                accVar7 = accVar7;
            }
            i60++;
        }
        acc accVar9 = (acc) qy4Var.f;
        for (int i77 = 0; i77 < accVar9.a; i77++) {
            zbc a5 = accVar9.a(i77);
            int[] iArr27 = new int[a5.a];
            Arrays.fill(iArr27, 0);
            vu5Var2.c(new kcc(a5, false, iArr27, new boolean[a5.a]));
        }
        jcc jccVar = new jcc((pj9[]) create.first, (ca4[]) create.second, new lcc(vu5Var2.f()), qy4Var);
        for (int i78 = 0; i78 < jccVar.b; i78++) {
            boolean q2 = jccVar.q(i78);
            ca4[] ca4VarArr3 = (ca4[]) jccVar.d;
            if (q2) {
                k7f.p(ca4VarArr3[i78] != null || this.j[i78].b == -2);
            } else {
                k7f.p(ca4VarArr3[i78] == null);
            }
        }
        for (ca4 ca4Var4 : (ca4[]) jccVar.d) {
            if (ca4Var4 != null) {
                ca4Var4.q(f);
                ca4Var4.h(z);
            }
        }
        return jccVar;
    }
}
