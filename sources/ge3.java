// default package

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ge3 implements apf {
    public final umf a;
    public final vmf b;
    public final anf c;
    public final ArrayDeque d;
    public final mk4 e;
    public Surface f;
    public wo4 g;
    public long h;
    public xof i;
    public Executor j;
    public jmf k;

    public ge3(umf umfVar, vmf vmfVar, peb pebVar) {
        this.a = umfVar;
        this.b = vmfVar;
        umfVar.k = pebVar;
        mk4 mk4Var = new mk4(new ql2(umfVar, (byte) 22));
        this.e = mk4Var;
        this.c = new anf(new yg2(this), umfVar, vmfVar, mk4Var);
        this.d = new ArrayDeque();
        this.g = new wo4(new vo4());
        this.h = -9223372036854775807L;
        this.i = xof.F;
        this.j = new mc((byte) 2);
        this.k = new de3();
    }

    @Override // apf
    public final Surface a() {
        Surface surface = this.f;
        surface.getClass();
        return surface;
    }

    @Override // apf
    public final void b() {
        anf anfVar = this.c;
        long j = anfVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            anfVar.i = Long.MIN_VALUE;
            anfVar.j = Long.MIN_VALUE;
        }
        anfVar.k = j;
    }

    @Override // apf
    public final void c(float f) {
        this.a.g(f);
    }

    @Override // apf
    public final boolean d() {
        anf anfVar = this.c;
        long j = anfVar.k;
        return j != -9223372036854775807L && anfVar.j == j;
    }

    @Override // apf
    public final void e() {
        throw new UnsupportedOperationException();
    }

    @Override // apf
    public final void f(Surface surface, bla blaVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override // apf
    public final boolean g(long j, yof yofVar) {
        this.d.add(yofVar);
        anf anfVar = this.c;
        anfVar.f.b(j);
        anfVar.i = j;
        anfVar.k = -9223372036854775807L;
        this.j.execute(new la3((Object) this, (byte) 5));
        return true;
    }

    @Override // apf
    public final void h() {
        this.b.b();
        umf umfVar = this.a;
        umfVar.d = false;
        umfVar.h = -9223372036854775807L;
        zmf zmfVar = umfVar.b;
        zmfVar.d = false;
        wmf wmfVar = zmfVar.c;
        if (wmfVar != null) {
            wmfVar.b();
        }
        zmfVar.a();
    }

    @Override // apf
    public final void i(kg4 kg4Var) {
        this.i = kg4Var;
        this.j = dp3.a;
    }

    @Override // apf
    public final void j() {
        this.b.b();
        this.a.d();
    }

    @Override // apf
    public final void k(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // apf
    public final void l(int i) {
        zmf zmfVar = this.a.b;
        if (zmfVar.i == i) {
            return;
        }
        zmfVar.i = i;
        zmfVar.c(true);
    }

    @Override // apf
    public final void m() {
        this.f = null;
        this.a.f(null);
    }

    @Override // apf
    public final boolean n(wo4 wo4Var) {
        return true;
    }

    @Override // apf
    public final void o(boolean z) {
        if (z) {
            umf umfVar = this.a;
            umfVar.b.b();
            umfVar.f = -9223372036854775807L;
            umfVar.e = Math.min(umfVar.e, 1);
            umfVar.h = -9223372036854775807L;
            umfVar.m = false;
        }
        this.b.b();
        anf anfVar = this.c;
        wr wrVar = anfVar.d;
        du4 du4Var = anfVar.f;
        du4Var.a = 0;
        du4Var.b = -1;
        du4Var.c = 0;
        anfVar.i = -9223372036854775807L;
        anfVar.j = -9223372036854775807L;
        anfVar.k = -9223372036854775807L;
        wr wrVar2 = anfVar.e;
        if (wrVar2.v() > 0) {
            d7i.f(wrVar2.v() > 0);
            while (wrVar2.v() > 1) {
                wrVar2.n();
            }
            Object n = wrVar2.n();
            n.getClass();
            anfVar.m = ((Long) n).longValue();
        }
        if (wrVar.v() > 0) {
            d7i.f(wrVar.v() > 0);
            while (wrVar.v() > 1) {
                wrVar.n();
            }
            Object n2 = wrVar.n();
            n2.getClass();
            wrVar.b(0L, (bpf) n2);
        }
        this.d.clear();
    }

    @Override // apf
    public final void p(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // apf
    public final void q(long j, long j2) {
        try {
            this.c.a(j, j2);
        } catch (v54 e) {
            throw new zof(e, this.g);
        }
    }

    @Override // apf
    public final void r(boolean z) {
        this.a.c(z);
    }

    @Override // apf
    public final boolean s(boolean z) {
        return this.a.b(z);
    }

    @Override // apf
    public final void t(jmf jmfVar) {
        this.k = jmfVar;
    }

    @Override // apf
    public final boolean u() {
        return true;
    }

    @Override // apf
    public final void v(int i, long j, wo4 wo4Var, List list) {
        d7i.q(list.isEmpty());
        int i2 = wo4Var.A;
        int i3 = wo4Var.B;
        wo4 wo4Var2 = this.g;
        int i4 = wo4Var2.A;
        anf anfVar = this.c;
        if (i2 != i4 || i3 != wo4Var2.B) {
            wr wrVar = anfVar.d;
            long j2 = anfVar.i;
            wrVar.b(j2 == -9223372036854775807L ? 0L : j2 + 1, new bpf(i2, i3));
        }
        float f = wo4Var.F;
        if (f != this.g.F) {
            mk4 mk4Var = this.e;
            mk4Var.f = f;
            mk4Var.a.c();
            mk4Var.b.c();
            mk4Var.c = false;
            mk4Var.d = -9223372036854775807L;
            mk4Var.e = 0;
            mk4Var.c();
        }
        this.g = wo4Var;
        if (j != this.h) {
            if (anfVar.f.c == 0) {
                anfVar.b.e(i);
                anfVar.m = j;
            } else {
                wr wrVar2 = anfVar.e;
                long j3 = anfVar.i;
                wrVar2.b(j3 == -9223372036854775807L ? -4611686018427387904L : j3 + 1, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override // apf
    public final void w() {
        umf umfVar = this.a;
        if (umfVar.e == 0) {
            umfVar.e = 1;
        }
    }

    @Override // apf
    public final void release() {
    }
}
