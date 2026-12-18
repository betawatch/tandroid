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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cc9 implements x57, re4, km6, om6, l9a {
    public static final Map o0;
    public static final ew4 p0;
    public final p97 H;
    public final kv2 I;
    public final wb9 J;
    public final wb9 K;
    public final Handler L;
    public w57 M;
    public ww5 N;
    public yb9[] O;
    public m9a[] P;
    public bc9[] Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public zpa V;
    public sfa W;
    public long X;
    public boolean Y;
    public byte Z;
    public final Uri a;
    public long a0 = Long.MIN_VALUE;
    public final ib3 b;
    public boolean b0;
    public final dx3 c;
    public boolean c0;
    public final ewe d;
    public boolean d0;
    public final lq e;
    public boolean e0;
    public final ax3 f;
    public int f0;
    public final ArrayList g0;
    public final ec9 h;
    public boolean h0;
    public long i0;
    public long j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public final re3 n;
    public boolean n0;
    public final String r;
    public final long s;
    public final ew4 w;
    public final long x;
    public final p97 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        o0 = DesugarCollections.unmodifiableMap(hashMap);
        dw4 dw4Var = new dw4();
        dw4Var.a = "icy";
        dw4Var.s = ns7.n("application/x-icy");
        p0 = new ew4(dw4Var);
    }

    public cc9(Uri uri, ib3 ib3Var, p97 p97Var, dx3 dx3Var, ax3 ax3Var, ewe eweVar, lq lqVar, ec9 ec9Var, re3 re3Var, String str, int i, ew4 ew4Var, long j, pp9 pp9Var) {
        this.a = uri;
        this.b = ib3Var;
        this.c = dx3Var;
        this.f = ax3Var;
        this.d = eweVar;
        this.e = lqVar;
        this.h = ec9Var;
        this.n = re3Var;
        this.r = str;
        this.s = i;
        this.w = ew4Var;
        this.y = pp9Var != null ? new p97((Object) pp9Var, (byte) 5) : new p97("ProgressiveMediaPeriod");
        this.H = p97Var;
        this.x = j;
        this.I = new kv2();
        this.J = new wb9(this, (byte) 1);
        this.K = new wb9(this, (byte) 2);
        this.L = ovc.r(null);
        this.Q = new bc9[0];
        this.P = new m9a[0];
        this.O = new yb9[0];
        this.g0 = new ArrayList();
        this.j0 = -9223372036854775807L;
        this.Z = (byte) 1;
    }

    public final rkc A(bc9 bc9Var) {
        int length = this.P.length;
        for (int i = 0; i < length; i++) {
            if (bc9Var.equals(this.Q[i])) {
                return this.P[i];
            }
        }
        if (this.R) {
            v0e.g("ProgressiveMediaPeriod", "Extractor added new track (id=" + bc9Var.a + ") after finishing tracks.");
            return new eu3();
        }
        m9a m9aVar = new m9a(this.n, this.c, this.f);
        yb9 yb9Var = new yb9(m9aVar);
        m9aVar.f = this;
        int i2 = length + 1;
        bc9[] bc9VarArr = (bc9[]) Arrays.copyOf(this.Q, i2);
        bc9VarArr[length] = bc9Var;
        String str = ovc.a;
        this.Q = bc9VarArr;
        m9a[] m9aVarArr = (m9a[]) Arrays.copyOf(this.P, i2);
        m9aVarArr[length] = m9aVar;
        this.P = m9aVarArr;
        yb9[] yb9VarArr = (yb9[]) Arrays.copyOf(this.O, i2);
        yb9VarArr[length] = yb9Var;
        this.O = yb9VarArr;
        return yb9Var;
    }

    public final void B(sfa sfaVar) {
        this.W = this.N == null ? sfaVar : new ke0(-9223372036854775807L);
        this.X = sfaVar.h();
        boolean z = !this.h0 && sfaVar.h() == -9223372036854775807L;
        this.Y = z;
        this.Z = z ? (byte) 7 : (byte) 1;
        if (this.S) {
            this.h.v(this.X, sfaVar, z);
        } else {
            r();
        }
    }

    public final void C() {
        zb9 zb9Var = new zb9(this, this.a, this.b, this.H, this, this.I);
        if (this.S) {
            nif.q(p());
            long j = this.a0;
            if (j == Long.MIN_VALUE) {
                j = this.X;
            }
            if (j != -9223372036854775807L && this.j0 > j) {
                this.m0 = true;
                this.j0 = -9223372036854775807L;
                return;
            }
            sfa sfaVar = this.W;
            sfaVar.getClass();
            long j2 = sfaVar.f(this.j0).a.b;
            long j3 = this.j0;
            zb9Var.h.a = j2;
            zb9Var.s = j3;
            zb9Var.r = true;
            zb9Var.y = false;
            for (m9a m9aVar : this.P) {
                m9aVar.t = this.j0;
            }
            this.j0 = -9223372036854775807L;
        }
        this.l0 = g();
        this.y.A0(zb9Var, this, this.d.f(this.Z));
    }

    public final boolean D() {
        return this.c0 || p();
    }

    @Override // re4
    public final void E0() {
        this.R = true;
        this.L.post(this.J);
    }

    @Override // km6
    public final void G(nm6 nm6Var, long j, long j2, int i) {
        zb9 zb9Var = (zb9) nm6Var;
        sjb sjbVar = zb9Var.c;
        hm6 hm6Var = new hm6(zb9Var.a, zb9Var.w, j);
        if (i != 0) {
            hm6Var.d = sjbVar.c;
            hm6Var.e = sjbVar.d;
            hm6Var.f = j2;
            hm6Var.g = sjbVar.b;
        }
        this.e.v(new im6(hm6Var), 1, -1, null, 0, null, zb9Var.s, this.X, i);
    }

    @Override // re4
    public final rkc I1(int i, int i2) {
        return A(new bc9(i, false));
    }

    @Override // re4
    public final void S1(sfa sfaVar) {
        this.L.post(new k39(this, sfaVar, (byte) 21));
    }

    @Override // km6
    public final lm6 V(nm6 nm6Var, long j, long j2, IOException iOException, int i) {
        long min;
        lm6 lm6Var;
        sfa sfaVar;
        zb9 zb9Var = (zb9) nm6Var;
        sjb sjbVar = zb9Var.c;
        hm6 hm6Var = new hm6(zb9Var.a, zb9Var.w, j);
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        String str = ovc.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof md8) || (th instanceof FileNotFoundException) || (th instanceof ot5) || (th instanceof pm6) || ((th instanceof lb3) && ((lb3) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            lm6Var = p97.H;
        } else {
            int g = g();
            int i2 = g > this.l0 ? 1 : 0;
            if (this.h0 || !((sfaVar = this.W) == null || sfaVar.h() == -9223372036854775807L)) {
                this.l0 = g;
            } else if (!this.S || D()) {
                this.c0 = this.S;
                this.i0 = 0L;
                this.l0 = 0;
                for (m9a m9aVar : this.P) {
                    m9aVar.G(false);
                }
                zb9Var.h.a = 0L;
                zb9Var.s = 0L;
                zb9Var.r = true;
                zb9Var.y = false;
            } else {
                this.k0 = true;
                lm6Var = p97.y;
            }
            lm6Var = new lm6(i2, min);
        }
        this.e.s(im6Var, 1, -1, null, 0, null, zb9Var.s, this.X, iOException, !lm6Var.a());
        return lm6Var;
    }

    @Override // l9a
    public final void a() {
        this.L.post(this.J);
    }

    public final void b() {
        nif.q(this.S);
        this.V.getClass();
        this.W.getClass();
    }

    @Override // x57
    public final long c(long j) {
        this.a0 = j;
        for (m9a m9aVar : this.P) {
            m9aVar.K(j);
        }
        return j;
    }

    @Override // om6
    public final void d() {
        for (m9a m9aVar : this.P) {
            m9aVar.G(true);
            xw3 xw3Var = m9aVar.h;
            if (xw3Var != null) {
                xw3Var.c(m9aVar.e);
                m9aVar.h = null;
                m9aVar.g = null;
            }
        }
        p97 p97Var = this.H;
        pe4 pe4Var = (pe4) p97Var.c;
        if (pe4Var != null) {
            pe4Var.release();
            p97Var.c = null;
        }
        p97Var.d = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r6v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v18, types: [hf7, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // x57
    public final long e(id4[] id4VarArr, boolean[] zArr, o9a[] o9aVarArr, boolean[] zArr2, long j) {
        int i;
        ?? r9;
        ArrayList arrayList;
        boolean[] zArr3;
        okc okcVar;
        id4 id4Var;
        id4[] id4VarArr2 = id4VarArr;
        long j2 = j;
        b();
        zpa zpaVar = this.V;
        okc okcVar2 = (okc) zpaVar.b;
        boolean[] zArr4 = (boolean[]) zpaVar.d;
        int i2 = this.f0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = 1;
            if (i4 >= id4VarArr2.length) {
                r9 = false;
                break;
            }
            id4 id4Var2 = id4VarArr2[i4];
            if (id4Var2 != null && Objects.equals(okcVar2.a(okcVar2.b(id4Var2.c())).d[0].t, "application/x-itut-t35")) {
                r9 = true;
                break;
            }
            i4++;
        }
        int i5 = 0;
        while (true) {
            int length = id4VarArr2.length;
            arrayList = this.g0;
            if (i5 >= length) {
                break;
            }
            o9a o9aVar = o9aVarArr[i5];
            if (o9aVar != null && (id4VarArr2[i5] == null || !zArr[i5] || (r9 != false && (o9aVar instanceof hf7)))) {
                if (o9aVar instanceof hf7) {
                    hf7 hf7Var = (hf7) o9aVar;
                    arrayList.remove(hf7Var);
                    int i6 = hf7Var.a.a;
                    nif.q(zArr4[i6]);
                    this.f0--;
                    zArr4[i6] = false;
                    int i7 = hf7Var.b.a;
                    nif.q(zArr4[i7]);
                    this.f0--;
                    zArr4[i7] = false;
                } else {
                    int i8 = ((ac9) o9aVar).a;
                    nif.q(zArr4[i8]);
                    this.f0--;
                    zArr4[i8] = false;
                }
                o9aVarArr[i5] = null;
            }
            i5++;
        }
        boolean z = !this.b0 ? j2 == 0 || this.U : i2 != 0;
        int i9 = 0;
        boolean z2 = false;
        while (i9 < id4VarArr2.length) {
            if (o9aVarArr[i9] != null || (id4Var = id4VarArr2[i9]) == null) {
                zArr3 = zArr4;
                okcVar = okcVar2;
            } else {
                nif.q(id4Var.length() == i ? i : i3);
                nif.q(id4Var.j(i3) == 0 ? i : i3);
                int b = okcVar2.b(id4Var.c());
                nif.q(!zArr4[b]);
                boolean z3 = i;
                this.f0++;
                zArr4[b] = z3;
                z2 |= id4Var.n().z;
                int i10 = i3;
                ac9 ac9Var = new ac9(this, b, id4Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && r9 == false && ns7.m(id4Var.n().t)) {
                    int i11 = i10;
                    while (i11 < okcVar2.a) {
                        if (go2.f(okcVar2.a(i11).d[i10])) {
                            nif.q(!zArr4[i11]);
                            this.f0++;
                            zArr4[i11] = z3;
                            zArr3 = zArr4;
                            okcVar = okcVar2;
                            ?? hf7Var2 = new hf7(ac9Var, new ac9(this, i11, i10), id4Var.n());
                            arrayList.add(hf7Var2);
                            ac9Var = hf7Var2;
                            break;
                        }
                        i11++;
                        i10 = 0;
                    }
                }
                zArr3 = zArr4;
                okcVar = okcVar2;
                o9aVarArr[i9] = ac9Var;
                zArr2[i9] = z3;
                if (!z) {
                    m9a m9aVar = this.P[b];
                    z = (m9aVar.v() == 0 || m9aVar.J(j2, z3)) ? false : true;
                }
            }
            i9++;
            id4VarArr2 = id4VarArr;
            zArr4 = zArr3;
            okcVar2 = okcVar;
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
            p97 p97Var = this.y;
            if (p97Var.c0()) {
                for (m9a m9aVar2 : this.P) {
                    m9aVar2.l();
                }
                p97Var.o();
            } else {
                boolean z4 = false;
                this.m0 = false;
                m9a[] m9aVarArr = this.P;
                int length2 = m9aVarArr.length;
                int i12 = 0;
                while (i12 < length2) {
                    m9aVarArr[i12].G(z4);
                    i12++;
                    z4 = false;
                }
            }
        } else if (z) {
            j2 = m(j2);
            for (int i13 = 0; i13 < o9aVarArr.length; i13++) {
                o9a o9aVar2 = o9aVarArr[i13];
                if (o9aVar2 != null) {
                    zArr2[i13] = true;
                    if (o9aVar2 instanceof hf7) {
                        hf7 hf7Var3 = (hf7) o9aVar2;
                        hf7Var3.e.clear();
                        hf7Var3.h = null;
                        hf7Var3.n = -9223372036854775807L;
                        hf7Var3.r = false;
                        hf7Var3.s = false;
                        hf7Var3.d.clear();
                    }
                }
            }
        }
        this.b0 = true;
        return j2;
    }

    @Override // ipa
    public final boolean f() {
        boolean z;
        if (this.m0 || !this.y.c0()) {
            return false;
        }
        kv2 kv2Var = this.I;
        synchronized (kv2Var) {
            z = kv2Var.b;
        }
        return z;
    }

    public final int g() {
        int i = 0;
        for (m9a m9aVar : this.P) {
            i += m9aVar.z();
        }
        return i;
    }

    @Override // x57
    public final void h() {
        this.e0 = true;
    }

    @Override // ipa
    public final long i() {
        return v();
    }

    @Override // x57
    public final long j(long j, tfa tfaVar) {
        b();
        if (!this.W.c()) {
            return 0L;
        }
        rfa f = this.W.f(j);
        return tfaVar.a(j, f.a.a, f.b.a);
    }

    public final long k(boolean z) {
        int i;
        long j = Long.MIN_VALUE;
        while (i < this.P.length) {
            if (!z) {
                zpa zpaVar = this.V;
                zpaVar.getClass();
                i = ((boolean[]) zpaVar.d)[i] ? 0 : i + 1;
            }
            j = Math.max(j, this.P[i].s());
        }
        return j;
    }

    @Override // x57
    public final void l() {
        int f = this.d.f(this.Z);
        p97 p97Var = this.y;
        IOException iOException = (IOException) p97Var.d;
        if (iOException != null) {
            throw iOException;
        }
        mm6 mm6Var = (mm6) p97Var.c;
        if (mm6Var != null) {
            if (f == Integer.MIN_VALUE) {
                f = mm6Var.a;
            }
            IOException iOException2 = mm6Var.e;
            if (iOException2 != null && mm6Var.f > f) {
                throw iOException2;
            }
        }
        if (this.m0 && !this.S) {
            throw md8.a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // x57
    public final long m(long j) {
        int i;
        ArrayList arrayList = this.g0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            hf7 hf7Var = (hf7) obj;
            hf7Var.e.clear();
            hf7Var.h = null;
            hf7Var.n = -9223372036854775807L;
            hf7Var.r = false;
            hf7Var.s = false;
            hf7Var.d.clear();
        }
        b();
        boolean[] zArr = (boolean[]) this.V.c;
        if (!this.W.c()) {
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
        p97 p97Var = this.y;
        if (b != 7 && (this.m0 || p97Var.c0())) {
            int length = this.P.length;
            for (int i3 = 0; i3 < length; i3++) {
                m9a m9aVar = this.P[i3];
                if (!this.O[i3].d.get()) {
                    if (this.U) {
                        m9aVar.I(m9aVar.q);
                    } else {
                        long r = m9aVar.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = m9aVar.q) == 0 && z) {
                            m9aVar.I(i);
                        } else if (m9aVar.J(j, this.m0)) {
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
        if (p97Var.c0()) {
            for (m9a m9aVar2 : this.P) {
                m9aVar2.l();
            }
            p97Var.o();
            return j;
        }
        p97Var.d = null;
        for (m9a m9aVar3 : this.P) {
            m9aVar3.G(false);
        }
        return j;
    }

    @Override // x57
    public final void n(long j) {
        if (this.U) {
            return;
        }
        b();
        if (p()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.V.d;
        int length = this.P.length;
        for (int i = 0; i < length; i++) {
            this.P[i].k(j, zArr[i]);
        }
    }

    @Override // km6
    public final void o(nm6 nm6Var, long j, long j2, boolean z) {
        zb9 zb9Var = (zb9) nm6Var;
        sjb sjbVar = zb9Var.c;
        hm6 hm6Var = new hm6(zb9Var.a, zb9Var.w, j);
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        this.d.getClass();
        this.e.p(im6Var, 1, -1, null, 0, null, zb9Var.s, this.X);
        if (z) {
            return;
        }
        for (m9a m9aVar : this.P) {
            m9aVar.G(false);
        }
        if (this.f0 > 0) {
            w57 w57Var = this.M;
            w57Var.getClass();
            w57Var.V(this);
        }
    }

    public final boolean p() {
        return this.j0 != -9223372036854775807L;
    }

    @Override // x57
    public final long q() {
        if (!this.e0 && this.d0) {
            this.d0 = false;
            return this.i0;
        }
        if (!this.c0) {
            return -9223372036854775807L;
        }
        if (!this.m0 && g() <= this.l0) {
            return -9223372036854775807L;
        }
        this.c0 = false;
        return this.i0;
    }

    public final void r() {
        long j;
        if (this.n0 || this.S || !this.R || this.W == null) {
            return;
        }
        for (m9a m9aVar : this.P) {
            if (m9aVar.y() == null) {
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
            ew4 y = this.P[i2].y();
            y.getClass();
            int h = ns7.h(y.t);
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
        nkc[] nkcVarArr = new nkc[length];
        boolean[] zArr = new boolean[length];
        int i4 = 0;
        while (true) {
            j = this.x;
            if (i4 >= length) {
                break;
            }
            ew4 y2 = this.P[i4].y();
            y2.getClass();
            String str = y2.t;
            boolean i5 = ns7.i(str);
            boolean z = i5 || ns7.m(str);
            zArr[i4] = z;
            this.T |= z;
            this.U = j != -9223372036854775807L && length == 1 && ns7.k(str);
            ww5 ww5Var = this.N;
            if (ww5Var != null) {
                int i6 = ww5Var.a;
                if (i5 || this.Q[i4].b) {
                    es7 es7Var = y2.m;
                    es7 es7Var2 = es7Var == null ? new es7(ww5Var) : es7Var.a(ww5Var);
                    dw4 a = y2.a();
                    a.l = es7Var2;
                    y2 = new ew4(a);
                }
                if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                    dw4 a2 = y2.a();
                    a2.i = i6;
                    y2 = new ew4(a2);
                }
            }
            int X0 = this.c.X0(y2);
            dw4 a3 = y2.a();
            a3.W = X0;
            ew4 ew4Var = new ew4(a3);
            if (i4 != i3) {
                dw4 a4 = ew4Var.a();
                a4.m = Integer.toString(i3);
                ew4Var = new ew4(a4);
            }
            nkcVarArr[i4] = new nkc(Integer.toString(i4), ew4Var);
            this.P[i4].K(this.a0);
            i4++;
        }
        this.V = new zpa(new okc(nkcVarArr), zArr);
        if (this.U && this.X == -9223372036854775807L) {
            this.X = j;
            this.W = new xb9(this, this.W);
        }
        this.h.v(this.X, this.W, this.Y);
        this.S = true;
        w57 w57Var = this.M;
        w57Var.getClass();
        w57Var.r(this);
    }

    @Override // x57
    public final void s(w57 w57Var, long j) {
        this.M = w57Var;
        ew4 ew4Var = this.w;
        if (ew4Var == null) {
            this.I.e();
            C();
        } else {
            I1(0, 3).g(ew4Var);
            B(new s06(-9223372036854775807L, new long[]{0}, new long[]{0}));
            E0();
            this.j0 = j;
        }
    }

    @Override // x57
    public final okc t() {
        b();
        return (okc) this.V.b;
    }

    @Override // ipa
    public final boolean u(wm6 wm6Var) {
        if (this.m0) {
            return false;
        }
        p97 p97Var = this.y;
        if (p97Var.Y() || this.k0) {
            return false;
        }
        if ((this.S || this.w != null) && this.f0 == 0) {
            return false;
        }
        boolean e = this.I.e();
        if (p97Var.c0()) {
            return e;
        }
        C();
        return true;
    }

    @Override // ipa
    public final long v() {
        long j;
        boolean z;
        b();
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
                zpa zpaVar = this.V;
                if (((boolean[]) zpaVar.c)[i] && ((boolean[]) zpaVar.d)[i]) {
                    m9a m9aVar = this.P[i];
                    synchronized (m9aVar) {
                        z = m9aVar.z;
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
            j = k(false);
        }
        return j == Long.MIN_VALUE ? this.i0 : j;
    }

    @Override // ipa
    public final void w(long j) {
        boolean z;
        if (this.f0 <= 0 || p()) {
            return;
        }
        boolean z2 = false;
        if (this.a0 != Long.MIN_VALUE) {
            b();
            boolean z3 = true;
            int i = 0;
            while (true) {
                m9a[] m9aVarArr = this.P;
                if (i >= m9aVarArr.length) {
                    break;
                }
                zpa zpaVar = this.V;
                if (((boolean[]) zpaVar.d)[i] && (((boolean[]) zpaVar.c)[i] || !this.T)) {
                    m9a m9aVar = m9aVarArr[i];
                    synchronized (m9aVar) {
                        z = m9aVar.x != -1;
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

    @Override // km6
    public final void x(nm6 nm6Var, long j, long j2) {
        zb9 zb9Var = (zb9) nm6Var;
        if (this.X == -9223372036854775807L && this.W != null) {
            long k = k(true);
            long j3 = k == Long.MIN_VALUE ? 0L : k + 10000;
            this.X = j3;
            this.h.v(j3, this.W, this.Y);
        }
        sjb sjbVar = zb9Var.c;
        hm6 hm6Var = new hm6(zb9Var.a, zb9Var.w, j);
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        this.d.getClass();
        this.e.r(im6Var, 1, -1, null, 0, null, zb9Var.s, this.X);
        this.m0 = true;
        w57 w57Var = this.M;
        w57Var.getClass();
        w57Var.V(this);
    }

    public final void y(int i) {
        b();
        zpa zpaVar = this.V;
        boolean[] zArr = (boolean[]) zpaVar.e;
        if (zArr[i]) {
            return;
        }
        ew4 ew4Var = ((okc) zpaVar.b).a(i).d[0];
        this.e.j(ns7.h(ew4Var.t), ew4Var, 0, null, this.i0);
        zArr[i] = true;
    }

    public final void z(int i) {
        b();
        if (this.k0) {
            if ((!this.T || ((boolean[]) this.V.c)[i]) && !this.P[i].A(false)) {
                this.j0 = 0L;
                this.k0 = false;
                this.c0 = true;
                this.i0 = 0L;
                this.l0 = 0;
                for (m9a m9aVar : this.P) {
                    m9aVar.G(false);
                }
                w57 w57Var = this.M;
                w57Var.getClass();
                w57Var.V(this);
            }
        }
    }
}
