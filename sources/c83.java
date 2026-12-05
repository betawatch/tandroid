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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class c83 implements gy6, bfa {
    public static final Pattern T = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern U = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final xp F;
    public final pt3 G;
    public fy6 H;
    public at2 K;
    public y73 L;
    public int M;
    public List N;
    public boolean P;
    public long Q;
    public final long R;
    public boolean S;
    public final int a;
    public final aj2 b;
    public final hac c;
    public final st3 d;
    public final fff e;
    public final ofa f;
    public final long h;
    public final cf6 n;
    public final z17 r;
    public final g9c s;
    public final b83[] w;
    public final il7 x;
    public final tm8 y;
    public boolean O = true;
    public lj2[] I = new lj2[0];
    public i74[] J = new i74[0];
    public final IdentityHashMap E = new IdentityHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public c83(int i, y73 y73Var, ofa ofaVar, int i2, aj2 aj2Var, hac hacVar, st3 st3Var, pt3 pt3Var, fff fffVar, xp xpVar, long j, cf6 cf6Var, z17 z17Var, il7 il7Var, ghd ghdVar, vm8 vm8Var) {
        int i3;
        int[][] iArr;
        boolean[] zArr;
        mr4[][] mr4VarArr;
        mr4[] mr4VarArr2;
        sg3 i4;
        Integer num;
        aj2 aj2Var2 = aj2Var;
        st3 st3Var2 = st3Var;
        this.a = i;
        this.L = y73Var;
        this.f = ofaVar;
        this.M = i2;
        this.b = aj2Var2;
        this.c = hacVar;
        this.d = st3Var2;
        this.G = pt3Var;
        this.e = fffVar;
        this.F = xpVar;
        this.h = j;
        this.n = cf6Var;
        this.r = z17Var;
        this.x = il7Var;
        boolean z = true;
        this.y = new tm8(y73Var, ghdVar, z17Var);
        int i5 = 0;
        il7Var.getClass();
        ps5 ps5Var = rs5.b;
        yf9 yf9Var = yf9.e;
        this.K = new at2(yf9Var, yf9Var);
        dd8 b = y73Var.b(i2);
        List list = b.d;
        this.N = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(k1f.a(size));
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i6 = 0; i6 < size; i6++) {
            hashMap.put(Long.valueOf(((fa) list2.get(i6)).a), Integer.valueOf(i6));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i6));
            arrayList.add(arrayList2);
            sparseArray.put(i6, arrayList2);
        }
        int i7 = 0;
        while (i7 < size) {
            fa faVar = (fa) list2.get(i7);
            List list3 = faVar.e;
            List list4 = faVar.f;
            boolean z2 = z;
            sg3 i8 = i("http://dashif.org/guidelines/trickmode", list3);
            i8 = i8 == null ? i("http://dashif.org/guidelines/trickmode", list4) : i8;
            int intValue = (i8 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(i8.b)))) == null || !b(faVar, (fa) list2.get(num.intValue()))) ? i7 : num.intValue();
            if (intValue == i7 && (i4 = i("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = i4.b;
                String str2 = wjc.a;
                String[] split = str.split(",", -1);
                int length = split.length;
                for (int i9 = i5; i9 < length; i9++) {
                    Integer num2 = (Integer) hashMap.get(Long.valueOf(Long.parseLong(split[i9])));
                    if (num2 != null && b(faVar, (fa) list2.get(num2.intValue()))) {
                        intValue = Math.min(intValue, num2.intValue());
                    }
                }
            }
            if (intValue != i7) {
                List list5 = (List) sparseArray.get(i7);
                List list6 = (List) sparseArray.get(intValue);
                list6.addAll(list5);
                sparseArray.put(i7, list6);
                arrayList.remove(list5);
            }
            i7++;
            z = z2;
            i5 = 0;
        }
        boolean z3 = z;
        int size2 = arrayList.size();
        int[][] iArr2 = new int[size2][];
        for (int i10 = 0; i10 < size2; i10++) {
            int[] e = kye.e((Collection) arrayList.get(i10));
            iArr2[i10] = e;
            Arrays.sort(e);
        }
        boolean[] zArr2 = new boolean[size2];
        mr4[][] mr4VarArr3 = new mr4[size2][];
        int i11 = 0;
        int i12 = 0;
        while (i11 < size2) {
            int[] iArr3 = iArr2[i11];
            int length2 = iArr3.length;
            int i13 = 0;
            while (true) {
                if (i13 >= length2) {
                    iArr = iArr2;
                    break;
                }
                List list7 = ((fa) list2.get(iArr3[i13])).c;
                iArr = iArr2;
                for (int i14 = 0; i14 < list7.size(); i14++) {
                    if (!((li9) list7.get(i14)).d.isEmpty()) {
                        zArr2[i11] = z3;
                        i12++;
                        break;
                    }
                }
                i13++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr[i11];
            int length3 = iArr4.length;
            int i15 = 0;
            while (true) {
                if (i15 >= length3) {
                    zArr = zArr2;
                    mr4VarArr = mr4VarArr3;
                    mr4VarArr2 = new mr4[0];
                    break;
                }
                int i16 = iArr4[i15];
                fa faVar2 = (fa) list2.get(i16);
                List list8 = ((fa) list2.get(i16)).d;
                int[] iArr5 = iArr4;
                int i17 = 0;
                while (i17 < list8.size()) {
                    sg3 sg3Var = (sg3) list8.get(i17);
                    zArr = zArr2;
                    mr4VarArr = mr4VarArr3;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(sg3Var.a)) {
                        lr4 lr4Var = new lr4();
                        lr4Var.s = uk7.n("application/cea-608");
                        lr4Var.a = wx6.q(new StringBuilder(), faVar2.a, ":cea608");
                        mr4VarArr2 = u(sg3Var, T, new mr4(lr4Var));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(sg3Var.a)) {
                        lr4 lr4Var2 = new lr4();
                        lr4Var2.s = uk7.n("application/cea-708");
                        lr4Var2.a = wx6.q(new StringBuilder(), faVar2.a, ":cea708");
                        mr4VarArr2 = u(sg3Var, U, new mr4(lr4Var2));
                        break;
                    }
                    i17++;
                    mr4VarArr3 = mr4VarArr;
                    zArr2 = zArr;
                }
                i15++;
                iArr4 = iArr5;
            }
            mr4VarArr[i11] = mr4VarArr2;
            i12 += mr4VarArr2.length;
            i11++;
            mr4VarArr3 = mr4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        mr4[][] mr4VarArr4 = mr4VarArr3;
        int size3 = list.size() + i12 + size2;
        f9c[] f9cVarArr = new f9c[size3];
        b83[] b83VarArr = new b83[size3];
        int i18 = 0;
        int i19 = 0;
        while (i19 < size2) {
            int[] iArr7 = iArr6[i19];
            ArrayList arrayList3 = new ArrayList();
            for (int i20 : iArr7) {
                arrayList3.addAll(((fa) list2.get(i20)).c);
            }
            int size4 = arrayList3.size();
            mr4[] mr4VarArr5 = new mr4[size4];
            int i21 = 0;
            while (i21 < size4) {
                int i22 = size2;
                mr4 mr4Var = ((li9) arrayList3.get(i21)).a;
                int i23 = i18;
                lr4 a = mr4Var.a();
                a.W = st3Var2.x(mr4Var);
                mr4VarArr5[i21] = new mr4(a);
                i21++;
                size2 = i22;
                i18 = i23;
            }
            int i24 = size2;
            int i25 = i18;
            fa faVar3 = (fa) list2.get(iArr7[0]);
            long j2 = faVar3.a;
            String l = j2 != -1 ? Long.toString(j2) : io9.j(i19, "unset:");
            int i26 = i25 + 1;
            if (zArr3[i19]) {
                i3 = i25 + 2;
            } else {
                i3 = i26;
                i26 = -1;
            }
            int i27 = mr4VarArr4[i19].length != 0 ? i3 : -1;
            p(aj2Var2, mr4VarArr5);
            List list9 = list2;
            f9cVarArr[i25] = new f9c(l, mr4VarArr5);
            int i28 = i25;
            b83VarArr[i28] = new b83(faVar3.b, 0, iArr7, i25, i26, i27, mr4VarArr4[i19].length, -1, null);
            int i29 = -1;
            if (i26 != -1) {
                String p = tg4.p(l, ":emsg");
                lr4 lr4Var3 = new lr4();
                lr4Var3.a = p;
                lr4Var3.s = uk7.n("application/x-emsg");
                lr4Var3.m = l;
                mr4[] mr4VarArr6 = new mr4[z3];
                mr4VarArr6[0] = new mr4(lr4Var3);
                f9cVarArr[i26] = new f9c(p, mr4VarArr6);
                b83 b83Var = new b83(5, 1, iArr7, i28, -1, -1, -1, -1, null);
                i28 = i28;
                b83VarArr[i26] = b83Var;
                i29 = -1;
            }
            if (i27 != i29) {
                mr4[] mr4VarArr7 = mr4VarArr4[i19];
                p(aj2Var2, mr4VarArr7);
                int i30 = 0;
                while (i30 < mr4VarArr7.length) {
                    mr4 mr4Var2 = mr4VarArr7[i30];
                    mr4[] mr4VarArr8 = mr4VarArr4[i19];
                    lr4 a2 = mr4Var2.a();
                    a2.m = l;
                    int i31 = i28;
                    mr4VarArr8[i30] = new mr4(a2);
                    b83VarArr[i27] = new b83(3, 1, iArr7, i31, -1, -1, -1, -1, mr4Var2);
                    f9cVarArr[i27] = new f9c(l + ":cc:" + i30, mr4VarArr4[i19][i30]);
                    i27++;
                    i30++;
                    i28 = i31;
                }
                i3 += mr4VarArr7.length;
            }
            i18 = i3;
            i19++;
            size2 = i24;
            aj2Var2 = aj2Var;
            st3Var2 = st3Var;
            list2 = list9;
            z3 = true;
        }
        int i32 = 0;
        while (i32 < list.size()) {
            j74 j74Var = (j74) list.get(i32);
            lr4 lr4Var4 = new lr4();
            lr4Var4.a = j74Var.a();
            lr4Var4.s = uk7.n("application/x-emsg");
            f9cVarArr[i18] = new f9c(j74Var.a() + ":" + i32, new mr4(lr4Var4));
            b83VarArr[i18] = new b83(5, 2, new int[0], -1, -1, -1, -1, i32, null);
            i32++;
            i18++;
        }
        Pair create = Pair.create(new g9c(f9cVarArr), b83VarArr);
        this.s = (g9c) create.first;
        this.w = (b83[]) create.second;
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
            mr4 mr4Var = ((li9) list.get(0)).a;
            mr4 mr4Var2 = ((li9) list2.get(0)).a;
            int i3 = mr4Var.f & (-16385);
            int i4 = mr4Var2.f & (-16385);
            if (Objects.equals(mr4Var.d, mr4Var2.d) && i3 == i4) {
                return true;
            }
        }
        return false;
    }

    public static sg3 i(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            sg3 sg3Var = (sg3) list.get(i);
            if (str.equals(sg3Var.a)) {
                return sg3Var;
            }
        }
        return null;
    }

    public static void p(aj2 aj2Var, mr4[] mr4VarArr) {
        for (int i = 0; i < mr4VarArr.length; i++) {
            mr4 mr4Var = mr4VarArr[i];
            m41 m41Var = (m41) aj2Var.c;
            if (m41Var.b && ((arf) m41Var.c).i(mr4Var)) {
                lr4 a = mr4Var.a();
                String str = mr4Var.l;
                a.s = uk7.n("application/x-media3-cues");
                a.T = ((arf) m41Var.c).I(mr4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(mr4Var.t);
                sb.append(str != null ? " ".concat(str) : "");
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                mr4Var = new mr4(a);
            }
            mr4VarArr[i] = mr4Var;
        }
    }

    public static mr4[] u(sg3 sg3Var, Pattern pattern, mr4 mr4Var) {
        String str = sg3Var.b;
        if (str == null) {
            return new mr4[]{mr4Var};
        }
        String str2 = wjc.a;
        String[] split = str.split(";", -1);
        mr4[] mr4VarArr = new mr4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new mr4[]{mr4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            lr4 a = mr4Var.a();
            a.a = mr4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            mr4VarArr[i] = new mr4(a);
        }
        return mr4VarArr;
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
    @Override // gy6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(f94[] f94VarArr, boolean[] zArr, rz9[] rz9VarArr, boolean[] zArr2, long j) {
        int i;
        boolean z;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        int i4;
        f9c f9cVar;
        int i5;
        sm8 sm8Var;
        int[] iArr3;
        long j2;
        ?? r13;
        boolean z2;
        boolean z3;
        f94[] f94VarArr2 = f94VarArr;
        int[] iArr4 = new int[f94VarArr2.length];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = -1;
            if (i7 >= f94VarArr2.length) {
                break;
            }
            f94 f94Var = f94VarArr2[i7];
            if (f94Var != null) {
                iArr4[i7] = this.s.b(f94Var.c());
            } else {
                iArr4[i7] = -1;
            }
            i7++;
        }
        for (int i8 = 0; i8 < f94VarArr2.length; i8++) {
            if (f94VarArr2[i8] == null || !zArr[i8]) {
                ?? r4 = rz9VarArr[i8];
                if (r4 instanceof lj2) {
                    ((lj2) r4).C(this);
                } else if (r4 instanceof kj2) {
                    kj2 kj2Var = (kj2) r4;
                    boolean[] zArr3 = kj2Var.e.d;
                    int i9 = kj2Var.c;
                    q4f.p(zArr3[i9]);
                    zArr3[i9] = false;
                }
                rz9VarArr[i8] = null;
            }
        }
        int i10 = 0;
        while (true) {
            z = true;
            if (i10 >= f94VarArr2.length) {
                break;
            }
            ?? r42 = rz9VarArr[i10];
            if ((r42 instanceof d54) || (r42 instanceof kj2)) {
                int m = m(iArr4, i10);
                if (m == -1) {
                    z3 = rz9VarArr[i10] instanceof d54;
                } else {
                    ?? r10 = rz9VarArr[i10];
                    z3 = (r10 instanceof kj2) && ((kj2) r10).a == rz9VarArr[m];
                }
                if (!z3) {
                    ?? r43 = rz9VarArr[i10];
                    if (r43 instanceof kj2) {
                        kj2 kj2Var2 = (kj2) r43;
                        boolean[] zArr4 = kj2Var2.e.d;
                        int i11 = kj2Var2.c;
                        q4f.p(zArr4[i11]);
                        zArr4[i11] = false;
                    }
                    rz9VarArr[i10] = null;
                }
            }
            i10++;
        }
        int i12 = 0;
        while (i12 < f94VarArr2.length) {
            f94 f94Var2 = f94VarArr2[i12];
            if (f94Var2 == null) {
                iArr2 = iArr4;
                i2 = i6;
                i3 = i12;
            } else {
                ?? r12 = rz9VarArr[i12];
                if (r12 == null) {
                    zArr2[i12] = z;
                    b83 b83Var = this.w[iArr4[i12]];
                    byte b = b83Var.c;
                    if (b == 0) {
                        int i13 = b83Var.f;
                        ?? r29 = i13 != i ? z ? 1 : 0 : i6;
                        if (r29 != 0) {
                            f9cVar = this.s.a(i13);
                            i4 = z ? 1 : 0;
                        } else {
                            i4 = i6;
                            f9cVar = null;
                        }
                        os5 p = rs5.p();
                        int i14 = i6;
                        if (b83Var.g != i) {
                            int i15 = i14;
                            z = z;
                            while (i15 < b83Var.h) {
                                b83[] b83VarArr = this.w;
                                boolean z4 = z == true ? 1 : 0;
                                mr4 mr4Var = b83VarArr[b83Var.g + i15].i;
                                if (mr4Var != null) {
                                    p.c(mr4Var);
                                }
                                i15++;
                                z = z4 ? 1 : 0;
                            }
                        }
                        int i16 = z;
                        yf9 f = p.f();
                        int i17 = i4 + f.d;
                        int i18 = i12;
                        mr4[] mr4VarArr = new mr4[i17];
                        int[] iArr5 = new int[i17];
                        if (r29 != 0) {
                            mr4VarArr[i14] = f9cVar.d[i14];
                            iArr5[i14] = 5;
                            i5 = i16;
                        } else {
                            i5 = i14;
                        }
                        os5 p2 = rs5.p();
                        for (int i19 = i14; i19 < f.d; i19++) {
                            mr4 mr4Var2 = (mr4) f.get(i19);
                            mr4VarArr[i5] = mr4Var2;
                            iArr5[i5] = 3;
                            p2.c(mr4Var2);
                            i5++;
                        }
                        yf9 f2 = p2.f();
                        if (!this.L.d || r29 == 0) {
                            sm8Var = null;
                        } else {
                            tm8 tm8Var = this.y;
                            sm8Var = new sm8(tm8Var, tm8Var.a);
                        }
                        y73 y73Var = this.L;
                        int i20 = this.M;
                        int[] iArr6 = b83Var.a;
                        long d = y73Var.d(i20);
                        List list = y73Var.b(i20).c;
                        int i21 = i14;
                        while (true) {
                            if (i21 >= iArr6.length) {
                                iArr3 = iArr4;
                                j2 = -9223372036854775807L;
                                break;
                            }
                            List list2 = ((fa) list.get(iArr6[i21])).c;
                            iArr3 = iArr4;
                            for (int i22 = i14; i22 < list2.size(); i22++) {
                                i83 b2 = ((li9) list2.get(i22)).b();
                                if (b2 != null && b2.W(d) != 0) {
                                    j2 = b2.f(b2.C(j, d));
                                    break;
                                }
                            }
                            i21++;
                            iArr4 = iArr3;
                        }
                        long j3 = j2;
                        if (this.O) {
                            y73 y73Var2 = this.L;
                            int i23 = this.M;
                            int[] iArr7 = b83Var.a;
                            List list3 = y73Var2.b(i23).c;
                            os5 p3 = rs5.p();
                            int length = iArr7.length;
                            for (int i24 = i14; i24 < length; i24++) {
                                p3.d(((fa) list3.get(iArr7[i24])).c);
                            }
                            yf9 f3 = p3.f();
                            for (int i25 = i14; i25 < f94Var2.length(); i25++) {
                                mr4 mr4Var3 = ((li9) f3.get(f94Var2.j(i25))).a;
                                if (!uk7.a(mr4Var3.t, mr4Var3.l)) {
                                    r13 = i16;
                                    break;
                                }
                            }
                        }
                        r13 = i14;
                        aj2 aj2Var = this.b;
                        cf6 cf6Var = this.n;
                        y73 y73Var3 = this.L;
                        ofa ofaVar = this.f;
                        int i26 = this.M;
                        int[] iArr8 = b83Var.a;
                        int i27 = b83Var.b;
                        long j4 = this.h;
                        hac hacVar = this.c;
                        g93 createDataSource = ((e93) aj2Var.b).createDataSource();
                        if (hacVar != null) {
                            createDataSource.addTransferListener(hacVar);
                        }
                        i3 = i18;
                        sm8 sm8Var2 = sm8Var;
                        iArr2 = iArr3;
                        lj2 lj2Var = new lj2(b83Var.b, iArr5, mr4VarArr, new oc3((m41) aj2Var.c, cf6Var, y73Var3, ofaVar, i26, iArr8, f94Var2, i27, createDataSource, j4, r29, f2, sm8Var), this, this.r, j, this.d, this.G, this.e, this.F, r13, j3, null);
                        long j5 = this.R;
                        if (lj2Var.S) {
                            long j6 = lj2Var.R;
                            if (j6 != Long.MIN_VALUE && (j5 == Long.MIN_VALUE || j5 > j6)) {
                                z2 = true;
                                lj2Var.R = j5;
                                lj2Var.y.K(j5);
                                for (pz9 pz9Var : lj2Var.E) {
                                    pz9Var.K(j5);
                                }
                                i2 = 0;
                                if (z2) {
                                    lj2Var.S = false;
                                    lj2Var.f.g(lj2Var);
                                }
                                synchronized (this) {
                                    this.E.put(lj2Var, sm8Var2);
                                }
                                rz9VarArr[i3] = lj2Var;
                            }
                        }
                        z2 = false;
                        lj2Var.R = j5;
                        lj2Var.y.K(j5);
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
                            rz9VarArr[i3] = new i74((j74) this.N.get(b83Var.d), f94Var2.c().d[i2], this.L.d);
                        }
                    }
                } else {
                    iArr2 = iArr4;
                    i2 = i6;
                    i3 = i12;
                    if (r12 instanceof lj2) {
                        ((lj2) r12).e.i = f94Var2;
                    }
                }
            }
            i12 = i3 + 1;
            f94VarArr2 = f94VarArr;
            i6 = i2;
            iArr4 = iArr2;
            i = -1;
            z = true;
        }
        int[] iArr9 = iArr4;
        ?? r1 = i6;
        int i28 = r1;
        while (i28 < f94VarArr.length) {
            if (rz9VarArr[i28] != null || f94VarArr[i28] == null) {
                iArr = iArr9;
            } else {
                iArr = iArr9;
                b83 b83Var2 = this.w[iArr[i28]];
                if (b83Var2.c != 1) {
                    continue;
                } else {
                    int m2 = m(iArr, i28);
                    if (m2 != -1) {
                        lj2 lj2Var2 = (lj2) rz9VarArr[m2];
                        int i29 = b83Var2.b;
                        boolean[] zArr5 = lj2Var2.d;
                        pz9[] pz9VarArr = lj2Var2.E;
                        for (int i30 = r1; i30 < pz9VarArr.length; i30++) {
                            if (lj2Var2.b[i30] == i29) {
                                q4f.p(!zArr5[i30]);
                                zArr5[i30] = true;
                                pz9VarArr[i30].J(j, true);
                                rz9VarArr[i28] = new kj2(lj2Var2, lj2Var2, pz9VarArr[i30], i30);
                            }
                        }
                        xob.b();
                        return 0L;
                    }
                    rz9VarArr[i28] = new d54();
                }
            }
            i28++;
            iArr9 = iArr;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length2 = rz9VarArr.length;
        for (int i31 = r1; i31 < length2; i31++) {
            ?? r9 = rz9VarArr[i31];
            if (r9 instanceof lj2) {
                lj2 lj2Var3 = (lj2) r9;
                if (this.P) {
                    lj2Var3.P = true;
                }
                arrayList.add(lj2Var3);
            } else if (r9 instanceof i74) {
                arrayList2.add((i74) r9);
            }
        }
        lj2[] lj2VarArr = new lj2[arrayList.size()];
        this.I = lj2VarArr;
        arrayList.toArray(lj2VarArr);
        i74[] i74VarArr = new i74[arrayList2.size()];
        this.J = i74VarArr;
        arrayList2.toArray(i74VarArr);
        il7 il7Var = this.x;
        AbstractList b3 = a1f.b(arrayList, new o41((byte) 4));
        il7Var.getClass();
        this.K = new at2(arrayList, b3);
        if (this.O) {
            this.O = r1;
            this.Q = j;
            if (!this.P) {
                lj2[] lj2VarArr2 = this.I;
                int length3 = lj2VarArr2.length;
                int i32 = r1;
                while (true) {
                    if (i32 >= length3) {
                        break;
                    }
                    if (lj2VarArr2[i32].z()) {
                        this.S = true;
                        lj2[] lj2VarArr3 = this.I;
                        int length4 = lj2VarArr3.length;
                        for (int i33 = r1; i33 < length4; i33++) {
                            lj2VarArr3[i33].Q = true;
                        }
                    } else {
                        i32++;
                    }
                }
            }
        }
        return j;
    }

    @Override // gy6
    public final void d() {
        this.P = true;
    }

    @Override // cfa
    public final long e() {
        return this.K.e();
    }

    @Override // cfa
    public final boolean f() {
        return this.K.f();
    }

    @Override // bfa
    public final void g(cfa cfaVar) {
        this.H.g(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
    
        if (r3 < (((r9.S() + r7) + r10) - 1)) goto L18;
     */
    @Override // gy6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long h(long j, t5a t5aVar) {
        long j2;
        long j3 = j;
        lj2[] lj2VarArr = this.I;
        int length = lj2VarArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            lj2 lj2Var = lj2VarArr[i2];
            if (lj2Var.a == 2) {
                mc3[] mc3VarArr = lj2Var.e.h;
                int length2 = mc3VarArr.length;
                while (i < length2) {
                    mc3 mc3Var = mc3VarArr[i];
                    i83 i83Var = mc3Var.d;
                    long j4 = mc3Var.f;
                    i83 i83Var2 = mc3Var.d;
                    if (i83Var != null) {
                        long c = mc3Var.c();
                        if (c != 0) {
                            i83Var2.getClass();
                            long C = i83Var2.C(j3, mc3Var.e) + j4;
                            long e = mc3Var.e(C);
                            if (e < j3) {
                                if (c != -1) {
                                    i83Var2.getClass();
                                }
                                j2 = mc3Var.e(C + 1);
                                return t5aVar.a(j3, e, j2);
                            }
                            j2 = e;
                            return t5aVar.a(j3, e, j2);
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

    @Override // gy6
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
    @Override // gy6
    public final long k(long j) {
        int i;
        oh0 oh0Var;
        boolean J;
        int i2;
        boolean z;
        oh0 oh0Var2;
        lj2[] lj2VarArr = this.I;
        int length = lj2VarArr.length;
        boolean z2 = false;
        int i3 = 0;
        while (i3 < length) {
            lj2 lj2Var = lj2VarArr[i3];
            pz9[] pz9VarArr = lj2Var.E;
            pz9 pz9Var = lj2Var.y;
            z17 z17Var = lj2Var.r;
            ?? r14 = lj2Var.w;
            lj2Var.K = j;
            lj2Var.N = z2;
            lj2Var.O = z2;
            if (lj2Var.y()) {
                lj2Var.J = j;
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
                    J = pz9Var.I(oh0Var.d(0));
                } else {
                    long e = lj2Var.e();
                    J = pz9Var.J(j, e == Long.MIN_VALUE || j < e);
                }
                if (!J || (oh0Var2 = lj2Var.M) == null) {
                    i2 = 0;
                } else {
                    i2 = 0;
                    if (oh0Var2.d(0) <= pz9Var.v()) {
                        J = false;
                    }
                }
                if (J) {
                    lj2Var.L = lj2Var.B(pz9Var.v(), i2);
                    for (pz9 pz9Var2 : pz9VarArr) {
                        pz9Var2.J(j, true);
                    }
                } else {
                    lj2Var.J = j;
                    lj2Var.S = false;
                    r14.clear();
                    lj2Var.L = 0;
                    if (z17Var.Z()) {
                        pz9Var.l();
                        for (pz9 pz9Var3 : pz9VarArr) {
                            pz9Var3.l();
                        }
                        z17Var.w();
                    } else {
                        z17Var.d = null;
                        z = false;
                        pz9Var.G(false);
                        for (pz9 pz9Var4 : lj2Var.E) {
                            pz9Var4.G(false);
                        }
                    }
                }
                z = false;
            }
            i3 = i + 1;
            z2 = z;
        }
        i74[] i74VarArr = this.J;
        int length2 = i74VarArr.length;
        for (?? r5 = z2; r5 < length2; r5++) {
            i74 i74Var = i74VarArr[r5];
            int b = wjc.b(i74Var.c, j, true);
            i74Var.h = b;
            i74Var.n = (i74Var.d && b == i74Var.c.length) ? j : -9223372036854775807L;
        }
        return j;
    }

    @Override // gy6
    public final void l(long j) {
        for (lj2 lj2Var : this.I) {
            pz9 pz9Var = lj2Var.y;
            if (!lj2Var.y()) {
                int i = pz9Var.q;
                pz9Var.k(j, true);
                int i2 = pz9Var.q;
                if (i2 > i) {
                    long r = pz9Var.r();
                    int i3 = 0;
                    while (true) {
                        pz9[] pz9VarArr = lj2Var.E;
                        if (i3 >= pz9VarArr.length) {
                            break;
                        }
                        pz9VarArr[i3].k(r, lj2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(lj2Var.B(i2, 0), lj2Var.L);
                if (min > 0) {
                    wjc.Y(0, min, lj2Var.w);
                    lj2Var.L -= min;
                }
            }
        }
    }

    public final int m(int[] iArr, int i) {
        int i2 = iArr[i];
        if (i2 != -1) {
            b83[] b83VarArr = this.w;
            int i3 = b83VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && b83VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    @Override // gy6
    public final long n() {
        if (!this.S) {
            return -9223372036854775807L;
        }
        boolean z = false;
        for (lj2 lj2Var : this.I) {
            lj2Var.getClass();
            try {
                boolean z2 = lj2Var.O;
                lj2Var.O = false;
                z |= z2;
            } catch (Throwable th) {
                lj2Var.O = false;
                throw th;
            }
        }
        lj2[] lj2VarArr = this.I;
        int length = lj2VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                this.S = false;
                for (lj2 lj2Var2 : this.I) {
                    lj2Var2.Q = false;
                }
            } else {
                if (lj2VarArr[i].z()) {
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

    @Override // gy6
    public final void o(fy6 fy6Var, long j) {
        this.H = fy6Var;
        fy6Var.a(this);
    }

    @Override // gy6
    public final g9c q() {
        return this.s;
    }

    @Override // cfa
    public final boolean r(if6 if6Var) {
        return this.K.r(if6Var);
    }

    @Override // cfa
    public final long s() {
        return this.K.s();
    }

    @Override // cfa
    public final void t(long j) {
        int i;
        lj2[] lj2VarArr = this.I;
        int length = lj2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            lj2 lj2Var = lj2VarArr[i2];
            if (!lj2Var.r.Z()) {
                long d = this.L.d(this.M);
                pz9 pz9Var = lj2Var.y;
                q4f.p(!lj2Var.r.Z());
                if (!lj2Var.y() && d != -9223372036854775807L && !lj2Var.w.isEmpty()) {
                    oh0 w = lj2Var.w();
                    long j2 = w.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = w.n;
                    }
                    if (j2 > d) {
                        long s = pz9Var.s();
                        if (s > d) {
                            pz9Var.m(Math.max(d, pz9Var.t() + 1));
                            pz9[] pz9VarArr = lj2Var.E;
                            int length2 = pz9VarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                pz9 pz9Var2 = pz9VarArr[i3];
                                pz9Var2.m(Math.max(d, pz9Var2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            lj2Var.h.B(d, lj2Var.a, s);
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
