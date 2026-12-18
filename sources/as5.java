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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class as5 implements x57, ss5 {
    public final boolean H;
    public final wv8 I;
    public final hn4 J = new hn4((Object) this, (byte) 9);
    public w57 K;
    public int L;
    public okc M;
    public zs5[] N;
    public zs5[] O;
    public int P;
    public zu2 Q;
    public long R;
    public final zf3 a;
    public final dg3 b;
    public final ha5 c;
    public final olc d;
    public final dx3 e;
    public final ax3 f;
    public final ewe h;
    public final lq n;
    public final re3 r;
    public final IdentityHashMap s;
    public final zzb w;
    public final en2 x;
    public final boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public as5(zf3 zf3Var, dg3 dg3Var, ha5 ha5Var, olc olcVar, dx3 dx3Var, ax3 ax3Var, ewe eweVar, lq lqVar, re3 re3Var, en2 en2Var, boolean z, int i, wv8 wv8Var) {
        this.a = zf3Var;
        this.b = dg3Var;
        this.c = ha5Var;
        this.d = olcVar;
        this.e = dx3Var;
        this.f = ax3Var;
        this.h = eweVar;
        this.n = lqVar;
        this.r = re3Var;
        this.x = en2Var;
        this.y = z;
        this.H = i;
        this.I = wv8Var;
        en2Var.getClass();
        xu4 xu4Var = uz5.b;
        hp9 hp9Var = hp9.e;
        this.Q = new zu2(hp9Var, hp9Var);
        this.s = new IdentityHashMap();
        this.w = new zzb();
        this.N = new zs5[0];
        this.O = new zs5[0];
        this.R = Long.MIN_VALUE;
    }

    public static ew4 g(ew4 ew4Var, ew4 ew4Var2, boolean z) {
        es7 es7Var;
        int i;
        String str;
        String str2;
        uz5 uz5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        xu4 xu4Var = uz5.b;
        hp9 hp9Var = hp9.e;
        int i5 = -1;
        if (ew4Var2 != null) {
            str2 = ew4Var2.l;
            es7Var = ew4Var2.m;
            i2 = ew4Var2.N;
            i = ew4Var2.e;
            i3 = ew4Var2.f;
            str = ew4Var2.d;
            str3 = ew4Var2.b;
            uz5Var = ew4Var2.c;
        } else {
            String y = ovc.y(1, ew4Var.l);
            es7Var = ew4Var.m;
            if (z) {
                i2 = ew4Var.N;
                i = ew4Var.e;
                i3 = ew4Var.f;
                str = ew4Var.d;
                str3 = ew4Var.b;
                str2 = y;
                uz5Var = ew4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = y;
                uz5Var = hp9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = ns7.d(str2);
        if (z) {
            int i6 = ew4Var.i;
            i5 = ew4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        dw4 dw4Var = new dw4();
        dw4Var.a = ew4Var.a;
        dw4Var.b = str3;
        dw4Var.c = uz5.q(uz5Var);
        dw4Var.r = ns7.n(ew4Var.s);
        dw4Var.s = ns7.n(d);
        dw4Var.k = str2;
        dw4Var.l = es7Var;
        dw4Var.i = i4;
        dw4Var.j = i5;
        dw4Var.M = i2;
        dw4Var.e = i;
        dw4Var.f = i3;
        dw4Var.d = str;
        return new ew4(dw4Var);
    }

    @Override // ss5
    public final void a() {
        for (zs5 zs5Var : this.N) {
            p97 p97Var = zs5Var.s;
            xr5 xr5Var = zs5Var.d;
            ArrayList arrayList = zs5Var.H;
            if (!arrayList.isEmpty()) {
                zr5 zr5Var = (zr5) kcf.c(arrayList);
                int c = xr5Var.c(zr5Var);
                int i = zr5Var.I;
                if (c == 1) {
                    if (!zr5Var.h()) {
                        nif.q(i != -1);
                        js5 b = xr5Var.g.b(zr5Var.y, false);
                        b.getClass();
                        uz5 uz5Var = b.r;
                        int i2 = (int) (zr5Var.s - b.k);
                        zr5Var.e0 = i2 < 0 ? 0L : ((es5) (i2 < uz5Var.size() ? ((gs5) uz5Var.get(i2)).y : b.s).get(i)).c;
                    }
                } else if (c == 0) {
                    zs5Var.L.post(new dg5(zs5Var, zr5Var, (byte) 12));
                } else if (c == 2 && !zs5Var.n0 && p97Var.c0()) {
                    p97Var.o();
                }
            }
        }
        this.K.V(this);
    }

    @Override // ss5
    public final boolean b(Uri uri, rd rdVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        gm6 gm6Var;
        int u;
        zs5[] zs5VarArr = this.N;
        int length = zs5VarArr.length;
        int i2 = 0;
        boolean z4 = false;
        while (i2 < length) {
            zs5 zs5Var = zs5VarArr[i2];
            xr5 xr5Var = zs5Var.d;
            us5[] us5VarArr = xr5Var.e;
            HashMap hashMap = xr5Var.g.d;
            int length2 = us5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                us5 us5Var = us5VarArr[i3];
                cg3 cg3Var = (cg3) hashMap.get(uri);
                if (us5Var.equals(cg3Var != null ? cg3Var.a : null)) {
                    if (z) {
                        gm6Var = null;
                    } else {
                        fm6 a = xr5Var.a(uri);
                        zs5Var.r.getClass();
                        gm6Var = ewe.e(a, rdVar);
                    }
                    xr5Var.p = uri;
                    if (gm6Var != null) {
                        byte b = gm6Var.a;
                        yr5 yr5Var = xr5Var.h;
                        if (yr5Var == null || !yr5Var.k) {
                            yr5Var = null;
                        }
                        i = i2;
                        boolean z5 = false;
                        long j = gm6Var.b;
                        if (b == 1) {
                            z2 = false;
                            if (yr5Var != null) {
                                xr5Var.s.f();
                                z3 = yr5Var.a(j);
                            } else {
                                cg3 cg3Var2 = (cg3) hashMap.get(uri);
                                if (cg3Var2 != null) {
                                    z3 = cg3Var2.a(j, uri, null);
                                }
                            }
                        } else {
                            if (b != 2) {
                                wzb.b(le9.l(b, "Invalid fallback selection type: "));
                                return false;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= us5VarArr.length) {
                                    z2 = z5;
                                    i4 = -1;
                                    break;
                                }
                                us5 us5Var2 = us5VarArr[i4];
                                z2 = z5;
                                cg3 cg3Var3 = (cg3) hashMap.get(uri);
                                if (us5Var2.equals(cg3Var3 != null ? cg3Var3.a : null)) {
                                    break;
                                }
                                i4++;
                                z5 = z2;
                            }
                            if (i4 != -1 && (u = xr5Var.s.u(i4)) != -1 && xr5Var.s.p(u, j)) {
                                cg3 cg3Var4 = (cg3) hashMap.get(uri);
                                if (cg3Var4 != null ? cg3Var4.a(j, uri, null) : z2) {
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
        this.K.V(this);
        return z4;
    }

    @Override // x57
    public final long c(long j) {
        this.R = j;
        for (zs5 zs5Var : this.N) {
            zs5Var.I(j);
        }
        return j;
    }

    public final zs5 d(String str, int i, us5[] us5VarArr, ew4[] ew4VarArr, ew4 ew4Var, List list, Map map, long j) {
        zs5 zs5Var = new zs5(str, i, this.J, new xr5(this.a, this.b, us5VarArr, ew4VarArr, this.c, this.d, this.w, list, this.I), map, this.r, j, ew4Var, this.e, this.f, this.h, this.n, this.H ? 1 : 0, null);
        zs5Var.I(this.R);
        return zs5Var;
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
    @Override // x57
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long e(id4[] id4VarArr, boolean[] zArr, o9a[] o9aVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        o9a[] o9aVarArr2;
        int[] iArr;
        boolean z;
        ?? r9;
        xr5 xr5Var;
        int i;
        int i2;
        o9a[] o9aVarArr3;
        int i3;
        int[] iArr2;
        zs5[] zs5VarArr;
        zs5 zs5Var;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        ?? r10;
        int i7;
        id4[] id4VarArr2;
        int[] iArr3 = new int[id4VarArr.length];
        int[] iArr4 = new int[id4VarArr.length];
        int i8 = 0;
        while (true) {
            int length = id4VarArr.length;
            identityHashMap = this.s;
            if (i8 >= length) {
                break;
            }
            o9a o9aVar = o9aVarArr[i8];
            iArr3[i8] = o9aVar == null ? -1 : ((Integer) identityHashMap.get(o9aVar)).intValue();
            iArr4[i8] = -1;
            id4 id4Var = id4VarArr[i8];
            if (id4Var != null) {
                nkc c = id4Var.c();
                int i9 = 0;
                while (true) {
                    zs5[] zs5VarArr2 = this.N;
                    if (i9 < zs5VarArr2.length) {
                        zs5 zs5Var2 = zs5VarArr2[i9];
                        zs5Var2.b();
                        if (zs5Var2.c0.b(c) != -1) {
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
        int length2 = id4VarArr.length;
        o9a[] o9aVarArr4 = new o9a[length2];
        int length3 = id4VarArr.length;
        o9a[] o9aVarArr5 = new o9a[length3];
        int length4 = id4VarArr.length;
        id4[] id4VarArr3 = new id4[length4];
        boolean z5 = false;
        zs5[] zs5VarArr3 = new zs5[this.N.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        while (i11 < this.N.length) {
            int i13 = length2;
            ?? r7 = z5;
            while (true) {
                o9aVarArr2 = o9aVarArr4;
                if (r7 >= id4VarArr.length) {
                    break;
                }
                o9aVarArr5[r7] = iArr3[r7] == i11 ? o9aVarArr[r7] : null;
                id4VarArr3[r7] = iArr4[r7] == i11 ? id4VarArr[r7] : null;
                o9aVarArr4 = o9aVarArr2;
                r7++;
            }
            zs5 zs5Var3 = this.N[i11];
            p97 p97Var = zs5Var3.s;
            int i14 = i11;
            xr5 xr5Var2 = zs5Var3.d;
            us5[] us5VarArr = xr5Var2.e;
            dg3 dg3Var = xr5Var2.g;
            ArrayList arrayList = zs5Var3.H;
            zs5Var3.b();
            int i15 = zs5Var3.Y;
            ?? r29 = o9aVarArr5;
            ?? r72 = z5;
            while (r72 < length4) {
                vs5 vs5Var = (vs5) r29[r72];
                if (vs5Var == null || (id4VarArr3[r72] != null && zArr[r72])) {
                    i7 = r72;
                    id4VarArr2 = id4VarArr3;
                } else {
                    i7 = r72;
                    zs5Var3.Y--;
                    id4VarArr2 = id4VarArr3;
                    if (vs5Var.c != -1) {
                        zs5 zs5Var4 = vs5Var.b;
                        int i16 = vs5Var.a;
                        zs5Var4.b();
                        zs5Var4.e0.getClass();
                        int i17 = zs5Var4.e0[i16];
                        if (i17 >= 0) {
                            nif.q(zs5Var4.h0[i17]);
                            zs5Var4.h0[i17] = z5;
                        }
                        vs5Var.c = -1;
                    }
                    r29[i7] = 0;
                }
                id4VarArr3 = id4VarArr2;
                r72 = i7 + 1;
            }
            id4[] id4VarArr4 = id4VarArr3;
            boolean z7 = true;
            if (!z6) {
                if (!zs5Var3.m0) {
                    iArr = iArr3;
                } else if (i15 != 0) {
                    iArr = iArr3;
                }
                z = z5;
                id4 id4Var2 = xr5Var2.s;
                boolean z8 = z;
                id4 id4Var3 = id4Var2;
                r9 = z5;
                while (r9 < length4) {
                    int i18 = r9;
                    id4 id4Var4 = id4VarArr4[i18];
                    int i19 = length4;
                    if (id4Var4 != null) {
                        boolean z9 = z8;
                        int b = zs5Var3.c0.b(id4Var4.c());
                        if (b == zs5Var3.f0) {
                            Uri b2 = us5VarArr[xr5Var2.s.m()].b();
                            cg3 cg3Var = (cg3) dg3Var.d.get(b2);
                            if (cg3Var != null) {
                                HashMap hashMap = cg3Var.b;
                                nif.q(hashMap.containsKey(b2));
                                bg3 bg3Var = (bg3) hashMap.get(b2);
                                bg3Var.getClass();
                                bg3Var.x = z5;
                            }
                            xr5Var2.s = id4Var4;
                            id4Var3 = id4Var4;
                        }
                        if (r29[i18] == 0) {
                            zs5Var3.Y++;
                            vs5 vs5Var2 = new vs5(zs5Var3, b);
                            r29[i18] = vs5Var2;
                            zArr2[i18] = z7;
                            if (zs5Var3.e0 != null) {
                                vs5Var2.c();
                                int i20 = zs5Var3.e0[b];
                                if (!z9 && i20 >= 0) {
                                    ys5 ys5Var = zs5Var3.P[i20];
                                    z8 = (ys5Var.v() == 0 || ys5Var.J(j, z7)) ? false : true;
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
                if (zs5Var3.Y != 0) {
                    Uri b3 = us5VarArr[xr5Var2.s.m()].b();
                    cg3 cg3Var2 = (cg3) dg3Var.d.get(b3);
                    if (cg3Var2 != null) {
                        HashMap hashMap2 = cg3Var2.b;
                        nif.q(hashMap2.containsKey(b3));
                        bg3 bg3Var2 = (bg3) hashMap2.get(b3);
                        bg3Var2.getClass();
                        bg3Var2.x = false;
                    }
                    xr5Var2.o = null;
                    zs5Var3.a0 = null;
                    zs5Var3.l0 = true;
                    arrayList.clear();
                    if (p97Var.c0()) {
                        if (zs5Var3.W) {
                            for (ys5 ys5Var2 : zs5Var3.P) {
                                ys5Var2.l();
                            }
                        }
                        p97Var.o();
                    } else {
                        zs5Var3.F();
                    }
                    xr5Var = xr5Var2;
                    i4 = i10;
                    i2 = i13;
                    o9aVarArr3 = o9aVarArr2;
                    i3 = i14;
                    z2 = z10;
                    iArr2 = iArr4;
                    zs5VarArr = zs5VarArr3;
                    zs5Var = zs5Var3;
                } else {
                    boolean z11 = true;
                    if (arrayList.isEmpty() || Objects.equals(id4Var3, id4Var2)) {
                        xr5Var = xr5Var2;
                        i = i10;
                        i2 = i13;
                        o9aVarArr3 = o9aVarArr2;
                        i3 = i14;
                        iArr2 = iArr4;
                        zs5VarArr = zs5VarArr3;
                        zs5Var = zs5Var3;
                    } else {
                        if (zs5Var3.m0) {
                            xr5Var = xr5Var2;
                            i = i10;
                            i2 = i13;
                            o9aVarArr3 = o9aVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            zs5VarArr = zs5VarArr3;
                            zs5Var = zs5Var3;
                        } else {
                            long j2 = j < 0 ? -j : 0L;
                            zr5 z12 = zs5Var3.z();
                            long j3 = j2;
                            wy6[] b4 = xr5Var2.b(z12, j);
                            xr5Var = xr5Var2;
                            List list = zs5Var3.I;
                            i = i10;
                            i2 = i13;
                            o9aVarArr3 = o9aVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            zs5VarArr = zs5VarArr3;
                            zs5Var = zs5Var3;
                            id4 id4Var5 = id4Var3;
                            id4Var5.b(j, j3, -9223372036854775807L, list, b4);
                            z11 = true;
                        }
                        zs5Var.l0 = z11;
                        z3 = z11;
                        z2 = z3;
                        if (z2) {
                            i4 = i;
                        } else {
                            zs5Var.H(j, z3);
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
                ArrayList arrayList2 = zs5Var.M;
                arrayList2.clear();
                for (i5 = 0; i5 < i4; i5++) {
                    ?? r8 = r29[i5];
                    if (r8 != 0) {
                        arrayList2.add((vs5) r8);
                    }
                }
                zs5Var.m0 = true;
                i6 = 0;
                z4 = false;
                while (i6 < id4VarArr.length) {
                    ?? r82 = r29[i6];
                    int i23 = i3;
                    if (iArr2[i6] == i23) {
                        r82.getClass();
                        r10 = o9aVarArr3;
                        r10[i6] = r82;
                        identityHashMap.put(r82, Integer.valueOf(i23));
                        z4 = true;
                    } else {
                        r10 = o9aVarArr3;
                        if (iArr[i6] == i23) {
                            nif.q(r82 == 0);
                        }
                    }
                    i6++;
                    o9aVarArr3 = r10;
                    i3 = i23;
                }
                o9a[] o9aVarArr6 = o9aVarArr3;
                int i24 = i3;
                if (!z4) {
                    int i25 = i12;
                    zs5VarArr[i25] = zs5Var;
                    i12 = i25 + 1;
                    if (i25 == 0) {
                        xr5Var.m = true;
                        if (!z2) {
                            zs5[] zs5VarArr4 = this.O;
                            if (zs5VarArr4.length != 0 && zs5Var == zs5VarArr4[0]) {
                            }
                        }
                        ((SparseArray) this.w.b).clear();
                        z6 = true;
                    } else {
                        xr5Var.m = i24 < this.P;
                    }
                }
                i11 = i24 + 1;
                iArr4 = iArr2;
                iArr3 = iArr;
                zs5VarArr3 = zs5VarArr;
                o9aVarArr5 = r29;
                id4VarArr3 = id4VarArr4;
                length2 = i2;
                z5 = false;
                i10 = i4;
                o9aVarArr4 = o9aVarArr6;
                length4 = i21;
            }
            iArr = iArr3;
            z = true;
            id4 id4Var22 = xr5Var2.s;
            boolean z82 = z;
            id4 id4Var32 = id4Var22;
            r9 = z5;
            while (r9 < length4) {
            }
            int i212 = length4;
            boolean z102 = z82;
            if (zs5Var3.Y != 0) {
            }
            ArrayList arrayList22 = zs5Var.M;
            arrayList22.clear();
            while (i5 < i4) {
            }
            zs5Var.m0 = true;
            i6 = 0;
            z4 = false;
            while (i6 < id4VarArr.length) {
            }
            o9a[] o9aVarArr62 = o9aVarArr3;
            int i242 = i3;
            if (!z4) {
            }
            i11 = i242 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            zs5VarArr3 = zs5VarArr;
            o9aVarArr5 = r29;
            id4VarArr3 = id4VarArr4;
            length2 = i2;
            z5 = false;
            i10 = i4;
            o9aVarArr4 = o9aVarArr62;
            length4 = i212;
        }
        boolean z13 = z5;
        System.arraycopy(o9aVarArr4, z13 ? 1 : 0, o9aVarArr, z13 ? 1 : 0, length2);
        zs5[] zs5VarArr5 = (zs5[]) ovc.Z(i12, zs5VarArr3);
        this.O = zs5VarArr5;
        hp9 r = uz5.r(zs5VarArr5);
        AbstractList b5 = pef.b(r, new p51((byte) 8));
        this.x.getClass();
        this.Q = new zu2(r, b5);
        return j;
    }

    @Override // ipa
    public final boolean f() {
        return this.Q.f();
    }

    @Override // ipa
    public final long i() {
        return this.Q.i();
    }

    @Override // x57
    public final long j(long j, tfa tfaVar) {
        zs5[] zs5VarArr = this.O;
        int length = zs5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            zs5 zs5Var = zs5VarArr[i];
            if (zs5Var.U == 2) {
                xr5 xr5Var = zs5Var.d;
                dg3 dg3Var = xr5Var.g;
                int d = xr5Var.s.d();
                us5[] us5VarArr = xr5Var.e;
                js5 b = (d >= us5VarArr.length || d == -1) ? null : dg3Var.b(us5VarArr[xr5Var.s.m()].b(), true);
                if (b != null) {
                    uz5 uz5Var = b.r;
                    if (!uz5Var.isEmpty()) {
                        long j2 = b.h - dg3Var.P;
                        long j3 = j - j2;
                        int d2 = ovc.d(uz5Var, Long.valueOf(j3), true);
                        long j4 = ((gs5) uz5Var.get(d2)).e;
                        return tfaVar.a(j3, j4, (!b.c || d2 == uz5Var.size() - 1) ? j4 : ((gs5) uz5Var.get(d2 + 1)).e) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // x57
    public final void l() {
        for (zs5 zs5Var : this.N) {
            zs5Var.D();
            if (zs5Var.n0 && !zs5Var.X) {
                throw md8.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // x57
    public final long m(long j) {
        zs5[] zs5VarArr = this.O;
        if (zs5VarArr.length > 0) {
            boolean H = zs5VarArr[0].H(j, false);
            int i = 1;
            while (true) {
                zs5[] zs5VarArr2 = this.O;
                if (i >= zs5VarArr2.length) {
                    break;
                }
                zs5VarArr2[i].H(j, H);
                i++;
            }
            if (H) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override // x57
    public final void n(long j) {
        for (zs5 zs5Var : this.O) {
            if (zs5Var.W && !zs5Var.B()) {
                int length = zs5Var.P.length;
                for (int i = 0; i < length; i++) {
                    zs5Var.P[i].k(j, zs5Var.h0[i]);
                }
            }
        }
    }

    @Override // x57
    public final long q() {
        return -9223372036854775807L;
    }

    @Override // x57
    public final void s(w57 w57Var, long j) {
        String str;
        zf3 zf3Var;
        boolean z;
        Map map;
        zs5[] zs5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        uz5 uz5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.K = w57Var;
        dg3 dg3Var = this.b;
        dg3Var.e.add(this);
        ns5 ns5Var = dg3Var.w;
        ns5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        uz5 c = dg3Var.c(0);
        c.getClass();
        uz5 c2 = dg3Var.c(2);
        c2.getClass();
        uz5 c3 = dg3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.L = 0;
        ArrayList arrayList3 = new ArrayList();
        zf3 zf3Var2 = this.a;
        boolean z4 = this.y;
        if (isEmpty) {
            str = "ID3";
            zf3Var = zf3Var2;
            z = z4;
            map = map3;
        } else {
            ew4 ew4Var = ns5Var.j;
            List list2 = ns5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                ew4 ew4Var2 = ((us5) c.get(i6)).a.a;
                int i7 = ew4Var2.B;
                String str2 = ew4Var2.l;
                if (i7 > 0 || ovc.y(2, str2) != null) {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                } else if (ovc.y(1, str2) != null) {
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
            us5[] us5VarArr = new us5[i3];
            ew4[] ew4VarArr = new ew4[i3];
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
                    us5 us5Var = (us5) c.get(i11);
                    us5VarArr[i10] = us5Var;
                    ew4VarArr[i10] = us5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = ew4VarArr[0].l;
            int x = ovc.x(2, str3);
            int x2 = ovc.x(1, str3);
            boolean z6 = (x2 == 1 || (x2 == 0 && c2.isEmpty())) && x <= 1 && x2 + x > 0;
            z = z4;
            zs5 d = d("main", (z5 || x2 <= 0) ? 0 : 1, us5VarArr, ew4VarArr, ew4Var, list3, map3, j);
            arrayList3.add(d);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (x > 0) {
                    ew4[] ew4VarArr2 = new ew4[i3];
                    int i12 = 0;
                    while (i12 < i3) {
                        ew4 ew4Var3 = ew4VarArr[i12];
                        ew4[] ew4VarArr3 = ew4VarArr;
                        String y = ovc.y(2, ew4Var3.l);
                        String d2 = ns7.d(y);
                        dw4 dw4Var = new dw4();
                        dw4Var.a = ew4Var3.a;
                        dw4Var.b = ew4Var3.b;
                        dw4Var.c = uz5.q(ew4Var3.c);
                        dw4Var.r = ns7.n(ew4Var3.s);
                        dw4Var.s = ns7.n(d2);
                        dw4Var.k = y;
                        dw4Var.l = ew4Var3.m;
                        dw4Var.i = ew4Var3.i;
                        dw4Var.j = ew4Var3.j;
                        dw4Var.z = ew4Var3.A;
                        dw4Var.A = ew4Var3.B;
                        dw4Var.a(ew4Var3.F);
                        dw4Var.e = ew4Var3.e;
                        dw4Var.f = ew4Var3.f;
                        dw4Var.K = ew4Var3.L;
                        ew4VarArr2[i12] = new ew4(dw4Var);
                        i12++;
                        ew4VarArr = ew4VarArr3;
                        map3 = map3;
                    }
                    ew4[] ew4VarArr4 = ew4VarArr;
                    map = map3;
                    arrayList4.add(new nkc("main", ew4VarArr2));
                    if (x2 > 0 && (ew4Var != null || c2.isEmpty())) {
                        dw4 a = g(ew4VarArr4[0], ew4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new nkc("main:audio", new ew4(a)));
                    }
                    if (list3 != null) {
                        for (int i13 = 0; i13 < list3.size(); i13++) {
                            String l = le9.l(i13, "main:cc:");
                            dw4 a2 = zf3Var2.e((ew4) list3.get(i13)).a();
                            a2.m = "main";
                            arrayList4.add(new nkc(l, new ew4(a2)));
                        }
                    }
                    zf3Var = zf3Var2;
                } else {
                    map = map3;
                    zf3Var = zf3Var2;
                    ew4[] ew4VarArr5 = new ew4[i3];
                    for (int i14 = 0; i14 < i3; i14++) {
                        ew4VarArr5[i14] = g(ew4VarArr[i14], ew4Var, true);
                    }
                    arrayList4.add(new nkc("main", ew4VarArr5));
                }
                dw4 dw4Var2 = new dw4();
                str = "ID3";
                dw4Var2.a = str;
                dw4Var2.s = ns7.n("application/id3");
                dw4Var2.m = "main";
                nkc nkcVar = new nkc("main:id3", new ew4(dw4Var2));
                arrayList4.add(nkcVar);
                d.E((nkc[]) arrayList4.toArray(new nkc[0]), arrayList4.indexOf(nkcVar));
            } else {
                map = map3;
                str = "ID3";
                zf3Var = zf3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i15 = 0;
        while (i15 < c2.size()) {
            String str4 = ((us5) c2.get(i15)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i16 = 0; i16 < c2.size(); i16++) {
                    if (str4.equals(((us5) c2.get(i16)).a.c)) {
                        us5 us5Var2 = (us5) c2.get(i16);
                        ew4 ew4Var4 = us5Var2.a.a;
                        arrayList5.add(us5Var2);
                        arrayList6.add(ew4Var4);
                        z7 &= ovc.x(1, ew4Var4.l) == 1;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = ovc.a;
                arrayList = arrayList5;
                i2 = i15;
                uz5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                zs5 d3 = d(concat, 1, (us5[]) arrayList5.toArray(new us5[0]), (ew4[]) arrayList6.toArray(new ew4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(d3);
                if (z && z7) {
                    String concat2 = concat.concat(":id3");
                    dw4 dw4Var3 = new dw4();
                    dw4Var3.a = str;
                    dw4Var3.s = ns7.n("application/id3");
                    dw4Var3.m = concat;
                    d3.E(new nkc[]{new nkc(concat, (ew4[]) arrayList2.toArray(new ew4[0])), new nkc(concat2, new ew4(dw4Var3))}, 1);
                }
            } else {
                arrayList = arrayList5;
                i2 = i15;
                uz5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            }
            i15 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = uz5Var;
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
            String str6 = ((us5) c3.get(i17)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i18 = 0; i18 < c3.size(); i18++) {
                    if (str6.equals(((us5) c3.get(i18)).a.c)) {
                        us5 us5Var3 = (us5) c3.get(i18);
                        arrayList7.add(us5Var3);
                        arrayList8.add(us5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                ew4[] ew4VarArr6 = (ew4[]) arrayList8.toArray(new ew4[0]);
                String str7 = ovc.a;
                us5[] us5VarArr2 = (us5[]) arrayList7.toArray(new us5[0]);
                xu4 xu4Var = uz5.b;
                i = i17;
                zs5 d4 = d(concat3, 3, us5VarArr2, ew4VarArr6, null, hp9.e, map4, j);
                arrayList3.add(d4);
                int length = ew4VarArr6.length;
                ew4[] ew4VarArr7 = new ew4[length];
                for (int i19 = 0; i19 < length; i19++) {
                    ew4VarArr7[i19] = zf3Var.e(ew4VarArr6[i19]);
                }
                d4.E(new nkc[]{new nkc(concat3, ew4VarArr7)}, new int[0]);
            } else {
                i = i17;
            }
            i17 = i + 1;
        }
        zs5[] zs5VarArr2 = (zs5[]) arrayList3.toArray(new zs5[0]);
        this.N = zs5VarArr2;
        this.L = zs5VarArr2.length;
        int i20 = 0;
        while (true) {
            int i21 = this.P;
            zs5VarArr = this.N;
            if (i20 >= i21) {
                break;
            }
            zs5VarArr[i20].d.m = true;
            i20++;
        }
        for (zs5 zs5Var : zs5VarArr) {
            if (!zs5Var.X) {
                vm6 vm6Var = new vm6();
                vm6Var.a = zs5Var.j0;
                zs5Var.u(new wm6(vm6Var));
            }
        }
        this.O = this.N;
    }

    @Override // x57
    public final okc t() {
        okc okcVar = this.M;
        okcVar.getClass();
        return okcVar;
    }

    @Override // ipa
    public final boolean u(wm6 wm6Var) {
        if (this.M != null) {
            return this.Q.u(wm6Var);
        }
        for (zs5 zs5Var : this.N) {
            if (!zs5Var.X) {
                vm6 vm6Var = new vm6();
                vm6Var.a = zs5Var.j0;
                zs5Var.u(new wm6(vm6Var));
            }
        }
        return false;
    }

    @Override // ipa
    public final long v() {
        return this.Q.v();
    }

    @Override // ipa
    public final void w(long j) {
        this.Q.w(j);
    }

    @Override // x57
    public final void h() {
    }
}
