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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class m83 implements qz6, hga {
    public static final Pattern T = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern U = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final jq F;
    public final xt3 G;
    public pz6 H;
    public jt2 K;
    public i83 L;
    public int M;
    public List N;
    public boolean P;
    public long Q;
    public final long R;
    public boolean S;
    public final int a;
    public final jj2 b;
    public final hbc c;
    public final au3 d;
    public final egf e;
    public final uga f;
    public final long h;
    public final mg6 n;
    public final j37 r;
    public final gac s;
    public final l83[] w;
    public final um7 x;
    public final ho8 y;
    public boolean O = true;
    public uj2[] I = new uj2[0];
    public q74[] J = new q74[0];
    public final IdentityHashMap E = new IdentityHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public m83(int i, i83 i83Var, uga ugaVar, int i2, jj2 jj2Var, hbc hbcVar, au3 au3Var, xt3 xt3Var, egf egfVar, jq jqVar, long j, mg6 mg6Var, j37 j37Var, um7 um7Var, oo6 oo6Var, jo8 jo8Var) {
        int i3;
        int[][] iArr;
        boolean[] zArr;
        ur4[][] ur4VarArr;
        ur4[] ur4VarArr2;
        dh3 f;
        Integer num;
        jj2 jj2Var2 = jj2Var;
        au3 au3Var2 = au3Var;
        this.a = i;
        this.L = i83Var;
        this.f = ugaVar;
        this.M = i2;
        this.b = jj2Var2;
        this.c = hbcVar;
        this.d = au3Var2;
        this.G = xt3Var;
        this.e = egfVar;
        this.F = jqVar;
        this.h = j;
        this.n = mg6Var;
        this.r = j37Var;
        this.x = um7Var;
        boolean z = true;
        this.y = new ho8(i83Var, oo6Var, j37Var);
        int i4 = 0;
        um7Var.getClass();
        au5 au5Var = cu5.b;
        mh9 mh9Var = mh9.e;
        this.K = new jt2(mh9Var, mh9Var);
        pe8 b = i83Var.b(i2);
        List list = b.d;
        this.N = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(j2f.a(size));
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
            dh3 f2 = f("http://dashif.org/guidelines/trickmode", list3);
            f2 = f2 == null ? f("http://dashif.org/guidelines/trickmode", list4) : f2;
            int intValue = (f2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(f2.b)))) == null || !b(haVar, (ha) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (f = f("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = f.b;
                String str2 = wkc.a;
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
            int[] e = jze.e((Collection) arrayList.get(i8));
            iArr2[i8] = e;
            Arrays.sort(e);
        }
        boolean[] zArr2 = new boolean[size2];
        ur4[][] ur4VarArr3 = new ur4[size2][];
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
                    if (!((ak9) list7.get(i12)).d.isEmpty()) {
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
                    ur4VarArr = ur4VarArr3;
                    ur4VarArr2 = new ur4[0];
                    break;
                }
                int i14 = iArr4[i13];
                ha haVar2 = (ha) list2.get(i14);
                List list8 = ((ha) list2.get(i14)).d;
                int[] iArr5 = iArr4;
                int i15 = 0;
                while (i15 < list8.size()) {
                    dh3 dh3Var = (dh3) list8.get(i15);
                    zArr = zArr2;
                    ur4VarArr = ur4VarArr3;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(dh3Var.a)) {
                        tr4 tr4Var = new tr4();
                        tr4Var.s = gm7.n("application/cea-608");
                        tr4Var.a = j07.p(new StringBuilder(), haVar2.a, ":cea608");
                        ur4VarArr2 = n(dh3Var, T, new ur4(tr4Var));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(dh3Var.a)) {
                        tr4 tr4Var2 = new tr4();
                        tr4Var2.s = gm7.n("application/cea-708");
                        tr4Var2.a = j07.p(new StringBuilder(), haVar2.a, ":cea708");
                        ur4VarArr2 = n(dh3Var, U, new ur4(tr4Var2));
                        break;
                    }
                    i15++;
                    ur4VarArr3 = ur4VarArr;
                    zArr2 = zArr;
                }
                i13++;
                iArr4 = iArr5;
            }
            ur4VarArr[i9] = ur4VarArr2;
            i10 += ur4VarArr2.length;
            i9++;
            ur4VarArr3 = ur4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        ur4[][] ur4VarArr4 = ur4VarArr3;
        int size3 = list.size() + i10 + size2;
        fac[] facVarArr = new fac[size3];
        l83[] l83VarArr = new l83[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((ha) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            ur4[] ur4VarArr5 = new ur4[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                ur4 ur4Var = ((ak9) arrayList3.get(i19)).a;
                int i21 = i16;
                tr4 a = ur4Var.a();
                a.W = au3Var2.x(ur4Var);
                ur4VarArr5[i19] = new ur4(a);
                i19++;
                size2 = i20;
                i16 = i21;
            }
            int i22 = size2;
            int i23 = i16;
            ha haVar3 = (ha) list2.get(iArr7[0]);
            long j2 = haVar3.a;
            String l = j2 != -1 ? Long.toString(j2) : op9.k(i17, "unset:");
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = ur4VarArr4[i17].length != 0 ? i3 : -1;
            j(jj2Var2, ur4VarArr5);
            List list9 = list2;
            facVarArr[i23] = new fac(l, ur4VarArr5);
            int i26 = i23;
            l83VarArr[i26] = new l83(haVar3.b, 0, iArr7, i23, i24, i25, ur4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String o = bh4.o(l, ":emsg");
                tr4 tr4Var3 = new tr4();
                tr4Var3.a = o;
                tr4Var3.s = gm7.n("application/x-emsg");
                tr4Var3.m = l;
                ur4[] ur4VarArr6 = new ur4[z3];
                ur4VarArr6[0] = new ur4(tr4Var3);
                facVarArr[i24] = new fac(o, ur4VarArr6);
                l83 l83Var = new l83(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                l83VarArr[i24] = l83Var;
                i27 = -1;
            }
            if (i25 != i27) {
                ur4[] ur4VarArr7 = ur4VarArr4[i17];
                j(jj2Var2, ur4VarArr7);
                int i28 = 0;
                while (i28 < ur4VarArr7.length) {
                    ur4 ur4Var2 = ur4VarArr7[i28];
                    ur4[] ur4VarArr8 = ur4VarArr4[i17];
                    tr4 a2 = ur4Var2.a();
                    a2.m = l;
                    int i29 = i26;
                    ur4VarArr8[i28] = new ur4(a2);
                    l83VarArr[i25] = new l83(3, 1, iArr7, i29, -1, -1, -1, -1, ur4Var2);
                    facVarArr[i25] = new fac(l + ":cc:" + i28, ur4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += ur4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            jj2Var2 = jj2Var;
            au3Var2 = au3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            r74 r74Var = (r74) list.get(i30);
            tr4 tr4Var4 = new tr4();
            tr4Var4.a = r74Var.a();
            tr4Var4.s = gm7.n("application/x-emsg");
            facVarArr[i16] = new fac(r74Var.a() + ":" + i30, new ur4(tr4Var4));
            l83VarArr[i16] = new l83(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new gac(facVarArr), l83VarArr);
        this.s = (gac) create.first;
        this.w = (l83[]) create.second;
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
            ur4 ur4Var = ((ak9) list.get(0)).a;
            ur4 ur4Var2 = ((ak9) list2.get(0)).a;
            int i3 = ur4Var.f & (-16385);
            int i4 = ur4Var2.f & (-16385);
            if (Objects.equals(ur4Var.d, ur4Var2.d) && i3 == i4) {
                return true;
            }
        }
        return false;
    }

    public static dh3 f(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            dh3 dh3Var = (dh3) list.get(i);
            if (str.equals(dh3Var.a)) {
                return dh3Var;
            }
        }
        return null;
    }

    public static void j(jj2 jj2Var, ur4[] ur4VarArr) {
        for (int i = 0; i < ur4VarArr.length; i++) {
            ur4 ur4Var = ur4VarArr[i];
            w41 w41Var = (w41) jj2Var.c;
            if (w41Var.b && ((zrf) w41Var.c).j(ur4Var)) {
                tr4 a = ur4Var.a();
                String str = ur4Var.l;
                a.s = gm7.n("application/x-media3-cues");
                a.T = ((zrf) w41Var.c).A(ur4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(ur4Var.t);
                sb.append(str != null ? " ".concat(str) : "");
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                ur4Var = new ur4(a);
            }
            ur4VarArr[i] = ur4Var;
        }
    }

    public static ur4[] n(dh3 dh3Var, Pattern pattern, ur4 ur4Var) {
        String str = dh3Var.b;
        if (str == null) {
            return new ur4[]{ur4Var};
        }
        String str2 = wkc.a;
        String[] split = str.split(";", -1);
        ur4[] ur4VarArr = new ur4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new ur4[]{ur4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            tr4 a = ur4Var.a();
            a.a = ur4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            ur4VarArr[i] = new ur4(a);
        }
        return ur4VarArr;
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
    @Override // qz6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(n94[] n94VarArr, boolean[] zArr, x0a[] x0aVarArr, boolean[] zArr2, long j) {
        int i;
        boolean z;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        int i4;
        fac facVar;
        int i5;
        go8 go8Var;
        int[] iArr3;
        long j2;
        ?? r13;
        boolean z2;
        boolean z3;
        n94[] n94VarArr2 = n94VarArr;
        int[] iArr4 = new int[n94VarArr2.length];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = -1;
            if (i7 >= n94VarArr2.length) {
                break;
            }
            n94 n94Var = n94VarArr2[i7];
            if (n94Var != null) {
                iArr4[i7] = this.s.b(n94Var.c());
            } else {
                iArr4[i7] = -1;
            }
            i7++;
        }
        for (int i8 = 0; i8 < n94VarArr2.length; i8++) {
            if (n94VarArr2[i8] == null || !zArr[i8]) {
                ?? r4 = x0aVarArr[i8];
                if (r4 instanceof uj2) {
                    ((uj2) r4).C(this);
                } else if (r4 instanceof tj2) {
                    tj2 tj2Var = (tj2) r4;
                    boolean[] zArr3 = tj2Var.e.d;
                    int i9 = tj2Var.c;
                    p5f.p(zArr3[i9]);
                    zArr3[i9] = false;
                }
                x0aVarArr[i8] = null;
            }
        }
        int i10 = 0;
        while (true) {
            z = true;
            if (i10 >= n94VarArr2.length) {
                break;
            }
            ?? r42 = x0aVarArr[i10];
            if ((r42 instanceof l54) || (r42 instanceof tj2)) {
                int h = h(iArr4, i10);
                if (h == -1) {
                    z3 = x0aVarArr[i10] instanceof l54;
                } else {
                    ?? r10 = x0aVarArr[i10];
                    z3 = (r10 instanceof tj2) && ((tj2) r10).a == x0aVarArr[h];
                }
                if (!z3) {
                    ?? r43 = x0aVarArr[i10];
                    if (r43 instanceof tj2) {
                        tj2 tj2Var2 = (tj2) r43;
                        boolean[] zArr4 = tj2Var2.e.d;
                        int i11 = tj2Var2.c;
                        p5f.p(zArr4[i11]);
                        zArr4[i11] = false;
                    }
                    x0aVarArr[i10] = null;
                }
            }
            i10++;
        }
        int i12 = 0;
        while (i12 < n94VarArr2.length) {
            n94 n94Var2 = n94VarArr2[i12];
            if (n94Var2 == null) {
                iArr2 = iArr4;
                i2 = i6;
                i3 = i12;
            } else {
                ?? r12 = x0aVarArr[i12];
                if (r12 == null) {
                    zArr2[i12] = z;
                    l83 l83Var = this.w[iArr4[i12]];
                    byte b = l83Var.c;
                    if (b == 0) {
                        int i13 = l83Var.f;
                        ?? r29 = i13 != i ? z ? 1 : 0 : i6;
                        if (r29 != 0) {
                            facVar = this.s.a(i13);
                            i4 = z ? 1 : 0;
                        } else {
                            i4 = i6;
                            facVar = null;
                        }
                        zt5 p = cu5.p();
                        int i14 = i6;
                        if (l83Var.g != i) {
                            int i15 = i14;
                            z = z;
                            while (i15 < l83Var.h) {
                                l83[] l83VarArr = this.w;
                                boolean z4 = z == true ? 1 : 0;
                                ur4 ur4Var = l83VarArr[l83Var.g + i15].i;
                                if (ur4Var != null) {
                                    p.c(ur4Var);
                                }
                                i15++;
                                z = z4 ? 1 : 0;
                            }
                        }
                        int i16 = z;
                        mh9 f = p.f();
                        int i17 = i4 + f.d;
                        int i18 = i12;
                        ur4[] ur4VarArr = new ur4[i17];
                        int[] iArr5 = new int[i17];
                        if (r29 != 0) {
                            ur4VarArr[i14] = facVar.d[i14];
                            iArr5[i14] = 5;
                            i5 = i16;
                        } else {
                            i5 = i14;
                        }
                        zt5 p2 = cu5.p();
                        for (int i19 = i14; i19 < f.d; i19++) {
                            ur4 ur4Var2 = (ur4) f.get(i19);
                            ur4VarArr[i5] = ur4Var2;
                            iArr5[i5] = 3;
                            p2.c(ur4Var2);
                            i5++;
                        }
                        mh9 f2 = p2.f();
                        if (!this.L.d || r29 == 0) {
                            go8Var = null;
                        } else {
                            ho8 ho8Var = this.y;
                            go8Var = new go8(ho8Var, ho8Var.a);
                        }
                        i83 i83Var = this.L;
                        int i20 = this.M;
                        int[] iArr6 = l83Var.a;
                        long d = i83Var.d(i20);
                        List list = i83Var.b(i20).c;
                        int i21 = i14;
                        while (true) {
                            if (i21 >= iArr6.length) {
                                iArr3 = iArr4;
                                j2 = -9223372036854775807L;
                                break;
                            }
                            List list2 = ((ha) list.get(iArr6[i21])).c;
                            iArr3 = iArr4;
                            for (int i22 = i14; i22 < list2.size(); i22++) {
                                s83 b2 = ((ak9) list2.get(i22)).b();
                                if (b2 != null && b2.X(d) != 0) {
                                    j2 = b2.e(b2.I(j, d));
                                    break;
                                }
                            }
                            i21++;
                            iArr4 = iArr3;
                        }
                        long j3 = j2;
                        if (this.O) {
                            i83 i83Var2 = this.L;
                            int i23 = this.M;
                            int[] iArr7 = l83Var.a;
                            List list3 = i83Var2.b(i23).c;
                            zt5 p3 = cu5.p();
                            int length = iArr7.length;
                            for (int i24 = i14; i24 < length; i24++) {
                                p3.d(((ha) list3.get(iArr7[i24])).c);
                            }
                            mh9 f3 = p3.f();
                            for (int i25 = i14; i25 < n94Var2.length(); i25++) {
                                ur4 ur4Var3 = ((ak9) f3.get(n94Var2.j(i25))).a;
                                if (!gm7.a(ur4Var3.t, ur4Var3.l)) {
                                    r13 = i16;
                                    break;
                                }
                            }
                        }
                        r13 = i14;
                        jj2 jj2Var = this.b;
                        mg6 mg6Var = this.n;
                        i83 i83Var3 = this.L;
                        uga ugaVar = this.f;
                        int i26 = this.M;
                        int[] iArr8 = l83Var.a;
                        int i27 = l83Var.b;
                        long j4 = this.h;
                        hbc hbcVar = this.c;
                        q93 createDataSource = ((o93) jj2Var.b).createDataSource();
                        if (hbcVar != null) {
                            createDataSource.addTransferListener(hbcVar);
                        }
                        i3 = i18;
                        go8 go8Var2 = go8Var;
                        iArr2 = iArr3;
                        uj2 uj2Var = new uj2(l83Var.b, iArr5, ur4VarArr, new yc3((w41) jj2Var.c, mg6Var, i83Var3, ugaVar, i26, iArr8, n94Var2, i27, createDataSource, j4, r29, f2, go8Var), this, this.r, j, this.d, this.G, this.e, this.F, r13, j3, null);
                        long j5 = this.R;
                        if (uj2Var.S) {
                            long j6 = uj2Var.R;
                            if (j6 != Long.MIN_VALUE && (j5 == Long.MIN_VALUE || j5 > j6)) {
                                z2 = true;
                                uj2Var.R = j5;
                                uj2Var.y.K(j5);
                                for (v0a v0aVar : uj2Var.E) {
                                    v0aVar.K(j5);
                                }
                                i2 = 0;
                                if (z2) {
                                    uj2Var.S = false;
                                    uj2Var.f.o(uj2Var);
                                }
                                synchronized (this) {
                                    this.E.put(uj2Var, go8Var2);
                                }
                                x0aVarArr[i3] = uj2Var;
                            }
                        }
                        z2 = false;
                        uj2Var.R = j5;
                        uj2Var.y.K(j5);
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
                        i3 = i12;
                        if (b == 2) {
                            x0aVarArr[i3] = new q74((r74) this.N.get(l83Var.d), n94Var2.c().d[i2], this.L.d);
                        }
                    }
                } else {
                    iArr2 = iArr4;
                    i2 = i6;
                    i3 = i12;
                    if (r12 instanceof uj2) {
                        ((uj2) r12).e.i = n94Var2;
                    }
                }
            }
            i12 = i3 + 1;
            n94VarArr2 = n94VarArr;
            i6 = i2;
            iArr4 = iArr2;
            i = -1;
            z = true;
        }
        int[] iArr9 = iArr4;
        ?? r1 = i6;
        int i28 = r1;
        while (i28 < n94VarArr.length) {
            if (x0aVarArr[i28] != null || n94VarArr[i28] == null) {
                iArr = iArr9;
            } else {
                iArr = iArr9;
                l83 l83Var2 = this.w[iArr[i28]];
                if (l83Var2.c != 1) {
                    continue;
                } else {
                    int h2 = h(iArr, i28);
                    if (h2 != -1) {
                        uj2 uj2Var2 = (uj2) x0aVarArr[h2];
                        int i29 = l83Var2.b;
                        boolean[] zArr5 = uj2Var2.d;
                        v0a[] v0aVarArr = uj2Var2.E;
                        for (int i30 = r1; i30 < v0aVarArr.length; i30++) {
                            if (uj2Var2.b[i30] == i29) {
                                p5f.p(!zArr5[i30]);
                                zArr5[i30] = true;
                                v0aVarArr[i30].J(j, true);
                                x0aVarArr[i28] = new tj2(uj2Var2, uj2Var2, v0aVarArr[i30], i30);
                            }
                        }
                        bqb.b();
                        return 0L;
                    }
                    x0aVarArr[i28] = new l54();
                }
            }
            i28++;
            iArr9 = iArr;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length2 = x0aVarArr.length;
        for (int i31 = r1; i31 < length2; i31++) {
            ?? r9 = x0aVarArr[i31];
            if (r9 instanceof uj2) {
                uj2 uj2Var3 = (uj2) r9;
                if (this.P) {
                    uj2Var3.P = true;
                }
                arrayList.add(uj2Var3);
            } else if (r9 instanceof q74) {
                arrayList2.add((q74) r9);
            }
        }
        uj2[] uj2VarArr = new uj2[arrayList.size()];
        this.I = uj2VarArr;
        arrayList.toArray(uj2VarArr);
        q74[] q74VarArr = new q74[arrayList2.size()];
        this.J = q74VarArr;
        arrayList2.toArray(q74VarArr);
        um7 um7Var = this.x;
        AbstractList b3 = z1f.b(arrayList, new y41((byte) 4));
        um7Var.getClass();
        this.K = new jt2(arrayList, b3);
        if (this.O) {
            this.O = r1;
            this.Q = j;
            if (!this.P) {
                uj2[] uj2VarArr2 = this.I;
                int length3 = uj2VarArr2.length;
                int i32 = r1;
                while (true) {
                    if (i32 >= length3) {
                        break;
                    }
                    if (uj2VarArr2[i32].z()) {
                        this.S = true;
                        uj2[] uj2VarArr3 = this.I;
                        int length4 = uj2VarArr3.length;
                        for (int i33 = r1; i33 < length4; i33++) {
                            uj2VarArr3[i33].Q = true;
                        }
                    } else {
                        i32++;
                    }
                }
            }
        }
        return j;
    }

    @Override // qz6
    public final void d() {
        this.P = true;
    }

    @Override // iga
    public final boolean e() {
        return this.K.e();
    }

    @Override // iga
    public final long g() {
        return this.K.g();
    }

    public final int h(int[] iArr, int i) {
        int i2 = iArr[i];
        if (i2 != -1) {
            l83[] l83VarArr = this.w;
            int i3 = l83VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && l83VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
    
        if (r3 < (((r9.U() + r7) + r10) - 1)) goto L18;
     */
    @Override // qz6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long i(long j, x6a x6aVar) {
        long j2;
        long j3 = j;
        uj2[] uj2VarArr = this.I;
        int length = uj2VarArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            uj2 uj2Var = uj2VarArr[i2];
            if (uj2Var.a == 2) {
                wc3[] wc3VarArr = uj2Var.e.h;
                int length2 = wc3VarArr.length;
                while (i < length2) {
                    wc3 wc3Var = wc3VarArr[i];
                    s83 s83Var = wc3Var.d;
                    long j4 = wc3Var.f;
                    s83 s83Var2 = wc3Var.d;
                    if (s83Var != null) {
                        long c = wc3Var.c();
                        if (c != 0) {
                            s83Var2.getClass();
                            long I = s83Var2.I(j3, wc3Var.e) + j4;
                            long e = wc3Var.e(I);
                            if (e < j3) {
                                if (c != -1) {
                                    s83Var2.getClass();
                                }
                                j2 = wc3Var.e(I + 1);
                                return x6aVar.a(j3, e, j2);
                            }
                            j2 = e;
                            return x6aVar.a(j3, e, j2);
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

    @Override // qz6
    public final void k() {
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
    @Override // qz6
    public final long l(long j) {
        int i;
        yh0 yh0Var;
        boolean J;
        int i2;
        boolean z;
        yh0 yh0Var2;
        uj2[] uj2VarArr = this.I;
        int length = uj2VarArr.length;
        boolean z2 = false;
        int i3 = 0;
        while (i3 < length) {
            uj2 uj2Var = uj2VarArr[i3];
            v0a[] v0aVarArr = uj2Var.E;
            v0a v0aVar = uj2Var.y;
            j37 j37Var = uj2Var.r;
            ?? r14 = uj2Var.w;
            uj2Var.K = j;
            uj2Var.N = z2;
            uj2Var.O = z2;
            if (uj2Var.y()) {
                uj2Var.J = j;
                z = z2;
                i = i3;
            } else {
                ?? r15 = z2;
                while (true) {
                    if (r15 >= r14.size()) {
                        i = i3;
                        break;
                    }
                    yh0Var = (yh0) r14.get(r15);
                    long j2 = yh0Var.h;
                    i = i3;
                    if (j2 == j && yh0Var.w == -9223372036854775807L) {
                        break;
                    }
                    if (j2 > j) {
                        break;
                    }
                    r15++;
                    i3 = i;
                }
                yh0Var = null;
                if (yh0Var != null) {
                    J = v0aVar.I(yh0Var.e(0));
                } else {
                    long g = uj2Var.g();
                    J = v0aVar.J(j, g == Long.MIN_VALUE || j < g);
                }
                if (!J || (yh0Var2 = uj2Var.M) == null) {
                    i2 = 0;
                } else {
                    i2 = 0;
                    if (yh0Var2.e(0) <= v0aVar.v()) {
                        J = false;
                    }
                }
                if (J) {
                    uj2Var.L = uj2Var.B(v0aVar.v(), i2);
                    for (v0a v0aVar2 : v0aVarArr) {
                        v0aVar2.J(j, true);
                    }
                } else {
                    uj2Var.J = j;
                    uj2Var.S = false;
                    r14.clear();
                    uj2Var.L = 0;
                    if (j37Var.c0()) {
                        v0aVar.l();
                        for (v0a v0aVar3 : v0aVarArr) {
                            v0aVar3.l();
                        }
                        j37Var.u();
                    } else {
                        j37Var.d = null;
                        z = false;
                        v0aVar.G(false);
                        for (v0a v0aVar4 : uj2Var.E) {
                            v0aVar4.G(false);
                        }
                    }
                }
                z = false;
            }
            i3 = i + 1;
            z2 = z;
        }
        q74[] q74VarArr = this.J;
        int length2 = q74VarArr.length;
        for (?? r5 = z2; r5 < length2; r5++) {
            q74 q74Var = q74VarArr[r5];
            int b = wkc.b(q74Var.c, j, true);
            q74Var.h = b;
            q74Var.n = (q74Var.d && b == q74Var.c.length) ? j : -9223372036854775807L;
        }
        return j;
    }

    @Override // qz6
    public final void m(long j) {
        for (uj2 uj2Var : this.I) {
            v0a v0aVar = uj2Var.y;
            if (!uj2Var.y()) {
                int i = v0aVar.q;
                v0aVar.k(j, true);
                int i2 = v0aVar.q;
                if (i2 > i) {
                    long r = v0aVar.r();
                    int i3 = 0;
                    while (true) {
                        v0a[] v0aVarArr = uj2Var.E;
                        if (i3 >= v0aVarArr.length) {
                            break;
                        }
                        v0aVarArr[i3].k(r, uj2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(uj2Var.B(i2, 0), uj2Var.L);
                if (min > 0) {
                    wkc.Y(0, min, uj2Var.w);
                    uj2Var.L -= min;
                }
            }
        }
    }

    @Override // hga
    public final void o(iga igaVar) {
        this.H.o(this);
    }

    @Override // qz6
    public final long p() {
        if (!this.S) {
            return -9223372036854775807L;
        }
        boolean z = false;
        for (uj2 uj2Var : this.I) {
            uj2Var.getClass();
            try {
                boolean z2 = uj2Var.O;
                uj2Var.O = false;
                z |= z2;
            } catch (Throwable th) {
                uj2Var.O = false;
                throw th;
            }
        }
        uj2[] uj2VarArr = this.I;
        int length = uj2VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                this.S = false;
                for (uj2 uj2Var2 : this.I) {
                    uj2Var2.Q = false;
                }
            } else {
                if (uj2VarArr[i].z()) {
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

    @Override // qz6
    public final void q(pz6 pz6Var, long j) {
        this.H = pz6Var;
        pz6Var.a(this);
    }

    @Override // qz6
    public final gac r() {
        return this.s;
    }

    @Override // iga
    public final boolean s(sg6 sg6Var) {
        return this.K.s(sg6Var);
    }

    @Override // iga
    public final long t() {
        return this.K.t();
    }

    @Override // iga
    public final void u(long j) {
        int i;
        uj2[] uj2VarArr = this.I;
        int length = uj2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            uj2 uj2Var = uj2VarArr[i2];
            if (!uj2Var.r.c0()) {
                long d = this.L.d(this.M);
                v0a v0aVar = uj2Var.y;
                p5f.p(!uj2Var.r.c0());
                if (!uj2Var.y() && d != -9223372036854775807L && !uj2Var.w.isEmpty()) {
                    yh0 w = uj2Var.w();
                    long j2 = w.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = w.n;
                    }
                    if (j2 > d) {
                        long s = v0aVar.s();
                        if (s > d) {
                            v0aVar.m(Math.max(d, v0aVar.t() + 1));
                            v0a[] v0aVarArr = uj2Var.E;
                            int length2 = v0aVarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                v0a v0aVar2 = v0aVarArr[i3];
                                v0aVar2.m(Math.max(d, v0aVar2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            uj2Var.h.B(d, uj2Var.a, s);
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
