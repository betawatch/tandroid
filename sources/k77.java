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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class k77 {
    public final jz6 a;
    public final Object b;
    public final cba[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public l77 g;
    public final boolean[] h;
    public final boolean[] i;
    public final qj0[] j;
    public final kj3 k;
    public final sd7 l;
    public k77 m;
    public smc n;
    public dy6 o;
    public long p;

    public k77(qj0[] qj0VarArr, long j, kj3 kj3Var, b73 b73Var, sd7 sd7Var, l77 l77Var, dy6 dy6Var) {
        this.j = qj0VarArr;
        this.p = j;
        this.k = kj3Var;
        this.l = sd7Var;
        fd7 fd7Var = l77Var.a;
        Object obj = fd7Var.a;
        this.b = obj;
        this.g = l77Var;
        this.n = smc.d;
        this.o = dy6Var;
        this.c = new cba[qj0VarArr.length];
        this.h = new boolean[qj0VarArr.length];
        this.i = new boolean[qj0VarArr.length];
        long j2 = l77Var.b;
        sd7Var.getClass();
        int i = sx8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        fd7 a = fd7Var.a(pair.second);
        rd7 rd7Var = (rd7) sd7Var.e.get(obj2);
        rd7Var.getClass();
        sd7Var.h.add(rd7Var);
        qd7 qd7Var = (qd7) sd7Var.g.get(rd7Var);
        if (qd7Var != null) {
            qd7Var.a.f(qd7Var.b);
        }
        rd7Var.c.add(a);
        jz6 c = rd7Var.a.c(a, b73Var, j2);
        sd7Var.d.put(c, rd7Var);
        sd7Var.c();
        this.a = c;
    }

    public final long a(dy6 dy6Var, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        qj0[] qj0VarArr;
        boolean[] zArr3;
        cba[] cbaVarArr;
        ne4[] ne4VarArr = (ne4[]) dy6Var.d;
        int i = 0;
        while (true) {
            int i2 = dy6Var.b;
            zArr2 = this.i;
            boolean z2 = true;
            if (i >= i2) {
                break;
            }
            if (z || !dy6Var.q(this.o, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        int i3 = 0;
        while (true) {
            qj0VarArr = this.j;
            int length = qj0VarArr.length;
            zArr3 = zArr2;
            cbaVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (qj0VarArr[i3].b == -2) {
                cbaVarArr[i3] = null;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = dy6Var;
        c();
        long d = this.a.d(ne4VarArr, zArr3, cbaVarArr, zArr, j);
        for (int i4 = 0; i4 < qj0VarArr.length; i4++) {
            if (qj0VarArr[i4].b == -2 && this.o.r(i4)) {
                cbaVarArr[i4] = new aa4();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < cbaVarArr.length; i5++) {
            if (cbaVarArr[i5] != null) {
                alf.q(dy6Var.r(i5));
                if (qj0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                alf.q(ne4VarArr[i5] == null);
            }
        }
        return d;
    }

    public final void b() {
        if (this.m != null) {
            return;
        }
        int i = 0;
        while (true) {
            dy6 dy6Var = this.o;
            if (i >= dy6Var.b) {
                return;
            }
            boolean r = dy6Var.r(i);
            ne4 ne4Var = ((ne4[]) this.o.d)[i];
            if (r && ne4Var != null) {
                ne4Var.l();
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
            dy6 dy6Var = this.o;
            if (i >= dy6Var.b) {
                return;
            }
            boolean r = dy6Var.r(i);
            ne4 ne4Var = ((ne4[]) this.o.d)[i];
            if (r && ne4Var != null) {
                ne4Var.enable();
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

    public final void f(float f, wcc wccVar, boolean z) {
        this.e = true;
        this.n = this.a.s();
        dy6 j = j(f, wccVar, z);
        l77 l77Var = this.g;
        long j2 = l77Var.b;
        long j3 = l77Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        l77 l77Var2 = this.g;
        this.p = (l77Var2.b - a) + j4;
        this.g = l77Var2.b(a, l77Var2.c);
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
        sd7 sd7Var = this.l;
        jz6 jz6Var = this.a;
        try {
            IdentityHashMap identityHashMap = sd7Var.d;
            rd7 rd7Var = (rd7) identityHashMap.remove(jz6Var);
            rd7Var.getClass();
            rd7Var.a.o(jz6Var);
            rd7Var.c.remove(jz6Var.a);
            if (!identityHashMap.isEmpty()) {
                sd7Var.c();
            }
            sd7Var.d(rd7Var);
        } catch (RuntimeException e) {
            j3e.e("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final dy6 j(float f, wcc wccVar, boolean z) {
        int i;
        fj3 fj3Var;
        int i2;
        int[] iArr;
        Context context;
        String str;
        fj3 fj3Var2;
        int i3;
        me4[] me4VarArr;
        String str2;
        int[] iArr2;
        smc[] smcVarArr;
        int[][][] iArr3;
        int i4;
        int i5;
        int[] iArr4;
        zq9 zq9Var;
        int i6;
        int[] iArr5;
        long[][] jArr;
        String str3;
        Pair l;
        CaptioningManager captioningManager;
        Locale locale;
        Pair l2;
        boolean z2;
        Context context2;
        int[] iArr6;
        kj3 kj3Var = this.k;
        qj0[] qj0VarArr = this.j;
        smc smcVar = this.n;
        kj3Var.getClass();
        byte b = 1;
        int[] iArr7 = new int[qj0VarArr.length + 1];
        int length = qj0VarArr.length + 1;
        rmc[][] rmcVarArr = new rmc[length][];
        int[][][] iArr8 = new int[qj0VarArr.length + 1][][];
        for (int i7 = 0; i7 < length; i7++) {
            int i8 = smcVar.a;
            rmcVarArr[i7] = new rmc[i8];
            iArr8[i7] = new int[i8][];
        }
        int length2 = qj0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i9 = 0; i9 < length2; i9++) {
            iArr9[i9] = qj0VarArr[i9].H();
        }
        int i10 = 0;
        while (i10 < smcVar.a) {
            rmc a = smcVar.a(i10);
            byte b2 = a.c == 5 ? b : (byte) 0;
            int length3 = qj0VarArr.length;
            byte b3 = b;
            int i11 = 0;
            int i12 = 0;
            while (i12 < qj0VarArr.length) {
                qj0 qj0Var = qj0VarArr[i12];
                smc smcVar2 = smcVar;
                int[] iArr10 = iArr7;
                byte b4 = b;
                int i13 = 0;
                for (int i14 = 0; i14 < a.a; i14++) {
                    i13 = Math.max(i13, qj0Var.G(a.d[i14]) & 7);
                }
                byte b5 = iArr10[i12] == 0 ? b4 : (byte) 0;
                if (i13 > i11 || (i13 == i11 && b2 != 0 && b3 == 0 && b5 != 0)) {
                    i11 = i13;
                    b3 = b5;
                    length3 = i12;
                }
                i12++;
                smcVar = smcVar2;
                iArr7 = iArr10;
                b = b4;
            }
            smc smcVar3 = smcVar;
            int[] iArr11 = iArr7;
            byte b6 = b;
            if (length3 == qj0VarArr.length) {
                iArr6 = new int[a.a];
            } else {
                qj0 qj0Var2 = qj0VarArr[length3];
                int[] iArr12 = new int[a.a];
                for (int i15 = 0; i15 < a.a; i15++) {
                    iArr12[i15] = qj0Var2.G(a.d[i15]);
                }
                iArr6 = iArr12;
            }
            int i16 = iArr11[length3];
            rmcVarArr[length3][i16] = a;
            iArr8[length3][i16] = iArr6;
            iArr11[length3] = i16 + 1;
            i10++;
            smcVar = smcVar3;
            iArr7 = iArr11;
            b = b6;
        }
        int[] iArr13 = iArr7;
        byte b7 = b;
        smc[] smcVarArr2 = new smc[qj0VarArr.length];
        String[] strArr = new String[qj0VarArr.length];
        int[] iArr14 = new int[qj0VarArr.length];
        for (int i17 = 0; i17 < qj0VarArr.length; i17++) {
            int i18 = iArr13[i17];
            smcVarArr2[i17] = new smc((rmc[]) ayc.Z(i18, rmcVarArr[i17]));
            iArr8[i17] = (int[][]) ayc.Z(i18, iArr8[i17]);
            strArr[i17] = qj0VarArr[i17].i();
            iArr14[i17] = qj0VarArr[i17].b;
        }
        int[] iArr15 = iArr14;
        y35 y35Var = new y35(iArr15, smcVarArr2, iArr9, iArr8, new smc((rmc[]) ayc.Z(iArr13[qj0VarArr.length], rmcVarArr[qj0VarArr.length])));
        kj3Var.h = Thread.currentThread();
        Boolean bool = kj3Var.k;
        if (bool == null && (context2 = kj3Var.d) != null) {
            bool = Boolean.valueOf(ayc.T(context2));
            kj3Var.k = bool;
        }
        if (kj3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && kj3Var.i == null) {
            kj3Var.i = new x7b(kj3Var.d, new kg3(kj3Var, b7), bool);
        }
        int i19 = y35Var.a;
        me4[] me4VarArr2 = new me4[i19];
        kj3.c(y35Var, kj3Var.g, me4VarArr2);
        kj3.a(y35Var, kj3Var.g, me4VarArr2);
        kj3.b(y35Var, kj3Var.g, me4VarArr2);
        fj3 fj3Var3 = kj3Var.g;
        Context context3 = kj3Var.d;
        int i20 = y35Var.a;
        Pair e = kj3.e(me4VarArr2, 1);
        if (e == null) {
            int i21 = 0;
            while (true) {
                if (i21 >= i20) {
                    z2 = false;
                    break;
                }
                if (2 == iArr15[i21] && smcVarArr2[i21].a > 0) {
                    z2 = true;
                    break;
                }
                i21++;
            }
            i = i20;
            fj3Var = fj3Var3;
            i2 = 2;
            iArr = iArr9;
            context = context3;
            e = kj3.l(1, y35Var, iArr8, new vh((Object) kj3Var, (Object) fj3Var, z2, (Object) iArr, (byte) 3), new d53((byte) 7));
            if (e != null) {
                me4VarArr2[((Integer) e.second).intValue()] = (me4) e.first;
            }
        } else {
            i = i20;
            fj3Var = fj3Var3;
            i2 = 2;
            iArr = iArr9;
            context = context3;
        }
        if (e == null) {
            str = null;
        } else {
            me4 me4Var = (me4) e.first;
            str = me4Var.a.d[me4Var.b[0]].d;
        }
        Pair e2 = kj3.e(me4VarArr2, i2);
        Pair e3 = kj3.e(me4VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (fj3Var.w.a == i2) {
                int i22 = i;
                fj3Var2 = fj3Var;
                i3 = i22;
                me4VarArr = me4VarArr2;
                str2 = str;
                l2 = null;
            } else {
                Point A = (!fj3Var.k || context == null) ? null : ayc.A(context);
                me4VarArr = me4VarArr2;
                int i23 = i;
                fj3Var2 = fj3Var;
                i3 = i23;
                str2 = str;
                l2 = kj3.l(i2, y35Var, iArr8, new ov((Object) fj3Var2, (Object) str, (Object) iArr, (Object) A, (byte) 11), new d53((byte) 6));
            }
            Pair l3 = ((fj3Var2.E || l2 == null) && fj3Var2.w.a != i2) ? kj3.l(4, y35Var, iArr8, new aj3(fj3Var2), new d53((byte) 5)) : null;
            if (l3 != null) {
                me4VarArr[((Integer) l3.second).intValue()] = (me4) l3.first;
            } else if (l2 != null) {
                me4VarArr[((Integer) l2.second).intValue()] = (me4) l2.first;
            }
        } else {
            int i24 = i;
            fj3Var2 = fj3Var;
            i3 = i24;
            me4VarArr = me4VarArr2;
            str2 = str;
        }
        if (kj3.e(me4VarArr, 3) == null) {
            if (fj3Var2.w.a == 2) {
                l = null;
            } else {
                if (!fj3Var2.B || context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                    str3 = null;
                } else {
                    String str4 = ayc.a;
                    str3 = locale.toLanguageTag();
                }
                l = kj3.l(3, y35Var, iArr8, new ez2((Object) fj3Var2, (Object) str2, (Object) str3, (byte) 5), new d53((byte) 8));
            }
            if (l != null) {
                me4VarArr[((Integer) l.second).intValue()] = (me4) l.first;
            }
        }
        int b8 = dg9.b(0, 0, 0, 0);
        if (fj3Var2.w.a == 2) {
            iArr2 = iArr15;
            smcVarArr = smcVarArr2;
            iArr3 = iArr8;
        } else {
            int i25 = n16.c;
            m16 m16Var = new m16(4);
            int i26 = 0;
            while (i26 < i19) {
                me4 me4Var2 = me4VarArr[i26];
                if (me4Var2 != null) {
                    rmc rmcVar = me4Var2.a;
                    if (!fj3Var2.E0.get(i26)) {
                        i5 = i26;
                        if (!fj3Var2.I.contains(Integer.valueOf(rmcVar.c))) {
                            m16Var.f(rmcVar.b);
                            int i27 = 0;
                            while (true) {
                                int[] iArr16 = me4Var2.b;
                                iArr4 = iArr15;
                                if (i27 < iArr16.length) {
                                    String str5 = rmcVar.d[iArr16[i27]].n;
                                    if (str5 != null) {
                                        m16Var.c(str5);
                                    }
                                    i27++;
                                    iArr15 = iArr4;
                                }
                            }
                            i26 = i5 + 1;
                            iArr15 = iArr4;
                        }
                        iArr4 = iArr15;
                        i26 = i5 + 1;
                        iArr15 = iArr4;
                    }
                }
                i5 = i26;
                iArr4 = iArr15;
                i26 = i5 + 1;
                iArr15 = iArr4;
            }
            iArr2 = iArr15;
            n16 h = m16Var.h();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i28 = 0;
            while (i28 < i3) {
                if (iArr2[i28] != 5) {
                    i4 = i28;
                } else {
                    smc smcVar4 = smcVarArr2[i28];
                    i4 = i28;
                    int i29 = 0;
                    while (i29 < smcVar4.a) {
                        rmc a2 = smcVar4.a(i29);
                        arrayList.add(a2);
                        smc[] smcVarArr3 = smcVarArr2;
                        int[] iArr17 = (int[]) iArr8[i4][i29].clone();
                        smc smcVar5 = smcVar4;
                        int[][][] iArr18 = iArr8;
                        for (int i30 = 0; i30 < iArr17.length; i30++) {
                            String str6 = a2.d[i30].n;
                            if (str6 != null && !h.contains(str6)) {
                                iArr17[i30] = b8;
                            }
                        }
                        arrayList2.add(iArr17);
                        i29++;
                        smcVar4 = smcVar5;
                        smcVarArr2 = smcVarArr3;
                        iArr8 = iArr18;
                    }
                }
                i28 = i4 + 1;
                smcVarArr2 = smcVarArr2;
                iArr8 = iArr8;
            }
            smcVarArr = smcVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            rmc[] rmcVarArr2 = new rmc[size];
            alf.q(arrayList.size() == size);
            arrayList.toArray(rmcVarArr2);
            smc smcVar6 = new smc(rmcVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2][];
            alf.q(arrayList2.size() == size2);
            arrayList2.toArray(iArr19);
            for (int i31 = 0; i31 < i3; i31++) {
                if (iArr2[i31] == 5) {
                    me4 k = kj3.k(smcVar6, iArr19, fj3Var2);
                    me4VarArr[i31] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[smcVar6.b(k.a)], b8);
                }
            }
        }
        for (int i32 = 0; i32 < i3; i32++) {
            int i33 = iArr2[i32];
            if (i33 != 2 && i33 != 1 && i33 != 3 && i33 != 4 && i33 != 5 && me4VarArr[i32] == null) {
                me4VarArr[i32] = kj3.k(smcVarArr[i32], iArr3[i32], fj3Var2);
            }
        }
        kj3.c(y35Var, kj3Var.g, me4VarArr);
        kj3.a(y35Var, kj3Var.g, me4VarArr);
        kj3.b(y35Var, kj3Var.g, me4VarArr);
        o7g o7gVar = kj3Var.e;
        yf3 yf3Var = kj3Var.b;
        yf3Var.getClass();
        o7gVar.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (me4 me4Var3 : me4VarArr) {
            if (me4Var3 == null || me4Var3.b.length <= 1) {
                arrayList3.add(null);
            } else {
                z06 p = b16.p();
                p.c(new pa(0L, 0L));
                arrayList3.add(p);
            }
        }
        int length4 = me4VarArr.length;
        long[][] jArr2 = new long[length4][];
        for (int i34 = 0; i34 < me4VarArr.length; i34++) {
            me4 me4Var4 = me4VarArr[i34];
            if (me4Var4 == null) {
                jArr2[i34] = new long[0];
            } else {
                int[] iArr20 = me4Var4.b;
                jArr2[i34] = new long[iArr20.length];
                for (int i35 = 0; i35 < iArr20.length; i35++) {
                    long j = me4Var4.a.d[iArr20[i35]].k;
                    long[] jArr3 = jArr2[i34];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr3[i35] = j;
                }
                Arrays.sort(jArr2[i34]);
            }
        }
        int[] iArr21 = new int[length4];
        long[] jArr4 = new long[length4];
        for (int i36 = 0; i36 < length4; i36++) {
            long[] jArr5 = jArr2[i36];
            jArr4[i36] = jArr5.length == 0 ? 0L : jArr5[0];
        }
        qa.v(arrayList3, jArr4);
        ime.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(uy7.b);
        zw7 zw7Var = new zw7();
        ime.b(2, "expectedValuesPerKey");
        ax7 ax7Var = new ax7(treeMap);
        ax7Var.h = zw7Var;
        int i37 = 0;
        while (i37 < length4) {
            long[] jArr6 = jArr2[i37];
            if (jArr6.length <= 1) {
                i6 = length4;
                iArr5 = iArr21;
                jArr = jArr2;
            } else {
                int length5 = jArr6.length;
                double[] dArr = new double[length5];
                i6 = length4;
                int i38 = 0;
                while (true) {
                    long[] jArr7 = jArr2[i37];
                    iArr5 = iArr21;
                    double d = 0.0d;
                    jArr = jArr2;
                    if (i38 >= jArr7.length) {
                        break;
                    }
                    long j2 = jArr7[i38];
                    if (j2 != -1) {
                        d = Math.log(j2);
                    }
                    dArr[i38] = d;
                    i38++;
                    iArr21 = iArr5;
                    jArr2 = jArr;
                }
                int i39 = length5 - 1;
                double d2 = dArr[i39] - dArr[0];
                int i40 = 0;
                while (i40 < i39) {
                    double d3 = dArr[i40];
                    i40++;
                    ax7Var.n(Double.valueOf(d2 == 0.0d ? 1.0d : (((d3 + dArr[i40]) * 0.5d) - dArr[0]) / d2), Integer.valueOf(i37));
                    d2 = d2;
                }
            }
            i37++;
            length4 = i6;
            iArr21 = iArr5;
            jArr2 = jArr;
        }
        int[] iArr22 = iArr21;
        long[][] jArr8 = jArr2;
        Collection collection = ax7Var.c;
        if (collection == null) {
            collection = new q3(ax7Var, (byte) 1);
            ax7Var.c = collection;
        }
        b16 q = b16.q(collection);
        for (int i41 = 0; i41 < q.size(); i41++) {
            int intValue = ((Integer) q.get(i41)).intValue();
            int i42 = iArr22[intValue] + 1;
            iArr22[intValue] = i42;
            jArr4[intValue] = jArr8[intValue][i42];
            qa.v(arrayList3, jArr4);
        }
        for (int i43 = 0; i43 < me4VarArr.length; i43++) {
            if (arrayList3.get(i43) != null) {
                jArr4[i43] = jArr4[i43] << 1;
            }
        }
        qa.v(arrayList3, jArr4);
        z06 p2 = b16.p();
        for (int i44 = 0; i44 < arrayList3.size(); i44++) {
            z06 z06Var = (z06) arrayList3.get(i44);
            p2.c(z06Var == null ? zq9.e : z06Var.g());
        }
        zq9 g = p2.g();
        ne4[] ne4VarArr = new ne4[me4VarArr.length];
        for (int i45 = 0; i45 < me4VarArr.length; i45++) {
            me4 me4Var5 = me4VarArr[i45];
            if (me4Var5 != null) {
                int[] iArr23 = me4Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    rmc rmcVar2 = me4Var5.a;
                    ne4VarArr[i45] = length6 == 1 ? new ys4(0, rmcVar2, new int[]{iArr23[0]}) : new qa(rmcVar2, iArr23, yf3Var, (b16) g.get(i45));
                }
            }
        }
        gs9[] gs9VarArr = new gs9[i19];
        for (int i46 = 0; i46 < i19; i46++) {
            gs9VarArr[i46] = (kj3Var.g.E0.get(i46) || kj3Var.g.I.contains(Integer.valueOf(((int[]) y35Var.b)[i46])) || (((int[]) y35Var.b)[i46] != -2 && ne4VarArr[i46] == null)) ? null : gs9.c;
        }
        kj3Var.g.getClass();
        fj3 fj3Var4 = kj3Var.g;
        if (fj3Var4.w.a != 0) {
            int i47 = 0;
            int i48 = 0;
            int i49 = -1;
            while (true) {
                if (i47 < y35Var.a) {
                    int i50 = ((int[]) y35Var.b)[i47];
                    ne4 ne4Var = ne4VarArr[i47];
                    if (i50 != 1) {
                        if (ne4Var != null) {
                            break;
                        }
                    } else if (ne4Var != null && ne4Var.length() == 1) {
                        if (kj3.j(fj3Var4, iArr3[i47][((smc[]) y35Var.c)[i47].b(ne4Var.c())][ne4Var.j(0)], ne4Var.n())) {
                            i48++;
                            i49 = i47;
                        }
                    }
                    i47++;
                } else if (i48 == 1) {
                    int i51 = fj3Var4.w.b ? 1 : 2;
                    gs9 gs9Var = gs9VarArr[i49];
                    gs9VarArr[i49] = new gs9(i51, gs9Var != null && gs9Var.b);
                }
            }
        }
        Pair create = Pair.create(gs9VarArr, ne4VarArr);
        ne4[] ne4VarArr2 = (ne4[]) create.second;
        int length7 = ne4VarArr2.length;
        List[] listArr = new List[length7];
        for (int i52 = 0; i52 < ne4VarArr2.length; i52++) {
            ne4 ne4Var2 = ne4VarArr2[i52];
            if (ne4Var2 != null) {
                zq9Var = b16.u(ne4Var2);
            } else {
                bw4 bw4Var = b16.b;
                zq9Var = zq9.e;
            }
            listArr[i52] = zq9Var;
        }
        z06 z06Var2 = new z06(4);
        int i53 = 0;
        while (true) {
            int i54 = y35Var.a;
            smc[] smcVarArr4 = (smc[]) y35Var.c;
            if (i53 >= i54) {
                break;
            }
            smc smcVar7 = smcVarArr4[i53];
            int i55 = 0;
            while (i55 < smcVar7.a) {
                rmc a3 = smcVar7.a(i55);
                int i56 = smcVarArr4[i53].a(i55).a;
                int[] iArr24 = new int[i56];
                int i57 = 0;
                int i58 = 0;
                while (i58 < i56) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) y35Var.e)[i53][i55][i58] & 7) == 4) {
                        iArr24[i57] = i58;
                        i57++;
                    }
                    i58++;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                int[] copyOf = Arrays.copyOf(iArr24, i57);
                int i59 = 16;
                int i60 = i53;
                String str7 = null;
                int i61 = 0;
                boolean z3 = false;
                int i62 = 0;
                while (i61 < copyOf.length) {
                    int[] iArr25 = copyOf;
                    String str8 = smcVarArr4[i60].a(i55).d[copyOf[i61]].t;
                    int i63 = i62 + 1;
                    if (i62 == 0) {
                        str7 = str8;
                    } else {
                        z3 |= !Objects.equals(str7, str8);
                    }
                    i59 = Math.min(i59, ((int[][][]) y35Var.e)[i60][i55][i61] & 24);
                    i61++;
                    i62 = i63;
                    copyOf = iArr25;
                }
                if (z3) {
                    i59 = Math.min(i59, ((int[]) y35Var.d)[i60]);
                }
                boolean z4 = i59 != 0;
                int i64 = a3.a;
                int[] iArr26 = new int[i64];
                boolean[] zArr = new boolean[i64];
                int i65 = 0;
                while (i65 < a3.a) {
                    iArr26[i65] = ((int[][][]) y35Var.e)[i60][i55][i65] & 7;
                    int i66 = 0;
                    boolean z5 = false;
                    while (i66 < length7) {
                        List list = listArr3[i66];
                        int i67 = length7;
                        smc smcVar8 = smcVar7;
                        int i68 = 0;
                        while (true) {
                            if (i68 < list.size()) {
                                ne4 ne4Var3 = (ne4) list.get(i68);
                                int i69 = i68;
                                if (ne4Var3.c().equals(a3) && ne4Var3.u(i65) != -1) {
                                    z5 = true;
                                    break;
                                }
                                i68 = i69 + 1;
                            }
                        }
                        i66++;
                        length7 = i67;
                        smcVar7 = smcVar8;
                    }
                    zArr[i65] = z5;
                    i65++;
                    smcVar7 = smcVar7;
                }
                z06Var2.c(new bnc(a3, z4, iArr26, zArr));
                i55++;
                listArr = listArr3;
                i53 = i60;
                length7 = length7;
                smcVar7 = smcVar7;
            }
            i53++;
        }
        smc smcVar9 = (smc) y35Var.f;
        for (int i70 = 0; i70 < smcVar9.a; i70++) {
            rmc a4 = smcVar9.a(i70);
            int[] iArr27 = new int[a4.a];
            Arrays.fill(iArr27, 0);
            z06Var2.c(new bnc(a4, false, iArr27, new boolean[a4.a]));
        }
        dy6 dy6Var = new dy6((gs9[]) create.first, (ne4[]) create.second, new cnc(z06Var2.g()), y35Var);
        for (int i71 = 0; i71 < dy6Var.b; i71++) {
            boolean r = dy6Var.r(i71);
            ne4[] ne4VarArr3 = (ne4[]) dy6Var.d;
            if (r) {
                alf.q(ne4VarArr3[i71] != null || this.j[i71].b == -2);
            } else {
                alf.q(ne4VarArr3[i71] == null);
            }
        }
        for (ne4 ne4Var4 : (ne4[]) dy6Var.d) {
            if (ne4Var4 != null) {
                ne4Var4.q(f);
                ne4Var4.h(z);
            }
        }
        return dy6Var;
    }
}
