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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class l73 implements vv6, aba {
    public static final Pattern T = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern U = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final kq F;
    public final us3 G;
    public uv6 H;
    public ks2 K;
    public h73 L;
    public int M;
    public List N;
    public boolean P;
    public long Q;
    public final long R;
    public boolean S;
    public final int a;
    public final si2 b;
    public final w5c c;
    public final xs3 d;
    public final iaf e;
    public final nba f;
    public final long h;
    public final qc6 n;
    public final oz6 r;
    public final v4c s;
    public final k73[] w;
    public final vi7 x;
    public final ri8 y;
    public boolean O = true;
    public dj2[] I = new dj2[0];
    public l64[] J = new l64[0];
    public final IdentityHashMap E = new IdentityHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public l73(int i, h73 h73Var, nba nbaVar, int i2, si2 si2Var, w5c w5cVar, xs3 xs3Var, us3 us3Var, iaf iafVar, kq kqVar, long j, qc6 qc6Var, oz6 oz6Var, vi7 vi7Var, p15 p15Var, ti8 ti8Var) {
        int i3;
        int[][] iArr;
        boolean[] zArr;
        np4[][] np4VarArr;
        np4[] np4VarArr2;
        cg3 g;
        Integer num;
        si2 si2Var2 = si2Var;
        xs3 xs3Var2 = xs3Var;
        this.a = i;
        this.L = h73Var;
        this.f = nbaVar;
        this.M = i2;
        this.b = si2Var2;
        this.c = w5cVar;
        this.d = xs3Var2;
        this.G = us3Var;
        this.e = iafVar;
        this.F = kqVar;
        this.h = j;
        this.n = qc6Var;
        this.r = oz6Var;
        this.x = vi7Var;
        boolean z = true;
        this.y = new ri8(h73Var, p15Var, oz6Var);
        int i4 = 0;
        vi7Var.getClass();
        iq5 iq5Var = kq5.b;
        bc9 bc9Var = bc9.e;
        this.K = new ks2(bc9Var, bc9Var);
        e98 b = h73Var.b(i2);
        List list = b.d;
        this.N = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(iwe.a(size));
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
            cg3 g2 = g("http://dashif.org/guidelines/trickmode", list3);
            g2 = g2 == null ? g("http://dashif.org/guidelines/trickmode", list4) : g2;
            int intValue = (g2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(g2.b)))) == null || !b(faVar, (fa) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (g = g("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = g.b;
                String str2 = ifc.a;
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
            int[] e = ite.e((Collection) arrayList.get(i8));
            iArr2[i8] = e;
            Arrays.sort(e);
        }
        boolean[] zArr2 = new boolean[size2];
        np4[][] np4VarArr3 = new np4[size2][];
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
                    if (!((oe9) list7.get(i12)).d.isEmpty()) {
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
                    np4VarArr = np4VarArr3;
                    np4VarArr2 = new np4[0];
                    break;
                }
                int i14 = iArr4[i13];
                fa faVar2 = (fa) list2.get(i14);
                List list8 = ((fa) list2.get(i14)).d;
                int[] iArr5 = iArr4;
                int i15 = 0;
                while (i15 < list8.size()) {
                    cg3 cg3Var = (cg3) list8.get(i15);
                    zArr = zArr2;
                    np4VarArr = np4VarArr3;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(cg3Var.a)) {
                        mp4 mp4Var = new mp4();
                        mp4Var.s = hi7.n("application/cea-608");
                        mp4Var.a = ow6.p(new StringBuilder(), faVar2.a, ":cea608");
                        np4VarArr2 = p(cg3Var, T, new np4(mp4Var));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(cg3Var.a)) {
                        mp4 mp4Var2 = new mp4();
                        mp4Var2.s = hi7.n("application/cea-708");
                        mp4Var2.a = ow6.p(new StringBuilder(), faVar2.a, ":cea708");
                        np4VarArr2 = p(cg3Var, U, new np4(mp4Var2));
                        break;
                    }
                    i15++;
                    np4VarArr3 = np4VarArr;
                    zArr2 = zArr;
                }
                i13++;
                iArr4 = iArr5;
            }
            np4VarArr[i9] = np4VarArr2;
            i10 += np4VarArr2.length;
            i9++;
            np4VarArr3 = np4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        np4[][] np4VarArr4 = np4VarArr3;
        int size3 = list.size() + i10 + size2;
        u4c[] u4cVarArr = new u4c[size3];
        k73[] k73VarArr = new k73[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((fa) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            np4[] np4VarArr5 = new np4[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                np4 np4Var = ((oe9) arrayList3.get(i19)).a;
                int i21 = i16;
                mp4 a = np4Var.a();
                a.W = xs3Var2.x(np4Var);
                np4VarArr5[i19] = new np4(a);
                i19++;
                size2 = i20;
                i16 = i21;
            }
            int i22 = size2;
            int i23 = i16;
            fa faVar3 = (fa) list2.get(iArr7[0]);
            long j2 = faVar3.a;
            String l = j2 != -1 ? Long.toString(j2) : mk9.k(i17, "unset:");
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = np4VarArr4[i17].length != 0 ? i3 : -1;
            m(si2Var2, np4VarArr5);
            List list9 = list2;
            u4cVarArr[i23] = new u4c(l, np4VarArr5);
            int i26 = i23;
            k73VarArr[i26] = new k73(faVar3.b, 0, iArr7, i23, i24, i25, np4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String o = te4.o(l, ":emsg");
                mp4 mp4Var3 = new mp4();
                mp4Var3.a = o;
                mp4Var3.s = hi7.n("application/x-emsg");
                mp4Var3.m = l;
                np4[] np4VarArr6 = new np4[z3];
                np4VarArr6[0] = new np4(mp4Var3);
                u4cVarArr[i24] = new u4c(o, np4VarArr6);
                k73 k73Var = new k73(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                k73VarArr[i24] = k73Var;
                i27 = -1;
            }
            if (i25 != i27) {
                np4[] np4VarArr7 = np4VarArr4[i17];
                m(si2Var2, np4VarArr7);
                int i28 = 0;
                while (i28 < np4VarArr7.length) {
                    np4 np4Var2 = np4VarArr7[i28];
                    np4[] np4VarArr8 = np4VarArr4[i17];
                    mp4 a2 = np4Var2.a();
                    a2.m = l;
                    int i29 = i26;
                    np4VarArr8[i28] = new np4(a2);
                    k73VarArr[i25] = new k73(3, 1, iArr7, i29, -1, -1, -1, -1, np4Var2);
                    u4cVarArr[i25] = new u4c(l + ":cc:" + i28, np4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += np4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            si2Var2 = si2Var;
            xs3Var2 = xs3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            m64 m64Var = (m64) list.get(i30);
            mp4 mp4Var4 = new mp4();
            mp4Var4.a = m64Var.a();
            mp4Var4.s = hi7.n("application/x-emsg");
            u4cVarArr[i16] = new u4c(m64Var.a() + ":" + i30, new np4(mp4Var4));
            k73VarArr[i16] = new k73(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new v4c(u4cVarArr), k73VarArr);
        this.s = (v4c) create.first;
        this.w = (k73[]) create.second;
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
            np4 np4Var = ((oe9) list.get(0)).a;
            np4 np4Var2 = ((oe9) list2.get(0)).a;
            int i3 = np4Var.f & (-16385);
            int i4 = np4Var2.f & (-16385);
            if (Objects.equals(np4Var.d, np4Var2.d) && i3 == i4) {
                return true;
            }
        }
        return false;
    }

    public static cg3 g(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            cg3 cg3Var = (cg3) list.get(i);
            if (str.equals(cg3Var.a)) {
                return cg3Var;
            }
        }
        return null;
    }

    public static void m(si2 si2Var, np4[] np4VarArr) {
        for (int i = 0; i < np4VarArr.length; i++) {
            np4 np4Var = np4VarArr[i];
            n41 n41Var = (n41) si2Var.c;
            if (n41Var.b && ((dmf) n41Var.c).j(np4Var)) {
                mp4 a = np4Var.a();
                String str = np4Var.l;
                a.s = hi7.n("application/x-media3-cues");
                a.T = ((dmf) n41Var.c).y(np4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(np4Var.t);
                sb.append(str != null ? " ".concat(str) : "");
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                np4Var = new np4(a);
            }
            np4VarArr[i] = np4Var;
        }
    }

    public static np4[] p(cg3 cg3Var, Pattern pattern, np4 np4Var) {
        String str = cg3Var.b;
        if (str == null) {
            return new np4[]{np4Var};
        }
        String str2 = ifc.a;
        String[] split = str.split(";", -1);
        np4[] np4VarArr = new np4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new np4[]{np4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            mp4 a = np4Var.a();
            a.a = np4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            np4VarArr[i] = new np4(a);
        }
        return np4VarArr;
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
    @Override // vv6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(h84[] h84VarArr, boolean[] zArr, tv9[] tv9VarArr, boolean[] zArr2, long j) {
        int i;
        boolean z;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        int i4;
        u4c u4cVar;
        int i5;
        qi8 qi8Var;
        int[] iArr3;
        long j2;
        ?? r13;
        boolean z2;
        boolean z3;
        h84[] h84VarArr2 = h84VarArr;
        int[] iArr4 = new int[h84VarArr2.length];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = -1;
            if (i7 >= h84VarArr2.length) {
                break;
            }
            h84 h84Var = h84VarArr2[i7];
            if (h84Var != null) {
                iArr4[i7] = this.s.b(h84Var.c());
            } else {
                iArr4[i7] = -1;
            }
            i7++;
        }
        for (int i8 = 0; i8 < h84VarArr2.length; i8++) {
            if (h84VarArr2[i8] == null || !zArr[i8]) {
                ?? r4 = tv9VarArr[i8];
                if (r4 instanceof dj2) {
                    ((dj2) r4).C(this);
                } else if (r4 instanceof cj2) {
                    cj2 cj2Var = (cj2) r4;
                    boolean[] zArr3 = cj2Var.e.d;
                    int i9 = cj2Var.c;
                    kze.p(zArr3[i9]);
                    zArr3[i9] = false;
                }
                tv9VarArr[i8] = null;
            }
        }
        int i10 = 0;
        while (true) {
            z = true;
            if (i10 >= h84VarArr2.length) {
                break;
            }
            ?? r42 = tv9VarArr[i10];
            if ((r42 instanceof e44) || (r42 instanceof cj2)) {
                int i11 = i(iArr4, i10);
                if (i11 == -1) {
                    z3 = tv9VarArr[i10] instanceof e44;
                } else {
                    ?? r10 = tv9VarArr[i10];
                    z3 = (r10 instanceof cj2) && ((cj2) r10).a == tv9VarArr[i11];
                }
                if (!z3) {
                    ?? r43 = tv9VarArr[i10];
                    if (r43 instanceof cj2) {
                        cj2 cj2Var2 = (cj2) r43;
                        boolean[] zArr4 = cj2Var2.e.d;
                        int i12 = cj2Var2.c;
                        kze.p(zArr4[i12]);
                        zArr4[i12] = false;
                    }
                    tv9VarArr[i10] = null;
                }
            }
            i10++;
        }
        int i13 = 0;
        while (i13 < h84VarArr2.length) {
            h84 h84Var2 = h84VarArr2[i13];
            if (h84Var2 == null) {
                iArr2 = iArr4;
                i2 = i6;
                i3 = i13;
            } else {
                ?? r12 = tv9VarArr[i13];
                if (r12 == null) {
                    zArr2[i13] = z;
                    k73 k73Var = this.w[iArr4[i13]];
                    byte b = k73Var.c;
                    if (b == 0) {
                        int i14 = k73Var.f;
                        ?? r29 = i14 != i ? z ? 1 : 0 : i6;
                        if (r29 != 0) {
                            u4cVar = this.s.a(i14);
                            i4 = z ? 1 : 0;
                        } else {
                            i4 = i6;
                            u4cVar = null;
                        }
                        hq5 p = kq5.p();
                        int i15 = i6;
                        if (k73Var.g != i) {
                            int i16 = i15;
                            z = z;
                            while (i16 < k73Var.h) {
                                k73[] k73VarArr = this.w;
                                boolean z4 = z == true ? 1 : 0;
                                np4 np4Var = k73VarArr[k73Var.g + i16].i;
                                if (np4Var != null) {
                                    p.c(np4Var);
                                }
                                i16++;
                                z = z4 ? 1 : 0;
                            }
                        }
                        int i17 = z;
                        bc9 f = p.f();
                        int i18 = i4 + f.d;
                        int i19 = i13;
                        np4[] np4VarArr = new np4[i18];
                        int[] iArr5 = new int[i18];
                        if (r29 != 0) {
                            np4VarArr[i15] = u4cVar.d[i15];
                            iArr5[i15] = 5;
                            i5 = i17;
                        } else {
                            i5 = i15;
                        }
                        hq5 p2 = kq5.p();
                        for (int i20 = i15; i20 < f.d; i20++) {
                            np4 np4Var2 = (np4) f.get(i20);
                            np4VarArr[i5] = np4Var2;
                            iArr5[i5] = 3;
                            p2.c(np4Var2);
                            i5++;
                        }
                        bc9 f2 = p2.f();
                        if (!this.L.d || r29 == 0) {
                            qi8Var = null;
                        } else {
                            ri8 ri8Var = this.y;
                            qi8Var = new qi8(ri8Var, ri8Var.a);
                        }
                        h73 h73Var = this.L;
                        int i21 = this.M;
                        int[] iArr6 = k73Var.a;
                        long d = h73Var.d(i21);
                        List list = h73Var.b(i21).c;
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
                                r73 b2 = ((oe9) list2.get(i23)).b();
                                if (b2 != null && b2.W(d) != 0) {
                                    j2 = b2.f(b2.G(j, d));
                                    break;
                                }
                            }
                            i22++;
                            iArr4 = iArr3;
                        }
                        long j3 = j2;
                        if (this.O) {
                            h73 h73Var2 = this.L;
                            int i24 = this.M;
                            int[] iArr7 = k73Var.a;
                            List list3 = h73Var2.b(i24).c;
                            hq5 p3 = kq5.p();
                            int length = iArr7.length;
                            for (int i25 = i15; i25 < length; i25++) {
                                p3.d(((fa) list3.get(iArr7[i25])).c);
                            }
                            bc9 f3 = p3.f();
                            for (int i26 = i15; i26 < h84Var2.length(); i26++) {
                                np4 np4Var3 = ((oe9) f3.get(h84Var2.j(i26))).a;
                                if (!hi7.a(np4Var3.t, np4Var3.l)) {
                                    r13 = i17;
                                    break;
                                }
                            }
                        }
                        r13 = i15;
                        si2 si2Var = this.b;
                        qc6 qc6Var = this.n;
                        h73 h73Var3 = this.L;
                        nba nbaVar = this.f;
                        int i27 = this.M;
                        int[] iArr8 = k73Var.a;
                        int i28 = k73Var.b;
                        long j4 = this.h;
                        w5c w5cVar = this.c;
                        p83 createDataSource = ((n83) si2Var.b).createDataSource();
                        if (w5cVar != null) {
                            createDataSource.addTransferListener(w5cVar);
                        }
                        i3 = i19;
                        qi8 qi8Var2 = qi8Var;
                        iArr2 = iArr3;
                        dj2 dj2Var = new dj2(k73Var.b, iArr5, np4VarArr, new xb3((n41) si2Var.c, qc6Var, h73Var3, nbaVar, i27, iArr8, h84Var2, i28, createDataSource, j4, r29, f2, qi8Var), this, this.r, j, this.d, this.G, this.e, this.F, r13, j3, null);
                        long j5 = this.R;
                        if (dj2Var.S) {
                            long j6 = dj2Var.R;
                            if (j6 != Long.MIN_VALUE && (j5 == Long.MIN_VALUE || j5 > j6)) {
                                z2 = true;
                                dj2Var.R = j5;
                                dj2Var.y.K(j5);
                                for (rv9 rv9Var : dj2Var.E) {
                                    rv9Var.K(j5);
                                }
                                i2 = 0;
                                if (z2) {
                                    dj2Var.S = false;
                                    dj2Var.f.r(dj2Var);
                                }
                                synchronized (this) {
                                    this.E.put(dj2Var, qi8Var2);
                                }
                                tv9VarArr[i3] = dj2Var;
                            }
                        }
                        z2 = false;
                        dj2Var.R = j5;
                        dj2Var.y.K(j5);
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
                            tv9VarArr[i3] = new l64((m64) this.N.get(k73Var.d), h84Var2.c().d[i2], this.L.d);
                        }
                    }
                } else {
                    iArr2 = iArr4;
                    i2 = i6;
                    i3 = i13;
                    if (r12 instanceof dj2) {
                        ((dj2) r12).e.i = h84Var2;
                    }
                }
            }
            i13 = i3 + 1;
            h84VarArr2 = h84VarArr;
            i6 = i2;
            iArr4 = iArr2;
            i = -1;
            z = true;
        }
        int[] iArr9 = iArr4;
        ?? r1 = i6;
        int i29 = r1;
        while (i29 < h84VarArr.length) {
            if (tv9VarArr[i29] != null || h84VarArr[i29] == null) {
                iArr = iArr9;
            } else {
                iArr = iArr9;
                k73 k73Var2 = this.w[iArr[i29]];
                if (k73Var2.c != 1) {
                    continue;
                } else {
                    int i30 = i(iArr, i29);
                    if (i30 != -1) {
                        dj2 dj2Var2 = (dj2) tv9VarArr[i30];
                        int i31 = k73Var2.b;
                        boolean[] zArr5 = dj2Var2.d;
                        rv9[] rv9VarArr = dj2Var2.E;
                        for (int i32 = r1; i32 < rv9VarArr.length; i32++) {
                            if (dj2Var2.b[i32] == i31) {
                                kze.p(!zArr5[i32]);
                                zArr5[i32] = true;
                                rv9VarArr[i32].J(j, true);
                                tv9VarArr[i29] = new cj2(dj2Var2, dj2Var2, rv9VarArr[i32], i32);
                            }
                        }
                        okb.c();
                        return 0L;
                    }
                    tv9VarArr[i29] = new e44();
                }
            }
            i29++;
            iArr9 = iArr;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length2 = tv9VarArr.length;
        for (int i33 = r1; i33 < length2; i33++) {
            ?? r9 = tv9VarArr[i33];
            if (r9 instanceof dj2) {
                dj2 dj2Var3 = (dj2) r9;
                if (this.P) {
                    dj2Var3.P = true;
                }
                arrayList.add(dj2Var3);
            } else if (r9 instanceof l64) {
                arrayList2.add((l64) r9);
            }
        }
        dj2[] dj2VarArr = new dj2[arrayList.size()];
        this.I = dj2VarArr;
        arrayList.toArray(dj2VarArr);
        l64[] l64VarArr = new l64[arrayList2.size()];
        this.J = l64VarArr;
        arrayList2.toArray(l64VarArr);
        vi7 vi7Var = this.x;
        AbstractList b3 = yve.b(arrayList, new p41((byte) 4));
        vi7Var.getClass();
        this.K = new ks2(arrayList, b3);
        if (this.O) {
            this.O = r1;
            this.Q = j;
            if (!this.P) {
                dj2[] dj2VarArr2 = this.I;
                int length3 = dj2VarArr2.length;
                int i34 = r1;
                while (true) {
                    if (i34 >= length3) {
                        break;
                    }
                    if (dj2VarArr2[i34].z()) {
                        this.S = true;
                        dj2[] dj2VarArr3 = this.I;
                        int length4 = dj2VarArr3.length;
                        for (int i35 = r1; i35 < length4; i35++) {
                            dj2VarArr3[i35].Q = true;
                        }
                    } else {
                        i34++;
                    }
                }
            }
        }
        return j;
    }

    @Override // vv6
    public final void d() {
        this.P = true;
    }

    @Override // bba
    public final boolean e() {
        return this.K.e();
    }

    @Override // bba
    public final long f() {
        return this.K.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
    
        if (r3 < (((r9.T() + r7) + r10) - 1)) goto L18;
     */
    @Override // vv6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long h(long j, t1a t1aVar) {
        long j2;
        long j3 = j;
        dj2[] dj2VarArr = this.I;
        int length = dj2VarArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            dj2 dj2Var = dj2VarArr[i2];
            if (dj2Var.a == 2) {
                vb3[] vb3VarArr = dj2Var.e.h;
                int length2 = vb3VarArr.length;
                while (i < length2) {
                    vb3 vb3Var = vb3VarArr[i];
                    r73 r73Var = vb3Var.d;
                    long j4 = vb3Var.f;
                    r73 r73Var2 = vb3Var.d;
                    if (r73Var != null) {
                        long c = vb3Var.c();
                        if (c != 0) {
                            r73Var2.getClass();
                            long G = r73Var2.G(j3, vb3Var.e) + j4;
                            long e = vb3Var.e(G);
                            if (e < j3) {
                                if (c != -1) {
                                    r73Var2.getClass();
                                }
                                j2 = vb3Var.e(G + 1);
                                return t1aVar.a(j3, e, j2);
                            }
                            j2 = e;
                            return t1aVar.a(j3, e, j2);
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
            k73[] k73VarArr = this.w;
            int i3 = k73VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && k73VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    @Override // vv6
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
    @Override // vv6
    public final long k(long j) {
        int i;
        qh0 qh0Var;
        boolean J;
        int i2;
        boolean z;
        qh0 qh0Var2;
        dj2[] dj2VarArr = this.I;
        int length = dj2VarArr.length;
        boolean z2 = false;
        int i3 = 0;
        while (i3 < length) {
            dj2 dj2Var = dj2VarArr[i3];
            rv9[] rv9VarArr = dj2Var.E;
            rv9 rv9Var = dj2Var.y;
            oz6 oz6Var = dj2Var.r;
            ?? r14 = dj2Var.w;
            dj2Var.K = j;
            dj2Var.N = z2;
            dj2Var.O = z2;
            if (dj2Var.y()) {
                dj2Var.J = j;
                z = z2;
                i = i3;
            } else {
                ?? r15 = z2;
                while (true) {
                    if (r15 >= r14.size()) {
                        i = i3;
                        break;
                    }
                    qh0Var = (qh0) r14.get(r15);
                    long j2 = qh0Var.h;
                    i = i3;
                    if (j2 == j && qh0Var.w == -9223372036854775807L) {
                        break;
                    }
                    if (j2 > j) {
                        break;
                    }
                    r15++;
                    i3 = i;
                }
                qh0Var = null;
                if (qh0Var != null) {
                    J = rv9Var.I(qh0Var.e(0));
                } else {
                    long f = dj2Var.f();
                    J = rv9Var.J(j, f == Long.MIN_VALUE || j < f);
                }
                if (!J || (qh0Var2 = dj2Var.M) == null) {
                    i2 = 0;
                } else {
                    i2 = 0;
                    if (qh0Var2.e(0) <= rv9Var.v()) {
                        J = false;
                    }
                }
                if (J) {
                    dj2Var.L = dj2Var.B(rv9Var.v(), i2);
                    for (rv9 rv9Var2 : rv9VarArr) {
                        rv9Var2.J(j, true);
                    }
                } else {
                    dj2Var.J = j;
                    dj2Var.S = false;
                    r14.clear();
                    dj2Var.L = 0;
                    if (oz6Var.X()) {
                        rv9Var.l();
                        for (rv9 rv9Var3 : rv9VarArr) {
                            rv9Var3.l();
                        }
                        oz6Var.v();
                    } else {
                        oz6Var.d = null;
                        z = false;
                        rv9Var.G(false);
                        for (rv9 rv9Var4 : dj2Var.E) {
                            rv9Var4.G(false);
                        }
                    }
                }
                z = false;
            }
            i3 = i + 1;
            z2 = z;
        }
        l64[] l64VarArr = this.J;
        int length2 = l64VarArr.length;
        for (?? r5 = z2; r5 < length2; r5++) {
            l64 l64Var = l64VarArr[r5];
            int b = ifc.b(l64Var.c, j, true);
            l64Var.h = b;
            l64Var.n = (l64Var.d && b == l64Var.c.length) ? j : -9223372036854775807L;
        }
        return j;
    }

    @Override // vv6
    public final void l(long j) {
        for (dj2 dj2Var : this.I) {
            rv9 rv9Var = dj2Var.y;
            if (!dj2Var.y()) {
                int i = rv9Var.q;
                rv9Var.k(j, true);
                int i2 = rv9Var.q;
                if (i2 > i) {
                    long r = rv9Var.r();
                    int i3 = 0;
                    while (true) {
                        rv9[] rv9VarArr = dj2Var.E;
                        if (i3 >= rv9VarArr.length) {
                            break;
                        }
                        rv9VarArr[i3].k(r, dj2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(dj2Var.B(i2, 0), dj2Var.L);
                if (min > 0) {
                    ifc.Y(0, min, dj2Var.w);
                    dj2Var.L -= min;
                }
            }
        }
    }

    @Override // vv6
    public final long n() {
        if (!this.S) {
            return -9223372036854775807L;
        }
        boolean z = false;
        for (dj2 dj2Var : this.I) {
            dj2Var.getClass();
            try {
                boolean z2 = dj2Var.O;
                dj2Var.O = false;
                z |= z2;
            } catch (Throwable th) {
                dj2Var.O = false;
                throw th;
            }
        }
        dj2[] dj2VarArr = this.I;
        int length = dj2VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                this.S = false;
                for (dj2 dj2Var2 : this.I) {
                    dj2Var2.Q = false;
                }
            } else {
                if (dj2VarArr[i].z()) {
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

    @Override // vv6
    public final void o(uv6 uv6Var, long j) {
        this.H = uv6Var;
        uv6Var.a(this);
    }

    @Override // vv6
    public final v4c q() {
        return this.s;
    }

    @Override // aba
    public final void r(bba bbaVar) {
        this.H.r(this);
    }

    @Override // bba
    public final boolean s(wc6 wc6Var) {
        return this.K.s(wc6Var);
    }

    @Override // bba
    public final long t() {
        return this.K.t();
    }

    @Override // bba
    public final void u(long j) {
        int i;
        dj2[] dj2VarArr = this.I;
        int length = dj2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            dj2 dj2Var = dj2VarArr[i2];
            if (!dj2Var.r.X()) {
                long d = this.L.d(this.M);
                rv9 rv9Var = dj2Var.y;
                kze.p(!dj2Var.r.X());
                if (!dj2Var.y() && d != -9223372036854775807L && !dj2Var.w.isEmpty()) {
                    qh0 v = dj2Var.v();
                    long j2 = v.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = v.n;
                    }
                    if (j2 > d) {
                        long s = rv9Var.s();
                        if (s > d) {
                            rv9Var.m(Math.max(d, rv9Var.t() + 1));
                            rv9[] rv9VarArr = dj2Var.E;
                            int length2 = rv9VarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                rv9 rv9Var2 = rv9VarArr[i3];
                                rv9Var2.m(Math.max(d, rv9Var2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            dj2Var.h.C(d, dj2Var.a, s);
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
