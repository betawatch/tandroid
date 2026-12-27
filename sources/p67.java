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
import java.util.TreeMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class p67 {
    public final ny6 a;
    public final Object b;
    public final v9a[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public q67 g;
    public final boolean[] h;
    public final boolean[] i;
    public final nj0[] j;
    public final aj3 k;
    public final wc7 l;
    public p67 m;
    public j4e n;
    public s4e o;
    public long p;

    public p67(nj0[] nj0VarArr, long j, aj3 aj3Var, s63 s63Var, wc7 wc7Var, q67 q67Var, s4e s4eVar) {
        this.j = nj0VarArr;
        this.p = j;
        this.k = aj3Var;
        this.l = wc7Var;
        jc7 jc7Var = q67Var.a;
        Object obj = jc7Var.a;
        this.b = obj;
        this.g = q67Var;
        this.n = j4e.d;
        this.o = s4eVar;
        this.c = new v9a[nj0VarArr.length];
        this.h = new boolean[nj0VarArr.length];
        this.i = new boolean[nj0VarArr.length];
        long j2 = q67Var.b;
        wc7Var.getClass();
        int i = nw8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        jc7 a = jc7Var.a(pair.second);
        vc7 vc7Var = (vc7) wc7Var.e.get(obj2);
        vc7Var.getClass();
        wc7Var.h.add(vc7Var);
        uc7 uc7Var = (uc7) wc7Var.g.get(vc7Var);
        if (uc7Var != null) {
            uc7Var.a.f(uc7Var.b);
        }
        vc7Var.c.add(a);
        ny6 c = vc7Var.a.c(a, s63Var, j2);
        wc7Var.d.put(c, vc7Var);
        wc7Var.c();
        this.a = c;
    }

    public final long a(s4e s4eVar, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        nj0[] nj0VarArr;
        boolean[] zArr3;
        v9a[] v9aVarArr;
        fe4[] fe4VarArr = (fe4[]) s4eVar.d;
        int i = 0;
        while (true) {
            int i2 = s4eVar.b;
            zArr2 = this.i;
            boolean z2 = true;
            if (i >= i2) {
                break;
            }
            if (z || !s4eVar.p(this.o, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        int i3 = 0;
        while (true) {
            nj0VarArr = this.j;
            int length = nj0VarArr.length;
            zArr3 = zArr2;
            v9aVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (nj0VarArr[i3].b == -2) {
                v9aVarArr[i3] = null;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = s4eVar;
        c();
        long e = this.a.e(fe4VarArr, zArr3, v9aVarArr, zArr, j);
        for (int i4 = 0; i4 < nj0VarArr.length; i4++) {
            if (nj0VarArr[i4].b == -2 && this.o.q(i4)) {
                v9aVarArr[i4] = new t94();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < v9aVarArr.length; i5++) {
            if (v9aVarArr[i5] != null) {
                v2h.q(s4eVar.q(i5));
                if (nj0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                v2h.q(fe4VarArr[i5] == null);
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
            s4e s4eVar = this.o;
            if (i >= s4eVar.b) {
                return;
            }
            boolean q = s4eVar.q(i);
            fe4 fe4Var = ((fe4[]) this.o.d)[i];
            if (q && fe4Var != null) {
                fe4Var.l();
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
            s4e s4eVar = this.o;
            if (i >= s4eVar.b) {
                return;
            }
            boolean q = s4eVar.q(i);
            fe4 fe4Var = ((fe4[]) this.o.d)[i];
            if (q && fe4Var != null) {
                fe4Var.enable();
            }
            i++;
        }
    }

    public final long d() {
        if (!this.e) {
            return this.g.b;
        }
        long t = this.f ? this.a.t() : Long.MIN_VALUE;
        return t == Long.MIN_VALUE ? this.g.e : t;
    }

    public final long e() {
        return this.g.b + this.p;
    }

    public final void f(float f, nud nudVar, boolean z) {
        this.e = true;
        this.n = this.a.r();
        s4e j = j(f, nudVar, z);
        q67 q67Var = this.g;
        long j2 = q67Var.b;
        long j3 = q67Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        q67 q67Var2 = this.g;
        this.p = (q67Var2.b - a) + j4;
        this.g = q67Var2.b(a, q67Var2.c);
    }

    public final boolean g() {
        if (this.e) {
            return !this.f || this.a.t() == Long.MIN_VALUE;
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
        wc7 wc7Var = this.l;
        ny6 ny6Var = this.a;
        try {
            IdentityHashMap identityHashMap = wc7Var.d;
            vc7 vc7Var = (vc7) identityHashMap.remove(ny6Var);
            vc7Var.getClass();
            vc7Var.a.o(ny6Var);
            vc7Var.c.remove(ny6Var.a);
            if (!identityHashMap.isEmpty()) {
                wc7Var.c();
            }
            wc7Var.d(vc7Var);
        } catch (RuntimeException e) {
            flf.e("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final s4e j(float f, nud nudVar, boolean z) {
        int i;
        int[] iArr;
        Context context;
        String str;
        vi3 vi3Var;
        ee4[] ee4VarArr;
        int i2;
        String str2;
        int i3;
        int[] iArr2;
        j4e[] j4eVarArr;
        int[][][] iArr3;
        int[] iArr4;
        int i4;
        up9 up9Var;
        int i5;
        int[] iArr5;
        long[][] jArr;
        String str3;
        Pair l;
        CaptioningManager captioningManager;
        Locale locale;
        Pair l2;
        int i6;
        boolean z2;
        Context context2;
        int[] iArr6;
        aj3 aj3Var = this.k;
        nj0[] nj0VarArr = this.j;
        j4e j4eVar = this.n;
        aj3Var.getClass();
        int i7 = 1;
        int[] iArr7 = new int[nj0VarArr.length + 1];
        int length = nj0VarArr.length + 1;
        i4e[][] i4eVarArr = new i4e[length][];
        int[][][] iArr8 = new int[nj0VarArr.length + 1][][];
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = j4eVar.a;
            i4eVarArr[i8] = new i4e[i9];
            iArr8[i8] = new int[i9][];
        }
        int length2 = nj0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i10 = 0; i10 < length2; i10++) {
            iArr9[i10] = nj0VarArr[i10].H();
        }
        int i11 = 0;
        while (i11 < j4eVar.a) {
            i4e a = j4eVar.a(i11);
            int i12 = a.c == 5 ? i7 : 0;
            int length3 = nj0VarArr.length;
            int i13 = i7;
            int i14 = 0;
            int i15 = 0;
            while (i15 < nj0VarArr.length) {
                nj0 nj0Var = nj0VarArr[i15];
                j4e j4eVar2 = j4eVar;
                int[] iArr10 = iArr7;
                int i16 = i7;
                int i17 = 0;
                for (int i18 = 0; i18 < a.a; i18++) {
                    i17 = Math.max(i17, nj0Var.G(a.d[i18]) & 7);
                }
                int i19 = iArr10[i15] == 0 ? i16 : 0;
                if (i17 > i14 || (i17 == i14 && i12 != 0 && i13 == 0 && i19 != 0)) {
                    i14 = i17;
                    i13 = i19;
                    length3 = i15;
                }
                i15++;
                j4eVar = j4eVar2;
                iArr7 = iArr10;
                i7 = i16;
            }
            j4e j4eVar3 = j4eVar;
            int[] iArr11 = iArr7;
            int i20 = i7;
            if (length3 == nj0VarArr.length) {
                iArr6 = new int[a.a];
            } else {
                nj0 nj0Var2 = nj0VarArr[length3];
                int[] iArr12 = new int[a.a];
                for (int i21 = 0; i21 < a.a; i21++) {
                    iArr12[i21] = nj0Var2.G(a.d[i21]);
                }
                iArr6 = iArr12;
            }
            int i22 = iArr11[length3];
            i4eVarArr[length3][i22] = a;
            iArr8[length3][i22] = iArr6;
            iArr11[length3] = i22 + 1;
            i11++;
            j4eVar = j4eVar3;
            iArr7 = iArr11;
            i7 = i20;
        }
        int[] iArr13 = iArr7;
        int i23 = i7;
        char c = 7;
        j4e[] j4eVarArr2 = new j4e[nj0VarArr.length];
        String[] strArr = new String[nj0VarArr.length];
        int[] iArr14 = new int[nj0VarArr.length];
        for (int i24 = 0; i24 < nj0VarArr.length; i24++) {
            int i25 = iArr13[i24];
            j4eVarArr2[i24] = new j4e((i4e[]) ufe.Z(i25, i4eVarArr[i24]));
            iArr8[i24] = (int[][]) ufe.Z(i25, iArr8[i24]);
            strArr[i24] = nj0VarArr[i24].i();
            iArr14[i24] = nj0VarArr[i24].b;
        }
        int[] iArr15 = iArr14;
        s35 s35Var = new s35(iArr15, j4eVarArr2, iArr9, iArr8, new j4e((i4e[]) ufe.Z(iArr13[nj0VarArr.length], i4eVarArr[nj0VarArr.length])));
        aj3Var.h = Thread.currentThread();
        Boolean bool = aj3Var.k;
        if (bool == null && (context2 = aj3Var.d) != null) {
            bool = Boolean.valueOf(ufe.T(context2));
            aj3Var.k = bool;
        }
        if (aj3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && aj3Var.i == null) {
            aj3Var.i = new r6b(aj3Var.d, new ag3(aj3Var, (byte) 2), bool);
        }
        int i26 = s35Var.a;
        ee4[] ee4VarArr2 = new ee4[i26];
        aj3.c(s35Var, aj3Var.g, ee4VarArr2);
        aj3.a(s35Var, aj3Var.g, ee4VarArr2);
        aj3.b(s35Var, aj3Var.g, ee4VarArr2);
        vi3 vi3Var2 = aj3Var.g;
        Context context3 = aj3Var.d;
        int i27 = s35Var.a;
        Pair e = aj3.e(ee4VarArr2, i23);
        if (e == null) {
            int i28 = 0;
            while (true) {
                if (i28 >= i27) {
                    i6 = i27;
                    z2 = false;
                    break;
                }
                if (2 == iArr15[i28] && j4eVarArr2[i28].a > 0) {
                    i6 = i27;
                    z2 = true;
                    break;
                }
                i28++;
            }
            i = i6;
            iArr = iArr9;
            context = context3;
            Pair l3 = aj3.l(1, s35Var, iArr8, new uh((Object) aj3Var, (Object) vi3Var2, z2, (Object) iArr, (byte) 3), new u43((byte) 7));
            if (l3 != null) {
                ee4VarArr2[((Integer) l3.second).intValue()] = (ee4) l3.first;
            }
            e = l3;
            c = 7;
        } else {
            i = i27;
            iArr = iArr9;
            context = context3;
        }
        if (e == null) {
            str = null;
        } else {
            ee4 ee4Var = (ee4) e.first;
            str = ee4Var.a.d[ee4Var.b[0]].d;
        }
        Pair e2 = aj3.e(ee4VarArr2, 2);
        Pair e3 = aj3.e(ee4VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (vi3Var2.w.a == 2) {
                vi3Var = vi3Var2;
                ee4VarArr = ee4VarArr2;
                i2 = i26;
                str2 = str;
                l2 = null;
            } else {
                Point A = (!vi3Var2.k || context == null) ? null : ufe.A(context);
                i2 = i26;
                vi3Var = vi3Var2;
                ee4VarArr = ee4VarArr2;
                str2 = str;
                l2 = aj3.l(2, s35Var, iArr8, new mv((Object) vi3Var, (Object) str, (Object) iArr, (Object) A, (byte) 11), new u43((byte) 6));
            }
            Pair l4 = ((vi3Var.E || l2 == null) && vi3Var.w.a != 2) ? aj3.l(4, s35Var, iArr8, new qi3(vi3Var), new u43((byte) 5)) : null;
            if (l4 != null) {
                ee4VarArr[((Integer) l4.second).intValue()] = (ee4) l4.first;
            } else if (l2 != null) {
                ee4VarArr[((Integer) l2.second).intValue()] = (ee4) l2.first;
            }
        } else {
            vi3Var = vi3Var2;
            ee4VarArr = ee4VarArr2;
            i2 = i26;
            str2 = str;
        }
        if (aj3.e(ee4VarArr, 3) == null) {
            if (vi3Var.w.a == 2) {
                l = null;
            } else {
                if (!vi3Var.B || context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                    str3 = null;
                } else {
                    String str4 = ufe.a;
                    str3 = locale.toLanguageTag();
                }
                l = aj3.l(3, s35Var, iArr8, new vy2((Object) vi3Var, (Object) str2, (Object) str3, (byte) 5), new u43((byte) 8));
            }
            if (l != null) {
                ee4VarArr[((Integer) l.second).intValue()] = (ee4) l.first;
            }
        }
        int b = dd9.b(0, 0, 0, 0);
        if (vi3Var.w.a == 2) {
            iArr2 = iArr15;
            j4eVarArr = j4eVarArr2;
            iArr3 = iArr8;
            i3 = i;
        } else {
            int i29 = d16.c;
            c16 c16Var = new c16(4);
            int i30 = 0;
            while (i30 < i2) {
                ee4 ee4Var2 = ee4VarArr[i30];
                if (ee4Var2 != null) {
                    i4e i4eVar = ee4Var2.a;
                    if (!vi3Var.E0.get(i30) && !vi3Var.I.contains(Integer.valueOf(i4eVar.c))) {
                        c16Var.f(i4eVar.b);
                        int i31 = 0;
                        while (true) {
                            int[] iArr16 = ee4Var2.b;
                            i4 = i30;
                            if (i31 < iArr16.length) {
                                String str5 = i4eVar.d[iArr16[i31]].n;
                                if (str5 != null) {
                                    c16Var.c(str5);
                                }
                                i31++;
                                i30 = i4;
                            }
                        }
                        i30 = i4 + 1;
                    }
                }
                i4 = i30;
                i30 = i4 + 1;
            }
            d16 h = c16Var.h();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            i3 = i;
            int i32 = 0;
            while (i32 < i3) {
                int i33 = i32;
                if (iArr15[i32] != 5) {
                    iArr4 = iArr15;
                } else {
                    j4e j4eVar4 = j4eVarArr2[i33];
                    iArr4 = iArr15;
                    int i34 = 0;
                    while (i34 < j4eVar4.a) {
                        i4e a2 = j4eVar4.a(i34);
                        arrayList.add(a2);
                        j4e j4eVar5 = j4eVar4;
                        int[] iArr17 = (int[]) iArr8[i33][i34].clone();
                        j4e[] j4eVarArr3 = j4eVarArr2;
                        int[][][] iArr18 = iArr8;
                        for (int i35 = 0; i35 < iArr17.length; i35++) {
                            String str6 = a2.d[i35].n;
                            if (str6 != null && !h.contains(str6)) {
                                iArr17[i35] = b;
                            }
                        }
                        arrayList2.add(iArr17);
                        i34++;
                        j4eVarArr2 = j4eVarArr3;
                        j4eVar4 = j4eVar5;
                        iArr8 = iArr18;
                    }
                }
                i32 = i33 + 1;
                iArr15 = iArr4;
                j4eVarArr2 = j4eVarArr2;
                iArr8 = iArr8;
            }
            iArr2 = iArr15;
            j4eVarArr = j4eVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            i4e[] i4eVarArr2 = new i4e[size];
            v2h.q(arrayList.size() == size);
            arrayList.toArray(i4eVarArr2);
            j4e j4eVar6 = new j4e(i4eVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2][];
            v2h.q(arrayList2.size() == size2);
            arrayList2.toArray(iArr19);
            for (int i36 = 0; i36 < i3; i36++) {
                if (iArr2[i36] == 5) {
                    ee4 k = aj3.k(j4eVar6, iArr19, vi3Var);
                    ee4VarArr[i36] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[j4eVar6.b(k.a)], b);
                }
            }
        }
        for (int i37 = 0; i37 < i3; i37++) {
            int i38 = iArr2[i37];
            if (i38 != 2 && i38 != 1 && i38 != 3 && i38 != 4 && i38 != 5 && ee4VarArr[i37] == null) {
                ee4VarArr[i37] = aj3.k(j4eVarArr[i37], iArr3[i37], vi3Var);
            }
        }
        aj3.c(s35Var, aj3Var.g, ee4VarArr);
        aj3.a(s35Var, aj3Var.g, ee4VarArr);
        aj3.b(s35Var, aj3Var.g, ee4VarArr);
        gph gphVar = aj3Var.e;
        pf3 pf3Var = aj3Var.b;
        pf3Var.getClass();
        gphVar.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (ee4 ee4Var3 : ee4VarArr) {
            if (ee4Var3 == null || ee4Var3.b.length <= 1) {
                arrayList3.add(null);
            } else {
                p06 p = r06.p();
                p.c(new pa(0L, 0L));
                arrayList3.add(p);
            }
        }
        int length4 = ee4VarArr.length;
        long[][] jArr2 = new long[length4][];
        for (int i39 = 0; i39 < ee4VarArr.length; i39++) {
            ee4 ee4Var4 = ee4VarArr[i39];
            if (ee4Var4 == null) {
                jArr2[i39] = new long[0];
            } else {
                int[] iArr20 = ee4Var4.b;
                jArr2[i39] = new long[iArr20.length];
                for (int i40 = 0; i40 < iArr20.length; i40++) {
                    long j = ee4Var4.a.d[iArr20[i40]].k;
                    long[] jArr3 = jArr2[i39];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr3[i40] = j;
                }
                Arrays.sort(jArr2[i39]);
            }
        }
        int[] iArr21 = new int[length4];
        long[] jArr4 = new long[length4];
        for (int i41 = 0; i41 < length4; i41++) {
            long[] jArr5 = jArr2[i41];
            jArr4[i41] = jArr5.length == 0 ? 0L : jArr5[0];
        }
        qa.v(arrayList3, jArr4);
        l4g.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(dy7.b);
        hw7 hw7Var = new hw7();
        l4g.b(2, "expectedValuesPerKey");
        iw7 iw7Var = new iw7(treeMap);
        iw7Var.h = hw7Var;
        int i42 = 0;
        while (i42 < length4) {
            long[] jArr6 = jArr2[i42];
            if (jArr6.length <= 1) {
                i5 = length4;
                iArr5 = iArr21;
                jArr = jArr2;
            } else {
                int length5 = jArr6.length;
                double[] dArr = new double[length5];
                i5 = length4;
                int i43 = 0;
                while (true) {
                    long[] jArr7 = jArr2[i42];
                    iArr5 = iArr21;
                    double d = 0.0d;
                    jArr = jArr2;
                    if (i43 >= jArr7.length) {
                        break;
                    }
                    long j2 = jArr7[i43];
                    if (j2 != -1) {
                        d = Math.log(j2);
                    }
                    dArr[i43] = d;
                    i43++;
                    iArr21 = iArr5;
                    jArr2 = jArr;
                }
                int i44 = length5 - 1;
                double d2 = dArr[i44] - dArr[0];
                int i45 = 0;
                while (i45 < i44) {
                    double d3 = dArr[i45];
                    i45++;
                    iw7Var.n(Double.valueOf(d2 == 0.0d ? 1.0d : (((d3 + dArr[i45]) * 0.5d) - dArr[0]) / d2), Integer.valueOf(i42));
                    d2 = d2;
                }
            }
            i42++;
            length4 = i5;
            iArr21 = iArr5;
            jArr2 = jArr;
        }
        int[] iArr22 = iArr21;
        long[][] jArr8 = jArr2;
        Collection collection = iw7Var.c;
        if (collection == null) {
            collection = new q3(iw7Var, (byte) 1);
            iw7Var.c = collection;
        }
        r06 q = r06.q(collection);
        for (int i46 = 0; i46 < q.size(); i46++) {
            int intValue = ((Integer) q.get(i46)).intValue();
            int i47 = iArr22[intValue] + 1;
            iArr22[intValue] = i47;
            jArr4[intValue] = jArr8[intValue][i47];
            qa.v(arrayList3, jArr4);
        }
        for (int i48 = 0; i48 < ee4VarArr.length; i48++) {
            if (arrayList3.get(i48) != null) {
                jArr4[i48] = jArr4[i48] << 1;
            }
        }
        qa.v(arrayList3, jArr4);
        p06 p2 = r06.p();
        for (int i49 = 0; i49 < arrayList3.size(); i49++) {
            p06 p06Var = (p06) arrayList3.get(i49);
            p2.c(p06Var == null ? up9.e : p06Var.g());
        }
        up9 g = p2.g();
        fe4[] fe4VarArr = new fe4[ee4VarArr.length];
        for (int i50 = 0; i50 < ee4VarArr.length; i50++) {
            ee4 ee4Var5 = ee4VarArr[i50];
            if (ee4Var5 != null) {
                int[] iArr23 = ee4Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    i4e i4eVar2 = ee4Var5.a;
                    fe4VarArr[i50] = length6 == 1 ? new ps4(0, i4eVar2, new int[]{iArr23[0]}) : new qa(i4eVar2, iArr23, pf3Var, (r06) g.get(i50));
                }
            }
        }
        br9[] br9VarArr = new br9[i2];
        for (int i51 = 0; i51 < i2; i51++) {
            br9VarArr[i51] = (aj3Var.g.E0.get(i51) || aj3Var.g.I.contains(Integer.valueOf(((int[]) s35Var.b)[i51])) || (((int[]) s35Var.b)[i51] != -2 && fe4VarArr[i51] == null)) ? null : br9.c;
        }
        aj3Var.g.getClass();
        vi3 vi3Var3 = aj3Var.g;
        if (vi3Var3.w.a != 0) {
            int i52 = 0;
            int i53 = 0;
            int i54 = -1;
            while (true) {
                if (i52 < s35Var.a) {
                    int i55 = ((int[]) s35Var.b)[i52];
                    fe4 fe4Var = fe4VarArr[i52];
                    if (i55 != 1) {
                        if (fe4Var != null) {
                            break;
                        }
                    } else if (fe4Var != null && fe4Var.length() == 1) {
                        if (aj3.j(vi3Var3, iArr3[i52][((j4e[]) s35Var.c)[i52].b(fe4Var.c())][fe4Var.j(0)], fe4Var.n())) {
                            i53++;
                            i54 = i52;
                        }
                    }
                    i52++;
                } else if (i53 == 1) {
                    int i56 = vi3Var3.w.b ? 1 : 2;
                    br9 br9Var = br9VarArr[i54];
                    br9VarArr[i54] = new br9(i56, br9Var != null && br9Var.b);
                }
            }
        }
        Pair create = Pair.create(br9VarArr, fe4VarArr);
        fe4[] fe4VarArr2 = (fe4[]) create.second;
        int length7 = fe4VarArr2.length;
        List[] listArr = new List[length7];
        for (int i57 = 0; i57 < fe4VarArr2.length; i57++) {
            fe4 fe4Var2 = fe4VarArr2[i57];
            if (fe4Var2 != null) {
                up9Var = r06.u(fe4Var2);
            } else {
                uv4 uv4Var = r06.b;
                up9Var = up9.e;
            }
            listArr[i57] = up9Var;
        }
        p06 p06Var2 = new p06(4);
        int i58 = 0;
        while (true) {
            int i59 = s35Var.a;
            j4e[] j4eVarArr4 = (j4e[]) s35Var.c;
            if (i58 >= i59) {
                break;
            }
            j4e j4eVar7 = j4eVarArr4[i58];
            int i60 = 0;
            while (i60 < j4eVar7.a) {
                i4e a3 = j4eVar7.a(i60);
                int i61 = j4eVarArr4[i58].a(i60).a;
                int[] iArr24 = new int[i61];
                int i62 = 0;
                int i63 = 0;
                while (i63 < i61) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) s35Var.e)[i58][i60][i63] & 7) == 4) {
                        iArr24[i62] = i63;
                        i62++;
                    }
                    i63++;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                int[] copyOf = Arrays.copyOf(iArr24, i62);
                int i64 = 16;
                int i65 = i58;
                int i66 = 0;
                String str7 = null;
                boolean z3 = false;
                int i67 = 0;
                while (i66 < copyOf.length) {
                    int[] iArr25 = copyOf;
                    String str8 = j4eVarArr4[i65].a(i60).d[copyOf[i66]].t;
                    int i68 = i67 + 1;
                    if (i67 == 0) {
                        str7 = str8;
                    } else {
                        z3 |= !Objects.equals(str7, str8);
                    }
                    i64 = Math.min(i64, ((int[][][]) s35Var.e)[i65][i60][i66] & 24);
                    i66++;
                    i67 = i68;
                    copyOf = iArr25;
                }
                if (z3) {
                    i64 = Math.min(i64, ((int[]) s35Var.d)[i65]);
                }
                boolean z4 = i64 != 0;
                int i69 = a3.a;
                int[] iArr26 = new int[i69];
                boolean[] zArr = new boolean[i69];
                int i70 = 0;
                while (i70 < a3.a) {
                    iArr26[i70] = ((int[][][]) s35Var.e)[i65][i60][i70] & 7;
                    int i71 = 0;
                    boolean z5 = false;
                    while (i71 < length7) {
                        List list = listArr3[i71];
                        int i72 = length7;
                        j4e j4eVar8 = j4eVar7;
                        int i73 = 0;
                        while (true) {
                            if (i73 < list.size()) {
                                fe4 fe4Var3 = (fe4) list.get(i73);
                                int i74 = i73;
                                if (fe4Var3.c().equals(a3) && fe4Var3.u(i70) != -1) {
                                    z5 = true;
                                    break;
                                }
                                i73 = i74 + 1;
                            }
                        }
                        i71++;
                        length7 = i72;
                        j4eVar7 = j4eVar8;
                    }
                    zArr[i70] = z5;
                    i70++;
                    j4eVar7 = j4eVar7;
                }
                p06Var2.c(new t4e(a3, z4, iArr26, zArr));
                i60++;
                listArr = listArr3;
                i58 = i65;
                length7 = length7;
                j4eVar7 = j4eVar7;
            }
            i58++;
        }
        j4e j4eVar9 = (j4e) s35Var.f;
        for (int i75 = 0; i75 < j4eVar9.a; i75++) {
            i4e a4 = j4eVar9.a(i75);
            int[] iArr27 = new int[a4.a];
            Arrays.fill(iArr27, 0);
            p06Var2.c(new t4e(a4, false, iArr27, new boolean[a4.a]));
        }
        s4e s4eVar = new s4e((br9[]) create.first, (fe4[]) create.second, new u4e(p06Var2.g()), s35Var);
        for (int i76 = 0; i76 < s4eVar.b; i76++) {
            boolean q2 = s4eVar.q(i76);
            fe4[] fe4VarArr3 = (fe4[]) s4eVar.d;
            if (q2) {
                v2h.q(fe4VarArr3[i76] != null || this.j[i76].b == -2);
            } else {
                v2h.q(fe4VarArr3[i76] == null);
            }
        }
        for (fe4 fe4Var4 : (fe4[]) s4eVar.d) {
            if (fe4Var4 != null) {
                fe4Var4.q(f);
                fe4Var4.h(z);
            }
        }
        return s4eVar;
    }
}
