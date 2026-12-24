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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class i17 {
    public final ht6 a;
    public final Object b;
    public final t3a[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public j17 g;
    public final boolean[] h;
    public final boolean[] i;
    public final ei0[] j;
    public final eg3 k;
    public final s77 l;
    public i17 m;
    public tec n;
    public bs6 o;
    public long p;

    public i17(ei0[] ei0VarArr, long j, eg3 eg3Var, ue3 ue3Var, s77 s77Var, j17 j17Var, bs6 bs6Var) {
        this.j = ei0VarArr;
        this.p = j;
        this.k = eg3Var;
        this.l = s77Var;
        f77 f77Var = j17Var.a;
        Object obj = f77Var.a;
        this.b = obj;
        this.g = j17Var;
        this.n = tec.d;
        this.o = bs6Var;
        this.c = new t3a[ei0VarArr.length];
        this.h = new boolean[ei0VarArr.length];
        this.i = new boolean[ei0VarArr.length];
        long j2 = j17Var.b;
        s77Var.getClass();
        int i = er8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        f77 a = f77Var.a(pair.second);
        r77 r77Var = (r77) s77Var.e.get(obj2);
        r77Var.getClass();
        s77Var.h.add(r77Var);
        q77 q77Var = (q77) s77Var.g.get(r77Var);
        if (q77Var != null) {
            q77Var.a.f(q77Var.b);
        }
        r77Var.c.add(a);
        ht6 c = r77Var.a.c(a, ue3Var, j2);
        s77Var.d.put(c, r77Var);
        s77Var.c();
        this.a = c;
    }

    public final long a(bs6 bs6Var, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        ei0[] ei0VarArr;
        boolean[] zArr3;
        t3a[] t3aVarArr;
        aa4[] aa4VarArr = (aa4[]) bs6Var.d;
        int i = 0;
        while (true) {
            int i2 = bs6Var.b;
            zArr2 = this.i;
            boolean z2 = true;
            if (i >= i2) {
                break;
            }
            if (z || !bs6Var.q(this.o, i)) {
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
            t3aVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (ei0VarArr[i3].b == -2) {
                t3aVarArr[i3] = null;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = bs6Var;
        c();
        long c = this.a.c(aa4VarArr, zArr3, t3aVarArr, zArr, j);
        for (int i4 = 0; i4 < ei0VarArr.length; i4++) {
            if (ei0VarArr[i4].b == -2 && this.o.r(i4)) {
                t3aVarArr[i4] = new y54();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < t3aVarArr.length; i5++) {
            if (t3aVarArr[i5] != null) {
                vaf.p(bs6Var.r(i5));
                if (ei0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                vaf.p(aa4VarArr[i5] == null);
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
            bs6 bs6Var = this.o;
            if (i >= bs6Var.b) {
                return;
            }
            boolean r = bs6Var.r(i);
            aa4 aa4Var = ((aa4[]) this.o.d)[i];
            if (r && aa4Var != null) {
                aa4Var.l();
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
            bs6 bs6Var = this.o;
            if (i >= bs6Var.b) {
                return;
            }
            boolean r = bs6Var.r(i);
            aa4 aa4Var = ((aa4[]) this.o.d)[i];
            if (r && aa4Var != null) {
                aa4Var.enable();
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

    public final void f(float f, y4c y4cVar, boolean z) {
        this.e = true;
        this.n = this.a.s();
        bs6 j = j(f, y4cVar, z);
        j17 j17Var = this.g;
        long j2 = j17Var.b;
        long j3 = j17Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        j17 j17Var2 = this.g;
        this.p = (j17Var2.b - a) + j4;
        this.g = j17Var2.b(a, j17Var2.c);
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
        s77 s77Var = this.l;
        ht6 ht6Var = this.a;
        try {
            IdentityHashMap identityHashMap = s77Var.d;
            r77 r77Var = (r77) identityHashMap.remove(ht6Var);
            r77Var.getClass();
            r77Var.a.o(ht6Var);
            r77Var.c.remove(ht6Var.a);
            if (!identityHashMap.isEmpty()) {
                s77Var.c();
            }
            s77Var.d(r77Var);
        } catch (RuntimeException e) {
            rtd.d("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final bs6 j(float f, y4c y4cVar, boolean z) {
        int i;
        zf3 zf3Var;
        boolean z2;
        int i2;
        int[] iArr;
        Context context;
        String str;
        zf3 zf3Var2;
        int i3;
        z94[] z94VarArr;
        String str2;
        int[] iArr2;
        tec[] tecVarArr;
        int[][][] iArr3;
        int i4;
        int i5;
        int[] iArr4;
        gk9 f2;
        gk9 gk9Var;
        int i6;
        int[] iArr5;
        long[][] jArr;
        String str3;
        Pair l;
        CaptioningManager captioningManager;
        Locale locale;
        Pair l2;
        int i7;
        boolean z3;
        Context context2;
        int[] iArr6;
        eg3 eg3Var = this.k;
        ei0[] ei0VarArr = this.j;
        tec tecVar = this.n;
        eg3Var.getClass();
        int i8 = 1;
        int[] iArr7 = new int[ei0VarArr.length + 1];
        int length = ei0VarArr.length + 1;
        sec[][] secVarArr = new sec[length][];
        int[][][] iArr8 = new int[ei0VarArr.length + 1][][];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = tecVar.a;
            secVarArr[i9] = new sec[i10];
            iArr8[i9] = new int[i10][];
        }
        int length2 = ei0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i11 = 0; i11 < length2; i11++) {
            iArr9[i11] = ei0VarArr[i11].H();
        }
        int i12 = 0;
        while (i12 < tecVar.a) {
            sec a = tecVar.a(i12);
            int i13 = a.c == 5 ? i8 : 0;
            int length3 = ei0VarArr.length;
            int i14 = i8;
            int i15 = 0;
            int i16 = 0;
            while (i15 < ei0VarArr.length) {
                ei0 ei0Var = ei0VarArr[i15];
                tec tecVar2 = tecVar;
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
                tecVar = tecVar2;
                iArr7 = iArr10;
            }
            tec tecVar3 = tecVar;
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
            secVarArr[length3][i21] = a;
            iArr8[length3][i21] = iArr6;
            iArr11[length3] = i21 + 1;
            i12++;
            tecVar = tecVar3;
            iArr7 = iArr11;
            i8 = i14;
        }
        int[] iArr13 = iArr7;
        int i22 = i8;
        tec[] tecVarArr2 = new tec[ei0VarArr.length];
        String[] strArr = new String[ei0VarArr.length];
        int[] iArr14 = new int[ei0VarArr.length];
        for (int i23 = 0; i23 < ei0VarArr.length; i23++) {
            int i24 = iArr13[i23];
            tecVarArr2[i23] = new tec((sec[]) spc.V(i24, secVarArr[i23]));
            iArr8[i23] = (int[][]) spc.V(i24, iArr8[i23]);
            strArr[i23] = ei0VarArr[i23].l();
            iArr14[i23] = ei0VarArr[i23].b;
        }
        int[] iArr15 = iArr14;
        xy4 xy4Var = new xy4(iArr15, tecVarArr2, iArr9, iArr8, new tec((sec[]) spc.V(iArr13[ei0VarArr.length], secVarArr[ei0VarArr.length])));
        eg3Var.h = Thread.currentThread();
        Boolean bool = eg3Var.k;
        if (bool == null && (context2 = eg3Var.d) != null) {
            bool = Boolean.valueOf(spc.Q(context2));
            eg3Var.k = bool;
        }
        if (eg3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && eg3Var.i == null) {
            eg3Var.i = new d0b(eg3Var.d, new uf3(eg3Var, (byte) 0), bool);
        }
        int i25 = xy4Var.a;
        z94[] z94VarArr2 = new z94[i25];
        eg3.c(xy4Var, eg3Var.g, z94VarArr2);
        eg3.a(xy4Var, eg3Var.g, z94VarArr2);
        eg3.b(xy4Var, eg3Var.g, z94VarArr2);
        zf3 zf3Var3 = eg3Var.g;
        Context context3 = eg3Var.d;
        int i26 = xy4Var.a;
        Pair e = eg3.e(z94VarArr2, i22);
        if (e == null) {
            int i27 = 0;
            while (true) {
                if (i27 >= i26) {
                    i7 = 2;
                    z3 = false;
                    break;
                }
                if (2 == iArr15[i27] && tecVarArr2[i27].a > 0) {
                    i7 = 2;
                    z3 = true;
                    break;
                }
                i27++;
            }
            i = i26;
            zf3Var = zf3Var3;
            i2 = i7;
            context = context3;
            iArr = iArr9;
            z2 = 7;
            Pair l3 = eg3.l(1, xy4Var, iArr8, new ug((Object) eg3Var, (Object) zf3Var, z3, (Object) iArr9, (byte) 3), new t23((byte) 7));
            if (l3 != null) {
                z94VarArr2[((Integer) l3.second).intValue()] = (z94) l3.first;
            }
            e = l3;
        } else {
            i = i26;
            zf3Var = zf3Var3;
            z2 = 7;
            i2 = 2;
            iArr = iArr9;
            context = context3;
        }
        if (e == null) {
            str = null;
        } else {
            z94 z94Var = (z94) e.first;
            str = z94Var.a.d[z94Var.b[0]].d;
        }
        Pair e2 = eg3.e(z94VarArr2, i2);
        Pair e3 = eg3.e(z94VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (zf3Var.w.a == i2) {
                int i28 = i;
                zf3Var2 = zf3Var;
                i3 = i28;
                z94VarArr = z94VarArr2;
                str2 = str;
                l2 = null;
            } else {
                Point y = (!zf3Var.k || context == null) ? null : spc.y(context);
                z94VarArr = z94VarArr2;
                int i29 = i;
                zf3Var2 = zf3Var;
                i3 = i29;
                str2 = str;
                l2 = eg3.l(i2, xy4Var, iArr8, new mu((Object) zf3Var2, (Object) str, (Object) iArr, (Object) y, (byte) 11), new t23((byte) 6));
            }
            Pair l4 = ((zf3Var2.E || l2 == null) && zf3Var2.w.a != i2) ? eg3.l(4, xy4Var, iArr8, new uv2(zf3Var2, (byte) 20), new t23((byte) 5)) : null;
            if (l4 != null) {
                z94VarArr[((Integer) l4.second).intValue()] = (z94) l4.first;
            } else if (l2 != null) {
                z94VarArr[((Integer) l2.second).intValue()] = (z94) l2.first;
            }
        } else {
            int i30 = i;
            zf3Var2 = zf3Var;
            i3 = i30;
            z94VarArr = z94VarArr2;
            str2 = str;
        }
        if (eg3.e(z94VarArr, 3) == null) {
            if (zf3Var2.w.a == 2) {
                l = null;
            } else {
                if (!zf3Var2.B || context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                    str3 = null;
                } else {
                    String str4 = spc.a;
                    str3 = locale.toLanguageTag();
                }
                l = eg3.l(3, xy4Var, iArr8, new tw2((Object) zf3Var2, (Object) str2, (Object) str3, (byte) 5), new t23((byte) 8));
            }
            if (l != null) {
                z94VarArr[((Integer) l.second).intValue()] = (z94) l.first;
            }
        }
        int a2 = j47.a(0, 0, 0, 0);
        if (zf3Var2.w.a == 2) {
            iArr2 = iArr15;
            tecVarArr = tecVarArr2;
            iArr3 = iArr8;
        } else {
            int i31 = xv5.c;
            wv5 wv5Var = new wv5(4);
            int i32 = 0;
            while (i32 < i25) {
                z94 z94Var2 = z94VarArr[i32];
                if (z94Var2 != null) {
                    sec secVar = z94Var2.a;
                    if (!zf3Var2.E0.get(i32)) {
                        i5 = i32;
                        if (!zf3Var2.I.contains(Integer.valueOf(secVar.c))) {
                            wv5Var.f(secVar.b);
                            int i33 = 0;
                            while (true) {
                                int[] iArr16 = z94Var2.b;
                                iArr4 = iArr15;
                                if (i33 < iArr16.length) {
                                    String str5 = secVar.d[iArr16[i33]].n;
                                    if (str5 != null) {
                                        wv5Var.c(str5);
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
            xv5 g = wv5Var.g();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i34 = 0;
            while (i34 < i3) {
                if (iArr2[i34] != 5) {
                    i4 = i34;
                } else {
                    tec tecVar4 = tecVarArr2[i34];
                    i4 = i34;
                    int i35 = 0;
                    while (i35 < tecVar4.a) {
                        sec a3 = tecVar4.a(i35);
                        arrayList.add(a3);
                        tec[] tecVarArr3 = tecVarArr2;
                        int[] iArr17 = (int[]) iArr8[i4][i35].clone();
                        tec tecVar5 = tecVar4;
                        int[][][] iArr18 = iArr8;
                        for (int i36 = 0; i36 < iArr17.length; i36++) {
                            String str6 = a3.d[i36].n;
                            if (str6 != null && !g.contains(str6)) {
                                iArr17[i36] = a2;
                            }
                        }
                        arrayList2.add(iArr17);
                        i35++;
                        tecVar4 = tecVar5;
                        tecVarArr2 = tecVarArr3;
                        iArr8 = iArr18;
                    }
                }
                i34 = i4 + 1;
                tecVarArr2 = tecVarArr2;
                iArr8 = iArr8;
            }
            tecVarArr = tecVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            sec[] secVarArr2 = new sec[size];
            vaf.p(arrayList.size() == size);
            arrayList.toArray(secVarArr2);
            tec tecVar6 = new tec(secVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2][];
            vaf.p(arrayList2.size() == size2);
            arrayList2.toArray(iArr19);
            for (int i37 = 0; i37 < i3; i37++) {
                if (iArr2[i37] == 5) {
                    z94 k = eg3.k(tecVar6, iArr19, zf3Var2);
                    z94VarArr[i37] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[tecVar6.b(k.a)], a2);
                }
            }
        }
        for (int i38 = 0; i38 < i3; i38++) {
            int i39 = iArr2[i38];
            if (i39 != 2 && i39 != 1 && i39 != 3 && i39 != 4 && i39 != 5 && z94VarArr[i38] == null) {
                z94VarArr[i38] = eg3.k(tecVarArr[i38], iArr3[i38], zf3Var2);
            }
        }
        eg3.c(xy4Var, eg3Var.g, z94VarArr);
        eg3.a(xy4Var, eg3Var.g, z94VarArr);
        eg3.b(xy4Var, eg3Var.g, z94VarArr);
        rof rofVar = eg3Var.e;
        bd3 bd3Var = eg3Var.b;
        bd3Var.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (z94 z94Var3 : z94VarArr) {
            if (z94Var3 == null || z94Var3.b.length <= 1) {
                arrayList3.add(null);
            } else {
                iv5 p = lv5.p();
                p.c(new pa(0L, 0L));
                arrayList3.add(p);
            }
        }
        int length4 = z94VarArr.length;
        long[][] jArr2 = new long[length4][];
        for (int i40 = 0; i40 < z94VarArr.length; i40++) {
            z94 z94Var4 = z94VarArr[i40];
            if (z94Var4 == null) {
                jArr2[i40] = new long[0];
            } else {
                int[] iArr20 = z94Var4.b;
                jArr2[i40] = new long[iArr20.length];
                for (int i41 = 0; i41 < iArr20.length; i41++) {
                    long j = z94Var4.a.d[iArr20[i41]].k;
                    long[] jArr3 = jArr2[i40];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr3[i41] = j;
                }
                Arrays.sort(jArr2[i40]);
            }
        }
        int[] iArr21 = new int[length4];
        long[] jArr4 = new long[length4];
        for (int i42 = 0; i42 < length4; i42++) {
            long[] jArr5 = jArr2[i42];
            jArr4[i42] = jArr5.length == 0 ? 0L : jArr5[0];
        }
        qa.v(arrayList3, jArr4);
        uae.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(is7.b);
        vq7 vq7Var = new vq7();
        uae.b(2, "expectedValuesPerKey");
        wq7 wq7Var = new wq7(treeMap);
        wq7Var.h = vq7Var;
        int i43 = 0;
        loop13: while (true) {
            if (i43 < length4) {
                long[] jArr6 = jArr2[i43];
                if (jArr6.length <= 1) {
                    i6 = length4;
                    iArr5 = iArr21;
                    jArr = jArr2;
                } else {
                    int length5 = jArr6.length;
                    double[] dArr = new double[length5];
                    i6 = length4;
                    int i44 = 0;
                    while (true) {
                        long[] jArr7 = jArr2[i43];
                        iArr5 = iArr21;
                        double d = 0.0d;
                        jArr = jArr2;
                        if (i44 >= jArr7.length) {
                            break;
                        }
                        long j2 = jArr7[i44];
                        if (j2 != -1) {
                            d = Math.log(j2);
                        }
                        dArr[i44] = d;
                        i44++;
                        iArr21 = iArr5;
                        jArr2 = jArr;
                    }
                    int i45 = length5 - 1;
                    double d2 = dArr[i45] - dArr[0];
                    int i46 = 0;
                    while (i46 < i45) {
                        double d3 = dArr[i46];
                        int i47 = i46 + 1;
                        Double valueOf = Double.valueOf(d2 == 0.0d ? 1.0d : (((d3 + dArr[i47]) * 0.5d) - dArr[0]) / d2);
                        double d4 = d2;
                        Integer valueOf2 = Integer.valueOf(i43);
                        Map map = wq7Var.e;
                        Collection collection = (Collection) map.get(valueOf);
                        if (collection == null) {
                            Collection m = wq7Var.m();
                            if (!m.add(valueOf2)) {
                                o67.b("New Collection violated the Collection spec");
                                f2 = null;
                                break loop13;
                            }
                            wq7Var.f++;
                            map.put(valueOf, m);
                        } else if (collection.add(valueOf2)) {
                            wq7Var.f++;
                        }
                        d2 = d4;
                        i46 = i47;
                    }
                }
                i43++;
                length4 = i6;
                iArr21 = iArr5;
                jArr2 = jArr;
            } else {
                int[] iArr22 = iArr21;
                long[][] jArr8 = jArr2;
                Collection collection2 = wq7Var.c;
                if (collection2 == null) {
                    collection2 = new q3(wq7Var, (byte) 1);
                    wq7Var.c = collection2;
                }
                lv5 q = lv5.q(collection2);
                for (int i48 = 0; i48 < q.size(); i48++) {
                    int intValue = ((Integer) q.get(i48)).intValue();
                    int i49 = iArr22[intValue] + 1;
                    iArr22[intValue] = i49;
                    jArr4[intValue] = jArr8[intValue][i49];
                    qa.v(arrayList3, jArr4);
                }
                for (int i50 = 0; i50 < z94VarArr.length; i50++) {
                    if (arrayList3.get(i50) != null) {
                        jArr4[i50] = jArr4[i50] << 1;
                    }
                }
                qa.v(arrayList3, jArr4);
                iv5 p2 = lv5.p();
                for (int i51 = 0; i51 < arrayList3.size(); i51++) {
                    iv5 iv5Var = (iv5) arrayList3.get(i51);
                    p2.c(iv5Var == null ? gk9.e : iv5Var.f());
                }
                f2 = p2.f();
            }
        }
        aa4[] aa4VarArr = new aa4[z94VarArr.length];
        for (int i52 = 0; i52 < z94VarArr.length; i52++) {
            z94 z94Var5 = z94VarArr[i52];
            if (z94Var5 != null) {
                int[] iArr23 = z94Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    sec secVar2 = z94Var5.a;
                    aa4VarArr[i52] = length6 == 1 ? new xn4(0, secVar2, new int[]{iArr23[0]}) : new qa(secVar2, iArr23, bd3Var, (lv5) f2.get(i52));
                }
            }
        }
        nl9[] nl9VarArr = new nl9[i25];
        for (int i53 = 0; i53 < i25; i53++) {
            nl9VarArr[i53] = (eg3Var.g.E0.get(i53) || eg3Var.g.I.contains(Integer.valueOf(((int[]) xy4Var.b)[i53])) || (((int[]) xy4Var.b)[i53] != -2 && aa4VarArr[i53] == null)) ? null : nl9.c;
        }
        eg3Var.g.getClass();
        zf3 zf3Var4 = eg3Var.g;
        if (zf3Var4.w.a != 0) {
            int i54 = 0;
            int i55 = 0;
            int i56 = -1;
            while (true) {
                if (i54 < xy4Var.a) {
                    int i57 = ((int[]) xy4Var.b)[i54];
                    aa4 aa4Var = aa4VarArr[i54];
                    if (i57 != 1) {
                        if (aa4Var != null) {
                            break;
                        }
                    } else if (aa4Var != null && aa4Var.length() == 1) {
                        if (eg3.j(zf3Var4, iArr3[i54][((tec[]) xy4Var.c)[i54].b(aa4Var.c())][aa4Var.j(0)], aa4Var.n())) {
                            i55++;
                            i56 = i54;
                        }
                    }
                    i54++;
                } else if (i55 == 1) {
                    int i58 = zf3Var4.w.b ? 1 : 2;
                    nl9 nl9Var = nl9VarArr[i56];
                    nl9VarArr[i56] = new nl9(i58, nl9Var != null && nl9Var.b);
                }
            }
        }
        Pair create = Pair.create(nl9VarArr, aa4VarArr);
        aa4[] aa4VarArr2 = (aa4[]) create.second;
        int length7 = aa4VarArr2.length;
        List[] listArr = new List[length7];
        for (int i59 = 0; i59 < aa4VarArr2.length; i59++) {
            aa4 aa4Var2 = aa4VarArr2[i59];
            if (aa4Var2 != null) {
                gk9Var = lv5.u(aa4Var2);
            } else {
                jv5 jv5Var = lv5.b;
                gk9Var = gk9.e;
            }
            listArr[i59] = gk9Var;
        }
        iv5 iv5Var2 = new iv5(4);
        int i60 = 0;
        while (true) {
            int i61 = xy4Var.a;
            tec[] tecVarArr4 = (tec[]) xy4Var.c;
            if (i60 >= i61) {
                break;
            }
            tec tecVar7 = tecVarArr4[i60];
            int i62 = 0;
            while (i62 < tecVar7.a) {
                sec a4 = tecVar7.a(i62);
                int i63 = tecVarArr4[i60].a(i62).a;
                int[] iArr24 = new int[i63];
                int i64 = 0;
                int i65 = 0;
                while (i65 < i63) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) xy4Var.e)[i60][i62][i65] & 7) == 4) {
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
                    String str8 = tecVarArr4[i67].a(i62).d[copyOf[i68]].t;
                    int i70 = i69 + 1;
                    if (i69 == 0) {
                        str7 = str8;
                    } else {
                        z4 |= !Objects.equals(str7, str8);
                    }
                    i66 = Math.min(i66, ((int[][][]) xy4Var.e)[i67][i62][i68] & 24);
                    i68++;
                    i69 = i70;
                    copyOf = iArr25;
                }
                if (z4) {
                    i66 = Math.min(i66, ((int[]) xy4Var.d)[i67]);
                }
                boolean z5 = i66 != 0;
                int i71 = a4.a;
                int[] iArr26 = new int[i71];
                boolean[] zArr = new boolean[i71];
                int i72 = 0;
                while (i72 < a4.a) {
                    iArr26[i72] = ((int[][][]) xy4Var.e)[i67][i62][i72] & 7;
                    int i73 = 0;
                    boolean z6 = false;
                    while (i73 < length7) {
                        List list = listArr3[i73];
                        int i74 = length7;
                        tec tecVar8 = tecVar7;
                        int i75 = 0;
                        while (true) {
                            if (i75 < list.size()) {
                                aa4 aa4Var3 = (aa4) list.get(i75);
                                int i76 = i75;
                                if (aa4Var3.c().equals(a4) && aa4Var3.u(i72) != -1) {
                                    z6 = true;
                                    break;
                                }
                                i75 = i76 + 1;
                            }
                        }
                        i73++;
                        length7 = i74;
                        tecVar7 = tecVar8;
                    }
                    zArr[i72] = z6;
                    i72++;
                    tecVar7 = tecVar7;
                }
                iv5Var2.c(new cfc(a4, z5, iArr26, zArr));
                i62++;
                listArr = listArr3;
                i60 = i67;
                length7 = length7;
                tecVar7 = tecVar7;
            }
            i60++;
        }
        tec tecVar9 = (tec) xy4Var.f;
        for (int i77 = 0; i77 < tecVar9.a; i77++) {
            sec a5 = tecVar9.a(i77);
            int[] iArr27 = new int[a5.a];
            Arrays.fill(iArr27, 0);
            iv5Var2.c(new cfc(a5, false, iArr27, new boolean[a5.a]));
        }
        bs6 bs6Var = new bs6((nl9[]) create.first, (aa4[]) create.second, new dfc(iv5Var2.f()), xy4Var);
        for (int i78 = 0; i78 < bs6Var.b; i78++) {
            boolean r = bs6Var.r(i78);
            aa4[] aa4VarArr3 = (aa4[]) bs6Var.d;
            if (r) {
                vaf.p(aa4VarArr3[i78] != null || this.j[i78].b == -2);
            } else {
                vaf.p(aa4VarArr3[i78] == null);
            }
        }
        for (aa4 aa4Var4 : (aa4[]) bs6Var.d) {
            if (aa4Var4 != null) {
                aa4Var4.q(f);
                aa4Var4.h(z);
            }
        }
        return bs6Var;
    }
}
