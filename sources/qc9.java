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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qc9 implements o67, nf4, kn6, on6, s9a {
    public static final Map o0;
    public static final bx4 p0;
    public final fa7 H;
    public final ew2 I;
    public final kc9 J;
    public final kc9 K;
    public final Handler L;
    public n67 M;
    public sx5 N;
    public mc9[] O;
    public t9a[] P;
    public pc9[] Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public e4f V;
    public bga W;
    public long X;
    public boolean Y;
    public byte Z;
    public final Uri a;
    public long a0 = Long.MIN_VALUE;
    public final dc3 b;
    public boolean b0;
    public final ey3 c;
    public boolean c0;
    public final jgg d;
    public boolean d0;
    public final jr e;
    public boolean e0;
    public final by3 f;
    public int f0;
    public final ArrayList g0;
    public final sc9 h;
    public boolean h0;
    public long i0;
    public long j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public final s63 n;
    public boolean n0;
    public final String r;
    public final long s;
    public final bx4 w;
    public final long x;
    public final fa7 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        o0 = DesugarCollections.unmodifiableMap(hashMap);
        ax4 ax4Var = new ax4();
        ax4Var.a = "icy";
        ax4Var.s = ht7.n("application/x-icy");
        p0 = new bx4(ax4Var);
    }

    public qc9(Uri uri, dc3 dc3Var, fa7 fa7Var, ey3 ey3Var, by3 by3Var, jgg jggVar, jr jrVar, sc9 sc9Var, s63 s63Var, String str, int i, bx4 bx4Var, long j, cq9 cq9Var) {
        this.a = uri;
        this.b = dc3Var;
        this.c = ey3Var;
        this.f = by3Var;
        this.d = jggVar;
        this.e = jrVar;
        this.h = sc9Var;
        this.n = s63Var;
        this.r = str;
        this.s = i;
        this.w = bx4Var;
        this.y = cq9Var != null ? new fa7((Object) cq9Var, (byte) 5) : new fa7("ProgressiveMediaPeriod");
        this.H = fa7Var;
        this.x = j;
        this.I = new ew2();
        this.J = new kc9(this, (byte) 1);
        this.K = new kc9(this, (byte) 2);
        this.L = ufe.r(null);
        this.Q = new pc9[0];
        this.P = new t9a[0];
        this.O = new mc9[0];
        this.g0 = new ArrayList();
        this.j0 = -9223372036854775807L;
        this.Z = (byte) 1;
    }

    public final void A(bga bgaVar) {
        this.W = this.N == null ? bgaVar : new if0(-9223372036854775807L);
        this.X = bgaVar.h();
        boolean z = !this.h0 && bgaVar.h() == -9223372036854775807L;
        this.Y = z;
        this.Z = z ? (byte) 7 : (byte) 1;
        if (this.S) {
            this.h.v(this.X, bgaVar, z);
        } else {
            w();
        }
    }

    public final void B() {
        nc9 nc9Var = new nc9(this, this.a, this.b, this.H, this, this.I);
        if (this.S) {
            v2h.q(u());
            long j = this.a0;
            if (j == Long.MIN_VALUE) {
                j = this.X;
            }
            if (j != -9223372036854775807L && this.j0 > j) {
                this.m0 = true;
                this.j0 = -9223372036854775807L;
                return;
            }
            bga bgaVar = this.W;
            bgaVar.getClass();
            long j2 = bgaVar.e(this.j0).a.b;
            long j3 = this.j0;
            nc9Var.h.a = j2;
            nc9Var.s = j3;
            nc9Var.r = true;
            nc9Var.y = false;
            for (t9a t9aVar : this.P) {
                t9aVar.t = this.j0;
            }
            this.j0 = -9223372036854775807L;
        }
        this.l0 = j();
        this.y.B0(nc9Var, this, this.d.f(this.Z));
    }

    public final boolean C() {
        return this.c0 || u();
    }

    @Override // nf4
    public final m4e D0(int i, int i2) {
        return z(new pc9(i, false));
    }

    @Override // nf4
    public final void E0(bga bgaVar) {
        this.L.post(new s39(this, bgaVar, (byte) 22));
    }

    @Override // kn6
    public final void G(nn6 nn6Var, long j, long j2) {
        nc9 nc9Var = (nc9) nn6Var;
        if (this.X == -9223372036854775807L && this.W != null) {
            long n = n(true);
            long j3 = n == Long.MIN_VALUE ? 0L : n + 10000;
            this.X = j3;
            this.h.v(j3, this.W, this.Y);
        }
        kkb kkbVar = nc9Var.c;
        hn6 hn6Var = new hn6(nc9Var.a, nc9Var.w, j);
        hn6Var.d = kkbVar.c;
        hn6Var.e = kkbVar.d;
        hn6Var.f = j2;
        hn6Var.g = kkbVar.b;
        in6 in6Var = new in6(hn6Var);
        this.d.getClass();
        this.e.r(in6Var, 1, -1, null, 0, null, nc9Var.s, this.X);
        this.m0 = true;
        n67 n67Var = this.M;
        n67Var.getClass();
        n67Var.c0(this);
    }

    @Override // kn6
    public final ln6 M0(nn6 nn6Var, long j, long j2, IOException iOException, int i) {
        long min;
        ln6 ln6Var;
        bga bgaVar;
        nc9 nc9Var = (nc9) nn6Var;
        kkb kkbVar = nc9Var.c;
        hn6 hn6Var = new hn6(nc9Var.a, nc9Var.w, j);
        hn6Var.d = kkbVar.c;
        hn6Var.e = kkbVar.d;
        hn6Var.f = j2;
        hn6Var.g = kkbVar.b;
        in6 in6Var = new in6(hn6Var);
        String str = ufe.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof wd8) || (th instanceof FileNotFoundException) || (th instanceof ku5) || (th instanceof pn6) || ((th instanceof gc3) && ((gc3) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            ln6Var = fa7.H;
        } else {
            int j3 = j();
            int i2 = j3 > this.l0 ? 1 : 0;
            if (this.h0 || !((bgaVar = this.W) == null || bgaVar.h() == -9223372036854775807L)) {
                this.l0 = j3;
            } else if (!this.S || C()) {
                this.c0 = this.S;
                this.i0 = 0L;
                this.l0 = 0;
                for (t9a t9aVar : this.P) {
                    t9aVar.G(false);
                }
                nc9Var.h.a = 0L;
                nc9Var.s = 0L;
                nc9Var.r = true;
                nc9Var.y = false;
            } else {
                this.k0 = true;
                ln6Var = fa7.y;
            }
            ln6Var = new ln6(i2, min);
        }
        this.e.s(in6Var, 1, -1, null, 0, null, nc9Var.s, this.X, iOException, !ln6Var.a());
        return ln6Var;
    }

    @Override // nf4
    public final void S() {
        this.R = true;
        this.L.post(this.J);
    }

    @Override // s9a
    public final void a() {
        this.L.post(this.J);
    }

    public final void b() {
        v2h.q(this.S);
        this.V.getClass();
        this.W.getClass();
    }

    @Override // o67
    public final long c(long j) {
        this.a0 = j;
        for (t9a t9aVar : this.P) {
            t9aVar.K(j);
        }
        return j;
    }

    @Override // on6
    public final void d() {
        for (t9a t9aVar : this.P) {
            t9aVar.G(true);
            yx3 yx3Var = t9aVar.h;
            if (yx3Var != null) {
                yx3Var.c(t9aVar.e);
                t9aVar.h = null;
                t9aVar.g = null;
            }
        }
        fa7 fa7Var = this.H;
        lf4 lf4Var = (lf4) fa7Var.c;
        if (lf4Var != null) {
            lf4Var.release();
            fa7Var.c = null;
        }
        fa7Var.d = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r6v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.lang.Object, xf7] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // o67
    public final long e(fe4[] fe4VarArr, boolean[] zArr, v9a[] v9aVarArr, boolean[] zArr2, long j) {
        int i;
        ?? r9;
        ArrayList arrayList;
        boolean[] zArr3;
        j4e j4eVar;
        fe4 fe4Var;
        fe4[] fe4VarArr2 = fe4VarArr;
        long j2 = j;
        b();
        e4f e4fVar = this.V;
        j4e j4eVar2 = (j4e) e4fVar.b;
        boolean[] zArr4 = (boolean[]) e4fVar.d;
        int i2 = this.f0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = 1;
            if (i4 >= fe4VarArr2.length) {
                r9 = false;
                break;
            }
            fe4 fe4Var2 = fe4VarArr2[i4];
            if (fe4Var2 != null && Objects.equals(j4eVar2.a(j4eVar2.b(fe4Var2.c())).d[0].t, "application/x-itut-t35")) {
                r9 = true;
                break;
            }
            i4++;
        }
        int i5 = 0;
        while (true) {
            int length = fe4VarArr2.length;
            arrayList = this.g0;
            if (i5 >= length) {
                break;
            }
            v9a v9aVar = v9aVarArr[i5];
            if (v9aVar != null && (fe4VarArr2[i5] == null || !zArr[i5] || (r9 != false && (v9aVar instanceof xf7)))) {
                if (v9aVar instanceof xf7) {
                    xf7 xf7Var = (xf7) v9aVar;
                    arrayList.remove(xf7Var);
                    int i6 = xf7Var.a.a;
                    v2h.q(zArr4[i6]);
                    this.f0--;
                    zArr4[i6] = false;
                    int i7 = xf7Var.b.a;
                    v2h.q(zArr4[i7]);
                    this.f0--;
                    zArr4[i7] = false;
                } else {
                    int i8 = ((oc9) v9aVar).a;
                    v2h.q(zArr4[i8]);
                    this.f0--;
                    zArr4[i8] = false;
                }
                v9aVarArr[i5] = null;
            }
            i5++;
        }
        boolean z = !this.b0 ? j2 == 0 || this.U : i2 != 0;
        int i9 = 0;
        boolean z2 = false;
        while (i9 < fe4VarArr2.length) {
            if (v9aVarArr[i9] != null || (fe4Var = fe4VarArr2[i9]) == null) {
                zArr3 = zArr4;
                j4eVar = j4eVar2;
            } else {
                v2h.q(fe4Var.length() == i ? i : i3);
                v2h.q(fe4Var.j(i3) == 0 ? i : i3);
                int b = j4eVar2.b(fe4Var.c());
                v2h.q(!zArr4[b]);
                boolean z3 = i;
                this.f0++;
                zArr4[b] = z3;
                z2 |= fe4Var.n().z;
                int i10 = i3;
                oc9 oc9Var = new oc9(this, b, fe4Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && r9 == false && ht7.m(fe4Var.n().t)) {
                    int i11 = i10;
                    while (i11 < j4eVar2.a) {
                        if (zo2.f(j4eVar2.a(i11).d[i10])) {
                            v2h.q(!zArr4[i11]);
                            this.f0++;
                            zArr4[i11] = z3;
                            zArr3 = zArr4;
                            j4eVar = j4eVar2;
                            ?? xf7Var2 = new xf7(oc9Var, new oc9(this, i11, i10), fe4Var.n());
                            arrayList.add(xf7Var2);
                            oc9Var = xf7Var2;
                            break;
                        }
                        i11++;
                        i10 = 0;
                    }
                }
                zArr3 = zArr4;
                j4eVar = j4eVar2;
                v9aVarArr[i9] = oc9Var;
                zArr2[i9] = z3;
                if (!z) {
                    t9a t9aVar = this.P[b];
                    z = (t9aVar.v() == 0 || t9aVar.J(j2, z3)) ? false : true;
                }
            }
            i9++;
            fe4VarArr2 = fe4VarArr;
            zArr4 = zArr3;
            j4eVar2 = j4eVar;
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
            fa7 fa7Var = this.y;
            if (fa7Var.b0()) {
                for (t9a t9aVar2 : this.P) {
                    t9aVar2.l();
                }
                fa7Var.r();
            } else {
                boolean z4 = false;
                this.m0 = false;
                t9a[] t9aVarArr = this.P;
                int length2 = t9aVarArr.length;
                int i12 = 0;
                while (i12 < length2) {
                    t9aVarArr[i12].G(z4);
                    i12++;
                    z4 = false;
                }
            }
        } else if (z) {
            j2 = l(j2);
            for (int i13 = 0; i13 < v9aVarArr.length; i13++) {
                v9a v9aVar2 = v9aVarArr[i13];
                if (v9aVar2 != null) {
                    zArr2[i13] = true;
                    if (v9aVar2 instanceof xf7) {
                        xf7 xf7Var3 = (xf7) v9aVar2;
                        xf7Var3.e.clear();
                        xf7Var3.h = null;
                        xf7Var3.n = -9223372036854775807L;
                        xf7Var3.r = false;
                        xf7Var3.s = false;
                        xf7Var3.d.clear();
                    }
                }
            }
        }
        this.b0 = true;
        return j2;
    }

    @Override // spa
    public final boolean f() {
        boolean z;
        if (this.m0 || !this.y.b0()) {
            return false;
        }
        ew2 ew2Var = this.I;
        synchronized (ew2Var) {
            z = ew2Var.b;
        }
        return z;
    }

    @Override // o67
    public final void g() {
        this.e0 = true;
    }

    @Override // spa
    public final long h() {
        return t();
    }

    @Override // o67
    public final long i(long j, cga cgaVar) {
        b();
        if (!this.W.c()) {
            return 0L;
        }
        aga e = this.W.e(j);
        return cgaVar.a(j, e.a.a, e.b.a);
    }

    public final int j() {
        int i = 0;
        for (t9a t9aVar : this.P) {
            i += t9aVar.z();
        }
        return i;
    }

    @Override // o67
    public final void k() {
        int f = this.d.f(this.Z);
        fa7 fa7Var = this.y;
        IOException iOException = (IOException) fa7Var.d;
        if (iOException != null) {
            throw iOException;
        }
        mn6 mn6Var = (mn6) fa7Var.c;
        if (mn6Var != null) {
            if (f == Integer.MIN_VALUE) {
                f = mn6Var.a;
            }
            IOException iOException2 = mn6Var.e;
            if (iOException2 != null && mn6Var.f > f) {
                throw iOException2;
            }
        }
        if (this.m0 && !this.S) {
            throw wd8.a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // o67
    public final long l(long j) {
        int i;
        ArrayList arrayList = this.g0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            xf7 xf7Var = (xf7) obj;
            xf7Var.e.clear();
            xf7Var.h = null;
            xf7Var.n = -9223372036854775807L;
            xf7Var.r = false;
            xf7Var.s = false;
            xf7Var.d.clear();
        }
        b();
        boolean[] zArr = (boolean[]) this.V.c;
        if (!this.W.c()) {
            j = 0;
        }
        this.c0 = false;
        boolean z = this.i0 == j;
        this.i0 = j;
        if (u()) {
            this.j0 = j;
            return j;
        }
        byte b = this.Z;
        fa7 fa7Var = this.y;
        if (b != 7 && (this.m0 || fa7Var.b0())) {
            int length = this.P.length;
            for (int i3 = 0; i3 < length; i3++) {
                t9a t9aVar = this.P[i3];
                if (!this.O[i3].d.get()) {
                    if (this.U) {
                        t9aVar.I(t9aVar.q);
                    } else {
                        long r = t9aVar.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = t9aVar.q) == 0 && z) {
                            t9aVar.I(i);
                        } else if (t9aVar.J(j, this.m0)) {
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
        if (fa7Var.b0()) {
            for (t9a t9aVar2 : this.P) {
                t9aVar2.l();
            }
            fa7Var.r();
            return j;
        }
        fa7Var.d = null;
        for (t9a t9aVar3 : this.P) {
            t9aVar3.G(false);
        }
        return j;
    }

    @Override // o67
    public final void m(long j) {
        if (this.U) {
            return;
        }
        b();
        if (u()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.V.d;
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
                e4f e4fVar = this.V;
                e4fVar.getClass();
                i = ((boolean[]) e4fVar.d)[i] ? 0 : i + 1;
            }
            j = Math.max(j, this.P[i].s());
        }
        return j;
    }

    @Override // o67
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

    @Override // kn6
    public final void p(nn6 nn6Var, long j, long j2, boolean z) {
        nc9 nc9Var = (nc9) nn6Var;
        kkb kkbVar = nc9Var.c;
        hn6 hn6Var = new hn6(nc9Var.a, nc9Var.w, j);
        hn6Var.d = kkbVar.c;
        hn6Var.e = kkbVar.d;
        hn6Var.f = j2;
        hn6Var.g = kkbVar.b;
        in6 in6Var = new in6(hn6Var);
        this.d.getClass();
        this.e.p(in6Var, 1, -1, null, 0, null, nc9Var.s, this.X);
        if (z) {
            return;
        }
        for (t9a t9aVar : this.P) {
            t9aVar.G(false);
        }
        if (this.f0 > 0) {
            n67 n67Var = this.M;
            n67Var.getClass();
            n67Var.c0(this);
        }
    }

    @Override // o67
    public final void q(n67 n67Var, long j) {
        this.M = n67Var;
        bx4 bx4Var = this.w;
        if (bx4Var == null) {
            this.I.e();
            B();
        } else {
            D0(0, 3).g(bx4Var);
            A(new p16(-9223372036854775807L, new long[]{0}, new long[]{0}));
            S();
            this.j0 = j;
        }
    }

    @Override // o67
    public final j4e r() {
        b();
        return (j4e) this.V.b;
    }

    @Override // spa
    public final boolean s(wn6 wn6Var) {
        if (this.m0) {
            return false;
        }
        fa7 fa7Var = this.y;
        if (fa7Var.X() || this.k0) {
            return false;
        }
        if ((this.S || this.w != null) && this.f0 == 0) {
            return false;
        }
        boolean e = this.I.e();
        if (fa7Var.b0()) {
            return e;
        }
        B();
        return true;
    }

    @Override // spa
    public final long t() {
        long j;
        boolean z;
        b();
        if (this.m0 || this.f0 == 0) {
            return Long.MIN_VALUE;
        }
        if (u()) {
            return this.j0;
        }
        if (this.T) {
            int length = this.P.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                e4f e4fVar = this.V;
                if (((boolean[]) e4fVar.c)[i] && ((boolean[]) e4fVar.d)[i]) {
                    t9a t9aVar = this.P[i];
                    synchronized (t9aVar) {
                        z = t9aVar.z;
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

    public final boolean u() {
        return this.j0 != -9223372036854775807L;
    }

    @Override // spa
    public final void v(long j) {
        boolean z;
        if (this.f0 <= 0 || u()) {
            return;
        }
        boolean z2 = false;
        if (this.a0 != Long.MIN_VALUE) {
            b();
            boolean z3 = true;
            int i = 0;
            while (true) {
                t9a[] t9aVarArr = this.P;
                if (i >= t9aVarArr.length) {
                    break;
                }
                e4f e4fVar = this.V;
                if (((boolean[]) e4fVar.d)[i] && (((boolean[]) e4fVar.c)[i] || !this.T)) {
                    t9a t9aVar = t9aVarArr[i];
                    synchronized (t9aVar) {
                        z = t9aVar.x != -1;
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

    @Override // kn6
    public final void v0(nn6 nn6Var, long j, long j2, int i) {
        nc9 nc9Var = (nc9) nn6Var;
        kkb kkbVar = nc9Var.c;
        hn6 hn6Var = new hn6(nc9Var.a, nc9Var.w, j);
        if (i != 0) {
            hn6Var.d = kkbVar.c;
            hn6Var.e = kkbVar.d;
            hn6Var.f = j2;
            hn6Var.g = kkbVar.b;
        }
        this.e.v(new in6(hn6Var), 1, -1, null, 0, null, nc9Var.s, this.X, i);
    }

    public final void w() {
        long j;
        if (this.n0 || this.S || !this.R || this.W == null) {
            return;
        }
        for (t9a t9aVar : this.P) {
            if (t9aVar.y() == null) {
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
            bx4 y = this.P[i2].y();
            y.getClass();
            int h = ht7.h(y.t);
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
        i4e[] i4eVarArr = new i4e[length];
        boolean[] zArr = new boolean[length];
        int i4 = 0;
        while (true) {
            j = this.x;
            if (i4 >= length) {
                break;
            }
            bx4 y2 = this.P[i4].y();
            y2.getClass();
            String str = y2.t;
            boolean i5 = ht7.i(str);
            boolean z = i5 || ht7.m(str);
            zArr[i4] = z;
            this.T |= z;
            this.U = j != -9223372036854775807L && length == 1 && ht7.k(str);
            sx5 sx5Var = this.N;
            if (sx5Var != null) {
                int i6 = sx5Var.a;
                if (i5 || this.Q[i4].b) {
                    ys7 ys7Var = y2.m;
                    ys7 ys7Var2 = ys7Var == null ? new ys7(sx5Var) : ys7Var.a(sx5Var);
                    ax4 a = y2.a();
                    a.l = ys7Var2;
                    y2 = new bx4(a);
                }
                if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                    ax4 a2 = y2.a();
                    a2.i = i6;
                    y2 = new bx4(a2);
                }
            }
            int B0 = this.c.B0(y2);
            ax4 a3 = y2.a();
            a3.W = B0;
            bx4 bx4Var = new bx4(a3);
            if (i4 != i3) {
                ax4 a4 = bx4Var.a();
                a4.m = Integer.toString(i3);
                bx4Var = new bx4(a4);
            }
            i4eVarArr[i4] = new i4e(Integer.toString(i4), bx4Var);
            this.P[i4].K(this.a0);
            i4++;
        }
        this.V = new e4f(new j4e(i4eVarArr), zArr);
        if (this.U && this.X == -9223372036854775807L) {
            this.X = j;
            this.W = new lc9(this, this.W);
        }
        this.h.v(this.X, this.W, this.Y);
        this.S = true;
        n67 n67Var = this.M;
        n67Var.getClass();
        n67Var.w(this);
    }

    public final void x(int i) {
        b();
        e4f e4fVar = this.V;
        boolean[] zArr = (boolean[]) e4fVar.e;
        if (zArr[i]) {
            return;
        }
        bx4 bx4Var = ((j4e) e4fVar.b).a(i).d[0];
        this.e.j(ht7.h(bx4Var.t), bx4Var, 0, null, this.i0);
        zArr[i] = true;
    }

    public final void y(int i) {
        b();
        if (this.k0) {
            if ((!this.T || ((boolean[]) this.V.c)[i]) && !this.P[i].A(false)) {
                this.j0 = 0L;
                this.k0 = false;
                this.c0 = true;
                this.i0 = 0L;
                this.l0 = 0;
                for (t9a t9aVar : this.P) {
                    t9aVar.G(false);
                }
                n67 n67Var = this.M;
                n67Var.getClass();
                n67Var.c0(this);
            }
        }
    }

    public final m4e z(pc9 pc9Var) {
        int length = this.P.length;
        for (int i = 0; i < length; i++) {
            if (pc9Var.equals(this.Q[i])) {
                return this.P[i];
            }
        }
        if (this.R) {
            flf.g("ProgressiveMediaPeriod", "Extractor added new track (id=" + pc9Var.a + ") after finishing tracks.");
            return new ev3();
        }
        t9a t9aVar = new t9a(this.n, this.c, this.f);
        mc9 mc9Var = new mc9(t9aVar);
        t9aVar.f = this;
        int i2 = length + 1;
        pc9[] pc9VarArr = (pc9[]) Arrays.copyOf(this.Q, i2);
        pc9VarArr[length] = pc9Var;
        String str = ufe.a;
        this.Q = pc9VarArr;
        t9a[] t9aVarArr = (t9a[]) Arrays.copyOf(this.P, i2);
        t9aVarArr[length] = t9aVar;
        this.P = t9aVarArr;
        mc9[] mc9VarArr = (mc9[]) Arrays.copyOf(this.O, i2);
        mc9VarArr[length] = mc9Var;
        this.O = mc9VarArr;
        return mc9Var;
    }
}
