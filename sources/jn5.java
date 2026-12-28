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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jn5 implements f07, bo5 {
    public final boolean H;
    public final uo8 I;
    public final ae3 J = new ae3((Object) this, (byte) 13);
    public e07 K;
    public int L;
    public xwe M;
    public io5[] N;
    public io5[] O;
    public int P;
    public ft2 Q;
    public long R;
    public final zd3 a;
    public final ee3 b;
    public final yd3 c;
    public final yxe d;
    public final ev3 e;
    public final bv3 f;
    public final k4i h;
    public final wq n;
    public final bl2 r;
    public final IdentityHashMap s;
    public final afe w;
    public final gn7 x;
    public final boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public jn5(zd3 zd3Var, ee3 ee3Var, yd3 yd3Var, yxe yxeVar, ev3 ev3Var, bv3 bv3Var, k4i k4iVar, wq wqVar, bl2 bl2Var, gn7 gn7Var, boolean z, int i, uo8 uo8Var) {
        this.a = zd3Var;
        this.b = ee3Var;
        this.c = yd3Var;
        this.d = yxeVar;
        this.e = ev3Var;
        this.f = bv3Var;
        this.h = k4iVar;
        this.n = wqVar;
        this.r = bl2Var;
        this.x = gn7Var;
        this.y = z;
        this.H = i;
        this.I = uo8Var;
        gn7Var.getClass();
        xr4 xr4Var = dv5.b;
        oh9 oh9Var = oh9.e;
        this.Q = new ft2(oh9Var, oh9Var);
        this.s = new IdentityHashMap();
        this.w = new afe((byte) 2);
        this.N = new io5[0];
        this.O = new io5[0];
        this.R = Long.MIN_VALUE;
    }

    public static dt4 e(dt4 dt4Var, dt4 dt4Var2, boolean z) {
        jm7 jm7Var;
        int i;
        String str;
        String str2;
        dv5 dv5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        xr4 xr4Var = dv5.b;
        oh9 oh9Var = oh9.e;
        int i5 = -1;
        if (dt4Var2 != null) {
            str2 = dt4Var2.l;
            jm7Var = dt4Var2.m;
            i2 = dt4Var2.N;
            i = dt4Var2.e;
            i3 = dt4Var2.f;
            str = dt4Var2.d;
            str3 = dt4Var2.b;
            dv5Var = dt4Var2.c;
        } else {
            String y = t7f.y(1, dt4Var.l);
            jm7Var = dt4Var.m;
            if (z) {
                i2 = dt4Var.N;
                i = dt4Var.e;
                i3 = dt4Var.f;
                str = dt4Var.d;
                str3 = dt4Var.b;
                str2 = y;
                dv5Var = dt4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = y;
                dv5Var = oh9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = sm7.d(str2);
        if (z) {
            int i6 = dt4Var.i;
            i5 = dt4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        ct4 ct4Var = new ct4();
        ct4Var.a = dt4Var.a;
        ct4Var.b = str3;
        ct4Var.c = dv5.q(dv5Var);
        ct4Var.r = sm7.n(dt4Var.s);
        ct4Var.s = sm7.n(d);
        ct4Var.k = str2;
        ct4Var.l = jm7Var;
        ct4Var.i = i4;
        ct4Var.j = i5;
        ct4Var.M = i2;
        ct4Var.e = i;
        ct4Var.f = i3;
        ct4Var.d = str;
        return new dt4(ct4Var);
    }

    @Override // bo5
    public final void a() {
        for (io5 io5Var : this.N) {
            w37 w37Var = io5Var.s;
            gn5 gn5Var = io5Var.d;
            ArrayList arrayList = io5Var.H;
            if (!arrayList.isEmpty()) {
                in5 in5Var = (in5) pph.c(arrayList);
                int c = gn5Var.c(in5Var);
                int i = in5Var.I;
                if (c == 1) {
                    if (!in5Var.h()) {
                        evh.q(i != -1);
                        sn5 b = gn5Var.g.b(in5Var.y, false);
                        b.getClass();
                        dv5 dv5Var = b.r;
                        int i2 = (int) (in5Var.s - b.k);
                        in5Var.e0 = i2 < 0 ? 0L : ((nn5) (i2 < dv5Var.size() ? ((pn5) dv5Var.get(i2)).y : b.s).get(i)).c;
                    }
                } else if (c == 0) {
                    io5Var.L.post(new va5(io5Var, in5Var, (byte) 14));
                } else if (c == 2 && !io5Var.n0 && w37Var.T()) {
                    w37Var.v();
                }
            }
        }
        this.K.p(this);
    }

    @Override // f07
    public final long b(long j) {
        this.R = j;
        for (io5 io5Var : this.N) {
            io5Var.H(j);
        }
        return j;
    }

    @Override // bo5
    public final boolean c(Uri uri, ne neVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        ch6 ch6Var;
        int u;
        io5[] io5VarArr = this.N;
        int length = io5VarArr.length;
        int i2 = 0;
        boolean z4 = false;
        while (i2 < length) {
            io5 io5Var = io5VarArr[i2];
            gn5 gn5Var = io5Var.d;
            do5[] do5VarArr = gn5Var.e;
            HashMap hashMap = gn5Var.g.d;
            int length2 = do5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                do5 do5Var = do5VarArr[i3];
                de3 de3Var = (de3) hashMap.get(uri);
                if (do5Var.equals(de3Var != null ? de3Var.a : null)) {
                    if (z) {
                        ch6Var = null;
                    } else {
                        bh6 a = gn5Var.a(uri);
                        io5Var.r.getClass();
                        ch6Var = k4i.e(a, neVar);
                    }
                    gn5Var.p = uri;
                    if (ch6Var != null) {
                        byte b = ch6Var.a;
                        hn5 hn5Var = gn5Var.h;
                        if (hn5Var == null || !hn5Var.k) {
                            hn5Var = null;
                        }
                        i = i2;
                        boolean z5 = false;
                        long j = ch6Var.b;
                        if (b == 1) {
                            z2 = false;
                            if (hn5Var != null) {
                                gn5Var.s.f();
                                z3 = hn5Var.a(j);
                            } else {
                                de3 de3Var2 = (de3) hashMap.get(uri);
                                if (de3Var2 != null) {
                                    z3 = de3Var2.a(j, uri, null);
                                }
                            }
                        } else {
                            if (b != 2) {
                                vce.b(emb.j(b, "Invalid fallback selection type: "));
                                return false;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= do5VarArr.length) {
                                    z2 = z5;
                                    i4 = -1;
                                    break;
                                }
                                do5 do5Var2 = do5VarArr[i4];
                                z2 = z5;
                                de3 de3Var3 = (de3) hashMap.get(uri);
                                if (do5Var2.equals(de3Var3 != null ? de3Var3.a : null)) {
                                    break;
                                }
                                i4++;
                                z5 = z2;
                            }
                            if (i4 != -1 && (u = gn5Var.s.u(i4)) != -1 && gn5Var.s.p(u, j)) {
                                de3 de3Var4 = (de3) hashMap.get(uri);
                                if (de3Var4 != null ? de3Var4.a(j, uri, null) : z2) {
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
        this.K.p(this);
        return z4;
    }

    public final io5 d(String str, int i, do5[] do5VarArr, dt4[] dt4VarArr, dt4 dt4Var, List list, Map map, long j) {
        io5 io5Var = new io5(str, i, this.J, new gn5(this.a, this.b, do5VarArr, dt4VarArr, this.c, this.d, this.w, list, this.I), map, this.r, j, dt4Var, this.e, this.f, this.h, this.n, this.H ? 1 : 0, null);
        io5Var.H(this.R);
        return io5Var;
    }

    @Override // oga
    public final boolean f() {
        return this.Q.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x0272, code lost:
    
        if (r3.m() != r12.i.a(r6.d)) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x011a, code lost:
    
        if (r45 == r3.j0) goto L59;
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
    public final long g(ra4[] ra4VarArr, boolean[] zArr, f1a[] f1aVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        f1a[] f1aVarArr2;
        int[] iArr;
        boolean z;
        ?? r9;
        gn5 gn5Var;
        int i;
        int i2;
        f1a[] f1aVarArr3;
        int i3;
        int[] iArr2;
        io5[] io5VarArr;
        io5 io5Var;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        ?? r10;
        int i7;
        ra4[] ra4VarArr2;
        int[] iArr3 = new int[ra4VarArr.length];
        int[] iArr4 = new int[ra4VarArr.length];
        int i8 = 0;
        while (true) {
            int length = ra4VarArr.length;
            identityHashMap = this.s;
            if (i8 >= length) {
                break;
            }
            f1a f1aVar = f1aVarArr[i8];
            iArr3[i8] = f1aVar == null ? -1 : ((Integer) identityHashMap.get(f1aVar)).intValue();
            iArr4[i8] = -1;
            ra4 ra4Var = ra4VarArr[i8];
            if (ra4Var != null) {
                wwe c = ra4Var.c();
                int i9 = 0;
                while (true) {
                    io5[] io5VarArr2 = this.N;
                    if (i9 < io5VarArr2.length) {
                        io5 io5Var2 = io5VarArr2[i9];
                        io5Var2.d();
                        if (io5Var2.c0.b(c) != -1) {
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
        int length2 = ra4VarArr.length;
        f1a[] f1aVarArr4 = new f1a[length2];
        int length3 = ra4VarArr.length;
        f1a[] f1aVarArr5 = new f1a[length3];
        int length4 = ra4VarArr.length;
        ra4[] ra4VarArr3 = new ra4[length4];
        boolean z5 = false;
        io5[] io5VarArr3 = new io5[this.N.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        while (i11 < this.N.length) {
            int i13 = length2;
            ?? r7 = z5;
            while (true) {
                f1aVarArr2 = f1aVarArr4;
                if (r7 >= ra4VarArr.length) {
                    break;
                }
                f1aVarArr5[r7] = iArr3[r7] == i11 ? f1aVarArr[r7] : null;
                ra4VarArr3[r7] = iArr4[r7] == i11 ? ra4VarArr[r7] : null;
                f1aVarArr4 = f1aVarArr2;
                r7++;
            }
            io5 io5Var3 = this.N[i11];
            w37 w37Var = io5Var3.s;
            int i14 = i11;
            gn5 gn5Var2 = io5Var3.d;
            do5[] do5VarArr = gn5Var2.e;
            ee3 ee3Var = gn5Var2.g;
            ArrayList arrayList = io5Var3.H;
            io5Var3.d();
            int i15 = io5Var3.Y;
            ?? r29 = f1aVarArr5;
            ?? r72 = z5;
            while (r72 < length4) {
                eo5 eo5Var = (eo5) r29[r72];
                if (eo5Var == null || (ra4VarArr3[r72] != null && zArr[r72])) {
                    i7 = r72;
                    ra4VarArr2 = ra4VarArr3;
                } else {
                    i7 = r72;
                    io5Var3.Y--;
                    ra4VarArr2 = ra4VarArr3;
                    if (eo5Var.c != -1) {
                        io5 io5Var4 = eo5Var.b;
                        int i16 = eo5Var.a;
                        io5Var4.d();
                        io5Var4.e0.getClass();
                        int i17 = io5Var4.e0[i16];
                        if (i17 >= 0) {
                            evh.q(io5Var4.h0[i17]);
                            io5Var4.h0[i17] = z5;
                        }
                        eo5Var.c = -1;
                    }
                    r29[i7] = 0;
                }
                ra4VarArr3 = ra4VarArr2;
                r72 = i7 + 1;
            }
            ra4[] ra4VarArr4 = ra4VarArr3;
            boolean z7 = true;
            if (!z6) {
                if (!io5Var3.m0) {
                    iArr = iArr3;
                } else if (i15 != 0) {
                    iArr = iArr3;
                }
                z = z5;
                ra4 ra4Var2 = gn5Var2.s;
                boolean z8 = z;
                ra4 ra4Var3 = ra4Var2;
                r9 = z5;
                while (r9 < length4) {
                    int i18 = r9;
                    ra4 ra4Var4 = ra4VarArr4[i18];
                    int i19 = length4;
                    if (ra4Var4 != null) {
                        boolean z9 = z8;
                        int b = io5Var3.c0.b(ra4Var4.c());
                        if (b == io5Var3.f0) {
                            Uri b2 = do5VarArr[gn5Var2.s.m()].b();
                            de3 de3Var = (de3) ee3Var.d.get(b2);
                            if (de3Var != null) {
                                HashMap hashMap = de3Var.b;
                                evh.q(hashMap.containsKey(b2));
                                ce3 ce3Var = (ce3) hashMap.get(b2);
                                ce3Var.getClass();
                                ce3Var.x = z5;
                            }
                            gn5Var2.s = ra4Var4;
                            ra4Var3 = ra4Var4;
                        }
                        if (r29[i18] == 0) {
                            io5Var3.Y++;
                            eo5 eo5Var2 = new eo5(io5Var3, b);
                            r29[i18] = eo5Var2;
                            zArr2[i18] = z7;
                            if (io5Var3.e0 != null) {
                                eo5Var2.b();
                                int i20 = io5Var3.e0[b];
                                if (!z9 && i20 >= 0) {
                                    ho5 ho5Var = io5Var3.P[i20];
                                    z8 = (ho5Var.v() == 0 || ho5Var.J(j, z7)) ? false : true;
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
                if (io5Var3.Y != 0) {
                    Uri b3 = do5VarArr[gn5Var2.s.m()].b();
                    de3 de3Var2 = (de3) ee3Var.d.get(b3);
                    if (de3Var2 != null) {
                        HashMap hashMap2 = de3Var2.b;
                        evh.q(hashMap2.containsKey(b3));
                        ce3 ce3Var2 = (ce3) hashMap2.get(b3);
                        ce3Var2.getClass();
                        ce3Var2.x = false;
                    }
                    gn5Var2.o = null;
                    io5Var3.a0 = null;
                    io5Var3.l0 = true;
                    arrayList.clear();
                    if (w37Var.T()) {
                        if (io5Var3.W) {
                            for (ho5 ho5Var2 : io5Var3.P) {
                                ho5Var2.l();
                            }
                        }
                        w37Var.v();
                    } else {
                        io5Var3.F();
                    }
                    gn5Var = gn5Var2;
                    i4 = i10;
                    i2 = i13;
                    f1aVarArr3 = f1aVarArr2;
                    i3 = i14;
                    z2 = z10;
                    iArr2 = iArr4;
                    io5VarArr = io5VarArr3;
                    io5Var = io5Var3;
                } else {
                    boolean z11 = true;
                    if (arrayList.isEmpty() || Objects.equals(ra4Var3, ra4Var2)) {
                        gn5Var = gn5Var2;
                        i = i10;
                        i2 = i13;
                        f1aVarArr3 = f1aVarArr2;
                        i3 = i14;
                        iArr2 = iArr4;
                        io5VarArr = io5VarArr3;
                        io5Var = io5Var3;
                    } else {
                        if (io5Var3.m0) {
                            gn5Var = gn5Var2;
                            i = i10;
                            i2 = i13;
                            f1aVarArr3 = f1aVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            io5VarArr = io5VarArr3;
                            io5Var = io5Var3;
                        } else {
                            long j2 = j < 0 ? -j : 0L;
                            in5 y = io5Var3.y();
                            long j3 = j2;
                            bt6[] b4 = gn5Var2.b(y, j);
                            gn5Var = gn5Var2;
                            List list = io5Var3.I;
                            i = i10;
                            i2 = i13;
                            f1aVarArr3 = f1aVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            io5VarArr = io5VarArr3;
                            io5Var = io5Var3;
                            ra4 ra4Var5 = ra4Var3;
                            ra4Var5.b(j, j3, -9223372036854775807L, list, b4);
                            z11 = true;
                        }
                        io5Var.l0 = z11;
                        z3 = z11;
                        z2 = z3;
                        if (z2) {
                            i4 = i;
                        } else {
                            io5Var.G(j, z3);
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
                ArrayList arrayList2 = io5Var.M;
                arrayList2.clear();
                for (i5 = 0; i5 < i4; i5++) {
                    ?? r8 = r29[i5];
                    if (r8 != 0) {
                        arrayList2.add((eo5) r8);
                    }
                }
                io5Var.m0 = true;
                i6 = 0;
                z4 = false;
                while (i6 < ra4VarArr.length) {
                    ?? r82 = r29[i6];
                    int i23 = i3;
                    if (iArr2[i6] == i23) {
                        r82.getClass();
                        r10 = f1aVarArr3;
                        r10[i6] = r82;
                        identityHashMap.put(r82, Integer.valueOf(i23));
                        z4 = true;
                    } else {
                        r10 = f1aVarArr3;
                        if (iArr[i6] == i23) {
                            evh.q(r82 == 0);
                        }
                    }
                    i6++;
                    f1aVarArr3 = r10;
                    i3 = i23;
                }
                f1a[] f1aVarArr6 = f1aVarArr3;
                int i24 = i3;
                if (!z4) {
                    int i25 = i12;
                    io5VarArr[i25] = io5Var;
                    i12 = i25 + 1;
                    if (i25 == 0) {
                        gn5Var.m = true;
                        if (!z2) {
                            io5[] io5VarArr4 = this.O;
                            if (io5VarArr4.length != 0 && io5Var == io5VarArr4[0]) {
                            }
                        }
                        ((SparseArray) this.w.b).clear();
                        z6 = true;
                    } else {
                        gn5Var.m = i24 < this.P;
                    }
                }
                i11 = i24 + 1;
                iArr4 = iArr2;
                iArr3 = iArr;
                io5VarArr3 = io5VarArr;
                f1aVarArr5 = r29;
                ra4VarArr3 = ra4VarArr4;
                length2 = i2;
                z5 = false;
                i10 = i4;
                f1aVarArr4 = f1aVarArr6;
                length4 = i21;
            }
            iArr = iArr3;
            z = true;
            ra4 ra4Var22 = gn5Var2.s;
            boolean z82 = z;
            ra4 ra4Var32 = ra4Var22;
            r9 = z5;
            while (r9 < length4) {
            }
            int i212 = length4;
            boolean z102 = z82;
            if (io5Var3.Y != 0) {
            }
            ArrayList arrayList22 = io5Var.M;
            arrayList22.clear();
            while (i5 < i4) {
            }
            io5Var.m0 = true;
            i6 = 0;
            z4 = false;
            while (i6 < ra4VarArr.length) {
            }
            f1a[] f1aVarArr62 = f1aVarArr3;
            int i242 = i3;
            if (!z4) {
            }
            i11 = i242 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            io5VarArr3 = io5VarArr;
            f1aVarArr5 = r29;
            ra4VarArr3 = ra4VarArr4;
            length2 = i2;
            z5 = false;
            i10 = i4;
            f1aVarArr4 = f1aVarArr62;
            length4 = i212;
        }
        boolean z12 = z5;
        System.arraycopy(f1aVarArr4, z12 ? 1 : 0, f1aVarArr, z12 ? 1 : 0, length2);
        io5[] io5VarArr5 = (io5[]) t7f.Z(i12, io5VarArr3);
        this.O = io5VarArr5;
        oh9 r = dv5.r(io5VarArr5);
        AbstractList b5 = zqh.b(r, new g51((byte) 8));
        this.x.getClass();
        this.Q = new ft2(r, b5);
        return j;
    }

    @Override // oga
    public final long j() {
        return this.Q.j();
    }

    @Override // f07
    public final long k(long j, g7a g7aVar) {
        io5[] io5VarArr = this.O;
        int length = io5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            io5 io5Var = io5VarArr[i];
            if (io5Var.U == 2) {
                gn5 gn5Var = io5Var.d;
                ee3 ee3Var = gn5Var.g;
                int d = gn5Var.s.d();
                do5[] do5VarArr = gn5Var.e;
                sn5 b = (d >= do5VarArr.length || d == -1) ? null : ee3Var.b(do5VarArr[gn5Var.s.m()].b(), true);
                if (b != null) {
                    dv5 dv5Var = b.r;
                    if (!dv5Var.isEmpty()) {
                        long j2 = b.h - ee3Var.P;
                        long j3 = j - j2;
                        int d2 = t7f.d(dv5Var, Long.valueOf(j3), true);
                        long j4 = ((pn5) dv5Var.get(d2)).e;
                        return g7aVar.a(j3, j4, (!b.c || d2 == dv5Var.size() - 1) ? j4 : ((pn5) dv5Var.get(d2 + 1)).e) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // f07
    public final void l() {
        for (io5 io5Var : this.N) {
            io5Var.C();
            if (io5Var.n0 && !io5Var.X) {
                throw c78.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // f07
    public final long m(long j) {
        io5[] io5VarArr = this.O;
        if (io5VarArr.length > 0) {
            boolean G = io5VarArr[0].G(j, false);
            int i = 1;
            while (true) {
                io5[] io5VarArr2 = this.O;
                if (i >= io5VarArr2.length) {
                    break;
                }
                io5VarArr2[i].G(j, G);
                i++;
            }
            if (G) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override // f07
    public final void n(long j) {
        for (io5 io5Var : this.O) {
            if (io5Var.W && !io5Var.A()) {
                int length = io5Var.P.length;
                for (int i = 0; i < length; i++) {
                    io5Var.P[i].k(j, io5Var.h0[i]);
                }
            }
        }
    }

    @Override // f07
    public final long q() {
        return -9223372036854775807L;
    }

    @Override // f07
    public final void r(e07 e07Var, long j) {
        String str;
        zd3 zd3Var;
        boolean z;
        Map map;
        io5[] io5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        dv5 dv5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.K = e07Var;
        ee3 ee3Var = this.b;
        ee3Var.e.add(this);
        wn5 wn5Var = ee3Var.w;
        wn5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        dv5 c = ee3Var.c(0);
        c.getClass();
        dv5 c2 = ee3Var.c(2);
        c2.getClass();
        dv5 c3 = ee3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.L = 0;
        ArrayList arrayList3 = new ArrayList();
        zd3 zd3Var2 = this.a;
        boolean z4 = this.y;
        if (isEmpty) {
            str = "ID3";
            zd3Var = zd3Var2;
            z = z4;
            map = map3;
        } else {
            dt4 dt4Var = wn5Var.j;
            List list2 = wn5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                dt4 dt4Var2 = ((do5) c.get(i6)).a.a;
                int i7 = dt4Var2.B;
                String str2 = dt4Var2.l;
                if (i7 > 0 || t7f.y(2, str2) != null) {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                } else if (t7f.y(1, str2) != null) {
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
            do5[] do5VarArr = new do5[i3];
            dt4[] dt4VarArr = new dt4[i3];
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
                    do5 do5Var = (do5) c.get(i11);
                    do5VarArr[i10] = do5Var;
                    dt4VarArr[i10] = do5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = dt4VarArr[0].l;
            int x = t7f.x(2, str3);
            int x2 = t7f.x(1, str3);
            boolean z6 = (x2 == 1 || (x2 == 0 && c2.isEmpty())) && x <= 1 && x2 + x > 0;
            z = z4;
            io5 d = d("main", (z5 || x2 <= 0) ? 0 : 1, do5VarArr, dt4VarArr, dt4Var, list3, map3, j);
            arrayList3.add(d);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (x > 0) {
                    dt4[] dt4VarArr2 = new dt4[i3];
                    int i12 = 0;
                    while (i12 < i3) {
                        dt4 dt4Var3 = dt4VarArr[i12];
                        dt4[] dt4VarArr3 = dt4VarArr;
                        String y = t7f.y(2, dt4Var3.l);
                        String d2 = sm7.d(y);
                        ct4 ct4Var = new ct4();
                        ct4Var.a = dt4Var3.a;
                        ct4Var.b = dt4Var3.b;
                        ct4Var.c = dv5.q(dt4Var3.c);
                        ct4Var.r = sm7.n(dt4Var3.s);
                        ct4Var.s = sm7.n(d2);
                        ct4Var.k = y;
                        ct4Var.l = dt4Var3.m;
                        ct4Var.i = dt4Var3.i;
                        ct4Var.j = dt4Var3.j;
                        ct4Var.z = dt4Var3.A;
                        ct4Var.A = dt4Var3.B;
                        ct4Var.a(dt4Var3.F);
                        ct4Var.e = dt4Var3.e;
                        ct4Var.f = dt4Var3.f;
                        ct4Var.K = dt4Var3.L;
                        dt4VarArr2[i12] = new dt4(ct4Var);
                        i12++;
                        dt4VarArr = dt4VarArr3;
                        map3 = map3;
                    }
                    dt4[] dt4VarArr4 = dt4VarArr;
                    map = map3;
                    arrayList4.add(new wwe("main", dt4VarArr2));
                    if (x2 > 0 && (dt4Var != null || c2.isEmpty())) {
                        ct4 a = e(dt4VarArr4[0], dt4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new wwe("main:audio", new dt4(a)));
                    }
                    if (list3 != null) {
                        for (int i13 = 0; i13 < list3.size(); i13++) {
                            String j2 = emb.j(i13, "main:cc:");
                            ct4 a2 = zd3Var2.e((dt4) list3.get(i13)).a();
                            a2.m = "main";
                            arrayList4.add(new wwe(j2, new dt4(a2)));
                        }
                    }
                    zd3Var = zd3Var2;
                } else {
                    map = map3;
                    zd3Var = zd3Var2;
                    dt4[] dt4VarArr5 = new dt4[i3];
                    for (int i14 = 0; i14 < i3; i14++) {
                        dt4VarArr5[i14] = e(dt4VarArr[i14], dt4Var, true);
                    }
                    arrayList4.add(new wwe("main", dt4VarArr5));
                }
                ct4 ct4Var2 = new ct4();
                str = "ID3";
                ct4Var2.a = str;
                ct4Var2.s = sm7.n("application/id3");
                ct4Var2.m = "main";
                wwe wweVar = new wwe("main:id3", new dt4(ct4Var2));
                arrayList4.add(wweVar);
                d.D((wwe[]) arrayList4.toArray(new wwe[0]), arrayList4.indexOf(wweVar));
            } else {
                map = map3;
                str = "ID3";
                zd3Var = zd3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i15 = 0;
        while (i15 < c2.size()) {
            String str4 = ((do5) c2.get(i15)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i16 = 0; i16 < c2.size(); i16++) {
                    if (str4.equals(((do5) c2.get(i16)).a.c)) {
                        do5 do5Var2 = (do5) c2.get(i16);
                        dt4 dt4Var4 = do5Var2.a.a;
                        arrayList5.add(do5Var2);
                        arrayList6.add(dt4Var4);
                        z7 &= t7f.x(1, dt4Var4.l) == 1;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = t7f.a;
                arrayList = arrayList5;
                i2 = i15;
                dv5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                io5 d3 = d(concat, 1, (do5[]) arrayList5.toArray(new do5[0]), (dt4[]) arrayList6.toArray(new dt4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(d3);
                if (z && z7) {
                    String concat2 = concat.concat(":id3");
                    ct4 ct4Var3 = new ct4();
                    ct4Var3.a = str;
                    ct4Var3.s = sm7.n("application/id3");
                    ct4Var3.m = concat;
                    d3.D(new wwe[]{new wwe(concat, (dt4[]) arrayList2.toArray(new dt4[0])), new wwe(concat2, new dt4(ct4Var3))}, 1);
                }
            } else {
                arrayList = arrayList5;
                i2 = i15;
                dv5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            }
            i15 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = dv5Var;
            hashSet2 = hashSet;
            map = map2;
        }
        Map map4 = map;
        this.P = arrayList3.size();
        ArrayList arrayList7 = new ArrayList(c3.size());
        ArrayList arrayList8 = new ArrayList(c3.size());
        HashSet hashSet3 = new HashSet();
        int i17 = 0;
        while (i17 < c3.size()) {
            String str6 = ((do5) c3.get(i17)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i18 = 0; i18 < c3.size(); i18++) {
                    if (str6.equals(((do5) c3.get(i18)).a.c)) {
                        do5 do5Var3 = (do5) c3.get(i18);
                        arrayList7.add(do5Var3);
                        arrayList8.add(do5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                dt4[] dt4VarArr6 = (dt4[]) arrayList8.toArray(new dt4[0]);
                String str7 = t7f.a;
                do5[] do5VarArr2 = (do5[]) arrayList7.toArray(new do5[0]);
                xr4 xr4Var = dv5.b;
                i = i17;
                io5 d4 = d(concat3, 3, do5VarArr2, dt4VarArr6, null, oh9.e, map4, j);
                arrayList3.add(d4);
                int length = dt4VarArr6.length;
                dt4[] dt4VarArr7 = new dt4[length];
                for (int i19 = 0; i19 < length; i19++) {
                    dt4VarArr7[i19] = zd3Var.e(dt4VarArr6[i19]);
                }
                d4.D(new wwe[]{new wwe(concat3, dt4VarArr7)}, new int[0]);
            } else {
                i = i17;
            }
            i17 = i + 1;
        }
        io5[] io5VarArr2 = (io5[]) arrayList3.toArray(new io5[0]);
        this.N = io5VarArr2;
        this.L = io5VarArr2.length;
        int i20 = 0;
        while (true) {
            int i21 = this.P;
            io5VarArr = this.N;
            if (i20 >= i21) {
                break;
            }
            io5VarArr[i20].d.m = true;
            i20++;
        }
        for (io5 io5Var : io5VarArr) {
            if (!io5Var.X) {
                rh6 rh6Var = new rh6();
                rh6Var.a = io5Var.j0;
                io5Var.t(new sh6(rh6Var));
            }
        }
        this.O = this.N;
    }

    @Override // f07
    public final xwe s() {
        xwe xweVar = this.M;
        xweVar.getClass();
        return xweVar;
    }

    @Override // oga
    public final boolean t(sh6 sh6Var) {
        if (this.M != null) {
            return this.Q.t(sh6Var);
        }
        for (io5 io5Var : this.N) {
            if (!io5Var.X) {
                rh6 rh6Var = new rh6();
                rh6Var.a = io5Var.j0;
                io5Var.t(new sh6(rh6Var));
            }
        }
        return false;
    }

    @Override // oga
    public final long u() {
        return this.Q.u();
    }

    @Override // oga
    public final void v(long j) {
        this.Q.v(j);
    }

    @Override // f07
    public final void h() {
    }
}
