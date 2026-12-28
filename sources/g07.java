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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class g07 {
    public final ds6 a;
    public final Object b;
    public final f1a[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public h07 g;
    public final boolean[] h;
    public final boolean[] i;
    public final ui0[] j;
    public final gg3 k;
    public final n67 l;
    public g07 m;
    public xwe n;
    public gxe o;
    public long p;

    public g07(ui0[] ui0VarArr, long j, gg3 gg3Var, bl2 bl2Var, n67 n67Var, h07 h07Var, gxe gxeVar) {
        this.j = ui0VarArr;
        this.p = j;
        this.k = gg3Var;
        this.l = n67Var;
        a67 a67Var = h07Var.a;
        Object obj = a67Var.a;
        this.b = obj;
        this.g = h07Var;
        this.n = xwe.d;
        this.o = gxeVar;
        this.c = new f1a[ui0VarArr.length];
        this.h = new boolean[ui0VarArr.length];
        this.i = new boolean[ui0VarArr.length];
        long j2 = h07Var.b;
        n67Var.getClass();
        int i = dp8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        a67 a = a67Var.a(pair.second);
        m67 m67Var = (m67) n67Var.e.get(obj2);
        m67Var.getClass();
        n67Var.h.add(m67Var);
        l67 l67Var = (l67) n67Var.g.get(m67Var);
        if (l67Var != null) {
            l67Var.a.f(l67Var.b);
        }
        m67Var.c.add(a);
        ds6 c = m67Var.a.c(a, bl2Var, j2);
        n67Var.d.put(c, m67Var);
        n67Var.c();
        this.a = c;
    }

    public final long a(gxe gxeVar, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        ui0[] ui0VarArr;
        boolean[] zArr3;
        f1a[] f1aVarArr;
        ra4[] ra4VarArr = (ra4[]) gxeVar.d;
        int i = 0;
        while (true) {
            int i2 = gxeVar.b;
            zArr2 = this.i;
            boolean z2 = true;
            if (i >= i2) {
                break;
            }
            if (z || !gxeVar.q(this.o, i)) {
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
            f1aVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (ui0VarArr[i3].b == -2) {
                f1aVarArr[i3] = null;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = gxeVar;
        c();
        long g = this.a.g(ra4VarArr, zArr3, f1aVarArr, zArr, j);
        for (int i4 = 0; i4 < ui0VarArr.length; i4++) {
            if (ui0VarArr[i4].b == -2 && this.o.r(i4)) {
                f1aVarArr[i4] = new e64();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < f1aVarArr.length; i5++) {
            if (f1aVarArr[i5] != null) {
                evh.q(gxeVar.r(i5));
                if (ui0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                evh.q(ra4VarArr[i5] == null);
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
            gxe gxeVar = this.o;
            if (i >= gxeVar.b) {
                return;
            }
            boolean r = gxeVar.r(i);
            ra4 ra4Var = ((ra4[]) this.o.d)[i];
            if (r && ra4Var != null) {
                ra4Var.l();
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
            gxe gxeVar = this.o;
            if (i >= gxeVar.b) {
                return;
            }
            boolean r = gxeVar.r(i);
            ra4 ra4Var = ((ra4[]) this.o.d)[i];
            if (r && ra4Var != null) {
                ra4Var.enable();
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

    public final void f(float f, cne cneVar, boolean z) {
        this.e = true;
        this.n = this.a.s();
        gxe j = j(f, cneVar, z);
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
        n67 n67Var = this.l;
        ds6 ds6Var = this.a;
        try {
            IdentityHashMap identityHashMap = n67Var.d;
            m67 m67Var = (m67) identityHashMap.remove(ds6Var);
            m67Var.getClass();
            m67Var.a.o(ds6Var);
            m67Var.c.remove(ds6Var.a);
            if (!identityHashMap.isEmpty()) {
                n67Var.c();
            }
            n67Var.d(m67Var);
        } catch (RuntimeException e) {
            cdg.e("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final gxe j(float f, cne cneVar, boolean z) {
        int i;
        int[] iArr;
        Context context;
        String str;
        bg3 bg3Var;
        qa4[] qa4VarArr;
        int i2;
        String str2;
        int i3;
        int[] iArr2;
        xwe[] xweVarArr;
        int[][][] iArr3;
        int[] iArr4;
        int i4;
        oh9 oh9Var;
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
        gg3 gg3Var = this.k;
        ui0[] ui0VarArr = this.j;
        xwe xweVar = this.n;
        gg3Var.getClass();
        int i7 = 1;
        int[] iArr7 = new int[ui0VarArr.length + 1];
        int length = ui0VarArr.length + 1;
        wwe[][] wweVarArr = new wwe[length][];
        int[][][] iArr8 = new int[ui0VarArr.length + 1][][];
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = xweVar.a;
            wweVarArr[i8] = new wwe[i9];
            iArr8[i8] = new int[i9][];
        }
        int length2 = ui0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i10 = 0; i10 < length2; i10++) {
            iArr9[i10] = ui0VarArr[i10].H();
        }
        int i11 = 0;
        while (i11 < xweVar.a) {
            wwe a = xweVar.a(i11);
            int i12 = a.c == 5 ? i7 : 0;
            int length3 = ui0VarArr.length;
            int i13 = i7;
            int i14 = 0;
            int i15 = 0;
            while (i15 < ui0VarArr.length) {
                ui0 ui0Var = ui0VarArr[i15];
                xwe xweVar2 = xweVar;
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
                xweVar = xweVar2;
                iArr7 = iArr10;
                i7 = i16;
            }
            xwe xweVar3 = xweVar;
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
            wweVarArr[length3][i22] = a;
            iArr8[length3][i22] = iArr6;
            iArr11[length3] = i22 + 1;
            i11++;
            xweVar = xweVar3;
            iArr7 = iArr11;
            i7 = i20;
        }
        int[] iArr13 = iArr7;
        int i23 = i7;
        char c = 7;
        xwe[] xweVarArr2 = new xwe[ui0VarArr.length];
        String[] strArr = new String[ui0VarArr.length];
        int[] iArr14 = new int[ui0VarArr.length];
        for (int i24 = 0; i24 < ui0VarArr.length; i24++) {
            int i25 = iArr13[i24];
            xweVarArr2[i24] = new xwe((wwe[]) t7f.Z(i25, wweVarArr[i24]));
            iArr8[i24] = (int[][]) t7f.Z(i25, iArr8[i24]);
            strArr[i24] = ui0VarArr[i24].i();
            iArr14[i24] = ui0VarArr[i24].b;
        }
        int[] iArr15 = iArr14;
        sz4 sz4Var = new sz4(iArr15, xweVarArr2, iArr9, iArr8, new xwe((wwe[]) t7f.Z(iArr13[ui0VarArr.length], wweVarArr[ui0VarArr.length])));
        gg3Var.h = Thread.currentThread();
        Boolean bool = gg3Var.k;
        if (bool == null && (context2 = gg3Var.d) != null) {
            bool = Boolean.valueOf(t7f.T(context2));
            gg3Var.k = bool;
        }
        if (gg3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && gg3Var.i == null) {
            gg3Var.i = new owa(gg3Var.d, new ed3(gg3Var, (byte) 2), bool);
        }
        int i26 = sz4Var.a;
        qa4[] qa4VarArr2 = new qa4[i26];
        gg3.c(sz4Var, gg3Var.g, qa4VarArr2);
        gg3.a(sz4Var, gg3Var.g, qa4VarArr2);
        gg3.b(sz4Var, gg3Var.g, qa4VarArr2);
        bg3 bg3Var2 = gg3Var.g;
        Context context3 = gg3Var.d;
        int i27 = sz4Var.a;
        Pair e = gg3.e(qa4VarArr2, i23);
        if (e == null) {
            int i28 = 0;
            while (true) {
                if (i28 >= i27) {
                    i6 = i27;
                    z2 = false;
                    break;
                }
                if (2 == iArr15[i28] && xweVarArr2[i28].a > 0) {
                    i6 = i27;
                    z2 = true;
                    break;
                }
                i28++;
            }
            i = i6;
            iArr = iArr9;
            context = context3;
            Pair l3 = gg3.l(1, sz4Var, iArr8, new rh((Object) gg3Var, (Object) bg3Var2, z2, (Object) iArr, (byte) 3), new a23((byte) 7));
            if (l3 != null) {
                qa4VarArr2[((Integer) l3.second).intValue()] = (qa4) l3.first;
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
            qa4 qa4Var = (qa4) e.first;
            str = qa4Var.a.d[qa4Var.b[0]].d;
        }
        Pair e2 = gg3.e(qa4VarArr2, 2);
        Pair e3 = gg3.e(qa4VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (bg3Var2.w.a == 2) {
                bg3Var = bg3Var2;
                qa4VarArr = qa4VarArr2;
                i2 = i26;
                str2 = str;
                l2 = null;
            } else {
                Point A = (!bg3Var2.k || context == null) ? null : t7f.A(context);
                i2 = i26;
                bg3Var = bg3Var2;
                qa4VarArr = qa4VarArr2;
                str2 = str;
                l2 = gg3.l(2, sz4Var, iArr8, new yu((Object) bg3Var, (Object) str, (Object) iArr, (Object) A, (byte) 11), new a23((byte) 6));
            }
            Pair l4 = ((bg3Var.E || l2 == null) && bg3Var.w.a != 2) ? gg3.l(4, sz4Var, iArr8, new wf3(bg3Var), new a23((byte) 5)) : null;
            if (l4 != null) {
                qa4VarArr[((Integer) l4.second).intValue()] = (qa4) l4.first;
            } else if (l2 != null) {
                qa4VarArr[((Integer) l2.second).intValue()] = (qa4) l2.first;
            }
        } else {
            bg3Var = bg3Var2;
            qa4VarArr = qa4VarArr2;
            i2 = i26;
            str2 = str;
        }
        if (gg3.e(qa4VarArr, 3) == null) {
            if (bg3Var.w.a == 2) {
                l = null;
            } else {
                if (!bg3Var.B || context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                    str3 = null;
                } else {
                    String str4 = t7f.a;
                    str3 = locale.toLanguageTag();
                }
                l = gg3.l(3, sz4Var, iArr8, new ew2((Object) bg3Var, (Object) str2, (Object) str3, (byte) 5), new a23((byte) 8));
            }
            if (l != null) {
                qa4VarArr[((Integer) l.second).intValue()] = (qa4) l.first;
            }
        }
        int b = g59.b(0, 0, 0, 0);
        if (bg3Var.w.a == 2) {
            iArr2 = iArr15;
            xweVarArr = xweVarArr2;
            iArr3 = iArr8;
            i3 = i;
        } else {
            int i29 = pv5.c;
            ov5 ov5Var = new ov5(4);
            int i30 = 0;
            while (i30 < i2) {
                qa4 qa4Var2 = qa4VarArr[i30];
                if (qa4Var2 != null) {
                    wwe wweVar = qa4Var2.a;
                    if (!bg3Var.E0.get(i30) && !bg3Var.I.contains(Integer.valueOf(wweVar.c))) {
                        ov5Var.f(wweVar.b);
                        int i31 = 0;
                        while (true) {
                            int[] iArr16 = qa4Var2.b;
                            i4 = i30;
                            if (i31 < iArr16.length) {
                                String str5 = wweVar.d[iArr16[i31]].n;
                                if (str5 != null) {
                                    ov5Var.c(str5);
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
            pv5 h = ov5Var.h();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            i3 = i;
            int i32 = 0;
            while (i32 < i3) {
                int i33 = i32;
                if (iArr15[i32] != 5) {
                    iArr4 = iArr15;
                } else {
                    xwe xweVar4 = xweVarArr2[i33];
                    iArr4 = iArr15;
                    int i34 = 0;
                    while (i34 < xweVar4.a) {
                        wwe a2 = xweVar4.a(i34);
                        arrayList.add(a2);
                        xwe xweVar5 = xweVar4;
                        int[] iArr17 = (int[]) iArr8[i33][i34].clone();
                        xwe[] xweVarArr3 = xweVarArr2;
                        int[][][] iArr18 = iArr8;
                        for (int i35 = 0; i35 < iArr17.length; i35++) {
                            String str6 = a2.d[i35].n;
                            if (str6 != null && !h.contains(str6)) {
                                iArr17[i35] = b;
                            }
                        }
                        arrayList2.add(iArr17);
                        i34++;
                        xweVarArr2 = xweVarArr3;
                        xweVar4 = xweVar5;
                        iArr8 = iArr18;
                    }
                }
                i32 = i33 + 1;
                iArr15 = iArr4;
                xweVarArr2 = xweVarArr2;
                iArr8 = iArr8;
            }
            iArr2 = iArr15;
            xweVarArr = xweVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            wwe[] wweVarArr2 = new wwe[size];
            evh.q(arrayList.size() == size);
            arrayList.toArray(wweVarArr2);
            xwe xweVar6 = new xwe(wweVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2][];
            evh.q(arrayList2.size() == size2);
            arrayList2.toArray(iArr19);
            for (int i36 = 0; i36 < i3; i36++) {
                if (iArr2[i36] == 5) {
                    qa4 k = gg3.k(xweVar6, iArr19, bg3Var);
                    qa4VarArr[i36] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[xweVar6.b(k.a)], b);
                }
            }
        }
        for (int i37 = 0; i37 < i3; i37++) {
            int i38 = iArr2[i37];
            if (i38 != 2 && i38 != 1 && i38 != 3 && i38 != 4 && i38 != 5 && qa4VarArr[i37] == null) {
                qa4VarArr[i37] = gg3.k(xweVarArr[i37], iArr3[i37], bg3Var);
            }
        }
        gg3.c(sz4Var, gg3Var.g, qa4VarArr);
        gg3.a(sz4Var, gg3Var.g, qa4VarArr);
        gg3.b(sz4Var, gg3Var.g, qa4VarArr);
        chi chiVar = gg3Var.e;
        tc3 tc3Var = gg3Var.b;
        tc3Var.getClass();
        chiVar.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (qa4 qa4Var3 : qa4VarArr) {
            if (qa4Var3 == null || qa4Var3.b.length <= 1) {
                arrayList3.add(null);
            } else {
                bv5 p = dv5.p();
                p.c(new na(0L, 0L));
                arrayList3.add(p);
            }
        }
        int length4 = qa4VarArr.length;
        long[][] jArr2 = new long[length4][];
        for (int i39 = 0; i39 < qa4VarArr.length; i39++) {
            qa4 qa4Var4 = qa4VarArr[i39];
            if (qa4Var4 == null) {
                jArr2[i39] = new long[0];
            } else {
                int[] iArr20 = qa4Var4.b;
                jArr2[i39] = new long[iArr20.length];
                for (int i40 = 0; i40 < iArr20.length; i40++) {
                    long j = qa4Var4.a.d[iArr20[i40]].k;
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
        ebh.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(lr7.b);
        rp7 rp7Var = new rp7();
        ebh.b(2, "expectedValuesPerKey");
        sp7 sp7Var = new sp7(treeMap);
        sp7Var.h = rp7Var;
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
                    sp7Var.n(Double.valueOf(d2 == 0.0d ? 1.0d : (((d3 + dArr[i45]) * 0.5d) - dArr[0]) / d2), Integer.valueOf(i42));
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
        Collection collection = sp7Var.c;
        if (collection == null) {
            collection = new q3(sp7Var, (byte) 1);
            sp7Var.c = collection;
        }
        dv5 q = dv5.q(collection);
        for (int i46 = 0; i46 < q.size(); i46++) {
            int intValue = ((Integer) q.get(i46)).intValue();
            int i47 = iArr22[intValue] + 1;
            iArr22[intValue] = i47;
            jArr4[intValue] = jArr8[intValue][i47];
            oa.v(arrayList3, jArr4);
        }
        for (int i48 = 0; i48 < qa4VarArr.length; i48++) {
            if (arrayList3.get(i48) != null) {
                jArr4[i48] = jArr4[i48] << 1;
            }
        }
        oa.v(arrayList3, jArr4);
        bv5 p2 = dv5.p();
        for (int i49 = 0; i49 < arrayList3.size(); i49++) {
            bv5 bv5Var = (bv5) arrayList3.get(i49);
            p2.c(bv5Var == null ? oh9.e : bv5Var.g());
        }
        oh9 g = p2.g();
        ra4[] ra4VarArr = new ra4[qa4VarArr.length];
        for (int i50 = 0; i50 < qa4VarArr.length; i50++) {
            qa4 qa4Var5 = qa4VarArr[i50];
            if (qa4Var5 != null) {
                int[] iArr23 = qa4Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    wwe wweVar2 = qa4Var5.a;
                    ra4VarArr[i50] = length6 == 1 ? new uo4(0, wweVar2, new int[]{iArr23[0]}) : new oa(wweVar2, iArr23, tc3Var, (dv5) g.get(i50));
                }
            }
        }
        vi9[] vi9VarArr = new vi9[i2];
        for (int i51 = 0; i51 < i2; i51++) {
            vi9VarArr[i51] = (gg3Var.g.E0.get(i51) || gg3Var.g.I.contains(Integer.valueOf(((int[]) sz4Var.b)[i51])) || (((int[]) sz4Var.b)[i51] != -2 && ra4VarArr[i51] == null)) ? null : vi9.c;
        }
        gg3Var.g.getClass();
        bg3 bg3Var3 = gg3Var.g;
        if (bg3Var3.w.a != 0) {
            int i52 = 0;
            int i53 = 0;
            int i54 = -1;
            while (true) {
                if (i52 < sz4Var.a) {
                    int i55 = ((int[]) sz4Var.b)[i52];
                    ra4 ra4Var = ra4VarArr[i52];
                    if (i55 != 1) {
                        if (ra4Var != null) {
                            break;
                        }
                    } else if (ra4Var != null && ra4Var.length() == 1) {
                        if (gg3.j(bg3Var3, iArr3[i52][((xwe[]) sz4Var.c)[i52].b(ra4Var.c())][ra4Var.j(0)], ra4Var.n())) {
                            i53++;
                            i54 = i52;
                        }
                    }
                    i52++;
                } else if (i53 == 1) {
                    int i56 = bg3Var3.w.b ? 1 : 2;
                    vi9 vi9Var = vi9VarArr[i54];
                    vi9VarArr[i54] = new vi9(i56, vi9Var != null && vi9Var.b);
                }
            }
        }
        Pair create = Pair.create(vi9VarArr, ra4VarArr);
        ra4[] ra4VarArr2 = (ra4[]) create.second;
        int length7 = ra4VarArr2.length;
        List[] listArr = new List[length7];
        for (int i57 = 0; i57 < ra4VarArr2.length; i57++) {
            ra4 ra4Var2 = ra4VarArr2[i57];
            if (ra4Var2 != null) {
                oh9Var = dv5.u(ra4Var2);
            } else {
                xr4 xr4Var = dv5.b;
                oh9Var = oh9.e;
            }
            listArr[i57] = oh9Var;
        }
        bv5 bv5Var2 = new bv5(4);
        int i58 = 0;
        while (true) {
            int i59 = sz4Var.a;
            xwe[] xweVarArr4 = (xwe[]) sz4Var.c;
            if (i58 >= i59) {
                break;
            }
            xwe xweVar7 = xweVarArr4[i58];
            int i60 = 0;
            while (i60 < xweVar7.a) {
                wwe a3 = xweVar7.a(i60);
                int i61 = xweVarArr4[i58].a(i60).a;
                int[] iArr24 = new int[i61];
                int i62 = 0;
                int i63 = 0;
                while (i63 < i61) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) sz4Var.e)[i58][i60][i63] & 7) == 4) {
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
                    String str8 = xweVarArr4[i65].a(i60).d[copyOf[i66]].t;
                    int i68 = i67 + 1;
                    if (i67 == 0) {
                        str7 = str8;
                    } else {
                        z3 |= !Objects.equals(str7, str8);
                    }
                    i64 = Math.min(i64, ((int[][][]) sz4Var.e)[i65][i60][i66] & 24);
                    i66++;
                    i67 = i68;
                    copyOf = iArr25;
                }
                if (z3) {
                    i64 = Math.min(i64, ((int[]) sz4Var.d)[i65]);
                }
                boolean z4 = i64 != 0;
                int i69 = a3.a;
                int[] iArr26 = new int[i69];
                boolean[] zArr = new boolean[i69];
                int i70 = 0;
                while (i70 < a3.a) {
                    iArr26[i70] = ((int[][][]) sz4Var.e)[i65][i60][i70] & 7;
                    int i71 = 0;
                    boolean z5 = false;
                    while (i71 < length7) {
                        List list = listArr3[i71];
                        int i72 = length7;
                        xwe xweVar8 = xweVar7;
                        int i73 = 0;
                        while (true) {
                            if (i73 < list.size()) {
                                ra4 ra4Var3 = (ra4) list.get(i73);
                                int i74 = i73;
                                if (ra4Var3.c().equals(a3) && ra4Var3.u(i70) != -1) {
                                    z5 = true;
                                    break;
                                }
                                i73 = i74 + 1;
                            }
                        }
                        i71++;
                        length7 = i72;
                        xweVar7 = xweVar8;
                    }
                    zArr[i70] = z5;
                    i70++;
                    xweVar7 = xweVar7;
                }
                bv5Var2.c(new hxe(a3, z4, iArr26, zArr));
                i60++;
                listArr = listArr3;
                i58 = i65;
                length7 = length7;
                xweVar7 = xweVar7;
            }
            i58++;
        }
        xwe xweVar9 = (xwe) sz4Var.f;
        for (int i75 = 0; i75 < xweVar9.a; i75++) {
            wwe a4 = xweVar9.a(i75);
            int[] iArr27 = new int[a4.a];
            Arrays.fill(iArr27, 0);
            bv5Var2.c(new hxe(a4, false, iArr27, new boolean[a4.a]));
        }
        gxe gxeVar = new gxe((vi9[]) create.first, (ra4[]) create.second, new ixe(bv5Var2.g()), sz4Var);
        for (int i76 = 0; i76 < gxeVar.b; i76++) {
            boolean r = gxeVar.r(i76);
            ra4[] ra4VarArr3 = (ra4[]) gxeVar.d;
            if (r) {
                evh.q(ra4VarArr3[i76] != null || this.j[i76].b == -2);
            } else {
                evh.q(ra4VarArr3[i76] == null);
            }
        }
        for (ra4 ra4Var4 : (ra4[]) gxeVar.d) {
            if (ra4Var4 != null) {
                ra4Var4.q(f);
                ra4Var4.h(z);
            }
        }
        return gxeVar;
    }
}
