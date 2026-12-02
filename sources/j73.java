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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class j73 implements bx6, fda {
    public static final Pattern T = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern U = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final jp F;
    public final ts3 G;
    public ax6 H;
    public hs2 K;
    public f73 L;
    public int M;
    public List N;
    public boolean P;
    public long Q;
    public final long R;
    public boolean S;
    public final int a;
    public final ni2 b;
    public final a8c c;
    public final ws3 d;
    public final rcf e;
    public final sda f;
    public final long h;
    public final wd6 n;
    public final u07 r;
    public final z6c s;
    public final i73[] w;
    public final dk7 x;
    public final wk8 y;
    public boolean O = true;
    public yi2[] I = new yi2[0];
    public n64[] J = new n64[0];
    public final IdentityHashMap E = new IdentityHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public j73(int i, f73 f73Var, sda sdaVar, int i2, ni2 ni2Var, a8c a8cVar, ws3 ws3Var, ts3 ts3Var, rcf rcfVar, jp jpVar, long j, wd6 wd6Var, u07 u07Var, dk7 dk7Var, sed sedVar, yk8 yk8Var) {
        int i3;
        int[][] iArr;
        boolean[] zArr;
        jq4[][] jq4VarArr;
        jq4[] jq4VarArr2;
        zf3 g;
        Integer num;
        ni2 ni2Var2 = ni2Var;
        ws3 ws3Var2 = ws3Var;
        this.a = i;
        this.L = f73Var;
        this.f = sdaVar;
        this.M = i2;
        this.b = ni2Var2;
        this.c = a8cVar;
        this.d = ws3Var2;
        this.G = ts3Var;
        this.e = rcfVar;
        this.F = jpVar;
        this.h = j;
        this.n = wd6Var;
        this.r = u07Var;
        this.x = dk7Var;
        boolean z = true;
        this.y = new wk8(f73Var, sedVar, u07Var);
        int i4 = 0;
        dk7Var.getClass();
        mr5 mr5Var = or5.b;
        de9 de9Var = de9.e;
        this.K = new hs2(de9Var, de9Var);
        fb8 b = f73Var.b(i2);
        List list = b.d;
        this.N = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(wye.a(size));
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
            zf3 g2 = g("http://dashif.org/guidelines/trickmode", list3);
            g2 = g2 == null ? g("http://dashif.org/guidelines/trickmode", list4) : g2;
            int intValue = (g2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(g2.b)))) == null || !b(eaVar, (ea) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (g = g("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = g.b;
                String str2 = mhc.a;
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
            int[] e = wve.e((Collection) arrayList.get(i8));
            iArr2[i8] = e;
            Arrays.sort(e);
        }
        boolean[] zArr2 = new boolean[size2];
        jq4[][] jq4VarArr3 = new jq4[size2][];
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
                    if (!((pg9) list7.get(i12)).d.isEmpty()) {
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
                    jq4VarArr = jq4VarArr3;
                    jq4VarArr2 = new jq4[0];
                    break;
                }
                int i14 = iArr4[i13];
                ea eaVar2 = (ea) list2.get(i14);
                List list8 = ((ea) list2.get(i14)).d;
                int[] iArr5 = iArr4;
                int i15 = 0;
                while (i15 < list8.size()) {
                    zf3 zf3Var = (zf3) list8.get(i15);
                    zArr = zArr2;
                    jq4VarArr = jq4VarArr3;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(zf3Var.a)) {
                        iq4 iq4Var = new iq4();
                        iq4Var.s = pj7.n("application/cea-608");
                        iq4Var.a = rw6.q(new StringBuilder(), eaVar2.a, ":cea608");
                        jq4VarArr2 = p(zf3Var, T, new jq4(iq4Var));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(zf3Var.a)) {
                        iq4 iq4Var2 = new iq4();
                        iq4Var2.s = pj7.n("application/cea-708");
                        iq4Var2.a = rw6.q(new StringBuilder(), eaVar2.a, ":cea708");
                        jq4VarArr2 = p(zf3Var, U, new jq4(iq4Var2));
                        break;
                    }
                    i15++;
                    jq4VarArr3 = jq4VarArr;
                    zArr2 = zArr;
                }
                i13++;
                iArr4 = iArr5;
            }
            jq4VarArr[i9] = jq4VarArr2;
            i10 += jq4VarArr2.length;
            i9++;
            jq4VarArr3 = jq4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        jq4[][] jq4VarArr4 = jq4VarArr3;
        int size3 = list.size() + i10 + size2;
        y6c[] y6cVarArr = new y6c[size3];
        i73[] i73VarArr = new i73[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((ea) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            jq4[] jq4VarArr5 = new jq4[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                jq4 jq4Var = ((pg9) arrayList3.get(i19)).a;
                int i21 = i16;
                iq4 a = jq4Var.a();
                a.W = ws3Var2.x(jq4Var);
                jq4VarArr5[i19] = new jq4(a);
                i19++;
                size2 = i20;
                i16 = i21;
            }
            int i22 = size2;
            int i23 = i16;
            ea eaVar3 = (ea) list2.get(iArr7[0]);
            long j2 = eaVar3.a;
            String l = j2 != -1 ? Long.toString(j2) : nm9.j(i17, "unset:");
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = jq4VarArr4[i17].length != 0 ? i3 : -1;
            m(ni2Var2, jq4VarArr5);
            List list9 = list2;
            y6cVarArr[i23] = new y6c(l, jq4VarArr5);
            int i26 = i23;
            i73VarArr[i26] = new i73(eaVar3.b, 0, iArr7, i23, i24, i25, jq4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String p = nf4.p(l, ":emsg");
                iq4 iq4Var3 = new iq4();
                iq4Var3.a = p;
                iq4Var3.s = pj7.n("application/x-emsg");
                iq4Var3.m = l;
                jq4[] jq4VarArr6 = new jq4[z3];
                jq4VarArr6[0] = new jq4(iq4Var3);
                y6cVarArr[i24] = new y6c(p, jq4VarArr6);
                i73 i73Var = new i73(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                i73VarArr[i24] = i73Var;
                i27 = -1;
            }
            if (i25 != i27) {
                jq4[] jq4VarArr7 = jq4VarArr4[i17];
                m(ni2Var2, jq4VarArr7);
                int i28 = 0;
                while (i28 < jq4VarArr7.length) {
                    jq4 jq4Var2 = jq4VarArr7[i28];
                    jq4[] jq4VarArr8 = jq4VarArr4[i17];
                    iq4 a2 = jq4Var2.a();
                    a2.m = l;
                    int i29 = i26;
                    jq4VarArr8[i28] = new jq4(a2);
                    i73VarArr[i25] = new i73(3, 1, iArr7, i29, -1, -1, -1, -1, jq4Var2);
                    y6cVarArr[i25] = new y6c(l + ":cc:" + i28, jq4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += jq4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            ni2Var2 = ni2Var;
            ws3Var2 = ws3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            o64 o64Var = (o64) list.get(i30);
            iq4 iq4Var4 = new iq4();
            iq4Var4.a = o64Var.a();
            iq4Var4.s = pj7.n("application/x-emsg");
            y6cVarArr[i16] = new y6c(o64Var.a() + ":" + i30, new jq4(iq4Var4));
            i73VarArr[i16] = new i73(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new z6c(y6cVarArr), i73VarArr);
        this.s = (z6c) create.first;
        this.w = (i73[]) create.second;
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
            jq4 jq4Var = ((pg9) list.get(0)).a;
            jq4 jq4Var2 = ((pg9) list2.get(0)).a;
            int i3 = jq4Var.f & (-16385);
            int i4 = jq4Var2.f & (-16385);
            if (Objects.equals(jq4Var.d, jq4Var2.d) && i3 == i4) {
                return true;
            }
        }
        return false;
    }

    public static zf3 g(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            zf3 zf3Var = (zf3) list.get(i);
            if (str.equals(zf3Var.a)) {
                return zf3Var;
            }
        }
        return null;
    }

    public static void m(ni2 ni2Var, jq4[] jq4VarArr) {
        for (int i = 0; i < jq4VarArr.length; i++) {
            jq4 jq4Var = jq4VarArr[i];
            z31 z31Var = (z31) ni2Var.c;
            if (z31Var.b && ((mof) z31Var.c).i(jq4Var)) {
                iq4 a = jq4Var.a();
                String str = jq4Var.l;
                a.s = pj7.n("application/x-media3-cues");
                a.T = ((mof) z31Var.c).B(jq4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(jq4Var.t);
                sb.append(str != null ? " ".concat(str) : "");
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                jq4Var = new jq4(a);
            }
            jq4VarArr[i] = jq4Var;
        }
    }

    public static jq4[] p(zf3 zf3Var, Pattern pattern, jq4 jq4Var) {
        String str = zf3Var.b;
        if (str == null) {
            return new jq4[]{jq4Var};
        }
        String str2 = mhc.a;
        String[] split = str.split(";", -1);
        jq4[] jq4VarArr = new jq4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new jq4[]{jq4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            iq4 a = jq4Var.a();
            a.a = jq4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            jq4VarArr[i] = new jq4(a);
        }
        return jq4VarArr;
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
    @Override // bx6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(k84[] k84VarArr, boolean[] zArr, ux9[] ux9VarArr, boolean[] zArr2, long j) {
        int i;
        boolean z;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        int i4;
        y6c y6cVar;
        int i5;
        vk8 vk8Var;
        int[] iArr3;
        long j2;
        ?? r13;
        boolean z2;
        boolean z3;
        k84[] k84VarArr2 = k84VarArr;
        int[] iArr4 = new int[k84VarArr2.length];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = -1;
            if (i7 >= k84VarArr2.length) {
                break;
            }
            k84 k84Var = k84VarArr2[i7];
            if (k84Var != null) {
                iArr4[i7] = this.s.b(k84Var.c());
            } else {
                iArr4[i7] = -1;
            }
            i7++;
        }
        for (int i8 = 0; i8 < k84VarArr2.length; i8++) {
            if (k84VarArr2[i8] == null || !zArr[i8]) {
                ?? r4 = ux9VarArr[i8];
                if (r4 instanceof yi2) {
                    ((yi2) r4).C(this);
                } else if (r4 instanceof xi2) {
                    xi2 xi2Var = (xi2) r4;
                    boolean[] zArr3 = xi2Var.e.d;
                    int i9 = xi2Var.c;
                    y1f.p(zArr3[i9]);
                    zArr3[i9] = false;
                }
                ux9VarArr[i8] = null;
            }
        }
        int i10 = 0;
        while (true) {
            z = true;
            if (i10 >= k84VarArr2.length) {
                break;
            }
            ?? r42 = ux9VarArr[i10];
            if ((r42 instanceof h44) || (r42 instanceof xi2)) {
                int i11 = i(iArr4, i10);
                if (i11 == -1) {
                    z3 = ux9VarArr[i10] instanceof h44;
                } else {
                    ?? r10 = ux9VarArr[i10];
                    z3 = (r10 instanceof xi2) && ((xi2) r10).a == ux9VarArr[i11];
                }
                if (!z3) {
                    ?? r43 = ux9VarArr[i10];
                    if (r43 instanceof xi2) {
                        xi2 xi2Var2 = (xi2) r43;
                        boolean[] zArr4 = xi2Var2.e.d;
                        int i12 = xi2Var2.c;
                        y1f.p(zArr4[i12]);
                        zArr4[i12] = false;
                    }
                    ux9VarArr[i10] = null;
                }
            }
            i10++;
        }
        int i13 = 0;
        while (i13 < k84VarArr2.length) {
            k84 k84Var2 = k84VarArr2[i13];
            if (k84Var2 == null) {
                iArr2 = iArr4;
                i2 = i6;
                i3 = i13;
            } else {
                ?? r12 = ux9VarArr[i13];
                if (r12 == null) {
                    zArr2[i13] = z;
                    i73 i73Var = this.w[iArr4[i13]];
                    byte b = i73Var.c;
                    if (b == 0) {
                        int i14 = i73Var.f;
                        ?? r29 = i14 != i ? z ? 1 : 0 : i6;
                        if (r29 != 0) {
                            y6cVar = this.s.a(i14);
                            i4 = z ? 1 : 0;
                        } else {
                            i4 = i6;
                            y6cVar = null;
                        }
                        lr5 p = or5.p();
                        int i15 = i6;
                        if (i73Var.g != i) {
                            int i16 = i15;
                            z = z;
                            while (i16 < i73Var.h) {
                                i73[] i73VarArr = this.w;
                                boolean z4 = z == true ? 1 : 0;
                                jq4 jq4Var = i73VarArr[i73Var.g + i16].i;
                                if (jq4Var != null) {
                                    p.c(jq4Var);
                                }
                                i16++;
                                z = z4 ? 1 : 0;
                            }
                        }
                        int i17 = z;
                        de9 f = p.f();
                        int i18 = i4 + f.d;
                        int i19 = i13;
                        jq4[] jq4VarArr = new jq4[i18];
                        int[] iArr5 = new int[i18];
                        if (r29 != 0) {
                            jq4VarArr[i15] = y6cVar.d[i15];
                            iArr5[i15] = 5;
                            i5 = i17;
                        } else {
                            i5 = i15;
                        }
                        lr5 p2 = or5.p();
                        for (int i20 = i15; i20 < f.d; i20++) {
                            jq4 jq4Var2 = (jq4) f.get(i20);
                            jq4VarArr[i5] = jq4Var2;
                            iArr5[i5] = 3;
                            p2.c(jq4Var2);
                            i5++;
                        }
                        de9 f2 = p2.f();
                        if (!this.L.d || r29 == 0) {
                            vk8Var = null;
                        } else {
                            wk8 wk8Var = this.y;
                            vk8Var = new vk8(wk8Var, wk8Var.a);
                        }
                        f73 f73Var = this.L;
                        int i21 = this.M;
                        int[] iArr6 = i73Var.a;
                        long d = f73Var.d(i21);
                        List list = f73Var.b(i21).c;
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
                                p73 b2 = ((pg9) list2.get(i23)).b();
                                if (b2 != null && b2.b0(d) != 0) {
                                    j2 = b2.f(b2.K(j, d));
                                    break;
                                }
                            }
                            i22++;
                            iArr4 = iArr3;
                        }
                        long j3 = j2;
                        if (this.O) {
                            f73 f73Var2 = this.L;
                            int i24 = this.M;
                            int[] iArr7 = i73Var.a;
                            List list3 = f73Var2.b(i24).c;
                            lr5 p3 = or5.p();
                            int length = iArr7.length;
                            for (int i25 = i15; i25 < length; i25++) {
                                p3.d(((ea) list3.get(iArr7[i25])).c);
                            }
                            de9 f3 = p3.f();
                            for (int i26 = i15; i26 < k84Var2.length(); i26++) {
                                jq4 jq4Var3 = ((pg9) f3.get(k84Var2.j(i26))).a;
                                if (!pj7.a(jq4Var3.t, jq4Var3.l)) {
                                    r13 = i17;
                                    break;
                                }
                            }
                        }
                        r13 = i15;
                        ni2 ni2Var = this.b;
                        wd6 wd6Var = this.n;
                        f73 f73Var3 = this.L;
                        sda sdaVar = this.f;
                        int i27 = this.M;
                        int[] iArr8 = i73Var.a;
                        int i28 = i73Var.b;
                        long j4 = this.h;
                        a8c a8cVar = this.c;
                        n83 createDataSource = ((l83) ni2Var.b).createDataSource();
                        if (a8cVar != null) {
                            createDataSource.addTransferListener(a8cVar);
                        }
                        i3 = i19;
                        vk8 vk8Var2 = vk8Var;
                        iArr2 = iArr3;
                        yi2 yi2Var = new yi2(i73Var.b, iArr5, jq4VarArr, new vb3((z31) ni2Var.c, wd6Var, f73Var3, sdaVar, i27, iArr8, k84Var2, i28, createDataSource, j4, r29, f2, vk8Var), this, this.r, j, this.d, this.G, this.e, this.F, r13, j3, null);
                        long j5 = this.R;
                        if (yi2Var.S) {
                            long j6 = yi2Var.R;
                            if (j6 != Long.MIN_VALUE && (j5 == Long.MIN_VALUE || j5 > j6)) {
                                z2 = true;
                                yi2Var.R = j5;
                                yi2Var.y.K(j5);
                                for (sx9 sx9Var : yi2Var.E) {
                                    sx9Var.K(j5);
                                }
                                i2 = 0;
                                if (z2) {
                                    yi2Var.S = false;
                                    yi2Var.f.z(yi2Var);
                                }
                                synchronized (this) {
                                    this.E.put(yi2Var, vk8Var2);
                                }
                                ux9VarArr[i3] = yi2Var;
                            }
                        }
                        z2 = false;
                        yi2Var.R = j5;
                        yi2Var.y.K(j5);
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
                            ux9VarArr[i3] = new n64((o64) this.N.get(i73Var.d), k84Var2.c().d[i2], this.L.d);
                        }
                    }
                } else {
                    iArr2 = iArr4;
                    i2 = i6;
                    i3 = i13;
                    if (r12 instanceof yi2) {
                        ((yi2) r12).e.i = k84Var2;
                    }
                }
            }
            i13 = i3 + 1;
            k84VarArr2 = k84VarArr;
            i6 = i2;
            iArr4 = iArr2;
            i = -1;
            z = true;
        }
        int[] iArr9 = iArr4;
        ?? r1 = i6;
        int i29 = r1;
        while (i29 < k84VarArr.length) {
            if (ux9VarArr[i29] != null || k84VarArr[i29] == null) {
                iArr = iArr9;
            } else {
                iArr = iArr9;
                i73 i73Var2 = this.w[iArr[i29]];
                if (i73Var2.c != 1) {
                    continue;
                } else {
                    int i30 = i(iArr, i29);
                    if (i30 != -1) {
                        yi2 yi2Var2 = (yi2) ux9VarArr[i30];
                        int i31 = i73Var2.b;
                        boolean[] zArr5 = yi2Var2.d;
                        sx9[] sx9VarArr = yi2Var2.E;
                        for (int i32 = r1; i32 < sx9VarArr.length; i32++) {
                            if (yi2Var2.b[i32] == i31) {
                                y1f.p(!zArr5[i32]);
                                zArr5[i32] = true;
                                sx9VarArr[i32].J(j, true);
                                ux9VarArr[i29] = new xi2(yi2Var2, yi2Var2, sx9VarArr[i32], i32);
                            }
                        }
                        rmb.c();
                        return 0L;
                    }
                    ux9VarArr[i29] = new h44();
                }
            }
            i29++;
            iArr9 = iArr;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length2 = ux9VarArr.length;
        for (int i33 = r1; i33 < length2; i33++) {
            ?? r9 = ux9VarArr[i33];
            if (r9 instanceof yi2) {
                yi2 yi2Var3 = (yi2) r9;
                if (this.P) {
                    yi2Var3.P = true;
                }
                arrayList.add(yi2Var3);
            } else if (r9 instanceof n64) {
                arrayList2.add((n64) r9);
            }
        }
        yi2[] yi2VarArr = new yi2[arrayList.size()];
        this.I = yi2VarArr;
        arrayList.toArray(yi2VarArr);
        n64[] n64VarArr = new n64[arrayList2.size()];
        this.J = n64VarArr;
        arrayList2.toArray(n64VarArr);
        dk7 dk7Var = this.x;
        AbstractList b3 = mye.b(arrayList, new b41((byte) 4));
        dk7Var.getClass();
        this.K = new hs2(arrayList, b3);
        if (this.O) {
            this.O = r1;
            this.Q = j;
            if (!this.P) {
                yi2[] yi2VarArr2 = this.I;
                int length3 = yi2VarArr2.length;
                int i34 = r1;
                while (true) {
                    if (i34 >= length3) {
                        break;
                    }
                    if (yi2VarArr2[i34].z()) {
                        this.S = true;
                        yi2[] yi2VarArr3 = this.I;
                        int length4 = yi2VarArr3.length;
                        for (int i35 = r1; i35 < length4; i35++) {
                            yi2VarArr3[i35].Q = true;
                        }
                    } else {
                        i34++;
                    }
                }
            }
        }
        return j;
    }

    @Override // bx6
    public final void d() {
        this.P = true;
    }

    @Override // gda
    public final long e() {
        return this.K.e();
    }

    @Override // gda
    public final boolean f() {
        return this.K.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
    
        if (r3 < (((r9.Z() + r7) + r10) - 1)) goto L18;
     */
    @Override // bx6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long h(long j, v3a v3aVar) {
        long j2;
        long j3 = j;
        yi2[] yi2VarArr = this.I;
        int length = yi2VarArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            yi2 yi2Var = yi2VarArr[i2];
            if (yi2Var.a == 2) {
                tb3[] tb3VarArr = yi2Var.e.h;
                int length2 = tb3VarArr.length;
                while (i < length2) {
                    tb3 tb3Var = tb3VarArr[i];
                    p73 p73Var = tb3Var.d;
                    long j4 = tb3Var.f;
                    p73 p73Var2 = tb3Var.d;
                    if (p73Var != null) {
                        long c = tb3Var.c();
                        if (c != 0) {
                            p73Var2.getClass();
                            long K = p73Var2.K(j3, tb3Var.e) + j4;
                            long e = tb3Var.e(K);
                            if (e < j3) {
                                if (c != -1) {
                                    p73Var2.getClass();
                                }
                                j2 = tb3Var.e(K + 1);
                                return v3aVar.a(j3, e, j2);
                            }
                            j2 = e;
                            return v3aVar.a(j3, e, j2);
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
            i73[] i73VarArr = this.w;
            int i3 = i73VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && i73VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    @Override // bx6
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
    @Override // bx6
    public final long k(long j) {
        int i;
        ah0 ah0Var;
        boolean J;
        int i2;
        boolean z;
        ah0 ah0Var2;
        yi2[] yi2VarArr = this.I;
        int length = yi2VarArr.length;
        boolean z2 = false;
        int i3 = 0;
        while (i3 < length) {
            yi2 yi2Var = yi2VarArr[i3];
            sx9[] sx9VarArr = yi2Var.E;
            sx9 sx9Var = yi2Var.y;
            u07 u07Var = yi2Var.r;
            ?? r14 = yi2Var.w;
            yi2Var.K = j;
            yi2Var.N = z2;
            yi2Var.O = z2;
            if (yi2Var.y()) {
                yi2Var.J = j;
                z = z2;
                i = i3;
            } else {
                ?? r15 = z2;
                while (true) {
                    if (r15 >= r14.size()) {
                        i = i3;
                        break;
                    }
                    ah0Var = (ah0) r14.get(r15);
                    long j2 = ah0Var.h;
                    i = i3;
                    if (j2 == j && ah0Var.w == -9223372036854775807L) {
                        break;
                    }
                    if (j2 > j) {
                        break;
                    }
                    r15++;
                    i3 = i;
                }
                ah0Var = null;
                if (ah0Var != null) {
                    J = sx9Var.I(ah0Var.d(0));
                } else {
                    long e = yi2Var.e();
                    J = sx9Var.J(j, e == Long.MIN_VALUE || j < e);
                }
                if (!J || (ah0Var2 = yi2Var.M) == null) {
                    i2 = 0;
                } else {
                    i2 = 0;
                    if (ah0Var2.d(0) <= sx9Var.v()) {
                        J = false;
                    }
                }
                if (J) {
                    yi2Var.L = yi2Var.B(sx9Var.v(), i2);
                    for (sx9 sx9Var2 : sx9VarArr) {
                        sx9Var2.J(j, true);
                    }
                } else {
                    yi2Var.J = j;
                    yi2Var.S = false;
                    r14.clear();
                    yi2Var.L = 0;
                    if (u07Var.Z()) {
                        sx9Var.l();
                        for (sx9 sx9Var3 : sx9VarArr) {
                            sx9Var3.l();
                        }
                        u07Var.w();
                    } else {
                        u07Var.d = null;
                        z = false;
                        sx9Var.G(false);
                        for (sx9 sx9Var4 : yi2Var.E) {
                            sx9Var4.G(false);
                        }
                    }
                }
                z = false;
            }
            i3 = i + 1;
            z2 = z;
        }
        n64[] n64VarArr = this.J;
        int length2 = n64VarArr.length;
        for (?? r5 = z2; r5 < length2; r5++) {
            n64 n64Var = n64VarArr[r5];
            int b = mhc.b(n64Var.c, j, true);
            n64Var.h = b;
            n64Var.n = (n64Var.d && b == n64Var.c.length) ? j : -9223372036854775807L;
        }
        return j;
    }

    @Override // bx6
    public final void l(long j) {
        for (yi2 yi2Var : this.I) {
            sx9 sx9Var = yi2Var.y;
            if (!yi2Var.y()) {
                int i = sx9Var.q;
                sx9Var.k(j, true);
                int i2 = sx9Var.q;
                if (i2 > i) {
                    long r = sx9Var.r();
                    int i3 = 0;
                    while (true) {
                        sx9[] sx9VarArr = yi2Var.E;
                        if (i3 >= sx9VarArr.length) {
                            break;
                        }
                        sx9VarArr[i3].k(r, yi2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(yi2Var.B(i2, 0), yi2Var.L);
                if (min > 0) {
                    mhc.Y(0, min, yi2Var.w);
                    yi2Var.L -= min;
                }
            }
        }
    }

    @Override // bx6
    public final long n() {
        if (!this.S) {
            return -9223372036854775807L;
        }
        boolean z = false;
        for (yi2 yi2Var : this.I) {
            yi2Var.getClass();
            try {
                boolean z2 = yi2Var.O;
                yi2Var.O = false;
                z |= z2;
            } catch (Throwable th) {
                yi2Var.O = false;
                throw th;
            }
        }
        yi2[] yi2VarArr = this.I;
        int length = yi2VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                this.S = false;
                for (yi2 yi2Var2 : this.I) {
                    yi2Var2.Q = false;
                }
            } else {
                if (yi2VarArr[i].z()) {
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

    @Override // bx6
    public final void o(ax6 ax6Var, long j) {
        this.H = ax6Var;
        ax6Var.a(this);
    }

    @Override // bx6
    public final z6c q() {
        return this.s;
    }

    @Override // gda
    public final boolean r(ce6 ce6Var) {
        return this.K.r(ce6Var);
    }

    @Override // gda
    public final long s() {
        return this.K.s();
    }

    @Override // gda
    public final void t(long j) {
        int i;
        yi2[] yi2VarArr = this.I;
        int length = yi2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            yi2 yi2Var = yi2VarArr[i2];
            if (!yi2Var.r.Z()) {
                long d = this.L.d(this.M);
                sx9 sx9Var = yi2Var.y;
                y1f.p(!yi2Var.r.Z());
                if (!yi2Var.y() && d != -9223372036854775807L && !yi2Var.w.isEmpty()) {
                    ah0 v = yi2Var.v();
                    long j2 = v.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = v.n;
                    }
                    if (j2 > d) {
                        long s = sx9Var.s();
                        if (s > d) {
                            sx9Var.m(Math.max(d, sx9Var.t() + 1));
                            sx9[] sx9VarArr = yi2Var.E;
                            int length2 = sx9VarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                sx9 sx9Var2 = sx9VarArr[i3];
                                sx9Var2.m(Math.max(d, sx9Var2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            yi2Var.h.B(d, yi2Var.a, s);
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

    @Override // fda
    public final void z(gda gdaVar) {
        this.H.z(this);
    }
}
