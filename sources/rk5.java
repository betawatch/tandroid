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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class rk5 implements ux6, jl5 {
    public final boolean E;
    public final ol8 F;
    public final co4 G = new co4((Object) this, (byte) 7);
    public tx6 H;
    public int I;
    public s7c J;
    public ql5[] K;
    public ql5[] L;
    public int M;
    public zs2 N;
    public final long O;
    public final hd3 a;
    public final ld3 b;
    public final uu2 c;
    public final t8c d;
    public final qt3 e;
    public final nt3 f;
    public final rdf h;
    public final wp n;
    public final o17 r;
    public final IdentityHashMap s;
    public final xw4 w;
    public final xk7 x;
    public final boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public rk5(hd3 hd3Var, ld3 ld3Var, uu2 uu2Var, t8c t8cVar, qt3 qt3Var, nt3 nt3Var, rdf rdfVar, wp wpVar, o17 o17Var, xk7 xk7Var, boolean z, int i, ol8 ol8Var) {
        this.a = hd3Var;
        this.b = ld3Var;
        this.c = uu2Var;
        this.d = t8cVar;
        this.e = qt3Var;
        this.f = nt3Var;
        this.h = rdfVar;
        this.n = wpVar;
        this.r = o17Var;
        this.x = xk7Var;
        this.y = z;
        this.E = i;
        this.F = ol8Var;
        xk7Var.getClass();
        hs5 hs5Var = js5.b;
        te9 te9Var = te9.e;
        this.N = new zs2(te9Var, te9Var);
        this.s = new IdentityHashMap();
        this.w = new xw4((byte) 1);
        this.K = new ql5[0];
        this.L = new ql5[0];
        this.O = Long.MIN_VALUE;
    }

    public static dr4 i(dr4 dr4Var, dr4 dr4Var2, boolean z) {
        ak7 ak7Var;
        int i;
        String str;
        String str2;
        js5 js5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        hs5 hs5Var = js5.b;
        te9 te9Var = te9.e;
        int i5 = -1;
        if (dr4Var2 != null) {
            str2 = dr4Var2.l;
            ak7Var = dr4Var2.m;
            i2 = dr4Var2.N;
            i = dr4Var2.e;
            i3 = dr4Var2.f;
            str = dr4Var2.d;
            str3 = dr4Var2.b;
            js5Var = dr4Var2.c;
        } else {
            String w = hic.w(1, dr4Var.l);
            ak7Var = dr4Var.m;
            if (z) {
                i2 = dr4Var.N;
                i = dr4Var.e;
                i3 = dr4Var.f;
                str = dr4Var.d;
                str3 = dr4Var.b;
                str2 = w;
                js5Var = dr4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                js5Var = te9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = jk7.d(str2);
        if (z) {
            int i6 = dr4Var.i;
            i5 = dr4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        cr4 cr4Var = new cr4();
        cr4Var.a = dr4Var.a;
        cr4Var.b = str3;
        cr4Var.c = js5.q(js5Var);
        cr4Var.r = jk7.n(dr4Var.s);
        cr4Var.s = jk7.n(d);
        cr4Var.k = str2;
        cr4Var.l = ak7Var;
        cr4Var.i = i4;
        cr4Var.j = i5;
        cr4Var.M = i2;
        cr4Var.e = i;
        cr4Var.f = i3;
        cr4Var.d = str;
        return new dr4(cr4Var);
    }

    @Override // jl5
    public final void a() {
        for (ql5 ql5Var : this.K) {
            o17 o17Var = ql5Var.s;
            nk5 nk5Var = ql5Var.d;
            ArrayList arrayList = ql5Var.E;
            if (!arrayList.isEmpty()) {
                qk5 qk5Var = (qk5) ywe.b(arrayList);
                int c = nk5Var.c(qk5Var);
                int i = qk5Var.F;
                char c2 = 1;
                if (c == 1) {
                    if (!qk5Var.h()) {
                        w2f.p(i != -1);
                        al5 b = nk5Var.g.b(qk5Var.y, false);
                        b.getClass();
                        js5 js5Var = b.r;
                        int i2 = (int) (qk5Var.s - b.k);
                        qk5Var.b0 = i2 < 0 ? 0L : ((vk5) (i2 < js5Var.size() ? ((xk5) js5Var.get(i2)).y : b.s).get(i)).c;
                    }
                } else if (c == 0) {
                    ql5Var.I.post(new ok5(ql5Var, qk5Var, c2 == true ? 1 : 0));
                } else if (c == 2 && !ql5Var.k0 && o17Var.Z()) {
                    o17Var.w();
                }
            }
        }
        this.H.t(this);
    }

    @Override // jl5
    public final boolean b(Uri uri, ld ldVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        he6 he6Var;
        int u;
        ql5[] ql5VarArr = this.K;
        int length = ql5VarArr.length;
        int i2 = 0;
        boolean z4 = false;
        while (i2 < length) {
            ql5 ql5Var = ql5VarArr[i2];
            nk5 nk5Var = ql5Var.d;
            ll5[] ll5VarArr = nk5Var.e;
            HashMap hashMap = nk5Var.g.d;
            int length2 = ll5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                ll5 ll5Var = ll5VarArr[i3];
                kd3 kd3Var = (kd3) hashMap.get(uri);
                if (ll5Var.equals(kd3Var != null ? kd3Var.a : null)) {
                    if (z) {
                        he6Var = null;
                    } else {
                        ge6 a = nk5Var.a(uri);
                        ql5Var.r.getClass();
                        he6Var = rdf.u3(a, ldVar);
                    }
                    nk5Var.p = uri;
                    if (he6Var != null) {
                        byte b = he6Var.a;
                        pk5 pk5Var = nk5Var.h;
                        if (pk5Var == null || !pk5Var.k) {
                            pk5Var = null;
                        }
                        i = i2;
                        boolean z5 = false;
                        long j = he6Var.b;
                        if (b == 1) {
                            z2 = false;
                            if (pk5Var != null) {
                                nk5Var.s.f();
                                z3 = pk5Var.a(j);
                            } else {
                                kd3 kd3Var2 = (kd3) hashMap.get(uri);
                                if (kd3Var2 != null) {
                                    z3 = kd3Var2.a(j, uri, null);
                                }
                            }
                        } else {
                            if (b != 2) {
                                knb.g(dn9.k(b, "Invalid fallback selection type: "));
                                return false;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= ll5VarArr.length) {
                                    z2 = z5;
                                    i4 = -1;
                                    break;
                                }
                                ll5 ll5Var2 = ll5VarArr[i4];
                                z2 = z5;
                                kd3 kd3Var3 = (kd3) hashMap.get(uri);
                                if (ll5Var2.equals(kd3Var3 != null ? kd3Var3.a : null)) {
                                    break;
                                }
                                i4++;
                                z5 = z2;
                            }
                            if (i4 != -1 && (u = nk5Var.s.u(i4)) != -1 && nk5Var.s.p(u, j)) {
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
    @Override // ux6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(f94[] f94VarArr, boolean[] zArr, ky9[] ky9VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        ky9[] ky9VarArr2;
        int[] iArr;
        boolean z;
        ?? r9;
        nk5 nk5Var;
        int i;
        int i2;
        ky9[] ky9VarArr3;
        int i3;
        int[] iArr2;
        ql5[] ql5VarArr;
        ql5 ql5Var;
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
            ky9 ky9Var = ky9VarArr[i8];
            iArr3[i8] = ky9Var == null ? -1 : ((Integer) identityHashMap.get(ky9Var)).intValue();
            iArr4[i8] = -1;
            f94 f94Var = f94VarArr[i8];
            if (f94Var != null) {
                r7c c = f94Var.c();
                int i9 = 0;
                while (true) {
                    ql5[] ql5VarArr2 = this.K;
                    if (i9 < ql5VarArr2.length) {
                        ql5 ql5Var2 = ql5VarArr2[i9];
                        ql5Var2.g();
                        if (ql5Var2.Z.b(c) != -1) {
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
        ky9[] ky9VarArr4 = new ky9[length2];
        int length3 = f94VarArr.length;
        ky9[] ky9VarArr5 = new ky9[length3];
        int length4 = f94VarArr.length;
        f94[] f94VarArr3 = new f94[length4];
        boolean z5 = false;
        ql5[] ql5VarArr3 = new ql5[this.K.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        while (i11 < this.K.length) {
            int i13 = length2;
            ?? r7 = z5;
            while (true) {
                ky9VarArr2 = ky9VarArr4;
                if (r7 >= f94VarArr.length) {
                    break;
                }
                ky9VarArr5[r7] = iArr3[r7] == i11 ? ky9VarArr[r7] : null;
                f94VarArr3[r7] = iArr4[r7] == i11 ? f94VarArr[r7] : null;
                ky9VarArr4 = ky9VarArr2;
                r7++;
            }
            ql5 ql5Var3 = this.K[i11];
            o17 o17Var = ql5Var3.s;
            int i14 = i11;
            nk5 nk5Var2 = ql5Var3.d;
            ll5[] ll5VarArr = nk5Var2.e;
            ld3 ld3Var = nk5Var2.g;
            ArrayList arrayList = ql5Var3.E;
            ql5Var3.g();
            int i15 = ql5Var3.V;
            ?? r29 = ky9VarArr5;
            ?? r72 = z5;
            while (r72 < length4) {
                ml5 ml5Var = (ml5) r29[r72];
                if (ml5Var == null || (f94VarArr3[r72] != null && zArr[r72])) {
                    i7 = r72;
                    f94VarArr2 = f94VarArr3;
                } else {
                    i7 = r72;
                    ql5Var3.V--;
                    f94VarArr2 = f94VarArr3;
                    if (ml5Var.c != -1) {
                        ql5 ql5Var4 = ml5Var.b;
                        int i16 = ml5Var.a;
                        ql5Var4.g();
                        ql5Var4.b0.getClass();
                        int i17 = ql5Var4.b0[i16];
                        if (i17 >= 0) {
                            w2f.p(ql5Var4.e0[i17]);
                            ql5Var4.e0[i17] = z5;
                        }
                        ml5Var.c = -1;
                    }
                    r29[i7] = 0;
                }
                f94VarArr3 = f94VarArr2;
                r72 = i7 + 1;
            }
            f94[] f94VarArr4 = f94VarArr3;
            boolean z7 = true;
            if (!z6) {
                if (!ql5Var3.j0) {
                    iArr = iArr3;
                } else if (i15 != 0) {
                    iArr = iArr3;
                }
                z = z5;
                f94 f94Var2 = nk5Var2.s;
                boolean z8 = z;
                f94 f94Var3 = f94Var2;
                r9 = z5;
                while (r9 < length4) {
                    int i18 = r9;
                    f94 f94Var4 = f94VarArr4[i18];
                    int i19 = length4;
                    if (f94Var4 != null) {
                        boolean z9 = z8;
                        int b = ql5Var3.Z.b(f94Var4.c());
                        if (b == ql5Var3.c0) {
                            Uri b2 = ll5VarArr[nk5Var2.s.m()].b();
                            kd3 kd3Var = (kd3) ld3Var.d.get(b2);
                            if (kd3Var != null) {
                                HashMap hashMap = kd3Var.b;
                                w2f.p(hashMap.containsKey(b2));
                                jd3 jd3Var = (jd3) hashMap.get(b2);
                                jd3Var.getClass();
                                jd3Var.x = z5;
                            }
                            nk5Var2.s = f94Var4;
                            f94Var3 = f94Var4;
                        }
                        if (r29[i18] == 0) {
                            ql5Var3.V++;
                            ml5 ml5Var2 = new ml5(ql5Var3, b);
                            r29[i18] = ml5Var2;
                            zArr2[i18] = z7;
                            if (ql5Var3.b0 != null) {
                                ml5Var2.b();
                                int i20 = ql5Var3.b0[b];
                                if (!z9 && i20 >= 0) {
                                    pl5 pl5Var = ql5Var3.M[i20];
                                    z8 = (pl5Var.v() == 0 || pl5Var.J(j, z7)) ? false : true;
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
                if (ql5Var3.V != 0) {
                    Uri b3 = ll5VarArr[nk5Var2.s.m()].b();
                    kd3 kd3Var2 = (kd3) ld3Var.d.get(b3);
                    if (kd3Var2 != null) {
                        HashMap hashMap2 = kd3Var2.b;
                        w2f.p(hashMap2.containsKey(b3));
                        jd3 jd3Var2 = (jd3) hashMap2.get(b3);
                        jd3Var2.getClass();
                        jd3Var2.x = false;
                    }
                    nk5Var2.o = null;
                    ql5Var3.X = null;
                    ql5Var3.i0 = true;
                    arrayList.clear();
                    if (o17Var.Z()) {
                        if (ql5Var3.T) {
                            for (pl5 pl5Var2 : ql5Var3.M) {
                                pl5Var2.l();
                            }
                        }
                        o17Var.w();
                    } else {
                        ql5Var3.E();
                    }
                    nk5Var = nk5Var2;
                    i4 = i10;
                    i2 = i13;
                    ky9VarArr3 = ky9VarArr2;
                    i3 = i14;
                    z2 = z10;
                    iArr2 = iArr4;
                    ql5VarArr = ql5VarArr3;
                    ql5Var = ql5Var3;
                } else {
                    boolean z11 = true;
                    if (arrayList.isEmpty() || Objects.equals(f94Var3, f94Var2)) {
                        nk5Var = nk5Var2;
                        i = i10;
                        i2 = i13;
                        ky9VarArr3 = ky9VarArr2;
                        i3 = i14;
                        iArr2 = iArr4;
                        ql5VarArr = ql5VarArr3;
                        ql5Var = ql5Var3;
                    } else {
                        if (ql5Var3.j0) {
                            nk5Var = nk5Var2;
                            i = i10;
                            i2 = i13;
                            ky9VarArr3 = ky9VarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            ql5VarArr = ql5VarArr3;
                            ql5Var = ql5Var3;
                        } else {
                            long j2 = j < 0 ? -j : 0L;
                            qk5 x = ql5Var3.x();
                            long j3 = j2;
                            fq6[] b4 = nk5Var2.b(x, j);
                            nk5Var = nk5Var2;
                            List list = ql5Var3.F;
                            i = i10;
                            i2 = i13;
                            ky9VarArr3 = ky9VarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            ql5VarArr = ql5VarArr3;
                            ql5Var = ql5Var3;
                            f94 f94Var5 = f94Var3;
                            f94Var5.b(j, j3, -9223372036854775807L, list, b4);
                            z11 = true;
                        }
                        ql5Var.i0 = z11;
                        z3 = z11;
                        z2 = z3;
                        if (z2) {
                            i4 = i;
                        } else {
                            ql5Var.F(j, z3);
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
                ArrayList arrayList2 = ql5Var.J;
                arrayList2.clear();
                for (i5 = 0; i5 < i4; i5++) {
                    ?? r8 = r29[i5];
                    if (r8 != 0) {
                        arrayList2.add((ml5) r8);
                    }
                }
                ql5Var.j0 = true;
                i6 = 0;
                z4 = false;
                while (i6 < f94VarArr.length) {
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
                            w2f.p(r82 == 0);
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
                    ql5VarArr[i25] = ql5Var;
                    i12 = i25 + 1;
                    if (i25 == 0) {
                        nk5Var.m = true;
                        if (!z2) {
                            ql5[] ql5VarArr4 = this.L;
                            if (ql5VarArr4.length != 0 && ql5Var == ql5VarArr4[0]) {
                            }
                        }
                        this.w.a.clear();
                        z6 = true;
                    } else {
                        nk5Var.m = i24 < this.M;
                    }
                }
                i11 = i24 + 1;
                iArr4 = iArr2;
                iArr3 = iArr;
                ql5VarArr3 = ql5VarArr;
                ky9VarArr5 = r29;
                f94VarArr3 = f94VarArr4;
                length2 = i2;
                z5 = false;
                i10 = i4;
                ky9VarArr4 = ky9VarArr6;
                length4 = i21;
            }
            iArr = iArr3;
            z = true;
            f94 f94Var22 = nk5Var2.s;
            boolean z82 = z;
            f94 f94Var32 = f94Var22;
            r9 = z5;
            while (r9 < length4) {
            }
            int i212 = length4;
            boolean z102 = z82;
            if (ql5Var3.V != 0) {
            }
            ArrayList arrayList22 = ql5Var.J;
            arrayList22.clear();
            while (i5 < i4) {
            }
            ql5Var.j0 = true;
            i6 = 0;
            z4 = false;
            while (i6 < f94VarArr.length) {
            }
            ky9[] ky9VarArr62 = ky9VarArr3;
            int i242 = i3;
            if (!z4) {
            }
            i11 = i242 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            ql5VarArr3 = ql5VarArr;
            ky9VarArr5 = r29;
            f94VarArr3 = f94VarArr4;
            length2 = i2;
            z5 = false;
            i10 = i4;
            ky9VarArr4 = ky9VarArr62;
            length4 = i212;
        }
        boolean z12 = z5;
        System.arraycopy(ky9VarArr4, z12 ? 1 : 0, ky9VarArr, z12 ? 1 : 0, length2);
        ql5[] ql5VarArr5 = (ql5[]) hic.V(i12, ql5VarArr3);
        this.L = ql5VarArr5;
        te9 r = js5.r(ql5VarArr5);
        AbstractList b5 = kze.b(r, new n41((byte) 8));
        this.x.getClass();
        this.N = new zs2(r, b5);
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
    public final ql5 g(String str, int i, ll5[] ll5VarArr, dr4[] dr4VarArr, dr4 dr4Var, List list, Map map, long j) {
        boolean z;
        ql5 ql5Var = new ql5(str, i, this.G, new nk5(this.a, this.b, ll5VarArr, dr4VarArr, this.c, this.d, this.w, list, this.F), map, this.r, j, dr4Var, this.e, this.f, this.h, this.n, this.E ? 1 : 0, null);
        boolean z2 = ql5Var.k0;
        long j2 = this.O;
        if (z2) {
            long j3 = ql5Var.l0;
            if (j3 != Long.MIN_VALUE && (j2 == Long.MIN_VALUE || j2 > j3)) {
                z = true;
                ql5Var.l0 = j2;
                if (ql5Var.T) {
                    for (pl5 pl5Var : ql5Var.M) {
                        pl5Var.K(j2);
                    }
                }
                if (z) {
                    ql5Var.k0 = false;
                    ql5Var.c.t(ql5Var);
                }
                return ql5Var;
            }
        }
        z = false;
        ql5Var.l0 = j2;
        if (ql5Var.T) {
        }
        if (z) {
        }
        return ql5Var;
    }

    @Override // ux6
    public final long h(long j, l4a l4aVar) {
        ql5[] ql5VarArr = this.L;
        int length = ql5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            ql5 ql5Var = ql5VarArr[i];
            if (ql5Var.R == 2) {
                nk5 nk5Var = ql5Var.d;
                ld3 ld3Var = nk5Var.g;
                int d = nk5Var.s.d();
                ll5[] ll5VarArr = nk5Var.e;
                al5 b = (d >= ll5VarArr.length || d == -1) ? null : ld3Var.b(ll5VarArr[nk5Var.s.m()].b(), true);
                if (b != null) {
                    js5 js5Var = b.r;
                    if (!js5Var.isEmpty()) {
                        long j2 = b.h - ld3Var.M;
                        long j3 = j - j2;
                        int d2 = hic.d(js5Var, Long.valueOf(j3), true);
                        long j4 = ((xk5) js5Var.get(d2)).e;
                        return l4aVar.a(j3, j4, (!b.c || d2 == js5Var.size() - 1) ? j4 : ((xk5) js5Var.get(d2 + 1)).e) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // ux6
    public final void j() {
        for (ql5 ql5Var : this.K) {
            ql5Var.C();
            if (ql5Var.k0 && !ql5Var.U) {
                throw g38.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // ux6
    public final long k(long j) {
        ql5[] ql5VarArr = this.L;
        if (ql5VarArr.length > 0) {
            boolean F = ql5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                ql5[] ql5VarArr2 = this.L;
                if (i >= ql5VarArr2.length) {
                    break;
                }
                ql5VarArr2[i].F(j, F);
                i++;
            }
            if (F) {
                this.w.a.clear();
            }
        }
        return j;
    }

    @Override // ux6
    public final void l(long j) {
        for (ql5 ql5Var : this.L) {
            if (ql5Var.T && !ql5Var.z()) {
                int length = ql5Var.M.length;
                for (int i = 0; i < length; i++) {
                    ql5Var.M[i].k(j, ql5Var.e0[i]);
                }
            }
        }
    }

    @Override // ux6
    public final long n() {
        return -9223372036854775807L;
    }

    @Override // ux6
    public final void o(tx6 tx6Var, long j) {
        String str;
        hd3 hd3Var;
        boolean z;
        Map map;
        ql5[] ql5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        js5 js5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.H = tx6Var;
        ld3 ld3Var = this.b;
        ld3Var.e.add(this);
        el5 el5Var = ld3Var.w;
        el5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        js5 c = ld3Var.c(0);
        c.getClass();
        js5 c2 = ld3Var.c(2);
        c2.getClass();
        js5 c3 = ld3Var.c(3);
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
            dr4 dr4Var = el5Var.j;
            List list2 = el5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                dr4 dr4Var2 = ((ll5) c.get(i6)).a.a;
                int i7 = dr4Var2.B;
                String str2 = dr4Var2.l;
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
            ll5[] ll5VarArr = new ll5[i3];
            dr4[] dr4VarArr = new dr4[i3];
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
                    ll5 ll5Var = (ll5) c.get(i11);
                    ll5VarArr[i10] = ll5Var;
                    dr4VarArr[i10] = ll5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = dr4VarArr[0].l;
            int v = hic.v(2, str3);
            int v2 = hic.v(1, str3);
            boolean z6 = (v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0;
            z = z4;
            ql5 g = g("main", (z5 || v2 <= 0) ? 0 : 1, ll5VarArr, dr4VarArr, dr4Var, list3, map3, j);
            arrayList3.add(g);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    dr4[] dr4VarArr2 = new dr4[i3];
                    int i12 = 0;
                    while (i12 < i3) {
                        dr4 dr4Var3 = dr4VarArr[i12];
                        dr4[] dr4VarArr3 = dr4VarArr;
                        String w = hic.w(2, dr4Var3.l);
                        String d = jk7.d(w);
                        cr4 cr4Var = new cr4();
                        cr4Var.a = dr4Var3.a;
                        cr4Var.b = dr4Var3.b;
                        cr4Var.c = js5.q(dr4Var3.c);
                        cr4Var.r = jk7.n(dr4Var3.s);
                        cr4Var.s = jk7.n(d);
                        cr4Var.k = w;
                        cr4Var.l = dr4Var3.m;
                        cr4Var.i = dr4Var3.i;
                        cr4Var.j = dr4Var3.j;
                        cr4Var.z = dr4Var3.A;
                        cr4Var.A = dr4Var3.B;
                        cr4Var.a(dr4Var3.F);
                        cr4Var.e = dr4Var3.e;
                        cr4Var.f = dr4Var3.f;
                        cr4Var.K = dr4Var3.L;
                        dr4VarArr2[i12] = new dr4(cr4Var);
                        i12++;
                        dr4VarArr = dr4VarArr3;
                        map3 = map3;
                    }
                    dr4[] dr4VarArr4 = dr4VarArr;
                    map = map3;
                    arrayList4.add(new r7c("main", dr4VarArr2));
                    if (v2 > 0 && (dr4Var != null || c2.isEmpty())) {
                        cr4 a = i(dr4VarArr4[0], dr4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new r7c("main:audio", new dr4(a)));
                    }
                    if (list3 != null) {
                        for (int i13 = 0; i13 < list3.size(); i13++) {
                            String k = dn9.k(i13, "main:cc:");
                            cr4 a2 = hd3Var2.e((dr4) list3.get(i13)).a();
                            a2.m = "main";
                            arrayList4.add(new r7c(k, new dr4(a2)));
                        }
                    }
                    hd3Var = hd3Var2;
                } else {
                    map = map3;
                    hd3Var = hd3Var2;
                    dr4[] dr4VarArr5 = new dr4[i3];
                    for (int i14 = 0; i14 < i3; i14++) {
                        dr4VarArr5[i14] = i(dr4VarArr[i14], dr4Var, true);
                    }
                    arrayList4.add(new r7c("main", dr4VarArr5));
                }
                cr4 cr4Var2 = new cr4();
                str = "ID3";
                cr4Var2.a = str;
                cr4Var2.s = jk7.n("application/id3");
                cr4Var2.m = "main";
                r7c r7cVar = new r7c("main:id3", new dr4(cr4Var2));
                arrayList4.add(r7cVar);
                g.D((r7c[]) arrayList4.toArray(new r7c[0]), arrayList4.indexOf(r7cVar));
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
            String str4 = ((ll5) c2.get(i15)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i16 = 0; i16 < c2.size(); i16++) {
                    if (str4.equals(((ll5) c2.get(i16)).a.c)) {
                        ll5 ll5Var2 = (ll5) c2.get(i16);
                        dr4 dr4Var4 = ll5Var2.a.a;
                        arrayList5.add(ll5Var2);
                        arrayList6.add(dr4Var4);
                        z7 &= hic.v(1, dr4Var4.l) == 1;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = hic.a;
                arrayList = arrayList5;
                i2 = i15;
                js5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                ql5 g2 = g(concat, 1, (ll5[]) arrayList5.toArray(new ll5[0]), (dr4[]) arrayList6.toArray(new dr4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(g2);
                if (z && z7) {
                    String concat2 = concat.concat(":id3");
                    cr4 cr4Var3 = new cr4();
                    cr4Var3.a = str;
                    cr4Var3.s = jk7.n("application/id3");
                    cr4Var3.m = concat;
                    g2.D(new r7c[]{new r7c(concat, (dr4[]) arrayList2.toArray(new dr4[0])), new r7c(concat2, new dr4(cr4Var3))}, 1);
                }
            } else {
                arrayList = arrayList5;
                i2 = i15;
                js5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            }
            i15 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = js5Var;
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
            String str6 = ((ll5) c3.get(i17)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i18 = 0; i18 < c3.size(); i18++) {
                    if (str6.equals(((ll5) c3.get(i18)).a.c)) {
                        ll5 ll5Var3 = (ll5) c3.get(i18);
                        arrayList7.add(ll5Var3);
                        arrayList8.add(ll5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                dr4[] dr4VarArr6 = (dr4[]) arrayList8.toArray(new dr4[0]);
                String str7 = hic.a;
                ll5[] ll5VarArr2 = (ll5[]) arrayList7.toArray(new ll5[0]);
                hs5 hs5Var = js5.b;
                i = i17;
                ql5 g3 = g(concat3, 3, ll5VarArr2, dr4VarArr6, null, te9.e, map4, j);
                arrayList3.add(g3);
                int length = dr4VarArr6.length;
                dr4[] dr4VarArr7 = new dr4[length];
                for (int i19 = 0; i19 < length; i19++) {
                    dr4VarArr7[i19] = hd3Var.e(dr4VarArr6[i19]);
                }
                g3.D(new r7c[]{new r7c(concat3, dr4VarArr7)}, new int[0]);
            } else {
                i = i17;
            }
            i17 = i + 1;
        }
        ql5[] ql5VarArr2 = (ql5[]) arrayList3.toArray(new ql5[0]);
        this.K = ql5VarArr2;
        this.I = ql5VarArr2.length;
        int i20 = 0;
        while (true) {
            int i21 = this.M;
            ql5VarArr = this.K;
            if (i20 >= i21) {
                break;
            }
            ql5VarArr[i20].d.m = true;
            i20++;
        }
        for (ql5 ql5Var : ql5VarArr) {
            if (!ql5Var.U) {
                we6 we6Var = new we6();
                we6Var.a = ql5Var.g0;
                ql5Var.r(new xe6(we6Var));
            }
        }
        this.L = this.K;
    }

    @Override // ux6
    public final s7c q() {
        s7c s7cVar = this.J;
        s7cVar.getClass();
        return s7cVar;
    }

    @Override // vda
    public final boolean r(xe6 xe6Var) {
        if (this.J != null) {
            return this.N.r(xe6Var);
        }
        for (ql5 ql5Var : this.K) {
            if (!ql5Var.U) {
                we6 we6Var = new we6();
                we6Var.a = ql5Var.g0;
                ql5Var.r(new xe6(we6Var));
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

    @Override // ux6
    public final void d() {
    }
}
