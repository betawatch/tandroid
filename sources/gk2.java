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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class gk2 implements x1a, iha, dh6, hh6 {
    public final v1a[] E;
    public final vj2 F;
    public bk2 G;
    public hs4 H;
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
    public final hs4[] c;
    public final boolean[] d;
    public final kd3 e;
    public final y83 f;
    public final kq h;
    public final yhf n;
    public final v37 r;
    public final w41 s;
    public final ArrayList w;
    public final List x;
    public final v1a y;

    public gk2(int i, int[] iArr, hs4[] hs4VarArr, kd3 kd3Var, y83 y83Var, v37 v37Var, long j, ou3 ou3Var, lu3 lu3Var, yhf yhfVar, kq kqVar, boolean z, long j2, qi9 qi9Var) {
        this.a = i;
        this.b = iArr;
        this.c = hs4VarArr;
        this.e = kd3Var;
        this.f = y83Var;
        this.h = kqVar;
        this.n = yhfVar;
        this.r = qi9Var != null ? new v37((Object) qi9Var, (byte) 5) : new v37("ChunkSampleStream");
        this.s = new w41((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new v1a[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        v1a[] v1aVarArr = new v1a[i2];
        ou3Var.getClass();
        v1a v1aVar = new v1a(v37Var, ou3Var, lu3Var);
        this.y = v1aVar;
        iArr2[0] = i;
        v1aVarArr[0] = v1aVar;
        int i3 = 0;
        while (i3 < length) {
            v1a v1aVar2 = new v1a(v37Var, null, null);
            this.E[i3] = v1aVar2;
            int i4 = i3 + 1;
            v1aVarArr[i4] = v1aVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new vj2((Object) iArr2, (Object) v1aVarArr, (byte) 8);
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
            v1a[] v1aVarArr = this.E;
            if (i2 >= v1aVarArr.length) {
                return false;
            }
            v = v1aVarArr[i2].v();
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
            hs4 hs4Var = zh0Var.d;
            if (!hs4Var.equals(this.H)) {
                this.h.i(this.a, hs4Var, zh0Var.e, zh0Var.f, zh0Var.h);
            }
            this.H = hs4Var;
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
        v1a v1aVar = this.y;
        v1aVar.l();
        iu3 iu3Var = v1aVar.h;
        if (iu3Var != null) {
            iu3Var.c(v1aVar.e);
            v1aVar.h = null;
            v1aVar.g = null;
        }
        for (v1a v1aVar2 : this.E) {
            v1aVar2.l();
            iu3 iu3Var2 = v1aVar2.h;
            if (iu3Var2 != null) {
                iu3Var2.c(v1aVar2.e);
                v1aVar2.h = null;
                v1aVar2.g = null;
            }
        }
        this.r.d0(this);
    }

    @Override // x1a
    public final int a() {
        if (this.N) {
            return 2;
        }
        return this.O ? 4 : 0;
    }

    @Override // x1a
    public final void b() {
        v37 v37Var = this.r;
        v37Var.b();
        this.y.C();
        if (v37Var.Y()) {
            return;
        }
        kd3 kd3Var = this.e;
        ti0 ti0Var = kd3Var.l;
        if (ti0Var != null) {
            throw ti0Var;
        }
        kd3Var.a.b();
    }

    @Override // hh6
    public final void c() {
        v1a v1aVar = this.y;
        v1aVar.G(true);
        iu3 iu3Var = v1aVar.h;
        if (iu3Var != null) {
            iu3Var.c(v1aVar.e);
            v1aVar.h = null;
            v1aVar.g = null;
        }
        for (v1a v1aVar2 : this.E) {
            v1aVar2.G(true);
            iu3 iu3Var2 = v1aVar2.h;
            if (iu3Var2 != null) {
                iu3Var2.c(v1aVar2.e);
                v1aVar2.h = null;
                v1aVar2.g = null;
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
                zo8 zo8Var = (zo8) y83Var.E.remove(this);
                if (zo8Var != null) {
                    v1a v1aVar3 = zo8Var.a;
                    v1aVar3.G(true);
                    iu3 iu3Var3 = v1aVar3.h;
                    if (iu3Var3 != null) {
                        iu3Var3.c(null);
                        v1aVar3.h = null;
                        v1aVar3.g = null;
                    }
                }
            }
        }
    }

    @Override // iha
    public final boolean d() {
        return this.r.Y();
    }

    @Override // iha
    public final long g() {
        if (B()) {
            return this.J;
        }
        if (this.S) {
            return Long.MIN_VALUE;
        }
        return y().n;
    }

    @Override // dh6
    public final void i(gh6 gh6Var, long j, long j2, boolean z) {
        bk2 bk2Var = (bk2) gh6Var;
        this.G = null;
        this.M = null;
        ah6 ah6Var = new ah6(bk2Var.a, bk2Var.b, j);
        xbb xbbVar = bk2Var.r;
        ah6Var.d = xbbVar.c;
        ah6Var.e = xbbVar.d;
        ah6Var.f = j2;
        ah6Var.g = xbbVar.b;
        bh6 bh6Var = new bh6(ah6Var);
        this.n.getClass();
        this.h.o(bh6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
        if (z) {
            return;
        }
        if (B()) {
            this.y.G(false);
            for (v1a v1aVar : this.E) {
                v1aVar.G(false);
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

    @Override // x1a
    public final boolean j() {
        return !B() && this.y.A(this.S);
    }

    @Override // dh6
    public final void l(gh6 gh6Var, long j, long j2) {
        bk2 bk2Var = (bk2) gh6Var;
        this.G = null;
        kd3 kd3Var = this.e;
        id3[] id3VarArr = kd3Var.h;
        if (bk2Var instanceof aw5) {
            int e = kd3Var.i.e(((aw5) bk2Var).d);
            id3 id3Var = id3VarArr[e];
            if (id3Var.d == null) {
                x41 x41Var = id3Var.a;
                x41Var.getClass();
                ck2 a = x41Var.a();
                if (a != null) {
                    vk9 vk9Var = id3Var.b;
                    id3VarArr[e] = new id3(id3Var.e, vk9Var, id3Var.c, id3Var.a, id3Var.f, new jj2(a, vk9Var.c, (byte) 1));
                }
            }
        }
        zo8 zo8Var = kd3Var.g;
        if (zo8Var != null) {
            long j3 = zo8Var.d;
            if (j3 == -9223372036854775807L || bk2Var.n > j3) {
                zo8Var.d = bk2Var.n;
            }
            zo8Var.e.h = true;
        }
        ah6 ah6Var = new ah6(bk2Var.a, bk2Var.b, j);
        xbb xbbVar = bk2Var.r;
        ah6Var.d = xbbVar.c;
        ah6Var.e = xbbVar.d;
        ah6Var.f = j2;
        ah6Var.g = xbbVar.b;
        bh6 bh6Var = new bh6(ah6Var);
        this.n.getClass();
        this.h.q(bh6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
        this.f.c(this);
    }

    @Override // x1a
    public final int o(long j) {
        boolean z = !this.P && C();
        if (B() || z || this.Q) {
            return 0;
        }
        boolean z2 = this.S;
        v1a v1aVar = this.y;
        int x = v1aVar.x(j, z2);
        zh0 zh0Var = this.M;
        if (zh0Var != null) {
            x = Math.min(x, zh0Var.e(0) - v1aVar.v());
        }
        v1aVar.L(x);
        D();
        return x;
    }

    @Override // dh6
    public final void r(gh6 gh6Var, long j, long j2, int i) {
        bk2 bk2Var = (bk2) gh6Var;
        ah6 ah6Var = new ah6(bk2Var.a, bk2Var.b, j);
        if (i != 0) {
            xbb xbbVar = bk2Var.r;
            ah6Var.d = xbbVar.c;
            ah6Var.e = xbbVar.d;
            ah6Var.f = j2;
            ah6Var.g = xbbVar.b;
        }
        this.h.u(new bh6(ah6Var), bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, i);
    }

    @Override // x1a
    public final int t(qq4 qq4Var, nc3 nc3Var, int i) {
        boolean z = !this.P && C();
        if (B() || z || this.Q) {
            return -3;
        }
        zh0 zh0Var = this.M;
        v1a v1aVar = this.y;
        if (zh0Var != null && zh0Var.e(0) <= v1aVar.v()) {
            return -3;
        }
        D();
        return v1aVar.F(qq4Var, nc3Var, i, this.S);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
    
        if (r2 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0468  */
    @Override // iha
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u(ph6 ph6Var) {
        long j;
        List list;
        w41 w41Var;
        long j2;
        boolean z;
        id3[] id3VarArr;
        long j3;
        v37 v37Var;
        w41 w41Var2;
        List list2;
        boolean z2;
        long j4;
        long j5;
        long j6;
        Object hy2Var;
        pb9 pb9Var;
        long j7;
        boolean z3;
        boolean z4;
        bk2 bk2Var;
        boolean z5;
        long j8;
        if (this.S) {
            return false;
        }
        v37 v37Var2 = this.r;
        if (v37Var2.Y() || v37Var2.T()) {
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
            long j9 = ph6Var.a;
            long j10 = j - j9;
            j2 = -9223372036854775807L;
            z = B;
            long T = nmc.T(kd3Var.j.b(kd3Var.k).b) + nmc.T(kd3Var.j.a) + j;
            zo8 zo8Var = kd3Var.g;
            if (zo8Var != null) {
                ap8 ap8Var = zo8Var.e;
                u83 u83Var = ap8Var.f;
                yv9 yv9Var = ap8Var.b;
                if (!u83Var.d) {
                    z3 = false;
                } else if (ap8Var.n) {
                    z3 = true;
                } else {
                    Map.Entry ceilingEntry = ap8Var.e.ceilingEntry(Long.valueOf(u83Var.h));
                    if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= T) {
                        z3 = false;
                    } else {
                        long longValue = ((Long) ceilingEntry.getKey()).longValue();
                        d93 d93Var = (d93) yv9Var.b;
                        long j11 = d93Var.P;
                        if (j11 == -9223372036854775807L || j11 < longValue) {
                            d93Var.P = longValue;
                        }
                        z3 = true;
                    }
                    if (z3 && ap8Var.h) {
                        ap8Var.n = true;
                        ap8Var.h = false;
                        d93 d93Var2 = (d93) yv9Var.b;
                        d93Var2.I.removeCallbacks(d93Var2.x);
                        d93Var2.D();
                    }
                }
            }
            long T2 = nmc.T(nmc.E(kd3Var.f));
            u83 u83Var2 = kd3Var.j;
            long j12 = u83Var2.a;
            long T3 = j12 == -9223372036854775807L ? -9223372036854775807L : T2 - nmc.T(j12 + u83Var2.b(kd3Var.k).b);
            xs6 xs6Var = list3.isEmpty() ? null : (xs6) ds1.p(1, list3);
            int length = kd3Var.i.length();
            ys6[] ys6VarArr = new ys6[length];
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
                yhf yhfVar = ys6.z;
                if (e93Var == null) {
                    ys6VarArr[i] = yhfVar;
                } else {
                    e93Var.getClass();
                    long F = e93Var.F(j15, T2) + j14;
                    long b = id3Var.b(T2);
                    if (xs6Var != null) {
                        j7 = xs6Var.b();
                    } else {
                        e93 e93Var2 = id3Var.d;
                        e93Var2.getClass();
                        j7 = nmc.j(e93Var2.A0(j, j15) + j14, F, b);
                    }
                    long j16 = j7;
                    if (j16 < F) {
                        ys6VarArr[i] = yhfVar;
                    } else {
                        ys6VarArr[i] = new jd3(kd3Var.b(i), j16, b);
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
                long min = Math.min(j19 == -9223372036854775807L ? -9223372036854775807L : T2 - nmc.T(j19 + u83Var3.b(kd3Var.k).b), d) - j9;
                j18 = 0;
                j3 = Math.max(0L, min);
            }
            v37Var = v37Var2;
            w41Var2 = w41Var;
            long j20 = j18;
            kd3Var.i.b(j9, j10, j3, list3, ys6VarArr);
            int d2 = kd3Var.i.d();
            SystemClock.elapsedRealtime();
            id3 b2 = kd3Var.b(d2);
            long j21 = b2.e;
            long j22 = b2.f;
            e93 e93Var3 = b2.d;
            gi0 gi0Var = b2.c;
            x41 x41Var = b2.a;
            vk9 vk9Var = b2.b;
            if (x41Var != null) {
                pb9 pb9Var2 = x41Var.r == null ? vk9Var.e : null;
                if (e93Var3 == null) {
                    list2 = list3;
                    pb9Var = vk9Var.d();
                } else {
                    list2 = list3;
                    pb9Var = null;
                }
                if (pb9Var2 != null || pb9Var != null) {
                    ca3 ca3Var = kd3Var.e;
                    hs4 n = kd3Var.i.n();
                    int o = kd3Var.i.o();
                    Object r = kd3Var.i.r();
                    if (pb9Var2 != null) {
                        pb9 a = pb9Var2.a(pb9Var, gi0Var.a);
                        if (a != null) {
                            pb9Var2 = a;
                        }
                    } else {
                        pb9Var.getClass();
                        pb9Var2 = pb9Var;
                    }
                    w41Var2.c = new aw5(ca3Var, kse.a(vk9Var, gi0Var.a, pb9Var2, 0), n, o, r, b2.a);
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
                                                for (v1a v1aVar : this.E) {
                                                    v1aVar.t = this.J;
                                                }
                                                this.O = this.N;
                                            }
                                            this.N = false;
                                            this.J = j2;
                                        }
                                        zh0Var.y = vj2Var;
                                        v1a[] v1aVarArr = (v1a[]) vj2Var.c;
                                        int[] iArr = new int[v1aVarArr.length];
                                        for (int i2 = 0; i2 < v1aVarArr.length; i2++) {
                                            iArr[i2] = v1aVarArr[i2].z();
                                        }
                                        zh0Var.E = iArr;
                                        this.w.add(zh0Var);
                                    } else if (bk2Var instanceof aw5) {
                                        ((aw5) bk2Var).w = vj2Var;
                                    }
                                    v37Var.s0(bk2Var, this, this.n.v3(bk2Var.c));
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
                if (xs6Var != null) {
                    j5 = xs6Var.b();
                    j4 = b3;
                } else {
                    e93Var3.getClass();
                    j4 = b3;
                    j5 = nmc.j(e93Var3.A0(j, j21) + j22, F2, j4);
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
                                hs4 n2 = kd3Var.i.n();
                                int o2 = kd3Var.i.o();
                                Object r2 = kd3Var.i.r();
                                long e = b2.e(j26);
                                e93Var3.getClass();
                                pb9 V = e93Var3.V(j26 - j22);
                                if (x41Var == null) {
                                    hy2Var = new dwa(ca3Var2, kse.a(vk9Var, gi0Var.a, V, b2.f(j26, j17) ? 0 : 8), n2, o2, r2, e, b2.d(j26), j26, i3, n2);
                                } else {
                                    int i4 = 1;
                                    int i5 = 1;
                                    while (true) {
                                        n2 = n2;
                                        if (i4 >= min2) {
                                            break;
                                        }
                                        e93Var3.getClass();
                                        pb9 a2 = V.a(e93Var3.V((j26 + i4) - j22), gi0Var.a);
                                        if (a2 == null) {
                                            break;
                                        }
                                        i5++;
                                        i4++;
                                        V = a2;
                                    }
                                    long j30 = (j26 + i5) - j6;
                                    long d4 = b2.d(j30);
                                    hy2Var = new hy2(ca3Var2, kse.a(vk9Var, gi0Var.a, V, b2.f(j30, j17) ? 0 : 8), n2, o2, r2, e, d4, j29, (j21 == -9223372036854775807L || j21 > d4) ? -9223372036854775807L : j21, j26, i5, tm7.k(n2.t) ? e : -vk9Var.c, b2.a);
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
        v37Var = v37Var2;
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

    @Override // iha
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

    @Override // iha
    public final void w(long j) {
        boolean z;
        v37 v37Var = this.r;
        if (v37Var.T() || B()) {
            return;
        }
        boolean Y = v37Var.Y();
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
            v37Var.s();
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
            k7f.p(!v37Var.Y());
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
        nmc.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(zh0Var.e(0));
        while (true) {
            v1a[] v1aVarArr = this.E;
            if (i2 >= v1aVarArr.length) {
                return zh0Var;
            }
            v1a v1aVar = v1aVarArr[i2];
            i2++;
            v1aVar.o(zh0Var.e(i2));
        }
    }

    public final zh0 y() {
        return (zh0) o40.h(1, this.w);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0299  */
    @Override // dh6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eh6 z(gh6 gh6Var, long j, long j2, IOException iOException, int i) {
        yhf yhfVar;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        long j3;
        boolean z4;
        eh6 eh6Var;
        boolean a;
        bk2 bk2Var = (bk2) gh6Var;
        xbb xbbVar = bk2Var.r;
        hs4 hs4Var = bk2Var.d;
        long j4 = bk2Var.h;
        long j5 = xbbVar.b;
        boolean z5 = bk2Var instanceof zh0;
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size() - 1;
        boolean z6 = (j5 != 0 && z5 && A(size)) ? false : true;
        ah6 ah6Var = new ah6(bk2Var.a, bk2Var.b, j);
        xbb xbbVar2 = bk2Var.r;
        ah6Var.d = xbbVar2.c;
        ah6Var.e = xbbVar2.d;
        ah6Var.f = j2;
        ah6Var.g = j5;
        bh6 bh6Var = new bh6(ah6Var);
        nmc.i0(j4);
        nmc.i0(bk2Var.n);
        qd qdVar = new qd(iOException, i, (byte) 8);
        kd3 kd3Var = this.e;
        id3[] id3VarArr = kd3Var.h;
        zha zhaVar = kd3Var.b;
        yhf yhfVar2 = this.n;
        if (z6) {
            zo8 zo8Var = kd3Var.g;
            if (zo8Var != null) {
                long j6 = zo8Var.d;
                boolean z7 = j6 != -9223372036854775807L && j6 < j4;
                ap8 ap8Var = zo8Var.e;
                if (ap8Var.f.d) {
                    if (!ap8Var.n) {
                        if (z7) {
                            if (ap8Var.h) {
                                ap8Var.n = true;
                                ap8Var.h = false;
                                d93 d93Var = (d93) ap8Var.b.b;
                                d93Var.I.removeCallbacks(d93Var.x);
                                d93Var.D();
                            }
                        }
                    }
                    z2 = z5;
                    arrayList = arrayList2;
                    yhfVar = yhfVar2;
                    z = z6;
                    z3 = true;
                    z4 = true;
                    if (z4) {
                        if (z) {
                            eh6Var = v37.y;
                            if (z2) {
                                k7f.p(x(size) == bk2Var ? z3 : false);
                                if (arrayList.isEmpty()) {
                                    this.J = this.K;
                                }
                            }
                            if (eh6Var == null) {
                                yhfVar.getClass();
                                long w3 = yhf.w3(qdVar);
                                eh6Var = w3 != -9223372036854775807L ? new eh6(0, w3) : v37.E;
                            }
                            eh6 eh6Var2 = eh6Var;
                            a = eh6Var2.a();
                            this.h.r(bh6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a);
                            if (!a) {
                                this.G = null;
                                yhfVar.getClass();
                                this.f.c(this);
                            }
                            return eh6Var2;
                        }
                        jqd.f("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
                    }
                    eh6Var = null;
                    if (eh6Var == null) {
                    }
                    eh6 eh6Var22 = eh6Var;
                    a = eh6Var22.a();
                    this.h.r(bh6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a);
                    if (!a) {
                    }
                    return eh6Var22;
                }
            }
            if (!kd3Var.j.d && (bk2Var instanceof xs6) && (iOException instanceof wo5) && ((wo5) iOException).c == 404) {
                id3 id3Var = id3VarArr[kd3Var.i.e(bk2Var.d)];
                long c = id3Var.c();
                if (c != -1 && c != 0) {
                    e93 e93Var = id3Var.d;
                    e93Var.getClass();
                    if (((xs6) bk2Var).b() > ((e93Var.P1() + id3Var.f) + c) - 1) {
                        kd3Var.m = true;
                        z2 = z5;
                        arrayList = arrayList2;
                        yhfVar = yhfVar2;
                        z = z6;
                        z3 = true;
                        z4 = true;
                        if (z4) {
                        }
                        eh6Var = null;
                        if (eh6Var == null) {
                        }
                        eh6 eh6Var222 = eh6Var;
                        a = eh6Var222.a();
                        this.h.r(bh6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a);
                        if (!a) {
                        }
                        return eh6Var222;
                    }
                }
            }
            id3 id3Var2 = id3VarArr[kd3Var.i.e(hs4Var)];
            vk9 vk9Var = id3Var2.b;
            gi0 gi0Var = id3Var2.c;
            gi0 b0 = zhaVar.b0(vk9Var.b);
            if (b0 == null || gi0Var.equals(b0)) {
                ca4 ca4Var = kd3Var.i;
                yu5 yu5Var = id3Var2.b.b;
                yhfVar = yhfVar2;
                z = z6;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                z2 = z5;
                int length = ca4Var.length();
                arrayList = arrayList2;
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (ca4Var.a(i3, elapsedRealtime)) {
                        i2++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < yu5Var.size(); i4++) {
                    hashSet.add(Integer.valueOf(((gi0) yu5Var.get(i4)).c));
                }
                int size2 = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList e = zhaVar.e(yu5Var);
                for (int i5 = 0; i5 < e.size(); i5++) {
                    hashSet2.add(Integer.valueOf(((gi0) e.get(i5)).c));
                }
                yg6 yg6Var = new yg6(false, size2, size2 - hashSet2.size(), length, i2);
                if (yg6Var.a(2) || yg6Var.a(1)) {
                    yhfVar.getClass();
                    zg6 u3 = yhf.u3(yg6Var, qdVar);
                    if (u3 != null) {
                        long j7 = u3.b;
                        byte b = u3.a;
                        if (yg6Var.a(b)) {
                            if (b == 2) {
                                ca4 ca4Var2 = kd3Var.i;
                                z4 = ca4Var2.p(ca4Var2.e(hs4Var), j7);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (b == 1) {
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() + j7;
                                    String str = gi0Var.b;
                                    HashMap hashMap = (HashMap) zhaVar.b;
                                    if (hashMap.containsKey(str)) {
                                        Long l = (Long) hashMap.get(str);
                                        String str2 = nmc.a;
                                        j3 = Math.max(elapsedRealtime2, l.longValue());
                                    } else {
                                        j3 = elapsedRealtime2;
                                    }
                                    hashMap.put(str, Long.valueOf(j3));
                                    int i6 = gi0Var.c;
                                    if (i6 != Integer.MIN_VALUE) {
                                        Integer valueOf = Integer.valueOf(i6);
                                        HashMap hashMap2 = (HashMap) zhaVar.c;
                                        if (hashMap2.containsKey(valueOf)) {
                                            Long l2 = (Long) hashMap2.get(valueOf);
                                            String str3 = nmc.a;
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
                            eh6Var = null;
                            if (eh6Var == null) {
                            }
                            eh6 eh6Var2222 = eh6Var;
                            a = eh6Var2222.a();
                            this.h.r(bh6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a);
                            if (!a) {
                            }
                            return eh6Var2222;
                        }
                    }
                }
            }
            z2 = z5;
            arrayList = arrayList2;
            yhfVar = yhfVar2;
            z = z6;
            z3 = true;
            z4 = true;
            if (z4) {
            }
            eh6Var = null;
            if (eh6Var == null) {
            }
            eh6 eh6Var22222 = eh6Var;
            a = eh6Var22222.a();
            this.h.r(bh6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a);
            if (!a) {
            }
            return eh6Var22222;
        }
        z2 = z5;
        arrayList = arrayList2;
        yhfVar = yhfVar2;
        z = z6;
        z3 = true;
        z4 = false;
        if (z4) {
        }
        eh6Var = null;
        if (eh6Var == null) {
        }
        eh6 eh6Var222222 = eh6Var;
        a = eh6Var222222.a();
        this.h.r(bh6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a);
        if (!a) {
        }
        return eh6Var222222;
    }
}
