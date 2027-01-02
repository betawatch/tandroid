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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class iv6 {
    public final jn6 a;
    public final Object b;
    public final ss9[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public jv6 g;
    public final boolean[] h;
    public final boolean[] i;
    public final ni0[] j;
    public final md3 k;
    public final p17 l;
    public iv6 m;
    public m8f n;
    public hm6 o;
    public long p;

    public iv6(ni0[] ni0VarArr, long j, md3 md3Var, qg2 qg2Var, p17 p17Var, jv6 jv6Var, hm6 hm6Var) {
        this.j = ni0VarArr;
        this.p = j;
        this.k = md3Var;
        this.l = p17Var;
        c17 c17Var = jv6Var.a;
        Object obj = c17Var.a;
        this.b = obj;
        this.g = jv6Var;
        this.n = m8f.d;
        this.o = hm6Var;
        this.c = new ss9[ni0VarArr.length];
        this.h = new boolean[ni0VarArr.length];
        this.i = new boolean[ni0VarArr.length];
        long j2 = jv6Var.b;
        p17Var.getClass();
        int i = hj8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        c17 a = c17Var.a(pair.second);
        o17 o17Var = (o17) p17Var.e.get(obj2);
        o17Var.getClass();
        p17Var.h.add(o17Var);
        n17 n17Var = (n17) p17Var.g.get(o17Var);
        if (n17Var != null) {
            n17Var.a.f(n17Var.b);
        }
        o17Var.c.add(a);
        jn6 c = o17Var.a.c(a, qg2Var, j2);
        p17Var.d.put(c, o17Var);
        p17Var.c();
        this.a = c;
    }

    public final long a(hm6 hm6Var, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        ni0[] ni0VarArr;
        boolean[] zArr3;
        ss9[] ss9VarArr;
        z64[] z64VarArr = (z64[]) hm6Var.d;
        int i = 0;
        while (true) {
            int i2 = hm6Var.b;
            zArr2 = this.i;
            boolean z2 = true;
            if (i >= i2) {
                break;
            }
            if (z || !hm6Var.x(this.o, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        int i3 = 0;
        while (true) {
            ni0VarArr = this.j;
            int length = ni0VarArr.length;
            zArr3 = zArr2;
            ss9VarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (ni0VarArr[i3].b == -2) {
                ss9VarArr[i3] = null;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = hm6Var;
        c();
        long f = this.a.f(z64VarArr, zArr3, ss9VarArr, zArr, j);
        for (int i4 = 0; i4 < ni0VarArr.length; i4++) {
            if (ni0VarArr[i4].b == -2 && this.o.z(i4)) {
                ss9VarArr[i4] = new o24();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < ss9VarArr.length; i5++) {
            if (ss9VarArr[i5] != null) {
                d7i.q(hm6Var.z(i5));
                if (ni0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                d7i.q(z64VarArr[i5] == null);
            }
        }
        return f;
    }

    public final void b() {
        if (this.m != null) {
            return;
        }
        int i = 0;
        while (true) {
            hm6 hm6Var = this.o;
            if (i >= hm6Var.b) {
                return;
            }
            boolean z = hm6Var.z(i);
            z64 z64Var = ((z64[]) this.o.d)[i];
            if (z && z64Var != null) {
                z64Var.l();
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
            hm6 hm6Var = this.o;
            if (i >= hm6Var.b) {
                return;
            }
            boolean z = hm6Var.z(i);
            z64 z64Var = ((z64[]) this.o.d)[i];
            if (z && z64Var != null) {
                z64Var.enable();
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

    public final void f(float f, dze dzeVar, boolean z) {
        this.e = true;
        this.n = this.a.r();
        hm6 j = j(f, dzeVar, z);
        jv6 jv6Var = this.g;
        long j2 = jv6Var.b;
        long j3 = jv6Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        jv6 jv6Var2 = this.g;
        this.p = (jv6Var2.b - a) + j4;
        this.g = jv6Var2.b(a, jv6Var2.c);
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
        p17 p17Var = this.l;
        jn6 jn6Var = this.a;
        try {
            IdentityHashMap identityHashMap = p17Var.d;
            o17 o17Var = (o17) identityHashMap.remove(jn6Var);
            o17Var.getClass();
            o17Var.a.o(jn6Var);
            o17Var.c.remove(jn6Var.a);
            if (!identityHashMap.isEmpty()) {
                p17Var.c();
            }
            p17Var.d(o17Var);
        } catch (RuntimeException e) {
            dog.e("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final hm6 j(float f, dze dzeVar, boolean z) {
        int i;
        int[] iArr;
        Context context;
        String str;
        hd3 hd3Var;
        y64[] y64VarArr;
        int i2;
        String str2;
        int i3;
        int[] iArr2;
        m8f[] m8fVarArr;
        int[][][] iArr3;
        int[] iArr4;
        int i4;
        da9 da9Var;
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
        md3 md3Var = this.k;
        ni0[] ni0VarArr = this.j;
        m8f m8fVar = this.n;
        md3Var.getClass();
        int i7 = 1;
        int[] iArr7 = new int[ni0VarArr.length + 1];
        int length = ni0VarArr.length + 1;
        l8f[][] l8fVarArr = new l8f[length][];
        int[][][] iArr8 = new int[ni0VarArr.length + 1][][];
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = m8fVar.a;
            l8fVarArr[i8] = new l8f[i9];
            iArr8[i8] = new int[i9][];
        }
        int length2 = ni0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i10 = 0; i10 < length2; i10++) {
            iArr9[i10] = ni0VarArr[i10].H();
        }
        int i11 = 0;
        while (i11 < m8fVar.a) {
            l8f a = m8fVar.a(i11);
            int i12 = a.c == 5 ? i7 : 0;
            int length3 = ni0VarArr.length;
            int i13 = i7;
            int i14 = 0;
            int i15 = 0;
            while (i15 < ni0VarArr.length) {
                ni0 ni0Var = ni0VarArr[i15];
                m8f m8fVar2 = m8fVar;
                int[] iArr10 = iArr7;
                int i16 = i7;
                int i17 = 0;
                for (int i18 = 0; i18 < a.a; i18++) {
                    i17 = Math.max(i17, ni0Var.G(a.d[i18]) & 7);
                }
                int i19 = iArr10[i15] == 0 ? i16 : 0;
                if (i17 > i14 || (i17 == i14 && i12 != 0 && i13 == 0 && i19 != 0)) {
                    i14 = i17;
                    i13 = i19;
                    length3 = i15;
                }
                i15++;
                m8fVar = m8fVar2;
                iArr7 = iArr10;
                i7 = i16;
            }
            m8f m8fVar3 = m8fVar;
            int[] iArr11 = iArr7;
            int i20 = i7;
            if (length3 == ni0VarArr.length) {
                iArr6 = new int[a.a];
            } else {
                ni0 ni0Var2 = ni0VarArr[length3];
                int[] iArr12 = new int[a.a];
                for (int i21 = 0; i21 < a.a; i21++) {
                    iArr12[i21] = ni0Var2.G(a.d[i21]);
                }
                iArr6 = iArr12;
            }
            int i22 = iArr11[length3];
            l8fVarArr[length3][i22] = a;
            iArr8[length3][i22] = iArr6;
            iArr11[length3] = i22 + 1;
            i11++;
            m8fVar = m8fVar3;
            iArr7 = iArr11;
            i7 = i20;
        }
        int[] iArr13 = iArr7;
        int i23 = i7;
        char c = 7;
        m8f[] m8fVarArr2 = new m8f[ni0VarArr.length];
        String[] strArr = new String[ni0VarArr.length];
        int[] iArr14 = new int[ni0VarArr.length];
        for (int i24 = 0; i24 < ni0VarArr.length; i24++) {
            int i25 = iArr13[i24];
            m8fVarArr2[i24] = new m8f((l8f[]) ojf.Z(i25, l8fVarArr[i24]));
            iArr8[i24] = (int[][]) ojf.Z(i25, iArr8[i24]);
            strArr[i24] = ni0VarArr[i24].j();
            iArr14[i24] = ni0VarArr[i24].b;
        }
        int[] iArr15 = iArr14;
        jv4 jv4Var = new jv4(iArr15, m8fVarArr2, iArr9, iArr8, new m8f((l8f[]) ojf.Z(iArr13[ni0VarArr.length], l8fVarArr[ni0VarArr.length])));
        md3Var.h = Thread.currentThread();
        Boolean bool = md3Var.k;
        if (bool == null && (context2 = md3Var.d) != null) {
            bool = Boolean.valueOf(ojf.T(context2));
            md3Var.k = bool;
        }
        if (md3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && md3Var.i == null) {
            md3Var.i = new vma(md3Var.d, new la3(md3Var, (byte) 2), bool);
        }
        int i26 = jv4Var.a;
        y64[] y64VarArr2 = new y64[i26];
        md3.c(jv4Var, md3Var.g, y64VarArr2);
        md3.a(jv4Var, md3Var.g, y64VarArr2);
        md3.b(jv4Var, md3Var.g, y64VarArr2);
        hd3 hd3Var2 = md3Var.g;
        Context context3 = md3Var.d;
        int i27 = jv4Var.a;
        Pair e = md3.e(y64VarArr2, i23);
        if (e == null) {
            int i28 = 0;
            while (true) {
                if (i28 >= i27) {
                    i6 = i27;
                    z2 = false;
                    break;
                }
                if (2 == iArr15[i28] && m8fVarArr2[i28].a > 0) {
                    i6 = i27;
                    z2 = true;
                    break;
                }
                i28++;
            }
            i = i6;
            iArr = iArr9;
            context = context3;
            Pair l3 = md3.l(1, jv4Var, iArr8, new vh((Object) md3Var, (Object) hd3Var2, z2, (Object) iArr, (byte) 3), new mz2((byte) 7));
            if (l3 != null) {
                y64VarArr2[((Integer) l3.second).intValue()] = (y64) l3.first;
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
            y64 y64Var = (y64) e.first;
            str = y64Var.a.d[y64Var.b[0]].d;
        }
        Pair e2 = md3.e(y64VarArr2, 2);
        Pair e3 = md3.e(y64VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (hd3Var2.w.a == 2) {
                hd3Var = hd3Var2;
                y64VarArr = y64VarArr2;
                i2 = i26;
                str2 = str;
                l2 = null;
            } else {
                Point A = (!hd3Var2.k || context == null) ? null : ojf.A(context);
                i2 = i26;
                hd3Var = hd3Var2;
                y64VarArr = y64VarArr2;
                str2 = str;
                l2 = md3.l(2, jv4Var, iArr8, new zu((Object) hd3Var, (Object) str, (Object) iArr, (Object) A, (byte) 11), new mz2((byte) 6));
            }
            Pair l4 = ((hd3Var.E || l2 == null) && hd3Var.w.a != 2) ? md3.l(4, jv4Var, iArr8, new cd3(hd3Var), new mz2((byte) 5)) : null;
            if (l4 != null) {
                y64VarArr[((Integer) l4.second).intValue()] = (y64) l4.first;
            } else if (l2 != null) {
                y64VarArr[((Integer) l2.second).intValue()] = (y64) l2.first;
            }
        } else {
            hd3Var = hd3Var2;
            y64VarArr = y64VarArr2;
            i2 = i26;
            str2 = str;
        }
        if (md3.e(y64VarArr, 3) == null) {
            if (hd3Var.w.a == 2) {
                l = null;
            } else {
                if (!hd3Var.B || context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                    str3 = null;
                } else {
                    String str4 = ojf.a;
                    str3 = locale.toLanguageTag();
                }
                l = md3.l(3, jv4Var, iArr8, new st2((Object) hd3Var, (Object) str2, (Object) str3, (byte) 5), new mz2((byte) 8));
            }
            if (l != null) {
                y64VarArr[((Integer) l.second).intValue()] = (y64) l.first;
            }
        }
        int b = s98.b(0, 0, 0, 0);
        if (hd3Var.w.a == 2) {
            iArr2 = iArr15;
            m8fVarArr = m8fVarArr2;
            iArr3 = iArr8;
            i3 = i;
        } else {
            int i29 = jq5.c;
            iq5 iq5Var = new iq5(4);
            int i30 = 0;
            while (i30 < i2) {
                y64 y64Var2 = y64VarArr[i30];
                if (y64Var2 != null) {
                    l8f l8fVar = y64Var2.a;
                    if (!hd3Var.E0.get(i30) && !hd3Var.I.contains(Integer.valueOf(l8fVar.c))) {
                        iq5Var.f(l8fVar.b);
                        int i31 = 0;
                        while (true) {
                            int[] iArr16 = y64Var2.b;
                            i4 = i30;
                            if (i31 < iArr16.length) {
                                String str5 = l8fVar.d[iArr16[i31]].n;
                                if (str5 != null) {
                                    iq5Var.f(str5);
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
            jq5 h = iq5Var.h();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            i3 = i;
            int i32 = 0;
            while (i32 < i3) {
                int i33 = i32;
                if (iArr15[i32] != 5) {
                    iArr4 = iArr15;
                } else {
                    m8f m8fVar4 = m8fVarArr2[i33];
                    iArr4 = iArr15;
                    int i34 = 0;
                    while (i34 < m8fVar4.a) {
                        l8f a2 = m8fVar4.a(i34);
                        arrayList.add(a2);
                        m8f m8fVar5 = m8fVar4;
                        int[] iArr17 = (int[]) iArr8[i33][i34].clone();
                        m8f[] m8fVarArr3 = m8fVarArr2;
                        int[][][] iArr18 = iArr8;
                        for (int i35 = 0; i35 < iArr17.length; i35++) {
                            String str6 = a2.d[i35].n;
                            if (str6 != null && !h.contains(str6)) {
                                iArr17[i35] = b;
                            }
                        }
                        arrayList2.add(iArr17);
                        i34++;
                        m8fVarArr2 = m8fVarArr3;
                        m8fVar4 = m8fVar5;
                        iArr8 = iArr18;
                    }
                }
                i32 = i33 + 1;
                iArr15 = iArr4;
                m8fVarArr2 = m8fVarArr2;
                iArr8 = iArr8;
            }
            iArr2 = iArr15;
            m8fVarArr = m8fVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            l8f[] l8fVarArr2 = new l8f[size];
            d7i.q(arrayList.size() == size);
            arrayList.toArray(l8fVarArr2);
            m8f m8fVar6 = new m8f(l8fVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2][];
            d7i.q(arrayList2.size() == size2);
            arrayList2.toArray(iArr19);
            for (int i36 = 0; i36 < i3; i36++) {
                if (iArr2[i36] == 5) {
                    y64 k = md3.k(m8fVar6, iArr19, hd3Var);
                    y64VarArr[i36] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[m8fVar6.b(k.a)], b);
                }
            }
        }
        for (int i37 = 0; i37 < i3; i37++) {
            int i38 = iArr2[i37];
            if (i38 != 2 && i38 != 1 && i38 != 3 && i38 != 4 && i38 != 5 && y64VarArr[i37] == null) {
                y64VarArr[i37] = md3.k(m8fVarArr[i37], iArr3[i37], hd3Var);
            }
        }
        md3.c(jv4Var, md3Var.g, y64VarArr);
        md3.a(jv4Var, md3Var.g, y64VarArr);
        md3.b(jv4Var, md3Var.g, y64VarArr);
        asi asiVar = md3Var.e;
        aa3 aa3Var = md3Var.b;
        aa3Var.getClass();
        asiVar.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (y64 y64Var3 : y64VarArr) {
            if (y64Var3 == null || y64Var3.b.length <= 1) {
                arrayList3.add(null);
            } else {
                vp5 p = xp5.p();
                p.c(new pa(0L, 0L));
                arrayList3.add(p);
            }
        }
        int length4 = y64VarArr.length;
        long[][] jArr2 = new long[length4][];
        for (int i39 = 0; i39 < y64VarArr.length; i39++) {
            y64 y64Var4 = y64VarArr[i39];
            if (y64Var4 == null) {
                jArr2[i39] = new long[0];
            } else {
                int[] iArr20 = y64Var4.b;
                jArr2[i39] = new long[iArr20.length];
                for (int i40 = 0; i40 < iArr20.length; i40++) {
                    long j = y64Var4.a.d[iArr20[i40]].k;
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
        inh.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(wl7.b);
        bk7 bk7Var = new bk7();
        inh.b(2, "expectedValuesPerKey");
        ck7 ck7Var = new ck7(treeMap);
        ck7Var.h = bk7Var;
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
                    ck7Var.n(Double.valueOf(d2 == 0.0d ? 1.0d : (((d3 + dArr[i45]) * 0.5d) - dArr[0]) / d2), Integer.valueOf(i42));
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
        Collection collection = ck7Var.c;
        if (collection == null) {
            collection = new r3(ck7Var, (byte) 1);
            ck7Var.c = collection;
        }
        xp5 q = xp5.q(collection);
        for (int i46 = 0; i46 < q.size(); i46++) {
            int intValue = ((Integer) q.get(i46)).intValue();
            int i47 = iArr22[intValue] + 1;
            iArr22[intValue] = i47;
            jArr4[intValue] = jArr8[intValue][i47];
            qa.v(arrayList3, jArr4);
        }
        for (int i48 = 0; i48 < y64VarArr.length; i48++) {
            if (arrayList3.get(i48) != null) {
                jArr4[i48] = jArr4[i48] << 1;
            }
        }
        qa.v(arrayList3, jArr4);
        vp5 p2 = xp5.p();
        for (int i49 = 0; i49 < arrayList3.size(); i49++) {
            vp5 vp5Var = (vp5) arrayList3.get(i49);
            p2.c(vp5Var == null ? da9.e : vp5Var.g());
        }
        da9 g = p2.g();
        z64[] z64VarArr = new z64[y64VarArr.length];
        for (int i50 = 0; i50 < y64VarArr.length; i50++) {
            y64 y64Var5 = y64VarArr[i50];
            if (y64Var5 != null) {
                int[] iArr23 = y64Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    l8f l8fVar2 = y64Var5.a;
                    z64VarArr[i50] = length6 == 1 ? new pk4(0, l8fVar2, new int[]{iArr23[0]}) : new qa(l8fVar2, iArr23, aa3Var, (xp5) g.get(i50));
                }
            }
        }
        kb9[] kb9VarArr = new kb9[i2];
        for (int i51 = 0; i51 < i2; i51++) {
            kb9VarArr[i51] = (md3Var.g.E0.get(i51) || md3Var.g.I.contains(Integer.valueOf(((int[]) jv4Var.b)[i51])) || (((int[]) jv4Var.b)[i51] != -2 && z64VarArr[i51] == null)) ? null : kb9.c;
        }
        md3Var.g.getClass();
        hd3 hd3Var3 = md3Var.g;
        if (hd3Var3.w.a != 0) {
            int i52 = 0;
            int i53 = 0;
            int i54 = -1;
            while (true) {
                if (i52 < jv4Var.a) {
                    int i55 = ((int[]) jv4Var.b)[i52];
                    z64 z64Var = z64VarArr[i52];
                    if (i55 != 1) {
                        if (z64Var != null) {
                            break;
                        }
                    } else if (z64Var != null && z64Var.length() == 1) {
                        if (md3.j(hd3Var3, iArr3[i52][((m8f[]) jv4Var.c)[i52].b(z64Var.c())][z64Var.j(0)], z64Var.n())) {
                            i53++;
                            i54 = i52;
                        }
                    }
                    i52++;
                } else if (i53 == 1) {
                    int i56 = hd3Var3.w.b ? 1 : 2;
                    kb9 kb9Var = kb9VarArr[i54];
                    kb9VarArr[i54] = new kb9(i56, kb9Var != null && kb9Var.b);
                }
            }
        }
        Pair create = Pair.create(kb9VarArr, z64VarArr);
        z64[] z64VarArr2 = (z64[]) create.second;
        int length7 = z64VarArr2.length;
        List[] listArr = new List[length7];
        for (int i57 = 0; i57 < z64VarArr2.length; i57++) {
            z64 z64Var2 = z64VarArr2[i57];
            if (z64Var2 != null) {
                da9Var = xp5.u(z64Var2);
            } else {
                sn4 sn4Var = xp5.b;
                da9Var = da9.e;
            }
            listArr[i57] = da9Var;
        }
        vp5 vp5Var2 = new vp5(4);
        int i58 = 0;
        while (true) {
            int i59 = jv4Var.a;
            m8f[] m8fVarArr4 = (m8f[]) jv4Var.c;
            if (i58 >= i59) {
                break;
            }
            m8f m8fVar7 = m8fVarArr4[i58];
            int i60 = 0;
            while (i60 < m8fVar7.a) {
                l8f a3 = m8fVar7.a(i60);
                int i61 = m8fVarArr4[i58].a(i60).a;
                int[] iArr24 = new int[i61];
                int i62 = 0;
                int i63 = 0;
                while (i63 < i61) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) jv4Var.e)[i58][i60][i63] & 7) == 4) {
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
                    String str8 = m8fVarArr4[i65].a(i60).d[copyOf[i66]].t;
                    int i68 = i67 + 1;
                    if (i67 == 0) {
                        str7 = str8;
                    } else {
                        z3 |= !Objects.equals(str7, str8);
                    }
                    i64 = Math.min(i64, ((int[][][]) jv4Var.e)[i65][i60][i66] & 24);
                    i66++;
                    i67 = i68;
                    copyOf = iArr25;
                }
                if (z3) {
                    i64 = Math.min(i64, ((int[]) jv4Var.d)[i65]);
                }
                boolean z4 = i64 != 0;
                int i69 = a3.a;
                int[] iArr26 = new int[i69];
                boolean[] zArr = new boolean[i69];
                int i70 = 0;
                while (i70 < a3.a) {
                    iArr26[i70] = ((int[][][]) jv4Var.e)[i65][i60][i70] & 7;
                    int i71 = 0;
                    boolean z5 = false;
                    while (i71 < length7) {
                        List list = listArr3[i71];
                        int i72 = length7;
                        m8f m8fVar8 = m8fVar7;
                        int i73 = 0;
                        while (true) {
                            if (i73 < list.size()) {
                                z64 z64Var3 = (z64) list.get(i73);
                                int i74 = i73;
                                if (z64Var3.c().equals(a3) && z64Var3.u(i70) != -1) {
                                    z5 = true;
                                    break;
                                }
                                i73 = i74 + 1;
                            }
                        }
                        i71++;
                        length7 = i72;
                        m8fVar7 = m8fVar8;
                    }
                    zArr[i70] = z5;
                    i70++;
                    m8fVar7 = m8fVar7;
                }
                vp5Var2.c(new v8f(a3, z4, iArr26, zArr));
                i60++;
                listArr = listArr3;
                i58 = i65;
                length7 = length7;
                m8fVar7 = m8fVar7;
            }
            i58++;
        }
        m8f m8fVar9 = (m8f) jv4Var.f;
        for (int i75 = 0; i75 < m8fVar9.a; i75++) {
            l8f a4 = m8fVar9.a(i75);
            int[] iArr27 = new int[a4.a];
            Arrays.fill(iArr27, 0);
            vp5Var2.c(new v8f(a4, false, iArr27, new boolean[a4.a]));
        }
        hm6 hm6Var = new hm6((kb9[]) create.first, (z64[]) create.second, new w8f(vp5Var2.g()), jv4Var);
        for (int i76 = 0; i76 < hm6Var.b; i76++) {
            boolean z6 = hm6Var.z(i76);
            z64[] z64VarArr3 = (z64[]) hm6Var.d;
            if (z6) {
                d7i.q(z64VarArr3[i76] != null || this.j[i76].b == -2);
            } else {
                d7i.q(z64VarArr3[i76] == null);
            }
        }
        for (z64 z64Var4 : (z64[]) hm6Var.d) {
            if (z64Var4 != null) {
                z64Var4.q(f);
                z64Var4.h(z);
            }
        }
        return hm6Var;
    }
}
