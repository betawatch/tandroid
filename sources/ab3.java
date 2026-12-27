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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ab3 implements c77, qqa {
    public static final Pattern W = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern X = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final jr I;
    public final cy3 J;
    public b77 K;
    public uv2 N;
    public wa3 O;
    public int P;
    public List Q;
    public boolean S;
    public long T;
    public long U;
    public boolean V;
    public final int a;
    public final sl2 b;
    public final w6e c;
    public final fy3 d;
    public final yhg e;
    public final ira f;
    public final long h;
    public final sn6 n;
    public final t63 r;
    public final w5e s;
    public final za3[] w;
    public final zn2 x;
    public final cx8 y;
    public boolean R = true;
    public em2[] L = new em2[0];
    public cc4[] M = new cc4[0];
    public final IdentityHashMap H = new IdentityHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public ab3(int i, wa3 wa3Var, ira iraVar, int i2, sl2 sl2Var, w6e w6eVar, fy3 fy3Var, cy3 cy3Var, yhg yhgVar, jr jrVar, long j, sn6 sn6Var, t63 t63Var, zn2 zn2Var, xv6 xv6Var, ex8 ex8Var) {
        int i3;
        int[][] iArr;
        boolean[] zArr;
        cx4[][] cx4VarArr;
        cx4[] cx4VarArr2;
        al3 b;
        Integer num;
        sl2 sl2Var2 = sl2Var;
        fy3 fy3Var2 = fy3Var;
        this.a = i;
        this.O = wa3Var;
        this.f = iraVar;
        this.P = i2;
        this.b = sl2Var2;
        this.c = w6eVar;
        this.d = fy3Var2;
        this.J = cy3Var;
        this.e = yhgVar;
        this.I = jrVar;
        this.h = j;
        this.n = sn6Var;
        this.r = t63Var;
        this.x = zn2Var;
        boolean z = true;
        this.y = new cx8(wa3Var, xv6Var, t63Var);
        int i4 = 0;
        zn2Var.getClass();
        vv4 vv4Var = t06.b;
        tq9 tq9Var = tq9.e;
        this.N = new uv2(tq9Var, tq9Var);
        mn8 b2 = wa3Var.b(i2);
        List list = b2.d;
        this.Q = list;
        List list2 = b2.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(r0h.a(size));
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i5 = 0; i5 < size; i5++) {
            hashMap.put(Long.valueOf(((ia) list2.get(i5)).a), Integer.valueOf(i5));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i5));
            arrayList.add(arrayList2);
            sparseArray.put(i5, arrayList2);
        }
        int i6 = 0;
        while (i6 < size) {
            ia iaVar = (ia) list2.get(i6);
            List list3 = iaVar.e;
            List list4 = iaVar.f;
            boolean z2 = z;
            al3 b3 = b("http://dashif.org/guidelines/trickmode", list3);
            b3 = b3 == null ? b("http://dashif.org/guidelines/trickmode", list4) : b3;
            int intValue = (b3 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(b3.b)))) == null || !a(iaVar, (ia) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (b = b("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = b.b;
                String str2 = ghe.a;
                String[] split = str.split(",", -1);
                int length = split.length;
                for (int i7 = i4; i7 < length; i7++) {
                    Integer num2 = (Integer) hashMap.get(Long.valueOf(Long.parseLong(split[i7])));
                    if (num2 != null && a(iaVar, (ia) list2.get(num2.intValue()))) {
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
            int[] f = wxg.f((Collection) arrayList.get(i8));
            iArr2[i8] = f;
            Arrays.sort(f);
        }
        boolean[] zArr2 = new boolean[size2];
        cx4[][] cx4VarArr3 = new cx4[size2][];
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
                List list7 = ((ia) list2.get(iArr3[i11])).c;
                iArr = iArr2;
                for (int i12 = 0; i12 < list7.size(); i12++) {
                    if (!((gt9) list7.get(i12)).d.isEmpty()) {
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
                    cx4VarArr = cx4VarArr3;
                    cx4VarArr2 = new cx4[0];
                    break;
                }
                int i14 = iArr4[i13];
                ia iaVar2 = (ia) list2.get(i14);
                List list8 = ((ia) list2.get(i14)).d;
                int[] iArr5 = iArr4;
                int i15 = 0;
                while (i15 < list8.size()) {
                    al3 al3Var = (al3) list8.get(i15);
                    zArr = zArr2;
                    cx4VarArr = cx4VarArr3;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(al3Var.a)) {
                        bx4 bx4Var = new bx4();
                        bx4Var.s = vt7.n("application/cea-608");
                        bx4Var.a = qz6.q(new StringBuilder(), iaVar2.a, ":cea608");
                        cx4VarArr2 = n(al3Var, W, new cx4(bx4Var));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(al3Var.a)) {
                        bx4 bx4Var2 = new bx4();
                        bx4Var2.s = vt7.n("application/cea-708");
                        bx4Var2.a = qz6.q(new StringBuilder(), iaVar2.a, ":cea708");
                        cx4VarArr2 = n(al3Var, X, new cx4(bx4Var2));
                        break;
                    }
                    i15++;
                    cx4VarArr3 = cx4VarArr;
                    zArr2 = zArr;
                }
                i13++;
                iArr4 = iArr5;
            }
            cx4VarArr[i9] = cx4VarArr2;
            i10 += cx4VarArr2.length;
            i9++;
            cx4VarArr3 = cx4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        cx4[][] cx4VarArr4 = cx4VarArr3;
        int size3 = list.size() + i10 + size2;
        v5e[] v5eVarArr = new v5e[size3];
        za3[] za3VarArr = new za3[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((ia) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            cx4[] cx4VarArr5 = new cx4[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                cx4 cx4Var = ((gt9) arrayList3.get(i19)).a;
                int i21 = i16;
                bx4 a = cx4Var.a();
                a.W = fy3Var2.C0(cx4Var);
                cx4VarArr5[i19] = new cx4(a);
                i19++;
                size2 = i20;
                i16 = i21;
            }
            int i22 = size2;
            int i23 = i16;
            ia iaVar3 = (ia) list2.get(iArr7[0]);
            long j2 = iaVar3.a;
            String l = j2 != -1 ? Long.toString(j2) : ayb.i(i17, "unset:");
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = cx4VarArr4[i17].length != 0 ? i3 : -1;
            j(sl2Var2, cx4VarArr5);
            List list9 = list2;
            v5eVarArr[i23] = new v5e(l, cx4VarArr5);
            int i26 = i23;
            za3VarArr[i26] = new za3(iaVar3.b, 0, iArr7, i23, i24, i25, cx4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String q = kl4.q(l, ":emsg");
                bx4 bx4Var3 = new bx4();
                bx4Var3.a = q;
                bx4Var3.s = vt7.n("application/x-emsg");
                bx4Var3.m = l;
                cx4[] cx4VarArr6 = new cx4[z3];
                cx4VarArr6[0] = new cx4(bx4Var3);
                v5eVarArr[i24] = new v5e(q, cx4VarArr6);
                za3 za3Var = new za3(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                za3VarArr[i24] = za3Var;
                i27 = -1;
            }
            if (i25 != i27) {
                cx4[] cx4VarArr7 = cx4VarArr4[i17];
                j(sl2Var2, cx4VarArr7);
                int i28 = 0;
                while (i28 < cx4VarArr7.length) {
                    cx4 cx4Var2 = cx4VarArr7[i28];
                    cx4[] cx4VarArr8 = cx4VarArr4[i17];
                    bx4 a2 = cx4Var2.a();
                    a2.m = l;
                    int i29 = i26;
                    cx4VarArr8[i28] = new cx4(a2);
                    za3VarArr[i25] = new za3(3, 1, iArr7, i29, -1, -1, -1, -1, cx4Var2);
                    v5eVarArr[i25] = new v5e(l + ":cc:" + i28, cx4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += cx4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            sl2Var2 = sl2Var;
            fy3Var2 = fy3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            dc4 dc4Var = (dc4) list.get(i30);
            bx4 bx4Var4 = new bx4();
            bx4Var4.a = dc4Var.a();
            bx4Var4.s = vt7.n("application/x-emsg");
            v5eVarArr[i16] = new v5e(dc4Var.a() + ":" + i30, new cx4(bx4Var4));
            za3VarArr[i16] = new za3(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new w5e(v5eVarArr), za3VarArr);
        this.s = (w5e) create.first;
        this.w = (za3[]) create.second;
        this.U = Long.MIN_VALUE;
    }

    public static boolean a(ia iaVar, ia iaVar2) {
        int i = iaVar.b;
        List list = iaVar.c;
        int i2 = iaVar2.b;
        List list2 = iaVar2.c;
        if (i == i2) {
            if (list.isEmpty() || list2.isEmpty()) {
                return true;
            }
            cx4 cx4Var = ((gt9) list.get(0)).a;
            cx4 cx4Var2 = ((gt9) list2.get(0)).a;
            int i3 = cx4Var.f & (-16385);
            int i4 = cx4Var2.f & (-16385);
            if (Objects.equals(cx4Var.d, cx4Var2.d) && i3 == i4) {
                return true;
            }
        }
        return false;
    }

    public static al3 b(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            al3 al3Var = (al3) list.get(i);
            if (str.equals(al3Var.a)) {
                return al3Var;
            }
        }
        return null;
    }

    public static void j(sl2 sl2Var, cx4[] cx4VarArr) {
        for (int i = 0; i < cx4VarArr.length; i++) {
            cx4 cx4Var = cx4VarArr[i];
            h61 h61Var = (h61) sl2Var.c;
            if (h61Var.b && ((ceh) h61Var.c).t(cx4Var)) {
                bx4 a = cx4Var.a();
                String str = cx4Var.l;
                a.s = vt7.n("application/x-media3-cues");
                a.T = ((ceh) h61Var.c).V0(cx4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(cx4Var.t);
                sb.append(str != null ? " ".concat(str) : "");
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                cx4Var = new cx4(a);
            }
            cx4VarArr[i] = cx4Var;
        }
    }

    public static cx4[] n(al3 al3Var, Pattern pattern, cx4 cx4Var) {
        String str = al3Var.b;
        if (str == null) {
            return new cx4[]{cx4Var};
        }
        String str2 = ghe.a;
        String[] split = str.split(";", -1);
        cx4[] cx4VarArr = new cx4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new cx4[]{cx4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            bx4 a = cx4Var.a();
            a.a = cx4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            cx4VarArr[i] = new cx4(a);
        }
        return cx4VarArr;
    }

    @Override // qqa
    public final void b0(rqa rqaVar) {
        this.K.b0(this);
    }

    @Override // c77
    public final long c(long j) {
        this.U = j;
        for (em2 em2Var : this.L) {
            em2Var.E(j);
        }
        return j;
    }

    public final int d(int[] iArr, int i) {
        int i2 = iArr[i];
        if (i2 != -1) {
            za3[] za3VarArr = this.w;
            int i3 = za3VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && za3VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r29v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r29v2 */
    /* JADX WARN: Type inference failed for: r3v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // c77
    public final long e(ge4[] ge4VarArr, boolean[] zArr, uaa[] uaaVarArr, boolean[] zArr2, long j) {
        int i;
        boolean z;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        int i4;
        v5e v5eVar;
        int i5;
        bx8 bx8Var;
        int[] iArr3;
        long j2;
        ?? r13;
        boolean z2;
        ge4[] ge4VarArr2 = ge4VarArr;
        int[] iArr4 = new int[ge4VarArr2.length];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = -1;
            if (i7 >= ge4VarArr2.length) {
                break;
            }
            ge4 ge4Var = ge4VarArr2[i7];
            if (ge4Var != null) {
                iArr4[i7] = this.s.b(ge4Var.c());
            } else {
                iArr4[i7] = -1;
            }
            i7++;
        }
        for (int i8 = 0; i8 < ge4VarArr2.length; i8++) {
            if (ge4VarArr2[i8] == null || !zArr[i8]) {
                ?? r4 = uaaVarArr[i8];
                if (r4 instanceof em2) {
                    ((em2) r4).D(this);
                } else if (r4 instanceof dm2) {
                    dm2 dm2Var = (dm2) r4;
                    boolean[] zArr3 = dm2Var.e.d;
                    int i9 = dm2Var.c;
                    i4h.q(zArr3[i9]);
                    zArr3[i9] = false;
                }
                uaaVarArr[i8] = null;
            }
        }
        int i10 = 0;
        while (true) {
            z = true;
            if (i10 >= ge4VarArr2.length) {
                break;
            }
            ?? r42 = uaaVarArr[i10];
            if ((r42 instanceof u94) || (r42 instanceof dm2)) {
                int d = d(iArr4, i10);
                if (d == -1) {
                    z2 = uaaVarArr[i10] instanceof u94;
                } else {
                    ?? r10 = uaaVarArr[i10];
                    z2 = (r10 instanceof dm2) && ((dm2) r10).a == uaaVarArr[d];
                }
                if (!z2) {
                    ?? r43 = uaaVarArr[i10];
                    if (r43 instanceof dm2) {
                        dm2 dm2Var2 = (dm2) r43;
                        boolean[] zArr4 = dm2Var2.e.d;
                        int i11 = dm2Var2.c;
                        i4h.q(zArr4[i11]);
                        zArr4[i11] = false;
                    }
                    uaaVarArr[i10] = null;
                }
            }
            i10++;
        }
        int i12 = 0;
        while (i12 < ge4VarArr2.length) {
            ge4 ge4Var2 = ge4VarArr2[i12];
            if (ge4Var2 == null) {
                iArr2 = iArr4;
                i2 = i12;
                i3 = i6;
            } else {
                ?? r12 = uaaVarArr[i12];
                if (r12 == null) {
                    zArr2[i12] = z;
                    za3 za3Var = this.w[iArr4[i12]];
                    byte b = za3Var.c;
                    if (b == 0) {
                        int i13 = za3Var.f;
                        ?? r29 = i13 != i ? z ? 1 : 0 : i6;
                        if (r29 != 0) {
                            v5eVar = this.s.a(i13);
                            i4 = z ? 1 : 0;
                        } else {
                            i4 = i6;
                            v5eVar = null;
                        }
                        r06 p = t06.p();
                        int i14 = i6;
                        if (za3Var.g != i) {
                            int i15 = i14;
                            z = z;
                            while (i15 < za3Var.h) {
                                za3[] za3VarArr = this.w;
                                boolean z3 = z == true ? 1 : 0;
                                cx4 cx4Var = za3VarArr[za3Var.g + i15].i;
                                if (cx4Var != null) {
                                    p.c(cx4Var);
                                }
                                i15++;
                                z = z3 ? 1 : 0;
                            }
                        }
                        int i16 = z;
                        tq9 g = p.g();
                        int i17 = i4 + g.d;
                        int i18 = i12;
                        cx4[] cx4VarArr = new cx4[i17];
                        int[] iArr5 = new int[i17];
                        if (r29 != 0) {
                            cx4VarArr[i14] = v5eVar.d[i14];
                            iArr5[i14] = 5;
                            i5 = i16;
                        } else {
                            i5 = i14;
                        }
                        r06 p2 = t06.p();
                        for (int i19 = i14; i19 < g.d; i19++) {
                            cx4 cx4Var2 = (cx4) g.get(i19);
                            cx4VarArr[i5] = cx4Var2;
                            iArr5[i5] = 3;
                            p2.c(cx4Var2);
                            i5++;
                        }
                        tq9 g2 = p2.g();
                        if (!this.O.d || r29 == 0) {
                            bx8Var = null;
                        } else {
                            cx8 cx8Var = this.y;
                            bx8Var = new bx8(cx8Var, cx8Var.a);
                        }
                        wa3 wa3Var = this.O;
                        int i20 = this.P;
                        int[] iArr6 = za3Var.a;
                        long d2 = wa3Var.d(i20);
                        List list = wa3Var.b(i20).c;
                        int i21 = i14;
                        while (true) {
                            if (i21 >= iArr6.length) {
                                iArr3 = iArr4;
                                j2 = -9223372036854775807L;
                                break;
                            }
                            List list2 = ((ia) list.get(iArr6[i21])).c;
                            iArr3 = iArr4;
                            for (int i22 = i14; i22 < list2.size(); i22++) {
                                gb3 b2 = ((gt9) list2.get(i22)).b();
                                if (b2 != null && b2.Z1(d2) != 0) {
                                    j2 = b2.f(b2.C0(j, d2));
                                    break;
                                }
                            }
                            i21++;
                            iArr4 = iArr3;
                        }
                        long j3 = j2;
                        if (this.R) {
                            wa3 wa3Var2 = this.O;
                            int i23 = this.P;
                            int[] iArr7 = za3Var.a;
                            List list3 = wa3Var2.b(i23).c;
                            r06 p3 = t06.p();
                            int length = iArr7.length;
                            for (int i24 = i14; i24 < length; i24++) {
                                p3.d(((ia) list3.get(iArr7[i24])).c);
                            }
                            tq9 g3 = p3.g();
                            for (int i25 = i14; i25 < ge4Var2.length(); i25++) {
                                cx4 cx4Var3 = ((gt9) g3.get(ge4Var2.j(i25))).a;
                                if (!vt7.a(cx4Var3.t, cx4Var3.l)) {
                                    r13 = i16;
                                    break;
                                }
                            }
                        }
                        r13 = i14;
                        sl2 sl2Var = this.b;
                        sn6 sn6Var = this.n;
                        wa3 wa3Var3 = this.O;
                        ira iraVar = this.f;
                        int i26 = this.P;
                        int[] iArr8 = za3Var.a;
                        int i27 = za3Var.b;
                        long j4 = this.h;
                        w6e w6eVar = this.c;
                        ec3 createDataSource = ((cc3) sl2Var.b).createDataSource();
                        if (w6eVar != null) {
                            createDataSource.addTransferListener(w6eVar);
                        }
                        i2 = i18;
                        bx8 bx8Var2 = bx8Var;
                        iArr2 = iArr3;
                        em2 em2Var = new em2(za3Var.b, iArr5, cx4VarArr, new vf3((h61) sl2Var.c, sn6Var, wa3Var3, iraVar, i26, iArr8, ge4Var2, i27, createDataSource, j4, r29, g2, bx8Var), this, this.r, j, this.d, this.J, this.e, this.I, r13, j3, null);
                        em2Var.E(this.U);
                        synchronized (this) {
                            this.H.put(em2Var, bx8Var2);
                        }
                        uaaVarArr[i2] = em2Var;
                    } else {
                        iArr2 = iArr4;
                        i2 = i12;
                        if (b == 2) {
                            i3 = 0;
                            uaaVarArr[i2] = new cc4((dc4) this.Q.get(za3Var.d), ge4Var2.c().d[0], this.O.d);
                        }
                    }
                    i3 = 0;
                } else {
                    iArr2 = iArr4;
                    i2 = i12;
                    i3 = i6;
                    if (r12 instanceof em2) {
                        ((em2) r12).e.i = ge4Var2;
                    }
                }
            }
            i6 = i3;
            iArr4 = iArr2;
            i = -1;
            z = true;
            i12 = i2 + 1;
            ge4VarArr2 = ge4VarArr;
        }
        int[] iArr9 = iArr4;
        ?? r3 = i6;
        while (i6 < ge4VarArr.length) {
            if (uaaVarArr[i6] != null || ge4VarArr[i6] == null) {
                iArr = iArr9;
            } else {
                iArr = iArr9;
                za3 za3Var2 = this.w[iArr[i6]];
                if (za3Var2.c != 1) {
                    continue;
                } else {
                    int d3 = d(iArr, i6);
                    if (d3 != -1) {
                        em2 em2Var2 = (em2) uaaVarArr[d3];
                        int i28 = za3Var2.b;
                        boolean[] zArr5 = em2Var2.d;
                        saa[] saaVarArr = em2Var2.H;
                        for (int i29 = r3 == true ? 1 : 0; i29 < saaVarArr.length; i29++) {
                            if (em2Var2.b[i29] == i28) {
                                i4h.q(!zArr5[i29]);
                                zArr5[i29] = true;
                                saaVarArr[i29].J(j, true);
                                uaaVarArr[i6] = new dm2(em2Var2, em2Var2, saaVarArr[i29], i29);
                            }
                        }
                        dld.a();
                        return 0L;
                    }
                    uaaVarArr[i6] = new u94();
                }
            }
            i6++;
            iArr9 = iArr;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length2 = uaaVarArr.length;
        for (int i30 = r3 == true ? 1 : 0; i30 < length2; i30++) {
            ?? r9 = uaaVarArr[i30];
            if (r9 instanceof em2) {
                em2 em2Var3 = (em2) r9;
                if (this.S) {
                    em2Var3.S = true;
                }
                arrayList.add(em2Var3);
            } else if (r9 instanceof cc4) {
                arrayList2.add((cc4) r9);
            }
        }
        em2[] em2VarArr = new em2[arrayList.size()];
        this.L = em2VarArr;
        arrayList.toArray(em2VarArr);
        cc4[] cc4VarArr = new cc4[arrayList2.size()];
        this.M = cc4VarArr;
        arrayList2.toArray(cc4VarArr);
        zn2 zn2Var = this.x;
        AbstractList b3 = j0h.b(arrayList, new j61((byte) 4));
        zn2Var.getClass();
        this.N = new uv2(arrayList, b3);
        if (this.R) {
            this.R = r3;
            this.T = j;
            if (!this.S) {
                em2[] em2VarArr2 = this.L;
                int length3 = em2VarArr2.length;
                int i31 = r3 == true ? 1 : 0;
                while (true) {
                    if (i31 >= length3) {
                        break;
                    }
                    if (em2VarArr2[i31].A()) {
                        this.V = true;
                        em2[] em2VarArr3 = this.L;
                        int length4 = em2VarArr3.length;
                        for (int i32 = r3 == true ? 1 : 0; i32 < length4; i32++) {
                            em2VarArr3[i32].T = true;
                        }
                    } else {
                        i31++;
                    }
                }
            }
        }
        return j;
    }

    @Override // rqa
    public final boolean f() {
        return this.N.f();
    }

    @Override // c77
    public final void g() {
        this.S = true;
    }

    @Override // rqa
    public final long h() {
        return this.N.h();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
    
        if (r3 < (((r9.R1() + r7) + r10) - 1)) goto L18;
     */
    @Override // c77
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long i(long j, bha bhaVar) {
        long j2;
        long j3 = j;
        em2[] em2VarArr = this.L;
        int length = em2VarArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            em2 em2Var = em2VarArr[i2];
            if (em2Var.a == 2) {
                tf3[] tf3VarArr = em2Var.e.h;
                int length2 = tf3VarArr.length;
                while (i < length2) {
                    tf3 tf3Var = tf3VarArr[i];
                    gb3 gb3Var = tf3Var.d;
                    long j4 = tf3Var.f;
                    gb3 gb3Var2 = tf3Var.d;
                    if (gb3Var != null) {
                        long c = tf3Var.c();
                        if (c != 0) {
                            gb3Var2.getClass();
                            long C0 = gb3Var2.C0(j3, tf3Var.e) + j4;
                            long e = tf3Var.e(C0);
                            if (e < j3) {
                                if (c != -1) {
                                    gb3Var2.getClass();
                                }
                                j2 = tf3Var.e(C0 + 1);
                                return bhaVar.a(j3, e, j2);
                            }
                            j2 = e;
                            return bhaVar.a(j3, e, j2);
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

    @Override // c77
    public final void k() {
        this.n.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3, types: [int] */
    /* JADX WARN: Type inference failed for: r5v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    @Override // c77
    public final long l(long j) {
        int i;
        ij0 ij0Var;
        boolean J;
        int i2;
        boolean z;
        ij0 ij0Var2;
        em2[] em2VarArr = this.L;
        int length = em2VarArr.length;
        boolean z2 = false;
        int i3 = 0;
        while (i3 < length) {
            em2 em2Var = em2VarArr[i3];
            saa[] saaVarArr = em2Var.H;
            saa saaVar = em2Var.y;
            ta7 ta7Var = em2Var.r;
            ?? r14 = em2Var.w;
            em2Var.N = j;
            em2Var.Q = z2;
            em2Var.R = z2;
            if (em2Var.z()) {
                em2Var.M = j;
                z = z2;
                i = i3;
            } else {
                ?? r15 = z2;
                while (true) {
                    if (r15 >= r14.size()) {
                        i = i3;
                        break;
                    }
                    ij0Var = (ij0) r14.get(r15);
                    long j2 = ij0Var.h;
                    i = i3;
                    if (j2 == j && ij0Var.w == -9223372036854775807L) {
                        break;
                    }
                    if (j2 > j) {
                        break;
                    }
                    r15++;
                    i3 = i;
                }
                ij0Var = null;
                if (ij0Var != null) {
                    J = saaVar.I(ij0Var.d(0));
                } else {
                    long h = em2Var.h();
                    J = saaVar.J(j, h == Long.MIN_VALUE || j < h);
                }
                if (!J || (ij0Var2 = em2Var.P) == null) {
                    i2 = 0;
                } else {
                    i2 = 0;
                    if (ij0Var2.d(0) <= saaVar.v()) {
                        J = false;
                    }
                }
                if (J) {
                    em2Var.O = em2Var.C(saaVar.v(), i2);
                    for (saa saaVar2 : saaVarArr) {
                        saaVar2.J(j, true);
                    }
                } else {
                    em2Var.M = j;
                    em2Var.V = false;
                    r14.clear();
                    em2Var.O = 0;
                    if (ta7Var.b0()) {
                        saaVar.l();
                        for (saa saaVar3 : saaVarArr) {
                            saaVar3.l();
                        }
                        ta7Var.r();
                    } else {
                        ta7Var.d = null;
                        z = false;
                        saaVar.G(false);
                        for (saa saaVar4 : em2Var.H) {
                            saaVar4.G(false);
                        }
                    }
                }
                z = false;
            }
            i3 = i + 1;
            z2 = z;
        }
        cc4[] cc4VarArr = this.M;
        int length2 = cc4VarArr.length;
        for (?? r5 = z2; r5 < length2; r5++) {
            cc4 cc4Var = cc4VarArr[r5];
            int b = ghe.b(cc4Var.c, j, true);
            cc4Var.h = b;
            cc4Var.n = (cc4Var.d && b == cc4Var.c.length) ? j : -9223372036854775807L;
        }
        return j;
    }

    @Override // c77
    public final void m(long j) {
        for (em2 em2Var : this.L) {
            saa saaVar = em2Var.y;
            if (!em2Var.z()) {
                int i = saaVar.q;
                saaVar.k(j, true);
                int i2 = saaVar.q;
                if (i2 > i) {
                    long r = saaVar.r();
                    int i3 = 0;
                    while (true) {
                        saa[] saaVarArr = em2Var.H;
                        if (i3 >= saaVarArr.length) {
                            break;
                        }
                        saaVarArr[i3].k(r, em2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(em2Var.C(i2, 0), em2Var.O);
                if (min > 0) {
                    ghe.d0(0, min, em2Var.w);
                    em2Var.O -= min;
                }
            }
        }
    }

    @Override // c77
    public final long o() {
        if (!this.V) {
            return -9223372036854775807L;
        }
        boolean z = false;
        for (em2 em2Var : this.L) {
            em2Var.getClass();
            try {
                boolean z2 = em2Var.R;
                em2Var.R = false;
                z |= z2;
            } catch (Throwable th) {
                em2Var.R = false;
                throw th;
            }
        }
        em2[] em2VarArr = this.L;
        int length = em2VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                this.V = false;
                for (em2 em2Var2 : this.L) {
                    em2Var2.T = false;
                }
            } else {
                if (em2VarArr[i].A()) {
                    break;
                }
                i++;
            }
        }
        if (z) {
            return this.T;
        }
        return -9223372036854775807L;
    }

    @Override // c77
    public final void q(b77 b77Var, long j) {
        this.K = b77Var;
        b77Var.w(this);
    }

    @Override // c77
    public final w5e r() {
        return this.s;
    }

    @Override // rqa
    public final boolean s(yn6 yn6Var) {
        return this.N.s(yn6Var);
    }

    @Override // rqa
    public final long t() {
        return this.N.t();
    }

    @Override // rqa
    public final void v(long j) {
        int i;
        em2[] em2VarArr = this.L;
        int length = em2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            em2 em2Var = em2VarArr[i2];
            if (!em2Var.r.b0()) {
                long d = this.O.d(this.P);
                saa saaVar = em2Var.y;
                i4h.q(!em2Var.r.b0());
                if (!em2Var.z() && d != -9223372036854775807L && !em2Var.w.isEmpty()) {
                    ij0 x = em2Var.x();
                    long j2 = x.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = x.n;
                    }
                    if (j2 > d) {
                        long s = saaVar.s();
                        if (s > d) {
                            saaVar.m(Math.max(d, saaVar.t() + 1));
                            saa[] saaVarArr = em2Var.H;
                            int length2 = saaVarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                saa saaVar2 = saaVarArr[i3];
                                saaVar2.m(Math.max(d, saaVar2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            em2Var.h.C(d, em2Var.a, s);
                            i2 = i + 1;
                        }
                    }
                }
            }
            i = i2;
            i2 = i + 1;
        }
        this.N.v(j);
    }
}
