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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class n49 implements qz6, oa4, gg6, kg6, u0a {
    public static final Map l0;
    public static final ur4 m0;
    public final j37 E;
    public final tt2 F;
    public final h49 G;
    public final h49 H;
    public final Handler I;
    public pz6 J;
    public fr5 K;
    public j49[] L;
    public v0a[] M;
    public m49[] N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public t7d S;
    public w6a T;
    public long U;
    public boolean V;
    public byte W;
    public final long X = Long.MIN_VALUE;
    public boolean Y;
    public boolean Z;
    public final Uri a;
    public boolean a0;
    public final q93 b;
    public boolean b0;
    public final au3 c;
    public int c0;
    public final egf d;
    public final ArrayList d0;
    public final jq e;
    public boolean e0;
    public final xt3 f;
    public long f0;
    public long g0;
    public final p49 h;
    public boolean h0;
    public int i0;
    public boolean j0;
    public boolean k0;
    public final j37 n;
    public final String r;
    public final long s;
    public final ur4 w;
    public final long x;
    public final j37 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        l0 = DesugarCollections.unmodifiableMap(hashMap);
        tr4 tr4Var = new tr4();
        tr4Var.a = "icy";
        tr4Var.s = gm7.n("application/x-icy");
        m0 = new ur4(tr4Var);
    }

    public n49(Uri uri, q93 q93Var, j37 j37Var, au3 au3Var, xt3 xt3Var, egf egfVar, jq jqVar, p49 p49Var, j37 j37Var2, String str, int i, ur4 ur4Var, long j, uh9 uh9Var) {
        this.a = uri;
        this.b = q93Var;
        this.c = au3Var;
        this.f = xt3Var;
        this.d = egfVar;
        this.e = jqVar;
        this.h = p49Var;
        this.n = j37Var2;
        this.r = str;
        this.s = i;
        this.w = ur4Var;
        this.y = uh9Var != null ? new j37((Object) uh9Var, (byte) 5) : new j37("ProgressiveMediaPeriod");
        this.E = j37Var;
        this.x = j;
        this.F = new tt2();
        this.G = new h49(this, (byte) 1);
        this.H = new h49(this, (byte) 2);
        this.I = wkc.q(null);
        this.N = new m49[0];
        this.M = new v0a[0];
        this.L = new j49[0];
        this.d0 = new ArrayList();
        this.g0 = -9223372036854775807L;
        this.W = (byte) 1;
    }

    @Override // oa4
    public final void A() {
        this.O = true;
        this.I.post(this.G);
    }

    public final void B() {
        k49 k49Var = new k49(this, this.a, this.b, this.E, this, this.F);
        if (this.P) {
            p5f.p(o());
            long j = this.X;
            if (j == Long.MIN_VALUE) {
                j = this.U;
            }
            if (j != -9223372036854775807L && this.g0 > j) {
                this.j0 = true;
                this.g0 = -9223372036854775807L;
                return;
            }
            w6a w6aVar = this.T;
            w6aVar.getClass();
            long j2 = w6aVar.f(this.g0).a.b;
            long j3 = this.g0;
            k49Var.h.a = j2;
            k49Var.s = j3;
            k49Var.r = true;
            k49Var.y = false;
            for (v0a v0aVar : this.M) {
                v0aVar.t = this.g0;
            }
            this.g0 = -9223372036854775807L;
        }
        this.i0 = j();
        this.y.y0(k49Var, this, this.d.u3(this.W));
    }

    public final boolean C() {
        return this.Z || o();
    }

    @Override // gg6
    public final void Q0(jg6 jg6Var, long j, long j2, int i) {
        k49 k49Var = (k49) jg6Var;
        mab mabVar = k49Var.c;
        dg6 dg6Var = new dg6(k49Var.a, k49Var.w, j);
        if (i != 0) {
            dg6Var.d = mabVar.c;
            dg6Var.e = mabVar.d;
            dg6Var.f = j2;
            dg6Var.g = mabVar.b;
        }
        this.e.v(new eg6(dg6Var), 1, -1, null, 0, null, k49Var.s, this.U, i);
    }

    @Override // u0a
    public final void a() {
        this.I.post(this.G);
    }

    @Override // kg6
    public final void b() {
        for (v0a v0aVar : this.M) {
            v0aVar.G(true);
            ut3 ut3Var = v0aVar.h;
            if (ut3Var != null) {
                ut3Var.c(v0aVar.e);
                v0aVar.h = null;
                v0aVar.g = null;
            }
        }
        j37 j37Var = this.E;
        ma4 ma4Var = (ma4) j37Var.c;
        if (ma4Var != null) {
            ma4Var.release();
            j37Var.c = null;
        }
        j37Var.d = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r6v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v18, types: [c97, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // qz6
    public final long c(n94[] n94VarArr, boolean[] zArr, x0a[] x0aVarArr, boolean[] zArr2, long j) {
        int i;
        ?? r9;
        ArrayList arrayList;
        boolean[] zArr3;
        gac gacVar;
        n94 n94Var;
        n94[] n94VarArr2 = n94VarArr;
        long j2 = j;
        f();
        t7d t7dVar = this.S;
        gac gacVar2 = (gac) t7dVar.a;
        boolean[] zArr4 = (boolean[]) t7dVar.c;
        int i2 = this.c0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = 1;
            if (i4 >= n94VarArr2.length) {
                r9 = false;
                break;
            }
            n94 n94Var2 = n94VarArr2[i4];
            if (n94Var2 != null && Objects.equals(gacVar2.a(gacVar2.b(n94Var2.c())).d[0].t, "application/x-itut-t35")) {
                r9 = true;
                break;
            }
            i4++;
        }
        int i5 = 0;
        while (true) {
            int length = n94VarArr2.length;
            arrayList = this.d0;
            if (i5 >= length) {
                break;
            }
            x0a x0aVar = x0aVarArr[i5];
            if (x0aVar != null && (n94VarArr2[i5] == null || !zArr[i5] || (r9 != false && (x0aVar instanceof c97)))) {
                if (x0aVar instanceof c97) {
                    c97 c97Var = (c97) x0aVar;
                    arrayList.remove(c97Var);
                    int i6 = c97Var.a.a;
                    p5f.p(zArr4[i6]);
                    this.c0--;
                    zArr4[i6] = false;
                    int i7 = c97Var.b.a;
                    p5f.p(zArr4[i7]);
                    this.c0--;
                    zArr4[i7] = false;
                } else {
                    int i8 = ((l49) x0aVar).a;
                    p5f.p(zArr4[i8]);
                    this.c0--;
                    zArr4[i8] = false;
                }
                x0aVarArr[i5] = null;
            }
            i5++;
        }
        boolean z = !this.Y ? j2 == 0 || this.R : i2 != 0;
        int i9 = 0;
        boolean z2 = false;
        while (i9 < n94VarArr2.length) {
            if (x0aVarArr[i9] != null || (n94Var = n94VarArr2[i9]) == null) {
                zArr3 = zArr4;
                gacVar = gacVar2;
            } else {
                p5f.p(n94Var.length() == i ? i : i3);
                p5f.p(n94Var.j(i3) == 0 ? i : i3);
                int b = gacVar2.b(n94Var.c());
                p5f.p(!zArr4[b]);
                boolean z3 = i;
                this.c0++;
                zArr4[b] = z3;
                z2 |= n94Var.n().z;
                int i10 = i3;
                l49 l49Var = new l49(this, b, n94Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && r9 == false && gm7.m(n94Var.n().t)) {
                    int i11 = i10;
                    while (i11 < gacVar2.a) {
                        if (rm2.e(gacVar2.a(i11).d[i10])) {
                            p5f.p(!zArr4[i11]);
                            this.c0++;
                            zArr4[i11] = z3;
                            zArr3 = zArr4;
                            gacVar = gacVar2;
                            ?? c97Var2 = new c97(l49Var, new l49(this, i11, i10), n94Var.n());
                            arrayList.add(c97Var2);
                            l49Var = c97Var2;
                            break;
                        }
                        i11++;
                        i10 = 0;
                    }
                }
                zArr3 = zArr4;
                gacVar = gacVar2;
                x0aVarArr[i9] = l49Var;
                zArr2[i9] = z3;
                if (!z) {
                    v0a v0aVar = this.M[b];
                    z = (v0aVar.v() == 0 || v0aVar.J(j2, z3)) ? false : true;
                }
            }
            i9++;
            n94VarArr2 = n94VarArr;
            zArr4 = zArr3;
            gacVar2 = gacVar;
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
            j37 j37Var = this.y;
            if (j37Var.c0()) {
                for (v0a v0aVar2 : this.M) {
                    v0aVar2.l();
                }
                j37Var.u();
            } else {
                boolean z4 = false;
                this.j0 = false;
                v0a[] v0aVarArr = this.M;
                int length2 = v0aVarArr.length;
                int i12 = 0;
                while (i12 < length2) {
                    v0aVarArr[i12].G(z4);
                    i12++;
                    z4 = false;
                }
            }
        } else if (z) {
            j2 = l(j2);
            for (int i13 = 0; i13 < x0aVarArr.length; i13++) {
                x0a x0aVar2 = x0aVarArr[i13];
                if (x0aVar2 != null) {
                    zArr2[i13] = true;
                    if (x0aVar2 instanceof c97) {
                        c97 c97Var3 = (c97) x0aVar2;
                        c97Var3.e.clear();
                        c97Var3.h = null;
                        c97Var3.n = -9223372036854775807L;
                        c97Var3.r = false;
                        c97Var3.s = false;
                        c97Var3.d.clear();
                    }
                }
            }
        }
        this.Y = true;
        return j2;
    }

    @Override // qz6
    public final void d() {
        this.b0 = true;
    }

    @Override // gg6
    public final hg6 d2(jg6 jg6Var, long j, long j2, IOException iOException, int i) {
        long min;
        hg6 hg6Var;
        w6a w6aVar;
        k49 k49Var = (k49) jg6Var;
        mab mabVar = k49Var.c;
        dg6 dg6Var = new dg6(k49Var.a, k49Var.w, j);
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = mabVar.b;
        eg6 eg6Var = new eg6(dg6Var);
        String str = wkc.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof c68) || (th instanceof FileNotFoundException) || (th instanceof xn5) || (th instanceof lg6) || ((th instanceof t93) && ((t93) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            hg6Var = j37.E;
        } else {
            int j3 = j();
            int i2 = j3 > this.i0 ? 1 : 0;
            if (this.e0 || !((w6aVar = this.T) == null || w6aVar.h() == -9223372036854775807L)) {
                this.i0 = j3;
            } else if (!this.P || C()) {
                this.Z = this.P;
                this.f0 = 0L;
                this.i0 = 0;
                for (v0a v0aVar : this.M) {
                    v0aVar.G(false);
                }
                k49Var.h.a = 0L;
                k49Var.s = 0L;
                k49Var.r = true;
                k49Var.y = false;
            } else {
                this.h0 = true;
                hg6Var = j37.y;
            }
            hg6Var = new hg6(i2, min);
        }
        this.e.r(eg6Var, 1, -1, null, 0, null, k49Var.s, this.U, iOException, !hg6Var.a());
        return hg6Var;
    }

    @Override // iga
    public final boolean e() {
        boolean z;
        if (this.j0 || !this.y.c0()) {
            return false;
        }
        tt2 tt2Var = this.F;
        synchronized (tt2Var) {
            z = tt2Var.b;
        }
        return z;
    }

    public final void f() {
        p5f.p(this.P);
        this.S.getClass();
        this.T.getClass();
    }

    @Override // gg6
    public final void f0(jg6 jg6Var, long j, long j2) {
        k49 k49Var = (k49) jg6Var;
        if (this.U == -9223372036854775807L && this.T != null) {
            long n = n(true);
            long j3 = n == Long.MIN_VALUE ? 0L : n + 10000;
            this.U = j3;
            this.h.v(j3, this.T, this.V);
        }
        mab mabVar = k49Var.c;
        dg6 dg6Var = new dg6(k49Var.a, k49Var.w, j);
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = mabVar.b;
        eg6 eg6Var = new eg6(dg6Var);
        this.d.getClass();
        this.e.q(eg6Var, 1, -1, null, 0, null, k49Var.s, this.U);
        this.j0 = true;
        pz6 pz6Var = this.J;
        pz6Var.getClass();
        pz6Var.o(this);
    }

    @Override // iga
    public final long g() {
        return t();
    }

    @Override // gg6
    public final void h(jg6 jg6Var, long j, long j2, boolean z) {
        k49 k49Var = (k49) jg6Var;
        mab mabVar = k49Var.c;
        dg6 dg6Var = new dg6(k49Var.a, k49Var.w, j);
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = mabVar.b;
        eg6 eg6Var = new eg6(dg6Var);
        this.d.getClass();
        this.e.o(eg6Var, 1, -1, null, 0, null, k49Var.s, this.U);
        if (z) {
            return;
        }
        for (v0a v0aVar : this.M) {
            v0aVar.G(false);
        }
        if (this.c0 > 0) {
            pz6 pz6Var = this.J;
            pz6Var.getClass();
            pz6Var.o(this);
        }
    }

    @Override // qz6
    public final long i(long j, x6a x6aVar) {
        f();
        if (!this.T.c()) {
            return 0L;
        }
        v6a f = this.T.f(j);
        return x6aVar.a(j, f.a.a, f.b.a);
    }

    public final int j() {
        int i = 0;
        for (v0a v0aVar : this.M) {
            i += v0aVar.z();
        }
        return i;
    }

    @Override // qz6
    public final void k() {
        int u3 = this.d.u3(this.W);
        j37 j37Var = this.y;
        IOException iOException = (IOException) j37Var.d;
        if (iOException != null) {
            throw iOException;
        }
        ig6 ig6Var = (ig6) j37Var.c;
        if (ig6Var != null) {
            if (u3 == Integer.MIN_VALUE) {
                u3 = ig6Var.a;
            }
            IOException iOException2 = ig6Var.e;
            if (iOException2 != null && ig6Var.f > u3) {
                throw iOException2;
            }
        }
        if (this.j0 && !this.P) {
            throw c68.a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // qz6
    public final long l(long j) {
        int i;
        ArrayList arrayList = this.d0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            c97 c97Var = (c97) obj;
            c97Var.e.clear();
            c97Var.h = null;
            c97Var.n = -9223372036854775807L;
            c97Var.r = false;
            c97Var.s = false;
            c97Var.d.clear();
        }
        f();
        boolean[] zArr = (boolean[]) this.S.b;
        if (!this.T.c()) {
            j = 0;
        }
        this.Z = false;
        boolean z = this.f0 == j;
        this.f0 = j;
        if (o()) {
            this.g0 = j;
            return j;
        }
        byte b = this.W;
        j37 j37Var = this.y;
        if (b != 7 && (this.j0 || j37Var.c0())) {
            int length = this.M.length;
            for (int i3 = 0; i3 < length; i3++) {
                v0a v0aVar = this.M[i3];
                if (!this.L[i3].d.get()) {
                    if (this.R) {
                        v0aVar.I(v0aVar.q);
                    } else {
                        long r = v0aVar.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = v0aVar.q) == 0 && z) {
                            v0aVar.I(i);
                        } else if (v0aVar.J(j, this.j0)) {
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
        if (j37Var.c0()) {
            for (v0a v0aVar2 : this.M) {
                v0aVar2.l();
            }
            j37Var.u();
            return j;
        }
        j37Var.d = null;
        for (v0a v0aVar3 : this.M) {
            v0aVar3.G(false);
        }
        return j;
    }

    @Override // qz6
    public final void m(long j) {
        if (this.R) {
            return;
        }
        f();
        if (o()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.S.c;
        int length = this.M.length;
        for (int i = 0; i < length; i++) {
            this.M[i].k(j, zArr[i]);
        }
    }

    @Override // oa4
    public final jac m0(int i, int i2) {
        return y(new m49(i, false));
    }

    public final long n(boolean z) {
        int i;
        long j = Long.MIN_VALUE;
        while (i < this.M.length) {
            if (!z) {
                t7d t7dVar = this.S;
                t7dVar.getClass();
                i = ((boolean[]) t7dVar.c)[i] ? 0 : i + 1;
            }
            j = Math.max(j, this.M[i].s());
        }
        return j;
    }

    public final boolean o() {
        return this.g0 != -9223372036854775807L;
    }

    @Override // qz6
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

    @Override // qz6
    public final void q(pz6 pz6Var, long j) {
        this.J = pz6Var;
        ur4 ur4Var = this.w;
        if (ur4Var == null) {
            this.F.e();
            B();
        } else {
            m0(0, 3).g(ur4Var);
            z(new yu5(-9223372036854775807L, new long[]{0}, new long[]{0}));
            A();
            this.g0 = j;
        }
    }

    @Override // qz6
    public final gac r() {
        f();
        return (gac) this.S.a;
    }

    @Override // iga
    public final boolean s(sg6 sg6Var) {
        if (this.j0) {
            return false;
        }
        j37 j37Var = this.y;
        if (j37Var.X() || this.h0) {
            return false;
        }
        if ((this.P || this.w != null) && this.c0 == 0) {
            return false;
        }
        boolean e = this.F.e();
        if (j37Var.c0()) {
            return e;
        }
        B();
        return true;
    }

    @Override // iga
    public final long t() {
        long j;
        boolean z;
        f();
        if (this.j0 || this.c0 == 0) {
            return Long.MIN_VALUE;
        }
        if (o()) {
            return this.g0;
        }
        if (this.Q) {
            int length = this.M.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                t7d t7dVar = this.S;
                if (((boolean[]) t7dVar.b)[i] && ((boolean[]) t7dVar.c)[i]) {
                    v0a v0aVar = this.M[i];
                    synchronized (v0aVar) {
                        z = v0aVar.z;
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
            j = n(false);
        }
        return j == Long.MIN_VALUE ? this.f0 : j;
    }

    @Override // iga
    public final void u(long j) {
        boolean z;
        if (this.c0 <= 0 || o()) {
            return;
        }
        boolean z2 = false;
        if (this.X != Long.MIN_VALUE) {
            f();
            boolean z3 = true;
            int i = 0;
            while (true) {
                v0a[] v0aVarArr = this.M;
                if (i >= v0aVarArr.length) {
                    break;
                }
                t7d t7dVar = this.S;
                if (((boolean[]) t7dVar.c)[i] && (((boolean[]) t7dVar.b)[i] || !this.Q)) {
                    v0a v0aVar = v0aVarArr[i];
                    synchronized (v0aVar) {
                        z = v0aVar.x != -1;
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

    public final void v() {
        xl7 a;
        long j = this.x;
        if (this.k0 || this.P || !this.O || this.T == null) {
            return;
        }
        boolean z = false;
        for (v0a v0aVar : this.M) {
            if (v0aVar.y() == null) {
                return;
            }
        }
        tt2 tt2Var = this.F;
        synchronized (tt2Var) {
            tt2Var.b = false;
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
            ur4 y = this.M[i2].y();
            y.getClass();
            int h = gm7.h(y.t);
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
        fac[] facVarArr = new fac[length];
        boolean[] zArr = new boolean[length];
        int i4 = 0;
        while (i4 < length) {
            ur4 y2 = this.M[i4].y();
            y2.getClass();
            String str = y2.t;
            boolean i5 = gm7.i(str);
            boolean z2 = (i5 || gm7.m(str)) ? true : z;
            zArr[i4] = z2;
            boolean z3 = z;
            this.Q |= z2;
            this.R = (j != -9223372036854775807L && length == 1 && gm7.k(str)) ? true : z3 ? 1 : 0;
            fr5 fr5Var = this.K;
            if (fr5Var != null) {
                int i6 = fr5Var.a;
                if (i5 || this.N[i4].b) {
                    xl7 xl7Var = y2.m;
                    if (xl7Var == null) {
                        vl7[] vl7VarArr = new vl7[1];
                        vl7VarArr[z3 ? 1 : 0] = fr5Var;
                        a = new xl7(vl7VarArr);
                    } else {
                        vl7[] vl7VarArr2 = new vl7[1];
                        vl7VarArr2[z3 ? 1 : 0] = fr5Var;
                        a = xl7Var.a(vl7VarArr2);
                    }
                    tr4 a2 = y2.a();
                    a2.l = a;
                    y2 = new ur4(a2);
                }
                if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                    tr4 a3 = y2.a();
                    a3.i = i6;
                    y2 = new ur4(a3);
                }
            }
            int x = this.c.x(y2);
            tr4 a4 = y2.a();
            a4.W = x;
            ur4 ur4Var = new ur4(a4);
            if (i4 != i3) {
                tr4 a5 = ur4Var.a();
                a5.m = Integer.toString(i3);
                ur4Var = new ur4(a5);
            }
            String num = Integer.toString(i4);
            ur4[] ur4VarArr = new ur4[1];
            ur4VarArr[z3 ? 1 : 0] = ur4Var;
            facVarArr[i4] = new fac(num, ur4VarArr);
            this.M[i4].K(this.X);
            i4++;
            z = z3 ? 1 : 0;
        }
        gac gacVar = new gac(facVarArr);
        t7d t7dVar = new t7d();
        t7dVar.a = gacVar;
        t7dVar.b = zArr;
        int i7 = gacVar.a;
        t7dVar.c = new boolean[i7];
        t7dVar.d = new boolean[i7];
        this.S = t7dVar;
        if (this.R && this.U == -9223372036854775807L) {
            this.U = j;
            this.T = new i49(this, this.T);
        }
        this.h.v(this.U, this.T, this.V);
        this.P = true;
        pz6 pz6Var = this.J;
        pz6Var.getClass();
        pz6Var.a(this);
    }

    public final void w(int i) {
        f();
        t7d t7dVar = this.S;
        boolean[] zArr = (boolean[]) t7dVar.d;
        if (zArr[i]) {
            return;
        }
        ur4 ur4Var = ((gac) t7dVar.a).a(i).d[0];
        this.e.i(gm7.h(ur4Var.t), ur4Var, 0, null, this.f0);
        zArr[i] = true;
    }

    public final void x(int i) {
        f();
        if (this.h0) {
            if ((!this.Q || ((boolean[]) this.S.b)[i]) && !this.M[i].A(false)) {
                this.g0 = 0L;
                this.h0 = false;
                this.Z = true;
                this.f0 = 0L;
                this.i0 = 0;
                for (v0a v0aVar : this.M) {
                    v0aVar.G(false);
                }
                pz6 pz6Var = this.J;
                pz6Var.getClass();
                pz6Var.o(this);
            }
        }
    }

    @Override // oa4
    public final void x0(w6a w6aVar) {
        this.I.post(new rz8(this, w6aVar, (byte) 7));
    }

    public final jac y(m49 m49Var) {
        int length = this.M.length;
        for (int i = 0; i < length; i++) {
            if (m49Var.equals(this.N[i])) {
                return this.M[i];
            }
        }
        if (this.O) {
            ood.f("ProgressiveMediaPeriod", "Extractor added new track (id=" + m49Var.a + ") after finishing tracks.");
            return new zq3();
        }
        v0a v0aVar = new v0a(this.n, this.c, this.f);
        j49 j49Var = new j49(v0aVar);
        v0aVar.f = this;
        int i2 = length + 1;
        m49[] m49VarArr = (m49[]) Arrays.copyOf(this.N, i2);
        m49VarArr[length] = m49Var;
        String str = wkc.a;
        this.N = m49VarArr;
        v0a[] v0aVarArr = (v0a[]) Arrays.copyOf(this.M, i2);
        v0aVarArr[length] = v0aVar;
        this.M = v0aVarArr;
        j49[] j49VarArr = (j49[]) Arrays.copyOf(this.L, i2);
        j49VarArr[length] = j49Var;
        this.L = j49VarArr;
        return j49Var;
    }

    public final void z(w6a w6aVar) {
        this.T = this.K == null ? w6aVar : new yd0(-9223372036854775807L);
        this.U = w6aVar.h();
        boolean z = !this.e0 && w6aVar.h() == -9223372036854775807L;
        this.V = z;
        this.W = z ? (byte) 7 : (byte) 1;
        if (this.P) {
            this.h.v(this.U, w6aVar, z);
        } else {
            v();
        }
    }
}
