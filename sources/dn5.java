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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class dn5 implements zz6, vn5 {
    public final boolean E;
    public final zo8 F;
    public final ul4 G = new ul4((Object) this, (byte) 9);
    public yz6 H;
    public int I;
    public tbc J;
    public co5[] K;
    public co5[] L;
    public int M;
    public ut2 N;
    public final long O;
    public final ee3 a;
    public final ie3 b;
    public final ui9 c;
    public final ucc d;
    public final mu3 e;
    public final ju3 f;
    public final ohf h;
    public final kq n;
    public final s37 r;
    public final IdentityHashMap s;
    public final hx8 w;
    public final en7 x;
    public final boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public dn5(ee3 ee3Var, ie3 ie3Var, ui9 ui9Var, ucc uccVar, mu3 mu3Var, ju3 ju3Var, ohf ohfVar, kq kqVar, s37 s37Var, en7 en7Var, boolean z, int i, zo8 zo8Var) {
        this.a = ee3Var;
        this.b = ie3Var;
        this.c = ui9Var;
        this.d = uccVar;
        this.e = mu3Var;
        this.f = ju3Var;
        this.h = ohfVar;
        this.n = kqVar;
        this.r = s37Var;
        this.x = en7Var;
        this.y = z;
        this.E = i;
        this.F = zo8Var;
        en7Var.getClass();
        uu5 uu5Var = wu5.b;
        fi9 fi9Var = fi9.e;
        this.N = new ut2(fi9Var, fi9Var);
        this.s = new IdentityHashMap();
        this.w = new hx8((byte) 24);
        this.K = new co5[0];
        this.L = new co5[0];
        this.O = Long.MIN_VALUE;
    }

    public static fs4 i(fs4 fs4Var, fs4 fs4Var2, boolean z) {
        hm7 hm7Var;
        int i;
        String str;
        String str2;
        wu5 wu5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        uu5 uu5Var = wu5.b;
        fi9 fi9Var = fi9.e;
        int i5 = -1;
        if (fs4Var2 != null) {
            str2 = fs4Var2.l;
            hm7Var = fs4Var2.m;
            i2 = fs4Var2.N;
            i = fs4Var2.e;
            i3 = fs4Var2.f;
            str = fs4Var2.d;
            str3 = fs4Var2.b;
            wu5Var = fs4Var2.c;
        } else {
            String w = gmc.w(1, fs4Var.l);
            hm7Var = fs4Var.m;
            if (z) {
                i2 = fs4Var.N;
                i = fs4Var.e;
                i3 = fs4Var.f;
                str = fs4Var.d;
                str3 = fs4Var.b;
                str2 = w;
                wu5Var = fs4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                wu5Var = fi9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = qm7.d(str2);
        if (z) {
            int i6 = fs4Var.i;
            i5 = fs4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        es4 es4Var = new es4();
        es4Var.a = fs4Var.a;
        es4Var.b = str3;
        es4Var.c = wu5.q(wu5Var);
        es4Var.r = qm7.n(fs4Var.s);
        es4Var.s = qm7.n(d);
        es4Var.k = str2;
        es4Var.l = hm7Var;
        es4Var.i = i4;
        es4Var.j = i5;
        es4Var.M = i2;
        es4Var.e = i;
        es4Var.f = i3;
        es4Var.d = str;
        return new fs4(es4Var);
    }

    @Override // vn5
    public final void a() {
        for (co5 co5Var : this.K) {
            s37 s37Var = co5Var.s;
            an5 an5Var = co5Var.d;
            ArrayList arrayList = co5Var.E;
            if (!arrayList.isEmpty()) {
                cn5 cn5Var = (cn5) b1f.b(arrayList);
                int c = an5Var.c(cn5Var);
                int i = cn5Var.F;
                if (c == 1) {
                    if (!cn5Var.h()) {
                        a7f.p(i != -1);
                        mn5 b = an5Var.g.b(cn5Var.y, false);
                        b.getClass();
                        wu5 wu5Var = b.r;
                        int i2 = (int) (cn5Var.s - b.k);
                        cn5Var.b0 = i2 < 0 ? 0L : ((hn5) (i2 < wu5Var.size() ? ((jn5) wu5Var.get(i2)).y : b.s).get(i)).c;
                    }
                } else if (c == 0) {
                    co5Var.I.post(new pj5(co5Var, cn5Var, (byte) 5));
                } else if (c == 2 && !co5Var.k0 && s37Var.Y()) {
                    s37Var.s();
                }
            }
        }
        this.H.c(this);
    }

    @Override // vn5
    public final boolean b(Uri uri, qd qdVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        xg6 xg6Var;
        int u;
        co5[] co5VarArr = this.K;
        int length = co5VarArr.length;
        int i2 = 0;
        boolean z4 = false;
        while (i2 < length) {
            co5 co5Var = co5VarArr[i2];
            an5 an5Var = co5Var.d;
            xn5[] xn5VarArr = an5Var.e;
            HashMap hashMap = an5Var.g.d;
            int length2 = xn5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                xn5 xn5Var = xn5VarArr[i3];
                he3 he3Var = (he3) hashMap.get(uri);
                if (xn5Var.equals(he3Var != null ? he3Var.a : null)) {
                    if (z) {
                        xg6Var = null;
                    } else {
                        wg6 a = an5Var.a(uri);
                        co5Var.r.getClass();
                        xg6Var = ohf.u3(a, qdVar);
                    }
                    an5Var.p = uri;
                    if (xg6Var != null) {
                        byte b = xg6Var.a;
                        bn5 bn5Var = an5Var.h;
                        if (bn5Var == null || !bn5Var.k) {
                            bn5Var = null;
                        }
                        i = i2;
                        boolean z5 = false;
                        long j = xg6Var.b;
                        if (b == 1) {
                            z2 = false;
                            if (bn5Var != null) {
                                an5Var.s.f();
                                z3 = bn5Var.a(j);
                            } else {
                                he3 he3Var2 = (he3) hashMap.get(uri);
                                if (he3Var2 != null) {
                                    z3 = he3Var2.a(j, uri, null);
                                }
                            }
                        } else {
                            if (b != 2) {
                                irb.b(ms9.j(b, "Invalid fallback selection type: "));
                                return false;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= xn5VarArr.length) {
                                    z2 = z5;
                                    i4 = -1;
                                    break;
                                }
                                xn5 xn5Var2 = xn5VarArr[i4];
                                z2 = z5;
                                he3 he3Var3 = (he3) hashMap.get(uri);
                                if (xn5Var2.equals(he3Var3 != null ? he3Var3.a : null)) {
                                    break;
                                }
                                i4++;
                                z5 = z2;
                            }
                            if (i4 != -1 && (u = an5Var.s.u(i4)) != -1 && an5Var.s.p(u, j)) {
                                he3 he3Var4 = (he3) hashMap.get(uri);
                                if (he3Var4 != null ? he3Var4.a(j, uri, null) : z2) {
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
        this.H.c(this);
        return z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final co5 c(String str, int i, xn5[] xn5VarArr, fs4[] fs4VarArr, fs4 fs4Var, List list, Map map, long j) {
        boolean z;
        co5 co5Var = new co5(str, i, this.G, new an5(this.a, this.b, xn5VarArr, fs4VarArr, this.c, this.d, this.w, list, this.F), map, this.r, j, fs4Var, this.e, this.f, this.h, this.n, this.E ? 1 : 0, null);
        boolean z2 = co5Var.k0;
        long j2 = this.O;
        if (z2) {
            long j3 = co5Var.l0;
            if (j3 != Long.MIN_VALUE && (j2 == Long.MIN_VALUE || j2 > j3)) {
                z = true;
                co5Var.l0 = j2;
                if (co5Var.T) {
                    for (bo5 bo5Var : co5Var.M) {
                        bo5Var.K(j2);
                    }
                }
                if (z) {
                    co5Var.k0 = false;
                    co5Var.c.c(co5Var);
                }
                return co5Var;
            }
        }
        z = false;
        co5Var.l0 = j2;
        if (co5Var.T) {
        }
        if (z) {
        }
        return co5Var;
    }

    @Override // fha
    public final boolean d() {
        return this.N.d();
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
    @Override // zz6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long e(aa4[] aa4VarArr, boolean[] zArr, u1a[] u1aVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        u1a[] u1aVarArr2;
        int[] iArr;
        boolean z;
        ?? r9;
        an5 an5Var;
        int i;
        int i2;
        u1a[] u1aVarArr3;
        int i3;
        int[] iArr2;
        co5[] co5VarArr;
        co5 co5Var;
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
            u1a u1aVar = u1aVarArr[i8];
            iArr3[i8] = u1aVar == null ? -1 : ((Integer) identityHashMap.get(u1aVar)).intValue();
            iArr4[i8] = -1;
            aa4 aa4Var = aa4VarArr[i8];
            if (aa4Var != null) {
                sbc c = aa4Var.c();
                int i9 = 0;
                while (true) {
                    co5[] co5VarArr2 = this.K;
                    if (i9 < co5VarArr2.length) {
                        co5 co5Var2 = co5VarArr2[i9];
                        co5Var2.b();
                        if (co5Var2.Z.b(c) != -1) {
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
        u1a[] u1aVarArr4 = new u1a[length2];
        int length3 = aa4VarArr.length;
        u1a[] u1aVarArr5 = new u1a[length3];
        int length4 = aa4VarArr.length;
        aa4[] aa4VarArr3 = new aa4[length4];
        boolean z5 = false;
        co5[] co5VarArr3 = new co5[this.K.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        while (i11 < this.K.length) {
            int i13 = length2;
            ?? r7 = z5;
            while (true) {
                u1aVarArr2 = u1aVarArr4;
                if (r7 >= aa4VarArr.length) {
                    break;
                }
                u1aVarArr5[r7] = iArr3[r7] == i11 ? u1aVarArr[r7] : null;
                aa4VarArr3[r7] = iArr4[r7] == i11 ? aa4VarArr[r7] : null;
                u1aVarArr4 = u1aVarArr2;
                r7++;
            }
            co5 co5Var3 = this.K[i11];
            s37 s37Var = co5Var3.s;
            int i14 = i11;
            an5 an5Var2 = co5Var3.d;
            xn5[] xn5VarArr = an5Var2.e;
            ie3 ie3Var = an5Var2.g;
            ArrayList arrayList = co5Var3.E;
            co5Var3.b();
            int i15 = co5Var3.V;
            ?? r29 = u1aVarArr5;
            ?? r72 = z5;
            while (r72 < length4) {
                yn5 yn5Var = (yn5) r29[r72];
                if (yn5Var == null || (aa4VarArr3[r72] != null && zArr[r72])) {
                    i7 = r72;
                    aa4VarArr2 = aa4VarArr3;
                } else {
                    i7 = r72;
                    co5Var3.V--;
                    aa4VarArr2 = aa4VarArr3;
                    if (yn5Var.c != -1) {
                        co5 co5Var4 = yn5Var.b;
                        int i16 = yn5Var.a;
                        co5Var4.b();
                        co5Var4.b0.getClass();
                        int i17 = co5Var4.b0[i16];
                        if (i17 >= 0) {
                            a7f.p(co5Var4.e0[i17]);
                            co5Var4.e0[i17] = z5;
                        }
                        yn5Var.c = -1;
                    }
                    r29[i7] = 0;
                }
                aa4VarArr3 = aa4VarArr2;
                r72 = i7 + 1;
            }
            aa4[] aa4VarArr4 = aa4VarArr3;
            boolean z7 = true;
            if (!z6) {
                if (!co5Var3.j0) {
                    iArr = iArr3;
                } else if (i15 != 0) {
                    iArr = iArr3;
                }
                z = z5;
                aa4 aa4Var2 = an5Var2.s;
                boolean z8 = z;
                aa4 aa4Var3 = aa4Var2;
                r9 = z5;
                while (r9 < length4) {
                    int i18 = r9;
                    aa4 aa4Var4 = aa4VarArr4[i18];
                    int i19 = length4;
                    if (aa4Var4 != null) {
                        boolean z9 = z8;
                        int b = co5Var3.Z.b(aa4Var4.c());
                        if (b == co5Var3.c0) {
                            Uri b2 = xn5VarArr[an5Var2.s.m()].b();
                            he3 he3Var = (he3) ie3Var.d.get(b2);
                            if (he3Var != null) {
                                HashMap hashMap = he3Var.b;
                                a7f.p(hashMap.containsKey(b2));
                                ge3 ge3Var = (ge3) hashMap.get(b2);
                                ge3Var.getClass();
                                ge3Var.x = z5;
                            }
                            an5Var2.s = aa4Var4;
                            aa4Var3 = aa4Var4;
                        }
                        if (r29[i18] == 0) {
                            co5Var3.V++;
                            yn5 yn5Var2 = new yn5(co5Var3, b);
                            r29[i18] = yn5Var2;
                            zArr2[i18] = z7;
                            if (co5Var3.b0 != null) {
                                yn5Var2.c();
                                int i20 = co5Var3.b0[b];
                                if (!z9 && i20 >= 0) {
                                    bo5 bo5Var = co5Var3.M[i20];
                                    z8 = (bo5Var.v() == 0 || bo5Var.J(j, z7)) ? false : true;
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
                if (co5Var3.V != 0) {
                    Uri b3 = xn5VarArr[an5Var2.s.m()].b();
                    he3 he3Var2 = (he3) ie3Var.d.get(b3);
                    if (he3Var2 != null) {
                        HashMap hashMap2 = he3Var2.b;
                        a7f.p(hashMap2.containsKey(b3));
                        ge3 ge3Var2 = (ge3) hashMap2.get(b3);
                        ge3Var2.getClass();
                        ge3Var2.x = false;
                    }
                    an5Var2.o = null;
                    co5Var3.X = null;
                    co5Var3.i0 = true;
                    arrayList.clear();
                    if (s37Var.Y()) {
                        if (co5Var3.T) {
                            for (bo5 bo5Var2 : co5Var3.M) {
                                bo5Var2.l();
                            }
                        }
                        s37Var.s();
                    } else {
                        co5Var3.H();
                    }
                    an5Var = an5Var2;
                    i4 = i10;
                    i2 = i13;
                    u1aVarArr3 = u1aVarArr2;
                    i3 = i14;
                    z2 = z10;
                    iArr2 = iArr4;
                    co5VarArr = co5VarArr3;
                    co5Var = co5Var3;
                } else {
                    boolean z11 = true;
                    if (arrayList.isEmpty() || Objects.equals(aa4Var3, aa4Var2)) {
                        an5Var = an5Var2;
                        i = i10;
                        i2 = i13;
                        u1aVarArr3 = u1aVarArr2;
                        i3 = i14;
                        iArr2 = iArr4;
                        co5VarArr = co5VarArr3;
                        co5Var = co5Var3;
                    } else {
                        if (co5Var3.j0) {
                            an5Var = an5Var2;
                            i = i10;
                            i2 = i13;
                            u1aVarArr3 = u1aVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            co5VarArr = co5VarArr3;
                            co5Var = co5Var3;
                        } else {
                            long j2 = j < 0 ? -j : 0L;
                            cn5 A = co5Var3.A();
                            long j3 = j2;
                            ws6[] b4 = an5Var2.b(A, j);
                            an5Var = an5Var2;
                            List list = co5Var3.F;
                            i = i10;
                            i2 = i13;
                            u1aVarArr3 = u1aVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            co5VarArr = co5VarArr3;
                            co5Var = co5Var3;
                            aa4 aa4Var5 = aa4Var3;
                            aa4Var5.b(j, j3, -9223372036854775807L, list, b4);
                            z11 = true;
                        }
                        co5Var.i0 = z11;
                        z3 = z11;
                        z2 = z3;
                        if (z2) {
                            i4 = i;
                        } else {
                            co5Var.I(j, z3);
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
                ArrayList arrayList2 = co5Var.J;
                arrayList2.clear();
                for (i5 = 0; i5 < i4; i5++) {
                    ?? r8 = r29[i5];
                    if (r8 != 0) {
                        arrayList2.add((yn5) r8);
                    }
                }
                co5Var.j0 = true;
                i6 = 0;
                z4 = false;
                while (i6 < aa4VarArr.length) {
                    ?? r82 = r29[i6];
                    int i23 = i3;
                    if (iArr2[i6] == i23) {
                        r82.getClass();
                        r10 = u1aVarArr3;
                        r10[i6] = r82;
                        identityHashMap.put(r82, Integer.valueOf(i23));
                        z4 = true;
                    } else {
                        r10 = u1aVarArr3;
                        if (iArr[i6] == i23) {
                            a7f.p(r82 == 0);
                        }
                    }
                    i6++;
                    u1aVarArr3 = r10;
                    i3 = i23;
                }
                u1a[] u1aVarArr6 = u1aVarArr3;
                int i24 = i3;
                if (!z4) {
                    int i25 = i12;
                    co5VarArr[i25] = co5Var;
                    i12 = i25 + 1;
                    if (i25 == 0) {
                        an5Var.m = true;
                        if (!z2) {
                            co5[] co5VarArr4 = this.L;
                            if (co5VarArr4.length != 0 && co5Var == co5VarArr4[0]) {
                            }
                        }
                        ((SparseArray) this.w.b).clear();
                        z6 = true;
                    } else {
                        an5Var.m = i24 < this.M;
                    }
                }
                i11 = i24 + 1;
                iArr4 = iArr2;
                iArr3 = iArr;
                co5VarArr3 = co5VarArr;
                u1aVarArr5 = r29;
                aa4VarArr3 = aa4VarArr4;
                length2 = i2;
                z5 = false;
                i10 = i4;
                u1aVarArr4 = u1aVarArr6;
                length4 = i21;
            }
            iArr = iArr3;
            z = true;
            aa4 aa4Var22 = an5Var2.s;
            boolean z82 = z;
            aa4 aa4Var32 = aa4Var22;
            r9 = z5;
            while (r9 < length4) {
            }
            int i212 = length4;
            boolean z102 = z82;
            if (co5Var3.V != 0) {
            }
            ArrayList arrayList22 = co5Var.J;
            arrayList22.clear();
            while (i5 < i4) {
            }
            co5Var.j0 = true;
            i6 = 0;
            z4 = false;
            while (i6 < aa4VarArr.length) {
            }
            u1a[] u1aVarArr62 = u1aVarArr3;
            int i242 = i3;
            if (!z4) {
            }
            i11 = i242 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            co5VarArr3 = co5VarArr;
            u1aVarArr5 = r29;
            aa4VarArr3 = aa4VarArr4;
            length2 = i2;
            z5 = false;
            i10 = i4;
            u1aVarArr4 = u1aVarArr62;
            length4 = i212;
        }
        boolean z12 = z5;
        System.arraycopy(u1aVarArr4, z12 ? 1 : 0, u1aVarArr, z12 ? 1 : 0, length2);
        co5[] co5VarArr5 = (co5[]) gmc.V(i12, co5VarArr3);
        this.L = co5VarArr5;
        fi9 r = wu5.r(co5VarArr5);
        AbstractList b5 = o3f.b(r, new y41((byte) 8));
        this.x.getClass();
        this.N = new ut2(r, b5);
        return j;
    }

    @Override // fha
    public final long g() {
        return this.N.g();
    }

    @Override // zz6
    public final long h(long j, v7a v7aVar) {
        co5[] co5VarArr = this.L;
        int length = co5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            co5 co5Var = co5VarArr[i];
            if (co5Var.R == 2) {
                an5 an5Var = co5Var.d;
                ie3 ie3Var = an5Var.g;
                int d = an5Var.s.d();
                xn5[] xn5VarArr = an5Var.e;
                mn5 b = (d >= xn5VarArr.length || d == -1) ? null : ie3Var.b(xn5VarArr[an5Var.s.m()].b(), true);
                if (b != null) {
                    wu5 wu5Var = b.r;
                    if (!wu5Var.isEmpty()) {
                        long j2 = b.h - ie3Var.M;
                        long j3 = j - j2;
                        int d2 = gmc.d(wu5Var, Long.valueOf(j3), true);
                        long j4 = ((jn5) wu5Var.get(d2)).e;
                        return v7aVar.a(j3, j4, (!b.c || d2 == wu5Var.size() - 1) ? j4 : ((jn5) wu5Var.get(d2 + 1)).e) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // zz6
    public final void k() {
        for (co5 co5Var : this.K) {
            co5Var.F();
            if (co5Var.k0 && !co5Var.U) {
                throw s68.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // zz6
    public final long m(long j) {
        co5[] co5VarArr = this.L;
        if (co5VarArr.length > 0) {
            boolean I = co5VarArr[0].I(j, false);
            int i = 1;
            while (true) {
                co5[] co5VarArr2 = this.L;
                if (i >= co5VarArr2.length) {
                    break;
                }
                co5VarArr2[i].I(j, I);
                i++;
            }
            if (I) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override // zz6
    public final void n(long j) {
        for (co5 co5Var : this.L) {
            if (co5Var.T && !co5Var.D()) {
                int length = co5Var.M.length;
                for (int i = 0; i < length; i++) {
                    co5Var.M[i].k(j, co5Var.e0[i]);
                }
            }
        }
    }

    @Override // zz6
    public final long p() {
        return -9223372036854775807L;
    }

    @Override // zz6
    public final void q(yz6 yz6Var, long j) {
        String str;
        ee3 ee3Var;
        boolean z;
        Map map;
        co5[] co5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        wu5 wu5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.H = yz6Var;
        ie3 ie3Var = this.b;
        ie3Var.e.add(this);
        qn5 qn5Var = ie3Var.w;
        qn5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        wu5 c = ie3Var.c(0);
        c.getClass();
        wu5 c2 = ie3Var.c(2);
        c2.getClass();
        wu5 c3 = ie3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.I = 0;
        ArrayList arrayList3 = new ArrayList();
        ee3 ee3Var2 = this.a;
        boolean z4 = this.y;
        if (isEmpty) {
            str = "ID3";
            ee3Var = ee3Var2;
            z = z4;
            map = map3;
        } else {
            fs4 fs4Var = qn5Var.j;
            List list2 = qn5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                fs4 fs4Var2 = ((xn5) c.get(i6)).a.a;
                int i7 = fs4Var2.B;
                String str2 = fs4Var2.l;
                if (i7 > 0 || gmc.w(2, str2) != null) {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                } else if (gmc.w(1, str2) != null) {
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
            xn5[] xn5VarArr = new xn5[i3];
            fs4[] fs4VarArr = new fs4[i3];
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
                    xn5 xn5Var = (xn5) c.get(i11);
                    xn5VarArr[i10] = xn5Var;
                    fs4VarArr[i10] = xn5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = fs4VarArr[0].l;
            int v = gmc.v(2, str3);
            int v2 = gmc.v(1, str3);
            boolean z6 = (v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0;
            z = z4;
            co5 c4 = c("main", (z5 || v2 <= 0) ? 0 : 1, xn5VarArr, fs4VarArr, fs4Var, list3, map3, j);
            arrayList3.add(c4);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    fs4[] fs4VarArr2 = new fs4[i3];
                    int i12 = 0;
                    while (i12 < i3) {
                        fs4 fs4Var3 = fs4VarArr[i12];
                        fs4[] fs4VarArr3 = fs4VarArr;
                        String w = gmc.w(2, fs4Var3.l);
                        String d = qm7.d(w);
                        es4 es4Var = new es4();
                        es4Var.a = fs4Var3.a;
                        es4Var.b = fs4Var3.b;
                        es4Var.c = wu5.q(fs4Var3.c);
                        es4Var.r = qm7.n(fs4Var3.s);
                        es4Var.s = qm7.n(d);
                        es4Var.k = w;
                        es4Var.l = fs4Var3.m;
                        es4Var.i = fs4Var3.i;
                        es4Var.j = fs4Var3.j;
                        es4Var.z = fs4Var3.A;
                        es4Var.A = fs4Var3.B;
                        es4Var.a(fs4Var3.F);
                        es4Var.e = fs4Var3.e;
                        es4Var.f = fs4Var3.f;
                        es4Var.K = fs4Var3.L;
                        fs4VarArr2[i12] = new fs4(es4Var);
                        i12++;
                        fs4VarArr = fs4VarArr3;
                        map3 = map3;
                    }
                    fs4[] fs4VarArr4 = fs4VarArr;
                    map = map3;
                    arrayList4.add(new sbc("main", fs4VarArr2));
                    if (v2 > 0 && (fs4Var != null || c2.isEmpty())) {
                        es4 a = i(fs4VarArr4[0], fs4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new sbc("main:audio", new fs4(a)));
                    }
                    if (list3 != null) {
                        for (int i13 = 0; i13 < list3.size(); i13++) {
                            String j2 = ms9.j(i13, "main:cc:");
                            es4 a2 = ee3Var2.e((fs4) list3.get(i13)).a();
                            a2.m = "main";
                            arrayList4.add(new sbc(j2, new fs4(a2)));
                        }
                    }
                    ee3Var = ee3Var2;
                } else {
                    map = map3;
                    ee3Var = ee3Var2;
                    fs4[] fs4VarArr5 = new fs4[i3];
                    for (int i14 = 0; i14 < i3; i14++) {
                        fs4VarArr5[i14] = i(fs4VarArr[i14], fs4Var, true);
                    }
                    arrayList4.add(new sbc("main", fs4VarArr5));
                }
                es4 es4Var2 = new es4();
                str = "ID3";
                es4Var2.a = str;
                es4Var2.s = qm7.n("application/id3");
                es4Var2.m = "main";
                sbc sbcVar = new sbc("main:id3", new fs4(es4Var2));
                arrayList4.add(sbcVar);
                c4.G((sbc[]) arrayList4.toArray(new sbc[0]), arrayList4.indexOf(sbcVar));
            } else {
                map = map3;
                str = "ID3";
                ee3Var = ee3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i15 = 0;
        while (i15 < c2.size()) {
            String str4 = ((xn5) c2.get(i15)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i16 = 0; i16 < c2.size(); i16++) {
                    if (str4.equals(((xn5) c2.get(i16)).a.c)) {
                        xn5 xn5Var2 = (xn5) c2.get(i16);
                        fs4 fs4Var4 = xn5Var2.a.a;
                        arrayList5.add(xn5Var2);
                        arrayList6.add(fs4Var4);
                        z7 &= gmc.v(1, fs4Var4.l) == 1;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = gmc.a;
                arrayList = arrayList5;
                i2 = i15;
                wu5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                co5 c5 = c(concat, 1, (xn5[]) arrayList5.toArray(new xn5[0]), (fs4[]) arrayList6.toArray(new fs4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(c5);
                if (z && z7) {
                    String concat2 = concat.concat(":id3");
                    es4 es4Var3 = new es4();
                    es4Var3.a = str;
                    es4Var3.s = qm7.n("application/id3");
                    es4Var3.m = concat;
                    c5.G(new sbc[]{new sbc(concat, (fs4[]) arrayList2.toArray(new fs4[0])), new sbc(concat2, new fs4(es4Var3))}, 1);
                }
            } else {
                arrayList = arrayList5;
                i2 = i15;
                wu5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            }
            i15 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = wu5Var;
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
            String str6 = ((xn5) c3.get(i17)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i18 = 0; i18 < c3.size(); i18++) {
                    if (str6.equals(((xn5) c3.get(i18)).a.c)) {
                        xn5 xn5Var3 = (xn5) c3.get(i18);
                        arrayList7.add(xn5Var3);
                        arrayList8.add(xn5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                fs4[] fs4VarArr6 = (fs4[]) arrayList8.toArray(new fs4[0]);
                String str7 = gmc.a;
                xn5[] xn5VarArr2 = (xn5[]) arrayList7.toArray(new xn5[0]);
                uu5 uu5Var = wu5.b;
                i = i17;
                co5 c6 = c(concat3, 3, xn5VarArr2, fs4VarArr6, null, fi9.e, map4, j);
                arrayList3.add(c6);
                int length = fs4VarArr6.length;
                fs4[] fs4VarArr7 = new fs4[length];
                for (int i19 = 0; i19 < length; i19++) {
                    fs4VarArr7[i19] = ee3Var.e(fs4VarArr6[i19]);
                }
                c6.G(new sbc[]{new sbc(concat3, fs4VarArr7)}, new int[0]);
            } else {
                i = i17;
            }
            i17 = i + 1;
        }
        co5[] co5VarArr2 = (co5[]) arrayList3.toArray(new co5[0]);
        this.K = co5VarArr2;
        this.I = co5VarArr2.length;
        int i20 = 0;
        while (true) {
            int i21 = this.M;
            co5VarArr = this.K;
            if (i20 >= i21) {
                break;
            }
            co5VarArr[i20].d.m = true;
            i20++;
        }
        for (co5 co5Var : co5VarArr) {
            if (!co5Var.U) {
                mh6 mh6Var = new mh6();
                mh6Var.a = co5Var.g0;
                co5Var.u(new nh6(mh6Var));
            }
        }
        this.L = this.K;
    }

    @Override // zz6
    public final tbc s() {
        tbc tbcVar = this.J;
        tbcVar.getClass();
        return tbcVar;
    }

    @Override // fha
    public final boolean u(nh6 nh6Var) {
        if (this.J != null) {
            return this.N.u(nh6Var);
        }
        for (co5 co5Var : this.K) {
            if (!co5Var.U) {
                mh6 mh6Var = new mh6();
                mh6Var.a = co5Var.g0;
                co5Var.u(new nh6(mh6Var));
            }
        }
        return false;
    }

    @Override // fha
    public final long v() {
        return this.N.v();
    }

    @Override // fha
    public final void w(long j) {
        this.N.w(j);
    }

    @Override // zz6
    public final void f() {
    }
}
