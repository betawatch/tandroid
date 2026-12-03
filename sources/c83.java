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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class c83 implements ux6, uda {
    public static final Pattern T = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern U = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final wp F;
    public final nt3 G;
    public tx6 H;
    public zs2 K;
    public y73 L;
    public int M;
    public List N;
    public boolean P;
    public long Q;
    public final long R;
    public boolean S;
    public final int a;
    public final aj2 b;
    public final t8c c;
    public final qt3 d;
    public final rdf e;
    public final hea f;
    public final long h;
    public final re6 n;
    public final o17 r;
    public final s7c s;
    public final b83[] w;
    public final xk7 x;
    public final ml8 y;
    public boolean O = true;
    public lj2[] I = new lj2[0];
    public i74[] J = new i74[0];
    public final IdentityHashMap E = new IdentityHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public c83(int i, y73 y73Var, hea heaVar, int i2, aj2 aj2Var, t8c t8cVar, qt3 qt3Var, nt3 nt3Var, rdf rdfVar, wp wpVar, long j, re6 re6Var, o17 o17Var, xk7 xk7Var, sfd sfdVar, ol8 ol8Var) {
        int i3;
        int[][] iArr;
        boolean[] zArr;
        dr4[][] dr4VarArr;
        dr4[] dr4VarArr2;
        sg3 g;
        Integer num;
        aj2 aj2Var2 = aj2Var;
        qt3 qt3Var2 = qt3Var;
        this.a = i;
        this.L = y73Var;
        this.f = heaVar;
        this.M = i2;
        this.b = aj2Var2;
        this.c = t8cVar;
        this.d = qt3Var2;
        this.G = nt3Var;
        this.e = rdfVar;
        this.F = wpVar;
        this.h = j;
        this.n = re6Var;
        this.r = o17Var;
        this.x = xk7Var;
        boolean z = true;
        this.y = new ml8(y73Var, sfdVar, o17Var);
        int i4 = 0;
        xk7Var.getClass();
        hs5 hs5Var = js5.b;
        te9 te9Var = te9.e;
        this.K = new zs2(te9Var, te9Var);
        vb8 b = y73Var.b(i2);
        List list = b.d;
        this.N = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(uze.a(size));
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
            sg3 g2 = g("http://dashif.org/guidelines/trickmode", list3);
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
            int[] e = uwe.e((Collection) arrayList.get(i8));
            iArr2[i8] = e;
            Arrays.sort(e);
        }
        boolean[] zArr2 = new boolean[size2];
        dr4[][] dr4VarArr3 = new dr4[size2][];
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
                    dr4VarArr = dr4VarArr3;
                    dr4VarArr2 = new dr4[0];
                    break;
                }
                int i14 = iArr4[i13];
                fa faVar2 = (fa) list2.get(i14);
                List list8 = ((fa) list2.get(i14)).d;
                int[] iArr5 = iArr4;
                int i15 = 0;
                while (i15 < list8.size()) {
                    sg3 sg3Var = (sg3) list8.get(i15);
                    zArr = zArr2;
                    dr4VarArr = dr4VarArr3;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(sg3Var.a)) {
                        cr4 cr4Var = new cr4();
                        cr4Var.s = jk7.n("application/cea-608");
                        cr4Var.a = ny6.p(new StringBuilder(), faVar2.a, ":cea608");
                        dr4VarArr2 = p(sg3Var, T, new dr4(cr4Var));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(sg3Var.a)) {
                        cr4 cr4Var2 = new cr4();
                        cr4Var2.s = jk7.n("application/cea-708");
                        cr4Var2.a = ny6.p(new StringBuilder(), faVar2.a, ":cea708");
                        dr4VarArr2 = p(sg3Var, U, new dr4(cr4Var2));
                        break;
                    }
                    i15++;
                    dr4VarArr3 = dr4VarArr;
                    zArr2 = zArr;
                }
                i13++;
                iArr4 = iArr5;
            }
            dr4VarArr[i9] = dr4VarArr2;
            i10 += dr4VarArr2.length;
            i9++;
            dr4VarArr3 = dr4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        dr4[][] dr4VarArr4 = dr4VarArr3;
        int size3 = list.size() + i10 + size2;
        r7c[] r7cVarArr = new r7c[size3];
        b83[] b83VarArr = new b83[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((fa) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            dr4[] dr4VarArr5 = new dr4[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                dr4 dr4Var = ((fh9) arrayList3.get(i19)).a;
                int i21 = i16;
                cr4 a = dr4Var.a();
                a.W = qt3Var2.x(dr4Var);
                dr4VarArr5[i19] = new dr4(a);
                i19++;
                size2 = i20;
                i16 = i21;
            }
            int i22 = size2;
            int i23 = i16;
            fa faVar3 = (fa) list2.get(iArr7[0]);
            long j2 = faVar3.a;
            String l = j2 != -1 ? Long.toString(j2) : dn9.k(i17, "unset:");
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = dr4VarArr4[i17].length != 0 ? i3 : -1;
            m(aj2Var2, dr4VarArr5);
            List list9 = list2;
            r7cVarArr[i23] = new r7c(l, dr4VarArr5);
            int i26 = i23;
            b83VarArr[i26] = new b83(faVar3.b, 0, iArr7, i23, i24, i25, dr4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String o = jg4.o(l, ":emsg");
                cr4 cr4Var3 = new cr4();
                cr4Var3.a = o;
                cr4Var3.s = jk7.n("application/x-emsg");
                cr4Var3.m = l;
                dr4[] dr4VarArr6 = new dr4[z3];
                dr4VarArr6[0] = new dr4(cr4Var3);
                r7cVarArr[i24] = new r7c(o, dr4VarArr6);
                b83 b83Var = new b83(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                b83VarArr[i24] = b83Var;
                i27 = -1;
            }
            if (i25 != i27) {
                dr4[] dr4VarArr7 = dr4VarArr4[i17];
                m(aj2Var2, dr4VarArr7);
                int i28 = 0;
                while (i28 < dr4VarArr7.length) {
                    dr4 dr4Var2 = dr4VarArr7[i28];
                    dr4[] dr4VarArr8 = dr4VarArr4[i17];
                    cr4 a2 = dr4Var2.a();
                    a2.m = l;
                    int i29 = i26;
                    dr4VarArr8[i28] = new dr4(a2);
                    b83VarArr[i25] = new b83(3, 1, iArr7, i29, -1, -1, -1, -1, dr4Var2);
                    r7cVarArr[i25] = new r7c(l + ":cc:" + i28, dr4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += dr4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            aj2Var2 = aj2Var;
            qt3Var2 = qt3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            j74 j74Var = (j74) list.get(i30);
            cr4 cr4Var4 = new cr4();
            cr4Var4.a = j74Var.a();
            cr4Var4.s = jk7.n("application/x-emsg");
            r7cVarArr[i16] = new r7c(j74Var.a() + ":" + i30, new dr4(cr4Var4));
            b83VarArr[i16] = new b83(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new s7c(r7cVarArr), b83VarArr);
        this.s = (s7c) create.first;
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
            dr4 dr4Var = ((fh9) list.get(0)).a;
            dr4 dr4Var2 = ((fh9) list2.get(0)).a;
            int i3 = dr4Var.f & (-16385);
            int i4 = dr4Var2.f & (-16385);
            if (Objects.equals(dr4Var.d, dr4Var2.d) && i3 == i4) {
                return true;
            }
        }
        return false;
    }

    public static sg3 g(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            sg3 sg3Var = (sg3) list.get(i);
            if (str.equals(sg3Var.a)) {
                return sg3Var;
            }
        }
        return null;
    }

    public static void m(aj2 aj2Var, dr4[] dr4VarArr) {
        for (int i = 0; i < dr4VarArr.length; i++) {
            dr4 dr4Var = dr4VarArr[i];
            l41 l41Var = (l41) aj2Var.c;
            if (l41Var.b && ((mpf) l41Var.c).k(dr4Var)) {
                cr4 a = dr4Var.a();
                String str = dr4Var.l;
                a.s = jk7.n("application/x-media3-cues");
                a.T = ((mpf) l41Var.c).B(dr4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(dr4Var.t);
                sb.append(str != null ? " ".concat(str) : "");
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                dr4Var = new dr4(a);
            }
            dr4VarArr[i] = dr4Var;
        }
    }

    public static dr4[] p(sg3 sg3Var, Pattern pattern, dr4 dr4Var) {
        String str = sg3Var.b;
        if (str == null) {
            return new dr4[]{dr4Var};
        }
        String str2 = hic.a;
        String[] split = str.split(";", -1);
        dr4[] dr4VarArr = new dr4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new dr4[]{dr4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            cr4 a = dr4Var.a();
            a.a = dr4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            dr4VarArr[i] = new dr4(a);
        }
        return dr4VarArr;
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
    @Override // ux6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(f94[] f94VarArr, boolean[] zArr, ky9[] ky9VarArr, boolean[] zArr2, long j) {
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
                ?? r4 = ky9VarArr[i8];
                if (r4 instanceof lj2) {
                    ((lj2) r4).C(this);
                } else if (r4 instanceof kj2) {
                    kj2 kj2Var = (kj2) r4;
                    boolean[] zArr3 = kj2Var.e.d;
                    int i9 = kj2Var.c;
                    w2f.p(zArr3[i9]);
                    zArr3[i9] = false;
                }
                ky9VarArr[i8] = null;
            }
        }
        int i10 = 0;
        while (true) {
            z = true;
            if (i10 >= f94VarArr2.length) {
                break;
            }
            ?? r42 = ky9VarArr[i10];
            if ((r42 instanceof c54) || (r42 instanceof kj2)) {
                int i11 = i(iArr4, i10);
                if (i11 == -1) {
                    z3 = ky9VarArr[i10] instanceof c54;
                } else {
                    ?? r10 = ky9VarArr[i10];
                    z3 = (r10 instanceof kj2) && ((kj2) r10).a == ky9VarArr[i11];
                }
                if (!z3) {
                    ?? r43 = ky9VarArr[i10];
                    if (r43 instanceof kj2) {
                        kj2 kj2Var2 = (kj2) r43;
                        boolean[] zArr4 = kj2Var2.e.d;
                        int i12 = kj2Var2.c;
                        w2f.p(zArr4[i12]);
                        zArr4[i12] = false;
                    }
                    ky9VarArr[i10] = null;
                }
            }
            i10++;
        }
        int i13 = 0;
        while (i13 < f94VarArr2.length) {
            f94 f94Var2 = f94VarArr2[i13];
            if (f94Var2 == null) {
                iArr2 = iArr4;
                i2 = i6;
                i3 = i13;
            } else {
                ?? r12 = ky9VarArr[i13];
                if (r12 == null) {
                    zArr2[i13] = z;
                    b83 b83Var = this.w[iArr4[i13]];
                    byte b = b83Var.c;
                    if (b == 0) {
                        int i14 = b83Var.f;
                        ?? r29 = i14 != i ? z ? 1 : 0 : i6;
                        if (r29 != 0) {
                            r7cVar = this.s.a(i14);
                            i4 = z ? 1 : 0;
                        } else {
                            i4 = i6;
                            r7cVar = null;
                        }
                        gs5 p = js5.p();
                        int i15 = i6;
                        if (b83Var.g != i) {
                            int i16 = i15;
                            z = z;
                            while (i16 < b83Var.h) {
                                b83[] b83VarArr = this.w;
                                boolean z4 = z == true ? 1 : 0;
                                dr4 dr4Var = b83VarArr[b83Var.g + i16].i;
                                if (dr4Var != null) {
                                    p.c(dr4Var);
                                }
                                i16++;
                                z = z4 ? 1 : 0;
                            }
                        }
                        int i17 = z;
                        te9 f = p.f();
                        int i18 = i4 + f.d;
                        int i19 = i13;
                        dr4[] dr4VarArr = new dr4[i18];
                        int[] iArr5 = new int[i18];
                        if (r29 != 0) {
                            dr4VarArr[i15] = r7cVar.d[i15];
                            iArr5[i15] = 5;
                            i5 = i17;
                        } else {
                            i5 = i15;
                        }
                        gs5 p2 = js5.p();
                        for (int i20 = i15; i20 < f.d; i20++) {
                            dr4 dr4Var2 = (dr4) f.get(i20);
                            dr4VarArr[i5] = dr4Var2;
                            iArr5[i5] = 3;
                            p2.c(dr4Var2);
                            i5++;
                        }
                        te9 f2 = p2.f();
                        if (!this.L.d || r29 == 0) {
                            ll8Var = null;
                        } else {
                            ml8 ml8Var = this.y;
                            ll8Var = new ll8(ml8Var, ml8Var.a);
                        }
                        y73 y73Var = this.L;
                        int i21 = this.M;
                        int[] iArr6 = b83Var.a;
                        long d = y73Var.d(i21);
                        List list = y73Var.b(i21).c;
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
                                i83 b2 = ((fh9) list2.get(i23)).b();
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
                            y73 y73Var2 = this.L;
                            int i24 = this.M;
                            int[] iArr7 = b83Var.a;
                            List list3 = y73Var2.b(i24).c;
                            gs5 p3 = js5.p();
                            int length = iArr7.length;
                            for (int i25 = i15; i25 < length; i25++) {
                                p3.d(((fa) list3.get(iArr7[i25])).c);
                            }
                            te9 f3 = p3.f();
                            for (int i26 = i15; i26 < f94Var2.length(); i26++) {
                                dr4 dr4Var3 = ((fh9) f3.get(f94Var2.j(i26))).a;
                                if (!jk7.a(dr4Var3.t, dr4Var3.l)) {
                                    r13 = i17;
                                    break;
                                }
                            }
                        }
                        r13 = i15;
                        aj2 aj2Var = this.b;
                        re6 re6Var = this.n;
                        y73 y73Var3 = this.L;
                        hea heaVar = this.f;
                        int i27 = this.M;
                        int[] iArr8 = b83Var.a;
                        int i28 = b83Var.b;
                        long j4 = this.h;
                        t8c t8cVar = this.c;
                        g93 createDataSource = ((e93) aj2Var.b).createDataSource();
                        if (t8cVar != null) {
                            createDataSource.addTransferListener(t8cVar);
                        }
                        i3 = i19;
                        ll8 ll8Var2 = ll8Var;
                        iArr2 = iArr3;
                        lj2 lj2Var = new lj2(b83Var.b, iArr5, dr4VarArr, new oc3((l41) aj2Var.c, re6Var, y73Var3, heaVar, i27, iArr8, f94Var2, i28, createDataSource, j4, r29, f2, ll8Var), this, this.r, j, this.d, this.G, this.e, this.F, r13, j3, null);
                        long j5 = this.R;
                        if (lj2Var.S) {
                            long j6 = lj2Var.R;
                            if (j6 != Long.MIN_VALUE && (j5 == Long.MIN_VALUE || j5 > j6)) {
                                z2 = true;
                                lj2Var.R = j5;
                                lj2Var.y.K(j5);
                                for (iy9 iy9Var : lj2Var.E) {
                                    iy9Var.K(j5);
                                }
                                i2 = 0;
                                if (z2) {
                                    lj2Var.S = false;
                                    lj2Var.f.t(lj2Var);
                                }
                                synchronized (this) {
                                    this.E.put(lj2Var, ll8Var2);
                                }
                                ky9VarArr[i3] = lj2Var;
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
                        i3 = i13;
                        if (b == 2) {
                            ky9VarArr[i3] = new i74((j74) this.N.get(b83Var.d), f94Var2.c().d[i2], this.L.d);
                        }
                    }
                } else {
                    iArr2 = iArr4;
                    i2 = i6;
                    i3 = i13;
                    if (r12 instanceof lj2) {
                        ((lj2) r12).e.i = f94Var2;
                    }
                }
            }
            i13 = i3 + 1;
            f94VarArr2 = f94VarArr;
            i6 = i2;
            iArr4 = iArr2;
            i = -1;
            z = true;
        }
        int[] iArr9 = iArr4;
        ?? r1 = i6;
        int i29 = r1;
        while (i29 < f94VarArr.length) {
            if (ky9VarArr[i29] != null || f94VarArr[i29] == null) {
                iArr = iArr9;
            } else {
                iArr = iArr9;
                b83 b83Var2 = this.w[iArr[i29]];
                if (b83Var2.c != 1) {
                    continue;
                } else {
                    int i30 = i(iArr, i29);
                    if (i30 != -1) {
                        lj2 lj2Var2 = (lj2) ky9VarArr[i30];
                        int i31 = b83Var2.b;
                        boolean[] zArr5 = lj2Var2.d;
                        iy9[] iy9VarArr = lj2Var2.E;
                        for (int i32 = r1; i32 < iy9VarArr.length; i32++) {
                            if (lj2Var2.b[i32] == i31) {
                                w2f.p(!zArr5[i32]);
                                zArr5[i32] = true;
                                iy9VarArr[i32].J(j, true);
                                ky9VarArr[i29] = new kj2(lj2Var2, lj2Var2, iy9VarArr[i32], i32);
                            }
                        }
                        knb.c();
                        return 0L;
                    }
                    ky9VarArr[i29] = new c54();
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
        xk7 xk7Var = this.x;
        AbstractList b3 = kze.b(arrayList, new n41((byte) 4));
        xk7Var.getClass();
        this.K = new zs2(arrayList, b3);
        if (this.O) {
            this.O = r1;
            this.Q = j;
            if (!this.P) {
                lj2[] lj2VarArr2 = this.I;
                int length3 = lj2VarArr2.length;
                int i34 = r1;
                while (true) {
                    if (i34 >= length3) {
                        break;
                    }
                    if (lj2VarArr2[i34].z()) {
                        this.S = true;
                        lj2[] lj2VarArr3 = this.I;
                        int length4 = lj2VarArr3.length;
                        for (int i35 = r1; i35 < length4; i35++) {
                            lj2VarArr3[i35].Q = true;
                        }
                    } else {
                        i34++;
                    }
                }
            }
        }
        return j;
    }

    @Override // ux6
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
    @Override // ux6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long h(long j, l4a l4aVar) {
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
                            long w = i83Var2.w(j3, mc3Var.e) + j4;
                            long e = mc3Var.e(w);
                            if (e < j3) {
                                if (c != -1) {
                                    i83Var2.getClass();
                                }
                                j2 = mc3Var.e(w + 1);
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

    @Override // ux6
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
    @Override // ux6
    public final long k(long j) {
        int i;
        nh0 nh0Var;
        boolean J;
        int i2;
        boolean z;
        nh0 nh0Var2;
        lj2[] lj2VarArr = this.I;
        int length = lj2VarArr.length;
        boolean z2 = false;
        int i3 = 0;
        while (i3 < length) {
            lj2 lj2Var = lj2VarArr[i3];
            iy9[] iy9VarArr = lj2Var.E;
            iy9 iy9Var = lj2Var.y;
            o17 o17Var = lj2Var.r;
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
                    nh0Var = (nh0) r14.get(r15);
                    long j2 = nh0Var.h;
                    i = i3;
                    if (j2 == j && nh0Var.w == -9223372036854775807L) {
                        break;
                    }
                    if (j2 > j) {
                        break;
                    }
                    r15++;
                    i3 = i;
                }
                nh0Var = null;
                if (nh0Var != null) {
                    J = iy9Var.I(nh0Var.d(0));
                } else {
                    long e = lj2Var.e();
                    J = iy9Var.J(j, e == Long.MIN_VALUE || j < e);
                }
                if (!J || (nh0Var2 = lj2Var.M) == null) {
                    i2 = 0;
                } else {
                    i2 = 0;
                    if (nh0Var2.d(0) <= iy9Var.v()) {
                        J = false;
                    }
                }
                if (J) {
                    lj2Var.L = lj2Var.B(iy9Var.v(), i2);
                    for (iy9 iy9Var2 : iy9VarArr) {
                        iy9Var2.J(j, true);
                    }
                } else {
                    lj2Var.J = j;
                    lj2Var.S = false;
                    r14.clear();
                    lj2Var.L = 0;
                    if (o17Var.Z()) {
                        iy9Var.l();
                        for (iy9 iy9Var3 : iy9VarArr) {
                            iy9Var3.l();
                        }
                        o17Var.w();
                    } else {
                        o17Var.d = null;
                        z = false;
                        iy9Var.G(false);
                        for (iy9 iy9Var4 : lj2Var.E) {
                            iy9Var4.G(false);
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
            int b = hic.b(i74Var.c, j, true);
            i74Var.h = b;
            i74Var.n = (i74Var.d && b == i74Var.c.length) ? j : -9223372036854775807L;
        }
        return j;
    }

    @Override // ux6
    public final void l(long j) {
        for (lj2 lj2Var : this.I) {
            iy9 iy9Var = lj2Var.y;
            if (!lj2Var.y()) {
                int i = iy9Var.q;
                iy9Var.k(j, true);
                int i2 = iy9Var.q;
                if (i2 > i) {
                    long r = iy9Var.r();
                    int i3 = 0;
                    while (true) {
                        iy9[] iy9VarArr = lj2Var.E;
                        if (i3 >= iy9VarArr.length) {
                            break;
                        }
                        iy9VarArr[i3].k(r, lj2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(lj2Var.B(i2, 0), lj2Var.L);
                if (min > 0) {
                    hic.Y(0, min, lj2Var.w);
                    lj2Var.L -= min;
                }
            }
        }
    }

    @Override // ux6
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

    @Override // ux6
    public final void o(tx6 tx6Var, long j) {
        this.H = tx6Var;
        tx6Var.a(this);
    }

    @Override // ux6
    public final s7c q() {
        return this.s;
    }

    @Override // vda
    public final boolean r(xe6 xe6Var) {
        return this.K.r(xe6Var);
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
        lj2[] lj2VarArr = this.I;
        int length = lj2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            lj2 lj2Var = lj2VarArr[i2];
            if (!lj2Var.r.Z()) {
                long d = this.L.d(this.M);
                iy9 iy9Var = lj2Var.y;
                w2f.p(!lj2Var.r.Z());
                if (!lj2Var.y() && d != -9223372036854775807L && !lj2Var.w.isEmpty()) {
                    nh0 v = lj2Var.v();
                    long j2 = v.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = v.n;
                    }
                    if (j2 > d) {
                        long s = iy9Var.s();
                        if (s > d) {
                            iy9Var.m(Math.max(d, iy9Var.t() + 1));
                            iy9[] iy9VarArr = lj2Var.E;
                            int length2 = iy9VarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                iy9 iy9Var2 = iy9VarArr[i3];
                                iy9Var2.m(Math.max(d, iy9Var2.t() + 1));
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
        this.K.u(j);
    }
}
