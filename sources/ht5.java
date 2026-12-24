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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ht5 implements j77, zt5 {
    public final boolean H;
    public final jx8 I;
    public final lo4 J = new lo4((Object) this, (byte) 10);
    public i77 K;
    public int L;
    public smc M;
    public gu5[] N;
    public gu5[] O;
    public int P;
    public cw2 Q;
    public long R;
    public final dh3 a;
    public final hh3 b;
    public final qb5 c;
    public final snc d;
    public final ly3 e;
    public final iy3 f;
    public final sye h;
    public final lr n;
    public final b73 r;
    public final IdentityHashMap s;
    public final eg9 w;
    public final ho2 x;
    public final boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public ht5(dh3 dh3Var, hh3 hh3Var, qb5 qb5Var, snc sncVar, ly3 ly3Var, iy3 iy3Var, sye syeVar, lr lrVar, b73 b73Var, ho2 ho2Var, boolean z, int i, jx8 jx8Var) {
        this.a = dh3Var;
        this.b = hh3Var;
        this.c = qb5Var;
        this.d = sncVar;
        this.e = ly3Var;
        this.f = iy3Var;
        this.h = syeVar;
        this.n = lrVar;
        this.r = b73Var;
        this.x = ho2Var;
        this.y = z;
        this.H = i;
        this.I = jx8Var;
        ho2Var.getClass();
        bw4 bw4Var = b16.b;
        zq9 zq9Var = zq9.e;
        this.Q = new cw2(zq9Var, zq9Var);
        this.s = new IdentityHashMap();
        this.w = new eg9((byte) 22);
        this.N = new gu5[0];
        this.O = new gu5[0];
        this.R = Long.MIN_VALUE;
    }

    public static ix4 j(ix4 ix4Var, ix4 ix4Var2, boolean z) {
        qt7 qt7Var;
        int i;
        String str;
        String str2;
        b16 b16Var;
        int i2;
        int i3;
        String str3;
        int i4;
        bw4 bw4Var = b16.b;
        zq9 zq9Var = zq9.e;
        int i5 = -1;
        if (ix4Var2 != null) {
            str2 = ix4Var2.l;
            qt7Var = ix4Var2.m;
            i2 = ix4Var2.N;
            i = ix4Var2.e;
            i3 = ix4Var2.f;
            str = ix4Var2.d;
            str3 = ix4Var2.b;
            b16Var = ix4Var2.c;
        } else {
            String y = ayc.y(1, ix4Var.l);
            qt7Var = ix4Var.m;
            if (z) {
                i2 = ix4Var.N;
                i = ix4Var.e;
                i3 = ix4Var.f;
                str = ix4Var.d;
                str3 = ix4Var.b;
                str2 = y;
                b16Var = ix4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = y;
                b16Var = zq9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = zt7.d(str2);
        if (z) {
            int i6 = ix4Var.i;
            i5 = ix4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        hx4 hx4Var = new hx4();
        hx4Var.a = ix4Var.a;
        hx4Var.b = str3;
        hx4Var.c = b16.q(b16Var);
        hx4Var.r = zt7.n(ix4Var.s);
        hx4Var.s = zt7.n(d);
        hx4Var.k = str2;
        hx4Var.l = qt7Var;
        hx4Var.i = i4;
        hx4Var.j = i5;
        hx4Var.M = i2;
        hx4Var.e = i;
        hx4Var.f = i3;
        hx4Var.d = str;
        return new ix4(hx4Var);
    }

    @Override // zt5
    public final void a() {
        for (gu5 gu5Var : this.N) {
            bb7 bb7Var = gu5Var.s;
            et5 et5Var = gu5Var.d;
            ArrayList arrayList = gu5Var.H;
            if (!arrayList.isEmpty()) {
                gt5 gt5Var = (gt5) xef.c(arrayList);
                int c = et5Var.c(gt5Var);
                int i = gt5Var.I;
                if (c == 1) {
                    if (!gt5Var.g()) {
                        alf.q(i != -1);
                        qt5 b = et5Var.g.b(gt5Var.y, false);
                        b.getClass();
                        b16 b16Var = b.r;
                        int i2 = (int) (gt5Var.s - b.k);
                        gt5Var.e0 = i2 < 0 ? 0L : ((lt5) (i2 < b16Var.size() ? ((nt5) b16Var.get(i2)).y : b.s).get(i)).c;
                    }
                } else if (c == 0) {
                    gu5Var.L.post(new ef5(gu5Var, gt5Var, (byte) 14));
                } else if (c == 2 && !gu5Var.n0 && bb7Var.d0()) {
                    bb7Var.p();
                }
            }
        }
        this.K.R(this);
    }

    @Override // j77
    public final long b(long j) {
        this.R = j;
        for (gu5 gu5Var : this.N) {
            gu5Var.I(j);
        }
        return j;
    }

    @Override // zt5
    public final boolean c(Uri uri, re reVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        pn6 pn6Var;
        int u;
        gu5[] gu5VarArr = this.N;
        int length = gu5VarArr.length;
        int i2 = 0;
        boolean z4 = false;
        while (i2 < length) {
            gu5 gu5Var = gu5VarArr[i2];
            et5 et5Var = gu5Var.d;
            bu5[] bu5VarArr = et5Var.e;
            HashMap hashMap = et5Var.g.d;
            int length2 = bu5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                bu5 bu5Var = bu5VarArr[i3];
                gh3 gh3Var = (gh3) hashMap.get(uri);
                if (bu5Var.equals(gh3Var != null ? gh3Var.a : null)) {
                    if (z) {
                        pn6Var = null;
                    } else {
                        on6 a = et5Var.a(uri);
                        gu5Var.r.getClass();
                        pn6Var = sye.d(a, reVar);
                    }
                    et5Var.p = uri;
                    if (pn6Var != null) {
                        byte b = pn6Var.a;
                        ft5 ft5Var = et5Var.h;
                        if (ft5Var == null || !ft5Var.k) {
                            ft5Var = null;
                        }
                        i = i2;
                        boolean z5 = false;
                        long j = pn6Var.b;
                        if (b == 1) {
                            z2 = false;
                            if (ft5Var != null) {
                                et5Var.s.f();
                                z3 = ft5Var.a(j);
                            } else {
                                gh3 gh3Var2 = (gh3) hashMap.get(uri);
                                if (gh3Var2 != null) {
                                    z3 = gh3Var2.a(j, uri, null);
                                }
                            }
                        } else {
                            if (b != 2) {
                                w5c.h(dg9.m(b, "Invalid fallback selection type: "));
                                return false;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= bu5VarArr.length) {
                                    z2 = z5;
                                    i4 = -1;
                                    break;
                                }
                                bu5 bu5Var2 = bu5VarArr[i4];
                                z2 = z5;
                                gh3 gh3Var3 = (gh3) hashMap.get(uri);
                                if (bu5Var2.equals(gh3Var3 != null ? gh3Var3.a : null)) {
                                    break;
                                }
                                i4++;
                                z5 = z2;
                            }
                            if (i4 != -1 && (u = et5Var.s.u(i4)) != -1 && et5Var.s.p(u, j)) {
                                gh3 gh3Var4 = (gh3) hashMap.get(uri);
                                if (gh3Var4 != null ? gh3Var4.a(j, uri, null) : z2) {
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
        this.K.R(this);
        return z4;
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
    @Override // j77
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long d(ne4[] ne4VarArr, boolean[] zArr, cba[] cbaVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        cba[] cbaVarArr2;
        int[] iArr;
        boolean z;
        ?? r9;
        et5 et5Var;
        int i;
        int i2;
        cba[] cbaVarArr3;
        int i3;
        int[] iArr2;
        gu5[] gu5VarArr;
        gu5 gu5Var;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        ?? r10;
        int i7;
        ne4[] ne4VarArr2;
        int[] iArr3 = new int[ne4VarArr.length];
        int[] iArr4 = new int[ne4VarArr.length];
        int i8 = 0;
        while (true) {
            int length = ne4VarArr.length;
            identityHashMap = this.s;
            if (i8 >= length) {
                break;
            }
            cba cbaVar = cbaVarArr[i8];
            iArr3[i8] = cbaVar == null ? -1 : ((Integer) identityHashMap.get(cbaVar)).intValue();
            iArr4[i8] = -1;
            ne4 ne4Var = ne4VarArr[i8];
            if (ne4Var != null) {
                rmc c = ne4Var.c();
                int i9 = 0;
                while (true) {
                    gu5[] gu5VarArr2 = this.N;
                    if (i9 < gu5VarArr2.length) {
                        gu5 gu5Var2 = gu5VarArr2[i9];
                        gu5Var2.g();
                        if (gu5Var2.c0.b(c) != -1) {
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
        int length2 = ne4VarArr.length;
        cba[] cbaVarArr4 = new cba[length2];
        int length3 = ne4VarArr.length;
        cba[] cbaVarArr5 = new cba[length3];
        int length4 = ne4VarArr.length;
        ne4[] ne4VarArr3 = new ne4[length4];
        boolean z5 = false;
        gu5[] gu5VarArr3 = new gu5[this.N.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        while (i11 < this.N.length) {
            int i13 = length2;
            ?? r7 = z5;
            while (true) {
                cbaVarArr2 = cbaVarArr4;
                if (r7 >= ne4VarArr.length) {
                    break;
                }
                cbaVarArr5[r7] = iArr3[r7] == i11 ? cbaVarArr[r7] : null;
                ne4VarArr3[r7] = iArr4[r7] == i11 ? ne4VarArr[r7] : null;
                cbaVarArr4 = cbaVarArr2;
                r7++;
            }
            gu5 gu5Var3 = this.N[i11];
            bb7 bb7Var = gu5Var3.s;
            int i14 = i11;
            et5 et5Var2 = gu5Var3.d;
            bu5[] bu5VarArr = et5Var2.e;
            hh3 hh3Var = et5Var2.g;
            ArrayList arrayList = gu5Var3.H;
            gu5Var3.g();
            int i15 = gu5Var3.Y;
            ?? r29 = cbaVarArr5;
            ?? r72 = z5;
            while (r72 < length4) {
                cu5 cu5Var = (cu5) r29[r72];
                if (cu5Var == null || (ne4VarArr3[r72] != null && zArr[r72])) {
                    i7 = r72;
                    ne4VarArr2 = ne4VarArr3;
                } else {
                    i7 = r72;
                    gu5Var3.Y--;
                    ne4VarArr2 = ne4VarArr3;
                    if (cu5Var.c != -1) {
                        gu5 gu5Var4 = cu5Var.b;
                        int i16 = cu5Var.a;
                        gu5Var4.g();
                        gu5Var4.e0.getClass();
                        int i17 = gu5Var4.e0[i16];
                        if (i17 >= 0) {
                            alf.q(gu5Var4.h0[i17]);
                            gu5Var4.h0[i17] = z5;
                        }
                        cu5Var.c = -1;
                    }
                    r29[i7] = 0;
                }
                ne4VarArr3 = ne4VarArr2;
                r72 = i7 + 1;
            }
            ne4[] ne4VarArr4 = ne4VarArr3;
            boolean z7 = true;
            if (!z6) {
                if (!gu5Var3.m0) {
                    iArr = iArr3;
                } else if (i15 != 0) {
                    iArr = iArr3;
                }
                z = z5;
                ne4 ne4Var2 = et5Var2.s;
                boolean z8 = z;
                ne4 ne4Var3 = ne4Var2;
                r9 = z5;
                while (r9 < length4) {
                    int i18 = r9;
                    ne4 ne4Var4 = ne4VarArr4[i18];
                    int i19 = length4;
                    if (ne4Var4 != null) {
                        boolean z9 = z8;
                        int b = gu5Var3.c0.b(ne4Var4.c());
                        if (b == gu5Var3.f0) {
                            Uri b2 = bu5VarArr[et5Var2.s.m()].b();
                            gh3 gh3Var = (gh3) hh3Var.d.get(b2);
                            if (gh3Var != null) {
                                HashMap hashMap = gh3Var.b;
                                alf.q(hashMap.containsKey(b2));
                                fh3 fh3Var = (fh3) hashMap.get(b2);
                                fh3Var.getClass();
                                fh3Var.x = z5;
                            }
                            et5Var2.s = ne4Var4;
                            ne4Var3 = ne4Var4;
                        }
                        if (r29[i18] == 0) {
                            gu5Var3.Y++;
                            cu5 cu5Var2 = new cu5(gu5Var3, b);
                            r29[i18] = cu5Var2;
                            zArr2[i18] = z7;
                            if (gu5Var3.e0 != null) {
                                cu5Var2.b();
                                int i20 = gu5Var3.e0[b];
                                if (!z9 && i20 >= 0) {
                                    fu5 fu5Var = gu5Var3.P[i20];
                                    z8 = (fu5Var.v() == 0 || fu5Var.J(j, z7)) ? false : true;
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
                if (gu5Var3.Y != 0) {
                    Uri b3 = bu5VarArr[et5Var2.s.m()].b();
                    gh3 gh3Var2 = (gh3) hh3Var.d.get(b3);
                    if (gh3Var2 != null) {
                        HashMap hashMap2 = gh3Var2.b;
                        alf.q(hashMap2.containsKey(b3));
                        fh3 fh3Var2 = (fh3) hashMap2.get(b3);
                        fh3Var2.getClass();
                        fh3Var2.x = false;
                    }
                    et5Var2.o = null;
                    gu5Var3.a0 = null;
                    gu5Var3.l0 = true;
                    arrayList.clear();
                    if (bb7Var.d0()) {
                        if (gu5Var3.W) {
                            for (fu5 fu5Var2 : gu5Var3.P) {
                                fu5Var2.l();
                            }
                        }
                        bb7Var.p();
                    } else {
                        gu5Var3.G();
                    }
                    et5Var = et5Var2;
                    i4 = i10;
                    i2 = i13;
                    cbaVarArr3 = cbaVarArr2;
                    i3 = i14;
                    z2 = z10;
                    iArr2 = iArr4;
                    gu5VarArr = gu5VarArr3;
                    gu5Var = gu5Var3;
                } else {
                    boolean z11 = true;
                    if (arrayList.isEmpty() || Objects.equals(ne4Var3, ne4Var2)) {
                        et5Var = et5Var2;
                        i = i10;
                        i2 = i13;
                        cbaVarArr3 = cbaVarArr2;
                        i3 = i14;
                        iArr2 = iArr4;
                        gu5VarArr = gu5VarArr3;
                        gu5Var = gu5Var3;
                    } else {
                        if (gu5Var3.m0) {
                            et5Var = et5Var2;
                            i = i10;
                            i2 = i13;
                            cbaVarArr3 = cbaVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            gu5VarArr = gu5VarArr3;
                            gu5Var = gu5Var3;
                        } else {
                            long j2 = j < 0 ? -j : 0L;
                            gt5 z12 = gu5Var3.z();
                            long j3 = j2;
                            h07[] b4 = et5Var2.b(z12, j);
                            et5Var = et5Var2;
                            List list = gu5Var3.I;
                            i = i10;
                            i2 = i13;
                            cbaVarArr3 = cbaVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            gu5VarArr = gu5VarArr3;
                            gu5Var = gu5Var3;
                            ne4 ne4Var5 = ne4Var3;
                            ne4Var5.b(j, j3, -9223372036854775807L, list, b4);
                            z11 = true;
                        }
                        gu5Var.l0 = z11;
                        z3 = z11;
                        z2 = z3;
                        if (z2) {
                            i4 = i;
                        } else {
                            gu5Var.H(j, z3);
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
                ArrayList arrayList2 = gu5Var.M;
                arrayList2.clear();
                for (i5 = 0; i5 < i4; i5++) {
                    ?? r8 = r29[i5];
                    if (r8 != 0) {
                        arrayList2.add((cu5) r8);
                    }
                }
                gu5Var.m0 = true;
                i6 = 0;
                z4 = false;
                while (i6 < ne4VarArr.length) {
                    ?? r82 = r29[i6];
                    int i23 = i3;
                    if (iArr2[i6] == i23) {
                        r82.getClass();
                        r10 = cbaVarArr3;
                        r10[i6] = r82;
                        identityHashMap.put(r82, Integer.valueOf(i23));
                        z4 = true;
                    } else {
                        r10 = cbaVarArr3;
                        if (iArr[i6] == i23) {
                            alf.q(r82 == 0);
                        }
                    }
                    i6++;
                    cbaVarArr3 = r10;
                    i3 = i23;
                }
                cba[] cbaVarArr6 = cbaVarArr3;
                int i24 = i3;
                if (!z4) {
                    int i25 = i12;
                    gu5VarArr[i25] = gu5Var;
                    i12 = i25 + 1;
                    if (i25 == 0) {
                        et5Var.m = true;
                        if (!z2) {
                            gu5[] gu5VarArr4 = this.O;
                            if (gu5VarArr4.length != 0 && gu5Var == gu5VarArr4[0]) {
                            }
                        }
                        ((SparseArray) this.w.b).clear();
                        z6 = true;
                    } else {
                        et5Var.m = i24 < this.P;
                    }
                }
                i11 = i24 + 1;
                iArr4 = iArr2;
                iArr3 = iArr;
                gu5VarArr3 = gu5VarArr;
                cbaVarArr5 = r29;
                ne4VarArr3 = ne4VarArr4;
                length2 = i2;
                z5 = false;
                i10 = i4;
                cbaVarArr4 = cbaVarArr6;
                length4 = i21;
            }
            iArr = iArr3;
            z = true;
            ne4 ne4Var22 = et5Var2.s;
            boolean z82 = z;
            ne4 ne4Var32 = ne4Var22;
            r9 = z5;
            while (r9 < length4) {
            }
            int i212 = length4;
            boolean z102 = z82;
            if (gu5Var3.Y != 0) {
            }
            ArrayList arrayList22 = gu5Var.M;
            arrayList22.clear();
            while (i5 < i4) {
            }
            gu5Var.m0 = true;
            i6 = 0;
            z4 = false;
            while (i6 < ne4VarArr.length) {
            }
            cba[] cbaVarArr62 = cbaVarArr3;
            int i242 = i3;
            if (!z4) {
            }
            i11 = i242 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            gu5VarArr3 = gu5VarArr;
            cbaVarArr5 = r29;
            ne4VarArr3 = ne4VarArr4;
            length2 = i2;
            z5 = false;
            i10 = i4;
            cbaVarArr4 = cbaVarArr62;
            length4 = i212;
        }
        boolean z13 = z5;
        System.arraycopy(cbaVarArr4, z13 ? 1 : 0, cbaVarArr, z13 ? 1 : 0, length2);
        gu5[] gu5VarArr5 = (gu5[]) ayc.Z(i12, gu5VarArr3);
        this.O = gu5VarArr5;
        zq9 r = b16.r(gu5VarArr5);
        AbstractList b5 = chf.b(r, new p61((byte) 8));
        this.x.getClass();
        this.Q = new cw2(r, b5);
        return j;
    }

    @Override // zqa
    public final boolean f() {
        return this.Q.f();
    }

    public final gu5 g(String str, int i, bu5[] bu5VarArr, ix4[] ix4VarArr, ix4 ix4Var, List list, Map map, long j) {
        gu5 gu5Var = new gu5(str, i, this.J, new et5(this.a, this.b, bu5VarArr, ix4VarArr, this.c, this.d, this.w, list, this.I), map, this.r, j, ix4Var, this.e, this.f, this.h, this.n, this.H ? 1 : 0, null);
        gu5Var.I(this.R);
        return gu5Var;
    }

    @Override // zqa
    public final long h() {
        return this.Q.h();
    }

    @Override // j77
    public final long i(long j, jha jhaVar) {
        gu5[] gu5VarArr = this.O;
        int length = gu5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            gu5 gu5Var = gu5VarArr[i];
            if (gu5Var.U == 2) {
                et5 et5Var = gu5Var.d;
                hh3 hh3Var = et5Var.g;
                int d = et5Var.s.d();
                bu5[] bu5VarArr = et5Var.e;
                qt5 b = (d >= bu5VarArr.length || d == -1) ? null : hh3Var.b(bu5VarArr[et5Var.s.m()].b(), true);
                if (b != null) {
                    b16 b16Var = b.r;
                    if (!b16Var.isEmpty()) {
                        long j2 = b.h - hh3Var.P;
                        long j3 = j - j2;
                        int d2 = ayc.d(b16Var, Long.valueOf(j3), true);
                        long j4 = ((nt5) b16Var.get(d2)).e;
                        return jhaVar.a(j3, j4, (!b.c || d2 == b16Var.size() - 1) ? j4 : ((nt5) b16Var.get(d2 + 1)).e) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // j77
    public final void k() {
        for (gu5 gu5Var : this.N) {
            gu5Var.D();
            if (gu5Var.n0 && !gu5Var.X) {
                throw bf8.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // j77
    public final long m(long j) {
        gu5[] gu5VarArr = this.O;
        if (gu5VarArr.length > 0) {
            boolean H = gu5VarArr[0].H(j, false);
            int i = 1;
            while (true) {
                gu5[] gu5VarArr2 = this.O;
                if (i >= gu5VarArr2.length) {
                    break;
                }
                gu5VarArr2[i].H(j, H);
                i++;
            }
            if (H) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override // j77
    public final void n(long j) {
        for (gu5 gu5Var : this.O) {
            if (gu5Var.W && !gu5Var.B()) {
                int length = gu5Var.P.length;
                for (int i = 0; i < length; i++) {
                    gu5Var.P[i].k(j, gu5Var.h0[i]);
                }
            }
        }
    }

    @Override // j77
    public final long p() {
        return -9223372036854775807L;
    }

    @Override // j77
    public final void q(i77 i77Var, long j) {
        String str;
        dh3 dh3Var;
        boolean z;
        Map map;
        gu5[] gu5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        b16 b16Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.K = i77Var;
        hh3 hh3Var = this.b;
        hh3Var.e.add(this);
        ut5 ut5Var = hh3Var.w;
        ut5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        b16 c = hh3Var.c(0);
        c.getClass();
        b16 c2 = hh3Var.c(2);
        c2.getClass();
        b16 c3 = hh3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.L = 0;
        ArrayList arrayList3 = new ArrayList();
        dh3 dh3Var2 = this.a;
        boolean z4 = this.y;
        if (isEmpty) {
            str = "ID3";
            dh3Var = dh3Var2;
            z = z4;
            map = map3;
        } else {
            ix4 ix4Var = ut5Var.j;
            List list2 = ut5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                ix4 ix4Var2 = ((bu5) c.get(i6)).a.a;
                int i7 = ix4Var2.B;
                String str2 = ix4Var2.l;
                if (i7 > 0 || ayc.y(2, str2) != null) {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                } else if (ayc.y(1, str2) != null) {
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
            bu5[] bu5VarArr = new bu5[i3];
            ix4[] ix4VarArr = new ix4[i3];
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
                    bu5 bu5Var = (bu5) c.get(i11);
                    bu5VarArr[i10] = bu5Var;
                    ix4VarArr[i10] = bu5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = ix4VarArr[0].l;
            int x = ayc.x(2, str3);
            int x2 = ayc.x(1, str3);
            boolean z6 = (x2 == 1 || (x2 == 0 && c2.isEmpty())) && x <= 1 && x2 + x > 0;
            z = z4;
            gu5 g = g("main", (z5 || x2 <= 0) ? 0 : 1, bu5VarArr, ix4VarArr, ix4Var, list3, map3, j);
            arrayList3.add(g);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (x > 0) {
                    ix4[] ix4VarArr2 = new ix4[i3];
                    int i12 = 0;
                    while (i12 < i3) {
                        ix4 ix4Var3 = ix4VarArr[i12];
                        ix4[] ix4VarArr3 = ix4VarArr;
                        String y = ayc.y(2, ix4Var3.l);
                        String d = zt7.d(y);
                        hx4 hx4Var = new hx4();
                        hx4Var.a = ix4Var3.a;
                        hx4Var.b = ix4Var3.b;
                        hx4Var.c = b16.q(ix4Var3.c);
                        hx4Var.r = zt7.n(ix4Var3.s);
                        hx4Var.s = zt7.n(d);
                        hx4Var.k = y;
                        hx4Var.l = ix4Var3.m;
                        hx4Var.i = ix4Var3.i;
                        hx4Var.j = ix4Var3.j;
                        hx4Var.z = ix4Var3.A;
                        hx4Var.A = ix4Var3.B;
                        hx4Var.a(ix4Var3.F);
                        hx4Var.e = ix4Var3.e;
                        hx4Var.f = ix4Var3.f;
                        hx4Var.K = ix4Var3.L;
                        ix4VarArr2[i12] = new ix4(hx4Var);
                        i12++;
                        ix4VarArr = ix4VarArr3;
                        map3 = map3;
                    }
                    ix4[] ix4VarArr4 = ix4VarArr;
                    map = map3;
                    arrayList4.add(new rmc("main", ix4VarArr2));
                    if (x2 > 0 && (ix4Var != null || c2.isEmpty())) {
                        hx4 a = j(ix4VarArr4[0], ix4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new rmc("main:audio", new ix4(a)));
                    }
                    if (list3 != null) {
                        for (int i13 = 0; i13 < list3.size(); i13++) {
                            String m = dg9.m(i13, "main:cc:");
                            hx4 a2 = dh3Var2.e((ix4) list3.get(i13)).a();
                            a2.m = "main";
                            arrayList4.add(new rmc(m, new ix4(a2)));
                        }
                    }
                    dh3Var = dh3Var2;
                } else {
                    map = map3;
                    dh3Var = dh3Var2;
                    ix4[] ix4VarArr5 = new ix4[i3];
                    for (int i14 = 0; i14 < i3; i14++) {
                        ix4VarArr5[i14] = j(ix4VarArr[i14], ix4Var, true);
                    }
                    arrayList4.add(new rmc("main", ix4VarArr5));
                }
                hx4 hx4Var2 = new hx4();
                str = "ID3";
                hx4Var2.a = str;
                hx4Var2.s = zt7.n("application/id3");
                hx4Var2.m = "main";
                rmc rmcVar = new rmc("main:id3", new ix4(hx4Var2));
                arrayList4.add(rmcVar);
                g.E((rmc[]) arrayList4.toArray(new rmc[0]), arrayList4.indexOf(rmcVar));
            } else {
                map = map3;
                str = "ID3";
                dh3Var = dh3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i15 = 0;
        while (i15 < c2.size()) {
            String str4 = ((bu5) c2.get(i15)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i16 = 0; i16 < c2.size(); i16++) {
                    if (str4.equals(((bu5) c2.get(i16)).a.c)) {
                        bu5 bu5Var2 = (bu5) c2.get(i16);
                        ix4 ix4Var4 = bu5Var2.a.a;
                        arrayList5.add(bu5Var2);
                        arrayList6.add(ix4Var4);
                        z7 &= ayc.x(1, ix4Var4.l) == 1;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = ayc.a;
                arrayList = arrayList5;
                i2 = i15;
                b16Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                gu5 g2 = g(concat, 1, (bu5[]) arrayList5.toArray(new bu5[0]), (ix4[]) arrayList6.toArray(new ix4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(g2);
                if (z && z7) {
                    String concat2 = concat.concat(":id3");
                    hx4 hx4Var3 = new hx4();
                    hx4Var3.a = str;
                    hx4Var3.s = zt7.n("application/id3");
                    hx4Var3.m = concat;
                    g2.E(new rmc[]{new rmc(concat, (ix4[]) arrayList2.toArray(new ix4[0])), new rmc(concat2, new ix4(hx4Var3))}, 1);
                }
            } else {
                arrayList = arrayList5;
                i2 = i15;
                b16Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            }
            i15 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = b16Var;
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
            String str6 = ((bu5) c3.get(i17)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i18 = 0; i18 < c3.size(); i18++) {
                    if (str6.equals(((bu5) c3.get(i18)).a.c)) {
                        bu5 bu5Var3 = (bu5) c3.get(i18);
                        arrayList7.add(bu5Var3);
                        arrayList8.add(bu5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                ix4[] ix4VarArr6 = (ix4[]) arrayList8.toArray(new ix4[0]);
                String str7 = ayc.a;
                bu5[] bu5VarArr2 = (bu5[]) arrayList7.toArray(new bu5[0]);
                bw4 bw4Var = b16.b;
                i = i17;
                gu5 g3 = g(concat3, 3, bu5VarArr2, ix4VarArr6, null, zq9.e, map4, j);
                arrayList3.add(g3);
                int length = ix4VarArr6.length;
                ix4[] ix4VarArr7 = new ix4[length];
                for (int i19 = 0; i19 < length; i19++) {
                    ix4VarArr7[i19] = dh3Var.e(ix4VarArr6[i19]);
                }
                g3.E(new rmc[]{new rmc(concat3, ix4VarArr7)}, new int[0]);
            } else {
                i = i17;
            }
            i17 = i + 1;
        }
        gu5[] gu5VarArr2 = (gu5[]) arrayList3.toArray(new gu5[0]);
        this.N = gu5VarArr2;
        this.L = gu5VarArr2.length;
        int i20 = 0;
        while (true) {
            int i21 = this.P;
            gu5VarArr = this.N;
            if (i20 >= i21) {
                break;
            }
            gu5VarArr[i20].d.m = true;
            i20++;
        }
        for (gu5 gu5Var : gu5VarArr) {
            if (!gu5Var.X) {
                eo6 eo6Var = new eo6();
                eo6Var.a = gu5Var.j0;
                gu5Var.t(new fo6(eo6Var));
            }
        }
        this.O = this.N;
    }

    @Override // j77
    public final smc s() {
        smc smcVar = this.M;
        smcVar.getClass();
        return smcVar;
    }

    @Override // zqa
    public final boolean t(fo6 fo6Var) {
        if (this.M != null) {
            return this.Q.t(fo6Var);
        }
        for (gu5 gu5Var : this.N) {
            if (!gu5Var.X) {
                eo6 eo6Var = new eo6();
                eo6Var.a = gu5Var.j0;
                gu5Var.t(new fo6(eo6Var));
            }
        }
        return false;
    }

    @Override // zqa
    public final long v() {
        return this.Q.v();
    }

    @Override // zqa
    public final void w(long j) {
        this.Q.w(j);
    }

    @Override // j77
    public final void e() {
    }
}
