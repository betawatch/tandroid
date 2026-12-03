// default package

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class pf3 implements gmc {
    public final vkc a;
    public final wkc b;
    public final blc c;
    public final ArrayDeque d;
    public final rm4 e;
    public Surface f;
    public cr4 g;
    public long h;
    public emc i;
    public Executor j;
    public tkc k;

    public pf3(vkc vkcVar, wkc wkcVar, qmb qmbVar) {
        this.a = vkcVar;
        this.b = wkcVar;
        vkcVar.k = qmbVar;
        rm4 rm4Var = new rm4(new dv2(vkcVar, (byte) 21));
        this.e = rm4Var;
        this.c = new blc(new aj2(this), vkcVar, wkcVar, rm4Var);
        this.d = new ArrayDeque();
        this.g = new cr4(new br4());
        this.h = -9223372036854775807L;
        this.i = emc.C;
        this.j = new pc((byte) 2);
        this.k = new nf3();
    }

    @Override // gmc
    public final boolean a() {
        blc blcVar = this.c;
        long j = blcVar.k;
        return j != -9223372036854775807L && blcVar.j == j;
    }

    @Override // gmc
    public final Surface b() {
        Surface surface = this.f;
        surface.getClass();
        return surface;
    }

    @Override // gmc
    public final void c(Surface surface, gsa gsaVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override // gmc
    public final void d() {
        this.b.b();
        vkc vkcVar = this.a;
        vkcVar.d = false;
        vkcVar.h = -9223372036854775807L;
        alc alcVar = vkcVar.b;
        alcVar.d = false;
        xkc xkcVar = alcVar.c;
        if (xkcVar != null) {
            xkcVar.b();
        }
        alcVar.a();
    }

    @Override // gmc
    public final void e(float f) {
        this.a.g(f);
    }

    @Override // gmc
    public final void f() {
        this.b.b();
        this.a.d();
    }

    @Override // gmc
    public final void g(cr4 cr4Var, long j, int i, List list) {
        v2f.p(list.isEmpty());
        int i2 = cr4Var.A;
        int i3 = cr4Var.B;
        cr4 cr4Var2 = this.g;
        int i4 = cr4Var2.A;
        blc blcVar = this.c;
        if (i2 != i4 || i3 != cr4Var2.B) {
            uq uqVar = blcVar.d;
            long j2 = blcVar.i;
            uqVar.b(j2 == -9223372036854775807L ? 0L : j2 + 1, new hmc(i2, i3));
        }
        float f = cr4Var.F;
        if (f != this.g.F) {
            rm4 rm4Var = this.e;
            rm4Var.f = f;
            rm4Var.a.c();
            rm4Var.b.c();
            rm4Var.c = false;
            rm4Var.d = -9223372036854775807L;
            rm4Var.e = 0;
            rm4Var.c();
        }
        this.g = cr4Var;
        if (j != this.h) {
            if (blcVar.f.c == 0) {
                blcVar.b.e(i);
                blcVar.m = j;
            } else {
                uq uqVar2 = blcVar.e;
                long j3 = blcVar.i;
                uqVar2.b(j3 == -9223372036854775807L ? -4611686018427387904L : j3 + 1, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override // gmc
    public final void h(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // gmc
    public final void i() {
        blc blcVar = this.c;
        long j = blcVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            blcVar.i = Long.MIN_VALUE;
            blcVar.j = Long.MIN_VALUE;
        }
        blcVar.k = j;
    }

    @Override // gmc
    public final void j(int i) {
        alc alcVar = this.a.b;
        if (alcVar.i == i) {
            return;
        }
        alcVar.i = i;
        alcVar.c(true);
    }

    @Override // gmc
    public final void k() {
        this.f = null;
        this.a.f(null);
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.Serializable, java.lang.Object, long[]] */
    @Override // gmc
    public final boolean l(long j, wq6 wq6Var) {
        this.d.add(wq6Var);
        blc blcVar = this.c;
        bw4 bw4Var = blcVar.f;
        int i = bw4Var.c;
        long[] jArr = (long[]) bw4Var.e;
        byte b = 1;
        if (i == jArr.length) {
            int length = jArr.length << 1;
            if (length < 0) {
                jnb.c();
                return false;
            }
            ?? r5 = new long[length];
            int length2 = jArr.length;
            int i2 = bw4Var.a;
            int i3 = length2 - i2;
            System.arraycopy(jArr, i2, r5, 0, i3);
            System.arraycopy((long[]) bw4Var.e, 0, r5, i3, i2);
            bw4Var.a = 0;
            int i4 = bw4Var.c;
            bw4Var.b = i4 - 1;
            bw4Var.e = r5;
            bw4Var.d = length - 1;
            i = i4;
            jArr = r5;
        }
        int i5 = (bw4Var.b + 1) & bw4Var.d;
        bw4Var.b = i5;
        jArr[i5] = j;
        bw4Var.c = i + 1;
        blcVar.i = j;
        blcVar.k = -9223372036854775807L;
        this.j.execute(new bf3(this, b));
        return true;
    }

    @Override // gmc
    public final boolean m(cr4 cr4Var) {
        return true;
    }

    @Override // gmc
    public final void n(boolean z) {
        if (z) {
            vkc vkcVar = this.a;
            vkcVar.b.b();
            vkcVar.f = -9223372036854775807L;
            vkcVar.e = Math.min(vkcVar.e, 1);
            vkcVar.h = -9223372036854775807L;
            vkcVar.m = false;
        }
        this.b.b();
        blc blcVar = this.c;
        uq uqVar = blcVar.d;
        bw4 bw4Var = blcVar.f;
        bw4Var.a = 0;
        bw4Var.b = -1;
        bw4Var.c = 0;
        blcVar.i = -9223372036854775807L;
        blcVar.j = -9223372036854775807L;
        blcVar.k = -9223372036854775807L;
        uq uqVar2 = blcVar.e;
        if (uqVar2.s() > 0) {
            v2f.f(uqVar2.s() > 0);
            while (uqVar2.s() > 1) {
                uqVar2.l();
            }
            Object l = uqVar2.l();
            l.getClass();
            blcVar.m = ((Long) l).longValue();
        }
        if (uqVar.s() > 0) {
            v2f.f(uqVar.s() > 0);
            while (uqVar.s() > 1) {
                uqVar.l();
            }
            Object l2 = uqVar.l();
            l2.getClass();
            uqVar.b(0L, (hmc) l2);
        }
        this.d.clear();
    }

    @Override // gmc
    public final void o(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // gmc
    public final void p(long j, long j2) {
        try {
            this.c.a(j, j2);
        } catch (f84 e) {
            throw new fmc(e, this.g);
        }
    }

    @Override // gmc
    public final void q(boolean z) {
        this.a.c(z);
    }

    @Override // gmc
    public final boolean r(boolean z) {
        return this.a.b(z);
    }

    @Override // gmc
    public final void s(tkc tkcVar) {
        this.k = tkcVar;
    }

    @Override // gmc
    public final void t() {
        throw new UnsupportedOperationException();
    }

    @Override // gmc
    public final void u(nz3 nz3Var) {
        this.i = nz3Var;
        this.j = nq3.a;
    }

    @Override // gmc
    public final boolean v() {
        return true;
    }

    @Override // gmc
    public final void w() {
        vkc vkcVar = this.a;
        if (vkcVar.e == 0) {
            vkcVar.e = 1;
        }
    }

    @Override // gmc
    public final void release() {
    }
}
