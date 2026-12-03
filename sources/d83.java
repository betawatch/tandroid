// default package

import android.util.Pair;
import android.util.SparseArray;
import j$.util.Objects;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class d83 implements vx6, uda {
    public static final Pattern T = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern U = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final xp F;
    public final ot3 G;
    public ux6 H;
    public at2 K;
    public z73 L;
    public int M;
    public List N;
    public boolean P;
    public long Q;
    public final long R;
    public boolean S;
    public final int a;
    public final bj2 b;
    public final t8c c;
    public final rt3 d;
    public final qdf e;
    public final hea f;
    public final long h;
    public final se6 n;
    public final p17 r;
    public final s7c s;
    public final c83[] w;
    public final xk7 x;
    public final ml8 y;
    public boolean O = true;
    public mj2[] I = new mj2[0];
    public j74[] J = new j74[0];
    public final IdentityHashMap E = new IdentityHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public d83(int i, z73 z73Var, hea heaVar, int i2, bj2 bj2Var, t8c t8cVar, rt3 rt3Var, ot3 ot3Var, qdf qdfVar, xp xpVar, long j, se6 se6Var, p17 p17Var, xk7 xk7Var, rfd rfdVar, ol8 ol8Var) {
        int i3;
        int[][] iArr;
        boolean[] zArr;
        er4[][] er4VarArr;
        er4[] er4VarArr2;
        tg3 g;
        Integer num;
        bj2 bj2Var2 = bj2Var;
        rt3 rt3Var2 = rt3Var;
        this.a = i;
        this.L = z73Var;
        this.f = heaVar;
        this.M = i2;
        this.b = bj2Var2;
        this.c = t8cVar;
        this.d = rt3Var2;
        this.G = ot3Var;
        this.e = qdfVar;
        this.F = xpVar;
        this.h = j;
        this.n = se6Var;
        this.r = p17Var;
        this.x = xk7Var;
        boolean z = true;
        this.y = new ml8(z73Var, rfdVar, p17Var);
        int i4 = 0;
        xk7Var.getClass();
        is5 is5Var = ks5.b;
        te9 te9Var = te9.e;
        this.K = new at2(te9Var, te9Var);
        vb8 b = z73Var.b(i2);
        List list = b.d;
        this.N = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(tze.a(size));
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i5 = 0; i5 < size; i5++) {
            hashMap.put(Long.valueOf(((fa) list2.get(i5)).a), Integer.valueOf(i5));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i5));
            arrayList.add(arrayList2);
            sparseArray.put(i5, arrayList2);
        }
        int i6 = 0;
        while (i6 < size) {
            fa faVar = (fa) list2.get(i6);
            List list3 = faVar.e;
            List list4 = faVar.f;
            boolean z2 = z;
            tg3 g2 = g("http://dashif.org/guidelines/trickmode", list3);
            g2 = g2 == null ? g("http://dashif.org/guidelines/trickmode", list4) : g2;
            int intValue = (g2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(g2.b)))) == null || !b(faVar, (fa) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (g = g("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = g.b;
                String str2 = hic.a;
                String[] split = str.split(",", -1);
                int length = split.length;
                for (int i7 = i4; i7 < length; i7++) {
                    Integer num2 = (Integer) hashMap.get(Long.valueOf(Long.parseLong(split[i7])));
                    if (num2 != null && b(faVar, (fa) list2.get(num2.intValue()))) {
                        intValue = Math.min(intValue, num2.intValue());
                    }
                }
            }
            if (intValue != i6) {
                List list5 = (List) sparseArray.get(i6);
                List list6 = (List) sparseArray.get(intValue);
                list6.addAll(list5);
                sparseArray.put(i6, list6);
                arrayList.remove(list5);
            }
            i6++;
            z = z2;
            i4 = 0;
        }
        boolean z3 = z;
        int size2 = arrayList.size();
        int[][] iArr2 = new int[size2][];
        for (int i8 = 0; i8 < size2; i8++) {
            int[] e = twe.e((Collection) arrayList.get(i8));
            iArr2[i8] = e;
            Arrays.sort(e);
        }
        boolean[] zArr2 = new boolean[size2];
        er4[][] er4VarArr3 = new er4[size2][];
        int i9 = 0;
        int i10 = 0;
        while (i9 < size2) {
            int[] iArr3 = iArr2[i9];
            int length2 = iArr3.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length2) {
                    iArr = iArr2;
                    break;
                }
                List list7 = ((fa) list2.get(iArr3[i11])).c;
                iArr = iArr2;
                for (int i12 = 0; i12 < list7.size(); i12++) {
                    if (!((fh9) list7.get(i12)).d.isEmpty()) {
                        zArr2[i9] = z3;
                        i10++;
                        break;
                    }
                }
                i11++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr[i9];
            int length3 = iArr4.length;
            int i13 = 0;
            while (true) {
                if (i13 >= length3) {
                    zArr = zArr2;
                    er4VarArr = er4VarArr3;
                    er4VarArr2 = new er4[0];
                    break;
                }
                int i14 = iArr4[i13];
                fa faVar2 = (fa) list2.get(i14);
                List list8 = ((fa) list2.get(i14)).d;
                int[] iArr5 = iArr4;
                int i15 = 0;
                while (i15 < list8.size()) {
                    tg3 tg3Var = (tg3) list8.get(i15);
                    zArr = zArr2;
                    er4VarArr = er4VarArr3;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(tg3Var.a)) {
                        dr4 dr4Var = new dr4();
                        dr4Var.s = jk7.n("application/cea-608");
                        dr4Var.a = x07.p(new StringBuilder(), faVar2.a, ":cea608");
                        er4VarArr2 = p(tg3Var, T, new er4(dr4Var));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(tg3Var.a)) {
                        dr4 dr4Var2 = new dr4();
                        dr4Var2.s = jk7.n("application/cea-708");
                        dr4Var2.a = x07.p(new StringBuilder(), faVar2.a, ":cea708");
                        er4VarArr2 = p(tg3Var, U, new er4(dr4Var2));
                        break;
                    }
                    i15++;
                    er4VarArr3 = er4VarArr;
                    zArr2 = zArr;
                }
                i13++;
                iArr4 = iArr5;
            }
            er4VarArr[i9] = er4VarArr2;
            i10 += er4VarArr2.length;
            i9++;
            er4VarArr3 = er4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        er4[][] er4VarArr4 = er4VarArr3;
        int size3 = list.size() + i10 + size2;
        r7c[] r7cVarArr = new r7c[size3];
        c83[] c83VarArr = new c83[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((fa) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            er4[] er4VarArr5 = new er4[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                er4 er4Var = ((fh9) arrayList3.get(i19)).a;
                int i21 = i16;
                dr4 a = er4Var.a();
                a.W = rt3Var2.x(er4Var);
                er4VarArr5[i19] = new er4(a);
                i19++;
                size2 = i20;
                i16 = i21;
            }
            int i22 = size2;
            int i23 = i16;
            fa faVar3 = (fa) list2.get(iArr7[0]);
            long j2 = faVar3.a;
            String l = j2 != -1 ? Long.toString(j2) : ep9.j(i17, "unset:");
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = er4VarArr4[i17].length != 0 ? i3 : -1;
            m(bj2Var2, er4VarArr5);
            List list9 = list2;
            r7cVarArr[i23] = new r7c(l, er4VarArr5);
            int i26 = i23;
            c83VarArr[i26] = new c83(faVar3.b, 0, iArr7, i23, i24, i25, er4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String o = en4.o(l, ":emsg");
                dr4 dr4Var3 = new dr4();
                dr4Var3.a = o;
                dr4Var3.s = jk7.n("application/x-emsg");
                dr4Var3.m = l;
                er4[] er4VarArr6 = new er4[z3];
                er4VarArr6[0] = new er4(dr4Var3);
                r7cVarArr[i24] = new r7c(o, er4VarArr6);
                c83 c83Var = new c83(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                c83VarArr[i24] = c83Var;
                i27 = -1;
            }
            if (i25 != i27) {
                er4[] er4VarArr7 = er4VarArr4[i17];
                m(bj2Var2, er4VarArr7);
                int i28 = 0;
                while (i28 < er4VarArr7.length) {
                    er4 er4Var2 = er4VarArr7[i28];
                    er4[] er4VarArr8 = er4VarArr4[i17];
                    dr4 a2 = er4Var2.a();
                    a2.m = l;
                    int i29 = i26;
                    er4VarArr8[i28] = new er4(a2);
                    c83VarArr[i25] = new c83(3, 1, iArr7, i29, -1, -1, -1, -1, er4Var2);
                    r7cVarArr[i25] = new r7c(l + ":cc:" + i28, er4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += er4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            bj2Var2 = bj2Var;
            rt3Var2 = rt3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            k74 k74Var = (k74) list.get(i30);
            dr4 dr4Var4 = new dr4();
            dr4Var4.a = k74Var.a();
            dr4Var4.s = jk7.n("application/x-emsg");
            r7cVarArr[i16] = new r7c(k74Var.a() + ":" + i30, new er4(dr4Var4));
            c83VarArr[i16] = new c83(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new s7c(r7cVarArr), c83VarArr);
        this.s = (s7c) create.first;
        this.w = (c83[]) create.second;
        this.R = Long.MIN_VALUE;
    }

    public static boolean b(fa faVar, fa faVar2) {
        int i = faVar.b;
        List list = faVar.c;
        int i2 = faVar2.b;
        List list2 = faVar2.c;
        if (i == i2) {
            if (list.isEmpty() || list2.isEmpty()) {
                return true;
            }
            er4 er4Var = ((fh9) list.get(0)).a;
            er4 er4Var2 = ((fh9) list2.get(0)).a;
            int i3 = er4Var.f & (-16385);
            int i4 = er4Var2.f & (-16385);
            if (Objects.equals(er4Var.d, er4Var2.d) && i3 == i4) {
                return true;
            }
        }
        return false;
    }

    public static tg3 g(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            tg3 tg3Var = (tg3) list.get(i);
            if (str.equals(tg3Var.a)) {
                return tg3Var;
            }
        }
        return null;
    }

    public static void m(bj2 bj2Var, er4[] er4VarArr) {
        for (int i = 0; i < er4VarArr.length; i++) {
            er4 er4Var = er4VarArr[i];
            m41 m41Var = (m41) bj2Var.c;
            if (m41Var.b && ((lpf) m41Var.c).k(er4Var)) {
                dr4 a = er4Var.a();
                String str = er4Var.l;
                a.s = jk7.n("application/x-media3-cues");
                a.T = ((lpf) m41Var.c).B(er4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(er4Var.t);
                sb.append(str != null ? " ".concat(str) : "");
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                er4Var = new er4(a);
            }
            er4VarArr[i] = er4Var;
        }
    }

    public static er4[] p(tg3 tg3Var, Pattern pattern, er4 er4Var) {
        String str = tg3Var.b;
        if (str == null) {
            return new er4[]{er4Var};
        }
        String str2 = hic.a;
        String[] split = str.split(";", -1);
        er4[] er4VarArr = new er4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new er4[]{er4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            dr4 a = er4Var.a();
            a.a = er4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            er4VarArr[i] = new er4(a);
        }
        return er4VarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0278 A[LOOP:10: B:137:0x0276->B:138:0x0278, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x028b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r29v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r29v2 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // vx6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(g94[] g94VarArr, boolean[] zArr, ky9[] ky9VarArr, boolean[] zArr2, long j) {
        int i;
        boolean z;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        int i4;
        r7c r7cVar;
        int i5;
        ll8 ll8Var;
        int[] iArr3;
        long j2;
        ?? r13;
        boolean z2;
        boolean z3;
        g94[] g94VarArr2 = g94VarArr;
        int[] iArr4 = new int[g94VarArr2.length];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = -1;
            if (i7 >= g94VarArr2.length) {
                break;
            }
            g94 g94Var = g94VarArr2[i7];
            if (g94Var != null) {
                iArr4[i7] = this.s.b(g94Var.c());
            } else {
                iArr4[i7] = -1;
            }
            i7++;
        }
        for (int i8 = 0; i8 < g94VarArr2.length; i8++) {
            if (g94VarArr2[i8] == null || !zArr[i8]) {
                ?? r4 = ky9VarArr[i8];
                if (r4 instanceof mj2) {
                    ((mj2) r4).C(this);
                } else if (r4 instanceof lj2) {
                    lj2 lj2Var = (lj2) r4;
                    boolean[] zArr3 = lj2Var.e.d;
                    int i9 = lj2Var.c;
                    v2f.p(zArr3[i9]);
                    zArr3[i9] = false;
                }
                ky9VarArr[i8] = null;
            }
        }
        int i10 = 0;
        while (true) {
            z = true;
            if (i10 >= g94VarArr2.length) {
                break;
            }
            ?? r42 = ky9VarArr[i10];
            if ((r42 instanceof d54) || (r42 instanceof lj2)) {
                int i11 = i(iArr4, i10);
                if (i11 == -1) {
                    z3 = ky9VarArr[i10] instanceof d54;
                } else {
                    ?? r10 = ky9VarArr[i10];
                    z3 = (r10 instanceof lj2) && ((lj2) r10).a == ky9VarArr[i11];
                }
                if (!z3) {
                    ?? r43 = ky9VarArr[i10];
                    if (r43 instanceof lj2) {
                        lj2 lj2Var2 = (lj2) r43;
                        boolean[] zArr4 = lj2Var2.e.d;
                        int i12 = lj2Var2.c;
                        v2f.p(zArr4[i12]);
                        zArr4[i12] = false;
                    }
                    ky9VarArr[i10] = null;
                }
            }
            i10++;
        }
        int i13 = 0;
        while (i13 < g94VarArr2.length) {
            g94 g94Var2 = g94VarArr2[i13];
            if (g94Var2 == null) {
                iArr2 = iArr4;
                i2 = i6;
                i3 = i13;
            } else {
                ?? r12 = ky9VarArr[i13];
                if (r12 == null) {
                    zArr2[i13] = z;
                    c83 c83Var = this.w[iArr4[i13]];
                    byte b = c83Var.c;
                    if (b == 0) {
                        int i14 = c83Var.f;
                        ?? r29 = i14 != i ? z ? 1 : 0 : i6;
                        if (r29 != 0) {
                            r7cVar = this.s.a(i14);
                            i4 = z ? 1 : 0;
                        } else {
                            i4 = i6;
                            r7cVar = null;
                        }
                        hs5 p = ks5.p();
                        int i15 = i6;
                        if (c83Var.g != i) {
                            int i16 = i15;
                            z = z;
                            while (i16 < c83Var.h) {
                                c83[] c83VarArr = this.w;
                                boolean z4 = z == true ? 1 : 0;
                                er4 er4Var = c83VarArr[c83Var.g + i16].i;
                                if (er4Var != null) {
                                    p.c(er4Var);
                                }
                                i16++;
                                z = z4 ? 1 : 0;
                            }
                        }
                        int i17 = z;
                        te9 f = p.f();
                        int i18 = i4 + f.d;
                        int i19 = i13;
                        er4[] er4VarArr = new er4[i18];
                        int[] iArr5 = new int[i18];
                        if (r29 != 0) {
                            er4VarArr[i15] = r7cVar.d[i15];
                            iArr5[i15] = 5;
                            i5 = i17;
                        } else {
                            i5 = i15;
                        }
                        hs5 p2 = ks5.p();
                        for (int i20 = i15; i20 < f.d; i20++) {
                            er4 er4Var2 = (er4) f.get(i20);
                            er4VarArr[i5] = er4Var2;
                            iArr5[i5] = 3;
                            p2.c(er4Var2);
                            i5++;
                        }
                        te9 f2 = p2.f();
                        if (!this.L.d || r29 == 0) {
                            ll8Var = null;
                        } else {
                            ml8 ml8Var = this.y;
                            ll8Var = new ll8(ml8Var, ml8Var.a);
                        }
                        z73 z73Var = this.L;
                        int i21 = this.M;
                        int[] iArr6 = c83Var.a;
                        long d = z73Var.d(i21);
                        List list = z73Var.b(i21).c;
                        int i22 = i15;
                        while (true) {
                            if (i22 >= iArr6.length) {
                                iArr3 = iArr4;
                                j2 = -9223372036854775807L;
                                break;
                            }
                            List list2 = ((fa) list.get(iArr6[i22])).c;
                            iArr3 = iArr4;
                            for (int i23 = i15; i23 < list2.size(); i23++) {
                                j83 b2 = ((fh9) list2.get(i23)).b();
                                if (b2 != null && b2.W(d) != 0) {
                                    j2 = b2.f(b2.w(j, d));
                                    break;
                                }
                            }
                            i22++;
                            iArr4 = iArr3;
                        }
                        long j3 = j2;
                        if (this.O) {
                            z73 z73Var2 = this.L;
                            int i24 = this.M;
                            int[] iArr7 = c83Var.a;
                            List list3 = z73Var2.b(i24).c;
                            hs5 p3 = ks5.p();
                            int length = iArr7.length;
                            for (int i25 = i15; i25 < length; i25++) {
                                p3.d(((fa) list3.get(iArr7[i25])).c);
                            }
                            te9 f3 = p3.f();
                            for (int i26 = i15; i26 < g94Var2.length(); i26++) {
                                er4 er4Var3 = ((fh9) f3.get(g94Var2.j(i26))).a;
                                if (!jk7.a(er4Var3.t, er4Var3.l)) {
                                    r13 = i17;
                                    break;
                                }
                            }
                        }
                        r13 = i15;
                        bj2 bj2Var = this.b;
                        se6 se6Var = this.n;
                        z73 z73Var3 = this.L;
                        hea heaVar = this.f;
                        int i27 = this.M;
                        int[] iArr8 = c83Var.a;
                        int i28 = c83Var.b;
                        long j4 = this.h;
                        t8c t8cVar = this.c;
                        h93 createDataSource = ((f93) bj2Var.b).createDataSource();
                        if (t8cVar != null) {
                            createDataSource.addTransferListener(t8cVar);
                        }
                        i3 = i19;
                        ll8 ll8Var2 = ll8Var;
                        iArr2 = iArr3;
                        mj2 mj2Var = new mj2(c83Var.b, iArr5, er4VarArr, new pc3((m41) bj2Var.c, se6Var, z73Var3, heaVar, i27, iArr8, g94Var2, i28, createDataSource, j4, r29, f2, ll8Var), this, this.r, j, this.d, this.G, this.e, this.F, r13, j3, null);
                        long j5 = this.R;
                        if (mj2Var.S) {
                            long j6 = mj2Var.R;
                            if (j6 != Long.MIN_VALUE && (j5 == Long.MIN_VALUE || j5 > j6)) {
                                z2 = true;
                                mj2Var.R = j5;
                                mj2Var.y.K(j5);
                                for (iy9 iy9Var : mj2Var.E) {
                                    iy9Var.K(j5);
                                }
                                i2 = 0;
                                if (z2) {
                                    mj2Var.S = false;
                                    mj2Var.f.t(mj2Var);
                                }
                                synchronized (this) {
                                    this.E.put(mj2Var, ll8Var2);
                                }
                                ky9VarArr[i3] = mj2Var;
                            }
                        }
                        z2 = false;
                        mj2Var.R = j5;
                        mj2Var.y.K(j5);
                        while (r9 < r6) {
                        }
                        i2 = 0;
                        if (z2) {
                        }
                        synchronized (this) {
                        }
                    } else {
                        iArr2 = iArr4;
                        i2 = i6;
                        i3 = i13;
                        if (b == 2) {
                            ky9VarArr[i3] = new j74((k74) this.N.get(c83Var.d), g94Var2.c().d[i2], this.L.d);
                        }
                    }
                } else {
                    iArr2 = iArr4;
                    i2 = i6;
                    i3 = i13;
                    if (r12 instanceof mj2) {
                        ((mj2) r12).e.i = g94Var2;
                    }
                }
            }
            i13 = i3 + 1;
            g94VarArr2 = g94VarArr;
            i6 = i2;
            iArr4 = iArr2;
            i = -1;
            z = true;
        }
        int[] iArr9 = iArr4;
        ?? r1 = i6;
        int i29 = r1;
        while (i29 < g94VarArr.length) {
            if (ky9VarArr[i29] != null || g94VarArr[i29] == null) {
                iArr = iArr9;
            } else {
                iArr = iArr9;
                c83 c83Var2 = this.w[iArr[i29]];
                if (c83Var2.c != 1) {
                    continue;
                } else {
                    int i30 = i(iArr, i29);
                    if (i30 != -1) {
                        mj2 mj2Var2 = (mj2) ky9VarArr[i30];
                        int i31 = c83Var2.b;
                        boolean[] zArr5 = mj2Var2.d;
                        iy9[] iy9VarArr = mj2Var2.E;
                        for (int i32 = r1; i32 < iy9VarArr.length; i32++) {
                            if (mj2Var2.b[i32] == i31) {
                                v2f.p(!zArr5[i32]);
                                zArr5[i32] = true;
                                iy9VarArr[i32].J(j, true);
                                ky9VarArr[i29] = new lj2(mj2Var2, mj2Var2, iy9VarArr[i32], i32);
                            }
                        }
                        knb.c();
                        return 0L;
                    }
                    ky9VarArr[i29] = new d54();
                }
            }
            i29++;
            iArr9 = iArr;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length2 = ky9VarArr.length;
        for (int i33 = r1; i33 < length2; i33++) {
            ?? r9 = ky9VarArr[i33];
            if (r9 instanceof mj2) {
                mj2 mj2Var3 = (mj2) r9;
                if (this.P) {
                    mj2Var3.P = true;
                }
                arrayList.add(mj2Var3);
            } else if (r9 instanceof j74) {
                arrayList2.add((j74) r9);
            }
        }
        mj2[] mj2VarArr = new mj2[arrayList.size()];
        this.I = mj2VarArr;
        arrayList.toArray(mj2VarArr);
        j74[] j74VarArr = new j74[arrayList2.size()];
        this.J = j74VarArr;
        arrayList2.toArray(j74VarArr);
        xk7 xk7Var = this.x;
        AbstractList b3 = jze.b(arrayList, new o41((byte) 4));
        xk7Var.getClass();
        this.K = new at2(arrayList, b3);
        if (this.O) {
            this.O = r1;
            this.Q = j;
            if (!this.P) {
                mj2[] mj2VarArr2 = this.I;
                int length3 = mj2VarArr2.length;
                int i34 = r1;
                while (true) {
                    if (i34 >= length3) {
                        break;
                    }
                    if (mj2VarArr2[i34].z()) {
                        this.S = true;
                        mj2[] mj2VarArr3 = this.I;
                        int length4 = mj2VarArr3.length;
                        for (int i35 = r1; i35 < length4; i35++) {
                            mj2VarArr3[i35].Q = true;
                        }
                    } else {
                        i34++;
                    }
                }
            }
        }
        return j;
    }

    @Override // vx6
    public final void d() {
        this.P = true;
    }

    @Override // vda
    public final long e() {
        return this.K.e();
    }

    @Override // vda
    public final boolean f() {
        return this.K.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
    
        if (r3 < (((r9.Q() + r7) + r10) - 1)) goto L18;
     */
    @Override // vx6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long h(long j, l4a l4aVar) {
        long j2;
        long j3 = j;
        mj2[] mj2VarArr = this.I;
        int length = mj2VarArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            mj2 mj2Var = mj2VarArr[i2];
            if (mj2Var.a == 2) {
                nc3[] nc3VarArr = mj2Var.e.h;
                int length2 = nc3VarArr.length;
                while (i < length2) {
                    nc3 nc3Var = nc3VarArr[i];
                    j83 j83Var = nc3Var.d;
                    long j4 = nc3Var.f;
                    j83 j83Var2 = nc3Var.d;
                    if (j83Var != null) {
                        long c = nc3Var.c();
                        if (c != 0) {
                            j83Var2.getClass();
                            long w = j83Var2.w(j3, nc3Var.e) + j4;
                            long e = nc3Var.e(w);
                            if (e < j3) {
                                if (c != -1) {
                                    j83Var2.getClass();
                                }
                                j2 = nc3Var.e(w + 1);
                                return l4aVar.a(j3, e, j2);
                            }
                            j2 = e;
                            return l4aVar.a(j3, e, j2);
                        }
                    }
                    i++;
                    j3 = j;
                }
            } else {
                i2++;
                j3 = j;
            }
        }
        return j;
    }

    public final int i(int[] iArr, int i) {
        int i2 = iArr[i];
        if (i2 != -1) {
            c83[] c83VarArr = this.w;
            int i3 = c83VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && c83VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    @Override // vx6
    public final void j() {
        this.n.g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3, types: [int] */
    /* JADX WARN: Type inference failed for: r5v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    @Override // vx6
    public final long k(long j) {
        int i;
        oh0 oh0Var;
        boolean J;
        int i2;
        boolean z;
        oh0 oh0Var2;
        mj2[] mj2VarArr = this.I;
        int length = mj2VarArr.length;
        boolean z2 = false;
        int i3 = 0;
        while (i3 < length) {
            mj2 mj2Var = mj2VarArr[i3];
            iy9[] iy9VarArr = mj2Var.E;
            iy9 iy9Var = mj2Var.y;
            p17 p17Var = mj2Var.r;
            ?? r14 = mj2Var.w;
            mj2Var.K = j;
            mj2Var.N = z2;
            mj2Var.O = z2;
            if (mj2Var.y()) {
                mj2Var.J = j;
                z = z2;
                i = i3;
            } else {
                ?? r15 = z2;
                while (true) {
                    if (r15 >= r14.size()) {
                        i = i3;
                        break;
                    }
                    oh0Var = (oh0) r14.get(r15);
                    long j2 = oh0Var.h;
                    i = i3;
                    if (j2 == j && oh0Var.w == -9223372036854775807L) {
                        break;
                    }
                    if (j2 > j) {
                        break;
                    }
                    r15++;
                    i3 = i;
                }
                oh0Var = null;
                if (oh0Var != null) {
                    J = iy9Var.I(oh0Var.d(0));
                } else {
                    long e = mj2Var.e();
                    J = iy9Var.J(j, e == Long.MIN_VALUE || j < e);
                }
                if (!J || (oh0Var2 = mj2Var.M) == null) {
                    i2 = 0;
                } else {
                    i2 = 0;
                    if (oh0Var2.d(0) <= iy9Var.v()) {
                        J = false;
                    }
                }
                if (J) {
                    mj2Var.L = mj2Var.B(iy9Var.v(), i2);
                    for (iy9 iy9Var2 : iy9VarArr) {
                        iy9Var2.J(j, true);
                    }
                } else {
                    mj2Var.J = j;
                    mj2Var.S = false;
                    r14.clear();
                    mj2Var.L = 0;
                    if (p17Var.Z()) {
                        iy9Var.l();
                        for (iy9 iy9Var3 : iy9VarArr) {
                            iy9Var3.l();
                        }
                        p17Var.w();
                    } else {
                        p17Var.d = null;
                        z = false;
                        iy9Var.G(false);
                        for (iy9 iy9Var4 : mj2Var.E) {
                            iy9Var4.G(false);
                        }
                    }
                }
                z = false;
            }
            i3 = i + 1;
            z2 = z;
        }
        j74[] j74VarArr = this.J;
        int length2 = j74VarArr.length;
        for (?? r5 = z2; r5 < length2; r5++) {
            j74 j74Var = j74VarArr[r5];
            int b = hic.b(j74Var.c, j, true);
            j74Var.h = b;
            j74Var.n = (j74Var.d && b == j74Var.c.length) ? j : -9223372036854775807L;
        }
        return j;
    }

    @Override // vx6
    public final void l(long j) {
        for (mj2 mj2Var : this.I) {
            iy9 iy9Var = mj2Var.y;
            if (!mj2Var.y()) {
                int i = iy9Var.q;
                iy9Var.k(j, true);
                int i2 = iy9Var.q;
                if (i2 > i) {
                    long r = iy9Var.r();
                    int i3 = 0;
                    while (true) {
                        iy9[] iy9VarArr = mj2Var.E;
                        if (i3 >= iy9VarArr.length) {
                            break;
                        }
                        iy9VarArr[i3].k(r, mj2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(mj2Var.B(i2, 0), mj2Var.L);
                if (min > 0) {
                    hic.Y(0, min, mj2Var.w);
                    mj2Var.L -= min;
                }
            }
        }
    }

    @Override // vx6
    public final long n() {
        if (!this.S) {
            return -9223372036854775807L;
        }
        boolean z = false;
        for (mj2 mj2Var : this.I) {
            mj2Var.getClass();
            try {
                boolean z2 = mj2Var.O;
                mj2Var.O = false;
                z |= z2;
            } catch (Throwable th) {
                mj2Var.O = false;
                throw th;
            }
        }
        mj2[] mj2VarArr = this.I;
        int length = mj2VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                this.S = false;
                for (mj2 mj2Var2 : this.I) {
                    mj2Var2.Q = false;
                }
            } else {
                if (mj2VarArr[i].z()) {
                    break;
                }
                i++;
            }
        }
        if (z) {
            return this.Q;
        }
        return -9223372036854775807L;
    }

    @Override // vx6
    public final void o(ux6 ux6Var, long j) {
        this.H = ux6Var;
        ux6Var.a(this);
    }

    @Override // vx6
    public final s7c q() {
        return this.s;
    }

    @Override // vda
    public final boolean r(ye6 ye6Var) {
        return this.K.r(ye6Var);
    }

    @Override // vda
    public final long s() {
        return this.K.s();
    }

    @Override // uda
    public final void t(vda vdaVar) {
        this.H.t(this);
    }

    @Override // vda
    public final void u(long j) {
        int i;
        mj2[] mj2VarArr = this.I;
        int length = mj2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            mj2 mj2Var = mj2VarArr[i2];
            if (!mj2Var.r.Z()) {
                long d = this.L.d(this.M);
                iy9 iy9Var = mj2Var.y;
                v2f.p(!mj2Var.r.Z());
                if (!mj2Var.y() && d != -9223372036854775807L && !mj2Var.w.isEmpty()) {
                    oh0 v = mj2Var.v();
                    long j2 = v.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = v.n;
                    }
                    if (j2 > d) {
                        long s = iy9Var.s();
                        if (s > d) {
                            iy9Var.m(Math.max(d, iy9Var.t() + 1));
                            iy9[] iy9VarArr = mj2Var.E;
                            int length2 = iy9VarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                iy9 iy9Var2 = iy9VarArr[i3];
                                iy9Var2.m(Math.max(d, iy9Var2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            mj2Var.h.B(d, mj2Var.a, s);
                            i2 = i + 1;
                        }
                    }
                }
            }
            i = i2;
            i2 = i + 1;
        }
        this.K.u(j);
    }
}
