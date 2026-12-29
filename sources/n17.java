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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class n17 {
    public final kt6 a;
    public final Object b;
    public final y2a[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public o17 g;
    public final boolean[] h;
    public final boolean[] i;
    public final ui0[] j;
    public final hg3 k;
    public final u77 l;
    public n17 m;
    public b0f n;
    public fs6 o;
    public long p;

    public n17(ui0[] ui0VarArr, long j, hg3 hg3Var, cl2 cl2Var, u77 u77Var, o17 o17Var, fs6 fs6Var) {
        this.j = ui0VarArr;
        this.p = j;
        this.k = hg3Var;
        this.l = u77Var;
        h77 h77Var = o17Var.a;
        Object obj = h77Var.a;
        this.b = obj;
        this.g = o17Var;
        this.n = b0f.d;
        this.o = fs6Var;
        this.c = new y2a[ui0VarArr.length];
        this.h = new boolean[ui0VarArr.length];
        this.i = new boolean[ui0VarArr.length];
        long j2 = o17Var.b;
        u77Var.getClass();
        int i = vq8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        h77 a = h77Var.a(pair.second);
        t77 t77Var = (t77) u77Var.e.get(obj2);
        t77Var.getClass();
        u77Var.h.add(t77Var);
        s77 s77Var = (s77) u77Var.g.get(t77Var);
        if (s77Var != null) {
            s77Var.a.f(s77Var.b);
        }
        t77Var.c.add(a);
        kt6 c = t77Var.a.c(a, cl2Var, j2);
        u77Var.d.put(c, t77Var);
        u77Var.c();
        this.a = c;
    }

    public final long a(fs6 fs6Var, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        ui0[] ui0VarArr;
        boolean[] zArr3;
        y2a[] y2aVarArr;
        sa4[] sa4VarArr = (sa4[]) fs6Var.d;
        int i = 0;
        while (true) {
            int i2 = fs6Var.b;
            zArr2 = this.i;
            boolean z2 = true;
            if (i >= i2) {
                break;
            }
            if (z || !fs6Var.r(this.o, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        int i3 = 0;
        while (true) {
            ui0VarArr = this.j;
            int length = ui0VarArr.length;
            zArr3 = zArr2;
            y2aVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (ui0VarArr[i3].b == -2) {
                y2aVarArr[i3] = null;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = fs6Var;
        c();
        long g = this.a.g(sa4VarArr, zArr3, y2aVarArr, zArr, j);
        for (int i4 = 0; i4 < ui0VarArr.length; i4++) {
            if (ui0VarArr[i4].b == -2 && this.o.s(i4)) {
                y2aVarArr[i4] = new f64();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < y2aVarArr.length; i5++) {
            if (y2aVarArr[i5] != null) {
                wyh.q(fs6Var.s(i5));
                if (ui0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                wyh.q(sa4VarArr[i5] == null);
            }
        }
        return g;
    }

    public final void b() {
        if (this.m != null) {
            return;
        }
        int i = 0;
        while (true) {
            fs6 fs6Var = this.o;
            if (i >= fs6Var.b) {
                return;
            }
            boolean s = fs6Var.s(i);
            sa4 sa4Var = ((sa4[]) this.o.d)[i];
            if (s && sa4Var != null) {
                sa4Var.l();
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
            fs6 fs6Var = this.o;
            if (i >= fs6Var.b) {
                return;
            }
            boolean s = fs6Var.s(i);
            sa4 sa4Var = ((sa4[]) this.o.d)[i];
            if (s && sa4Var != null) {
                sa4Var.enable();
            }
            i++;
        }
    }

    public final long d() {
        if (!this.e) {
            return this.g.b;
        }
        long u = this.f ? this.a.u() : Long.MIN_VALUE;
        return u == Long.MIN_VALUE ? this.g.e : u;
    }

    public final long e() {
        return this.g.b + this.p;
    }

    public final void f(float f, dqe dqeVar, boolean z) {
        this.e = true;
        this.n = this.a.s();
        fs6 j = j(f, dqeVar, z);
        o17 o17Var = this.g;
        long j2 = o17Var.b;
        long j3 = o17Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        o17 o17Var2 = this.g;
        this.p = (o17Var2.b - a) + j4;
        this.g = o17Var2.b(a, o17Var2.c);
    }

    public final boolean g() {
        if (this.e) {
            return !this.f || this.a.u() == Long.MIN_VALUE;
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
        u77 u77Var = this.l;
        kt6 kt6Var = this.a;
        try {
            IdentityHashMap identityHashMap = u77Var.d;
            t77 t77Var = (t77) identityHashMap.remove(kt6Var);
            t77Var.getClass();
            t77Var.a.o(kt6Var);
            t77Var.c.remove(kt6Var.a);
            if (!identityHashMap.isEmpty()) {
                u77Var.c();
            }
            u77Var.d(t77Var);
        } catch (RuntimeException e) {
            tgg.e("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final fs6 j(float f, dqe dqeVar, boolean z) {
        int i;
        int[] iArr;
        Context context;
        String str;
        cg3 cg3Var;
        ra4[] ra4VarArr;
        int i2;
        String str2;
        int i3;
        int[] iArr2;
        b0f[] b0fVarArr;
        int[][][] iArr3;
        int[] iArr4;
        int i4;
        gj9 gj9Var;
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
        hg3 hg3Var = this.k;
        ui0[] ui0VarArr = this.j;
        b0f b0fVar = this.n;
        hg3Var.getClass();
        int i7 = 1;
        int[] iArr7 = new int[ui0VarArr.length + 1];
        int length = ui0VarArr.length + 1;
        a0f[][] a0fVarArr = new a0f[length][];
        int[][][] iArr8 = new int[ui0VarArr.length + 1][][];
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = b0fVar.a;
            a0fVarArr[i8] = new a0f[i9];
            iArr8[i8] = new int[i9][];
        }
        int length2 = ui0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i10 = 0; i10 < length2; i10++) {
            iArr9[i10] = ui0VarArr[i10].H();
        }
        int i11 = 0;
        while (i11 < b0fVar.a) {
            a0f a = b0fVar.a(i11);
            int i12 = a.c == 5 ? i7 : 0;
            int length3 = ui0VarArr.length;
            int i13 = i7;
            int i14 = 0;
            int i15 = 0;
            while (i15 < ui0VarArr.length) {
                ui0 ui0Var = ui0VarArr[i15];
                b0f b0fVar2 = b0fVar;
                int[] iArr10 = iArr7;
                int i16 = i7;
                int i17 = 0;
                for (int i18 = 0; i18 < a.a; i18++) {
                    i17 = Math.max(i17, ui0Var.G(a.d[i18]) & 7);
                }
                int i19 = iArr10[i15] == 0 ? i16 : 0;
                if (i17 > i14 || (i17 == i14 && i12 != 0 && i13 == 0 && i19 != 0)) {
                    i14 = i17;
                    i13 = i19;
                    length3 = i15;
                }
                i15++;
                b0fVar = b0fVar2;
                iArr7 = iArr10;
                i7 = i16;
            }
            b0f b0fVar3 = b0fVar;
            int[] iArr11 = iArr7;
            int i20 = i7;
            if (length3 == ui0VarArr.length) {
                iArr6 = new int[a.a];
            } else {
                ui0 ui0Var2 = ui0VarArr[length3];
                int[] iArr12 = new int[a.a];
                for (int i21 = 0; i21 < a.a; i21++) {
                    iArr12[i21] = ui0Var2.G(a.d[i21]);
                }
                iArr6 = iArr12;
            }
            int i22 = iArr11[length3];
            a0fVarArr[length3][i22] = a;
            iArr8[length3][i22] = iArr6;
            iArr11[length3] = i22 + 1;
            i11++;
            b0fVar = b0fVar3;
            iArr7 = iArr11;
            i7 = i20;
        }
        int[] iArr13 = iArr7;
        int i23 = i7;
        char c = 7;
        b0f[] b0fVarArr2 = new b0f[ui0VarArr.length];
        String[] strArr = new String[ui0VarArr.length];
        int[] iArr14 = new int[ui0VarArr.length];
        for (int i24 = 0; i24 < ui0VarArr.length; i24++) {
            int i25 = iArr13[i24];
            b0fVarArr2[i24] = new b0f((a0f[]) lbf.Z(i25, a0fVarArr[i24]));
            iArr8[i24] = (int[][]) lbf.Z(i25, iArr8[i24]);
            strArr[i24] = ui0VarArr[i24].i();
            iArr14[i24] = ui0VarArr[i24].b;
        }
        int[] iArr15 = iArr14;
        tz4 tz4Var = new tz4(iArr15, b0fVarArr2, iArr9, iArr8, new b0f((a0f[]) lbf.Z(iArr13[ui0VarArr.length], a0fVarArr[ui0VarArr.length])));
        hg3Var.h = Thread.currentThread();
        Boolean bool = hg3Var.k;
        if (bool == null && (context2 = hg3Var.d) != null) {
            bool = Boolean.valueOf(lbf.T(context2));
            hg3Var.k = bool;
        }
        if (hg3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && hg3Var.i == null) {
            hg3Var.i = new jya(hg3Var.d, new fd3(hg3Var, (byte) 2), bool);
        }
        int i26 = tz4Var.a;
        ra4[] ra4VarArr2 = new ra4[i26];
        hg3.c(tz4Var, hg3Var.g, ra4VarArr2);
        hg3.a(tz4Var, hg3Var.g, ra4VarArr2);
        hg3.b(tz4Var, hg3Var.g, ra4VarArr2);
        cg3 cg3Var2 = hg3Var.g;
        Context context3 = hg3Var.d;
        int i27 = tz4Var.a;
        Pair e = hg3.e(ra4VarArr2, i23);
        if (e == null) {
            int i28 = 0;
            while (true) {
                if (i28 >= i27) {
                    i6 = i27;
                    z2 = false;
                    break;
                }
                if (2 == iArr15[i28] && b0fVarArr2[i28].a > 0) {
                    i6 = i27;
                    z2 = true;
                    break;
                }
                i28++;
            }
            i = i6;
            iArr = iArr9;
            context = context3;
            Pair l3 = hg3.l(1, tz4Var, iArr8, new rh((Object) hg3Var, (Object) cg3Var2, z2, (Object) iArr, (byte) 3), new b23((byte) 7));
            if (l3 != null) {
                ra4VarArr2[((Integer) l3.second).intValue()] = (ra4) l3.first;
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
            ra4 ra4Var = (ra4) e.first;
            str = ra4Var.a.d[ra4Var.b[0]].d;
        }
        Pair e2 = hg3.e(ra4VarArr2, 2);
        Pair e3 = hg3.e(ra4VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (cg3Var2.w.a == 2) {
                cg3Var = cg3Var2;
                ra4VarArr = ra4VarArr2;
                i2 = i26;
                str2 = str;
                l2 = null;
            } else {
                Point A = (!cg3Var2.k || context == null) ? null : lbf.A(context);
                i2 = i26;
                cg3Var = cg3Var2;
                ra4VarArr = ra4VarArr2;
                str2 = str;
                l2 = hg3.l(2, tz4Var, iArr8, new yu((Object) cg3Var, (Object) str, (Object) iArr, (Object) A, (byte) 11), new b23((byte) 6));
            }
            Pair l4 = ((cg3Var.E || l2 == null) && cg3Var.w.a != 2) ? hg3.l(4, tz4Var, iArr8, new xf3(cg3Var), new b23((byte) 5)) : null;
            if (l4 != null) {
                ra4VarArr[((Integer) l4.second).intValue()] = (ra4) l4.first;
            } else if (l2 != null) {
                ra4VarArr[((Integer) l2.second).intValue()] = (ra4) l2.first;
            }
        } else {
            cg3Var = cg3Var2;
            ra4VarArr = ra4VarArr2;
            i2 = i26;
            str2 = str;
        }
        if (hg3.e(ra4VarArr, 3) == null) {
            if (cg3Var.w.a == 2) {
                l = null;
            } else {
                if (!cg3Var.B || context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                    str3 = null;
                } else {
                    String str4 = lbf.a;
                    str3 = locale.toLanguageTag();
                }
                l = hg3.l(3, tz4Var, iArr8, new fw2((Object) cg3Var, (Object) str2, (Object) str3, (byte) 5), new b23((byte) 8));
            }
            if (l != null) {
                ra4VarArr[((Integer) l.second).intValue()] = (ra4) l.first;
            }
        }
        int b = y69.b(0, 0, 0, 0);
        if (cg3Var.w.a == 2) {
            iArr2 = iArr15;
            b0fVarArr = b0fVarArr2;
            iArr3 = iArr8;
            i3 = i;
        } else {
            int i29 = rv5.c;
            qv5 qv5Var = new qv5(4);
            int i30 = 0;
            while (i30 < i2) {
                ra4 ra4Var2 = ra4VarArr[i30];
                if (ra4Var2 != null) {
                    a0f a0fVar = ra4Var2.a;
                    if (!cg3Var.E0.get(i30) && !cg3Var.I.contains(Integer.valueOf(a0fVar.c))) {
                        qv5Var.f(a0fVar.b);
                        int i31 = 0;
                        while (true) {
                            int[] iArr16 = ra4Var2.b;
                            i4 = i30;
                            if (i31 < iArr16.length) {
                                String str5 = a0fVar.d[iArr16[i31]].n;
                                if (str5 != null) {
                                    qv5Var.c(str5);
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
            rv5 h = qv5Var.h();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            i3 = i;
            int i32 = 0;
            while (i32 < i3) {
                int i33 = i32;
                if (iArr15[i32] != 5) {
                    iArr4 = iArr15;
                } else {
                    b0f b0fVar4 = b0fVarArr2[i33];
                    iArr4 = iArr15;
                    int i34 = 0;
                    while (i34 < b0fVar4.a) {
                        a0f a2 = b0fVar4.a(i34);
                        arrayList.add(a2);
                        b0f b0fVar5 = b0fVar4;
                        int[] iArr17 = (int[]) iArr8[i33][i34].clone();
                        b0f[] b0fVarArr3 = b0fVarArr2;
                        int[][][] iArr18 = iArr8;
                        for (int i35 = 0; i35 < iArr17.length; i35++) {
                            String str6 = a2.d[i35].n;
                            if (str6 != null && !h.contains(str6)) {
                                iArr17[i35] = b;
                            }
                        }
                        arrayList2.add(iArr17);
                        i34++;
                        b0fVarArr2 = b0fVarArr3;
                        b0fVar4 = b0fVar5;
                        iArr8 = iArr18;
                    }
                }
                i32 = i33 + 1;
                iArr15 = iArr4;
                b0fVarArr2 = b0fVarArr2;
                iArr8 = iArr8;
            }
            iArr2 = iArr15;
            b0fVarArr = b0fVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            a0f[] a0fVarArr2 = new a0f[size];
            wyh.q(arrayList.size() == size);
            arrayList.toArray(a0fVarArr2);
            b0f b0fVar6 = new b0f(a0fVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2][];
            wyh.q(arrayList2.size() == size2);
            arrayList2.toArray(iArr19);
            for (int i36 = 0; i36 < i3; i36++) {
                if (iArr2[i36] == 5) {
                    ra4 k = hg3.k(b0fVar6, iArr19, cg3Var);
                    ra4VarArr[i36] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[b0fVar6.b(k.a)], b);
                }
            }
        }
        for (int i37 = 0; i37 < i3; i37++) {
            int i38 = iArr2[i37];
            if (i38 != 2 && i38 != 1 && i38 != 3 && i38 != 4 && i38 != 5 && ra4VarArr[i37] == null) {
                ra4VarArr[i37] = hg3.k(b0fVarArr[i37], iArr3[i37], cg3Var);
            }
        }
        hg3.c(tz4Var, hg3Var.g, ra4VarArr);
        hg3.a(tz4Var, hg3Var.g, ra4VarArr);
        hg3.b(tz4Var, hg3Var.g, ra4VarArr);
        wki wkiVar = hg3Var.e;
        uc3 uc3Var = hg3Var.b;
        uc3Var.getClass();
        wkiVar.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (ra4 ra4Var3 : ra4VarArr) {
            if (ra4Var3 == null || ra4Var3.b.length <= 1) {
                arrayList3.add(null);
            } else {
                dv5 p = fv5.p();
                p.c(new na(0L, 0L));
                arrayList3.add(p);
            }
        }
        int length4 = ra4VarArr.length;
        long[][] jArr2 = new long[length4][];
        for (int i39 = 0; i39 < ra4VarArr.length; i39++) {
            ra4 ra4Var4 = ra4VarArr[i39];
            if (ra4Var4 == null) {
                jArr2[i39] = new long[0];
            } else {
                int[] iArr20 = ra4Var4.b;
                jArr2[i39] = new long[iArr20.length];
                for (int i40 = 0; i40 < iArr20.length; i40++) {
                    long j = ra4Var4.a.d[iArr20[i40]].k;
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
        oa.v(arrayList3, jArr4);
        seh.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(qs7.b);
        wq7 wq7Var = new wq7();
        seh.b(2, "expectedValuesPerKey");
        xq7 xq7Var = new xq7(treeMap);
        xq7Var.h = wq7Var;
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
                    xq7Var.n(Double.valueOf(d2 == 0.0d ? 1.0d : (((d3 + dArr[i45]) * 0.5d) - dArr[0]) / d2), Integer.valueOf(i42));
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
        Collection collection = xq7Var.c;
        if (collection == null) {
            collection = new q3(xq7Var, (byte) 1);
            xq7Var.c = collection;
        }
        fv5 q = fv5.q(collection);
        for (int i46 = 0; i46 < q.size(); i46++) {
            int intValue = ((Integer) q.get(i46)).intValue();
            int i47 = iArr22[intValue] + 1;
            iArr22[intValue] = i47;
            jArr4[intValue] = jArr8[intValue][i47];
            oa.v(arrayList3, jArr4);
        }
        for (int i48 = 0; i48 < ra4VarArr.length; i48++) {
            if (arrayList3.get(i48) != null) {
                jArr4[i48] = jArr4[i48] << 1;
            }
        }
        oa.v(arrayList3, jArr4);
        dv5 p2 = fv5.p();
        for (int i49 = 0; i49 < arrayList3.size(); i49++) {
            dv5 dv5Var = (dv5) arrayList3.get(i49);
            p2.c(dv5Var == null ? gj9.e : dv5Var.g());
        }
        gj9 g = p2.g();
        sa4[] sa4VarArr = new sa4[ra4VarArr.length];
        for (int i50 = 0; i50 < ra4VarArr.length; i50++) {
            ra4 ra4Var5 = ra4VarArr[i50];
            if (ra4Var5 != null) {
                int[] iArr23 = ra4Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    a0f a0fVar2 = ra4Var5.a;
                    sa4VarArr[i50] = length6 == 1 ? new vo4(0, a0fVar2, new int[]{iArr23[0]}) : new oa(a0fVar2, iArr23, uc3Var, (fv5) g.get(i50));
                }
            }
        }
        nk9[] nk9VarArr = new nk9[i2];
        for (int i51 = 0; i51 < i2; i51++) {
            nk9VarArr[i51] = (hg3Var.g.E0.get(i51) || hg3Var.g.I.contains(Integer.valueOf(((int[]) tz4Var.b)[i51])) || (((int[]) tz4Var.b)[i51] != -2 && sa4VarArr[i51] == null)) ? null : nk9.c;
        }
        hg3Var.g.getClass();
        cg3 cg3Var3 = hg3Var.g;
        if (cg3Var3.w.a != 0) {
            int i52 = 0;
            int i53 = 0;
            int i54 = -1;
            while (true) {
                if (i52 < tz4Var.a) {
                    int i55 = ((int[]) tz4Var.b)[i52];
                    sa4 sa4Var = sa4VarArr[i52];
                    if (i55 != 1) {
                        if (sa4Var != null) {
                            break;
                        }
                    } else if (sa4Var != null && sa4Var.length() == 1) {
                        if (hg3.j(cg3Var3, iArr3[i52][((b0f[]) tz4Var.c)[i52].b(sa4Var.c())][sa4Var.j(0)], sa4Var.n())) {
                            i53++;
                            i54 = i52;
                        }
                    }
                    i52++;
                } else if (i53 == 1) {
                    int i56 = cg3Var3.w.b ? 1 : 2;
                    nk9 nk9Var = nk9VarArr[i54];
                    nk9VarArr[i54] = new nk9(i56, nk9Var != null && nk9Var.b);
                }
            }
        }
        Pair create = Pair.create(nk9VarArr, sa4VarArr);
        sa4[] sa4VarArr2 = (sa4[]) create.second;
        int length7 = sa4VarArr2.length;
        List[] listArr = new List[length7];
        for (int i57 = 0; i57 < sa4VarArr2.length; i57++) {
            sa4 sa4Var2 = sa4VarArr2[i57];
            if (sa4Var2 != null) {
                gj9Var = fv5.u(sa4Var2);
            } else {
                yr4 yr4Var = fv5.b;
                gj9Var = gj9.e;
            }
            listArr[i57] = gj9Var;
        }
        dv5 dv5Var2 = new dv5(4);
        int i58 = 0;
        while (true) {
            int i59 = tz4Var.a;
            b0f[] b0fVarArr4 = (b0f[]) tz4Var.c;
            if (i58 >= i59) {
                break;
            }
            b0f b0fVar7 = b0fVarArr4[i58];
            int i60 = 0;
            while (i60 < b0fVar7.a) {
                a0f a3 = b0fVar7.a(i60);
                int i61 = b0fVarArr4[i58].a(i60).a;
                int[] iArr24 = new int[i61];
                int i62 = 0;
                int i63 = 0;
                while (i63 < i61) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) tz4Var.e)[i58][i60][i63] & 7) == 4) {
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
                    String str8 = b0fVarArr4[i65].a(i60).d[copyOf[i66]].t;
                    int i68 = i67 + 1;
                    if (i67 == 0) {
                        str7 = str8;
                    } else {
                        z3 |= !Objects.equals(str7, str8);
                    }
                    i64 = Math.min(i64, ((int[][][]) tz4Var.e)[i65][i60][i66] & 24);
                    i66++;
                    i67 = i68;
                    copyOf = iArr25;
                }
                if (z3) {
                    i64 = Math.min(i64, ((int[]) tz4Var.d)[i65]);
                }
                boolean z4 = i64 != 0;
                int i69 = a3.a;
                int[] iArr26 = new int[i69];
                boolean[] zArr = new boolean[i69];
                int i70 = 0;
                while (i70 < a3.a) {
                    iArr26[i70] = ((int[][][]) tz4Var.e)[i65][i60][i70] & 7;
                    int i71 = 0;
                    boolean z5 = false;
                    while (i71 < length7) {
                        List list = listArr3[i71];
                        int i72 = length7;
                        b0f b0fVar8 = b0fVar7;
                        int i73 = 0;
                        while (true) {
                            if (i73 < list.size()) {
                                sa4 sa4Var3 = (sa4) list.get(i73);
                                int i74 = i73;
                                if (sa4Var3.c().equals(a3) && sa4Var3.u(i70) != -1) {
                                    z5 = true;
                                    break;
                                }
                                i73 = i74 + 1;
                            }
                        }
                        i71++;
                        length7 = i72;
                        b0fVar7 = b0fVar8;
                    }
                    zArr[i70] = z5;
                    i70++;
                    b0fVar7 = b0fVar7;
                }
                dv5Var2.c(new k0f(a3, z4, iArr26, zArr));
                i60++;
                listArr = listArr3;
                i58 = i65;
                length7 = length7;
                b0fVar7 = b0fVar7;
            }
            i58++;
        }
        b0f b0fVar9 = (b0f) tz4Var.f;
        for (int i75 = 0; i75 < b0fVar9.a; i75++) {
            a0f a4 = b0fVar9.a(i75);
            int[] iArr27 = new int[a4.a];
            Arrays.fill(iArr27, 0);
            dv5Var2.c(new k0f(a4, false, iArr27, new boolean[a4.a]));
        }
        fs6 fs6Var = new fs6((nk9[]) create.first, (sa4[]) create.second, new l0f(dv5Var2.g()), tz4Var);
        for (int i76 = 0; i76 < fs6Var.b; i76++) {
            boolean s = fs6Var.s(i76);
            sa4[] sa4VarArr3 = (sa4[]) fs6Var.d;
            if (s) {
                wyh.q(sa4VarArr3[i76] != null || this.j[i76].b == -2);
            } else {
                wyh.q(sa4VarArr3[i76] == null);
            }
        }
        for (sa4 sa4Var4 : (sa4[]) fs6Var.d) {
            if (sa4Var4 != null) {
                sa4Var4.q(f);
                sa4Var4.h(z);
            }
        }
        return fs6Var;
    }
}
