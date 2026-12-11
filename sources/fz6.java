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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fz6 {
    public final fr6 a;
    public final Object b;
    public final o0a[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public gz6 g;
    public final boolean[] h;
    public final boolean[] i;
    public final ei0[] j;
    public final uf3 k;
    public final o57 l;
    public fz6 m;
    public aac n;
    public jac o;
    public long p;

    public fz6(ei0[] ei0VarArr, long j, uf3 uf3Var, x27 x27Var, o57 o57Var, gz6 gz6Var, jac jacVar) {
        this.j = ei0VarArr;
        this.p = j;
        this.k = uf3Var;
        this.l = o57Var;
        b57 b57Var = gz6Var.a;
        Object obj = b57Var.a;
        this.b = obj;
        this.g = gz6Var;
        this.n = aac.d;
        this.o = jacVar;
        this.c = new o0a[ei0VarArr.length];
        this.h = new boolean[ei0VarArr.length];
        this.i = new boolean[ei0VarArr.length];
        long j2 = gz6Var.b;
        o57Var.getClass();
        int i = io8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        b57 a = b57Var.a(pair.second);
        n57 n57Var = (n57) o57Var.e.get(obj2);
        n57Var.getClass();
        o57Var.h.add(n57Var);
        m57 m57Var = (m57) o57Var.g.get(n57Var);
        if (m57Var != null) {
            m57Var.a.f(m57Var.b);
        }
        n57Var.c.add(a);
        fr6 c = n57Var.a.c(a, x27Var, j2);
        o57Var.d.put(c, n57Var);
        o57Var.c();
        this.a = c;
    }

    public final long a(jac jacVar, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        ei0[] ei0VarArr;
        boolean[] zArr3;
        o0a[] o0aVarArr;
        m94[] m94VarArr = (m94[]) jacVar.d;
        int i = 0;
        while (true) {
            int i2 = jacVar.b;
            zArr2 = this.i;
            boolean z2 = true;
            if (i >= i2) {
                break;
            }
            if (z || !jacVar.p(this.o, i)) {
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
            o0aVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (ei0VarArr[i3].b == -2) {
                o0aVarArr[i3] = null;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = jacVar;
        c();
        long c = this.a.c(m94VarArr, zArr3, o0aVarArr, zArr, j);
        for (int i4 = 0; i4 < ei0VarArr.length; i4++) {
            if (ei0VarArr[i4].b == -2 && this.o.q(i4)) {
                o0aVarArr[i4] = new j54();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < o0aVarArr.length; i5++) {
            if (o0aVarArr[i5] != null) {
                g5f.p(jacVar.q(i5));
                if (ei0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                g5f.p(m94VarArr[i5] == null);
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
            jac jacVar = this.o;
            if (i >= jacVar.b) {
                return;
            }
            boolean q = jacVar.q(i);
            m94 m94Var = ((m94[]) this.o.d)[i];
            if (q && m94Var != null) {
                m94Var.l();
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
            jac jacVar = this.o;
            if (i >= jacVar.b) {
                return;
            }
            boolean q = jacVar.q(i);
            m94 m94Var = ((m94[]) this.o.d)[i];
            if (q && m94Var != null) {
                m94Var.enable();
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

    public final void f(float f, j0c j0cVar, boolean z) {
        this.e = true;
        this.n = this.a.q();
        jac j = j(f, j0cVar, z);
        gz6 gz6Var = this.g;
        long j2 = gz6Var.b;
        long j3 = gz6Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        gz6 gz6Var2 = this.g;
        this.p = (gz6Var2.b - a) + j4;
        this.g = gz6Var2.b(a, gz6Var2.c);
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
        o57 o57Var = this.l;
        fr6 fr6Var = this.a;
        try {
            IdentityHashMap identityHashMap = o57Var.d;
            n57 n57Var = (n57) identityHashMap.remove(fr6Var);
            n57Var.getClass();
            n57Var.a.o(fr6Var);
            n57Var.c.remove(fr6Var.a);
            if (!identityHashMap.isEmpty()) {
                o57Var.c();
            }
            o57Var.d(n57Var);
        } catch (RuntimeException e) {
            hod.d("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final jac j(float f, j0c j0cVar, boolean z) {
        int i;
        pf3 pf3Var;
        boolean z2;
        int i2;
        int[] iArr;
        Context context;
        String str;
        pf3 pf3Var2;
        int i3;
        l94[] l94VarArr;
        String str2;
        int[] iArr2;
        aac[] aacVarArr;
        int[][][] iArr3;
        int i4;
        int i5;
        int[] iArr4;
        sc3 sc3Var;
        dh9 f2;
        dh9 dh9Var;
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
        uf3 uf3Var = this.k;
        ei0[] ei0VarArr = this.j;
        aac aacVar = this.n;
        uf3Var.getClass();
        int i8 = 1;
        int[] iArr7 = new int[ei0VarArr.length + 1];
        int length = ei0VarArr.length + 1;
        z9c[][] z9cVarArr = new z9c[length][];
        int[][][] iArr8 = new int[ei0VarArr.length + 1][][];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = aacVar.a;
            z9cVarArr[i9] = new z9c[i10];
            iArr8[i9] = new int[i10][];
        }
        int length2 = ei0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i11 = 0; i11 < length2; i11++) {
            iArr9[i11] = ei0VarArr[i11].H();
        }
        int i12 = 0;
        while (i12 < aacVar.a) {
            z9c a = aacVar.a(i12);
            int i13 = a.c == 5 ? i8 : 0;
            int length3 = ei0VarArr.length;
            int i14 = i8;
            int i15 = 0;
            int i16 = 0;
            while (i15 < ei0VarArr.length) {
                ei0 ei0Var = ei0VarArr[i15];
                aac aacVar2 = aacVar;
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
                aacVar = aacVar2;
                iArr7 = iArr10;
            }
            aac aacVar3 = aacVar;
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
            z9cVarArr[length3][i21] = a;
            iArr8[length3][i21] = iArr6;
            iArr11[length3] = i21 + 1;
            i12++;
            aacVar = aacVar3;
            iArr7 = iArr11;
            i8 = i14;
        }
        int[] iArr13 = iArr7;
        int i22 = i8;
        aac[] aacVarArr2 = new aac[ei0VarArr.length];
        String[] strArr = new String[ei0VarArr.length];
        int[] iArr14 = new int[ei0VarArr.length];
        for (int i23 = 0; i23 < ei0VarArr.length; i23++) {
            int i24 = iArr13[i23];
            aacVarArr2[i23] = new aac((z9c[]) nkc.V(i24, z9cVarArr[i23]));
            iArr8[i23] = (int[][]) nkc.V(i24, iArr8[i23]);
            strArr[i23] = ei0VarArr[i23].i();
            iArr14[i23] = ei0VarArr[i23].b;
        }
        int[] iArr15 = iArr14;
        ay4 ay4Var = new ay4(iArr15, aacVarArr2, iArr9, iArr8, new aac((z9c[]) nkc.V(iArr13[ei0VarArr.length], z9cVarArr[ei0VarArr.length])));
        uf3Var.h = Thread.currentThread();
        Boolean bool = uf3Var.k;
        if (bool == null && (context2 = uf3Var.d) != null) {
            bool = Boolean.valueOf(nkc.Q(context2));
            uf3Var.k = bool;
        }
        if (uf3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && uf3Var.i == null) {
            uf3Var.i = new qwa(uf3Var.d, new kf3(uf3Var, (byte) 0), bool);
        }
        int i25 = ay4Var.a;
        l94[] l94VarArr2 = new l94[i25];
        uf3.c(ay4Var, uf3Var.g, l94VarArr2);
        uf3.a(ay4Var, uf3Var.g, l94VarArr2);
        uf3.b(ay4Var, uf3Var.g, l94VarArr2);
        pf3 pf3Var3 = uf3Var.g;
        Context context3 = uf3Var.d;
        int i26 = ay4Var.a;
        Pair e = uf3.e(l94VarArr2, i22);
        if (e == null) {
            int i27 = 0;
            while (true) {
                if (i27 >= i26) {
                    i7 = 2;
                    z3 = false;
                    break;
                }
                if (2 == iArr15[i27] && aacVarArr2[i27].a > 0) {
                    i7 = 2;
                    z3 = true;
                    break;
                }
                i27++;
            }
            i = i26;
            pf3Var = pf3Var3;
            i2 = i7;
            context = context3;
            iArr = iArr9;
            z2 = 7;
            Pair l3 = uf3.l(1, ay4Var, iArr8, new tg((Object) uf3Var, (Object) pf3Var, z3, (Object) iArr9, (byte) 3), new j23((byte) 7));
            if (l3 != null) {
                l94VarArr2[((Integer) l3.second).intValue()] = (l94) l3.first;
            }
            e = l3;
        } else {
            i = i26;
            pf3Var = pf3Var3;
            z2 = 7;
            i2 = 2;
            iArr = iArr9;
            context = context3;
        }
        if (e == null) {
            str = null;
        } else {
            l94 l94Var = (l94) e.first;
            str = l94Var.a.d[l94Var.b[0]].d;
        }
        Pair e2 = uf3.e(l94VarArr2, i2);
        Pair e3 = uf3.e(l94VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (pf3Var.w.a == i2) {
                int i28 = i;
                pf3Var2 = pf3Var;
                i3 = i28;
                l94VarArr = l94VarArr2;
                str2 = str;
                l2 = null;
            } else {
                Point y = (!pf3Var.k || context == null) ? null : nkc.y(context);
                l94VarArr = l94VarArr2;
                int i29 = i;
                pf3Var2 = pf3Var;
                i3 = i29;
                str2 = str;
                l2 = uf3.l(i2, ay4Var, iArr8, new lu((Object) pf3Var2, (Object) str, (Object) iArr, (Object) y, (byte) 11), new j23((byte) 6));
            }
            Pair l4 = ((pf3Var2.E || l2 == null) && pf3Var2.w.a != i2) ? uf3.l(4, ay4Var, iArr8, new lv2(pf3Var2, (byte) 20), new j23((byte) 5)) : null;
            if (l4 != null) {
                l94VarArr[((Integer) l4.second).intValue()] = (l94) l4.first;
            } else if (l2 != null) {
                l94VarArr[((Integer) l2.second).intValue()] = (l94) l2.first;
            }
        } else {
            int i30 = i;
            pf3Var2 = pf3Var;
            i3 = i30;
            l94VarArr = l94VarArr2;
            str2 = str;
        }
        if (uf3.e(l94VarArr, 3) == null) {
            if (pf3Var2.w.a == 2) {
                l = null;
            } else {
                if (!pf3Var2.B || context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                    str3 = null;
                } else {
                    String str4 = nkc.a;
                    str3 = locale.toLanguageTag();
                }
                l = uf3.l(3, ay4Var, iArr8, new jw2((Object) pf3Var2, (Object) str2, (Object) str3, (byte) 5), new j23((byte) 8));
            }
            if (l != null) {
                l94VarArr[((Integer) l.second).intValue()] = (l94) l.first;
            }
        }
        int a2 = xz6.a(0, 0, 0, 0);
        if (pf3Var2.w.a == 2) {
            iArr2 = iArr15;
            aacVarArr = aacVarArr2;
            iArr3 = iArr8;
        } else {
            int i31 = nu5.c;
            mu5 mu5Var = new mu5(4);
            int i32 = 0;
            while (i32 < i25) {
                l94 l94Var2 = l94VarArr[i32];
                if (l94Var2 != null) {
                    z9c z9cVar = l94Var2.a;
                    if (!pf3Var2.E0.get(i32)) {
                        i5 = i32;
                        if (!pf3Var2.I.contains(Integer.valueOf(z9cVar.c))) {
                            mu5Var.f(z9cVar.b);
                            int i33 = 0;
                            while (true) {
                                int[] iArr16 = l94Var2.b;
                                iArr4 = iArr15;
                                if (i33 < iArr16.length) {
                                    String str5 = z9cVar.d[iArr16[i33]].n;
                                    if (str5 != null) {
                                        mu5Var.c(str5);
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
            nu5 g = mu5Var.g();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i34 = 0;
            while (i34 < i3) {
                if (iArr2[i34] != 5) {
                    i4 = i34;
                } else {
                    aac aacVar4 = aacVarArr2[i34];
                    i4 = i34;
                    int i35 = 0;
                    while (i35 < aacVar4.a) {
                        z9c a3 = aacVar4.a(i35);
                        arrayList.add(a3);
                        aac[] aacVarArr3 = aacVarArr2;
                        int[] iArr17 = (int[]) iArr8[i4][i35].clone();
                        aac aacVar5 = aacVar4;
                        int[][][] iArr18 = iArr8;
                        for (int i36 = 0; i36 < iArr17.length; i36++) {
                            String str6 = a3.d[i36].n;
                            if (str6 != null && !g.contains(str6)) {
                                iArr17[i36] = a2;
                            }
                        }
                        arrayList2.add(iArr17);
                        i35++;
                        aacVar4 = aacVar5;
                        aacVarArr2 = aacVarArr3;
                        iArr8 = iArr18;
                    }
                }
                i34 = i4 + 1;
                aacVarArr2 = aacVarArr2;
                iArr8 = iArr8;
            }
            aacVarArr = aacVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            z9c[] z9cVarArr2 = new z9c[size];
            g5f.p(arrayList.size() == size);
            arrayList.toArray(z9cVarArr2);
            aac aacVar6 = new aac(z9cVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2][];
            g5f.p(arrayList2.size() == size2);
            arrayList2.toArray(iArr19);
            for (int i37 = 0; i37 < i3; i37++) {
                if (iArr2[i37] == 5) {
                    l94 k = uf3.k(aacVar6, iArr19, pf3Var2);
                    l94VarArr[i37] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[aacVar6.b(k.a)], a2);
                }
            }
        }
        for (int i38 = 0; i38 < i3; i38++) {
            int i39 = iArr2[i38];
            if (i39 != 2 && i39 != 1 && i39 != 3 && i39 != 4 && i39 != 5 && l94VarArr[i38] == null) {
                l94VarArr[i38] = uf3.k(aacVarArr[i38], iArr3[i38], pf3Var2);
            }
        }
        uf3.c(ay4Var, uf3Var.g, l94VarArr);
        uf3.a(ay4Var, uf3Var.g, l94VarArr);
        uf3.b(ay4Var, uf3Var.g, l94VarArr);
        cjf cjfVar = uf3Var.e;
        sc3 sc3Var2 = uf3Var.b;
        sc3Var2.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (l94 l94Var3 : l94VarArr) {
            if (l94Var3 == null || l94Var3.b.length <= 1) {
                arrayList3.add(null);
            } else {
                yt5 p = bu5.p();
                p.c(new oa(0L, 0L));
                arrayList3.add(p);
            }
        }
        int length4 = l94VarArr.length;
        long[][] jArr = new long[length4][];
        for (int i40 = 0; i40 < l94VarArr.length; i40++) {
            l94 l94Var4 = l94VarArr[i40];
            if (l94Var4 == null) {
                jArr[i40] = new long[0];
            } else {
                int[] iArr20 = l94Var4.b;
                jArr[i40] = new long[iArr20.length];
                for (int i41 = 0; i41 < iArr20.length; i41++) {
                    long j = l94Var4.a.d[iArr20[i41]].k;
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
        l5e.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(eq7.b);
        ro7 ro7Var = new ro7();
        l5e.b(2, "expectedValuesPerKey");
        so7 so7Var = new so7(treeMap);
        so7Var.h = ro7Var;
        int i43 = 0;
        loop13: while (true) {
            if (i43 < length4) {
                long[] jArr5 = jArr[i43];
                if (jArr5.length <= 1) {
                    sc3Var = sc3Var2;
                    i6 = length4;
                    iArr5 = iArr21;
                } else {
                    int length5 = jArr5.length;
                    double[] dArr = new double[length5];
                    sc3Var = sc3Var2;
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
                        Map map = so7Var.e;
                        Collection collection = (Collection) map.get(valueOf);
                        if (collection == null) {
                            Collection m = so7Var.m();
                            if (!m.add(valueOf2)) {
                                k47.b("New Collection violated the Collection spec");
                                f2 = null;
                                break loop13;
                            }
                            so7Var.f++;
                            map.put(valueOf, m);
                        } else if (collection.add(valueOf2)) {
                            so7Var.f++;
                        }
                        i46 = i47;
                        d2 = d4;
                    }
                }
                i43++;
                length4 = i6;
                iArr21 = iArr5;
                sc3Var2 = sc3Var;
            } else {
                sc3Var = sc3Var2;
                int[] iArr22 = iArr21;
                Collection collection2 = so7Var.c;
                if (collection2 == null) {
                    collection2 = new q3(so7Var, (byte) 1);
                    so7Var.c = collection2;
                }
                bu5 q = bu5.q(collection2);
                for (int i48 = 0; i48 < q.size(); i48++) {
                    int intValue = ((Integer) q.get(i48)).intValue();
                    int i49 = iArr22[intValue] + 1;
                    iArr22[intValue] = i49;
                    jArr3[intValue] = jArr[intValue][i49];
                    pa.v(arrayList3, jArr3);
                }
                for (int i50 = 0; i50 < l94VarArr.length; i50++) {
                    if (arrayList3.get(i50) != null) {
                        jArr3[i50] = jArr3[i50] << 1;
                    }
                }
                pa.v(arrayList3, jArr3);
                yt5 p2 = bu5.p();
                for (int i51 = 0; i51 < arrayList3.size(); i51++) {
                    yt5 yt5Var = (yt5) arrayList3.get(i51);
                    p2.c(yt5Var == null ? dh9.e : yt5Var.f());
                }
                f2 = p2.f();
            }
        }
        m94[] m94VarArr = new m94[l94VarArr.length];
        for (int i52 = 0; i52 < l94VarArr.length; i52++) {
            l94 l94Var5 = l94VarArr[i52];
            if (l94Var5 != null) {
                int[] iArr23 = l94Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    z9c z9cVar2 = l94Var5.a;
                    m94VarArr[i52] = length6 == 1 ? new jn4(0, z9cVar2, new int[]{iArr23[0]}) : new pa(z9cVar2, iArr23, sc3Var, 10000L, 25000L, 25000L, (bu5) f2.get(i52));
                }
            }
        }
        ki9[] ki9VarArr = new ki9[i25];
        for (int i53 = 0; i53 < i25; i53++) {
            ki9VarArr[i53] = (uf3Var.g.E0.get(i53) || uf3Var.g.I.contains(Integer.valueOf(((int[]) ay4Var.b)[i53])) || (((int[]) ay4Var.b)[i53] != -2 && m94VarArr[i53] == null)) ? null : ki9.c;
        }
        uf3Var.g.getClass();
        pf3 pf3Var4 = uf3Var.g;
        if (pf3Var4.w.a != 0) {
            int i54 = 0;
            int i55 = 0;
            int i56 = -1;
            while (true) {
                if (i54 < ay4Var.a) {
                    int i57 = ((int[]) ay4Var.b)[i54];
                    m94 m94Var = m94VarArr[i54];
                    if (i57 != 1) {
                        if (m94Var != null) {
                            break;
                        }
                    } else if (m94Var != null && m94Var.length() == 1) {
                        if (uf3.j(pf3Var4, iArr3[i54][((aac[]) ay4Var.c)[i54].b(m94Var.c())][m94Var.j(0)], m94Var.n())) {
                            i55++;
                            i56 = i54;
                        }
                    }
                    i54++;
                } else if (i55 == 1) {
                    int i58 = pf3Var4.w.b ? 1 : 2;
                    ki9 ki9Var = ki9VarArr[i56];
                    ki9VarArr[i56] = new ki9(i58, ki9Var != null && ki9Var.b);
                }
            }
        }
        Pair create = Pair.create(ki9VarArr, m94VarArr);
        m94[] m94VarArr2 = (m94[]) create.second;
        int length7 = m94VarArr2.length;
        List[] listArr = new List[length7];
        for (int i59 = 0; i59 < m94VarArr2.length; i59++) {
            m94 m94Var2 = m94VarArr2[i59];
            if (m94Var2 != null) {
                dh9Var = bu5.u(m94Var2);
            } else {
                zt5 zt5Var = bu5.b;
                dh9Var = dh9.e;
            }
            listArr[i59] = dh9Var;
        }
        yt5 yt5Var2 = new yt5(4);
        int i60 = 0;
        while (true) {
            int i61 = ay4Var.a;
            aac[] aacVarArr4 = (aac[]) ay4Var.c;
            if (i60 >= i61) {
                break;
            }
            aac aacVar7 = aacVarArr4[i60];
            int i62 = 0;
            while (i62 < aacVar7.a) {
                z9c a4 = aacVar7.a(i62);
                int i63 = aacVarArr4[i60].a(i62).a;
                int[] iArr24 = new int[i63];
                int i64 = 0;
                int i65 = 0;
                while (i65 < i63) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) ay4Var.e)[i60][i62][i65] & 7) == 4) {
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
                    String str8 = aacVarArr4[i67].a(i62).d[copyOf[i68]].t;
                    int i70 = i69 + 1;
                    if (i69 == 0) {
                        str7 = str8;
                    } else {
                        z4 |= !Objects.equals(str7, str8);
                    }
                    i66 = Math.min(i66, ((int[][][]) ay4Var.e)[i67][i62][i68] & 24);
                    i68++;
                    i69 = i70;
                    copyOf = iArr25;
                }
                if (z4) {
                    i66 = Math.min(i66, ((int[]) ay4Var.d)[i67]);
                }
                boolean z5 = i66 != 0;
                int i71 = a4.a;
                int[] iArr26 = new int[i71];
                boolean[] zArr = new boolean[i71];
                int i72 = 0;
                while (i72 < a4.a) {
                    iArr26[i72] = ((int[][][]) ay4Var.e)[i67][i62][i72] & 7;
                    int i73 = 0;
                    boolean z6 = false;
                    while (i73 < length7) {
                        List list = listArr3[i73];
                        int i74 = length7;
                        aac aacVar8 = aacVar7;
                        int i75 = 0;
                        while (true) {
                            if (i75 < list.size()) {
                                m94 m94Var3 = (m94) list.get(i75);
                                int i76 = i75;
                                if (m94Var3.c().equals(a4) && m94Var3.u(i72) != -1) {
                                    z6 = true;
                                    break;
                                }
                                i75 = i76 + 1;
                            }
                        }
                        i73++;
                        length7 = i74;
                        aacVar7 = aacVar8;
                    }
                    zArr[i72] = z6;
                    i72++;
                    aacVar7 = aacVar7;
                }
                yt5Var2.c(new kac(a4, z5, iArr26, zArr));
                i62++;
                listArr = listArr3;
                i60 = i67;
                length7 = length7;
                aacVar7 = aacVar7;
            }
            i60++;
        }
        aac aacVar9 = (aac) ay4Var.f;
        for (int i77 = 0; i77 < aacVar9.a; i77++) {
            z9c a5 = aacVar9.a(i77);
            int[] iArr27 = new int[a5.a];
            Arrays.fill(iArr27, 0);
            yt5Var2.c(new kac(a5, false, iArr27, new boolean[a5.a]));
        }
        jac jacVar = new jac((ki9[]) create.first, (m94[]) create.second, new lac(yt5Var2.f()), ay4Var);
        for (int i78 = 0; i78 < jacVar.b; i78++) {
            boolean q2 = jacVar.q(i78);
            m94[] m94VarArr3 = (m94[]) jacVar.d;
            if (q2) {
                g5f.p(m94VarArr3[i78] != null || this.j[i78].b == -2);
            } else {
                g5f.p(m94VarArr3[i78] == null);
            }
        }
        for (m94 m94Var4 : (m94[]) jacVar.d) {
            if (m94Var4 != null) {
                m94Var4.q(f);
                m94Var4.h(z);
            }
        }
        return jacVar;
    }
}
