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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class im5 implements ez6, an5 {
    public final boolean E;
    public final zn8 F;
    public final dd3 G = new dd3((Object) this, (byte) 13);
    public dz6 H;
    public int I;
    public aac J;
    public hn5[] K;
    public hn5[] L;
    public int M;
    public it2 N;
    public final long O;
    public final qd3 a;
    public final ud3 b;
    public final a55 c;
    public final bbc d;
    public final yt3 e;
    public final vt3 f;
    public final wff h;
    public final jq n;
    public final x27 r;
    public final IdentityHashMap s;
    public final uj9 w;
    public final hm7 x;
    public final boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public im5(qd3 qd3Var, ud3 ud3Var, a55 a55Var, bbc bbcVar, yt3 yt3Var, vt3 vt3Var, wff wffVar, jq jqVar, x27 x27Var, hm7 hm7Var, boolean z, int i, zn8 zn8Var) {
        this.a = qd3Var;
        this.b = ud3Var;
        this.c = a55Var;
        this.d = bbcVar;
        this.e = yt3Var;
        this.f = vt3Var;
        this.h = wffVar;
        this.n = jqVar;
        this.r = x27Var;
        this.x = hm7Var;
        this.y = z;
        this.E = i;
        this.F = zn8Var;
        hm7Var.getClass();
        zt5 zt5Var = bu5.b;
        dh9 dh9Var = dh9.e;
        this.N = new it2(dh9Var, dh9Var);
        this.s = new IdentityHashMap();
        this.w = new uj9();
        this.K = new hn5[0];
        this.L = new hn5[0];
        this.O = Long.MIN_VALUE;
    }

    public static sr4 h(sr4 sr4Var, sr4 sr4Var2, boolean z) {
        kl7 kl7Var;
        int i;
        String str;
        String str2;
        bu5 bu5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        zt5 zt5Var = bu5.b;
        dh9 dh9Var = dh9.e;
        int i5 = -1;
        if (sr4Var2 != null) {
            str2 = sr4Var2.l;
            kl7Var = sr4Var2.m;
            i2 = sr4Var2.N;
            i = sr4Var2.e;
            i3 = sr4Var2.f;
            str = sr4Var2.d;
            str3 = sr4Var2.b;
            bu5Var = sr4Var2.c;
        } else {
            String w = nkc.w(1, sr4Var.l);
            kl7Var = sr4Var.m;
            if (z) {
                i2 = sr4Var.N;
                i = sr4Var.e;
                i3 = sr4Var.f;
                str = sr4Var.d;
                str3 = sr4Var.b;
                str2 = w;
                bu5Var = sr4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                bu5Var = dh9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = tl7.d(str2);
        if (z) {
            int i6 = sr4Var.i;
            i5 = sr4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        rr4 rr4Var = new rr4();
        rr4Var.a = sr4Var.a;
        rr4Var.b = str3;
        rr4Var.c = bu5.q(bu5Var);
        rr4Var.r = tl7.n(sr4Var.s);
        rr4Var.s = tl7.n(d);
        rr4Var.k = str2;
        rr4Var.l = kl7Var;
        rr4Var.i = i4;
        rr4Var.j = i5;
        rr4Var.M = i2;
        rr4Var.e = i;
        rr4Var.f = i3;
        rr4Var.d = str;
        return new sr4(rr4Var);
    }

    @Override // an5
    public final void a() {
        for (hn5 hn5Var : this.K) {
            x27 x27Var = hn5Var.s;
            fm5 fm5Var = hn5Var.d;
            ArrayList arrayList = hn5Var.E;
            if (!arrayList.isEmpty()) {
                hm5 hm5Var = (hm5) eze.b(arrayList);
                int c = fm5Var.c(hm5Var);
                int i = hm5Var.F;
                if (c == 1) {
                    if (!hm5Var.h()) {
                        g5f.p(i != -1);
                        rm5 b = fm5Var.g.b(hm5Var.y, false);
                        b.getClass();
                        bu5 bu5Var = b.r;
                        int i2 = (int) (hm5Var.s - b.k);
                        hm5Var.b0 = i2 < 0 ? 0L : ((mm5) (i2 < bu5Var.size() ? ((om5) bu5Var.get(i2)).y : b.s).get(i)).c;
                    }
                } else if (c == 0) {
                    hn5Var.I.post(new ti5(hn5Var, hm5Var, (byte) 6));
                } else if (c == 2 && !hn5Var.k0 && x27Var.Y()) {
                    x27Var.v();
                }
            }
        }
        this.H.f(this);
    }

    @Override // an5
    public final boolean b(Uri uri, pd pdVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        bg6 bg6Var;
        int u;
        hn5[] hn5VarArr = this.K;
        int length = hn5VarArr.length;
        int i2 = 0;
        boolean z4 = false;
        while (i2 < length) {
            hn5 hn5Var = hn5VarArr[i2];
            fm5 fm5Var = hn5Var.d;
            cn5[] cn5VarArr = fm5Var.e;
            HashMap hashMap = fm5Var.g.d;
            int length2 = cn5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                cn5 cn5Var = cn5VarArr[i3];
                td3 td3Var = (td3) hashMap.get(uri);
                if (cn5Var.equals(td3Var != null ? td3Var.a : null)) {
                    if (z) {
                        bg6Var = null;
                    } else {
                        ag6 a = fm5Var.a(uri);
                        hn5Var.r.getClass();
                        bg6Var = wff.u3(a, pdVar);
                    }
                    fm5Var.p = uri;
                    if (bg6Var != null) {
                        byte b = bg6Var.a;
                        gm5 gm5Var = fm5Var.h;
                        if (gm5Var == null || !gm5Var.k) {
                            gm5Var = null;
                        }
                        i = i2;
                        boolean z5 = false;
                        long j = bg6Var.b;
                        if (b == 1) {
                            z2 = false;
                            if (gm5Var != null) {
                                fm5Var.s.f();
                                z3 = gm5Var.a(j);
                            } else {
                                td3 td3Var2 = (td3) hashMap.get(uri);
                                if (td3Var2 != null) {
                                    z3 = td3Var2.a(j, uri, null);
                                }
                            }
                        } else {
                            if (b != 2) {
                                xpb.d(gp9.k(b, "Invalid fallback selection type: "));
                                return false;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= cn5VarArr.length) {
                                    z2 = z5;
                                    i4 = -1;
                                    break;
                                }
                                cn5 cn5Var2 = cn5VarArr[i4];
                                z2 = z5;
                                td3 td3Var3 = (td3) hashMap.get(uri);
                                if (cn5Var2.equals(td3Var3 != null ? td3Var3.a : null)) {
                                    break;
                                }
                                i4++;
                                z5 = z2;
                            }
                            if (i4 != -1 && (u = fm5Var.s.u(i4)) != -1 && fm5Var.s.p(u, j)) {
                                td3 td3Var4 = (td3) hashMap.get(uri);
                                if (td3Var4 != null ? td3Var4.a(j, uri, null) : z2) {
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
    @Override // ez6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(m94[] m94VarArr, boolean[] zArr, o0a[] o0aVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        o0a[] o0aVarArr2;
        int[] iArr;
        boolean z;
        ?? r9;
        fm5 fm5Var;
        int i;
        int i2;
        o0a[] o0aVarArr3;
        int i3;
        int[] iArr2;
        hn5[] hn5VarArr;
        hn5 hn5Var;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        ?? r10;
        int i7;
        m94[] m94VarArr2;
        int[] iArr3 = new int[m94VarArr.length];
        int[] iArr4 = new int[m94VarArr.length];
        int i8 = 0;
        while (true) {
            int length = m94VarArr.length;
            identityHashMap = this.s;
            if (i8 >= length) {
                break;
            }
            o0a o0aVar = o0aVarArr[i8];
            iArr3[i8] = o0aVar == null ? -1 : ((Integer) identityHashMap.get(o0aVar)).intValue();
            iArr4[i8] = -1;
            m94 m94Var = m94VarArr[i8];
            if (m94Var != null) {
                z9c c = m94Var.c();
                int i9 = 0;
                while (true) {
                    hn5[] hn5VarArr2 = this.K;
                    if (i9 < hn5VarArr2.length) {
                        hn5 hn5Var2 = hn5VarArr2[i9];
                        hn5Var2.f();
                        if (hn5Var2.Z.b(c) != -1) {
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
        int length2 = m94VarArr.length;
        o0a[] o0aVarArr4 = new o0a[length2];
        int length3 = m94VarArr.length;
        o0a[] o0aVarArr5 = new o0a[length3];
        int length4 = m94VarArr.length;
        m94[] m94VarArr3 = new m94[length4];
        boolean z5 = false;
        hn5[] hn5VarArr3 = new hn5[this.K.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        while (i11 < this.K.length) {
            int i13 = length2;
            ?? r7 = z5;
            while (true) {
                o0aVarArr2 = o0aVarArr4;
                if (r7 >= m94VarArr.length) {
                    break;
                }
                o0aVarArr5[r7] = iArr3[r7] == i11 ? o0aVarArr[r7] : null;
                m94VarArr3[r7] = iArr4[r7] == i11 ? m94VarArr[r7] : null;
                o0aVarArr4 = o0aVarArr2;
                r7++;
            }
            hn5 hn5Var3 = this.K[i11];
            x27 x27Var = hn5Var3.s;
            int i14 = i11;
            fm5 fm5Var2 = hn5Var3.d;
            cn5[] cn5VarArr = fm5Var2.e;
            ud3 ud3Var = fm5Var2.g;
            ArrayList arrayList = hn5Var3.E;
            hn5Var3.f();
            int i15 = hn5Var3.V;
            ?? r29 = o0aVarArr5;
            ?? r72 = z5;
            while (r72 < length4) {
                dn5 dn5Var = (dn5) r29[r72];
                if (dn5Var == null || (m94VarArr3[r72] != null && zArr[r72])) {
                    i7 = r72;
                    m94VarArr2 = m94VarArr3;
                } else {
                    i7 = r72;
                    hn5Var3.V--;
                    m94VarArr2 = m94VarArr3;
                    if (dn5Var.c != -1) {
                        hn5 hn5Var4 = dn5Var.b;
                        int i16 = dn5Var.a;
                        hn5Var4.f();
                        hn5Var4.b0.getClass();
                        int i17 = hn5Var4.b0[i16];
                        if (i17 >= 0) {
                            g5f.p(hn5Var4.e0[i17]);
                            hn5Var4.e0[i17] = z5;
                        }
                        dn5Var.c = -1;
                    }
                    r29[i7] = 0;
                }
                m94VarArr3 = m94VarArr2;
                r72 = i7 + 1;
            }
            m94[] m94VarArr4 = m94VarArr3;
            boolean z7 = true;
            if (!z6) {
                if (!hn5Var3.j0) {
                    iArr = iArr3;
                } else if (i15 != 0) {
                    iArr = iArr3;
                }
                z = z5;
                m94 m94Var2 = fm5Var2.s;
                boolean z8 = z;
                m94 m94Var3 = m94Var2;
                r9 = z5;
                while (r9 < length4) {
                    int i18 = r9;
                    m94 m94Var4 = m94VarArr4[i18];
                    int i19 = length4;
                    if (m94Var4 != null) {
                        boolean z9 = z8;
                        int b = hn5Var3.Z.b(m94Var4.c());
                        if (b == hn5Var3.c0) {
                            Uri b2 = cn5VarArr[fm5Var2.s.m()].b();
                            td3 td3Var = (td3) ud3Var.d.get(b2);
                            if (td3Var != null) {
                                HashMap hashMap = td3Var.b;
                                g5f.p(hashMap.containsKey(b2));
                                sd3 sd3Var = (sd3) hashMap.get(b2);
                                sd3Var.getClass();
                                sd3Var.x = z5;
                            }
                            fm5Var2.s = m94Var4;
                            m94Var3 = m94Var4;
                        }
                        if (r29[i18] == 0) {
                            hn5Var3.V++;
                            dn5 dn5Var2 = new dn5(hn5Var3, b);
                            r29[i18] = dn5Var2;
                            zArr2[i18] = z7;
                            if (hn5Var3.b0 != null) {
                                dn5Var2.b();
                                int i20 = hn5Var3.b0[b];
                                if (!z9 && i20 >= 0) {
                                    gn5 gn5Var = hn5Var3.M[i20];
                                    z8 = (gn5Var.v() == 0 || gn5Var.J(j, z7)) ? false : true;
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
                if (hn5Var3.V != 0) {
                    Uri b3 = cn5VarArr[fm5Var2.s.m()].b();
                    td3 td3Var2 = (td3) ud3Var.d.get(b3);
                    if (td3Var2 != null) {
                        HashMap hashMap2 = td3Var2.b;
                        g5f.p(hashMap2.containsKey(b3));
                        sd3 sd3Var2 = (sd3) hashMap2.get(b3);
                        sd3Var2.getClass();
                        sd3Var2.x = false;
                    }
                    fm5Var2.o = null;
                    hn5Var3.X = null;
                    hn5Var3.i0 = true;
                    arrayList.clear();
                    if (x27Var.Y()) {
                        if (hn5Var3.T) {
                            for (gn5 gn5Var2 : hn5Var3.M) {
                                gn5Var2.l();
                            }
                        }
                        x27Var.v();
                    } else {
                        hn5Var3.E();
                    }
                    fm5Var = fm5Var2;
                    i4 = i10;
                    i2 = i13;
                    o0aVarArr3 = o0aVarArr2;
                    i3 = i14;
                    z2 = z10;
                    iArr2 = iArr4;
                    hn5VarArr = hn5VarArr3;
                    hn5Var = hn5Var3;
                } else {
                    boolean z11 = true;
                    if (arrayList.isEmpty() || Objects.equals(m94Var3, m94Var2)) {
                        fm5Var = fm5Var2;
                        i = i10;
                        i2 = i13;
                        o0aVarArr3 = o0aVarArr2;
                        i3 = i14;
                        iArr2 = iArr4;
                        hn5VarArr = hn5VarArr3;
                        hn5Var = hn5Var3;
                    } else {
                        if (hn5Var3.j0) {
                            fm5Var = fm5Var2;
                            i = i10;
                            i2 = i13;
                            o0aVarArr3 = o0aVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            hn5VarArr = hn5VarArr3;
                            hn5Var = hn5Var3;
                        } else {
                            long j2 = j < 0 ? -j : 0L;
                            hm5 x = hn5Var3.x();
                            long j3 = j2;
                            bs6[] b4 = fm5Var2.b(x, j);
                            fm5Var = fm5Var2;
                            List list = hn5Var3.F;
                            i = i10;
                            i2 = i13;
                            o0aVarArr3 = o0aVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            hn5VarArr = hn5VarArr3;
                            hn5Var = hn5Var3;
                            m94 m94Var5 = m94Var3;
                            m94Var5.b(j, j3, -9223372036854775807L, list, b4);
                            z11 = true;
                        }
                        hn5Var.i0 = z11;
                        z3 = z11;
                        z2 = z3;
                        if (z2) {
                            i4 = i;
                        } else {
                            hn5Var.F(j, z3);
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
                ArrayList arrayList2 = hn5Var.J;
                arrayList2.clear();
                for (i5 = 0; i5 < i4; i5++) {
                    ?? r8 = r29[i5];
                    if (r8 != 0) {
                        arrayList2.add((dn5) r8);
                    }
                }
                hn5Var.j0 = true;
                i6 = 0;
                z4 = false;
                while (i6 < m94VarArr.length) {
                    ?? r82 = r29[i6];
                    int i23 = i3;
                    if (iArr2[i6] == i23) {
                        r82.getClass();
                        r10 = o0aVarArr3;
                        r10[i6] = r82;
                        identityHashMap.put(r82, Integer.valueOf(i23));
                        z4 = true;
                    } else {
                        r10 = o0aVarArr3;
                        if (iArr[i6] == i23) {
                            g5f.p(r82 == 0);
                        }
                    }
                    i6++;
                    o0aVarArr3 = r10;
                    i3 = i23;
                }
                o0a[] o0aVarArr6 = o0aVarArr3;
                int i24 = i3;
                if (!z4) {
                    int i25 = i12;
                    hn5VarArr[i25] = hn5Var;
                    i12 = i25 + 1;
                    if (i25 == 0) {
                        fm5Var.m = true;
                        if (!z2) {
                            hn5[] hn5VarArr4 = this.L;
                            if (hn5VarArr4.length != 0 && hn5Var == hn5VarArr4[0]) {
                            }
                        }
                        ((SparseArray) this.w.b).clear();
                        z6 = true;
                    } else {
                        fm5Var.m = i24 < this.M;
                    }
                }
                i11 = i24 + 1;
                iArr4 = iArr2;
                iArr3 = iArr;
                hn5VarArr3 = hn5VarArr;
                o0aVarArr5 = r29;
                m94VarArr3 = m94VarArr4;
                length2 = i2;
                z5 = false;
                i10 = i4;
                o0aVarArr4 = o0aVarArr6;
                length4 = i21;
            }
            iArr = iArr3;
            z = true;
            m94 m94Var22 = fm5Var2.s;
            boolean z82 = z;
            m94 m94Var32 = m94Var22;
            r9 = z5;
            while (r9 < length4) {
            }
            int i212 = length4;
            boolean z102 = z82;
            if (hn5Var3.V != 0) {
            }
            ArrayList arrayList22 = hn5Var.J;
            arrayList22.clear();
            while (i5 < i4) {
            }
            hn5Var.j0 = true;
            i6 = 0;
            z4 = false;
            while (i6 < m94VarArr.length) {
            }
            o0a[] o0aVarArr62 = o0aVarArr3;
            int i242 = i3;
            if (!z4) {
            }
            i11 = i242 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            hn5VarArr3 = hn5VarArr;
            o0aVarArr5 = r29;
            m94VarArr3 = m94VarArr4;
            length2 = i2;
            z5 = false;
            i10 = i4;
            o0aVarArr4 = o0aVarArr62;
            length4 = i212;
        }
        boolean z12 = z5;
        System.arraycopy(o0aVarArr4, z12 ? 1 : 0, o0aVarArr, z12 ? 1 : 0, length2);
        hn5[] hn5VarArr5 = (hn5[]) nkc.V(i12, hn5VarArr3);
        this.L = hn5VarArr5;
        dh9 r = bu5.r(hn5VarArr5);
        AbstractList b5 = q1f.b(r, new y41((byte) 8));
        this.x.getClass();
        this.N = new it2(r, b5);
        return j;
    }

    @Override // aga
    public final long e() {
        return this.N.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hn5 f(String str, int i, cn5[] cn5VarArr, sr4[] sr4VarArr, sr4 sr4Var, List list, Map map, long j) {
        boolean z;
        hn5 hn5Var = new hn5(str, i, this.G, new fm5(this.a, this.b, cn5VarArr, sr4VarArr, this.c, this.d, this.w, list, this.F), map, this.r, j, sr4Var, this.e, this.f, this.h, this.n, this.E ? 1 : 0, null);
        boolean z2 = hn5Var.k0;
        long j2 = this.O;
        if (z2) {
            long j3 = hn5Var.l0;
            if (j3 != Long.MIN_VALUE && (j2 == Long.MIN_VALUE || j2 > j3)) {
                z = true;
                hn5Var.l0 = j2;
                if (hn5Var.T) {
                    for (gn5 gn5Var : hn5Var.M) {
                        gn5Var.K(j2);
                    }
                }
                if (z) {
                    hn5Var.k0 = false;
                    hn5Var.c.f(hn5Var);
                }
                return hn5Var;
            }
        }
        z = false;
        hn5Var.l0 = j2;
        if (hn5Var.T) {
        }
        if (z) {
        }
        return hn5Var;
    }

    @Override // aga
    public final boolean g() {
        return this.N.g();
    }

    @Override // ez6
    public final long i(long j, r6a r6aVar) {
        hn5[] hn5VarArr = this.L;
        int length = hn5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            hn5 hn5Var = hn5VarArr[i];
            if (hn5Var.R == 2) {
                fm5 fm5Var = hn5Var.d;
                ud3 ud3Var = fm5Var.g;
                int d = fm5Var.s.d();
                cn5[] cn5VarArr = fm5Var.e;
                rm5 b = (d >= cn5VarArr.length || d == -1) ? null : ud3Var.b(cn5VarArr[fm5Var.s.m()].b(), true);
                if (b != null) {
                    bu5 bu5Var = b.r;
                    if (!bu5Var.isEmpty()) {
                        long j2 = b.h - ud3Var.M;
                        long j3 = j - j2;
                        int d2 = nkc.d(bu5Var, Long.valueOf(j3), true);
                        long j4 = ((om5) bu5Var.get(d2)).e;
                        return r6aVar.a(j3, j4, (!b.c || d2 == bu5Var.size() - 1) ? j4 : ((om5) bu5Var.get(d2 + 1)).e) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // ez6
    public final void k() {
        for (hn5 hn5Var : this.K) {
            hn5Var.C();
            if (hn5Var.k0 && !hn5Var.U) {
                throw r58.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // ez6
    public final long l(long j) {
        hn5[] hn5VarArr = this.L;
        if (hn5VarArr.length > 0) {
            boolean F = hn5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                hn5[] hn5VarArr2 = this.L;
                if (i >= hn5VarArr2.length) {
                    break;
                }
                hn5VarArr2[i].F(j, F);
                i++;
            }
            if (F) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override // ez6
    public final void m(long j) {
        for (hn5 hn5Var : this.L) {
            if (hn5Var.T && !hn5Var.z()) {
                int length = hn5Var.M.length;
                for (int i = 0; i < length; i++) {
                    hn5Var.M[i].k(j, hn5Var.e0[i]);
                }
            }
        }
    }

    @Override // ez6
    public final long o() {
        return -9223372036854775807L;
    }

    @Override // ez6
    public final void p(dz6 dz6Var, long j) {
        String str;
        qd3 qd3Var;
        boolean z;
        Map map;
        hn5[] hn5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        bu5 bu5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.H = dz6Var;
        ud3 ud3Var = this.b;
        ud3Var.e.add(this);
        vm5 vm5Var = ud3Var.w;
        vm5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        bu5 c = ud3Var.c(0);
        c.getClass();
        bu5 c2 = ud3Var.c(2);
        c2.getClass();
        bu5 c3 = ud3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.I = 0;
        ArrayList arrayList3 = new ArrayList();
        qd3 qd3Var2 = this.a;
        boolean z4 = this.y;
        if (isEmpty) {
            str = "ID3";
            qd3Var = qd3Var2;
            z = z4;
            map = map3;
        } else {
            sr4 sr4Var = vm5Var.j;
            List list2 = vm5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                sr4 sr4Var2 = ((cn5) c.get(i6)).a.a;
                int i7 = sr4Var2.B;
                String str2 = sr4Var2.l;
                if (i7 > 0 || nkc.w(2, str2) != null) {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                } else if (nkc.w(1, str2) != null) {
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
            cn5[] cn5VarArr = new cn5[i3];
            sr4[] sr4VarArr = new sr4[i3];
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
                    cn5 cn5Var = (cn5) c.get(i11);
                    cn5VarArr[i10] = cn5Var;
                    sr4VarArr[i10] = cn5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = sr4VarArr[0].l;
            int v = nkc.v(2, str3);
            int v2 = nkc.v(1, str3);
            boolean z6 = (v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0;
            z = z4;
            hn5 f = f("main", (z5 || v2 <= 0) ? 0 : 1, cn5VarArr, sr4VarArr, sr4Var, list3, map3, j);
            arrayList3.add(f);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    sr4[] sr4VarArr2 = new sr4[i3];
                    int i12 = 0;
                    while (i12 < i3) {
                        sr4 sr4Var3 = sr4VarArr[i12];
                        sr4[] sr4VarArr3 = sr4VarArr;
                        String w = nkc.w(2, sr4Var3.l);
                        String d = tl7.d(w);
                        rr4 rr4Var = new rr4();
                        rr4Var.a = sr4Var3.a;
                        rr4Var.b = sr4Var3.b;
                        rr4Var.c = bu5.q(sr4Var3.c);
                        rr4Var.r = tl7.n(sr4Var3.s);
                        rr4Var.s = tl7.n(d);
                        rr4Var.k = w;
                        rr4Var.l = sr4Var3.m;
                        rr4Var.i = sr4Var3.i;
                        rr4Var.j = sr4Var3.j;
                        rr4Var.z = sr4Var3.A;
                        rr4Var.A = sr4Var3.B;
                        rr4Var.a(sr4Var3.F);
                        rr4Var.e = sr4Var3.e;
                        rr4Var.f = sr4Var3.f;
                        rr4Var.K = sr4Var3.L;
                        sr4VarArr2[i12] = new sr4(rr4Var);
                        i12++;
                        sr4VarArr = sr4VarArr3;
                        map3 = map3;
                    }
                    sr4[] sr4VarArr4 = sr4VarArr;
                    map = map3;
                    arrayList4.add(new z9c("main", sr4VarArr2));
                    if (v2 > 0 && (sr4Var != null || c2.isEmpty())) {
                        rr4 a = h(sr4VarArr4[0], sr4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new z9c("main:audio", new sr4(a)));
                    }
                    if (list3 != null) {
                        for (int i13 = 0; i13 < list3.size(); i13++) {
                            String k = gp9.k(i13, "main:cc:");
                            rr4 a2 = qd3Var2.e((sr4) list3.get(i13)).a();
                            a2.m = "main";
                            arrayList4.add(new z9c(k, new sr4(a2)));
                        }
                    }
                    qd3Var = qd3Var2;
                } else {
                    map = map3;
                    qd3Var = qd3Var2;
                    sr4[] sr4VarArr5 = new sr4[i3];
                    for (int i14 = 0; i14 < i3; i14++) {
                        sr4VarArr5[i14] = h(sr4VarArr[i14], sr4Var, true);
                    }
                    arrayList4.add(new z9c("main", sr4VarArr5));
                }
                rr4 rr4Var2 = new rr4();
                str = "ID3";
                rr4Var2.a = str;
                rr4Var2.s = tl7.n("application/id3");
                rr4Var2.m = "main";
                z9c z9cVar = new z9c("main:id3", new sr4(rr4Var2));
                arrayList4.add(z9cVar);
                f.D((z9c[]) arrayList4.toArray(new z9c[0]), arrayList4.indexOf(z9cVar));
            } else {
                map = map3;
                str = "ID3";
                qd3Var = qd3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i15 = 0;
        while (i15 < c2.size()) {
            String str4 = ((cn5) c2.get(i15)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i16 = 0; i16 < c2.size(); i16++) {
                    if (str4.equals(((cn5) c2.get(i16)).a.c)) {
                        cn5 cn5Var2 = (cn5) c2.get(i16);
                        sr4 sr4Var4 = cn5Var2.a.a;
                        arrayList5.add(cn5Var2);
                        arrayList6.add(sr4Var4);
                        z7 &= nkc.v(1, sr4Var4.l) == 1;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = nkc.a;
                arrayList = arrayList5;
                i2 = i15;
                bu5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                hn5 f2 = f(concat, 1, (cn5[]) arrayList5.toArray(new cn5[0]), (sr4[]) arrayList6.toArray(new sr4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(f2);
                if (z && z7) {
                    String concat2 = concat.concat(":id3");
                    rr4 rr4Var3 = new rr4();
                    rr4Var3.a = str;
                    rr4Var3.s = tl7.n("application/id3");
                    rr4Var3.m = concat;
                    f2.D(new z9c[]{new z9c(concat, (sr4[]) arrayList2.toArray(new sr4[0])), new z9c(concat2, new sr4(rr4Var3))}, 1);
                }
            } else {
                arrayList = arrayList5;
                i2 = i15;
                bu5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            }
            i15 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = bu5Var;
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
            String str6 = ((cn5) c3.get(i17)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i18 = 0; i18 < c3.size(); i18++) {
                    if (str6.equals(((cn5) c3.get(i18)).a.c)) {
                        cn5 cn5Var3 = (cn5) c3.get(i18);
                        arrayList7.add(cn5Var3);
                        arrayList8.add(cn5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                sr4[] sr4VarArr6 = (sr4[]) arrayList8.toArray(new sr4[0]);
                String str7 = nkc.a;
                cn5[] cn5VarArr2 = (cn5[]) arrayList7.toArray(new cn5[0]);
                zt5 zt5Var = bu5.b;
                i = i17;
                hn5 f3 = f(concat3, 3, cn5VarArr2, sr4VarArr6, null, dh9.e, map4, j);
                arrayList3.add(f3);
                int length = sr4VarArr6.length;
                sr4[] sr4VarArr7 = new sr4[length];
                for (int i19 = 0; i19 < length; i19++) {
                    sr4VarArr7[i19] = qd3Var.e(sr4VarArr6[i19]);
                }
                f3.D(new z9c[]{new z9c(concat3, sr4VarArr7)}, new int[0]);
            } else {
                i = i17;
            }
            i17 = i + 1;
        }
        hn5[] hn5VarArr2 = (hn5[]) arrayList3.toArray(new hn5[0]);
        this.K = hn5VarArr2;
        this.I = hn5VarArr2.length;
        int i20 = 0;
        while (true) {
            int i21 = this.M;
            hn5VarArr = this.K;
            if (i20 >= i21) {
                break;
            }
            hn5VarArr[i20].d.m = true;
            i20++;
        }
        for (hn5 hn5Var : hn5VarArr) {
            if (!hn5Var.U) {
                qg6 qg6Var = new qg6();
                qg6Var.a = hn5Var.g0;
                hn5Var.s(new rg6(qg6Var));
            }
        }
        this.L = this.K;
    }

    @Override // ez6
    public final aac q() {
        aac aacVar = this.J;
        aacVar.getClass();
        return aacVar;
    }

    @Override // aga
    public final boolean s(rg6 rg6Var) {
        if (this.J != null) {
            return this.N.s(rg6Var);
        }
        for (hn5 hn5Var : this.K) {
            if (!hn5Var.U) {
                qg6 qg6Var = new qg6();
                qg6Var.a = hn5Var.g0;
                hn5Var.s(new rg6(qg6Var));
            }
        }
        return false;
    }

    @Override // aga
    public final long t() {
        return this.N.t();
    }

    @Override // aga
    public final void u(long j) {
        this.N.u(j);
    }

    @Override // ez6
    public final void d() {
    }
}
