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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class uc9 implements u67, tf4, qn6, un6, z9a {
    public static final Map o0;
    public static final gx4 p0;
    public final ma7 H;
    public final lw2 I;
    public final oc9 J;
    public final oc9 K;
    public final Handler L;
    public t67 M;
    public zx5 N;
    public qc9[] O;
    public aaa[] P;
    public tc9[] Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public qqa V;
    public iga W;
    public long X;
    public boolean Y;
    public byte Z;
    public final Uri a;
    public long a0 = Long.MIN_VALUE;
    public final kc3 b;
    public boolean b0;
    public final jy3 c;
    public boolean c0;
    public final jxe d;
    public boolean d0;
    public final lr e;
    public boolean e0;
    public final gy3 f;
    public int f0;
    public final ArrayList g0;
    public final wc9 h;
    public boolean h0;
    public long i0;
    public long j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public final z63 n;
    public boolean n0;
    public final String r;
    public final long s;
    public final gx4 w;
    public final long x;
    public final ma7 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        o0 = DesugarCollections.unmodifiableMap(hashMap);
        fx4 fx4Var = new fx4();
        fx4Var.a = "icy";
        fx4Var.s = lt7.n("application/x-icy");
        p0 = new gx4(fx4Var);
    }

    public uc9(Uri uri, kc3 kc3Var, ma7 ma7Var, jy3 jy3Var, gy3 gy3Var, jxe jxeVar, lr lrVar, wc9 wc9Var, z63 z63Var, String str, int i, gx4 gx4Var, long j, hq9 hq9Var) {
        this.a = uri;
        this.b = kc3Var;
        this.c = jy3Var;
        this.f = gy3Var;
        this.d = jxeVar;
        this.e = lrVar;
        this.h = wc9Var;
        this.n = z63Var;
        this.r = str;
        this.s = i;
        this.w = gx4Var;
        this.y = hq9Var != null ? new ma7((Object) hq9Var, (byte) 5) : new ma7("ProgressiveMediaPeriod");
        this.H = ma7Var;
        this.x = j;
        this.I = new lw2();
        this.J = new oc9(this, (byte) 1);
        this.K = new oc9(this, (byte) 2);
        this.L = swc.r(null);
        this.Q = new tc9[0];
        this.P = new aaa[0];
        this.O = new qc9[0];
        this.g0 = new ArrayList();
        this.j0 = -9223372036854775807L;
        this.Z = (byte) 1;
    }

    public final llc A(tc9 tc9Var) {
        int length = this.P.length;
        for (int i = 0; i < length; i++) {
            if (tc9Var.equals(this.Q[i])) {
                return this.P[i];
            }
        }
        if (this.R) {
            b2e.g("ProgressiveMediaPeriod", "Extractor added new track (id=" + tc9Var.a + ") after finishing tracks.");
            return new jv3();
        }
        aaa aaaVar = new aaa(this.n, this.c, this.f);
        qc9 qc9Var = new qc9(aaaVar);
        aaaVar.f = this;
        int i2 = length + 1;
        tc9[] tc9VarArr = (tc9[]) Arrays.copyOf(this.Q, i2);
        tc9VarArr[length] = tc9Var;
        String str = swc.a;
        this.Q = tc9VarArr;
        aaa[] aaaVarArr = (aaa[]) Arrays.copyOf(this.P, i2);
        aaaVarArr[length] = aaaVar;
        this.P = aaaVarArr;
        qc9[] qc9VarArr = (qc9[]) Arrays.copyOf(this.O, i2);
        qc9VarArr[length] = qc9Var;
        this.O = qc9VarArr;
        return qc9Var;
    }

    public final void B(iga igaVar) {
        this.W = this.N == null ? igaVar : new kf0(-9223372036854775807L);
        this.X = igaVar.h();
        boolean z = !this.h0 && igaVar.h() == -9223372036854775807L;
        this.Y = z;
        this.Z = z ? (byte) 7 : (byte) 1;
        if (this.S) {
            this.h.v(this.X, igaVar, z);
        } else {
            x();
        }
    }

    public final void C() {
        rc9 rc9Var = new rc9(this, this.a, this.b, this.H, this, this.I);
        if (this.S) {
            tjf.q(r());
            long j = this.a0;
            if (j == Long.MIN_VALUE) {
                j = this.X;
            }
            if (j != -9223372036854775807L && this.j0 > j) {
                this.m0 = true;
                this.j0 = -9223372036854775807L;
                return;
            }
            iga igaVar = this.W;
            igaVar.getClass();
            long j2 = igaVar.f(this.j0).a.b;
            long j3 = this.j0;
            rc9Var.h.a = j2;
            rc9Var.s = j3;
            rc9Var.r = true;
            rc9Var.y = false;
            for (aaa aaaVar : this.P) {
                aaaVar.t = this.j0;
            }
            this.j0 = -9223372036854775807L;
        }
        this.l0 = j();
        this.y.C0(rc9Var, this, this.d.g(this.Z));
    }

    public final boolean D() {
        return this.c0 || r();
    }

    @Override // qn6
    public final void F(tn6 tn6Var, long j, long j2, int i) {
        rc9 rc9Var = (rc9) tn6Var;
        rkb rkbVar = rc9Var.c;
        nn6 nn6Var = new nn6(rc9Var.a, rc9Var.w, j);
        if (i != 0) {
            nn6Var.d = rkbVar.c;
            nn6Var.e = rkbVar.d;
            nn6Var.f = j2;
            nn6Var.g = rkbVar.b;
        }
        this.e.v(new on6(nn6Var), 1, -1, null, 0, null, rc9Var.s, this.X, i);
    }

    @Override // qn6
    public final rn6 V(tn6 tn6Var, long j, long j2, IOException iOException, int i) {
        long min;
        rn6 rn6Var;
        iga igaVar;
        rc9 rc9Var = (rc9) tn6Var;
        rkb rkbVar = rc9Var.c;
        nn6 nn6Var = new nn6(rc9Var.a, rc9Var.w, j);
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        on6 on6Var = new on6(nn6Var);
        String str = swc.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof be8) || (th instanceof FileNotFoundException) || (th instanceof ru5) || (th instanceof vn6) || ((th instanceof nc3) && ((nc3) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            rn6Var = ma7.H;
        } else {
            int j3 = j();
            int i2 = j3 > this.l0 ? 1 : 0;
            if (this.h0 || !((igaVar = this.W) == null || igaVar.h() == -9223372036854775807L)) {
                this.l0 = j3;
            } else if (!this.S || D()) {
                this.c0 = this.S;
                this.i0 = 0L;
                this.l0 = 0;
                for (aaa aaaVar : this.P) {
                    aaaVar.G(false);
                }
                rc9Var.h.a = 0L;
                rc9Var.s = 0L;
                rc9Var.r = true;
                rc9Var.y = false;
            } else {
                this.k0 = true;
                rn6Var = ma7.y;
            }
            rn6Var = new rn6(i2, min);
        }
        this.e.s(on6Var, 1, -1, null, 0, null, rc9Var.s, this.X, iOException, !rn6Var.a());
        return rn6Var;
    }

    @Override // tf4
    public final void Z() {
        this.R = true;
        this.L.post(this.J);
    }

    @Override // z9a
    public final void a() {
        this.L.post(this.J);
    }

    @Override // u67
    public final long b(long j) {
        this.a0 = j;
        for (aaa aaaVar : this.P) {
            aaaVar.K(j);
        }
        return j;
    }

    @Override // un6
    public final void c() {
        for (aaa aaaVar : this.P) {
            aaaVar.G(true);
            dy3 dy3Var = aaaVar.h;
            if (dy3Var != null) {
                dy3Var.c(aaaVar.e);
                aaaVar.h = null;
                aaaVar.g = null;
            }
        }
        ma7 ma7Var = this.H;
        rf4 rf4Var = (rf4) ma7Var.c;
        if (rf4Var != null) {
            rf4Var.release();
            ma7Var.c = null;
        }
        ma7Var.d = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r6v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v18, types: [fg7, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // u67
    public final long d(le4[] le4VarArr, boolean[] zArr, caa[] caaVarArr, boolean[] zArr2, long j) {
        int i;
        ?? r9;
        ArrayList arrayList;
        boolean[] zArr3;
        ilc ilcVar;
        le4 le4Var;
        le4[] le4VarArr2 = le4VarArr;
        long j2 = j;
        g();
        qqa qqaVar = this.V;
        ilc ilcVar2 = (ilc) qqaVar.b;
        boolean[] zArr4 = (boolean[]) qqaVar.d;
        int i2 = this.f0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = 1;
            if (i4 >= le4VarArr2.length) {
                r9 = false;
                break;
            }
            le4 le4Var2 = le4VarArr2[i4];
            if (le4Var2 != null && Objects.equals(ilcVar2.a(ilcVar2.b(le4Var2.c())).d[0].t, "application/x-itut-t35")) {
                r9 = true;
                break;
            }
            i4++;
        }
        int i5 = 0;
        while (true) {
            int length = le4VarArr2.length;
            arrayList = this.g0;
            if (i5 >= length) {
                break;
            }
            caa caaVar = caaVarArr[i5];
            if (caaVar != null && (le4VarArr2[i5] == null || !zArr[i5] || (r9 != false && (caaVar instanceof fg7)))) {
                if (caaVar instanceof fg7) {
                    fg7 fg7Var = (fg7) caaVar;
                    arrayList.remove(fg7Var);
                    int i6 = fg7Var.a.a;
                    tjf.q(zArr4[i6]);
                    this.f0--;
                    zArr4[i6] = false;
                    int i7 = fg7Var.b.a;
                    tjf.q(zArr4[i7]);
                    this.f0--;
                    zArr4[i7] = false;
                } else {
                    int i8 = ((sc9) caaVar).a;
                    tjf.q(zArr4[i8]);
                    this.f0--;
                    zArr4[i8] = false;
                }
                caaVarArr[i5] = null;
            }
            i5++;
        }
        boolean z = !this.b0 ? j2 == 0 || this.U : i2 != 0;
        int i9 = 0;
        boolean z2 = false;
        while (i9 < le4VarArr2.length) {
            if (caaVarArr[i9] != null || (le4Var = le4VarArr2[i9]) == null) {
                zArr3 = zArr4;
                ilcVar = ilcVar2;
            } else {
                tjf.q(le4Var.length() == i ? i : i3);
                tjf.q(le4Var.j(i3) == 0 ? i : i3);
                int b = ilcVar2.b(le4Var.c());
                tjf.q(!zArr4[b]);
                boolean z3 = i;
                this.f0++;
                zArr4[b] = z3;
                z2 |= le4Var.n().z;
                int i10 = i3;
                sc9 sc9Var = new sc9(this, b, le4Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && r9 == false && lt7.m(le4Var.n().t)) {
                    int i11 = i10;
                    while (i11 < ilcVar2.a) {
                        if (gp2.f(ilcVar2.a(i11).d[i10])) {
                            tjf.q(!zArr4[i11]);
                            this.f0++;
                            zArr4[i11] = z3;
                            zArr3 = zArr4;
                            ilcVar = ilcVar2;
                            ?? fg7Var2 = new fg7(sc9Var, new sc9(this, i11, i10), le4Var.n());
                            arrayList.add(fg7Var2);
                            sc9Var = fg7Var2;
                            break;
                        }
                        i11++;
                        i10 = 0;
                    }
                }
                zArr3 = zArr4;
                ilcVar = ilcVar2;
                caaVarArr[i9] = sc9Var;
                zArr2[i9] = z3;
                if (!z) {
                    aaa aaaVar = this.P[b];
                    z = (aaaVar.v() == 0 || aaaVar.J(j2, z3)) ? false : true;
                }
            }
            i9++;
            le4VarArr2 = le4VarArr;
            zArr4 = zArr3;
            ilcVar2 = ilcVar;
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
            ma7 ma7Var = this.y;
            if (ma7Var.d0()) {
                for (aaa aaaVar2 : this.P) {
                    aaaVar2.l();
                }
                ma7Var.p();
            } else {
                boolean z4 = false;
                this.m0 = false;
                aaa[] aaaVarArr = this.P;
                int length2 = aaaVarArr.length;
                int i12 = 0;
                while (i12 < length2) {
                    aaaVarArr[i12].G(z4);
                    i12++;
                    z4 = false;
                }
            }
        } else if (z) {
            j2 = m(j2);
            for (int i13 = 0; i13 < caaVarArr.length; i13++) {
                caa caaVar2 = caaVarArr[i13];
                if (caaVar2 != null) {
                    zArr2[i13] = true;
                    if (caaVar2 instanceof fg7) {
                        fg7 fg7Var3 = (fg7) caaVar2;
                        fg7Var3.e.clear();
                        fg7Var3.h = null;
                        fg7Var3.n = -9223372036854775807L;
                        fg7Var3.r = false;
                        fg7Var3.s = false;
                        fg7Var3.d.clear();
                    }
                }
            }
        }
        this.b0 = true;
        return j2;
    }

    @Override // u67
    public final void e() {
        this.e0 = true;
    }

    @Override // zpa
    public final boolean f() {
        boolean z;
        if (this.m0 || !this.y.d0()) {
            return false;
        }
        lw2 lw2Var = this.I;
        synchronized (lw2Var) {
            z = lw2Var.b;
        }
        return z;
    }

    public final void g() {
        tjf.q(this.S);
        this.V.getClass();
        this.W.getClass();
    }

    @Override // zpa
    public final long h() {
        return v();
    }

    @Override // u67
    public final long i(long j, jga jgaVar) {
        g();
        if (!this.W.c()) {
            return 0L;
        }
        hga f = this.W.f(j);
        return jgaVar.a(j, f.a.a, f.b.a);
    }

    public final int j() {
        int i = 0;
        for (aaa aaaVar : this.P) {
            i += aaaVar.z();
        }
        return i;
    }

    @Override // u67
    public final void k() {
        int g = this.d.g(this.Z);
        ma7 ma7Var = this.y;
        IOException iOException = (IOException) ma7Var.d;
        if (iOException != null) {
            throw iOException;
        }
        sn6 sn6Var = (sn6) ma7Var.c;
        if (sn6Var != null) {
            if (g == Integer.MIN_VALUE) {
                g = sn6Var.a;
            }
            IOException iOException2 = sn6Var.e;
            if (iOException2 != null && sn6Var.f > g) {
                throw iOException2;
            }
        }
        if (this.m0 && !this.S) {
            throw be8.a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // qn6
    public final void l(tn6 tn6Var, long j, long j2, boolean z) {
        rc9 rc9Var = (rc9) tn6Var;
        rkb rkbVar = rc9Var.c;
        nn6 nn6Var = new nn6(rc9Var.a, rc9Var.w, j);
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        on6 on6Var = new on6(nn6Var);
        this.d.getClass();
        this.e.p(on6Var, 1, -1, null, 0, null, rc9Var.s, this.X);
        if (z) {
            return;
        }
        for (aaa aaaVar : this.P) {
            aaaVar.G(false);
        }
        if (this.f0 > 0) {
            t67 t67Var = this.M;
            t67Var.getClass();
            t67Var.R(this);
        }
    }

    @Override // u67
    public final long m(long j) {
        int i;
        ArrayList arrayList = this.g0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            fg7 fg7Var = (fg7) obj;
            fg7Var.e.clear();
            fg7Var.h = null;
            fg7Var.n = -9223372036854775807L;
            fg7Var.r = false;
            fg7Var.s = false;
            fg7Var.d.clear();
        }
        g();
        boolean[] zArr = (boolean[]) this.V.c;
        if (!this.W.c()) {
            j = 0;
        }
        this.c0 = false;
        boolean z = this.i0 == j;
        this.i0 = j;
        if (r()) {
            this.j0 = j;
            return j;
        }
        byte b = this.Z;
        ma7 ma7Var = this.y;
        if (b != 7 && (this.m0 || ma7Var.d0())) {
            int length = this.P.length;
            for (int i3 = 0; i3 < length; i3++) {
                aaa aaaVar = this.P[i3];
                if (!this.O[i3].d.get()) {
                    if (this.U) {
                        aaaVar.I(aaaVar.q);
                    } else {
                        long r = aaaVar.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = aaaVar.q) == 0 && z) {
                            aaaVar.I(i);
                        } else if (aaaVar.J(j, this.m0)) {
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
        if (ma7Var.d0()) {
            for (aaa aaaVar2 : this.P) {
                aaaVar2.l();
            }
            ma7Var.p();
            return j;
        }
        ma7Var.d = null;
        for (aaa aaaVar3 : this.P) {
            aaaVar3.G(false);
        }
        return j;
    }

    @Override // tf4
    public final llc m1(int i, int i2) {
        return A(new tc9(i, false));
    }

    @Override // u67
    public final void n(long j) {
        if (this.U) {
            return;
        }
        g();
        if (r()) {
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
                qqa qqaVar = this.V;
                qqaVar.getClass();
                i = ((boolean[]) qqaVar.d)[i] ? 0 : i + 1;
            }
            j = Math.max(j, this.P[i].s());
        }
        return j;
    }

    @Override // u67
    public final long p() {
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

    @Override // u67
    public final void q(t67 t67Var, long j) {
        this.M = t67Var;
        gx4 gx4Var = this.w;
        if (gx4Var == null) {
            this.I.e();
            C();
        } else {
            m1(0, 3).g(gx4Var);
            B(new v16(-9223372036854775807L, new long[]{0}, new long[]{0}));
            Z();
            this.j0 = j;
        }
    }

    public final boolean r() {
        return this.j0 != -9223372036854775807L;
    }

    @Override // u67
    public final ilc s() {
        g();
        return (ilc) this.V.b;
    }

    @Override // zpa
    public final boolean t(co6 co6Var) {
        if (this.m0) {
            return false;
        }
        ma7 ma7Var = this.y;
        if (ma7Var.Z() || this.k0) {
            return false;
        }
        if ((this.S || this.w != null) && this.f0 == 0) {
            return false;
        }
        boolean e = this.I.e();
        if (ma7Var.d0()) {
            return e;
        }
        C();
        return true;
    }

    @Override // qn6
    public final void u(tn6 tn6Var, long j, long j2) {
        rc9 rc9Var = (rc9) tn6Var;
        if (this.X == -9223372036854775807L && this.W != null) {
            long o = o(true);
            long j3 = o == Long.MIN_VALUE ? 0L : o + 10000;
            this.X = j3;
            this.h.v(j3, this.W, this.Y);
        }
        rkb rkbVar = rc9Var.c;
        nn6 nn6Var = new nn6(rc9Var.a, rc9Var.w, j);
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        on6 on6Var = new on6(nn6Var);
        this.d.getClass();
        this.e.r(on6Var, 1, -1, null, 0, null, rc9Var.s, this.X);
        this.m0 = true;
        t67 t67Var = this.M;
        t67Var.getClass();
        t67Var.R(this);
    }

    @Override // zpa
    public final long v() {
        long j;
        boolean z;
        g();
        if (this.m0 || this.f0 == 0) {
            return Long.MIN_VALUE;
        }
        if (r()) {
            return this.j0;
        }
        if (this.T) {
            int length = this.P.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                qqa qqaVar = this.V;
                if (((boolean[]) qqaVar.c)[i] && ((boolean[]) qqaVar.d)[i]) {
                    aaa aaaVar = this.P[i];
                    synchronized (aaaVar) {
                        z = aaaVar.z;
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

    @Override // zpa
    public final void w(long j) {
        boolean z;
        if (this.f0 <= 0 || r()) {
            return;
        }
        boolean z2 = false;
        if (this.a0 != Long.MIN_VALUE) {
            g();
            boolean z3 = true;
            int i = 0;
            while (true) {
                aaa[] aaaVarArr = this.P;
                if (i >= aaaVarArr.length) {
                    break;
                }
                qqa qqaVar = this.V;
                if (((boolean[]) qqaVar.d)[i] && (((boolean[]) qqaVar.c)[i] || !this.T)) {
                    aaa aaaVar = aaaVarArr[i];
                    synchronized (aaaVar) {
                        z = aaaVar.x != -1;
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

    public final void x() {
        long j;
        if (this.n0 || this.S || !this.R || this.W == null) {
            return;
        }
        for (aaa aaaVar : this.P) {
            if (aaaVar.y() == null) {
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
            gx4 y = this.P[i2].y();
            y.getClass();
            int h = lt7.h(y.t);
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
        hlc[] hlcVarArr = new hlc[length];
        boolean[] zArr = new boolean[length];
        int i4 = 0;
        while (true) {
            j = this.x;
            if (i4 >= length) {
                break;
            }
            gx4 y2 = this.P[i4].y();
            y2.getClass();
            String str = y2.t;
            boolean i5 = lt7.i(str);
            boolean z = i5 || lt7.m(str);
            zArr[i4] = z;
            this.T |= z;
            this.U = j != -9223372036854775807L && length == 1 && lt7.k(str);
            zx5 zx5Var = this.N;
            if (zx5Var != null) {
                int i6 = zx5Var.a;
                if (i5 || this.Q[i4].b) {
                    ct7 ct7Var = y2.m;
                    ct7 ct7Var2 = ct7Var == null ? new ct7(zx5Var) : ct7Var.a(zx5Var);
                    fx4 a = y2.a();
                    a.l = ct7Var2;
                    y2 = new gx4(a);
                }
                if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                    fx4 a2 = y2.a();
                    a2.i = i6;
                    y2 = new gx4(a2);
                }
            }
            int D0 = this.c.D0(y2);
            fx4 a3 = y2.a();
            a3.W = D0;
            gx4 gx4Var = new gx4(a3);
            if (i4 != i3) {
                fx4 a4 = gx4Var.a();
                a4.m = Integer.toString(i3);
                gx4Var = new gx4(a4);
            }
            hlcVarArr[i4] = new hlc(Integer.toString(i4), gx4Var);
            this.P[i4].K(this.a0);
            i4++;
        }
        this.V = new qqa(new ilc(hlcVarArr), zArr);
        if (this.U && this.X == -9223372036854775807L) {
            this.X = j;
            this.W = new pc9(this, this.W);
        }
        this.h.v(this.X, this.W, this.Y);
        this.S = true;
        t67 t67Var = this.M;
        t67Var.getClass();
        t67Var.r(this);
    }

    public final void y(int i) {
        g();
        qqa qqaVar = this.V;
        boolean[] zArr = (boolean[]) qqaVar.e;
        if (zArr[i]) {
            return;
        }
        gx4 gx4Var = ((ilc) qqaVar.b).a(i).d[0];
        this.e.j(lt7.h(gx4Var.t), gx4Var, 0, null, this.i0);
        zArr[i] = true;
    }

    public final void z(int i) {
        g();
        if (this.k0) {
            if ((!this.T || ((boolean[]) this.V.c)[i]) && !this.P[i].A(false)) {
                this.j0 = 0L;
                this.k0 = false;
                this.c0 = true;
                this.i0 = 0L;
                this.l0 = 0;
                for (aaa aaaVar : this.P) {
                    aaaVar.G(false);
                }
                t67 t67Var = this.M;
                t67Var.getClass();
                t67Var.R(this);
            }
        }
    }

    @Override // tf4
    public final void z1(iga igaVar) {
        this.L.post(new x39(this, igaVar, (byte) 22));
    }
}
