// default package

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class uj3 implements ble {
    public final vie a;
    public final wie b;
    public final bje c;
    public final ArrayDeque d;
    public final ms4 e;
    public Surface f;
    public bx4 g;
    public long h;
    public yke i;
    public Executor j;
    public kie k;

    public uj3(vie vieVar, wie wieVar, rzb rzbVar) {
        this.a = vieVar;
        this.b = wieVar;
        vieVar.k = rzbVar;
        ms4 ms4Var = new ms4(new nq2(vieVar, (byte) 22));
        this.e = ms4Var;
        this.c = new bje(new ea7(this), vieVar, wieVar, ms4Var);
        this.d = new ArrayDeque();
        this.g = new bx4(new ax4());
        this.h = -9223372036854775807L;
        this.i = yke.F;
        this.j = new oc((byte) 2);
        this.k = new rj3();
    }

    @Override // ble
    public final Surface a() {
        Surface surface = this.f;
        surface.getClass();
        return surface;
    }

    @Override // ble
    public final void b() {
        bje bjeVar = this.c;
        long j = bjeVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            bjeVar.i = Long.MIN_VALUE;
            bjeVar.j = Long.MIN_VALUE;
        }
        bjeVar.k = j;
    }

    @Override // ble
    public final boolean c() {
        bje bjeVar = this.c;
        long j = bjeVar.k;
        return j != -9223372036854775807L && bjeVar.j == j;
    }

    @Override // ble
    public final void d() {
        throw new UnsupportedOperationException();
    }

    @Override // ble
    public final void e(float f) {
        this.a.g(f);
    }

    @Override // ble
    public final void f(Surface surface, x4b x4bVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override // ble
    public final boolean g(long j, zke zkeVar) {
        this.d.add(zkeVar);
        bje bjeVar = this.c;
        bjeVar.f.b(j);
        bjeVar.i = j;
        bjeVar.k = -9223372036854775807L;
        this.j.execute(new ag3((Object) this, (byte) 5));
        return true;
    }

    @Override // ble
    public final void h() {
        this.b.b();
        vie vieVar = this.a;
        vieVar.d = false;
        vieVar.h = -9223372036854775807L;
        aje ajeVar = vieVar.b;
        ajeVar.d = false;
        xie xieVar = ajeVar.c;
        if (xieVar != null) {
            xieVar.b();
        }
        ajeVar.a();
    }

    @Override // ble
    public final void i() {
        this.b.b();
        this.a.d();
    }

    @Override // ble
    public final void j(al3 al3Var) {
        this.i = al3Var;
        this.j = bv3.a;
    }

    @Override // ble
    public final void k(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // ble
    public final void l(int i) {
        aje ajeVar = this.a.b;
        if (ajeVar.i == i) {
            return;
        }
        ajeVar.i = i;
        ajeVar.c(true);
    }

    @Override // ble
    public final void m() {
        this.f = null;
        this.a.f(null);
    }

    @Override // ble
    public final boolean n(bx4 bx4Var) {
        return true;
    }

    @Override // ble
    public final void o(boolean z) {
        if (z) {
            vie vieVar = this.a;
            vieVar.b.b();
            vieVar.f = -9223372036854775807L;
            vieVar.e = Math.min(vieVar.e, 1);
            vieVar.h = -9223372036854775807L;
            vieVar.m = false;
        }
        this.b.b();
        bje bjeVar = this.c;
        hs hsVar = bjeVar.d;
        l25 l25Var = bjeVar.f;
        l25Var.a = 0;
        l25Var.b = -1;
        l25Var.c = 0;
        bjeVar.i = -9223372036854775807L;
        bjeVar.j = -9223372036854775807L;
        bjeVar.k = -9223372036854775807L;
        hs hsVar2 = bjeVar.e;
        if (hsVar2.u() > 0) {
            v2h.f(hsVar2.u() > 0);
            while (hsVar2.u() > 1) {
                hsVar2.m();
            }
            Object m = hsVar2.m();
            m.getClass();
            bjeVar.m = ((Long) m).longValue();
        }
        if (hsVar.u() > 0) {
            v2h.f(hsVar.u() > 0);
            while (hsVar.u() > 1) {
                hsVar.m();
            }
            Object m2 = hsVar.m();
            m2.getClass();
            hsVar.b(0L, (cle) m2);
        }
        this.d.clear();
    }

    @Override // ble
    public final void p(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // ble
    public final void q(long j, long j2) {
        try {
            this.c.a(j, j2);
        } catch (bd4 e) {
            throw new ale(e, this.g);
        }
    }

    @Override // ble
    public final void r(boolean z) {
        this.a.c(z);
    }

    @Override // ble
    public final boolean s(boolean z) {
        return this.a.b(z);
    }

    @Override // ble
    public final void t(kie kieVar) {
        this.k = kieVar;
    }

    @Override // ble
    public final boolean u() {
        return true;
    }

    @Override // ble
    public final void v(int i, long j, bx4 bx4Var, List list) {
        v2h.q(list.isEmpty());
        int i2 = bx4Var.A;
        int i3 = bx4Var.B;
        bx4 bx4Var2 = this.g;
        int i4 = bx4Var2.A;
        bje bjeVar = this.c;
        if (i2 != i4 || i3 != bx4Var2.B) {
            hs hsVar = bjeVar.d;
            long j2 = bjeVar.i;
            hsVar.b(j2 == -9223372036854775807L ? 0L : j2 + 1, new cle(i2, i3));
        }
        float f = bx4Var.F;
        if (f != this.g.F) {
            ms4 ms4Var = this.e;
            ms4Var.f = f;
            ms4Var.a.c();
            ms4Var.b.c();
            ms4Var.c = false;
            ms4Var.d = -9223372036854775807L;
            ms4Var.e = 0;
            ms4Var.c();
        }
        this.g = bx4Var;
        if (j != this.h) {
            if (bjeVar.f.c == 0) {
                bjeVar.b.e(i);
                bjeVar.m = j;
            } else {
                hs hsVar2 = bjeVar.e;
                long j3 = bjeVar.i;
                hsVar2.b(j3 == -9223372036854775807L ? -4611686018427387904L : j3 + 1, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override // ble
    public final void w() {
        vie vieVar = this.a;
        if (vieVar.e == 0) {
            vieVar.e = 1;
        }
    }

    @Override // ble
    public final void release() {
    }
}
