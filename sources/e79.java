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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class e79 implements h17, bb4, sh6, wh6, q3a {
    public static final Map l0;
    public static final is4 m0;
    public final b57 E;
    public final cu2 F;
    public final y69 G;
    public final y69 H;
    public final Handler I;
    public g17 J;
    public ps5 K;
    public a79[] L;
    public r3a[] M;
    public d79[] N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public xcd S;
    public v9a T;
    public long U;
    public boolean V;
    public byte W;
    public final long X = Long.MIN_VALUE;
    public boolean Y;
    public boolean Z;
    public final Uri a;
    public boolean a0;
    public final x93 b;
    public boolean b0;
    public final qu3 c;
    public int c0;
    public final llf d;
    public final ArrayList d0;
    public final kq e;
    public boolean e0;
    public final nu3 f;
    public long f0;
    public long g0;
    public final g79 h;
    public boolean h0;
    public int i0;
    public boolean j0;
    public boolean k0;
    public final ue3 n;
    public final String r;
    public final long s;
    public final is4 w;
    public final long x;
    public final b57 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        l0 = DesugarCollections.unmodifiableMap(hashMap);
        hs4 hs4Var = new hs4();
        hs4Var.a = "icy";
        hs4Var.s = yn7.n("application/x-icy");
        m0 = new is4(hs4Var);
    }

    public e79(Uri uri, x93 x93Var, b57 b57Var, qu3 qu3Var, nu3 nu3Var, llf llfVar, kq kqVar, g79 g79Var, ue3 ue3Var, String str, int i, is4 is4Var, long j, ok9 ok9Var) {
        this.a = uri;
        this.b = x93Var;
        this.c = qu3Var;
        this.f = nu3Var;
        this.d = llfVar;
        this.e = kqVar;
        this.h = g79Var;
        this.n = ue3Var;
        this.r = str;
        this.s = i;
        this.w = is4Var;
        this.y = ok9Var != null ? new b57((Object) ok9Var, (byte) 5) : new b57("ProgressiveMediaPeriod");
        this.E = b57Var;
        this.x = j;
        this.F = new cu2();
        this.G = new y69(this, (byte) 1);
        this.H = new y69(this, (byte) 2);
        this.I = spc.q(null);
        this.N = new d79[0];
        this.M = new r3a[0];
        this.L = new a79[0];
        this.d0 = new ArrayList();
        this.g0 = -9223372036854775807L;
        this.W = (byte) 1;
    }

    public final wec A(d79 d79Var) {
        int length = this.M.length;
        for (int i = 0; i < length; i++) {
            if (d79Var.equals(this.N[i])) {
                return this.M[i];
            }
        }
        if (this.O) {
            rtd.f("ProgressiveMediaPeriod", "Extractor added new track (id=" + d79Var.a + ") after finishing tracks.");
            return new sr3();
        }
        r3a r3aVar = new r3a(this.n, this.c, this.f);
        a79 a79Var = new a79(r3aVar);
        r3aVar.f = this;
        int i2 = length + 1;
        d79[] d79VarArr = (d79[]) Arrays.copyOf(this.N, i2);
        d79VarArr[length] = d79Var;
        String str = spc.a;
        this.N = d79VarArr;
        r3a[] r3aVarArr = (r3a[]) Arrays.copyOf(this.M, i2);
        r3aVarArr[length] = r3aVar;
        this.M = r3aVarArr;
        a79[] a79VarArr = (a79[]) Arrays.copyOf(this.L, i2);
        a79VarArr[length] = a79Var;
        this.L = a79VarArr;
        return a79Var;
    }

    public final void B(v9a v9aVar) {
        this.T = this.K == null ? v9aVar : new zd0(-9223372036854775807L);
        this.U = v9aVar.h();
        boolean z = !this.e0 && v9aVar.h() == -9223372036854775807L;
        this.V = z;
        this.W = z ? (byte) 7 : (byte) 1;
        if (this.P) {
            this.h.v(this.U, v9aVar, z);
        } else {
            x();
        }
    }

    public final void C() {
        b79 b79Var = new b79(this, this.a, this.b, this.E, this, this.F);
        if (this.P) {
            vaf.p(r());
            long j = this.X;
            if (j == Long.MIN_VALUE) {
                j = this.U;
            }
            if (j != -9223372036854775807L && this.g0 > j) {
                this.j0 = true;
                this.g0 = -9223372036854775807L;
                return;
            }
            v9a v9aVar = this.T;
            v9aVar.getClass();
            long j2 = v9aVar.f(this.g0).a.b;
            long j3 = this.g0;
            b79Var.h.a = j2;
            b79Var.s = j3;
            b79Var.r = true;
            b79Var.y = false;
            for (r3a r3aVar : this.M) {
                r3aVar.t = this.g0;
            }
            this.g0 = -9223372036854775807L;
        }
        this.i0 = j();
        this.y.x0(b79Var, this, this.d.v3(this.W));
    }

    public final boolean D() {
        return this.Z || r();
    }

    @Override // sh6
    public final th6 K(vh6 vh6Var, long j, long j2, IOException iOException, int i) {
        long min;
        th6 th6Var;
        v9a v9aVar;
        b79 b79Var = (b79) vh6Var;
        udb udbVar = b79Var.c;
        ph6 ph6Var = new ph6(b79Var.a, b79Var.w, j);
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        String str = spc.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof p88) || (th instanceof FileNotFoundException) || (th instanceof hp5) || (th instanceof xh6) || ((th instanceof aa3) && ((aa3) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            th6Var = b57.E;
        } else {
            int j3 = j();
            int i2 = j3 > this.i0 ? 1 : 0;
            if (this.e0 || !((v9aVar = this.T) == null || v9aVar.h() == -9223372036854775807L)) {
                this.i0 = j3;
            } else if (!this.P || D()) {
                this.Z = this.P;
                this.f0 = 0L;
                this.i0 = 0;
                for (r3a r3aVar : this.M) {
                    r3aVar.G(false);
                }
                b79Var.h.a = 0L;
                b79Var.s = 0L;
                b79Var.r = true;
                b79Var.y = false;
            } else {
                this.h0 = true;
                th6Var = b57.y;
            }
            th6Var = new th6(i2, min);
        }
        this.e.s(qh6Var, 1, -1, null, 0, null, b79Var.s, this.U, iOException, !th6Var.a());
        return th6Var;
    }

    @Override // q3a
    public final void a() {
        this.I.post(this.G);
    }

    @Override // wh6
    public final void b() {
        for (r3a r3aVar : this.M) {
            r3aVar.G(true);
            ku3 ku3Var = r3aVar.h;
            if (ku3Var != null) {
                ku3Var.c(r3aVar.e);
                r3aVar.h = null;
                r3aVar.g = null;
            }
        }
        b57 b57Var = this.E;
        za4 za4Var = (za4) b57Var.c;
        if (za4Var != null) {
            za4Var.release();
            b57Var.c = null;
        }
        b57Var.d = null;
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
    @Override // h17
    public final long c(aa4[] aa4VarArr, boolean[] zArr, t3a[] t3aVarArr, boolean[] zArr2, long j) {
        int i;
        ?? r9;
        ArrayList arrayList;
        boolean[] zArr3;
        tec tecVar;
        aa4 aa4Var;
        aa4[] aa4VarArr2 = aa4VarArr;
        long j2 = j;
        f();
        xcd xcdVar = this.S;
        tec tecVar2 = (tec) xcdVar.a;
        boolean[] zArr4 = (boolean[]) xcdVar.c;
        int i2 = this.c0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = 1;
            if (i4 >= aa4VarArr2.length) {
                r9 = false;
                break;
            }
            aa4 aa4Var2 = aa4VarArr2[i4];
            if (aa4Var2 != null && Objects.equals(tecVar2.a(tecVar2.b(aa4Var2.c())).d[0].t, "application/x-itut-t35")) {
                r9 = true;
                break;
            }
            i4++;
        }
        int i5 = 0;
        while (true) {
            int length = aa4VarArr2.length;
            arrayList = this.d0;
            if (i5 >= length) {
                break;
            }
            t3a t3aVar = t3aVarArr[i5];
            if (t3aVar != null && (aa4VarArr2[i5] == null || !zArr[i5] || (r9 != false && (t3aVar instanceof ta7)))) {
                if (t3aVar instanceof ta7) {
                    ta7 ta7Var = (ta7) t3aVar;
                    arrayList.remove(ta7Var);
                    int i6 = ta7Var.a.a;
                    vaf.p(zArr4[i6]);
                    this.c0--;
                    zArr4[i6] = false;
                    int i7 = ta7Var.b.a;
                    vaf.p(zArr4[i7]);
                    this.c0--;
                    zArr4[i7] = false;
                } else {
                    int i8 = ((c79) t3aVar).a;
                    vaf.p(zArr4[i8]);
                    this.c0--;
                    zArr4[i8] = false;
                }
                t3aVarArr[i5] = null;
            }
            i5++;
        }
        boolean z = !this.Y ? j2 == 0 || this.R : i2 != 0;
        int i9 = 0;
        boolean z2 = false;
        while (i9 < aa4VarArr2.length) {
            if (t3aVarArr[i9] != null || (aa4Var = aa4VarArr2[i9]) == null) {
                zArr3 = zArr4;
                tecVar = tecVar2;
            } else {
                vaf.p(aa4Var.length() == i ? i : i3);
                vaf.p(aa4Var.j(i3) == 0 ? i : i3);
                int b = tecVar2.b(aa4Var.c());
                vaf.p(!zArr4[b]);
                boolean z3 = i;
                this.c0++;
                zArr4[b] = z3;
                z2 |= aa4Var.n().z;
                int i10 = i3;
                c79 c79Var = new c79(this, b, aa4Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && r9 == false && yn7.m(aa4Var.n().t)) {
                    int i11 = i10;
                    while (i11 < tecVar2.a) {
                        if (bn2.e(tecVar2.a(i11).d[i10])) {
                            vaf.p(!zArr4[i11]);
                            this.c0++;
                            zArr4[i11] = z3;
                            zArr3 = zArr4;
                            tecVar = tecVar2;
                            ?? ta7Var2 = new ta7(c79Var, new c79(this, i11, i10), aa4Var.n());
                            arrayList.add(ta7Var2);
                            c79Var = ta7Var2;
                            break;
                        }
                        i11++;
                        i10 = 0;
                    }
                }
                zArr3 = zArr4;
                tecVar = tecVar2;
                t3aVarArr[i9] = c79Var;
                zArr2[i9] = z3;
                if (!z) {
                    r3a r3aVar = this.M[b];
                    z = (r3aVar.v() == 0 || r3aVar.J(j2, z3)) ? false : true;
                }
            }
            i9++;
            aa4VarArr2 = aa4VarArr;
            zArr4 = zArr3;
            tecVar2 = tecVar;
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
            b57 b57Var = this.y;
            if (b57Var.a0()) {
                for (r3a r3aVar2 : this.M) {
                    r3aVar2.l();
                }
                b57Var.n();
            } else {
                boolean z4 = false;
                this.j0 = false;
                r3a[] r3aVarArr = this.M;
                int length2 = r3aVarArr.length;
                int i12 = 0;
                while (i12 < length2) {
                    r3aVarArr[i12].G(z4);
                    i12++;
                    z4 = false;
                }
            }
        } else if (z) {
            j2 = l(j2);
            for (int i13 = 0; i13 < t3aVarArr.length; i13++) {
                t3a t3aVar2 = t3aVarArr[i13];
                if (t3aVar2 != null) {
                    zArr2[i13] = true;
                    if (t3aVar2 instanceof ta7) {
                        ta7 ta7Var3 = (ta7) t3aVar2;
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
        this.Y = true;
        return j2;
    }

    @Override // sh6
    public final void d(vh6 vh6Var, long j, long j2, boolean z) {
        b79 b79Var = (b79) vh6Var;
        udb udbVar = b79Var.c;
        ph6 ph6Var = new ph6(b79Var.a, b79Var.w, j);
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        this.d.getClass();
        this.e.p(qh6Var, 1, -1, null, 0, null, b79Var.s, this.U);
        if (z) {
            return;
        }
        for (r3a r3aVar : this.M) {
            r3aVar.G(false);
        }
        if (this.c0 > 0) {
            g17 g17Var = this.J;
            g17Var.getClass();
            g17Var.f(this);
        }
    }

    @Override // h17
    public final void e() {
        this.b0 = true;
    }

    public final void f() {
        vaf.p(this.P);
        this.S.getClass();
        this.T.getClass();
    }

    @Override // hja
    public final boolean g() {
        boolean z;
        if (this.j0 || !this.y.a0()) {
            return false;
        }
        cu2 cu2Var = this.F;
        synchronized (cu2Var) {
            z = cu2Var.b;
        }
        return z;
    }

    @Override // hja
    public final long h() {
        return v();
    }

    @Override // h17
    public final long i(long j, w9a w9aVar) {
        f();
        if (!this.T.d()) {
            return 0L;
        }
        u9a f = this.T.f(j);
        return w9aVar.a(j, f.a.a, f.b.a);
    }

    public final int j() {
        int i = 0;
        for (r3a r3aVar : this.M) {
            i += r3aVar.z();
        }
        return i;
    }

    @Override // bb4
    public final void j0() {
        this.O = true;
        this.I.post(this.G);
    }

    @Override // h17
    public final void k() {
        int v3 = this.d.v3(this.W);
        b57 b57Var = this.y;
        IOException iOException = (IOException) b57Var.d;
        if (iOException != null) {
            throw iOException;
        }
        uh6 uh6Var = (uh6) b57Var.c;
        if (uh6Var != null) {
            if (v3 == Integer.MIN_VALUE) {
                v3 = uh6Var.a;
            }
            IOException iOException2 = uh6Var.e;
            if (iOException2 != null && uh6Var.f > v3) {
                throw iOException2;
            }
        }
        if (this.j0 && !this.P) {
            throw p88.a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // h17
    public final long l(long j) {
        int i;
        ArrayList arrayList = this.d0;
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
        f();
        boolean[] zArr = (boolean[]) this.S.b;
        if (!this.T.d()) {
            j = 0;
        }
        this.Z = false;
        boolean z = this.f0 == j;
        this.f0 = j;
        if (r()) {
            this.g0 = j;
            return j;
        }
        byte b = this.W;
        b57 b57Var = this.y;
        if (b != 7 && (this.j0 || b57Var.a0())) {
            int length = this.M.length;
            for (int i3 = 0; i3 < length; i3++) {
                r3a r3aVar = this.M[i3];
                if (!this.L[i3].d.get()) {
                    if (this.R) {
                        r3aVar.I(r3aVar.q);
                    } else {
                        long r = r3aVar.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = r3aVar.q) == 0 && z) {
                            r3aVar.I(i);
                        } else if (r3aVar.J(j, this.j0)) {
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
        if (b57Var.a0()) {
            for (r3a r3aVar2 : this.M) {
                r3aVar2.l();
            }
            b57Var.n();
            return j;
        }
        b57Var.d = null;
        for (r3a r3aVar3 : this.M) {
            r3aVar3.G(false);
        }
        return j;
    }

    @Override // sh6
    public final void m(vh6 vh6Var, long j, long j2) {
        b79 b79Var = (b79) vh6Var;
        if (this.U == -9223372036854775807L && this.T != null) {
            long o = o(true);
            long j3 = o == Long.MIN_VALUE ? 0L : o + 10000;
            this.U = j3;
            this.h.v(j3, this.T, this.V);
        }
        udb udbVar = b79Var.c;
        ph6 ph6Var = new ph6(b79Var.a, b79Var.w, j);
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        this.d.getClass();
        this.e.r(qh6Var, 1, -1, null, 0, null, b79Var.s, this.U);
        this.j0 = true;
        g17 g17Var = this.J;
        g17Var.getClass();
        g17Var.f(this);
    }

    @Override // h17
    public final void n(long j) {
        if (this.R) {
            return;
        }
        f();
        if (r()) {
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
                xcd xcdVar = this.S;
                xcdVar.getClass();
                i = ((boolean[]) xcdVar.c)[i] ? 0 : i + 1;
            }
            j = Math.max(j, this.M[i].s());
        }
        return j;
    }

    @Override // h17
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

    @Override // h17
    public final void q(g17 g17Var, long j) {
        this.J = g17Var;
        is4 is4Var = this.w;
        if (is4Var == null) {
            this.F.e();
            C();
        } else {
            r0(0, 3).g(is4Var);
            B(new hw5(-9223372036854775807L, new long[]{0}, new long[]{0}));
            j0();
            this.g0 = j;
        }
    }

    public final boolean r() {
        return this.g0 != -9223372036854775807L;
    }

    @Override // bb4
    public final wec r0(int i, int i2) {
        return A(new d79(i, false));
    }

    @Override // h17
    public final tec s() {
        f();
        return (tec) this.S.a;
    }

    @Override // hja
    public final boolean t(ei6 ei6Var) {
        if (this.j0) {
            return false;
        }
        b57 b57Var = this.y;
        if (b57Var.W() || this.h0) {
            return false;
        }
        if ((this.P || this.w != null) && this.c0 == 0) {
            return false;
        }
        boolean e = this.F.e();
        if (b57Var.a0()) {
            return e;
        }
        C();
        return true;
    }

    @Override // sh6
    public final void u(vh6 vh6Var, long j, long j2, int i) {
        b79 b79Var = (b79) vh6Var;
        udb udbVar = b79Var.c;
        ph6 ph6Var = new ph6(b79Var.a, b79Var.w, j);
        if (i != 0) {
            ph6Var.d = udbVar.c;
            ph6Var.e = udbVar.d;
            ph6Var.f = j2;
            ph6Var.g = udbVar.b;
        }
        this.e.v(new qh6(ph6Var), 1, -1, null, 0, null, b79Var.s, this.U, i);
    }

    @Override // bb4
    public final void u0(v9a v9aVar) {
        this.I.post(new d09(this, v9aVar, (byte) 13));
    }

    @Override // hja
    public final long v() {
        long j;
        boolean z;
        f();
        if (this.j0 || this.c0 == 0) {
            return Long.MIN_VALUE;
        }
        if (r()) {
            return this.g0;
        }
        if (this.Q) {
            int length = this.M.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                xcd xcdVar = this.S;
                if (((boolean[]) xcdVar.b)[i] && ((boolean[]) xcdVar.c)[i]) {
                    r3a r3aVar = this.M[i];
                    synchronized (r3aVar) {
                        z = r3aVar.z;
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

    @Override // hja
    public final void w(long j) {
        boolean z;
        if (this.c0 <= 0 || r()) {
            return;
        }
        boolean z2 = false;
        if (this.X != Long.MIN_VALUE) {
            f();
            boolean z3 = true;
            int i = 0;
            while (true) {
                r3a[] r3aVarArr = this.M;
                if (i >= r3aVarArr.length) {
                    break;
                }
                xcd xcdVar = this.S;
                if (((boolean[]) xcdVar.c)[i] && (((boolean[]) xcdVar.b)[i] || !this.Q)) {
                    r3a r3aVar = r3aVarArr[i];
                    synchronized (r3aVar) {
                        z = r3aVar.x != -1;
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

    public final void x() {
        pn7 a;
        long j = this.x;
        if (this.k0 || this.P || !this.O || this.T == null) {
            return;
        }
        boolean z = false;
        for (r3a r3aVar : this.M) {
            if (r3aVar.y() == null) {
                return;
            }
        }
        cu2 cu2Var = this.F;
        synchronized (cu2Var) {
            cu2Var.b = false;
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
            is4 y = this.M[i2].y();
            y.getClass();
            int h = yn7.h(y.t);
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
        sec[] secVarArr = new sec[length];
        boolean[] zArr = new boolean[length];
        int i4 = 0;
        while (i4 < length) {
            is4 y2 = this.M[i4].y();
            y2.getClass();
            String str = y2.t;
            boolean i5 = yn7.i(str);
            boolean z2 = (i5 || yn7.m(str)) ? true : z;
            zArr[i4] = z2;
            boolean z3 = z;
            this.Q |= z2;
            this.R = (j != -9223372036854775807L && length == 1 && yn7.k(str)) ? true : z3 ? 1 : 0;
            ps5 ps5Var = this.K;
            if (ps5Var != null) {
                int i6 = ps5Var.a;
                if (i5 || this.N[i4].b) {
                    pn7 pn7Var = y2.m;
                    if (pn7Var == null) {
                        nn7[] nn7VarArr = new nn7[1];
                        nn7VarArr[z3 ? 1 : 0] = ps5Var;
                        a = new pn7(nn7VarArr);
                    } else {
                        nn7[] nn7VarArr2 = new nn7[1];
                        nn7VarArr2[z3 ? 1 : 0] = ps5Var;
                        a = pn7Var.a(nn7VarArr2);
                    }
                    hs4 a2 = y2.a();
                    a2.l = a;
                    y2 = new is4(a2);
                }
                if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                    hs4 a3 = y2.a();
                    a3.i = i6;
                    y2 = new is4(a3);
                }
            }
            int v = this.c.v(y2);
            hs4 a4 = y2.a();
            a4.W = v;
            is4 is4Var = new is4(a4);
            if (i4 != i3) {
                hs4 a5 = is4Var.a();
                a5.m = Integer.toString(i3);
                is4Var = new is4(a5);
            }
            String num = Integer.toString(i4);
            is4[] is4VarArr = new is4[1];
            is4VarArr[z3 ? 1 : 0] = is4Var;
            secVarArr[i4] = new sec(num, is4VarArr);
            this.M[i4].K(this.X);
            i4++;
            z = z3 ? 1 : 0;
        }
        tec tecVar = new tec(secVarArr);
        xcd xcdVar = new xcd();
        xcdVar.a = tecVar;
        xcdVar.b = zArr;
        int i7 = tecVar.a;
        xcdVar.c = new boolean[i7];
        xcdVar.d = new boolean[i7];
        this.S = xcdVar;
        if (this.R && this.U == -9223372036854775807L) {
            this.U = j;
            this.T = new z69(this, this.T);
        }
        this.h.v(this.U, this.T, this.V);
        this.P = true;
        g17 g17Var = this.J;
        g17Var.getClass();
        g17Var.a(this);
    }

    public final void y(int i) {
        f();
        xcd xcdVar = this.S;
        boolean[] zArr = (boolean[]) xcdVar.d;
        if (zArr[i]) {
            return;
        }
        is4 is4Var = ((tec) xcdVar.a).a(i).d[0];
        this.e.i(yn7.h(is4Var.t), is4Var, 0, null, this.f0);
        zArr[i] = true;
    }

    public final void z(int i) {
        f();
        if (this.h0) {
            if ((!this.Q || ((boolean[]) this.S.b)[i]) && !this.M[i].A(false)) {
                this.g0 = 0L;
                this.h0 = false;
                this.Z = true;
                this.f0 = 0L;
                this.i0 = 0;
                for (r3a r3aVar : this.M) {
                    r3aVar.G(false);
                }
                g17 g17Var = this.J;
                g17Var.getClass();
                g17Var.f(this);
            }
        }
    }
}
