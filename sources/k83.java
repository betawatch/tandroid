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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class k83 implements ez6, zfa {
    public static final Pattern T = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern U = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final jq F;
    public final vt3 G;
    public dz6 H;
    public it2 K;
    public g83 L;
    public int M;
    public List N;
    public boolean P;
    public long Q;
    public final long R;
    public boolean S;
    public final int a;
    public final jj2 b;
    public final bbc c;
    public final yt3 d;
    public final wff e;
    public final mga f;
    public final long h;
    public final lg6 n;
    public final x27 r;
    public final aac s;
    public final j83[] w;
    public final hm7 x;
    public final xn8 y;
    public boolean O = true;
    public uj2[] I = new uj2[0];
    public p74[] J = new p74[0];
    public final IdentityHashMap E = new IdentityHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public k83(int i, g83 g83Var, mga mgaVar, int i2, jj2 jj2Var, bbc bbcVar, yt3 yt3Var, vt3 vt3Var, wff wffVar, jq jqVar, long j, lg6 lg6Var, x27 x27Var, hm7 hm7Var, xhd xhdVar, zn8 zn8Var) {
        int i3;
        int[][] iArr;
        boolean[] zArr;
        sr4[][] sr4VarArr;
        sr4[] sr4VarArr2;
        ch3 h;
        Integer num;
        jj2 jj2Var2 = jj2Var;
        yt3 yt3Var2 = yt3Var;
        this.a = i;
        this.L = g83Var;
        this.f = mgaVar;
        this.M = i2;
        this.b = jj2Var2;
        this.c = bbcVar;
        this.d = yt3Var2;
        this.G = vt3Var;
        this.e = wffVar;
        this.F = jqVar;
        this.h = j;
        this.n = lg6Var;
        this.r = x27Var;
        this.x = hm7Var;
        boolean z = true;
        this.y = new xn8(g83Var, xhdVar, x27Var);
        int i4 = 0;
        hm7Var.getClass();
        zt5 zt5Var = bu5.b;
        dh9 dh9Var = dh9.e;
        this.K = new it2(dh9Var, dh9Var);
        ge8 b = g83Var.b(i2);
        List list = b.d;
        this.N = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(a2f.a(size));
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
            ch3 h2 = h("http://dashif.org/guidelines/trickmode", list3);
            h2 = h2 == null ? h("http://dashif.org/guidelines/trickmode", list4) : h2;
            int intValue = (h2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(h2.b)))) == null || !b(haVar, (ha) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (h = h("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = h.b;
                String str2 = nkc.a;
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
            int[] e = aze.e((Collection) arrayList.get(i8));
            iArr2[i8] = e;
            Arrays.sort(e);
        }
        boolean[] zArr2 = new boolean[size2];
        sr4[][] sr4VarArr3 = new sr4[size2][];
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
                    if (!((rj9) list7.get(i12)).d.isEmpty()) {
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
                    sr4VarArr = sr4VarArr3;
                    sr4VarArr2 = new sr4[0];
                    break;
                }
                int i14 = iArr4[i13];
                ha haVar2 = (ha) list2.get(i14);
                List list8 = ((ha) list2.get(i14)).d;
                int[] iArr5 = iArr4;
                int i15 = 0;
                while (i15 < list8.size()) {
                    ch3 ch3Var = (ch3) list8.get(i15);
                    zArr = zArr2;
                    sr4VarArr = sr4VarArr3;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(ch3Var.a)) {
                        rr4 rr4Var = new rr4();
                        rr4Var.s = tl7.n("application/cea-608");
                        rr4Var.a = xz6.p(new StringBuilder(), haVar2.a, ":cea608");
                        sr4VarArr2 = r(ch3Var, T, new sr4(rr4Var));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(ch3Var.a)) {
                        rr4 rr4Var2 = new rr4();
                        rr4Var2.s = tl7.n("application/cea-708");
                        rr4Var2.a = xz6.p(new StringBuilder(), haVar2.a, ":cea708");
                        sr4VarArr2 = r(ch3Var, U, new sr4(rr4Var2));
                        break;
                    }
                    i15++;
                    sr4VarArr3 = sr4VarArr;
                    zArr2 = zArr;
                }
                i13++;
                iArr4 = iArr5;
            }
            sr4VarArr[i9] = sr4VarArr2;
            i10 += sr4VarArr2.length;
            i9++;
            sr4VarArr3 = sr4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        sr4[][] sr4VarArr4 = sr4VarArr3;
        int size3 = list.size() + i10 + size2;
        z9c[] z9cVarArr = new z9c[size3];
        j83[] j83VarArr = new j83[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((ha) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            sr4[] sr4VarArr5 = new sr4[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                sr4 sr4Var = ((rj9) arrayList3.get(i19)).a;
                int i21 = i16;
                rr4 a = sr4Var.a();
                a.W = yt3Var2.x(sr4Var);
                sr4VarArr5[i19] = new sr4(a);
                i19++;
                size2 = i20;
                i16 = i21;
            }
            int i22 = size2;
            int i23 = i16;
            ha haVar3 = (ha) list2.get(iArr7[0]);
            long j2 = haVar3.a;
            String l = j2 != -1 ? Long.toString(j2) : gp9.k(i17, "unset:");
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = sr4VarArr4[i17].length != 0 ? i3 : -1;
            n(jj2Var2, sr4VarArr5);
            List list9 = list2;
            z9cVarArr[i23] = new z9c(l, sr4VarArr5);
            int i26 = i23;
            j83VarArr[i26] = new j83(haVar3.b, 0, iArr7, i23, i24, i25, sr4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String o = ah4.o(l, ":emsg");
                rr4 rr4Var3 = new rr4();
                rr4Var3.a = o;
                rr4Var3.s = tl7.n("application/x-emsg");
                rr4Var3.m = l;
                sr4[] sr4VarArr6 = new sr4[z3];
                sr4VarArr6[0] = new sr4(rr4Var3);
                z9cVarArr[i24] = new z9c(o, sr4VarArr6);
                j83 j83Var = new j83(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                j83VarArr[i24] = j83Var;
                i27 = -1;
            }
            if (i25 != i27) {
                sr4[] sr4VarArr7 = sr4VarArr4[i17];
                n(jj2Var2, sr4VarArr7);
                int i28 = 0;
                while (i28 < sr4VarArr7.length) {
                    sr4 sr4Var2 = sr4VarArr7[i28];
                    sr4[] sr4VarArr8 = sr4VarArr4[i17];
                    rr4 a2 = sr4Var2.a();
                    a2.m = l;
                    int i29 = i26;
                    sr4VarArr8[i28] = new sr4(a2);
                    j83VarArr[i25] = new j83(3, 1, iArr7, i29, -1, -1, -1, -1, sr4Var2);
                    z9cVarArr[i25] = new z9c(l + ":cc:" + i28, sr4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += sr4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            jj2Var2 = jj2Var;
            yt3Var2 = yt3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            q74 q74Var = (q74) list.get(i30);
            rr4 rr4Var4 = new rr4();
            rr4Var4.a = q74Var.a();
            rr4Var4.s = tl7.n("application/x-emsg");
            z9cVarArr[i16] = new z9c(q74Var.a() + ":" + i30, new sr4(rr4Var4));
            j83VarArr[i16] = new j83(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new aac(z9cVarArr), j83VarArr);
        this.s = (aac) create.first;
        this.w = (j83[]) create.second;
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
            sr4 sr4Var = ((rj9) list.get(0)).a;
            sr4 sr4Var2 = ((rj9) list2.get(0)).a;
            int i3 = sr4Var.f & (-16385);
            int i4 = sr4Var2.f & (-16385);
            if (Objects.equals(sr4Var.d, sr4Var2.d) && i3 == i4) {
                return true;
            }
        }
        return false;
    }

    public static ch3 h(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            ch3 ch3Var = (ch3) list.get(i);
            if (str.equals(ch3Var.a)) {
                return ch3Var;
            }
        }
        return null;
    }

    public static void n(jj2 jj2Var, sr4[] sr4VarArr) {
        for (int i = 0; i < sr4VarArr.length; i++) {
            sr4 sr4Var = sr4VarArr[i];
            w41 w41Var = (w41) jj2Var.c;
            if (w41Var.b && ((rrf) w41Var.c).j(sr4Var)) {
                rr4 a = sr4Var.a();
                String str = sr4Var.l;
                a.s = tl7.n("application/x-media3-cues");
                a.T = ((rrf) w41Var.c).A(sr4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(sr4Var.t);
                sb.append(str != null ? " ".concat(str) : "");
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                sr4Var = new sr4(a);
            }
            sr4VarArr[i] = sr4Var;
        }
    }

    public static sr4[] r(ch3 ch3Var, Pattern pattern, sr4 sr4Var) {
        String str = ch3Var.b;
        if (str == null) {
            return new sr4[]{sr4Var};
        }
        String str2 = nkc.a;
        String[] split = str.split(";", -1);
        sr4[] sr4VarArr = new sr4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new sr4[]{sr4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            rr4 a = sr4Var.a();
            a.a = sr4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            sr4VarArr[i] = new sr4(a);
        }
        return sr4VarArr;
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
    @Override // ez6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(m94[] m94VarArr, boolean[] zArr, o0a[] o0aVarArr, boolean[] zArr2, long j) {
        int i;
        boolean z;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        int i4;
        z9c z9cVar;
        int i5;
        wn8 wn8Var;
        int[] iArr3;
        long j2;
        ?? r13;
        boolean z2;
        boolean z3;
        m94[] m94VarArr2 = m94VarArr;
        int[] iArr4 = new int[m94VarArr2.length];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = -1;
            if (i7 >= m94VarArr2.length) {
                break;
            }
            m94 m94Var = m94VarArr2[i7];
            if (m94Var != null) {
                iArr4[i7] = this.s.b(m94Var.c());
            } else {
                iArr4[i7] = -1;
            }
            i7++;
        }
        for (int i8 = 0; i8 < m94VarArr2.length; i8++) {
            if (m94VarArr2[i8] == null || !zArr[i8]) {
                ?? r4 = o0aVarArr[i8];
                if (r4 instanceof uj2) {
                    ((uj2) r4).C(this);
                } else if (r4 instanceof tj2) {
                    tj2 tj2Var = (tj2) r4;
                    boolean[] zArr3 = tj2Var.e.d;
                    int i9 = tj2Var.c;
                    g5f.p(zArr3[i9]);
                    zArr3[i9] = false;
                }
                o0aVarArr[i8] = null;
            }
        }
        int i10 = 0;
        while (true) {
            z = true;
            if (i10 >= m94VarArr2.length) {
                break;
            }
            ?? r42 = o0aVarArr[i10];
            if ((r42 instanceof j54) || (r42 instanceof tj2)) {
                int j3 = j(iArr4, i10);
                if (j3 == -1) {
                    z3 = o0aVarArr[i10] instanceof j54;
                } else {
                    ?? r10 = o0aVarArr[i10];
                    z3 = (r10 instanceof tj2) && ((tj2) r10).a == o0aVarArr[j3];
                }
                if (!z3) {
                    ?? r43 = o0aVarArr[i10];
                    if (r43 instanceof tj2) {
                        tj2 tj2Var2 = (tj2) r43;
                        boolean[] zArr4 = tj2Var2.e.d;
                        int i11 = tj2Var2.c;
                        g5f.p(zArr4[i11]);
                        zArr4[i11] = false;
                    }
                    o0aVarArr[i10] = null;
                }
            }
            i10++;
        }
        int i12 = 0;
        while (i12 < m94VarArr2.length) {
            m94 m94Var2 = m94VarArr2[i12];
            if (m94Var2 == null) {
                iArr2 = iArr4;
                i2 = i6;
                i3 = i12;
            } else {
                ?? r12 = o0aVarArr[i12];
                if (r12 == null) {
                    zArr2[i12] = z;
                    j83 j83Var = this.w[iArr4[i12]];
                    byte b = j83Var.c;
                    if (b == 0) {
                        int i13 = j83Var.f;
                        ?? r29 = i13 != i ? z ? 1 : 0 : i6;
                        if (r29 != 0) {
                            z9cVar = this.s.a(i13);
                            i4 = z ? 1 : 0;
                        } else {
                            i4 = i6;
                            z9cVar = null;
                        }
                        yt5 p = bu5.p();
                        int i14 = i6;
                        if (j83Var.g != i) {
                            int i15 = i14;
                            z = z;
                            while (i15 < j83Var.h) {
                                j83[] j83VarArr = this.w;
                                boolean z4 = z == true ? 1 : 0;
                                sr4 sr4Var = j83VarArr[j83Var.g + i15].i;
                                if (sr4Var != null) {
                                    p.c(sr4Var);
                                }
                                i15++;
                                z = z4 ? 1 : 0;
                            }
                        }
                        int i16 = z;
                        dh9 f = p.f();
                        int i17 = i4 + f.d;
                        int i18 = i12;
                        sr4[] sr4VarArr = new sr4[i17];
                        int[] iArr5 = new int[i17];
                        if (r29 != 0) {
                            sr4VarArr[i14] = z9cVar.d[i14];
                            iArr5[i14] = 5;
                            i5 = i16;
                        } else {
                            i5 = i14;
                        }
                        yt5 p2 = bu5.p();
                        for (int i19 = i14; i19 < f.d; i19++) {
                            sr4 sr4Var2 = (sr4) f.get(i19);
                            sr4VarArr[i5] = sr4Var2;
                            iArr5[i5] = 3;
                            p2.c(sr4Var2);
                            i5++;
                        }
                        dh9 f2 = p2.f();
                        if (!this.L.d || r29 == 0) {
                            wn8Var = null;
                        } else {
                            xn8 xn8Var = this.y;
                            wn8Var = new wn8(xn8Var, xn8Var.a);
                        }
                        g83 g83Var = this.L;
                        int i20 = this.M;
                        int[] iArr6 = j83Var.a;
                        long d = g83Var.d(i20);
                        List list = g83Var.b(i20).c;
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
                                q83 b2 = ((rj9) list2.get(i22)).b();
                                if (b2 != null && b2.S(d) != 0) {
                                    j2 = b2.e(b2.D(j, d));
                                    break;
                                }
                            }
                            i21++;
                            iArr4 = iArr3;
                        }
                        long j4 = j2;
                        if (this.O) {
                            g83 g83Var2 = this.L;
                            int i23 = this.M;
                            int[] iArr7 = j83Var.a;
                            List list3 = g83Var2.b(i23).c;
                            yt5 p3 = bu5.p();
                            int length = iArr7.length;
                            for (int i24 = i14; i24 < length; i24++) {
                                p3.d(((ha) list3.get(iArr7[i24])).c);
                            }
                            dh9 f3 = p3.f();
                            for (int i25 = i14; i25 < m94Var2.length(); i25++) {
                                sr4 sr4Var3 = ((rj9) f3.get(m94Var2.j(i25))).a;
                                if (!tl7.a(sr4Var3.t, sr4Var3.l)) {
                                    r13 = i16;
                                    break;
                                }
                            }
                        }
                        r13 = i14;
                        jj2 jj2Var = this.b;
                        lg6 lg6Var = this.n;
                        g83 g83Var3 = this.L;
                        mga mgaVar = this.f;
                        int i26 = this.M;
                        int[] iArr8 = j83Var.a;
                        int i27 = j83Var.b;
                        long j5 = this.h;
                        bbc bbcVar = this.c;
                        o93 createDataSource = ((m93) jj2Var.b).createDataSource();
                        if (bbcVar != null) {
                            createDataSource.addTransferListener(bbcVar);
                        }
                        i3 = i18;
                        wn8 wn8Var2 = wn8Var;
                        iArr2 = iArr3;
                        uj2 uj2Var = new uj2(j83Var.b, iArr5, sr4VarArr, new wc3((w41) jj2Var.c, lg6Var, g83Var3, mgaVar, i26, iArr8, m94Var2, i27, createDataSource, j5, r29, f2, wn8Var), this, this.r, j, this.d, this.G, this.e, this.F, r13, j4, null);
                        long j6 = this.R;
                        if (uj2Var.S) {
                            long j7 = uj2Var.R;
                            if (j7 != Long.MIN_VALUE && (j6 == Long.MIN_VALUE || j6 > j7)) {
                                z2 = true;
                                uj2Var.R = j6;
                                uj2Var.y.K(j6);
                                for (m0a m0aVar : uj2Var.E) {
                                    m0aVar.K(j6);
                                }
                                i2 = 0;
                                if (z2) {
                                    uj2Var.S = false;
                                    uj2Var.f.f(uj2Var);
                                }
                                synchronized (this) {
                                    this.E.put(uj2Var, wn8Var2);
                                }
                                o0aVarArr[i3] = uj2Var;
                            }
                        }
                        z2 = false;
                        uj2Var.R = j6;
                        uj2Var.y.K(j6);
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
                            o0aVarArr[i3] = new p74((q74) this.N.get(j83Var.d), m94Var2.c().d[i2], this.L.d);
                        }
                    }
                } else {
                    iArr2 = iArr4;
                    i2 = i6;
                    i3 = i12;
                    if (r12 instanceof uj2) {
                        ((uj2) r12).e.i = m94Var2;
                    }
                }
            }
            i12 = i3 + 1;
            m94VarArr2 = m94VarArr;
            i6 = i2;
            iArr4 = iArr2;
            i = -1;
            z = true;
        }
        int[] iArr9 = iArr4;
        ?? r1 = i6;
        int i28 = r1;
        while (i28 < m94VarArr.length) {
            if (o0aVarArr[i28] != null || m94VarArr[i28] == null) {
                iArr = iArr9;
            } else {
                iArr = iArr9;
                j83 j83Var2 = this.w[iArr[i28]];
                if (j83Var2.c != 1) {
                    continue;
                } else {
                    int j8 = j(iArr, i28);
                    if (j8 != -1) {
                        uj2 uj2Var2 = (uj2) o0aVarArr[j8];
                        int i29 = j83Var2.b;
                        boolean[] zArr5 = uj2Var2.d;
                        m0a[] m0aVarArr = uj2Var2.E;
                        for (int i30 = r1; i30 < m0aVarArr.length; i30++) {
                            if (uj2Var2.b[i30] == i29) {
                                g5f.p(!zArr5[i30]);
                                zArr5[i30] = true;
                                m0aVarArr[i30].J(j, true);
                                o0aVarArr[i28] = new tj2(uj2Var2, uj2Var2, m0aVarArr[i30], i30);
                            }
                        }
                        xpb.b();
                        return 0L;
                    }
                    o0aVarArr[i28] = new j54();
                }
            }
            i28++;
            iArr9 = iArr;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length2 = o0aVarArr.length;
        for (int i31 = r1; i31 < length2; i31++) {
            ?? r9 = o0aVarArr[i31];
            if (r9 instanceof uj2) {
                uj2 uj2Var3 = (uj2) r9;
                if (this.P) {
                    uj2Var3.P = true;
                }
                arrayList.add(uj2Var3);
            } else if (r9 instanceof p74) {
                arrayList2.add((p74) r9);
            }
        }
        uj2[] uj2VarArr = new uj2[arrayList.size()];
        this.I = uj2VarArr;
        arrayList.toArray(uj2VarArr);
        p74[] p74VarArr = new p74[arrayList2.size()];
        this.J = p74VarArr;
        arrayList2.toArray(p74VarArr);
        hm7 hm7Var = this.x;
        AbstractList b3 = q1f.b(arrayList, new y41((byte) 4));
        hm7Var.getClass();
        this.K = new it2(arrayList, b3);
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

    @Override // ez6
    public final void d() {
        this.P = true;
    }

    @Override // aga
    public final long e() {
        return this.K.e();
    }

    @Override // zfa
    public final void f(aga agaVar) {
        this.H.f(this);
    }

    @Override // aga
    public final boolean g() {
        return this.K.g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
    
        if (r3 < (((r9.P() + r7) + r10) - 1)) goto L18;
     */
    @Override // ez6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long i(long j, r6a r6aVar) {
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
                uc3[] uc3VarArr = uj2Var.e.h;
                int length2 = uc3VarArr.length;
                while (i < length2) {
                    uc3 uc3Var = uc3VarArr[i];
                    q83 q83Var = uc3Var.d;
                    long j4 = uc3Var.f;
                    q83 q83Var2 = uc3Var.d;
                    if (q83Var != null) {
                        long c = uc3Var.c();
                        if (c != 0) {
                            q83Var2.getClass();
                            long D = q83Var2.D(j3, uc3Var.e) + j4;
                            long e = uc3Var.e(D);
                            if (e < j3) {
                                if (c != -1) {
                                    q83Var2.getClass();
                                }
                                j2 = uc3Var.e(D + 1);
                                return r6aVar.a(j3, e, j2);
                            }
                            j2 = e;
                            return r6aVar.a(j3, e, j2);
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

    public final int j(int[] iArr, int i) {
        int i2 = iArr[i];
        if (i2 != -1) {
            j83[] j83VarArr = this.w;
            int i3 = j83VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && j83VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    @Override // ez6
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
    @Override // ez6
    public final long l(long j) {
        int i;
        zh0 zh0Var;
        boolean J;
        int i2;
        boolean z;
        zh0 zh0Var2;
        uj2[] uj2VarArr = this.I;
        int length = uj2VarArr.length;
        boolean z2 = false;
        int i3 = 0;
        while (i3 < length) {
            uj2 uj2Var = uj2VarArr[i3];
            m0a[] m0aVarArr = uj2Var.E;
            m0a m0aVar = uj2Var.y;
            x27 x27Var = uj2Var.r;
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
                    zh0Var = (zh0) r14.get(r15);
                    long j2 = zh0Var.h;
                    i = i3;
                    if (j2 == j && zh0Var.w == -9223372036854775807L) {
                        break;
                    }
                    if (j2 > j) {
                        break;
                    }
                    r15++;
                    i3 = i;
                }
                zh0Var = null;
                if (zh0Var != null) {
                    J = m0aVar.I(zh0Var.e(0));
                } else {
                    long e = uj2Var.e();
                    J = m0aVar.J(j, e == Long.MIN_VALUE || j < e);
                }
                if (!J || (zh0Var2 = uj2Var.M) == null) {
                    i2 = 0;
                } else {
                    i2 = 0;
                    if (zh0Var2.e(0) <= m0aVar.v()) {
                        J = false;
                    }
                }
                if (J) {
                    uj2Var.L = uj2Var.B(m0aVar.v(), i2);
                    for (m0a m0aVar2 : m0aVarArr) {
                        m0aVar2.J(j, true);
                    }
                } else {
                    uj2Var.J = j;
                    uj2Var.S = false;
                    r14.clear();
                    uj2Var.L = 0;
                    if (x27Var.Y()) {
                        m0aVar.l();
                        for (m0a m0aVar3 : m0aVarArr) {
                            m0aVar3.l();
                        }
                        x27Var.v();
                    } else {
                        x27Var.d = null;
                        z = false;
                        m0aVar.G(false);
                        for (m0a m0aVar4 : uj2Var.E) {
                            m0aVar4.G(false);
                        }
                    }
                }
                z = false;
            }
            i3 = i + 1;
            z2 = z;
        }
        p74[] p74VarArr = this.J;
        int length2 = p74VarArr.length;
        for (?? r5 = z2; r5 < length2; r5++) {
            p74 p74Var = p74VarArr[r5];
            int b = nkc.b(p74Var.c, j, true);
            p74Var.h = b;
            p74Var.n = (p74Var.d && b == p74Var.c.length) ? j : -9223372036854775807L;
        }
        return j;
    }

    @Override // ez6
    public final void m(long j) {
        for (uj2 uj2Var : this.I) {
            m0a m0aVar = uj2Var.y;
            if (!uj2Var.y()) {
                int i = m0aVar.q;
                m0aVar.k(j, true);
                int i2 = m0aVar.q;
                if (i2 > i) {
                    long r = m0aVar.r();
                    int i3 = 0;
                    while (true) {
                        m0a[] m0aVarArr = uj2Var.E;
                        if (i3 >= m0aVarArr.length) {
                            break;
                        }
                        m0aVarArr[i3].k(r, uj2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(uj2Var.B(i2, 0), uj2Var.L);
                if (min > 0) {
                    nkc.Y(0, min, uj2Var.w);
                    uj2Var.L -= min;
                }
            }
        }
    }

    @Override // ez6
    public final long o() {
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

    @Override // ez6
    public final void p(dz6 dz6Var, long j) {
        this.H = dz6Var;
        dz6Var.a(this);
    }

    @Override // ez6
    public final aac q() {
        return this.s;
    }

    @Override // aga
    public final boolean s(rg6 rg6Var) {
        return this.K.s(rg6Var);
    }

    @Override // aga
    public final long t() {
        return this.K.t();
    }

    @Override // aga
    public final void u(long j) {
        int i;
        uj2[] uj2VarArr = this.I;
        int length = uj2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            uj2 uj2Var = uj2VarArr[i2];
            if (!uj2Var.r.Y()) {
                long d = this.L.d(this.M);
                m0a m0aVar = uj2Var.y;
                g5f.p(!uj2Var.r.Y());
                if (!uj2Var.y() && d != -9223372036854775807L && !uj2Var.w.isEmpty()) {
                    zh0 w = uj2Var.w();
                    long j2 = w.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = w.n;
                    }
                    if (j2 > d) {
                        long s = m0aVar.s();
                        if (s > d) {
                            m0aVar.m(Math.max(d, m0aVar.t() + 1));
                            m0a[] m0aVarArr = uj2Var.E;
                            int length2 = m0aVarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                m0a m0aVar2 = m0aVarArr[i3];
                                m0aVar2.m(Math.max(d, m0aVar2.t() + 1));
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
