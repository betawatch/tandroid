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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qi5 implements vv6, ij5 {
    public final boolean E;
    public final ti8 F;
    public final dj4 G = new dj4((Object) this, (byte) 7);
    public uv6 H;
    public int I;
    public v4c J;
    public pj5[] K;
    public pj5[] L;
    public int M;
    public ks2 N;
    public final long O;
    public final qc3 a;
    public final uc3 b;
    public final jcd c;
    public final w5c d;
    public final xs3 e;
    public final us3 f;
    public final iaf h;
    public final kq n;
    public final oz6 r;
    public final IdentityHashMap s;
    public final et8 w;
    public final vi7 x;
    public final boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public qi5(qc3 qc3Var, uc3 uc3Var, jcd jcdVar, w5c w5cVar, xs3 xs3Var, us3 us3Var, iaf iafVar, kq kqVar, oz6 oz6Var, vi7 vi7Var, boolean z, int i, ti8 ti8Var) {
        this.a = qc3Var;
        this.b = uc3Var;
        this.c = jcdVar;
        this.d = w5cVar;
        this.e = xs3Var;
        this.f = us3Var;
        this.h = iafVar;
        this.n = kqVar;
        this.r = oz6Var;
        this.x = vi7Var;
        this.y = z;
        this.E = i;
        this.F = ti8Var;
        vi7Var.getClass();
        iq5 iq5Var = kq5.b;
        bc9 bc9Var = bc9.e;
        this.N = new ks2(bc9Var, bc9Var);
        this.s = new IdentityHashMap();
        this.w = new et8();
        this.K = new pj5[0];
        this.L = new pj5[0];
        this.O = Long.MIN_VALUE;
    }

    public static np4 i(np4 np4Var, np4 np4Var2, boolean z) {
        yh7 yh7Var;
        int i;
        String str;
        String str2;
        kq5 kq5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        iq5 iq5Var = kq5.b;
        bc9 bc9Var = bc9.e;
        int i5 = -1;
        if (np4Var2 != null) {
            str2 = np4Var2.l;
            yh7Var = np4Var2.m;
            i2 = np4Var2.N;
            i = np4Var2.e;
            i3 = np4Var2.f;
            str = np4Var2.d;
            str3 = np4Var2.b;
            kq5Var = np4Var2.c;
        } else {
            String w = ifc.w(1, np4Var.l);
            yh7Var = np4Var.m;
            if (z) {
                i2 = np4Var.N;
                i = np4Var.e;
                i3 = np4Var.f;
                str = np4Var.d;
                str3 = np4Var.b;
                str2 = w;
                kq5Var = np4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                kq5Var = bc9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = hi7.d(str2);
        if (z) {
            int i6 = np4Var.i;
            i5 = np4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        mp4 mp4Var = new mp4();
        mp4Var.a = np4Var.a;
        mp4Var.b = str3;
        mp4Var.c = kq5.q(kq5Var);
        mp4Var.r = hi7.n(np4Var.s);
        mp4Var.s = hi7.n(d);
        mp4Var.k = str2;
        mp4Var.l = yh7Var;
        mp4Var.i = i4;
        mp4Var.j = i5;
        mp4Var.M = i2;
        mp4Var.e = i;
        mp4Var.f = i3;
        mp4Var.d = str;
        return new np4(mp4Var);
    }

    @Override // ij5
    public final void a() {
        for (pj5 pj5Var : this.K) {
            oz6 oz6Var = pj5Var.s;
            ni5 ni5Var = pj5Var.d;
            ArrayList arrayList = pj5Var.E;
            if (!arrayList.isEmpty()) {
                pi5 pi5Var = (pi5) nte.b(arrayList);
                int c = ni5Var.c(pi5Var);
                int i = pi5Var.F;
                if (c != 1) {
                    byte b = 2;
                    if (c == 0) {
                        pj5Var.I.post(new hi5(pj5Var, pi5Var, b));
                    } else if (c == 2 && !pj5Var.k0 && oz6Var.X()) {
                        oz6Var.v();
                    }
                } else if (!pi5Var.h()) {
                    kze.p(i != -1);
                    zi5 b2 = ni5Var.g.b(pi5Var.y, false);
                    b2.getClass();
                    kq5 kq5Var = b2.r;
                    int i2 = (int) (pi5Var.s - b2.k);
                    pi5Var.b0 = i2 < 0 ? 0L : ((ui5) (i2 < kq5Var.size() ? ((wi5) kq5Var.get(i2)).y : b2.s).get(i)).c;
                }
            }
        }
        this.H.r(this);
    }

    @Override // ij5
    public final boolean b(Uri uri, ee eeVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        gc6 gc6Var;
        int u;
        pj5[] pj5VarArr = this.K;
        int length = pj5VarArr.length;
        int i2 = 0;
        boolean z4 = false;
        while (i2 < length) {
            pj5 pj5Var = pj5VarArr[i2];
            ni5 ni5Var = pj5Var.d;
            kj5[] kj5VarArr = ni5Var.e;
            HashMap hashMap = ni5Var.g.d;
            int length2 = kj5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                kj5 kj5Var = kj5VarArr[i3];
                tc3 tc3Var = (tc3) hashMap.get(uri);
                if (kj5Var.equals(tc3Var != null ? tc3Var.a : null)) {
                    if (z) {
                        gc6Var = null;
                    } else {
                        fc6 a = ni5Var.a(uri);
                        pj5Var.r.getClass();
                        gc6Var = iaf.u3(a, eeVar);
                    }
                    ni5Var.p = uri;
                    if (gc6Var != null) {
                        byte b = gc6Var.a;
                        oi5 oi5Var = ni5Var.h;
                        if (oi5Var == null || !oi5Var.k) {
                            oi5Var = null;
                        }
                        i = i2;
                        boolean z5 = false;
                        long j = gc6Var.b;
                        if (b == 1) {
                            z2 = false;
                            if (oi5Var != null) {
                                ni5Var.s.f();
                                z3 = oi5Var.a(j);
                            } else {
                                tc3 tc3Var2 = (tc3) hashMap.get(uri);
                                if (tc3Var2 != null) {
                                    z3 = tc3Var2.a(j, uri, null);
                                }
                            }
                        } else {
                            if (b != 2) {
                                okb.g(mk9.k(b, "Invalid fallback selection type: "));
                                return false;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= kj5VarArr.length) {
                                    z2 = z5;
                                    i4 = -1;
                                    break;
                                }
                                kj5 kj5Var2 = kj5VarArr[i4];
                                z2 = z5;
                                tc3 tc3Var3 = (tc3) hashMap.get(uri);
                                if (kj5Var2.equals(tc3Var3 != null ? tc3Var3.a : null)) {
                                    break;
                                }
                                i4++;
                                z5 = z2;
                            }
                            if (i4 != -1 && (u = ni5Var.s.u(i4)) != -1 && ni5Var.s.p(u, j)) {
                                tc3 tc3Var4 = (tc3) hashMap.get(uri);
                                if (tc3Var4 != null ? tc3Var4.a(j, uri, null) : z2) {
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
        this.H.r(this);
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
    @Override // vv6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(h84[] h84VarArr, boolean[] zArr, tv9[] tv9VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        tv9[] tv9VarArr2;
        int[] iArr;
        boolean z;
        ?? r9;
        ni5 ni5Var;
        int i;
        int i2;
        tv9[] tv9VarArr3;
        int i3;
        int[] iArr2;
        pj5[] pj5VarArr;
        pj5 pj5Var;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        ?? r10;
        int i7;
        h84[] h84VarArr2;
        int[] iArr3 = new int[h84VarArr.length];
        int[] iArr4 = new int[h84VarArr.length];
        int i8 = 0;
        while (true) {
            int length = h84VarArr.length;
            identityHashMap = this.s;
            if (i8 >= length) {
                break;
            }
            tv9 tv9Var = tv9VarArr[i8];
            iArr3[i8] = tv9Var == null ? -1 : ((Integer) identityHashMap.get(tv9Var)).intValue();
            iArr4[i8] = -1;
            h84 h84Var = h84VarArr[i8];
            if (h84Var != null) {
                u4c c = h84Var.c();
                int i9 = 0;
                while (true) {
                    pj5[] pj5VarArr2 = this.K;
                    if (i9 < pj5VarArr2.length) {
                        pj5 pj5Var2 = pj5VarArr2[i9];
                        pj5Var2.g();
                        if (pj5Var2.Z.b(c) != -1) {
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
        int length2 = h84VarArr.length;
        tv9[] tv9VarArr4 = new tv9[length2];
        int length3 = h84VarArr.length;
        tv9[] tv9VarArr5 = new tv9[length3];
        int length4 = h84VarArr.length;
        h84[] h84VarArr3 = new h84[length4];
        boolean z5 = false;
        pj5[] pj5VarArr3 = new pj5[this.K.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        while (i11 < this.K.length) {
            int i13 = length2;
            ?? r7 = z5;
            while (true) {
                tv9VarArr2 = tv9VarArr4;
                if (r7 >= h84VarArr.length) {
                    break;
                }
                tv9VarArr5[r7] = iArr3[r7] == i11 ? tv9VarArr[r7] : null;
                h84VarArr3[r7] = iArr4[r7] == i11 ? h84VarArr[r7] : null;
                tv9VarArr4 = tv9VarArr2;
                r7++;
            }
            pj5 pj5Var3 = this.K[i11];
            oz6 oz6Var = pj5Var3.s;
            int i14 = i11;
            ni5 ni5Var2 = pj5Var3.d;
            kj5[] kj5VarArr = ni5Var2.e;
            uc3 uc3Var = ni5Var2.g;
            ArrayList arrayList = pj5Var3.E;
            pj5Var3.g();
            int i15 = pj5Var3.V;
            ?? r29 = tv9VarArr5;
            ?? r72 = z5;
            while (r72 < length4) {
                lj5 lj5Var = (lj5) r29[r72];
                if (lj5Var == null || (h84VarArr3[r72] != null && zArr[r72])) {
                    i7 = r72;
                    h84VarArr2 = h84VarArr3;
                } else {
                    i7 = r72;
                    pj5Var3.V--;
                    h84VarArr2 = h84VarArr3;
                    if (lj5Var.c != -1) {
                        pj5 pj5Var4 = lj5Var.b;
                        int i16 = lj5Var.a;
                        pj5Var4.g();
                        pj5Var4.b0.getClass();
                        int i17 = pj5Var4.b0[i16];
                        if (i17 >= 0) {
                            kze.p(pj5Var4.e0[i17]);
                            pj5Var4.e0[i17] = z5;
                        }
                        lj5Var.c = -1;
                    }
                    r29[i7] = 0;
                }
                h84VarArr3 = h84VarArr2;
                r72 = i7 + 1;
            }
            h84[] h84VarArr4 = h84VarArr3;
            boolean z7 = true;
            if (!z6) {
                if (!pj5Var3.j0) {
                    iArr = iArr3;
                } else if (i15 != 0) {
                    iArr = iArr3;
                }
                z = z5;
                h84 h84Var2 = ni5Var2.s;
                boolean z8 = z;
                h84 h84Var3 = h84Var2;
                r9 = z5;
                while (r9 < length4) {
                    int i18 = r9;
                    h84 h84Var4 = h84VarArr4[i18];
                    int i19 = length4;
                    if (h84Var4 != null) {
                        boolean z9 = z8;
                        int b = pj5Var3.Z.b(h84Var4.c());
                        if (b == pj5Var3.c0) {
                            Uri b2 = kj5VarArr[ni5Var2.s.m()].b();
                            tc3 tc3Var = (tc3) uc3Var.d.get(b2);
                            if (tc3Var != null) {
                                HashMap hashMap = tc3Var.b;
                                kze.p(hashMap.containsKey(b2));
                                sc3 sc3Var = (sc3) hashMap.get(b2);
                                sc3Var.getClass();
                                sc3Var.x = z5;
                            }
                            ni5Var2.s = h84Var4;
                            h84Var3 = h84Var4;
                        }
                        if (r29[i18] == 0) {
                            pj5Var3.V++;
                            lj5 lj5Var2 = new lj5(pj5Var3, b);
                            r29[i18] = lj5Var2;
                            zArr2[i18] = z7;
                            if (pj5Var3.b0 != null) {
                                lj5Var2.b();
                                int i20 = pj5Var3.b0[b];
                                if (!z9 && i20 >= 0) {
                                    oj5 oj5Var = pj5Var3.M[i20];
                                    z8 = (oj5Var.v() == 0 || oj5Var.J(j, z7)) ? false : true;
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
                if (pj5Var3.V != 0) {
                    Uri b3 = kj5VarArr[ni5Var2.s.m()].b();
                    tc3 tc3Var2 = (tc3) uc3Var.d.get(b3);
                    if (tc3Var2 != null) {
                        HashMap hashMap2 = tc3Var2.b;
                        kze.p(hashMap2.containsKey(b3));
                        sc3 sc3Var2 = (sc3) hashMap2.get(b3);
                        sc3Var2.getClass();
                        sc3Var2.x = false;
                    }
                    ni5Var2.o = null;
                    pj5Var3.X = null;
                    pj5Var3.i0 = true;
                    arrayList.clear();
                    if (oz6Var.X()) {
                        if (pj5Var3.T) {
                            for (oj5 oj5Var2 : pj5Var3.M) {
                                oj5Var2.l();
                            }
                        }
                        oz6Var.v();
                    } else {
                        pj5Var3.E();
                    }
                    ni5Var = ni5Var2;
                    i4 = i10;
                    i2 = i13;
                    tv9VarArr3 = tv9VarArr2;
                    i3 = i14;
                    z2 = z10;
                    iArr2 = iArr4;
                    pj5VarArr = pj5VarArr3;
                    pj5Var = pj5Var3;
                } else {
                    boolean z11 = true;
                    if (arrayList.isEmpty() || Objects.equals(h84Var3, h84Var2)) {
                        ni5Var = ni5Var2;
                        i = i10;
                        i2 = i13;
                        tv9VarArr3 = tv9VarArr2;
                        i3 = i14;
                        iArr2 = iArr4;
                        pj5VarArr = pj5VarArr3;
                        pj5Var = pj5Var3;
                    } else {
                        if (pj5Var3.j0) {
                            ni5Var = ni5Var2;
                            i = i10;
                            i2 = i13;
                            tv9VarArr3 = tv9VarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            pj5VarArr = pj5VarArr3;
                            pj5Var = pj5Var3;
                        } else {
                            long j2 = j < 0 ? -j : 0L;
                            pi5 x = pj5Var3.x();
                            long j3 = j2;
                            eo6[] b4 = ni5Var2.b(x, j);
                            ni5Var = ni5Var2;
                            List list = pj5Var3.F;
                            i = i10;
                            i2 = i13;
                            tv9VarArr3 = tv9VarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            pj5VarArr = pj5VarArr3;
                            pj5Var = pj5Var3;
                            h84 h84Var5 = h84Var3;
                            h84Var5.b(j, j3, -9223372036854775807L, list, b4);
                            z11 = true;
                        }
                        pj5Var.i0 = z11;
                        z3 = z11;
                        z2 = z3;
                        if (z2) {
                            i4 = i;
                        } else {
                            pj5Var.F(j, z3);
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
                ArrayList arrayList2 = pj5Var.J;
                arrayList2.clear();
                for (i5 = 0; i5 < i4; i5++) {
                    ?? r8 = r29[i5];
                    if (r8 != 0) {
                        arrayList2.add((lj5) r8);
                    }
                }
                pj5Var.j0 = true;
                i6 = 0;
                z4 = false;
                while (i6 < h84VarArr.length) {
                    ?? r82 = r29[i6];
                    int i23 = i3;
                    if (iArr2[i6] == i23) {
                        r82.getClass();
                        r10 = tv9VarArr3;
                        r10[i6] = r82;
                        identityHashMap.put(r82, Integer.valueOf(i23));
                        z4 = true;
                    } else {
                        r10 = tv9VarArr3;
                        if (iArr[i6] == i23) {
                            kze.p(r82 == 0);
                        }
                    }
                    i6++;
                    tv9VarArr3 = r10;
                    i3 = i23;
                }
                tv9[] tv9VarArr6 = tv9VarArr3;
                int i24 = i3;
                if (!z4) {
                    int i25 = i12;
                    pj5VarArr[i25] = pj5Var;
                    i12 = i25 + 1;
                    if (i25 == 0) {
                        ni5Var.m = true;
                        if (!z2) {
                            pj5[] pj5VarArr4 = this.L;
                            if (pj5VarArr4.length != 0 && pj5Var == pj5VarArr4[0]) {
                            }
                        }
                        ((SparseArray) this.w.b).clear();
                        z6 = true;
                    } else {
                        ni5Var.m = i24 < this.M;
                    }
                }
                i11 = i24 + 1;
                iArr4 = iArr2;
                iArr3 = iArr;
                pj5VarArr3 = pj5VarArr;
                tv9VarArr5 = r29;
                h84VarArr3 = h84VarArr4;
                length2 = i2;
                z5 = false;
                i10 = i4;
                tv9VarArr4 = tv9VarArr6;
                length4 = i21;
            }
            iArr = iArr3;
            z = true;
            h84 h84Var22 = ni5Var2.s;
            boolean z82 = z;
            h84 h84Var32 = h84Var22;
            r9 = z5;
            while (r9 < length4) {
            }
            int i212 = length4;
            boolean z102 = z82;
            if (pj5Var3.V != 0) {
            }
            ArrayList arrayList22 = pj5Var.J;
            arrayList22.clear();
            while (i5 < i4) {
            }
            pj5Var.j0 = true;
            i6 = 0;
            z4 = false;
            while (i6 < h84VarArr.length) {
            }
            tv9[] tv9VarArr62 = tv9VarArr3;
            int i242 = i3;
            if (!z4) {
            }
            i11 = i242 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            pj5VarArr3 = pj5VarArr;
            tv9VarArr5 = r29;
            h84VarArr3 = h84VarArr4;
            length2 = i2;
            z5 = false;
            i10 = i4;
            tv9VarArr4 = tv9VarArr62;
            length4 = i212;
        }
        boolean z12 = z5;
        System.arraycopy(tv9VarArr4, z12 ? 1 : 0, tv9VarArr, z12 ? 1 : 0, length2);
        pj5[] pj5VarArr5 = (pj5[]) ifc.V(i12, pj5VarArr3);
        this.L = pj5VarArr5;
        bc9 r = kq5.r(pj5VarArr5);
        AbstractList b5 = yve.b(r, new p41((byte) 8));
        this.x.getClass();
        this.N = new ks2(r, b5);
        return j;
    }

    @Override // bba
    public final boolean e() {
        return this.N.e();
    }

    @Override // bba
    public final long f() {
        return this.N.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pj5 g(String str, int i, kj5[] kj5VarArr, np4[] np4VarArr, np4 np4Var, List list, Map map, long j) {
        boolean z;
        pj5 pj5Var = new pj5(str, i, this.G, new ni5(this.a, this.b, kj5VarArr, np4VarArr, this.c, this.d, this.w, list, this.F), map, this.r, j, np4Var, this.e, this.f, this.h, this.n, this.E ? 1 : 0, null);
        boolean z2 = pj5Var.k0;
        long j2 = this.O;
        if (z2) {
            long j3 = pj5Var.l0;
            if (j3 != Long.MIN_VALUE && (j2 == Long.MIN_VALUE || j2 > j3)) {
                z = true;
                pj5Var.l0 = j2;
                if (pj5Var.T) {
                    for (oj5 oj5Var : pj5Var.M) {
                        oj5Var.K(j2);
                    }
                }
                if (z) {
                    pj5Var.k0 = false;
                    pj5Var.c.r(pj5Var);
                }
                return pj5Var;
            }
        }
        z = false;
        pj5Var.l0 = j2;
        if (pj5Var.T) {
        }
        if (z) {
        }
        return pj5Var;
    }

    @Override // vv6
    public final long h(long j, t1a t1aVar) {
        pj5[] pj5VarArr = this.L;
        int length = pj5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            pj5 pj5Var = pj5VarArr[i];
            if (pj5Var.R == 2) {
                ni5 ni5Var = pj5Var.d;
                uc3 uc3Var = ni5Var.g;
                int d = ni5Var.s.d();
                kj5[] kj5VarArr = ni5Var.e;
                zi5 b = (d >= kj5VarArr.length || d == -1) ? null : uc3Var.b(kj5VarArr[ni5Var.s.m()].b(), true);
                if (b != null) {
                    kq5 kq5Var = b.r;
                    if (!kq5Var.isEmpty()) {
                        long j2 = b.h - uc3Var.M;
                        long j3 = j - j2;
                        int d2 = ifc.d(kq5Var, Long.valueOf(j3), true);
                        long j4 = ((wi5) kq5Var.get(d2)).e;
                        return t1aVar.a(j3, j4, (!b.c || d2 == kq5Var.size() - 1) ? j4 : ((wi5) kq5Var.get(d2 + 1)).e) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // vv6
    public final void j() {
        for (pj5 pj5Var : this.K) {
            pj5Var.C();
            if (pj5Var.k0 && !pj5Var.U) {
                throw q08.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // vv6
    public final long k(long j) {
        pj5[] pj5VarArr = this.L;
        if (pj5VarArr.length > 0) {
            boolean F = pj5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                pj5[] pj5VarArr2 = this.L;
                if (i >= pj5VarArr2.length) {
                    break;
                }
                pj5VarArr2[i].F(j, F);
                i++;
            }
            if (F) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override // vv6
    public final void l(long j) {
        for (pj5 pj5Var : this.L) {
            if (pj5Var.T && !pj5Var.z()) {
                int length = pj5Var.M.length;
                for (int i = 0; i < length; i++) {
                    pj5Var.M[i].k(j, pj5Var.e0[i]);
                }
            }
        }
    }

    @Override // vv6
    public final long n() {
        return -9223372036854775807L;
    }

    @Override // vv6
    public final void o(uv6 uv6Var, long j) {
        String str;
        qc3 qc3Var;
        boolean z;
        Map map;
        pj5[] pj5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        kq5 kq5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.H = uv6Var;
        uc3 uc3Var = this.b;
        uc3Var.e.add(this);
        dj5 dj5Var = uc3Var.w;
        dj5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        kq5 c = uc3Var.c(0);
        c.getClass();
        kq5 c2 = uc3Var.c(2);
        c2.getClass();
        kq5 c3 = uc3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.I = 0;
        ArrayList arrayList3 = new ArrayList();
        qc3 qc3Var2 = this.a;
        boolean z4 = this.y;
        if (isEmpty) {
            str = "ID3";
            qc3Var = qc3Var2;
            z = z4;
            map = map3;
        } else {
            np4 np4Var = dj5Var.j;
            List list2 = dj5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                np4 np4Var2 = ((kj5) c.get(i6)).a.a;
                int i7 = np4Var2.B;
                String str2 = np4Var2.l;
                if (i7 > 0 || ifc.w(2, str2) != null) {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                } else if (ifc.w(1, str2) != null) {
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
            kj5[] kj5VarArr = new kj5[i3];
            np4[] np4VarArr = new np4[i3];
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
                    kj5 kj5Var = (kj5) c.get(i11);
                    kj5VarArr[i10] = kj5Var;
                    np4VarArr[i10] = kj5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = np4VarArr[0].l;
            int v = ifc.v(2, str3);
            int v2 = ifc.v(1, str3);
            boolean z6 = (v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0;
            z = z4;
            pj5 g = g("main", (z5 || v2 <= 0) ? 0 : 1, kj5VarArr, np4VarArr, np4Var, list3, map3, j);
            arrayList3.add(g);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    np4[] np4VarArr2 = new np4[i3];
                    int i12 = 0;
                    while (i12 < i3) {
                        np4 np4Var3 = np4VarArr[i12];
                        np4[] np4VarArr3 = np4VarArr;
                        String w = ifc.w(2, np4Var3.l);
                        String d = hi7.d(w);
                        mp4 mp4Var = new mp4();
                        mp4Var.a = np4Var3.a;
                        mp4Var.b = np4Var3.b;
                        mp4Var.c = kq5.q(np4Var3.c);
                        mp4Var.r = hi7.n(np4Var3.s);
                        mp4Var.s = hi7.n(d);
                        mp4Var.k = w;
                        mp4Var.l = np4Var3.m;
                        mp4Var.i = np4Var3.i;
                        mp4Var.j = np4Var3.j;
                        mp4Var.z = np4Var3.A;
                        mp4Var.A = np4Var3.B;
                        mp4Var.a(np4Var3.F);
                        mp4Var.e = np4Var3.e;
                        mp4Var.f = np4Var3.f;
                        mp4Var.K = np4Var3.L;
                        np4VarArr2[i12] = new np4(mp4Var);
                        i12++;
                        np4VarArr = np4VarArr3;
                        map3 = map3;
                    }
                    np4[] np4VarArr4 = np4VarArr;
                    map = map3;
                    arrayList4.add(new u4c("main", np4VarArr2));
                    if (v2 > 0 && (np4Var != null || c2.isEmpty())) {
                        mp4 a = i(np4VarArr4[0], np4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new u4c("main:audio", new np4(a)));
                    }
                    if (list3 != null) {
                        for (int i13 = 0; i13 < list3.size(); i13++) {
                            String k = mk9.k(i13, "main:cc:");
                            mp4 a2 = qc3Var2.e((np4) list3.get(i13)).a();
                            a2.m = "main";
                            arrayList4.add(new u4c(k, new np4(a2)));
                        }
                    }
                    qc3Var = qc3Var2;
                } else {
                    map = map3;
                    qc3Var = qc3Var2;
                    np4[] np4VarArr5 = new np4[i3];
                    for (int i14 = 0; i14 < i3; i14++) {
                        np4VarArr5[i14] = i(np4VarArr[i14], np4Var, true);
                    }
                    arrayList4.add(new u4c("main", np4VarArr5));
                }
                mp4 mp4Var2 = new mp4();
                str = "ID3";
                mp4Var2.a = str;
                mp4Var2.s = hi7.n("application/id3");
                mp4Var2.m = "main";
                u4c u4cVar = new u4c("main:id3", new np4(mp4Var2));
                arrayList4.add(u4cVar);
                g.D((u4c[]) arrayList4.toArray(new u4c[0]), arrayList4.indexOf(u4cVar));
            } else {
                map = map3;
                str = "ID3";
                qc3Var = qc3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i15 = 0;
        while (i15 < c2.size()) {
            String str4 = ((kj5) c2.get(i15)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i16 = 0; i16 < c2.size(); i16++) {
                    if (str4.equals(((kj5) c2.get(i16)).a.c)) {
                        kj5 kj5Var2 = (kj5) c2.get(i16);
                        np4 np4Var4 = kj5Var2.a.a;
                        arrayList5.add(kj5Var2);
                        arrayList6.add(np4Var4);
                        z7 &= ifc.v(1, np4Var4.l) == 1;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = ifc.a;
                arrayList = arrayList5;
                i2 = i15;
                kq5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                pj5 g2 = g(concat, 1, (kj5[]) arrayList5.toArray(new kj5[0]), (np4[]) arrayList6.toArray(new np4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(g2);
                if (z && z7) {
                    String concat2 = concat.concat(":id3");
                    mp4 mp4Var3 = new mp4();
                    mp4Var3.a = str;
                    mp4Var3.s = hi7.n("application/id3");
                    mp4Var3.m = concat;
                    g2.D(new u4c[]{new u4c(concat, (np4[]) arrayList2.toArray(new np4[0])), new u4c(concat2, new np4(mp4Var3))}, 1);
                }
            } else {
                arrayList = arrayList5;
                i2 = i15;
                kq5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            }
            i15 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = kq5Var;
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
            String str6 = ((kj5) c3.get(i17)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i18 = 0; i18 < c3.size(); i18++) {
                    if (str6.equals(((kj5) c3.get(i18)).a.c)) {
                        kj5 kj5Var3 = (kj5) c3.get(i18);
                        arrayList7.add(kj5Var3);
                        arrayList8.add(kj5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                np4[] np4VarArr6 = (np4[]) arrayList8.toArray(new np4[0]);
                String str7 = ifc.a;
                kj5[] kj5VarArr2 = (kj5[]) arrayList7.toArray(new kj5[0]);
                iq5 iq5Var = kq5.b;
                i = i17;
                pj5 g3 = g(concat3, 3, kj5VarArr2, np4VarArr6, null, bc9.e, map4, j);
                arrayList3.add(g3);
                int length = np4VarArr6.length;
                np4[] np4VarArr7 = new np4[length];
                for (int i19 = 0; i19 < length; i19++) {
                    np4VarArr7[i19] = qc3Var.e(np4VarArr6[i19]);
                }
                g3.D(new u4c[]{new u4c(concat3, np4VarArr7)}, new int[0]);
            } else {
                i = i17;
            }
            i17 = i + 1;
        }
        pj5[] pj5VarArr2 = (pj5[]) arrayList3.toArray(new pj5[0]);
        this.K = pj5VarArr2;
        this.I = pj5VarArr2.length;
        int i20 = 0;
        while (true) {
            int i21 = this.M;
            pj5VarArr = this.K;
            if (i20 >= i21) {
                break;
            }
            pj5VarArr[i20].d.m = true;
            i20++;
        }
        for (pj5 pj5Var : pj5VarArr) {
            if (!pj5Var.U) {
                vc6 vc6Var = new vc6();
                vc6Var.a = pj5Var.g0;
                pj5Var.s(new wc6(vc6Var));
            }
        }
        this.L = this.K;
    }

    @Override // vv6
    public final v4c q() {
        v4c v4cVar = this.J;
        v4cVar.getClass();
        return v4cVar;
    }

    @Override // bba
    public final boolean s(wc6 wc6Var) {
        if (this.J != null) {
            return this.N.s(wc6Var);
        }
        for (pj5 pj5Var : this.K) {
            if (!pj5Var.U) {
                vc6 vc6Var = new vc6();
                vc6Var.a = pj5Var.g0;
                pj5Var.s(new wc6(vc6Var));
            }
        }
        return false;
    }

    @Override // bba
    public final long t() {
        return this.N.t();
    }

    @Override // bba
    public final void u(long j) {
        this.N.u(j);
    }

    @Override // vv6
    public final void d() {
    }
}
