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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class l69 implements m17, zb4, kh6, oh6, v2a {
    public static final Map o0;
    public static final et4 p0;
    public final d57 H;
    public final rt2 I;
    public final f69 J;
    public final f69 K;
    public final Handler L;
    public l17 M;
    public hs5 N;
    public h69[] O;
    public w2a[] P;
    public k69[] Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public zia V;
    public b9a W;
    public long X;
    public boolean Y;
    public byte Z;
    public final Uri a;
    public long a0 = Long.MIN_VALUE;
    public final i93 b;
    public boolean b0;
    public final fv3 c;
    public boolean c0;
    public final d8i d;
    public boolean d0;
    public final wq e;
    public boolean e0;
    public final cv3 f;
    public int f0;
    public final ArrayList g0;
    public final n69 h;
    public boolean h0;
    public long i0;
    public long j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public final cl2 n;
    public boolean n0;
    public final String r;
    public final long s;
    public final et4 w;
    public final long x;
    public final d57 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        o0 = DesugarCollections.unmodifiableMap(hashMap);
        dt4 dt4Var = new dt4();
        dt4Var.a = "icy";
        dt4Var.s = xn7.n("application/x-icy");
        p0 = new et4(dt4Var);
    }

    public l69(Uri uri, i93 i93Var, d57 d57Var, fv3 fv3Var, cv3 cv3Var, d8i d8iVar, wq wqVar, n69 n69Var, cl2 cl2Var, String str, int i, et4 et4Var, long j, oj9 oj9Var) {
        this.a = uri;
        this.b = i93Var;
        this.c = fv3Var;
        this.f = cv3Var;
        this.d = d8iVar;
        this.e = wqVar;
        this.h = n69Var;
        this.n = cl2Var;
        this.r = str;
        this.s = i;
        this.w = et4Var;
        this.y = oj9Var != null ? new d57((Object) oj9Var, (byte) 5) : new d57("ProgressiveMediaPeriod");
        this.H = d57Var;
        this.x = j;
        this.I = new rt2();
        this.J = new f69(this, (byte) 1);
        this.K = new f69(this, (byte) 2);
        this.L = lbf.r(null);
        this.Q = new k69[0];
        this.P = new w2a[0];
        this.O = new h69[0];
        this.g0 = new ArrayList();
        this.j0 = -9223372036854775807L;
        this.Z = (byte) 1;
    }

    public final void A(b9a b9aVar) {
        this.W = this.N == null ? b9aVar : new pe0(-9223372036854775807L);
        this.X = b9aVar.h();
        boolean z = !this.h0 && b9aVar.h() == -9223372036854775807L;
        this.Y = z;
        this.Z = z ? (byte) 7 : (byte) 1;
        if (this.S) {
            this.h.v(this.X, b9aVar, z);
        } else {
            w();
        }
    }

    public final void B() {
        i69 i69Var = new i69(this, this.a, this.b, this.H, this, this.I);
        if (this.S) {
            wyh.q(p());
            long j = this.a0;
            if (j == Long.MIN_VALUE) {
                j = this.X;
            }
            if (j != -9223372036854775807L && this.j0 > j) {
                this.m0 = true;
                this.j0 = -9223372036854775807L;
                return;
            }
            b9a b9aVar = this.W;
            b9aVar.getClass();
            long j2 = b9aVar.f(this.j0).a.b;
            long j3 = this.j0;
            i69Var.h.a = j2;
            i69Var.s = j3;
            i69Var.r = true;
            i69Var.y = false;
            for (w2a w2aVar : this.P) {
                w2aVar.t = this.j0;
            }
            this.j0 = -9223372036854775807L;
        }
        this.l0 = e();
        this.y.q0(i69Var, this, this.d.f(this.Z));
    }

    public final boolean C() {
        return this.c0 || p();
    }

    @Override // kh6
    public final void E(nh6 nh6Var, long j, long j2) {
        i69 i69Var = (i69) nh6Var;
        if (this.X == -9223372036854775807L && this.W != null) {
            long o = o(true);
            long j3 = o == Long.MIN_VALUE ? 0L : o + 10000;
            this.X = j3;
            this.h.v(j3, this.W, this.Y);
        }
        vbb vbbVar = i69Var.c;
        hh6 hh6Var = new hh6(i69Var.a, i69Var.w, j);
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        this.d.getClass();
        this.e.r(ih6Var, 1, -1, null, 0, null, i69Var.s, this.X);
        this.m0 = true;
        l17 l17Var = this.M;
        l17Var.getClass();
        l17Var.p(this);
    }

    @Override // kh6
    public final void R(nh6 nh6Var, long j, long j2, int i) {
        i69 i69Var = (i69) nh6Var;
        vbb vbbVar = i69Var.c;
        hh6 hh6Var = new hh6(i69Var.a, i69Var.w, j);
        if (i != 0) {
            hh6Var.d = vbbVar.c;
            hh6Var.e = vbbVar.d;
            hh6Var.f = j2;
            hh6Var.g = vbbVar.b;
        }
        this.e.v(new ih6(hh6Var), 1, -1, null, 0, null, i69Var.s, this.X, i);
    }

    @Override // zb4
    public final e0f Z0(int i, int i2) {
        return z(new k69(i, false));
    }

    @Override // v2a
    public final void a() {
        this.L.post(this.J);
    }

    @Override // m17
    public final long b(long j) {
        this.a0 = j;
        for (w2a w2aVar : this.P) {
            w2aVar.K(j);
        }
        return j;
    }

    @Override // oh6
    public final void c() {
        for (w2a w2aVar : this.P) {
            w2aVar.G(true);
            zu3 zu3Var = w2aVar.h;
            if (zu3Var != null) {
                zu3Var.c(w2aVar.e);
                w2aVar.h = null;
                w2aVar.g = null;
            }
        }
        d57 d57Var = this.H;
        xb4 xb4Var = (xb4) d57Var.c;
        if (xb4Var != null) {
            xb4Var.release();
            d57Var.c = null;
        }
        d57Var.d = null;
    }

    public final void d() {
        wyh.q(this.S);
        this.V.getClass();
        this.W.getClass();
    }

    public final int e() {
        int i = 0;
        for (w2a w2aVar : this.P) {
            i += w2aVar.z();
        }
        return i;
    }

    @Override // iia
    public final boolean f() {
        boolean z;
        if (this.m0 || !this.y.T()) {
            return false;
        }
        rt2 rt2Var = this.I;
        synchronized (rt2Var) {
            z = rt2Var.b;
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
    /* JADX WARN: Type inference failed for: r8v18, types: [java.lang.Object, ta7] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // m17
    public final long g(sa4[] sa4VarArr, boolean[] zArr, y2a[] y2aVarArr, boolean[] zArr2, long j) {
        int i;
        ?? r9;
        ArrayList arrayList;
        boolean[] zArr3;
        b0f b0fVar;
        sa4 sa4Var;
        sa4[] sa4VarArr2 = sa4VarArr;
        long j2 = j;
        d();
        zia ziaVar = this.V;
        b0f b0fVar2 = (b0f) ziaVar.b;
        boolean[] zArr4 = (boolean[]) ziaVar.d;
        int i2 = this.f0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = 1;
            if (i4 >= sa4VarArr2.length) {
                r9 = false;
                break;
            }
            sa4 sa4Var2 = sa4VarArr2[i4];
            if (sa4Var2 != null && Objects.equals(b0fVar2.a(b0fVar2.b(sa4Var2.c())).d[0].t, "application/x-itut-t35")) {
                r9 = true;
                break;
            }
            i4++;
        }
        int i5 = 0;
        while (true) {
            int length = sa4VarArr2.length;
            arrayList = this.g0;
            if (i5 >= length) {
                break;
            }
            y2a y2aVar = y2aVarArr[i5];
            if (y2aVar != null && (sa4VarArr2[i5] == null || !zArr[i5] || (r9 != false && (y2aVar instanceof ta7)))) {
                if (y2aVar instanceof ta7) {
                    ta7 ta7Var = (ta7) y2aVar;
                    arrayList.remove(ta7Var);
                    int i6 = ta7Var.a.a;
                    wyh.q(zArr4[i6]);
                    this.f0--;
                    zArr4[i6] = false;
                    int i7 = ta7Var.b.a;
                    wyh.q(zArr4[i7]);
                    this.f0--;
                    zArr4[i7] = false;
                } else {
                    int i8 = ((j69) y2aVar).a;
                    wyh.q(zArr4[i8]);
                    this.f0--;
                    zArr4[i8] = false;
                }
                y2aVarArr[i5] = null;
            }
            i5++;
        }
        boolean z = !this.b0 ? j2 == 0 || this.U : i2 != 0;
        int i9 = 0;
        boolean z2 = false;
        while (i9 < sa4VarArr2.length) {
            if (y2aVarArr[i9] != null || (sa4Var = sa4VarArr2[i9]) == null) {
                zArr3 = zArr4;
                b0fVar = b0fVar2;
            } else {
                wyh.q(sa4Var.length() == i ? i : i3);
                wyh.q(sa4Var.j(i3) == 0 ? i : i3);
                int b = b0fVar2.b(sa4Var.c());
                wyh.q(!zArr4[b]);
                boolean z3 = i;
                this.f0++;
                zArr4[b] = z3;
                z2 |= sa4Var.n().z;
                int i10 = i3;
                j69 j69Var = new j69(this, b, sa4Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && r9 == false && xn7.m(sa4Var.n().t)) {
                    int i11 = i10;
                    while (i11 < b0fVar2.a) {
                        if (mm2.f(b0fVar2.a(i11).d[i10])) {
                            wyh.q(!zArr4[i11]);
                            this.f0++;
                            zArr4[i11] = z3;
                            zArr3 = zArr4;
                            b0fVar = b0fVar2;
                            ?? ta7Var2 = new ta7(j69Var, new j69(this, i11, i10), sa4Var.n());
                            arrayList.add(ta7Var2);
                            j69Var = ta7Var2;
                            break;
                        }
                        i11++;
                        i10 = 0;
                    }
                }
                zArr3 = zArr4;
                b0fVar = b0fVar2;
                y2aVarArr[i9] = j69Var;
                zArr2[i9] = z3;
                if (!z) {
                    w2a w2aVar = this.P[b];
                    z = (w2aVar.v() == 0 || w2aVar.J(j2, z3)) ? false : true;
                }
            }
            i9++;
            sa4VarArr2 = sa4VarArr;
            zArr4 = zArr3;
            b0fVar2 = b0fVar;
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
            d57 d57Var = this.y;
            if (d57Var.T()) {
                for (w2a w2aVar2 : this.P) {
                    w2aVar2.l();
                }
                d57Var.v();
            } else {
                boolean z4 = false;
                this.m0 = false;
                w2a[] w2aVarArr = this.P;
                int length2 = w2aVarArr.length;
                int i12 = 0;
                while (i12 < length2) {
                    w2aVarArr[i12].G(z4);
                    i12++;
                    z4 = false;
                }
            }
        } else if (z) {
            j2 = m(j2);
            for (int i13 = 0; i13 < y2aVarArr.length; i13++) {
                y2a y2aVar2 = y2aVarArr[i13];
                if (y2aVar2 != null) {
                    zArr2[i13] = true;
                    if (y2aVar2 instanceof ta7) {
                        ta7 ta7Var3 = (ta7) y2aVar2;
                        ta7Var3.e.clear();
                        ta7Var3.h = null;
                        ta7Var3.n = -9223372036854775807L;
                        ta7Var3.r = false;
                        ta7Var3.s = false;
                        ta7Var3.d.clear();
                    }
                }
            }
        }
        this.b0 = true;
        return j2;
    }

    @Override // m17
    public final void h() {
        this.e0 = true;
    }

    @Override // zb4
    public final void h1(b9a b9aVar) {
        this.L.post(new zw8(this, b9aVar, (byte) 27));
    }

    @Override // kh6
    public final void i(nh6 nh6Var, long j, long j2, boolean z) {
        i69 i69Var = (i69) nh6Var;
        vbb vbbVar = i69Var.c;
        hh6 hh6Var = new hh6(i69Var.a, i69Var.w, j);
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        this.d.getClass();
        this.e.o(ih6Var, 1, -1, null, 0, null, i69Var.s, this.X);
        if (z) {
            return;
        }
        for (w2a w2aVar : this.P) {
            w2aVar.G(false);
        }
        if (this.f0 > 0) {
            l17 l17Var = this.M;
            l17Var.getClass();
            l17Var.p(this);
        }
    }

    @Override // iia
    public final long j() {
        return u();
    }

    @Override // m17
    public final long k(long j, c9a c9aVar) {
        d();
        if (!this.W.d()) {
            return 0L;
        }
        a9a f = this.W.f(j);
        return c9aVar.a(j, f.a.a, f.b.a);
    }

    @Override // m17
    public final void l() {
        int f = this.d.f(this.Z);
        d57 d57Var = this.y;
        IOException iOException = (IOException) d57Var.d;
        if (iOException != null) {
            throw iOException;
        }
        mh6 mh6Var = (mh6) d57Var.c;
        if (mh6Var != null) {
            if (f == Integer.MIN_VALUE) {
                f = mh6Var.a;
            }
            IOException iOException2 = mh6Var.e;
            if (iOException2 != null && mh6Var.f > f) {
                throw iOException2;
            }
        }
        if (this.m0 && !this.S) {
            throw u88.a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // m17
    public final long m(long j) {
        int i;
        ArrayList arrayList = this.g0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ta7 ta7Var = (ta7) obj;
            ta7Var.e.clear();
            ta7Var.h = null;
            ta7Var.n = -9223372036854775807L;
            ta7Var.r = false;
            ta7Var.s = false;
            ta7Var.d.clear();
        }
        d();
        boolean[] zArr = (boolean[]) this.V.c;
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
        d57 d57Var = this.y;
        if (b != 7 && (this.m0 || d57Var.T())) {
            int length = this.P.length;
            for (int i3 = 0; i3 < length; i3++) {
                w2a w2aVar = this.P[i3];
                if (!this.O[i3].d.get()) {
                    if (this.U) {
                        w2aVar.I(w2aVar.q);
                    } else {
                        long r = w2aVar.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = w2aVar.q) == 0 && z) {
                            w2aVar.I(i);
                        } else if (w2aVar.J(j, this.m0)) {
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
        if (d57Var.T()) {
            for (w2a w2aVar2 : this.P) {
                w2aVar2.l();
            }
            d57Var.v();
            return j;
        }
        d57Var.d = null;
        for (w2a w2aVar3 : this.P) {
            w2aVar3.G(false);
        }
        return j;
    }

    @Override // m17
    public final void n(long j) {
        if (this.U) {
            return;
        }
        d();
        if (p()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.V.d;
        int length = this.P.length;
        for (int i = 0; i < length; i++) {
            this.P[i].k(j, zArr[i]);
        }
    }

    public final long o(boolean z) {
        int i;
        long j = Long.MIN_VALUE;
        while (i < this.P.length) {
            if (!z) {
                zia ziaVar = this.V;
                ziaVar.getClass();
                i = ((boolean[]) ziaVar.d)[i] ? 0 : i + 1;
            }
            j = Math.max(j, this.P[i].s());
        }
        return j;
    }

    @Override // kh6
    public final lh6 o0(nh6 nh6Var, long j, long j2, IOException iOException, int i) {
        long min;
        lh6 lh6Var;
        b9a b9aVar;
        i69 i69Var = (i69) nh6Var;
        vbb vbbVar = i69Var.c;
        hh6 hh6Var = new hh6(i69Var.a, i69Var.w, j);
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        String str = lbf.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof u88) || (th instanceof FileNotFoundException) || (th instanceof zo5) || (th instanceof ph6) || ((th instanceof l93) && ((l93) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            lh6Var = d57.H;
        } else {
            int e = e();
            int i2 = e > this.l0 ? 1 : 0;
            if (this.h0 || !((b9aVar = this.W) == null || b9aVar.h() == -9223372036854775807L)) {
                this.l0 = e;
            } else if (!this.S || C()) {
                this.c0 = this.S;
                this.i0 = 0L;
                this.l0 = 0;
                for (w2a w2aVar : this.P) {
                    w2aVar.G(false);
                }
                i69Var.h.a = 0L;
                i69Var.s = 0L;
                i69Var.r = true;
                i69Var.y = false;
            } else {
                this.k0 = true;
                lh6Var = d57.y;
            }
            lh6Var = new lh6(i2, min);
        }
        this.e.s(ih6Var, 1, -1, null, 0, null, i69Var.s, this.X, iOException, !lh6Var.a());
        return lh6Var;
    }

    public final boolean p() {
        return this.j0 != -9223372036854775807L;
    }

    @Override // m17
    public final long q() {
        if (!this.e0 && this.d0) {
            this.d0 = false;
            return this.i0;
        }
        if (!this.c0) {
            return -9223372036854775807L;
        }
        if (!this.m0 && e() <= this.l0) {
            return -9223372036854775807L;
        }
        this.c0 = false;
        return this.i0;
    }

    @Override // m17
    public final void r(l17 l17Var, long j) {
        this.M = l17Var;
        et4 et4Var = this.w;
        if (et4Var == null) {
            this.I.e();
            B();
        } else {
            Z0(0, 3).g(et4Var);
            A(new dw5(-9223372036854775807L, new long[]{0}, new long[]{0}));
            z0();
            this.j0 = j;
        }
    }

    @Override // m17
    public final b0f s() {
        d();
        return (b0f) this.V.b;
    }

    @Override // iia
    public final boolean t(wh6 wh6Var) {
        if (this.m0) {
            return false;
        }
        d57 d57Var = this.y;
        if (d57Var.Q() || this.k0) {
            return false;
        }
        if ((this.S || this.w != null) && this.f0 == 0) {
            return false;
        }
        boolean e = this.I.e();
        if (d57Var.T()) {
            return e;
        }
        B();
        return true;
    }

    @Override // iia
    public final long u() {
        long j;
        boolean z;
        d();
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
                zia ziaVar = this.V;
                if (((boolean[]) ziaVar.c)[i] && ((boolean[]) ziaVar.d)[i]) {
                    w2a w2aVar = this.P[i];
                    synchronized (w2aVar) {
                        z = w2aVar.z;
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
            j = o(false);
        }
        return j == Long.MIN_VALUE ? this.i0 : j;
    }

    @Override // iia
    public final void v(long j) {
        boolean z;
        if (this.f0 <= 0 || p()) {
            return;
        }
        boolean z2 = false;
        if (this.a0 != Long.MIN_VALUE) {
            d();
            boolean z3 = true;
            int i = 0;
            while (true) {
                w2a[] w2aVarArr = this.P;
                if (i >= w2aVarArr.length) {
                    break;
                }
                zia ziaVar = this.V;
                if (((boolean[]) ziaVar.d)[i] && (((boolean[]) ziaVar.c)[i] || !this.T)) {
                    w2a w2aVar = w2aVarArr[i];
                    synchronized (w2aVar) {
                        z = w2aVar.x != -1;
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

    public final void w() {
        long j;
        if (this.n0 || this.S || !this.R || this.W == null) {
            return;
        }
        for (w2a w2aVar : this.P) {
            if (w2aVar.y() == null) {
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
            et4 y = this.P[i2].y();
            y.getClass();
            int h = xn7.h(y.t);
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
        a0f[] a0fVarArr = new a0f[length];
        boolean[] zArr = new boolean[length];
        int i4 = 0;
        while (true) {
            j = this.x;
            if (i4 >= length) {
                break;
            }
            et4 y2 = this.P[i4].y();
            y2.getClass();
            String str = y2.t;
            boolean i5 = xn7.i(str);
            boolean z = i5 || xn7.m(str);
            zArr[i4] = z;
            this.T |= z;
            this.U = j != -9223372036854775807L && length == 1 && xn7.k(str);
            hs5 hs5Var = this.N;
            if (hs5Var != null) {
                int i6 = hs5Var.a;
                if (i5 || this.Q[i4].b) {
                    on7 on7Var = y2.m;
                    on7 on7Var2 = on7Var == null ? new on7(hs5Var) : on7Var.a(hs5Var);
                    dt4 a = y2.a();
                    a.l = on7Var2;
                    y2 = new et4(a);
                }
                if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                    dt4 a2 = y2.a();
                    a2.i = i6;
                    y2 = new et4(a2);
                }
            }
            int v = this.c.v(y2);
            dt4 a3 = y2.a();
            a3.W = v;
            et4 et4Var = new et4(a3);
            if (i4 != i3) {
                dt4 a4 = et4Var.a();
                a4.m = Integer.toString(i3);
                et4Var = new et4(a4);
            }
            a0fVarArr[i4] = new a0f(Integer.toString(i4), et4Var);
            this.P[i4].K(this.a0);
            i4++;
        }
        this.V = new zia(new b0f(a0fVarArr), zArr);
        if (this.U && this.X == -9223372036854775807L) {
            this.X = j;
            this.W = new g69(this, this.W);
        }
        this.h.v(this.X, this.W, this.Y);
        this.S = true;
        l17 l17Var = this.M;
        l17Var.getClass();
        l17Var.d(this);
    }

    public final void x(int i) {
        d();
        zia ziaVar = this.V;
        boolean[] zArr = (boolean[]) ziaVar.e;
        if (zArr[i]) {
            return;
        }
        et4 et4Var = ((b0f) ziaVar.b).a(i).d[0];
        this.e.i(xn7.h(et4Var.t), et4Var, 0, null, this.i0);
        zArr[i] = true;
    }

    public final void y(int i) {
        d();
        if (this.k0) {
            if ((!this.T || ((boolean[]) this.V.c)[i]) && !this.P[i].A(false)) {
                this.j0 = 0L;
                this.k0 = false;
                this.c0 = true;
                this.i0 = 0L;
                this.l0 = 0;
                for (w2a w2aVar : this.P) {
                    w2aVar.G(false);
                }
                l17 l17Var = this.M;
                l17Var.getClass();
                l17Var.p(this);
            }
        }
    }

    public final e0f z(k69 k69Var) {
        int length = this.P.length;
        for (int i = 0; i < length; i++) {
            if (k69Var.equals(this.Q[i])) {
                return this.P[i];
            }
        }
        if (this.R) {
            tgg.g("ProgressiveMediaPeriod", "Extractor added new track (id=" + k69Var.a + ") after finishing tracks.");
            return new fs3();
        }
        w2a w2aVar = new w2a(this.n, this.c, this.f);
        h69 h69Var = new h69(w2aVar);
        w2aVar.f = this;
        int i2 = length + 1;
        k69[] k69VarArr = (k69[]) Arrays.copyOf(this.Q, i2);
        k69VarArr[length] = k69Var;
        String str = lbf.a;
        this.Q = k69VarArr;
        w2a[] w2aVarArr = (w2a[]) Arrays.copyOf(this.P, i2);
        w2aVarArr[length] = w2aVar;
        this.P = w2aVarArr;
        h69[] h69VarArr = (h69[]) Arrays.copyOf(this.O, i2);
        h69VarArr[length] = h69Var;
        this.O = h69VarArr;
        return h69Var;
    }

    @Override // zb4
    public final void z0() {
        this.R = true;
        this.L.post(this.J);
    }
}
