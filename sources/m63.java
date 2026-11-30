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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class m63 implements bv6, uaa {
    public static final Pattern T = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern U = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final kp F;
    public final wr3 G;
    public av6 H;
    public nr2 K;
    public i63 L;
    public int M;
    public List N;
    public boolean P;
    public long Q;
    public final long R;
    public boolean S;
    public final int a;
    public final uy6 b;
    public final m5c c;
    public final zr3 d;
    public final w9f e;
    public final hba f;
    public final long h;
    public final vb6 n;
    public final vy6 r;
    public final l4c s;
    public final l63[] w;
    public final zh7 x;
    public final ii8 y;
    public boolean O = true;
    public ei2[] I = new ei2[0];
    public q54[] J = new q54[0];
    public final IdentityHashMap E = new IdentityHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public m63(int i, i63 i63Var, hba hbaVar, int i2, uy6 uy6Var, m5c m5cVar, zr3 zr3Var, wr3 wr3Var, w9f w9fVar, kp kpVar, long j, vb6 vb6Var, vy6 vy6Var, zh7 zh7Var, t05 t05Var, ki8 ki8Var) {
        int i3;
        int[][] iArr;
        boolean[] zArr;
        ip4[][] ip4VarArr;
        ip4[] ip4VarArr2;
        cf3 g;
        Integer num;
        uy6 uy6Var2 = uy6Var;
        zr3 zr3Var2 = zr3Var;
        this.a = i;
        this.L = i63Var;
        this.f = hbaVar;
        this.M = i2;
        this.b = uy6Var2;
        this.c = m5cVar;
        this.d = zr3Var2;
        this.G = wr3Var;
        this.e = w9fVar;
        this.F = kpVar;
        this.h = j;
        this.n = vb6Var;
        this.r = vy6Var;
        this.x = zh7Var;
        boolean z = true;
        this.y = new ii8(i63Var, t05Var, vy6Var);
        int i4 = 0;
        zh7Var.getClass();
        mp5 mp5Var = op5.b;
        rb9 rb9Var = rb9.e;
        this.K = new nr2(rb9Var, rb9Var);
        t88 b = i63Var.b(i2);
        List list = b.d;
        this.N = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(rve.a(size));
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i5 = 0; i5 < size; i5++) {
            hashMap.put(Long.valueOf(((ea) list2.get(i5)).a), Integer.valueOf(i5));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i5));
            arrayList.add(arrayList2);
            sparseArray.put(i5, arrayList2);
        }
        int i6 = 0;
        while (i6 < size) {
            ea eaVar = (ea) list2.get(i6);
            List list3 = eaVar.e;
            List list4 = eaVar.f;
            boolean z2 = z;
            cf3 g2 = g("http://dashif.org/guidelines/trickmode", list3);
            g2 = g2 == null ? g("http://dashif.org/guidelines/trickmode", list4) : g2;
            int intValue = (g2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(g2.b)))) == null || !b(eaVar, (ea) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (g = g("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = g.b;
                String str2 = xec.a;
                String[] split = str.split(",", -1);
                int length = split.length;
                for (int i7 = i4; i7 < length; i7++) {
                    Integer num2 = (Integer) hashMap.get(Long.valueOf(Long.parseLong(split[i7])));
                    if (num2 != null && b(eaVar, (ea) list2.get(num2.intValue()))) {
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
            int[] e = vse.e((Collection) arrayList.get(i8));
            iArr2[i8] = e;
            Arrays.sort(e);
        }
        boolean[] zArr2 = new boolean[size2];
        ip4[][] ip4VarArr3 = new ip4[size2][];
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
                List list7 = ((ea) list2.get(iArr3[i11])).c;
                iArr = iArr2;
                for (int i12 = 0; i12 < list7.size(); i12++) {
                    if (!((ee9) list7.get(i12)).d.isEmpty()) {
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
                    ip4VarArr = ip4VarArr3;
                    ip4VarArr2 = new ip4[0];
                    break;
                }
                int i14 = iArr4[i13];
                ea eaVar2 = (ea) list2.get(i14);
                List list8 = ((ea) list2.get(i14)).d;
                int[] iArr5 = iArr4;
                int i15 = 0;
                while (i15 < list8.size()) {
                    cf3 cf3Var = (cf3) list8.get(i15);
                    zArr = zArr2;
                    ip4VarArr = ip4VarArr3;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(cf3Var.a)) {
                        hp4 hp4Var = new hp4();
                        hp4Var.s = lh7.n("application/cea-608");
                        hp4Var.a = uv6.p(new StringBuilder(), eaVar2.a, ":cea608");
                        ip4VarArr2 = o(cf3Var, T, new ip4(hp4Var));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(cf3Var.a)) {
                        hp4 hp4Var2 = new hp4();
                        hp4Var2.s = lh7.n("application/cea-708");
                        hp4Var2.a = uv6.p(new StringBuilder(), eaVar2.a, ":cea708");
                        ip4VarArr2 = o(cf3Var, U, new ip4(hp4Var2));
                        break;
                    }
                    i15++;
                    ip4VarArr3 = ip4VarArr;
                    zArr2 = zArr;
                }
                i13++;
                iArr4 = iArr5;
            }
            ip4VarArr[i9] = ip4VarArr2;
            i10 += ip4VarArr2.length;
            i9++;
            ip4VarArr3 = ip4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        ip4[][] ip4VarArr4 = ip4VarArr3;
        int size3 = list.size() + i10 + size2;
        k4c[] k4cVarArr = new k4c[size3];
        l63[] l63VarArr = new l63[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((ea) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            ip4[] ip4VarArr5 = new ip4[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                ip4 ip4Var = ((ee9) arrayList3.get(i19)).a;
                int i21 = i16;
                hp4 a = ip4Var.a();
                a.W = zr3Var2.x(ip4Var);
                ip4VarArr5[i19] = new ip4(a);
                i19++;
                size2 = i20;
                i16 = i21;
            }
            int i22 = size2;
            int i23 = i16;
            ea eaVar3 = (ea) list2.get(iArr7[0]);
            long j2 = eaVar3.a;
            String l = j2 != -1 ? Long.toString(j2) : ck9.k(i17, "unset:");
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = ip4VarArr4[i17].length != 0 ? i3 : -1;
            k(uy6Var2, ip4VarArr5);
            List list9 = list2;
            k4cVarArr[i23] = new k4c(l, ip4VarArr5);
            int i26 = i23;
            l63VarArr[i26] = new l63(eaVar3.b, 0, iArr7, i23, i24, i25, ip4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String o = me4.o(l, ":emsg");
                hp4 hp4Var3 = new hp4();
                hp4Var3.a = o;
                hp4Var3.s = lh7.n("application/x-emsg");
                hp4Var3.m = l;
                ip4[] ip4VarArr6 = new ip4[z3];
                ip4VarArr6[0] = new ip4(hp4Var3);
                k4cVarArr[i24] = new k4c(o, ip4VarArr6);
                l63 l63Var = new l63(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                l63VarArr[i24] = l63Var;
                i27 = -1;
            }
            if (i25 != i27) {
                ip4[] ip4VarArr7 = ip4VarArr4[i17];
                k(uy6Var2, ip4VarArr7);
                int i28 = 0;
                while (i28 < ip4VarArr7.length) {
                    ip4 ip4Var2 = ip4VarArr7[i28];
                    ip4[] ip4VarArr8 = ip4VarArr4[i17];
                    hp4 a2 = ip4Var2.a();
                    a2.m = l;
                    int i29 = i26;
                    ip4VarArr8[i28] = new ip4(a2);
                    l63VarArr[i25] = new l63(3, 1, iArr7, i29, -1, -1, -1, -1, ip4Var2);
                    k4cVarArr[i25] = new k4c(l + ":cc:" + i28, ip4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += ip4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            uy6Var2 = uy6Var;
            zr3Var2 = zr3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            r54 r54Var = (r54) list.get(i30);
            hp4 hp4Var4 = new hp4();
            hp4Var4.a = r54Var.a();
            hp4Var4.s = lh7.n("application/x-emsg");
            k4cVarArr[i16] = new k4c(r54Var.a() + ":" + i30, new ip4(hp4Var4));
            l63VarArr[i16] = new l63(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new l4c(k4cVarArr), l63VarArr);
        this.s = (l4c) create.first;
        this.w = (l63[]) create.second;
        this.R = Long.MIN_VALUE;
    }

    public static boolean b(ea eaVar, ea eaVar2) {
        int i = eaVar.b;
        List list = eaVar.c;
        int i2 = eaVar2.b;
        List list2 = eaVar2.c;
        if (i == i2) {
            if (list.isEmpty() || list2.isEmpty()) {
                return true;
            }
            ip4 ip4Var = ((ee9) list.get(0)).a;
            ip4 ip4Var2 = ((ee9) list2.get(0)).a;
            int i3 = ip4Var.f & (-16385);
            int i4 = ip4Var2.f & (-16385);
            if (Objects.equals(ip4Var.d, ip4Var2.d) && i3 == i4) {
                return true;
            }
        }
        return false;
    }

    public static cf3 g(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            cf3 cf3Var = (cf3) list.get(i);
            if (str.equals(cf3Var.a)) {
                return cf3Var;
            }
        }
        return null;
    }

    public static void k(uy6 uy6Var, ip4[] ip4VarArr) {
        for (int i = 0; i < ip4VarArr.length; i++) {
            ip4 ip4Var = ip4VarArr[i];
            o31 o31Var = (o31) uy6Var.c;
            if (o31Var.b && ((rlf) o31Var.c).j(ip4Var)) {
                hp4 a = ip4Var.a();
                String str = ip4Var.l;
                a.s = lh7.n("application/x-media3-cues");
                a.T = ((rlf) o31Var.c).y(ip4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(ip4Var.t);
                sb.append(str != null ? " ".concat(str) : "");
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                ip4Var = new ip4(a);
            }
            ip4VarArr[i] = ip4Var;
        }
    }

    public static ip4[] o(cf3 cf3Var, Pattern pattern, ip4 ip4Var) {
        String str = cf3Var.b;
        if (str == null) {
            return new ip4[]{ip4Var};
        }
        String str2 = xec.a;
        String[] split = str.split(";", -1);
        ip4[] ip4VarArr = new ip4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new ip4[]{ip4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            hp4 a = ip4Var.a();
            a.a = ip4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            ip4VarArr[i] = new ip4(a);
        }
        return ip4VarArr;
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
    @Override // bv6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(n74[] n74VarArr, boolean[] zArr, jv9[] jv9VarArr, boolean[] zArr2, long j) {
        int i;
        boolean z;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        int i4;
        k4c k4cVar;
        int i5;
        hi8 hi8Var;
        int[] iArr3;
        long j2;
        ?? r13;
        boolean z2;
        boolean z3;
        n74[] n74VarArr2 = n74VarArr;
        int[] iArr4 = new int[n74VarArr2.length];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = -1;
            if (i7 >= n74VarArr2.length) {
                break;
            }
            n74 n74Var = n74VarArr2[i7];
            if (n74Var != null) {
                iArr4[i7] = this.s.b(n74Var.c());
            } else {
                iArr4[i7] = -1;
            }
            i7++;
        }
        for (int i8 = 0; i8 < n74VarArr2.length; i8++) {
            if (n74VarArr2[i8] == null || !zArr[i8]) {
                ?? r4 = jv9VarArr[i8];
                if (r4 instanceof ei2) {
                    ((ei2) r4).C(this);
                } else if (r4 instanceof di2) {
                    di2 di2Var = (di2) r4;
                    boolean[] zArr3 = di2Var.e.d;
                    int i9 = di2Var.c;
                    yye.p(zArr3[i9]);
                    zArr3[i9] = false;
                }
                jv9VarArr[i8] = null;
            }
        }
        int i10 = 0;
        while (true) {
            z = true;
            if (i10 >= n74VarArr2.length) {
                break;
            }
            ?? r42 = jv9VarArr[i10];
            if ((r42 instanceof i34) || (r42 instanceof di2)) {
                int i11 = i(iArr4, i10);
                if (i11 == -1) {
                    z3 = jv9VarArr[i10] instanceof i34;
                } else {
                    ?? r10 = jv9VarArr[i10];
                    z3 = (r10 instanceof di2) && ((di2) r10).a == jv9VarArr[i11];
                }
                if (!z3) {
                    ?? r43 = jv9VarArr[i10];
                    if (r43 instanceof di2) {
                        di2 di2Var2 = (di2) r43;
                        boolean[] zArr4 = di2Var2.e.d;
                        int i12 = di2Var2.c;
                        yye.p(zArr4[i12]);
                        zArr4[i12] = false;
                    }
                    jv9VarArr[i10] = null;
                }
            }
            i10++;
        }
        int i13 = 0;
        while (i13 < n74VarArr2.length) {
            n74 n74Var2 = n74VarArr2[i13];
            if (n74Var2 == null) {
                iArr2 = iArr4;
                i2 = i6;
                i3 = i13;
            } else {
                ?? r12 = jv9VarArr[i13];
                if (r12 == null) {
                    zArr2[i13] = z;
                    l63 l63Var = this.w[iArr4[i13]];
                    byte b = l63Var.c;
                    if (b == 0) {
                        int i14 = l63Var.f;
                        ?? r29 = i14 != i ? z ? 1 : 0 : i6;
                        if (r29 != 0) {
                            k4cVar = this.s.a(i14);
                            i4 = z ? 1 : 0;
                        } else {
                            i4 = i6;
                            k4cVar = null;
                        }
                        lp5 p = op5.p();
                        int i15 = i6;
                        if (l63Var.g != i) {
                            int i16 = i15;
                            z = z;
                            while (i16 < l63Var.h) {
                                l63[] l63VarArr = this.w;
                                boolean z4 = z == true ? 1 : 0;
                                ip4 ip4Var = l63VarArr[l63Var.g + i16].i;
                                if (ip4Var != null) {
                                    p.c(ip4Var);
                                }
                                i16++;
                                z = z4 ? 1 : 0;
                            }
                        }
                        int i17 = z;
                        rb9 f = p.f();
                        int i18 = i4 + f.d;
                        int i19 = i13;
                        ip4[] ip4VarArr = new ip4[i18];
                        int[] iArr5 = new int[i18];
                        if (r29 != 0) {
                            ip4VarArr[i15] = k4cVar.d[i15];
                            iArr5[i15] = 5;
                            i5 = i17;
                        } else {
                            i5 = i15;
                        }
                        lp5 p2 = op5.p();
                        for (int i20 = i15; i20 < f.d; i20++) {
                            ip4 ip4Var2 = (ip4) f.get(i20);
                            ip4VarArr[i5] = ip4Var2;
                            iArr5[i5] = 3;
                            p2.c(ip4Var2);
                            i5++;
                        }
                        rb9 f2 = p2.f();
                        if (!this.L.d || r29 == 0) {
                            hi8Var = null;
                        } else {
                            ii8 ii8Var = this.y;
                            hi8Var = new hi8(ii8Var, ii8Var.a);
                        }
                        i63 i63Var = this.L;
                        int i21 = this.M;
                        int[] iArr6 = l63Var.a;
                        long d = i63Var.d(i21);
                        List list = i63Var.b(i21).c;
                        int i22 = i15;
                        while (true) {
                            if (i22 >= iArr6.length) {
                                iArr3 = iArr4;
                                j2 = -9223372036854775807L;
                                break;
                            }
                            List list2 = ((ea) list.get(iArr6[i22])).c;
                            iArr3 = iArr4;
                            for (int i23 = i15; i23 < list2.size(); i23++) {
                                s63 b2 = ((ee9) list2.get(i23)).b();
                                if (b2 != null && b2.Y(d) != 0) {
                                    j2 = b2.f(b2.I(j, d));
                                    break;
                                }
                            }
                            i22++;
                            iArr4 = iArr3;
                        }
                        long j3 = j2;
                        if (this.O) {
                            i63 i63Var2 = this.L;
                            int i24 = this.M;
                            int[] iArr7 = l63Var.a;
                            List list3 = i63Var2.b(i24).c;
                            lp5 p3 = op5.p();
                            int length = iArr7.length;
                            for (int i25 = i15; i25 < length; i25++) {
                                p3.d(((ea) list3.get(iArr7[i25])).c);
                            }
                            rb9 f3 = p3.f();
                            for (int i26 = i15; i26 < n74Var2.length(); i26++) {
                                ip4 ip4Var3 = ((ee9) f3.get(n74Var2.j(i26))).a;
                                if (!lh7.a(ip4Var3.t, ip4Var3.l)) {
                                    r13 = i17;
                                    break;
                                }
                            }
                        }
                        r13 = i15;
                        uy6 uy6Var = this.b;
                        vb6 vb6Var = this.n;
                        i63 i63Var3 = this.L;
                        hba hbaVar = this.f;
                        int i27 = this.M;
                        int[] iArr8 = l63Var.a;
                        int i28 = l63Var.b;
                        long j4 = this.h;
                        m5c m5cVar = this.c;
                        q73 createDataSource = ((o73) uy6Var.b).createDataSource();
                        if (m5cVar != null) {
                            createDataSource.addTransferListener(m5cVar);
                        }
                        i3 = i19;
                        hi8 hi8Var2 = hi8Var;
                        iArr2 = iArr3;
                        ei2 ei2Var = new ei2(l63Var.b, iArr5, ip4VarArr, new ya3((o31) uy6Var.c, vb6Var, i63Var3, hbaVar, i27, iArr8, n74Var2, i28, createDataSource, j4, r29, f2, hi8Var), this, this.r, j, this.d, this.G, this.e, this.F, r13, j3, null);
                        long j5 = this.R;
                        if (ei2Var.S) {
                            long j6 = ei2Var.R;
                            if (j6 != Long.MIN_VALUE && (j5 == Long.MIN_VALUE || j5 > j6)) {
                                z2 = true;
                                ei2Var.R = j5;
                                ei2Var.y.K(j5);
                                for (hv9 hv9Var : ei2Var.E) {
                                    hv9Var.K(j5);
                                }
                                i2 = 0;
                                if (z2) {
                                    ei2Var.S = false;
                                    ei2Var.f.f(ei2Var);
                                }
                                synchronized (this) {
                                    this.E.put(ei2Var, hi8Var2);
                                }
                                jv9VarArr[i3] = ei2Var;
                            }
                        }
                        z2 = false;
                        ei2Var.R = j5;
                        ei2Var.y.K(j5);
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
                            jv9VarArr[i3] = new q54((r54) this.N.get(l63Var.d), n74Var2.c().d[i2], this.L.d);
                        }
                    }
                } else {
                    iArr2 = iArr4;
                    i2 = i6;
                    i3 = i13;
                    if (r12 instanceof ei2) {
                        ((ei2) r12).e.i = n74Var2;
                    }
                }
            }
            i13 = i3 + 1;
            n74VarArr2 = n74VarArr;
            i6 = i2;
            iArr4 = iArr2;
            i = -1;
            z = true;
        }
        int[] iArr9 = iArr4;
        ?? r1 = i6;
        int i29 = r1;
        while (i29 < n74VarArr.length) {
            if (jv9VarArr[i29] != null || n74VarArr[i29] == null) {
                iArr = iArr9;
            } else {
                iArr = iArr9;
                l63 l63Var2 = this.w[iArr[i29]];
                if (l63Var2.c != 1) {
                    continue;
                } else {
                    int i30 = i(iArr, i29);
                    if (i30 != -1) {
                        ei2 ei2Var2 = (ei2) jv9VarArr[i30];
                        int i31 = l63Var2.b;
                        boolean[] zArr5 = ei2Var2.d;
                        hv9[] hv9VarArr = ei2Var2.E;
                        for (int i32 = r1; i32 < hv9VarArr.length; i32++) {
                            if (ei2Var2.b[i32] == i31) {
                                yye.p(!zArr5[i32]);
                                zArr5[i32] = true;
                                hv9VarArr[i32].J(j, true);
                                jv9VarArr[i29] = new di2(ei2Var2, ei2Var2, hv9VarArr[i32], i32);
                            }
                        }
                        wtb.g();
                        return 0L;
                    }
                    jv9VarArr[i29] = new i34();
                }
            }
            i29++;
            iArr9 = iArr;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length2 = jv9VarArr.length;
        for (int i33 = r1; i33 < length2; i33++) {
            ?? r9 = jv9VarArr[i33];
            if (r9 instanceof ei2) {
                ei2 ei2Var3 = (ei2) r9;
                if (this.P) {
                    ei2Var3.P = true;
                }
                arrayList.add(ei2Var3);
            } else if (r9 instanceof q54) {
                arrayList2.add((q54) r9);
            }
        }
        ei2[] ei2VarArr = new ei2[arrayList.size()];
        this.I = ei2VarArr;
        arrayList.toArray(ei2VarArr);
        q54[] q54VarArr = new q54[arrayList2.size()];
        this.J = q54VarArr;
        arrayList2.toArray(q54VarArr);
        zh7 zh7Var = this.x;
        AbstractList b3 = lve.b(arrayList, new q31((byte) 4));
        zh7Var.getClass();
        this.K = new nr2(arrayList, b3);
        if (this.O) {
            this.O = r1;
            this.Q = j;
            if (!this.P) {
                ei2[] ei2VarArr2 = this.I;
                int length3 = ei2VarArr2.length;
                int i34 = r1;
                while (true) {
                    if (i34 >= length3) {
                        break;
                    }
                    if (ei2VarArr2[i34].z()) {
                        this.S = true;
                        ei2[] ei2VarArr3 = this.I;
                        int length4 = ei2VarArr3.length;
                        for (int i35 = r1; i35 < length4; i35++) {
                            ei2VarArr3[i35].Q = true;
                        }
                    } else {
                        i34++;
                    }
                }
            }
        }
        return j;
    }

    @Override // bv6
    public final void d() {
        this.P = true;
    }

    @Override // vaa
    public final boolean e() {
        return this.K.e();
    }

    @Override // uaa
    public final void f(vaa vaaVar) {
        this.H.f(this);
    }

    @Override // vaa
    public final long h() {
        return this.K.h();
    }

    public final int i(int[] iArr, int i) {
        int i2 = iArr[i];
        if (i2 != -1) {
            l63[] l63VarArr = this.w;
            int i3 = l63VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && l63VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
    
        if (r3 < (((r9.V() + r7) + r10) - 1)) goto L18;
     */
    @Override // bv6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long j(long j, l1a l1aVar) {
        long j2;
        long j3 = j;
        ei2[] ei2VarArr = this.I;
        int length = ei2VarArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            ei2 ei2Var = ei2VarArr[i2];
            if (ei2Var.a == 2) {
                wa3[] wa3VarArr = ei2Var.e.h;
                int length2 = wa3VarArr.length;
                while (i < length2) {
                    wa3 wa3Var = wa3VarArr[i];
                    s63 s63Var = wa3Var.d;
                    long j4 = wa3Var.f;
                    s63 s63Var2 = wa3Var.d;
                    if (s63Var != null) {
                        long c = wa3Var.c();
                        if (c != 0) {
                            s63Var2.getClass();
                            long I = s63Var2.I(j3, wa3Var.e) + j4;
                            long e = wa3Var.e(I);
                            if (e < j3) {
                                if (c != -1) {
                                    s63Var2.getClass();
                                }
                                j2 = wa3Var.e(I + 1);
                                return l1aVar.a(j3, e, j2);
                            }
                            j2 = e;
                            return l1aVar.a(j3, e, j2);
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

    @Override // bv6
    public final void l() {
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
    @Override // bv6
    public final long m(long j) {
        int i;
        pg0 pg0Var;
        boolean J;
        int i2;
        boolean z;
        pg0 pg0Var2;
        ei2[] ei2VarArr = this.I;
        int length = ei2VarArr.length;
        boolean z2 = false;
        int i3 = 0;
        while (i3 < length) {
            ei2 ei2Var = ei2VarArr[i3];
            hv9[] hv9VarArr = ei2Var.E;
            hv9 hv9Var = ei2Var.y;
            vy6 vy6Var = ei2Var.r;
            ?? r14 = ei2Var.w;
            ei2Var.K = j;
            ei2Var.N = z2;
            ei2Var.O = z2;
            if (ei2Var.y()) {
                ei2Var.J = j;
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
                    J = hv9Var.I(pg0Var.e(0));
                } else {
                    long h = ei2Var.h();
                    J = hv9Var.J(j, h == Long.MIN_VALUE || j < h);
                }
                if (!J || (pg0Var2 = ei2Var.M) == null) {
                    i2 = 0;
                } else {
                    i2 = 0;
                    if (pg0Var2.e(0) <= hv9Var.v()) {
                        J = false;
                    }
                }
                if (J) {
                    ei2Var.L = ei2Var.B(hv9Var.v(), i2);
                    for (hv9 hv9Var2 : hv9VarArr) {
                        hv9Var2.J(j, true);
                    }
                } else {
                    ei2Var.J = j;
                    ei2Var.S = false;
                    r14.clear();
                    ei2Var.L = 0;
                    if (vy6Var.Z()) {
                        hv9Var.l();
                        for (hv9 hv9Var3 : hv9VarArr) {
                            hv9Var3.l();
                        }
                        vy6Var.u();
                    } else {
                        vy6Var.d = null;
                        z = false;
                        hv9Var.G(false);
                        for (hv9 hv9Var4 : ei2Var.E) {
                            hv9Var4.G(false);
                        }
                    }
                }
                z = false;
            }
            i3 = i + 1;
            z2 = z;
        }
        q54[] q54VarArr = this.J;
        int length2 = q54VarArr.length;
        for (?? r5 = z2; r5 < length2; r5++) {
            q54 q54Var = q54VarArr[r5];
            int b = xec.b(q54Var.c, j, true);
            q54Var.h = b;
            q54Var.n = (q54Var.d && b == q54Var.c.length) ? j : -9223372036854775807L;
        }
        return j;
    }

    @Override // bv6
    public final void n(long j) {
        for (ei2 ei2Var : this.I) {
            hv9 hv9Var = ei2Var.y;
            if (!ei2Var.y()) {
                int i = hv9Var.q;
                hv9Var.k(j, true);
                int i2 = hv9Var.q;
                if (i2 > i) {
                    long r = hv9Var.r();
                    int i3 = 0;
                    while (true) {
                        hv9[] hv9VarArr = ei2Var.E;
                        if (i3 >= hv9VarArr.length) {
                            break;
                        }
                        hv9VarArr[i3].k(r, ei2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(ei2Var.B(i2, 0), ei2Var.L);
                if (min > 0) {
                    xec.Y(0, min, ei2Var.w);
                    ei2Var.L -= min;
                }
            }
        }
    }

    @Override // bv6
    public final long p() {
        if (!this.S) {
            return -9223372036854775807L;
        }
        boolean z = false;
        for (ei2 ei2Var : this.I) {
            ei2Var.getClass();
            try {
                boolean z2 = ei2Var.O;
                ei2Var.O = false;
                z |= z2;
            } catch (Throwable th) {
                ei2Var.O = false;
                throw th;
            }
        }
        ei2[] ei2VarArr = this.I;
        int length = ei2VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                this.S = false;
                for (ei2 ei2Var2 : this.I) {
                    ei2Var2.Q = false;
                }
            } else {
                if (ei2VarArr[i].z()) {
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

    @Override // bv6
    public final void q(av6 av6Var, long j) {
        this.H = av6Var;
        av6Var.a(this);
    }

    @Override // bv6
    public final l4c r() {
        return this.s;
    }

    @Override // vaa
    public final boolean s(bc6 bc6Var) {
        return this.K.s(bc6Var);
    }

    @Override // vaa
    public final long t() {
        return this.K.t();
    }

    @Override // vaa
    public final void u(long j) {
        int i;
        ei2[] ei2VarArr = this.I;
        int length = ei2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            ei2 ei2Var = ei2VarArr[i2];
            if (!ei2Var.r.Z()) {
                long d = this.L.d(this.M);
                hv9 hv9Var = ei2Var.y;
                yye.p(!ei2Var.r.Z());
                if (!ei2Var.y() && d != -9223372036854775807L && !ei2Var.w.isEmpty()) {
                    pg0 w = ei2Var.w();
                    long j2 = w.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = w.n;
                    }
                    if (j2 > d) {
                        long s = hv9Var.s();
                        if (s > d) {
                            hv9Var.m(Math.max(d, hv9Var.t() + 1));
                            hv9[] hv9VarArr = ei2Var.E;
                            int length2 = hv9VarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                hv9 hv9Var2 = hv9VarArr[i3];
                                hv9Var2.m(Math.max(d, hv9Var2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            ei2Var.h.B(d, ei2Var.a, s);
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
