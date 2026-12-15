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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class gk2 implements u1a, fha, bh6, fh6 {
    public final s1a[] E;
    public final vj2 F;
    public bk2 G;
    public fs4 H;
    public y83 I;
    public long J;
    public long K;
    public int L;
    public zh0 M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    public final int a;
    public final int[] b;
    public final fs4[] c;
    public final boolean[] d;
    public final kd3 e;
    public final y83 f;
    public final kq h;
    public final ohf n;
    public final s37 r;
    public final w41 s;
    public final ArrayList w;
    public final List x;
    public final s1a y;

    public gk2(int i, int[] iArr, fs4[] fs4VarArr, kd3 kd3Var, y83 y83Var, s37 s37Var, long j, mu3 mu3Var, ju3 ju3Var, ohf ohfVar, kq kqVar, boolean z, long j2, ni9 ni9Var) {
        this.a = i;
        this.b = iArr;
        this.c = fs4VarArr;
        this.e = kd3Var;
        this.f = y83Var;
        this.h = kqVar;
        this.n = ohfVar;
        this.r = ni9Var != null ? new s37((Object) ni9Var, (byte) 5) : new s37("ChunkSampleStream");
        this.s = new w41((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new s1a[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        s1a[] s1aVarArr = new s1a[i2];
        mu3Var.getClass();
        s1a s1aVar = new s1a(s37Var, mu3Var, ju3Var);
        this.y = s1aVar;
        iArr2[0] = i;
        s1aVarArr[0] = s1aVar;
        int i3 = 0;
        while (i3 < length) {
            s1a s1aVar2 = new s1a(s37Var, null, null);
            this.E[i3] = s1aVar2;
            int i4 = i3 + 1;
            s1aVarArr[i4] = s1aVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new vj2((Object) iArr2, (Object) s1aVarArr, (byte) 8);
        this.J = j;
        this.K = j;
        this.R = Long.MIN_VALUE;
        this.N = z;
        if (!z || j2 == -9223372036854775807L) {
            return;
        }
        this.N = false;
        this.O = j2 < j;
    }

    public final boolean A(int i) {
        int v;
        zh0 zh0Var = (zh0) this.w.get(i);
        if (this.y.v() > zh0Var.e(0)) {
            return true;
        }
        int i2 = 0;
        do {
            s1a[] s1aVarArr = this.E;
            if (i2 >= s1aVarArr.length) {
                return false;
            }
            v = s1aVarArr[i2].v();
            i2++;
        } while (v <= zh0Var.e(i2));
        return true;
    }

    public final boolean B() {
        return this.J != -9223372036854775807L;
    }

    public final boolean C() {
        return ((!this.N && !this.O) || this.S || this.r.T()) ? false : true;
    }

    public final void D() {
        int E = E(this.y.v(), this.L - 1);
        while (true) {
            int i = this.L;
            if (i > E) {
                return;
            }
            this.L = i + 1;
            zh0 zh0Var = (zh0) this.w.get(i);
            fs4 fs4Var = zh0Var.d;
            if (!fs4Var.equals(this.H)) {
                this.h.i(this.a, fs4Var, zh0Var.e, zh0Var.f, zh0Var.h);
            }
            this.H = fs4Var;
        }
    }

    public final int E(int i, int i2) {
        ArrayList arrayList;
        do {
            i2++;
            arrayList = this.w;
            if (i2 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (((zh0) arrayList.get(i2)).e(0) <= i);
        return i2 - 1;
    }

    public final void F(y83 y83Var) {
        this.I = y83Var;
        s1a s1aVar = this.y;
        s1aVar.l();
        gu3 gu3Var = s1aVar.h;
        if (gu3Var != null) {
            gu3Var.c(s1aVar.e);
            s1aVar.h = null;
            s1aVar.g = null;
        }
        for (s1a s1aVar2 : this.E) {
            s1aVar2.l();
            gu3 gu3Var2 = s1aVar2.h;
            if (gu3Var2 != null) {
                gu3Var2.c(s1aVar2.e);
                s1aVar2.h = null;
                s1aVar2.g = null;
            }
        }
        this.r.d0(this);
    }

    @Override // u1a
    public final int a() {
        if (this.N) {
            return 2;
        }
        return this.O ? 4 : 0;
    }

    @Override // u1a
    public final void b() {
        s37 s37Var = this.r;
        s37Var.b();
        this.y.C();
        if (s37Var.Y()) {
            return;
        }
        kd3 kd3Var = this.e;
        ti0 ti0Var = kd3Var.l;
        if (ti0Var != null) {
            throw ti0Var;
        }
        kd3Var.a.b();
    }

    @Override // fh6
    public final void c() {
        s1a s1aVar = this.y;
        s1aVar.G(true);
        gu3 gu3Var = s1aVar.h;
        if (gu3Var != null) {
            gu3Var.c(s1aVar.e);
            s1aVar.h = null;
            s1aVar.g = null;
        }
        for (s1a s1aVar2 : this.E) {
            s1aVar2.G(true);
            gu3 gu3Var2 = s1aVar2.h;
            if (gu3Var2 != null) {
                gu3Var2.c(s1aVar2.e);
                s1aVar2.h = null;
                s1aVar2.g = null;
            }
        }
        for (id3 id3Var : this.e.h) {
            x41 x41Var = id3Var.a;
            if (x41Var != null) {
                x41Var.a.release();
            }
        }
        y83 y83Var = this.I;
        if (y83Var != null) {
            synchronized (y83Var) {
                wo8 wo8Var = (wo8) y83Var.E.remove(this);
                if (wo8Var != null) {
                    s1a s1aVar3 = wo8Var.a;
                    s1aVar3.G(true);
                    gu3 gu3Var3 = s1aVar3.h;
                    if (gu3Var3 != null) {
                        gu3Var3.c(null);
                        s1aVar3.h = null;
                        s1aVar3.g = null;
                    }
                }
            }
        }
    }

    @Override // fha
    public final boolean d() {
        return this.r.Y();
    }

    @Override // fha
    public final long g() {
        if (B()) {
            return this.J;
        }
        if (this.S) {
            return Long.MIN_VALUE;
        }
        return y().n;
    }

    @Override // bh6
    public final void i(eh6 eh6Var, long j, long j2, boolean z) {
        bk2 bk2Var = (bk2) eh6Var;
        this.G = null;
        this.M = null;
        yg6 yg6Var = new yg6(bk2Var.a, bk2Var.b, j);
        ubb ubbVar = bk2Var.r;
        yg6Var.d = ubbVar.c;
        yg6Var.e = ubbVar.d;
        yg6Var.f = j2;
        yg6Var.g = ubbVar.b;
        zg6 zg6Var = new zg6(yg6Var);
        this.n.getClass();
        this.h.o(zg6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
        if (z) {
            return;
        }
        if (B()) {
            this.y.G(false);
            for (s1a s1aVar : this.E) {
                s1aVar.G(false);
            }
        } else if (bk2Var instanceof zh0) {
            ArrayList arrayList = this.w;
            x(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.J = this.K;
            }
        }
        this.f.c(this);
    }

    @Override // u1a
    public final boolean j() {
        return !B() && this.y.A(this.S);
    }

    @Override // bh6
    public final void l(eh6 eh6Var, long j, long j2) {
        bk2 bk2Var = (bk2) eh6Var;
        this.G = null;
        kd3 kd3Var = this.e;
        id3[] id3VarArr = kd3Var.h;
        if (bk2Var instanceof yv5) {
            int e = kd3Var.i.e(((yv5) bk2Var).d);
            id3 id3Var = id3VarArr[e];
            if (id3Var.d == null) {
                x41 x41Var = id3Var.a;
                x41Var.getClass();
                ck2 a = x41Var.a();
                if (a != null) {
                    sk9 sk9Var = id3Var.b;
                    id3VarArr[e] = new id3(id3Var.e, sk9Var, id3Var.c, id3Var.a, id3Var.f, new jj2(a, sk9Var.c, (byte) 1));
                }
            }
        }
        wo8 wo8Var = kd3Var.g;
        if (wo8Var != null) {
            long j3 = wo8Var.d;
            if (j3 == -9223372036854775807L || bk2Var.n > j3) {
                wo8Var.d = bk2Var.n;
            }
            wo8Var.e.h = true;
        }
        yg6 yg6Var = new yg6(bk2Var.a, bk2Var.b, j);
        ubb ubbVar = bk2Var.r;
        yg6Var.d = ubbVar.c;
        yg6Var.e = ubbVar.d;
        yg6Var.f = j2;
        yg6Var.g = ubbVar.b;
        zg6 zg6Var = new zg6(yg6Var);
        this.n.getClass();
        this.h.q(zg6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
        this.f.c(this);
    }

    @Override // u1a
    public final int o(long j) {
        boolean z = !this.P && C();
        if (B() || z || this.Q) {
            return 0;
        }
        boolean z2 = this.S;
        s1a s1aVar = this.y;
        int x = s1aVar.x(j, z2);
        zh0 zh0Var = this.M;
        if (zh0Var != null) {
            x = Math.min(x, zh0Var.e(0) - s1aVar.v());
        }
        s1aVar.L(x);
        D();
        return x;
    }

    @Override // bh6
    public final void r(eh6 eh6Var, long j, long j2, int i) {
        bk2 bk2Var = (bk2) eh6Var;
        yg6 yg6Var = new yg6(bk2Var.a, bk2Var.b, j);
        if (i != 0) {
            ubb ubbVar = bk2Var.r;
            yg6Var.d = ubbVar.c;
            yg6Var.e = ubbVar.d;
            yg6Var.f = j2;
            yg6Var.g = ubbVar.b;
        }
        this.h.u(new zg6(yg6Var), bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, i);
    }

    @Override // u1a
    public final int t(oq4 oq4Var, nc3 nc3Var, int i) {
        boolean z = !this.P && C();
        if (B() || z || this.Q) {
            return -3;
        }
        zh0 zh0Var = this.M;
        s1a s1aVar = this.y;
        if (zh0Var != null && zh0Var.e(0) <= s1aVar.v()) {
            return -3;
        }
        D();
        return s1aVar.F(oq4Var, nc3Var, i, this.S);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
    
        if (r2 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0468  */
    @Override // fha
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u(nh6 nh6Var) {
        long j;
        List list;
        w41 w41Var;
        long j2;
        boolean z;
        id3[] id3VarArr;
        long j3;
        s37 s37Var;
        w41 w41Var2;
        List list2;
        boolean z2;
        long j4;
        long j5;
        long j6;
        Object hy2Var;
        mb9 mb9Var;
        long j7;
        boolean z3;
        boolean z4;
        bk2 bk2Var;
        boolean z5;
        long j8;
        if (this.S) {
            return false;
        }
        s37 s37Var2 = this.r;
        if (s37Var2.Y() || s37Var2.T()) {
            return false;
        }
        boolean B = B();
        if (B) {
            list = Collections.EMPTY_LIST;
            j = this.J;
        } else {
            j = y().n;
            list = this.x;
        }
        List list3 = list;
        kd3 kd3Var = this.e;
        ti0 ti0Var = kd3Var.l;
        w41 w41Var3 = this.s;
        if (ti0Var == null) {
            w41Var = w41Var3;
            long j9 = nh6Var.a;
            long j10 = j - j9;
            j2 = -9223372036854775807L;
            z = B;
            long T = gmc.T(kd3Var.j.b(kd3Var.k).b) + gmc.T(kd3Var.j.a) + j;
            wo8 wo8Var = kd3Var.g;
            if (wo8Var != null) {
                xo8 xo8Var = wo8Var.e;
                u83 u83Var = xo8Var.f;
                vv9 vv9Var = xo8Var.b;
                if (!u83Var.d) {
                    z3 = false;
                } else if (xo8Var.n) {
                    z3 = true;
                } else {
                    Map.Entry ceilingEntry = xo8Var.e.ceilingEntry(Long.valueOf(u83Var.h));
                    if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= T) {
                        z3 = false;
                    } else {
                        long longValue = ((Long) ceilingEntry.getKey()).longValue();
                        d93 d93Var = (d93) vv9Var.b;
                        long j11 = d93Var.P;
                        if (j11 == -9223372036854775807L || j11 < longValue) {
                            d93Var.P = longValue;
                        }
                        z3 = true;
                    }
                    if (z3 && xo8Var.h) {
                        xo8Var.n = true;
                        xo8Var.h = false;
                        d93 d93Var2 = (d93) vv9Var.b;
                        d93Var2.I.removeCallbacks(d93Var2.x);
                        d93Var2.D();
                    }
                }
            }
            long T2 = gmc.T(gmc.E(kd3Var.f));
            u83 u83Var2 = kd3Var.j;
            long j12 = u83Var2.a;
            long T3 = j12 == -9223372036854775807L ? -9223372036854775807L : T2 - gmc.T(j12 + u83Var2.b(kd3Var.k).b);
            vs6 vs6Var = list3.isEmpty() ? null : (vs6) ds1.p(1, list3);
            int length = kd3Var.i.length();
            ws6[] ws6VarArr = new ws6[length];
            int i = 0;
            while (true) {
                id3VarArr = kd3Var.h;
                if (i >= length) {
                    break;
                }
                id3 id3Var = id3VarArr[i];
                e93 e93Var = id3Var.d;
                long j13 = T3;
                long j14 = id3Var.f;
                long j15 = id3Var.e;
                ohf ohfVar = ws6.z;
                if (e93Var == null) {
                    ws6VarArr[i] = ohfVar;
                } else {
                    e93Var.getClass();
                    long F = e93Var.F(j15, T2) + j14;
                    long b = id3Var.b(T2);
                    if (vs6Var != null) {
                        j7 = vs6Var.b();
                    } else {
                        e93 e93Var2 = id3Var.d;
                        e93Var2.getClass();
                        j7 = gmc.j(e93Var2.A0(j, j15) + j14, F, b);
                    }
                    long j16 = j7;
                    if (j16 < F) {
                        ws6VarArr[i] = ohfVar;
                    } else {
                        ws6VarArr[i] = new jd3(kd3Var.b(i), j16, b);
                    }
                }
                i++;
                T3 = j13;
            }
            long j17 = T3;
            long j18 = 0;
            if (!kd3Var.j.d || id3VarArr[0].c() == 0) {
                j3 = -9223372036854775807L;
            } else {
                long d = id3VarArr[0].d(id3VarArr[0].b(T2));
                u83 u83Var3 = kd3Var.j;
                long j19 = u83Var3.a;
                long min = Math.min(j19 == -9223372036854775807L ? -9223372036854775807L : T2 - gmc.T(j19 + u83Var3.b(kd3Var.k).b), d) - j9;
                j18 = 0;
                j3 = Math.max(0L, min);
            }
            s37Var = s37Var2;
            w41Var2 = w41Var;
            long j20 = j18;
            kd3Var.i.b(j9, j10, j3, list3, ws6VarArr);
            int d2 = kd3Var.i.d();
            SystemClock.elapsedRealtime();
            id3 b2 = kd3Var.b(d2);
            long j21 = b2.e;
            long j22 = b2.f;
            e93 e93Var3 = b2.d;
            gi0 gi0Var = b2.c;
            x41 x41Var = b2.a;
            sk9 sk9Var = b2.b;
            if (x41Var != null) {
                mb9 mb9Var2 = x41Var.r == null ? sk9Var.e : null;
                if (e93Var3 == null) {
                    list2 = list3;
                    mb9Var = sk9Var.d();
                } else {
                    list2 = list3;
                    mb9Var = null;
                }
                if (mb9Var2 != null || mb9Var != null) {
                    ca3 ca3Var = kd3Var.e;
                    fs4 n = kd3Var.i.n();
                    int o = kd3Var.i.o();
                    Object r = kd3Var.i.r();
                    if (mb9Var2 != null) {
                        mb9 a = mb9Var2.a(mb9Var, gi0Var.a);
                        if (a != null) {
                            mb9Var2 = a;
                        }
                    } else {
                        mb9Var.getClass();
                        mb9Var2 = mb9Var;
                    }
                    w41Var2.c = new yv5(ca3Var, ase.a(sk9Var, gi0Var.a, mb9Var2, 0), n, o, r, b2.a);
                    z4 = w41Var2.b;
                    bk2Var = (bk2) w41Var2.c;
                    w41Var2.c = null;
                    w41Var2.b = false;
                    if (bk2Var != null) {
                        long j23 = this.R;
                        if (j23 != Long.MIN_VALUE && bk2Var.h >= j23) {
                            z5 = true;
                            if (!z4) {
                                j8 = -9223372036854775807L;
                            } else {
                                if (!z5) {
                                    if (bk2Var == null) {
                                        return false;
                                    }
                                    this.G = bk2Var;
                                    boolean z6 = bk2Var instanceof zh0;
                                    vj2 vj2Var = this.F;
                                    if (z6) {
                                        zh0 zh0Var = (zh0) bk2Var;
                                        if (z) {
                                            long j24 = zh0Var.h;
                                            long j25 = this.J;
                                            if (j24 < j25) {
                                                this.y.t = j25;
                                                for (s1a s1aVar : this.E) {
                                                    s1aVar.t = this.J;
                                                }
                                                this.O = this.N;
                                            }
                                            this.N = false;
                                            this.J = j2;
                                        }
                                        zh0Var.y = vj2Var;
                                        s1a[] s1aVarArr = (s1a[]) vj2Var.c;
                                        int[] iArr = new int[s1aVarArr.length];
                                        for (int i2 = 0; i2 < s1aVarArr.length; i2++) {
                                            iArr[i2] = s1aVarArr[i2].z();
                                        }
                                        zh0Var.E = iArr;
                                        this.w.add(zh0Var);
                                    } else if (bk2Var instanceof yv5) {
                                        ((yv5) bk2Var).w = vj2Var;
                                    }
                                    s37Var.s0(bk2Var, this, this.n.v3(bk2Var.c));
                                    return true;
                                }
                                j8 = j2;
                            }
                            this.J = j8;
                            this.S = true;
                            return true;
                        }
                    }
                    z5 = false;
                    if (!z4) {
                    }
                    this.J = j8;
                    this.S = true;
                    return true;
                }
            } else {
                list2 = list3;
            }
            u83 u83Var4 = kd3Var.j;
            boolean z7 = u83Var4.d && kd3Var.k == u83Var4.l.size() + (-1);
            boolean z8 = (z7 && j21 == -9223372036854775807L) ? false : true;
            if (b2.c() == j20) {
                w41Var2.b = z8;
            } else {
                e93Var3.getClass();
                boolean z9 = z8;
                long F2 = e93Var3.F(j21, T2) + j22;
                long b3 = b2.b(T2);
                if (z7) {
                    long d3 = b2.d(b3);
                    z2 = z9 & ((d3 - b2.e(b3)) + d3 >= j21);
                } else {
                    z2 = z9;
                }
                if (vs6Var != null) {
                    j5 = vs6Var.b();
                    j4 = b3;
                } else {
                    e93Var3.getClass();
                    j4 = b3;
                    j5 = gmc.j(e93Var3.A0(j, j21) + j22, F2, j4);
                }
                long j26 = j5;
                if (j26 < F2) {
                    kd3Var.l = new ti0();
                } else {
                    if (j26 <= j4) {
                        long j27 = j;
                        if (!kd3Var.m || j26 < j4) {
                            if (!z2 || b2.e(j26) < j21) {
                                long j28 = 1;
                                int min2 = (int) Math.min(1L, (j4 - j26) + 1);
                                if (j21 != -9223372036854775807L) {
                                    while (min2 > 1) {
                                        j6 = j28;
                                        if (b2.e((min2 + j26) - j6) < j21) {
                                            break;
                                        }
                                        min2--;
                                        j28 = j6;
                                    }
                                }
                                j6 = j28;
                                long j29 = list2.isEmpty() ? j27 : -9223372036854775807L;
                                ca3 ca3Var2 = kd3Var.e;
                                int i3 = kd3Var.d;
                                fs4 n2 = kd3Var.i.n();
                                int o2 = kd3Var.i.o();
                                Object r2 = kd3Var.i.r();
                                long e = b2.e(j26);
                                e93Var3.getClass();
                                mb9 V = e93Var3.V(j26 - j22);
                                if (x41Var == null) {
                                    hy2Var = new awa(ca3Var2, ase.a(sk9Var, gi0Var.a, V, b2.f(j26, j17) ? 0 : 8), n2, o2, r2, e, b2.d(j26), j26, i3, n2);
                                } else {
                                    int i4 = 1;
                                    int i5 = 1;
                                    while (true) {
                                        n2 = n2;
                                        if (i4 >= min2) {
                                            break;
                                        }
                                        e93Var3.getClass();
                                        mb9 a2 = V.a(e93Var3.V((j26 + i4) - j22), gi0Var.a);
                                        if (a2 == null) {
                                            break;
                                        }
                                        i5++;
                                        i4++;
                                        V = a2;
                                    }
                                    long j30 = (j26 + i5) - j6;
                                    long d4 = b2.d(j30);
                                    hy2Var = new hy2(ca3Var2, ase.a(sk9Var, gi0Var.a, V, b2.f(j30, j17) ? 0 : 8), n2, o2, r2, e, d4, j29, (j21 == -9223372036854775807L || j21 > d4) ? -9223372036854775807L : j21, j26, i5, qm7.k(n2.t) ? e : -sk9Var.c, b2.a);
                                }
                                w41Var2.c = hy2Var;
                            } else {
                                w41Var2.b = true;
                            }
                        }
                    }
                    w41Var2.b = z2;
                }
            }
            z4 = w41Var2.b;
            bk2Var = (bk2) w41Var2.c;
            w41Var2.c = null;
            w41Var2.b = false;
            if (bk2Var != null) {
            }
            z5 = false;
            if (!z4) {
            }
            this.J = j8;
            this.S = true;
            return true;
        }
        z = B;
        w41Var = w41Var3;
        j2 = -9223372036854775807L;
        s37Var = s37Var2;
        w41Var2 = w41Var;
        z4 = w41Var2.b;
        bk2Var = (bk2) w41Var2.c;
        w41Var2.c = null;
        w41Var2.b = false;
        if (bk2Var != null) {
        }
        z5 = false;
        if (!z4) {
        }
        this.J = j8;
        this.S = true;
        return true;
    }

    @Override // fha
    public final long v() {
        if (this.S) {
            return Long.MIN_VALUE;
        }
        if (B()) {
            return this.J;
        }
        long j = this.K;
        zh0 y = y();
        if (!y.d()) {
            ArrayList arrayList = this.w;
            y = arrayList.size() > 1 ? (zh0) o40.h(2, arrayList) : null;
        }
        if (y != null) {
            j = Math.max(j, y.n);
        }
        return Math.max(j, this.y.s());
    }

    @Override // fha
    public final void w(long j) {
        boolean z;
        s37 s37Var = this.r;
        if (s37Var.T() || B()) {
            return;
        }
        boolean Y = s37Var.Y();
        List list = this.x;
        kd3 kd3Var = this.e;
        ArrayList arrayList = this.w;
        if (Y) {
            bk2 bk2Var = this.G;
            bk2Var.getClass();
            boolean z2 = bk2Var instanceof zh0;
            if (z2 && A(arrayList.size() - 1)) {
                return;
            }
            long j2 = this.R;
            if (j2 == Long.MIN_VALUE || bk2Var.h < j2) {
                if (!(kd3Var.l == null ? kd3Var.i.g(j, bk2Var, list) : false)) {
                    return;
                }
            }
            s37Var.s();
            if (z2) {
                this.M = (zh0) bk2Var;
                return;
            }
            return;
        }
        int min = Math.min(arrayList.size(), (kd3Var.l != null || kd3Var.i.length() < 2) ? list.size() : kd3Var.i.k(j, list));
        if (this.R != Long.MIN_VALUE) {
            z = false;
            while (min > 0 && ((zh0) arrayList.get(min - 1)).h >= this.R) {
                min--;
                z = true;
            }
        } else {
            z = false;
        }
        if (min < arrayList.size()) {
            a7f.p(!s37Var.Y());
            int size = arrayList.size();
            while (true) {
                if (min >= size) {
                    min = -1;
                    break;
                } else if (!A(min)) {
                    break;
                } else {
                    min++;
                }
            }
            if (min != -1) {
                long j3 = y().n;
                zh0 x = x(min);
                if (arrayList.isEmpty()) {
                    this.J = this.K;
                }
                this.S = false;
                this.h.A(x.h, this.a, j3);
            }
        }
        if (z) {
            this.J = -9223372036854775807L;
            this.S = true;
        }
    }

    public final zh0 x(int i) {
        ArrayList arrayList = this.w;
        zh0 zh0Var = (zh0) arrayList.get(i);
        gmc.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(zh0Var.e(0));
        while (true) {
            s1a[] s1aVarArr = this.E;
            if (i2 >= s1aVarArr.length) {
                return zh0Var;
            }
            s1a s1aVar = s1aVarArr[i2];
            i2++;
            s1aVar.o(zh0Var.e(i2));
        }
    }

    public final zh0 y() {
        return (zh0) o40.h(1, this.w);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0299  */
    @Override // bh6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ch6 z(eh6 eh6Var, long j, long j2, IOException iOException, int i) {
        ohf ohfVar;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        long j3;
        boolean z4;
        ch6 ch6Var;
        boolean a;
        bk2 bk2Var = (bk2) eh6Var;
        ubb ubbVar = bk2Var.r;
        fs4 fs4Var = bk2Var.d;
        long j4 = bk2Var.h;
        long j5 = ubbVar.b;
        boolean z5 = bk2Var instanceof zh0;
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size() - 1;
        boolean z6 = (j5 != 0 && z5 && A(size)) ? false : true;
        yg6 yg6Var = new yg6(bk2Var.a, bk2Var.b, j);
        ubb ubbVar2 = bk2Var.r;
        yg6Var.d = ubbVar2.c;
        yg6Var.e = ubbVar2.d;
        yg6Var.f = j2;
        yg6Var.g = j5;
        zg6 zg6Var = new zg6(yg6Var);
        gmc.i0(j4);
        gmc.i0(bk2Var.n);
        qd qdVar = new qd(iOException, i, (byte) 8);
        kd3 kd3Var = this.e;
        id3[] id3VarArr = kd3Var.h;
        wha whaVar = kd3Var.b;
        ohf ohfVar2 = this.n;
        if (z6) {
            wo8 wo8Var = kd3Var.g;
            if (wo8Var != null) {
                long j6 = wo8Var.d;
                boolean z7 = j6 != -9223372036854775807L && j6 < j4;
                xo8 xo8Var = wo8Var.e;
                if (xo8Var.f.d) {
                    if (!xo8Var.n) {
                        if (z7) {
                            if (xo8Var.h) {
                                xo8Var.n = true;
                                xo8Var.h = false;
                                d93 d93Var = (d93) xo8Var.b.b;
                                d93Var.I.removeCallbacks(d93Var.x);
                                d93Var.D();
                            }
                        }
                    }
                    z2 = z5;
                    arrayList = arrayList2;
                    ohfVar = ohfVar2;
                    z = z6;
                    z3 = true;
                    z4 = true;
                    if (z4) {
                        if (z) {
                            ch6Var = s37.y;
                            if (z2) {
                                a7f.p(x(size) == bk2Var ? z3 : false);
                                if (arrayList.isEmpty()) {
                                    this.J = this.K;
                                }
                            }
                            if (ch6Var == null) {
                                ohfVar.getClass();
                                long w3 = ohf.w3(qdVar);
                                ch6Var = w3 != -9223372036854775807L ? new ch6(0, w3) : s37.E;
                            }
                            ch6 ch6Var2 = ch6Var;
                            a = ch6Var2.a();
                            this.h.r(zg6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a);
                            if (!a) {
                                this.G = null;
                                ohfVar.getClass();
                                this.f.c(this);
                            }
                            return ch6Var2;
                        }
                        zpd.f("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
                    }
                    ch6Var = null;
                    if (ch6Var == null) {
                    }
                    ch6 ch6Var22 = ch6Var;
                    a = ch6Var22.a();
                    this.h.r(zg6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a);
                    if (!a) {
                    }
                    return ch6Var22;
                }
            }
            if (!kd3Var.j.d && (bk2Var instanceof vs6) && (iOException instanceof uo5) && ((uo5) iOException).c == 404) {
                id3 id3Var = id3VarArr[kd3Var.i.e(bk2Var.d)];
                long c = id3Var.c();
                if (c != -1 && c != 0) {
                    e93 e93Var = id3Var.d;
                    e93Var.getClass();
                    if (((vs6) bk2Var).b() > ((e93Var.P1() + id3Var.f) + c) - 1) {
                        kd3Var.m = true;
                        z2 = z5;
                        arrayList = arrayList2;
                        ohfVar = ohfVar2;
                        z = z6;
                        z3 = true;
                        z4 = true;
                        if (z4) {
                        }
                        ch6Var = null;
                        if (ch6Var == null) {
                        }
                        ch6 ch6Var222 = ch6Var;
                        a = ch6Var222.a();
                        this.h.r(zg6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a);
                        if (!a) {
                        }
                        return ch6Var222;
                    }
                }
            }
            id3 id3Var2 = id3VarArr[kd3Var.i.e(fs4Var)];
            sk9 sk9Var = id3Var2.b;
            gi0 gi0Var = id3Var2.c;
            gi0 b0 = whaVar.b0(sk9Var.b);
            if (b0 == null || gi0Var.equals(b0)) {
                aa4 aa4Var = kd3Var.i;
                wu5 wu5Var = id3Var2.b.b;
                ohfVar = ohfVar2;
                z = z6;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                z2 = z5;
                int length = aa4Var.length();
                arrayList = arrayList2;
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (aa4Var.a(i3, elapsedRealtime)) {
                        i2++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < wu5Var.size(); i4++) {
                    hashSet.add(Integer.valueOf(((gi0) wu5Var.get(i4)).c));
                }
                int size2 = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList e = whaVar.e(wu5Var);
                for (int i5 = 0; i5 < e.size(); i5++) {
                    hashSet2.add(Integer.valueOf(((gi0) e.get(i5)).c));
                }
                wg6 wg6Var = new wg6(false, size2, size2 - hashSet2.size(), length, i2);
                if (wg6Var.a(2) || wg6Var.a(1)) {
                    ohfVar.getClass();
                    xg6 u3 = ohf.u3(wg6Var, qdVar);
                    if (u3 != null) {
                        long j7 = u3.b;
                        byte b = u3.a;
                        if (wg6Var.a(b)) {
                            if (b == 2) {
                                aa4 aa4Var2 = kd3Var.i;
                                z4 = aa4Var2.p(aa4Var2.e(fs4Var), j7);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (b == 1) {
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() + j7;
                                    String str = gi0Var.b;
                                    HashMap hashMap = (HashMap) whaVar.b;
                                    if (hashMap.containsKey(str)) {
                                        Long l = (Long) hashMap.get(str);
                                        String str2 = gmc.a;
                                        j3 = Math.max(elapsedRealtime2, l.longValue());
                                    } else {
                                        j3 = elapsedRealtime2;
                                    }
                                    hashMap.put(str, Long.valueOf(j3));
                                    int i6 = gi0Var.c;
                                    if (i6 != Integer.MIN_VALUE) {
                                        Integer valueOf = Integer.valueOf(i6);
                                        HashMap hashMap2 = (HashMap) whaVar.c;
                                        if (hashMap2.containsKey(valueOf)) {
                                            Long l2 = (Long) hashMap2.get(valueOf);
                                            String str3 = gmc.a;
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
                            ch6Var = null;
                            if (ch6Var == null) {
                            }
                            ch6 ch6Var2222 = ch6Var;
                            a = ch6Var2222.a();
                            this.h.r(zg6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a);
                            if (!a) {
                            }
                            return ch6Var2222;
                        }
                    }
                }
            }
            z2 = z5;
            arrayList = arrayList2;
            ohfVar = ohfVar2;
            z = z6;
            z3 = true;
            z4 = true;
            if (z4) {
            }
            ch6Var = null;
            if (ch6Var == null) {
            }
            ch6 ch6Var22222 = ch6Var;
            a = ch6Var22222.a();
            this.h.r(zg6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a);
            if (!a) {
            }
            return ch6Var22222;
        }
        z2 = z5;
        arrayList = arrayList2;
        ohfVar = ohfVar2;
        z = z6;
        z3 = true;
        z4 = false;
        if (z4) {
        }
        ch6Var = null;
        if (ch6Var == null) {
        }
        ch6 ch6Var222222 = ch6Var;
        a = ch6Var222222.a();
        this.h.r(zg6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a);
        if (!a) {
        }
        return ch6Var222222;
    }
}
