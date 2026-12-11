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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class c49 implements ez6, na4, fg6, jg6, l0a {
    public static final Map l0;
    public static final sr4 m0;
    public final x27 E;
    public final st2 F;
    public final w39 G;
    public final w39 H;
    public final Handler I;
    public dz6 J;
    public er5 K;
    public y39[] L;
    public m0a[] M;
    public b49[] N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public k7d S;
    public q6a T;
    public long U;
    public boolean V;
    public byte W;
    public final long X = Long.MIN_VALUE;
    public boolean Y;
    public boolean Z;
    public final Uri a;
    public boolean a0;
    public final o93 b;
    public boolean b0;
    public final yt3 c;
    public int c0;
    public final wff d;
    public final ArrayList d0;
    public final jq e;
    public boolean e0;
    public final vt3 f;
    public long f0;
    public long g0;
    public final e49 h;
    public boolean h0;
    public int i0;
    public boolean j0;
    public boolean k0;
    public final x27 n;
    public final String r;
    public final long s;
    public final sr4 w;
    public final long x;
    public final x27 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        l0 = DesugarCollections.unmodifiableMap(hashMap);
        rr4 rr4Var = new rr4();
        rr4Var.a = "icy";
        rr4Var.s = tl7.n("application/x-icy");
        m0 = new sr4(rr4Var);
    }

    public c49(Uri uri, o93 o93Var, x27 x27Var, yt3 yt3Var, vt3 vt3Var, wff wffVar, jq jqVar, e49 e49Var, x27 x27Var2, String str, int i, sr4 sr4Var, long j, lh9 lh9Var) {
        this.a = uri;
        this.b = o93Var;
        this.c = yt3Var;
        this.f = vt3Var;
        this.d = wffVar;
        this.e = jqVar;
        this.h = e49Var;
        this.n = x27Var2;
        this.r = str;
        this.s = i;
        this.w = sr4Var;
        this.y = lh9Var != null ? new x27((Object) lh9Var, (byte) 5) : new x27("ProgressiveMediaPeriod");
        this.E = x27Var;
        this.x = j;
        this.F = new st2();
        this.G = new w39(this, (byte) 1);
        this.H = new w39(this, (byte) 2);
        this.I = nkc.q(null);
        this.N = new b49[0];
        this.M = new m0a[0];
        this.L = new y39[0];
        this.d0 = new ArrayList();
        this.g0 = -9223372036854775807L;
        this.W = (byte) 1;
    }

    public final void A() {
        z39 z39Var = new z39(this, this.a, this.b, this.E, this, this.F);
        if (this.P) {
            g5f.p(r());
            long j = this.X;
            if (j == Long.MIN_VALUE) {
                j = this.U;
            }
            if (j != -9223372036854775807L && this.g0 > j) {
                this.j0 = true;
                this.g0 = -9223372036854775807L;
                return;
            }
            q6a q6aVar = this.T;
            q6aVar.getClass();
            long j2 = q6aVar.f(this.g0).a.b;
            long j3 = this.g0;
            z39Var.h.a = j2;
            z39Var.s = j3;
            z39Var.r = true;
            z39Var.y = false;
            for (m0a m0aVar : this.M) {
                m0aVar.t = this.g0;
            }
            this.g0 = -9223372036854775807L;
        }
        this.i0 = j();
        this.y.v0(z39Var, this, this.d.v3(this.W));
    }

    @Override // na4
    public final void B() {
        this.O = true;
        this.I.post(this.G);
    }

    public final boolean C() {
        return this.Z || r();
    }

    @Override // fg6
    public final void J0(ig6 ig6Var, long j, long j2, int i) {
        z39 z39Var = (z39) ig6Var;
        hab habVar = z39Var.c;
        cg6 cg6Var = new cg6(z39Var.a, z39Var.w, j);
        if (i != 0) {
            cg6Var.d = habVar.c;
            cg6Var.e = habVar.d;
            cg6Var.f = j2;
            cg6Var.g = habVar.b;
        }
        this.e.u(new dg6(cg6Var), 1, -1, null, 0, null, z39Var.s, this.U, i);
    }

    @Override // na4
    public final void Q0(q6a q6aVar) {
        this.I.post(new iz8(this, q6aVar, (byte) 7));
    }

    @Override // l0a
    public final void a() {
        this.I.post(this.G);
    }

    @Override // jg6
    public final void b() {
        for (m0a m0aVar : this.M) {
            m0aVar.G(true);
            st3 st3Var = m0aVar.h;
            if (st3Var != null) {
                st3Var.c(m0aVar.e);
                m0aVar.h = null;
                m0aVar.g = null;
            }
        }
        x27 x27Var = this.E;
        la4 la4Var = (la4) x27Var.c;
        if (la4Var != null) {
            la4Var.release();
            x27Var.c = null;
        }
        x27Var.d = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r6v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.lang.Object, q87] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // ez6
    public final long c(m94[] m94VarArr, boolean[] zArr, o0a[] o0aVarArr, boolean[] zArr2, long j) {
        int i;
        ?? r9;
        ArrayList arrayList;
        boolean[] zArr3;
        aac aacVar;
        m94 m94Var;
        m94[] m94VarArr2 = m94VarArr;
        long j2 = j;
        f();
        k7d k7dVar = this.S;
        aac aacVar2 = (aac) k7dVar.a;
        boolean[] zArr4 = (boolean[]) k7dVar.c;
        int i2 = this.c0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = 1;
            if (i4 >= m94VarArr2.length) {
                r9 = false;
                break;
            }
            m94 m94Var2 = m94VarArr2[i4];
            if (m94Var2 != null && Objects.equals(aacVar2.a(aacVar2.b(m94Var2.c())).d[0].t, "application/x-itut-t35")) {
                r9 = true;
                break;
            }
            i4++;
        }
        int i5 = 0;
        while (true) {
            int length = m94VarArr2.length;
            arrayList = this.d0;
            if (i5 >= length) {
                break;
            }
            o0a o0aVar = o0aVarArr[i5];
            if (o0aVar != null && (m94VarArr2[i5] == null || !zArr[i5] || (r9 != false && (o0aVar instanceof q87)))) {
                if (o0aVar instanceof q87) {
                    q87 q87Var = (q87) o0aVar;
                    arrayList.remove(q87Var);
                    int i6 = q87Var.a.a;
                    g5f.p(zArr4[i6]);
                    this.c0--;
                    zArr4[i6] = false;
                    int i7 = q87Var.b.a;
                    g5f.p(zArr4[i7]);
                    this.c0--;
                    zArr4[i7] = false;
                } else {
                    int i8 = ((a49) o0aVar).a;
                    g5f.p(zArr4[i8]);
                    this.c0--;
                    zArr4[i8] = false;
                }
                o0aVarArr[i5] = null;
            }
            i5++;
        }
        boolean z = !this.Y ? j2 == 0 || this.R : i2 != 0;
        int i9 = 0;
        boolean z2 = false;
        while (i9 < m94VarArr2.length) {
            if (o0aVarArr[i9] != null || (m94Var = m94VarArr2[i9]) == null) {
                zArr3 = zArr4;
                aacVar = aacVar2;
            } else {
                g5f.p(m94Var.length() == i ? i : i3);
                g5f.p(m94Var.j(i3) == 0 ? i : i3);
                int b = aacVar2.b(m94Var.c());
                g5f.p(!zArr4[b]);
                boolean z3 = i;
                this.c0++;
                zArr4[b] = z3;
                z2 |= m94Var.n().z;
                int i10 = i3;
                a49 a49Var = new a49(this, b, m94Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && r9 == false && tl7.m(m94Var.n().t)) {
                    int i11 = i10;
                    while (i11 < aacVar2.a) {
                        if (rm2.e(aacVar2.a(i11).d[i10])) {
                            g5f.p(!zArr4[i11]);
                            this.c0++;
                            zArr4[i11] = z3;
                            zArr3 = zArr4;
                            aacVar = aacVar2;
                            ?? q87Var2 = new q87(a49Var, new a49(this, i11, i10), m94Var.n());
                            arrayList.add(q87Var2);
                            a49Var = q87Var2;
                            break;
                        }
                        i11++;
                        i10 = 0;
                    }
                }
                zArr3 = zArr4;
                aacVar = aacVar2;
                o0aVarArr[i9] = a49Var;
                zArr2[i9] = z3;
                if (!z) {
                    m0a m0aVar = this.M[b];
                    z = (m0aVar.v() == 0 || m0aVar.J(j2, z3)) ? false : true;
                }
            }
            i9++;
            m94VarArr2 = m94VarArr;
            zArr4 = zArr3;
            aacVar2 = aacVar;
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
            x27 x27Var = this.y;
            if (x27Var.Y()) {
                for (m0a m0aVar2 : this.M) {
                    m0aVar2.l();
                }
                x27Var.v();
            } else {
                boolean z4 = false;
                this.j0 = false;
                m0a[] m0aVarArr = this.M;
                int length2 = m0aVarArr.length;
                int i12 = 0;
                while (i12 < length2) {
                    m0aVarArr[i12].G(z4);
                    i12++;
                    z4 = false;
                }
            }
        } else if (z) {
            j2 = l(j2);
            for (int i13 = 0; i13 < o0aVarArr.length; i13++) {
                o0a o0aVar2 = o0aVarArr[i13];
                if (o0aVar2 != null) {
                    zArr2[i13] = true;
                    if (o0aVar2 instanceof q87) {
                        q87 q87Var3 = (q87) o0aVar2;
                        q87Var3.e.clear();
                        q87Var3.h = null;
                        q87Var3.n = -9223372036854775807L;
                        q87Var3.r = false;
                        q87Var3.s = false;
                        q87Var3.d.clear();
                    }
                }
            }
        }
        this.Y = true;
        return j2;
    }

    @Override // fg6
    public final gg6 c2(ig6 ig6Var, long j, long j2, IOException iOException, int i) {
        long min;
        gg6 gg6Var;
        q6a q6aVar;
        z39 z39Var = (z39) ig6Var;
        hab habVar = z39Var.c;
        cg6 cg6Var = new cg6(z39Var.a, z39Var.w, j);
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = habVar.b;
        dg6 dg6Var = new dg6(cg6Var);
        String str = nkc.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof r58) || (th instanceof FileNotFoundException) || (th instanceof wn5) || (th instanceof kg6) || ((th instanceof r93) && ((r93) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            gg6Var = x27.E;
        } else {
            int j3 = j();
            int i2 = j3 > this.i0 ? 1 : 0;
            if (this.e0 || !((q6aVar = this.T) == null || q6aVar.h() == -9223372036854775807L)) {
                this.i0 = j3;
            } else if (!this.P || C()) {
                this.Z = this.P;
                this.f0 = 0L;
                this.i0 = 0;
                for (m0a m0aVar : this.M) {
                    m0aVar.G(false);
                }
                z39Var.h.a = 0L;
                z39Var.s = 0L;
                z39Var.r = true;
                z39Var.y = false;
            } else {
                this.h0 = true;
                gg6Var = x27.y;
            }
            gg6Var = new gg6(i2, min);
        }
        this.e.r(dg6Var, 1, -1, null, 0, null, z39Var.s, this.U, iOException, !gg6Var.a());
        return gg6Var;
    }

    @Override // ez6
    public final void d() {
        this.b0 = true;
    }

    @Override // aga
    public final long e() {
        return t();
    }

    @Override // fg6
    public final void e0(ig6 ig6Var, long j, long j2) {
        z39 z39Var = (z39) ig6Var;
        if (this.U == -9223372036854775807L && this.T != null) {
            long n = n(true);
            long j3 = n == Long.MIN_VALUE ? 0L : n + 10000;
            this.U = j3;
            this.h.v(j3, this.T, this.V);
        }
        hab habVar = z39Var.c;
        cg6 cg6Var = new cg6(z39Var.a, z39Var.w, j);
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = habVar.b;
        dg6 dg6Var = new dg6(cg6Var);
        this.d.getClass();
        this.e.q(dg6Var, 1, -1, null, 0, null, z39Var.s, this.U);
        this.j0 = true;
        dz6 dz6Var = this.J;
        dz6Var.getClass();
        dz6Var.f(this);
    }

    public final void f() {
        g5f.p(this.P);
        this.S.getClass();
        this.T.getClass();
    }

    @Override // aga
    public final boolean g() {
        boolean z;
        if (this.j0 || !this.y.Y()) {
            return false;
        }
        st2 st2Var = this.F;
        synchronized (st2Var) {
            z = st2Var.b;
        }
        return z;
    }

    @Override // fg6
    public final void h(ig6 ig6Var, long j, long j2, boolean z) {
        z39 z39Var = (z39) ig6Var;
        hab habVar = z39Var.c;
        cg6 cg6Var = new cg6(z39Var.a, z39Var.w, j);
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = habVar.b;
        dg6 dg6Var = new dg6(cg6Var);
        this.d.getClass();
        this.e.o(dg6Var, 1, -1, null, 0, null, z39Var.s, this.U);
        if (z) {
            return;
        }
        for (m0a m0aVar : this.M) {
            m0aVar.G(false);
        }
        if (this.c0 > 0) {
            dz6 dz6Var = this.J;
            dz6Var.getClass();
            dz6Var.f(this);
        }
    }

    @Override // ez6
    public final long i(long j, r6a r6aVar) {
        f();
        if (!this.T.c()) {
            return 0L;
        }
        p6a f = this.T.f(j);
        return r6aVar.a(j, f.a.a, f.b.a);
    }

    public final int j() {
        int i = 0;
        for (m0a m0aVar : this.M) {
            i += m0aVar.z();
        }
        return i;
    }

    @Override // ez6
    public final void k() {
        int v3 = this.d.v3(this.W);
        x27 x27Var = this.y;
        IOException iOException = (IOException) x27Var.d;
        if (iOException != null) {
            throw iOException;
        }
        hg6 hg6Var = (hg6) x27Var.c;
        if (hg6Var != null) {
            if (v3 == Integer.MIN_VALUE) {
                v3 = hg6Var.a;
            }
            IOException iOException2 = hg6Var.e;
            if (iOException2 != null && hg6Var.f > v3) {
                throw iOException2;
            }
        }
        if (this.j0 && !this.P) {
            throw r58.a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // ez6
    public final long l(long j) {
        int i;
        ArrayList arrayList = this.d0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            q87 q87Var = (q87) obj;
            q87Var.e.clear();
            q87Var.h = null;
            q87Var.n = -9223372036854775807L;
            q87Var.r = false;
            q87Var.s = false;
            q87Var.d.clear();
        }
        f();
        boolean[] zArr = (boolean[]) this.S.b;
        if (!this.T.c()) {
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
        x27 x27Var = this.y;
        if (b != 7 && (this.j0 || x27Var.Y())) {
            int length = this.M.length;
            for (int i3 = 0; i3 < length; i3++) {
                m0a m0aVar = this.M[i3];
                if (!this.L[i3].d.get()) {
                    if (this.R) {
                        m0aVar.I(m0aVar.q);
                    } else {
                        long r = m0aVar.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = m0aVar.q) == 0 && z) {
                            m0aVar.I(i);
                        } else if (m0aVar.J(j, this.j0)) {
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
        if (x27Var.Y()) {
            for (m0a m0aVar2 : this.M) {
                m0aVar2.l();
            }
            x27Var.v();
            return j;
        }
        x27Var.d = null;
        for (m0a m0aVar3 : this.M) {
            m0aVar3.G(false);
        }
        return j;
    }

    @Override // ez6
    public final void m(long j) {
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

    public final long n(boolean z) {
        int i;
        long j = Long.MIN_VALUE;
        while (i < this.M.length) {
            if (!z) {
                k7d k7dVar = this.S;
                k7dVar.getClass();
                i = ((boolean[]) k7dVar.c)[i] ? 0 : i + 1;
            }
            j = Math.max(j, this.M[i].s());
        }
        return j;
    }

    @Override // ez6
    public final long o() {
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

    @Override // na4
    public final dac o0(int i, int i2) {
        return y(new b49(i, false));
    }

    @Override // ez6
    public final void p(dz6 dz6Var, long j) {
        this.J = dz6Var;
        sr4 sr4Var = this.w;
        if (sr4Var == null) {
            this.F.e();
            A();
        } else {
            o0(0, 3).g(sr4Var);
            z(new xu5(-9223372036854775807L, new long[]{0}, new long[]{0}));
            B();
            this.g0 = j;
        }
    }

    @Override // ez6
    public final aac q() {
        f();
        return (aac) this.S.a;
    }

    public final boolean r() {
        return this.g0 != -9223372036854775807L;
    }

    @Override // aga
    public final boolean s(rg6 rg6Var) {
        if (this.j0) {
            return false;
        }
        x27 x27Var = this.y;
        if (x27Var.U() || this.h0) {
            return false;
        }
        if ((this.P || this.w != null) && this.c0 == 0) {
            return false;
        }
        boolean e = this.F.e();
        if (x27Var.Y()) {
            return e;
        }
        A();
        return true;
    }

    @Override // aga
    public final long t() {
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
                k7d k7dVar = this.S;
                if (((boolean[]) k7dVar.b)[i] && ((boolean[]) k7dVar.c)[i]) {
                    m0a m0aVar = this.M[i];
                    synchronized (m0aVar) {
                        z = m0aVar.z;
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

    @Override // aga
    public final void u(long j) {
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
                m0a[] m0aVarArr = this.M;
                if (i >= m0aVarArr.length) {
                    break;
                }
                k7d k7dVar = this.S;
                if (((boolean[]) k7dVar.c)[i] && (((boolean[]) k7dVar.b)[i] || !this.Q)) {
                    m0a m0aVar = m0aVarArr[i];
                    synchronized (m0aVar) {
                        z = m0aVar.x != -1;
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
        kl7 a;
        long j = this.x;
        if (this.k0 || this.P || !this.O || this.T == null) {
            return;
        }
        boolean z = false;
        for (m0a m0aVar : this.M) {
            if (m0aVar.y() == null) {
                return;
            }
        }
        st2 st2Var = this.F;
        synchronized (st2Var) {
            st2Var.b = false;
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
            sr4 y = this.M[i2].y();
            y.getClass();
            int h = tl7.h(y.t);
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
        z9c[] z9cVarArr = new z9c[length];
        boolean[] zArr = new boolean[length];
        int i4 = 0;
        while (i4 < length) {
            sr4 y2 = this.M[i4].y();
            y2.getClass();
            String str = y2.t;
            boolean i5 = tl7.i(str);
            boolean z2 = (i5 || tl7.m(str)) ? true : z;
            zArr[i4] = z2;
            boolean z3 = z;
            this.Q |= z2;
            this.R = (j != -9223372036854775807L && length == 1 && tl7.k(str)) ? true : z3 ? 1 : 0;
            er5 er5Var = this.K;
            if (er5Var != null) {
                int i6 = er5Var.a;
                if (i5 || this.N[i4].b) {
                    kl7 kl7Var = y2.m;
                    if (kl7Var == null) {
                        il7[] il7VarArr = new il7[1];
                        il7VarArr[z3 ? 1 : 0] = er5Var;
                        a = new kl7(il7VarArr);
                    } else {
                        il7[] il7VarArr2 = new il7[1];
                        il7VarArr2[z3 ? 1 : 0] = er5Var;
                        a = kl7Var.a(il7VarArr2);
                    }
                    rr4 a2 = y2.a();
                    a2.l = a;
                    y2 = new sr4(a2);
                }
                if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                    rr4 a3 = y2.a();
                    a3.i = i6;
                    y2 = new sr4(a3);
                }
            }
            int x = this.c.x(y2);
            rr4 a4 = y2.a();
            a4.W = x;
            sr4 sr4Var = new sr4(a4);
            if (i4 != i3) {
                rr4 a5 = sr4Var.a();
                a5.m = Integer.toString(i3);
                sr4Var = new sr4(a5);
            }
            String num = Integer.toString(i4);
            sr4[] sr4VarArr = new sr4[1];
            sr4VarArr[z3 ? 1 : 0] = sr4Var;
            z9cVarArr[i4] = new z9c(num, sr4VarArr);
            this.M[i4].K(this.X);
            i4++;
            z = z3 ? 1 : 0;
        }
        aac aacVar = new aac(z9cVarArr);
        k7d k7dVar = new k7d();
        k7dVar.a = aacVar;
        k7dVar.b = zArr;
        int i7 = aacVar.a;
        k7dVar.c = new boolean[i7];
        k7dVar.d = new boolean[i7];
        this.S = k7dVar;
        if (this.R && this.U == -9223372036854775807L) {
            this.U = j;
            this.T = new x39(this, this.T);
        }
        this.h.v(this.U, this.T, this.V);
        this.P = true;
        dz6 dz6Var = this.J;
        dz6Var.getClass();
        dz6Var.a(this);
    }

    public final void w(int i) {
        f();
        k7d k7dVar = this.S;
        boolean[] zArr = (boolean[]) k7dVar.d;
        if (zArr[i]) {
            return;
        }
        sr4 sr4Var = ((aac) k7dVar.a).a(i).d[0];
        this.e.i(tl7.h(sr4Var.t), sr4Var, 0, null, this.f0);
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
                for (m0a m0aVar : this.M) {
                    m0aVar.G(false);
                }
                dz6 dz6Var = this.J;
                dz6Var.getClass();
                dz6Var.f(this);
            }
        }
    }

    public final dac y(b49 b49Var) {
        int length = this.M.length;
        for (int i = 0; i < length; i++) {
            if (b49Var.equals(this.N[i])) {
                return this.M[i];
            }
        }
        if (this.O) {
            hod.f("ProgressiveMediaPeriod", "Extractor added new track (id=" + b49Var.a + ") after finishing tracks.");
            return new yq3();
        }
        m0a m0aVar = new m0a(this.n, this.c, this.f);
        y39 y39Var = new y39(m0aVar);
        m0aVar.f = this;
        int i2 = length + 1;
        b49[] b49VarArr = (b49[]) Arrays.copyOf(this.N, i2);
        b49VarArr[length] = b49Var;
        String str = nkc.a;
        this.N = b49VarArr;
        m0a[] m0aVarArr = (m0a[]) Arrays.copyOf(this.M, i2);
        m0aVarArr[length] = m0aVar;
        this.M = m0aVarArr;
        y39[] y39VarArr = (y39[]) Arrays.copyOf(this.L, i2);
        y39VarArr[length] = y39Var;
        this.L = y39VarArr;
        return y39Var;
    }

    public final void z(q6a q6aVar) {
        this.T = this.K == null ? q6aVar : new yd0(-9223372036854775807L);
        this.U = q6aVar.h();
        boolean z = !this.e0 && q6aVar.h() == -9223372036854775807L;
        this.V = z;
        this.W = z ? (byte) 7 : (byte) 1;
        if (this.P) {
            this.h.v(this.U, q6aVar, z);
        } else {
            v();
        }
    }
}
