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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class l19 implements tx6, ga4, ke6, oe6, gy9 {
    public static final Map l0;
    public static final cr4 m0;
    public final n17 E;
    public final jt2 F;
    public final f19 G;
    public final f19 H;
    public final Handler I;
    public sx6 J;
    public lp5 K;
    public h19[] L;
    public hy9[] M;
    public k19[] N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public gea S;
    public j4a T;
    public long U;
    public boolean V;
    public byte W;
    public final long X = Long.MIN_VALUE;
    public boolean Y;
    public boolean Z;
    public final Uri a;
    public boolean a0;
    public final g93 b;
    public boolean b0;
    public final qt3 c;
    public int c0;
    public final qdf d;
    public final ArrayList d0;
    public final wp e;
    public boolean e0;
    public final nt3 f;
    public long f0;
    public long g0;
    public final n19 h;
    public boolean h0;
    public int i0;
    public boolean j0;
    public boolean k0;
    public final n17 n;
    public final String r;
    public final long s;
    public final cr4 w;
    public final long x;
    public final n17 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        l0 = DesugarCollections.unmodifiableMap(hashMap);
        br4 br4Var = new br4();
        br4Var.a = "icy";
        br4Var.s = ik7.n("application/x-icy");
        m0 = new cr4(br4Var);
    }

    public l19(Uri uri, g93 g93Var, n17 n17Var, qt3 qt3Var, nt3 nt3Var, qdf qdfVar, wp wpVar, n19 n19Var, n17 n17Var2, String str, int i, cr4 cr4Var, long j, af9 af9Var) {
        this.a = uri;
        this.b = g93Var;
        this.c = qt3Var;
        this.f = nt3Var;
        this.d = qdfVar;
        this.e = wpVar;
        this.h = n19Var;
        this.n = n17Var2;
        this.r = str;
        this.s = i;
        this.w = cr4Var;
        this.y = af9Var != null ? new n17((Object) af9Var, (byte) 5) : new n17("ProgressiveMediaPeriod");
        this.E = n17Var;
        this.x = j;
        this.F = new jt2();
        this.G = new f19(this, (byte) 1);
        this.H = new f19(this, (byte) 2);
        this.I = gic.q(null);
        this.N = new k19[0];
        this.M = new hy9[0];
        this.L = new h19[0];
        this.d0 = new ArrayList();
        this.g0 = -9223372036854775807L;
        this.W = (byte) 1;
    }

    public final void A() {
        i19 i19Var = new i19(this, this.a, this.b, this.E, this, this.F);
        if (this.P) {
            v2f.p(p());
            long j = this.X;
            if (j == Long.MIN_VALUE) {
                j = this.U;
            }
            if (j != -9223372036854775807L && this.g0 > j) {
                this.j0 = true;
                this.g0 = -9223372036854775807L;
                return;
            }
            j4a j4aVar = this.T;
            j4aVar.getClass();
            long j2 = j4aVar.e(this.g0).a.b;
            long j3 = this.g0;
            i19Var.h.a = j2;
            i19Var.s = j3;
            i19Var.r = true;
            i19Var.y = false;
            for (hy9 hy9Var : this.M) {
                hy9Var.t = this.g0;
            }
            this.g0 = -9223372036854775807L;
        }
        this.i0 = i();
        this.y.y0(i19Var, this, this.d.v3(this.W));
    }

    @Override // ga4
    public final void B() {
        this.O = true;
        this.I.post(this.G);
    }

    public final boolean C() {
        return this.Z || p();
    }

    @Override // ke6
    public final void R0(ne6 ne6Var, long j, long j2, int i) {
        i19 i19Var = (i19) ne6Var;
        t7b t7bVar = i19Var.c;
        he6 he6Var = new he6(i19Var.a, i19Var.w, j);
        if (i != 0) {
            he6Var.d = t7bVar.c;
            he6Var.e = t7bVar.d;
            he6Var.f = j2;
            he6Var.g = t7bVar.b;
        }
        this.e.v(new ie6(he6Var), 1, -1, null, 0, null, i19Var.s, this.U, i);
    }

    @Override // gy9
    public final void a() {
        this.I.post(this.G);
    }

    @Override // oe6
    public final void b() {
        for (hy9 hy9Var : this.M) {
            hy9Var.G(true);
            kt3 kt3Var = hy9Var.h;
            if (kt3Var != null) {
                kt3Var.c(hy9Var.e);
                hy9Var.h = null;
                hy9Var.g = null;
            }
        }
        n17 n17Var = this.E;
        ea4 ea4Var = (ea4) n17Var.c;
        if (ea4Var != null) {
            ea4Var.release();
            n17Var.c = null;
        }
        n17Var.d = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r6v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v18, types: [g77, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // tx6
    public final long c(f94[] f94VarArr, boolean[] zArr, jy9[] jy9VarArr, boolean[] zArr2, long j) {
        int i;
        ?? r9;
        ArrayList arrayList;
        boolean[] zArr3;
        r7c r7cVar;
        f94 f94Var;
        f94[] f94VarArr2 = f94VarArr;
        long j2 = j;
        g();
        gea geaVar = this.S;
        r7c r7cVar2 = (r7c) geaVar.a;
        boolean[] zArr4 = (boolean[]) geaVar.c;
        int i2 = this.c0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = 1;
            if (i4 >= f94VarArr2.length) {
                r9 = false;
                break;
            }
            f94 f94Var2 = f94VarArr2[i4];
            if (f94Var2 != null && Objects.equals(r7cVar2.a(r7cVar2.b(f94Var2.c())).d[0].t, "application/x-itut-t35")) {
                r9 = true;
                break;
            }
            i4++;
        }
        int i5 = 0;
        while (true) {
            int length = f94VarArr2.length;
            arrayList = this.d0;
            if (i5 >= length) {
                break;
            }
            jy9 jy9Var = jy9VarArr[i5];
            if (jy9Var != null && (f94VarArr2[i5] == null || !zArr[i5] || (r9 != false && (jy9Var instanceof g77)))) {
                if (jy9Var instanceof g77) {
                    g77 g77Var = (g77) jy9Var;
                    arrayList.remove(g77Var);
                    int i6 = g77Var.a.a;
                    v2f.p(zArr4[i6]);
                    this.c0--;
                    zArr4[i6] = false;
                    int i7 = g77Var.b.a;
                    v2f.p(zArr4[i7]);
                    this.c0--;
                    zArr4[i7] = false;
                } else {
                    int i8 = ((j19) jy9Var).a;
                    v2f.p(zArr4[i8]);
                    this.c0--;
                    zArr4[i8] = false;
                }
                jy9VarArr[i5] = null;
            }
            i5++;
        }
        boolean z = !this.Y ? j2 == 0 || this.R : i2 != 0;
        int i9 = 0;
        boolean z2 = false;
        while (i9 < f94VarArr2.length) {
            if (jy9VarArr[i9] != null || (f94Var = f94VarArr2[i9]) == null) {
                zArr3 = zArr4;
                r7cVar = r7cVar2;
            } else {
                v2f.p(f94Var.length() == i ? i : i3);
                v2f.p(f94Var.j(i3) == 0 ? i : i3);
                int b = r7cVar2.b(f94Var.c());
                v2f.p(!zArr4[b]);
                boolean z3 = i;
                this.c0++;
                zArr4[b] = z3;
                z2 |= f94Var.n().z;
                int i10 = i3;
                j19 j19Var = new j19(this, b, f94Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && r9 == false && ik7.m(f94Var.n().t)) {
                    int i11 = i10;
                    while (i11 < r7cVar2.a) {
                        if (im2.e(r7cVar2.a(i11).d[i10])) {
                            v2f.p(!zArr4[i11]);
                            this.c0++;
                            zArr4[i11] = z3;
                            zArr3 = zArr4;
                            r7cVar = r7cVar2;
                            ?? g77Var2 = new g77(j19Var, new j19(this, i11, i10), f94Var.n());
                            arrayList.add(g77Var2);
                            j19Var = g77Var2;
                            break;
                        }
                        i11++;
                        i10 = 0;
                    }
                }
                zArr3 = zArr4;
                r7cVar = r7cVar2;
                jy9VarArr[i9] = j19Var;
                zArr2[i9] = z3;
                if (!z) {
                    hy9 hy9Var = this.M[b];
                    z = (hy9Var.v() == 0 || hy9Var.J(j2, z3)) ? false : true;
                }
            }
            i9++;
            f94VarArr2 = f94VarArr;
            zArr4 = zArr3;
            r7cVar2 = r7cVar;
            i3 = 0;
            i = 1;
        }
        if (this.a0 || !this.Y) {
            this.a0 = z2;
        }
        if (this.c0 == 0) {
            this.h0 = false;
            this.Z = false;
            this.a0 = false;
            n17 n17Var = this.y;
            if (n17Var.Z()) {
                for (hy9 hy9Var2 : this.M) {
                    hy9Var2.l();
                }
                n17Var.w();
            } else {
                boolean z4 = false;
                this.j0 = false;
                hy9[] hy9VarArr = this.M;
                int length2 = hy9VarArr.length;
                int i12 = 0;
                while (i12 < length2) {
                    hy9VarArr[i12].G(z4);
                    i12++;
                    z4 = false;
                }
            }
        } else if (z) {
            j2 = k(j2);
            for (int i13 = 0; i13 < jy9VarArr.length; i13++) {
                jy9 jy9Var2 = jy9VarArr[i13];
                if (jy9Var2 != null) {
                    zArr2[i13] = true;
                    if (jy9Var2 instanceof g77) {
                        g77 g77Var3 = (g77) jy9Var2;
                        g77Var3.e.clear();
                        g77Var3.h = null;
                        g77Var3.n = -9223372036854775807L;
                        g77Var3.r = false;
                        g77Var3.s = false;
                        g77Var3.d.clear();
                    }
                }
            }
        }
        this.Y = true;
        return j2;
    }

    @Override // ke6
    public final le6 c2(ne6 ne6Var, long j, long j2, IOException iOException, int i) {
        long min;
        le6 le6Var;
        j4a j4aVar;
        i19 i19Var = (i19) ne6Var;
        t7b t7bVar = i19Var.c;
        he6 he6Var = new he6(i19Var.a, i19Var.w, j);
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = t7bVar.b;
        ie6 ie6Var = new ie6(he6Var);
        String str = gic.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof f38) || (th instanceof FileNotFoundException) || (th instanceof em5) || (th instanceof pe6) || ((th instanceof j93) && ((j93) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            le6Var = n17.E;
        } else {
            int i2 = i();
            int i3 = i2 > this.i0 ? 1 : 0;
            if (this.e0 || !((j4aVar = this.T) == null || j4aVar.h() == -9223372036854775807L)) {
                this.i0 = i2;
            } else if (!this.P || C()) {
                this.Z = this.P;
                this.f0 = 0L;
                this.i0 = 0;
                for (hy9 hy9Var : this.M) {
                    hy9Var.G(false);
                }
                i19Var.h.a = 0L;
                i19Var.s = 0L;
                i19Var.r = true;
                i19Var.y = false;
            } else {
                this.h0 = true;
                le6Var = n17.y;
            }
            le6Var = new le6(i3, min);
        }
        this.e.r(ie6Var, 1, -1, null, 0, null, i19Var.s, this.U, iOException, !le6Var.a());
        return le6Var;
    }

    @Override // tx6
    public final void d() {
        this.b0 = true;
    }

    @Override // uda
    public final long e() {
        return s();
    }

    @Override // ga4
    public final u7c e0(int i, int i2) {
        return y(new k19(i, false));
    }

    @Override // uda
    public final boolean f() {
        boolean z;
        if (this.j0 || !this.y.Z()) {
            return false;
        }
        jt2 jt2Var = this.F;
        synchronized (jt2Var) {
            z = jt2Var.b;
        }
        return z;
    }

    @Override // ke6
    public final void f0(ne6 ne6Var, long j, long j2) {
        i19 i19Var = (i19) ne6Var;
        if (this.U == -9223372036854775807L && this.T != null) {
            long m = m(true);
            long j3 = m == Long.MIN_VALUE ? 0L : m + 10000;
            this.U = j3;
            this.h.v(j3, this.T, this.V);
        }
        t7b t7bVar = i19Var.c;
        he6 he6Var = new he6(i19Var.a, i19Var.w, j);
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = t7bVar.b;
        ie6 ie6Var = new ie6(he6Var);
        this.d.getClass();
        this.e.q(ie6Var, 1, -1, null, 0, null, i19Var.s, this.U);
        this.j0 = true;
        sx6 sx6Var = this.J;
        sx6Var.getClass();
        sx6Var.t(this);
    }

    public final void g() {
        v2f.p(this.P);
        this.S.getClass();
        this.T.getClass();
    }

    @Override // tx6
    public final long h(long j, k4a k4aVar) {
        g();
        if (!this.T.c()) {
            return 0L;
        }
        i4a e = this.T.e(j);
        return k4aVar.a(j, e.a.a, e.b.a);
    }

    public final int i() {
        int i = 0;
        for (hy9 hy9Var : this.M) {
            i += hy9Var.z();
        }
        return i;
    }

    @Override // tx6
    public final void j() {
        int v3 = this.d.v3(this.W);
        n17 n17Var = this.y;
        IOException iOException = (IOException) n17Var.d;
        if (iOException != null) {
            throw iOException;
        }
        me6 me6Var = (me6) n17Var.c;
        if (me6Var != null) {
            if (v3 == Integer.MIN_VALUE) {
                v3 = me6Var.a;
            }
            IOException iOException2 = me6Var.e;
            if (iOException2 != null && me6Var.f > v3) {
                throw iOException2;
            }
        }
        if (this.j0 && !this.P) {
            throw f38.a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // tx6
    public final long k(long j) {
        int i;
        ArrayList arrayList = this.d0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            g77 g77Var = (g77) obj;
            g77Var.e.clear();
            g77Var.h = null;
            g77Var.n = -9223372036854775807L;
            g77Var.r = false;
            g77Var.s = false;
            g77Var.d.clear();
        }
        g();
        boolean[] zArr = (boolean[]) this.S.b;
        if (!this.T.c()) {
            j = 0;
        }
        this.Z = false;
        boolean z = this.f0 == j;
        this.f0 = j;
        if (p()) {
            this.g0 = j;
            return j;
        }
        byte b = this.W;
        n17 n17Var = this.y;
        if (b != 7 && (this.j0 || n17Var.Z())) {
            int length = this.M.length;
            for (int i3 = 0; i3 < length; i3++) {
                hy9 hy9Var = this.M[i3];
                if (!this.L[i3].d.get()) {
                    if (this.R) {
                        hy9Var.I(hy9Var.q);
                    } else {
                        long r = hy9Var.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = hy9Var.q) == 0 && z) {
                            hy9Var.I(i);
                        } else if (hy9Var.J(j, this.j0)) {
                            continue;
                        } else if (!zArr[i3] && this.Q) {
                        }
                    }
                }
            }
            return j;
        }
        this.h0 = false;
        this.g0 = j;
        this.j0 = false;
        this.a0 = false;
        if (n17Var.Z()) {
            for (hy9 hy9Var2 : this.M) {
                hy9Var2.l();
            }
            n17Var.w();
            return j;
        }
        n17Var.d = null;
        for (hy9 hy9Var3 : this.M) {
            hy9Var3.G(false);
        }
        return j;
    }

    @Override // tx6
    public final void l(long j) {
        if (this.R) {
            return;
        }
        g();
        if (p()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.S.c;
        int length = this.M.length;
        for (int i = 0; i < length; i++) {
            this.M[i].k(j, zArr[i]);
        }
    }

    public final long m(boolean z) {
        int i;
        long j = Long.MIN_VALUE;
        while (i < this.M.length) {
            if (!z) {
                gea geaVar = this.S;
                geaVar.getClass();
                i = ((boolean[]) geaVar.c)[i] ? 0 : i + 1;
            }
            j = Math.max(j, this.M[i].s());
        }
        return j;
    }

    @Override // ga4
    public final void m0(j4a j4aVar) {
        this.I.post(new ms8(this, j4aVar, (byte) 24));
    }

    @Override // tx6
    public final long n() {
        if (!this.b0 && this.a0) {
            this.a0 = false;
            return this.f0;
        }
        if (!this.Z) {
            return -9223372036854775807L;
        }
        if (!this.j0 && i() <= this.i0) {
            return -9223372036854775807L;
        }
        this.Z = false;
        return this.f0;
    }

    @Override // tx6
    public final void o(sx6 sx6Var, long j) {
        this.J = sx6Var;
        cr4 cr4Var = this.w;
        if (cr4Var == null) {
            this.F.e();
            A();
        } else {
            e0(0, 3).g(cr4Var);
            z(new et5(-9223372036854775807L, new long[]{0}, new long[]{0}));
            B();
            this.g0 = j;
        }
    }

    public final boolean p() {
        return this.g0 != -9223372036854775807L;
    }

    @Override // tx6
    public final r7c q() {
        g();
        return (r7c) this.S.a;
    }

    @Override // uda
    public final boolean r(we6 we6Var) {
        if (this.j0) {
            return false;
        }
        n17 n17Var = this.y;
        if (n17Var.V() || this.h0) {
            return false;
        }
        if ((this.P || this.w != null) && this.c0 == 0) {
            return false;
        }
        boolean e = this.F.e();
        if (n17Var.Z()) {
            return e;
        }
        A();
        return true;
    }

    @Override // uda
    public final long s() {
        long j;
        boolean z;
        g();
        if (this.j0 || this.c0 == 0) {
            return Long.MIN_VALUE;
        }
        if (p()) {
            return this.g0;
        }
        if (this.Q) {
            int length = this.M.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                gea geaVar = this.S;
                if (((boolean[]) geaVar.b)[i] && ((boolean[]) geaVar.c)[i]) {
                    hy9 hy9Var = this.M[i];
                    synchronized (hy9Var) {
                        z = hy9Var.z;
                    }
                    if (!z) {
                        j = Math.min(j, this.M[i].s());
                    }
                }
            }
        } else {
            j = Long.MAX_VALUE;
        }
        if (j == Long.MAX_VALUE) {
            j = m(false);
        }
        return j == Long.MIN_VALUE ? this.f0 : j;
    }

    public final void t() {
        zj7 a;
        long j = this.x;
        if (this.k0 || this.P || !this.O || this.T == null) {
            return;
        }
        boolean z = false;
        for (hy9 hy9Var : this.M) {
            if (hy9Var.y() == null) {
                return;
            }
        }
        jt2 jt2Var = this.F;
        synchronized (jt2Var) {
            jt2Var.b = false;
        }
        int length = this.M.length;
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            char c = 1;
            if (i2 >= length) {
                break;
            }
            cr4 y = this.M[i2].y();
            y.getClass();
            int h = ik7.h(y.t);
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
        q7c[] q7cVarArr = new q7c[length];
        boolean[] zArr = new boolean[length];
        int i4 = 0;
        while (i4 < length) {
            cr4 y2 = this.M[i4].y();
            y2.getClass();
            String str = y2.t;
            boolean i5 = ik7.i(str);
            boolean z2 = (i5 || ik7.m(str)) ? true : z;
            zArr[i4] = z2;
            boolean z3 = z;
            this.Q |= z2;
            this.R = (j != -9223372036854775807L && length == 1 && ik7.k(str)) ? true : z3 ? 1 : 0;
            lp5 lp5Var = this.K;
            if (lp5Var != null) {
                int i6 = lp5Var.a;
                if (i5 || this.N[i4].b) {
                    zj7 zj7Var = y2.m;
                    if (zj7Var == null) {
                        xj7[] xj7VarArr = new xj7[1];
                        xj7VarArr[z3 ? 1 : 0] = lp5Var;
                        a = new zj7(xj7VarArr);
                    } else {
                        xj7[] xj7VarArr2 = new xj7[1];
                        xj7VarArr2[z3 ? 1 : 0] = lp5Var;
                        a = zj7Var.a(xj7VarArr2);
                    }
                    br4 a2 = y2.a();
                    a2.l = a;
                    y2 = new cr4(a2);
                }
                if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                    br4 a3 = y2.a();
                    a3.i = i6;
                    y2 = new cr4(a3);
                }
            }
            int x = this.c.x(y2);
            br4 a4 = y2.a();
            a4.W = x;
            cr4 cr4Var = new cr4(a4);
            if (i4 != i3) {
                br4 a5 = cr4Var.a();
                a5.m = Integer.toString(i3);
                cr4Var = new cr4(a5);
            }
            String num = Integer.toString(i4);
            cr4[] cr4VarArr = new cr4[1];
            cr4VarArr[z3 ? 1 : 0] = cr4Var;
            q7cVarArr[i4] = new q7c(num, cr4VarArr);
            this.M[i4].K(this.X);
            i4++;
            z = z3 ? 1 : 0;
        }
        r7c r7cVar = new r7c(q7cVarArr);
        gea geaVar = new gea();
        geaVar.a = r7cVar;
        geaVar.b = zArr;
        int i7 = r7cVar.a;
        geaVar.c = new boolean[i7];
        geaVar.d = new boolean[i7];
        this.S = geaVar;
        if (this.R && this.U == -9223372036854775807L) {
            this.U = j;
            this.T = new g19(this, this.T);
        }
        this.h.v(this.U, this.T, this.V);
        this.P = true;
        sx6 sx6Var = this.J;
        sx6Var.getClass();
        sx6Var.a(this);
    }

    @Override // uda
    public final void u(long j) {
        boolean z;
        if (this.c0 <= 0 || p()) {
            return;
        }
        boolean z2 = false;
        if (this.X != Long.MIN_VALUE) {
            g();
            boolean z3 = true;
            int i = 0;
            while (true) {
                hy9[] hy9VarArr = this.M;
                if (i >= hy9VarArr.length) {
                    break;
                }
                gea geaVar = this.S;
                if (((boolean[]) geaVar.c)[i] && (((boolean[]) geaVar.b)[i] || !this.Q)) {
                    hy9 hy9Var = hy9VarArr[i];
                    synchronized (hy9Var) {
                        z = hy9Var.x != -1;
                    }
                    z3 &= z;
                }
                i++;
            }
            z2 = z3;
        }
        if (z2) {
            this.j0 = true;
        }
    }

    public final void v(int i) {
        g();
        gea geaVar = this.S;
        boolean[] zArr = (boolean[]) geaVar.d;
        if (zArr[i]) {
            return;
        }
        cr4 cr4Var = ((r7c) geaVar.a).a(i).d[0];
        this.e.i(ik7.h(cr4Var.t), cr4Var, 0, null, this.f0);
        zArr[i] = true;
    }

    @Override // ke6
    public final void w(ne6 ne6Var, long j, long j2, boolean z) {
        i19 i19Var = (i19) ne6Var;
        t7b t7bVar = i19Var.c;
        he6 he6Var = new he6(i19Var.a, i19Var.w, j);
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = t7bVar.b;
        ie6 ie6Var = new ie6(he6Var);
        this.d.getClass();
        this.e.o(ie6Var, 1, -1, null, 0, null, i19Var.s, this.U);
        if (z) {
            return;
        }
        for (hy9 hy9Var : this.M) {
            hy9Var.G(false);
        }
        if (this.c0 > 0) {
            sx6 sx6Var = this.J;
            sx6Var.getClass();
            sx6Var.t(this);
        }
    }

    public final void x(int i) {
        g();
        if (this.h0) {
            if ((!this.Q || ((boolean[]) this.S.b)[i]) && !this.M[i].A(false)) {
                this.g0 = 0L;
                this.h0 = false;
                this.Z = true;
                this.f0 = 0L;
                this.i0 = 0;
                for (hy9 hy9Var : this.M) {
                    hy9Var.G(false);
                }
                sx6 sx6Var = this.J;
                sx6Var.getClass();
                sx6Var.t(this);
            }
        }
    }

    public final u7c y(k19 k19Var) {
        int length = this.M.length;
        for (int i = 0; i < length; i++) {
            if (k19Var.equals(this.N[i])) {
                return this.M[i];
            }
        }
        if (this.O) {
            amd.f("ProgressiveMediaPeriod", "Extractor added new track (id=" + k19Var.a + ") after finishing tracks.");
            return new qq3();
        }
        hy9 hy9Var = new hy9(this.n, this.c, this.f);
        h19 h19Var = new h19(hy9Var);
        hy9Var.f = this;
        int i2 = length + 1;
        k19[] k19VarArr = (k19[]) Arrays.copyOf(this.N, i2);
        k19VarArr[length] = k19Var;
        String str = gic.a;
        this.N = k19VarArr;
        hy9[] hy9VarArr = (hy9[]) Arrays.copyOf(this.M, i2);
        hy9VarArr[length] = hy9Var;
        this.M = hy9VarArr;
        h19[] h19VarArr = (h19[]) Arrays.copyOf(this.L, i2);
        h19VarArr[length] = h19Var;
        this.L = h19VarArr;
        return h19Var;
    }

    public final void z(j4a j4aVar) {
        this.T = this.K == null ? j4aVar : new nd0(-9223372036854775807L);
        this.U = j4aVar.h();
        boolean z = !this.e0 && j4aVar.h() == -9223372036854775807L;
        this.V = z;
        this.W = z ? (byte) 7 : (byte) 1;
        if (this.P) {
            this.h.v(this.U, j4aVar, z);
        } else {
            t();
        }
    }
}
