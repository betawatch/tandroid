// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class sk5 implements vx6, kl5 {
    public final boolean E;
    public final ol8 F;
    public final do4 G = new do4((Object) this, (byte) 7);
    public ux6 H;
    public int I;
    public s7c J;
    public rl5[] K;
    public rl5[] L;
    public int M;
    public at2 N;
    public final long O;
    public final id3 a;
    public final md3 b;
    public final vu2 c;
    public final t8c d;
    public final rt3 e;
    public final ot3 f;
    public final qdf h;
    public final xp n;
    public final p17 r;
    public final IdentityHashMap s;
    public final yw4 w;
    public final xk7 x;
    public final boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public sk5(id3 id3Var, md3 md3Var, vu2 vu2Var, t8c t8cVar, rt3 rt3Var, ot3 ot3Var, qdf qdfVar, xp xpVar, p17 p17Var, xk7 xk7Var, boolean z, int i, ol8 ol8Var) {
        this.a = id3Var;
        this.b = md3Var;
        this.c = vu2Var;
        this.d = t8cVar;
        this.e = rt3Var;
        this.f = ot3Var;
        this.h = qdfVar;
        this.n = xpVar;
        this.r = p17Var;
        this.x = xk7Var;
        this.y = z;
        this.E = i;
        this.F = ol8Var;
        xk7Var.getClass();
        is5 is5Var = ks5.b;
        te9 te9Var = te9.e;
        this.N = new at2(te9Var, te9Var);
        this.s = new IdentityHashMap();
        this.w = new yw4((byte) 1);
        this.K = new rl5[0];
        this.L = new rl5[0];
        this.O = Long.MIN_VALUE;
    }

    public static er4 i(er4 er4Var, er4 er4Var2, boolean z) {
        ak7 ak7Var;
        int i;
        String str;
        String str2;
        ks5 ks5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        is5 is5Var = ks5.b;
        te9 te9Var = te9.e;
        int i5 = -1;
        if (er4Var2 != null) {
            str2 = er4Var2.l;
            ak7Var = er4Var2.m;
            i2 = er4Var2.N;
            i = er4Var2.e;
            i3 = er4Var2.f;
            str = er4Var2.d;
            str3 = er4Var2.b;
            ks5Var = er4Var2.c;
        } else {
            String w = hic.w(1, er4Var.l);
            ak7Var = er4Var.m;
            if (z) {
                i2 = er4Var.N;
                i = er4Var.e;
                i3 = er4Var.f;
                str = er4Var.d;
                str3 = er4Var.b;
                str2 = w;
                ks5Var = er4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                ks5Var = te9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = jk7.d(str2);
        if (z) {
            int i6 = er4Var.i;
            i5 = er4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        dr4 dr4Var = new dr4();
        dr4Var.a = er4Var.a;
        dr4Var.b = str3;
        dr4Var.c = ks5.q(ks5Var);
        dr4Var.r = jk7.n(er4Var.s);
        dr4Var.s = jk7.n(d);
        dr4Var.k = str2;
        dr4Var.l = ak7Var;
        dr4Var.i = i4;
        dr4Var.j = i5;
        dr4Var.M = i2;
        dr4Var.e = i;
        dr4Var.f = i3;
        dr4Var.d = str;
        return new er4(dr4Var);
    }

    @Override // kl5
    public final void a() {
        for (rl5 rl5Var : this.K) {
            p17 p17Var = rl5Var.s;
            ok5 ok5Var = rl5Var.d;
            ArrayList arrayList = rl5Var.E;
            if (!arrayList.isEmpty()) {
                rk5 rk5Var = (rk5) xwe.b(arrayList);
                int c = ok5Var.c(rk5Var);
                int i = rk5Var.F;
                char c2 = 1;
                if (c == 1) {
                    if (!rk5Var.h()) {
                        v2f.p(i != -1);
                        bl5 b = ok5Var.g.b(rk5Var.y, false);
                        b.getClass();
                        ks5 ks5Var = b.r;
                        int i2 = (int) (rk5Var.s - b.k);
                        rk5Var.b0 = i2 < 0 ? 0L : ((wk5) (i2 < ks5Var.size() ? ((yk5) ks5Var.get(i2)).y : b.s).get(i)).c;
                    }
                } else if (c == 0) {
                    rl5Var.I.post(new pk5(rl5Var, rk5Var, c2 == true ? 1 : 0));
                } else if (c == 2 && !rl5Var.k0 && p17Var.Z()) {
                    p17Var.w();
                }
            }
        }
        this.H.t(this);
    }

    @Override // kl5
    public final boolean b(Uri uri, md mdVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        ie6 ie6Var;
        int u;
        rl5[] rl5VarArr = this.K;
        int length = rl5VarArr.length;
        int i2 = 0;
        boolean z4 = false;
        while (i2 < length) {
            rl5 rl5Var = rl5VarArr[i2];
            ok5 ok5Var = rl5Var.d;
            ml5[] ml5VarArr = ok5Var.e;
            HashMap hashMap = ok5Var.g.d;
            int length2 = ml5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                ml5 ml5Var = ml5VarArr[i3];
                ld3 ld3Var = (ld3) hashMap.get(uri);
                if (ml5Var.equals(ld3Var != null ? ld3Var.a : null)) {
                    if (z) {
                        ie6Var = null;
                    } else {
                        he6 a = ok5Var.a(uri);
                        rl5Var.r.getClass();
                        ie6Var = qdf.u3(a, mdVar);
                    }
                    ok5Var.p = uri;
                    if (ie6Var != null) {
                        byte b = ie6Var.a;
                        qk5 qk5Var = ok5Var.h;
                        if (qk5Var == null || !qk5Var.k) {
                            qk5Var = null;
                        }
                        i = i2;
                        boolean z5 = false;
                        long j = ie6Var.b;
                        if (b == 1) {
                            z2 = false;
                            if (qk5Var != null) {
                                ok5Var.s.f();
                                z3 = qk5Var.a(j);
                            } else {
                                ld3 ld3Var2 = (ld3) hashMap.get(uri);
                                if (ld3Var2 != null) {
                                    z3 = ld3Var2.a(j, uri, null);
                                }
                            }
                        } else {
                            if (b != 2) {
                                knb.g(ep9.j(b, "Invalid fallback selection type: "));
                                return false;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= ml5VarArr.length) {
                                    z2 = z5;
                                    i4 = -1;
                                    break;
                                }
                                ml5 ml5Var2 = ml5VarArr[i4];
                                z2 = z5;
                                ld3 ld3Var3 = (ld3) hashMap.get(uri);
                                if (ml5Var2.equals(ld3Var3 != null ? ld3Var3.a : null)) {
                                    break;
                                }
                                i4++;
                                z5 = z2;
                            }
                            if (i4 != -1 && (u = ok5Var.s.u(i4)) != -1 && ok5Var.s.p(u, j)) {
                                ld3 ld3Var4 = (ld3) hashMap.get(uri);
                                if (ld3Var4 != null ? ld3Var4.a(j, uri, null) : z2) {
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
        this.H.t(this);
        return z4;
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
    /* JADX WARN: Removed duplicated region for block: B:159:0x032b A[SYNTHETIC] */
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
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // vx6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(g94[] g94VarArr, boolean[] zArr, ky9[] ky9VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        ky9[] ky9VarArr2;
        int[] iArr;
        boolean z;
        ?? r9;
        ok5 ok5Var;
        int i;
        int i2;
        ky9[] ky9VarArr3;
        int i3;
        int[] iArr2;
        rl5[] rl5VarArr;
        rl5 rl5Var;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        ?? r10;
        int i7;
        g94[] g94VarArr2;
        int[] iArr3 = new int[g94VarArr.length];
        int[] iArr4 = new int[g94VarArr.length];
        int i8 = 0;
        while (true) {
            int length = g94VarArr.length;
            identityHashMap = this.s;
            if (i8 >= length) {
                break;
            }
            ky9 ky9Var = ky9VarArr[i8];
            iArr3[i8] = ky9Var == null ? -1 : ((Integer) identityHashMap.get(ky9Var)).intValue();
            iArr4[i8] = -1;
            g94 g94Var = g94VarArr[i8];
            if (g94Var != null) {
                r7c c = g94Var.c();
                int i9 = 0;
                while (true) {
                    rl5[] rl5VarArr2 = this.K;
                    if (i9 < rl5VarArr2.length) {
                        rl5 rl5Var2 = rl5VarArr2[i9];
                        rl5Var2.g();
                        if (rl5Var2.Z.b(c) != -1) {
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
        int length2 = g94VarArr.length;
        ky9[] ky9VarArr4 = new ky9[length2];
        int length3 = g94VarArr.length;
        ky9[] ky9VarArr5 = new ky9[length3];
        int length4 = g94VarArr.length;
        g94[] g94VarArr3 = new g94[length4];
        boolean z5 = false;
        rl5[] rl5VarArr3 = new rl5[this.K.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        while (i11 < this.K.length) {
            int i13 = length2;
            ?? r7 = z5;
            while (true) {
                ky9VarArr2 = ky9VarArr4;
                if (r7 >= g94VarArr.length) {
                    break;
                }
                ky9VarArr5[r7] = iArr3[r7] == i11 ? ky9VarArr[r7] : null;
                g94VarArr3[r7] = iArr4[r7] == i11 ? g94VarArr[r7] : null;
                ky9VarArr4 = ky9VarArr2;
                r7++;
            }
            rl5 rl5Var3 = this.K[i11];
            p17 p17Var = rl5Var3.s;
            int i14 = i11;
            ok5 ok5Var2 = rl5Var3.d;
            ml5[] ml5VarArr = ok5Var2.e;
            md3 md3Var = ok5Var2.g;
            ArrayList arrayList = rl5Var3.E;
            rl5Var3.g();
            int i15 = rl5Var3.V;
            ?? r29 = ky9VarArr5;
            ?? r72 = z5;
            while (r72 < length4) {
                nl5 nl5Var = (nl5) r29[r72];
                if (nl5Var == null || (g94VarArr3[r72] != null && zArr[r72])) {
                    i7 = r72;
                    g94VarArr2 = g94VarArr3;
                } else {
                    i7 = r72;
                    rl5Var3.V--;
                    g94VarArr2 = g94VarArr3;
                    if (nl5Var.c != -1) {
                        rl5 rl5Var4 = nl5Var.b;
                        int i16 = nl5Var.a;
                        rl5Var4.g();
                        rl5Var4.b0.getClass();
                        int i17 = rl5Var4.b0[i16];
                        if (i17 >= 0) {
                            v2f.p(rl5Var4.e0[i17]);
                            rl5Var4.e0[i17] = z5;
                        }
                        nl5Var.c = -1;
                    }
                    r29[i7] = 0;
                }
                g94VarArr3 = g94VarArr2;
                r72 = i7 + 1;
            }
            g94[] g94VarArr4 = g94VarArr3;
            boolean z7 = true;
            if (!z6) {
                if (!rl5Var3.j0) {
                    iArr = iArr3;
                } else if (i15 != 0) {
                    iArr = iArr3;
                }
                z = z5;
                g94 g94Var2 = ok5Var2.s;
                boolean z8 = z;
                g94 g94Var3 = g94Var2;
                r9 = z5;
                while (r9 < length4) {
                    int i18 = r9;
                    g94 g94Var4 = g94VarArr4[i18];
                    int i19 = length4;
                    if (g94Var4 != null) {
                        boolean z9 = z8;
                        int b = rl5Var3.Z.b(g94Var4.c());
                        if (b == rl5Var3.c0) {
                            Uri b2 = ml5VarArr[ok5Var2.s.m()].b();
                            ld3 ld3Var = (ld3) md3Var.d.get(b2);
                            if (ld3Var != null) {
                                HashMap hashMap = ld3Var.b;
                                v2f.p(hashMap.containsKey(b2));
                                kd3 kd3Var = (kd3) hashMap.get(b2);
                                kd3Var.getClass();
                                kd3Var.x = z5;
                            }
                            ok5Var2.s = g94Var4;
                            g94Var3 = g94Var4;
                        }
                        if (r29[i18] == 0) {
                            rl5Var3.V++;
                            nl5 nl5Var2 = new nl5(rl5Var3, b);
                            r29[i18] = nl5Var2;
                            zArr2[i18] = z7;
                            if (rl5Var3.b0 != null) {
                                nl5Var2.b();
                                int i20 = rl5Var3.b0[b];
                                if (!z9 && i20 >= 0) {
                                    ql5 ql5Var = rl5Var3.M[i20];
                                    z8 = (ql5Var.v() == 0 || ql5Var.J(j, z7)) ? false : true;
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
                if (rl5Var3.V != 0) {
                    Uri b3 = ml5VarArr[ok5Var2.s.m()].b();
                    ld3 ld3Var2 = (ld3) md3Var.d.get(b3);
                    if (ld3Var2 != null) {
                        HashMap hashMap2 = ld3Var2.b;
                        v2f.p(hashMap2.containsKey(b3));
                        kd3 kd3Var2 = (kd3) hashMap2.get(b3);
                        kd3Var2.getClass();
                        kd3Var2.x = false;
                    }
                    ok5Var2.o = null;
                    rl5Var3.X = null;
                    rl5Var3.i0 = true;
                    arrayList.clear();
                    if (p17Var.Z()) {
                        if (rl5Var3.T) {
                            for (ql5 ql5Var2 : rl5Var3.M) {
                                ql5Var2.l();
                            }
                        }
                        p17Var.w();
                    } else {
                        rl5Var3.E();
                    }
                    ok5Var = ok5Var2;
                    i4 = i10;
                    i2 = i13;
                    ky9VarArr3 = ky9VarArr2;
                    i3 = i14;
                    z2 = z10;
                    iArr2 = iArr4;
                    rl5VarArr = rl5VarArr3;
                    rl5Var = rl5Var3;
                } else {
                    boolean z11 = true;
                    if (arrayList.isEmpty() || Objects.equals(g94Var3, g94Var2)) {
                        ok5Var = ok5Var2;
                        i = i10;
                        i2 = i13;
                        ky9VarArr3 = ky9VarArr2;
                        i3 = i14;
                        iArr2 = iArr4;
                        rl5VarArr = rl5VarArr3;
                        rl5Var = rl5Var3;
                    } else {
                        if (rl5Var3.j0) {
                            ok5Var = ok5Var2;
                            i = i10;
                            i2 = i13;
                            ky9VarArr3 = ky9VarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            rl5VarArr = rl5VarArr3;
                            rl5Var = rl5Var3;
                        } else {
                            long j2 = j < 0 ? -j : 0L;
                            rk5 x = rl5Var3.x();
                            long j3 = j2;
                            gq6[] b4 = ok5Var2.b(x, j);
                            ok5Var = ok5Var2;
                            List list = rl5Var3.F;
                            i = i10;
                            i2 = i13;
                            ky9VarArr3 = ky9VarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            rl5VarArr = rl5VarArr3;
                            rl5Var = rl5Var3;
                            g94 g94Var5 = g94Var3;
                            g94Var5.b(j, j3, -9223372036854775807L, list, b4);
                            z11 = true;
                        }
                        rl5Var.i0 = z11;
                        z3 = z11;
                        z2 = z3;
                        if (z2) {
                            i4 = i;
                        } else {
                            rl5Var.F(j, z3);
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
                ArrayList arrayList2 = rl5Var.J;
                arrayList2.clear();
                for (i5 = 0; i5 < i4; i5++) {
                    ?? r8 = r29[i5];
                    if (r8 != 0) {
                        arrayList2.add((nl5) r8);
                    }
                }
                rl5Var.j0 = true;
                i6 = 0;
                z4 = false;
                while (i6 < g94VarArr.length) {
                    ?? r82 = r29[i6];
                    int i23 = i3;
                    if (iArr2[i6] == i23) {
                        r82.getClass();
                        r10 = ky9VarArr3;
                        r10[i6] = r82;
                        identityHashMap.put(r82, Integer.valueOf(i23));
                        z4 = true;
                    } else {
                        r10 = ky9VarArr3;
                        if (iArr[i6] == i23) {
                            v2f.p(r82 == 0);
                        }
                    }
                    i6++;
                    ky9VarArr3 = r10;
                    i3 = i23;
                }
                ky9[] ky9VarArr6 = ky9VarArr3;
                int i24 = i3;
                if (!z4) {
                    int i25 = i12;
                    rl5VarArr[i25] = rl5Var;
                    i12 = i25 + 1;
                    if (i25 == 0) {
                        ok5Var.m = true;
                        if (!z2) {
                            rl5[] rl5VarArr4 = this.L;
                            if (rl5VarArr4.length != 0 && rl5Var == rl5VarArr4[0]) {
                            }
                        }
                        this.w.a.clear();
                        z6 = true;
                    } else {
                        ok5Var.m = i24 < this.M;
                    }
                }
                i11 = i24 + 1;
                iArr4 = iArr2;
                iArr3 = iArr;
                rl5VarArr3 = rl5VarArr;
                ky9VarArr5 = r29;
                g94VarArr3 = g94VarArr4;
                length2 = i2;
                z5 = false;
                i10 = i4;
                ky9VarArr4 = ky9VarArr6;
                length4 = i21;
            }
            iArr = iArr3;
            z = true;
            g94 g94Var22 = ok5Var2.s;
            boolean z82 = z;
            g94 g94Var32 = g94Var22;
            r9 = z5;
            while (r9 < length4) {
            }
            int i212 = length4;
            boolean z102 = z82;
            if (rl5Var3.V != 0) {
            }
            ArrayList arrayList22 = rl5Var.J;
            arrayList22.clear();
            while (i5 < i4) {
            }
            rl5Var.j0 = true;
            i6 = 0;
            z4 = false;
            while (i6 < g94VarArr.length) {
            }
            ky9[] ky9VarArr62 = ky9VarArr3;
            int i242 = i3;
            if (!z4) {
            }
            i11 = i242 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            rl5VarArr3 = rl5VarArr;
            ky9VarArr5 = r29;
            g94VarArr3 = g94VarArr4;
            length2 = i2;
            z5 = false;
            i10 = i4;
            ky9VarArr4 = ky9VarArr62;
            length4 = i212;
        }
        boolean z12 = z5;
        System.arraycopy(ky9VarArr4, z12 ? 1 : 0, ky9VarArr, z12 ? 1 : 0, length2);
        rl5[] rl5VarArr5 = (rl5[]) hic.V(i12, rl5VarArr3);
        this.L = rl5VarArr5;
        te9 r = ks5.r(rl5VarArr5);
        AbstractList b5 = jze.b(r, new o41((byte) 8));
        this.x.getClass();
        this.N = new at2(r, b5);
        return j;
    }

    @Override // vda
    public final long e() {
        return this.N.e();
    }

    @Override // vda
    public final boolean f() {
        return this.N.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rl5 g(String str, int i, ml5[] ml5VarArr, er4[] er4VarArr, er4 er4Var, List list, Map map, long j) {
        boolean z;
        rl5 rl5Var = new rl5(str, i, this.G, new ok5(this.a, this.b, ml5VarArr, er4VarArr, this.c, this.d, this.w, list, this.F), map, this.r, j, er4Var, this.e, this.f, this.h, this.n, this.E ? 1 : 0, null);
        boolean z2 = rl5Var.k0;
        long j2 = this.O;
        if (z2) {
            long j3 = rl5Var.l0;
            if (j3 != Long.MIN_VALUE && (j2 == Long.MIN_VALUE || j2 > j3)) {
                z = true;
                rl5Var.l0 = j2;
                if (rl5Var.T) {
                    for (ql5 ql5Var : rl5Var.M) {
                        ql5Var.K(j2);
                    }
                }
                if (z) {
                    rl5Var.k0 = false;
                    rl5Var.c.t(rl5Var);
                }
                return rl5Var;
            }
        }
        z = false;
        rl5Var.l0 = j2;
        if (rl5Var.T) {
        }
        if (z) {
        }
        return rl5Var;
    }

    @Override // vx6
    public final long h(long j, l4a l4aVar) {
        rl5[] rl5VarArr = this.L;
        int length = rl5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            rl5 rl5Var = rl5VarArr[i];
            if (rl5Var.R == 2) {
                ok5 ok5Var = rl5Var.d;
                md3 md3Var = ok5Var.g;
                int d = ok5Var.s.d();
                ml5[] ml5VarArr = ok5Var.e;
                bl5 b = (d >= ml5VarArr.length || d == -1) ? null : md3Var.b(ml5VarArr[ok5Var.s.m()].b(), true);
                if (b != null) {
                    ks5 ks5Var = b.r;
                    if (!ks5Var.isEmpty()) {
                        long j2 = b.h - md3Var.M;
                        long j3 = j - j2;
                        int d2 = hic.d(ks5Var, Long.valueOf(j3), true);
                        long j4 = ((yk5) ks5Var.get(d2)).e;
                        return l4aVar.a(j3, j4, (!b.c || d2 == ks5Var.size() - 1) ? j4 : ((yk5) ks5Var.get(d2 + 1)).e) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // vx6
    public final void j() {
        for (rl5 rl5Var : this.K) {
            rl5Var.C();
            if (rl5Var.k0 && !rl5Var.U) {
                throw g38.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // vx6
    public final long k(long j) {
        rl5[] rl5VarArr = this.L;
        if (rl5VarArr.length > 0) {
            boolean F = rl5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                rl5[] rl5VarArr2 = this.L;
                if (i >= rl5VarArr2.length) {
                    break;
                }
                rl5VarArr2[i].F(j, F);
                i++;
            }
            if (F) {
                this.w.a.clear();
            }
        }
        return j;
    }

    @Override // vx6
    public final void l(long j) {
        for (rl5 rl5Var : this.L) {
            if (rl5Var.T && !rl5Var.z()) {
                int length = rl5Var.M.length;
                for (int i = 0; i < length; i++) {
                    rl5Var.M[i].k(j, rl5Var.e0[i]);
                }
            }
        }
    }

    @Override // vx6
    public final long n() {
        return -9223372036854775807L;
    }

    @Override // vx6
    public final void o(ux6 ux6Var, long j) {
        String str;
        id3 id3Var;
        boolean z;
        Map map;
        rl5[] rl5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        ks5 ks5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.H = ux6Var;
        md3 md3Var = this.b;
        md3Var.e.add(this);
        fl5 fl5Var = md3Var.w;
        fl5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        ks5 c = md3Var.c(0);
        c.getClass();
        ks5 c2 = md3Var.c(2);
        c2.getClass();
        ks5 c3 = md3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.I = 0;
        ArrayList arrayList3 = new ArrayList();
        id3 id3Var2 = this.a;
        boolean z4 = this.y;
        if (isEmpty) {
            str = "ID3";
            id3Var = id3Var2;
            z = z4;
            map = map3;
        } else {
            er4 er4Var = fl5Var.j;
            List list2 = fl5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                er4 er4Var2 = ((ml5) c.get(i6)).a.a;
                int i7 = er4Var2.B;
                String str2 = er4Var2.l;
                if (i7 > 0 || hic.w(2, str2) != null) {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                } else if (hic.w(1, str2) != null) {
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
            ml5[] ml5VarArr = new ml5[i3];
            er4[] er4VarArr = new er4[i3];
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
                    ml5 ml5Var = (ml5) c.get(i11);
                    ml5VarArr[i10] = ml5Var;
                    er4VarArr[i10] = ml5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = er4VarArr[0].l;
            int v = hic.v(2, str3);
            int v2 = hic.v(1, str3);
            boolean z6 = (v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0;
            z = z4;
            rl5 g = g("main", (z5 || v2 <= 0) ? 0 : 1, ml5VarArr, er4VarArr, er4Var, list3, map3, j);
            arrayList3.add(g);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    er4[] er4VarArr2 = new er4[i3];
                    int i12 = 0;
                    while (i12 < i3) {
                        er4 er4Var3 = er4VarArr[i12];
                        er4[] er4VarArr3 = er4VarArr;
                        String w = hic.w(2, er4Var3.l);
                        String d = jk7.d(w);
                        dr4 dr4Var = new dr4();
                        dr4Var.a = er4Var3.a;
                        dr4Var.b = er4Var3.b;
                        dr4Var.c = ks5.q(er4Var3.c);
                        dr4Var.r = jk7.n(er4Var3.s);
                        dr4Var.s = jk7.n(d);
                        dr4Var.k = w;
                        dr4Var.l = er4Var3.m;
                        dr4Var.i = er4Var3.i;
                        dr4Var.j = er4Var3.j;
                        dr4Var.z = er4Var3.A;
                        dr4Var.A = er4Var3.B;
                        dr4Var.a(er4Var3.F);
                        dr4Var.e = er4Var3.e;
                        dr4Var.f = er4Var3.f;
                        dr4Var.K = er4Var3.L;
                        er4VarArr2[i12] = new er4(dr4Var);
                        i12++;
                        er4VarArr = er4VarArr3;
                        map3 = map3;
                    }
                    er4[] er4VarArr4 = er4VarArr;
                    map = map3;
                    arrayList4.add(new r7c("main", er4VarArr2));
                    if (v2 > 0 && (er4Var != null || c2.isEmpty())) {
                        dr4 a = i(er4VarArr4[0], er4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new r7c("main:audio", new er4(a)));
                    }
                    if (list3 != null) {
                        for (int i13 = 0; i13 < list3.size(); i13++) {
                            String j2 = ep9.j(i13, "main:cc:");
                            dr4 a2 = id3Var2.e((er4) list3.get(i13)).a();
                            a2.m = "main";
                            arrayList4.add(new r7c(j2, new er4(a2)));
                        }
                    }
                    id3Var = id3Var2;
                } else {
                    map = map3;
                    id3Var = id3Var2;
                    er4[] er4VarArr5 = new er4[i3];
                    for (int i14 = 0; i14 < i3; i14++) {
                        er4VarArr5[i14] = i(er4VarArr[i14], er4Var, true);
                    }
                    arrayList4.add(new r7c("main", er4VarArr5));
                }
                dr4 dr4Var2 = new dr4();
                str = "ID3";
                dr4Var2.a = str;
                dr4Var2.s = jk7.n("application/id3");
                dr4Var2.m = "main";
                r7c r7cVar = new r7c("main:id3", new er4(dr4Var2));
                arrayList4.add(r7cVar);
                g.D((r7c[]) arrayList4.toArray(new r7c[0]), arrayList4.indexOf(r7cVar));
            } else {
                map = map3;
                str = "ID3";
                id3Var = id3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i15 = 0;
        while (i15 < c2.size()) {
            String str4 = ((ml5) c2.get(i15)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i16 = 0; i16 < c2.size(); i16++) {
                    if (str4.equals(((ml5) c2.get(i16)).a.c)) {
                        ml5 ml5Var2 = (ml5) c2.get(i16);
                        er4 er4Var4 = ml5Var2.a.a;
                        arrayList5.add(ml5Var2);
                        arrayList6.add(er4Var4);
                        z7 &= hic.v(1, er4Var4.l) == 1;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = hic.a;
                arrayList = arrayList5;
                i2 = i15;
                ks5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                rl5 g2 = g(concat, 1, (ml5[]) arrayList5.toArray(new ml5[0]), (er4[]) arrayList6.toArray(new er4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(g2);
                if (z && z7) {
                    String concat2 = concat.concat(":id3");
                    dr4 dr4Var3 = new dr4();
                    dr4Var3.a = str;
                    dr4Var3.s = jk7.n("application/id3");
                    dr4Var3.m = concat;
                    g2.D(new r7c[]{new r7c(concat, (er4[]) arrayList2.toArray(new er4[0])), new r7c(concat2, new er4(dr4Var3))}, 1);
                }
            } else {
                arrayList = arrayList5;
                i2 = i15;
                ks5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            }
            i15 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = ks5Var;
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
            String str6 = ((ml5) c3.get(i17)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i18 = 0; i18 < c3.size(); i18++) {
                    if (str6.equals(((ml5) c3.get(i18)).a.c)) {
                        ml5 ml5Var3 = (ml5) c3.get(i18);
                        arrayList7.add(ml5Var3);
                        arrayList8.add(ml5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                er4[] er4VarArr6 = (er4[]) arrayList8.toArray(new er4[0]);
                String str7 = hic.a;
                ml5[] ml5VarArr2 = (ml5[]) arrayList7.toArray(new ml5[0]);
                is5 is5Var = ks5.b;
                i = i17;
                rl5 g3 = g(concat3, 3, ml5VarArr2, er4VarArr6, null, te9.e, map4, j);
                arrayList3.add(g3);
                int length = er4VarArr6.length;
                er4[] er4VarArr7 = new er4[length];
                for (int i19 = 0; i19 < length; i19++) {
                    er4VarArr7[i19] = id3Var.e(er4VarArr6[i19]);
                }
                g3.D(new r7c[]{new r7c(concat3, er4VarArr7)}, new int[0]);
            } else {
                i = i17;
            }
            i17 = i + 1;
        }
        rl5[] rl5VarArr2 = (rl5[]) arrayList3.toArray(new rl5[0]);
        this.K = rl5VarArr2;
        this.I = rl5VarArr2.length;
        int i20 = 0;
        while (true) {
            int i21 = this.M;
            rl5VarArr = this.K;
            if (i20 >= i21) {
                break;
            }
            rl5VarArr[i20].d.m = true;
            i20++;
        }
        for (rl5 rl5Var : rl5VarArr) {
            if (!rl5Var.U) {
                xe6 xe6Var = new xe6();
                xe6Var.a = rl5Var.g0;
                rl5Var.r(new ye6(xe6Var));
            }
        }
        this.L = this.K;
    }

    @Override // vx6
    public final s7c q() {
        s7c s7cVar = this.J;
        s7cVar.getClass();
        return s7cVar;
    }

    @Override // vda
    public final boolean r(ye6 ye6Var) {
        if (this.J != null) {
            return this.N.r(ye6Var);
        }
        for (rl5 rl5Var : this.K) {
            if (!rl5Var.U) {
                xe6 xe6Var = new xe6();
                xe6Var.a = rl5Var.g0;
                rl5Var.r(new ye6(xe6Var));
            }
        }
        return false;
    }

    @Override // vda
    public final long s() {
        return this.N.s();
    }

    @Override // vda
    public final void u(long j) {
        this.N.u(j);
    }

    @Override // vx6
    public final void d() {
    }
}
