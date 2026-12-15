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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class h59 implements c07, db4, dh6, hh6, u1a {
    public static final Map l0;
    public static final hs4 m0;
    public final v37 E;
    public final eu2 F;
    public final b59 G;
    public final b59 H;
    public final Handler I;
    public b07 J;
    public bs5 K;
    public d59[] L;
    public v1a[] M;
    public g59[] N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public o9d S;
    public x7a T;
    public long U;
    public boolean V;
    public byte W;
    public final long X = Long.MIN_VALUE;
    public boolean Y;
    public boolean Z;
    public final Uri a;
    public boolean a0;
    public final ca3 b;
    public boolean b0;
    public final ou3 c;
    public int c0;
    public final yhf d;
    public final ArrayList d0;
    public final kq e;
    public boolean e0;
    public final lu3 f;
    public long f0;
    public long g0;
    public final j59 h;
    public boolean h0;
    public int i0;
    public boolean j0;
    public boolean k0;
    public final v37 n;
    public final String r;
    public final long s;
    public final hs4 w;
    public final long x;
    public final v37 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        l0 = DesugarCollections.unmodifiableMap(hashMap);
        gs4 gs4Var = new gs4();
        gs4Var.a = "icy";
        gs4Var.s = tm7.n("application/x-icy");
        m0 = new hs4(gs4Var);
    }

    public h59(Uri uri, ca3 ca3Var, v37 v37Var, ou3 ou3Var, lu3 lu3Var, yhf yhfVar, kq kqVar, j59 j59Var, v37 v37Var2, String str, int i, hs4 hs4Var, long j, qi9 qi9Var) {
        this.a = uri;
        this.b = ca3Var;
        this.c = ou3Var;
        this.f = lu3Var;
        this.d = yhfVar;
        this.e = kqVar;
        this.h = j59Var;
        this.n = v37Var2;
        this.r = str;
        this.s = i;
        this.w = hs4Var;
        this.y = qi9Var != null ? new v37((Object) qi9Var, (byte) 5) : new v37("ProgressiveMediaPeriod");
        this.E = v37Var;
        this.x = j;
        this.F = new eu2();
        this.G = new b59(this, (byte) 1);
        this.H = new b59(this, (byte) 2);
        this.I = nmc.q(null);
        this.N = new g59[0];
        this.M = new v1a[0];
        this.L = new d59[0];
        this.d0 = new ArrayList();
        this.g0 = -9223372036854775807L;
        this.W = (byte) 1;
    }

    public final void A(int i) {
        b();
        if (this.h0) {
            if ((!this.Q || ((boolean[]) this.S.b)[i]) && !this.M[i].A(false)) {
                this.g0 = 0L;
                this.h0 = false;
                this.Z = true;
                this.f0 = 0L;
                this.i0 = 0;
                for (v1a v1aVar : this.M) {
                    v1aVar.G(false);
                }
                b07 b07Var = this.J;
                b07Var.getClass();
                b07Var.c(this);
            }
        }
    }

    public final dcc B(g59 g59Var) {
        int length = this.M.length;
        for (int i = 0; i < length; i++) {
            if (g59Var.equals(this.N[i])) {
                return this.M[i];
            }
        }
        if (this.O) {
            jqd.f("ProgressiveMediaPeriod", "Extractor added new track (id=" + g59Var.a + ") after finishing tracks.");
            return new or3();
        }
        v1a v1aVar = new v1a(this.n, this.c, this.f);
        d59 d59Var = new d59(v1aVar);
        v1aVar.f = this;
        int i2 = length + 1;
        g59[] g59VarArr = (g59[]) Arrays.copyOf(this.N, i2);
        g59VarArr[length] = g59Var;
        String str = nmc.a;
        this.N = g59VarArr;
        v1a[] v1aVarArr = (v1a[]) Arrays.copyOf(this.M, i2);
        v1aVarArr[length] = v1aVar;
        this.M = v1aVarArr;
        d59[] d59VarArr = (d59[]) Arrays.copyOf(this.L, i2);
        d59VarArr[length] = d59Var;
        this.L = d59VarArr;
        return d59Var;
    }

    @Override // db4
    public final void C() {
        this.O = true;
        this.I.post(this.G);
    }

    public final void D(x7a x7aVar) {
        this.T = this.K == null ? x7aVar : new zd0(-9223372036854775807L);
        this.U = x7aVar.h();
        boolean z = !this.e0 && x7aVar.h() == -9223372036854775807L;
        this.V = z;
        this.W = z ? (byte) 7 : (byte) 1;
        if (this.P) {
            this.h.v(this.U, x7aVar, z);
        } else {
            x();
        }
    }

    public final void E() {
        e59 e59Var = new e59(this, this.a, this.b, this.E, this, this.F);
        if (this.P) {
            k7f.p(t());
            long j = this.X;
            if (j == Long.MIN_VALUE) {
                j = this.U;
            }
            if (j != -9223372036854775807L && this.g0 > j) {
                this.j0 = true;
                this.g0 = -9223372036854775807L;
                return;
            }
            x7a x7aVar = this.T;
            x7aVar.getClass();
            long j2 = x7aVar.f(this.g0).a.b;
            long j3 = this.g0;
            e59Var.h.a = j2;
            e59Var.s = j3;
            e59Var.r = true;
            e59Var.y = false;
            for (v1a v1aVar : this.M) {
                v1aVar.t = this.g0;
            }
            this.g0 = -9223372036854775807L;
        }
        this.i0 = j();
        this.y.s0(e59Var, this, this.d.v3(this.W));
    }

    public final boolean F() {
        return this.Z || t();
    }

    @Override // u1a
    public final void a() {
        this.I.post(this.G);
    }

    public final void b() {
        k7f.p(this.P);
        this.S.getClass();
        this.T.getClass();
    }

    @Override // hh6
    public final void c() {
        for (v1a v1aVar : this.M) {
            v1aVar.G(true);
            iu3 iu3Var = v1aVar.h;
            if (iu3Var != null) {
                iu3Var.c(v1aVar.e);
                v1aVar.h = null;
                v1aVar.g = null;
            }
        }
        v37 v37Var = this.E;
        bb4 bb4Var = (bb4) v37Var.c;
        if (bb4Var != null) {
            bb4Var.release();
            v37Var.c = null;
        }
        v37Var.d = null;
    }

    @Override // iha
    public final boolean d() {
        boolean z;
        if (this.j0 || !this.y.Y()) {
            return false;
        }
        eu2 eu2Var = this.F;
        synchronized (eu2Var) {
            z = eu2Var.b;
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r6v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.lang.Object, o97] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // c07
    public final long e(ca4[] ca4VarArr, boolean[] zArr, x1a[] x1aVarArr, boolean[] zArr2, long j) {
        int i;
        ?? r9;
        ArrayList arrayList;
        boolean[] zArr3;
        acc accVar;
        ca4 ca4Var;
        ca4[] ca4VarArr2 = ca4VarArr;
        long j2 = j;
        b();
        o9d o9dVar = this.S;
        acc accVar2 = (acc) o9dVar.a;
        boolean[] zArr4 = (boolean[]) o9dVar.c;
        int i2 = this.c0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = 1;
            if (i4 >= ca4VarArr2.length) {
                r9 = false;
                break;
            }
            ca4 ca4Var2 = ca4VarArr2[i4];
            if (ca4Var2 != null && Objects.equals(accVar2.a(accVar2.b(ca4Var2.c())).d[0].t, "application/x-itut-t35")) {
                r9 = true;
                break;
            }
            i4++;
        }
        int i5 = 0;
        while (true) {
            int length = ca4VarArr2.length;
            arrayList = this.d0;
            if (i5 >= length) {
                break;
            }
            x1a x1aVar = x1aVarArr[i5];
            if (x1aVar != null && (ca4VarArr2[i5] == null || !zArr[i5] || (r9 != false && (x1aVar instanceof o97)))) {
                if (x1aVar instanceof o97) {
                    o97 o97Var = (o97) x1aVar;
                    arrayList.remove(o97Var);
                    int i6 = o97Var.a.a;
                    k7f.p(zArr4[i6]);
                    this.c0--;
                    zArr4[i6] = false;
                    int i7 = o97Var.b.a;
                    k7f.p(zArr4[i7]);
                    this.c0--;
                    zArr4[i7] = false;
                } else {
                    int i8 = ((f59) x1aVar).a;
                    k7f.p(zArr4[i8]);
                    this.c0--;
                    zArr4[i8] = false;
                }
                x1aVarArr[i5] = null;
            }
            i5++;
        }
        boolean z = !this.Y ? j2 == 0 || this.R : i2 != 0;
        int i9 = 0;
        boolean z2 = false;
        while (i9 < ca4VarArr2.length) {
            if (x1aVarArr[i9] != null || (ca4Var = ca4VarArr2[i9]) == null) {
                zArr3 = zArr4;
                accVar = accVar2;
            } else {
                k7f.p(ca4Var.length() == i ? i : i3);
                k7f.p(ca4Var.j(i3) == 0 ? i : i3);
                int b = accVar2.b(ca4Var.c());
                k7f.p(!zArr4[b]);
                boolean z3 = i;
                this.c0++;
                zArr4[b] = z3;
                z2 |= ca4Var.n().z;
                int i10 = i3;
                f59 f59Var = new f59(this, b, ca4Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && r9 == false && tm7.m(ca4Var.n().t)) {
                    int i11 = i10;
                    while (i11 < accVar2.a) {
                        if (dn2.e(accVar2.a(i11).d[i10])) {
                            k7f.p(!zArr4[i11]);
                            this.c0++;
                            zArr4[i11] = z3;
                            zArr3 = zArr4;
                            accVar = accVar2;
                            ?? o97Var2 = new o97(f59Var, new f59(this, i11, i10), ca4Var.n());
                            arrayList.add(o97Var2);
                            f59Var = o97Var2;
                            break;
                        }
                        i11++;
                        i10 = 0;
                    }
                }
                zArr3 = zArr4;
                accVar = accVar2;
                x1aVarArr[i9] = f59Var;
                zArr2[i9] = z3;
                if (!z) {
                    v1a v1aVar = this.M[b];
                    z = (v1aVar.v() == 0 || v1aVar.J(j2, z3)) ? false : true;
                }
            }
            i9++;
            ca4VarArr2 = ca4VarArr;
            zArr4 = zArr3;
            accVar2 = accVar;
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
            v37 v37Var = this.y;
            if (v37Var.Y()) {
                for (v1a v1aVar2 : this.M) {
                    v1aVar2.l();
                }
                v37Var.s();
            } else {
                boolean z4 = false;
                this.j0 = false;
                v1a[] v1aVarArr = this.M;
                int length2 = v1aVarArr.length;
                int i12 = 0;
                while (i12 < length2) {
                    v1aVarArr[i12].G(z4);
                    i12++;
                    z4 = false;
                }
            }
        } else if (z) {
            j2 = m(j2);
            for (int i13 = 0; i13 < x1aVarArr.length; i13++) {
                x1a x1aVar2 = x1aVarArr[i13];
                if (x1aVar2 != null) {
                    zArr2[i13] = true;
                    if (x1aVar2 instanceof o97) {
                        o97 o97Var3 = (o97) x1aVar2;
                        o97Var3.e.clear();
                        o97Var3.h = null;
                        o97Var3.n = -9223372036854775807L;
                        o97Var3.r = false;
                        o97Var3.s = false;
                        o97Var3.d.clear();
                    }
                }
            }
        }
        this.Y = true;
        return j2;
    }

    @Override // c07
    public final void f() {
        this.b0 = true;
    }

    @Override // iha
    public final long g() {
        return v();
    }

    @Override // c07
    public final long h(long j, y7a y7aVar) {
        b();
        if (!this.T.d()) {
            return 0L;
        }
        w7a f = this.T.f(j);
        return y7aVar.a(j, f.a.a, f.b.a);
    }

    @Override // dh6
    public final void i(gh6 gh6Var, long j, long j2, boolean z) {
        e59 e59Var = (e59) gh6Var;
        xbb xbbVar = e59Var.c;
        ah6 ah6Var = new ah6(e59Var.a, e59Var.w, j);
        ah6Var.d = xbbVar.c;
        ah6Var.e = xbbVar.d;
        ah6Var.f = j2;
        ah6Var.g = xbbVar.b;
        bh6 bh6Var = new bh6(ah6Var);
        this.d.getClass();
        this.e.o(bh6Var, 1, -1, null, 0, null, e59Var.s, this.U);
        if (z) {
            return;
        }
        for (v1a v1aVar : this.M) {
            v1aVar.G(false);
        }
        if (this.c0 > 0) {
            b07 b07Var = this.J;
            b07Var.getClass();
            b07Var.c(this);
        }
    }

    public final int j() {
        int i = 0;
        for (v1a v1aVar : this.M) {
            i += v1aVar.z();
        }
        return i;
    }

    @Override // c07
    public final void k() {
        int v3 = this.d.v3(this.W);
        v37 v37Var = this.y;
        IOException iOException = (IOException) v37Var.d;
        if (iOException != null) {
            throw iOException;
        }
        fh6 fh6Var = (fh6) v37Var.c;
        if (fh6Var != null) {
            if (v3 == Integer.MIN_VALUE) {
                v3 = fh6Var.a;
            }
            IOException iOException2 = fh6Var.e;
            if (iOException2 != null && fh6Var.f > v3) {
                throw iOException2;
            }
        }
        if (this.j0 && !this.P) {
            throw v68.a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // dh6
    public final void l(gh6 gh6Var, long j, long j2) {
        e59 e59Var = (e59) gh6Var;
        if (this.U == -9223372036854775807L && this.T != null) {
            long o = o(true);
            long j3 = o == Long.MIN_VALUE ? 0L : o + 10000;
            this.U = j3;
            this.h.v(j3, this.T, this.V);
        }
        xbb xbbVar = e59Var.c;
        ah6 ah6Var = new ah6(e59Var.a, e59Var.w, j);
        ah6Var.d = xbbVar.c;
        ah6Var.e = xbbVar.d;
        ah6Var.f = j2;
        ah6Var.g = xbbVar.b;
        bh6 bh6Var = new bh6(ah6Var);
        this.d.getClass();
        this.e.q(bh6Var, 1, -1, null, 0, null, e59Var.s, this.U);
        this.j0 = true;
        b07 b07Var = this.J;
        b07Var.getClass();
        b07Var.c(this);
    }

    @Override // c07
    public final long m(long j) {
        int i;
        ArrayList arrayList = this.d0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            o97 o97Var = (o97) obj;
            o97Var.e.clear();
            o97Var.h = null;
            o97Var.n = -9223372036854775807L;
            o97Var.r = false;
            o97Var.s = false;
            o97Var.d.clear();
        }
        b();
        boolean[] zArr = (boolean[]) this.S.b;
        if (!this.T.d()) {
            j = 0;
        }
        this.Z = false;
        boolean z = this.f0 == j;
        this.f0 = j;
        if (t()) {
            this.g0 = j;
            return j;
        }
        byte b = this.W;
        v37 v37Var = this.y;
        if (b != 7 && (this.j0 || v37Var.Y())) {
            int length = this.M.length;
            for (int i3 = 0; i3 < length; i3++) {
                v1a v1aVar = this.M[i3];
                if (!this.L[i3].d.get()) {
                    if (this.R) {
                        v1aVar.I(v1aVar.q);
                    } else {
                        long r = v1aVar.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = v1aVar.q) == 0 && z) {
                            v1aVar.I(i);
                        } else if (v1aVar.J(j, this.j0)) {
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
        if (v37Var.Y()) {
            for (v1a v1aVar2 : this.M) {
                v1aVar2.l();
            }
            v37Var.s();
            return j;
        }
        v37Var.d = null;
        for (v1a v1aVar3 : this.M) {
            v1aVar3.G(false);
        }
        return j;
    }

    @Override // db4
    public final dcc m0(int i, int i2) {
        return B(new g59(i, false));
    }

    @Override // c07
    public final void n(long j) {
        if (this.R) {
            return;
        }
        b();
        if (t()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.S.c;
        int length = this.M.length;
        for (int i = 0; i < length; i++) {
            this.M[i].k(j, zArr[i]);
        }
    }

    public final long o(boolean z) {
        int i;
        long j = Long.MIN_VALUE;
        while (i < this.M.length) {
            if (!z) {
                o9d o9dVar = this.S;
                o9dVar.getClass();
                i = ((boolean[]) o9dVar.c)[i] ? 0 : i + 1;
            }
            j = Math.max(j, this.M[i].s());
        }
        return j;
    }

    @Override // c07
    public final long p() {
        if (!this.b0 && this.a0) {
            this.a0 = false;
            return this.f0;
        }
        if (!this.Z) {
            return -9223372036854775807L;
        }
        if (!this.j0 && j() <= this.i0) {
            return -9223372036854775807L;
        }
        this.Z = false;
        return this.f0;
    }

    @Override // c07
    public final void q(b07 b07Var, long j) {
        this.J = b07Var;
        hs4 hs4Var = this.w;
        if (hs4Var == null) {
            this.F.e();
            E();
        } else {
            m0(0, 3).g(hs4Var);
            D(new uv5(-9223372036854775807L, new long[]{0}, new long[]{0}));
            C();
            this.g0 = j;
        }
    }

    @Override // dh6
    public final void r(gh6 gh6Var, long j, long j2, int i) {
        e59 e59Var = (e59) gh6Var;
        xbb xbbVar = e59Var.c;
        ah6 ah6Var = new ah6(e59Var.a, e59Var.w, j);
        if (i != 0) {
            ah6Var.d = xbbVar.c;
            ah6Var.e = xbbVar.d;
            ah6Var.f = j2;
            ah6Var.g = xbbVar.b;
        }
        this.e.u(new bh6(ah6Var), 1, -1, null, 0, null, e59Var.s, this.U, i);
    }

    @Override // c07
    public final acc s() {
        b();
        return (acc) this.S.a;
    }

    public final boolean t() {
        return this.g0 != -9223372036854775807L;
    }

    @Override // iha
    public final boolean u(ph6 ph6Var) {
        if (this.j0) {
            return false;
        }
        v37 v37Var = this.y;
        if (v37Var.T() || this.h0) {
            return false;
        }
        if ((this.P || this.w != null) && this.c0 == 0) {
            return false;
        }
        boolean e = this.F.e();
        if (v37Var.Y()) {
            return e;
        }
        E();
        return true;
    }

    @Override // iha
    public final long v() {
        long j;
        boolean z;
        b();
        if (this.j0 || this.c0 == 0) {
            return Long.MIN_VALUE;
        }
        if (t()) {
            return this.g0;
        }
        if (this.Q) {
            int length = this.M.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                o9d o9dVar = this.S;
                if (((boolean[]) o9dVar.b)[i] && ((boolean[]) o9dVar.c)[i]) {
                    v1a v1aVar = this.M[i];
                    synchronized (v1aVar) {
                        z = v1aVar.z;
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
            j = o(false);
        }
        return j == Long.MIN_VALUE ? this.f0 : j;
    }

    @Override // iha
    public final void w(long j) {
        boolean z;
        if (this.c0 <= 0 || t()) {
            return;
        }
        boolean z2 = false;
        if (this.X != Long.MIN_VALUE) {
            b();
            boolean z3 = true;
            int i = 0;
            while (true) {
                v1a[] v1aVarArr = this.M;
                if (i >= v1aVarArr.length) {
                    break;
                }
                o9d o9dVar = this.S;
                if (((boolean[]) o9dVar.c)[i] && (((boolean[]) o9dVar.b)[i] || !this.Q)) {
                    v1a v1aVar = v1aVarArr[i];
                    synchronized (v1aVar) {
                        z = v1aVar.x != -1;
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

    @Override // db4
    public final void w0(x7a x7aVar) {
        this.I.post(new wz8((Object) this, (Object) x7aVar, (byte) 8));
    }

    public final void x() {
        km7 a;
        long j = this.x;
        if (this.k0 || this.P || !this.O || this.T == null) {
            return;
        }
        boolean z = false;
        for (v1a v1aVar : this.M) {
            if (v1aVar.y() == null) {
                return;
            }
        }
        eu2 eu2Var = this.F;
        synchronized (eu2Var) {
            eu2Var.b = false;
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
            hs4 y = this.M[i2].y();
            y.getClass();
            int h = tm7.h(y.t);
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
        zbc[] zbcVarArr = new zbc[length];
        boolean[] zArr = new boolean[length];
        int i4 = 0;
        while (i4 < length) {
            hs4 y2 = this.M[i4].y();
            y2.getClass();
            String str = y2.t;
            boolean i5 = tm7.i(str);
            boolean z2 = (i5 || tm7.m(str)) ? true : z;
            zArr[i4] = z2;
            boolean z3 = z;
            this.Q |= z2;
            this.R = (j != -9223372036854775807L && length == 1 && tm7.k(str)) ? true : z3 ? 1 : 0;
            bs5 bs5Var = this.K;
            if (bs5Var != null) {
                int i6 = bs5Var.a;
                if (i5 || this.N[i4].b) {
                    km7 km7Var = y2.m;
                    if (km7Var == null) {
                        im7[] im7VarArr = new im7[1];
                        im7VarArr[z3 ? 1 : 0] = bs5Var;
                        a = new km7(im7VarArr);
                    } else {
                        im7[] im7VarArr2 = new im7[1];
                        im7VarArr2[z3 ? 1 : 0] = bs5Var;
                        a = km7Var.a(im7VarArr2);
                    }
                    gs4 a2 = y2.a();
                    a2.l = a;
                    y2 = new hs4(a2);
                }
                if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                    gs4 a3 = y2.a();
                    a3.i = i6;
                    y2 = new hs4(a3);
                }
            }
            int o = this.c.o(y2);
            gs4 a4 = y2.a();
            a4.W = o;
            hs4 hs4Var = new hs4(a4);
            if (i4 != i3) {
                gs4 a5 = hs4Var.a();
                a5.m = Integer.toString(i3);
                hs4Var = new hs4(a5);
            }
            String num = Integer.toString(i4);
            hs4[] hs4VarArr = new hs4[1];
            hs4VarArr[z3 ? 1 : 0] = hs4Var;
            zbcVarArr[i4] = new zbc(num, hs4VarArr);
            this.M[i4].K(this.X);
            i4++;
            z = z3 ? 1 : 0;
        }
        acc accVar = new acc(zbcVarArr);
        o9d o9dVar = new o9d();
        o9dVar.a = accVar;
        o9dVar.b = zArr;
        int i7 = accVar.a;
        o9dVar.c = new boolean[i7];
        o9dVar.d = new boolean[i7];
        this.S = o9dVar;
        if (this.R && this.U == -9223372036854775807L) {
            this.U = j;
            this.T = new c59(this, this.T);
        }
        this.h.v(this.U, this.T, this.V);
        this.P = true;
        b07 b07Var = this.J;
        b07Var.getClass();
        b07Var.a(this);
    }

    public final void y(int i) {
        b();
        o9d o9dVar = this.S;
        boolean[] zArr = (boolean[]) o9dVar.d;
        if (zArr[i]) {
            return;
        }
        hs4 hs4Var = ((acc) o9dVar.a).a(i).d[0];
        this.e.i(tm7.h(hs4Var.t), hs4Var, 0, null, this.f0);
        zArr[i] = true;
    }

    @Override // dh6
    public final eh6 z(gh6 gh6Var, long j, long j2, IOException iOException, int i) {
        long min;
        eh6 eh6Var;
        x7a x7aVar;
        e59 e59Var = (e59) gh6Var;
        xbb xbbVar = e59Var.c;
        ah6 ah6Var = new ah6(e59Var.a, e59Var.w, j);
        ah6Var.d = xbbVar.c;
        ah6Var.e = xbbVar.d;
        ah6Var.f = j2;
        ah6Var.g = xbbVar.b;
        bh6 bh6Var = new bh6(ah6Var);
        String str = nmc.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof v68) || (th instanceof FileNotFoundException) || (th instanceof to5) || (th instanceof ih6) || ((th instanceof fa3) && ((fa3) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            eh6Var = v37.E;
        } else {
            int j3 = j();
            int i2 = j3 > this.i0 ? 1 : 0;
            if (this.e0 || !((x7aVar = this.T) == null || x7aVar.h() == -9223372036854775807L)) {
                this.i0 = j3;
            } else if (!this.P || F()) {
                this.Z = this.P;
                this.f0 = 0L;
                this.i0 = 0;
                for (v1a v1aVar : this.M) {
                    v1aVar.G(false);
                }
                e59Var.h.a = 0L;
                e59Var.s = 0L;
                e59Var.r = true;
                e59Var.y = false;
            } else {
                this.h0 = true;
                eh6Var = v37.y;
            }
            eh6Var = new eh6(i2, min);
        }
        this.e.r(bh6Var, 1, -1, null, 0, null, e59Var.s, this.U, iOException, !eh6Var.a());
        return eh6Var;
    }
}
