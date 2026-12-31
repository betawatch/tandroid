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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hk5 implements px6, zk5 {
    public final boolean H;
    public final sl8 I;
    public final ej4 J = new ej4(this, 8);
    public ox6 K;
    public int L;
    public j8f M;
    public gl5[] N;
    public gl5[] O;
    public int P;
    public qr2 Q;
    public long R;
    public final kc3 a;
    public final oc3 b;
    public final tq9 c;
    public final l9f d;
    public final pt3 e;
    public final mt3 f;
    public final rfi h;
    public final yq n;
    public final oh2 r;
    public final IdentityHashMap s;
    public final m59 w;
    public final fk7 x;
    public final boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public hk5(kc3 kc3Var, oc3 oc3Var, tq9 tq9Var, l9f l9fVar, pt3 pt3Var, mt3 mt3Var, rfi rfiVar, yq yqVar, oh2 oh2Var, fk7 fk7Var, boolean z, int i, sl8 sl8Var) {
        this.a = kc3Var;
        this.b = oc3Var;
        this.c = tq9Var;
        this.d = l9fVar;
        this.e = pt3Var;
        this.f = mt3Var;
        this.h = rfiVar;
        this.n = yqVar;
        this.r = oh2Var;
        this.x = fk7Var;
        this.y = z;
        this.H = i;
        this.I = sl8Var;
        fk7Var.getClass();
        mp4 mp4Var = vr5.b;
        wd9 wd9Var = wd9.e;
        this.Q = new qr2(wd9Var, wd9Var);
        this.s = new IdentityHashMap();
        this.w = new m59((byte) 21);
        this.N = new gl5[0];
        this.O = new gl5[0];
        this.R = Long.MIN_VALUE;
    }

    public static qq4 j(qq4 qq4Var, qq4 qq4Var2, boolean z) {
        ij7 ij7Var;
        int i;
        String str;
        String str2;
        vr5 vr5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        mp4 mp4Var = vr5.b;
        wd9 wd9Var = wd9.e;
        int i5 = -1;
        if (qq4Var2 != null) {
            str2 = qq4Var2.l;
            ij7Var = qq4Var2.m;
            i2 = qq4Var2.N;
            i = qq4Var2.e;
            i3 = qq4Var2.f;
            str = qq4Var2.d;
            str3 = qq4Var2.b;
            vr5Var = qq4Var2.c;
        } else {
            String y = pjf.y(1, qq4Var.l);
            ij7Var = qq4Var.m;
            if (z) {
                i2 = qq4Var.N;
                i = qq4Var.e;
                i3 = qq4Var.f;
                str = qq4Var.d;
                str3 = qq4Var.b;
                str2 = y;
                vr5Var = qq4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = y;
                vr5Var = wd9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = rj7.d(str2);
        if (z) {
            int i6 = qq4Var.i;
            i5 = qq4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        pq4 pq4Var = new pq4();
        pq4Var.a = qq4Var.a;
        pq4Var.b = str3;
        pq4Var.c = vr5.q(vr5Var);
        pq4Var.r = rj7.n(qq4Var.s);
        pq4Var.s = rj7.n(d);
        pq4Var.k = str2;
        pq4Var.l = ij7Var;
        pq4Var.i = i4;
        pq4Var.j = i5;
        pq4Var.M = i2;
        pq4Var.e = i;
        pq4Var.f = i3;
        pq4Var.d = str;
        return new qq4(pq4Var);
    }

    @Override // zk5
    public final void a() {
        for (gl5 gl5Var : this.N) {
            f17 f17Var = gl5Var.s;
            ek5 ek5Var = gl5Var.d;
            ArrayList arrayList = gl5Var.H;
            if (!arrayList.isEmpty()) {
                gk5 gk5Var = (gk5) m1i.c(arrayList);
                int c = ek5Var.c(gk5Var);
                int i = gk5Var.I;
                if (c == 1) {
                    if (!gk5Var.h()) {
                        a7i.q(i != -1);
                        qk5 b = ek5Var.g.b(gk5Var.y, false);
                        b.getClass();
                        vr5 vr5Var = b.r;
                        int i2 = (int) (gk5Var.s - b.k);
                        gk5Var.e0 = i2 < 0 ? 0L : ((lk5) (i2 < vr5Var.size() ? ((nk5) vr5Var.get(i2)).y : b.s).get(i)).c;
                    }
                } else if (c == 0) {
                    gl5Var.L.post(new b85(gl5Var, gk5Var, (byte) 14));
                } else if (c == 2 && !gl5Var.n0 && f17Var.R()) {
                    f17Var.o();
                }
            }
        }
        this.K.r(this);
    }

    @Override // px6
    public final long b(long j) {
        this.R = j;
        for (gl5 gl5Var : this.N) {
            gl5Var.H(j);
        }
        return j;
    }

    @Override // zk5
    public final boolean c(Uri uri, pe peVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        sd6 sd6Var;
        int u;
        gl5[] gl5VarArr = this.N;
        int length = gl5VarArr.length;
        int i2 = 0;
        boolean z4 = false;
        while (i2 < length) {
            gl5 gl5Var = gl5VarArr[i2];
            ek5 ek5Var = gl5Var.d;
            bl5[] bl5VarArr = ek5Var.e;
            HashMap hashMap = ek5Var.g.d;
            int length2 = bl5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                bl5 bl5Var = bl5VarArr[i3];
                nc3 nc3Var = (nc3) hashMap.get(uri);
                if (bl5Var.equals(nc3Var != null ? nc3Var.a : null)) {
                    if (z) {
                        sd6Var = null;
                    } else {
                        rd6 a = ek5Var.a(uri);
                        gl5Var.r.getClass();
                        sd6Var = rfi.d(a, peVar);
                    }
                    ek5Var.p = uri;
                    if (sd6Var != null) {
                        byte b = sd6Var.a;
                        fk5 fk5Var = ek5Var.h;
                        if (fk5Var == null || !fk5Var.k) {
                            fk5Var = null;
                        }
                        i = i2;
                        boolean z5 = false;
                        long j = sd6Var.b;
                        if (b == 1) {
                            z2 = false;
                            if (fk5Var != null) {
                                ek5Var.s.f();
                                z3 = fk5Var.a(j);
                            } else {
                                nc3 nc3Var2 = (nc3) hashMap.get(uri);
                                if (nc3Var2 != null) {
                                    z3 = nc3Var2.a(j, uri, null);
                                }
                            }
                        } else {
                            if (b != 2) {
                                une.b(loa.k(b, "Invalid fallback selection type: "));
                                return false;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= bl5VarArr.length) {
                                    z2 = z5;
                                    i4 = -1;
                                    break;
                                }
                                bl5 bl5Var2 = bl5VarArr[i4];
                                z2 = z5;
                                nc3 nc3Var3 = (nc3) hashMap.get(uri);
                                if (bl5Var2.equals(nc3Var3 != null ? nc3Var3.a : null)) {
                                    break;
                                }
                                i4++;
                                z5 = z2;
                            }
                            if (i4 != -1 && (u = ek5Var.s.u(i4)) != -1 && ek5Var.s.p(u, j)) {
                                nc3 nc3Var4 = (nc3) hashMap.get(uri);
                                if (nc3Var4 != null ? nc3Var4.a(j, uri, null) : z2) {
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
        this.K.r(this);
        return z4;
    }

    @Override // bca
    public final boolean d() {
        return this.Q.d();
    }

    public final gl5 e(String str, int i, bl5[] bl5VarArr, qq4[] qq4VarArr, qq4 qq4Var, List list, Map map, long j) {
        gl5 gl5Var = new gl5(str, i, this.J, new ek5(this.a, this.b, bl5VarArr, qq4VarArr, this.c, this.d, this.w, list, this.I), map, this.r, j, qq4Var, this.e, this.f, this.h, this.n, this.H ? 1 : 0, null);
        gl5Var.H(this.R);
        return gl5Var;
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
    @Override // px6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long f(r84[] r84VarArr, boolean[] zArr, ax9[] ax9VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        ax9[] ax9VarArr2;
        int[] iArr;
        boolean z;
        ?? r9;
        ek5 ek5Var;
        int i;
        int i2;
        ax9[] ax9VarArr3;
        int i3;
        int[] iArr2;
        gl5[] gl5VarArr;
        gl5 gl5Var;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        ?? r10;
        int i7;
        r84[] r84VarArr2;
        int[] iArr3 = new int[r84VarArr.length];
        int[] iArr4 = new int[r84VarArr.length];
        int i8 = 0;
        while (true) {
            int length = r84VarArr.length;
            identityHashMap = this.s;
            if (i8 >= length) {
                break;
            }
            ax9 ax9Var = ax9VarArr[i8];
            iArr3[i8] = ax9Var == null ? -1 : ((Integer) identityHashMap.get(ax9Var)).intValue();
            iArr4[i8] = -1;
            r84 r84Var = r84VarArr[i8];
            if (r84Var != null) {
                i8f c = r84Var.c();
                int i9 = 0;
                while (true) {
                    gl5[] gl5VarArr2 = this.N;
                    if (i9 < gl5VarArr2.length) {
                        gl5 gl5Var2 = gl5VarArr2[i9];
                        gl5Var2.c();
                        if (gl5Var2.c0.b(c) != -1) {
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
        int length2 = r84VarArr.length;
        ax9[] ax9VarArr4 = new ax9[length2];
        int length3 = r84VarArr.length;
        ax9[] ax9VarArr5 = new ax9[length3];
        int length4 = r84VarArr.length;
        r84[] r84VarArr3 = new r84[length4];
        boolean z5 = false;
        gl5[] gl5VarArr3 = new gl5[this.N.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        while (i11 < this.N.length) {
            int i13 = length2;
            ?? r7 = z5;
            while (true) {
                ax9VarArr2 = ax9VarArr4;
                if (r7 >= r84VarArr.length) {
                    break;
                }
                ax9VarArr5[r7] = iArr3[r7] == i11 ? ax9VarArr[r7] : null;
                r84VarArr3[r7] = iArr4[r7] == i11 ? r84VarArr[r7] : null;
                ax9VarArr4 = ax9VarArr2;
                r7++;
            }
            gl5 gl5Var3 = this.N[i11];
            f17 f17Var = gl5Var3.s;
            int i14 = i11;
            ek5 ek5Var2 = gl5Var3.d;
            bl5[] bl5VarArr = ek5Var2.e;
            oc3 oc3Var = ek5Var2.g;
            ArrayList arrayList = gl5Var3.H;
            gl5Var3.c();
            int i15 = gl5Var3.Y;
            ?? r29 = ax9VarArr5;
            ?? r72 = z5;
            while (r72 < length4) {
                cl5 cl5Var = (cl5) r29[r72];
                if (cl5Var == null || (r84VarArr3[r72] != null && zArr[r72])) {
                    i7 = r72;
                    r84VarArr2 = r84VarArr3;
                } else {
                    i7 = r72;
                    gl5Var3.Y--;
                    r84VarArr2 = r84VarArr3;
                    if (cl5Var.c != -1) {
                        gl5 gl5Var4 = cl5Var.b;
                        int i16 = cl5Var.a;
                        gl5Var4.c();
                        gl5Var4.e0.getClass();
                        int i17 = gl5Var4.e0[i16];
                        if (i17 >= 0) {
                            a7i.q(gl5Var4.h0[i17]);
                            gl5Var4.h0[i17] = z5;
                        }
                        cl5Var.c = -1;
                    }
                    r29[i7] = 0;
                }
                r84VarArr3 = r84VarArr2;
                r72 = i7 + 1;
            }
            r84[] r84VarArr4 = r84VarArr3;
            boolean z7 = true;
            if (!z6) {
                if (!gl5Var3.m0) {
                    iArr = iArr3;
                } else if (i15 != 0) {
                    iArr = iArr3;
                }
                z = z5;
                r84 r84Var2 = ek5Var2.s;
                boolean z8 = z;
                r84 r84Var3 = r84Var2;
                r9 = z5;
                while (r9 < length4) {
                    int i18 = r9;
                    r84 r84Var4 = r84VarArr4[i18];
                    int i19 = length4;
                    if (r84Var4 != null) {
                        boolean z9 = z8;
                        int b = gl5Var3.c0.b(r84Var4.c());
                        if (b == gl5Var3.f0) {
                            Uri b2 = bl5VarArr[ek5Var2.s.m()].b();
                            nc3 nc3Var = (nc3) oc3Var.d.get(b2);
                            if (nc3Var != null) {
                                HashMap hashMap = nc3Var.b;
                                a7i.q(hashMap.containsKey(b2));
                                mc3 mc3Var = (mc3) hashMap.get(b2);
                                mc3Var.getClass();
                                mc3Var.x = z5;
                            }
                            ek5Var2.s = r84Var4;
                            r84Var3 = r84Var4;
                        }
                        if (r29[i18] == 0) {
                            gl5Var3.Y++;
                            cl5 cl5Var2 = new cl5(gl5Var3, b);
                            r29[i18] = cl5Var2;
                            zArr2[i18] = z7;
                            if (gl5Var3.e0 != null) {
                                cl5Var2.b();
                                int i20 = gl5Var3.e0[b];
                                if (!z9 && i20 >= 0) {
                                    fl5 fl5Var = gl5Var3.P[i20];
                                    z8 = (fl5Var.v() == 0 || fl5Var.J(j, z7)) ? false : true;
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
                if (gl5Var3.Y != 0) {
                    Uri b3 = bl5VarArr[ek5Var2.s.m()].b();
                    nc3 nc3Var2 = (nc3) oc3Var.d.get(b3);
                    if (nc3Var2 != null) {
                        HashMap hashMap2 = nc3Var2.b;
                        a7i.q(hashMap2.containsKey(b3));
                        mc3 mc3Var2 = (mc3) hashMap2.get(b3);
                        mc3Var2.getClass();
                        mc3Var2.x = false;
                    }
                    ek5Var2.o = null;
                    gl5Var3.a0 = null;
                    gl5Var3.l0 = true;
                    arrayList.clear();
                    if (f17Var.R()) {
                        if (gl5Var3.W) {
                            for (fl5 fl5Var2 : gl5Var3.P) {
                                fl5Var2.l();
                            }
                        }
                        f17Var.o();
                    } else {
                        gl5Var3.F();
                    }
                    ek5Var = ek5Var2;
                    i4 = i10;
                    i2 = i13;
                    ax9VarArr3 = ax9VarArr2;
                    i3 = i14;
                    z2 = z10;
                    iArr2 = iArr4;
                    gl5VarArr = gl5VarArr3;
                    gl5Var = gl5Var3;
                } else {
                    boolean z11 = true;
                    if (arrayList.isEmpty() || Objects.equals(r84Var3, r84Var2)) {
                        ek5Var = ek5Var2;
                        i = i10;
                        i2 = i13;
                        ax9VarArr3 = ax9VarArr2;
                        i3 = i14;
                        iArr2 = iArr4;
                        gl5VarArr = gl5VarArr3;
                        gl5Var = gl5Var3;
                    } else {
                        if (gl5Var3.m0) {
                            ek5Var = ek5Var2;
                            i = i10;
                            i2 = i13;
                            ax9VarArr3 = ax9VarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            gl5VarArr = gl5VarArr3;
                            gl5Var = gl5Var3;
                        } else {
                            long j2 = j < 0 ? -j : 0L;
                            gk5 y = gl5Var3.y();
                            long j3 = j2;
                            lq6[] b4 = ek5Var2.b(y, j);
                            ek5Var = ek5Var2;
                            List list = gl5Var3.I;
                            i = i10;
                            i2 = i13;
                            ax9VarArr3 = ax9VarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            gl5VarArr = gl5VarArr3;
                            gl5Var = gl5Var3;
                            r84 r84Var5 = r84Var3;
                            r84Var5.b(j, j3, -9223372036854775807L, list, b4);
                            z11 = true;
                        }
                        gl5Var.l0 = z11;
                        z3 = z11;
                        z2 = z3;
                        if (z2) {
                            i4 = i;
                        } else {
                            gl5Var.G(j, z3);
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
                ArrayList arrayList2 = gl5Var.M;
                arrayList2.clear();
                for (i5 = 0; i5 < i4; i5++) {
                    ?? r8 = r29[i5];
                    if (r8 != 0) {
                        arrayList2.add((cl5) r8);
                    }
                }
                gl5Var.m0 = true;
                i6 = 0;
                z4 = false;
                while (i6 < r84VarArr.length) {
                    ?? r82 = r29[i6];
                    int i23 = i3;
                    if (iArr2[i6] == i23) {
                        r82.getClass();
                        r10 = ax9VarArr3;
                        r10[i6] = r82;
                        identityHashMap.put(r82, Integer.valueOf(i23));
                        z4 = true;
                    } else {
                        r10 = ax9VarArr3;
                        if (iArr[i6] == i23) {
                            a7i.q(r82 == 0);
                        }
                    }
                    i6++;
                    ax9VarArr3 = r10;
                    i3 = i23;
                }
                ax9[] ax9VarArr6 = ax9VarArr3;
                int i24 = i3;
                if (!z4) {
                    int i25 = i12;
                    gl5VarArr[i25] = gl5Var;
                    i12 = i25 + 1;
                    if (i25 == 0) {
                        ek5Var.m = true;
                        if (!z2) {
                            gl5[] gl5VarArr4 = this.O;
                            if (gl5VarArr4.length != 0 && gl5Var == gl5VarArr4[0]) {
                            }
                        }
                        ((SparseArray) this.w.b).clear();
                        z6 = true;
                    } else {
                        ek5Var.m = i24 < this.P;
                    }
                }
                i11 = i24 + 1;
                iArr4 = iArr2;
                iArr3 = iArr;
                gl5VarArr3 = gl5VarArr;
                ax9VarArr5 = r29;
                r84VarArr3 = r84VarArr4;
                length2 = i2;
                z5 = false;
                i10 = i4;
                ax9VarArr4 = ax9VarArr6;
                length4 = i21;
            }
            iArr = iArr3;
            z = true;
            r84 r84Var22 = ek5Var2.s;
            boolean z82 = z;
            r84 r84Var32 = r84Var22;
            r9 = z5;
            while (r9 < length4) {
            }
            int i212 = length4;
            boolean z102 = z82;
            if (gl5Var3.Y != 0) {
            }
            ArrayList arrayList22 = gl5Var.M;
            arrayList22.clear();
            while (i5 < i4) {
            }
            gl5Var.m0 = true;
            i6 = 0;
            z4 = false;
            while (i6 < r84VarArr.length) {
            }
            ax9[] ax9VarArr62 = ax9VarArr3;
            int i242 = i3;
            if (!z4) {
            }
            i11 = i242 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            gl5VarArr3 = gl5VarArr;
            ax9VarArr5 = r29;
            r84VarArr3 = r84VarArr4;
            length2 = i2;
            z5 = false;
            i10 = i4;
            ax9VarArr4 = ax9VarArr62;
            length4 = i212;
        }
        boolean z12 = z5;
        System.arraycopy(ax9VarArr4, z12 ? 1 : 0, ax9VarArr, z12 ? 1 : 0, length2);
        gl5[] gl5VarArr5 = (gl5[]) pjf.Z(i12, gl5VarArr3);
        this.O = gl5VarArr5;
        wd9 r = vr5.r(gl5VarArr5);
        AbstractList b5 = w2i.b(r, new v41((byte) 8));
        this.x.getClass();
        this.Q = new qr2(r, b5);
        return j;
    }

    @Override // bca
    public final long h() {
        return this.Q.h();
    }

    @Override // px6
    public final long i(long j, b3a b3aVar) {
        gl5[] gl5VarArr = this.O;
        int length = gl5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            gl5 gl5Var = gl5VarArr[i];
            if (gl5Var.U == 2) {
                ek5 ek5Var = gl5Var.d;
                oc3 oc3Var = ek5Var.g;
                int d = ek5Var.s.d();
                bl5[] bl5VarArr = ek5Var.e;
                qk5 b = (d >= bl5VarArr.length || d == -1) ? null : oc3Var.b(bl5VarArr[ek5Var.s.m()].b(), true);
                if (b != null) {
                    vr5 vr5Var = b.r;
                    if (!vr5Var.isEmpty()) {
                        long j2 = b.h - oc3Var.P;
                        long j3 = j - j2;
                        int d2 = pjf.d(vr5Var, Long.valueOf(j3), true);
                        long j4 = ((nk5) vr5Var.get(d2)).e;
                        return b3aVar.a(j3, j4, (!b.c || d2 == vr5Var.size() - 1) ? j4 : ((nk5) vr5Var.get(d2 + 1)).e) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // px6
    public final void k() {
        for (gl5 gl5Var : this.N) {
            gl5Var.D();
            if (gl5Var.n0 && !gl5Var.X) {
                throw k48.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // px6
    public final long l(long j) {
        gl5[] gl5VarArr = this.O;
        if (gl5VarArr.length > 0) {
            boolean G = gl5VarArr[0].G(j, false);
            int i = 1;
            while (true) {
                gl5[] gl5VarArr2 = this.O;
                if (i >= gl5VarArr2.length) {
                    break;
                }
                gl5VarArr2[i].G(j, G);
                i++;
            }
            if (G) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override // px6
    public final void m(long j) {
        for (gl5 gl5Var : this.O) {
            if (gl5Var.W && !gl5Var.B()) {
                int length = gl5Var.P.length;
                for (int i = 0; i < length; i++) {
                    gl5Var.P[i].k(j, gl5Var.h0[i]);
                }
            }
        }
    }

    @Override // px6
    public final long o() {
        return -9223372036854775807L;
    }

    @Override // px6
    public final void q(ox6 ox6Var, long j) {
        String str;
        kc3 kc3Var;
        boolean z;
        Map map;
        gl5[] gl5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        vr5 vr5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.K = ox6Var;
        oc3 oc3Var = this.b;
        oc3Var.e.add(this);
        uk5 uk5Var = oc3Var.w;
        uk5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        vr5 c = oc3Var.c(0);
        c.getClass();
        vr5 c2 = oc3Var.c(2);
        c2.getClass();
        vr5 c3 = oc3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.L = 0;
        ArrayList arrayList3 = new ArrayList();
        kc3 kc3Var2 = this.a;
        boolean z4 = this.y;
        if (isEmpty) {
            str = "ID3";
            kc3Var = kc3Var2;
            z = z4;
            map = map3;
        } else {
            qq4 qq4Var = uk5Var.j;
            List list2 = uk5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                qq4 qq4Var2 = ((bl5) c.get(i6)).a.a;
                int i7 = qq4Var2.B;
                String str2 = qq4Var2.l;
                if (i7 > 0 || pjf.y(2, str2) != null) {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                } else if (pjf.y(1, str2) != null) {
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
            bl5[] bl5VarArr = new bl5[i3];
            qq4[] qq4VarArr = new qq4[i3];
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
                    bl5 bl5Var = (bl5) c.get(i11);
                    bl5VarArr[i10] = bl5Var;
                    qq4VarArr[i10] = bl5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = qq4VarArr[0].l;
            int x = pjf.x(2, str3);
            int x2 = pjf.x(1, str3);
            boolean z6 = (x2 == 1 || (x2 == 0 && c2.isEmpty())) && x <= 1 && x2 + x > 0;
            z = z4;
            gl5 e = e("main", (z5 || x2 <= 0) ? 0 : 1, bl5VarArr, qq4VarArr, qq4Var, list3, map3, j);
            arrayList3.add(e);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (x > 0) {
                    qq4[] qq4VarArr2 = new qq4[i3];
                    int i12 = 0;
                    while (i12 < i3) {
                        qq4 qq4Var3 = qq4VarArr[i12];
                        qq4[] qq4VarArr3 = qq4VarArr;
                        String y = pjf.y(2, qq4Var3.l);
                        String d = rj7.d(y);
                        pq4 pq4Var = new pq4();
                        pq4Var.a = qq4Var3.a;
                        pq4Var.b = qq4Var3.b;
                        pq4Var.c = vr5.q(qq4Var3.c);
                        pq4Var.r = rj7.n(qq4Var3.s);
                        pq4Var.s = rj7.n(d);
                        pq4Var.k = y;
                        pq4Var.l = qq4Var3.m;
                        pq4Var.i = qq4Var3.i;
                        pq4Var.j = qq4Var3.j;
                        pq4Var.z = qq4Var3.A;
                        pq4Var.A = qq4Var3.B;
                        pq4Var.a(qq4Var3.F);
                        pq4Var.e = qq4Var3.e;
                        pq4Var.f = qq4Var3.f;
                        pq4Var.K = qq4Var3.L;
                        qq4VarArr2[i12] = new qq4(pq4Var);
                        i12++;
                        qq4VarArr = qq4VarArr3;
                        map3 = map3;
                    }
                    qq4[] qq4VarArr4 = qq4VarArr;
                    map = map3;
                    arrayList4.add(new i8f("main", qq4VarArr2));
                    if (x2 > 0 && (qq4Var != null || c2.isEmpty())) {
                        pq4 a = j(qq4VarArr4[0], qq4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new i8f("main:audio", new qq4(a)));
                    }
                    if (list3 != null) {
                        for (int i13 = 0; i13 < list3.size(); i13++) {
                            String k = loa.k(i13, "main:cc:");
                            pq4 a2 = kc3Var2.e((qq4) list3.get(i13)).a();
                            a2.m = "main";
                            arrayList4.add(new i8f(k, new qq4(a2)));
                        }
                    }
                    kc3Var = kc3Var2;
                } else {
                    map = map3;
                    kc3Var = kc3Var2;
                    qq4[] qq4VarArr5 = new qq4[i3];
                    for (int i14 = 0; i14 < i3; i14++) {
                        qq4VarArr5[i14] = j(qq4VarArr[i14], qq4Var, true);
                    }
                    arrayList4.add(new i8f("main", qq4VarArr5));
                }
                pq4 pq4Var2 = new pq4();
                str = "ID3";
                pq4Var2.a = str;
                pq4Var2.s = rj7.n("application/id3");
                pq4Var2.m = "main";
                i8f i8fVar = new i8f("main:id3", new qq4(pq4Var2));
                arrayList4.add(i8fVar);
                e.E((i8f[]) arrayList4.toArray(new i8f[0]), arrayList4.indexOf(i8fVar));
            } else {
                map = map3;
                str = "ID3";
                kc3Var = kc3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i15 = 0;
        while (i15 < c2.size()) {
            String str4 = ((bl5) c2.get(i15)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i16 = 0; i16 < c2.size(); i16++) {
                    if (str4.equals(((bl5) c2.get(i16)).a.c)) {
                        bl5 bl5Var2 = (bl5) c2.get(i16);
                        qq4 qq4Var4 = bl5Var2.a.a;
                        arrayList5.add(bl5Var2);
                        arrayList6.add(qq4Var4);
                        z7 &= pjf.x(1, qq4Var4.l) == 1;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = pjf.a;
                arrayList = arrayList5;
                i2 = i15;
                vr5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                gl5 e2 = e(concat, 1, (bl5[]) arrayList5.toArray(new bl5[0]), (qq4[]) arrayList6.toArray(new qq4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(e2);
                if (z && z7) {
                    String concat2 = concat.concat(":id3");
                    pq4 pq4Var3 = new pq4();
                    pq4Var3.a = str;
                    pq4Var3.s = rj7.n("application/id3");
                    pq4Var3.m = concat;
                    e2.E(new i8f[]{new i8f(concat, (qq4[]) arrayList2.toArray(new qq4[0])), new i8f(concat2, new qq4(pq4Var3))}, 1);
                }
            } else {
                arrayList = arrayList5;
                i2 = i15;
                vr5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            }
            i15 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = vr5Var;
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
            String str6 = ((bl5) c3.get(i17)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i18 = 0; i18 < c3.size(); i18++) {
                    if (str6.equals(((bl5) c3.get(i18)).a.c)) {
                        bl5 bl5Var3 = (bl5) c3.get(i18);
                        arrayList7.add(bl5Var3);
                        arrayList8.add(bl5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                qq4[] qq4VarArr6 = (qq4[]) arrayList8.toArray(new qq4[0]);
                String str7 = pjf.a;
                bl5[] bl5VarArr2 = (bl5[]) arrayList7.toArray(new bl5[0]);
                mp4 mp4Var = vr5.b;
                i = i17;
                gl5 e3 = e(concat3, 3, bl5VarArr2, qq4VarArr6, null, wd9.e, map4, j);
                arrayList3.add(e3);
                int length = qq4VarArr6.length;
                qq4[] qq4VarArr7 = new qq4[length];
                for (int i19 = 0; i19 < length; i19++) {
                    qq4VarArr7[i19] = kc3Var.e(qq4VarArr6[i19]);
                }
                e3.E(new i8f[]{new i8f(concat3, qq4VarArr7)}, new int[0]);
            } else {
                i = i17;
            }
            i17 = i + 1;
        }
        gl5[] gl5VarArr2 = (gl5[]) arrayList3.toArray(new gl5[0]);
        this.N = gl5VarArr2;
        this.L = gl5VarArr2.length;
        int i20 = 0;
        while (true) {
            int i21 = this.P;
            gl5VarArr = this.N;
            if (i20 >= i21) {
                break;
            }
            gl5VarArr[i20].d.m = true;
            i20++;
        }
        for (gl5 gl5Var : gl5VarArr) {
            if (!gl5Var.X) {
                he6 he6Var = new he6();
                he6Var.a = gl5Var.j0;
                gl5Var.u(new ie6(he6Var));
            }
        }
        this.O = this.N;
    }

    @Override // px6
    public final j8f s() {
        j8f j8fVar = this.M;
        j8fVar.getClass();
        return j8fVar;
    }

    @Override // bca
    public final boolean u(ie6 ie6Var) {
        if (this.M != null) {
            return this.Q.u(ie6Var);
        }
        for (gl5 gl5Var : this.N) {
            if (!gl5Var.X) {
                he6 he6Var = new he6();
                he6Var.a = gl5Var.j0;
                gl5Var.u(new ie6(he6Var));
            }
        }
        return false;
    }

    @Override // bca
    public final long v() {
        return this.Q.v();
    }

    @Override // bca
    public final void w(long j) {
        this.Q.w(j);
    }

    @Override // px6
    public final void g() {
    }
}
