// default package

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sc9 extends kj0 {
    public final bc3 i;
    public final yb8 j;
    public final ey3 k;
    public final jgg l;
    public final int m;
    public final bx4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public k5e t;
    public x57 u;

    public sc9(x57 x57Var, bc3 bc3Var, yb8 yb8Var, ey3 ey3Var, jgg jggVar, int i, bx4 bx4Var) {
        this.u = x57Var;
        this.i = bc3Var;
        this.j = yb8Var;
        this.k = ey3Var;
        this.l = jggVar;
        this.m = i;
        this.n = bx4Var;
    }

    @Override // kj0
    public final boolean a(x57 x57Var) {
        s57 s57Var = i().b;
        s57Var.getClass();
        s57 s57Var2 = x57Var.b;
        return s57Var2 != null && s57Var2.a.equals(s57Var.a) && s57Var2.h == s57Var.h && Objects.equals(s57Var2.f, s57Var.f);
    }

    @Override // kj0
    public final o67 c(jc7 jc7Var, s63 s63Var, long j) {
        dc3 createDataSource = this.i.createDataSource();
        k5e k5eVar = this.t;
        if (k5eVar != null) {
            createDataSource.addTransferListener(k5eVar);
        }
        s57 s57Var = i().b;
        s57Var.getClass();
        Uri uri = s57Var.a;
        this.g.getClass();
        return new qc9(uri, createDataSource, new fa7(this.j.b, (byte) 11), this.k, new by3(this.d.c, 0, jc7Var), this.l, b(jc7Var), this, s63Var, s57Var.f, this.m, this.n, ufe.X(s57Var.h), null);
    }

    @Override // kj0
    public final synchronized x57 i() {
        return this.u;
    }

    @Override // kj0
    public final void m(k5e k5eVar) {
        this.t = k5eVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        ew8 ew8Var = this.g;
        ew8Var.getClass();
        ey3 ey3Var = this.k;
        ey3Var.N(myLooper, ew8Var);
        ey3Var.d();
        u();
    }

    @Override // kj0
    public final void o(o67 o67Var) {
        qc9 qc9Var = (qc9) o67Var;
        if (qc9Var.S) {
            for (t9a t9aVar : qc9Var.P) {
                t9aVar.l();
                yx3 yx3Var = t9aVar.h;
                if (yx3Var != null) {
                    yx3Var.c(t9aVar.e);
                    t9aVar.h = null;
                    t9aVar.g = null;
                }
            }
        }
        qc9Var.y.i0(qc9Var);
        qc9Var.L.removeCallbacksAndMessages(null);
        qc9Var.M = null;
        qc9Var.n0 = true;
    }

    @Override // kj0
    public final void q() {
        this.k.release();
    }

    @Override // kj0
    public final synchronized void t(x57 x57Var) {
        this.u = x57Var;
    }

    public final void u() {
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        x57 i = i();
        nud m4bVar = new m4b(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, z2 ? i.c : null);
        if (this.o) {
            m4bVar = new gv6(m4bVar, (byte) 1);
        }
        n(m4bVar);
    }

    public final void v(long j, bga bgaVar, boolean z) {
        if (this.s && bgaVar.d()) {
            return;
        }
        this.s = !bgaVar.d();
        if (j == -9223372036854775807L) {
            j = this.p;
        }
        boolean c = bgaVar.c();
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
