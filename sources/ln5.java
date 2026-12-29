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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ln5 implements m17, do5 {
    public final boolean H;
    public final mq8 I;
    public final be3 J = new be3((Object) this, (byte) 13);
    public l17 K;
    public int L;
    public b0f M;
    public ko5[] N;
    public ko5[] O;
    public int P;
    public gt2 Q;
    public long R;
    public final ae3 a;
    public final fe3 b;
    public final zd3 c;
    public final b1f d;
    public final fv3 e;
    public final cv3 f;
    public final d8i h;
    public final wq n;
    public final cl2 r;
    public final IdentityHashMap s;
    public final whe w;
    public final lo7 x;
    public final boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public ln5(ae3 ae3Var, fe3 fe3Var, zd3 zd3Var, b1f b1fVar, fv3 fv3Var, cv3 cv3Var, d8i d8iVar, wq wqVar, cl2 cl2Var, lo7 lo7Var, boolean z, int i, mq8 mq8Var) {
        this.a = ae3Var;
        this.b = fe3Var;
        this.c = zd3Var;
        this.d = b1fVar;
        this.e = fv3Var;
        this.f = cv3Var;
        this.h = d8iVar;
        this.n = wqVar;
        this.r = cl2Var;
        this.x = lo7Var;
        this.y = z;
        this.H = i;
        this.I = mq8Var;
        lo7Var.getClass();
        yr4 yr4Var = fv5.b;
        gj9 gj9Var = gj9.e;
        this.Q = new gt2(gj9Var, gj9Var);
        this.s = new IdentityHashMap();
        this.w = new whe((byte) 2);
        this.N = new ko5[0];
        this.O = new ko5[0];
        this.R = Long.MIN_VALUE;
    }

    public static et4 e(et4 et4Var, et4 et4Var2, boolean z) {
        on7 on7Var;
        int i;
        String str;
        String str2;
        fv5 fv5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        yr4 yr4Var = fv5.b;
        gj9 gj9Var = gj9.e;
        int i5 = -1;
        if (et4Var2 != null) {
            str2 = et4Var2.l;
            on7Var = et4Var2.m;
            i2 = et4Var2.N;
            i = et4Var2.e;
            i3 = et4Var2.f;
            str = et4Var2.d;
            str3 = et4Var2.b;
            fv5Var = et4Var2.c;
        } else {
            String y = lbf.y(1, et4Var.l);
            on7Var = et4Var.m;
            if (z) {
                i2 = et4Var.N;
                i = et4Var.e;
                i3 = et4Var.f;
                str = et4Var.d;
                str3 = et4Var.b;
                str2 = y;
                fv5Var = et4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = y;
                fv5Var = gj9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = xn7.d(str2);
        if (z) {
            int i6 = et4Var.i;
            i5 = et4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        dt4 dt4Var = new dt4();
        dt4Var.a = et4Var.a;
        dt4Var.b = str3;
        dt4Var.c = fv5.q(fv5Var);
        dt4Var.r = xn7.n(et4Var.s);
        dt4Var.s = xn7.n(d);
        dt4Var.k = str2;
        dt4Var.l = on7Var;
        dt4Var.i = i4;
        dt4Var.j = i5;
        dt4Var.M = i2;
        dt4Var.e = i;
        dt4Var.f = i3;
        dt4Var.d = str;
        return new et4(dt4Var);
    }

    @Override // do5
    public final void a() {
        for (ko5 ko5Var : this.N) {
            d57 d57Var = ko5Var.s;
            in5 in5Var = ko5Var.d;
            ArrayList arrayList = ko5Var.H;
            if (!arrayList.isEmpty()) {
                kn5 kn5Var = (kn5) gth.c(arrayList);
                int c = in5Var.c(kn5Var);
                int i = kn5Var.I;
                if (c == 1) {
                    if (!kn5Var.h()) {
                        wyh.q(i != -1);
                        un5 b = in5Var.g.b(kn5Var.y, false);
                        b.getClass();
                        fv5 fv5Var = b.r;
                        int i2 = (int) (kn5Var.s - b.k);
                        kn5Var.e0 = i2 < 0 ? 0L : ((pn5) (i2 < fv5Var.size() ? ((rn5) fv5Var.get(i2)).y : b.s).get(i)).c;
                    }
                } else if (c == 0) {
                    ko5Var.L.post(new va5(ko5Var, kn5Var, (byte) 14));
                } else if (c == 2 && !ko5Var.n0 && d57Var.T()) {
                    d57Var.v();
                }
            }
        }
        this.K.p(this);
    }

    @Override // m17
    public final long b(long j) {
        this.R = j;
        for (ko5 ko5Var : this.N) {
            ko5Var.H(j);
        }
        return j;
    }

    @Override // do5
    public final boolean c(Uri uri, ne neVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        gh6 gh6Var;
        int u;
        ko5[] ko5VarArr = this.N;
        int length = ko5VarArr.length;
        int i2 = 0;
        boolean z4 = false;
        while (i2 < length) {
            ko5 ko5Var = ko5VarArr[i2];
            in5 in5Var = ko5Var.d;
            fo5[] fo5VarArr = in5Var.e;
            HashMap hashMap = in5Var.g.d;
            int length2 = fo5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                fo5 fo5Var = fo5VarArr[i3];
                ee3 ee3Var = (ee3) hashMap.get(uri);
                if (fo5Var.equals(ee3Var != null ? ee3Var.a : null)) {
                    if (z) {
                        gh6Var = null;
                    } else {
                        fh6 a = in5Var.a(uri);
                        ko5Var.r.getClass();
                        gh6Var = d8i.e(a, neVar);
                    }
                    in5Var.p = uri;
                    if (gh6Var != null) {
                        byte b = gh6Var.a;
                        jn5 jn5Var = in5Var.h;
                        if (jn5Var == null || !jn5Var.k) {
                            jn5Var = null;
                        }
                        i = i2;
                        boolean z5 = false;
                        long j = gh6Var.b;
                        if (b == 1) {
                            z2 = false;
                            if (jn5Var != null) {
                                in5Var.s.f();
                                z3 = jn5Var.a(j);
                            } else {
                                ee3 ee3Var2 = (ee3) hashMap.get(uri);
                                if (ee3Var2 != null) {
                                    z3 = ee3Var2.a(j, uri, null);
                                }
                            }
                        } else {
                            if (b != 2) {
                                rfe.b(mob.j(b, "Invalid fallback selection type: "));
                                return false;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= fo5VarArr.length) {
                                    z2 = z5;
                                    i4 = -1;
                                    break;
                                }
                                fo5 fo5Var2 = fo5VarArr[i4];
                                z2 = z5;
                                ee3 ee3Var3 = (ee3) hashMap.get(uri);
                                if (fo5Var2.equals(ee3Var3 != null ? ee3Var3.a : null)) {
                                    break;
                                }
                                i4++;
                                z5 = z2;
                            }
                            if (i4 != -1 && (u = in5Var.s.u(i4)) != -1 && in5Var.s.p(u, j)) {
                                ee3 ee3Var4 = (ee3) hashMap.get(uri);
                                if (ee3Var4 != null ? ee3Var4.a(j, uri, null) : z2) {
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
        this.K.p(this);
        return z4;
    }

    public final ko5 d(String str, int i, fo5[] fo5VarArr, et4[] et4VarArr, et4 et4Var, List list, Map map, long j) {
        ko5 ko5Var = new ko5(str, i, this.J, new in5(this.a, this.b, fo5VarArr, et4VarArr, this.c, this.d, this.w, list, this.I), map, this.r, j, et4Var, this.e, this.f, this.h, this.n, this.H ? 1 : 0, null);
        ko5Var.H(this.R);
        return ko5Var;
    }

    @Override // iia
    public final boolean f() {
        return this.Q.f();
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
    @Override // m17
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long g(sa4[] sa4VarArr, boolean[] zArr, y2a[] y2aVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        y2a[] y2aVarArr2;
        int[] iArr;
        boolean z;
        ?? r9;
        in5 in5Var;
        int i;
        int i2;
        y2a[] y2aVarArr3;
        int i3;
        int[] iArr2;
        ko5[] ko5VarArr;
        ko5 ko5Var;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        ?? r10;
        int i7;
        sa4[] sa4VarArr2;
        int[] iArr3 = new int[sa4VarArr.length];
        int[] iArr4 = new int[sa4VarArr.length];
        int i8 = 0;
        while (true) {
            int length = sa4VarArr.length;
            identityHashMap = this.s;
            if (i8 >= length) {
                break;
            }
            y2a y2aVar = y2aVarArr[i8];
            iArr3[i8] = y2aVar == null ? -1 : ((Integer) identityHashMap.get(y2aVar)).intValue();
            iArr4[i8] = -1;
            sa4 sa4Var = sa4VarArr[i8];
            if (sa4Var != null) {
                a0f c = sa4Var.c();
                int i9 = 0;
                while (true) {
                    ko5[] ko5VarArr2 = this.N;
                    if (i9 < ko5VarArr2.length) {
                        ko5 ko5Var2 = ko5VarArr2[i9];
                        ko5Var2.d();
                        if (ko5Var2.c0.b(c) != -1) {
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
        int length2 = sa4VarArr.length;
        y2a[] y2aVarArr4 = new y2a[length2];
        int length3 = sa4VarArr.length;
        y2a[] y2aVarArr5 = new y2a[length3];
        int length4 = sa4VarArr.length;
        sa4[] sa4VarArr3 = new sa4[length4];
        boolean z5 = false;
        ko5[] ko5VarArr3 = new ko5[this.N.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        while (i11 < this.N.length) {
            int i13 = length2;
            ?? r7 = z5;
            while (true) {
                y2aVarArr2 = y2aVarArr4;
                if (r7 >= sa4VarArr.length) {
                    break;
                }
                y2aVarArr5[r7] = iArr3[r7] == i11 ? y2aVarArr[r7] : null;
                sa4VarArr3[r7] = iArr4[r7] == i11 ? sa4VarArr[r7] : null;
                y2aVarArr4 = y2aVarArr2;
                r7++;
            }
            ko5 ko5Var3 = this.N[i11];
            d57 d57Var = ko5Var3.s;
            int i14 = i11;
            in5 in5Var2 = ko5Var3.d;
            fo5[] fo5VarArr = in5Var2.e;
            fe3 fe3Var = in5Var2.g;
            ArrayList arrayList = ko5Var3.H;
            ko5Var3.d();
            int i15 = ko5Var3.Y;
            ?? r29 = y2aVarArr5;
            ?? r72 = z5;
            while (r72 < length4) {
                go5 go5Var = (go5) r29[r72];
                if (go5Var == null || (sa4VarArr3[r72] != null && zArr[r72])) {
                    i7 = r72;
                    sa4VarArr2 = sa4VarArr3;
                } else {
                    i7 = r72;
                    ko5Var3.Y--;
                    sa4VarArr2 = sa4VarArr3;
                    if (go5Var.c != -1) {
                        ko5 ko5Var4 = go5Var.b;
                        int i16 = go5Var.a;
                        ko5Var4.d();
                        ko5Var4.e0.getClass();
                        int i17 = ko5Var4.e0[i16];
                        if (i17 >= 0) {
                            wyh.q(ko5Var4.h0[i17]);
                            ko5Var4.h0[i17] = z5;
                        }
                        go5Var.c = -1;
                    }
                    r29[i7] = 0;
                }
                sa4VarArr3 = sa4VarArr2;
                r72 = i7 + 1;
            }
            sa4[] sa4VarArr4 = sa4VarArr3;
            boolean z7 = true;
            if (!z6) {
                if (!ko5Var3.m0) {
                    iArr = iArr3;
                } else if (i15 != 0) {
                    iArr = iArr3;
                }
                z = z5;
                sa4 sa4Var2 = in5Var2.s;
                boolean z8 = z;
                sa4 sa4Var3 = sa4Var2;
                r9 = z5;
                while (r9 < length4) {
                    int i18 = r9;
                    sa4 sa4Var4 = sa4VarArr4[i18];
                    int i19 = length4;
                    if (sa4Var4 != null) {
                        boolean z9 = z8;
                        int b = ko5Var3.c0.b(sa4Var4.c());
                        if (b == ko5Var3.f0) {
                            Uri b2 = fo5VarArr[in5Var2.s.m()].b();
                            ee3 ee3Var = (ee3) fe3Var.d.get(b2);
                            if (ee3Var != null) {
                                HashMap hashMap = ee3Var.b;
                                wyh.q(hashMap.containsKey(b2));
                                de3 de3Var = (de3) hashMap.get(b2);
                                de3Var.getClass();
                                de3Var.x = z5;
                            }
                            in5Var2.s = sa4Var4;
                            sa4Var3 = sa4Var4;
                        }
                        if (r29[i18] == 0) {
                            ko5Var3.Y++;
                            go5 go5Var2 = new go5(ko5Var3, b);
                            r29[i18] = go5Var2;
                            zArr2[i18] = z7;
                            if (ko5Var3.e0 != null) {
                                go5Var2.b();
                                int i20 = ko5Var3.e0[b];
                                if (!z9 && i20 >= 0) {
                                    jo5 jo5Var = ko5Var3.P[i20];
                                    z8 = (jo5Var.v() == 0 || jo5Var.J(j, z7)) ? false : true;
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
                if (ko5Var3.Y != 0) {
                    Uri b3 = fo5VarArr[in5Var2.s.m()].b();
                    ee3 ee3Var2 = (ee3) fe3Var.d.get(b3);
                    if (ee3Var2 != null) {
                        HashMap hashMap2 = ee3Var2.b;
                        wyh.q(hashMap2.containsKey(b3));
                        de3 de3Var2 = (de3) hashMap2.get(b3);
                        de3Var2.getClass();
                        de3Var2.x = false;
                    }
                    in5Var2.o = null;
                    ko5Var3.a0 = null;
                    ko5Var3.l0 = true;
                    arrayList.clear();
                    if (d57Var.T()) {
                        if (ko5Var3.W) {
                            for (jo5 jo5Var2 : ko5Var3.P) {
                                jo5Var2.l();
                            }
                        }
                        d57Var.v();
                    } else {
                        ko5Var3.F();
                    }
                    in5Var = in5Var2;
                    i4 = i10;
                    i2 = i13;
                    y2aVarArr3 = y2aVarArr2;
                    i3 = i14;
                    z2 = z10;
                    iArr2 = iArr4;
                    ko5VarArr = ko5VarArr3;
                    ko5Var = ko5Var3;
                } else {
                    boolean z11 = true;
                    if (arrayList.isEmpty() || Objects.equals(sa4Var3, sa4Var2)) {
                        in5Var = in5Var2;
                        i = i10;
                        i2 = i13;
                        y2aVarArr3 = y2aVarArr2;
                        i3 = i14;
                        iArr2 = iArr4;
                        ko5VarArr = ko5VarArr3;
                        ko5Var = ko5Var3;
                    } else {
                        if (ko5Var3.m0) {
                            in5Var = in5Var2;
                            i = i10;
                            i2 = i13;
                            y2aVarArr3 = y2aVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            ko5VarArr = ko5VarArr3;
                            ko5Var = ko5Var3;
                        } else {
                            long j2 = j < 0 ? -j : 0L;
                            kn5 y = ko5Var3.y();
                            long j3 = j2;
                            iu6[] b4 = in5Var2.b(y, j);
                            in5Var = in5Var2;
                            List list = ko5Var3.I;
                            i = i10;
                            i2 = i13;
                            y2aVarArr3 = y2aVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            ko5VarArr = ko5VarArr3;
                            ko5Var = ko5Var3;
                            sa4 sa4Var5 = sa4Var3;
                            sa4Var5.b(j, j3, -9223372036854775807L, list, b4);
                            z11 = true;
                        }
                        ko5Var.l0 = z11;
                        z3 = z11;
                        z2 = z3;
                        if (z2) {
                            i4 = i;
                        } else {
                            ko5Var.G(j, z3);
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
                ArrayList arrayList2 = ko5Var.M;
                arrayList2.clear();
                for (i5 = 0; i5 < i4; i5++) {
                    ?? r8 = r29[i5];
                    if (r8 != 0) {
                        arrayList2.add((go5) r8);
                    }
                }
                ko5Var.m0 = true;
                i6 = 0;
                z4 = false;
                while (i6 < sa4VarArr.length) {
                    ?? r82 = r29[i6];
                    int i23 = i3;
                    if (iArr2[i6] == i23) {
                        r82.getClass();
                        r10 = y2aVarArr3;
                        r10[i6] = r82;
                        identityHashMap.put(r82, Integer.valueOf(i23));
                        z4 = true;
                    } else {
                        r10 = y2aVarArr3;
                        if (iArr[i6] == i23) {
                            wyh.q(r82 == 0);
                        }
                    }
                    i6++;
                    y2aVarArr3 = r10;
                    i3 = i23;
                }
                y2a[] y2aVarArr6 = y2aVarArr3;
                int i24 = i3;
                if (!z4) {
                    int i25 = i12;
                    ko5VarArr[i25] = ko5Var;
                    i12 = i25 + 1;
                    if (i25 == 0) {
                        in5Var.m = true;
                        if (!z2) {
                            ko5[] ko5VarArr4 = this.O;
                            if (ko5VarArr4.length != 0 && ko5Var == ko5VarArr4[0]) {
                            }
                        }
                        ((SparseArray) this.w.b).clear();
                        z6 = true;
                    } else {
                        in5Var.m = i24 < this.P;
                    }
                }
                i11 = i24 + 1;
                iArr4 = iArr2;
                iArr3 = iArr;
                ko5VarArr3 = ko5VarArr;
                y2aVarArr5 = r29;
                sa4VarArr3 = sa4VarArr4;
                length2 = i2;
                z5 = false;
                i10 = i4;
                y2aVarArr4 = y2aVarArr6;
                length4 = i21;
            }
            iArr = iArr3;
            z = true;
            sa4 sa4Var22 = in5Var2.s;
            boolean z82 = z;
            sa4 sa4Var32 = sa4Var22;
            r9 = z5;
            while (r9 < length4) {
            }
            int i212 = length4;
            boolean z102 = z82;
            if (ko5Var3.Y != 0) {
            }
            ArrayList arrayList22 = ko5Var.M;
            arrayList22.clear();
            while (i5 < i4) {
            }
            ko5Var.m0 = true;
            i6 = 0;
            z4 = false;
            while (i6 < sa4VarArr.length) {
            }
            y2a[] y2aVarArr62 = y2aVarArr3;
            int i242 = i3;
            if (!z4) {
            }
            i11 = i242 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            ko5VarArr3 = ko5VarArr;
            y2aVarArr5 = r29;
            sa4VarArr3 = sa4VarArr4;
            length2 = i2;
            z5 = false;
            i10 = i4;
            y2aVarArr4 = y2aVarArr62;
            length4 = i212;
        }
        boolean z12 = z5;
        System.arraycopy(y2aVarArr4, z12 ? 1 : 0, y2aVarArr, z12 ? 1 : 0, length2);
        ko5[] ko5VarArr5 = (ko5[]) lbf.Z(i12, ko5VarArr3);
        this.O = ko5VarArr5;
        gj9 r = fv5.r(ko5VarArr5);
        AbstractList b5 = suh.b(r, new h51((byte) 8));
        this.x.getClass();
        this.Q = new gt2(r, b5);
        return j;
    }

    @Override // iia
    public final long j() {
        return this.Q.j();
    }

    @Override // m17
    public final long k(long j, c9a c9aVar) {
        ko5[] ko5VarArr = this.O;
        int length = ko5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            ko5 ko5Var = ko5VarArr[i];
            if (ko5Var.U == 2) {
                in5 in5Var = ko5Var.d;
                fe3 fe3Var = in5Var.g;
                int d = in5Var.s.d();
                fo5[] fo5VarArr = in5Var.e;
                un5 b = (d >= fo5VarArr.length || d == -1) ? null : fe3Var.b(fo5VarArr[in5Var.s.m()].b(), true);
                if (b != null) {
                    fv5 fv5Var = b.r;
                    if (!fv5Var.isEmpty()) {
                        long j2 = b.h - fe3Var.P;
                        long j3 = j - j2;
                        int d2 = lbf.d(fv5Var, Long.valueOf(j3), true);
                        long j4 = ((rn5) fv5Var.get(d2)).e;
                        return c9aVar.a(j3, j4, (!b.c || d2 == fv5Var.size() - 1) ? j4 : ((rn5) fv5Var.get(d2 + 1)).e) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // m17
    public final void l() {
        for (ko5 ko5Var : this.N) {
            ko5Var.C();
            if (ko5Var.n0 && !ko5Var.X) {
                throw u88.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // m17
    public final long m(long j) {
        ko5[] ko5VarArr = this.O;
        if (ko5VarArr.length > 0) {
            boolean G = ko5VarArr[0].G(j, false);
            int i = 1;
            while (true) {
                ko5[] ko5VarArr2 = this.O;
                if (i >= ko5VarArr2.length) {
                    break;
                }
                ko5VarArr2[i].G(j, G);
                i++;
            }
            if (G) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override // m17
    public final void n(long j) {
        for (ko5 ko5Var : this.O) {
            if (ko5Var.W && !ko5Var.A()) {
                int length = ko5Var.P.length;
                for (int i = 0; i < length; i++) {
                    ko5Var.P[i].k(j, ko5Var.h0[i]);
                }
            }
        }
    }

    @Override // m17
    public final long q() {
        return -9223372036854775807L;
    }

    @Override // m17
    public final void r(l17 l17Var, long j) {
        String str;
        ae3 ae3Var;
        boolean z;
        Map map;
        ko5[] ko5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        fv5 fv5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.K = l17Var;
        fe3 fe3Var = this.b;
        fe3Var.e.add(this);
        yn5 yn5Var = fe3Var.w;
        yn5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        fv5 c = fe3Var.c(0);
        c.getClass();
        fv5 c2 = fe3Var.c(2);
        c2.getClass();
        fv5 c3 = fe3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.L = 0;
        ArrayList arrayList3 = new ArrayList();
        ae3 ae3Var2 = this.a;
        boolean z4 = this.y;
        if (isEmpty) {
            str = "ID3";
            ae3Var = ae3Var2;
            z = z4;
            map = map3;
        } else {
            et4 et4Var = yn5Var.j;
            List list2 = yn5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                et4 et4Var2 = ((fo5) c.get(i6)).a.a;
                int i7 = et4Var2.B;
                String str2 = et4Var2.l;
                if (i7 > 0 || lbf.y(2, str2) != null) {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                } else if (lbf.y(1, str2) != null) {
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
            fo5[] fo5VarArr = new fo5[i3];
            et4[] et4VarArr = new et4[i3];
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
                    fo5 fo5Var = (fo5) c.get(i11);
                    fo5VarArr[i10] = fo5Var;
                    et4VarArr[i10] = fo5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = et4VarArr[0].l;
            int x = lbf.x(2, str3);
            int x2 = lbf.x(1, str3);
            boolean z6 = (x2 == 1 || (x2 == 0 && c2.isEmpty())) && x <= 1 && x2 + x > 0;
            z = z4;
            ko5 d = d("main", (z5 || x2 <= 0) ? 0 : 1, fo5VarArr, et4VarArr, et4Var, list3, map3, j);
            arrayList3.add(d);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (x > 0) {
                    et4[] et4VarArr2 = new et4[i3];
                    int i12 = 0;
                    while (i12 < i3) {
                        et4 et4Var3 = et4VarArr[i12];
                        et4[] et4VarArr3 = et4VarArr;
                        String y = lbf.y(2, et4Var3.l);
                        String d2 = xn7.d(y);
                        dt4 dt4Var = new dt4();
                        dt4Var.a = et4Var3.a;
                        dt4Var.b = et4Var3.b;
                        dt4Var.c = fv5.q(et4Var3.c);
                        dt4Var.r = xn7.n(et4Var3.s);
                        dt4Var.s = xn7.n(d2);
                        dt4Var.k = y;
                        dt4Var.l = et4Var3.m;
                        dt4Var.i = et4Var3.i;
                        dt4Var.j = et4Var3.j;
                        dt4Var.z = et4Var3.A;
                        dt4Var.A = et4Var3.B;
                        dt4Var.a(et4Var3.F);
                        dt4Var.e = et4Var3.e;
                        dt4Var.f = et4Var3.f;
                        dt4Var.K = et4Var3.L;
                        et4VarArr2[i12] = new et4(dt4Var);
                        i12++;
                        et4VarArr = et4VarArr3;
                        map3 = map3;
                    }
                    et4[] et4VarArr4 = et4VarArr;
                    map = map3;
                    arrayList4.add(new a0f("main", et4VarArr2));
                    if (x2 > 0 && (et4Var != null || c2.isEmpty())) {
                        dt4 a = e(et4VarArr4[0], et4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new a0f("main:audio", new et4(a)));
                    }
                    if (list3 != null) {
                        for (int i13 = 0; i13 < list3.size(); i13++) {
                            String j2 = mob.j(i13, "main:cc:");
                            dt4 a2 = ae3Var2.e((et4) list3.get(i13)).a();
                            a2.m = "main";
                            arrayList4.add(new a0f(j2, new et4(a2)));
                        }
                    }
                    ae3Var = ae3Var2;
                } else {
                    map = map3;
                    ae3Var = ae3Var2;
                    et4[] et4VarArr5 = new et4[i3];
                    for (int i14 = 0; i14 < i3; i14++) {
                        et4VarArr5[i14] = e(et4VarArr[i14], et4Var, true);
                    }
                    arrayList4.add(new a0f("main", et4VarArr5));
                }
                dt4 dt4Var2 = new dt4();
                str = "ID3";
                dt4Var2.a = str;
                dt4Var2.s = xn7.n("application/id3");
                dt4Var2.m = "main";
                a0f a0fVar = new a0f("main:id3", new et4(dt4Var2));
                arrayList4.add(a0fVar);
                d.D((a0f[]) arrayList4.toArray(new a0f[0]), arrayList4.indexOf(a0fVar));
            } else {
                map = map3;
                str = "ID3";
                ae3Var = ae3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i15 = 0;
        while (i15 < c2.size()) {
            String str4 = ((fo5) c2.get(i15)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i16 = 0; i16 < c2.size(); i16++) {
                    if (str4.equals(((fo5) c2.get(i16)).a.c)) {
                        fo5 fo5Var2 = (fo5) c2.get(i16);
                        et4 et4Var4 = fo5Var2.a.a;
                        arrayList5.add(fo5Var2);
                        arrayList6.add(et4Var4);
                        z7 &= lbf.x(1, et4Var4.l) == 1;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = lbf.a;
                arrayList = arrayList5;
                i2 = i15;
                fv5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                ko5 d3 = d(concat, 1, (fo5[]) arrayList5.toArray(new fo5[0]), (et4[]) arrayList6.toArray(new et4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(d3);
                if (z && z7) {
                    String concat2 = concat.concat(":id3");
                    dt4 dt4Var3 = new dt4();
                    dt4Var3.a = str;
                    dt4Var3.s = xn7.n("application/id3");
                    dt4Var3.m = concat;
                    d3.D(new a0f[]{new a0f(concat, (et4[]) arrayList2.toArray(new et4[0])), new a0f(concat2, new et4(dt4Var3))}, 1);
                }
            } else {
                arrayList = arrayList5;
                i2 = i15;
                fv5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            }
            i15 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = fv5Var;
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
            String str6 = ((fo5) c3.get(i17)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i18 = 0; i18 < c3.size(); i18++) {
                    if (str6.equals(((fo5) c3.get(i18)).a.c)) {
                        fo5 fo5Var3 = (fo5) c3.get(i18);
                        arrayList7.add(fo5Var3);
                        arrayList8.add(fo5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                et4[] et4VarArr6 = (et4[]) arrayList8.toArray(new et4[0]);
                String str7 = lbf.a;
                fo5[] fo5VarArr2 = (fo5[]) arrayList7.toArray(new fo5[0]);
                yr4 yr4Var = fv5.b;
                i = i17;
                ko5 d4 = d(concat3, 3, fo5VarArr2, et4VarArr6, null, gj9.e, map4, j);
                arrayList3.add(d4);
                int length = et4VarArr6.length;
                et4[] et4VarArr7 = new et4[length];
                for (int i19 = 0; i19 < length; i19++) {
                    et4VarArr7[i19] = ae3Var.e(et4VarArr6[i19]);
                }
                d4.D(new a0f[]{new a0f(concat3, et4VarArr7)}, new int[0]);
            } else {
                i = i17;
            }
            i17 = i + 1;
        }
        ko5[] ko5VarArr2 = (ko5[]) arrayList3.toArray(new ko5[0]);
        this.N = ko5VarArr2;
        this.L = ko5VarArr2.length;
        int i20 = 0;
        while (true) {
            int i21 = this.P;
            ko5VarArr = this.N;
            if (i20 >= i21) {
                break;
            }
            ko5VarArr[i20].d.m = true;
            i20++;
        }
        for (ko5 ko5Var : ko5VarArr) {
            if (!ko5Var.X) {
                vh6 vh6Var = new vh6();
                vh6Var.a = ko5Var.j0;
                ko5Var.t(new wh6(vh6Var));
            }
        }
        this.O = this.N;
    }

    @Override // m17
    public final b0f s() {
        b0f b0fVar = this.M;
        b0fVar.getClass();
        return b0fVar;
    }

    @Override // iia
    public final boolean t(wh6 wh6Var) {
        if (this.M != null) {
            return this.Q.t(wh6Var);
        }
        for (ko5 ko5Var : this.N) {
            if (!ko5Var.X) {
                vh6 vh6Var = new vh6();
                vh6Var.a = ko5Var.j0;
                ko5Var.t(new wh6(vh6Var));
            }
        }
        return false;
    }

    @Override // iia
    public final long u() {
        return this.Q.u();
    }

    @Override // iia
    public final void v(long j) {
        this.Q.v(j);
    }

    @Override // m17
    public final void h() {
    }
}
