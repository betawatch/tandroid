// default package

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class lg3 implements pqc {
    public final dpc a;
    public final epc b;
    public final jpc c;
    public final ArrayDeque d;
    public final wn4 e;
    public Surface f;
    public hs4 g;
    public long h;
    public nqc i;
    public Executor j;
    public bpc k;

    public lg3(dpc dpcVar, epc epcVar, wqb wqbVar) {
        this.a = dpcVar;
        this.b = epcVar;
        dpcVar.k = wqbVar;
        wn4 wn4Var = new wn4(new ow2(dpcVar, (byte) 20));
        this.e = wn4Var;
        this.c = new jpc(new vj2(this), dpcVar, epcVar, wn4Var);
        this.d = new ArrayDeque();
        this.g = new hs4(new gs4());
        this.h = -9223372036854775807L;
        this.i = nqc.C;
        this.j = new tc((byte) 2);
        this.k = new jg3();
    }

    @Override // pqc
    public final boolean a() {
        jpc jpcVar = this.c;
        long j = jpcVar.k;
        return j != -9223372036854775807L && jpcVar.j == j;
    }

    @Override // pqc
    public final Surface b() {
        Surface surface = this.f;
        surface.getClass();
        return surface;
    }

    @Override // pqc
    public final void c(float f) {
        this.a.g(f);
    }

    @Override // pqc
    public final void d(Surface surface, iwa iwaVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override // pqc
    public final void e() {
        this.b.b();
        dpc dpcVar = this.a;
        dpcVar.d = false;
        dpcVar.h = -9223372036854775807L;
        ipc ipcVar = dpcVar.b;
        ipcVar.d = false;
        fpc fpcVar = ipcVar.c;
        if (fpcVar != null) {
            fpcVar.b();
        }
        ipcVar.a();
    }

    @Override // pqc
    public final void f() {
        this.b.b();
        this.a.d();
    }

    @Override // pqc
    public final void g(hs4 hs4Var, long j, int i, List list) {
        k7f.p(list.isEmpty());
        int i2 = hs4Var.A;
        int i3 = hs4Var.B;
        hs4 hs4Var2 = this.g;
        int i4 = hs4Var2.A;
        jpc jpcVar = this.c;
        if (i2 != i4 || i3 != hs4Var2.B) {
            ir irVar = jpcVar.d;
            long j2 = jpcVar.i;
            irVar.b(j2 == -9223372036854775807L ? 0L : j2 + 1, new qqc(i2, i3));
        }
        float f = hs4Var.F;
        if (f != this.g.F) {
            wn4 wn4Var = this.e;
            wn4Var.f = f;
            wn4Var.a.c();
            wn4Var.b.c();
            wn4Var.c = false;
            wn4Var.d = -9223372036854775807L;
            wn4Var.e = 0;
            wn4Var.c();
        }
        this.g = hs4Var;
        if (j != this.h) {
            if (jpcVar.f.c == 0) {
                jpcVar.b.e(i);
                jpcVar.m = j;
            } else {
                ir irVar2 = jpcVar.e;
                long j3 = jpcVar.i;
                irVar2.b(j3 == -9223372036854775807L ? -4611686018427387904L : j3 + 1, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override // pqc
    public final void h(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // pqc
    public final void i() {
        jpc jpcVar = this.c;
        long j = jpcVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            jpcVar.i = Long.MIN_VALUE;
            jpcVar.j = Long.MIN_VALUE;
        }
        jpcVar.k = j;
    }

    @Override // pqc
    public final void j(int i) {
        ipc ipcVar = this.a.b;
        if (ipcVar.i == i) {
            return;
        }
        ipcVar.i = i;
        ipcVar.c(true);
    }

    @Override // pqc
    public final void k() {
        this.f = null;
        this.a.f(null);
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.Serializable, java.lang.Object, long[]] */
    @Override // pqc
    public final boolean l(long j, qt6 qt6Var) {
        this.d.add(qt6Var);
        jpc jpcVar = this.c;
        ix4 ix4Var = jpcVar.f;
        int i = ix4Var.c;
        long[] jArr = (long[]) ix4Var.e;
        byte b = 1;
        if (i == jArr.length) {
            int length = jArr.length << 1;
            if (length < 0) {
                prb.a();
                return false;
            }
            ?? r5 = new long[length];
            int length2 = jArr.length;
            int i2 = ix4Var.a;
            int i3 = length2 - i2;
            System.arraycopy(jArr, i2, r5, 0, i3);
            System.arraycopy((long[]) ix4Var.e, 0, r5, i3, i2);
            ix4Var.a = 0;
            int i4 = ix4Var.c;
            ix4Var.b = i4 - 1;
            ix4Var.e = r5;
            ix4Var.d = length - 1;
            i = i4;
            jArr = r5;
        }
        int i5 = (ix4Var.b + 1) & ix4Var.d;
        ix4Var.b = i5;
        jArr[i5] = j;
        ix4Var.c = i + 1;
        jpcVar.i = j;
        jpcVar.k = -9223372036854775807L;
        this.j.execute(new xf3(this, b));
        return true;
    }

    @Override // pqc
    public final boolean m(hs4 hs4Var) {
        return true;
    }

    @Override // pqc
    public final void n(boolean z) {
        if (z) {
            dpc dpcVar = this.a;
            dpcVar.b.b();
            dpcVar.f = -9223372036854775807L;
            dpcVar.e = Math.min(dpcVar.e, 1);
            dpcVar.h = -9223372036854775807L;
            dpcVar.m = false;
        }
        this.b.b();
        jpc jpcVar = this.c;
        ir irVar = jpcVar.d;
        ix4 ix4Var = jpcVar.f;
        ix4Var.a = 0;
        ix4Var.b = -1;
        ix4Var.c = 0;
        jpcVar.i = -9223372036854775807L;
        jpcVar.j = -9223372036854775807L;
        jpcVar.k = -9223372036854775807L;
        ir irVar2 = jpcVar.e;
        if (irVar2.s() > 0) {
            k7f.f(irVar2.s() > 0);
            while (irVar2.s() > 1) {
                irVar2.l();
            }
            Object l = irVar2.l();
            l.getClass();
            jpcVar.m = ((Long) l).longValue();
        }
        if (irVar.s() > 0) {
            k7f.f(irVar.s() > 0);
            while (irVar.s() > 1) {
                irVar.l();
            }
            Object l2 = irVar.l();
            l2.getClass();
            irVar.b(0L, (qqc) l2);
        }
        this.d.clear();
    }

    @Override // pqc
    public final void o(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // pqc
    public final void p(long j, long j2) {
        try {
            this.c.a(j, j2);
        } catch (c94 e) {
            throw new oqc(e, this.g);
        }
    }

    @Override // pqc
    public final void q(boolean z) {
        this.a.c(z);
    }

    @Override // pqc
    public final boolean r(boolean z) {
        return this.a.b(z);
    }

    @Override // pqc
    public final void s(bpc bpcVar) {
        this.k = bpcVar;
    }

    @Override // pqc
    public final void t() {
        throw new UnsupportedOperationException();
    }

    @Override // pqc
    public final void u(pd3 pd3Var) {
        this.i = pd3Var;
        this.j = lr3.a;
    }

    @Override // pqc
    public final boolean v() {
        return true;
    }

    @Override // pqc
    public final void w() {
        dpc dpcVar = this.a;
        if (dpcVar.e == 0) {
            dpcVar.e = 1;
        }
    }

    @Override // pqc
    public final void release() {
    }
}
