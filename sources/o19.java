// default package

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class o19 extends ph0 {
    public final e93 i;
    public final i48 j;
    public final qt3 k;
    public final rdf l;
    public final int m;
    public final dr4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public t8c t;
    public cx6 u;

    public o19(cx6 cx6Var, e93 e93Var, i48 i48Var, qt3 qt3Var, rdf rdfVar, int i, dr4 dr4Var) {
        this.u = cx6Var;
        this.i = e93Var;
        this.j = i48Var;
        this.k = qt3Var;
        this.l = rdfVar;
        this.m = i;
        this.n = dr4Var;
    }

    @Override // ph0
    public final boolean a(cx6 cx6Var) {
        xw6 xw6Var = i().b;
        xw6Var.getClass();
        xw6 xw6Var2 = cx6Var.b;
        return xw6Var2 != null && xw6Var2.a.equals(xw6Var.a) && xw6Var2.h == xw6Var.h && Objects.equals(xw6Var2.f, xw6Var.f);
    }

    @Override // ph0
    public final ux6 c(s37 s37Var, o17 o17Var, long j) {
        g93 createDataSource = this.i.createDataSource();
        t8c t8cVar = this.t;
        if (t8cVar != null) {
            createDataSource.addTransferListener(t8cVar);
        }
        xw6 xw6Var = i().b;
        xw6Var.getClass();
        Uri uri = xw6Var.a;
        this.g.getClass();
        return new m19(uri, createDataSource, new o17(this.j.b, (byte) 11), this.k, new nt3(this.d.c, 0, s37Var), this.l, b(s37Var), this, o17Var, xw6Var.f, this.m, this.n, hic.T(xw6Var.h), null);
    }

    @Override // ph0
    public final synchronized cx6 i() {
        return this.u;
    }

    @Override // ph0
    public final void m(t8c t8cVar) {
        this.t = t8cVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        ol8 ol8Var = this.g;
        ol8Var.getClass();
        qt3 qt3Var = this.k;
        qt3Var.s(myLooper, ol8Var);
        qt3Var.a();
        u();
    }

    @Override // ph0
    public final void o(ux6 ux6Var) {
        m19 m19Var = (m19) ux6Var;
        if (m19Var.P) {
            for (iy9 iy9Var : m19Var.M) {
                iy9Var.l();
                kt3 kt3Var = iy9Var.h;
                if (kt3Var != null) {
                    kt3Var.c(iy9Var.e);
                    iy9Var.h = null;
                    iy9Var.g = null;
                }
            }
        }
        m19Var.y.h0(m19Var);
        m19Var.I.removeCallbacksAndMessages(null);
        m19Var.J = null;
        m19Var.k0 = true;
    }

    @Override // ph0
    public final void q() {
        this.k.release();
    }

    @Override // ph0
    public final synchronized void t(cx6 cx6Var) {
        this.u = cx6Var;
    }

    public final void u() {
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        cx6 i = i();
        xxb wraVar = new wra(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, z2 ? i.c : null);
        if (this.o) {
            wraVar = new dm6(wraVar, (byte) 1);
        }
        n(wraVar);
    }

    public final void v(long j, k4a k4aVar, boolean z) {
        if (this.s && k4aVar.d()) {
            return;
        }
        this.s = !k4aVar.d();
        if (j == -9223372036854775807L) {
            j = this.p;
        }
        boolean c = k4aVar.c();
        if (!this.o && this.p == j && this.q == c && this.r == z) {
            return;
        }
        this.p = j;
        this.q = c;
        this.r = z;
        this.o = false;
        u();
    }
}
