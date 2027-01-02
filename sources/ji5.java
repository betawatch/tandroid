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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ji5 implements hv6, bj5 {
    public final boolean H;
    public final yi8 I;
    public final se3 J = new se3((Object) this, (byte) 14);
    public gv6 K;
    public int L;
    public m8f M;
    public ij5[] N;
    public ij5[] O;
    public int P;
    public uq2 Q;
    public long R;
    public final gb3 a;
    public final kb3 b;
    public final o53 c;
    public final m9f d;
    public final fs3 e;
    public final cs3 f;
    public final kfi h;
    public final yq n;
    public final qg2 r;
    public final IdentityHashMap s;
    public final abb w;
    public final qh7 x;
    public final boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public ji5(gb3 gb3Var, kb3 kb3Var, o53 o53Var, m9f m9fVar, fs3 fs3Var, cs3 cs3Var, kfi kfiVar, yq yqVar, qg2 qg2Var, qh7 qh7Var, boolean z, int i, yi8 yi8Var) {
        this.a = gb3Var;
        this.b = kb3Var;
        this.c = o53Var;
        this.d = m9fVar;
        this.e = fs3Var;
        this.f = cs3Var;
        this.h = kfiVar;
        this.n = yqVar;
        this.r = qg2Var;
        this.x = qh7Var;
        this.y = z;
        this.H = i;
        this.I = yi8Var;
        qh7Var.getClass();
        sn4 sn4Var = xp5.b;
        da9 da9Var = da9.e;
        this.Q = new uq2(da9Var, da9Var);
        this.s = new IdentityHashMap();
        this.w = new abb();
        this.N = new ij5[0];
        this.O = new ij5[0];
        this.R = Long.MIN_VALUE;
    }

    public static wo4 j(wo4 wo4Var, wo4 wo4Var2, boolean z) {
        tg7 tg7Var;
        int i;
        String str;
        String str2;
        xp5 xp5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        sn4 sn4Var = xp5.b;
        da9 da9Var = da9.e;
        int i5 = -1;
        if (wo4Var2 != null) {
            str2 = wo4Var2.l;
            tg7Var = wo4Var2.m;
            i2 = wo4Var2.N;
            i = wo4Var2.e;
            i3 = wo4Var2.f;
            str = wo4Var2.d;
            str3 = wo4Var2.b;
            xp5Var = wo4Var2.c;
        } else {
            String y = ojf.y(1, wo4Var.l);
            tg7Var = wo4Var.m;
            if (z) {
                i2 = wo4Var.N;
                i = wo4Var.e;
                i3 = wo4Var.f;
                str = wo4Var.d;
                str3 = wo4Var.b;
                str2 = y;
                xp5Var = wo4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = y;
                xp5Var = da9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = ch7.d(str2);
        if (z) {
            int i6 = wo4Var.i;
            i5 = wo4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        vo4 vo4Var = new vo4();
        vo4Var.a = wo4Var.a;
        vo4Var.b = str3;
        vo4Var.c = xp5.q(xp5Var);
        vo4Var.r = ch7.n(wo4Var.s);
        vo4Var.s = ch7.n(d);
        vo4Var.k = str2;
        vo4Var.l = tg7Var;
        vo4Var.i = i4;
        vo4Var.j = i5;
        vo4Var.M = i2;
        vo4Var.e = i;
        vo4Var.f = i3;
        vo4Var.d = str;
        return new wo4(vo4Var);
    }

    @Override // bj5
    public final void a() {
        for (ij5 ij5Var : this.N) {
            yy6 yy6Var = ij5Var.s;
            gi5 gi5Var = ij5Var.d;
            ArrayList arrayList = ij5Var.H;
            if (!arrayList.isEmpty()) {
                ii5 ii5Var = (ii5) p1i.c(arrayList);
                int c = gi5Var.c(ii5Var);
                int i = ii5Var.I;
                if (c == 1) {
                    if (!ii5Var.h()) {
                        d7i.q(i != -1);
                        si5 b = gi5Var.g.b(ii5Var.y, false);
                        b.getClass();
                        xp5 xp5Var = b.r;
                        int i2 = (int) (ii5Var.s - b.k);
                        ii5Var.e0 = i2 < 0 ? 0L : ((ni5) (i2 < xp5Var.size() ? ((pi5) xp5Var.get(i2)).y : b.s).get(i)).c;
                    }
                } else if (c == 0) {
                    ij5Var.L.post(new f65(ij5Var, ii5Var, (byte) 14));
                } else if (c == 2 && !ij5Var.n0 && yy6Var.V()) {
                    yy6Var.r();
                }
            }
        }
        this.K.n(this);
    }

    @Override // hv6
    public final long b(long j) {
        this.R = j;
        for (ij5 ij5Var : this.N) {
            ij5Var.G(j);
        }
        return j;
    }

    @Override // bj5
    public final boolean c(Uri uri, pe peVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        qb6 qb6Var;
        int u;
        ij5[] ij5VarArr = this.N;
        int length = ij5VarArr.length;
        int i2 = 0;
        boolean z4 = false;
        while (i2 < length) {
            ij5 ij5Var = ij5VarArr[i2];
            gi5 gi5Var = ij5Var.d;
            dj5[] dj5VarArr = gi5Var.e;
            HashMap hashMap = gi5Var.g.d;
            int length2 = dj5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                dj5 dj5Var = dj5VarArr[i3];
                jb3 jb3Var = (jb3) hashMap.get(uri);
                if (dj5Var.equals(jb3Var != null ? jb3Var.a : null)) {
                    if (z) {
                        qb6Var = null;
                    } else {
                        pb6 a = gi5Var.a(uri);
                        ij5Var.r.getClass();
                        qb6Var = kfi.d(a, peVar);
                    }
                    gi5Var.p = uri;
                    if (qb6Var != null) {
                        byte b = qb6Var.a;
                        hi5 hi5Var = gi5Var.h;
                        if (hi5Var == null || !hi5Var.k) {
                            hi5Var = null;
                        }
                        i = i2;
                        boolean z5 = false;
                        long j = qb6Var.b;
                        if (b == 1) {
                            z2 = false;
                            if (hi5Var != null) {
                                gi5Var.s.f();
                                z3 = hi5Var.a(j);
                            } else {
                                jb3 jb3Var2 = (jb3) hashMap.get(uri);
                                if (jb3Var2 != null) {
                                    z3 = jb3Var2.a(j, uri, null);
                                }
                            }
                        } else {
                            if (b != 2) {
                                fce.b(dja.j(b, "Invalid fallback selection type: "));
                                return false;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= dj5VarArr.length) {
                                    z2 = z5;
                                    i4 = -1;
                                    break;
                                }
                                dj5 dj5Var2 = dj5VarArr[i4];
                                z2 = z5;
                                jb3 jb3Var3 = (jb3) hashMap.get(uri);
                                if (dj5Var2.equals(jb3Var3 != null ? jb3Var3.a : null)) {
                                    break;
                                }
                                i4++;
                                z5 = z2;
                            }
                            if (i4 != -1 && (u = gi5Var.s.u(i4)) != -1 && gi5Var.s.p(u, j)) {
                                jb3 jb3Var4 = (jb3) hashMap.get(uri);
                                if (jb3Var4 != null ? jb3Var4.a(j, uri, null) : z2) {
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
        this.K.n(this);
        return z4;
    }

    @Override // o7a
    public final boolean d() {
        return this.Q.d();
    }

    public final ij5 e(String str, int i, dj5[] dj5VarArr, wo4[] wo4VarArr, wo4 wo4Var, List list, Map map, long j) {
        ij5 ij5Var = new ij5(str, i, this.J, new gi5(this.a, this.b, dj5VarArr, wo4VarArr, this.c, this.d, this.w, list, this.I), map, this.r, j, wo4Var, this.e, this.f, this.h, this.n, this.H ? 1 : 0, null);
        ij5Var.G(this.R);
        return ij5Var;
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
    @Override // hv6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long f(z64[] z64VarArr, boolean[] zArr, ss9[] ss9VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        ss9[] ss9VarArr2;
        int[] iArr;
        boolean z;
        ?? r9;
        gi5 gi5Var;
        int i;
        int i2;
        ss9[] ss9VarArr3;
        int i3;
        int[] iArr2;
        ij5[] ij5VarArr;
        ij5 ij5Var;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        ?? r10;
        int i7;
        z64[] z64VarArr2;
        int[] iArr3 = new int[z64VarArr.length];
        int[] iArr4 = new int[z64VarArr.length];
        int i8 = 0;
        while (true) {
            int length = z64VarArr.length;
            identityHashMap = this.s;
            if (i8 >= length) {
                break;
            }
            ss9 ss9Var = ss9VarArr[i8];
            iArr3[i8] = ss9Var == null ? -1 : ((Integer) identityHashMap.get(ss9Var)).intValue();
            iArr4[i8] = -1;
            z64 z64Var = z64VarArr[i8];
            if (z64Var != null) {
                l8f c = z64Var.c();
                int i9 = 0;
                while (true) {
                    ij5[] ij5VarArr2 = this.N;
                    if (i9 < ij5VarArr2.length) {
                        ij5 ij5Var2 = ij5VarArr2[i9];
                        ij5Var2.e();
                        if (ij5Var2.c0.b(c) != -1) {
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
        int length2 = z64VarArr.length;
        ss9[] ss9VarArr4 = new ss9[length2];
        int length3 = z64VarArr.length;
        ss9[] ss9VarArr5 = new ss9[length3];
        int length4 = z64VarArr.length;
        z64[] z64VarArr3 = new z64[length4];
        boolean z5 = false;
        ij5[] ij5VarArr3 = new ij5[this.N.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        while (i11 < this.N.length) {
            int i13 = length2;
            ?? r7 = z5;
            while (true) {
                ss9VarArr2 = ss9VarArr4;
                if (r7 >= z64VarArr.length) {
                    break;
                }
                ss9VarArr5[r7] = iArr3[r7] == i11 ? ss9VarArr[r7] : null;
                z64VarArr3[r7] = iArr4[r7] == i11 ? z64VarArr[r7] : null;
                ss9VarArr4 = ss9VarArr2;
                r7++;
            }
            ij5 ij5Var3 = this.N[i11];
            yy6 yy6Var = ij5Var3.s;
            int i14 = i11;
            gi5 gi5Var2 = ij5Var3.d;
            dj5[] dj5VarArr = gi5Var2.e;
            kb3 kb3Var = gi5Var2.g;
            ArrayList arrayList = ij5Var3.H;
            ij5Var3.e();
            int i15 = ij5Var3.Y;
            ?? r29 = ss9VarArr5;
            ?? r72 = z5;
            while (r72 < length4) {
                ej5 ej5Var = (ej5) r29[r72];
                if (ej5Var == null || (z64VarArr3[r72] != null && zArr[r72])) {
                    i7 = r72;
                    z64VarArr2 = z64VarArr3;
                } else {
                    i7 = r72;
                    ij5Var3.Y--;
                    z64VarArr2 = z64VarArr3;
                    if (ej5Var.c != -1) {
                        ij5 ij5Var4 = ej5Var.b;
                        int i16 = ej5Var.a;
                        ij5Var4.e();
                        ij5Var4.e0.getClass();
                        int i17 = ij5Var4.e0[i16];
                        if (i17 >= 0) {
                            d7i.q(ij5Var4.h0[i17]);
                            ij5Var4.h0[i17] = z5;
                        }
                        ej5Var.c = -1;
                    }
                    r29[i7] = 0;
                }
                z64VarArr3 = z64VarArr2;
                r72 = i7 + 1;
            }
            z64[] z64VarArr4 = z64VarArr3;
            boolean z7 = true;
            if (!z6) {
                if (!ij5Var3.m0) {
                    iArr = iArr3;
                } else if (i15 != 0) {
                    iArr = iArr3;
                }
                z = z5;
                z64 z64Var2 = gi5Var2.s;
                boolean z8 = z;
                z64 z64Var3 = z64Var2;
                r9 = z5;
                while (r9 < length4) {
                    int i18 = r9;
                    z64 z64Var4 = z64VarArr4[i18];
                    int i19 = length4;
                    if (z64Var4 != null) {
                        boolean z9 = z8;
                        int b = ij5Var3.c0.b(z64Var4.c());
                        if (b == ij5Var3.f0) {
                            Uri b2 = dj5VarArr[gi5Var2.s.m()].b();
                            jb3 jb3Var = (jb3) kb3Var.d.get(b2);
                            if (jb3Var != null) {
                                HashMap hashMap = jb3Var.b;
                                d7i.q(hashMap.containsKey(b2));
                                ib3 ib3Var = (ib3) hashMap.get(b2);
                                ib3Var.getClass();
                                ib3Var.x = z5;
                            }
                            gi5Var2.s = z64Var4;
                            z64Var3 = z64Var4;
                        }
                        if (r29[i18] == 0) {
                            ij5Var3.Y++;
                            ej5 ej5Var2 = new ej5(ij5Var3, b);
                            r29[i18] = ej5Var2;
                            zArr2[i18] = z7;
                            if (ij5Var3.e0 != null) {
                                ej5Var2.b();
                                int i20 = ij5Var3.e0[b];
                                if (!z9 && i20 >= 0) {
                                    hj5 hj5Var = ij5Var3.P[i20];
                                    z8 = (hj5Var.v() == 0 || hj5Var.J(j, z7)) ? false : true;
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
                if (ij5Var3.Y != 0) {
                    Uri b3 = dj5VarArr[gi5Var2.s.m()].b();
                    jb3 jb3Var2 = (jb3) kb3Var.d.get(b3);
                    if (jb3Var2 != null) {
                        HashMap hashMap2 = jb3Var2.b;
                        d7i.q(hashMap2.containsKey(b3));
                        ib3 ib3Var2 = (ib3) hashMap2.get(b3);
                        ib3Var2.getClass();
                        ib3Var2.x = false;
                    }
                    gi5Var2.o = null;
                    ij5Var3.a0 = null;
                    ij5Var3.l0 = true;
                    arrayList.clear();
                    if (yy6Var.V()) {
                        if (ij5Var3.W) {
                            for (hj5 hj5Var2 : ij5Var3.P) {
                                hj5Var2.l();
                            }
                        }
                        yy6Var.r();
                    } else {
                        ij5Var3.E();
                    }
                    gi5Var = gi5Var2;
                    i4 = i10;
                    i2 = i13;
                    ss9VarArr3 = ss9VarArr2;
                    i3 = i14;
                    z2 = z10;
                    iArr2 = iArr4;
                    ij5VarArr = ij5VarArr3;
                    ij5Var = ij5Var3;
                } else {
                    boolean z11 = true;
                    if (arrayList.isEmpty() || Objects.equals(z64Var3, z64Var2)) {
                        gi5Var = gi5Var2;
                        i = i10;
                        i2 = i13;
                        ss9VarArr3 = ss9VarArr2;
                        i3 = i14;
                        iArr2 = iArr4;
                        ij5VarArr = ij5VarArr3;
                        ij5Var = ij5Var3;
                    } else {
                        if (ij5Var3.m0) {
                            gi5Var = gi5Var2;
                            i = i10;
                            i2 = i13;
                            ss9VarArr3 = ss9VarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            ij5VarArr = ij5VarArr3;
                            ij5Var = ij5Var3;
                        } else {
                            long j2 = j < 0 ? -j : 0L;
                            ii5 y = ij5Var3.y();
                            long j3 = j2;
                            fo6[] b4 = gi5Var2.b(y, j);
                            gi5Var = gi5Var2;
                            List list = ij5Var3.I;
                            i = i10;
                            i2 = i13;
                            ss9VarArr3 = ss9VarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            ij5VarArr = ij5VarArr3;
                            ij5Var = ij5Var3;
                            z64 z64Var5 = z64Var3;
                            z64Var5.b(j, j3, -9223372036854775807L, list, b4);
                            z11 = true;
                        }
                        ij5Var.l0 = z11;
                        z3 = z11;
                        z2 = z3;
                        if (z2) {
                            i4 = i;
                        } else {
                            ij5Var.F(j, z3);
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
                ArrayList arrayList2 = ij5Var.M;
                arrayList2.clear();
                for (i5 = 0; i5 < i4; i5++) {
                    ?? r8 = r29[i5];
                    if (r8 != 0) {
                        arrayList2.add((ej5) r8);
                    }
                }
                ij5Var.m0 = true;
                i6 = 0;
                z4 = false;
                while (i6 < z64VarArr.length) {
                    ?? r82 = r29[i6];
                    int i23 = i3;
                    if (iArr2[i6] == i23) {
                        r82.getClass();
                        r10 = ss9VarArr3;
                        r10[i6] = r82;
                        identityHashMap.put(r82, Integer.valueOf(i23));
                        z4 = true;
                    } else {
                        r10 = ss9VarArr3;
                        if (iArr[i6] == i23) {
                            d7i.q(r82 == 0);
                        }
                    }
                    i6++;
                    ss9VarArr3 = r10;
                    i3 = i23;
                }
                ss9[] ss9VarArr6 = ss9VarArr3;
                int i24 = i3;
                if (!z4) {
                    int i25 = i12;
                    ij5VarArr[i25] = ij5Var;
                    i12 = i25 + 1;
                    if (i25 == 0) {
                        gi5Var.m = true;
                        if (!z2) {
                            ij5[] ij5VarArr4 = this.O;
                            if (ij5VarArr4.length != 0 && ij5Var == ij5VarArr4[0]) {
                            }
                        }
                        ((SparseArray) this.w.b).clear();
                        z6 = true;
                    } else {
                        gi5Var.m = i24 < this.P;
                    }
                }
                i11 = i24 + 1;
                iArr4 = iArr2;
                iArr3 = iArr;
                ij5VarArr3 = ij5VarArr;
                ss9VarArr5 = r29;
                z64VarArr3 = z64VarArr4;
                length2 = i2;
                z5 = false;
                i10 = i4;
                ss9VarArr4 = ss9VarArr6;
                length4 = i21;
            }
            iArr = iArr3;
            z = true;
            z64 z64Var22 = gi5Var2.s;
            boolean z82 = z;
            z64 z64Var32 = z64Var22;
            r9 = z5;
            while (r9 < length4) {
            }
            int i212 = length4;
            boolean z102 = z82;
            if (ij5Var3.Y != 0) {
            }
            ArrayList arrayList22 = ij5Var.M;
            arrayList22.clear();
            while (i5 < i4) {
            }
            ij5Var.m0 = true;
            i6 = 0;
            z4 = false;
            while (i6 < z64VarArr.length) {
            }
            ss9[] ss9VarArr62 = ss9VarArr3;
            int i242 = i3;
            if (!z4) {
            }
            i11 = i242 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            ij5VarArr3 = ij5VarArr;
            ss9VarArr5 = r29;
            z64VarArr3 = z64VarArr4;
            length2 = i2;
            z5 = false;
            i10 = i4;
            ss9VarArr4 = ss9VarArr62;
            length4 = i212;
        }
        boolean z12 = z5;
        System.arraycopy(ss9VarArr4, z12 ? 1 : 0, ss9VarArr, z12 ? 1 : 0, length2);
        ij5[] ij5VarArr5 = (ij5[]) ojf.Z(i12, ij5VarArr3);
        this.O = ij5VarArr5;
        da9 r = xp5.r(ij5VarArr5);
        AbstractList b5 = z2i.b(r, new p41((byte) 8));
        this.x.getClass();
        this.Q = new uq2(r, b5);
        return j;
    }

    @Override // o7a
    public final long h() {
        return this.Q.h();
    }

    @Override // hv6
    public final long i(long j, ry9 ry9Var) {
        ij5[] ij5VarArr = this.O;
        int length = ij5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            ij5 ij5Var = ij5VarArr[i];
            if (ij5Var.U == 2) {
                gi5 gi5Var = ij5Var.d;
                kb3 kb3Var = gi5Var.g;
                int d = gi5Var.s.d();
                dj5[] dj5VarArr = gi5Var.e;
                si5 b = (d >= dj5VarArr.length || d == -1) ? null : kb3Var.b(dj5VarArr[gi5Var.s.m()].b(), true);
                if (b != null) {
                    xp5 xp5Var = b.r;
                    if (!xp5Var.isEmpty()) {
                        long j2 = b.h - kb3Var.P;
                        long j3 = j - j2;
                        int d2 = ojf.d(xp5Var, Long.valueOf(j3), true);
                        long j4 = ((pi5) xp5Var.get(d2)).e;
                        return ry9Var.a(j3, j4, (!b.c || d2 == xp5Var.size() - 1) ? j4 : ((pi5) xp5Var.get(d2 + 1)).e) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // hv6
    public final void k() {
        for (ij5 ij5Var : this.N) {
            ij5Var.C();
            if (ij5Var.n0 && !ij5Var.X) {
                throw u18.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // hv6
    public final long l(long j) {
        ij5[] ij5VarArr = this.O;
        if (ij5VarArr.length > 0) {
            boolean F = ij5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                ij5[] ij5VarArr2 = this.O;
                if (i >= ij5VarArr2.length) {
                    break;
                }
                ij5VarArr2[i].F(j, F);
                i++;
            }
            if (F) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override // hv6
    public final void m(long j) {
        for (ij5 ij5Var : this.O) {
            if (ij5Var.W && !ij5Var.A()) {
                int length = ij5Var.P.length;
                for (int i = 0; i < length; i++) {
                    ij5Var.P[i].k(j, ij5Var.h0[i]);
                }
            }
        }
    }

    @Override // hv6
    public final long p() {
        return -9223372036854775807L;
    }

    @Override // hv6
    public final void q(gv6 gv6Var, long j) {
        String str;
        gb3 gb3Var;
        boolean z;
        Map map;
        ij5[] ij5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        xp5 xp5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.K = gv6Var;
        kb3 kb3Var = this.b;
        kb3Var.e.add(this);
        wi5 wi5Var = kb3Var.w;
        wi5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        xp5 c = kb3Var.c(0);
        c.getClass();
        xp5 c2 = kb3Var.c(2);
        c2.getClass();
        xp5 c3 = kb3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.L = 0;
        ArrayList arrayList3 = new ArrayList();
        gb3 gb3Var2 = this.a;
        boolean z4 = this.y;
        if (isEmpty) {
            str = "ID3";
            gb3Var = gb3Var2;
            z = z4;
            map = map3;
        } else {
            wo4 wo4Var = wi5Var.j;
            List list2 = wi5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                wo4 wo4Var2 = ((dj5) c.get(i6)).a.a;
                int i7 = wo4Var2.B;
                String str2 = wo4Var2.l;
                if (i7 > 0 || ojf.y(2, str2) != null) {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                } else if (ojf.y(1, str2) != null) {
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
            dj5[] dj5VarArr = new dj5[i3];
            wo4[] wo4VarArr = new wo4[i3];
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
                    dj5 dj5Var = (dj5) c.get(i11);
                    dj5VarArr[i10] = dj5Var;
                    wo4VarArr[i10] = dj5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = wo4VarArr[0].l;
            int x = ojf.x(2, str3);
            int x2 = ojf.x(1, str3);
            boolean z6 = (x2 == 1 || (x2 == 0 && c2.isEmpty())) && x <= 1 && x2 + x > 0;
            z = z4;
            ij5 e = e("main", (z5 || x2 <= 0) ? 0 : 1, dj5VarArr, wo4VarArr, wo4Var, list3, map3, j);
            arrayList3.add(e);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (x > 0) {
                    wo4[] wo4VarArr2 = new wo4[i3];
                    int i12 = 0;
                    while (i12 < i3) {
                        wo4 wo4Var3 = wo4VarArr[i12];
                        wo4[] wo4VarArr3 = wo4VarArr;
                        String y = ojf.y(2, wo4Var3.l);
                        String d = ch7.d(y);
                        vo4 vo4Var = new vo4();
                        vo4Var.a = wo4Var3.a;
                        vo4Var.b = wo4Var3.b;
                        vo4Var.c = xp5.q(wo4Var3.c);
                        vo4Var.r = ch7.n(wo4Var3.s);
                        vo4Var.s = ch7.n(d);
                        vo4Var.k = y;
                        vo4Var.l = wo4Var3.m;
                        vo4Var.i = wo4Var3.i;
                        vo4Var.j = wo4Var3.j;
                        vo4Var.z = wo4Var3.A;
                        vo4Var.A = wo4Var3.B;
                        vo4Var.a(wo4Var3.F);
                        vo4Var.e = wo4Var3.e;
                        vo4Var.f = wo4Var3.f;
                        vo4Var.K = wo4Var3.L;
                        wo4VarArr2[i12] = new wo4(vo4Var);
                        i12++;
                        wo4VarArr = wo4VarArr3;
                        map3 = map3;
                    }
                    wo4[] wo4VarArr4 = wo4VarArr;
                    map = map3;
                    arrayList4.add(new l8f("main", wo4VarArr2));
                    if (x2 > 0 && (wo4Var != null || c2.isEmpty())) {
                        vo4 a = j(wo4VarArr4[0], wo4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new l8f("main:audio", new wo4(a)));
                    }
                    if (list3 != null) {
                        for (int i13 = 0; i13 < list3.size(); i13++) {
                            String j2 = dja.j(i13, "main:cc:");
                            vo4 a2 = gb3Var2.e((wo4) list3.get(i13)).a();
                            a2.m = "main";
                            arrayList4.add(new l8f(j2, new wo4(a2)));
                        }
                    }
                    gb3Var = gb3Var2;
                } else {
                    map = map3;
                    gb3Var = gb3Var2;
                    wo4[] wo4VarArr5 = new wo4[i3];
                    for (int i14 = 0; i14 < i3; i14++) {
                        wo4VarArr5[i14] = j(wo4VarArr[i14], wo4Var, true);
                    }
                    arrayList4.add(new l8f("main", wo4VarArr5));
                }
                vo4 vo4Var2 = new vo4();
                str = "ID3";
                vo4Var2.a = str;
                vo4Var2.s = ch7.n("application/id3");
                vo4Var2.m = "main";
                l8f l8fVar = new l8f("main:id3", new wo4(vo4Var2));
                arrayList4.add(l8fVar);
                e.D((l8f[]) arrayList4.toArray(new l8f[0]), arrayList4.indexOf(l8fVar));
            } else {
                map = map3;
                str = "ID3";
                gb3Var = gb3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i15 = 0;
        while (i15 < c2.size()) {
            String str4 = ((dj5) c2.get(i15)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i16 = 0; i16 < c2.size(); i16++) {
                    if (str4.equals(((dj5) c2.get(i16)).a.c)) {
                        dj5 dj5Var2 = (dj5) c2.get(i16);
                        wo4 wo4Var4 = dj5Var2.a.a;
                        arrayList5.add(dj5Var2);
                        arrayList6.add(wo4Var4);
                        z7 &= ojf.x(1, wo4Var4.l) == 1;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = ojf.a;
                arrayList = arrayList5;
                i2 = i15;
                xp5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                ij5 e2 = e(concat, 1, (dj5[]) arrayList5.toArray(new dj5[0]), (wo4[]) arrayList6.toArray(new wo4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(e2);
                if (z && z7) {
                    String concat2 = concat.concat(":id3");
                    vo4 vo4Var3 = new vo4();
                    vo4Var3.a = str;
                    vo4Var3.s = ch7.n("application/id3");
                    vo4Var3.m = concat;
                    e2.D(new l8f[]{new l8f(concat, (wo4[]) arrayList2.toArray(new wo4[0])), new l8f(concat2, new wo4(vo4Var3))}, 1);
                }
            } else {
                arrayList = arrayList5;
                i2 = i15;
                xp5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            }
            i15 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = xp5Var;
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
            String str6 = ((dj5) c3.get(i17)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i18 = 0; i18 < c3.size(); i18++) {
                    if (str6.equals(((dj5) c3.get(i18)).a.c)) {
                        dj5 dj5Var3 = (dj5) c3.get(i18);
                        arrayList7.add(dj5Var3);
                        arrayList8.add(dj5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                wo4[] wo4VarArr6 = (wo4[]) arrayList8.toArray(new wo4[0]);
                String str7 = ojf.a;
                dj5[] dj5VarArr2 = (dj5[]) arrayList7.toArray(new dj5[0]);
                sn4 sn4Var = xp5.b;
                i = i17;
                ij5 e3 = e(concat3, 3, dj5VarArr2, wo4VarArr6, null, da9.e, map4, j);
                arrayList3.add(e3);
                int length = wo4VarArr6.length;
                wo4[] wo4VarArr7 = new wo4[length];
                for (int i19 = 0; i19 < length; i19++) {
                    wo4VarArr7[i19] = gb3Var.e(wo4VarArr6[i19]);
                }
                e3.D(new l8f[]{new l8f(concat3, wo4VarArr7)}, new int[0]);
            } else {
                i = i17;
            }
            i17 = i + 1;
        }
        ij5[] ij5VarArr2 = (ij5[]) arrayList3.toArray(new ij5[0]);
        this.N = ij5VarArr2;
        this.L = ij5VarArr2.length;
        int i20 = 0;
        while (true) {
            int i21 = this.P;
            ij5VarArr = this.N;
            if (i20 >= i21) {
                break;
            }
            ij5VarArr[i20].d.m = true;
            i20++;
        }
        for (ij5 ij5Var : ij5VarArr) {
            if (!ij5Var.X) {
                fc6 fc6Var = new fc6();
                fc6Var.a = ij5Var.j0;
                ij5Var.s(new gc6(fc6Var));
            }
        }
        this.O = this.N;
    }

    @Override // hv6
    public final m8f r() {
        m8f m8fVar = this.M;
        m8fVar.getClass();
        return m8fVar;
    }

    @Override // o7a
    public final boolean s(gc6 gc6Var) {
        if (this.M != null) {
            return this.Q.s(gc6Var);
        }
        for (ij5 ij5Var : this.N) {
            if (!ij5Var.X) {
                fc6 fc6Var = new fc6();
                fc6Var.a = ij5Var.j0;
                ij5Var.s(new gc6(fc6Var));
            }
        }
        return false;
    }

    @Override // o7a
    public final long t() {
        return this.Q.t();
    }

    @Override // o7a
    public final void u(long j) {
        this.Q.u(j);
    }

    @Override // hv6
    public final void g() {
    }
}
