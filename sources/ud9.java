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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ud9 implements j77, vf4, tn6, xn6, zaa {
    public static final Map o0;
    public static final ix4 p0;
    public final bb7 H;
    public final nw2 I;
    public final od9 J;
    public final od9 K;
    public final Handler L;
    public i77 M;
    public dy5 N;
    public qd9[] O;
    public aba[] P;
    public td9[] Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public qra V;
    public iha W;
    public long X;
    public boolean Y;
    public byte Z;
    public final Uri a;
    public long a0 = Long.MIN_VALUE;
    public final mc3 b;
    public boolean b0;
    public final ly3 c;
    public boolean c0;
    public final sye d;
    public boolean d0;
    public final lr e;
    public boolean e0;
    public final iy3 f;
    public int f0;
    public final ArrayList g0;
    public final wd9 h;
    public boolean h0;
    public long i0;
    public long j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public final b73 n;
    public boolean n0;
    public final String r;
    public final long s;
    public final ix4 w;
    public final long x;
    public final bb7 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        o0 = DesugarCollections.unmodifiableMap(hashMap);
        hx4 hx4Var = new hx4();
        hx4Var.a = "icy";
        hx4Var.s = zt7.n("application/x-icy");
        p0 = new ix4(hx4Var);
    }

    public ud9(Uri uri, mc3 mc3Var, bb7 bb7Var, ly3 ly3Var, iy3 iy3Var, sye syeVar, lr lrVar, wd9 wd9Var, b73 b73Var, String str, int i, ix4 ix4Var, long j, hr9 hr9Var) {
        this.a = uri;
        this.b = mc3Var;
        this.c = ly3Var;
        this.f = iy3Var;
        this.d = syeVar;
        this.e = lrVar;
        this.h = wd9Var;
        this.n = b73Var;
        this.r = str;
        this.s = i;
        this.w = ix4Var;
        this.y = hr9Var != null ? new bb7((Object) hr9Var, (byte) 5) : new bb7("ProgressiveMediaPeriod");
        this.H = bb7Var;
        this.x = j;
        this.I = new nw2();
        this.J = new od9(this, (byte) 1);
        this.K = new od9(this, (byte) 2);
        this.L = ayc.r(null);
        this.Q = new td9[0];
        this.P = new aba[0];
        this.O = new qd9[0];
        this.g0 = new ArrayList();
        this.j0 = -9223372036854775807L;
        this.Z = (byte) 1;
    }

    public final vmc A(td9 td9Var) {
        int length = this.P.length;
        for (int i = 0; i < length; i++) {
            if (td9Var.equals(this.Q[i])) {
                return this.P[i];
            }
        }
        if (this.R) {
            j3e.g("ProgressiveMediaPeriod", "Extractor added new track (id=" + td9Var.a + ") after finishing tracks.");
            return new lv3();
        }
        aba abaVar = new aba(this.n, this.c, this.f);
        qd9 qd9Var = new qd9(abaVar);
        abaVar.f = this;
        int i2 = length + 1;
        td9[] td9VarArr = (td9[]) Arrays.copyOf(this.Q, i2);
        td9VarArr[length] = td9Var;
        String str = ayc.a;
        this.Q = td9VarArr;
        aba[] abaVarArr = (aba[]) Arrays.copyOf(this.P, i2);
        abaVarArr[length] = abaVar;
        this.P = abaVarArr;
        qd9[] qd9VarArr = (qd9[]) Arrays.copyOf(this.O, i2);
        qd9VarArr[length] = qd9Var;
        this.O = qd9VarArr;
        return qd9Var;
    }

    @Override // vf4
    public final void A1(iha ihaVar) {
        this.L.post(new l49(this, ihaVar, (byte) 25));
    }

    public final void B(iha ihaVar) {
        this.W = this.N == null ? ihaVar : new kf0(-9223372036854775807L);
        this.X = ihaVar.h();
        boolean z = !this.h0 && ihaVar.h() == -9223372036854775807L;
        this.Y = z;
        this.Z = z ? (byte) 7 : (byte) 1;
        if (this.S) {
            this.h.v(this.X, ihaVar, z);
        } else {
            x();
        }
    }

    public final void C() {
        rd9 rd9Var = new rd9(this, this.a, this.b, this.H, this, this.I);
        if (this.S) {
            alf.q(r());
            long j = this.a0;
            if (j == Long.MIN_VALUE) {
                j = this.X;
            }
            if (j != -9223372036854775807L && this.j0 > j) {
                this.m0 = true;
                this.j0 = -9223372036854775807L;
                return;
            }
            iha ihaVar = this.W;
            ihaVar.getClass();
            long j2 = ihaVar.f(this.j0).a.b;
            long j3 = this.j0;
            rd9Var.h.a = j2;
            rd9Var.s = j3;
            rd9Var.r = true;
            rd9Var.y = false;
            for (aba abaVar : this.P) {
                abaVar.t = this.j0;
            }
            this.j0 = -9223372036854775807L;
        }
        this.l0 = j();
        this.y.C0(rd9Var, this, this.d.e(this.Z));
    }

    public final boolean D() {
        return this.c0 || r();
    }

    @Override // tn6
    public final void F(wn6 wn6Var, long j, long j2, int i) {
        rd9 rd9Var = (rd9) wn6Var;
        qlb qlbVar = rd9Var.c;
        qn6 qn6Var = new qn6(rd9Var.a, rd9Var.w, j);
        if (i != 0) {
            qn6Var.d = qlbVar.c;
            qn6Var.e = qlbVar.d;
            qn6Var.f = j2;
            qn6Var.g = qlbVar.b;
        }
        this.e.v(new rn6(qn6Var), 1, -1, null, 0, null, rd9Var.s, this.X, i);
    }

    @Override // tn6
    public final un6 V(wn6 wn6Var, long j, long j2, IOException iOException, int i) {
        long min;
        un6 un6Var;
        iha ihaVar;
        rd9 rd9Var = (rd9) wn6Var;
        qlb qlbVar = rd9Var.c;
        qn6 qn6Var = new qn6(rd9Var.a, rd9Var.w, j);
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        rn6 rn6Var = new rn6(qn6Var);
        String str = ayc.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof bf8) || (th instanceof FileNotFoundException) || (th instanceof vu5) || (th instanceof yn6) || ((th instanceof pc3) && ((pc3) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            un6Var = bb7.H;
        } else {
            int j3 = j();
            int i2 = j3 > this.l0 ? 1 : 0;
            if (this.h0 || !((ihaVar = this.W) == null || ihaVar.h() == -9223372036854775807L)) {
                this.l0 = j3;
            } else if (!this.S || D()) {
                this.c0 = this.S;
                this.i0 = 0L;
                this.l0 = 0;
                for (aba abaVar : this.P) {
                    abaVar.G(false);
                }
                rd9Var.h.a = 0L;
                rd9Var.s = 0L;
                rd9Var.r = true;
                rd9Var.y = false;
            } else {
                this.k0 = true;
                un6Var = bb7.y;
            }
            un6Var = new un6(i2, min);
        }
        this.e.s(rn6Var, 1, -1, null, 0, null, rd9Var.s, this.X, iOException, !un6Var.a());
        return un6Var;
    }

    @Override // zaa
    public final void a() {
        this.L.post(this.J);
    }

    @Override // vf4
    public final void a0() {
        this.R = true;
        this.L.post(this.J);
    }

    @Override // j77
    public final long b(long j) {
        this.a0 = j;
        for (aba abaVar : this.P) {
            abaVar.K(j);
        }
        return j;
    }

    @Override // xn6
    public final void c() {
        for (aba abaVar : this.P) {
            abaVar.G(true);
            fy3 fy3Var = abaVar.h;
            if (fy3Var != null) {
                fy3Var.c(abaVar.e);
                abaVar.h = null;
                abaVar.g = null;
            }
        }
        bb7 bb7Var = this.H;
        tf4 tf4Var = (tf4) bb7Var.c;
        if (tf4Var != null) {
            tf4Var.release();
            bb7Var.c = null;
        }
        bb7Var.d = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r6v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.lang.Object, ug7] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // j77
    public final long d(ne4[] ne4VarArr, boolean[] zArr, cba[] cbaVarArr, boolean[] zArr2, long j) {
        int i;
        ?? r9;
        ArrayList arrayList;
        boolean[] zArr3;
        smc smcVar;
        ne4 ne4Var;
        ne4[] ne4VarArr2 = ne4VarArr;
        long j2 = j;
        g();
        qra qraVar = this.V;
        smc smcVar2 = (smc) qraVar.b;
        boolean[] zArr4 = (boolean[]) qraVar.d;
        int i2 = this.f0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = 1;
            if (i4 >= ne4VarArr2.length) {
                r9 = false;
                break;
            }
            ne4 ne4Var2 = ne4VarArr2[i4];
            if (ne4Var2 != null && Objects.equals(smcVar2.a(smcVar2.b(ne4Var2.c())).d[0].t, "application/x-itut-t35")) {
                r9 = true;
                break;
            }
            i4++;
        }
        int i5 = 0;
        while (true) {
            int length = ne4VarArr2.length;
            arrayList = this.g0;
            if (i5 >= length) {
                break;
            }
            cba cbaVar = cbaVarArr[i5];
            if (cbaVar != null && (ne4VarArr2[i5] == null || !zArr[i5] || (r9 != false && (cbaVar instanceof ug7)))) {
                if (cbaVar instanceof ug7) {
                    ug7 ug7Var = (ug7) cbaVar;
                    arrayList.remove(ug7Var);
                    int i6 = ug7Var.a.a;
                    alf.q(zArr4[i6]);
                    this.f0--;
                    zArr4[i6] = false;
                    int i7 = ug7Var.b.a;
                    alf.q(zArr4[i7]);
                    this.f0--;
                    zArr4[i7] = false;
                } else {
                    int i8 = ((sd9) cbaVar).a;
                    alf.q(zArr4[i8]);
                    this.f0--;
                    zArr4[i8] = false;
                }
                cbaVarArr[i5] = null;
            }
            i5++;
        }
        boolean z = !this.b0 ? j2 == 0 || this.U : i2 != 0;
        int i9 = 0;
        boolean z2 = false;
        while (i9 < ne4VarArr2.length) {
            if (cbaVarArr[i9] != null || (ne4Var = ne4VarArr2[i9]) == null) {
                zArr3 = zArr4;
                smcVar = smcVar2;
            } else {
                alf.q(ne4Var.length() == i ? i : i3);
                alf.q(ne4Var.j(i3) == 0 ? i : i3);
                int b = smcVar2.b(ne4Var.c());
                alf.q(!zArr4[b]);
                boolean z3 = i;
                this.f0++;
                zArr4[b] = z3;
                z2 |= ne4Var.n().z;
                int i10 = i3;
                sd9 sd9Var = new sd9(this, b, ne4Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && r9 == false && zt7.m(ne4Var.n().t)) {
                    int i11 = i10;
                    while (i11 < smcVar2.a) {
                        if (ip2.f(smcVar2.a(i11).d[i10])) {
                            alf.q(!zArr4[i11]);
                            this.f0++;
                            zArr4[i11] = z3;
                            zArr3 = zArr4;
                            smcVar = smcVar2;
                            ?? ug7Var2 = new ug7(sd9Var, new sd9(this, i11, i10), ne4Var.n());
                            arrayList.add(ug7Var2);
                            sd9Var = ug7Var2;
                            break;
                        }
                        i11++;
                        i10 = 0;
                    }
                }
                zArr3 = zArr4;
                smcVar = smcVar2;
                cbaVarArr[i9] = sd9Var;
                zArr2[i9] = z3;
                if (!z) {
                    aba abaVar = this.P[b];
                    z = (abaVar.v() == 0 || abaVar.J(j2, z3)) ? false : true;
                }
            }
            i9++;
            ne4VarArr2 = ne4VarArr;
            zArr4 = zArr3;
            smcVar2 = smcVar;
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
            bb7 bb7Var = this.y;
            if (bb7Var.d0()) {
                for (aba abaVar2 : this.P) {
                    abaVar2.l();
                }
                bb7Var.p();
            } else {
                boolean z4 = false;
                this.m0 = false;
                aba[] abaVarArr = this.P;
                int length2 = abaVarArr.length;
                int i12 = 0;
                while (i12 < length2) {
                    abaVarArr[i12].G(z4);
                    i12++;
                    z4 = false;
                }
            }
        } else if (z) {
            j2 = m(j2);
            for (int i13 = 0; i13 < cbaVarArr.length; i13++) {
                cba cbaVar2 = cbaVarArr[i13];
                if (cbaVar2 != null) {
                    zArr2[i13] = true;
                    if (cbaVar2 instanceof ug7) {
                        ug7 ug7Var3 = (ug7) cbaVar2;
                        ug7Var3.e.clear();
                        ug7Var3.h = null;
                        ug7Var3.n = -9223372036854775807L;
                        ug7Var3.r = false;
                        ug7Var3.s = false;
                        ug7Var3.d.clear();
                    }
                }
            }
        }
        this.b0 = true;
        return j2;
    }

    @Override // j77
    public final void e() {
        this.e0 = true;
    }

    @Override // zqa
    public final boolean f() {
        boolean z;
        if (this.m0 || !this.y.d0()) {
            return false;
        }
        nw2 nw2Var = this.I;
        synchronized (nw2Var) {
            z = nw2Var.b;
        }
        return z;
    }

    public final void g() {
        alf.q(this.S);
        this.V.getClass();
        this.W.getClass();
    }

    @Override // zqa
    public final long h() {
        return v();
    }

    @Override // j77
    public final long i(long j, jha jhaVar) {
        g();
        if (!this.W.c()) {
            return 0L;
        }
        hha f = this.W.f(j);
        return jhaVar.a(j, f.a.a, f.b.a);
    }

    public final int j() {
        int i = 0;
        for (aba abaVar : this.P) {
            i += abaVar.z();
        }
        return i;
    }

    @Override // j77
    public final void k() {
        int e = this.d.e(this.Z);
        bb7 bb7Var = this.y;
        IOException iOException = (IOException) bb7Var.d;
        if (iOException != null) {
            throw iOException;
        }
        vn6 vn6Var = (vn6) bb7Var.c;
        if (vn6Var != null) {
            if (e == Integer.MIN_VALUE) {
                e = vn6Var.a;
            }
            IOException iOException2 = vn6Var.e;
            if (iOException2 != null && vn6Var.f > e) {
                throw iOException2;
            }
        }
        if (this.m0 && !this.S) {
            throw bf8.a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // tn6
    public final void l(wn6 wn6Var, long j, long j2, boolean z) {
        rd9 rd9Var = (rd9) wn6Var;
        qlb qlbVar = rd9Var.c;
        qn6 qn6Var = new qn6(rd9Var.a, rd9Var.w, j);
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        rn6 rn6Var = new rn6(qn6Var);
        this.d.getClass();
        this.e.p(rn6Var, 1, -1, null, 0, null, rd9Var.s, this.X);
        if (z) {
            return;
        }
        for (aba abaVar : this.P) {
            abaVar.G(false);
        }
        if (this.f0 > 0) {
            i77 i77Var = this.M;
            i77Var.getClass();
            i77Var.R(this);
        }
    }

    @Override // j77
    public final long m(long j) {
        int i;
        ArrayList arrayList = this.g0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ug7 ug7Var = (ug7) obj;
            ug7Var.e.clear();
            ug7Var.h = null;
            ug7Var.n = -9223372036854775807L;
            ug7Var.r = false;
            ug7Var.s = false;
            ug7Var.d.clear();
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
        bb7 bb7Var = this.y;
        if (b != 7 && (this.m0 || bb7Var.d0())) {
            int length = this.P.length;
            for (int i3 = 0; i3 < length; i3++) {
                aba abaVar = this.P[i3];
                if (!this.O[i3].d.get()) {
                    if (this.U) {
                        abaVar.I(abaVar.q);
                    } else {
                        long r = abaVar.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = abaVar.q) == 0 && z) {
                            abaVar.I(i);
                        } else if (abaVar.J(j, this.m0)) {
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
        if (bb7Var.d0()) {
            for (aba abaVar2 : this.P) {
                abaVar2.l();
            }
            bb7Var.p();
            return j;
        }
        bb7Var.d = null;
        for (aba abaVar3 : this.P) {
            abaVar3.G(false);
        }
        return j;
    }

    @Override // j77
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

    @Override // vf4
    public final vmc n1(int i, int i2) {
        return A(new td9(i, false));
    }

    public final long o(boolean z) {
        int i;
        long j = Long.MIN_VALUE;
        while (i < this.P.length) {
            if (!z) {
                qra qraVar = this.V;
                qraVar.getClass();
                i = ((boolean[]) qraVar.d)[i] ? 0 : i + 1;
            }
            j = Math.max(j, this.P[i].s());
        }
        return j;
    }

    @Override // j77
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

    @Override // j77
    public final void q(i77 i77Var, long j) {
        this.M = i77Var;
        ix4 ix4Var = this.w;
        if (ix4Var == null) {
            this.I.e();
            C();
        } else {
            n1(0, 3).g(ix4Var);
            B(new z16(-9223372036854775807L, new long[]{0}, new long[]{0}));
            a0();
            this.j0 = j;
        }
    }

    public final boolean r() {
        return this.j0 != -9223372036854775807L;
    }

    @Override // j77
    public final smc s() {
        g();
        return (smc) this.V.b;
    }

    @Override // zqa
    public final boolean t(fo6 fo6Var) {
        if (this.m0) {
            return false;
        }
        bb7 bb7Var = this.y;
        if (bb7Var.Y() || this.k0) {
            return false;
        }
        if ((this.S || this.w != null) && this.f0 == 0) {
            return false;
        }
        boolean e = this.I.e();
        if (bb7Var.d0()) {
            return e;
        }
        C();
        return true;
    }

    @Override // tn6
    public final void u(wn6 wn6Var, long j, long j2) {
        rd9 rd9Var = (rd9) wn6Var;
        if (this.X == -9223372036854775807L && this.W != null) {
            long o = o(true);
            long j3 = o == Long.MIN_VALUE ? 0L : o + 10000;
            this.X = j3;
            this.h.v(j3, this.W, this.Y);
        }
        qlb qlbVar = rd9Var.c;
        qn6 qn6Var = new qn6(rd9Var.a, rd9Var.w, j);
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        rn6 rn6Var = new rn6(qn6Var);
        this.d.getClass();
        this.e.r(rn6Var, 1, -1, null, 0, null, rd9Var.s, this.X);
        this.m0 = true;
        i77 i77Var = this.M;
        i77Var.getClass();
        i77Var.R(this);
    }

    @Override // zqa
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
                qra qraVar = this.V;
                if (((boolean[]) qraVar.c)[i] && ((boolean[]) qraVar.d)[i]) {
                    aba abaVar = this.P[i];
                    synchronized (abaVar) {
                        z = abaVar.z;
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

    @Override // zqa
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
                aba[] abaVarArr = this.P;
                if (i >= abaVarArr.length) {
                    break;
                }
                qra qraVar = this.V;
                if (((boolean[]) qraVar.d)[i] && (((boolean[]) qraVar.c)[i] || !this.T)) {
                    aba abaVar = abaVarArr[i];
                    synchronized (abaVar) {
                        z = abaVar.x != -1;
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
        for (aba abaVar : this.P) {
            if (abaVar.y() == null) {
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
            ix4 y = this.P[i2].y();
            y.getClass();
            int h = zt7.h(y.t);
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
        rmc[] rmcVarArr = new rmc[length];
        boolean[] zArr = new boolean[length];
        int i4 = 0;
        while (true) {
            j = this.x;
            if (i4 >= length) {
                break;
            }
            ix4 y2 = this.P[i4].y();
            y2.getClass();
            String str = y2.t;
            boolean i5 = zt7.i(str);
            boolean z = i5 || zt7.m(str);
            zArr[i4] = z;
            this.T |= z;
            this.U = j != -9223372036854775807L && length == 1 && zt7.k(str);
            dy5 dy5Var = this.N;
            if (dy5Var != null) {
                int i6 = dy5Var.a;
                if (i5 || this.Q[i4].b) {
                    qt7 qt7Var = y2.m;
                    qt7 qt7Var2 = qt7Var == null ? new qt7(dy5Var) : qt7Var.a(dy5Var);
                    hx4 a = y2.a();
                    a.l = qt7Var2;
                    y2 = new ix4(a);
                }
                if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                    hx4 a2 = y2.a();
                    a2.i = i6;
                    y2 = new ix4(a2);
                }
            }
            int E0 = this.c.E0(y2);
            hx4 a3 = y2.a();
            a3.W = E0;
            ix4 ix4Var = new ix4(a3);
            if (i4 != i3) {
                hx4 a4 = ix4Var.a();
                a4.m = Integer.toString(i3);
                ix4Var = new ix4(a4);
            }
            rmcVarArr[i4] = new rmc(Integer.toString(i4), ix4Var);
            this.P[i4].K(this.a0);
            i4++;
        }
        this.V = new qra(new smc(rmcVarArr), zArr);
        if (this.U && this.X == -9223372036854775807L) {
            this.X = j;
            this.W = new pd9(this, this.W);
        }
        this.h.v(this.X, this.W, this.Y);
        this.S = true;
        i77 i77Var = this.M;
        i77Var.getClass();
        i77Var.r(this);
    }

    public final void y(int i) {
        g();
        qra qraVar = this.V;
        boolean[] zArr = (boolean[]) qraVar.e;
        if (zArr[i]) {
            return;
        }
        ix4 ix4Var = ((smc) qraVar.b).a(i).d[0];
        this.e.j(zt7.h(ix4Var.t), ix4Var, 0, null, this.i0);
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
                for (aba abaVar : this.P) {
                    abaVar.G(false);
                }
                i77 i77Var = this.M;
                i77Var.getClass();
                i77Var.R(this);
            }
        }
    }
}
