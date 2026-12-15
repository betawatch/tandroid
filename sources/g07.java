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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class g07 {
    public final es6 a;
    public final Object b;
    public final a2a[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public h07 g;
    public final boolean[] h;
    public final boolean[] i;
    public final ei0[] j;
    public final hg3 k;
    public final p67 l;
    public g07 m;
    public ecc n;
    public ncc o;
    public long p;

    public g07(ei0[] ei0VarArr, long j, hg3 hg3Var, y37 y37Var, p67 p67Var, h07 h07Var, ncc nccVar) {
        this.j = ei0VarArr;
        this.p = j;
        this.k = hg3Var;
        this.l = p67Var;
        c67 c67Var = h07Var.a;
        Object obj = c67Var.a;
        this.b = obj;
        this.g = h07Var;
        this.n = ecc.d;
        this.o = nccVar;
        this.c = new a2a[ei0VarArr.length];
        this.h = new boolean[ei0VarArr.length];
        this.i = new boolean[ei0VarArr.length];
        long j2 = h07Var.b;
        p67Var.getClass();
        int i = op8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        c67 a = c67Var.a(pair.second);
        o67 o67Var = (o67) p67Var.e.get(obj2);
        o67Var.getClass();
        p67Var.h.add(o67Var);
        n67 n67Var = (n67) p67Var.g.get(o67Var);
        if (n67Var != null) {
            n67Var.a.f(n67Var.b);
        }
        o67Var.c.add(a);
        es6 c = o67Var.a.c(a, y37Var, j2);
        p67Var.d.put(c, o67Var);
        p67Var.c();
        this.a = c;
    }

    public final long a(ncc nccVar, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        ei0[] ei0VarArr;
        boolean[] zArr3;
        a2a[] a2aVarArr;
        da4[] da4VarArr = (da4[]) nccVar.d;
        int i = 0;
        while (true) {
            int i2 = nccVar.b;
            zArr2 = this.i;
            boolean z2 = true;
            if (i >= i2) {
                break;
            }
            if (z || !nccVar.p(this.o, i)) {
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
            a2aVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (ei0VarArr[i3].b == -2) {
                a2aVarArr[i3] = null;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = nccVar;
        c();
        long e = this.a.e(da4VarArr, zArr3, a2aVarArr, zArr, j);
        for (int i4 = 0; i4 < ei0VarArr.length; i4++) {
            if (ei0VarArr[i4].b == -2 && this.o.q(i4)) {
                a2aVarArr[i4] = new a64();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < a2aVarArr.length; i5++) {
            if (a2aVarArr[i5] != null) {
                o7f.p(nccVar.q(i5));
                if (ei0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                o7f.p(da4VarArr[i5] == null);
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
            ncc nccVar = this.o;
            if (i >= nccVar.b) {
                return;
            }
            boolean q = nccVar.q(i);
            da4 da4Var = ((da4[]) this.o.d)[i];
            if (q && da4Var != null) {
                da4Var.l();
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
            ncc nccVar = this.o;
            if (i >= nccVar.b) {
                return;
            }
            boolean q = nccVar.q(i);
            da4 da4Var = ((da4[]) this.o.d)[i];
            if (q && da4Var != null) {
                da4Var.enable();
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

    public final void f(float f, l2c l2cVar, boolean z) {
        this.e = true;
        this.n = this.a.s();
        ncc j = j(f, l2cVar, z);
        h07 h07Var = this.g;
        long j2 = h07Var.b;
        long j3 = h07Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        h07 h07Var2 = this.g;
        this.p = (h07Var2.b - a) + j4;
        this.g = h07Var2.b(a, h07Var2.c);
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
        p67 p67Var = this.l;
        es6 es6Var = this.a;
        try {
            IdentityHashMap identityHashMap = p67Var.d;
            o67 o67Var = (o67) identityHashMap.remove(es6Var);
            o67Var.getClass();
            o67Var.a.o(es6Var);
            o67Var.c.remove(es6Var.a);
            if (!identityHashMap.isEmpty()) {
                p67Var.c();
            }
            p67Var.d(o67Var);
        } catch (RuntimeException e) {
            nqd.d("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final ncc j(float f, l2c l2cVar, boolean z) {
        int i;
        cg3 cg3Var;
        boolean z2;
        int i2;
        int[] iArr;
        Context context;
        String str;
        cg3 cg3Var2;
        int i3;
        ca4[] ca4VarArr;
        String str2;
        int[] iArr2;
        ecc[] eccVarArr;
        int[][][] iArr3;
        int i4;
        int i5;
        int[] iArr4;
        gd3 gd3Var;
        li9 f2;
        li9 li9Var;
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
        ecc eccVar = this.n;
        hg3Var.getClass();
        int i8 = 1;
        int[] iArr7 = new int[ei0VarArr.length + 1];
        int length = ei0VarArr.length + 1;
        dcc[][] dccVarArr = new dcc[length][];
        int[][][] iArr8 = new int[ei0VarArr.length + 1][][];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = eccVar.a;
            dccVarArr[i9] = new dcc[i10];
            iArr8[i9] = new int[i10][];
        }
        int length2 = ei0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i11 = 0; i11 < length2; i11++) {
            iArr9[i11] = ei0VarArr[i11].H();
        }
        int i12 = 0;
        while (i12 < eccVar.a) {
            dcc a = eccVar.a(i12);
            int i13 = a.c == 5 ? i8 : 0;
            int length3 = ei0VarArr.length;
            int i14 = i8;
            int i15 = 0;
            int i16 = 0;
            while (i15 < ei0VarArr.length) {
                ei0 ei0Var = ei0VarArr[i15];
                ecc eccVar2 = eccVar;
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
                eccVar = eccVar2;
                iArr7 = iArr10;
            }
            ecc eccVar3 = eccVar;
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
            dccVarArr[length3][i21] = a;
            iArr8[length3][i21] = iArr6;
            iArr11[length3] = i21 + 1;
            i12++;
            eccVar = eccVar3;
            iArr7 = iArr11;
            i8 = i14;
        }
        int[] iArr13 = iArr7;
        int i22 = i8;
        ecc[] eccVarArr2 = new ecc[ei0VarArr.length];
        String[] strArr = new String[ei0VarArr.length];
        int[] iArr14 = new int[ei0VarArr.length];
        for (int i23 = 0; i23 < ei0VarArr.length; i23++) {
            int i24 = iArr13[i23];
            eccVarArr2[i23] = new ecc((dcc[]) smc.V(i24, dccVarArr[i23]));
            iArr8[i23] = (int[][]) smc.V(i24, iArr8[i23]);
            strArr[i23] = ei0VarArr[i23].l();
            iArr14[i23] = ei0VarArr[i23].b;
        }
        int[] iArr15 = iArr14;
        ty4 ty4Var = new ty4(iArr15, eccVarArr2, iArr9, iArr8, new ecc((dcc[]) smc.V(iArr13[ei0VarArr.length], dccVarArr[ei0VarArr.length])));
        hg3Var.h = Thread.currentThread();
        Boolean bool = hg3Var.k;
        if (bool == null && (context2 = hg3Var.d) != null) {
            bool = Boolean.valueOf(smc.Q(context2));
            hg3Var.k = bool;
        }
        if (hg3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && hg3Var.i == null) {
            hg3Var.i = new fya(hg3Var.d, new xf3(hg3Var, (byte) 0), bool);
        }
        int i25 = ty4Var.a;
        ca4[] ca4VarArr2 = new ca4[i25];
        hg3.c(ty4Var, hg3Var.g, ca4VarArr2);
        hg3.a(ty4Var, hg3Var.g, ca4VarArr2);
        hg3.b(ty4Var, hg3Var.g, ca4VarArr2);
        cg3 cg3Var3 = hg3Var.g;
        Context context3 = hg3Var.d;
        int i26 = ty4Var.a;
        Pair e = hg3.e(ca4VarArr2, i22);
        if (e == null) {
            int i27 = 0;
            while (true) {
                if (i27 >= i26) {
                    i7 = 2;
                    z3 = false;
                    break;
                }
                if (2 == iArr15[i27] && eccVarArr2[i27].a > 0) {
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
            Pair l3 = hg3.l(1, ty4Var, iArr8, new ug((Object) hg3Var, (Object) cg3Var, z3, (Object) iArr9, (byte) 3), new v23((byte) 7));
            if (l3 != null) {
                ca4VarArr2[((Integer) l3.second).intValue()] = (ca4) l3.first;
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
            ca4 ca4Var = (ca4) e.first;
            str = ca4Var.a.d[ca4Var.b[0]].d;
        }
        Pair e2 = hg3.e(ca4VarArr2, i2);
        Pair e3 = hg3.e(ca4VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (cg3Var.w.a == i2) {
                int i28 = i;
                cg3Var2 = cg3Var;
                i3 = i28;
                ca4VarArr = ca4VarArr2;
                str2 = str;
                l2 = null;
            } else {
                Point y = (!cg3Var.k || context == null) ? null : smc.y(context);
                ca4VarArr = ca4VarArr2;
                int i29 = i;
                cg3Var2 = cg3Var;
                i3 = i29;
                str2 = str;
                l2 = hg3.l(i2, ty4Var, iArr8, new mu((Object) cg3Var2, (Object) str, (Object) iArr, (Object) y, (byte) 11), new v23((byte) 6));
            }
            Pair l4 = ((cg3Var2.E || l2 == null) && cg3Var2.w.a != i2) ? hg3.l(4, ty4Var, iArr8, new ow2(cg3Var2, (byte) 19), new v23((byte) 5)) : null;
            if (l4 != null) {
                ca4VarArr[((Integer) l4.second).intValue()] = (ca4) l4.first;
            } else if (l2 != null) {
                ca4VarArr[((Integer) l2.second).intValue()] = (ca4) l2.first;
            }
        } else {
            int i30 = i;
            cg3Var2 = cg3Var;
            i3 = i30;
            ca4VarArr = ca4VarArr2;
            str2 = str;
        }
        if (hg3.e(ca4VarArr, 3) == null) {
            if (cg3Var2.w.a == 2) {
                l = null;
            } else {
                if (!cg3Var2.B || context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                    str3 = null;
                } else {
                    String str4 = smc.a;
                    str3 = locale.toLanguageTag();
                }
                l = hg3.l(3, ty4Var, iArr8, new ww2((Object) cg3Var2, (Object) str2, (Object) str3, (byte) 5), new v23((byte) 8));
            }
            if (l != null) {
                ca4VarArr[((Integer) l.second).intValue()] = (ca4) l.first;
            }
        }
        int a2 = g37.a(0, 0, 0, 0);
        if (cg3Var2.w.a == 2) {
            iArr2 = iArr15;
            eccVarArr = eccVarArr2;
            iArr3 = iArr8;
        } else {
            int i31 = nv5.c;
            mv5 mv5Var = new mv5(4);
            int i32 = 0;
            while (i32 < i25) {
                ca4 ca4Var2 = ca4VarArr[i32];
                if (ca4Var2 != null) {
                    dcc dccVar = ca4Var2.a;
                    if (!cg3Var2.E0.get(i32)) {
                        i5 = i32;
                        if (!cg3Var2.I.contains(Integer.valueOf(dccVar.c))) {
                            mv5Var.f(dccVar.b);
                            int i33 = 0;
                            while (true) {
                                int[] iArr16 = ca4Var2.b;
                                iArr4 = iArr15;
                                if (i33 < iArr16.length) {
                                    String str5 = dccVar.d[iArr16[i33]].n;
                                    if (str5 != null) {
                                        mv5Var.c(str5);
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
            nv5 g = mv5Var.g();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i34 = 0;
            while (i34 < i3) {
                if (iArr2[i34] != 5) {
                    i4 = i34;
                } else {
                    ecc eccVar4 = eccVarArr2[i34];
                    i4 = i34;
                    int i35 = 0;
                    while (i35 < eccVar4.a) {
                        dcc a3 = eccVar4.a(i35);
                        arrayList.add(a3);
                        ecc[] eccVarArr3 = eccVarArr2;
                        int[] iArr17 = (int[]) iArr8[i4][i35].clone();
                        ecc eccVar5 = eccVar4;
                        int[][][] iArr18 = iArr8;
                        for (int i36 = 0; i36 < iArr17.length; i36++) {
                            String str6 = a3.d[i36].n;
                            if (str6 != null && !g.contains(str6)) {
                                iArr17[i36] = a2;
                            }
                        }
                        arrayList2.add(iArr17);
                        i35++;
                        eccVar4 = eccVar5;
                        eccVarArr2 = eccVarArr3;
                        iArr8 = iArr18;
                    }
                }
                i34 = i4 + 1;
                eccVarArr2 = eccVarArr2;
                iArr8 = iArr8;
            }
            eccVarArr = eccVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            dcc[] dccVarArr2 = new dcc[size];
            o7f.p(arrayList.size() == size);
            arrayList.toArray(dccVarArr2);
            ecc eccVar6 = new ecc(dccVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2][];
            o7f.p(arrayList2.size() == size2);
            arrayList2.toArray(iArr19);
            for (int i37 = 0; i37 < i3; i37++) {
                if (iArr2[i37] == 5) {
                    ca4 k = hg3.k(eccVar6, iArr19, cg3Var2);
                    ca4VarArr[i37] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[eccVar6.b(k.a)], a2);
                }
            }
        }
        for (int i38 = 0; i38 < i3; i38++) {
            int i39 = iArr2[i38];
            if (i39 != 2 && i39 != 1 && i39 != 3 && i39 != 4 && i39 != 5 && ca4VarArr[i38] == null) {
                ca4VarArr[i38] = hg3.k(eccVarArr[i38], iArr3[i38], cg3Var2);
            }
        }
        hg3.c(ty4Var, hg3Var.g, ca4VarArr);
        hg3.a(ty4Var, hg3Var.g, ca4VarArr);
        hg3.b(ty4Var, hg3Var.g, ca4VarArr);
        ilf ilfVar = hg3Var.e;
        gd3 gd3Var2 = hg3Var.b;
        gd3Var2.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (ca4 ca4Var3 : ca4VarArr) {
            if (ca4Var3 == null || ca4Var3.b.length <= 1) {
                arrayList3.add(null);
            } else {
                yu5 p = bv5.p();
                p.c(new pa(0L, 0L));
                arrayList3.add(p);
            }
        }
        int length4 = ca4VarArr.length;
        long[][] jArr = new long[length4][];
        for (int i40 = 0; i40 < ca4VarArr.length; i40++) {
            ca4 ca4Var4 = ca4VarArr[i40];
            if (ca4Var4 == null) {
                jArr[i40] = new long[0];
            } else {
                int[] iArr20 = ca4Var4.b;
                jArr[i40] = new long[iArr20.length];
                for (int i41 = 0; i41 < iArr20.length; i41++) {
                    long j = ca4Var4.a.d[iArr20[i41]].k;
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
        w7e.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(gr7.b);
        tp7 tp7Var = new tp7();
        w7e.b(2, "expectedValuesPerKey");
        up7 up7Var = new up7(treeMap);
        up7Var.h = tp7Var;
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
                        Map map = up7Var.e;
                        Collection collection = (Collection) map.get(valueOf);
                        if (collection == null) {
                            Collection m = up7Var.m();
                            if (!m.add(valueOf2)) {
                                l57.a("New Collection violated the Collection spec");
                                f2 = null;
                                break loop13;
                            }
                            up7Var.f++;
                            map.put(valueOf, m);
                        } else if (collection.add(valueOf2)) {
                            up7Var.f++;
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
                Collection collection2 = up7Var.c;
                if (collection2 == null) {
                    collection2 = new q3(up7Var, (byte) 1);
                    up7Var.c = collection2;
                }
                bv5 q = bv5.q(collection2);
                for (int i48 = 0; i48 < q.size(); i48++) {
                    int intValue = ((Integer) q.get(i48)).intValue();
                    int i49 = iArr22[intValue] + 1;
                    iArr22[intValue] = i49;
                    jArr3[intValue] = jArr[intValue][i49];
                    qa.v(arrayList3, jArr3);
                }
                for (int i50 = 0; i50 < ca4VarArr.length; i50++) {
                    if (arrayList3.get(i50) != null) {
                        jArr3[i50] = jArr3[i50] << 1;
                    }
                }
                qa.v(arrayList3, jArr3);
                yu5 p2 = bv5.p();
                for (int i51 = 0; i51 < arrayList3.size(); i51++) {
                    yu5 yu5Var = (yu5) arrayList3.get(i51);
                    p2.c(yu5Var == null ? li9.e : yu5Var.f());
                }
                f2 = p2.f();
            }
        }
        da4[] da4VarArr = new da4[ca4VarArr.length];
        for (int i52 = 0; i52 < ca4VarArr.length; i52++) {
            ca4 ca4Var5 = ca4VarArr[i52];
            if (ca4Var5 != null) {
                int[] iArr23 = ca4Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    dcc dccVar2 = ca4Var5.a;
                    da4VarArr[i52] = length6 == 1 ? new ao4(0, dccVar2, new int[]{iArr23[0]}) : new qa(dccVar2, iArr23, gd3Var, 10000L, 25000L, 25000L, (bv5) f2.get(i52));
                }
            }
        }
        sj9[] sj9VarArr = new sj9[i25];
        for (int i53 = 0; i53 < i25; i53++) {
            sj9VarArr[i53] = (hg3Var.g.E0.get(i53) || hg3Var.g.I.contains(Integer.valueOf(((int[]) ty4Var.b)[i53])) || (((int[]) ty4Var.b)[i53] != -2 && da4VarArr[i53] == null)) ? null : sj9.c;
        }
        hg3Var.g.getClass();
        cg3 cg3Var4 = hg3Var.g;
        if (cg3Var4.w.a != 0) {
            int i54 = 0;
            int i55 = 0;
            int i56 = -1;
            while (true) {
                if (i54 < ty4Var.a) {
                    int i57 = ((int[]) ty4Var.b)[i54];
                    da4 da4Var = da4VarArr[i54];
                    if (i57 != 1) {
                        if (da4Var != null) {
                            break;
                        }
                    } else if (da4Var != null && da4Var.length() == 1) {
                        if (hg3.j(cg3Var4, iArr3[i54][((ecc[]) ty4Var.c)[i54].b(da4Var.c())][da4Var.j(0)], da4Var.n())) {
                            i55++;
                            i56 = i54;
                        }
                    }
                    i54++;
                } else if (i55 == 1) {
                    int i58 = cg3Var4.w.b ? 1 : 2;
                    sj9 sj9Var = sj9VarArr[i56];
                    sj9VarArr[i56] = new sj9(i58, sj9Var != null && sj9Var.b);
                }
            }
        }
        Pair create = Pair.create(sj9VarArr, da4VarArr);
        da4[] da4VarArr2 = (da4[]) create.second;
        int length7 = da4VarArr2.length;
        List[] listArr = new List[length7];
        for (int i59 = 0; i59 < da4VarArr2.length; i59++) {
            da4 da4Var2 = da4VarArr2[i59];
            if (da4Var2 != null) {
                li9Var = bv5.u(da4Var2);
            } else {
                zu5 zu5Var = bv5.b;
                li9Var = li9.e;
            }
            listArr[i59] = li9Var;
        }
        yu5 yu5Var2 = new yu5(4);
        int i60 = 0;
        while (true) {
            int i61 = ty4Var.a;
            ecc[] eccVarArr4 = (ecc[]) ty4Var.c;
            if (i60 >= i61) {
                break;
            }
            ecc eccVar7 = eccVarArr4[i60];
            int i62 = 0;
            while (i62 < eccVar7.a) {
                dcc a4 = eccVar7.a(i62);
                int i63 = eccVarArr4[i60].a(i62).a;
                int[] iArr24 = new int[i63];
                int i64 = 0;
                int i65 = 0;
                while (i65 < i63) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) ty4Var.e)[i60][i62][i65] & 7) == 4) {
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
                    String str8 = eccVarArr4[i67].a(i62).d[copyOf[i68]].t;
                    int i70 = i69 + 1;
                    if (i69 == 0) {
                        str7 = str8;
                    } else {
                        z4 |= !Objects.equals(str7, str8);
                    }
                    i66 = Math.min(i66, ((int[][][]) ty4Var.e)[i67][i62][i68] & 24);
                    i68++;
                    i69 = i70;
                    copyOf = iArr25;
                }
                if (z4) {
                    i66 = Math.min(i66, ((int[]) ty4Var.d)[i67]);
                }
                boolean z5 = i66 != 0;
                int i71 = a4.a;
                int[] iArr26 = new int[i71];
                boolean[] zArr = new boolean[i71];
                int i72 = 0;
                while (i72 < a4.a) {
                    iArr26[i72] = ((int[][][]) ty4Var.e)[i67][i62][i72] & 7;
                    int i73 = 0;
                    boolean z6 = false;
                    while (i73 < length7) {
                        List list = listArr3[i73];
                        int i74 = length7;
                        ecc eccVar8 = eccVar7;
                        int i75 = 0;
                        while (true) {
                            if (i75 < list.size()) {
                                da4 da4Var3 = (da4) list.get(i75);
                                int i76 = i75;
                                if (da4Var3.c().equals(a4) && da4Var3.u(i72) != -1) {
                                    z6 = true;
                                    break;
                                }
                                i75 = i76 + 1;
                            }
                        }
                        i73++;
                        length7 = i74;
                        eccVar7 = eccVar8;
                    }
                    zArr[i72] = z6;
                    i72++;
                    eccVar7 = eccVar7;
                }
                yu5Var2.c(new occ(a4, z5, iArr26, zArr));
                i62++;
                listArr = listArr3;
                i60 = i67;
                length7 = length7;
                eccVar7 = eccVar7;
            }
            i60++;
        }
        ecc eccVar9 = (ecc) ty4Var.f;
        for (int i77 = 0; i77 < eccVar9.a; i77++) {
            dcc a5 = eccVar9.a(i77);
            int[] iArr27 = new int[a5.a];
            Arrays.fill(iArr27, 0);
            yu5Var2.c(new occ(a5, false, iArr27, new boolean[a5.a]));
        }
        ncc nccVar = new ncc((sj9[]) create.first, (da4[]) create.second, new pcc(yu5Var2.f()), ty4Var);
        for (int i78 = 0; i78 < nccVar.b; i78++) {
            boolean q2 = nccVar.q(i78);
            da4[] da4VarArr3 = (da4[]) nccVar.d;
            if (q2) {
                o7f.p(da4VarArr3[i78] != null || this.j[i78].b == -2);
            } else {
                o7f.p(da4VarArr3[i78] == null);
            }
        }
        for (da4 da4Var4 : (da4[]) nccVar.d) {
            if (da4Var4 != null) {
                da4Var4.q(f);
                da4Var4.h(z);
            }
        }
        return nccVar;
    }
}
