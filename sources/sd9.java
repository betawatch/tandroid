// default package

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sd9 extends kj0 {
    public final cc3 i;
    public final ha8 j;
    public final fy3 k;
    public final yhg l;
    public final int m;
    public final cx4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public w6e t;
    public l67 u;

    public sd9(l67 l67Var, cc3 cc3Var, ha8 ha8Var, fy3 fy3Var, yhg yhgVar, int i, cx4 cx4Var) {
        this.u = l67Var;
        this.i = cc3Var;
        this.j = ha8Var;
        this.k = fy3Var;
        this.l = yhgVar;
        this.m = i;
        this.n = cx4Var;
    }

    @Override // kj0
    public final boolean a(l67 l67Var) {
        g67 g67Var = i().b;
        g67Var.getClass();
        g67 g67Var2 = l67Var.b;
        return g67Var2 != null && g67Var2.a.equals(g67Var.a) && g67Var2.h == g67Var.h && Objects.equals(g67Var2.f, g67Var.f);
    }

    @Override // kj0
    public final c77 c(xc7 xc7Var, t63 t63Var, long j) {
        ec3 createDataSource = this.i.createDataSource();
        w6e w6eVar = this.t;
        if (w6eVar != null) {
            createDataSource.addTransferListener(w6eVar);
        }
        g67 g67Var = i().b;
        g67Var.getClass();
        Uri uri = g67Var.a;
        this.g.getClass();
        return new qd9(uri, createDataSource, new ta7(this.j.b, (byte) 11), this.k, new cy3(this.d.c, 0, xc7Var), this.l, b(xc7Var), this, t63Var, g67Var.f, this.m, this.n, ghe.X(g67Var.h), null);
    }

    @Override // kj0
    public final synchronized l67 i() {
        return this.u;
    }

    @Override // kj0
    public final void m(w6e w6eVar) {
        this.t = w6eVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        ex8 ex8Var = this.g;
        ex8Var.getClass();
        fy3 fy3Var = this.k;
        fy3Var.N(myLooper, ex8Var);
        fy3Var.d();
        u();
    }

    @Override // kj0
    public final void o(c77 c77Var) {
        qd9 qd9Var = (qd9) c77Var;
        if (qd9Var.S) {
            for (saa saaVar : qd9Var.P) {
                saaVar.l();
                zx3 zx3Var = saaVar.h;
                if (zx3Var != null) {
                    zx3Var.c(saaVar.e);
                    saaVar.h = null;
                    saaVar.g = null;
                }
            }
        }
        qd9Var.y.i0(qd9Var);
        qd9Var.L.removeCallbacksAndMessages(null);
        qd9Var.M = null;
        qd9Var.n0 = true;
    }

    @Override // kj0
    public final void q() {
        this.k.release();
    }

    @Override // kj0
    public final synchronized void t(l67 l67Var) {
        this.u = l67Var;
    }

    public final void u() {
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        l67 i = i();
        awd l5bVar = new l5b(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, z2 ? i.c : null);
        if (this.o) {
            l5bVar = new iv6(l5bVar, (byte) 1);
        }
        n(l5bVar);
    }

    public final void v(long j, aha ahaVar, boolean z) {
        if (this.s && ahaVar.d()) {
            return;
        }
        this.s = !ahaVar.d();
        if (j == -9223372036854775807L) {
            j = this.p;
        }
        boolean c = ahaVar.c();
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
