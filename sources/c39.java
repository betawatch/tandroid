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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class c39 implements ly6, ka4, bf6, ff6, zz9 {
    public static final Map l0;
    public static final or4 m0;
    public final f27 E;
    public final ot2 F;
    public final w29 G;
    public final w29 H;
    public final Handler I;
    public ky6 J;
    public bq5 K;
    public y29[] L;
    public a0a[] M;
    public b39[] N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public zfa S;
    public c6a T;
    public long U;
    public boolean V;
    public byte W;
    public final long X = Long.MIN_VALUE;
    public boolean Y;
    public boolean Z;
    public final Uri a;
    public boolean a0;
    public final l93 b;
    public boolean b0;
    public final wt3 c;
    public int c0;
    public final lff d;
    public final ArrayList d0;
    public final cq e;
    public boolean e0;
    public final tt3 f;
    public long f0;
    public long g0;
    public final e39 h;
    public boolean h0;
    public int i0;
    public boolean j0;
    public boolean k0;
    public final f27 n;
    public final String r;
    public final long s;
    public final or4 w;
    public final long x;
    public final f27 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        l0 = DesugarCollections.unmodifiableMap(hashMap);
        nr4 nr4Var = new nr4();
        nr4Var.a = "icy";
        nr4Var.s = al7.n("application/x-icy");
        m0 = new or4(nr4Var);
    }

    public c39(Uri uri, l93 l93Var, f27 f27Var, wt3 wt3Var, tt3 tt3Var, lff lffVar, cq cqVar, e39 e39Var, f27 f27Var2, String str, int i, or4 or4Var, long j, qg9 qg9Var) {
        this.a = uri;
        this.b = l93Var;
        this.c = wt3Var;
        this.f = tt3Var;
        this.d = lffVar;
        this.e = cqVar;
        this.h = e39Var;
        this.n = f27Var2;
        this.r = str;
        this.s = i;
        this.w = or4Var;
        this.y = qg9Var != null ? new f27((Object) qg9Var, (byte) 5) : new f27("ProgressiveMediaPeriod");
        this.E = f27Var;
        this.x = j;
        this.F = new ot2();
        this.G = new w29(this, (byte) 1);
        this.H = new w29(this, (byte) 2);
        this.I = dkc.q(null);
        this.N = new b39[0];
        this.M = new a0a[0];
        this.L = new y29[0];
        this.d0 = new ArrayList();
        this.g0 = -9223372036854775807L;
        this.W = (byte) 1;
    }

    public final void A() {
        z29 z29Var = new z29(this, this.a, this.b, this.E, this, this.F);
        if (this.P) {
            u4f.p(q());
            long j = this.X;
            if (j == Long.MIN_VALUE) {
                j = this.U;
            }
            if (j != -9223372036854775807L && this.g0 > j) {
                this.j0 = true;
                this.g0 = -9223372036854775807L;
                return;
            }
            c6a c6aVar = this.T;
            c6aVar.getClass();
            long j2 = c6aVar.f(this.g0).a.b;
            long j3 = this.g0;
            z29Var.h.a = j2;
            z29Var.s = j3;
            z29Var.r = true;
            z29Var.y = false;
            for (a0a a0aVar : this.M) {
                a0aVar.t = this.g0;
            }
            this.g0 = -9223372036854775807L;
        }
        this.i0 = i();
        this.y.w0(z29Var, this, this.d.u3(this.W));
    }

    @Override // ka4
    public final void B() {
        this.O = true;
        this.I.post(this.G);
    }

    public final boolean C() {
        return this.Z || q();
    }

    @Override // bf6
    public final void K0(ef6 ef6Var, long j, long j2, int i) {
        z29 z29Var = (z29) ef6Var;
        q9b q9bVar = z29Var.c;
        ye6 ye6Var = new ye6(z29Var.a, z29Var.w, j);
        if (i != 0) {
            ye6Var.d = q9bVar.c;
            ye6Var.e = q9bVar.d;
            ye6Var.f = j2;
            ye6Var.g = q9bVar.b;
        }
        this.e.v(new ze6(ye6Var), 1, -1, null, 0, null, z29Var.s, this.U, i);
    }

    @Override // zz9
    public final void a() {
        this.I.post(this.G);
    }

    @Override // ka4
    public final p9c a0(int i, int i2) {
        return y(new b39(i, false));
    }

    @Override // ff6
    public final void b() {
        for (a0a a0aVar : this.M) {
            a0aVar.G(true);
            qt3 qt3Var = a0aVar.h;
            if (qt3Var != null) {
                qt3Var.c(a0aVar.e);
                a0aVar.h = null;
                a0aVar.g = null;
            }
        }
        f27 f27Var = this.E;
        ia4 ia4Var = (ia4) f27Var.c;
        if (ia4Var != null) {
            ia4Var.release();
            f27Var.c = null;
        }
        f27Var.d = null;
    }

    @Override // bf6
    public final cf6 b2(ef6 ef6Var, long j, long j2, IOException iOException, int i) {
        long min;
        cf6 cf6Var;
        c6a c6aVar;
        z29 z29Var = (z29) ef6Var;
        q9b q9bVar = z29Var.c;
        ye6 ye6Var = new ye6(z29Var.a, z29Var.w, j);
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        ze6 ze6Var = new ze6(ye6Var);
        String str = dkc.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof u48) || (th instanceof FileNotFoundException) || (th instanceof tm5) || (th instanceof gf6) || ((th instanceof o93) && ((o93) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            cf6Var = f27.E;
        } else {
            int i2 = i();
            int i3 = i2 > this.i0 ? 1 : 0;
            if (this.e0 || !((c6aVar = this.T) == null || c6aVar.h() == -9223372036854775807L)) {
                this.i0 = i2;
            } else if (!this.P || C()) {
                this.Z = this.P;
                this.f0 = 0L;
                this.i0 = 0;
                for (a0a a0aVar : this.M) {
                    a0aVar.G(false);
                }
                z29Var.h.a = 0L;
                z29Var.s = 0L;
                z29Var.r = true;
                z29Var.y = false;
            } else {
                this.h0 = true;
                cf6Var = f27.y;
            }
            cf6Var = new cf6(i3, min);
        }
        this.e.r(ze6Var, 1, -1, null, 0, null, z29Var.s, this.U, iOException, !cf6Var.a());
        return cf6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r6v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.lang.Object, y77] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // ly6
    public final long c(j94[] j94VarArr, boolean[] zArr, c0a[] c0aVarArr, boolean[] zArr2, long j) {
        int i;
        ?? r9;
        ArrayList arrayList;
        boolean[] zArr3;
        m9c m9cVar;
        j94 j94Var;
        j94[] j94VarArr2 = j94VarArr;
        long j2 = j;
        f();
        zfa zfaVar = this.S;
        m9c m9cVar2 = (m9c) zfaVar.a;
        boolean[] zArr4 = (boolean[]) zfaVar.c;
        int i2 = this.c0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = 1;
            if (i4 >= j94VarArr2.length) {
                r9 = false;
                break;
            }
            j94 j94Var2 = j94VarArr2[i4];
            if (j94Var2 != null && Objects.equals(m9cVar2.a(m9cVar2.b(j94Var2.c())).d[0].t, "application/x-itut-t35")) {
                r9 = true;
                break;
            }
            i4++;
        }
        int i5 = 0;
        while (true) {
            int length = j94VarArr2.length;
            arrayList = this.d0;
            if (i5 >= length) {
                break;
            }
            c0a c0aVar = c0aVarArr[i5];
            if (c0aVar != null && (j94VarArr2[i5] == null || !zArr[i5] || (r9 != false && (c0aVar instanceof y77)))) {
                if (c0aVar instanceof y77) {
                    y77 y77Var = (y77) c0aVar;
                    arrayList.remove(y77Var);
                    int i6 = y77Var.a.a;
                    u4f.p(zArr4[i6]);
                    this.c0--;
                    zArr4[i6] = false;
                    int i7 = y77Var.b.a;
                    u4f.p(zArr4[i7]);
                    this.c0--;
                    zArr4[i7] = false;
                } else {
                    int i8 = ((a39) c0aVar).a;
                    u4f.p(zArr4[i8]);
                    this.c0--;
                    zArr4[i8] = false;
                }
                c0aVarArr[i5] = null;
            }
            i5++;
        }
        boolean z = !this.Y ? j2 == 0 || this.R : i2 != 0;
        int i9 = 0;
        boolean z2 = false;
        while (i9 < j94VarArr2.length) {
            if (c0aVarArr[i9] != null || (j94Var = j94VarArr2[i9]) == null) {
                zArr3 = zArr4;
                m9cVar = m9cVar2;
            } else {
                u4f.p(j94Var.length() == i ? i : i3);
                u4f.p(j94Var.j(i3) == 0 ? i : i3);
                int b = m9cVar2.b(j94Var.c());
                u4f.p(!zArr4[b]);
                boolean z3 = i;
                this.c0++;
                zArr4[b] = z3;
                z2 |= j94Var.n().z;
                int i10 = i3;
                a39 a39Var = new a39(this, b, j94Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && r9 == false && al7.m(j94Var.n().t)) {
                    int i11 = i10;
                    while (i11 < m9cVar2.a) {
                        if (mm2.e(m9cVar2.a(i11).d[i10])) {
                            u4f.p(!zArr4[i11]);
                            this.c0++;
                            zArr4[i11] = z3;
                            zArr3 = zArr4;
                            m9cVar = m9cVar2;
                            ?? y77Var2 = new y77(a39Var, new a39(this, i11, i10), j94Var.n());
                            arrayList.add(y77Var2);
                            a39Var = y77Var2;
                            break;
                        }
                        i11++;
                        i10 = 0;
                    }
                }
                zArr3 = zArr4;
                m9cVar = m9cVar2;
                c0aVarArr[i9] = a39Var;
                zArr2[i9] = z3;
                if (!z) {
                    a0a a0aVar = this.M[b];
                    z = (a0aVar.v() == 0 || a0aVar.J(j2, z3)) ? false : true;
                }
            }
            i9++;
            j94VarArr2 = j94VarArr;
            zArr4 = zArr3;
            m9cVar2 = m9cVar;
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
            f27 f27Var = this.y;
            if (f27Var.Z()) {
                for (a0a a0aVar2 : this.M) {
                    a0aVar2.l();
                }
                f27Var.t();
            } else {
                boolean z4 = false;
                this.j0 = false;
                a0a[] a0aVarArr = this.M;
                int length2 = a0aVarArr.length;
                int i12 = 0;
                while (i12 < length2) {
                    a0aVarArr[i12].G(z4);
                    i12++;
                    z4 = false;
                }
            }
        } else if (z) {
            j2 = k(j2);
            for (int i13 = 0; i13 < c0aVarArr.length; i13++) {
                c0a c0aVar2 = c0aVarArr[i13];
                if (c0aVar2 != null) {
                    zArr2[i13] = true;
                    if (c0aVar2 instanceof y77) {
                        y77 y77Var3 = (y77) c0aVar2;
                        y77Var3.e.clear();
                        y77Var3.h = null;
                        y77Var3.n = -9223372036854775807L;
                        y77Var3.r = false;
                        y77Var3.s = false;
                        y77Var3.d.clear();
                    }
                }
            }
        }
        this.Y = true;
        return j2;
    }

    @Override // ly6
    public final void d() {
        this.b0 = true;
    }

    @Override // nfa
    public final boolean e() {
        boolean z;
        if (this.j0 || !this.y.Z()) {
            return false;
        }
        ot2 ot2Var = this.F;
        synchronized (ot2Var) {
            z = ot2Var.b;
        }
        return z;
    }

    @Override // bf6
    public final void e0(ef6 ef6Var, long j, long j2) {
        z29 z29Var = (z29) ef6Var;
        if (this.U == -9223372036854775807L && this.T != null) {
            long m = m(true);
            long j3 = m == Long.MIN_VALUE ? 0L : m + 10000;
            this.U = j3;
            this.h.v(j3, this.T, this.V);
        }
        q9b q9bVar = z29Var.c;
        ye6 ye6Var = new ye6(z29Var.a, z29Var.w, j);
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        ze6 ze6Var = new ze6(ye6Var);
        this.d.getClass();
        this.e.q(ze6Var, 1, -1, null, 0, null, z29Var.s, this.U);
        this.j0 = true;
        ky6 ky6Var = this.J;
        ky6Var.getClass();
        ky6Var.q(this);
    }

    public final void f() {
        u4f.p(this.P);
        this.S.getClass();
        this.T.getClass();
    }

    @Override // nfa
    public final long g() {
        return s();
    }

    @Override // ly6
    public final long h(long j, d6a d6aVar) {
        f();
        if (!this.T.c()) {
            return 0L;
        }
        b6a f = this.T.f(j);
        return d6aVar.a(j, f.a.a, f.b.a);
    }

    public final int i() {
        int i = 0;
        for (a0a a0aVar : this.M) {
            i += a0aVar.z();
        }
        return i;
    }

    @Override // ly6
    public final void j() {
        int u3 = this.d.u3(this.W);
        f27 f27Var = this.y;
        IOException iOException = (IOException) f27Var.d;
        if (iOException != null) {
            throw iOException;
        }
        df6 df6Var = (df6) f27Var.c;
        if (df6Var != null) {
            if (u3 == Integer.MIN_VALUE) {
                u3 = df6Var.a;
            }
            IOException iOException2 = df6Var.e;
            if (iOException2 != null && df6Var.f > u3) {
                throw iOException2;
            }
        }
        if (this.j0 && !this.P) {
            throw u48.a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // ly6
    public final long k(long j) {
        int i;
        ArrayList arrayList = this.d0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            y77 y77Var = (y77) obj;
            y77Var.e.clear();
            y77Var.h = null;
            y77Var.n = -9223372036854775807L;
            y77Var.r = false;
            y77Var.s = false;
            y77Var.d.clear();
        }
        f();
        boolean[] zArr = (boolean[]) this.S.b;
        if (!this.T.c()) {
            j = 0;
        }
        this.Z = false;
        boolean z = this.f0 == j;
        this.f0 = j;
        if (q()) {
            this.g0 = j;
            return j;
        }
        byte b = this.W;
        f27 f27Var = this.y;
        if (b != 7 && (this.j0 || f27Var.Z())) {
            int length = this.M.length;
            for (int i3 = 0; i3 < length; i3++) {
                a0a a0aVar = this.M[i3];
                if (!this.L[i3].d.get()) {
                    if (this.R) {
                        a0aVar.I(a0aVar.q);
                    } else {
                        long r = a0aVar.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = a0aVar.q) == 0 && z) {
                            a0aVar.I(i);
                        } else if (a0aVar.J(j, this.j0)) {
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
        if (f27Var.Z()) {
            for (a0a a0aVar2 : this.M) {
                a0aVar2.l();
            }
            f27Var.t();
            return j;
        }
        f27Var.d = null;
        for (a0a a0aVar3 : this.M) {
            a0aVar3.G(false);
        }
        return j;
    }

    @Override // ly6
    public final void l(long j) {
        if (this.R) {
            return;
        }
        f();
        if (q()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.S.c;
        int length = this.M.length;
        for (int i = 0; i < length; i++) {
            this.M[i].k(j, zArr[i]);
        }
    }

    @Override // ka4
    public final void l0(c6a c6aVar) {
        this.I.post(new zy8(this, c6aVar, (byte) 4));
    }

    public final long m(boolean z) {
        int i;
        long j = Long.MIN_VALUE;
        while (i < this.M.length) {
            if (!z) {
                zfa zfaVar = this.S;
                zfaVar.getClass();
                i = ((boolean[]) zfaVar.c)[i] ? 0 : i + 1;
            }
            j = Math.max(j, this.M[i].s());
        }
        return j;
    }

    @Override // ly6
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

    @Override // ly6
    public final void o(ky6 ky6Var, long j) {
        this.J = ky6Var;
        or4 or4Var = this.w;
        if (or4Var == null) {
            this.F.e();
            A();
        } else {
            a0(0, 3).g(or4Var);
            z(new ut5(-9223372036854775807L, new long[]{0}, new long[]{0}));
            B();
            this.g0 = j;
        }
    }

    @Override // ly6
    public final m9c p() {
        f();
        return (m9c) this.S.a;
    }

    public final boolean q() {
        return this.g0 != -9223372036854775807L;
    }

    @Override // nfa
    public final boolean r(nf6 nf6Var) {
        if (this.j0) {
            return false;
        }
        f27 f27Var = this.y;
        if (f27Var.V() || this.h0) {
            return false;
        }
        if ((this.P || this.w != null) && this.c0 == 0) {
            return false;
        }
        boolean e = this.F.e();
        if (f27Var.Z()) {
            return e;
        }
        A();
        return true;
    }

    @Override // nfa
    public final long s() {
        long j;
        boolean z;
        f();
        if (this.j0 || this.c0 == 0) {
            return Long.MIN_VALUE;
        }
        if (q()) {
            return this.g0;
        }
        if (this.Q) {
            int length = this.M.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                zfa zfaVar = this.S;
                if (((boolean[]) zfaVar.b)[i] && ((boolean[]) zfaVar.c)[i]) {
                    a0a a0aVar = this.M[i];
                    synchronized (a0aVar) {
                        z = a0aVar.z;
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

    @Override // nfa
    public final void t(long j) {
        boolean z;
        if (this.c0 <= 0 || q()) {
            return;
        }
        boolean z2 = false;
        if (this.X != Long.MIN_VALUE) {
            f();
            boolean z3 = true;
            int i = 0;
            while (true) {
                a0a[] a0aVarArr = this.M;
                if (i >= a0aVarArr.length) {
                    break;
                }
                zfa zfaVar = this.S;
                if (((boolean[]) zfaVar.c)[i] && (((boolean[]) zfaVar.b)[i] || !this.Q)) {
                    a0a a0aVar = a0aVarArr[i];
                    synchronized (a0aVar) {
                        z = a0aVar.x != -1;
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

    public final void u() {
        rk7 a;
        long j = this.x;
        if (this.k0 || this.P || !this.O || this.T == null) {
            return;
        }
        boolean z = false;
        for (a0a a0aVar : this.M) {
            if (a0aVar.y() == null) {
                return;
            }
        }
        ot2 ot2Var = this.F;
        synchronized (ot2Var) {
            ot2Var.b = false;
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
            or4 y = this.M[i2].y();
            y.getClass();
            int h = al7.h(y.t);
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
        l9c[] l9cVarArr = new l9c[length];
        boolean[] zArr = new boolean[length];
        int i4 = 0;
        while (i4 < length) {
            or4 y2 = this.M[i4].y();
            y2.getClass();
            String str = y2.t;
            boolean i5 = al7.i(str);
            boolean z2 = (i5 || al7.m(str)) ? true : z;
            zArr[i4] = z2;
            boolean z3 = z;
            this.Q |= z2;
            this.R = (j != -9223372036854775807L && length == 1 && al7.k(str)) ? true : z3 ? 1 : 0;
            bq5 bq5Var = this.K;
            if (bq5Var != null) {
                int i6 = bq5Var.a;
                if (i5 || this.N[i4].b) {
                    rk7 rk7Var = y2.m;
                    if (rk7Var == null) {
                        pk7[] pk7VarArr = new pk7[1];
                        pk7VarArr[z3 ? 1 : 0] = bq5Var;
                        a = new rk7(pk7VarArr);
                    } else {
                        pk7[] pk7VarArr2 = new pk7[1];
                        pk7VarArr2[z3 ? 1 : 0] = bq5Var;
                        a = rk7Var.a(pk7VarArr2);
                    }
                    nr4 a2 = y2.a();
                    a2.l = a;
                    y2 = new or4(a2);
                }
                if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                    nr4 a3 = y2.a();
                    a3.i = i6;
                    y2 = new or4(a3);
                }
            }
            int w = this.c.w(y2);
            nr4 a4 = y2.a();
            a4.W = w;
            or4 or4Var = new or4(a4);
            if (i4 != i3) {
                nr4 a5 = or4Var.a();
                a5.m = Integer.toString(i3);
                or4Var = new or4(a5);
            }
            String num = Integer.toString(i4);
            or4[] or4VarArr = new or4[1];
            or4VarArr[z3 ? 1 : 0] = or4Var;
            l9cVarArr[i4] = new l9c(num, or4VarArr);
            this.M[i4].K(this.X);
            i4++;
            z = z3 ? 1 : 0;
        }
        m9c m9cVar = new m9c(l9cVarArr);
        zfa zfaVar = new zfa();
        zfaVar.a = m9cVar;
        zfaVar.b = zArr;
        int i7 = m9cVar.a;
        zfaVar.c = new boolean[i7];
        zfaVar.d = new boolean[i7];
        this.S = zfaVar;
        if (this.R && this.U == -9223372036854775807L) {
            this.U = j;
            this.T = new x29(this, this.T);
        }
        this.h.v(this.U, this.T, this.V);
        this.P = true;
        ky6 ky6Var = this.J;
        ky6Var.getClass();
        ky6Var.a(this);
    }

    public final void v(int i) {
        f();
        zfa zfaVar = this.S;
        boolean[] zArr = (boolean[]) zfaVar.d;
        if (zArr[i]) {
            return;
        }
        or4 or4Var = ((m9c) zfaVar.a).a(i).d[0];
        this.e.i(al7.h(or4Var.t), or4Var, 0, null, this.f0);
        zArr[i] = true;
    }

    @Override // bf6
    public final void w(ef6 ef6Var, long j, long j2, boolean z) {
        z29 z29Var = (z29) ef6Var;
        q9b q9bVar = z29Var.c;
        ye6 ye6Var = new ye6(z29Var.a, z29Var.w, j);
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        ze6 ze6Var = new ze6(ye6Var);
        this.d.getClass();
        this.e.o(ze6Var, 1, -1, null, 0, null, z29Var.s, this.U);
        if (z) {
            return;
        }
        for (a0a a0aVar : this.M) {
            a0aVar.G(false);
        }
        if (this.c0 > 0) {
            ky6 ky6Var = this.J;
            ky6Var.getClass();
            ky6Var.q(this);
        }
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
                for (a0a a0aVar : this.M) {
                    a0aVar.G(false);
                }
                ky6 ky6Var = this.J;
                ky6Var.getClass();
                ky6Var.q(this);
            }
        }
    }

    public final p9c y(b39 b39Var) {
        int length = this.M.length;
        for (int i = 0; i < length; i++) {
            if (b39Var.equals(this.N[i])) {
                return this.M[i];
            }
        }
        if (this.O) {
            vnd.f("ProgressiveMediaPeriod", "Extractor added new track (id=" + b39Var.a + ") after finishing tracks.");
            return new wq3();
        }
        a0a a0aVar = new a0a(this.n, this.c, this.f);
        y29 y29Var = new y29(a0aVar);
        a0aVar.f = this;
        int i2 = length + 1;
        b39[] b39VarArr = (b39[]) Arrays.copyOf(this.N, i2);
        b39VarArr[length] = b39Var;
        String str = dkc.a;
        this.N = b39VarArr;
        a0a[] a0aVarArr = (a0a[]) Arrays.copyOf(this.M, i2);
        a0aVarArr[length] = a0aVar;
        this.M = a0aVarArr;
        y29[] y29VarArr = (y29[]) Arrays.copyOf(this.L, i2);
        y29VarArr[length] = y29Var;
        this.L = y29VarArr;
        return y29Var;
    }

    public final void z(c6a c6aVar) {
        this.T = this.K == null ? c6aVar : new td0(-9223372036854775807L);
        this.U = c6aVar.h();
        boolean z = !this.e0 && c6aVar.h() == -9223372036854775807L;
        this.V = z;
        this.W = z ? (byte) 7 : (byte) 1;
        if (this.P) {
            this.h.v(this.U, c6aVar, z);
        } else {
            u();
        }
    }
}
