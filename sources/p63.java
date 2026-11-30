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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class p63 implements ew6, aca {
    public static final Pattern T = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern U = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final kp F;
    public final zr3 G;
    public dw6 H;
    public or2 K;
    public l63 L;
    public int M;
    public List N;
    public boolean P;
    public long Q;
    public final long R;
    public boolean S;
    public final int a;
    public final vz6 b;
    public final t6c c;
    public final cs3 d;
    public final obf e;
    public final nca f;
    public final long h;
    public final zc6 n;
    public final wz6 r;
    public final s5c s;
    public final o63[] w;
    public final cj7 x;
    public final qj8 y;
    public boolean O = true;
    public fi2[] I = new fi2[0];
    public s54[] J = new s54[0];
    public final IdentityHashMap E = new IdentityHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public p63(int i, l63 l63Var, nca ncaVar, int i2, vz6 vz6Var, t6c t6cVar, cs3 cs3Var, zr3 zr3Var, obf obfVar, kp kpVar, long j, zc6 zc6Var, wz6 wz6Var, cj7 cj7Var, o15 o15Var, sj8 sj8Var) {
        int i3;
        int[][] iArr;
        boolean[] zArr;
        np4[][] np4VarArr;
        np4[] np4VarArr2;
        ff3 g;
        Integer num;
        vz6 vz6Var2 = vz6Var;
        cs3 cs3Var2 = cs3Var;
        this.a = i;
        this.L = l63Var;
        this.f = ncaVar;
        this.M = i2;
        this.b = vz6Var2;
        this.c = t6cVar;
        this.d = cs3Var2;
        this.G = zr3Var;
        this.e = obfVar;
        this.F = kpVar;
        this.h = j;
        this.n = zc6Var;
        this.r = wz6Var;
        this.x = cj7Var;
        boolean z = true;
        this.y = new qj8(l63Var, o15Var, wz6Var);
        int i4 = 0;
        cj7Var.getClass();
        qq5 qq5Var = sq5.b;
        yc9 yc9Var = yc9.e;
        this.K = new or2(yc9Var, yc9Var);
        aa8 b = l63Var.b(i2);
        List list = b.d;
        this.N = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(qxe.a(size));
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
            ff3 g2 = g("http://dashif.org/guidelines/trickmode", list3);
            g2 = g2 == null ? g("http://dashif.org/guidelines/trickmode", list4) : g2;
            int intValue = (g2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(g2.b)))) == null || !b(faVar, (fa) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (g = g("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = g.b;
                String str2 = egc.a;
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
            int[] e = que.e((Collection) arrayList.get(i8));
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
                    if (!((lf9) list7.get(i12)).d.isEmpty()) {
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
                    ff3 ff3Var = (ff3) list8.get(i15);
                    zArr = zArr2;
                    np4VarArr = np4VarArr3;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(ff3Var.a)) {
                        mp4 mp4Var = new mp4();
                        mp4Var.s = oi7.n("application/cea-608");
                        mp4Var.a = uv6.q(new StringBuilder(), faVar2.a, ":cea608");
                        np4VarArr2 = u(ff3Var, T, new np4(mp4Var));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(ff3Var.a)) {
                        mp4 mp4Var2 = new mp4();
                        mp4Var2.s = oi7.n("application/cea-708");
                        mp4Var2.a = uv6.q(new StringBuilder(), faVar2.a, ":cea708");
                        np4VarArr2 = u(ff3Var, U, new np4(mp4Var2));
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
        r5c[] r5cVarArr = new r5c[size3];
        o63[] o63VarArr = new o63[size3];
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
                np4 np4Var = ((lf9) arrayList3.get(i19)).a;
                int i21 = i16;
                mp4 a = np4Var.a();
                a.W = cs3Var2.x(np4Var);
                np4VarArr5[i19] = new np4(a);
                i19++;
                size2 = i20;
                i16 = i21;
            }
            int i22 = size2;
            int i23 = i16;
            fa faVar3 = (fa) list2.get(iArr7[0]);
            long j2 = faVar3.a;
            String l = j2 != -1 ? Long.toString(j2) : jl9.j(i17, "unset:");
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = np4VarArr4[i17].length != 0 ? i3 : -1;
            n(vz6Var2, np4VarArr5);
            List list9 = list2;
            r5cVarArr[i23] = new r5c(l, np4VarArr5);
            int i26 = i23;
            o63VarArr[i26] = new o63(faVar3.b, 0, iArr7, i23, i24, i25, np4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String p = se4.p(l, ":emsg");
                mp4 mp4Var3 = new mp4();
                mp4Var3.a = p;
                mp4Var3.s = oi7.n("application/x-emsg");
                mp4Var3.m = l;
                np4[] np4VarArr6 = new np4[z3];
                np4VarArr6[0] = new np4(mp4Var3);
                r5cVarArr[i24] = new r5c(p, np4VarArr6);
                o63 o63Var = new o63(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                o63VarArr[i24] = o63Var;
                i27 = -1;
            }
            if (i25 != i27) {
                np4[] np4VarArr7 = np4VarArr4[i17];
                n(vz6Var2, np4VarArr7);
                int i28 = 0;
                while (i28 < np4VarArr7.length) {
                    np4 np4Var2 = np4VarArr7[i28];
                    np4[] np4VarArr8 = np4VarArr4[i17];
                    mp4 a2 = np4Var2.a();
                    a2.m = l;
                    int i29 = i26;
                    np4VarArr8[i28] = new np4(a2);
                    o63VarArr[i25] = new o63(3, 1, iArr7, i29, -1, -1, -1, -1, np4Var2);
                    r5cVarArr[i25] = new r5c(l + ":cc:" + i28, np4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += np4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            vz6Var2 = vz6Var;
            cs3Var2 = cs3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            t54 t54Var = (t54) list.get(i30);
            mp4 mp4Var4 = new mp4();
            mp4Var4.a = t54Var.a();
            mp4Var4.s = oi7.n("application/x-emsg");
            r5cVarArr[i16] = new r5c(t54Var.a() + ":" + i30, new np4(mp4Var4));
            o63VarArr[i16] = new o63(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new s5c(r5cVarArr), o63VarArr);
        this.s = (s5c) create.first;
        this.w = (o63[]) create.second;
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
            np4 np4Var = ((lf9) list.get(0)).a;
            np4 np4Var2 = ((lf9) list2.get(0)).a;
            int i3 = np4Var.f & (-16385);
            int i4 = np4Var2.f & (-16385);
            if (Objects.equals(np4Var.d, np4Var2.d) && i3 == i4) {
                return true;
            }
        }
        return false;
    }

    public static ff3 g(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            ff3 ff3Var = (ff3) list.get(i);
            if (str.equals(ff3Var.a)) {
                return ff3Var;
            }
        }
        return null;
    }

    public static void n(vz6 vz6Var, np4[] np4VarArr) {
        for (int i = 0; i < np4VarArr.length; i++) {
            np4 np4Var = np4VarArr[i];
            o31 o31Var = (o31) vz6Var.c;
            if (o31Var.b && ((jnf) o31Var.c).j(np4Var)) {
                mp4 a = np4Var.a();
                String str = np4Var.l;
                a.s = oi7.n("application/x-media3-cues");
                a.T = ((jnf) o31Var.c).B(np4Var);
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

    public static np4[] u(ff3 ff3Var, Pattern pattern, np4 np4Var) {
        String str = ff3Var.b;
        if (str == null) {
            return new np4[]{np4Var};
        }
        String str2 = egc.a;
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
    @Override // ew6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(p74[] p74VarArr, boolean[] zArr, rw9[] rw9VarArr, boolean[] zArr2, long j) {
        int i;
        boolean z;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        int i4;
        r5c r5cVar;
        int i5;
        pj8 pj8Var;
        int[] iArr3;
        long j2;
        ?? r13;
        boolean z2;
        boolean z3;
        p74[] p74VarArr2 = p74VarArr;
        int[] iArr4 = new int[p74VarArr2.length];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = -1;
            if (i7 >= p74VarArr2.length) {
                break;
            }
            p74 p74Var = p74VarArr2[i7];
            if (p74Var != null) {
                iArr4[i7] = this.s.b(p74Var.c());
            } else {
                iArr4[i7] = -1;
            }
            i7++;
        }
        for (int i8 = 0; i8 < p74VarArr2.length; i8++) {
            if (p74VarArr2[i8] == null || !zArr[i8]) {
                ?? r4 = rw9VarArr[i8];
                if (r4 instanceof fi2) {
                    ((fi2) r4).C(this);
                } else if (r4 instanceof ei2) {
                    ei2 ei2Var = (ei2) r4;
                    boolean[] zArr3 = ei2Var.e.d;
                    int i9 = ei2Var.c;
                    u0f.p(zArr3[i9]);
                    zArr3[i9] = false;
                }
                rw9VarArr[i8] = null;
            }
        }
        int i10 = 0;
        while (true) {
            z = true;
            if (i10 >= p74VarArr2.length) {
                break;
            }
            ?? r42 = rw9VarArr[i10];
            if ((r42 instanceof l34) || (r42 instanceof ei2)) {
                int j3 = j(iArr4, i10);
                if (j3 == -1) {
                    z3 = rw9VarArr[i10] instanceof l34;
                } else {
                    ?? r10 = rw9VarArr[i10];
                    z3 = (r10 instanceof ei2) && ((ei2) r10).a == rw9VarArr[j3];
                }
                if (!z3) {
                    ?? r43 = rw9VarArr[i10];
                    if (r43 instanceof ei2) {
                        ei2 ei2Var2 = (ei2) r43;
                        boolean[] zArr4 = ei2Var2.e.d;
                        int i11 = ei2Var2.c;
                        u0f.p(zArr4[i11]);
                        zArr4[i11] = false;
                    }
                    rw9VarArr[i10] = null;
                }
            }
            i10++;
        }
        int i12 = 0;
        while (i12 < p74VarArr2.length) {
            p74 p74Var2 = p74VarArr2[i12];
            if (p74Var2 == null) {
                iArr2 = iArr4;
                i2 = i6;
                i3 = i12;
            } else {
                ?? r12 = rw9VarArr[i12];
                if (r12 == null) {
                    zArr2[i12] = z;
                    o63 o63Var = this.w[iArr4[i12]];
                    byte b = o63Var.c;
                    if (b == 0) {
                        int i13 = o63Var.f;
                        ?? r29 = i13 != i ? z ? 1 : 0 : i6;
                        if (r29 != 0) {
                            r5cVar = this.s.a(i13);
                            i4 = z ? 1 : 0;
                        } else {
                            i4 = i6;
                            r5cVar = null;
                        }
                        pq5 p = sq5.p();
                        int i14 = i6;
                        if (o63Var.g != i) {
                            int i15 = i14;
                            z = z;
                            while (i15 < o63Var.h) {
                                o63[] o63VarArr = this.w;
                                boolean z4 = z == true ? 1 : 0;
                                np4 np4Var = o63VarArr[o63Var.g + i15].i;
                                if (np4Var != null) {
                                    p.c(np4Var);
                                }
                                i15++;
                                z = z4 ? 1 : 0;
                            }
                        }
                        int i16 = z;
                        yc9 f = p.f();
                        int i17 = i4 + f.d;
                        int i18 = i12;
                        np4[] np4VarArr = new np4[i17];
                        int[] iArr5 = new int[i17];
                        if (r29 != 0) {
                            np4VarArr[i14] = r5cVar.d[i14];
                            iArr5[i14] = 5;
                            i5 = i16;
                        } else {
                            i5 = i14;
                        }
                        pq5 p2 = sq5.p();
                        for (int i19 = i14; i19 < f.d; i19++) {
                            np4 np4Var2 = (np4) f.get(i19);
                            np4VarArr[i5] = np4Var2;
                            iArr5[i5] = 3;
                            p2.c(np4Var2);
                            i5++;
                        }
                        yc9 f2 = p2.f();
                        if (!this.L.d || r29 == 0) {
                            pj8Var = null;
                        } else {
                            qj8 qj8Var = this.y;
                            pj8Var = new pj8(qj8Var, qj8Var.a);
                        }
                        l63 l63Var = this.L;
                        int i20 = this.M;
                        int[] iArr6 = o63Var.a;
                        long d = l63Var.d(i20);
                        List list = l63Var.b(i20).c;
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
                                v63 b2 = ((lf9) list2.get(i22)).b();
                                if (b2 != null && b2.W(d) != 0) {
                                    j2 = b2.f(b2.G(j, d));
                                    break;
                                }
                            }
                            i21++;
                            iArr4 = iArr3;
                        }
                        long j4 = j2;
                        if (this.O) {
                            l63 l63Var2 = this.L;
                            int i23 = this.M;
                            int[] iArr7 = o63Var.a;
                            List list3 = l63Var2.b(i23).c;
                            pq5 p3 = sq5.p();
                            int length = iArr7.length;
                            for (int i24 = i14; i24 < length; i24++) {
                                p3.d(((fa) list3.get(iArr7[i24])).c);
                            }
                            yc9 f3 = p3.f();
                            for (int i25 = i14; i25 < p74Var2.length(); i25++) {
                                np4 np4Var3 = ((lf9) f3.get(p74Var2.j(i25))).a;
                                if (!oi7.a(np4Var3.t, np4Var3.l)) {
                                    r13 = i16;
                                    break;
                                }
                            }
                        }
                        r13 = i14;
                        vz6 vz6Var = this.b;
                        zc6 zc6Var = this.n;
                        l63 l63Var3 = this.L;
                        nca ncaVar = this.f;
                        int i26 = this.M;
                        int[] iArr8 = o63Var.a;
                        int i27 = o63Var.b;
                        long j5 = this.h;
                        t6c t6cVar = this.c;
                        t73 createDataSource = ((r73) vz6Var.b).createDataSource();
                        if (t6cVar != null) {
                            createDataSource.addTransferListener(t6cVar);
                        }
                        i3 = i18;
                        pj8 pj8Var2 = pj8Var;
                        iArr2 = iArr3;
                        fi2 fi2Var = new fi2(o63Var.b, iArr5, np4VarArr, new bb3((o31) vz6Var.c, zc6Var, l63Var3, ncaVar, i26, iArr8, p74Var2, i27, createDataSource, j5, r29, f2, pj8Var), this, this.r, j, this.d, this.G, this.e, this.F, r13, j4, null);
                        long j6 = this.R;
                        if (fi2Var.S) {
                            long j7 = fi2Var.R;
                            if (j7 != Long.MIN_VALUE && (j6 == Long.MIN_VALUE || j6 > j7)) {
                                z2 = true;
                                fi2Var.R = j6;
                                fi2Var.y.K(j6);
                                for (pw9 pw9Var : fi2Var.E) {
                                    pw9Var.K(j6);
                                }
                                i2 = 0;
                                if (z2) {
                                    fi2Var.S = false;
                                    fi2Var.f.h(fi2Var);
                                }
                                synchronized (this) {
                                    this.E.put(fi2Var, pj8Var2);
                                }
                                rw9VarArr[i3] = fi2Var;
                            }
                        }
                        z2 = false;
                        fi2Var.R = j6;
                        fi2Var.y.K(j6);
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
                            rw9VarArr[i3] = new s54((t54) this.N.get(o63Var.d), p74Var2.c().d[i2], this.L.d);
                        }
                    }
                } else {
                    iArr2 = iArr4;
                    i2 = i6;
                    i3 = i12;
                    if (r12 instanceof fi2) {
                        ((fi2) r12).e.i = p74Var2;
                    }
                }
            }
            i12 = i3 + 1;
            p74VarArr2 = p74VarArr;
            i6 = i2;
            iArr4 = iArr2;
            i = -1;
            z = true;
        }
        int[] iArr9 = iArr4;
        ?? r1 = i6;
        int i28 = r1;
        while (i28 < p74VarArr.length) {
            if (rw9VarArr[i28] != null || p74VarArr[i28] == null) {
                iArr = iArr9;
            } else {
                iArr = iArr9;
                o63 o63Var2 = this.w[iArr[i28]];
                if (o63Var2.c != 1) {
                    continue;
                } else {
                    int j8 = j(iArr, i28);
                    if (j8 != -1) {
                        fi2 fi2Var2 = (fi2) rw9VarArr[j8];
                        int i29 = o63Var2.b;
                        boolean[] zArr5 = fi2Var2.d;
                        pw9[] pw9VarArr = fi2Var2.E;
                        for (int i30 = r1; i30 < pw9VarArr.length; i30++) {
                            if (fi2Var2.b[i30] == i29) {
                                u0f.p(!zArr5[i30]);
                                zArr5[i30] = true;
                                pw9VarArr[i30].J(j, true);
                                rw9VarArr[i28] = new ei2(fi2Var2, fi2Var2, pw9VarArr[i30], i30);
                            }
                        }
                        llb.c();
                        return 0L;
                    }
                    rw9VarArr[i28] = new l34();
                }
            }
            i28++;
            iArr9 = iArr;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length2 = rw9VarArr.length;
        for (int i31 = r1; i31 < length2; i31++) {
            ?? r9 = rw9VarArr[i31];
            if (r9 instanceof fi2) {
                fi2 fi2Var3 = (fi2) r9;
                if (this.P) {
                    fi2Var3.P = true;
                }
                arrayList.add(fi2Var3);
            } else if (r9 instanceof s54) {
                arrayList2.add((s54) r9);
            }
        }
        fi2[] fi2VarArr = new fi2[arrayList.size()];
        this.I = fi2VarArr;
        arrayList.toArray(fi2VarArr);
        s54[] s54VarArr = new s54[arrayList2.size()];
        this.J = s54VarArr;
        arrayList2.toArray(s54VarArr);
        cj7 cj7Var = this.x;
        AbstractList b3 = gxe.b(arrayList, new q31((byte) 4));
        cj7Var.getClass();
        this.K = new or2(arrayList, b3);
        if (this.O) {
            this.O = r1;
            this.Q = j;
            if (!this.P) {
                fi2[] fi2VarArr2 = this.I;
                int length3 = fi2VarArr2.length;
                int i32 = r1;
                while (true) {
                    if (i32 >= length3) {
                        break;
                    }
                    if (fi2VarArr2[i32].z()) {
                        this.S = true;
                        fi2[] fi2VarArr3 = this.I;
                        int length4 = fi2VarArr3.length;
                        for (int i33 = r1; i33 < length4; i33++) {
                            fi2VarArr3[i33].Q = true;
                        }
                    } else {
                        i32++;
                    }
                }
            }
        }
        return j;
    }

    @Override // ew6
    public final void d() {
        this.P = true;
    }

    @Override // bca
    public final boolean e() {
        return this.K.e();
    }

    @Override // bca
    public final long f() {
        return this.K.f();
    }

    @Override // aca
    public final void h(bca bcaVar) {
        this.H.h(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
    
        if (r3 < (((r9.T() + r7) + r10) - 1)) goto L18;
     */
    @Override // ew6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long i(long j, s2a s2aVar) {
        long j2;
        long j3 = j;
        fi2[] fi2VarArr = this.I;
        int length = fi2VarArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            fi2 fi2Var = fi2VarArr[i2];
            if (fi2Var.a == 2) {
                za3[] za3VarArr = fi2Var.e.h;
                int length2 = za3VarArr.length;
                while (i < length2) {
                    za3 za3Var = za3VarArr[i];
                    v63 v63Var = za3Var.d;
                    long j4 = za3Var.f;
                    v63 v63Var2 = za3Var.d;
                    if (v63Var != null) {
                        long c = za3Var.c();
                        if (c != 0) {
                            v63Var2.getClass();
                            long G = v63Var2.G(j3, za3Var.e) + j4;
                            long e = za3Var.e(G);
                            if (e < j3) {
                                if (c != -1) {
                                    v63Var2.getClass();
                                }
                                j2 = za3Var.e(G + 1);
                                return s2aVar.a(j3, e, j2);
                            }
                            j2 = e;
                            return s2aVar.a(j3, e, j2);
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
            o63[] o63VarArr = this.w;
            int i3 = o63VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && o63VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    @Override // ew6
    public final void k() {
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
    @Override // ew6
    public final long l(long j) {
        int i;
        pg0 pg0Var;
        boolean J;
        int i2;
        boolean z;
        pg0 pg0Var2;
        fi2[] fi2VarArr = this.I;
        int length = fi2VarArr.length;
        boolean z2 = false;
        int i3 = 0;
        while (i3 < length) {
            fi2 fi2Var = fi2VarArr[i3];
            pw9[] pw9VarArr = fi2Var.E;
            pw9 pw9Var = fi2Var.y;
            wz6 wz6Var = fi2Var.r;
            ?? r14 = fi2Var.w;
            fi2Var.K = j;
            fi2Var.N = z2;
            fi2Var.O = z2;
            if (fi2Var.y()) {
                fi2Var.J = j;
                z = z2;
                i = i3;
            } else {
                ?? r15 = z2;
                while (true) {
                    if (r15 >= r14.size()) {
                        i = i3;
                        break;
                    }
                    pg0Var = (pg0) r14.get(r15);
                    long j2 = pg0Var.h;
                    i = i3;
                    if (j2 == j && pg0Var.w == -9223372036854775807L) {
                        break;
                    }
                    if (j2 > j) {
                        break;
                    }
                    r15++;
                    i3 = i;
                }
                pg0Var = null;
                if (pg0Var != null) {
                    J = pw9Var.I(pg0Var.e(0));
                } else {
                    long f = fi2Var.f();
                    J = pw9Var.J(j, f == Long.MIN_VALUE || j < f);
                }
                if (!J || (pg0Var2 = fi2Var.M) == null) {
                    i2 = 0;
                } else {
                    i2 = 0;
                    if (pg0Var2.e(0) <= pw9Var.v()) {
                        J = false;
                    }
                }
                if (J) {
                    fi2Var.L = fi2Var.B(pw9Var.v(), i2);
                    for (pw9 pw9Var2 : pw9VarArr) {
                        pw9Var2.J(j, true);
                    }
                } else {
                    fi2Var.J = j;
                    fi2Var.S = false;
                    r14.clear();
                    fi2Var.L = 0;
                    if (wz6Var.X()) {
                        pw9Var.l();
                        for (pw9 pw9Var3 : pw9VarArr) {
                            pw9Var3.l();
                        }
                        wz6Var.v();
                    } else {
                        wz6Var.d = null;
                        z = false;
                        pw9Var.G(false);
                        for (pw9 pw9Var4 : fi2Var.E) {
                            pw9Var4.G(false);
                        }
                    }
                }
                z = false;
            }
            i3 = i + 1;
            z2 = z;
        }
        s54[] s54VarArr = this.J;
        int length2 = s54VarArr.length;
        for (?? r5 = z2; r5 < length2; r5++) {
            s54 s54Var = s54VarArr[r5];
            int b = egc.b(s54Var.c, j, true);
            s54Var.h = b;
            s54Var.n = (s54Var.d && b == s54Var.c.length) ? j : -9223372036854775807L;
        }
        return j;
    }

    @Override // ew6
    public final void m(long j) {
        for (fi2 fi2Var : this.I) {
            pw9 pw9Var = fi2Var.y;
            if (!fi2Var.y()) {
                int i = pw9Var.q;
                pw9Var.k(j, true);
                int i2 = pw9Var.q;
                if (i2 > i) {
                    long r = pw9Var.r();
                    int i3 = 0;
                    while (true) {
                        pw9[] pw9VarArr = fi2Var.E;
                        if (i3 >= pw9VarArr.length) {
                            break;
                        }
                        pw9VarArr[i3].k(r, fi2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(fi2Var.B(i2, 0), fi2Var.L);
                if (min > 0) {
                    egc.Y(0, min, fi2Var.w);
                    fi2Var.L -= min;
                }
            }
        }
    }

    @Override // ew6
    public final long o() {
        if (!this.S) {
            return -9223372036854775807L;
        }
        boolean z = false;
        for (fi2 fi2Var : this.I) {
            fi2Var.getClass();
            try {
                boolean z2 = fi2Var.O;
                fi2Var.O = false;
                z |= z2;
            } catch (Throwable th) {
                fi2Var.O = false;
                throw th;
            }
        }
        fi2[] fi2VarArr = this.I;
        int length = fi2VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                this.S = false;
                for (fi2 fi2Var2 : this.I) {
                    fi2Var2.Q = false;
                }
            } else {
                if (fi2VarArr[i].z()) {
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

    @Override // ew6
    public final void p(dw6 dw6Var, long j) {
        this.H = dw6Var;
        dw6Var.a(this);
    }

    @Override // ew6
    public final s5c q() {
        return this.s;
    }

    @Override // bca
    public final boolean r(fd6 fd6Var) {
        return this.K.r(fd6Var);
    }

    @Override // bca
    public final long s() {
        return this.K.s();
    }

    @Override // bca
    public final void t(long j) {
        int i;
        fi2[] fi2VarArr = this.I;
        int length = fi2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            fi2 fi2Var = fi2VarArr[i2];
            if (!fi2Var.r.X()) {
                long d = this.L.d(this.M);
                pw9 pw9Var = fi2Var.y;
                u0f.p(!fi2Var.r.X());
                if (!fi2Var.y() && d != -9223372036854775807L && !fi2Var.w.isEmpty()) {
                    pg0 v = fi2Var.v();
                    long j2 = v.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = v.n;
                    }
                    if (j2 > d) {
                        long s = pw9Var.s();
                        if (s > d) {
                            pw9Var.m(Math.max(d, pw9Var.t() + 1));
                            pw9[] pw9VarArr = fi2Var.E;
                            int length2 = pw9VarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                pw9 pw9Var2 = pw9VarArr[i3];
                                pw9Var2.m(Math.max(d, pw9Var2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            fi2Var.h.C(d, fi2Var.a, s);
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
