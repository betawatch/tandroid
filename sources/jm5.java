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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jm5 implements qz6, bn5 {
    public final boolean E;
    public final jo8 F;
    public final wr3 G = new wr3((Object) this, (byte) 10);
    public pz6 H;
    public int I;
    public gac J;
    public in5[] K;
    public in5[] L;
    public int M;
    public jt2 N;
    public final long O;
    public final sd3 a;
    public final wd3 b;
    public final xu9 c;
    public final hbc d;
    public final au3 e;
    public final xt3 f;
    public final egf h;
    public final jq n;
    public final j37 r;
    public final IdentityHashMap s;
    public final dk9 w;
    public final um7 x;
    public final boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public jm5(sd3 sd3Var, wd3 wd3Var, xu9 xu9Var, hbc hbcVar, au3 au3Var, xt3 xt3Var, egf egfVar, jq jqVar, j37 j37Var, um7 um7Var, boolean z, int i, jo8 jo8Var) {
        this.a = sd3Var;
        this.b = wd3Var;
        this.c = xu9Var;
        this.d = hbcVar;
        this.e = au3Var;
        this.f = xt3Var;
        this.h = egfVar;
        this.n = jqVar;
        this.r = j37Var;
        this.x = um7Var;
        this.y = z;
        this.E = i;
        this.F = jo8Var;
        um7Var.getClass();
        au5 au5Var = cu5.b;
        mh9 mh9Var = mh9.e;
        this.N = new jt2(mh9Var, mh9Var);
        this.s = new IdentityHashMap();
        this.w = new dk9((byte) 15);
        this.K = new in5[0];
        this.L = new in5[0];
        this.O = Long.MIN_VALUE;
    }

    public static ur4 h(ur4 ur4Var, ur4 ur4Var2, boolean z) {
        xl7 xl7Var;
        int i;
        String str;
        String str2;
        cu5 cu5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        au5 au5Var = cu5.b;
        mh9 mh9Var = mh9.e;
        int i5 = -1;
        if (ur4Var2 != null) {
            str2 = ur4Var2.l;
            xl7Var = ur4Var2.m;
            i2 = ur4Var2.N;
            i = ur4Var2.e;
            i3 = ur4Var2.f;
            str = ur4Var2.d;
            str3 = ur4Var2.b;
            cu5Var = ur4Var2.c;
        } else {
            String w = wkc.w(1, ur4Var.l);
            xl7Var = ur4Var.m;
            if (z) {
                i2 = ur4Var.N;
                i = ur4Var.e;
                i3 = ur4Var.f;
                str = ur4Var.d;
                str3 = ur4Var.b;
                str2 = w;
                cu5Var = ur4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                cu5Var = mh9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = gm7.d(str2);
        if (z) {
            int i6 = ur4Var.i;
            i5 = ur4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        tr4 tr4Var = new tr4();
        tr4Var.a = ur4Var.a;
        tr4Var.b = str3;
        tr4Var.c = cu5.q(cu5Var);
        tr4Var.r = gm7.n(ur4Var.s);
        tr4Var.s = gm7.n(d);
        tr4Var.k = str2;
        tr4Var.l = xl7Var;
        tr4Var.i = i4;
        tr4Var.j = i5;
        tr4Var.M = i2;
        tr4Var.e = i;
        tr4Var.f = i3;
        tr4Var.d = str;
        return new ur4(tr4Var);
    }

    @Override // bn5
    public final void a() {
        for (in5 in5Var : this.K) {
            j37 j37Var = in5Var.s;
            gm5 gm5Var = in5Var.d;
            ArrayList arrayList = in5Var.E;
            if (!arrayList.isEmpty()) {
                im5 im5Var = (im5) nze.b(arrayList);
                int c = gm5Var.c(im5Var);
                int i = im5Var.F;
                if (c == 1) {
                    if (!im5Var.h()) {
                        p5f.p(i != -1);
                        sm5 b = gm5Var.g.b(im5Var.y, false);
                        b.getClass();
                        cu5 cu5Var = b.r;
                        int i2 = (int) (im5Var.s - b.k);
                        im5Var.b0 = i2 < 0 ? 0L : ((nm5) (i2 < cu5Var.size() ? ((pm5) cu5Var.get(i2)).y : b.s).get(i)).c;
                    }
                } else if (c == 0) {
                    in5Var.I.post(new ui5(in5Var, im5Var, (byte) 6));
                } else if (c == 2 && !in5Var.k0 && j37Var.c0()) {
                    j37Var.u();
                }
            }
        }
        this.H.o(this);
    }

    @Override // bn5
    public final boolean b(Uri uri, qd qdVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        cg6 cg6Var;
        int u;
        in5[] in5VarArr = this.K;
        int length = in5VarArr.length;
        int i2 = 0;
        boolean z4 = false;
        while (i2 < length) {
            in5 in5Var = in5VarArr[i2];
            gm5 gm5Var = in5Var.d;
            dn5[] dn5VarArr = gm5Var.e;
            HashMap hashMap = gm5Var.g.d;
            int length2 = dn5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                dn5 dn5Var = dn5VarArr[i3];
                vd3 vd3Var = (vd3) hashMap.get(uri);
                if (dn5Var.equals(vd3Var != null ? vd3Var.a : null)) {
                    if (z) {
                        cg6Var = null;
                    } else {
                        bg6 a = gm5Var.a(uri);
                        in5Var.r.getClass();
                        cg6Var = egf.t3(a, qdVar);
                    }
                    gm5Var.p = uri;
                    if (cg6Var != null) {
                        byte b = cg6Var.a;
                        hm5 hm5Var = gm5Var.h;
                        if (hm5Var == null || !hm5Var.k) {
                            hm5Var = null;
                        }
                        i = i2;
                        boolean z5 = false;
                        long j = cg6Var.b;
                        if (b == 1) {
                            z2 = false;
                            if (hm5Var != null) {
                                gm5Var.s.f();
                                z3 = hm5Var.a(j);
                            } else {
                                vd3 vd3Var2 = (vd3) hashMap.get(uri);
                                if (vd3Var2 != null) {
                                    z3 = vd3Var2.a(j, uri, null);
                                }
                            }
                        } else {
                            if (b != 2) {
                                bqb.d(op9.k(b, "Invalid fallback selection type: "));
                                return false;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= dn5VarArr.length) {
                                    z2 = z5;
                                    i4 = -1;
                                    break;
                                }
                                dn5 dn5Var2 = dn5VarArr[i4];
                                z2 = z5;
                                vd3 vd3Var3 = (vd3) hashMap.get(uri);
                                if (dn5Var2.equals(vd3Var3 != null ? vd3Var3.a : null)) {
                                    break;
                                }
                                i4++;
                                z5 = z2;
                            }
                            if (i4 != -1 && (u = gm5Var.s.u(i4)) != -1 && gm5Var.s.p(u, j)) {
                                vd3 vd3Var4 = (vd3) hashMap.get(uri);
                                if (vd3Var4 != null ? vd3Var4.a(j, uri, null) : z2) {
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
        this.H.o(this);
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
    @Override // qz6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(n94[] n94VarArr, boolean[] zArr, x0a[] x0aVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        x0a[] x0aVarArr2;
        int[] iArr;
        boolean z;
        ?? r9;
        gm5 gm5Var;
        int i;
        int i2;
        x0a[] x0aVarArr3;
        int i3;
        int[] iArr2;
        in5[] in5VarArr;
        in5 in5Var;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        ?? r10;
        int i7;
        n94[] n94VarArr2;
        int[] iArr3 = new int[n94VarArr.length];
        int[] iArr4 = new int[n94VarArr.length];
        int i8 = 0;
        while (true) {
            int length = n94VarArr.length;
            identityHashMap = this.s;
            if (i8 >= length) {
                break;
            }
            x0a x0aVar = x0aVarArr[i8];
            iArr3[i8] = x0aVar == null ? -1 : ((Integer) identityHashMap.get(x0aVar)).intValue();
            iArr4[i8] = -1;
            n94 n94Var = n94VarArr[i8];
            if (n94Var != null) {
                fac c = n94Var.c();
                int i9 = 0;
                while (true) {
                    in5[] in5VarArr2 = this.K;
                    if (i9 < in5VarArr2.length) {
                        in5 in5Var2 = in5VarArr2[i9];
                        in5Var2.f();
                        if (in5Var2.Z.b(c) != -1) {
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
        int length2 = n94VarArr.length;
        x0a[] x0aVarArr4 = new x0a[length2];
        int length3 = n94VarArr.length;
        x0a[] x0aVarArr5 = new x0a[length3];
        int length4 = n94VarArr.length;
        n94[] n94VarArr3 = new n94[length4];
        boolean z5 = false;
        in5[] in5VarArr3 = new in5[this.K.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        while (i11 < this.K.length) {
            int i13 = length2;
            ?? r7 = z5;
            while (true) {
                x0aVarArr2 = x0aVarArr4;
                if (r7 >= n94VarArr.length) {
                    break;
                }
                x0aVarArr5[r7] = iArr3[r7] == i11 ? x0aVarArr[r7] : null;
                n94VarArr3[r7] = iArr4[r7] == i11 ? n94VarArr[r7] : null;
                x0aVarArr4 = x0aVarArr2;
                r7++;
            }
            in5 in5Var3 = this.K[i11];
            j37 j37Var = in5Var3.s;
            int i14 = i11;
            gm5 gm5Var2 = in5Var3.d;
            dn5[] dn5VarArr = gm5Var2.e;
            wd3 wd3Var = gm5Var2.g;
            ArrayList arrayList = in5Var3.E;
            in5Var3.f();
            int i15 = in5Var3.V;
            ?? r29 = x0aVarArr5;
            ?? r72 = z5;
            while (r72 < length4) {
                en5 en5Var = (en5) r29[r72];
                if (en5Var == null || (n94VarArr3[r72] != null && zArr[r72])) {
                    i7 = r72;
                    n94VarArr2 = n94VarArr3;
                } else {
                    i7 = r72;
                    in5Var3.V--;
                    n94VarArr2 = n94VarArr3;
                    if (en5Var.c != -1) {
                        in5 in5Var4 = en5Var.b;
                        int i16 = en5Var.a;
                        in5Var4.f();
                        in5Var4.b0.getClass();
                        int i17 = in5Var4.b0[i16];
                        if (i17 >= 0) {
                            p5f.p(in5Var4.e0[i17]);
                            in5Var4.e0[i17] = z5;
                        }
                        en5Var.c = -1;
                    }
                    r29[i7] = 0;
                }
                n94VarArr3 = n94VarArr2;
                r72 = i7 + 1;
            }
            n94[] n94VarArr4 = n94VarArr3;
            boolean z7 = true;
            if (!z6) {
                if (!in5Var3.j0) {
                    iArr = iArr3;
                } else if (i15 != 0) {
                    iArr = iArr3;
                }
                z = z5;
                n94 n94Var2 = gm5Var2.s;
                boolean z8 = z;
                n94 n94Var3 = n94Var2;
                r9 = z5;
                while (r9 < length4) {
                    int i18 = r9;
                    n94 n94Var4 = n94VarArr4[i18];
                    int i19 = length4;
                    if (n94Var4 != null) {
                        boolean z9 = z8;
                        int b = in5Var3.Z.b(n94Var4.c());
                        if (b == in5Var3.c0) {
                            Uri b2 = dn5VarArr[gm5Var2.s.m()].b();
                            vd3 vd3Var = (vd3) wd3Var.d.get(b2);
                            if (vd3Var != null) {
                                HashMap hashMap = vd3Var.b;
                                p5f.p(hashMap.containsKey(b2));
                                ud3 ud3Var = (ud3) hashMap.get(b2);
                                ud3Var.getClass();
                                ud3Var.x = z5;
                            }
                            gm5Var2.s = n94Var4;
                            n94Var3 = n94Var4;
                        }
                        if (r29[i18] == 0) {
                            in5Var3.V++;
                            en5 en5Var2 = new en5(in5Var3, b);
                            r29[i18] = en5Var2;
                            zArr2[i18] = z7;
                            if (in5Var3.b0 != null) {
                                en5Var2.b();
                                int i20 = in5Var3.b0[b];
                                if (!z9 && i20 >= 0) {
                                    hn5 hn5Var = in5Var3.M[i20];
                                    z8 = (hn5Var.v() == 0 || hn5Var.J(j, z7)) ? false : true;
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
                if (in5Var3.V != 0) {
                    Uri b3 = dn5VarArr[gm5Var2.s.m()].b();
                    vd3 vd3Var2 = (vd3) wd3Var.d.get(b3);
                    if (vd3Var2 != null) {
                        HashMap hashMap2 = vd3Var2.b;
                        p5f.p(hashMap2.containsKey(b3));
                        ud3 ud3Var2 = (ud3) hashMap2.get(b3);
                        ud3Var2.getClass();
                        ud3Var2.x = false;
                    }
                    gm5Var2.o = null;
                    in5Var3.X = null;
                    in5Var3.i0 = true;
                    arrayList.clear();
                    if (j37Var.c0()) {
                        if (in5Var3.T) {
                            for (hn5 hn5Var2 : in5Var3.M) {
                                hn5Var2.l();
                            }
                        }
                        j37Var.u();
                    } else {
                        in5Var3.E();
                    }
                    gm5Var = gm5Var2;
                    i4 = i10;
                    i2 = i13;
                    x0aVarArr3 = x0aVarArr2;
                    i3 = i14;
                    z2 = z10;
                    iArr2 = iArr4;
                    in5VarArr = in5VarArr3;
                    in5Var = in5Var3;
                } else {
                    boolean z11 = true;
                    if (arrayList.isEmpty() || Objects.equals(n94Var3, n94Var2)) {
                        gm5Var = gm5Var2;
                        i = i10;
                        i2 = i13;
                        x0aVarArr3 = x0aVarArr2;
                        i3 = i14;
                        iArr2 = iArr4;
                        in5VarArr = in5VarArr3;
                        in5Var = in5Var3;
                    } else {
                        if (in5Var3.j0) {
                            gm5Var = gm5Var2;
                            i = i10;
                            i2 = i13;
                            x0aVarArr3 = x0aVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            in5VarArr = in5VarArr3;
                            in5Var = in5Var3;
                        } else {
                            long j2 = j < 0 ? -j : 0L;
                            im5 x = in5Var3.x();
                            long j3 = j2;
                            cs6[] b4 = gm5Var2.b(x, j);
                            gm5Var = gm5Var2;
                            List list = in5Var3.F;
                            i = i10;
                            i2 = i13;
                            x0aVarArr3 = x0aVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            in5VarArr = in5VarArr3;
                            in5Var = in5Var3;
                            n94 n94Var5 = n94Var3;
                            n94Var5.b(j, j3, -9223372036854775807L, list, b4);
                            z11 = true;
                        }
                        in5Var.i0 = z11;
                        z3 = z11;
                        z2 = z3;
                        if (z2) {
                            i4 = i;
                        } else {
                            in5Var.F(j, z3);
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
                ArrayList arrayList2 = in5Var.J;
                arrayList2.clear();
                for (i5 = 0; i5 < i4; i5++) {
                    ?? r8 = r29[i5];
                    if (r8 != 0) {
                        arrayList2.add((en5) r8);
                    }
                }
                in5Var.j0 = true;
                i6 = 0;
                z4 = false;
                while (i6 < n94VarArr.length) {
                    ?? r82 = r29[i6];
                    int i23 = i3;
                    if (iArr2[i6] == i23) {
                        r82.getClass();
                        r10 = x0aVarArr3;
                        r10[i6] = r82;
                        identityHashMap.put(r82, Integer.valueOf(i23));
                        z4 = true;
                    } else {
                        r10 = x0aVarArr3;
                        if (iArr[i6] == i23) {
                            p5f.p(r82 == 0);
                        }
                    }
                    i6++;
                    x0aVarArr3 = r10;
                    i3 = i23;
                }
                x0a[] x0aVarArr6 = x0aVarArr3;
                int i24 = i3;
                if (!z4) {
                    int i25 = i12;
                    in5VarArr[i25] = in5Var;
                    i12 = i25 + 1;
                    if (i25 == 0) {
                        gm5Var.m = true;
                        if (!z2) {
                            in5[] in5VarArr4 = this.L;
                            if (in5VarArr4.length != 0 && in5Var == in5VarArr4[0]) {
                            }
                        }
                        ((SparseArray) this.w.b).clear();
                        z6 = true;
                    } else {
                        gm5Var.m = i24 < this.M;
                    }
                }
                i11 = i24 + 1;
                iArr4 = iArr2;
                iArr3 = iArr;
                in5VarArr3 = in5VarArr;
                x0aVarArr5 = r29;
                n94VarArr3 = n94VarArr4;
                length2 = i2;
                z5 = false;
                i10 = i4;
                x0aVarArr4 = x0aVarArr6;
                length4 = i21;
            }
            iArr = iArr3;
            z = true;
            n94 n94Var22 = gm5Var2.s;
            boolean z82 = z;
            n94 n94Var32 = n94Var22;
            r9 = z5;
            while (r9 < length4) {
            }
            int i212 = length4;
            boolean z102 = z82;
            if (in5Var3.V != 0) {
            }
            ArrayList arrayList22 = in5Var.J;
            arrayList22.clear();
            while (i5 < i4) {
            }
            in5Var.j0 = true;
            i6 = 0;
            z4 = false;
            while (i6 < n94VarArr.length) {
            }
            x0a[] x0aVarArr62 = x0aVarArr3;
            int i242 = i3;
            if (!z4) {
            }
            i11 = i242 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            in5VarArr3 = in5VarArr;
            x0aVarArr5 = r29;
            n94VarArr3 = n94VarArr4;
            length2 = i2;
            z5 = false;
            i10 = i4;
            x0aVarArr4 = x0aVarArr62;
            length4 = i212;
        }
        boolean z12 = z5;
        System.arraycopy(x0aVarArr4, z12 ? 1 : 0, x0aVarArr, z12 ? 1 : 0, length2);
        in5[] in5VarArr5 = (in5[]) wkc.V(i12, in5VarArr3);
        this.L = in5VarArr5;
        mh9 r = cu5.r(in5VarArr5);
        AbstractList b5 = z1f.b(r, new y41((byte) 8));
        this.x.getClass();
        this.N = new jt2(r, b5);
        return j;
    }

    @Override // iga
    public final boolean e() {
        return this.N.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final in5 f(String str, int i, dn5[] dn5VarArr, ur4[] ur4VarArr, ur4 ur4Var, List list, Map map, long j) {
        boolean z;
        in5 in5Var = new in5(str, i, this.G, new gm5(this.a, this.b, dn5VarArr, ur4VarArr, this.c, this.d, this.w, list, this.F), map, this.r, j, ur4Var, this.e, this.f, this.h, this.n, this.E ? 1 : 0, null);
        boolean z2 = in5Var.k0;
        long j2 = this.O;
        if (z2) {
            long j3 = in5Var.l0;
            if (j3 != Long.MIN_VALUE && (j2 == Long.MIN_VALUE || j2 > j3)) {
                z = true;
                in5Var.l0 = j2;
                if (in5Var.T) {
                    for (hn5 hn5Var : in5Var.M) {
                        hn5Var.K(j2);
                    }
                }
                if (z) {
                    in5Var.k0 = false;
                    in5Var.c.o(in5Var);
                }
                return in5Var;
            }
        }
        z = false;
        in5Var.l0 = j2;
        if (in5Var.T) {
        }
        if (z) {
        }
        return in5Var;
    }

    @Override // iga
    public final long g() {
        return this.N.g();
    }

    @Override // qz6
    public final long i(long j, x6a x6aVar) {
        in5[] in5VarArr = this.L;
        int length = in5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            in5 in5Var = in5VarArr[i];
            if (in5Var.R == 2) {
                gm5 gm5Var = in5Var.d;
                wd3 wd3Var = gm5Var.g;
                int d = gm5Var.s.d();
                dn5[] dn5VarArr = gm5Var.e;
                sm5 b = (d >= dn5VarArr.length || d == -1) ? null : wd3Var.b(dn5VarArr[gm5Var.s.m()].b(), true);
                if (b != null) {
                    cu5 cu5Var = b.r;
                    if (!cu5Var.isEmpty()) {
                        long j2 = b.h - wd3Var.M;
                        long j3 = j - j2;
                        int d2 = wkc.d(cu5Var, Long.valueOf(j3), true);
                        long j4 = ((pm5) cu5Var.get(d2)).e;
                        return x6aVar.a(j3, j4, (!b.c || d2 == cu5Var.size() - 1) ? j4 : ((pm5) cu5Var.get(d2 + 1)).e) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // qz6
    public final void k() {
        for (in5 in5Var : this.K) {
            in5Var.C();
            if (in5Var.k0 && !in5Var.U) {
                throw c68.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // qz6
    public final long l(long j) {
        in5[] in5VarArr = this.L;
        if (in5VarArr.length > 0) {
            boolean F = in5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                in5[] in5VarArr2 = this.L;
                if (i >= in5VarArr2.length) {
                    break;
                }
                in5VarArr2[i].F(j, F);
                i++;
            }
            if (F) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override // qz6
    public final void m(long j) {
        for (in5 in5Var : this.L) {
            if (in5Var.T && !in5Var.z()) {
                int length = in5Var.M.length;
                for (int i = 0; i < length; i++) {
                    in5Var.M[i].k(j, in5Var.e0[i]);
                }
            }
        }
    }

    @Override // qz6
    public final long p() {
        return -9223372036854775807L;
    }

    @Override // qz6
    public final void q(pz6 pz6Var, long j) {
        String str;
        sd3 sd3Var;
        boolean z;
        Map map;
        in5[] in5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        cu5 cu5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.H = pz6Var;
        wd3 wd3Var = this.b;
        wd3Var.e.add(this);
        wm5 wm5Var = wd3Var.w;
        wm5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        cu5 c = wd3Var.c(0);
        c.getClass();
        cu5 c2 = wd3Var.c(2);
        c2.getClass();
        cu5 c3 = wd3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.I = 0;
        ArrayList arrayList3 = new ArrayList();
        sd3 sd3Var2 = this.a;
        boolean z4 = this.y;
        if (isEmpty) {
            str = "ID3";
            sd3Var = sd3Var2;
            z = z4;
            map = map3;
        } else {
            ur4 ur4Var = wm5Var.j;
            List list2 = wm5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                ur4 ur4Var2 = ((dn5) c.get(i6)).a.a;
                int i7 = ur4Var2.B;
                String str2 = ur4Var2.l;
                if (i7 > 0 || wkc.w(2, str2) != null) {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                } else if (wkc.w(1, str2) != null) {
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
            dn5[] dn5VarArr = new dn5[i3];
            ur4[] ur4VarArr = new ur4[i3];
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
                    dn5 dn5Var = (dn5) c.get(i11);
                    dn5VarArr[i10] = dn5Var;
                    ur4VarArr[i10] = dn5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = ur4VarArr[0].l;
            int v = wkc.v(2, str3);
            int v2 = wkc.v(1, str3);
            boolean z6 = (v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0;
            z = z4;
            in5 f = f("main", (z5 || v2 <= 0) ? 0 : 1, dn5VarArr, ur4VarArr, ur4Var, list3, map3, j);
            arrayList3.add(f);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    ur4[] ur4VarArr2 = new ur4[i3];
                    int i12 = 0;
                    while (i12 < i3) {
                        ur4 ur4Var3 = ur4VarArr[i12];
                        ur4[] ur4VarArr3 = ur4VarArr;
                        String w = wkc.w(2, ur4Var3.l);
                        String d = gm7.d(w);
                        tr4 tr4Var = new tr4();
                        tr4Var.a = ur4Var3.a;
                        tr4Var.b = ur4Var3.b;
                        tr4Var.c = cu5.q(ur4Var3.c);
                        tr4Var.r = gm7.n(ur4Var3.s);
                        tr4Var.s = gm7.n(d);
                        tr4Var.k = w;
                        tr4Var.l = ur4Var3.m;
                        tr4Var.i = ur4Var3.i;
                        tr4Var.j = ur4Var3.j;
                        tr4Var.z = ur4Var3.A;
                        tr4Var.A = ur4Var3.B;
                        tr4Var.a(ur4Var3.F);
                        tr4Var.e = ur4Var3.e;
                        tr4Var.f = ur4Var3.f;
                        tr4Var.K = ur4Var3.L;
                        ur4VarArr2[i12] = new ur4(tr4Var);
                        i12++;
                        ur4VarArr = ur4VarArr3;
                        map3 = map3;
                    }
                    ur4[] ur4VarArr4 = ur4VarArr;
                    map = map3;
                    arrayList4.add(new fac("main", ur4VarArr2));
                    if (v2 > 0 && (ur4Var != null || c2.isEmpty())) {
                        tr4 a = h(ur4VarArr4[0], ur4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new fac("main:audio", new ur4(a)));
                    }
                    if (list3 != null) {
                        for (int i13 = 0; i13 < list3.size(); i13++) {
                            String k = op9.k(i13, "main:cc:");
                            tr4 a2 = sd3Var2.e((ur4) list3.get(i13)).a();
                            a2.m = "main";
                            arrayList4.add(new fac(k, new ur4(a2)));
                        }
                    }
                    sd3Var = sd3Var2;
                } else {
                    map = map3;
                    sd3Var = sd3Var2;
                    ur4[] ur4VarArr5 = new ur4[i3];
                    for (int i14 = 0; i14 < i3; i14++) {
                        ur4VarArr5[i14] = h(ur4VarArr[i14], ur4Var, true);
                    }
                    arrayList4.add(new fac("main", ur4VarArr5));
                }
                tr4 tr4Var2 = new tr4();
                str = "ID3";
                tr4Var2.a = str;
                tr4Var2.s = gm7.n("application/id3");
                tr4Var2.m = "main";
                fac facVar = new fac("main:id3", new ur4(tr4Var2));
                arrayList4.add(facVar);
                f.D((fac[]) arrayList4.toArray(new fac[0]), arrayList4.indexOf(facVar));
            } else {
                map = map3;
                str = "ID3";
                sd3Var = sd3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i15 = 0;
        while (i15 < c2.size()) {
            String str4 = ((dn5) c2.get(i15)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i16 = 0; i16 < c2.size(); i16++) {
                    if (str4.equals(((dn5) c2.get(i16)).a.c)) {
                        dn5 dn5Var2 = (dn5) c2.get(i16);
                        ur4 ur4Var4 = dn5Var2.a.a;
                        arrayList5.add(dn5Var2);
                        arrayList6.add(ur4Var4);
                        z7 &= wkc.v(1, ur4Var4.l) == 1;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = wkc.a;
                arrayList = arrayList5;
                i2 = i15;
                cu5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                in5 f2 = f(concat, 1, (dn5[]) arrayList5.toArray(new dn5[0]), (ur4[]) arrayList6.toArray(new ur4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(f2);
                if (z && z7) {
                    String concat2 = concat.concat(":id3");
                    tr4 tr4Var3 = new tr4();
                    tr4Var3.a = str;
                    tr4Var3.s = gm7.n("application/id3");
                    tr4Var3.m = concat;
                    f2.D(new fac[]{new fac(concat, (ur4[]) arrayList2.toArray(new ur4[0])), new fac(concat2, new ur4(tr4Var3))}, 1);
                }
            } else {
                arrayList = arrayList5;
                i2 = i15;
                cu5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            }
            i15 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = cu5Var;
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
            String str6 = ((dn5) c3.get(i17)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i18 = 0; i18 < c3.size(); i18++) {
                    if (str6.equals(((dn5) c3.get(i18)).a.c)) {
                        dn5 dn5Var3 = (dn5) c3.get(i18);
                        arrayList7.add(dn5Var3);
                        arrayList8.add(dn5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                ur4[] ur4VarArr6 = (ur4[]) arrayList8.toArray(new ur4[0]);
                String str7 = wkc.a;
                dn5[] dn5VarArr2 = (dn5[]) arrayList7.toArray(new dn5[0]);
                au5 au5Var = cu5.b;
                i = i17;
                in5 f3 = f(concat3, 3, dn5VarArr2, ur4VarArr6, null, mh9.e, map4, j);
                arrayList3.add(f3);
                int length = ur4VarArr6.length;
                ur4[] ur4VarArr7 = new ur4[length];
                for (int i19 = 0; i19 < length; i19++) {
                    ur4VarArr7[i19] = sd3Var.e(ur4VarArr6[i19]);
                }
                f3.D(new fac[]{new fac(concat3, ur4VarArr7)}, new int[0]);
            } else {
                i = i17;
            }
            i17 = i + 1;
        }
        in5[] in5VarArr2 = (in5[]) arrayList3.toArray(new in5[0]);
        this.K = in5VarArr2;
        this.I = in5VarArr2.length;
        int i20 = 0;
        while (true) {
            int i21 = this.M;
            in5VarArr = this.K;
            if (i20 >= i21) {
                break;
            }
            in5VarArr[i20].d.m = true;
            i20++;
        }
        for (in5 in5Var : in5VarArr) {
            if (!in5Var.U) {
                rg6 rg6Var = new rg6();
                rg6Var.a = in5Var.g0;
                in5Var.s(new sg6(rg6Var));
            }
        }
        this.L = this.K;
    }

    @Override // qz6
    public final gac r() {
        gac gacVar = this.J;
        gacVar.getClass();
        return gacVar;
    }

    @Override // iga
    public final boolean s(sg6 sg6Var) {
        if (this.J != null) {
            return this.N.s(sg6Var);
        }
        for (in5 in5Var : this.K) {
            if (!in5Var.U) {
                rg6 rg6Var = new rg6();
                rg6Var.a = in5Var.g0;
                in5Var.s(new sg6(rg6Var));
            }
        }
        return false;
    }

    @Override // iga
    public final long t() {
        return this.N.t();
    }

    @Override // iga
    public final void u(long j) {
        this.N.u(j);
    }

    @Override // qz6
    public final void d() {
    }
}
