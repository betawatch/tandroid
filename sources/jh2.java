// default package

import android.os.SystemClock;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jh2 implements ss9, o7a, ub6, yb6 {
    public final qs9[] H;
    public final xy6 I;
    public eh2 J;
    public wo4 K;
    public k53 L;
    public long M;
    public long N;
    public int O;
    public ii0 P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public long U;
    public boolean V;
    public final int a;
    public final int[] b;
    public final wo4[] c;
    public final boolean[] d;
    public final fa3 e;
    public final k53 f;
    public final yq h;
    public final kfi n;
    public final yy6 r;
    public final n41 s;
    public final ArrayList w;
    public final List x;
    public final qs9 y;

    public jh2(int i, int[] iArr, wo4[] wo4VarArr, fa3 fa3Var, k53 k53Var, qg2 qg2Var, long j, fs3 fs3Var, cs3 cs3Var, kfi kfiVar, yq yqVar, boolean z, long j2, la9 la9Var) {
        this.a = i;
        this.b = iArr;
        this.c = wo4VarArr;
        this.e = fa3Var;
        this.f = k53Var;
        this.h = yqVar;
        this.n = kfiVar;
        this.r = la9Var != null ? new yy6((Object) la9Var, (byte) 5) : new yy6("ChunkSampleStream");
        this.s = new n41((byte) 3);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.H = new qs9[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        qs9[] qs9VarArr = new qs9[i2];
        fs3Var.getClass();
        qs9 qs9Var = new qs9(qg2Var, fs3Var, cs3Var);
        this.y = qs9Var;
        iArr2[0] = i;
        qs9VarArr[0] = qs9Var;
        int i3 = 0;
        while (i3 < length) {
            qs9 qs9Var2 = new qs9(qg2Var, null, null);
            this.H[i3] = qs9Var2;
            int i4 = i3 + 1;
            qs9VarArr[i4] = qs9Var2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.I = new xy6(iArr2, qs9VarArr, (byte) 7);
        this.M = j;
        this.N = j;
        this.U = Long.MIN_VALUE;
        this.Q = z;
        if (!z || j2 == -9223372036854775807L) {
            return;
        }
        this.Q = false;
        this.R = j2 < j;
    }

    public final boolean A() {
        return ((!this.Q && !this.R) || this.V || this.r.S()) ? false : true;
    }

    public final void B() {
        int C = C(this.y.v(), this.O - 1);
        while (true) {
            int i = this.O;
            if (i > C) {
                return;
            }
            this.O = i + 1;
            ii0 ii0Var = (ii0) this.w.get(i);
            wo4 wo4Var = ii0Var.d;
            if (!wo4Var.equals(this.K)) {
                this.h.n(this.a, wo4Var, ii0Var.e, ii0Var.f, ii0Var.h);
            }
            this.K = wo4Var;
        }
    }

    public final int C(int i, int i2) {
        ArrayList arrayList;
        do {
            i2++;
            arrayList = this.w;
            if (i2 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (((ii0) arrayList.get(i2)).e(0) <= i);
        return i2 - 1;
    }

    public final void D(k53 k53Var) {
        this.L = k53Var;
        qs9 qs9Var = this.y;
        qs9Var.l();
        zr3 zr3Var = qs9Var.h;
        if (zr3Var != null) {
            zr3Var.c(qs9Var.e);
            qs9Var.h = null;
            qs9Var.g = null;
        }
        for (qs9 qs9Var2 : this.H) {
            qs9Var2.l();
            zr3 zr3Var2 = qs9Var2.h;
            if (zr3Var2 != null) {
                zr3Var2.c(qs9Var2.e);
                qs9Var2.h = null;
                qs9Var2.g = null;
            }
        }
        this.r.h0(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025 A[LOOP:0: B:11:0x0023->B:12:0x0025, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(long j) {
        boolean z;
        if (this.V) {
            long j2 = this.U;
            if (j2 != Long.MIN_VALUE && (j == Long.MIN_VALUE || j > j2)) {
                z = true;
                this.U = j;
                this.y.K(j);
                for (qs9 qs9Var : this.H) {
                    qs9Var.K(j);
                }
                if (z) {
                    return;
                }
                this.V = false;
                this.f.n(this);
                return;
            }
        }
        z = false;
        this.U = j;
        this.y.K(j);
        while (r4 < r3) {
        }
        if (z) {
        }
    }

    @Override // ub6
    public final void H(xb6 xb6Var, long j, long j2) {
        eh2 eh2Var = (eh2) xb6Var;
        this.J = null;
        fa3 fa3Var = this.e;
        da3[] da3VarArr = fa3Var.h;
        byte b = 1;
        if (eh2Var instanceof br5) {
            int e = fa3Var.i.e(((br5) eh2Var).d);
            da3 da3Var = da3VarArr[e];
            if (da3Var.d == null) {
                o41 o41Var = da3Var.a;
                o41Var.getClass();
                fh2 a = o41Var.a();
                if (a != null) {
                    pc9 pc9Var = da3Var.b;
                    da3VarArr[e] = new da3(da3Var.e, pc9Var, da3Var.c, da3Var.a, da3Var.f, new mg2(a, pc9Var.c, b));
                }
            }
        }
        vi8 vi8Var = fa3Var.g;
        if (vi8Var != null) {
            long j3 = vi8Var.d;
            if (j3 == -9223372036854775807L || eh2Var.n > j3) {
                vi8Var.d = eh2Var.n;
            }
            vi8Var.e.h = true;
        }
        rb6 rb6Var = new rb6(eh2Var.a, eh2Var.b, j);
        wza wzaVar = eh2Var.r;
        rb6Var.d = wzaVar.c;
        rb6Var.e = wzaVar.d;
        rb6Var.f = j2;
        rb6Var.g = wzaVar.b;
        sb6 sb6Var = new sb6(rb6Var);
        this.n.getClass();
        this.h.E(sb6Var, eh2Var.c, this.a, eh2Var.d, eh2Var.e, eh2Var.f, eh2Var.h, eh2Var.n);
        this.f.n(this);
    }

    @Override // ub6
    public final void S(xb6 xb6Var, long j, long j2, int i) {
        eh2 eh2Var = (eh2) xb6Var;
        rb6 rb6Var = new rb6(eh2Var.a, eh2Var.b, j);
        if (i != 0) {
            wza wzaVar = eh2Var.r;
            rb6Var.d = wzaVar.c;
            rb6Var.e = wzaVar.d;
            rb6Var.f = j2;
            rb6Var.g = wzaVar.b;
        }
        this.h.K(new sb6(rb6Var), eh2Var.c, this.a, eh2Var.d, eh2Var.e, eh2Var.f, eh2Var.h, eh2Var.n, i);
    }

    @Override // ss9
    public final int a() {
        if (this.Q) {
            return 2;
        }
        return this.R ? 4 : 0;
    }

    @Override // yb6
    public final void c() {
        qs9 qs9Var = this.y;
        qs9Var.G(true);
        zr3 zr3Var = qs9Var.h;
        if (zr3Var != null) {
            zr3Var.c(qs9Var.e);
            qs9Var.h = null;
            qs9Var.g = null;
        }
        for (qs9 qs9Var2 : this.H) {
            qs9Var2.G(true);
            zr3 zr3Var2 = qs9Var2.h;
            if (zr3Var2 != null) {
                zr3Var2.c(qs9Var2.e);
                qs9Var2.h = null;
                qs9Var2.g = null;
            }
        }
        for (da3 da3Var : this.e.h) {
            o41 o41Var = da3Var.a;
            if (o41Var != null) {
                o41Var.a.release();
            }
        }
        k53 k53Var = this.L;
        if (k53Var != null) {
            synchronized (k53Var) {
                vi8 vi8Var = (vi8) k53Var.H.remove(this);
                if (vi8Var != null) {
                    qs9 qs9Var3 = vi8Var.a;
                    qs9Var3.G(true);
                    zr3 zr3Var3 = qs9Var3.h;
                    if (zr3Var3 != null) {
                        zr3Var3.c(null);
                        qs9Var3.h = null;
                        qs9Var3.g = null;
                    }
                }
            }
        }
    }

    @Override // o7a
    public final boolean d() {
        return this.r.V();
    }

    @Override // ss9
    public final void e() {
        yy6 yy6Var = this.r;
        yy6Var.e();
        this.y.C();
        if (yy6Var.V()) {
            return;
        }
        fa3 fa3Var = this.e;
        cj0 cj0Var = fa3Var.l;
        if (cj0Var != null) {
            throw cj0Var;
        }
        fa3Var.a.e();
    }

    @Override // o7a
    public final long h() {
        if (z()) {
            return this.M;
        }
        if (this.V) {
            return Long.MIN_VALUE;
        }
        return x().n;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0299  */
    @Override // ub6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vb6 h2(xb6 xb6Var, long j, long j2, IOException iOException, int i) {
        kfi kfiVar;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        long j3;
        boolean z4;
        vb6 vb6Var;
        boolean a;
        eh2 eh2Var = (eh2) xb6Var;
        wza wzaVar = eh2Var.r;
        wo4 wo4Var = eh2Var.d;
        long j4 = eh2Var.h;
        long j5 = wzaVar.b;
        boolean z5 = eh2Var instanceof ii0;
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size() - 1;
        boolean z6 = (j5 != 0 && z5 && y(size)) ? false : true;
        rb6 rb6Var = new rb6(eh2Var.a, eh2Var.b, j);
        wza wzaVar2 = eh2Var.r;
        rb6Var.d = wzaVar2.c;
        rb6Var.e = wzaVar2.d;
        rb6Var.f = j2;
        rb6Var.g = j5;
        sb6 sb6Var = new sb6(rb6Var);
        ojf.n0(j4);
        ojf.n0(eh2Var.n);
        pe peVar = new pe((Object) iOException, i, (byte) 10);
        fa3 fa3Var = this.e;
        da3[] da3VarArr = fa3Var.h;
        f8a f8aVar = fa3Var.b;
        kfi kfiVar2 = this.n;
        if (z6) {
            vi8 vi8Var = fa3Var.g;
            if (vi8Var != null) {
                long j6 = vi8Var.d;
                boolean z7 = j6 != -9223372036854775807L && j6 < j4;
                wi8 wi8Var = vi8Var.e;
                if (wi8Var.f.d) {
                    if (!wi8Var.n) {
                        if (z7) {
                            if (wi8Var.h) {
                                wi8Var.n = true;
                                wi8Var.h = false;
                                q53 q53Var = (q53) wi8Var.b.b;
                                q53Var.I.removeCallbacks(q53Var.x);
                                q53Var.D();
                            }
                        }
                    }
                    z2 = z5;
                    arrayList = arrayList2;
                    kfiVar = kfiVar2;
                    z = z6;
                    z3 = true;
                    z4 = true;
                    if (z4) {
                        if (z) {
                            vb6Var = yy6.y;
                            if (z2) {
                                d7i.q(w(size) == eh2Var ? z3 : false);
                                if (arrayList.isEmpty()) {
                                    this.M = this.N;
                                }
                            }
                            if (vb6Var == null) {
                                kfiVar.getClass();
                                long f = kfi.f(peVar);
                                vb6Var = f != -9223372036854775807L ? new vb6(0, f) : yy6.H;
                            }
                            vb6 vb6Var2 = vb6Var;
                            a = vb6Var2.a();
                            this.h.G(sb6Var, eh2Var.c, this.a, eh2Var.d, eh2Var.e, eh2Var.f, eh2Var.h, eh2Var.n, iOException, !a);
                            if (!a) {
                                this.J = null;
                                kfiVar.getClass();
                                this.f.n(this);
                            }
                            return vb6Var2;
                        }
                        dog.g("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
                    }
                    vb6Var = null;
                    if (vb6Var == null) {
                    }
                    vb6 vb6Var22 = vb6Var;
                    a = vb6Var22.a();
                    this.h.G(sb6Var, eh2Var.c, this.a, eh2Var.d, eh2Var.e, eh2Var.f, eh2Var.h, eh2Var.n, iOException, !a);
                    if (!a) {
                    }
                    return vb6Var22;
                }
            }
            if (!fa3Var.j.d && (eh2Var instanceof eo6) && (iOException instanceof ak5) && ((ak5) iOException).c == 404) {
                da3 da3Var = da3VarArr[fa3Var.i.e(eh2Var.d)];
                long c = da3Var.c();
                if (c != -1 && c != 0) {
                    r53 r53Var = da3Var.d;
                    r53Var.getClass();
                    if (((eo6) eh2Var).c() > ((r53Var.g0() + da3Var.f) + c) - 1) {
                        fa3Var.m = true;
                        z2 = z5;
                        arrayList = arrayList2;
                        kfiVar = kfiVar2;
                        z = z6;
                        z3 = true;
                        z4 = true;
                        if (z4) {
                        }
                        vb6Var = null;
                        if (vb6Var == null) {
                        }
                        vb6 vb6Var222 = vb6Var;
                        a = vb6Var222.a();
                        this.h.G(sb6Var, eh2Var.c, this.a, eh2Var.d, eh2Var.e, eh2Var.f, eh2Var.h, eh2Var.n, iOException, !a);
                        if (!a) {
                        }
                        return vb6Var222;
                    }
                }
            }
            da3 da3Var2 = da3VarArr[fa3Var.i.e(wo4Var)];
            pc9 pc9Var = da3Var2.b;
            pi0 pi0Var = da3Var2.c;
            pi0 u0 = f8aVar.u0(pc9Var.b);
            if (u0 == null || pi0Var.equals(u0)) {
                z64 z64Var = fa3Var.i;
                xp5 xp5Var = da3Var2.b.b;
                kfiVar = kfiVar2;
                z = z6;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                z2 = z5;
                int length = z64Var.length();
                arrayList = arrayList2;
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (z64Var.a(i3, elapsedRealtime)) {
                        i2++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < xp5Var.size(); i4++) {
                    hashSet.add(Integer.valueOf(((pi0) xp5Var.get(i4)).c));
                }
                int size2 = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList j7 = f8aVar.j(xp5Var);
                for (int i5 = 0; i5 < j7.size(); i5++) {
                    hashSet2.add(Integer.valueOf(((pi0) j7.get(i5)).c));
                }
                pb6 pb6Var = new pb6(false, size2, size2 - hashSet2.size(), length, i2);
                if (pb6Var.a(2) || pb6Var.a(1)) {
                    kfiVar.getClass();
                    qb6 d = kfi.d(pb6Var, peVar);
                    if (d != null) {
                        long j8 = d.b;
                        byte b = d.a;
                        if (pb6Var.a(b)) {
                            if (b == 2) {
                                z64 z64Var2 = fa3Var.i;
                                z4 = z64Var2.p(z64Var2.e(wo4Var), j8);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (b == 1) {
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() + j8;
                                    String str = pi0Var.b;
                                    HashMap hashMap = (HashMap) f8aVar.a;
                                    if (hashMap.containsKey(str)) {
                                        Long l = (Long) hashMap.get(str);
                                        String str2 = ojf.a;
                                        j3 = Math.max(elapsedRealtime2, l.longValue());
                                    } else {
                                        j3 = elapsedRealtime2;
                                    }
                                    hashMap.put(str, Long.valueOf(j3));
                                    int i6 = pi0Var.c;
                                    if (i6 != Integer.MIN_VALUE) {
                                        Integer valueOf = Integer.valueOf(i6);
                                        HashMap hashMap2 = (HashMap) f8aVar.b;
                                        if (hashMap2.containsKey(valueOf)) {
                                            Long l2 = (Long) hashMap2.get(valueOf);
                                            String str3 = ojf.a;
                                            elapsedRealtime2 = Math.max(elapsedRealtime2, l2.longValue());
                                        }
                                        hashMap2.put(valueOf, Long.valueOf(elapsedRealtime2));
                                    }
                                    z4 = true;
                                }
                                z4 = false;
                            }
                            if (z4) {
                            }
                            vb6Var = null;
                            if (vb6Var == null) {
                            }
                            vb6 vb6Var2222 = vb6Var;
                            a = vb6Var2222.a();
                            this.h.G(sb6Var, eh2Var.c, this.a, eh2Var.d, eh2Var.e, eh2Var.f, eh2Var.h, eh2Var.n, iOException, !a);
                            if (!a) {
                            }
                            return vb6Var2222;
                        }
                    }
                }
            }
            z2 = z5;
            arrayList = arrayList2;
            kfiVar = kfiVar2;
            z = z6;
            z3 = true;
            z4 = true;
            if (z4) {
            }
            vb6Var = null;
            if (vb6Var == null) {
            }
            vb6 vb6Var22222 = vb6Var;
            a = vb6Var22222.a();
            this.h.G(sb6Var, eh2Var.c, this.a, eh2Var.d, eh2Var.e, eh2Var.f, eh2Var.h, eh2Var.n, iOException, !a);
            if (!a) {
            }
            return vb6Var22222;
        }
        z2 = z5;
        arrayList = arrayList2;
        kfiVar = kfiVar2;
        z = z6;
        z3 = true;
        z4 = false;
        if (z4) {
        }
        vb6Var = null;
        if (vb6Var == null) {
        }
        vb6 vb6Var222222 = vb6Var;
        a = vb6Var222222.a();
        this.h.G(sb6Var, eh2Var.c, this.a, eh2Var.d, eh2Var.e, eh2Var.f, eh2Var.h, eh2Var.n, iOException, !a);
        if (!a) {
        }
        return vb6Var222222;
    }

    @Override // ss9
    public final boolean j() {
        return !z() && this.y.A(this.V);
    }

    @Override // ss9
    public final int n(long j) {
        boolean z = !this.S && A();
        if (z() || z || this.T) {
            return 0;
        }
        boolean z2 = this.V;
        qs9 qs9Var = this.y;
        int x = qs9Var.x(j, z2);
        ii0 ii0Var = this.P;
        if (ii0Var != null) {
            x = Math.min(x, ii0Var.e(0) - qs9Var.v());
        }
        qs9Var.L(x);
        B();
        return x;
    }

    @Override // ss9
    public final int o(nf3 nf3Var, d93 d93Var, int i) {
        boolean z = !this.S && A();
        if (z() || z || this.T) {
            return -3;
        }
        ii0 ii0Var = this.P;
        qs9 qs9Var = this.y;
        if (ii0Var != null && ii0Var.e(0) <= qs9Var.v()) {
            return -3;
        }
        B();
        return qs9Var.F(nf3Var, d93Var, i, this.V);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
    
        if (r2 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0468  */
    @Override // o7a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(gc6 gc6Var) {
        long j;
        List list;
        n41 n41Var;
        long j2;
        boolean z;
        da3[] da3VarArr;
        long j3;
        yy6 yy6Var;
        n41 n41Var2;
        List list2;
        boolean z2;
        long j4;
        long k;
        long j5;
        Object cv2Var;
        z39 z39Var;
        long k2;
        boolean z3;
        boolean z4;
        eh2 eh2Var;
        boolean z5;
        long j6;
        if (this.V) {
            return false;
        }
        yy6 yy6Var2 = this.r;
        if (yy6Var2.V() || yy6Var2.S()) {
            return false;
        }
        boolean z6 = z();
        if (z6) {
            list = Collections.EMPTY_LIST;
            j = this.M;
        } else {
            j = x().n;
            list = this.x;
        }
        List list3 = list;
        fa3 fa3Var = this.e;
        cj0 cj0Var = fa3Var.l;
        n41 n41Var3 = this.s;
        if (cj0Var == null) {
            n41Var = n41Var3;
            long j7 = gc6Var.a;
            long j8 = j - j7;
            j2 = -9223372036854775807L;
            z = z6;
            long X = ojf.X(fa3Var.j.b(fa3Var.k).b) + ojf.X(fa3Var.j.a) + j;
            vi8 vi8Var = fa3Var.g;
            if (vi8Var != null) {
                wi8 wi8Var = vi8Var.e;
                g53 g53Var = wi8Var.f;
                o53 o53Var = wi8Var.b;
                if (!g53Var.d) {
                    z3 = false;
                } else if (wi8Var.n) {
                    z3 = true;
                } else {
                    Map.Entry ceilingEntry = wi8Var.e.ceilingEntry(Long.valueOf(g53Var.h));
                    if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= X) {
                        z3 = false;
                    } else {
                        long longValue = ((Long) ceilingEntry.getKey()).longValue();
                        q53 q53Var = (q53) o53Var.b;
                        long j9 = q53Var.P;
                        if (j9 == -9223372036854775807L || j9 < longValue) {
                            q53Var.P = longValue;
                        }
                        z3 = true;
                    }
                    if (z3 && wi8Var.h) {
                        wi8Var.n = true;
                        wi8Var.h = false;
                        q53 q53Var2 = (q53) o53Var.b;
                        q53Var2.I.removeCallbacks(q53Var2.x);
                        q53Var2.D();
                    }
                }
            }
            long X2 = ojf.X(ojf.G(fa3Var.f));
            g53 g53Var2 = fa3Var.j;
            long j10 = g53Var2.a;
            long X3 = j10 == -9223372036854775807L ? -9223372036854775807L : X2 - ojf.X(j10 + g53Var2.b(fa3Var.k).b);
            eo6 eo6Var = list3.isEmpty() ? null : (eo6) op1.n(1, list3);
            int length = fa3Var.i.length();
            fo6[] fo6VarArr = new fo6[length];
            int i = 0;
            while (true) {
                da3VarArr = fa3Var.h;
                if (i >= length) {
                    break;
                }
                da3 da3Var = da3VarArr[i];
                r53 r53Var = da3Var.d;
                long j11 = X3;
                long j12 = da3Var.f;
                long j13 = da3Var.e;
                asi asiVar = fo6.z;
                if (r53Var == null) {
                    fo6VarArr[i] = asiVar;
                } else {
                    r53Var.getClass();
                    long n = r53Var.n(j13, X2) + j12;
                    long b = da3Var.b(X2);
                    if (eo6Var != null) {
                        k2 = eo6Var.c();
                    } else {
                        r53 r53Var2 = da3Var.d;
                        r53Var2.getClass();
                        k2 = ojf.k(r53Var2.T(j, j13) + j12, n, b);
                    }
                    long j14 = k2;
                    if (j14 < n) {
                        fo6VarArr[i] = asiVar;
                    } else {
                        fo6VarArr[i] = new ea3(fa3Var.b(i), j14, b);
                    }
                }
                i++;
                X3 = j11;
            }
            long j15 = X3;
            long j16 = 0;
            if (!fa3Var.j.d || da3VarArr[0].c() == 0) {
                j3 = -9223372036854775807L;
            } else {
                long d = da3VarArr[0].d(da3VarArr[0].b(X2));
                g53 g53Var3 = fa3Var.j;
                long j17 = g53Var3.a;
                long min = Math.min(j17 == -9223372036854775807L ? -9223372036854775807L : X2 - ojf.X(j17 + g53Var3.b(fa3Var.k).b), d) - j7;
                j16 = 0;
                j3 = Math.max(0L, min);
            }
            yy6Var = yy6Var2;
            n41Var2 = n41Var;
            long j18 = j16;
            fa3Var.i.b(j7, j8, j3, list3, fo6VarArr);
            int d2 = fa3Var.i.d();
            SystemClock.elapsedRealtime();
            da3 b2 = fa3Var.b(d2);
            long j19 = b2.e;
            long j20 = b2.f;
            r53 r53Var3 = b2.d;
            pi0 pi0Var = b2.c;
            o41 o41Var = b2.a;
            pc9 pc9Var = b2.b;
            if (o41Var != null) {
                z39 z39Var2 = o41Var.r == null ? pc9Var.e : null;
                if (r53Var3 == null) {
                    list2 = list3;
                    z39Var = pc9Var.d();
                } else {
                    list2 = list3;
                    z39Var = null;
                }
                if (z39Var2 != null || z39Var != null) {
                    p63 p63Var = fa3Var.e;
                    wo4 n2 = fa3Var.i.n();
                    int o = fa3Var.i.o();
                    Object r = fa3Var.i.r();
                    if (z39Var2 != null) {
                        z39 a = z39Var2.a(z39Var, pi0Var.a);
                        if (a != null) {
                            z39Var2 = a;
                        }
                    } else {
                        z39Var.getClass();
                        z39Var2 = z39Var;
                    }
                    n41Var2.c = new br5(p63Var, csh.a(pc9Var, pi0Var.a, z39Var2, 0), n2, o, r, b2.a);
                    z4 = n41Var2.b;
                    eh2Var = (eh2) n41Var2.c;
                    n41Var2.c = null;
                    n41Var2.b = false;
                    if (eh2Var != null) {
                        long j21 = this.U;
                        if (j21 != Long.MIN_VALUE && eh2Var.h >= j21) {
                            z5 = true;
                            if (!z4) {
                                j6 = -9223372036854775807L;
                            } else {
                                if (!z5) {
                                    if (eh2Var == null) {
                                        return false;
                                    }
                                    this.J = eh2Var;
                                    boolean z7 = eh2Var instanceof ii0;
                                    xy6 xy6Var = this.I;
                                    if (z7) {
                                        ii0 ii0Var = (ii0) eh2Var;
                                        if (z) {
                                            long j22 = ii0Var.h;
                                            long j23 = this.M;
                                            if (j22 < j23) {
                                                this.y.t = j23;
                                                for (qs9 qs9Var : this.H) {
                                                    qs9Var.t = this.M;
                                                }
                                                this.R = this.Q;
                                            }
                                            this.Q = false;
                                            this.M = j2;
                                        }
                                        ii0Var.y = xy6Var;
                                        qs9[] qs9VarArr = (qs9[]) xy6Var.c;
                                        int[] iArr = new int[qs9VarArr.length];
                                        for (int i2 = 0; i2 < qs9VarArr.length; i2++) {
                                            iArr[i2] = qs9VarArr[i2].z();
                                        }
                                        ii0Var.H = iArr;
                                        this.w.add(ii0Var);
                                    } else if (eh2Var instanceof br5) {
                                        ((br5) eh2Var).w = xy6Var;
                                    }
                                    yy6Var.v0(eh2Var, this, this.n.e(eh2Var.c));
                                    return true;
                                }
                                j6 = j2;
                            }
                            this.M = j6;
                            this.V = true;
                            return true;
                        }
                    }
                    z5 = false;
                    if (!z4) {
                    }
                    this.M = j6;
                    this.V = true;
                    return true;
                }
            } else {
                list2 = list3;
            }
            g53 g53Var4 = fa3Var.j;
            boolean z8 = g53Var4.d && fa3Var.k == g53Var4.l.size() + (-1);
            boolean z9 = (z8 && j19 == -9223372036854775807L) ? false : true;
            if (b2.c() == j18) {
                n41Var2.b = z9;
            } else {
                r53Var3.getClass();
                boolean z10 = z9;
                long n3 = r53Var3.n(j19, X2) + j20;
                long b3 = b2.b(X2);
                if (z8) {
                    long d3 = b2.d(b3);
                    z2 = z10 & ((d3 - b2.e(b3)) + d3 >= j19);
                } else {
                    z2 = z10;
                }
                if (eo6Var != null) {
                    k = eo6Var.c();
                    j4 = b3;
                } else {
                    r53Var3.getClass();
                    j4 = b3;
                    k = ojf.k(r53Var3.T(j, j19) + j20, n3, j4);
                }
                long j24 = k;
                if (j24 < n3) {
                    fa3Var.l = new cj0();
                } else {
                    if (j24 <= j4) {
                        long j25 = j;
                        if (!fa3Var.m || j24 < j4) {
                            if (!z2 || b2.e(j24) < j19) {
                                long j26 = 1;
                                int min2 = (int) Math.min(1L, (j4 - j24) + 1);
                                if (j19 != -9223372036854775807L) {
                                    while (min2 > 1) {
                                        j5 = j26;
                                        if (b2.e((min2 + j24) - j5) < j19) {
                                            break;
                                        }
                                        min2--;
                                        j26 = j5;
                                    }
                                }
                                j5 = j26;
                                long j27 = list2.isEmpty() ? j25 : -9223372036854775807L;
                                p63 p63Var2 = fa3Var.e;
                                int i3 = fa3Var.d;
                                wo4 n4 = fa3Var.i.n();
                                int o2 = fa3Var.i.o();
                                Object r2 = fa3Var.i.r();
                                long e = b2.e(j24);
                                r53Var3.getClass();
                                z39 s = r53Var3.s(j24 - j20);
                                if (o41Var == null) {
                                    cv2Var = new wka(p63Var2, csh.a(pc9Var, pi0Var.a, s, b2.f(j24, j15) ? 0 : 8), n4, o2, r2, e, b2.d(j24), j24, i3, n4);
                                } else {
                                    int i4 = 1;
                                    int i5 = 1;
                                    while (true) {
                                        n4 = n4;
                                        if (i4 >= min2) {
                                            break;
                                        }
                                        r53Var3.getClass();
                                        z39 a2 = s.a(r53Var3.s((j24 + i4) - j20), pi0Var.a);
                                        if (a2 == null) {
                                            break;
                                        }
                                        i5++;
                                        i4++;
                                        s = a2;
                                    }
                                    long j28 = (j24 + i5) - j5;
                                    long d4 = b2.d(j28);
                                    cv2Var = new cv2(p63Var2, csh.a(pc9Var, pi0Var.a, s, b2.f(j28, j15) ? 0 : 8), n4, o2, r2, e, d4, j27, (j19 == -9223372036854775807L || j19 > d4) ? -9223372036854775807L : j19, j24, i5, ch7.k(n4.t) ? e : -pc9Var.c, b2.a);
                                }
                                n41Var2.c = cv2Var;
                            } else {
                                n41Var2.b = true;
                            }
                        }
                    }
                    n41Var2.b = z2;
                }
            }
            z4 = n41Var2.b;
            eh2Var = (eh2) n41Var2.c;
            n41Var2.c = null;
            n41Var2.b = false;
            if (eh2Var != null) {
            }
            z5 = false;
            if (!z4) {
            }
            this.M = j6;
            this.V = true;
            return true;
        }
        z = z6;
        n41Var = n41Var3;
        j2 = -9223372036854775807L;
        yy6Var = yy6Var2;
        n41Var2 = n41Var;
        z4 = n41Var2.b;
        eh2Var = (eh2) n41Var2.c;
        n41Var2.c = null;
        n41Var2.b = false;
        if (eh2Var != null) {
        }
        z5 = false;
        if (!z4) {
        }
        this.M = j6;
        this.V = true;
        return true;
    }

    @Override // o7a
    public final long t() {
        if (this.V) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.M;
        }
        long j = this.N;
        ii0 x = x();
        if (!x.d()) {
            ArrayList arrayList = this.w;
            x = arrayList.size() > 1 ? (ii0) b50.g(2, arrayList) : null;
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        return Math.max(j, this.y.s());
    }

    @Override // o7a
    public final void u(long j) {
        boolean z;
        yy6 yy6Var = this.r;
        if (yy6Var.S() || z()) {
            return;
        }
        boolean V = yy6Var.V();
        List list = this.x;
        fa3 fa3Var = this.e;
        ArrayList arrayList = this.w;
        if (V) {
            eh2 eh2Var = this.J;
            eh2Var.getClass();
            boolean z2 = eh2Var instanceof ii0;
            if (z2 && y(arrayList.size() - 1)) {
                return;
            }
            long j2 = this.U;
            if (j2 == Long.MIN_VALUE || eh2Var.h < j2) {
                if (!(fa3Var.l == null ? fa3Var.i.g(j, eh2Var, list) : false)) {
                    return;
                }
            }
            yy6Var.r();
            if (z2) {
                this.P = (ii0) eh2Var;
                return;
            }
            return;
        }
        int min = Math.min(arrayList.size(), (fa3Var.l != null || fa3Var.i.length() < 2) ? list.size() : fa3Var.i.k(j, list));
        if (this.U != Long.MIN_VALUE) {
            z = false;
            while (min > 0 && ((ii0) arrayList.get(min - 1)).h >= this.U) {
                min--;
                z = true;
            }
        } else {
            z = false;
        }
        if (min < arrayList.size()) {
            d7i.q(!yy6Var.V());
            int size = arrayList.size();
            while (true) {
                if (min >= size) {
                    min = -1;
                    break;
                } else if (!y(min)) {
                    break;
                } else {
                    min++;
                }
            }
            if (min != -1) {
                long j3 = x().n;
                ii0 w = w(min);
                if (arrayList.isEmpty()) {
                    this.M = this.N;
                }
                this.V = false;
                this.h.U(w.h, this.a, j3);
            }
        }
        if (z) {
            this.M = -9223372036854775807L;
            this.V = true;
        }
    }

    @Override // ub6
    public final void v(xb6 xb6Var, long j, long j2, boolean z) {
        eh2 eh2Var = (eh2) xb6Var;
        this.J = null;
        this.P = null;
        rb6 rb6Var = new rb6(eh2Var.a, eh2Var.b, j);
        wza wzaVar = eh2Var.r;
        rb6Var.d = wzaVar.c;
        rb6Var.e = wzaVar.d;
        rb6Var.f = j2;
        rb6Var.g = wzaVar.b;
        sb6 sb6Var = new sb6(rb6Var);
        this.n.getClass();
        this.h.y(sb6Var, eh2Var.c, this.a, eh2Var.d, eh2Var.e, eh2Var.f, eh2Var.h, eh2Var.n);
        if (z) {
            return;
        }
        if (z()) {
            this.y.G(false);
            for (qs9 qs9Var : this.H) {
                qs9Var.G(false);
            }
        } else if (eh2Var instanceof ii0) {
            ArrayList arrayList = this.w;
            w(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.M = this.N;
            }
        }
        this.f.n(this);
    }

    public final ii0 w(int i) {
        ArrayList arrayList = this.w;
        ii0 ii0Var = (ii0) arrayList.get(i);
        ojf.d0(i, arrayList.size(), arrayList);
        this.O = Math.max(this.O, arrayList.size());
        int i2 = 0;
        this.y.o(ii0Var.e(0));
        while (true) {
            qs9[] qs9VarArr = this.H;
            if (i2 >= qs9VarArr.length) {
                return ii0Var;
            }
            qs9 qs9Var = qs9VarArr[i2];
            i2++;
            qs9Var.o(ii0Var.e(i2));
        }
    }

    public final ii0 x() {
        return (ii0) b50.g(1, this.w);
    }

    public final boolean y(int i) {
        int v;
        ii0 ii0Var = (ii0) this.w.get(i);
        if (this.y.v() > ii0Var.e(0)) {
            return true;
        }
        int i2 = 0;
        do {
            qs9[] qs9VarArr = this.H;
            if (i2 >= qs9VarArr.length) {
                return false;
            }
            v = qs9VarArr[i2].v();
            i2++;
        } while (v <= ii0Var.e(i2));
        return true;
    }

    public final boolean z() {
        return this.M != -9223372036854775807L;
    }
}
