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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fl5 implements ly6, xl5 {
    public final boolean E;
    public final cn8 F;
    public final kt4 G = new kt4((Object) this, (byte) 5);
    public ky6 H;
    public int I;
    public m9c J;
    public em5[] K;
    public em5[] L;
    public int M;
    public et2 N;
    public final long O;
    public final nd3 a;
    public final rd3 b;
    public final bu9 c;
    public final nac d;
    public final wt3 e;
    public final tt3 f;
    public final lff h;
    public final cq n;
    public final f27 r;
    public final IdentityHashMap s;
    public final mx4 w;
    public final ol7 x;
    public final boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public fl5(nd3 nd3Var, rd3 rd3Var, bu9 bu9Var, nac nacVar, wt3 wt3Var, tt3 tt3Var, lff lffVar, cq cqVar, f27 f27Var, ol7 ol7Var, boolean z, int i, cn8 cn8Var) {
        this.a = nd3Var;
        this.b = rd3Var;
        this.c = bu9Var;
        this.d = nacVar;
        this.e = wt3Var;
        this.f = tt3Var;
        this.h = lffVar;
        this.n = cqVar;
        this.r = f27Var;
        this.x = ol7Var;
        this.y = z;
        this.E = i;
        this.F = cn8Var;
        ol7Var.getClass();
        ws5 ws5Var = ys5.b;
        ig9 ig9Var = ig9.e;
        this.N = new et2(ig9Var, ig9Var);
        this.s = new IdentityHashMap();
        this.w = new mx4((byte) 1);
        this.K = new em5[0];
        this.L = new em5[0];
        this.O = Long.MIN_VALUE;
    }

    public static or4 i(or4 or4Var, or4 or4Var2, boolean z) {
        rk7 rk7Var;
        int i;
        String str;
        String str2;
        ys5 ys5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        ws5 ws5Var = ys5.b;
        ig9 ig9Var = ig9.e;
        int i5 = -1;
        if (or4Var2 != null) {
            str2 = or4Var2.l;
            rk7Var = or4Var2.m;
            i2 = or4Var2.N;
            i = or4Var2.e;
            i3 = or4Var2.f;
            str = or4Var2.d;
            str3 = or4Var2.b;
            ys5Var = or4Var2.c;
        } else {
            String w = dkc.w(1, or4Var.l);
            rk7Var = or4Var.m;
            if (z) {
                i2 = or4Var.N;
                i = or4Var.e;
                i3 = or4Var.f;
                str = or4Var.d;
                str3 = or4Var.b;
                str2 = w;
                ys5Var = or4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                ys5Var = ig9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = al7.d(str2);
        if (z) {
            int i6 = or4Var.i;
            i5 = or4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        nr4 nr4Var = new nr4();
        nr4Var.a = or4Var.a;
        nr4Var.b = str3;
        nr4Var.c = ys5.q(ys5Var);
        nr4Var.r = al7.n(or4Var.s);
        nr4Var.s = al7.n(d);
        nr4Var.k = str2;
        nr4Var.l = rk7Var;
        nr4Var.i = i4;
        nr4Var.j = i5;
        nr4Var.M = i2;
        nr4Var.e = i;
        nr4Var.f = i3;
        nr4Var.d = str;
        return new or4(nr4Var);
    }

    @Override // xl5
    public final void a() {
        for (em5 em5Var : this.K) {
            f27 f27Var = em5Var.s;
            cl5 cl5Var = em5Var.d;
            ArrayList arrayList = em5Var.E;
            if (!arrayList.isEmpty()) {
                el5 el5Var = (el5) sye.b(arrayList);
                int c = cl5Var.c(el5Var);
                int i = el5Var.F;
                if (c == 1) {
                    if (!el5Var.h()) {
                        u4f.p(i != -1);
                        ol5 b = cl5Var.g.b(el5Var.y, false);
                        b.getClass();
                        ys5 ys5Var = b.r;
                        int i2 = (int) (el5Var.s - b.k);
                        el5Var.b0 = i2 < 0 ? 0L : ((jl5) (i2 < ys5Var.size() ? ((ll5) ys5Var.get(i2)).y : b.s).get(i)).c;
                    }
                } else if (c == 0) {
                    em5Var.I.post(new uh5(em5Var, el5Var, (byte) 3));
                } else if (c == 2 && !em5Var.k0 && f27Var.Z()) {
                    f27Var.t();
                }
            }
        }
        this.H.q(this);
    }

    @Override // xl5
    public final boolean b(Uri uri, rd rdVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        xe6 xe6Var;
        int u;
        em5[] em5VarArr = this.K;
        int length = em5VarArr.length;
        int i2 = 0;
        boolean z4 = false;
        while (i2 < length) {
            em5 em5Var = em5VarArr[i2];
            cl5 cl5Var = em5Var.d;
            zl5[] zl5VarArr = cl5Var.e;
            HashMap hashMap = cl5Var.g.d;
            int length2 = zl5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                zl5 zl5Var = zl5VarArr[i3];
                qd3 qd3Var = (qd3) hashMap.get(uri);
                if (zl5Var.equals(qd3Var != null ? qd3Var.a : null)) {
                    if (z) {
                        xe6Var = null;
                    } else {
                        we6 a = cl5Var.a(uri);
                        em5Var.r.getClass();
                        xe6Var = lff.t3(a, rdVar);
                    }
                    cl5Var.p = uri;
                    if (xe6Var != null) {
                        byte b = xe6Var.a;
                        dl5 dl5Var = cl5Var.h;
                        if (dl5Var == null || !dl5Var.k) {
                            dl5Var = null;
                        }
                        i = i2;
                        boolean z5 = false;
                        long j = xe6Var.b;
                        if (b == 1) {
                            z2 = false;
                            if (dl5Var != null) {
                                cl5Var.s.f();
                                z3 = dl5Var.a(j);
                            } else {
                                qd3 qd3Var2 = (qd3) hashMap.get(uri);
                                if (qd3Var2 != null) {
                                    z3 = qd3Var2.a(j, uri, null);
                                }
                            }
                        } else {
                            if (b != 2) {
                                fpb.c(to9.k(b, "Invalid fallback selection type: "));
                                return false;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= zl5VarArr.length) {
                                    z2 = z5;
                                    i4 = -1;
                                    break;
                                }
                                zl5 zl5Var2 = zl5VarArr[i4];
                                z2 = z5;
                                qd3 qd3Var3 = (qd3) hashMap.get(uri);
                                if (zl5Var2.equals(qd3Var3 != null ? qd3Var3.a : null)) {
                                    break;
                                }
                                i4++;
                                z5 = z2;
                            }
                            if (i4 != -1 && (u = cl5Var.s.u(i4)) != -1 && cl5Var.s.p(u, j)) {
                                qd3 qd3Var4 = (qd3) hashMap.get(uri);
                                if (qd3Var4 != null ? qd3Var4.a(j, uri, null) : z2) {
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
        this.H.q(this);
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
    @Override // ly6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(j94[] j94VarArr, boolean[] zArr, c0a[] c0aVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        c0a[] c0aVarArr2;
        int[] iArr;
        boolean z;
        ?? r9;
        cl5 cl5Var;
        int i;
        int i2;
        c0a[] c0aVarArr3;
        int i3;
        int[] iArr2;
        em5[] em5VarArr;
        em5 em5Var;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        ?? r10;
        int i7;
        j94[] j94VarArr2;
        int[] iArr3 = new int[j94VarArr.length];
        int[] iArr4 = new int[j94VarArr.length];
        int i8 = 0;
        while (true) {
            int length = j94VarArr.length;
            identityHashMap = this.s;
            if (i8 >= length) {
                break;
            }
            c0a c0aVar = c0aVarArr[i8];
            iArr3[i8] = c0aVar == null ? -1 : ((Integer) identityHashMap.get(c0aVar)).intValue();
            iArr4[i8] = -1;
            j94 j94Var = j94VarArr[i8];
            if (j94Var != null) {
                l9c c = j94Var.c();
                int i9 = 0;
                while (true) {
                    em5[] em5VarArr2 = this.K;
                    if (i9 < em5VarArr2.length) {
                        em5 em5Var2 = em5VarArr2[i9];
                        em5Var2.f();
                        if (em5Var2.Z.b(c) != -1) {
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
        int length2 = j94VarArr.length;
        c0a[] c0aVarArr4 = new c0a[length2];
        int length3 = j94VarArr.length;
        c0a[] c0aVarArr5 = new c0a[length3];
        int length4 = j94VarArr.length;
        j94[] j94VarArr3 = new j94[length4];
        boolean z5 = false;
        em5[] em5VarArr3 = new em5[this.K.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        while (i11 < this.K.length) {
            int i13 = length2;
            ?? r7 = z5;
            while (true) {
                c0aVarArr2 = c0aVarArr4;
                if (r7 >= j94VarArr.length) {
                    break;
                }
                c0aVarArr5[r7] = iArr3[r7] == i11 ? c0aVarArr[r7] : null;
                j94VarArr3[r7] = iArr4[r7] == i11 ? j94VarArr[r7] : null;
                c0aVarArr4 = c0aVarArr2;
                r7++;
            }
            em5 em5Var3 = this.K[i11];
            f27 f27Var = em5Var3.s;
            int i14 = i11;
            cl5 cl5Var2 = em5Var3.d;
            zl5[] zl5VarArr = cl5Var2.e;
            rd3 rd3Var = cl5Var2.g;
            ArrayList arrayList = em5Var3.E;
            em5Var3.f();
            int i15 = em5Var3.V;
            ?? r29 = c0aVarArr5;
            ?? r72 = z5;
            while (r72 < length4) {
                am5 am5Var = (am5) r29[r72];
                if (am5Var == null || (j94VarArr3[r72] != null && zArr[r72])) {
                    i7 = r72;
                    j94VarArr2 = j94VarArr3;
                } else {
                    i7 = r72;
                    em5Var3.V--;
                    j94VarArr2 = j94VarArr3;
                    if (am5Var.c != -1) {
                        em5 em5Var4 = am5Var.b;
                        int i16 = am5Var.a;
                        em5Var4.f();
                        em5Var4.b0.getClass();
                        int i17 = em5Var4.b0[i16];
                        if (i17 >= 0) {
                            u4f.p(em5Var4.e0[i17]);
                            em5Var4.e0[i17] = z5;
                        }
                        am5Var.c = -1;
                    }
                    r29[i7] = 0;
                }
                j94VarArr3 = j94VarArr2;
                r72 = i7 + 1;
            }
            j94[] j94VarArr4 = j94VarArr3;
            boolean z7 = true;
            if (!z6) {
                if (!em5Var3.j0) {
                    iArr = iArr3;
                } else if (i15 != 0) {
                    iArr = iArr3;
                }
                z = z5;
                j94 j94Var2 = cl5Var2.s;
                boolean z8 = z;
                j94 j94Var3 = j94Var2;
                r9 = z5;
                while (r9 < length4) {
                    int i18 = r9;
                    j94 j94Var4 = j94VarArr4[i18];
                    int i19 = length4;
                    if (j94Var4 != null) {
                        boolean z9 = z8;
                        int b = em5Var3.Z.b(j94Var4.c());
                        if (b == em5Var3.c0) {
                            Uri b2 = zl5VarArr[cl5Var2.s.m()].b();
                            qd3 qd3Var = (qd3) rd3Var.d.get(b2);
                            if (qd3Var != null) {
                                HashMap hashMap = qd3Var.b;
                                u4f.p(hashMap.containsKey(b2));
                                pd3 pd3Var = (pd3) hashMap.get(b2);
                                pd3Var.getClass();
                                pd3Var.x = z5;
                            }
                            cl5Var2.s = j94Var4;
                            j94Var3 = j94Var4;
                        }
                        if (r29[i18] == 0) {
                            em5Var3.V++;
                            am5 am5Var2 = new am5(em5Var3, b);
                            r29[i18] = am5Var2;
                            zArr2[i18] = z7;
                            if (em5Var3.b0 != null) {
                                am5Var2.b();
                                int i20 = em5Var3.b0[b];
                                if (!z9 && i20 >= 0) {
                                    dm5 dm5Var = em5Var3.M[i20];
                                    z8 = (dm5Var.v() == 0 || dm5Var.J(j, z7)) ? false : true;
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
                if (em5Var3.V != 0) {
                    Uri b3 = zl5VarArr[cl5Var2.s.m()].b();
                    qd3 qd3Var2 = (qd3) rd3Var.d.get(b3);
                    if (qd3Var2 != null) {
                        HashMap hashMap2 = qd3Var2.b;
                        u4f.p(hashMap2.containsKey(b3));
                        pd3 pd3Var2 = (pd3) hashMap2.get(b3);
                        pd3Var2.getClass();
                        pd3Var2.x = false;
                    }
                    cl5Var2.o = null;
                    em5Var3.X = null;
                    em5Var3.i0 = true;
                    arrayList.clear();
                    if (f27Var.Z()) {
                        if (em5Var3.T) {
                            for (dm5 dm5Var2 : em5Var3.M) {
                                dm5Var2.l();
                            }
                        }
                        f27Var.t();
                    } else {
                        em5Var3.E();
                    }
                    cl5Var = cl5Var2;
                    i4 = i10;
                    i2 = i13;
                    c0aVarArr3 = c0aVarArr2;
                    i3 = i14;
                    z2 = z10;
                    iArr2 = iArr4;
                    em5VarArr = em5VarArr3;
                    em5Var = em5Var3;
                } else {
                    boolean z11 = true;
                    if (arrayList.isEmpty() || Objects.equals(j94Var3, j94Var2)) {
                        cl5Var = cl5Var2;
                        i = i10;
                        i2 = i13;
                        c0aVarArr3 = c0aVarArr2;
                        i3 = i14;
                        iArr2 = iArr4;
                        em5VarArr = em5VarArr3;
                        em5Var = em5Var3;
                    } else {
                        if (em5Var3.j0) {
                            cl5Var = cl5Var2;
                            i = i10;
                            i2 = i13;
                            c0aVarArr3 = c0aVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            em5VarArr = em5VarArr3;
                            em5Var = em5Var3;
                        } else {
                            long j2 = j < 0 ? -j : 0L;
                            el5 x = em5Var3.x();
                            long j3 = j2;
                            xq6[] b4 = cl5Var2.b(x, j);
                            cl5Var = cl5Var2;
                            List list = em5Var3.F;
                            i = i10;
                            i2 = i13;
                            c0aVarArr3 = c0aVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            em5VarArr = em5VarArr3;
                            em5Var = em5Var3;
                            j94 j94Var5 = j94Var3;
                            j94Var5.b(j, j3, -9223372036854775807L, list, b4);
                            z11 = true;
                        }
                        em5Var.i0 = z11;
                        z3 = z11;
                        z2 = z3;
                        if (z2) {
                            i4 = i;
                        } else {
                            em5Var.F(j, z3);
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
                ArrayList arrayList2 = em5Var.J;
                arrayList2.clear();
                for (i5 = 0; i5 < i4; i5++) {
                    ?? r8 = r29[i5];
                    if (r8 != 0) {
                        arrayList2.add((am5) r8);
                    }
                }
                em5Var.j0 = true;
                i6 = 0;
                z4 = false;
                while (i6 < j94VarArr.length) {
                    ?? r82 = r29[i6];
                    int i23 = i3;
                    if (iArr2[i6] == i23) {
                        r82.getClass();
                        r10 = c0aVarArr3;
                        r10[i6] = r82;
                        identityHashMap.put(r82, Integer.valueOf(i23));
                        z4 = true;
                    } else {
                        r10 = c0aVarArr3;
                        if (iArr[i6] == i23) {
                            u4f.p(r82 == 0);
                        }
                    }
                    i6++;
                    c0aVarArr3 = r10;
                    i3 = i23;
                }
                c0a[] c0aVarArr6 = c0aVarArr3;
                int i24 = i3;
                if (!z4) {
                    int i25 = i12;
                    em5VarArr[i25] = em5Var;
                    i12 = i25 + 1;
                    if (i25 == 0) {
                        cl5Var.m = true;
                        if (!z2) {
                            em5[] em5VarArr4 = this.L;
                            if (em5VarArr4.length != 0 && em5Var == em5VarArr4[0]) {
                            }
                        }
                        this.w.a.clear();
                        z6 = true;
                    } else {
                        cl5Var.m = i24 < this.M;
                    }
                }
                i11 = i24 + 1;
                iArr4 = iArr2;
                iArr3 = iArr;
                em5VarArr3 = em5VarArr;
                c0aVarArr5 = r29;
                j94VarArr3 = j94VarArr4;
                length2 = i2;
                z5 = false;
                i10 = i4;
                c0aVarArr4 = c0aVarArr6;
                length4 = i21;
            }
            iArr = iArr3;
            z = true;
            j94 j94Var22 = cl5Var2.s;
            boolean z82 = z;
            j94 j94Var32 = j94Var22;
            r9 = z5;
            while (r9 < length4) {
            }
            int i212 = length4;
            boolean z102 = z82;
            if (em5Var3.V != 0) {
            }
            ArrayList arrayList22 = em5Var.J;
            arrayList22.clear();
            while (i5 < i4) {
            }
            em5Var.j0 = true;
            i6 = 0;
            z4 = false;
            while (i6 < j94VarArr.length) {
            }
            c0a[] c0aVarArr62 = c0aVarArr3;
            int i242 = i3;
            if (!z4) {
            }
            i11 = i242 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            em5VarArr3 = em5VarArr;
            c0aVarArr5 = r29;
            j94VarArr3 = j94VarArr4;
            length2 = i2;
            z5 = false;
            i10 = i4;
            c0aVarArr4 = c0aVarArr62;
            length4 = i212;
        }
        boolean z12 = z5;
        System.arraycopy(c0aVarArr4, z12 ? 1 : 0, c0aVarArr, z12 ? 1 : 0, length2);
        em5[] em5VarArr5 = (em5[]) dkc.V(i12, em5VarArr3);
        this.L = em5VarArr5;
        ig9 r = ys5.r(em5VarArr5);
        AbstractList b5 = e1f.b(r, new t41((byte) 8));
        this.x.getClass();
        this.N = new et2(r, b5);
        return j;
    }

    @Override // nfa
    public final boolean e() {
        return this.N.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final em5 f(String str, int i, zl5[] zl5VarArr, or4[] or4VarArr, or4 or4Var, List list, Map map, long j) {
        boolean z;
        em5 em5Var = new em5(str, i, this.G, new cl5(this.a, this.b, zl5VarArr, or4VarArr, this.c, this.d, this.w, list, this.F), map, this.r, j, or4Var, this.e, this.f, this.h, this.n, this.E ? 1 : 0, null);
        boolean z2 = em5Var.k0;
        long j2 = this.O;
        if (z2) {
            long j3 = em5Var.l0;
            if (j3 != Long.MIN_VALUE && (j2 == Long.MIN_VALUE || j2 > j3)) {
                z = true;
                em5Var.l0 = j2;
                if (em5Var.T) {
                    for (dm5 dm5Var : em5Var.M) {
                        dm5Var.K(j2);
                    }
                }
                if (z) {
                    em5Var.k0 = false;
                    em5Var.c.q(em5Var);
                }
                return em5Var;
            }
        }
        z = false;
        em5Var.l0 = j2;
        if (em5Var.T) {
        }
        if (z) {
        }
        return em5Var;
    }

    @Override // nfa
    public final long g() {
        return this.N.g();
    }

    @Override // ly6
    public final long h(long j, d6a d6aVar) {
        em5[] em5VarArr = this.L;
        int length = em5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            em5 em5Var = em5VarArr[i];
            if (em5Var.R == 2) {
                cl5 cl5Var = em5Var.d;
                rd3 rd3Var = cl5Var.g;
                int d = cl5Var.s.d();
                zl5[] zl5VarArr = cl5Var.e;
                ol5 b = (d >= zl5VarArr.length || d == -1) ? null : rd3Var.b(zl5VarArr[cl5Var.s.m()].b(), true);
                if (b != null) {
                    ys5 ys5Var = b.r;
                    if (!ys5Var.isEmpty()) {
                        long j2 = b.h - rd3Var.M;
                        long j3 = j - j2;
                        int d2 = dkc.d(ys5Var, Long.valueOf(j3), true);
                        long j4 = ((ll5) ys5Var.get(d2)).e;
                        return d6aVar.a(j3, j4, (!b.c || d2 == ys5Var.size() - 1) ? j4 : ((ll5) ys5Var.get(d2 + 1)).e) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // ly6
    public final void j() {
        for (em5 em5Var : this.K) {
            em5Var.C();
            if (em5Var.k0 && !em5Var.U) {
                throw u48.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // ly6
    public final long k(long j) {
        em5[] em5VarArr = this.L;
        if (em5VarArr.length > 0) {
            boolean F = em5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                em5[] em5VarArr2 = this.L;
                if (i >= em5VarArr2.length) {
                    break;
                }
                em5VarArr2[i].F(j, F);
                i++;
            }
            if (F) {
                this.w.a.clear();
            }
        }
        return j;
    }

    @Override // ly6
    public final void l(long j) {
        for (em5 em5Var : this.L) {
            if (em5Var.T && !em5Var.z()) {
                int length = em5Var.M.length;
                for (int i = 0; i < length; i++) {
                    em5Var.M[i].k(j, em5Var.e0[i]);
                }
            }
        }
    }

    @Override // ly6
    public final long n() {
        return -9223372036854775807L;
    }

    @Override // ly6
    public final void o(ky6 ky6Var, long j) {
        String str;
        nd3 nd3Var;
        boolean z;
        Map map;
        em5[] em5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        ys5 ys5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.H = ky6Var;
        rd3 rd3Var = this.b;
        rd3Var.e.add(this);
        sl5 sl5Var = rd3Var.w;
        sl5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        ys5 c = rd3Var.c(0);
        c.getClass();
        ys5 c2 = rd3Var.c(2);
        c2.getClass();
        ys5 c3 = rd3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.I = 0;
        ArrayList arrayList3 = new ArrayList();
        nd3 nd3Var2 = this.a;
        boolean z4 = this.y;
        if (isEmpty) {
            str = "ID3";
            nd3Var = nd3Var2;
            z = z4;
            map = map3;
        } else {
            or4 or4Var = sl5Var.j;
            List list2 = sl5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                or4 or4Var2 = ((zl5) c.get(i6)).a.a;
                int i7 = or4Var2.B;
                String str2 = or4Var2.l;
                if (i7 > 0 || dkc.w(2, str2) != null) {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                } else if (dkc.w(1, str2) != null) {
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
            zl5[] zl5VarArr = new zl5[i3];
            or4[] or4VarArr = new or4[i3];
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
                    zl5 zl5Var = (zl5) c.get(i11);
                    zl5VarArr[i10] = zl5Var;
                    or4VarArr[i10] = zl5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = or4VarArr[0].l;
            int v = dkc.v(2, str3);
            int v2 = dkc.v(1, str3);
            boolean z6 = (v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0;
            z = z4;
            em5 f = f("main", (z5 || v2 <= 0) ? 0 : 1, zl5VarArr, or4VarArr, or4Var, list3, map3, j);
            arrayList3.add(f);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    or4[] or4VarArr2 = new or4[i3];
                    int i12 = 0;
                    while (i12 < i3) {
                        or4 or4Var3 = or4VarArr[i12];
                        or4[] or4VarArr3 = or4VarArr;
                        String w = dkc.w(2, or4Var3.l);
                        String d = al7.d(w);
                        nr4 nr4Var = new nr4();
                        nr4Var.a = or4Var3.a;
                        nr4Var.b = or4Var3.b;
                        nr4Var.c = ys5.q(or4Var3.c);
                        nr4Var.r = al7.n(or4Var3.s);
                        nr4Var.s = al7.n(d);
                        nr4Var.k = w;
                        nr4Var.l = or4Var3.m;
                        nr4Var.i = or4Var3.i;
                        nr4Var.j = or4Var3.j;
                        nr4Var.z = or4Var3.A;
                        nr4Var.A = or4Var3.B;
                        nr4Var.a(or4Var3.F);
                        nr4Var.e = or4Var3.e;
                        nr4Var.f = or4Var3.f;
                        nr4Var.K = or4Var3.L;
                        or4VarArr2[i12] = new or4(nr4Var);
                        i12++;
                        or4VarArr = or4VarArr3;
                        map3 = map3;
                    }
                    or4[] or4VarArr4 = or4VarArr;
                    map = map3;
                    arrayList4.add(new l9c("main", or4VarArr2));
                    if (v2 > 0 && (or4Var != null || c2.isEmpty())) {
                        nr4 a = i(or4VarArr4[0], or4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new l9c("main:audio", new or4(a)));
                    }
                    if (list3 != null) {
                        for (int i13 = 0; i13 < list3.size(); i13++) {
                            String k = to9.k(i13, "main:cc:");
                            nr4 a2 = nd3Var2.e((or4) list3.get(i13)).a();
                            a2.m = "main";
                            arrayList4.add(new l9c(k, new or4(a2)));
                        }
                    }
                    nd3Var = nd3Var2;
                } else {
                    map = map3;
                    nd3Var = nd3Var2;
                    or4[] or4VarArr5 = new or4[i3];
                    for (int i14 = 0; i14 < i3; i14++) {
                        or4VarArr5[i14] = i(or4VarArr[i14], or4Var, true);
                    }
                    arrayList4.add(new l9c("main", or4VarArr5));
                }
                nr4 nr4Var2 = new nr4();
                str = "ID3";
                nr4Var2.a = str;
                nr4Var2.s = al7.n("application/id3");
                nr4Var2.m = "main";
                l9c l9cVar = new l9c("main:id3", new or4(nr4Var2));
                arrayList4.add(l9cVar);
                f.D((l9c[]) arrayList4.toArray(new l9c[0]), arrayList4.indexOf(l9cVar));
            } else {
                map = map3;
                str = "ID3";
                nd3Var = nd3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i15 = 0;
        while (i15 < c2.size()) {
            String str4 = ((zl5) c2.get(i15)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i16 = 0; i16 < c2.size(); i16++) {
                    if (str4.equals(((zl5) c2.get(i16)).a.c)) {
                        zl5 zl5Var2 = (zl5) c2.get(i16);
                        or4 or4Var4 = zl5Var2.a.a;
                        arrayList5.add(zl5Var2);
                        arrayList6.add(or4Var4);
                        z7 &= dkc.v(1, or4Var4.l) == 1;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = dkc.a;
                arrayList = arrayList5;
                i2 = i15;
                ys5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                em5 f2 = f(concat, 1, (zl5[]) arrayList5.toArray(new zl5[0]), (or4[]) arrayList6.toArray(new or4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(f2);
                if (z && z7) {
                    String concat2 = concat.concat(":id3");
                    nr4 nr4Var3 = new nr4();
                    nr4Var3.a = str;
                    nr4Var3.s = al7.n("application/id3");
                    nr4Var3.m = concat;
                    f2.D(new l9c[]{new l9c(concat, (or4[]) arrayList2.toArray(new or4[0])), new l9c(concat2, new or4(nr4Var3))}, 1);
                }
            } else {
                arrayList = arrayList5;
                i2 = i15;
                ys5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            }
            i15 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = ys5Var;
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
            String str6 = ((zl5) c3.get(i17)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i18 = 0; i18 < c3.size(); i18++) {
                    if (str6.equals(((zl5) c3.get(i18)).a.c)) {
                        zl5 zl5Var3 = (zl5) c3.get(i18);
                        arrayList7.add(zl5Var3);
                        arrayList8.add(zl5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                or4[] or4VarArr6 = (or4[]) arrayList8.toArray(new or4[0]);
                String str7 = dkc.a;
                zl5[] zl5VarArr2 = (zl5[]) arrayList7.toArray(new zl5[0]);
                ws5 ws5Var = ys5.b;
                i = i17;
                em5 f3 = f(concat3, 3, zl5VarArr2, or4VarArr6, null, ig9.e, map4, j);
                arrayList3.add(f3);
                int length = or4VarArr6.length;
                or4[] or4VarArr7 = new or4[length];
                for (int i19 = 0; i19 < length; i19++) {
                    or4VarArr7[i19] = nd3Var.e(or4VarArr6[i19]);
                }
                f3.D(new l9c[]{new l9c(concat3, or4VarArr7)}, new int[0]);
            } else {
                i = i17;
            }
            i17 = i + 1;
        }
        em5[] em5VarArr2 = (em5[]) arrayList3.toArray(new em5[0]);
        this.K = em5VarArr2;
        this.I = em5VarArr2.length;
        int i20 = 0;
        while (true) {
            int i21 = this.M;
            em5VarArr = this.K;
            if (i20 >= i21) {
                break;
            }
            em5VarArr[i20].d.m = true;
            i20++;
        }
        for (em5 em5Var : em5VarArr) {
            if (!em5Var.U) {
                mf6 mf6Var = new mf6();
                mf6Var.a = em5Var.g0;
                em5Var.r(new nf6(mf6Var));
            }
        }
        this.L = this.K;
    }

    @Override // ly6
    public final m9c p() {
        m9c m9cVar = this.J;
        m9cVar.getClass();
        return m9cVar;
    }

    @Override // nfa
    public final boolean r(nf6 nf6Var) {
        if (this.J != null) {
            return this.N.r(nf6Var);
        }
        for (em5 em5Var : this.K) {
            if (!em5Var.U) {
                mf6 mf6Var = new mf6();
                mf6Var.a = em5Var.g0;
                em5Var.r(new nf6(mf6Var));
            }
        }
        return false;
    }

    @Override // nfa
    public final long s() {
        return this.N.s();
    }

    @Override // nfa
    public final void t(long j) {
        this.N.t(j);
    }

    @Override // ly6
    public final void d() {
    }
}
