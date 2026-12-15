// default package

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class k59 extends bi0 {
    public final aa3 i;
    public final y78 j;
    public final pu3 k;
    public final aif l;
    public final int m;
    public final is4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public ddc t;
    public lz6 u;

    public k59(lz6 lz6Var, aa3 aa3Var, y78 y78Var, pu3 pu3Var, aif aifVar, int i, is4 is4Var) {
        this.u = lz6Var;
        this.i = aa3Var;
        this.j = y78Var;
        this.k = pu3Var;
        this.l = aifVar;
        this.m = i;
        this.n = is4Var;
    }

    @Override // bi0
    public final boolean a(lz6 lz6Var) {
        gz6 gz6Var = i().b;
        gz6Var.getClass();
        gz6 gz6Var2 = lz6Var.b;
        return gz6Var2 != null && gz6Var2.a.equals(gz6Var.a) && gz6Var2.h == gz6Var.h && Objects.equals(gz6Var2.f, gz6Var.f);
    }

    @Override // bi0
    public final d07 c(a67 a67Var, w37 w37Var, long j) {
        ca3 createDataSource = this.i.createDataSource();
        ddc ddcVar = this.t;
        if (ddcVar != null) {
            createDataSource.addTransferListener(ddcVar);
        }
        gz6 gz6Var = i().b;
        gz6Var.getClass();
        Uri uri = gz6Var.a;
        this.g.getClass();
        return new i59(uri, createDataSource, new w37(this.j.b, (byte) 11), this.k, new mu3(this.d.c, 0, a67Var), this.l, b(a67Var), this, w37Var, gz6Var.f, this.m, this.n, pmc.T(gz6Var.h), null);
    }

    @Override // bi0
    public final synchronized lz6 i() {
        return this.u;
    }

    @Override // bi0
    public final void m(ddc ddcVar) {
        this.t = ddcVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        dp8 dp8Var = this.g;
        dp8Var.getClass();
        pu3 pu3Var = this.k;
        pu3Var.n(myLooper, dp8Var);
        pu3Var.a();
        u();
    }

    @Override // bi0
    public final void o(d07 d07Var) {
        i59 i59Var = (i59) d07Var;
        if (i59Var.P) {
            for (w1a w1aVar : i59Var.M) {
                w1aVar.l();
                ju3 ju3Var = w1aVar.h;
                if (ju3Var != null) {
                    ju3Var.c(w1aVar.e);
                    w1aVar.h = null;
                    w1aVar.g = null;
                }
            }
        }
        i59Var.y.d0(i59Var);
        i59Var.I.removeCallbacksAndMessages(null);
        i59Var.J = null;
        i59Var.k0 = true;
    }

    @Override // bi0
    public final void q() {
        this.k.release();
    }

    @Override // bi0
    public final synchronized void t(lz6 lz6Var) {
        this.u = lz6Var;
    }

    public final void u() {
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        lz6 i = i();
        j2c yvaVar = new yva(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, z2 ? i.c : null);
        if (this.o) {
            yvaVar = new xo6(yvaVar, (byte) 1);
        }
        n(yvaVar);
    }

    public final void v(long j, y7a y7aVar, boolean z) {
        if (this.s && y7aVar.e()) {
            return;
        }
        this.s = !y7aVar.e();
        if (j == -9223372036854775807L) {
            j = this.p;
        }
        boolean d = y7aVar.d();
        if (!this.o && this.p == j && this.q == d && this.r == z) {
            return;
        }
        this.p = j;
        this.q = d;
        this.r = z;
        this.o = false;
        u();
    }
}
