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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class k53 implements hv6, n7a {
    public static final Pattern W = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern X = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final yq I;
    public final cs3 J;
    public gv6 K;
    public uq2 N;
    public g53 O;
    public int P;
    public List Q;
    public boolean S;
    public long T;
    public long U;
    public boolean V;
    public final int a;
    public final xy6 b;
    public final m9f c;
    public final fs3 d;
    public final kfi e;
    public final f8a f;
    public final long h;
    public final ac6 n;
    public final qg2 r;
    public final m8f s;
    public final j53[] w;
    public final qh7 x;
    public final wi8 y;
    public boolean R = true;
    public jh2[] L = new jh2[0];
    public v44[] M = new v44[0];
    public final IdentityHashMap H = new IdentityHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public k53(int i, g53 g53Var, f8a f8aVar, int i2, xy6 xy6Var, m9f m9fVar, fs3 fs3Var, cs3 cs3Var, kfi kfiVar, yq yqVar, long j, ac6 ac6Var, qg2 qg2Var, qh7 qh7Var, o53 o53Var, yi8 yi8Var) {
        int i3;
        int[][] iArr;
        boolean[] zArr;
        wo4[][] wo4VarArr;
        wo4[] wo4VarArr2;
        kf3 e;
        Integer num;
        xy6 xy6Var2 = xy6Var;
        fs3 fs3Var2 = fs3Var;
        this.a = i;
        this.O = g53Var;
        this.f = f8aVar;
        this.P = i2;
        this.b = xy6Var2;
        this.c = m9fVar;
        this.d = fs3Var2;
        this.J = cs3Var;
        this.e = kfiVar;
        this.I = yqVar;
        this.h = j;
        this.n = ac6Var;
        this.r = qg2Var;
        this.x = qh7Var;
        boolean z = true;
        this.y = new wi8(g53Var, o53Var, qg2Var);
        int i4 = 0;
        qh7Var.getClass();
        sn4 sn4Var = xp5.b;
        da9 da9Var = da9.e;
        this.N = new uq2(da9Var, da9Var);
        m98 b = g53Var.b(i2);
        List list = b.d;
        this.Q = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(i3i.a(size));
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
            kf3 e2 = e("http://dashif.org/guidelines/trickmode", list3);
            e2 = e2 == null ? e("http://dashif.org/guidelines/trickmode", list4) : e2;
            int intValue = (e2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(e2.b)))) == null || !c(iaVar, (ia) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (e = e("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = e.b;
                String str2 = ojf.a;
                String[] split = str.split(",", -1);
                int length = split.length;
                for (int i7 = i4; i7 < length; i7++) {
                    Integer num2 = (Integer) hashMap.get(Long.valueOf(Long.parseLong(split[i7])));
                    if (num2 != null && c(iaVar, (ia) list2.get(num2.intValue()))) {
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
            int[] f = k1i.f((Collection) arrayList.get(i8));
            iArr2[i8] = f;
            Arrays.sort(f);
        }
        boolean[] zArr2 = new boolean[size2];
        wo4[][] wo4VarArr3 = new wo4[size2][];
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
                    if (!((pc9) list7.get(i12)).d.isEmpty()) {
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
                    wo4VarArr = wo4VarArr3;
                    wo4VarArr2 = new wo4[0];
                    break;
                }
                int i14 = iArr4[i13];
                ia iaVar2 = (ia) list2.get(i14);
                List list8 = ((ia) list2.get(i14)).d;
                int[] iArr5 = iArr4;
                int i15 = 0;
                while (i15 < list8.size()) {
                    kf3 kf3Var = (kf3) list8.get(i15);
                    zArr = zArr2;
                    wo4VarArr = wo4VarArr3;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(kf3Var.a)) {
                        vo4 vo4Var = new vo4();
                        vo4Var.s = ch7.n("application/cea-608");
                        vo4Var.a = tm6.s(new StringBuilder(), iaVar2.a, ":cea608");
                        wo4VarArr2 = v(kf3Var, W, new wo4(vo4Var));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(kf3Var.a)) {
                        vo4 vo4Var2 = new vo4();
                        vo4Var2.s = ch7.n("application/cea-708");
                        vo4Var2.a = tm6.s(new StringBuilder(), iaVar2.a, ":cea708");
                        wo4VarArr2 = v(kf3Var, X, new wo4(vo4Var2));
                        break;
                    }
                    i15++;
                    wo4VarArr3 = wo4VarArr;
                    zArr2 = zArr;
                }
                i13++;
                iArr4 = iArr5;
            }
            wo4VarArr[i9] = wo4VarArr2;
            i10 += wo4VarArr2.length;
            i9++;
            wo4VarArr3 = wo4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        wo4[][] wo4VarArr4 = wo4VarArr3;
        int size3 = list.size() + i10 + size2;
        l8f[] l8fVarArr = new l8f[size3];
        j53[] j53VarArr = new j53[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((ia) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            wo4[] wo4VarArr5 = new wo4[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                wo4 wo4Var = ((pc9) arrayList3.get(i19)).a;
                int i21 = i16;
                vo4 a = wo4Var.a();
                a.W = fs3Var2.u(wo4Var);
                wo4VarArr5[i19] = new wo4(a);
                i19++;
                size2 = i20;
                i16 = i21;
            }
            int i22 = size2;
            int i23 = i16;
            ia iaVar3 = (ia) list2.get(iArr7[0]);
            long j2 = iaVar3.a;
            String l = j2 != -1 ? Long.toString(j2) : dja.j(i17, "unset:");
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = wo4VarArr4[i17].length != 0 ? i3 : -1;
            o(xy6Var2, wo4VarArr5);
            List list9 = list2;
            l8fVarArr[i23] = new l8f(l, wo4VarArr5);
            int i26 = i23;
            j53VarArr[i26] = new j53(iaVar3.b, 0, iArr7, i23, i24, i25, wo4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String r = vd4.r(l, ":emsg");
                vo4 vo4Var3 = new vo4();
                vo4Var3.a = r;
                vo4Var3.s = ch7.n("application/x-emsg");
                vo4Var3.m = l;
                wo4[] wo4VarArr6 = new wo4[z3];
                wo4VarArr6[0] = new wo4(vo4Var3);
                l8fVarArr[i24] = new l8f(r, wo4VarArr6);
                j53 j53Var = new j53(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                j53VarArr[i24] = j53Var;
                i27 = -1;
            }
            if (i25 != i27) {
                wo4[] wo4VarArr7 = wo4VarArr4[i17];
                o(xy6Var2, wo4VarArr7);
                int i28 = 0;
                while (i28 < wo4VarArr7.length) {
                    wo4 wo4Var2 = wo4VarArr7[i28];
                    wo4[] wo4VarArr8 = wo4VarArr4[i17];
                    vo4 a2 = wo4Var2.a();
                    a2.m = l;
                    int i29 = i26;
                    wo4VarArr8[i28] = new wo4(a2);
                    j53VarArr[i25] = new j53(3, 1, iArr7, i29, -1, -1, -1, -1, wo4Var2);
                    l8fVarArr[i25] = new l8f(l + ":cc:" + i28, wo4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += wo4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            xy6Var2 = xy6Var;
            fs3Var2 = fs3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            w44 w44Var = (w44) list.get(i30);
            vo4 vo4Var4 = new vo4();
            vo4Var4.a = w44Var.a();
            vo4Var4.s = ch7.n("application/x-emsg");
            l8fVarArr[i16] = new l8f(w44Var.a() + ":" + i30, new wo4(vo4Var4));
            j53VarArr[i16] = new j53(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new m8f(l8fVarArr), j53VarArr);
        this.s = (m8f) create.first;
        this.w = (j53[]) create.second;
        this.U = Long.MIN_VALUE;
    }

    public static boolean c(ia iaVar, ia iaVar2) {
        int i = iaVar.b;
        List list = iaVar.c;
        int i2 = iaVar2.b;
        List list2 = iaVar2.c;
        if (i == i2) {
            if (list.isEmpty() || list2.isEmpty()) {
                return true;
            }
            wo4 wo4Var = ((pc9) list.get(0)).a;
            wo4 wo4Var2 = ((pc9) list2.get(0)).a;
            int i3 = wo4Var.f & (-16385);
            int i4 = wo4Var2.f & (-16385);
            if (Objects.equals(wo4Var.d, wo4Var2.d) && i3 == i4) {
                return true;
            }
        }
        return false;
    }

    public static kf3 e(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            kf3 kf3Var = (kf3) list.get(i);
            if (str.equals(kf3Var.a)) {
                return kf3Var;
            }
        }
        return null;
    }

    public static void o(xy6 xy6Var, wo4[] wo4VarArr) {
        for (int i = 0; i < wo4VarArr.length; i++) {
            wo4 wo4Var = wo4VarArr[i];
            n41 n41Var = (n41) xy6Var.c;
            if (n41Var.b && ((cri) n41Var.c).i(wo4Var)) {
                vo4 a = wo4Var.a();
                String str = wo4Var.l;
                a.s = ch7.n("application/x-media3-cues");
                a.T = ((cri) n41Var.c).w(wo4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(wo4Var.t);
                sb.append(str != null ? " ".concat(str) : "");
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                wo4Var = new wo4(a);
            }
            wo4VarArr[i] = wo4Var;
        }
    }

    public static wo4[] v(kf3 kf3Var, Pattern pattern, wo4 wo4Var) {
        String str = kf3Var.b;
        if (str == null) {
            return new wo4[]{wo4Var};
        }
        String str2 = ojf.a;
        String[] split = str.split(";", -1);
        wo4[] wo4VarArr = new wo4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new wo4[]{wo4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            vo4 a = wo4Var.a();
            a.a = wo4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            wo4VarArr[i] = new wo4(a);
        }
        return wo4VarArr;
    }

    @Override // hv6
    public final long b(long j) {
        this.U = j;
        for (jh2 jh2Var : this.L) {
            jh2Var.E(j);
        }
        return j;
    }

    @Override // o7a
    public final boolean d() {
        return this.N.d();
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
    @Override // hv6
    public final long f(z64[] z64VarArr, boolean[] zArr, ss9[] ss9VarArr, boolean[] zArr2, long j) {
        int i;
        boolean z;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        int i4;
        l8f l8fVar;
        int i5;
        vi8 vi8Var;
        int[] iArr3;
        long j2;
        ?? r13;
        boolean z2;
        z64[] z64VarArr2 = z64VarArr;
        int[] iArr4 = new int[z64VarArr2.length];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = -1;
            if (i7 >= z64VarArr2.length) {
                break;
            }
            z64 z64Var = z64VarArr2[i7];
            if (z64Var != null) {
                iArr4[i7] = this.s.b(z64Var.c());
            } else {
                iArr4[i7] = -1;
            }
            i7++;
        }
        for (int i8 = 0; i8 < z64VarArr2.length; i8++) {
            if (z64VarArr2[i8] == null || !zArr[i8]) {
                ?? r4 = ss9VarArr[i8];
                if (r4 instanceof jh2) {
                    ((jh2) r4).D(this);
                } else if (r4 instanceof ih2) {
                    ih2 ih2Var = (ih2) r4;
                    boolean[] zArr3 = ih2Var.e.d;
                    int i9 = ih2Var.c;
                    d7i.q(zArr3[i9]);
                    zArr3[i9] = false;
                }
                ss9VarArr[i8] = null;
            }
        }
        int i10 = 0;
        while (true) {
            z = true;
            if (i10 >= z64VarArr2.length) {
                break;
            }
            ?? r42 = ss9VarArr[i10];
            if ((r42 instanceof o24) || (r42 instanceof ih2)) {
                int j3 = j(iArr4, i10);
                if (j3 == -1) {
                    z2 = ss9VarArr[i10] instanceof o24;
                } else {
                    ?? r10 = ss9VarArr[i10];
                    z2 = (r10 instanceof ih2) && ((ih2) r10).a == ss9VarArr[j3];
                }
                if (!z2) {
                    ?? r43 = ss9VarArr[i10];
                    if (r43 instanceof ih2) {
                        ih2 ih2Var2 = (ih2) r43;
                        boolean[] zArr4 = ih2Var2.e.d;
                        int i11 = ih2Var2.c;
                        d7i.q(zArr4[i11]);
                        zArr4[i11] = false;
                    }
                    ss9VarArr[i10] = null;
                }
            }
            i10++;
        }
        int i12 = 0;
        while (i12 < z64VarArr2.length) {
            z64 z64Var2 = z64VarArr2[i12];
            if (z64Var2 == null) {
                iArr2 = iArr4;
                i2 = i12;
                i3 = i6;
            } else {
                ?? r12 = ss9VarArr[i12];
                if (r12 == null) {
                    zArr2[i12] = z;
                    j53 j53Var = this.w[iArr4[i12]];
                    byte b = j53Var.c;
                    if (b == 0) {
                        int i13 = j53Var.f;
                        ?? r29 = i13 != i ? z ? 1 : 0 : i6;
                        if (r29 != 0) {
                            l8fVar = this.s.a(i13);
                            i4 = z ? 1 : 0;
                        } else {
                            i4 = i6;
                            l8fVar = null;
                        }
                        vp5 p = xp5.p();
                        int i14 = i6;
                        if (j53Var.g != i) {
                            int i15 = i14;
                            z = z;
                            while (i15 < j53Var.h) {
                                j53[] j53VarArr = this.w;
                                boolean z3 = z == true ? 1 : 0;
                                wo4 wo4Var = j53VarArr[j53Var.g + i15].i;
                                if (wo4Var != null) {
                                    p.c(wo4Var);
                                }
                                i15++;
                                z = z3 ? 1 : 0;
                            }
                        }
                        int i16 = z;
                        da9 g = p.g();
                        int i17 = i4 + g.d;
                        int i18 = i12;
                        wo4[] wo4VarArr = new wo4[i17];
                        int[] iArr5 = new int[i17];
                        if (r29 != 0) {
                            wo4VarArr[i14] = l8fVar.d[i14];
                            iArr5[i14] = 5;
                            i5 = i16;
                        } else {
                            i5 = i14;
                        }
                        vp5 p2 = xp5.p();
                        for (int i19 = i14; i19 < g.d; i19++) {
                            wo4 wo4Var2 = (wo4) g.get(i19);
                            wo4VarArr[i5] = wo4Var2;
                            iArr5[i5] = 3;
                            p2.c(wo4Var2);
                            i5++;
                        }
                        da9 g2 = p2.g();
                        if (!this.O.d || r29 == 0) {
                            vi8Var = null;
                        } else {
                            wi8 wi8Var = this.y;
                            vi8Var = new vi8(wi8Var, wi8Var.a);
                        }
                        g53 g53Var = this.O;
                        int i20 = this.P;
                        int[] iArr6 = j53Var.a;
                        long d = g53Var.d(i20);
                        List list = g53Var.b(i20).c;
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
                                r53 b2 = ((pc9) list2.get(i22)).b();
                                if (b2 != null && b2.h0(d) != 0) {
                                    j2 = b2.c(b2.T(j, d));
                                    break;
                                }
                            }
                            i21++;
                            iArr4 = iArr3;
                        }
                        long j4 = j2;
                        if (this.R) {
                            g53 g53Var2 = this.O;
                            int i23 = this.P;
                            int[] iArr7 = j53Var.a;
                            List list3 = g53Var2.b(i23).c;
                            vp5 p3 = xp5.p();
                            int length = iArr7.length;
                            for (int i24 = i14; i24 < length; i24++) {
                                p3.d(((ia) list3.get(iArr7[i24])).c);
                            }
                            da9 g3 = p3.g();
                            for (int i25 = i14; i25 < z64Var2.length(); i25++) {
                                wo4 wo4Var3 = ((pc9) g3.get(z64Var2.j(i25))).a;
                                if (!ch7.a(wo4Var3.t, wo4Var3.l)) {
                                    r13 = i16;
                                    break;
                                }
                            }
                        }
                        r13 = i14;
                        xy6 xy6Var = this.b;
                        ac6 ac6Var = this.n;
                        g53 g53Var3 = this.O;
                        f8a f8aVar = this.f;
                        int i26 = this.P;
                        int[] iArr8 = j53Var.a;
                        int i27 = j53Var.b;
                        long j5 = this.h;
                        m9f m9fVar = this.c;
                        p63 createDataSource = ((n63) xy6Var.b).createDataSource();
                        if (m9fVar != null) {
                            createDataSource.addTransferListener(m9fVar);
                        }
                        i2 = i18;
                        vi8 vi8Var2 = vi8Var;
                        iArr2 = iArr3;
                        jh2 jh2Var = new jh2(j53Var.b, iArr5, wo4VarArr, new fa3((n41) xy6Var.c, ac6Var, g53Var3, f8aVar, i26, iArr8, z64Var2, i27, createDataSource, j5, r29, g2, vi8Var), this, this.r, j, this.d, this.J, this.e, this.I, r13, j4, null);
                        jh2Var.E(this.U);
                        synchronized (this) {
                            this.H.put(jh2Var, vi8Var2);
                        }
                        ss9VarArr[i2] = jh2Var;
                    } else {
                        iArr2 = iArr4;
                        i2 = i12;
                        if (b == 2) {
                            i3 = 0;
                            ss9VarArr[i2] = new v44((w44) this.Q.get(j53Var.d), z64Var2.c().d[0], this.O.d);
                        }
                    }
                    i3 = 0;
                } else {
                    iArr2 = iArr4;
                    i2 = i12;
                    i3 = i6;
                    if (r12 instanceof jh2) {
                        ((jh2) r12).e.i = z64Var2;
                    }
                }
            }
            i6 = i3;
            iArr4 = iArr2;
            i = -1;
            z = true;
            i12 = i2 + 1;
            z64VarArr2 = z64VarArr;
        }
        int[] iArr9 = iArr4;
        ?? r3 = i6;
        while (i6 < z64VarArr.length) {
            if (ss9VarArr[i6] != null || z64VarArr[i6] == null) {
                iArr = iArr9;
            } else {
                iArr = iArr9;
                j53 j53Var2 = this.w[iArr[i6]];
                if (j53Var2.c != 1) {
                    continue;
                } else {
                    int j6 = j(iArr, i6);
                    if (j6 != -1) {
                        jh2 jh2Var2 = (jh2) ss9VarArr[j6];
                        int i28 = j53Var2.b;
                        boolean[] zArr5 = jh2Var2.d;
                        qs9[] qs9VarArr = jh2Var2.H;
                        for (int i29 = r3 == true ? 1 : 0; i29 < qs9VarArr.length; i29++) {
                            if (jh2Var2.b[i29] == i28) {
                                d7i.q(!zArr5[i29]);
                                zArr5[i29] = true;
                                qs9VarArr[i29].J(j, true);
                                ss9VarArr[i6] = new ih2(jh2Var2, jh2Var2, qs9VarArr[i29], i29);
                            }
                        }
                        fce.a();
                        return 0L;
                    }
                    ss9VarArr[i6] = new o24();
                }
            }
            i6++;
            iArr9 = iArr;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length2 = ss9VarArr.length;
        for (int i30 = r3 == true ? 1 : 0; i30 < length2; i30++) {
            ?? r9 = ss9VarArr[i30];
            if (r9 instanceof jh2) {
                jh2 jh2Var3 = (jh2) r9;
                if (this.S) {
                    jh2Var3.S = true;
                }
                arrayList.add(jh2Var3);
            } else if (r9 instanceof v44) {
                arrayList2.add((v44) r9);
            }
        }
        jh2[] jh2VarArr = new jh2[arrayList.size()];
        this.L = jh2VarArr;
        arrayList.toArray(jh2VarArr);
        v44[] v44VarArr = new v44[arrayList2.size()];
        this.M = v44VarArr;
        arrayList2.toArray(v44VarArr);
        qh7 qh7Var = this.x;
        AbstractList b3 = z2i.b(arrayList, new p41((byte) 4));
        qh7Var.getClass();
        this.N = new uq2(arrayList, b3);
        if (this.R) {
            this.R = r3;
            this.T = j;
            if (!this.S) {
                jh2[] jh2VarArr2 = this.L;
                int length3 = jh2VarArr2.length;
                int i31 = r3 == true ? 1 : 0;
                while (true) {
                    if (i31 >= length3) {
                        break;
                    }
                    if (jh2VarArr2[i31].A()) {
                        this.V = true;
                        jh2[] jh2VarArr3 = this.L;
                        int length4 = jh2VarArr3.length;
                        for (int i32 = r3 == true ? 1 : 0; i32 < length4; i32++) {
                            jh2VarArr3[i32].T = true;
                        }
                    } else {
                        i31++;
                    }
                }
            }
        }
        return j;
    }

    @Override // hv6
    public final void g() {
        this.S = true;
    }

    @Override // o7a
    public final long h() {
        return this.N.h();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
    
        if (r3 < (((r9.g0() + r7) + r10) - 1)) goto L18;
     */
    @Override // hv6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long i(long j, ry9 ry9Var) {
        long j2;
        long j3 = j;
        jh2[] jh2VarArr = this.L;
        int length = jh2VarArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            jh2 jh2Var = jh2VarArr[i2];
            if (jh2Var.a == 2) {
                da3[] da3VarArr = jh2Var.e.h;
                int length2 = da3VarArr.length;
                while (i < length2) {
                    da3 da3Var = da3VarArr[i];
                    r53 r53Var = da3Var.d;
                    long j4 = da3Var.f;
                    r53 r53Var2 = da3Var.d;
                    if (r53Var != null) {
                        long c = da3Var.c();
                        if (c != 0) {
                            r53Var2.getClass();
                            long T = r53Var2.T(j3, da3Var.e) + j4;
                            long e = da3Var.e(T);
                            if (e < j3) {
                                if (c != -1) {
                                    r53Var2.getClass();
                                }
                                j2 = da3Var.e(T + 1);
                                return ry9Var.a(j3, e, j2);
                            }
                            j2 = e;
                            return ry9Var.a(j3, e, j2);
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
            j53[] j53VarArr = this.w;
            int i3 = j53VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && j53VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    @Override // hv6
    public final void k() {
        this.n.e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3, types: [int] */
    /* JADX WARN: Type inference failed for: r5v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    @Override // hv6
    public final long l(long j) {
        int i;
        ii0 ii0Var;
        boolean J;
        int i2;
        boolean z;
        ii0 ii0Var2;
        jh2[] jh2VarArr = this.L;
        int length = jh2VarArr.length;
        boolean z2 = false;
        int i3 = 0;
        while (i3 < length) {
            jh2 jh2Var = jh2VarArr[i3];
            qs9[] qs9VarArr = jh2Var.H;
            qs9 qs9Var = jh2Var.y;
            yy6 yy6Var = jh2Var.r;
            ?? r14 = jh2Var.w;
            jh2Var.N = j;
            jh2Var.Q = z2;
            jh2Var.R = z2;
            if (jh2Var.z()) {
                jh2Var.M = j;
                z = z2;
                i = i3;
            } else {
                ?? r15 = z2;
                while (true) {
                    if (r15 >= r14.size()) {
                        i = i3;
                        break;
                    }
                    ii0Var = (ii0) r14.get(r15);
                    long j2 = ii0Var.h;
                    i = i3;
                    if (j2 == j && ii0Var.w == -9223372036854775807L) {
                        break;
                    }
                    if (j2 > j) {
                        break;
                    }
                    r15++;
                    i3 = i;
                }
                ii0Var = null;
                if (ii0Var != null) {
                    J = qs9Var.I(ii0Var.e(0));
                } else {
                    long h = jh2Var.h();
                    J = qs9Var.J(j, h == Long.MIN_VALUE || j < h);
                }
                if (!J || (ii0Var2 = jh2Var.P) == null) {
                    i2 = 0;
                } else {
                    i2 = 0;
                    if (ii0Var2.e(0) <= qs9Var.v()) {
                        J = false;
                    }
                }
                if (J) {
                    jh2Var.O = jh2Var.C(qs9Var.v(), i2);
                    for (qs9 qs9Var2 : qs9VarArr) {
                        qs9Var2.J(j, true);
                    }
                } else {
                    jh2Var.M = j;
                    jh2Var.V = false;
                    r14.clear();
                    jh2Var.O = 0;
                    if (yy6Var.V()) {
                        qs9Var.l();
                        for (qs9 qs9Var3 : qs9VarArr) {
                            qs9Var3.l();
                        }
                        yy6Var.r();
                    } else {
                        yy6Var.d = null;
                        z = false;
                        qs9Var.G(false);
                        for (qs9 qs9Var4 : jh2Var.H) {
                            qs9Var4.G(false);
                        }
                    }
                }
                z = false;
            }
            i3 = i + 1;
            z2 = z;
        }
        v44[] v44VarArr = this.M;
        int length2 = v44VarArr.length;
        for (?? r5 = z2; r5 < length2; r5++) {
            v44 v44Var = v44VarArr[r5];
            int b = ojf.b(v44Var.c, j, true);
            v44Var.h = b;
            v44Var.n = (v44Var.d && b == v44Var.c.length) ? j : -9223372036854775807L;
        }
        return j;
    }

    @Override // hv6
    public final void m(long j) {
        for (jh2 jh2Var : this.L) {
            qs9 qs9Var = jh2Var.y;
            if (!jh2Var.z()) {
                int i = qs9Var.q;
                qs9Var.k(j, true);
                int i2 = qs9Var.q;
                if (i2 > i) {
                    long r = qs9Var.r();
                    int i3 = 0;
                    while (true) {
                        qs9[] qs9VarArr = jh2Var.H;
                        if (i3 >= qs9VarArr.length) {
                            break;
                        }
                        qs9VarArr[i3].k(r, jh2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(jh2Var.C(i2, 0), jh2Var.O);
                if (min > 0) {
                    ojf.d0(0, min, jh2Var.w);
                    jh2Var.O -= min;
                }
            }
        }
    }

    @Override // n7a
    public final void n(o7a o7aVar) {
        this.K.n(this);
    }

    @Override // hv6
    public final long p() {
        if (!this.V) {
            return -9223372036854775807L;
        }
        boolean z = false;
        for (jh2 jh2Var : this.L) {
            jh2Var.getClass();
            try {
                boolean z2 = jh2Var.R;
                jh2Var.R = false;
                z |= z2;
            } catch (Throwable th) {
                jh2Var.R = false;
                throw th;
            }
        }
        jh2[] jh2VarArr = this.L;
        int length = jh2VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                this.V = false;
                for (jh2 jh2Var2 : this.L) {
                    jh2Var2.T = false;
                }
            } else {
                if (jh2VarArr[i].A()) {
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

    @Override // hv6
    public final void q(gv6 gv6Var, long j) {
        this.K = gv6Var;
        gv6Var.a(this);
    }

    @Override // hv6
    public final m8f r() {
        return this.s;
    }

    @Override // o7a
    public final boolean s(gc6 gc6Var) {
        return this.N.s(gc6Var);
    }

    @Override // o7a
    public final long t() {
        return this.N.t();
    }

    @Override // o7a
    public final void u(long j) {
        int i;
        jh2[] jh2VarArr = this.L;
        int length = jh2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            jh2 jh2Var = jh2VarArr[i2];
            if (!jh2Var.r.V()) {
                long d = this.O.d(this.P);
                qs9 qs9Var = jh2Var.y;
                d7i.q(!jh2Var.r.V());
                if (!jh2Var.z() && d != -9223372036854775807L && !jh2Var.w.isEmpty()) {
                    ii0 x = jh2Var.x();
                    long j2 = x.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = x.n;
                    }
                    if (j2 > d) {
                        long s = qs9Var.s();
                        if (s > d) {
                            qs9Var.m(Math.max(d, qs9Var.t() + 1));
                            qs9[] qs9VarArr = jh2Var.H;
                            int length2 = qs9VarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                qs9 qs9Var2 = qs9VarArr[i3];
                                qs9Var2.m(Math.max(d, qs9Var2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            jh2Var.h.U(d, jh2Var.a, s);
                            i2 = i + 1;
                        }
                    }
                }
            }
            i = i2;
            i2 = i + 1;
        }
        this.N.u(j);
    }
}
