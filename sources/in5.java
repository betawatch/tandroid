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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class in5 implements f07, ao5 {
    public final boolean E;
    public final fp8 F;
    public final xl4 G = new xl4((Object) this, (byte) 9);
    public e07 H;
    public int I;
    public ecc J;
    public ho5[] K;
    public ho5[] L;
    public int M;
    public ut2 N;
    public final long O;
    public final ee3 a;
    public final ie3 b;
    public final aj9 c;
    public final fdc d;
    public final pu3 e;
    public final mu3 f;
    public final cif h;
    public final kq n;
    public final y37 r;
    public final IdentityHashMap s;
    public final nx8 w;
    public final kn7 x;
    public final boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public in5(ee3 ee3Var, ie3 ie3Var, aj9 aj9Var, fdc fdcVar, pu3 pu3Var, mu3 mu3Var, cif cifVar, kq kqVar, y37 y37Var, kn7 kn7Var, boolean z, int i, fp8 fp8Var) {
        this.a = ee3Var;
        this.b = ie3Var;
        this.c = aj9Var;
        this.d = fdcVar;
        this.e = pu3Var;
        this.f = mu3Var;
        this.h = cifVar;
        this.n = kqVar;
        this.r = y37Var;
        this.x = kn7Var;
        this.y = z;
        this.E = i;
        this.F = fp8Var;
        kn7Var.getClass();
        zu5 zu5Var = bv5.b;
        li9 li9Var = li9.e;
        this.N = new ut2(li9Var, li9Var);
        this.s = new IdentityHashMap();
        this.w = new nx8((byte) 24);
        this.K = new ho5[0];
        this.L = new ho5[0];
        this.O = Long.MIN_VALUE;
    }

    public static is4 i(is4 is4Var, is4 is4Var2, boolean z) {
        nm7 nm7Var;
        int i;
        String str;
        String str2;
        bv5 bv5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        zu5 zu5Var = bv5.b;
        li9 li9Var = li9.e;
        int i5 = -1;
        if (is4Var2 != null) {
            str2 = is4Var2.l;
            nm7Var = is4Var2.m;
            i2 = is4Var2.N;
            i = is4Var2.e;
            i3 = is4Var2.f;
            str = is4Var2.d;
            str3 = is4Var2.b;
            bv5Var = is4Var2.c;
        } else {
            String w = smc.w(1, is4Var.l);
            nm7Var = is4Var.m;
            if (z) {
                i2 = is4Var.N;
                i = is4Var.e;
                i3 = is4Var.f;
                str = is4Var.d;
                str3 = is4Var.b;
                str2 = w;
                bv5Var = is4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                bv5Var = li9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = wm7.d(str2);
        if (z) {
            int i6 = is4Var.i;
            i5 = is4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        hs4 hs4Var = new hs4();
        hs4Var.a = is4Var.a;
        hs4Var.b = str3;
        hs4Var.c = bv5.q(bv5Var);
        hs4Var.r = wm7.n(is4Var.s);
        hs4Var.s = wm7.n(d);
        hs4Var.k = str2;
        hs4Var.l = nm7Var;
        hs4Var.i = i4;
        hs4Var.j = i5;
        hs4Var.M = i2;
        hs4Var.e = i;
        hs4Var.f = i3;
        hs4Var.d = str;
        return new is4(hs4Var);
    }

    @Override // ao5
    public final void a() {
        for (ho5 ho5Var : this.K) {
            y37 y37Var = ho5Var.s;
            fn5 fn5Var = ho5Var.d;
            ArrayList arrayList = ho5Var.E;
            if (!arrayList.isEmpty()) {
                hn5 hn5Var = (hn5) p1f.b(arrayList);
                int c = fn5Var.c(hn5Var);
                int i = hn5Var.F;
                if (c == 1) {
                    if (!hn5Var.h()) {
                        o7f.p(i != -1);
                        rn5 b = fn5Var.g.b(hn5Var.y, false);
                        b.getClass();
                        bv5 bv5Var = b.r;
                        int i2 = (int) (hn5Var.s - b.k);
                        hn5Var.b0 = i2 < 0 ? 0L : ((mn5) (i2 < bv5Var.size() ? ((on5) bv5Var.get(i2)).y : b.s).get(i)).c;
                    }
                } else if (c == 0) {
                    ho5Var.I.post(new uj5(ho5Var, hn5Var, (byte) 5));
                } else if (c == 2 && !ho5Var.k0 && y37Var.Y()) {
                    y37Var.s();
                }
            }
        }
        this.H.c(this);
    }

    @Override // ao5
    public final boolean b(Uri uri, qd qdVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        ch6 ch6Var;
        int u;
        ho5[] ho5VarArr = this.K;
        int length = ho5VarArr.length;
        int i2 = 0;
        boolean z4 = false;
        while (i2 < length) {
            ho5 ho5Var = ho5VarArr[i2];
            fn5 fn5Var = ho5Var.d;
            co5[] co5VarArr = fn5Var.e;
            HashMap hashMap = fn5Var.g.d;
            int length2 = co5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                co5 co5Var = co5VarArr[i3];
                he3 he3Var = (he3) hashMap.get(uri);
                if (co5Var.equals(he3Var != null ? he3Var.a : null)) {
                    if (z) {
                        ch6Var = null;
                    } else {
                        bh6 a = fn5Var.a(uri);
                        ho5Var.r.getClass();
                        ch6Var = cif.u3(a, qdVar);
                    }
                    fn5Var.p = uri;
                    if (ch6Var != null) {
                        byte b = ch6Var.a;
                        gn5 gn5Var = fn5Var.h;
                        if (gn5Var == null || !gn5Var.k) {
                            gn5Var = null;
                        }
                        i = i2;
                        boolean z5 = false;
                        long j = ch6Var.b;
                        if (b == 1) {
                            z2 = false;
                            if (gn5Var != null) {
                                fn5Var.s.f();
                                z3 = gn5Var.a(j);
                            } else {
                                he3 he3Var2 = (he3) hashMap.get(uri);
                                if (he3Var2 != null) {
                                    z3 = he3Var2.a(j, uri, null);
                                }
                            }
                        } else {
                            if (b != 2) {
                                vrb.b(ss9.j(b, "Invalid fallback selection type: "));
                                return false;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= co5VarArr.length) {
                                    z2 = z5;
                                    i4 = -1;
                                    break;
                                }
                                co5 co5Var2 = co5VarArr[i4];
                                z2 = z5;
                                he3 he3Var3 = (he3) hashMap.get(uri);
                                if (co5Var2.equals(he3Var3 != null ? he3Var3.a : null)) {
                                    break;
                                }
                                i4++;
                                z5 = z2;
                            }
                            if (i4 != -1 && (u = fn5Var.s.u(i4)) != -1 && fn5Var.s.p(u, j)) {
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
    public final ho5 c(String str, int i, co5[] co5VarArr, is4[] is4VarArr, is4 is4Var, List list, Map map, long j) {
        boolean z;
        ho5 ho5Var = new ho5(str, i, this.G, new fn5(this.a, this.b, co5VarArr, is4VarArr, this.c, this.d, this.w, list, this.F), map, this.r, j, is4Var, this.e, this.f, this.h, this.n, this.E ? 1 : 0, null);
        boolean z2 = ho5Var.k0;
        long j2 = this.O;
        if (z2) {
            long j3 = ho5Var.l0;
            if (j3 != Long.MIN_VALUE && (j2 == Long.MIN_VALUE || j2 > j3)) {
                z = true;
                ho5Var.l0 = j2;
                if (ho5Var.T) {
                    for (go5 go5Var : ho5Var.M) {
                        go5Var.K(j2);
                    }
                }
                if (z) {
                    ho5Var.k0 = false;
                    ho5Var.c.c(ho5Var);
                }
                return ho5Var;
            }
        }
        z = false;
        ho5Var.l0 = j2;
        if (ho5Var.T) {
        }
        if (z) {
        }
        return ho5Var;
    }

    @Override // lha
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
    @Override // f07
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long e(da4[] da4VarArr, boolean[] zArr, a2a[] a2aVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        a2a[] a2aVarArr2;
        int[] iArr;
        boolean z;
        ?? r9;
        fn5 fn5Var;
        int i;
        int i2;
        a2a[] a2aVarArr3;
        int i3;
        int[] iArr2;
        ho5[] ho5VarArr;
        ho5 ho5Var;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        ?? r10;
        int i7;
        da4[] da4VarArr2;
        int[] iArr3 = new int[da4VarArr.length];
        int[] iArr4 = new int[da4VarArr.length];
        int i8 = 0;
        while (true) {
            int length = da4VarArr.length;
            identityHashMap = this.s;
            if (i8 >= length) {
                break;
            }
            a2a a2aVar = a2aVarArr[i8];
            iArr3[i8] = a2aVar == null ? -1 : ((Integer) identityHashMap.get(a2aVar)).intValue();
            iArr4[i8] = -1;
            da4 da4Var = da4VarArr[i8];
            if (da4Var != null) {
                dcc c = da4Var.c();
                int i9 = 0;
                while (true) {
                    ho5[] ho5VarArr2 = this.K;
                    if (i9 < ho5VarArr2.length) {
                        ho5 ho5Var2 = ho5VarArr2[i9];
                        ho5Var2.b();
                        if (ho5Var2.Z.b(c) != -1) {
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
        int length2 = da4VarArr.length;
        a2a[] a2aVarArr4 = new a2a[length2];
        int length3 = da4VarArr.length;
        a2a[] a2aVarArr5 = new a2a[length3];
        int length4 = da4VarArr.length;
        da4[] da4VarArr3 = new da4[length4];
        boolean z5 = false;
        ho5[] ho5VarArr3 = new ho5[this.K.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        while (i11 < this.K.length) {
            int i13 = length2;
            ?? r7 = z5;
            while (true) {
                a2aVarArr2 = a2aVarArr4;
                if (r7 >= da4VarArr.length) {
                    break;
                }
                a2aVarArr5[r7] = iArr3[r7] == i11 ? a2aVarArr[r7] : null;
                da4VarArr3[r7] = iArr4[r7] == i11 ? da4VarArr[r7] : null;
                a2aVarArr4 = a2aVarArr2;
                r7++;
            }
            ho5 ho5Var3 = this.K[i11];
            y37 y37Var = ho5Var3.s;
            int i14 = i11;
            fn5 fn5Var2 = ho5Var3.d;
            co5[] co5VarArr = fn5Var2.e;
            ie3 ie3Var = fn5Var2.g;
            ArrayList arrayList = ho5Var3.E;
            ho5Var3.b();
            int i15 = ho5Var3.V;
            ?? r29 = a2aVarArr5;
            ?? r72 = z5;
            while (r72 < length4) {
                do5 do5Var = (do5) r29[r72];
                if (do5Var == null || (da4VarArr3[r72] != null && zArr[r72])) {
                    i7 = r72;
                    da4VarArr2 = da4VarArr3;
                } else {
                    i7 = r72;
                    ho5Var3.V--;
                    da4VarArr2 = da4VarArr3;
                    if (do5Var.c != -1) {
                        ho5 ho5Var4 = do5Var.b;
                        int i16 = do5Var.a;
                        ho5Var4.b();
                        ho5Var4.b0.getClass();
                        int i17 = ho5Var4.b0[i16];
                        if (i17 >= 0) {
                            o7f.p(ho5Var4.e0[i17]);
                            ho5Var4.e0[i17] = z5;
                        }
                        do5Var.c = -1;
                    }
                    r29[i7] = 0;
                }
                da4VarArr3 = da4VarArr2;
                r72 = i7 + 1;
            }
            da4[] da4VarArr4 = da4VarArr3;
            boolean z7 = true;
            if (!z6) {
                if (!ho5Var3.j0) {
                    iArr = iArr3;
                } else if (i15 != 0) {
                    iArr = iArr3;
                }
                z = z5;
                da4 da4Var2 = fn5Var2.s;
                boolean z8 = z;
                da4 da4Var3 = da4Var2;
                r9 = z5;
                while (r9 < length4) {
                    int i18 = r9;
                    da4 da4Var4 = da4VarArr4[i18];
                    int i19 = length4;
                    if (da4Var4 != null) {
                        boolean z9 = z8;
                        int b = ho5Var3.Z.b(da4Var4.c());
                        if (b == ho5Var3.c0) {
                            Uri b2 = co5VarArr[fn5Var2.s.m()].b();
                            he3 he3Var = (he3) ie3Var.d.get(b2);
                            if (he3Var != null) {
                                HashMap hashMap = he3Var.b;
                                o7f.p(hashMap.containsKey(b2));
                                ge3 ge3Var = (ge3) hashMap.get(b2);
                                ge3Var.getClass();
                                ge3Var.x = z5;
                            }
                            fn5Var2.s = da4Var4;
                            da4Var3 = da4Var4;
                        }
                        if (r29[i18] == 0) {
                            ho5Var3.V++;
                            do5 do5Var2 = new do5(ho5Var3, b);
                            r29[i18] = do5Var2;
                            zArr2[i18] = z7;
                            if (ho5Var3.b0 != null) {
                                do5Var2.c();
                                int i20 = ho5Var3.b0[b];
                                if (!z9 && i20 >= 0) {
                                    go5 go5Var = ho5Var3.M[i20];
                                    z8 = (go5Var.v() == 0 || go5Var.J(j, z7)) ? false : true;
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
                if (ho5Var3.V != 0) {
                    Uri b3 = co5VarArr[fn5Var2.s.m()].b();
                    he3 he3Var2 = (he3) ie3Var.d.get(b3);
                    if (he3Var2 != null) {
                        HashMap hashMap2 = he3Var2.b;
                        o7f.p(hashMap2.containsKey(b3));
                        ge3 ge3Var2 = (ge3) hashMap2.get(b3);
                        ge3Var2.getClass();
                        ge3Var2.x = false;
                    }
                    fn5Var2.o = null;
                    ho5Var3.X = null;
                    ho5Var3.i0 = true;
                    arrayList.clear();
                    if (y37Var.Y()) {
                        if (ho5Var3.T) {
                            for (go5 go5Var2 : ho5Var3.M) {
                                go5Var2.l();
                            }
                        }
                        y37Var.s();
                    } else {
                        ho5Var3.H();
                    }
                    fn5Var = fn5Var2;
                    i4 = i10;
                    i2 = i13;
                    a2aVarArr3 = a2aVarArr2;
                    i3 = i14;
                    z2 = z10;
                    iArr2 = iArr4;
                    ho5VarArr = ho5VarArr3;
                    ho5Var = ho5Var3;
                } else {
                    boolean z11 = true;
                    if (arrayList.isEmpty() || Objects.equals(da4Var3, da4Var2)) {
                        fn5Var = fn5Var2;
                        i = i10;
                        i2 = i13;
                        a2aVarArr3 = a2aVarArr2;
                        i3 = i14;
                        iArr2 = iArr4;
                        ho5VarArr = ho5VarArr3;
                        ho5Var = ho5Var3;
                    } else {
                        if (ho5Var3.j0) {
                            fn5Var = fn5Var2;
                            i = i10;
                            i2 = i13;
                            a2aVarArr3 = a2aVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            ho5VarArr = ho5VarArr3;
                            ho5Var = ho5Var3;
                        } else {
                            long j2 = j < 0 ? -j : 0L;
                            hn5 A = ho5Var3.A();
                            long j3 = j2;
                            bt6[] b4 = fn5Var2.b(A, j);
                            fn5Var = fn5Var2;
                            List list = ho5Var3.F;
                            i = i10;
                            i2 = i13;
                            a2aVarArr3 = a2aVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            ho5VarArr = ho5VarArr3;
                            ho5Var = ho5Var3;
                            da4 da4Var5 = da4Var3;
                            da4Var5.b(j, j3, -9223372036854775807L, list, b4);
                            z11 = true;
                        }
                        ho5Var.i0 = z11;
                        z3 = z11;
                        z2 = z3;
                        if (z2) {
                            i4 = i;
                        } else {
                            ho5Var.I(j, z3);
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
                ArrayList arrayList2 = ho5Var.J;
                arrayList2.clear();
                for (i5 = 0; i5 < i4; i5++) {
                    ?? r8 = r29[i5];
                    if (r8 != 0) {
                        arrayList2.add((do5) r8);
                    }
                }
                ho5Var.j0 = true;
                i6 = 0;
                z4 = false;
                while (i6 < da4VarArr.length) {
                    ?? r82 = r29[i6];
                    int i23 = i3;
                    if (iArr2[i6] == i23) {
                        r82.getClass();
                        r10 = a2aVarArr3;
                        r10[i6] = r82;
                        identityHashMap.put(r82, Integer.valueOf(i23));
                        z4 = true;
                    } else {
                        r10 = a2aVarArr3;
                        if (iArr[i6] == i23) {
                            o7f.p(r82 == 0);
                        }
                    }
                    i6++;
                    a2aVarArr3 = r10;
                    i3 = i23;
                }
                a2a[] a2aVarArr6 = a2aVarArr3;
                int i24 = i3;
                if (!z4) {
                    int i25 = i12;
                    ho5VarArr[i25] = ho5Var;
                    i12 = i25 + 1;
                    if (i25 == 0) {
                        fn5Var.m = true;
                        if (!z2) {
                            ho5[] ho5VarArr4 = this.L;
                            if (ho5VarArr4.length != 0 && ho5Var == ho5VarArr4[0]) {
                            }
                        }
                        ((SparseArray) this.w.b).clear();
                        z6 = true;
                    } else {
                        fn5Var.m = i24 < this.M;
                    }
                }
                i11 = i24 + 1;
                iArr4 = iArr2;
                iArr3 = iArr;
                ho5VarArr3 = ho5VarArr;
                a2aVarArr5 = r29;
                da4VarArr3 = da4VarArr4;
                length2 = i2;
                z5 = false;
                i10 = i4;
                a2aVarArr4 = a2aVarArr6;
                length4 = i21;
            }
            iArr = iArr3;
            z = true;
            da4 da4Var22 = fn5Var2.s;
            boolean z82 = z;
            da4 da4Var32 = da4Var22;
            r9 = z5;
            while (r9 < length4) {
            }
            int i212 = length4;
            boolean z102 = z82;
            if (ho5Var3.V != 0) {
            }
            ArrayList arrayList22 = ho5Var.J;
            arrayList22.clear();
            while (i5 < i4) {
            }
            ho5Var.j0 = true;
            i6 = 0;
            z4 = false;
            while (i6 < da4VarArr.length) {
            }
            a2a[] a2aVarArr62 = a2aVarArr3;
            int i242 = i3;
            if (!z4) {
            }
            i11 = i242 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            ho5VarArr3 = ho5VarArr;
            a2aVarArr5 = r29;
            da4VarArr3 = da4VarArr4;
            length2 = i2;
            z5 = false;
            i10 = i4;
            a2aVarArr4 = a2aVarArr62;
            length4 = i212;
        }
        boolean z12 = z5;
        System.arraycopy(a2aVarArr4, z12 ? 1 : 0, a2aVarArr, z12 ? 1 : 0, length2);
        ho5[] ho5VarArr5 = (ho5[]) smc.V(i12, ho5VarArr3);
        this.L = ho5VarArr5;
        li9 r = bv5.r(ho5VarArr5);
        AbstractList b5 = c4f.b(r, new y41((byte) 8));
        this.x.getClass();
        this.N = new ut2(r, b5);
        return j;
    }

    @Override // lha
    public final long g() {
        return this.N.g();
    }

    @Override // f07
    public final long h(long j, b8a b8aVar) {
        ho5[] ho5VarArr = this.L;
        int length = ho5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            ho5 ho5Var = ho5VarArr[i];
            if (ho5Var.R == 2) {
                fn5 fn5Var = ho5Var.d;
                ie3 ie3Var = fn5Var.g;
                int d = fn5Var.s.d();
                co5[] co5VarArr = fn5Var.e;
                rn5 b = (d >= co5VarArr.length || d == -1) ? null : ie3Var.b(co5VarArr[fn5Var.s.m()].b(), true);
                if (b != null) {
                    bv5 bv5Var = b.r;
                    if (!bv5Var.isEmpty()) {
                        long j2 = b.h - ie3Var.M;
                        long j3 = j - j2;
                        int d2 = smc.d(bv5Var, Long.valueOf(j3), true);
                        long j4 = ((on5) bv5Var.get(d2)).e;
                        return b8aVar.a(j3, j4, (!b.c || d2 == bv5Var.size() - 1) ? j4 : ((on5) bv5Var.get(d2 + 1)).e) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // f07
    public final void k() {
        for (ho5 ho5Var : this.K) {
            ho5Var.F();
            if (ho5Var.k0 && !ho5Var.U) {
                throw y68.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // f07
    public final long m(long j) {
        ho5[] ho5VarArr = this.L;
        if (ho5VarArr.length > 0) {
            boolean I = ho5VarArr[0].I(j, false);
            int i = 1;
            while (true) {
                ho5[] ho5VarArr2 = this.L;
                if (i >= ho5VarArr2.length) {
                    break;
                }
                ho5VarArr2[i].I(j, I);
                i++;
            }
            if (I) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override // f07
    public final void n(long j) {
        for (ho5 ho5Var : this.L) {
            if (ho5Var.T && !ho5Var.D()) {
                int length = ho5Var.M.length;
                for (int i = 0; i < length; i++) {
                    ho5Var.M[i].k(j, ho5Var.e0[i]);
                }
            }
        }
    }

    @Override // f07
    public final long p() {
        return -9223372036854775807L;
    }

    @Override // f07
    public final void q(e07 e07Var, long j) {
        String str;
        ee3 ee3Var;
        boolean z;
        Map map;
        ho5[] ho5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        bv5 bv5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.H = e07Var;
        ie3 ie3Var = this.b;
        ie3Var.e.add(this);
        vn5 vn5Var = ie3Var.w;
        vn5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        bv5 c = ie3Var.c(0);
        c.getClass();
        bv5 c2 = ie3Var.c(2);
        c2.getClass();
        bv5 c3 = ie3Var.c(3);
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
            is4 is4Var = vn5Var.j;
            List list2 = vn5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                is4 is4Var2 = ((co5) c.get(i6)).a.a;
                int i7 = is4Var2.B;
                String str2 = is4Var2.l;
                if (i7 > 0 || smc.w(2, str2) != null) {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                } else if (smc.w(1, str2) != null) {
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
            co5[] co5VarArr = new co5[i3];
            is4[] is4VarArr = new is4[i3];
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
                    co5 co5Var = (co5) c.get(i11);
                    co5VarArr[i10] = co5Var;
                    is4VarArr[i10] = co5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = is4VarArr[0].l;
            int v = smc.v(2, str3);
            int v2 = smc.v(1, str3);
            boolean z6 = (v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0;
            z = z4;
            ho5 c4 = c("main", (z5 || v2 <= 0) ? 0 : 1, co5VarArr, is4VarArr, is4Var, list3, map3, j);
            arrayList3.add(c4);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    is4[] is4VarArr2 = new is4[i3];
                    int i12 = 0;
                    while (i12 < i3) {
                        is4 is4Var3 = is4VarArr[i12];
                        is4[] is4VarArr3 = is4VarArr;
                        String w = smc.w(2, is4Var3.l);
                        String d = wm7.d(w);
                        hs4 hs4Var = new hs4();
                        hs4Var.a = is4Var3.a;
                        hs4Var.b = is4Var3.b;
                        hs4Var.c = bv5.q(is4Var3.c);
                        hs4Var.r = wm7.n(is4Var3.s);
                        hs4Var.s = wm7.n(d);
                        hs4Var.k = w;
                        hs4Var.l = is4Var3.m;
                        hs4Var.i = is4Var3.i;
                        hs4Var.j = is4Var3.j;
                        hs4Var.z = is4Var3.A;
                        hs4Var.A = is4Var3.B;
                        hs4Var.a(is4Var3.F);
                        hs4Var.e = is4Var3.e;
                        hs4Var.f = is4Var3.f;
                        hs4Var.K = is4Var3.L;
                        is4VarArr2[i12] = new is4(hs4Var);
                        i12++;
                        is4VarArr = is4VarArr3;
                        map3 = map3;
                    }
                    is4[] is4VarArr4 = is4VarArr;
                    map = map3;
                    arrayList4.add(new dcc("main", is4VarArr2));
                    if (v2 > 0 && (is4Var != null || c2.isEmpty())) {
                        hs4 a = i(is4VarArr4[0], is4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new dcc("main:audio", new is4(a)));
                    }
                    if (list3 != null) {
                        for (int i13 = 0; i13 < list3.size(); i13++) {
                            String j2 = ss9.j(i13, "main:cc:");
                            hs4 a2 = ee3Var2.e((is4) list3.get(i13)).a();
                            a2.m = "main";
                            arrayList4.add(new dcc(j2, new is4(a2)));
                        }
                    }
                    ee3Var = ee3Var2;
                } else {
                    map = map3;
                    ee3Var = ee3Var2;
                    is4[] is4VarArr5 = new is4[i3];
                    for (int i14 = 0; i14 < i3; i14++) {
                        is4VarArr5[i14] = i(is4VarArr[i14], is4Var, true);
                    }
                    arrayList4.add(new dcc("main", is4VarArr5));
                }
                hs4 hs4Var2 = new hs4();
                str = "ID3";
                hs4Var2.a = str;
                hs4Var2.s = wm7.n("application/id3");
                hs4Var2.m = "main";
                dcc dccVar = new dcc("main:id3", new is4(hs4Var2));
                arrayList4.add(dccVar);
                c4.G((dcc[]) arrayList4.toArray(new dcc[0]), arrayList4.indexOf(dccVar));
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
            String str4 = ((co5) c2.get(i15)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i16 = 0; i16 < c2.size(); i16++) {
                    if (str4.equals(((co5) c2.get(i16)).a.c)) {
                        co5 co5Var2 = (co5) c2.get(i16);
                        is4 is4Var4 = co5Var2.a.a;
                        arrayList5.add(co5Var2);
                        arrayList6.add(is4Var4);
                        z7 &= smc.v(1, is4Var4.l) == 1;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = smc.a;
                arrayList = arrayList5;
                i2 = i15;
                bv5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                ho5 c5 = c(concat, 1, (co5[]) arrayList5.toArray(new co5[0]), (is4[]) arrayList6.toArray(new is4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(c5);
                if (z && z7) {
                    String concat2 = concat.concat(":id3");
                    hs4 hs4Var3 = new hs4();
                    hs4Var3.a = str;
                    hs4Var3.s = wm7.n("application/id3");
                    hs4Var3.m = concat;
                    c5.G(new dcc[]{new dcc(concat, (is4[]) arrayList2.toArray(new is4[0])), new dcc(concat2, new is4(hs4Var3))}, 1);
                }
            } else {
                arrayList = arrayList5;
                i2 = i15;
                bv5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            }
            i15 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = bv5Var;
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
            String str6 = ((co5) c3.get(i17)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i18 = 0; i18 < c3.size(); i18++) {
                    if (str6.equals(((co5) c3.get(i18)).a.c)) {
                        co5 co5Var3 = (co5) c3.get(i18);
                        arrayList7.add(co5Var3);
                        arrayList8.add(co5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                is4[] is4VarArr6 = (is4[]) arrayList8.toArray(new is4[0]);
                String str7 = smc.a;
                co5[] co5VarArr2 = (co5[]) arrayList7.toArray(new co5[0]);
                zu5 zu5Var = bv5.b;
                i = i17;
                ho5 c6 = c(concat3, 3, co5VarArr2, is4VarArr6, null, li9.e, map4, j);
                arrayList3.add(c6);
                int length = is4VarArr6.length;
                is4[] is4VarArr7 = new is4[length];
                for (int i19 = 0; i19 < length; i19++) {
                    is4VarArr7[i19] = ee3Var.e(is4VarArr6[i19]);
                }
                c6.G(new dcc[]{new dcc(concat3, is4VarArr7)}, new int[0]);
            } else {
                i = i17;
            }
            i17 = i + 1;
        }
        ho5[] ho5VarArr2 = (ho5[]) arrayList3.toArray(new ho5[0]);
        this.K = ho5VarArr2;
        this.I = ho5VarArr2.length;
        int i20 = 0;
        while (true) {
            int i21 = this.M;
            ho5VarArr = this.K;
            if (i20 >= i21) {
                break;
            }
            ho5VarArr[i20].d.m = true;
            i20++;
        }
        for (ho5 ho5Var : ho5VarArr) {
            if (!ho5Var.U) {
                rh6 rh6Var = new rh6();
                rh6Var.a = ho5Var.g0;
                ho5Var.u(new sh6(rh6Var));
            }
        }
        this.L = this.K;
    }

    @Override // f07
    public final ecc s() {
        ecc eccVar = this.J;
        eccVar.getClass();
        return eccVar;
    }

    @Override // lha
    public final boolean u(sh6 sh6Var) {
        if (this.J != null) {
            return this.N.u(sh6Var);
        }
        for (ho5 ho5Var : this.K) {
            if (!ho5Var.U) {
                rh6 rh6Var = new rh6();
                rh6Var.a = ho5Var.g0;
                ho5Var.u(new sh6(rh6Var));
            }
        }
        return false;
    }

    @Override // lha
    public final long v() {
        return this.N.v();
    }

    @Override // lha
    public final void w(long j) {
        this.N.w(j);
    }

    @Override // f07
    public final void f() {
    }
}
