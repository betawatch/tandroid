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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class rz6 {
    public final gr6 a;
    public final Object b;
    public final x0a[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public sz6 g;
    public final boolean[] h;
    public final boolean[] i;
    public final di0[] j;
    public final vf3 k;
    public final a67 l;
    public rz6 m;
    public gac n;
    public pac o;
    public long p;

    public rz6(di0[] di0VarArr, long j, vf3 vf3Var, j37 j37Var, a67 a67Var, sz6 sz6Var, pac pacVar) {
        this.j = di0VarArr;
        this.p = j;
        this.k = vf3Var;
        this.l = a67Var;
        n57 n57Var = sz6Var.a;
        Object obj = n57Var.a;
        this.b = obj;
        this.g = sz6Var;
        this.n = gac.d;
        this.o = pacVar;
        this.c = new x0a[di0VarArr.length];
        this.h = new boolean[di0VarArr.length];
        this.i = new boolean[di0VarArr.length];
        long j2 = sz6Var.b;
        a67Var.getClass();
        int i = so8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        n57 a = n57Var.a(pair.second);
        z57 z57Var = (z57) a67Var.e.get(obj2);
        z57Var.getClass();
        a67Var.h.add(z57Var);
        y57 y57Var = (y57) a67Var.g.get(z57Var);
        if (y57Var != null) {
            y57Var.a.f(y57Var.b);
        }
        z57Var.c.add(a);
        gr6 c = z57Var.a.c(a, j37Var, j2);
        a67Var.d.put(c, z57Var);
        a67Var.c();
        this.a = c;
    }

    public final long a(pac pacVar, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        di0[] di0VarArr;
        boolean[] zArr3;
        x0a[] x0aVarArr;
        n94[] n94VarArr = (n94[]) pacVar.d;
        int i = 0;
        while (true) {
            int i2 = pacVar.b;
            zArr2 = this.i;
            boolean z2 = true;
            if (i >= i2) {
                break;
            }
            if (z || !pacVar.p(this.o, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        int i3 = 0;
        while (true) {
            di0VarArr = this.j;
            int length = di0VarArr.length;
            zArr3 = zArr2;
            x0aVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (di0VarArr[i3].b == -2) {
                x0aVarArr[i3] = null;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = pacVar;
        c();
        long c = this.a.c(n94VarArr, zArr3, x0aVarArr, zArr, j);
        for (int i4 = 0; i4 < di0VarArr.length; i4++) {
            if (di0VarArr[i4].b == -2 && this.o.q(i4)) {
                x0aVarArr[i4] = new l54();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < x0aVarArr.length; i5++) {
            if (x0aVarArr[i5] != null) {
                p5f.p(pacVar.q(i5));
                if (di0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                p5f.p(n94VarArr[i5] == null);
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
            pac pacVar = this.o;
            if (i >= pacVar.b) {
                return;
            }
            boolean q = pacVar.q(i);
            n94 n94Var = ((n94[]) this.o.d)[i];
            if (q && n94Var != null) {
                n94Var.l();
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
            pac pacVar = this.o;
            if (i >= pacVar.b) {
                return;
            }
            boolean q = pacVar.q(i);
            n94 n94Var = ((n94[]) this.o.d)[i];
            if (q && n94Var != null) {
                n94Var.enable();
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

    public final void f(float f, o0c o0cVar, boolean z) {
        this.e = true;
        this.n = this.a.r();
        pac j = j(f, o0cVar, z);
        sz6 sz6Var = this.g;
        long j2 = sz6Var.b;
        long j3 = sz6Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        sz6 sz6Var2 = this.g;
        this.p = (sz6Var2.b - a) + j4;
        this.g = sz6Var2.b(a, sz6Var2.c);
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
        a67 a67Var = this.l;
        gr6 gr6Var = this.a;
        try {
            IdentityHashMap identityHashMap = a67Var.d;
            z57 z57Var = (z57) identityHashMap.remove(gr6Var);
            z57Var.getClass();
            z57Var.a.o(gr6Var);
            z57Var.c.remove(gr6Var.a);
            if (!identityHashMap.isEmpty()) {
                a67Var.c();
            }
            a67Var.d(z57Var);
        } catch (RuntimeException e) {
            ood.d("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final pac j(float f, o0c o0cVar, boolean z) {
        int i;
        int[] iArr;
        Context context;
        String str;
        qf3 qf3Var;
        m94[] m94VarArr;
        int i2;
        String str2;
        int i3;
        int[] iArr2;
        gac[] gacVarArr;
        int[][][] iArr3;
        int[] iArr4;
        int i4;
        uc3 uc3Var;
        mh9 f2;
        mh9 mh9Var;
        int i5;
        int[] iArr5;
        String str3;
        Pair l;
        CaptioningManager captioningManager;
        Locale locale;
        Pair l2;
        int i6;
        boolean z2;
        Context context2;
        int[] iArr6;
        vf3 vf3Var = this.k;
        di0[] di0VarArr = this.j;
        gac gacVar = this.n;
        vf3Var.getClass();
        int i7 = 1;
        int[] iArr7 = new int[di0VarArr.length + 1];
        int length = di0VarArr.length + 1;
        fac[][] facVarArr = new fac[length][];
        int[][][] iArr8 = new int[di0VarArr.length + 1][][];
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = gacVar.a;
            facVarArr[i8] = new fac[i9];
            iArr8[i8] = new int[i9][];
        }
        int length2 = di0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i10 = 0; i10 < length2; i10++) {
            iArr9[i10] = di0VarArr[i10].H();
        }
        int i11 = 0;
        while (i11 < gacVar.a) {
            fac a = gacVar.a(i11);
            int i12 = a.c == 5 ? i7 : 0;
            int length3 = di0VarArr.length;
            int i13 = i7;
            int i14 = 0;
            int i15 = 0;
            while (i15 < di0VarArr.length) {
                di0 di0Var = di0VarArr[i15];
                gac gacVar2 = gacVar;
                int[] iArr10 = iArr7;
                int i16 = i7;
                int i17 = 0;
                for (int i18 = 0; i18 < a.a; i18++) {
                    i17 = Math.max(i17, di0Var.G(a.d[i18]) & 7);
                }
                int i19 = iArr10[i15] == 0 ? i16 : 0;
                if (i17 > i14 || (i17 == i14 && i12 != 0 && i13 == 0 && i19 != 0)) {
                    i14 = i17;
                    i13 = i19;
                    length3 = i15;
                }
                i15++;
                gacVar = gacVar2;
                iArr7 = iArr10;
                i7 = i16;
            }
            gac gacVar3 = gacVar;
            int[] iArr11 = iArr7;
            int i20 = i7;
            if (length3 == di0VarArr.length) {
                iArr6 = new int[a.a];
            } else {
                di0 di0Var2 = di0VarArr[length3];
                int[] iArr12 = new int[a.a];
                for (int i21 = 0; i21 < a.a; i21++) {
                    iArr12[i21] = di0Var2.G(a.d[i21]);
                }
                iArr6 = iArr12;
            }
            int i22 = iArr11[length3];
            facVarArr[length3][i22] = a;
            iArr8[length3][i22] = iArr6;
            iArr11[length3] = i22 + 1;
            i11++;
            gacVar = gacVar3;
            iArr7 = iArr11;
            i7 = i20;
        }
        int[] iArr13 = iArr7;
        int i23 = i7;
        char c = 7;
        gac[] gacVarArr2 = new gac[di0VarArr.length];
        String[] strArr = new String[di0VarArr.length];
        int[] iArr14 = new int[di0VarArr.length];
        for (int i24 = 0; i24 < di0VarArr.length; i24++) {
            int i25 = iArr13[i24];
            gacVarArr2[i24] = new gac((fac[]) wkc.V(i25, facVarArr[i24]));
            iArr8[i24] = (int[][]) wkc.V(i25, iArr8[i24]);
            strArr[i24] = di0VarArr[i24].i();
            iArr14[i24] = di0VarArr[i24].b;
        }
        int[] iArr15 = iArr14;
        cy4 cy4Var = new cy4(iArr15, gacVarArr2, iArr9, iArr8, new gac((fac[]) wkc.V(iArr13[di0VarArr.length], facVarArr[di0VarArr.length])));
        vf3Var.h = Thread.currentThread();
        Boolean bool = vf3Var.k;
        if (bool == null && (context2 = vf3Var.d) != null) {
            bool = Boolean.valueOf(wkc.Q(context2));
            vf3Var.k = bool;
        }
        if (vf3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && vf3Var.i == null) {
            vf3Var.i = new wwa(vf3Var.d, new ed3(vf3Var, (byte) 2), bool);
        }
        int i26 = cy4Var.a;
        m94[] m94VarArr2 = new m94[i26];
        vf3.c(cy4Var, vf3Var.g, m94VarArr2);
        vf3.a(cy4Var, vf3Var.g, m94VarArr2);
        vf3.b(cy4Var, vf3Var.g, m94VarArr2);
        qf3 qf3Var2 = vf3Var.g;
        Context context3 = vf3Var.d;
        int i27 = cy4Var.a;
        Pair e = vf3.e(m94VarArr2, i23);
        if (e == null) {
            int i28 = 0;
            while (true) {
                if (i28 >= i27) {
                    i6 = i27;
                    z2 = false;
                    break;
                }
                if (2 == iArr15[i28] && gacVarArr2[i28].a > 0) {
                    i6 = i27;
                    z2 = true;
                    break;
                }
                i28++;
            }
            i = i6;
            iArr = iArr9;
            context = context3;
            Pair l3 = vf3.l(1, cy4Var, iArr8, new ug((Object) vf3Var, (Object) qf3Var2, z2, (Object) iArr, (byte) 3), new l23((byte) 7));
            if (l3 != null) {
                m94VarArr2[((Integer) l3.second).intValue()] = (m94) l3.first;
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
            m94 m94Var = (m94) e.first;
            str = m94Var.a.d[m94Var.b[0]].d;
        }
        Pair e2 = vf3.e(m94VarArr2, 2);
        Pair e3 = vf3.e(m94VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (qf3Var2.w.a == 2) {
                qf3Var = qf3Var2;
                m94VarArr = m94VarArr2;
                i2 = i26;
                str2 = str;
                l2 = null;
            } else {
                Point y = (!qf3Var2.k || context == null) ? null : wkc.y(context);
                i2 = i26;
                qf3Var = qf3Var2;
                m94VarArr = m94VarArr2;
                str2 = str;
                l2 = vf3.l(2, cy4Var, iArr8, new lu((Object) qf3Var, (Object) str, (Object) iArr, (Object) y, (byte) 11), new l23((byte) 6));
            }
            Pair l4 = ((qf3Var.E || l2 == null) && qf3Var.w.a != 2) ? vf3.l(4, cy4Var, iArr8, new nv2(qf3Var, (byte) 20), new l23((byte) 5)) : null;
            if (l4 != null) {
                m94VarArr[((Integer) l4.second).intValue()] = (m94) l4.first;
            } else if (l2 != null) {
                m94VarArr[((Integer) l2.second).intValue()] = (m94) l2.first;
            }
        } else {
            qf3Var = qf3Var2;
            m94VarArr = m94VarArr2;
            i2 = i26;
            str2 = str;
        }
        if (vf3.e(m94VarArr, 3) == null) {
            if (qf3Var.w.a == 2) {
                l = null;
            } else {
                if (!qf3Var.B || context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                    str3 = null;
                } else {
                    String str4 = wkc.a;
                    str3 = locale.toLanguageTag();
                }
                l = vf3.l(3, cy4Var, iArr8, new lw2((Object) qf3Var, (Object) str2, (Object) str3, (byte) 5), new l23((byte) 8));
            }
            if (l != null) {
                m94VarArr[((Integer) l.second).intValue()] = (m94) l.first;
            }
        }
        int a2 = j07.a(0, 0, 0, 0);
        if (qf3Var.w.a == 2) {
            iArr2 = iArr15;
            gacVarArr = gacVarArr2;
            iArr3 = iArr8;
            i3 = i;
        } else {
            int i29 = ou5.c;
            nu5 nu5Var = new nu5(4);
            int i30 = 0;
            while (i30 < i2) {
                m94 m94Var2 = m94VarArr[i30];
                if (m94Var2 != null) {
                    fac facVar = m94Var2.a;
                    if (!qf3Var.E0.get(i30) && !qf3Var.I.contains(Integer.valueOf(facVar.c))) {
                        nu5Var.f(facVar.b);
                        int i31 = 0;
                        while (true) {
                            int[] iArr16 = m94Var2.b;
                            i4 = i30;
                            if (i31 < iArr16.length) {
                                String str5 = facVar.d[iArr16[i31]].n;
                                if (str5 != null) {
                                    nu5Var.c(str5);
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
            ou5 g = nu5Var.g();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            i3 = i;
            int i32 = 0;
            while (i32 < i3) {
                int i33 = i32;
                if (iArr15[i32] != 5) {
                    iArr4 = iArr15;
                } else {
                    gac gacVar4 = gacVarArr2[i33];
                    iArr4 = iArr15;
                    int i34 = 0;
                    while (i34 < gacVar4.a) {
                        fac a3 = gacVar4.a(i34);
                        arrayList.add(a3);
                        gac gacVar5 = gacVar4;
                        int[] iArr17 = (int[]) iArr8[i33][i34].clone();
                        gac[] gacVarArr3 = gacVarArr2;
                        int[][][] iArr18 = iArr8;
                        for (int i35 = 0; i35 < iArr17.length; i35++) {
                            String str6 = a3.d[i35].n;
                            if (str6 != null && !g.contains(str6)) {
                                iArr17[i35] = a2;
                            }
                        }
                        arrayList2.add(iArr17);
                        i34++;
                        gacVarArr2 = gacVarArr3;
                        gacVar4 = gacVar5;
                        iArr8 = iArr18;
                    }
                }
                i32 = i33 + 1;
                iArr15 = iArr4;
                gacVarArr2 = gacVarArr2;
                iArr8 = iArr8;
            }
            iArr2 = iArr15;
            gacVarArr = gacVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            fac[] facVarArr2 = new fac[size];
            p5f.p(arrayList.size() == size);
            arrayList.toArray(facVarArr2);
            gac gacVar6 = new gac(facVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2][];
            p5f.p(arrayList2.size() == size2);
            arrayList2.toArray(iArr19);
            for (int i36 = 0; i36 < i3; i36++) {
                if (iArr2[i36] == 5) {
                    m94 k = vf3.k(gacVar6, iArr19, qf3Var);
                    m94VarArr[i36] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[gacVar6.b(k.a)], a2);
                }
            }
        }
        for (int i37 = 0; i37 < i3; i37++) {
            int i38 = iArr2[i37];
            if (i38 != 2 && i38 != 1 && i38 != 3 && i38 != 4 && i38 != 5 && m94VarArr[i37] == null) {
                m94VarArr[i37] = vf3.k(gacVarArr[i37], iArr3[i37], qf3Var);
            }
        }
        vf3.c(cy4Var, vf3Var.g, m94VarArr);
        vf3.a(cy4Var, vf3Var.g, m94VarArr);
        vf3.b(cy4Var, vf3Var.g, m94VarArr);
        kjf kjfVar = vf3Var.e;
        uc3 uc3Var2 = vf3Var.b;
        uc3Var2.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (m94 m94Var3 : m94VarArr) {
            if (m94Var3 == null || m94Var3.b.length <= 1) {
                arrayList3.add(null);
            } else {
                zt5 p = cu5.p();
                p.c(new pa(0L, 0L));
                arrayList3.add(p);
            }
        }
        int length4 = m94VarArr.length;
        long[][] jArr = new long[length4][];
        for (int i39 = 0; i39 < m94VarArr.length; i39++) {
            m94 m94Var4 = m94VarArr[i39];
            if (m94Var4 == null) {
                jArr[i39] = new long[0];
            } else {
                int[] iArr20 = m94Var4.b;
                jArr[i39] = new long[iArr20.length];
                for (int i40 = 0; i40 < iArr20.length; i40++) {
                    long j = m94Var4.a.d[iArr20[i40]].k;
                    long[] jArr2 = jArr[i39];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr2[i40] = j;
                }
                Arrays.sort(jArr[i39]);
            }
        }
        int[] iArr21 = new int[length4];
        long[] jArr3 = new long[length4];
        for (int i41 = 0; i41 < length4; i41++) {
            long[] jArr4 = jArr[i41];
            jArr3[i41] = jArr4.length == 0 ? 0L : jArr4[0];
        }
        qa.v(arrayList3, jArr3);
        s5e.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(rq7.b);
        ep7 ep7Var = new ep7();
        s5e.b(2, "expectedValuesPerKey");
        fp7 fp7Var = new fp7(treeMap);
        fp7Var.h = ep7Var;
        int i42 = 0;
        loop13: while (true) {
            if (i42 < length4) {
                long[] jArr5 = jArr[i42];
                if (jArr5.length <= 1) {
                    uc3Var = uc3Var2;
                    i5 = length4;
                    iArr5 = iArr21;
                } else {
                    int length5 = jArr5.length;
                    double[] dArr = new double[length5];
                    uc3Var = uc3Var2;
                    int i43 = 0;
                    while (true) {
                        long[] jArr6 = jArr[i42];
                        i5 = length4;
                        double d = 0.0d;
                        iArr5 = iArr21;
                        if (i43 >= jArr6.length) {
                            break;
                        }
                        long j2 = jArr6[i43];
                        if (j2 != -1) {
                            d = Math.log(j2);
                        }
                        dArr[i43] = d;
                        i43++;
                        length4 = i5;
                        iArr21 = iArr5;
                    }
                    int i44 = length5 - 1;
                    double d2 = dArr[i44] - dArr[0];
                    int i45 = 0;
                    while (i45 < i44) {
                        double d3 = dArr[i45];
                        int i46 = i45 + 1;
                        Double valueOf = Double.valueOf(d2 == 0.0d ? 1.0d : (((d3 + dArr[i46]) * 0.5d) - dArr[0]) / d2);
                        Integer valueOf2 = Integer.valueOf(i42);
                        double d4 = d2;
                        Map map = fp7Var.e;
                        Collection collection = (Collection) map.get(valueOf);
                        if (collection == null) {
                            Collection m = fp7Var.m();
                            if (!m.add(valueOf2)) {
                                w47.b("New Collection violated the Collection spec");
                                f2 = null;
                                break loop13;
                            }
                            fp7Var.f++;
                            map.put(valueOf, m);
                        } else if (collection.add(valueOf2)) {
                            fp7Var.f++;
                        }
                        i45 = i46;
                        d2 = d4;
                    }
                }
                i42++;
                length4 = i5;
                iArr21 = iArr5;
                uc3Var2 = uc3Var;
            } else {
                uc3Var = uc3Var2;
                int[] iArr22 = iArr21;
                Collection collection2 = fp7Var.c;
                if (collection2 == null) {
                    collection2 = new q3(fp7Var, (byte) 1);
                    fp7Var.c = collection2;
                }
                cu5 q = cu5.q(collection2);
                for (int i47 = 0; i47 < q.size(); i47++) {
                    int intValue = ((Integer) q.get(i47)).intValue();
                    int i48 = iArr22[intValue] + 1;
                    iArr22[intValue] = i48;
                    jArr3[intValue] = jArr[intValue][i48];
                    qa.v(arrayList3, jArr3);
                }
                for (int i49 = 0; i49 < m94VarArr.length; i49++) {
                    if (arrayList3.get(i49) != null) {
                        jArr3[i49] = jArr3[i49] << 1;
                    }
                }
                qa.v(arrayList3, jArr3);
                zt5 p2 = cu5.p();
                for (int i50 = 0; i50 < arrayList3.size(); i50++) {
                    zt5 zt5Var = (zt5) arrayList3.get(i50);
                    p2.c(zt5Var == null ? mh9.e : zt5Var.f());
                }
                f2 = p2.f();
            }
        }
        n94[] n94VarArr = new n94[m94VarArr.length];
        for (int i51 = 0; i51 < m94VarArr.length; i51++) {
            m94 m94Var5 = m94VarArr[i51];
            if (m94Var5 != null) {
                int[] iArr23 = m94Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    fac facVar2 = m94Var5.a;
                    n94VarArr[i51] = length6 == 1 ? new kn4(0, facVar2, new int[]{iArr23[0]}) : new qa(facVar2, iArr23, uc3Var, 10000L, 25000L, 25000L, (cu5) f2.get(i51));
                }
            }
        }
        ti9[] ti9VarArr = new ti9[i2];
        for (int i52 = 0; i52 < i2; i52++) {
            ti9VarArr[i52] = (vf3Var.g.E0.get(i52) || vf3Var.g.I.contains(Integer.valueOf(((int[]) cy4Var.b)[i52])) || (((int[]) cy4Var.b)[i52] != -2 && n94VarArr[i52] == null)) ? null : ti9.c;
        }
        vf3Var.g.getClass();
        qf3 qf3Var3 = vf3Var.g;
        if (qf3Var3.w.a != 0) {
            int i53 = 0;
            int i54 = 0;
            int i55 = -1;
            while (true) {
                if (i53 < cy4Var.a) {
                    int i56 = ((int[]) cy4Var.b)[i53];
                    n94 n94Var = n94VarArr[i53];
                    if (i56 != 1) {
                        if (n94Var != null) {
                            break;
                        }
                    } else if (n94Var != null && n94Var.length() == 1) {
                        if (vf3.j(qf3Var3, iArr3[i53][((gac[]) cy4Var.c)[i53].b(n94Var.c())][n94Var.j(0)], n94Var.n())) {
                            i54++;
                            i55 = i53;
                        }
                    }
                    i53++;
                } else if (i54 == 1) {
                    int i57 = qf3Var3.w.b ? 1 : 2;
                    ti9 ti9Var = ti9VarArr[i55];
                    ti9VarArr[i55] = new ti9(i57, ti9Var != null && ti9Var.b);
                }
            }
        }
        Pair create = Pair.create(ti9VarArr, n94VarArr);
        n94[] n94VarArr2 = (n94[]) create.second;
        int length7 = n94VarArr2.length;
        List[] listArr = new List[length7];
        for (int i58 = 0; i58 < n94VarArr2.length; i58++) {
            n94 n94Var2 = n94VarArr2[i58];
            if (n94Var2 != null) {
                mh9Var = cu5.u(n94Var2);
            } else {
                au5 au5Var = cu5.b;
                mh9Var = mh9.e;
            }
            listArr[i58] = mh9Var;
        }
        zt5 zt5Var2 = new zt5(4);
        int i59 = 0;
        while (true) {
            int i60 = cy4Var.a;
            gac[] gacVarArr4 = (gac[]) cy4Var.c;
            if (i59 >= i60) {
                break;
            }
            gac gacVar7 = gacVarArr4[i59];
            int i61 = 0;
            while (i61 < gacVar7.a) {
                fac a4 = gacVar7.a(i61);
                int i62 = gacVarArr4[i59].a(i61).a;
                int[] iArr24 = new int[i62];
                int i63 = 0;
                int i64 = 0;
                while (i64 < i62) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) cy4Var.e)[i59][i61][i64] & 7) == 4) {
                        iArr24[i63] = i64;
                        i63++;
                    }
                    i64++;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                int[] copyOf = Arrays.copyOf(iArr24, i63);
                int i65 = 16;
                int i66 = i59;
                String str7 = null;
                int i67 = 0;
                boolean z3 = false;
                int i68 = 0;
                while (i67 < copyOf.length) {
                    int[] iArr25 = copyOf;
                    String str8 = gacVarArr4[i66].a(i61).d[copyOf[i67]].t;
                    int i69 = i68 + 1;
                    if (i68 == 0) {
                        str7 = str8;
                    } else {
                        z3 |= !Objects.equals(str7, str8);
                    }
                    i65 = Math.min(i65, ((int[][][]) cy4Var.e)[i66][i61][i67] & 24);
                    i67++;
                    i68 = i69;
                    copyOf = iArr25;
                }
                if (z3) {
                    i65 = Math.min(i65, ((int[]) cy4Var.d)[i66]);
                }
                boolean z4 = i65 != 0;
                int i70 = a4.a;
                int[] iArr26 = new int[i70];
                boolean[] zArr = new boolean[i70];
                int i71 = 0;
                while (i71 < a4.a) {
                    iArr26[i71] = ((int[][][]) cy4Var.e)[i66][i61][i71] & 7;
                    int i72 = 0;
                    boolean z5 = false;
                    while (i72 < length7) {
                        List list = listArr3[i72];
                        int i73 = length7;
                        gac gacVar8 = gacVar7;
                        int i74 = 0;
                        while (true) {
                            if (i74 < list.size()) {
                                n94 n94Var3 = (n94) list.get(i74);
                                int i75 = i74;
                                if (n94Var3.c().equals(a4) && n94Var3.u(i71) != -1) {
                                    z5 = true;
                                    break;
                                }
                                i74 = i75 + 1;
                            }
                        }
                        i72++;
                        length7 = i73;
                        gacVar7 = gacVar8;
                    }
                    zArr[i71] = z5;
                    i71++;
                    gacVar7 = gacVar7;
                }
                zt5Var2.c(new qac(a4, z4, iArr26, zArr));
                i61++;
                listArr = listArr3;
                i59 = i66;
                length7 = length7;
                gacVar7 = gacVar7;
            }
            i59++;
        }
        gac gacVar9 = (gac) cy4Var.f;
        for (int i76 = 0; i76 < gacVar9.a; i76++) {
            fac a5 = gacVar9.a(i76);
            int[] iArr27 = new int[a5.a];
            Arrays.fill(iArr27, 0);
            zt5Var2.c(new qac(a5, false, iArr27, new boolean[a5.a]));
        }
        pac pacVar = new pac((ti9[]) create.first, (n94[]) create.second, new rac(zt5Var2.f()), cy4Var);
        for (int i77 = 0; i77 < pacVar.b; i77++) {
            boolean q2 = pacVar.q(i77);
            n94[] n94VarArr3 = (n94[]) pacVar.d;
            if (q2) {
                p5f.p(n94VarArr3[i77] != null || this.j[i77].b == -2);
            } else {
                p5f.p(n94VarArr3[i77] == null);
            }
        }
        for (n94 n94Var4 : (n94[]) pacVar.d) {
            if (n94Var4 != null) {
                n94Var4.q(f);
                n94Var4.h(z);
            }
        }
        return pacVar;
    }
}
