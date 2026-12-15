// default package

import android.net.Uri;
import android.util.SparseArray;
import j$.util.Objects;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class fn5 implements c07, xn5 {
    public final boolean E;
    public final cp8 F;
    public final wl4 G = new wl4((Object) this, (byte) 9);
    public b07 H;
    public int I;
    public acc J;
    public eo5[] K;
    public eo5[] L;
    public int M;
    public ut2 N;
    public final long O;
    public final ee3 a;
    public final ie3 b;
    public final xi9 c;
    public final bdc d;
    public final ou3 e;
    public final lu3 f;
    public final yhf h;
    public final kq n;
    public final v37 r;
    public final IdentityHashMap s;
    public final kx8 w;
    public final hn7 x;
    public final boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public fn5(ee3 ee3Var, ie3 ie3Var, xi9 xi9Var, bdc bdcVar, ou3 ou3Var, lu3 lu3Var, yhf yhfVar, kq kqVar, v37 v37Var, hn7 hn7Var, boolean z, int i, cp8 cp8Var) {
        this.a = ee3Var;
        this.b = ie3Var;
        this.c = xi9Var;
        this.d = bdcVar;
        this.e = ou3Var;
        this.f = lu3Var;
        this.h = yhfVar;
        this.n = kqVar;
        this.r = v37Var;
        this.x = hn7Var;
        this.y = z;
        this.E = i;
        this.F = cp8Var;
        hn7Var.getClass();
        wu5 wu5Var = yu5.b;
        ii9 ii9Var = ii9.e;
        this.N = new ut2(ii9Var, ii9Var);
        this.s = new IdentityHashMap();
        this.w = new kx8((byte) 24);
        this.K = new eo5[0];
        this.L = new eo5[0];
        this.O = Long.MIN_VALUE;
    }

    public static hs4 i(hs4 hs4Var, hs4 hs4Var2, boolean z) {
        km7 km7Var;
        int i;
        String str;
        String str2;
        yu5 yu5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        wu5 wu5Var = yu5.b;
        ii9 ii9Var = ii9.e;
        int i5 = -1;
        if (hs4Var2 != null) {
            str2 = hs4Var2.l;
            km7Var = hs4Var2.m;
            i2 = hs4Var2.N;
            i = hs4Var2.e;
            i3 = hs4Var2.f;
            str = hs4Var2.d;
            str3 = hs4Var2.b;
            yu5Var = hs4Var2.c;
        } else {
            String w = nmc.w(1, hs4Var.l);
            km7Var = hs4Var.m;
            if (z) {
                i2 = hs4Var.N;
                i = hs4Var.e;
                i3 = hs4Var.f;
                str = hs4Var.d;
                str3 = hs4Var.b;
                str2 = w;
                yu5Var = hs4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                yu5Var = ii9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = tm7.d(str2);
        if (z) {
            int i6 = hs4Var.i;
            i5 = hs4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        gs4 gs4Var = new gs4();
        gs4Var.a = hs4Var.a;
        gs4Var.b = str3;
        gs4Var.c = yu5.q(yu5Var);
        gs4Var.r = tm7.n(hs4Var.s);
        gs4Var.s = tm7.n(d);
        gs4Var.k = str2;
        gs4Var.l = km7Var;
        gs4Var.i = i4;
        gs4Var.j = i5;
        gs4Var.M = i2;
        gs4Var.e = i;
        gs4Var.f = i3;
        gs4Var.d = str;
        return new hs4(gs4Var);
    }

    @Override // xn5
    public final void a() {
        for (eo5 eo5Var : this.K) {
            v37 v37Var = eo5Var.s;
            cn5 cn5Var = eo5Var.d;
            ArrayList arrayList = eo5Var.E;
            if (!arrayList.isEmpty()) {
                en5 en5Var = (en5) l1f.b(arrayList);
                int c = cn5Var.c(en5Var);
                int i = en5Var.F;
                if (c == 1) {
                    if (!en5Var.h()) {
                        k7f.p(i != -1);
                        on5 b = cn5Var.g.b(en5Var.y, false);
                        b.getClass();
                        yu5 yu5Var = b.r;
                        int i2 = (int) (en5Var.s - b.k);
                        en5Var.b0 = i2 < 0 ? 0L : ((jn5) (i2 < yu5Var.size() ? ((ln5) yu5Var.get(i2)).y : b.s).get(i)).c;
                    }
                } else if (c == 0) {
                    eo5Var.I.post(new rj5(eo5Var, en5Var, (byte) 5));
                } else if (c == 2 && !eo5Var.k0 && v37Var.Y()) {
                    v37Var.s();
                }
            }
        }
        this.H.c(this);
    }

    @Override // xn5
    public final boolean b(Uri uri, qd qdVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        zg6 zg6Var;
        int u;
        eo5[] eo5VarArr = this.K;
        int length = eo5VarArr.length;
        int i2 = 0;
        boolean z4 = false;
        while (i2 < length) {
            eo5 eo5Var = eo5VarArr[i2];
            cn5 cn5Var = eo5Var.d;
            zn5[] zn5VarArr = cn5Var.e;
            HashMap hashMap = cn5Var.g.d;
            int length2 = zn5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                zn5 zn5Var = zn5VarArr[i3];
                he3 he3Var = (he3) hashMap.get(uri);
                if (zn5Var.equals(he3Var != null ? he3Var.a : null)) {
                    if (z) {
                        zg6Var = null;
                    } else {
                        yg6 a = cn5Var.a(uri);
                        eo5Var.r.getClass();
                        zg6Var = yhf.u3(a, qdVar);
                    }
                    cn5Var.p = uri;
                    if (zg6Var != null) {
                        byte b = zg6Var.a;
                        dn5 dn5Var = cn5Var.h;
                        if (dn5Var == null || !dn5Var.k) {
                            dn5Var = null;
                        }
                        i = i2;
                        boolean z5 = false;
                        long j = zg6Var.b;
                        if (b == 1) {
                            z2 = false;
                            if (dn5Var != null) {
                                cn5Var.s.f();
                                z3 = dn5Var.a(j);
                            } else {
                                he3 he3Var2 = (he3) hashMap.get(uri);
                                if (he3Var2 != null) {
                                    z3 = he3Var2.a(j, uri, null);
                                }
                            }
                        } else {
                            if (b != 2) {
                                prb.b(ps9.j(b, "Invalid fallback selection type: "));
                                return false;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= zn5VarArr.length) {
                                    z2 = z5;
                                    i4 = -1;
                                    break;
                                }
                                zn5 zn5Var2 = zn5VarArr[i4];
                                z2 = z5;
                                he3 he3Var3 = (he3) hashMap.get(uri);
                                if (zn5Var2.equals(he3Var3 != null ? he3Var3.a : null)) {
                                    break;
                                }
                                i4++;
                                z5 = z2;
                            }
                            if (i4 != -1 && (u = cn5Var.s.u(i4)) != -1 && cn5Var.s.p(u, j)) {
                                he3 he3Var4 = (he3) hashMap.get(uri);
                                if (he3Var4 != null ? he3Var4.a(j, uri, null) : z2) {
                                    z3 = true;
                                }
                            }
                        }
                    }
                } else {
                    i3++;
                }
            }
            i = i2;
            z2 = false;
            z3 = z2;
            z4 |= z3;
            i2 = i + 1;
        }
        this.H.c(this);
        return z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eo5 c(String str, int i, zn5[] zn5VarArr, hs4[] hs4VarArr, hs4 hs4Var, List list, Map map, long j) {
        boolean z;
        eo5 eo5Var = new eo5(str, i, this.G, new cn5(this.a, this.b, zn5VarArr, hs4VarArr, this.c, this.d, this.w, list, this.F), map, this.r, j, hs4Var, this.e, this.f, this.h, this.n, this.E ? 1 : 0, null);
        boolean z2 = eo5Var.k0;
        long j2 = this.O;
        if (z2) {
            long j3 = eo5Var.l0;
            if (j3 != Long.MIN_VALUE && (j2 == Long.MIN_VALUE || j2 > j3)) {
                z = true;
                eo5Var.l0 = j2;
                if (eo5Var.T) {
                    for (do5 do5Var : eo5Var.M) {
                        do5Var.K(j2);
                    }
                }
                if (z) {
                    eo5Var.k0 = false;
                    eo5Var.c.c(eo5Var);
                }
                return eo5Var;
            }
        }
        z = false;
        eo5Var.l0 = j2;
        if (eo5Var.T) {
        }
        if (z) {
        }
        return eo5Var;
    }

    @Override // iha
    public final boolean d() {
        return this.N.d();
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x0272, code lost:
    
        if (r3.m() != r12.i.a(r6.d)) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x011a, code lost:
    
        if (r45 == r3.g0) goto L59;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x032d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012b  */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r30v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // c07
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long e(ca4[] ca4VarArr, boolean[] zArr, x1a[] x1aVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        x1a[] x1aVarArr2;
        int[] iArr;
        boolean z;
        ?? r9;
        cn5 cn5Var;
        int i;
        int i2;
        x1a[] x1aVarArr3;
        int i3;
        int[] iArr2;
        eo5[] eo5VarArr;
        eo5 eo5Var;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        ?? r10;
        int i7;
        ca4[] ca4VarArr2;
        int[] iArr3 = new int[ca4VarArr.length];
        int[] iArr4 = new int[ca4VarArr.length];
        int i8 = 0;
        while (true) {
            int length = ca4VarArr.length;
            identityHashMap = this.s;
            if (i8 >= length) {
                break;
            }
            x1a x1aVar = x1aVarArr[i8];
            iArr3[i8] = x1aVar == null ? -1 : ((Integer) identityHashMap.get(x1aVar)).intValue();
            iArr4[i8] = -1;
            ca4 ca4Var = ca4VarArr[i8];
            if (ca4Var != null) {
                zbc c = ca4Var.c();
                int i9 = 0;
                while (true) {
                    eo5[] eo5VarArr2 = this.K;
                    if (i9 < eo5VarArr2.length) {
                        eo5 eo5Var2 = eo5VarArr2[i9];
                        eo5Var2.b();
                        if (eo5Var2.Z.b(c) != -1) {
                            iArr4[i8] = i9;
                            break;
                        }
                        i9++;
                    }
                }
            }
            i8++;
        }
        identityHashMap.clear();
        int length2 = ca4VarArr.length;
        x1a[] x1aVarArr4 = new x1a[length2];
        int length3 = ca4VarArr.length;
        x1a[] x1aVarArr5 = new x1a[length3];
        int length4 = ca4VarArr.length;
        ca4[] ca4VarArr3 = new ca4[length4];
        boolean z5 = false;
        eo5[] eo5VarArr3 = new eo5[this.K.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        while (i11 < this.K.length) {
            int i13 = length2;
            ?? r7 = z5;
            while (true) {
                x1aVarArr2 = x1aVarArr4;
                if (r7 >= ca4VarArr.length) {
                    break;
                }
                x1aVarArr5[r7] = iArr3[r7] == i11 ? x1aVarArr[r7] : null;
                ca4VarArr3[r7] = iArr4[r7] == i11 ? ca4VarArr[r7] : null;
                x1aVarArr4 = x1aVarArr2;
                r7++;
            }
            eo5 eo5Var3 = this.K[i11];
            v37 v37Var = eo5Var3.s;
            int i14 = i11;
            cn5 cn5Var2 = eo5Var3.d;
            zn5[] zn5VarArr = cn5Var2.e;
            ie3 ie3Var = cn5Var2.g;
            ArrayList arrayList = eo5Var3.E;
            eo5Var3.b();
            int i15 = eo5Var3.V;
            ?? r29 = x1aVarArr5;
            ?? r72 = z5;
            while (r72 < length4) {
                ao5 ao5Var = (ao5) r29[r72];
                if (ao5Var == null || (ca4VarArr3[r72] != null && zArr[r72])) {
                    i7 = r72;
                    ca4VarArr2 = ca4VarArr3;
                } else {
                    i7 = r72;
                    eo5Var3.V--;
                    ca4VarArr2 = ca4VarArr3;
                    if (ao5Var.c != -1) {
                        eo5 eo5Var4 = ao5Var.b;
                        int i16 = ao5Var.a;
                        eo5Var4.b();
                        eo5Var4.b0.getClass();
                        int i17 = eo5Var4.b0[i16];
                        if (i17 >= 0) {
                            k7f.p(eo5Var4.e0[i17]);
                            eo5Var4.e0[i17] = z5;
                        }
                        ao5Var.c = -1;
                    }
                    r29[i7] = 0;
                }
                ca4VarArr3 = ca4VarArr2;
                r72 = i7 + 1;
            }
            ca4[] ca4VarArr4 = ca4VarArr3;
            boolean z7 = true;
            if (!z6) {
                if (!eo5Var3.j0) {
                    iArr = iArr3;
                } else if (i15 != 0) {
                    iArr = iArr3;
                }
                z = z5;
                ca4 ca4Var2 = cn5Var2.s;
                boolean z8 = z;
                ca4 ca4Var3 = ca4Var2;
                r9 = z5;
                while (r9 < length4) {
                    int i18 = r9;
                    ca4 ca4Var4 = ca4VarArr4[i18];
                    int i19 = length4;
                    if (ca4Var4 != null) {
                        boolean z9 = z8;
                        int b = eo5Var3.Z.b(ca4Var4.c());
                        if (b == eo5Var3.c0) {
                            Uri b2 = zn5VarArr[cn5Var2.s.m()].b();
                            he3 he3Var = (he3) ie3Var.d.get(b2);
                            if (he3Var != null) {
                                HashMap hashMap = he3Var.b;
                                k7f.p(hashMap.containsKey(b2));
                                ge3 ge3Var = (ge3) hashMap.get(b2);
                                ge3Var.getClass();
                                ge3Var.x = z5;
                            }
                            cn5Var2.s = ca4Var4;
                            ca4Var3 = ca4Var4;
                        }
                        if (r29[i18] == 0) {
                            eo5Var3.V++;
                            ao5 ao5Var2 = new ao5(eo5Var3, b);
                            r29[i18] = ao5Var2;
                            zArr2[i18] = z7;
                            if (eo5Var3.b0 != null) {
                                ao5Var2.c();
                                int i20 = eo5Var3.b0[b];
                                if (!z9 && i20 >= 0) {
                                    do5 do5Var = eo5Var3.M[i20];
                                    z8 = (do5Var.v() == 0 || do5Var.J(j, z7)) ? false : true;
                                }
                            }
                        }
                        z8 = z9;
                    }
                    length4 = i19;
                    z5 = false;
                    z7 = true;
                    r9 = i18 + 1;
                }
                int i21 = length4;
                boolean z10 = z8;
                if (eo5Var3.V != 0) {
                    Uri b3 = zn5VarArr[cn5Var2.s.m()].b();
                    he3 he3Var2 = (he3) ie3Var.d.get(b3);
                    if (he3Var2 != null) {
                        HashMap hashMap2 = he3Var2.b;
                        k7f.p(hashMap2.containsKey(b3));
                        ge3 ge3Var2 = (ge3) hashMap2.get(b3);
                        ge3Var2.getClass();
                        ge3Var2.x = false;
                    }
                    cn5Var2.o = null;
                    eo5Var3.X = null;
                    eo5Var3.i0 = true;
                    arrayList.clear();
                    if (v37Var.Y()) {
                        if (eo5Var3.T) {
                            for (do5 do5Var2 : eo5Var3.M) {
                                do5Var2.l();
                            }
                        }
                        v37Var.s();
                    } else {
                        eo5Var3.H();
                    }
                    cn5Var = cn5Var2;
                    i4 = i10;
                    i2 = i13;
                    x1aVarArr3 = x1aVarArr2;
                    i3 = i14;
                    z2 = z10;
                    iArr2 = iArr4;
                    eo5VarArr = eo5VarArr3;
                    eo5Var = eo5Var3;
                } else {
                    boolean z11 = true;
                    if (arrayList.isEmpty() || Objects.equals(ca4Var3, ca4Var2)) {
                        cn5Var = cn5Var2;
                        i = i10;
                        i2 = i13;
                        x1aVarArr3 = x1aVarArr2;
                        i3 = i14;
                        iArr2 = iArr4;
                        eo5VarArr = eo5VarArr3;
                        eo5Var = eo5Var3;
                    } else {
                        if (eo5Var3.j0) {
                            cn5Var = cn5Var2;
                            i = i10;
                            i2 = i13;
                            x1aVarArr3 = x1aVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            eo5VarArr = eo5VarArr3;
                            eo5Var = eo5Var3;
                        } else {
                            long j2 = j < 0 ? -j : 0L;
                            en5 A = eo5Var3.A();
                            long j3 = j2;
                            ys6[] b4 = cn5Var2.b(A, j);
                            cn5Var = cn5Var2;
                            List list = eo5Var3.F;
                            i = i10;
                            i2 = i13;
                            x1aVarArr3 = x1aVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            eo5VarArr = eo5VarArr3;
                            eo5Var = eo5Var3;
                            ca4 ca4Var5 = ca4Var3;
                            ca4Var5.b(j, j3, -9223372036854775807L, list, b4);
                            z11 = true;
                        }
                        eo5Var.i0 = z11;
                        z3 = z11;
                        z2 = z3;
                        if (z2) {
                            i4 = i;
                        } else {
                            eo5Var.I(j, z3);
                            i4 = i;
                            int i22 = 0;
                            while (i22 < i4) {
                                if (r29[i22] != 0) {
                                    zArr2[i22] = z11;
                                }
                                i22++;
                                z11 = true;
                            }
                        }
                    }
                    z3 = z6;
                    z2 = z10;
                    if (z2) {
                    }
                }
                ArrayList arrayList2 = eo5Var.J;
                arrayList2.clear();
                for (i5 = 0; i5 < i4; i5++) {
                    ?? r8 = r29[i5];
                    if (r8 != 0) {
                        arrayList2.add((ao5) r8);
                    }
                }
                eo5Var.j0 = true;
                i6 = 0;
                z4 = false;
                while (i6 < ca4VarArr.length) {
                    ?? r82 = r29[i6];
                    int i23 = i3;
                    if (iArr2[i6] == i23) {
                        r82.getClass();
                        r10 = x1aVarArr3;
                        r10[i6] = r82;
                        identityHashMap.put(r82, Integer.valueOf(i23));
                        z4 = true;
                    } else {
                        r10 = x1aVarArr3;
                        if (iArr[i6] == i23) {
                            k7f.p(r82 == 0);
                        }
                    }
                    i6++;
                    x1aVarArr3 = r10;
                    i3 = i23;
                }
                x1a[] x1aVarArr6 = x1aVarArr3;
                int i24 = i3;
                if (!z4) {
                    int i25 = i12;
                    eo5VarArr[i25] = eo5Var;
                    i12 = i25 + 1;
                    if (i25 == 0) {
                        cn5Var.m = true;
                        if (!z2) {
                            eo5[] eo5VarArr4 = this.L;
                            if (eo5VarArr4.length != 0 && eo5Var == eo5VarArr4[0]) {
                            }
                        }
                        ((SparseArray) this.w.b).clear();
                        z6 = true;
                    } else {
                        cn5Var.m = i24 < this.M;
                    }
                }
                i11 = i24 + 1;
                iArr4 = iArr2;
                iArr3 = iArr;
                eo5VarArr3 = eo5VarArr;
                x1aVarArr5 = r29;
                ca4VarArr3 = ca4VarArr4;
                length2 = i2;
                z5 = false;
                i10 = i4;
                x1aVarArr4 = x1aVarArr6;
                length4 = i21;
            }
            iArr = iArr3;
            z = true;
            ca4 ca4Var22 = cn5Var2.s;
            boolean z82 = z;
            ca4 ca4Var32 = ca4Var22;
            r9 = z5;
            while (r9 < length4) {
            }
            int i212 = length4;
            boolean z102 = z82;
            if (eo5Var3.V != 0) {
            }
            ArrayList arrayList22 = eo5Var.J;
            arrayList22.clear();
            while (i5 < i4) {
            }
            eo5Var.j0 = true;
            i6 = 0;
            z4 = false;
            while (i6 < ca4VarArr.length) {
            }
            x1a[] x1aVarArr62 = x1aVarArr3;
            int i242 = i3;
            if (!z4) {
            }
            i11 = i242 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            eo5VarArr3 = eo5VarArr;
            x1aVarArr5 = r29;
            ca4VarArr3 = ca4VarArr4;
            length2 = i2;
            z5 = false;
            i10 = i4;
            x1aVarArr4 = x1aVarArr62;
            length4 = i212;
        }
        boolean z12 = z5;
        System.arraycopy(x1aVarArr4, z12 ? 1 : 0, x1aVarArr, z12 ? 1 : 0, length2);
        eo5[] eo5VarArr5 = (eo5[]) nmc.V(i12, eo5VarArr3);
        this.L = eo5VarArr5;
        ii9 r = yu5.r(eo5VarArr5);
        AbstractList b5 = y3f.b(r, new y41((byte) 8));
        this.x.getClass();
        this.N = new ut2(r, b5);
        return j;
    }

    @Override // iha
    public final long g() {
        return this.N.g();
    }

    @Override // c07
    public final long h(long j, y7a y7aVar) {
        eo5[] eo5VarArr = this.L;
        int length = eo5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            eo5 eo5Var = eo5VarArr[i];
            if (eo5Var.R == 2) {
                cn5 cn5Var = eo5Var.d;
                ie3 ie3Var = cn5Var.g;
                int d = cn5Var.s.d();
                zn5[] zn5VarArr = cn5Var.e;
                on5 b = (d >= zn5VarArr.length || d == -1) ? null : ie3Var.b(zn5VarArr[cn5Var.s.m()].b(), true);
                if (b != null) {
                    yu5 yu5Var = b.r;
                    if (!yu5Var.isEmpty()) {
                        long j2 = b.h - ie3Var.M;
                        long j3 = j - j2;
                        int d2 = nmc.d(yu5Var, Long.valueOf(j3), true);
                        long j4 = ((ln5) yu5Var.get(d2)).e;
                        return y7aVar.a(j3, j4, (!b.c || d2 == yu5Var.size() - 1) ? j4 : ((ln5) yu5Var.get(d2 + 1)).e) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // c07
    public final void k() {
        for (eo5 eo5Var : this.K) {
            eo5Var.F();
            if (eo5Var.k0 && !eo5Var.U) {
                throw v68.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // c07
    public final long m(long j) {
        eo5[] eo5VarArr = this.L;
        if (eo5VarArr.length > 0) {
            boolean I = eo5VarArr[0].I(j, false);
            int i = 1;
            while (true) {
                eo5[] eo5VarArr2 = this.L;
                if (i >= eo5VarArr2.length) {
                    break;
                }
                eo5VarArr2[i].I(j, I);
                i++;
            }
            if (I) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override // c07
    public final void n(long j) {
        for (eo5 eo5Var : this.L) {
            if (eo5Var.T && !eo5Var.D()) {
                int length = eo5Var.M.length;
                for (int i = 0; i < length; i++) {
                    eo5Var.M[i].k(j, eo5Var.e0[i]);
                }
            }
        }
    }

    @Override // c07
    public final long p() {
        return -9223372036854775807L;
    }

    @Override // c07
    public final void q(b07 b07Var, long j) {
        String str;
        ee3 ee3Var;
        boolean z;
        Map map;
        eo5[] eo5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        yu5 yu5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.H = b07Var;
        ie3 ie3Var = this.b;
        ie3Var.e.add(this);
        sn5 sn5Var = ie3Var.w;
        sn5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        yu5 c = ie3Var.c(0);
        c.getClass();
        yu5 c2 = ie3Var.c(2);
        c2.getClass();
        yu5 c3 = ie3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.I = 0;
        ArrayList arrayList3 = new ArrayList();
        ee3 ee3Var2 = this.a;
        boolean z4 = this.y;
        if (isEmpty) {
            str = "ID3";
            ee3Var = ee3Var2;
            z = z4;
            map = map3;
        } else {
            hs4 hs4Var = sn5Var.j;
            List list2 = sn5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                hs4 hs4Var2 = ((zn5) c.get(i6)).a.a;
                int i7 = hs4Var2.B;
                String str2 = hs4Var2.l;
                if (i7 > 0 || nmc.w(2, str2) != null) {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                } else if (nmc.w(1, str2) != null) {
                    iArr[i6] = 1;
                    i5++;
                } else {
                    iArr[i6] = -1;
                }
            }
            int i8 = i5;
            if (i4 > 0) {
                z3 = false;
                i3 = i4;
                z2 = true;
            } else if (i8 < size) {
                int i9 = size - i8;
                z2 = false;
                i3 = i9;
                z3 = true;
            } else {
                z2 = false;
                z3 = false;
                i3 = size;
            }
            zn5[] zn5VarArr = new zn5[i3];
            hs4[] hs4VarArr = new hs4[i3];
            int i10 = 0;
            boolean z5 = z2;
            int i11 = 0;
            while (i11 < c.size()) {
                if (z5) {
                    list = list2;
                    if (iArr[i11] != 2) {
                        i11++;
                        list2 = list;
                    }
                } else {
                    list = list2;
                }
                if (!z3 || iArr[i11] != 1) {
                    zn5 zn5Var = (zn5) c.get(i11);
                    zn5VarArr[i10] = zn5Var;
                    hs4VarArr[i10] = zn5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = hs4VarArr[0].l;
            int v = nmc.v(2, str3);
            int v2 = nmc.v(1, str3);
            boolean z6 = (v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0;
            z = z4;
            eo5 c4 = c("main", (z5 || v2 <= 0) ? 0 : 1, zn5VarArr, hs4VarArr, hs4Var, list3, map3, j);
            arrayList3.add(c4);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    hs4[] hs4VarArr2 = new hs4[i3];
                    int i12 = 0;
                    while (i12 < i3) {
                        hs4 hs4Var3 = hs4VarArr[i12];
                        hs4[] hs4VarArr3 = hs4VarArr;
                        String w = nmc.w(2, hs4Var3.l);
                        String d = tm7.d(w);
                        gs4 gs4Var = new gs4();
                        gs4Var.a = hs4Var3.a;
                        gs4Var.b = hs4Var3.b;
                        gs4Var.c = yu5.q(hs4Var3.c);
                        gs4Var.r = tm7.n(hs4Var3.s);
                        gs4Var.s = tm7.n(d);
                        gs4Var.k = w;
                        gs4Var.l = hs4Var3.m;
                        gs4Var.i = hs4Var3.i;
                        gs4Var.j = hs4Var3.j;
                        gs4Var.z = hs4Var3.A;
                        gs4Var.A = hs4Var3.B;
                        gs4Var.a(hs4Var3.F);
                        gs4Var.e = hs4Var3.e;
                        gs4Var.f = hs4Var3.f;
                        gs4Var.K = hs4Var3.L;
                        hs4VarArr2[i12] = new hs4(gs4Var);
                        i12++;
                        hs4VarArr = hs4VarArr3;
                        map3 = map3;
                    }
                    hs4[] hs4VarArr4 = hs4VarArr;
                    map = map3;
                    arrayList4.add(new zbc("main", hs4VarArr2));
                    if (v2 > 0 && (hs4Var != null || c2.isEmpty())) {
                        gs4 a = i(hs4VarArr4[0], hs4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new zbc("main:audio", new hs4(a)));
                    }
                    if (list3 != null) {
                        for (int i13 = 0; i13 < list3.size(); i13++) {
                            String j2 = ps9.j(i13, "main:cc:");
                            gs4 a2 = ee3Var2.e((hs4) list3.get(i13)).a();
                            a2.m = "main";
                            arrayList4.add(new zbc(j2, new hs4(a2)));
                        }
                    }
                    ee3Var = ee3Var2;
                } else {
                    map = map3;
                    ee3Var = ee3Var2;
                    hs4[] hs4VarArr5 = new hs4[i3];
                    for (int i14 = 0; i14 < i3; i14++) {
                        hs4VarArr5[i14] = i(hs4VarArr[i14], hs4Var, true);
                    }
                    arrayList4.add(new zbc("main", hs4VarArr5));
                }
                gs4 gs4Var2 = new gs4();
                str = "ID3";
                gs4Var2.a = str;
                gs4Var2.s = tm7.n("application/id3");
                gs4Var2.m = "main";
                zbc zbcVar = new zbc("main:id3", new hs4(gs4Var2));
                arrayList4.add(zbcVar);
                c4.G((zbc[]) arrayList4.toArray(new zbc[0]), arrayList4.indexOf(zbcVar));
            } else {
                map = map3;
                str = "ID3";
                ee3Var = ee3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i15 = 0;
        while (i15 < c2.size()) {
            String str4 = ((zn5) c2.get(i15)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i16 = 0; i16 < c2.size(); i16++) {
                    if (str4.equals(((zn5) c2.get(i16)).a.c)) {
                        zn5 zn5Var2 = (zn5) c2.get(i16);
                        hs4 hs4Var4 = zn5Var2.a.a;
                        arrayList5.add(zn5Var2);
                        arrayList6.add(hs4Var4);
                        z7 &= nmc.v(1, hs4Var4.l) == 1;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = nmc.a;
                arrayList = arrayList5;
                i2 = i15;
                yu5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                eo5 c5 = c(concat, 1, (zn5[]) arrayList5.toArray(new zn5[0]), (hs4[]) arrayList6.toArray(new hs4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(c5);
                if (z && z7) {
                    String concat2 = concat.concat(":id3");
                    gs4 gs4Var3 = new gs4();
                    gs4Var3.a = str;
                    gs4Var3.s = tm7.n("application/id3");
                    gs4Var3.m = concat;
                    c5.G(new zbc[]{new zbc(concat, (hs4[]) arrayList2.toArray(new hs4[0])), new zbc(concat2, new hs4(gs4Var3))}, 1);
                }
            } else {
                arrayList = arrayList5;
                i2 = i15;
                yu5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            }
            i15 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = yu5Var;
            hashSet2 = hashSet;
            map = map2;
        }
        Map map4 = map;
        this.M = arrayList3.size();
        ArrayList arrayList7 = new ArrayList(c3.size());
        ArrayList arrayList8 = new ArrayList(c3.size());
        HashSet hashSet3 = new HashSet();
        int i17 = 0;
        while (i17 < c3.size()) {
            String str6 = ((zn5) c3.get(i17)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i18 = 0; i18 < c3.size(); i18++) {
                    if (str6.equals(((zn5) c3.get(i18)).a.c)) {
                        zn5 zn5Var3 = (zn5) c3.get(i18);
                        arrayList7.add(zn5Var3);
                        arrayList8.add(zn5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                hs4[] hs4VarArr6 = (hs4[]) arrayList8.toArray(new hs4[0]);
                String str7 = nmc.a;
                zn5[] zn5VarArr2 = (zn5[]) arrayList7.toArray(new zn5[0]);
                wu5 wu5Var = yu5.b;
                i = i17;
                eo5 c6 = c(concat3, 3, zn5VarArr2, hs4VarArr6, null, ii9.e, map4, j);
                arrayList3.add(c6);
                int length = hs4VarArr6.length;
                hs4[] hs4VarArr7 = new hs4[length];
                for (int i19 = 0; i19 < length; i19++) {
                    hs4VarArr7[i19] = ee3Var.e(hs4VarArr6[i19]);
                }
                c6.G(new zbc[]{new zbc(concat3, hs4VarArr7)}, new int[0]);
            } else {
                i = i17;
            }
            i17 = i + 1;
        }
        eo5[] eo5VarArr2 = (eo5[]) arrayList3.toArray(new eo5[0]);
        this.K = eo5VarArr2;
        this.I = eo5VarArr2.length;
        int i20 = 0;
        while (true) {
            int i21 = this.M;
            eo5VarArr = this.K;
            if (i20 >= i21) {
                break;
            }
            eo5VarArr[i20].d.m = true;
            i20++;
        }
        for (eo5 eo5Var : eo5VarArr) {
            if (!eo5Var.U) {
                oh6 oh6Var = new oh6();
                oh6Var.a = eo5Var.g0;
                eo5Var.u(new ph6(oh6Var));
            }
        }
        this.L = this.K;
    }

    @Override // c07
    public final acc s() {
        acc accVar = this.J;
        accVar.getClass();
        return accVar;
    }

    @Override // iha
    public final boolean u(ph6 ph6Var) {
        if (this.J != null) {
            return this.N.u(ph6Var);
        }
        for (eo5 eo5Var : this.K) {
            if (!eo5Var.U) {
                oh6 oh6Var = new oh6();
                oh6Var.a = eo5Var.g0;
                eo5Var.u(new ph6(oh6Var));
            }
        }
        return false;
    }

    @Override // iha
    public final long v() {
        return this.N.v();
    }

    @Override // iha
    public final void w(long j) {
        this.N.w(j);
    }

    @Override // c07
    public final void f() {
    }
}
