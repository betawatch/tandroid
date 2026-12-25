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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class dt5 implements u67, vt5 {
    public final boolean H;
    public final jw8 I;
    public final jo4 J = new jo4((Object) this, (byte) 10);
    public t67 K;
    public int L;
    public ilc M;
    public cu5[] N;
    public cu5[] O;
    public int P;
    public aw2 Q;
    public long R;
    public final bh3 a;
    public final fh3 b;
    public final ob5 c;
    public final kmc d;
    public final jy3 e;
    public final gy3 f;
    public final jxe h;
    public final lr n;
    public final z63 r;
    public final IdentityHashMap s;
    public final ef9 w;
    public final fo2 x;
    public final boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public dt5(bh3 bh3Var, fh3 fh3Var, ob5 ob5Var, kmc kmcVar, jy3 jy3Var, gy3 gy3Var, jxe jxeVar, lr lrVar, z63 z63Var, fo2 fo2Var, boolean z, int i, jw8 jw8Var) {
        this.a = bh3Var;
        this.b = fh3Var;
        this.c = ob5Var;
        this.d = kmcVar;
        this.e = jy3Var;
        this.f = gy3Var;
        this.h = jxeVar;
        this.n = lrVar;
        this.r = z63Var;
        this.x = fo2Var;
        this.y = z;
        this.H = i;
        this.I = jw8Var;
        fo2Var.getClass();
        zv4 zv4Var = x06.b;
        zp9 zp9Var = zp9.e;
        this.Q = new aw2(zp9Var, zp9Var);
        this.s = new IdentityHashMap();
        this.w = new ef9((byte) 22);
        this.N = new cu5[0];
        this.O = new cu5[0];
        this.R = Long.MIN_VALUE;
    }

    public static gx4 j(gx4 gx4Var, gx4 gx4Var2, boolean z) {
        ct7 ct7Var;
        int i;
        String str;
        String str2;
        x06 x06Var;
        int i2;
        int i3;
        String str3;
        int i4;
        zv4 zv4Var = x06.b;
        zp9 zp9Var = zp9.e;
        int i5 = -1;
        if (gx4Var2 != null) {
            str2 = gx4Var2.l;
            ct7Var = gx4Var2.m;
            i2 = gx4Var2.N;
            i = gx4Var2.e;
            i3 = gx4Var2.f;
            str = gx4Var2.d;
            str3 = gx4Var2.b;
            x06Var = gx4Var2.c;
        } else {
            String y = swc.y(1, gx4Var.l);
            ct7Var = gx4Var.m;
            if (z) {
                i2 = gx4Var.N;
                i = gx4Var.e;
                i3 = gx4Var.f;
                str = gx4Var.d;
                str3 = gx4Var.b;
                str2 = y;
                x06Var = gx4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = y;
                x06Var = zp9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = lt7.d(str2);
        if (z) {
            int i6 = gx4Var.i;
            i5 = gx4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        fx4 fx4Var = new fx4();
        fx4Var.a = gx4Var.a;
        fx4Var.b = str3;
        fx4Var.c = x06.q(x06Var);
        fx4Var.r = lt7.n(gx4Var.s);
        fx4Var.s = lt7.n(d);
        fx4Var.k = str2;
        fx4Var.l = ct7Var;
        fx4Var.i = i4;
        fx4Var.j = i5;
        fx4Var.M = i2;
        fx4Var.e = i;
        fx4Var.f = i3;
        fx4Var.d = str;
        return new gx4(fx4Var);
    }

    @Override // vt5
    public final void a() {
        for (cu5 cu5Var : this.N) {
            ma7 ma7Var = cu5Var.s;
            at5 at5Var = cu5Var.d;
            ArrayList arrayList = cu5Var.H;
            if (!arrayList.isEmpty()) {
                ct5 ct5Var = (ct5) sdf.c(arrayList);
                int c = at5Var.c(ct5Var);
                int i = ct5Var.I;
                if (c == 1) {
                    if (!ct5Var.g()) {
                        tjf.q(i != -1);
                        mt5 b = at5Var.g.b(ct5Var.y, false);
                        b.getClass();
                        x06 x06Var = b.r;
                        int i2 = (int) (ct5Var.s - b.k);
                        ct5Var.e0 = i2 < 0 ? 0L : ((ht5) (i2 < x06Var.size() ? ((jt5) x06Var.get(i2)).y : b.s).get(i)).c;
                    }
                } else if (c == 0) {
                    cu5Var.L.post(new af5(cu5Var, ct5Var, (byte) 14));
                } else if (c == 2 && !cu5Var.n0 && ma7Var.d0()) {
                    ma7Var.p();
                }
            }
        }
        this.K.R(this);
    }

    @Override // u67
    public final long b(long j) {
        this.R = j;
        for (cu5 cu5Var : this.N) {
            cu5Var.I(j);
        }
        return j;
    }

    @Override // vt5
    public final boolean c(Uri uri, re reVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        mn6 mn6Var;
        int u;
        cu5[] cu5VarArr = this.N;
        int length = cu5VarArr.length;
        int i2 = 0;
        boolean z4 = false;
        while (i2 < length) {
            cu5 cu5Var = cu5VarArr[i2];
            at5 at5Var = cu5Var.d;
            xt5[] xt5VarArr = at5Var.e;
            HashMap hashMap = at5Var.g.d;
            int length2 = xt5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                xt5 xt5Var = xt5VarArr[i3];
                eh3 eh3Var = (eh3) hashMap.get(uri);
                if (xt5Var.equals(eh3Var != null ? eh3Var.a : null)) {
                    if (z) {
                        mn6Var = null;
                    } else {
                        ln6 a = at5Var.a(uri);
                        cu5Var.r.getClass();
                        mn6Var = jxe.e(a, reVar);
                    }
                    at5Var.p = uri;
                    if (mn6Var != null) {
                        byte b = mn6Var.a;
                        bt5 bt5Var = at5Var.h;
                        if (bt5Var == null || !bt5Var.k) {
                            bt5Var = null;
                        }
                        i = i2;
                        boolean z5 = false;
                        long j = mn6Var.b;
                        if (b == 1) {
                            z2 = false;
                            if (bt5Var != null) {
                                at5Var.s.f();
                                z3 = bt5Var.a(j);
                            } else {
                                eh3 eh3Var2 = (eh3) hashMap.get(uri);
                                if (eh3Var2 != null) {
                                    z3 = eh3Var2.a(j, uri, null);
                                }
                            }
                        } else {
                            if (b != 2) {
                                qac.g(bxb.i(b, "Invalid fallback selection type: "));
                                return false;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= xt5VarArr.length) {
                                    z2 = z5;
                                    i4 = -1;
                                    break;
                                }
                                xt5 xt5Var2 = xt5VarArr[i4];
                                z2 = z5;
                                eh3 eh3Var3 = (eh3) hashMap.get(uri);
                                if (xt5Var2.equals(eh3Var3 != null ? eh3Var3.a : null)) {
                                    break;
                                }
                                i4++;
                                z5 = z2;
                            }
                            if (i4 != -1 && (u = at5Var.s.u(i4)) != -1 && at5Var.s.p(u, j)) {
                                eh3 eh3Var4 = (eh3) hashMap.get(uri);
                                if (eh3Var4 != null ? eh3Var4.a(j, uri, null) : z2) {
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
    @Override // u67
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long d(le4[] le4VarArr, boolean[] zArr, caa[] caaVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        caa[] caaVarArr2;
        int[] iArr;
        boolean z;
        ?? r9;
        at5 at5Var;
        int i;
        int i2;
        caa[] caaVarArr3;
        int i3;
        int[] iArr2;
        cu5[] cu5VarArr;
        cu5 cu5Var;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        ?? r10;
        int i7;
        le4[] le4VarArr2;
        int[] iArr3 = new int[le4VarArr.length];
        int[] iArr4 = new int[le4VarArr.length];
        int i8 = 0;
        while (true) {
            int length = le4VarArr.length;
            identityHashMap = this.s;
            if (i8 >= length) {
                break;
            }
            caa caaVar = caaVarArr[i8];
            iArr3[i8] = caaVar == null ? -1 : ((Integer) identityHashMap.get(caaVar)).intValue();
            iArr4[i8] = -1;
            le4 le4Var = le4VarArr[i8];
            if (le4Var != null) {
                hlc c = le4Var.c();
                int i9 = 0;
                while (true) {
                    cu5[] cu5VarArr2 = this.N;
                    if (i9 < cu5VarArr2.length) {
                        cu5 cu5Var2 = cu5VarArr2[i9];
                        cu5Var2.g();
                        if (cu5Var2.c0.b(c) != -1) {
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
        int length2 = le4VarArr.length;
        caa[] caaVarArr4 = new caa[length2];
        int length3 = le4VarArr.length;
        caa[] caaVarArr5 = new caa[length3];
        int length4 = le4VarArr.length;
        le4[] le4VarArr3 = new le4[length4];
        boolean z5 = false;
        cu5[] cu5VarArr3 = new cu5[this.N.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        while (i11 < this.N.length) {
            int i13 = length2;
            ?? r7 = z5;
            while (true) {
                caaVarArr2 = caaVarArr4;
                if (r7 >= le4VarArr.length) {
                    break;
                }
                caaVarArr5[r7] = iArr3[r7] == i11 ? caaVarArr[r7] : null;
                le4VarArr3[r7] = iArr4[r7] == i11 ? le4VarArr[r7] : null;
                caaVarArr4 = caaVarArr2;
                r7++;
            }
            cu5 cu5Var3 = this.N[i11];
            ma7 ma7Var = cu5Var3.s;
            int i14 = i11;
            at5 at5Var2 = cu5Var3.d;
            xt5[] xt5VarArr = at5Var2.e;
            fh3 fh3Var = at5Var2.g;
            ArrayList arrayList = cu5Var3.H;
            cu5Var3.g();
            int i15 = cu5Var3.Y;
            ?? r29 = caaVarArr5;
            ?? r72 = z5;
            while (r72 < length4) {
                yt5 yt5Var = (yt5) r29[r72];
                if (yt5Var == null || (le4VarArr3[r72] != null && zArr[r72])) {
                    i7 = r72;
                    le4VarArr2 = le4VarArr3;
                } else {
                    i7 = r72;
                    cu5Var3.Y--;
                    le4VarArr2 = le4VarArr3;
                    if (yt5Var.c != -1) {
                        cu5 cu5Var4 = yt5Var.b;
                        int i16 = yt5Var.a;
                        cu5Var4.g();
                        cu5Var4.e0.getClass();
                        int i17 = cu5Var4.e0[i16];
                        if (i17 >= 0) {
                            tjf.q(cu5Var4.h0[i17]);
                            cu5Var4.h0[i17] = z5;
                        }
                        yt5Var.c = -1;
                    }
                    r29[i7] = 0;
                }
                le4VarArr3 = le4VarArr2;
                r72 = i7 + 1;
            }
            le4[] le4VarArr4 = le4VarArr3;
            boolean z7 = true;
            if (!z6) {
                if (!cu5Var3.m0) {
                    iArr = iArr3;
                } else if (i15 != 0) {
                    iArr = iArr3;
                }
                z = z5;
                le4 le4Var2 = at5Var2.s;
                boolean z8 = z;
                le4 le4Var3 = le4Var2;
                r9 = z5;
                while (r9 < length4) {
                    int i18 = r9;
                    le4 le4Var4 = le4VarArr4[i18];
                    int i19 = length4;
                    if (le4Var4 != null) {
                        boolean z9 = z8;
                        int b = cu5Var3.c0.b(le4Var4.c());
                        if (b == cu5Var3.f0) {
                            Uri b2 = xt5VarArr[at5Var2.s.m()].b();
                            eh3 eh3Var = (eh3) fh3Var.d.get(b2);
                            if (eh3Var != null) {
                                HashMap hashMap = eh3Var.b;
                                tjf.q(hashMap.containsKey(b2));
                                dh3 dh3Var = (dh3) hashMap.get(b2);
                                dh3Var.getClass();
                                dh3Var.x = z5;
                            }
                            at5Var2.s = le4Var4;
                            le4Var3 = le4Var4;
                        }
                        if (r29[i18] == 0) {
                            cu5Var3.Y++;
                            yt5 yt5Var2 = new yt5(cu5Var3, b);
                            r29[i18] = yt5Var2;
                            zArr2[i18] = z7;
                            if (cu5Var3.e0 != null) {
                                yt5Var2.b();
                                int i20 = cu5Var3.e0[b];
                                if (!z9 && i20 >= 0) {
                                    bu5 bu5Var = cu5Var3.P[i20];
                                    z8 = (bu5Var.v() == 0 || bu5Var.J(j, z7)) ? false : true;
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
                if (cu5Var3.Y != 0) {
                    Uri b3 = xt5VarArr[at5Var2.s.m()].b();
                    eh3 eh3Var2 = (eh3) fh3Var.d.get(b3);
                    if (eh3Var2 != null) {
                        HashMap hashMap2 = eh3Var2.b;
                        tjf.q(hashMap2.containsKey(b3));
                        dh3 dh3Var2 = (dh3) hashMap2.get(b3);
                        dh3Var2.getClass();
                        dh3Var2.x = false;
                    }
                    at5Var2.o = null;
                    cu5Var3.a0 = null;
                    cu5Var3.l0 = true;
                    arrayList.clear();
                    if (ma7Var.d0()) {
                        if (cu5Var3.W) {
                            for (bu5 bu5Var2 : cu5Var3.P) {
                                bu5Var2.l();
                            }
                        }
                        ma7Var.p();
                    } else {
                        cu5Var3.G();
                    }
                    at5Var = at5Var2;
                    i4 = i10;
                    i2 = i13;
                    caaVarArr3 = caaVarArr2;
                    i3 = i14;
                    z2 = z10;
                    iArr2 = iArr4;
                    cu5VarArr = cu5VarArr3;
                    cu5Var = cu5Var3;
                } else {
                    boolean z11 = true;
                    if (arrayList.isEmpty() || Objects.equals(le4Var3, le4Var2)) {
                        at5Var = at5Var2;
                        i = i10;
                        i2 = i13;
                        caaVarArr3 = caaVarArr2;
                        i3 = i14;
                        iArr2 = iArr4;
                        cu5VarArr = cu5VarArr3;
                        cu5Var = cu5Var3;
                    } else {
                        if (cu5Var3.m0) {
                            at5Var = at5Var2;
                            i = i10;
                            i2 = i13;
                            caaVarArr3 = caaVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            cu5VarArr = cu5VarArr3;
                            cu5Var = cu5Var3;
                        } else {
                            long j2 = j < 0 ? -j : 0L;
                            ct5 z12 = cu5Var3.z();
                            long j3 = j2;
                            sz6[] b4 = at5Var2.b(z12, j);
                            at5Var = at5Var2;
                            List list = cu5Var3.I;
                            i = i10;
                            i2 = i13;
                            caaVarArr3 = caaVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            cu5VarArr = cu5VarArr3;
                            cu5Var = cu5Var3;
                            le4 le4Var5 = le4Var3;
                            le4Var5.b(j, j3, -9223372036854775807L, list, b4);
                            z11 = true;
                        }
                        cu5Var.l0 = z11;
                        z3 = z11;
                        z2 = z3;
                        if (z2) {
                            i4 = i;
                        } else {
                            cu5Var.H(j, z3);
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
                ArrayList arrayList2 = cu5Var.M;
                arrayList2.clear();
                for (i5 = 0; i5 < i4; i5++) {
                    ?? r8 = r29[i5];
                    if (r8 != 0) {
                        arrayList2.add((yt5) r8);
                    }
                }
                cu5Var.m0 = true;
                i6 = 0;
                z4 = false;
                while (i6 < le4VarArr.length) {
                    ?? r82 = r29[i6];
                    int i23 = i3;
                    if (iArr2[i6] == i23) {
                        r82.getClass();
                        r10 = caaVarArr3;
                        r10[i6] = r82;
                        identityHashMap.put(r82, Integer.valueOf(i23));
                        z4 = true;
                    } else {
                        r10 = caaVarArr3;
                        if (iArr[i6] == i23) {
                            tjf.q(r82 == 0);
                        }
                    }
                    i6++;
                    caaVarArr3 = r10;
                    i3 = i23;
                }
                caa[] caaVarArr6 = caaVarArr3;
                int i24 = i3;
                if (!z4) {
                    int i25 = i12;
                    cu5VarArr[i25] = cu5Var;
                    i12 = i25 + 1;
                    if (i25 == 0) {
                        at5Var.m = true;
                        if (!z2) {
                            cu5[] cu5VarArr4 = this.O;
                            if (cu5VarArr4.length != 0 && cu5Var == cu5VarArr4[0]) {
                            }
                        }
                        ((SparseArray) this.w.b).clear();
                        z6 = true;
                    } else {
                        at5Var.m = i24 < this.P;
                    }
                }
                i11 = i24 + 1;
                iArr4 = iArr2;
                iArr3 = iArr;
                cu5VarArr3 = cu5VarArr;
                caaVarArr5 = r29;
                le4VarArr3 = le4VarArr4;
                length2 = i2;
                z5 = false;
                i10 = i4;
                caaVarArr4 = caaVarArr6;
                length4 = i21;
            }
            iArr = iArr3;
            z = true;
            le4 le4Var22 = at5Var2.s;
            boolean z82 = z;
            le4 le4Var32 = le4Var22;
            r9 = z5;
            while (r9 < length4) {
            }
            int i212 = length4;
            boolean z102 = z82;
            if (cu5Var3.Y != 0) {
            }
            ArrayList arrayList22 = cu5Var.M;
            arrayList22.clear();
            while (i5 < i4) {
            }
            cu5Var.m0 = true;
            i6 = 0;
            z4 = false;
            while (i6 < le4VarArr.length) {
            }
            caa[] caaVarArr62 = caaVarArr3;
            int i242 = i3;
            if (!z4) {
            }
            i11 = i242 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            cu5VarArr3 = cu5VarArr;
            caaVarArr5 = r29;
            le4VarArr3 = le4VarArr4;
            length2 = i2;
            z5 = false;
            i10 = i4;
            caaVarArr4 = caaVarArr62;
            length4 = i212;
        }
        boolean z13 = z5;
        System.arraycopy(caaVarArr4, z13 ? 1 : 0, caaVarArr, z13 ? 1 : 0, length2);
        cu5[] cu5VarArr5 = (cu5[]) swc.Z(i12, cu5VarArr3);
        this.O = cu5VarArr5;
        zp9 r = x06.r(cu5VarArr5);
        AbstractList b5 = uff.b(r, new n61((byte) 8));
        this.x.getClass();
        this.Q = new aw2(r, b5);
        return j;
    }

    @Override // zpa
    public final boolean f() {
        return this.Q.f();
    }

    public final cu5 g(String str, int i, xt5[] xt5VarArr, gx4[] gx4VarArr, gx4 gx4Var, List list, Map map, long j) {
        cu5 cu5Var = new cu5(str, i, this.J, new at5(this.a, this.b, xt5VarArr, gx4VarArr, this.c, this.d, this.w, list, this.I), map, this.r, j, gx4Var, this.e, this.f, this.h, this.n, this.H ? 1 : 0, null);
        cu5Var.I(this.R);
        return cu5Var;
    }

    @Override // zpa
    public final long h() {
        return this.Q.h();
    }

    @Override // u67
    public final long i(long j, jga jgaVar) {
        cu5[] cu5VarArr = this.O;
        int length = cu5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            cu5 cu5Var = cu5VarArr[i];
            if (cu5Var.U == 2) {
                at5 at5Var = cu5Var.d;
                fh3 fh3Var = at5Var.g;
                int d = at5Var.s.d();
                xt5[] xt5VarArr = at5Var.e;
                mt5 b = (d >= xt5VarArr.length || d == -1) ? null : fh3Var.b(xt5VarArr[at5Var.s.m()].b(), true);
                if (b != null) {
                    x06 x06Var = b.r;
                    if (!x06Var.isEmpty()) {
                        long j2 = b.h - fh3Var.P;
                        long j3 = j - j2;
                        int d2 = swc.d(x06Var, Long.valueOf(j3), true);
                        long j4 = ((jt5) x06Var.get(d2)).e;
                        return jgaVar.a(j3, j4, (!b.c || d2 == x06Var.size() - 1) ? j4 : ((jt5) x06Var.get(d2 + 1)).e) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // u67
    public final void k() {
        for (cu5 cu5Var : this.N) {
            cu5Var.D();
            if (cu5Var.n0 && !cu5Var.X) {
                throw be8.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // u67
    public final long m(long j) {
        cu5[] cu5VarArr = this.O;
        if (cu5VarArr.length > 0) {
            boolean H = cu5VarArr[0].H(j, false);
            int i = 1;
            while (true) {
                cu5[] cu5VarArr2 = this.O;
                if (i >= cu5VarArr2.length) {
                    break;
                }
                cu5VarArr2[i].H(j, H);
                i++;
            }
            if (H) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override // u67
    public final void n(long j) {
        for (cu5 cu5Var : this.O) {
            if (cu5Var.W && !cu5Var.B()) {
                int length = cu5Var.P.length;
                for (int i = 0; i < length; i++) {
                    cu5Var.P[i].k(j, cu5Var.h0[i]);
                }
            }
        }
    }

    @Override // u67
    public final long p() {
        return -9223372036854775807L;
    }

    @Override // u67
    public final void q(t67 t67Var, long j) {
        String str;
        bh3 bh3Var;
        boolean z;
        Map map;
        cu5[] cu5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        x06 x06Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.K = t67Var;
        fh3 fh3Var = this.b;
        fh3Var.e.add(this);
        qt5 qt5Var = fh3Var.w;
        qt5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        x06 c = fh3Var.c(0);
        c.getClass();
        x06 c2 = fh3Var.c(2);
        c2.getClass();
        x06 c3 = fh3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.L = 0;
        ArrayList arrayList3 = new ArrayList();
        bh3 bh3Var2 = this.a;
        boolean z4 = this.y;
        if (isEmpty) {
            str = "ID3";
            bh3Var = bh3Var2;
            z = z4;
            map = map3;
        } else {
            gx4 gx4Var = qt5Var.j;
            List list2 = qt5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                gx4 gx4Var2 = ((xt5) c.get(i6)).a.a;
                int i7 = gx4Var2.B;
                String str2 = gx4Var2.l;
                if (i7 > 0 || swc.y(2, str2) != null) {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                } else if (swc.y(1, str2) != null) {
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
            xt5[] xt5VarArr = new xt5[i3];
            gx4[] gx4VarArr = new gx4[i3];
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
                    xt5 xt5Var = (xt5) c.get(i11);
                    xt5VarArr[i10] = xt5Var;
                    gx4VarArr[i10] = xt5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = gx4VarArr[0].l;
            int x = swc.x(2, str3);
            int x2 = swc.x(1, str3);
            boolean z6 = (x2 == 1 || (x2 == 0 && c2.isEmpty())) && x <= 1 && x2 + x > 0;
            z = z4;
            cu5 g = g("main", (z5 || x2 <= 0) ? 0 : 1, xt5VarArr, gx4VarArr, gx4Var, list3, map3, j);
            arrayList3.add(g);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (x > 0) {
                    gx4[] gx4VarArr2 = new gx4[i3];
                    int i12 = 0;
                    while (i12 < i3) {
                        gx4 gx4Var3 = gx4VarArr[i12];
                        gx4[] gx4VarArr3 = gx4VarArr;
                        String y = swc.y(2, gx4Var3.l);
                        String d = lt7.d(y);
                        fx4 fx4Var = new fx4();
                        fx4Var.a = gx4Var3.a;
                        fx4Var.b = gx4Var3.b;
                        fx4Var.c = x06.q(gx4Var3.c);
                        fx4Var.r = lt7.n(gx4Var3.s);
                        fx4Var.s = lt7.n(d);
                        fx4Var.k = y;
                        fx4Var.l = gx4Var3.m;
                        fx4Var.i = gx4Var3.i;
                        fx4Var.j = gx4Var3.j;
                        fx4Var.z = gx4Var3.A;
                        fx4Var.A = gx4Var3.B;
                        fx4Var.a(gx4Var3.F);
                        fx4Var.e = gx4Var3.e;
                        fx4Var.f = gx4Var3.f;
                        fx4Var.K = gx4Var3.L;
                        gx4VarArr2[i12] = new gx4(fx4Var);
                        i12++;
                        gx4VarArr = gx4VarArr3;
                        map3 = map3;
                    }
                    gx4[] gx4VarArr4 = gx4VarArr;
                    map = map3;
                    arrayList4.add(new hlc("main", gx4VarArr2));
                    if (x2 > 0 && (gx4Var != null || c2.isEmpty())) {
                        fx4 a = j(gx4VarArr4[0], gx4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new hlc("main:audio", new gx4(a)));
                    }
                    if (list3 != null) {
                        for (int i13 = 0; i13 < list3.size(); i13++) {
                            String i14 = bxb.i(i13, "main:cc:");
                            fx4 a2 = bh3Var2.e((gx4) list3.get(i13)).a();
                            a2.m = "main";
                            arrayList4.add(new hlc(i14, new gx4(a2)));
                        }
                    }
                    bh3Var = bh3Var2;
                } else {
                    map = map3;
                    bh3Var = bh3Var2;
                    gx4[] gx4VarArr5 = new gx4[i3];
                    for (int i15 = 0; i15 < i3; i15++) {
                        gx4VarArr5[i15] = j(gx4VarArr[i15], gx4Var, true);
                    }
                    arrayList4.add(new hlc("main", gx4VarArr5));
                }
                fx4 fx4Var2 = new fx4();
                str = "ID3";
                fx4Var2.a = str;
                fx4Var2.s = lt7.n("application/id3");
                fx4Var2.m = "main";
                hlc hlcVar = new hlc("main:id3", new gx4(fx4Var2));
                arrayList4.add(hlcVar);
                g.E((hlc[]) arrayList4.toArray(new hlc[0]), arrayList4.indexOf(hlcVar));
            } else {
                map = map3;
                str = "ID3";
                bh3Var = bh3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i16 = 0;
        while (i16 < c2.size()) {
            String str4 = ((xt5) c2.get(i16)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i17 = 0; i17 < c2.size(); i17++) {
                    if (str4.equals(((xt5) c2.get(i17)).a.c)) {
                        xt5 xt5Var2 = (xt5) c2.get(i17);
                        gx4 gx4Var4 = xt5Var2.a.a;
                        arrayList5.add(xt5Var2);
                        arrayList6.add(gx4Var4);
                        z7 &= swc.x(1, gx4Var4.l) == 1;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = swc.a;
                arrayList = arrayList5;
                i2 = i16;
                x06Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                cu5 g2 = g(concat, 1, (xt5[]) arrayList5.toArray(new xt5[0]), (gx4[]) arrayList6.toArray(new gx4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(g2);
                if (z && z7) {
                    String concat2 = concat.concat(":id3");
                    fx4 fx4Var3 = new fx4();
                    fx4Var3.a = str;
                    fx4Var3.s = lt7.n("application/id3");
                    fx4Var3.m = concat;
                    g2.E(new hlc[]{new hlc(concat, (gx4[]) arrayList2.toArray(new gx4[0])), new hlc(concat2, new gx4(fx4Var3))}, 1);
                }
            } else {
                arrayList = arrayList5;
                i2 = i16;
                x06Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            }
            i16 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = x06Var;
            hashSet2 = hashSet;
            map = map2;
        }
        Map map4 = map;
        this.P = arrayList3.size();
        ArrayList arrayList7 = new ArrayList(c3.size());
        ArrayList arrayList8 = new ArrayList(c3.size());
        HashSet hashSet3 = new HashSet();
        int i18 = 0;
        while (i18 < c3.size()) {
            String str6 = ((xt5) c3.get(i18)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i19 = 0; i19 < c3.size(); i19++) {
                    if (str6.equals(((xt5) c3.get(i19)).a.c)) {
                        xt5 xt5Var3 = (xt5) c3.get(i19);
                        arrayList7.add(xt5Var3);
                        arrayList8.add(xt5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                gx4[] gx4VarArr6 = (gx4[]) arrayList8.toArray(new gx4[0]);
                String str7 = swc.a;
                xt5[] xt5VarArr2 = (xt5[]) arrayList7.toArray(new xt5[0]);
                zv4 zv4Var = x06.b;
                i = i18;
                cu5 g3 = g(concat3, 3, xt5VarArr2, gx4VarArr6, null, zp9.e, map4, j);
                arrayList3.add(g3);
                int length = gx4VarArr6.length;
                gx4[] gx4VarArr7 = new gx4[length];
                for (int i20 = 0; i20 < length; i20++) {
                    gx4VarArr7[i20] = bh3Var.e(gx4VarArr6[i20]);
                }
                g3.E(new hlc[]{new hlc(concat3, gx4VarArr7)}, new int[0]);
            } else {
                i = i18;
            }
            i18 = i + 1;
        }
        cu5[] cu5VarArr2 = (cu5[]) arrayList3.toArray(new cu5[0]);
        this.N = cu5VarArr2;
        this.L = cu5VarArr2.length;
        int i21 = 0;
        while (true) {
            int i22 = this.P;
            cu5VarArr = this.N;
            if (i21 >= i22) {
                break;
            }
            cu5VarArr[i21].d.m = true;
            i21++;
        }
        for (cu5 cu5Var : cu5VarArr) {
            if (!cu5Var.X) {
                bo6 bo6Var = new bo6();
                bo6Var.a = cu5Var.j0;
                cu5Var.t(new co6(bo6Var));
            }
        }
        this.O = this.N;
    }

    @Override // u67
    public final ilc s() {
        ilc ilcVar = this.M;
        ilcVar.getClass();
        return ilcVar;
    }

    @Override // zpa
    public final boolean t(co6 co6Var) {
        if (this.M != null) {
            return this.Q.t(co6Var);
        }
        for (cu5 cu5Var : this.N) {
            if (!cu5Var.X) {
                bo6 bo6Var = new bo6();
                bo6Var.a = cu5Var.j0;
                cu5Var.t(new co6(bo6Var));
            }
        }
        return false;
    }

    @Override // zpa
    public final long v() {
        return this.Q.v();
    }

    @Override // zpa
    public final void w(long j) {
        this.Q.w(j);
    }

    @Override // u67
    public final void e() {
    }
}
