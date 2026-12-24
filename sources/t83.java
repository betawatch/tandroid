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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class t83 implements h17, gja {
    public static final Pattern T = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern U = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final kq F;
    public final nu3 G;
    public g17 H;
    public st2 K;
    public p83 L;
    public int M;
    public List N;
    public boolean P;
    public long Q;
    public final long R;
    public boolean S;
    public final int a;
    public final a57 b;
    public final ufc c;
    public final qu3 d;
    public final llf e;
    public final yja f;
    public final long h;
    public final yh6 n;
    public final ue3 r;
    public final tec s;
    public final s83[] w;
    public final mo7 x;
    public final tq8 y;
    public boolean O = true;
    public gk2[] I = new gk2[0];
    public d84[] J = new d84[0];
    public final IdentityHashMap E = new IdentityHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public t83(int i, p83 p83Var, yja yjaVar, int i2, a57 a57Var, ufc ufcVar, qu3 qu3Var, nu3 nu3Var, llf llfVar, kq kqVar, long j, yh6 yh6Var, ue3 ue3Var, mo7 mo7Var, d65 d65Var, vq8 vq8Var) {
        int i3;
        int[][] iArr;
        boolean[] zArr;
        is4[][] is4VarArr;
        is4[] is4VarArr2;
        lh3 d;
        Integer num;
        a57 a57Var2 = a57Var;
        qu3 qu3Var2 = qu3Var;
        this.a = i;
        this.L = p83Var;
        this.f = yjaVar;
        this.M = i2;
        this.b = a57Var2;
        this.c = ufcVar;
        this.d = qu3Var2;
        this.G = nu3Var;
        this.e = llfVar;
        this.F = kqVar;
        this.h = j;
        this.n = yh6Var;
        this.r = ue3Var;
        this.x = mo7Var;
        boolean z = true;
        this.y = new tq8(p83Var, d65Var, ue3Var);
        int i4 = 0;
        mo7Var.getClass();
        jv5 jv5Var = lv5.b;
        gk9 gk9Var = gk9.e;
        this.K = new st2(gk9Var, gk9Var);
        ch8 b = p83Var.b(i2);
        List list = b.d;
        this.N = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(p7f.a(size));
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
            lh3 d2 = d("http://dashif.org/guidelines/trickmode", list3);
            d2 = d2 == null ? d("http://dashif.org/guidelines/trickmode", list4) : d2;
            int intValue = (d2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(d2.b)))) == null || !b(iaVar, (ia) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (d = d("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = d.b;
                String str2 = spc.a;
                String[] split = str.split(",", -1);
                int length = split.length;
                for (int i7 = i4; i7 < length; i7++) {
                    Integer num2 = (Integer) hashMap.get(Long.valueOf(Long.parseLong(split[i7])));
                    if (num2 != null && b(iaVar, (ia) list2.get(num2.intValue()))) {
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
            int[] e = p4f.e((Collection) arrayList.get(i8));
            iArr2[i8] = e;
            Arrays.sort(e);
        }
        boolean[] zArr2 = new boolean[size2];
        is4[][] is4VarArr3 = new is4[size2][];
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
                    if (!((tm9) list7.get(i12)).d.isEmpty()) {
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
                    is4VarArr = is4VarArr3;
                    is4VarArr2 = new is4[0];
                    break;
                }
                int i14 = iArr4[i13];
                ia iaVar2 = (ia) list2.get(i14);
                List list8 = ((ia) list2.get(i14)).d;
                int[] iArr5 = iArr4;
                int i15 = 0;
                while (i15 < list8.size()) {
                    lh3 lh3Var = (lh3) list8.get(i15);
                    zArr = zArr2;
                    is4VarArr = is4VarArr3;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(lh3Var.a)) {
                        hs4 hs4Var = new hs4();
                        hs4Var.s = yn7.n("application/cea-608");
                        hs4Var.a = j47.p(new StringBuilder(), iaVar2.a, ":cea608");
                        is4VarArr2 = o(lh3Var, T, new is4(hs4Var));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(lh3Var.a)) {
                        hs4 hs4Var2 = new hs4();
                        hs4Var2.s = yn7.n("application/cea-708");
                        hs4Var2.a = j47.p(new StringBuilder(), iaVar2.a, ":cea708");
                        is4VarArr2 = o(lh3Var, U, new is4(hs4Var2));
                        break;
                    }
                    i15++;
                    is4VarArr3 = is4VarArr;
                    zArr2 = zArr;
                }
                i13++;
                iArr4 = iArr5;
            }
            is4VarArr[i9] = is4VarArr2;
            i10 += is4VarArr2.length;
            i9++;
            is4VarArr3 = is4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        is4[][] is4VarArr4 = is4VarArr3;
        int size3 = list.size() + i10 + size2;
        sec[] secVarArr = new sec[size3];
        s83[] s83VarArr = new s83[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((ia) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            is4[] is4VarArr5 = new is4[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                is4 is4Var = ((tm9) arrayList3.get(i19)).a;
                int i21 = i16;
                hs4 a = is4Var.a();
                a.W = qu3Var2.v(is4Var);
                is4VarArr5[i19] = new is4(a);
                i19++;
                size2 = i20;
                i16 = i21;
            }
            int i22 = size2;
            int i23 = i16;
            ia iaVar3 = (ia) list2.get(iArr7[0]);
            long j2 = iaVar3.a;
            String l = j2 != -1 ? Long.toString(j2) : nu9.k(i17, "unset:");
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = is4VarArr4[i17].length != 0 ? i3 : -1;
            m(a57Var2, is4VarArr5);
            List list9 = list2;
            secVarArr[i23] = new sec(l, is4VarArr5);
            int i26 = i23;
            s83VarArr[i26] = new s83(iaVar3.b, 0, iArr7, i23, i24, i25, is4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String o = ho4.o(l, ":emsg");
                hs4 hs4Var3 = new hs4();
                hs4Var3.a = o;
                hs4Var3.s = yn7.n("application/x-emsg");
                hs4Var3.m = l;
                is4[] is4VarArr6 = new is4[z3];
                is4VarArr6[0] = new is4(hs4Var3);
                secVarArr[i24] = new sec(o, is4VarArr6);
                s83 s83Var = new s83(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                s83VarArr[i24] = s83Var;
                i27 = -1;
            }
            if (i25 != i27) {
                is4[] is4VarArr7 = is4VarArr4[i17];
                m(a57Var2, is4VarArr7);
                int i28 = 0;
                while (i28 < is4VarArr7.length) {
                    is4 is4Var2 = is4VarArr7[i28];
                    is4[] is4VarArr8 = is4VarArr4[i17];
                    hs4 a2 = is4Var2.a();
                    a2.m = l;
                    int i29 = i26;
                    is4VarArr8[i28] = new is4(a2);
                    s83VarArr[i25] = new s83(3, 1, iArr7, i29, -1, -1, -1, -1, is4Var2);
                    secVarArr[i25] = new sec(l + ":cc:" + i28, is4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += is4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            a57Var2 = a57Var;
            qu3Var2 = qu3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            e84 e84Var = (e84) list.get(i30);
            hs4 hs4Var4 = new hs4();
            hs4Var4.a = e84Var.a();
            hs4Var4.s = yn7.n("application/x-emsg");
            secVarArr[i16] = new sec(e84Var.a() + ":" + i30, new is4(hs4Var4));
            s83VarArr[i16] = new s83(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new tec(secVarArr), s83VarArr);
        this.s = (tec) create.first;
        this.w = (s83[]) create.second;
        this.R = Long.MIN_VALUE;
    }

    public static boolean b(ia iaVar, ia iaVar2) {
        int i = iaVar.b;
        List list = iaVar.c;
        int i2 = iaVar2.b;
        List list2 = iaVar2.c;
        if (i == i2) {
            if (list.isEmpty() || list2.isEmpty()) {
                return true;
            }
            is4 is4Var = ((tm9) list.get(0)).a;
            is4 is4Var2 = ((tm9) list2.get(0)).a;
            int i3 = is4Var.f & (-16385);
            int i4 = is4Var2.f & (-16385);
            if (Objects.equals(is4Var.d, is4Var2.d) && i3 == i4) {
                return true;
            }
        }
        return false;
    }

    public static lh3 d(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            lh3 lh3Var = (lh3) list.get(i);
            if (str.equals(lh3Var.a)) {
                return lh3Var;
            }
        }
        return null;
    }

    public static void m(a57 a57Var, is4[] is4VarArr) {
        for (int i = 0; i < is4VarArr.length; i++) {
            is4 is4Var = is4VarArr[i];
            t41 t41Var = (t41) a57Var.c;
            if (t41Var.b && ((gxf) t41Var.c).g(is4Var)) {
                hs4 a = is4Var.a();
                String str = is4Var.l;
                a.s = yn7.n("application/x-media3-cues");
                a.T = ((gxf) t41Var.c).y(is4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(is4Var.t);
                sb.append(str != null ? " ".concat(str) : "");
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                is4Var = new is4(a);
            }
            is4VarArr[i] = is4Var;
        }
    }

    public static is4[] o(lh3 lh3Var, Pattern pattern, is4 is4Var) {
        String str = lh3Var.b;
        if (str == null) {
            return new is4[]{is4Var};
        }
        String str2 = spc.a;
        String[] split = str.split(";", -1);
        is4[] is4VarArr = new is4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new is4[]{is4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            hs4 a = is4Var.a();
            a.a = is4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            is4VarArr[i] = new is4(a);
        }
        return is4VarArr;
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
    @Override // h17
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(aa4[] aa4VarArr, boolean[] zArr, t3a[] t3aVarArr, boolean[] zArr2, long j) {
        int i;
        boolean z;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        int i4;
        sec secVar;
        int i5;
        sq8 sq8Var;
        int[] iArr3;
        long j2;
        ?? r13;
        boolean z2;
        boolean z3;
        aa4[] aa4VarArr2 = aa4VarArr;
        int[] iArr4 = new int[aa4VarArr2.length];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = -1;
            if (i7 >= aa4VarArr2.length) {
                break;
            }
            aa4 aa4Var = aa4VarArr2[i7];
            if (aa4Var != null) {
                iArr4[i7] = this.s.b(aa4Var.c());
            } else {
                iArr4[i7] = -1;
            }
            i7++;
        }
        for (int i8 = 0; i8 < aa4VarArr2.length; i8++) {
            if (aa4VarArr2[i8] == null || !zArr[i8]) {
                ?? r4 = t3aVarArr[i8];
                if (r4 instanceof gk2) {
                    ((gk2) r4).E(this);
                } else if (r4 instanceof fk2) {
                    fk2 fk2Var = (fk2) r4;
                    boolean[] zArr3 = fk2Var.e.d;
                    int i9 = fk2Var.c;
                    vaf.p(zArr3[i9]);
                    zArr3[i9] = false;
                }
                t3aVarArr[i8] = null;
            }
        }
        int i10 = 0;
        while (true) {
            z = true;
            if (i10 >= aa4VarArr2.length) {
                break;
            }
            ?? r42 = t3aVarArr[i10];
            if ((r42 instanceof y54) || (r42 instanceof fk2)) {
                int j3 = j(iArr4, i10);
                if (j3 == -1) {
                    z3 = t3aVarArr[i10] instanceof y54;
                } else {
                    ?? r10 = t3aVarArr[i10];
                    z3 = (r10 instanceof fk2) && ((fk2) r10).a == t3aVarArr[j3];
                }
                if (!z3) {
                    ?? r43 = t3aVarArr[i10];
                    if (r43 instanceof fk2) {
                        fk2 fk2Var2 = (fk2) r43;
                        boolean[] zArr4 = fk2Var2.e.d;
                        int i11 = fk2Var2.c;
                        vaf.p(zArr4[i11]);
                        zArr4[i11] = false;
                    }
                    t3aVarArr[i10] = null;
                }
            }
            i10++;
        }
        int i12 = 0;
        while (i12 < aa4VarArr2.length) {
            aa4 aa4Var2 = aa4VarArr2[i12];
            if (aa4Var2 == null) {
                iArr2 = iArr4;
                i2 = i6;
                i3 = i12;
            } else {
                ?? r12 = t3aVarArr[i12];
                if (r12 == null) {
                    zArr2[i12] = z;
                    s83 s83Var = this.w[iArr4[i12]];
                    byte b = s83Var.c;
                    if (b == 0) {
                        int i13 = s83Var.f;
                        ?? r29 = i13 != i ? z ? 1 : 0 : i6;
                        if (r29 != 0) {
                            secVar = this.s.a(i13);
                            i4 = z ? 1 : 0;
                        } else {
                            i4 = i6;
                            secVar = null;
                        }
                        iv5 p = lv5.p();
                        int i14 = i6;
                        if (s83Var.g != i) {
                            int i15 = i14;
                            z = z;
                            while (i15 < s83Var.h) {
                                s83[] s83VarArr = this.w;
                                boolean z4 = z == true ? 1 : 0;
                                is4 is4Var = s83VarArr[s83Var.g + i15].i;
                                if (is4Var != null) {
                                    p.c(is4Var);
                                }
                                i15++;
                                z = z4 ? 1 : 0;
                            }
                        }
                        int i16 = z;
                        gk9 f = p.f();
                        int i17 = i4 + f.d;
                        int i18 = i12;
                        is4[] is4VarArr = new is4[i17];
                        int[] iArr5 = new int[i17];
                        if (r29 != 0) {
                            is4VarArr[i14] = secVar.d[i14];
                            iArr5[i14] = 5;
                            i5 = i16;
                        } else {
                            i5 = i14;
                        }
                        iv5 p2 = lv5.p();
                        for (int i19 = i14; i19 < f.d; i19++) {
                            is4 is4Var2 = (is4) f.get(i19);
                            is4VarArr[i5] = is4Var2;
                            iArr5[i5] = 3;
                            p2.c(is4Var2);
                            i5++;
                        }
                        gk9 f2 = p2.f();
                        if (!this.L.d || r29 == 0) {
                            sq8Var = null;
                        } else {
                            tq8 tq8Var = this.y;
                            sq8Var = new sq8(tq8Var, tq8Var.a);
                        }
                        p83 p83Var = this.L;
                        int i20 = this.M;
                        int[] iArr6 = s83Var.a;
                        long d = p83Var.d(i20);
                        List list = p83Var.b(i20).c;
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
                                z83 c = ((tm9) list2.get(i22)).c();
                                if (c != null && c.l2(d) != 0) {
                                    j2 = c.a(c.K0(j, d));
                                    break;
                                }
                            }
                            i21++;
                            iArr4 = iArr3;
                        }
                        long j4 = j2;
                        if (this.O) {
                            p83 p83Var2 = this.L;
                            int i23 = this.M;
                            int[] iArr7 = s83Var.a;
                            List list3 = p83Var2.b(i23).c;
                            iv5 p3 = lv5.p();
                            int length = iArr7.length;
                            for (int i24 = i14; i24 < length; i24++) {
                                p3.d(((ia) list3.get(iArr7[i24])).c);
                            }
                            gk9 f3 = p3.f();
                            for (int i25 = i14; i25 < aa4Var2.length(); i25++) {
                                is4 is4Var3 = ((tm9) f3.get(aa4Var2.j(i25))).a;
                                if (!yn7.a(is4Var3.t, is4Var3.l)) {
                                    r13 = i16;
                                    break;
                                }
                            }
                        }
                        r13 = i14;
                        a57 a57Var = this.b;
                        yh6 yh6Var = this.n;
                        p83 p83Var3 = this.L;
                        yja yjaVar = this.f;
                        int i26 = this.M;
                        int[] iArr8 = s83Var.a;
                        int i27 = s83Var.b;
                        long j5 = this.h;
                        ufc ufcVar = this.c;
                        x93 createDataSource = ((v93) a57Var.b).createDataSource();
                        if (ufcVar != null) {
                            createDataSource.addTransferListener(ufcVar);
                        }
                        i3 = i18;
                        sq8 sq8Var2 = sq8Var;
                        iArr2 = iArr3;
                        gk2 gk2Var = new gk2(s83Var.b, iArr5, is4VarArr, new fd3((t41) a57Var.c, yh6Var, p83Var3, yjaVar, i26, iArr8, aa4Var2, i27, createDataSource, j5, r29, f2, sq8Var), this, this.r, j, this.d, this.G, this.e, this.F, r13, j4, null);
                        long j6 = this.R;
                        if (gk2Var.S) {
                            long j7 = gk2Var.R;
                            if (j7 != Long.MIN_VALUE && (j6 == Long.MIN_VALUE || j6 > j7)) {
                                z2 = true;
                                gk2Var.R = j6;
                                gk2Var.y.K(j6);
                                for (r3a r3aVar : gk2Var.E) {
                                    r3aVar.K(j6);
                                }
                                i2 = 0;
                                if (z2) {
                                    gk2Var.S = false;
                                    gk2Var.f.f(gk2Var);
                                }
                                synchronized (this) {
                                    this.E.put(gk2Var, sq8Var2);
                                }
                                t3aVarArr[i3] = gk2Var;
                            }
                        }
                        z2 = false;
                        gk2Var.R = j6;
                        gk2Var.y.K(j6);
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
                            t3aVarArr[i3] = new d84((e84) this.N.get(s83Var.d), aa4Var2.c().d[i2], this.L.d);
                        }
                    }
                } else {
                    iArr2 = iArr4;
                    i2 = i6;
                    i3 = i12;
                    if (r12 instanceof gk2) {
                        ((gk2) r12).e.i = aa4Var2;
                    }
                }
            }
            i12 = i3 + 1;
            aa4VarArr2 = aa4VarArr;
            i6 = i2;
            iArr4 = iArr2;
            i = -1;
            z = true;
        }
        int[] iArr9 = iArr4;
        ?? r1 = i6;
        int i28 = r1;
        while (i28 < aa4VarArr.length) {
            if (t3aVarArr[i28] != null || aa4VarArr[i28] == null) {
                iArr = iArr9;
            } else {
                iArr = iArr9;
                s83 s83Var2 = this.w[iArr[i28]];
                if (s83Var2.c != 1) {
                    continue;
                } else {
                    int j8 = j(iArr, i28);
                    if (j8 != -1) {
                        gk2 gk2Var2 = (gk2) t3aVarArr[j8];
                        int i29 = s83Var2.b;
                        boolean[] zArr5 = gk2Var2.d;
                        r3a[] r3aVarArr = gk2Var2.E;
                        for (int i30 = r1; i30 < r3aVarArr.length; i30++) {
                            if (gk2Var2.b[i30] == i29) {
                                vaf.p(!zArr5[i30]);
                                zArr5[i30] = true;
                                r3aVarArr[i30].J(j, true);
                                t3aVarArr[i28] = new fk2(gk2Var2, gk2Var2, r3aVarArr[i30], i30);
                            }
                        }
                        cub.a();
                        return 0L;
                    }
                    t3aVarArr[i28] = new y54();
                }
            }
            i28++;
            iArr9 = iArr;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length2 = t3aVarArr.length;
        for (int i31 = r1; i31 < length2; i31++) {
            ?? r9 = t3aVarArr[i31];
            if (r9 instanceof gk2) {
                gk2 gk2Var3 = (gk2) r9;
                if (this.P) {
                    gk2Var3.P = true;
                }
                arrayList.add(gk2Var3);
            } else if (r9 instanceof d84) {
                arrayList2.add((d84) r9);
            }
        }
        gk2[] gk2VarArr = new gk2[arrayList.size()];
        this.I = gk2VarArr;
        arrayList.toArray(gk2VarArr);
        d84[] d84VarArr = new d84[arrayList2.size()];
        this.J = d84VarArr;
        arrayList2.toArray(d84VarArr);
        mo7 mo7Var = this.x;
        AbstractList b2 = f7f.b(arrayList, new v41((byte) 4));
        mo7Var.getClass();
        this.K = new st2(arrayList, b2);
        if (this.O) {
            this.O = r1;
            this.Q = j;
            if (!this.P) {
                gk2[] gk2VarArr2 = this.I;
                int length3 = gk2VarArr2.length;
                int i32 = r1;
                while (true) {
                    if (i32 >= length3) {
                        break;
                    }
                    if (gk2VarArr2[i32].B()) {
                        this.S = true;
                        gk2[] gk2VarArr3 = this.I;
                        int length4 = gk2VarArr3.length;
                        for (int i33 = r1; i33 < length4; i33++) {
                            gk2VarArr3[i33].Q = true;
                        }
                    } else {
                        i32++;
                    }
                }
            }
        }
        return j;
    }

    @Override // h17
    public final void e() {
        this.P = true;
    }

    @Override // gja
    public final void f(hja hjaVar) {
        this.H.f(this);
    }

    @Override // hja
    public final boolean g() {
        return this.K.g();
    }

    @Override // hja
    public final long h() {
        return this.K.h();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
    
        if (r3 < (((r9.c2() + r7) + r10) - 1)) goto L18;
     */
    @Override // h17
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long i(long j, w9a w9aVar) {
        long j2;
        long j3 = j;
        gk2[] gk2VarArr = this.I;
        int length = gk2VarArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            gk2 gk2Var = gk2VarArr[i2];
            if (gk2Var.a == 2) {
                dd3[] dd3VarArr = gk2Var.e.h;
                int length2 = dd3VarArr.length;
                while (i < length2) {
                    dd3 dd3Var = dd3VarArr[i];
                    z83 z83Var = dd3Var.d;
                    long j4 = dd3Var.f;
                    z83 z83Var2 = dd3Var.d;
                    if (z83Var != null) {
                        long c = dd3Var.c();
                        if (c != 0) {
                            z83Var2.getClass();
                            long K0 = z83Var2.K0(j3, dd3Var.e) + j4;
                            long e = dd3Var.e(K0);
                            if (e < j3) {
                                if (c != -1) {
                                    z83Var2.getClass();
                                }
                                j2 = dd3Var.e(K0 + 1);
                                return w9aVar.a(j3, e, j2);
                            }
                            j2 = e;
                            return w9aVar.a(j3, e, j2);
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
            s83[] s83VarArr = this.w;
            int i3 = s83VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && s83VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    @Override // h17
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
    @Override // h17
    public final long l(long j) {
        int i;
        zh0 zh0Var;
        boolean J;
        int i2;
        boolean z;
        zh0 zh0Var2;
        gk2[] gk2VarArr = this.I;
        int length = gk2VarArr.length;
        boolean z2 = false;
        int i3 = 0;
        while (i3 < length) {
            gk2 gk2Var = gk2VarArr[i3];
            r3a[] r3aVarArr = gk2Var.E;
            r3a r3aVar = gk2Var.y;
            b57 b57Var = gk2Var.r;
            ?? r14 = gk2Var.w;
            gk2Var.K = j;
            gk2Var.N = z2;
            gk2Var.O = z2;
            if (gk2Var.A()) {
                gk2Var.J = j;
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
                    J = r3aVar.I(zh0Var.e(0));
                } else {
                    long h = gk2Var.h();
                    J = r3aVar.J(j, h == Long.MIN_VALUE || j < h);
                }
                if (!J || (zh0Var2 = gk2Var.M) == null) {
                    i2 = 0;
                } else {
                    i2 = 0;
                    if (zh0Var2.e(0) <= r3aVar.v()) {
                        J = false;
                    }
                }
                if (J) {
                    gk2Var.L = gk2Var.D(r3aVar.v(), i2);
                    for (r3a r3aVar2 : r3aVarArr) {
                        r3aVar2.J(j, true);
                    }
                } else {
                    gk2Var.J = j;
                    gk2Var.S = false;
                    r14.clear();
                    gk2Var.L = 0;
                    if (b57Var.a0()) {
                        r3aVar.l();
                        for (r3a r3aVar3 : r3aVarArr) {
                            r3aVar3.l();
                        }
                        b57Var.n();
                    } else {
                        b57Var.d = null;
                        z = false;
                        r3aVar.G(false);
                        for (r3a r3aVar4 : gk2Var.E) {
                            r3aVar4.G(false);
                        }
                    }
                }
                z = false;
            }
            i3 = i + 1;
            z2 = z;
        }
        d84[] d84VarArr = this.J;
        int length2 = d84VarArr.length;
        for (?? r5 = z2; r5 < length2; r5++) {
            d84 d84Var = d84VarArr[r5];
            int b = spc.b(d84Var.c, j, true);
            d84Var.h = b;
            d84Var.n = (d84Var.d && b == d84Var.c.length) ? j : -9223372036854775807L;
        }
        return j;
    }

    @Override // h17
    public final void n(long j) {
        for (gk2 gk2Var : this.I) {
            r3a r3aVar = gk2Var.y;
            if (!gk2Var.A()) {
                int i = r3aVar.q;
                r3aVar.k(j, true);
                int i2 = r3aVar.q;
                if (i2 > i) {
                    long r = r3aVar.r();
                    int i3 = 0;
                    while (true) {
                        r3a[] r3aVarArr = gk2Var.E;
                        if (i3 >= r3aVarArr.length) {
                            break;
                        }
                        r3aVarArr[i3].k(r, gk2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(gk2Var.D(i2, 0), gk2Var.L);
                if (min > 0) {
                    spc.Y(0, min, gk2Var.w);
                    gk2Var.L -= min;
                }
            }
        }
    }

    @Override // h17
    public final long p() {
        if (!this.S) {
            return -9223372036854775807L;
        }
        boolean z = false;
        for (gk2 gk2Var : this.I) {
            gk2Var.getClass();
            try {
                boolean z2 = gk2Var.O;
                gk2Var.O = false;
                z |= z2;
            } catch (Throwable th) {
                gk2Var.O = false;
                throw th;
            }
        }
        gk2[] gk2VarArr = this.I;
        int length = gk2VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                this.S = false;
                for (gk2 gk2Var2 : this.I) {
                    gk2Var2.Q = false;
                }
            } else {
                if (gk2VarArr[i].B()) {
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

    @Override // h17
    public final void q(g17 g17Var, long j) {
        this.H = g17Var;
        g17Var.a(this);
    }

    @Override // h17
    public final tec s() {
        return this.s;
    }

    @Override // hja
    public final boolean t(ei6 ei6Var) {
        return this.K.t(ei6Var);
    }

    @Override // hja
    public final long v() {
        return this.K.v();
    }

    @Override // hja
    public final void w(long j) {
        int i;
        gk2[] gk2VarArr = this.I;
        int length = gk2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            gk2 gk2Var = gk2VarArr[i2];
            if (!gk2Var.r.a0()) {
                long d = this.L.d(this.M);
                r3a r3aVar = gk2Var.y;
                vaf.p(!gk2Var.r.a0());
                if (!gk2Var.A() && d != -9223372036854775807L && !gk2Var.w.isEmpty()) {
                    zh0 y = gk2Var.y();
                    long j2 = y.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = y.n;
                    }
                    if (j2 > d) {
                        long s = r3aVar.s();
                        if (s > d) {
                            r3aVar.m(Math.max(d, r3aVar.t() + 1));
                            r3a[] r3aVarArr = gk2Var.E;
                            int length2 = r3aVarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                r3a r3aVar2 = r3aVarArr[i3];
                                r3aVar2.m(Math.max(d, r3aVar2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            gk2Var.h.B(d, gk2Var.a, s);
                            i2 = i + 1;
                        }
                    }
                }
            }
            i = i2;
            i2 = i + 1;
        }
        this.K.w(j);
    }
}
