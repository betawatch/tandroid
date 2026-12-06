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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class h83 implements ly6, mfa {
    public static final Pattern T = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern U = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final cq F;
    public final tt3 G;
    public ky6 H;
    public et2 K;
    public d83 L;
    public int M;
    public List N;
    public boolean P;
    public long Q;
    public final long R;
    public boolean S;
    public final int a;
    public final fj2 b;
    public final nac c;
    public final wt3 d;
    public final lff e;
    public final zfa f;
    public final long h;
    public final hf6 n;
    public final f27 r;
    public final m9c s;
    public final g83[] w;
    public final ol7 x;
    public final an8 y;
    public boolean O = true;
    public qj2[] I = new qj2[0];
    public m74[] J = new m74[0];
    public final IdentityHashMap E = new IdentityHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public h83(int i, d83 d83Var, zfa zfaVar, int i2, fj2 fj2Var, nac nacVar, wt3 wt3Var, tt3 tt3Var, lff lffVar, cq cqVar, long j, hf6 hf6Var, f27 f27Var, ol7 ol7Var, in6 in6Var, cn8 cn8Var) {
        int i3;
        int[][] iArr;
        boolean[] zArr;
        or4[][] or4VarArr;
        or4[] or4VarArr2;
        yg3 f;
        Integer num;
        fj2 fj2Var2 = fj2Var;
        wt3 wt3Var2 = wt3Var;
        this.a = i;
        this.L = d83Var;
        this.f = zfaVar;
        this.M = i2;
        this.b = fj2Var2;
        this.c = nacVar;
        this.d = wt3Var2;
        this.G = tt3Var;
        this.e = lffVar;
        this.F = cqVar;
        this.h = j;
        this.n = hf6Var;
        this.r = f27Var;
        this.x = ol7Var;
        boolean z = true;
        this.y = new an8(d83Var, in6Var, f27Var);
        int i4 = 0;
        ol7Var.getClass();
        ws5 ws5Var = ys5.b;
        ig9 ig9Var = ig9.e;
        this.K = new et2(ig9Var, ig9Var);
        kd8 b = d83Var.b(i2);
        List list = b.d;
        this.N = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(o1f.a(size));
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i5 = 0; i5 < size; i5++) {
            hashMap.put(Long.valueOf(((ha) list2.get(i5)).a), Integer.valueOf(i5));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i5));
            arrayList.add(arrayList2);
            sparseArray.put(i5, arrayList2);
        }
        int i6 = 0;
        while (i6 < size) {
            ha haVar = (ha) list2.get(i6);
            List list3 = haVar.e;
            List list4 = haVar.f;
            boolean z2 = z;
            yg3 f2 = f("http://dashif.org/guidelines/trickmode", list3);
            f2 = f2 == null ? f("http://dashif.org/guidelines/trickmode", list4) : f2;
            int intValue = (f2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(f2.b)))) == null || !b(haVar, (ha) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (f = f("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = f.b;
                String str2 = dkc.a;
                String[] split = str.split(",", -1);
                int length = split.length;
                for (int i7 = i4; i7 < length; i7++) {
                    Integer num2 = (Integer) hashMap.get(Long.valueOf(Long.parseLong(split[i7])));
                    if (num2 != null && b(haVar, (ha) list2.get(num2.intValue()))) {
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
            int[] e = oye.e((Collection) arrayList.get(i8));
            iArr2[i8] = e;
            Arrays.sort(e);
        }
        boolean[] zArr2 = new boolean[size2];
        or4[][] or4VarArr3 = new or4[size2][];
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
                List list7 = ((ha) list2.get(iArr3[i11])).c;
                iArr = iArr2;
                for (int i12 = 0; i12 < list7.size(); i12++) {
                    if (!((wi9) list7.get(i12)).d.isEmpty()) {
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
                    or4VarArr = or4VarArr3;
                    or4VarArr2 = new or4[0];
                    break;
                }
                int i14 = iArr4[i13];
                ha haVar2 = (ha) list2.get(i14);
                List list8 = ((ha) list2.get(i14)).d;
                int[] iArr5 = iArr4;
                int i15 = 0;
                while (i15 < list8.size()) {
                    yg3 yg3Var = (yg3) list8.get(i15);
                    zArr = zArr2;
                    or4VarArr = or4VarArr3;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(yg3Var.a)) {
                        nr4 nr4Var = new nr4();
                        nr4Var.s = al7.n("application/cea-608");
                        nr4Var.a = ez6.p(new StringBuilder(), haVar2.a, ":cea608");
                        or4VarArr2 = u(yg3Var, T, new or4(nr4Var));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(yg3Var.a)) {
                        nr4 nr4Var2 = new nr4();
                        nr4Var2.s = al7.n("application/cea-708");
                        nr4Var2.a = ez6.p(new StringBuilder(), haVar2.a, ":cea708");
                        or4VarArr2 = u(yg3Var, U, new or4(nr4Var2));
                        break;
                    }
                    i15++;
                    or4VarArr3 = or4VarArr;
                    zArr2 = zArr;
                }
                i13++;
                iArr4 = iArr5;
            }
            or4VarArr[i9] = or4VarArr2;
            i10 += or4VarArr2.length;
            i9++;
            or4VarArr3 = or4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        or4[][] or4VarArr4 = or4VarArr3;
        int size3 = list.size() + i10 + size2;
        l9c[] l9cVarArr = new l9c[size3];
        g83[] g83VarArr = new g83[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((ha) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            or4[] or4VarArr5 = new or4[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                or4 or4Var = ((wi9) arrayList3.get(i19)).a;
                int i21 = i16;
                nr4 a = or4Var.a();
                a.W = wt3Var2.w(or4Var);
                or4VarArr5[i19] = new or4(a);
                i19++;
                size2 = i20;
                i16 = i21;
            }
            int i22 = size2;
            int i23 = i16;
            ha haVar3 = (ha) list2.get(iArr7[0]);
            long j2 = haVar3.a;
            String l = j2 != -1 ? Long.toString(j2) : to9.k(i17, "unset:");
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = or4VarArr4[i17].length != 0 ? i3 : -1;
            m(fj2Var2, or4VarArr5);
            List list9 = list2;
            l9cVarArr[i23] = new l9c(l, or4VarArr5);
            int i26 = i23;
            g83VarArr[i26] = new g83(haVar3.b, 0, iArr7, i23, i24, i25, or4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String o = xg4.o(l, ":emsg");
                nr4 nr4Var3 = new nr4();
                nr4Var3.a = o;
                nr4Var3.s = al7.n("application/x-emsg");
                nr4Var3.m = l;
                or4[] or4VarArr6 = new or4[z3];
                or4VarArr6[0] = new or4(nr4Var3);
                l9cVarArr[i24] = new l9c(o, or4VarArr6);
                g83 g83Var = new g83(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                g83VarArr[i24] = g83Var;
                i27 = -1;
            }
            if (i25 != i27) {
                or4[] or4VarArr7 = or4VarArr4[i17];
                m(fj2Var2, or4VarArr7);
                int i28 = 0;
                while (i28 < or4VarArr7.length) {
                    or4 or4Var2 = or4VarArr7[i28];
                    or4[] or4VarArr8 = or4VarArr4[i17];
                    nr4 a2 = or4Var2.a();
                    a2.m = l;
                    int i29 = i26;
                    or4VarArr8[i28] = new or4(a2);
                    g83VarArr[i25] = new g83(3, 1, iArr7, i29, -1, -1, -1, -1, or4Var2);
                    l9cVarArr[i25] = new l9c(l + ":cc:" + i28, or4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += or4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            fj2Var2 = fj2Var;
            wt3Var2 = wt3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            n74 n74Var = (n74) list.get(i30);
            nr4 nr4Var4 = new nr4();
            nr4Var4.a = n74Var.a();
            nr4Var4.s = al7.n("application/x-emsg");
            l9cVarArr[i16] = new l9c(n74Var.a() + ":" + i30, new or4(nr4Var4));
            g83VarArr[i16] = new g83(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new m9c(l9cVarArr), g83VarArr);
        this.s = (m9c) create.first;
        this.w = (g83[]) create.second;
        this.R = Long.MIN_VALUE;
    }

    public static boolean b(ha haVar, ha haVar2) {
        int i = haVar.b;
        List list = haVar.c;
        int i2 = haVar2.b;
        List list2 = haVar2.c;
        if (i == i2) {
            if (list.isEmpty() || list2.isEmpty()) {
                return true;
            }
            or4 or4Var = ((wi9) list.get(0)).a;
            or4 or4Var2 = ((wi9) list2.get(0)).a;
            int i3 = or4Var.f & (-16385);
            int i4 = or4Var2.f & (-16385);
            if (Objects.equals(or4Var.d, or4Var2.d) && i3 == i4) {
                return true;
            }
        }
        return false;
    }

    public static yg3 f(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            yg3 yg3Var = (yg3) list.get(i);
            if (str.equals(yg3Var.a)) {
                return yg3Var;
            }
        }
        return null;
    }

    public static void m(fj2 fj2Var, or4[] or4VarArr) {
        for (int i = 0; i < or4VarArr.length; i++) {
            or4 or4Var = or4VarArr[i];
            r41 r41Var = (r41) fj2Var.c;
            if (r41Var.b && ((grf) r41Var.c).j(or4Var)) {
                nr4 a = or4Var.a();
                String str = or4Var.l;
                a.s = al7.n("application/x-media3-cues");
                a.T = ((grf) r41Var.c).y(or4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(or4Var.t);
                sb.append(str != null ? " ".concat(str) : "");
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                or4Var = new or4(a);
            }
            or4VarArr[i] = or4Var;
        }
    }

    public static or4[] u(yg3 yg3Var, Pattern pattern, or4 or4Var) {
        String str = yg3Var.b;
        if (str == null) {
            return new or4[]{or4Var};
        }
        String str2 = dkc.a;
        String[] split = str.split(";", -1);
        or4[] or4VarArr = new or4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new or4[]{or4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            nr4 a = or4Var.a();
            a.a = or4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            or4VarArr[i] = new or4(a);
        }
        return or4VarArr;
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
    @Override // ly6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(j94[] j94VarArr, boolean[] zArr, c0a[] c0aVarArr, boolean[] zArr2, long j) {
        int i;
        boolean z;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        int i4;
        l9c l9cVar;
        int i5;
        zm8 zm8Var;
        int[] iArr3;
        long j2;
        ?? r13;
        boolean z2;
        boolean z3;
        j94[] j94VarArr2 = j94VarArr;
        int[] iArr4 = new int[j94VarArr2.length];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = -1;
            if (i7 >= j94VarArr2.length) {
                break;
            }
            j94 j94Var = j94VarArr2[i7];
            if (j94Var != null) {
                iArr4[i7] = this.s.b(j94Var.c());
            } else {
                iArr4[i7] = -1;
            }
            i7++;
        }
        for (int i8 = 0; i8 < j94VarArr2.length; i8++) {
            if (j94VarArr2[i8] == null || !zArr[i8]) {
                ?? r4 = c0aVarArr[i8];
                if (r4 instanceof qj2) {
                    ((qj2) r4).C(this);
                } else if (r4 instanceof pj2) {
                    pj2 pj2Var = (pj2) r4;
                    boolean[] zArr3 = pj2Var.e.d;
                    int i9 = pj2Var.c;
                    u4f.p(zArr3[i9]);
                    zArr3[i9] = false;
                }
                c0aVarArr[i8] = null;
            }
        }
        int i10 = 0;
        while (true) {
            z = true;
            if (i10 >= j94VarArr2.length) {
                break;
            }
            ?? r42 = c0aVarArr[i10];
            if ((r42 instanceof h54) || (r42 instanceof pj2)) {
                int i11 = i(iArr4, i10);
                if (i11 == -1) {
                    z3 = c0aVarArr[i10] instanceof h54;
                } else {
                    ?? r10 = c0aVarArr[i10];
                    z3 = (r10 instanceof pj2) && ((pj2) r10).a == c0aVarArr[i11];
                }
                if (!z3) {
                    ?? r43 = c0aVarArr[i10];
                    if (r43 instanceof pj2) {
                        pj2 pj2Var2 = (pj2) r43;
                        boolean[] zArr4 = pj2Var2.e.d;
                        int i12 = pj2Var2.c;
                        u4f.p(zArr4[i12]);
                        zArr4[i12] = false;
                    }
                    c0aVarArr[i10] = null;
                }
            }
            i10++;
        }
        int i13 = 0;
        while (i13 < j94VarArr2.length) {
            j94 j94Var2 = j94VarArr2[i13];
            if (j94Var2 == null) {
                iArr2 = iArr4;
                i2 = i6;
                i3 = i13;
            } else {
                ?? r12 = c0aVarArr[i13];
                if (r12 == null) {
                    zArr2[i13] = z;
                    g83 g83Var = this.w[iArr4[i13]];
                    byte b = g83Var.c;
                    if (b == 0) {
                        int i14 = g83Var.f;
                        ?? r29 = i14 != i ? z ? 1 : 0 : i6;
                        if (r29 != 0) {
                            l9cVar = this.s.a(i14);
                            i4 = z ? 1 : 0;
                        } else {
                            i4 = i6;
                            l9cVar = null;
                        }
                        vs5 p = ys5.p();
                        int i15 = i6;
                        if (g83Var.g != i) {
                            int i16 = i15;
                            z = z;
                            while (i16 < g83Var.h) {
                                g83[] g83VarArr = this.w;
                                boolean z4 = z == true ? 1 : 0;
                                or4 or4Var = g83VarArr[g83Var.g + i16].i;
                                if (or4Var != null) {
                                    p.c(or4Var);
                                }
                                i16++;
                                z = z4 ? 1 : 0;
                            }
                        }
                        int i17 = z;
                        ig9 f = p.f();
                        int i18 = i4 + f.d;
                        int i19 = i13;
                        or4[] or4VarArr = new or4[i18];
                        int[] iArr5 = new int[i18];
                        if (r29 != 0) {
                            or4VarArr[i15] = l9cVar.d[i15];
                            iArr5[i15] = 5;
                            i5 = i17;
                        } else {
                            i5 = i15;
                        }
                        vs5 p2 = ys5.p();
                        for (int i20 = i15; i20 < f.d; i20++) {
                            or4 or4Var2 = (or4) f.get(i20);
                            or4VarArr[i5] = or4Var2;
                            iArr5[i5] = 3;
                            p2.c(or4Var2);
                            i5++;
                        }
                        ig9 f2 = p2.f();
                        if (!this.L.d || r29 == 0) {
                            zm8Var = null;
                        } else {
                            an8 an8Var = this.y;
                            zm8Var = new zm8(an8Var, an8Var.a);
                        }
                        d83 d83Var = this.L;
                        int i21 = this.M;
                        int[] iArr6 = g83Var.a;
                        long d = d83Var.d(i21);
                        List list = d83Var.b(i21).c;
                        int i22 = i15;
                        while (true) {
                            if (i22 >= iArr6.length) {
                                iArr3 = iArr4;
                                j2 = -9223372036854775807L;
                                break;
                            }
                            List list2 = ((ha) list.get(iArr6[i22])).c;
                            iArr3 = iArr4;
                            for (int i23 = i15; i23 < list2.size(); i23++) {
                                n83 b2 = ((wi9) list2.get(i23)).b();
                                if (b2 != null && b2.V(d) != 0) {
                                    j2 = b2.e(b2.D(j, d));
                                    break;
                                }
                            }
                            i22++;
                            iArr4 = iArr3;
                        }
                        long j3 = j2;
                        if (this.O) {
                            d83 d83Var2 = this.L;
                            int i24 = this.M;
                            int[] iArr7 = g83Var.a;
                            List list3 = d83Var2.b(i24).c;
                            vs5 p3 = ys5.p();
                            int length = iArr7.length;
                            for (int i25 = i15; i25 < length; i25++) {
                                p3.d(((ha) list3.get(iArr7[i25])).c);
                            }
                            ig9 f3 = p3.f();
                            for (int i26 = i15; i26 < j94Var2.length(); i26++) {
                                or4 or4Var3 = ((wi9) f3.get(j94Var2.j(i26))).a;
                                if (!al7.a(or4Var3.t, or4Var3.l)) {
                                    r13 = i17;
                                    break;
                                }
                            }
                        }
                        r13 = i15;
                        fj2 fj2Var = this.b;
                        hf6 hf6Var = this.n;
                        d83 d83Var3 = this.L;
                        zfa zfaVar = this.f;
                        int i27 = this.M;
                        int[] iArr8 = g83Var.a;
                        int i28 = g83Var.b;
                        long j4 = this.h;
                        nac nacVar = this.c;
                        l93 createDataSource = ((j93) fj2Var.b).createDataSource();
                        if (nacVar != null) {
                            createDataSource.addTransferListener(nacVar);
                        }
                        i3 = i19;
                        zm8 zm8Var2 = zm8Var;
                        iArr2 = iArr3;
                        qj2 qj2Var = new qj2(g83Var.b, iArr5, or4VarArr, new tc3((r41) fj2Var.c, hf6Var, d83Var3, zfaVar, i27, iArr8, j94Var2, i28, createDataSource, j4, r29, f2, zm8Var), this, this.r, j, this.d, this.G, this.e, this.F, r13, j3, null);
                        long j5 = this.R;
                        if (qj2Var.S) {
                            long j6 = qj2Var.R;
                            if (j6 != Long.MIN_VALUE && (j5 == Long.MIN_VALUE || j5 > j6)) {
                                z2 = true;
                                qj2Var.R = j5;
                                qj2Var.y.K(j5);
                                for (a0a a0aVar : qj2Var.E) {
                                    a0aVar.K(j5);
                                }
                                i2 = 0;
                                if (z2) {
                                    qj2Var.S = false;
                                    qj2Var.f.q(qj2Var);
                                }
                                synchronized (this) {
                                    this.E.put(qj2Var, zm8Var2);
                                }
                                c0aVarArr[i3] = qj2Var;
                            }
                        }
                        z2 = false;
                        qj2Var.R = j5;
                        qj2Var.y.K(j5);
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
                            c0aVarArr[i3] = new m74((n74) this.N.get(g83Var.d), j94Var2.c().d[i2], this.L.d);
                        }
                    }
                } else {
                    iArr2 = iArr4;
                    i2 = i6;
                    i3 = i13;
                    if (r12 instanceof qj2) {
                        ((qj2) r12).e.i = j94Var2;
                    }
                }
            }
            i13 = i3 + 1;
            j94VarArr2 = j94VarArr;
            i6 = i2;
            iArr4 = iArr2;
            i = -1;
            z = true;
        }
        int[] iArr9 = iArr4;
        ?? r1 = i6;
        int i29 = r1;
        while (i29 < j94VarArr.length) {
            if (c0aVarArr[i29] != null || j94VarArr[i29] == null) {
                iArr = iArr9;
            } else {
                iArr = iArr9;
                g83 g83Var2 = this.w[iArr[i29]];
                if (g83Var2.c != 1) {
                    continue;
                } else {
                    int i30 = i(iArr, i29);
                    if (i30 != -1) {
                        qj2 qj2Var2 = (qj2) c0aVarArr[i30];
                        int i31 = g83Var2.b;
                        boolean[] zArr5 = qj2Var2.d;
                        a0a[] a0aVarArr = qj2Var2.E;
                        for (int i32 = r1; i32 < a0aVarArr.length; i32++) {
                            if (qj2Var2.b[i32] == i31) {
                                u4f.p(!zArr5[i32]);
                                zArr5[i32] = true;
                                a0aVarArr[i32].J(j, true);
                                c0aVarArr[i29] = new pj2(qj2Var2, qj2Var2, a0aVarArr[i32], i32);
                            }
                        }
                        fpb.b();
                        return 0L;
                    }
                    c0aVarArr[i29] = new h54();
                }
            }
            i29++;
            iArr9 = iArr;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length2 = c0aVarArr.length;
        for (int i33 = r1; i33 < length2; i33++) {
            ?? r9 = c0aVarArr[i33];
            if (r9 instanceof qj2) {
                qj2 qj2Var3 = (qj2) r9;
                if (this.P) {
                    qj2Var3.P = true;
                }
                arrayList.add(qj2Var3);
            } else if (r9 instanceof m74) {
                arrayList2.add((m74) r9);
            }
        }
        qj2[] qj2VarArr = new qj2[arrayList.size()];
        this.I = qj2VarArr;
        arrayList.toArray(qj2VarArr);
        m74[] m74VarArr = new m74[arrayList2.size()];
        this.J = m74VarArr;
        arrayList2.toArray(m74VarArr);
        ol7 ol7Var = this.x;
        AbstractList b3 = e1f.b(arrayList, new t41((byte) 4));
        ol7Var.getClass();
        this.K = new et2(arrayList, b3);
        if (this.O) {
            this.O = r1;
            this.Q = j;
            if (!this.P) {
                qj2[] qj2VarArr2 = this.I;
                int length3 = qj2VarArr2.length;
                int i34 = r1;
                while (true) {
                    if (i34 >= length3) {
                        break;
                    }
                    if (qj2VarArr2[i34].z()) {
                        this.S = true;
                        qj2[] qj2VarArr3 = this.I;
                        int length4 = qj2VarArr3.length;
                        for (int i35 = r1; i35 < length4; i35++) {
                            qj2VarArr3[i35].Q = true;
                        }
                    } else {
                        i34++;
                    }
                }
            }
        }
        return j;
    }

    @Override // ly6
    public final void d() {
        this.P = true;
    }

    @Override // nfa
    public final boolean e() {
        return this.K.e();
    }

    @Override // nfa
    public final long g() {
        return this.K.g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
    
        if (r3 < (((r9.S() + r7) + r10) - 1)) goto L18;
     */
    @Override // ly6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long h(long j, d6a d6aVar) {
        long j2;
        long j3 = j;
        qj2[] qj2VarArr = this.I;
        int length = qj2VarArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            qj2 qj2Var = qj2VarArr[i2];
            if (qj2Var.a == 2) {
                rc3[] rc3VarArr = qj2Var.e.h;
                int length2 = rc3VarArr.length;
                while (i < length2) {
                    rc3 rc3Var = rc3VarArr[i];
                    n83 n83Var = rc3Var.d;
                    long j4 = rc3Var.f;
                    n83 n83Var2 = rc3Var.d;
                    if (n83Var != null) {
                        long c = rc3Var.c();
                        if (c != 0) {
                            n83Var2.getClass();
                            long D = n83Var2.D(j3, rc3Var.e) + j4;
                            long e = rc3Var.e(D);
                            if (e < j3) {
                                if (c != -1) {
                                    n83Var2.getClass();
                                }
                                j2 = rc3Var.e(D + 1);
                                return d6aVar.a(j3, e, j2);
                            }
                            j2 = e;
                            return d6aVar.a(j3, e, j2);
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
            g83[] g83VarArr = this.w;
            int i3 = g83VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && g83VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    @Override // ly6
    public final void j() {
        this.n.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3, types: [int] */
    /* JADX WARN: Type inference failed for: r5v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    @Override // ly6
    public final long k(long j) {
        int i;
        sh0 sh0Var;
        boolean J;
        int i2;
        boolean z;
        sh0 sh0Var2;
        qj2[] qj2VarArr = this.I;
        int length = qj2VarArr.length;
        boolean z2 = false;
        int i3 = 0;
        while (i3 < length) {
            qj2 qj2Var = qj2VarArr[i3];
            a0a[] a0aVarArr = qj2Var.E;
            a0a a0aVar = qj2Var.y;
            f27 f27Var = qj2Var.r;
            ?? r14 = qj2Var.w;
            qj2Var.K = j;
            qj2Var.N = z2;
            qj2Var.O = z2;
            if (qj2Var.y()) {
                qj2Var.J = j;
                z = z2;
                i = i3;
            } else {
                ?? r15 = z2;
                while (true) {
                    if (r15 >= r14.size()) {
                        i = i3;
                        break;
                    }
                    sh0Var = (sh0) r14.get(r15);
                    long j2 = sh0Var.h;
                    i = i3;
                    if (j2 == j && sh0Var.w == -9223372036854775807L) {
                        break;
                    }
                    if (j2 > j) {
                        break;
                    }
                    r15++;
                    i3 = i;
                }
                sh0Var = null;
                if (sh0Var != null) {
                    J = a0aVar.I(sh0Var.e(0));
                } else {
                    long g = qj2Var.g();
                    J = a0aVar.J(j, g == Long.MIN_VALUE || j < g);
                }
                if (!J || (sh0Var2 = qj2Var.M) == null) {
                    i2 = 0;
                } else {
                    i2 = 0;
                    if (sh0Var2.e(0) <= a0aVar.v()) {
                        J = false;
                    }
                }
                if (J) {
                    qj2Var.L = qj2Var.B(a0aVar.v(), i2);
                    for (a0a a0aVar2 : a0aVarArr) {
                        a0aVar2.J(j, true);
                    }
                } else {
                    qj2Var.J = j;
                    qj2Var.S = false;
                    r14.clear();
                    qj2Var.L = 0;
                    if (f27Var.Z()) {
                        a0aVar.l();
                        for (a0a a0aVar3 : a0aVarArr) {
                            a0aVar3.l();
                        }
                        f27Var.t();
                    } else {
                        f27Var.d = null;
                        z = false;
                        a0aVar.G(false);
                        for (a0a a0aVar4 : qj2Var.E) {
                            a0aVar4.G(false);
                        }
                    }
                }
                z = false;
            }
            i3 = i + 1;
            z2 = z;
        }
        m74[] m74VarArr = this.J;
        int length2 = m74VarArr.length;
        for (?? r5 = z2; r5 < length2; r5++) {
            m74 m74Var = m74VarArr[r5];
            int b = dkc.b(m74Var.c, j, true);
            m74Var.h = b;
            m74Var.n = (m74Var.d && b == m74Var.c.length) ? j : -9223372036854775807L;
        }
        return j;
    }

    @Override // ly6
    public final void l(long j) {
        for (qj2 qj2Var : this.I) {
            a0a a0aVar = qj2Var.y;
            if (!qj2Var.y()) {
                int i = a0aVar.q;
                a0aVar.k(j, true);
                int i2 = a0aVar.q;
                if (i2 > i) {
                    long r = a0aVar.r();
                    int i3 = 0;
                    while (true) {
                        a0a[] a0aVarArr = qj2Var.E;
                        if (i3 >= a0aVarArr.length) {
                            break;
                        }
                        a0aVarArr[i3].k(r, qj2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(qj2Var.B(i2, 0), qj2Var.L);
                if (min > 0) {
                    dkc.Y(0, min, qj2Var.w);
                    qj2Var.L -= min;
                }
            }
        }
    }

    @Override // ly6
    public final long n() {
        if (!this.S) {
            return -9223372036854775807L;
        }
        boolean z = false;
        for (qj2 qj2Var : this.I) {
            qj2Var.getClass();
            try {
                boolean z2 = qj2Var.O;
                qj2Var.O = false;
                z |= z2;
            } catch (Throwable th) {
                qj2Var.O = false;
                throw th;
            }
        }
        qj2[] qj2VarArr = this.I;
        int length = qj2VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                this.S = false;
                for (qj2 qj2Var2 : this.I) {
                    qj2Var2.Q = false;
                }
            } else {
                if (qj2VarArr[i].z()) {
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

    @Override // ly6
    public final void o(ky6 ky6Var, long j) {
        this.H = ky6Var;
        ky6Var.a(this);
    }

    @Override // ly6
    public final m9c p() {
        return this.s;
    }

    @Override // mfa
    public final void q(nfa nfaVar) {
        this.H.q(this);
    }

    @Override // nfa
    public final boolean r(nf6 nf6Var) {
        return this.K.r(nf6Var);
    }

    @Override // nfa
    public final long s() {
        return this.K.s();
    }

    @Override // nfa
    public final void t(long j) {
        int i;
        qj2[] qj2VarArr = this.I;
        int length = qj2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            qj2 qj2Var = qj2VarArr[i2];
            if (!qj2Var.r.Z()) {
                long d = this.L.d(this.M);
                a0a a0aVar = qj2Var.y;
                u4f.p(!qj2Var.r.Z());
                if (!qj2Var.y() && d != -9223372036854775807L && !qj2Var.w.isEmpty()) {
                    sh0 v = qj2Var.v();
                    long j2 = v.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = v.n;
                    }
                    if (j2 > d) {
                        long s = a0aVar.s();
                        if (s > d) {
                            a0aVar.m(Math.max(d, a0aVar.t() + 1));
                            a0a[] a0aVarArr = qj2Var.E;
                            int length2 = a0aVarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                a0a a0aVar2 = a0aVarArr[i3];
                                a0aVar2.m(Math.max(d, a0aVar2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            qj2Var.h.C(d, qj2Var.a, s);
                            i2 = i + 1;
                        }
                    }
                }
            }
            i = i2;
            i2 = i + 1;
        }
        this.K.t(j);
    }
}
