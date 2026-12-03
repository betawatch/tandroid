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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qk5 implements tx6, il5 {
    public final boolean E;
    public final nl8 F;
    public final bo4 G = new bo4((Object) this, (byte) 7);
    public sx6 H;
    public int I;
    public r7c J;
    public pl5[] K;
    public pl5[] L;
    public int M;
    public zs2 N;
    public final long O;
    public final hd3 a;
    public final ld3 b;
    public final uu2 c;
    public final s8c d;
    public final qt3 e;
    public final nt3 f;
    public final qdf h;
    public final wp n;
    public final n17 r;
    public final IdentityHashMap s;
    public final ww4 w;
    public final wk7 x;
    public final boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public qk5(hd3 hd3Var, ld3 ld3Var, uu2 uu2Var, s8c s8cVar, qt3 qt3Var, nt3 nt3Var, qdf qdfVar, wp wpVar, n17 n17Var, wk7 wk7Var, boolean z, int i, nl8 nl8Var) {
        this.a = hd3Var;
        this.b = ld3Var;
        this.c = uu2Var;
        this.d = s8cVar;
        this.e = qt3Var;
        this.f = nt3Var;
        this.h = qdfVar;
        this.n = wpVar;
        this.r = n17Var;
        this.x = wk7Var;
        this.y = z;
        this.E = i;
        this.F = nl8Var;
        wk7Var.getClass();
        gs5 gs5Var = is5.b;
        se9 se9Var = se9.e;
        this.N = new zs2(se9Var, se9Var);
        this.s = new IdentityHashMap();
        this.w = new ww4((byte) 1);
        this.K = new pl5[0];
        this.L = new pl5[0];
        this.O = Long.MIN_VALUE;
    }

    public static cr4 i(cr4 cr4Var, cr4 cr4Var2, boolean z) {
        zj7 zj7Var;
        int i;
        String str;
        String str2;
        is5 is5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        gs5 gs5Var = is5.b;
        se9 se9Var = se9.e;
        int i5 = -1;
        if (cr4Var2 != null) {
            str2 = cr4Var2.l;
            zj7Var = cr4Var2.m;
            i2 = cr4Var2.N;
            i = cr4Var2.e;
            i3 = cr4Var2.f;
            str = cr4Var2.d;
            str3 = cr4Var2.b;
            is5Var = cr4Var2.c;
        } else {
            String w = gic.w(1, cr4Var.l);
            zj7Var = cr4Var.m;
            if (z) {
                i2 = cr4Var.N;
                i = cr4Var.e;
                i3 = cr4Var.f;
                str = cr4Var.d;
                str3 = cr4Var.b;
                str2 = w;
                is5Var = cr4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                is5Var = se9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = ik7.d(str2);
        if (z) {
            int i6 = cr4Var.i;
            i5 = cr4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        br4 br4Var = new br4();
        br4Var.a = cr4Var.a;
        br4Var.b = str3;
        br4Var.c = is5.q(is5Var);
        br4Var.r = ik7.n(cr4Var.s);
        br4Var.s = ik7.n(d);
        br4Var.k = str2;
        br4Var.l = zj7Var;
        br4Var.i = i4;
        br4Var.j = i5;
        br4Var.M = i2;
        br4Var.e = i;
        br4Var.f = i3;
        br4Var.d = str;
        return new cr4(br4Var);
    }

    @Override // il5
    public final void a() {
        for (pl5 pl5Var : this.K) {
            n17 n17Var = pl5Var.s;
            mk5 mk5Var = pl5Var.d;
            ArrayList arrayList = pl5Var.E;
            if (!arrayList.isEmpty()) {
                pk5 pk5Var = (pk5) xwe.b(arrayList);
                int c = mk5Var.c(pk5Var);
                int i = pk5Var.F;
                char c2 = 1;
                if (c == 1) {
                    if (!pk5Var.h()) {
                        v2f.p(i != -1);
                        zk5 b = mk5Var.g.b(pk5Var.y, false);
                        b.getClass();
                        is5 is5Var = b.r;
                        int i2 = (int) (pk5Var.s - b.k);
                        pk5Var.b0 = i2 < 0 ? 0L : ((uk5) (i2 < is5Var.size() ? ((wk5) is5Var.get(i2)).y : b.s).get(i)).c;
                    }
                } else if (c == 0) {
                    pl5Var.I.post(new nk5(pl5Var, pk5Var, c2 == true ? 1 : 0));
                } else if (c == 2 && !pl5Var.k0 && n17Var.Z()) {
                    n17Var.w();
                }
            }
        }
        this.H.t(this);
    }

    @Override // il5
    public final boolean b(Uri uri, ld ldVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        ge6 ge6Var;
        int u;
        pl5[] pl5VarArr = this.K;
        int length = pl5VarArr.length;
        int i2 = 0;
        boolean z4 = false;
        while (i2 < length) {
            pl5 pl5Var = pl5VarArr[i2];
            mk5 mk5Var = pl5Var.d;
            kl5[] kl5VarArr = mk5Var.e;
            HashMap hashMap = mk5Var.g.d;
            int length2 = kl5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                kl5 kl5Var = kl5VarArr[i3];
                kd3 kd3Var = (kd3) hashMap.get(uri);
                if (kl5Var.equals(kd3Var != null ? kd3Var.a : null)) {
                    if (z) {
                        ge6Var = null;
                    } else {
                        fe6 a = mk5Var.a(uri);
                        pl5Var.r.getClass();
                        ge6Var = qdf.u3(a, ldVar);
                    }
                    mk5Var.p = uri;
                    if (ge6Var != null) {
                        byte b = ge6Var.a;
                        ok5 ok5Var = mk5Var.h;
                        if (ok5Var == null || !ok5Var.k) {
                            ok5Var = null;
                        }
                        i = i2;
                        boolean z5 = false;
                        long j = ge6Var.b;
                        if (b == 1) {
                            z2 = false;
                            if (ok5Var != null) {
                                mk5Var.s.f();
                                z3 = ok5Var.a(j);
                            } else {
                                kd3 kd3Var2 = (kd3) hashMap.get(uri);
                                if (kd3Var2 != null) {
                                    z3 = kd3Var2.a(j, uri, null);
                                }
                            }
                        } else {
                            if (b != 2) {
                                jnb.g(cn9.k(b, "Invalid fallback selection type: "));
                                return false;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= kl5VarArr.length) {
                                    z2 = z5;
                                    i4 = -1;
                                    break;
                                }
                                kl5 kl5Var2 = kl5VarArr[i4];
                                z2 = z5;
                                kd3 kd3Var3 = (kd3) hashMap.get(uri);
                                if (kl5Var2.equals(kd3Var3 != null ? kd3Var3.a : null)) {
                                    break;
                                }
                                i4++;
                                z5 = z2;
                            }
                            if (i4 != -1 && (u = mk5Var.s.u(i4)) != -1 && mk5Var.s.p(u, j)) {
                                kd3 kd3Var4 = (kd3) hashMap.get(uri);
                                if (kd3Var4 != null ? kd3Var4.a(j, uri, null) : z2) {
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
    @Override // tx6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(f94[] f94VarArr, boolean[] zArr, jy9[] jy9VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        jy9[] jy9VarArr2;
        int[] iArr;
        boolean z;
        ?? r9;
        mk5 mk5Var;
        int i;
        int i2;
        jy9[] jy9VarArr3;
        int i3;
        int[] iArr2;
        pl5[] pl5VarArr;
        pl5 pl5Var;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        ?? r10;
        int i7;
        f94[] f94VarArr2;
        int[] iArr3 = new int[f94VarArr.length];
        int[] iArr4 = new int[f94VarArr.length];
        int i8 = 0;
        while (true) {
            int length = f94VarArr.length;
            identityHashMap = this.s;
            if (i8 >= length) {
                break;
            }
            jy9 jy9Var = jy9VarArr[i8];
            iArr3[i8] = jy9Var == null ? -1 : ((Integer) identityHashMap.get(jy9Var)).intValue();
            iArr4[i8] = -1;
            f94 f94Var = f94VarArr[i8];
            if (f94Var != null) {
                q7c c = f94Var.c();
                int i9 = 0;
                while (true) {
                    pl5[] pl5VarArr2 = this.K;
                    if (i9 < pl5VarArr2.length) {
                        pl5 pl5Var2 = pl5VarArr2[i9];
                        pl5Var2.g();
                        if (pl5Var2.Z.b(c) != -1) {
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
        int length2 = f94VarArr.length;
        jy9[] jy9VarArr4 = new jy9[length2];
        int length3 = f94VarArr.length;
        jy9[] jy9VarArr5 = new jy9[length3];
        int length4 = f94VarArr.length;
        f94[] f94VarArr3 = new f94[length4];
        boolean z5 = false;
        pl5[] pl5VarArr3 = new pl5[this.K.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        while (i11 < this.K.length) {
            int i13 = length2;
            ?? r7 = z5;
            while (true) {
                jy9VarArr2 = jy9VarArr4;
                if (r7 >= f94VarArr.length) {
                    break;
                }
                jy9VarArr5[r7] = iArr3[r7] == i11 ? jy9VarArr[r7] : null;
                f94VarArr3[r7] = iArr4[r7] == i11 ? f94VarArr[r7] : null;
                jy9VarArr4 = jy9VarArr2;
                r7++;
            }
            pl5 pl5Var3 = this.K[i11];
            n17 n17Var = pl5Var3.s;
            int i14 = i11;
            mk5 mk5Var2 = pl5Var3.d;
            kl5[] kl5VarArr = mk5Var2.e;
            ld3 ld3Var = mk5Var2.g;
            ArrayList arrayList = pl5Var3.E;
            pl5Var3.g();
            int i15 = pl5Var3.V;
            ?? r29 = jy9VarArr5;
            ?? r72 = z5;
            while (r72 < length4) {
                ll5 ll5Var = (ll5) r29[r72];
                if (ll5Var == null || (f94VarArr3[r72] != null && zArr[r72])) {
                    i7 = r72;
                    f94VarArr2 = f94VarArr3;
                } else {
                    i7 = r72;
                    pl5Var3.V--;
                    f94VarArr2 = f94VarArr3;
                    if (ll5Var.c != -1) {
                        pl5 pl5Var4 = ll5Var.b;
                        int i16 = ll5Var.a;
                        pl5Var4.g();
                        pl5Var4.b0.getClass();
                        int i17 = pl5Var4.b0[i16];
                        if (i17 >= 0) {
                            v2f.p(pl5Var4.e0[i17]);
                            pl5Var4.e0[i17] = z5;
                        }
                        ll5Var.c = -1;
                    }
                    r29[i7] = 0;
                }
                f94VarArr3 = f94VarArr2;
                r72 = i7 + 1;
            }
            f94[] f94VarArr4 = f94VarArr3;
            boolean z7 = true;
            if (!z6) {
                if (!pl5Var3.j0) {
                    iArr = iArr3;
                } else if (i15 != 0) {
                    iArr = iArr3;
                }
                z = z5;
                f94 f94Var2 = mk5Var2.s;
                boolean z8 = z;
                f94 f94Var3 = f94Var2;
                r9 = z5;
                while (r9 < length4) {
                    int i18 = r9;
                    f94 f94Var4 = f94VarArr4[i18];
                    int i19 = length4;
                    if (f94Var4 != null) {
                        boolean z9 = z8;
                        int b = pl5Var3.Z.b(f94Var4.c());
                        if (b == pl5Var3.c0) {
                            Uri b2 = kl5VarArr[mk5Var2.s.m()].b();
                            kd3 kd3Var = (kd3) ld3Var.d.get(b2);
                            if (kd3Var != null) {
                                HashMap hashMap = kd3Var.b;
                                v2f.p(hashMap.containsKey(b2));
                                jd3 jd3Var = (jd3) hashMap.get(b2);
                                jd3Var.getClass();
                                jd3Var.x = z5;
                            }
                            mk5Var2.s = f94Var4;
                            f94Var3 = f94Var4;
                        }
                        if (r29[i18] == 0) {
                            pl5Var3.V++;
                            ll5 ll5Var2 = new ll5(pl5Var3, b);
                            r29[i18] = ll5Var2;
                            zArr2[i18] = z7;
                            if (pl5Var3.b0 != null) {
                                ll5Var2.b();
                                int i20 = pl5Var3.b0[b];
                                if (!z9 && i20 >= 0) {
                                    ol5 ol5Var = pl5Var3.M[i20];
                                    z8 = (ol5Var.v() == 0 || ol5Var.J(j, z7)) ? false : true;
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
                if (pl5Var3.V != 0) {
                    Uri b3 = kl5VarArr[mk5Var2.s.m()].b();
                    kd3 kd3Var2 = (kd3) ld3Var.d.get(b3);
                    if (kd3Var2 != null) {
                        HashMap hashMap2 = kd3Var2.b;
                        v2f.p(hashMap2.containsKey(b3));
                        jd3 jd3Var2 = (jd3) hashMap2.get(b3);
                        jd3Var2.getClass();
                        jd3Var2.x = false;
                    }
                    mk5Var2.o = null;
                    pl5Var3.X = null;
                    pl5Var3.i0 = true;
                    arrayList.clear();
                    if (n17Var.Z()) {
                        if (pl5Var3.T) {
                            for (ol5 ol5Var2 : pl5Var3.M) {
                                ol5Var2.l();
                            }
                        }
                        n17Var.w();
                    } else {
                        pl5Var3.E();
                    }
                    mk5Var = mk5Var2;
                    i4 = i10;
                    i2 = i13;
                    jy9VarArr3 = jy9VarArr2;
                    i3 = i14;
                    z2 = z10;
                    iArr2 = iArr4;
                    pl5VarArr = pl5VarArr3;
                    pl5Var = pl5Var3;
                } else {
                    boolean z11 = true;
                    if (arrayList.isEmpty() || Objects.equals(f94Var3, f94Var2)) {
                        mk5Var = mk5Var2;
                        i = i10;
                        i2 = i13;
                        jy9VarArr3 = jy9VarArr2;
                        i3 = i14;
                        iArr2 = iArr4;
                        pl5VarArr = pl5VarArr3;
                        pl5Var = pl5Var3;
                    } else {
                        if (pl5Var3.j0) {
                            mk5Var = mk5Var2;
                            i = i10;
                            i2 = i13;
                            jy9VarArr3 = jy9VarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            pl5VarArr = pl5VarArr3;
                            pl5Var = pl5Var3;
                        } else {
                            long j2 = j < 0 ? -j : 0L;
                            pk5 x = pl5Var3.x();
                            long j3 = j2;
                            eq6[] b4 = mk5Var2.b(x, j);
                            mk5Var = mk5Var2;
                            List list = pl5Var3.F;
                            i = i10;
                            i2 = i13;
                            jy9VarArr3 = jy9VarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            pl5VarArr = pl5VarArr3;
                            pl5Var = pl5Var3;
                            f94 f94Var5 = f94Var3;
                            f94Var5.b(j, j3, -9223372036854775807L, list, b4);
                            z11 = true;
                        }
                        pl5Var.i0 = z11;
                        z3 = z11;
                        z2 = z3;
                        if (z2) {
                            i4 = i;
                        } else {
                            pl5Var.F(j, z3);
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
                ArrayList arrayList2 = pl5Var.J;
                arrayList2.clear();
                for (i5 = 0; i5 < i4; i5++) {
                    ?? r8 = r29[i5];
                    if (r8 != 0) {
                        arrayList2.add((ll5) r8);
                    }
                }
                pl5Var.j0 = true;
                i6 = 0;
                z4 = false;
                while (i6 < f94VarArr.length) {
                    ?? r82 = r29[i6];
                    int i23 = i3;
                    if (iArr2[i6] == i23) {
                        r82.getClass();
                        r10 = jy9VarArr3;
                        r10[i6] = r82;
                        identityHashMap.put(r82, Integer.valueOf(i23));
                        z4 = true;
                    } else {
                        r10 = jy9VarArr3;
                        if (iArr[i6] == i23) {
                            v2f.p(r82 == 0);
                        }
                    }
                    i6++;
                    jy9VarArr3 = r10;
                    i3 = i23;
                }
                jy9[] jy9VarArr6 = jy9VarArr3;
                int i24 = i3;
                if (!z4) {
                    int i25 = i12;
                    pl5VarArr[i25] = pl5Var;
                    i12 = i25 + 1;
                    if (i25 == 0) {
                        mk5Var.m = true;
                        if (!z2) {
                            pl5[] pl5VarArr4 = this.L;
                            if (pl5VarArr4.length != 0 && pl5Var == pl5VarArr4[0]) {
                            }
                        }
                        this.w.a.clear();
                        z6 = true;
                    } else {
                        mk5Var.m = i24 < this.M;
                    }
                }
                i11 = i24 + 1;
                iArr4 = iArr2;
                iArr3 = iArr;
                pl5VarArr3 = pl5VarArr;
                jy9VarArr5 = r29;
                f94VarArr3 = f94VarArr4;
                length2 = i2;
                z5 = false;
                i10 = i4;
                jy9VarArr4 = jy9VarArr6;
                length4 = i21;
            }
            iArr = iArr3;
            z = true;
            f94 f94Var22 = mk5Var2.s;
            boolean z82 = z;
            f94 f94Var32 = f94Var22;
            r9 = z5;
            while (r9 < length4) {
            }
            int i212 = length4;
            boolean z102 = z82;
            if (pl5Var3.V != 0) {
            }
            ArrayList arrayList22 = pl5Var.J;
            arrayList22.clear();
            while (i5 < i4) {
            }
            pl5Var.j0 = true;
            i6 = 0;
            z4 = false;
            while (i6 < f94VarArr.length) {
            }
            jy9[] jy9VarArr62 = jy9VarArr3;
            int i242 = i3;
            if (!z4) {
            }
            i11 = i242 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            pl5VarArr3 = pl5VarArr;
            jy9VarArr5 = r29;
            f94VarArr3 = f94VarArr4;
            length2 = i2;
            z5 = false;
            i10 = i4;
            jy9VarArr4 = jy9VarArr62;
            length4 = i212;
        }
        boolean z12 = z5;
        System.arraycopy(jy9VarArr4, z12 ? 1 : 0, jy9VarArr, z12 ? 1 : 0, length2);
        pl5[] pl5VarArr5 = (pl5[]) gic.V(i12, pl5VarArr3);
        this.L = pl5VarArr5;
        se9 r = is5.r(pl5VarArr5);
        AbstractList b5 = jze.b(r, new n41((byte) 8));
        this.x.getClass();
        this.N = new zs2(r, b5);
        return j;
    }

    @Override // uda
    public final long e() {
        return this.N.e();
    }

    @Override // uda
    public final boolean f() {
        return this.N.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pl5 g(String str, int i, kl5[] kl5VarArr, cr4[] cr4VarArr, cr4 cr4Var, List list, Map map, long j) {
        boolean z;
        pl5 pl5Var = new pl5(str, i, this.G, new mk5(this.a, this.b, kl5VarArr, cr4VarArr, this.c, this.d, this.w, list, this.F), map, this.r, j, cr4Var, this.e, this.f, this.h, this.n, this.E ? 1 : 0, null);
        boolean z2 = pl5Var.k0;
        long j2 = this.O;
        if (z2) {
            long j3 = pl5Var.l0;
            if (j3 != Long.MIN_VALUE && (j2 == Long.MIN_VALUE || j2 > j3)) {
                z = true;
                pl5Var.l0 = j2;
                if (pl5Var.T) {
                    for (ol5 ol5Var : pl5Var.M) {
                        ol5Var.K(j2);
                    }
                }
                if (z) {
                    pl5Var.k0 = false;
                    pl5Var.c.t(pl5Var);
                }
                return pl5Var;
            }
        }
        z = false;
        pl5Var.l0 = j2;
        if (pl5Var.T) {
        }
        if (z) {
        }
        return pl5Var;
    }

    @Override // tx6
    public final long h(long j, k4a k4aVar) {
        pl5[] pl5VarArr = this.L;
        int length = pl5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            pl5 pl5Var = pl5VarArr[i];
            if (pl5Var.R == 2) {
                mk5 mk5Var = pl5Var.d;
                ld3 ld3Var = mk5Var.g;
                int d = mk5Var.s.d();
                kl5[] kl5VarArr = mk5Var.e;
                zk5 b = (d >= kl5VarArr.length || d == -1) ? null : ld3Var.b(kl5VarArr[mk5Var.s.m()].b(), true);
                if (b != null) {
                    is5 is5Var = b.r;
                    if (!is5Var.isEmpty()) {
                        long j2 = b.h - ld3Var.M;
                        long j3 = j - j2;
                        int d2 = gic.d(is5Var, Long.valueOf(j3), true);
                        long j4 = ((wk5) is5Var.get(d2)).e;
                        return k4aVar.a(j3, j4, (!b.c || d2 == is5Var.size() - 1) ? j4 : ((wk5) is5Var.get(d2 + 1)).e) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // tx6
    public final void j() {
        for (pl5 pl5Var : this.K) {
            pl5Var.C();
            if (pl5Var.k0 && !pl5Var.U) {
                throw f38.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // tx6
    public final long k(long j) {
        pl5[] pl5VarArr = this.L;
        if (pl5VarArr.length > 0) {
            boolean F = pl5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                pl5[] pl5VarArr2 = this.L;
                if (i >= pl5VarArr2.length) {
                    break;
                }
                pl5VarArr2[i].F(j, F);
                i++;
            }
            if (F) {
                this.w.a.clear();
            }
        }
        return j;
    }

    @Override // tx6
    public final void l(long j) {
        for (pl5 pl5Var : this.L) {
            if (pl5Var.T && !pl5Var.z()) {
                int length = pl5Var.M.length;
                for (int i = 0; i < length; i++) {
                    pl5Var.M[i].k(j, pl5Var.e0[i]);
                }
            }
        }
    }

    @Override // tx6
    public final long n() {
        return -9223372036854775807L;
    }

    @Override // tx6
    public final void o(sx6 sx6Var, long j) {
        String str;
        hd3 hd3Var;
        boolean z;
        Map map;
        pl5[] pl5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        is5 is5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.H = sx6Var;
        ld3 ld3Var = this.b;
        ld3Var.e.add(this);
        dl5 dl5Var = ld3Var.w;
        dl5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        is5 c = ld3Var.c(0);
        c.getClass();
        is5 c2 = ld3Var.c(2);
        c2.getClass();
        is5 c3 = ld3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.I = 0;
        ArrayList arrayList3 = new ArrayList();
        hd3 hd3Var2 = this.a;
        boolean z4 = this.y;
        if (isEmpty) {
            str = "ID3";
            hd3Var = hd3Var2;
            z = z4;
            map = map3;
        } else {
            cr4 cr4Var = dl5Var.j;
            List list2 = dl5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                cr4 cr4Var2 = ((kl5) c.get(i6)).a.a;
                int i7 = cr4Var2.B;
                String str2 = cr4Var2.l;
                if (i7 > 0 || gic.w(2, str2) != null) {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                } else if (gic.w(1, str2) != null) {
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
            kl5[] kl5VarArr = new kl5[i3];
            cr4[] cr4VarArr = new cr4[i3];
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
                    kl5 kl5Var = (kl5) c.get(i11);
                    kl5VarArr[i10] = kl5Var;
                    cr4VarArr[i10] = kl5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = cr4VarArr[0].l;
            int v = gic.v(2, str3);
            int v2 = gic.v(1, str3);
            boolean z6 = (v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0;
            z = z4;
            pl5 g = g("main", (z5 || v2 <= 0) ? 0 : 1, kl5VarArr, cr4VarArr, cr4Var, list3, map3, j);
            arrayList3.add(g);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    cr4[] cr4VarArr2 = new cr4[i3];
                    int i12 = 0;
                    while (i12 < i3) {
                        cr4 cr4Var3 = cr4VarArr[i12];
                        cr4[] cr4VarArr3 = cr4VarArr;
                        String w = gic.w(2, cr4Var3.l);
                        String d = ik7.d(w);
                        br4 br4Var = new br4();
                        br4Var.a = cr4Var3.a;
                        br4Var.b = cr4Var3.b;
                        br4Var.c = is5.q(cr4Var3.c);
                        br4Var.r = ik7.n(cr4Var3.s);
                        br4Var.s = ik7.n(d);
                        br4Var.k = w;
                        br4Var.l = cr4Var3.m;
                        br4Var.i = cr4Var3.i;
                        br4Var.j = cr4Var3.j;
                        br4Var.z = cr4Var3.A;
                        br4Var.A = cr4Var3.B;
                        br4Var.a(cr4Var3.F);
                        br4Var.e = cr4Var3.e;
                        br4Var.f = cr4Var3.f;
                        br4Var.K = cr4Var3.L;
                        cr4VarArr2[i12] = new cr4(br4Var);
                        i12++;
                        cr4VarArr = cr4VarArr3;
                        map3 = map3;
                    }
                    cr4[] cr4VarArr4 = cr4VarArr;
                    map = map3;
                    arrayList4.add(new q7c("main", cr4VarArr2));
                    if (v2 > 0 && (cr4Var != null || c2.isEmpty())) {
                        br4 a = i(cr4VarArr4[0], cr4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new q7c("main:audio", new cr4(a)));
                    }
                    if (list3 != null) {
                        for (int i13 = 0; i13 < list3.size(); i13++) {
                            String k = cn9.k(i13, "main:cc:");
                            br4 a2 = hd3Var2.e((cr4) list3.get(i13)).a();
                            a2.m = "main";
                            arrayList4.add(new q7c(k, new cr4(a2)));
                        }
                    }
                    hd3Var = hd3Var2;
                } else {
                    map = map3;
                    hd3Var = hd3Var2;
                    cr4[] cr4VarArr5 = new cr4[i3];
                    for (int i14 = 0; i14 < i3; i14++) {
                        cr4VarArr5[i14] = i(cr4VarArr[i14], cr4Var, true);
                    }
                    arrayList4.add(new q7c("main", cr4VarArr5));
                }
                br4 br4Var2 = new br4();
                str = "ID3";
                br4Var2.a = str;
                br4Var2.s = ik7.n("application/id3");
                br4Var2.m = "main";
                q7c q7cVar = new q7c("main:id3", new cr4(br4Var2));
                arrayList4.add(q7cVar);
                g.D((q7c[]) arrayList4.toArray(new q7c[0]), arrayList4.indexOf(q7cVar));
            } else {
                map = map3;
                str = "ID3";
                hd3Var = hd3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i15 = 0;
        while (i15 < c2.size()) {
            String str4 = ((kl5) c2.get(i15)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i16 = 0; i16 < c2.size(); i16++) {
                    if (str4.equals(((kl5) c2.get(i16)).a.c)) {
                        kl5 kl5Var2 = (kl5) c2.get(i16);
                        cr4 cr4Var4 = kl5Var2.a.a;
                        arrayList5.add(kl5Var2);
                        arrayList6.add(cr4Var4);
                        z7 &= gic.v(1, cr4Var4.l) == 1;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = gic.a;
                arrayList = arrayList5;
                i2 = i15;
                is5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                pl5 g2 = g(concat, 1, (kl5[]) arrayList5.toArray(new kl5[0]), (cr4[]) arrayList6.toArray(new cr4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(g2);
                if (z && z7) {
                    String concat2 = concat.concat(":id3");
                    br4 br4Var3 = new br4();
                    br4Var3.a = str;
                    br4Var3.s = ik7.n("application/id3");
                    br4Var3.m = concat;
                    g2.D(new q7c[]{new q7c(concat, (cr4[]) arrayList2.toArray(new cr4[0])), new q7c(concat2, new cr4(br4Var3))}, 1);
                }
            } else {
                arrayList = arrayList5;
                i2 = i15;
                is5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            }
            i15 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = is5Var;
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
            String str6 = ((kl5) c3.get(i17)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i18 = 0; i18 < c3.size(); i18++) {
                    if (str6.equals(((kl5) c3.get(i18)).a.c)) {
                        kl5 kl5Var3 = (kl5) c3.get(i18);
                        arrayList7.add(kl5Var3);
                        arrayList8.add(kl5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                cr4[] cr4VarArr6 = (cr4[]) arrayList8.toArray(new cr4[0]);
                String str7 = gic.a;
                kl5[] kl5VarArr2 = (kl5[]) arrayList7.toArray(new kl5[0]);
                gs5 gs5Var = is5.b;
                i = i17;
                pl5 g3 = g(concat3, 3, kl5VarArr2, cr4VarArr6, null, se9.e, map4, j);
                arrayList3.add(g3);
                int length = cr4VarArr6.length;
                cr4[] cr4VarArr7 = new cr4[length];
                for (int i19 = 0; i19 < length; i19++) {
                    cr4VarArr7[i19] = hd3Var.e(cr4VarArr6[i19]);
                }
                g3.D(new q7c[]{new q7c(concat3, cr4VarArr7)}, new int[0]);
            } else {
                i = i17;
            }
            i17 = i + 1;
        }
        pl5[] pl5VarArr2 = (pl5[]) arrayList3.toArray(new pl5[0]);
        this.K = pl5VarArr2;
        this.I = pl5VarArr2.length;
        int i20 = 0;
        while (true) {
            int i21 = this.M;
            pl5VarArr = this.K;
            if (i20 >= i21) {
                break;
            }
            pl5VarArr[i20].d.m = true;
            i20++;
        }
        for (pl5 pl5Var : pl5VarArr) {
            if (!pl5Var.U) {
                ve6 ve6Var = new ve6();
                ve6Var.a = pl5Var.g0;
                pl5Var.r(new we6(ve6Var));
            }
        }
        this.L = this.K;
    }

    @Override // tx6
    public final r7c q() {
        r7c r7cVar = this.J;
        r7cVar.getClass();
        return r7cVar;
    }

    @Override // uda
    public final boolean r(we6 we6Var) {
        if (this.J != null) {
            return this.N.r(we6Var);
        }
        for (pl5 pl5Var : this.K) {
            if (!pl5Var.U) {
                ve6 ve6Var = new ve6();
                ve6Var.a = pl5Var.g0;
                pl5Var.r(new we6(ve6Var));
            }
        }
        return false;
    }

    @Override // uda
    public final long s() {
        return this.N.s();
    }

    @Override // uda
    public final void u(long j) {
        this.N.u(j);
    }

    @Override // tx6
    public final void d() {
    }
}
