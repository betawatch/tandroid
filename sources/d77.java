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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class d77 {
    public final bz6 a;
    public final Object b;
    public final uaa[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public e77 g;
    public final boolean[] h;
    public final boolean[] i;
    public final nj0[] j;
    public final bj3 k;
    public final kd7 l;
    public d77 m;
    public w5e n;
    public wx6 o;
    public long p;

    public d77(nj0[] nj0VarArr, long j, bj3 bj3Var, t63 t63Var, kd7 kd7Var, e77 e77Var, wx6 wx6Var) {
        this.j = nj0VarArr;
        this.p = j;
        this.k = bj3Var;
        this.l = kd7Var;
        xc7 xc7Var = e77Var.a;
        Object obj = xc7Var.a;
        this.b = obj;
        this.g = e77Var;
        this.n = w5e.d;
        this.o = wx6Var;
        this.c = new uaa[nj0VarArr.length];
        this.h = new boolean[nj0VarArr.length];
        this.i = new boolean[nj0VarArr.length];
        long j2 = e77Var.b;
        kd7Var.getClass();
        int i = nx8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        xc7 a = xc7Var.a(pair.second);
        jd7 jd7Var = (jd7) kd7Var.e.get(obj2);
        jd7Var.getClass();
        kd7Var.h.add(jd7Var);
        id7 id7Var = (id7) kd7Var.g.get(jd7Var);
        if (id7Var != null) {
            id7Var.a.f(id7Var.b);
        }
        jd7Var.c.add(a);
        bz6 c = jd7Var.a.c(a, t63Var, j2);
        kd7Var.d.put(c, jd7Var);
        kd7Var.c();
        this.a = c;
    }

    public final long a(wx6 wx6Var, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        nj0[] nj0VarArr;
        boolean[] zArr3;
        uaa[] uaaVarArr;
        ge4[] ge4VarArr = (ge4[]) wx6Var.d;
        int i = 0;
        while (true) {
            int i2 = wx6Var.b;
            zArr2 = this.i;
            boolean z2 = true;
            if (i >= i2) {
                break;
            }
            if (z || !wx6Var.q(this.o, i)) {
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
            uaaVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (nj0VarArr[i3].b == -2) {
                uaaVarArr[i3] = null;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = wx6Var;
        c();
        long e = this.a.e(ge4VarArr, zArr3, uaaVarArr, zArr, j);
        for (int i4 = 0; i4 < nj0VarArr.length; i4++) {
            if (nj0VarArr[i4].b == -2 && this.o.r(i4)) {
                uaaVarArr[i4] = new u94();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < uaaVarArr.length; i5++) {
            if (uaaVarArr[i5] != null) {
                i4h.q(wx6Var.r(i5));
                if (nj0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                i4h.q(ge4VarArr[i5] == null);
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
            wx6 wx6Var = this.o;
            if (i >= wx6Var.b) {
                return;
            }
            boolean r = wx6Var.r(i);
            ge4 ge4Var = ((ge4[]) this.o.d)[i];
            if (r && ge4Var != null) {
                ge4Var.l();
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
            wx6 wx6Var = this.o;
            if (i >= wx6Var.b) {
                return;
            }
            boolean r = wx6Var.r(i);
            ge4 ge4Var = ((ge4[]) this.o.d)[i];
            if (r && ge4Var != null) {
                ge4Var.enable();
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

    public final void f(float f, awd awdVar, boolean z) {
        this.e = true;
        this.n = this.a.r();
        wx6 j = j(f, awdVar, z);
        e77 e77Var = this.g;
        long j2 = e77Var.b;
        long j3 = e77Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        e77 e77Var2 = this.g;
        this.p = (e77Var2.b - a) + j4;
        this.g = e77Var2.b(a, e77Var2.c);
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
        kd7 kd7Var = this.l;
        bz6 bz6Var = this.a;
        try {
            IdentityHashMap identityHashMap = kd7Var.d;
            jd7 jd7Var = (jd7) identityHashMap.remove(bz6Var);
            jd7Var.getClass();
            jd7Var.a.o(bz6Var);
            jd7Var.c.remove(bz6Var.a);
            if (!identityHashMap.isEmpty()) {
                kd7Var.c();
            }
            kd7Var.d(jd7Var);
        } catch (RuntimeException e) {
            rmf.e("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final wx6 j(float f, awd awdVar, boolean z) {
        int i;
        int[] iArr;
        Context context;
        String str;
        wi3 wi3Var;
        fe4[] fe4VarArr;
        int i2;
        String str2;
        int i3;
        int[] iArr2;
        w5e[] w5eVarArr;
        int[][][] iArr3;
        int[] iArr4;
        int i4;
        tq9 tq9Var;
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
        bj3 bj3Var = this.k;
        nj0[] nj0VarArr = this.j;
        w5e w5eVar = this.n;
        bj3Var.getClass();
        int i7 = 1;
        int[] iArr7 = new int[nj0VarArr.length + 1];
        int length = nj0VarArr.length + 1;
        v5e[][] v5eVarArr = new v5e[length][];
        int[][][] iArr8 = new int[nj0VarArr.length + 1][][];
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = w5eVar.a;
            v5eVarArr[i8] = new v5e[i9];
            iArr8[i8] = new int[i9][];
        }
        int length2 = nj0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i10 = 0; i10 < length2; i10++) {
            iArr9[i10] = nj0VarArr[i10].H();
        }
        int i11 = 0;
        while (i11 < w5eVar.a) {
            v5e a = w5eVar.a(i11);
            int i12 = a.c == 5 ? i7 : 0;
            int length3 = nj0VarArr.length;
            int i13 = i7;
            int i14 = 0;
            int i15 = 0;
            while (i15 < nj0VarArr.length) {
                nj0 nj0Var = nj0VarArr[i15];
                w5e w5eVar2 = w5eVar;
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
                w5eVar = w5eVar2;
                iArr7 = iArr10;
                i7 = i16;
            }
            w5e w5eVar3 = w5eVar;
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
            v5eVarArr[length3][i22] = a;
            iArr8[length3][i22] = iArr6;
            iArr11[length3] = i22 + 1;
            i11++;
            w5eVar = w5eVar3;
            iArr7 = iArr11;
            i7 = i20;
        }
        int[] iArr13 = iArr7;
        int i23 = i7;
        char c = 7;
        w5e[] w5eVarArr2 = new w5e[nj0VarArr.length];
        String[] strArr = new String[nj0VarArr.length];
        int[] iArr14 = new int[nj0VarArr.length];
        for (int i24 = 0; i24 < nj0VarArr.length; i24++) {
            int i25 = iArr13[i24];
            w5eVarArr2[i24] = new w5e((v5e[]) ghe.Z(i25, v5eVarArr[i24]));
            iArr8[i24] = (int[][]) ghe.Z(i25, iArr8[i24]);
            strArr[i24] = nj0VarArr[i24].i();
            iArr14[i24] = nj0VarArr[i24].b;
        }
        int[] iArr15 = iArr14;
        t35 t35Var = new t35(iArr15, w5eVarArr2, iArr9, iArr8, new w5e((v5e[]) ghe.Z(iArr13[nj0VarArr.length], v5eVarArr[nj0VarArr.length])));
        bj3Var.h = Thread.currentThread();
        Boolean bool = bj3Var.k;
        if (bool == null && (context2 = bj3Var.d) != null) {
            bool = Boolean.valueOf(ghe.T(context2));
            bj3Var.k = bool;
        }
        if (bj3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && bj3Var.i == null) {
            bj3Var.i = new q7b(bj3Var.d, new bg3(bj3Var, (byte) 2), bool);
        }
        int i26 = t35Var.a;
        fe4[] fe4VarArr2 = new fe4[i26];
        bj3.c(t35Var, bj3Var.g, fe4VarArr2);
        bj3.a(t35Var, bj3Var.g, fe4VarArr2);
        bj3.b(t35Var, bj3Var.g, fe4VarArr2);
        wi3 wi3Var2 = bj3Var.g;
        Context context3 = bj3Var.d;
        int i27 = t35Var.a;
        Pair e = bj3.e(fe4VarArr2, i23);
        if (e == null) {
            int i28 = 0;
            while (true) {
                if (i28 >= i27) {
                    i6 = i27;
                    z2 = false;
                    break;
                }
                if (2 == iArr15[i28] && w5eVarArr2[i28].a > 0) {
                    i6 = i27;
                    z2 = true;
                    break;
                }
                i28++;
            }
            i = i6;
            iArr = iArr9;
            context = context3;
            Pair l3 = bj3.l(1, t35Var, iArr8, new uh((Object) bj3Var, (Object) wi3Var2, z2, (Object) iArr, (byte) 3), new v43((byte) 7));
            if (l3 != null) {
                fe4VarArr2[((Integer) l3.second).intValue()] = (fe4) l3.first;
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
            fe4 fe4Var = (fe4) e.first;
            str = fe4Var.a.d[fe4Var.b[0]].d;
        }
        Pair e2 = bj3.e(fe4VarArr2, 2);
        Pair e3 = bj3.e(fe4VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (wi3Var2.w.a == 2) {
                wi3Var = wi3Var2;
                fe4VarArr = fe4VarArr2;
                i2 = i26;
                str2 = str;
                l2 = null;
            } else {
                Point A = (!wi3Var2.k || context == null) ? null : ghe.A(context);
                i2 = i26;
                wi3Var = wi3Var2;
                fe4VarArr = fe4VarArr2;
                str2 = str;
                l2 = bj3.l(2, t35Var, iArr8, new mv((Object) wi3Var, (Object) str, (Object) iArr, (Object) A, (byte) 11), new v43((byte) 6));
            }
            Pair l4 = ((wi3Var.E || l2 == null) && wi3Var.w.a != 2) ? bj3.l(4, t35Var, iArr8, new ri3(wi3Var), new v43((byte) 5)) : null;
            if (l4 != null) {
                fe4VarArr[((Integer) l4.second).intValue()] = (fe4) l4.first;
            } else if (l2 != null) {
                fe4VarArr[((Integer) l2.second).intValue()] = (fe4) l2.first;
            }
        } else {
            wi3Var = wi3Var2;
            fe4VarArr = fe4VarArr2;
            i2 = i26;
            str2 = str;
        }
        if (bj3.e(fe4VarArr, 3) == null) {
            if (wi3Var.w.a == 2) {
                l = null;
            } else {
                if (!wi3Var.B || context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                    str3 = null;
                } else {
                    String str4 = ghe.a;
                    str3 = locale.toLanguageTag();
                }
                l = bj3.l(3, t35Var, iArr8, new wy2((Object) wi3Var, (Object) str2, (Object) str3, (byte) 5), new v43((byte) 8));
            }
            if (l != null) {
                fe4VarArr[((Integer) l.second).intValue()] = (fe4) l.first;
            }
        }
        int b = de9.b(0, 0, 0, 0);
        if (wi3Var.w.a == 2) {
            iArr2 = iArr15;
            w5eVarArr = w5eVarArr2;
            iArr3 = iArr8;
            i3 = i;
        } else {
            int i29 = f16.c;
            e16 e16Var = new e16(4);
            int i30 = 0;
            while (i30 < i2) {
                fe4 fe4Var2 = fe4VarArr[i30];
                if (fe4Var2 != null) {
                    v5e v5eVar = fe4Var2.a;
                    if (!wi3Var.E0.get(i30) && !wi3Var.I.contains(Integer.valueOf(v5eVar.c))) {
                        e16Var.f(v5eVar.b);
                        int i31 = 0;
                        while (true) {
                            int[] iArr16 = fe4Var2.b;
                            i4 = i30;
                            if (i31 < iArr16.length) {
                                String str5 = v5eVar.d[iArr16[i31]].n;
                                if (str5 != null) {
                                    e16Var.c(str5);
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
            f16 h = e16Var.h();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            i3 = i;
            int i32 = 0;
            while (i32 < i3) {
                int i33 = i32;
                if (iArr15[i32] != 5) {
                    iArr4 = iArr15;
                } else {
                    w5e w5eVar4 = w5eVarArr2[i33];
                    iArr4 = iArr15;
                    int i34 = 0;
                    while (i34 < w5eVar4.a) {
                        v5e a2 = w5eVar4.a(i34);
                        arrayList.add(a2);
                        w5e w5eVar5 = w5eVar4;
                        int[] iArr17 = (int[]) iArr8[i33][i34].clone();
                        w5e[] w5eVarArr3 = w5eVarArr2;
                        int[][][] iArr18 = iArr8;
                        for (int i35 = 0; i35 < iArr17.length; i35++) {
                            String str6 = a2.d[i35].n;
                            if (str6 != null && !h.contains(str6)) {
                                iArr17[i35] = b;
                            }
                        }
                        arrayList2.add(iArr17);
                        i34++;
                        w5eVarArr2 = w5eVarArr3;
                        w5eVar4 = w5eVar5;
                        iArr8 = iArr18;
                    }
                }
                i32 = i33 + 1;
                iArr15 = iArr4;
                w5eVarArr2 = w5eVarArr2;
                iArr8 = iArr8;
            }
            iArr2 = iArr15;
            w5eVarArr = w5eVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            v5e[] v5eVarArr2 = new v5e[size];
            i4h.q(arrayList.size() == size);
            arrayList.toArray(v5eVarArr2);
            w5e w5eVar6 = new w5e(v5eVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2][];
            i4h.q(arrayList2.size() == size2);
            arrayList2.toArray(iArr19);
            for (int i36 = 0; i36 < i3; i36++) {
                if (iArr2[i36] == 5) {
                    fe4 k = bj3.k(w5eVar6, iArr19, wi3Var);
                    fe4VarArr[i36] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[w5eVar6.b(k.a)], b);
                }
            }
        }
        for (int i37 = 0; i37 < i3; i37++) {
            int i38 = iArr2[i37];
            if (i38 != 2 && i38 != 1 && i38 != 3 && i38 != 4 && i38 != 5 && fe4VarArr[i37] == null) {
                fe4VarArr[i37] = bj3.k(w5eVarArr[i37], iArr3[i37], wi3Var);
            }
        }
        bj3.c(t35Var, bj3Var.g, fe4VarArr);
        bj3.a(t35Var, bj3Var.g, fe4VarArr);
        bj3.b(t35Var, bj3Var.g, fe4VarArr);
        vqh vqhVar = bj3Var.e;
        qf3 qf3Var = bj3Var.b;
        qf3Var.getClass();
        vqhVar.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (fe4 fe4Var3 : fe4VarArr) {
            if (fe4Var3 == null || fe4Var3.b.length <= 1) {
                arrayList3.add(null);
            } else {
                r06 p = t06.p();
                p.c(new pa(0L, 0L));
                arrayList3.add(p);
            }
        }
        int length4 = fe4VarArr.length;
        long[][] jArr2 = new long[length4][];
        for (int i39 = 0; i39 < fe4VarArr.length; i39++) {
            fe4 fe4Var4 = fe4VarArr[i39];
            if (fe4Var4 == null) {
                jArr2[i39] = new long[0];
            } else {
                int[] iArr20 = fe4Var4.b;
                jArr2[i39] = new long[iArr20.length];
                for (int i40 = 0; i40 < iArr20.length; i40++) {
                    long j = fe4Var4.a.d[iArr20[i40]].k;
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
        u5g.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(ry7.b);
        vw7 vw7Var = new vw7();
        u5g.b(2, "expectedValuesPerKey");
        ww7 ww7Var = new ww7(treeMap);
        ww7Var.h = vw7Var;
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
                    ww7Var.n(Double.valueOf(d2 == 0.0d ? 1.0d : (((d3 + dArr[i45]) * 0.5d) - dArr[0]) / d2), Integer.valueOf(i42));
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
        Collection collection = ww7Var.c;
        if (collection == null) {
            collection = new q3(ww7Var, (byte) 1);
            ww7Var.c = collection;
        }
        t06 q = t06.q(collection);
        for (int i46 = 0; i46 < q.size(); i46++) {
            int intValue = ((Integer) q.get(i46)).intValue();
            int i47 = iArr22[intValue] + 1;
            iArr22[intValue] = i47;
            jArr4[intValue] = jArr8[intValue][i47];
            qa.v(arrayList3, jArr4);
        }
        for (int i48 = 0; i48 < fe4VarArr.length; i48++) {
            if (arrayList3.get(i48) != null) {
                jArr4[i48] = jArr4[i48] << 1;
            }
        }
        qa.v(arrayList3, jArr4);
        r06 p2 = t06.p();
        for (int i49 = 0; i49 < arrayList3.size(); i49++) {
            r06 r06Var = (r06) arrayList3.get(i49);
            p2.c(r06Var == null ? tq9.e : r06Var.g());
        }
        tq9 g = p2.g();
        ge4[] ge4VarArr = new ge4[fe4VarArr.length];
        for (int i50 = 0; i50 < fe4VarArr.length; i50++) {
            fe4 fe4Var5 = fe4VarArr[i50];
            if (fe4Var5 != null) {
                int[] iArr23 = fe4Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    v5e v5eVar2 = fe4Var5.a;
                    ge4VarArr[i50] = length6 == 1 ? new qs4(0, v5eVar2, new int[]{iArr23[0]}) : new qa(v5eVar2, iArr23, qf3Var, (t06) g.get(i50));
                }
            }
        }
        as9[] as9VarArr = new as9[i2];
        for (int i51 = 0; i51 < i2; i51++) {
            as9VarArr[i51] = (bj3Var.g.E0.get(i51) || bj3Var.g.I.contains(Integer.valueOf(((int[]) t35Var.b)[i51])) || (((int[]) t35Var.b)[i51] != -2 && ge4VarArr[i51] == null)) ? null : as9.c;
        }
        bj3Var.g.getClass();
        wi3 wi3Var3 = bj3Var.g;
        if (wi3Var3.w.a != 0) {
            int i52 = 0;
            int i53 = 0;
            int i54 = -1;
            while (true) {
                if (i52 < t35Var.a) {
                    int i55 = ((int[]) t35Var.b)[i52];
                    ge4 ge4Var = ge4VarArr[i52];
                    if (i55 != 1) {
                        if (ge4Var != null) {
                            break;
                        }
                    } else if (ge4Var != null && ge4Var.length() == 1) {
                        if (bj3.j(wi3Var3, iArr3[i52][((w5e[]) t35Var.c)[i52].b(ge4Var.c())][ge4Var.j(0)], ge4Var.n())) {
                            i53++;
                            i54 = i52;
                        }
                    }
                    i52++;
                } else if (i53 == 1) {
                    int i56 = wi3Var3.w.b ? 1 : 2;
                    as9 as9Var = as9VarArr[i54];
                    as9VarArr[i54] = new as9(i56, as9Var != null && as9Var.b);
                }
            }
        }
        Pair create = Pair.create(as9VarArr, ge4VarArr);
        ge4[] ge4VarArr2 = (ge4[]) create.second;
        int length7 = ge4VarArr2.length;
        List[] listArr = new List[length7];
        for (int i57 = 0; i57 < ge4VarArr2.length; i57++) {
            ge4 ge4Var2 = ge4VarArr2[i57];
            if (ge4Var2 != null) {
                tq9Var = t06.u(ge4Var2);
            } else {
                vv4 vv4Var = t06.b;
                tq9Var = tq9.e;
            }
            listArr[i57] = tq9Var;
        }
        r06 r06Var2 = new r06(4);
        int i58 = 0;
        while (true) {
            int i59 = t35Var.a;
            w5e[] w5eVarArr4 = (w5e[]) t35Var.c;
            if (i58 >= i59) {
                break;
            }
            w5e w5eVar7 = w5eVarArr4[i58];
            int i60 = 0;
            while (i60 < w5eVar7.a) {
                v5e a3 = w5eVar7.a(i60);
                int i61 = w5eVarArr4[i58].a(i60).a;
                int[] iArr24 = new int[i61];
                int i62 = 0;
                int i63 = 0;
                while (i63 < i61) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) t35Var.e)[i58][i60][i63] & 7) == 4) {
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
                    String str8 = w5eVarArr4[i65].a(i60).d[copyOf[i66]].t;
                    int i68 = i67 + 1;
                    if (i67 == 0) {
                        str7 = str8;
                    } else {
                        z3 |= !Objects.equals(str7, str8);
                    }
                    i64 = Math.min(i64, ((int[][][]) t35Var.e)[i65][i60][i66] & 24);
                    i66++;
                    i67 = i68;
                    copyOf = iArr25;
                }
                if (z3) {
                    i64 = Math.min(i64, ((int[]) t35Var.d)[i65]);
                }
                boolean z4 = i64 != 0;
                int i69 = a3.a;
                int[] iArr26 = new int[i69];
                boolean[] zArr = new boolean[i69];
                int i70 = 0;
                while (i70 < a3.a) {
                    iArr26[i70] = ((int[][][]) t35Var.e)[i65][i60][i70] & 7;
                    int i71 = 0;
                    boolean z5 = false;
                    while (i71 < length7) {
                        List list = listArr3[i71];
                        int i72 = length7;
                        w5e w5eVar8 = w5eVar7;
                        int i73 = 0;
                        while (true) {
                            if (i73 < list.size()) {
                                ge4 ge4Var3 = (ge4) list.get(i73);
                                int i74 = i73;
                                if (ge4Var3.c().equals(a3) && ge4Var3.u(i70) != -1) {
                                    z5 = true;
                                    break;
                                }
                                i73 = i74 + 1;
                            }
                        }
                        i71++;
                        length7 = i72;
                        w5eVar7 = w5eVar8;
                    }
                    zArr[i70] = z5;
                    i70++;
                    w5eVar7 = w5eVar7;
                }
                r06Var2.c(new f6e(a3, z4, iArr26, zArr));
                i60++;
                listArr = listArr3;
                i58 = i65;
                length7 = length7;
                w5eVar7 = w5eVar7;
            }
            i58++;
        }
        w5e w5eVar9 = (w5e) t35Var.f;
        for (int i75 = 0; i75 < w5eVar9.a; i75++) {
            v5e a4 = w5eVar9.a(i75);
            int[] iArr27 = new int[a4.a];
            Arrays.fill(iArr27, 0);
            r06Var2.c(new f6e(a4, false, iArr27, new boolean[a4.a]));
        }
        wx6 wx6Var = new wx6((as9[]) create.first, (ge4[]) create.second, new g6e(r06Var2.g()), t35Var);
        for (int i76 = 0; i76 < wx6Var.b; i76++) {
            boolean r = wx6Var.r(i76);
            ge4[] ge4VarArr3 = (ge4[]) wx6Var.d;
            if (r) {
                i4h.q(ge4VarArr3[i76] != null || this.j[i76].b == -2);
            } else {
                i4h.q(ge4VarArr3[i76] == null);
            }
        }
        for (ge4 ge4Var4 : (ge4[]) wx6Var.d) {
            if (ge4Var4 != null) {
                ge4Var4.q(f);
                ge4Var4.h(z);
            }
        }
        return wx6Var;
    }
}
