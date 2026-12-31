// default package

import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class e19 implements px6, y94, wd6, ae6, xw9 {
    public static final Map o0;
    public static final qq4 p0;
    public final f17 H;
    public final bs2 I;
    public final y09 J;
    public final y09 K;
    public final Handler L;
    public ox6 M;
    public ap5 N;
    public a19[] O;
    public yw9[] P;
    public d19[] Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public r7g V;
    public a3a W;
    public long X;
    public boolean Y;
    public byte Z;
    public final Uri a;
    public long a0 = Long.MIN_VALUE;
    public final t73 b;
    public boolean b0;
    public final pt3 c;
    public boolean c0;
    public final rfi d;
    public boolean d0;
    public final yq e;
    public boolean e0;
    public final mt3 f;
    public int f0;
    public final ArrayList g0;
    public final g19 h;
    public boolean h0;
    public long i0;
    public long j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public final oh2 n;
    public boolean n0;
    public final String r;
    public final long s;
    public final qq4 w;
    public final long x;
    public final f17 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        o0 = DesugarCollections.unmodifiableMap(hashMap);
        pq4 pq4Var = new pq4();
        pq4Var.a = "icy";
        pq4Var.s = rj7.n("application/x-icy");
        p0 = new qq4(pq4Var);
    }

    public e19(Uri uri, t73 t73Var, f17 f17Var, pt3 pt3Var, mt3 mt3Var, rfi rfiVar, yq yqVar, g19 g19Var, oh2 oh2Var, String str, int i, qq4 qq4Var, long j, ee9 ee9Var) {
        this.a = uri;
        this.b = t73Var;
        this.c = pt3Var;
        this.f = mt3Var;
        this.d = rfiVar;
        this.e = yqVar;
        this.h = g19Var;
        this.n = oh2Var;
        this.r = str;
        this.s = i;
        this.w = qq4Var;
        this.y = ee9Var != null ? new f17((Object) ee9Var, (byte) 5) : new f17("ProgressiveMediaPeriod");
        this.H = f17Var;
        this.x = j;
        this.I = new bs2();
        this.J = new y09(this, (byte) 1);
        this.K = new y09(this, (byte) 2);
        this.L = pjf.r(null);
        this.Q = new d19[0];
        this.P = new yw9[0];
        this.O = new a19[0];
        this.g0 = new ArrayList();
        this.j0 = -9223372036854775807L;
        this.Z = (byte) 1;
    }

    @Override // wd6
    public final void A(zd6 zd6Var, long j, long j2) {
        b19 b19Var = (b19) zd6Var;
        if (this.X == -9223372036854775807L && this.W != null) {
            long n = n(true);
            long j3 = n == Long.MIN_VALUE ? 0L : n + 10000;
            this.X = j3;
            this.h.v(j3, this.W, this.Y);
        }
        w4b w4bVar = b19Var.c;
        td6 td6Var = new td6(b19Var.a, b19Var.w, j);
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        this.d.getClass();
        this.e.s(ud6Var, 1, -1, null, 0, null, b19Var.s, this.X);
        this.m0 = true;
        ox6 ox6Var = this.M;
        ox6Var.getClass();
        ox6Var.r(this);
    }

    public final void B(a3a a3aVar) {
        this.W = this.N == null ? a3aVar : new ke0(-9223372036854775807L);
        this.X = a3aVar.h();
        boolean z = !this.h0 && a3aVar.h() == -9223372036854775807L;
        this.Y = z;
        this.Z = z ? (byte) 7 : (byte) 1;
        if (this.S) {
            this.h.v(this.X, a3aVar, z);
        } else {
            r();
        }
    }

    public final void C() {
        b19 b19Var = new b19(this, this.a, this.b, this.H, this, this.I);
        if (this.S) {
            a7i.q(p());
            long j = this.a0;
            if (j == Long.MIN_VALUE) {
                j = this.X;
            }
            if (j != -9223372036854775807L && this.j0 > j) {
                this.m0 = true;
                this.j0 = -9223372036854775807L;
                return;
            }
            a3a a3aVar = this.W;
            a3aVar.getClass();
            long j2 = a3aVar.f(this.j0).a.b;
            long j3 = this.j0;
            b19Var.h.a = j2;
            b19Var.s = j3;
            b19Var.r = true;
            b19Var.y = false;
            for (yw9 yw9Var : this.P) {
                yw9Var.t = this.j0;
            }
            this.j0 = -9223372036854775807L;
        }
        this.l0 = j();
        this.y.w0(b19Var, this, this.d.e(this.Z));
    }

    public final boolean D() {
        return this.c0 || p();
    }

    @Override // y94
    public final m8f D1(int i, int i2) {
        return z(new d19(i, false));
    }

    @Override // y94
    public final void O0() {
        this.R = true;
        this.L.post(this.J);
    }

    @Override // wd6
    public final void Q(zd6 zd6Var, long j, long j2, int i) {
        b19 b19Var = (b19) zd6Var;
        w4b w4bVar = b19Var.c;
        td6 td6Var = new td6(b19Var.a, b19Var.w, j);
        if (i != 0) {
            td6Var.d = w4bVar.c;
            td6Var.e = w4bVar.d;
            td6Var.f = j2;
            td6Var.g = w4bVar.b;
        }
        this.e.w(new ud6(td6Var), 1, -1, null, 0, null, b19Var.s, this.X, i);
    }

    @Override // y94
    public final void S1(a3a a3aVar) {
        this.L.post(new as8(this, a3aVar, (byte) 27));
    }

    @Override // xw9
    public final void a() {
        this.L.post(this.J);
    }

    @Override // px6
    public final long b(long j) {
        this.a0 = j;
        for (yw9 yw9Var : this.P) {
            yw9Var.K(j);
        }
        return j;
    }

    public final void c() {
        a7i.q(this.S);
        this.V.getClass();
        this.W.getClass();
    }

    @Override // bca
    public final boolean d() {
        boolean z;
        if (this.m0 || !this.y.R()) {
            return false;
        }
        bs2 bs2Var = this.I;
        synchronized (bs2Var) {
            z = bs2Var.b;
        }
        return z;
    }

    @Override // ae6
    public final void e() {
        for (yw9 yw9Var : this.P) {
            yw9Var.G(true);
            jt3 jt3Var = yw9Var.h;
            if (jt3Var != null) {
                jt3Var.c(yw9Var.e);
                yw9Var.h = null;
                yw9Var.g = null;
            }
        }
        f17 f17Var = this.H;
        w94 w94Var = (w94) f17Var.c;
        if (w94Var != null) {
            w94Var.release();
            f17Var.c = null;
        }
        f17Var.d = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r6v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.lang.Object, t67] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // px6
    public final long f(r84[] r84VarArr, boolean[] zArr, ax9[] ax9VarArr, boolean[] zArr2, long j) {
        int i;
        ?? r9;
        ArrayList arrayList;
        boolean[] zArr3;
        j8f j8fVar;
        r84 r84Var;
        r84[] r84VarArr2 = r84VarArr;
        long j2 = j;
        c();
        r7g r7gVar = this.V;
        j8f j8fVar2 = (j8f) r7gVar.a;
        boolean[] zArr4 = (boolean[]) r7gVar.c;
        int i2 = this.f0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = 1;
            if (i4 >= r84VarArr2.length) {
                r9 = false;
                break;
            }
            r84 r84Var2 = r84VarArr2[i4];
            if (r84Var2 != null && Objects.equals(j8fVar2.a(j8fVar2.b(r84Var2.c())).d[0].t, "application/x-itut-t35")) {
                r9 = true;
                break;
            }
            i4++;
        }
        int i5 = 0;
        while (true) {
            int length = r84VarArr2.length;
            arrayList = this.g0;
            if (i5 >= length) {
                break;
            }
            ax9 ax9Var = ax9VarArr[i5];
            if (ax9Var != null && (r84VarArr2[i5] == null || !zArr[i5] || (r9 != false && (ax9Var instanceof t67)))) {
                if (ax9Var instanceof t67) {
                    t67 t67Var = (t67) ax9Var;
                    arrayList.remove(t67Var);
                    int i6 = t67Var.a.a;
                    a7i.q(zArr4[i6]);
                    this.f0--;
                    zArr4[i6] = false;
                    int i7 = t67Var.b.a;
                    a7i.q(zArr4[i7]);
                    this.f0--;
                    zArr4[i7] = false;
                } else {
                    int i8 = ((c19) ax9Var).a;
                    a7i.q(zArr4[i8]);
                    this.f0--;
                    zArr4[i8] = false;
                }
                ax9VarArr[i5] = null;
            }
            i5++;
        }
        boolean z = !this.b0 ? j2 == 0 || this.U : i2 != 0;
        int i9 = 0;
        boolean z2 = false;
        while (i9 < r84VarArr2.length) {
            if (ax9VarArr[i9] != null || (r84Var = r84VarArr2[i9]) == null) {
                zArr3 = zArr4;
                j8fVar = j8fVar2;
            } else {
                a7i.q(r84Var.length() == i ? i : i3);
                a7i.q(r84Var.j(i3) == 0 ? i : i3);
                int b = j8fVar2.b(r84Var.c());
                a7i.q(!zArr4[b]);
                boolean z3 = i;
                this.f0++;
                zArr4[b] = z3;
                z2 |= r84Var.n().z;
                int i10 = i3;
                c19 c19Var = new c19(this, b, r84Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && r9 == false && rj7.m(r84Var.n().t)) {
                    int i11 = i10;
                    while (i11 < j8fVar2.a) {
                        if (zk2.f(j8fVar2.a(i11).d[i10])) {
                            a7i.q(!zArr4[i11]);
                            this.f0++;
                            zArr4[i11] = z3;
                            zArr3 = zArr4;
                            j8fVar = j8fVar2;
                            ?? t67Var2 = new t67(c19Var, new c19(this, i11, i10), r84Var.n());
                            arrayList.add(t67Var2);
                            c19Var = t67Var2;
                            break;
                        }
                        i11++;
                        i10 = 0;
                    }
                }
                zArr3 = zArr4;
                j8fVar = j8fVar2;
                ax9VarArr[i9] = c19Var;
                zArr2[i9] = z3;
                if (!z) {
                    yw9 yw9Var = this.P[b];
                    z = (yw9Var.v() == 0 || yw9Var.J(j2, z3)) ? false : true;
                }
            }
            i9++;
            r84VarArr2 = r84VarArr;
            zArr4 = zArr3;
            j8fVar2 = j8fVar;
            i3 = 0;
            i = 1;
        }
        if (this.d0 || !this.b0) {
            this.d0 = z2;
        }
        if (this.f0 == 0) {
            this.k0 = false;
            this.c0 = false;
            this.d0 = false;
            f17 f17Var = this.y;
            if (f17Var.R()) {
                for (yw9 yw9Var2 : this.P) {
                    yw9Var2.l();
                }
                f17Var.o();
            } else {
                boolean z4 = false;
                this.m0 = false;
                yw9[] yw9VarArr = this.P;
                int length2 = yw9VarArr.length;
                int i12 = 0;
                while (i12 < length2) {
                    yw9VarArr[i12].G(z4);
                    i12++;
                    z4 = false;
                }
            }
        } else if (z) {
            j2 = l(j2);
            for (int i13 = 0; i13 < ax9VarArr.length; i13++) {
                ax9 ax9Var2 = ax9VarArr[i13];
                if (ax9Var2 != null) {
                    zArr2[i13] = true;
                    if (ax9Var2 instanceof t67) {
                        t67 t67Var3 = (t67) ax9Var2;
                        t67Var3.e.clear();
                        t67Var3.h = null;
                        t67Var3.n = -9223372036854775807L;
                        t67Var3.r = false;
                        t67Var3.s = false;
                        t67Var3.d.clear();
                    }
                }
            }
        }
        this.b0 = true;
        return j2;
    }

    @Override // px6
    public final void g() {
        this.e0 = true;
    }

    @Override // wd6
    public final xd6 g0(zd6 zd6Var, long j, long j2, IOException iOException, int i) {
        long min;
        xd6 xd6Var;
        a3a a3aVar;
        b19 b19Var = (b19) zd6Var;
        w4b w4bVar = b19Var.c;
        td6 td6Var = new td6(b19Var.a, b19Var.w, j);
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        String str = pjf.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof k48) || (th instanceof FileNotFoundException) || (th instanceof vl5) || (th instanceof be6) || ((th instanceof w73) && ((w73) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            xd6Var = f17.H;
        } else {
            int j3 = j();
            int i2 = j3 > this.l0 ? 1 : 0;
            if (this.h0 || !((a3aVar = this.W) == null || a3aVar.h() == -9223372036854775807L)) {
                this.l0 = j3;
            } else if (!this.S || D()) {
                this.c0 = this.S;
                this.i0 = 0L;
                this.l0 = 0;
                for (yw9 yw9Var : this.P) {
                    yw9Var.G(false);
                }
                b19Var.h.a = 0L;
                b19Var.s = 0L;
                b19Var.r = true;
                b19Var.y = false;
            } else {
                this.k0 = true;
                xd6Var = f17.y;
            }
            xd6Var = new xd6(i2, min);
        }
        this.e.t(ud6Var, 1, -1, null, 0, null, b19Var.s, this.X, iOException, !xd6Var.a());
        return xd6Var;
    }

    @Override // bca
    public final long h() {
        return v();
    }

    @Override // px6
    public final long i(long j, b3a b3aVar) {
        c();
        if (!this.W.d()) {
            return 0L;
        }
        z2a f = this.W.f(j);
        return b3aVar.a(j, f.a.a, f.b.a);
    }

    public final int j() {
        int i = 0;
        for (yw9 yw9Var : this.P) {
            i += yw9Var.z();
        }
        return i;
    }

    @Override // px6
    public final void k() {
        int e = this.d.e(this.Z);
        f17 f17Var = this.y;
        IOException iOException = (IOException) f17Var.d;
        if (iOException != null) {
            throw iOException;
        }
        yd6 yd6Var = (yd6) f17Var.c;
        if (yd6Var != null) {
            if (e == Integer.MIN_VALUE) {
                e = yd6Var.a;
            }
            IOException iOException2 = yd6Var.e;
            if (iOException2 != null && yd6Var.f > e) {
                throw iOException2;
            }
        }
        if (this.m0 && !this.S) {
            throw k48.a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // px6
    public final long l(long j) {
        int i;
        ArrayList arrayList = this.g0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            t67 t67Var = (t67) obj;
            t67Var.e.clear();
            t67Var.h = null;
            t67Var.n = -9223372036854775807L;
            t67Var.r = false;
            t67Var.s = false;
            t67Var.d.clear();
        }
        c();
        boolean[] zArr = (boolean[]) this.V.b;
        if (!this.W.d()) {
            j = 0;
        }
        this.c0 = false;
        boolean z = this.i0 == j;
        this.i0 = j;
        if (p()) {
            this.j0 = j;
            return j;
        }
        byte b = this.Z;
        f17 f17Var = this.y;
        if (b != 7 && (this.m0 || f17Var.R())) {
            int length = this.P.length;
            for (int i3 = 0; i3 < length; i3++) {
                yw9 yw9Var = this.P[i3];
                if (!this.O[i3].d.get()) {
                    if (this.U) {
                        yw9Var.I(yw9Var.q);
                    } else {
                        long r = yw9Var.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = yw9Var.q) == 0 && z) {
                            yw9Var.I(i);
                        } else if (yw9Var.J(j, this.m0)) {
                            continue;
                        } else if (!zArr[i3] && this.T) {
                        }
                    }
                }
            }
            return j;
        }
        this.k0 = false;
        this.j0 = j;
        this.m0 = false;
        this.d0 = false;
        if (f17Var.R()) {
            for (yw9 yw9Var2 : this.P) {
                yw9Var2.l();
            }
            f17Var.o();
            return j;
        }
        f17Var.d = null;
        for (yw9 yw9Var3 : this.P) {
            yw9Var3.G(false);
        }
        return j;
    }

    @Override // px6
    public final void m(long j) {
        if (this.U) {
            return;
        }
        c();
        if (p()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.V.c;
        int length = this.P.length;
        for (int i = 0; i < length; i++) {
            this.P[i].k(j, zArr[i]);
        }
    }

    public final long n(boolean z) {
        int i;
        long j = Long.MIN_VALUE;
        while (i < this.P.length) {
            if (!z) {
                r7g r7gVar = this.V;
                r7gVar.getClass();
                i = ((boolean[]) r7gVar.c)[i] ? 0 : i + 1;
            }
            j = Math.max(j, this.P[i].s());
        }
        return j;
    }

    @Override // px6
    public final long o() {
        if (!this.e0 && this.d0) {
            this.d0 = false;
            return this.i0;
        }
        if (!this.c0) {
            return -9223372036854775807L;
        }
        if (!this.m0 && j() <= this.l0) {
            return -9223372036854775807L;
        }
        this.c0 = false;
        return this.i0;
    }

    public final boolean p() {
        return this.j0 != -9223372036854775807L;
    }

    @Override // px6
    public final void q(ox6 ox6Var, long j) {
        this.M = ox6Var;
        qq4 qq4Var = this.w;
        if (qq4Var == null) {
            this.I.e();
            C();
        } else {
            D1(0, 3).g(qq4Var);
            B(new ts5(-9223372036854775807L, new long[]{0}, new long[]{0}));
            O0();
            this.j0 = j;
        }
    }

    public final void r() {
        long j;
        if (this.n0 || this.S || !this.R || this.W == null) {
            return;
        }
        for (yw9 yw9Var : this.P) {
            if (yw9Var.y() == null) {
                return;
            }
        }
        this.I.d();
        int length = this.P.length;
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            char c = 1;
            if (i2 >= length) {
                break;
            }
            qq4 y = this.P[i2].y();
            y.getClass();
            int h = rj7.h(y.t);
            char c2 = h != 1 ? h != 2 ? h != 3 ? h != 4 ? (char) 0 : (char) 2 : (char) 1 : (char) 4 : (char) 3;
            if (i == 1) {
                c = 3;
            } else if (i == 2) {
                c = 4;
            } else if (i != 3) {
                c = i != 4 ? (char) 0 : (char) 2;
            }
            if (c2 > c) {
                i3 = i2;
                i = h;
            }
            i2++;
        }
        i8f[] i8fVarArr = new i8f[length];
        boolean[] zArr = new boolean[length];
        int i4 = 0;
        while (true) {
            j = this.x;
            if (i4 >= length) {
                break;
            }
            qq4 y2 = this.P[i4].y();
            y2.getClass();
            String str = y2.t;
            boolean i5 = rj7.i(str);
            boolean z = i5 || rj7.m(str);
            zArr[i4] = z;
            this.T |= z;
            this.U = j != -9223372036854775807L && length == 1 && rj7.k(str);
            ap5 ap5Var = this.N;
            if (ap5Var != null) {
                int i6 = ap5Var.a;
                if (i5 || this.Q[i4].b) {
                    ij7 ij7Var = y2.m;
                    ij7 ij7Var2 = ij7Var == null ? new ij7(ap5Var) : ij7Var.a(ap5Var);
                    pq4 a = y2.a();
                    a.l = ij7Var2;
                    y2 = new qq4(a);
                }
                if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                    pq4 a2 = y2.a();
                    a2.i = i6;
                    y2 = new qq4(a2);
                }
            }
            int z2 = this.c.z(y2);
            pq4 a3 = y2.a();
            a3.W = z2;
            qq4 qq4Var = new qq4(a3);
            if (i4 != i3) {
                pq4 a4 = qq4Var.a();
                a4.m = Integer.toString(i3);
                qq4Var = new qq4(a4);
            }
            i8fVarArr[i4] = new i8f(Integer.toString(i4), qq4Var);
            this.P[i4].K(this.a0);
            i4++;
        }
        j8f j8fVar = new j8f(i8fVarArr);
        r7g r7gVar = new r7g();
        r7gVar.a = j8fVar;
        r7gVar.b = zArr;
        int i7 = j8fVar.a;
        r7gVar.c = new boolean[i7];
        r7gVar.d = new boolean[i7];
        this.V = r7gVar;
        if (this.U && this.X == -9223372036854775807L) {
            this.X = j;
            this.W = new z09(this, this.W);
        }
        this.h.v(this.X, this.W, this.Y);
        this.S = true;
        ox6 ox6Var = this.M;
        ox6Var.getClass();
        ox6Var.p(this);
    }

    @Override // px6
    public final j8f s() {
        c();
        return (j8f) this.V.a;
    }

    @Override // wd6
    public final void t(zd6 zd6Var, long j, long j2, boolean z) {
        b19 b19Var = (b19) zd6Var;
        w4b w4bVar = b19Var.c;
        td6 td6Var = new td6(b19Var.a, b19Var.w, j);
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        this.d.getClass();
        this.e.q(ud6Var, 1, -1, null, 0, null, b19Var.s, this.X);
        if (z) {
            return;
        }
        for (yw9 yw9Var : this.P) {
            yw9Var.G(false);
        }
        if (this.f0 > 0) {
            ox6 ox6Var = this.M;
            ox6Var.getClass();
            ox6Var.r(this);
        }
    }

    @Override // bca
    public final boolean u(ie6 ie6Var) {
        if (this.m0) {
            return false;
        }
        f17 f17Var = this.y;
        if (f17Var.O() || this.k0) {
            return false;
        }
        if ((this.S || this.w != null) && this.f0 == 0) {
            return false;
        }
        boolean e = this.I.e();
        if (f17Var.R()) {
            return e;
        }
        C();
        return true;
    }

    @Override // bca
    public final long v() {
        long j;
        boolean z;
        c();
        if (this.m0 || this.f0 == 0) {
            return Long.MIN_VALUE;
        }
        if (p()) {
            return this.j0;
        }
        if (this.T) {
            int length = this.P.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                r7g r7gVar = this.V;
                if (((boolean[]) r7gVar.b)[i] && ((boolean[]) r7gVar.c)[i]) {
                    yw9 yw9Var = this.P[i];
                    synchronized (yw9Var) {
                        z = yw9Var.z;
                    }
                    if (!z) {
                        j = Math.min(j, this.P[i].s());
                    }
                }
            }
        } else {
            j = Long.MAX_VALUE;
        }
        if (j == Long.MAX_VALUE) {
            j = n(false);
        }
        return j == Long.MIN_VALUE ? this.i0 : j;
    }

    @Override // bca
    public final void w(long j) {
        boolean z;
        if (this.f0 <= 0 || p()) {
            return;
        }
        boolean z2 = false;
        if (this.a0 != Long.MIN_VALUE) {
            c();
            boolean z3 = true;
            int i = 0;
            while (true) {
                yw9[] yw9VarArr = this.P;
                if (i >= yw9VarArr.length) {
                    break;
                }
                r7g r7gVar = this.V;
                if (((boolean[]) r7gVar.c)[i] && (((boolean[]) r7gVar.b)[i] || !this.T)) {
                    yw9 yw9Var = yw9VarArr[i];
                    synchronized (yw9Var) {
                        z = yw9Var.x != -1;
                    }
                    z3 &= z;
                }
                i++;
            }
            z2 = z3;
        }
        if (z2) {
            this.m0 = true;
        }
    }

    public final void x(int i) {
        c();
        r7g r7gVar = this.V;
        boolean[] zArr = (boolean[]) r7gVar.d;
        if (zArr[i]) {
            return;
        }
        qq4 qq4Var = ((j8f) r7gVar.a).a(i).d[0];
        this.e.j(rj7.h(qq4Var.t), qq4Var, 0, null, this.i0);
        zArr[i] = true;
    }

    public final void y(int i) {
        c();
        if (this.k0) {
            if ((!this.T || ((boolean[]) this.V.b)[i]) && !this.P[i].A(false)) {
                this.j0 = 0L;
                this.k0 = false;
                this.c0 = true;
                this.i0 = 0L;
                this.l0 = 0;
                for (yw9 yw9Var : this.P) {
                    yw9Var.G(false);
                }
                ox6 ox6Var = this.M;
                ox6Var.getClass();
                ox6Var.r(this);
            }
        }
    }

    public final m8f z(d19 d19Var) {
        int length = this.P.length;
        for (int i = 0; i < length; i++) {
            if (d19Var.equals(this.Q[i])) {
                return this.P[i];
            }
        }
        if (this.R) {
            log.g("ProgressiveMediaPeriod", "Extractor added new track (id=" + d19Var.a + ") after finishing tracks.");
            return new pq3();
        }
        yw9 yw9Var = new yw9(this.n, this.c, this.f);
        a19 a19Var = new a19(yw9Var);
        yw9Var.f = this;
        int i2 = length + 1;
        d19[] d19VarArr = (d19[]) Arrays.copyOf(this.Q, i2);
        d19VarArr[length] = d19Var;
        String str = pjf.a;
        this.Q = d19VarArr;
        yw9[] yw9VarArr = (yw9[]) Arrays.copyOf(this.P, i2);
        yw9VarArr[length] = yw9Var;
        this.P = yw9VarArr;
        a19[] a19VarArr = (a19[]) Arrays.copyOf(this.O, i2);
        a19VarArr[length] = a19Var;
        this.O = a19VarArr;
        return a19Var;
    }
}
