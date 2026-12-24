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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class tn5 implements h17, lo5 {
    public final boolean E;
    public final vq8 F;
    public final pr4 G = new pr4((Object) this, (byte) 7);
    public g17 H;
    public int I;
    public tec J;
    public so5[] K;
    public so5[] L;
    public int M;
    public st2 N;
    public final long O;
    public final yd3 a;
    public final de3 b;
    public final mnd c;
    public final ufc d;
    public final qu3 e;
    public final nu3 f;
    public final llf h;
    public final kq n;
    public final ue3 r;
    public final IdentityHashMap s;
    public final wh8 w;
    public final mo7 x;
    public final boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public tn5(yd3 yd3Var, de3 de3Var, mnd mndVar, ufc ufcVar, qu3 qu3Var, nu3 nu3Var, llf llfVar, kq kqVar, ue3 ue3Var, mo7 mo7Var, boolean z, int i, vq8 vq8Var) {
        this.a = yd3Var;
        this.b = de3Var;
        this.c = mndVar;
        this.d = ufcVar;
        this.e = qu3Var;
        this.f = nu3Var;
        this.h = llfVar;
        this.n = kqVar;
        this.r = ue3Var;
        this.x = mo7Var;
        this.y = z;
        this.E = i;
        this.F = vq8Var;
        mo7Var.getClass();
        jv5 jv5Var = lv5.b;
        gk9 gk9Var = gk9.e;
        this.N = new st2(gk9Var, gk9Var);
        this.s = new IdentityHashMap();
        this.w = new wh8((byte) 26);
        this.K = new so5[0];
        this.L = new so5[0];
        this.O = Long.MIN_VALUE;
    }

    public static is4 f(is4 is4Var, is4 is4Var2, boolean z) {
        pn7 pn7Var;
        int i;
        String str;
        String str2;
        lv5 lv5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        jv5 jv5Var = lv5.b;
        gk9 gk9Var = gk9.e;
        int i5 = -1;
        if (is4Var2 != null) {
            str2 = is4Var2.l;
            pn7Var = is4Var2.m;
            i2 = is4Var2.N;
            i = is4Var2.e;
            i3 = is4Var2.f;
            str = is4Var2.d;
            str3 = is4Var2.b;
            lv5Var = is4Var2.c;
        } else {
            String w = spc.w(1, is4Var.l);
            pn7Var = is4Var.m;
            if (z) {
                i2 = is4Var.N;
                i = is4Var.e;
                i3 = is4Var.f;
                str = is4Var.d;
                str3 = is4Var.b;
                str2 = w;
                lv5Var = is4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                lv5Var = gk9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = yn7.d(str2);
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
        hs4Var.c = lv5.q(lv5Var);
        hs4Var.r = yn7.n(is4Var.s);
        hs4Var.s = yn7.n(d);
        hs4Var.k = str2;
        hs4Var.l = pn7Var;
        hs4Var.i = i4;
        hs4Var.j = i5;
        hs4Var.M = i2;
        hs4Var.e = i;
        hs4Var.f = i3;
        hs4Var.d = str;
        return new is4(hs4Var);
    }

    @Override // lo5
    public final void a() {
        for (so5 so5Var : this.K) {
            b57 b57Var = so5Var.s;
            qn5 qn5Var = so5Var.d;
            ArrayList arrayList = so5Var.E;
            if (!arrayList.isEmpty()) {
                sn5 sn5Var = (sn5) t4f.b(arrayList);
                int c = qn5Var.c(sn5Var);
                int i = sn5Var.F;
                if (c == 1) {
                    if (!sn5Var.h()) {
                        vaf.p(i != -1);
                        co5 b = qn5Var.g.b(sn5Var.y, false);
                        b.getClass();
                        lv5 lv5Var = b.r;
                        int i2 = (int) (sn5Var.s - b.k);
                        sn5Var.b0 = i2 < 0 ? 0L : ((xn5) (i2 < lv5Var.size() ? ((zn5) lv5Var.get(i2)).y : b.s).get(i)).c;
                    }
                } else if (c == 0) {
                    so5Var.I.post(new ek5(so5Var, sn5Var, (byte) 6));
                } else if (c == 2 && !so5Var.k0 && b57Var.a0()) {
                    b57Var.n();
                }
            }
        }
        this.H.f(this);
    }

    @Override // lo5
    public final boolean b(Uri uri, qd qdVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        oh6 oh6Var;
        int u;
        so5[] so5VarArr = this.K;
        int length = so5VarArr.length;
        int i2 = 0;
        boolean z4 = false;
        while (i2 < length) {
            so5 so5Var = so5VarArr[i2];
            qn5 qn5Var = so5Var.d;
            no5[] no5VarArr = qn5Var.e;
            HashMap hashMap = qn5Var.g.d;
            int length2 = no5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                no5 no5Var = no5VarArr[i3];
                ce3 ce3Var = (ce3) hashMap.get(uri);
                if (no5Var.equals(ce3Var != null ? ce3Var.a : null)) {
                    if (z) {
                        oh6Var = null;
                    } else {
                        nh6 a = qn5Var.a(uri);
                        so5Var.r.getClass();
                        oh6Var = llf.u3(a, qdVar);
                    }
                    qn5Var.p = uri;
                    if (oh6Var != null) {
                        byte b = oh6Var.a;
                        rn5 rn5Var = qn5Var.h;
                        if (rn5Var == null || !rn5Var.k) {
                            rn5Var = null;
                        }
                        i = i2;
                        boolean z5 = false;
                        long j = oh6Var.b;
                        if (b == 1) {
                            z2 = false;
                            if (rn5Var != null) {
                                qn5Var.s.f();
                                z3 = rn5Var.a(j);
                            } else {
                                ce3 ce3Var2 = (ce3) hashMap.get(uri);
                                if (ce3Var2 != null) {
                                    z3 = ce3Var2.a(j, uri, null);
                                }
                            }
                        } else {
                            if (b != 2) {
                                cub.b(nu9.k(b, "Invalid fallback selection type: "));
                                return false;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= no5VarArr.length) {
                                    z2 = z5;
                                    i4 = -1;
                                    break;
                                }
                                no5 no5Var2 = no5VarArr[i4];
                                z2 = z5;
                                ce3 ce3Var3 = (ce3) hashMap.get(uri);
                                if (no5Var2.equals(ce3Var3 != null ? ce3Var3.a : null)) {
                                    break;
                                }
                                i4++;
                                z5 = z2;
                            }
                            if (i4 != -1 && (u = qn5Var.s.u(i4)) != -1 && qn5Var.s.p(u, j)) {
                                ce3 ce3Var4 = (ce3) hashMap.get(uri);
                                if (ce3Var4 != null ? ce3Var4.a(j, uri, null) : z2) {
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
        this.H.f(this);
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
    @Override // h17
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(aa4[] aa4VarArr, boolean[] zArr, t3a[] t3aVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        t3a[] t3aVarArr2;
        int[] iArr;
        boolean z;
        ?? r9;
        qn5 qn5Var;
        int i;
        int i2;
        t3a[] t3aVarArr3;
        int i3;
        int[] iArr2;
        so5[] so5VarArr;
        so5 so5Var;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        ?? r10;
        int i7;
        aa4[] aa4VarArr2;
        int[] iArr3 = new int[aa4VarArr.length];
        int[] iArr4 = new int[aa4VarArr.length];
        int i8 = 0;
        while (true) {
            int length = aa4VarArr.length;
            identityHashMap = this.s;
            if (i8 >= length) {
                break;
            }
            t3a t3aVar = t3aVarArr[i8];
            iArr3[i8] = t3aVar == null ? -1 : ((Integer) identityHashMap.get(t3aVar)).intValue();
            iArr4[i8] = -1;
            aa4 aa4Var = aa4VarArr[i8];
            if (aa4Var != null) {
                sec c = aa4Var.c();
                int i9 = 0;
                while (true) {
                    so5[] so5VarArr2 = this.K;
                    if (i9 < so5VarArr2.length) {
                        so5 so5Var2 = so5VarArr2[i9];
                        so5Var2.f();
                        if (so5Var2.Z.b(c) != -1) {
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
        int length2 = aa4VarArr.length;
        t3a[] t3aVarArr4 = new t3a[length2];
        int length3 = aa4VarArr.length;
        t3a[] t3aVarArr5 = new t3a[length3];
        int length4 = aa4VarArr.length;
        aa4[] aa4VarArr3 = new aa4[length4];
        boolean z5 = false;
        so5[] so5VarArr3 = new so5[this.K.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        while (i11 < this.K.length) {
            int i13 = length2;
            ?? r7 = z5;
            while (true) {
                t3aVarArr2 = t3aVarArr4;
                if (r7 >= aa4VarArr.length) {
                    break;
                }
                t3aVarArr5[r7] = iArr3[r7] == i11 ? t3aVarArr[r7] : null;
                aa4VarArr3[r7] = iArr4[r7] == i11 ? aa4VarArr[r7] : null;
                t3aVarArr4 = t3aVarArr2;
                r7++;
            }
            so5 so5Var3 = this.K[i11];
            b57 b57Var = so5Var3.s;
            int i14 = i11;
            qn5 qn5Var2 = so5Var3.d;
            no5[] no5VarArr = qn5Var2.e;
            de3 de3Var = qn5Var2.g;
            ArrayList arrayList = so5Var3.E;
            so5Var3.f();
            int i15 = so5Var3.V;
            ?? r29 = t3aVarArr5;
            ?? r72 = z5;
            while (r72 < length4) {
                oo5 oo5Var = (oo5) r29[r72];
                if (oo5Var == null || (aa4VarArr3[r72] != null && zArr[r72])) {
                    i7 = r72;
                    aa4VarArr2 = aa4VarArr3;
                } else {
                    i7 = r72;
                    so5Var3.V--;
                    aa4VarArr2 = aa4VarArr3;
                    if (oo5Var.c != -1) {
                        so5 so5Var4 = oo5Var.b;
                        int i16 = oo5Var.a;
                        so5Var4.f();
                        so5Var4.b0.getClass();
                        int i17 = so5Var4.b0[i16];
                        if (i17 >= 0) {
                            vaf.p(so5Var4.e0[i17]);
                            so5Var4.e0[i17] = z5;
                        }
                        oo5Var.c = -1;
                    }
                    r29[i7] = 0;
                }
                aa4VarArr3 = aa4VarArr2;
                r72 = i7 + 1;
            }
            aa4[] aa4VarArr4 = aa4VarArr3;
            boolean z7 = true;
            if (!z6) {
                if (!so5Var3.j0) {
                    iArr = iArr3;
                } else if (i15 != 0) {
                    iArr = iArr3;
                }
                z = z5;
                aa4 aa4Var2 = qn5Var2.s;
                boolean z8 = z;
                aa4 aa4Var3 = aa4Var2;
                r9 = z5;
                while (r9 < length4) {
                    int i18 = r9;
                    aa4 aa4Var4 = aa4VarArr4[i18];
                    int i19 = length4;
                    if (aa4Var4 != null) {
                        boolean z9 = z8;
                        int b = so5Var3.Z.b(aa4Var4.c());
                        if (b == so5Var3.c0) {
                            Uri b2 = no5VarArr[qn5Var2.s.m()].b();
                            ce3 ce3Var = (ce3) de3Var.d.get(b2);
                            if (ce3Var != null) {
                                HashMap hashMap = ce3Var.b;
                                vaf.p(hashMap.containsKey(b2));
                                be3 be3Var = (be3) hashMap.get(b2);
                                be3Var.getClass();
                                be3Var.x = z5;
                            }
                            qn5Var2.s = aa4Var4;
                            aa4Var3 = aa4Var4;
                        }
                        if (r29[i18] == 0) {
                            so5Var3.V++;
                            oo5 oo5Var2 = new oo5(so5Var3, b);
                            r29[i18] = oo5Var2;
                            zArr2[i18] = z7;
                            if (so5Var3.b0 != null) {
                                oo5Var2.b();
                                int i20 = so5Var3.b0[b];
                                if (!z9 && i20 >= 0) {
                                    ro5 ro5Var = so5Var3.M[i20];
                                    z8 = (ro5Var.v() == 0 || ro5Var.J(j, z7)) ? false : true;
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
                if (so5Var3.V != 0) {
                    Uri b3 = no5VarArr[qn5Var2.s.m()].b();
                    ce3 ce3Var2 = (ce3) de3Var.d.get(b3);
                    if (ce3Var2 != null) {
                        HashMap hashMap2 = ce3Var2.b;
                        vaf.p(hashMap2.containsKey(b3));
                        be3 be3Var2 = (be3) hashMap2.get(b3);
                        be3Var2.getClass();
                        be3Var2.x = false;
                    }
                    qn5Var2.o = null;
                    so5Var3.X = null;
                    so5Var3.i0 = true;
                    arrayList.clear();
                    if (b57Var.a0()) {
                        if (so5Var3.T) {
                            for (ro5 ro5Var2 : so5Var3.M) {
                                ro5Var2.l();
                            }
                        }
                        b57Var.n();
                    } else {
                        so5Var3.F();
                    }
                    qn5Var = qn5Var2;
                    i4 = i10;
                    i2 = i13;
                    t3aVarArr3 = t3aVarArr2;
                    i3 = i14;
                    z2 = z10;
                    iArr2 = iArr4;
                    so5VarArr = so5VarArr3;
                    so5Var = so5Var3;
                } else {
                    boolean z11 = true;
                    if (arrayList.isEmpty() || Objects.equals(aa4Var3, aa4Var2)) {
                        qn5Var = qn5Var2;
                        i = i10;
                        i2 = i13;
                        t3aVarArr3 = t3aVarArr2;
                        i3 = i14;
                        iArr2 = iArr4;
                        so5VarArr = so5VarArr3;
                        so5Var = so5Var3;
                    } else {
                        if (so5Var3.j0) {
                            qn5Var = qn5Var2;
                            i = i10;
                            i2 = i13;
                            t3aVarArr3 = t3aVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            so5VarArr = so5VarArr3;
                            so5Var = so5Var3;
                        } else {
                            long j2 = j < 0 ? -j : 0L;
                            sn5 z12 = so5Var3.z();
                            long j3 = j2;
                            du6[] b4 = qn5Var2.b(z12, j);
                            qn5Var = qn5Var2;
                            List list = so5Var3.F;
                            i = i10;
                            i2 = i13;
                            t3aVarArr3 = t3aVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            so5VarArr = so5VarArr3;
                            so5Var = so5Var3;
                            aa4 aa4Var5 = aa4Var3;
                            aa4Var5.b(j, j3, -9223372036854775807L, list, b4);
                            z11 = true;
                        }
                        so5Var.i0 = z11;
                        z3 = z11;
                        z2 = z3;
                        if (z2) {
                            i4 = i;
                        } else {
                            so5Var.G(j, z3);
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
                ArrayList arrayList2 = so5Var.J;
                arrayList2.clear();
                for (i5 = 0; i5 < i4; i5++) {
                    ?? r8 = r29[i5];
                    if (r8 != 0) {
                        arrayList2.add((oo5) r8);
                    }
                }
                so5Var.j0 = true;
                i6 = 0;
                z4 = false;
                while (i6 < aa4VarArr.length) {
                    ?? r82 = r29[i6];
                    int i23 = i3;
                    if (iArr2[i6] == i23) {
                        r82.getClass();
                        r10 = t3aVarArr3;
                        r10[i6] = r82;
                        identityHashMap.put(r82, Integer.valueOf(i23));
                        z4 = true;
                    } else {
                        r10 = t3aVarArr3;
                        if (iArr[i6] == i23) {
                            vaf.p(r82 == 0);
                        }
                    }
                    i6++;
                    t3aVarArr3 = r10;
                    i3 = i23;
                }
                t3a[] t3aVarArr6 = t3aVarArr3;
                int i24 = i3;
                if (!z4) {
                    int i25 = i12;
                    so5VarArr[i25] = so5Var;
                    i12 = i25 + 1;
                    if (i25 == 0) {
                        qn5Var.m = true;
                        if (!z2) {
                            so5[] so5VarArr4 = this.L;
                            if (so5VarArr4.length != 0 && so5Var == so5VarArr4[0]) {
                            }
                        }
                        ((SparseArray) this.w.b).clear();
                        z6 = true;
                    } else {
                        qn5Var.m = i24 < this.M;
                    }
                }
                i11 = i24 + 1;
                iArr4 = iArr2;
                iArr3 = iArr;
                so5VarArr3 = so5VarArr;
                t3aVarArr5 = r29;
                aa4VarArr3 = aa4VarArr4;
                length2 = i2;
                z5 = false;
                i10 = i4;
                t3aVarArr4 = t3aVarArr6;
                length4 = i21;
            }
            iArr = iArr3;
            z = true;
            aa4 aa4Var22 = qn5Var2.s;
            boolean z82 = z;
            aa4 aa4Var32 = aa4Var22;
            r9 = z5;
            while (r9 < length4) {
            }
            int i212 = length4;
            boolean z102 = z82;
            if (so5Var3.V != 0) {
            }
            ArrayList arrayList22 = so5Var.J;
            arrayList22.clear();
            while (i5 < i4) {
            }
            so5Var.j0 = true;
            i6 = 0;
            z4 = false;
            while (i6 < aa4VarArr.length) {
            }
            t3a[] t3aVarArr62 = t3aVarArr3;
            int i242 = i3;
            if (!z4) {
            }
            i11 = i242 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            so5VarArr3 = so5VarArr;
            t3aVarArr5 = r29;
            aa4VarArr3 = aa4VarArr4;
            length2 = i2;
            z5 = false;
            i10 = i4;
            t3aVarArr4 = t3aVarArr62;
            length4 = i212;
        }
        boolean z13 = z5;
        System.arraycopy(t3aVarArr4, z13 ? 1 : 0, t3aVarArr, z13 ? 1 : 0, length2);
        so5[] so5VarArr5 = (so5[]) spc.V(i12, so5VarArr3);
        this.L = so5VarArr5;
        gk9 r = lv5.r(so5VarArr5);
        AbstractList b5 = f7f.b(r, new v41((byte) 8));
        this.x.getClass();
        this.N = new st2(r, b5);
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final so5 d(String str, int i, no5[] no5VarArr, is4[] is4VarArr, is4 is4Var, List list, Map map, long j) {
        boolean z;
        so5 so5Var = new so5(str, i, this.G, new qn5(this.a, this.b, no5VarArr, is4VarArr, this.c, this.d, this.w, list, this.F), map, this.r, j, is4Var, this.e, this.f, this.h, this.n, this.E ? 1 : 0, null);
        boolean z2 = so5Var.k0;
        long j2 = this.O;
        if (z2) {
            long j3 = so5Var.l0;
            if (j3 != Long.MIN_VALUE && (j2 == Long.MIN_VALUE || j2 > j3)) {
                z = true;
                so5Var.l0 = j2;
                if (so5Var.T) {
                    for (ro5 ro5Var : so5Var.M) {
                        ro5Var.K(j2);
                    }
                }
                if (z) {
                    so5Var.k0 = false;
                    so5Var.c.f(so5Var);
                }
                return so5Var;
            }
        }
        z = false;
        so5Var.l0 = j2;
        if (so5Var.T) {
        }
        if (z) {
        }
        return so5Var;
    }

    @Override // hja
    public final boolean g() {
        return this.N.g();
    }

    @Override // hja
    public final long h() {
        return this.N.h();
    }

    @Override // h17
    public final long i(long j, w9a w9aVar) {
        so5[] so5VarArr = this.L;
        int length = so5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            so5 so5Var = so5VarArr[i];
            if (so5Var.R == 2) {
                qn5 qn5Var = so5Var.d;
                de3 de3Var = qn5Var.g;
                int d = qn5Var.s.d();
                no5[] no5VarArr = qn5Var.e;
                co5 b = (d >= no5VarArr.length || d == -1) ? null : de3Var.b(no5VarArr[qn5Var.s.m()].b(), true);
                if (b != null) {
                    lv5 lv5Var = b.r;
                    if (!lv5Var.isEmpty()) {
                        long j2 = b.h - de3Var.M;
                        long j3 = j - j2;
                        int d2 = spc.d(lv5Var, Long.valueOf(j3), true);
                        long j4 = ((zn5) lv5Var.get(d2)).e;
                        return w9aVar.a(j3, j4, (!b.c || d2 == lv5Var.size() - 1) ? j4 : ((zn5) lv5Var.get(d2 + 1)).e) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // h17
    public final void k() {
        for (so5 so5Var : this.K) {
            so5Var.D();
            if (so5Var.k0 && !so5Var.U) {
                throw p88.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // h17
    public final long l(long j) {
        so5[] so5VarArr = this.L;
        if (so5VarArr.length > 0) {
            boolean G = so5VarArr[0].G(j, false);
            int i = 1;
            while (true) {
                so5[] so5VarArr2 = this.L;
                if (i >= so5VarArr2.length) {
                    break;
                }
                so5VarArr2[i].G(j, G);
                i++;
            }
            if (G) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override // h17
    public final void n(long j) {
        for (so5 so5Var : this.L) {
            if (so5Var.T && !so5Var.B()) {
                int length = so5Var.M.length;
                for (int i = 0; i < length; i++) {
                    so5Var.M[i].k(j, so5Var.e0[i]);
                }
            }
        }
    }

    @Override // h17
    public final long p() {
        return -9223372036854775807L;
    }

    @Override // h17
    public final void q(g17 g17Var, long j) {
        String str;
        yd3 yd3Var;
        boolean z;
        Map map;
        so5[] so5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        lv5 lv5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.H = g17Var;
        de3 de3Var = this.b;
        de3Var.e.add(this);
        go5 go5Var = de3Var.w;
        go5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        lv5 c = de3Var.c(0);
        c.getClass();
        lv5 c2 = de3Var.c(2);
        c2.getClass();
        lv5 c3 = de3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.I = 0;
        ArrayList arrayList3 = new ArrayList();
        yd3 yd3Var2 = this.a;
        boolean z4 = this.y;
        if (isEmpty) {
            str = "ID3";
            yd3Var = yd3Var2;
            z = z4;
            map = map3;
        } else {
            is4 is4Var = go5Var.j;
            List list2 = go5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                is4 is4Var2 = ((no5) c.get(i6)).a.a;
                int i7 = is4Var2.B;
                String str2 = is4Var2.l;
                if (i7 > 0 || spc.w(2, str2) != null) {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                } else if (spc.w(1, str2) != null) {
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
            no5[] no5VarArr = new no5[i3];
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
                    no5 no5Var = (no5) c.get(i11);
                    no5VarArr[i10] = no5Var;
                    is4VarArr[i10] = no5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = is4VarArr[0].l;
            int v = spc.v(2, str3);
            int v2 = spc.v(1, str3);
            boolean z6 = (v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0;
            z = z4;
            so5 d = d("main", (z5 || v2 <= 0) ? 0 : 1, no5VarArr, is4VarArr, is4Var, list3, map3, j);
            arrayList3.add(d);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    is4[] is4VarArr2 = new is4[i3];
                    int i12 = 0;
                    while (i12 < i3) {
                        is4 is4Var3 = is4VarArr[i12];
                        is4[] is4VarArr3 = is4VarArr;
                        String w = spc.w(2, is4Var3.l);
                        String d2 = yn7.d(w);
                        hs4 hs4Var = new hs4();
                        hs4Var.a = is4Var3.a;
                        hs4Var.b = is4Var3.b;
                        hs4Var.c = lv5.q(is4Var3.c);
                        hs4Var.r = yn7.n(is4Var3.s);
                        hs4Var.s = yn7.n(d2);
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
                    arrayList4.add(new sec("main", is4VarArr2));
                    if (v2 > 0 && (is4Var != null || c2.isEmpty())) {
                        hs4 a = f(is4VarArr4[0], is4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new sec("main:audio", new is4(a)));
                    }
                    if (list3 != null) {
                        for (int i13 = 0; i13 < list3.size(); i13++) {
                            String k = nu9.k(i13, "main:cc:");
                            hs4 a2 = yd3Var2.e((is4) list3.get(i13)).a();
                            a2.m = "main";
                            arrayList4.add(new sec(k, new is4(a2)));
                        }
                    }
                    yd3Var = yd3Var2;
                } else {
                    map = map3;
                    yd3Var = yd3Var2;
                    is4[] is4VarArr5 = new is4[i3];
                    for (int i14 = 0; i14 < i3; i14++) {
                        is4VarArr5[i14] = f(is4VarArr[i14], is4Var, true);
                    }
                    arrayList4.add(new sec("main", is4VarArr5));
                }
                hs4 hs4Var2 = new hs4();
                str = "ID3";
                hs4Var2.a = str;
                hs4Var2.s = yn7.n("application/id3");
                hs4Var2.m = "main";
                sec secVar = new sec("main:id3", new is4(hs4Var2));
                arrayList4.add(secVar);
                d.E((sec[]) arrayList4.toArray(new sec[0]), arrayList4.indexOf(secVar));
            } else {
                map = map3;
                str = "ID3";
                yd3Var = yd3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i15 = 0;
        while (i15 < c2.size()) {
            String str4 = ((no5) c2.get(i15)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i16 = 0; i16 < c2.size(); i16++) {
                    if (str4.equals(((no5) c2.get(i16)).a.c)) {
                        no5 no5Var2 = (no5) c2.get(i16);
                        is4 is4Var4 = no5Var2.a.a;
                        arrayList5.add(no5Var2);
                        arrayList6.add(is4Var4);
                        z7 &= spc.v(1, is4Var4.l) == 1;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = spc.a;
                arrayList = arrayList5;
                i2 = i15;
                lv5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                so5 d3 = d(concat, 1, (no5[]) arrayList5.toArray(new no5[0]), (is4[]) arrayList6.toArray(new is4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(d3);
                if (z && z7) {
                    String concat2 = concat.concat(":id3");
                    hs4 hs4Var3 = new hs4();
                    hs4Var3.a = str;
                    hs4Var3.s = yn7.n("application/id3");
                    hs4Var3.m = concat;
                    d3.E(new sec[]{new sec(concat, (is4[]) arrayList2.toArray(new is4[0])), new sec(concat2, new is4(hs4Var3))}, 1);
                }
            } else {
                arrayList = arrayList5;
                i2 = i15;
                lv5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            }
            i15 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = lv5Var;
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
            String str6 = ((no5) c3.get(i17)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i18 = 0; i18 < c3.size(); i18++) {
                    if (str6.equals(((no5) c3.get(i18)).a.c)) {
                        no5 no5Var3 = (no5) c3.get(i18);
                        arrayList7.add(no5Var3);
                        arrayList8.add(no5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                is4[] is4VarArr6 = (is4[]) arrayList8.toArray(new is4[0]);
                String str7 = spc.a;
                no5[] no5VarArr2 = (no5[]) arrayList7.toArray(new no5[0]);
                jv5 jv5Var = lv5.b;
                i = i17;
                so5 d4 = d(concat3, 3, no5VarArr2, is4VarArr6, null, gk9.e, map4, j);
                arrayList3.add(d4);
                int length = is4VarArr6.length;
                is4[] is4VarArr7 = new is4[length];
                for (int i19 = 0; i19 < length; i19++) {
                    is4VarArr7[i19] = yd3Var.e(is4VarArr6[i19]);
                }
                d4.E(new sec[]{new sec(concat3, is4VarArr7)}, new int[0]);
            } else {
                i = i17;
            }
            i17 = i + 1;
        }
        so5[] so5VarArr2 = (so5[]) arrayList3.toArray(new so5[0]);
        this.K = so5VarArr2;
        this.I = so5VarArr2.length;
        int i20 = 0;
        while (true) {
            int i21 = this.M;
            so5VarArr = this.K;
            if (i20 >= i21) {
                break;
            }
            so5VarArr[i20].d.m = true;
            i20++;
        }
        for (so5 so5Var : so5VarArr) {
            if (!so5Var.U) {
                di6 di6Var = new di6();
                di6Var.a = so5Var.g0;
                so5Var.t(new ei6(di6Var));
            }
        }
        this.L = this.K;
    }

    @Override // h17
    public final tec s() {
        tec tecVar = this.J;
        tecVar.getClass();
        return tecVar;
    }

    @Override // hja
    public final boolean t(ei6 ei6Var) {
        if (this.J != null) {
            return this.N.t(ei6Var);
        }
        for (so5 so5Var : this.K) {
            if (!so5Var.U) {
                di6 di6Var = new di6();
                di6Var.a = so5Var.g0;
                so5Var.t(new ei6(di6Var));
            }
        }
        return false;
    }

    @Override // hja
    public final long v() {
        return this.N.v();
    }

    @Override // hja
    public final void w(long j) {
        this.N.w(j);
    }

    @Override // h17
    public final void e() {
    }
}
