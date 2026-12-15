// default package

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class lg3 implements tqc {
    public final hpc a;
    public final ipc b;
    public final npc c;
    public final ArrayDeque d;
    public final xn4 e;
    public Surface f;
    public is4 g;
    public long h;
    public rqc i;
    public Executor j;
    public fpc k;

    public lg3(hpc hpcVar, ipc ipcVar, crb crbVar) {
        this.a = hpcVar;
        this.b = ipcVar;
        hpcVar.k = crbVar;
        xn4 xn4Var = new xn4(new ow2(hpcVar, (byte) 20));
        this.e = xn4Var;
        this.c = new npc(new vj2(this), hpcVar, ipcVar, xn4Var);
        this.d = new ArrayDeque();
        this.g = new is4(new hs4());
        this.h = -9223372036854775807L;
        this.i = rqc.C;
        this.j = new tc((byte) 2);
        this.k = new jg3();
    }

    @Override // tqc
    public final boolean a() {
        npc npcVar = this.c;
        long j = npcVar.k;
        return j != -9223372036854775807L && npcVar.j == j;
    }

    @Override // tqc
    public final Surface b() {
        Surface surface = this.f;
        surface.getClass();
        return surface;
    }

    @Override // tqc
    public final void c(float f) {
        this.a.g(f);
    }

    @Override // tqc
    public final void d(Surface surface, lwa lwaVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override // tqc
    public final void e() {
        this.b.b();
        hpc hpcVar = this.a;
        hpcVar.d = false;
        hpcVar.h = -9223372036854775807L;
        mpc mpcVar = hpcVar.b;
        mpcVar.d = false;
        jpc jpcVar = mpcVar.c;
        if (jpcVar != null) {
            jpcVar.b();
        }
        mpcVar.a();
    }

    @Override // tqc
    public final void f() {
        this.b.b();
        this.a.d();
    }

    @Override // tqc
    public final void g(is4 is4Var, long j, int i, List list) {
        o7f.p(list.isEmpty());
        int i2 = is4Var.A;
        int i3 = is4Var.B;
        is4 is4Var2 = this.g;
        int i4 = is4Var2.A;
        npc npcVar = this.c;
        if (i2 != i4 || i3 != is4Var2.B) {
            ir irVar = npcVar.d;
            long j2 = npcVar.i;
            irVar.b(j2 == -9223372036854775807L ? 0L : j2 + 1, new uqc(i2, i3));
        }
        float f = is4Var.F;
        if (f != this.g.F) {
            xn4 xn4Var = this.e;
            xn4Var.f = f;
            xn4Var.a.c();
            xn4Var.b.c();
            xn4Var.c = false;
            xn4Var.d = -9223372036854775807L;
            xn4Var.e = 0;
            xn4Var.c();
        }
        this.g = is4Var;
        if (j != this.h) {
            if (npcVar.f.c == 0) {
                npcVar.b.e(i);
                npcVar.m = j;
            } else {
                ir irVar2 = npcVar.e;
                long j3 = npcVar.i;
                irVar2.b(j3 == -9223372036854775807L ? -4611686018427387904L : j3 + 1, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override // tqc
    public final void h(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // tqc
    public final void i() {
        npc npcVar = this.c;
        long j = npcVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            npcVar.i = Long.MIN_VALUE;
            npcVar.j = Long.MIN_VALUE;
        }
        npcVar.k = j;
    }

    @Override // tqc
    public final void j(int i) {
        mpc mpcVar = this.a.b;
        if (mpcVar.i == i) {
            return;
        }
        mpcVar.i = i;
        mpcVar.c(true);
    }

    @Override // tqc
    public final void k() {
        this.f = null;
        this.a.f(null);
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.Serializable, java.lang.Object, long[]] */
    @Override // tqc
    public final boolean l(long j, tt6 tt6Var) {
        this.d.add(tt6Var);
        npc npcVar = this.c;
        lx4 lx4Var = npcVar.f;
        int i = lx4Var.c;
        long[] jArr = (long[]) lx4Var.e;
        byte b = 1;
        if (i == jArr.length) {
            int length = jArr.length << 1;
            if (length < 0) {
                vrb.a();
                return false;
            }
            ?? r5 = new long[length];
            int length2 = jArr.length;
            int i2 = lx4Var.a;
            int i3 = length2 - i2;
            System.arraycopy(jArr, i2, r5, 0, i3);
            System.arraycopy((long[]) lx4Var.e, 0, r5, i3, i2);
            lx4Var.a = 0;
            int i4 = lx4Var.c;
            lx4Var.b = i4 - 1;
            lx4Var.e = r5;
            lx4Var.d = length - 1;
            i = i4;
            jArr = r5;
        }
        int i5 = (lx4Var.b + 1) & lx4Var.d;
        lx4Var.b = i5;
        jArr[i5] = j;
        lx4Var.c = i + 1;
        npcVar.i = j;
        npcVar.k = -9223372036854775807L;
        this.j.execute(new xf3(this, b));
        return true;
    }

    @Override // tqc
    public final boolean m(is4 is4Var) {
        return true;
    }

    @Override // tqc
    public final void n(boolean z) {
        if (z) {
            hpc hpcVar = this.a;
            hpcVar.b.b();
            hpcVar.f = -9223372036854775807L;
            hpcVar.e = Math.min(hpcVar.e, 1);
            hpcVar.h = -9223372036854775807L;
            hpcVar.m = false;
        }
        this.b.b();
        npc npcVar = this.c;
        ir irVar = npcVar.d;
        lx4 lx4Var = npcVar.f;
        lx4Var.a = 0;
        lx4Var.b = -1;
        lx4Var.c = 0;
        npcVar.i = -9223372036854775807L;
        npcVar.j = -9223372036854775807L;
        npcVar.k = -9223372036854775807L;
        ir irVar2 = npcVar.e;
        if (irVar2.s() > 0) {
            o7f.f(irVar2.s() > 0);
            while (irVar2.s() > 1) {
                irVar2.l();
            }
            Object l = irVar2.l();
            l.getClass();
            npcVar.m = ((Long) l).longValue();
        }
        if (irVar.s() > 0) {
            o7f.f(irVar.s() > 0);
            while (irVar.s() > 1) {
                irVar.l();
            }
            Object l2 = irVar.l();
            l2.getClass();
            irVar.b(0L, (uqc) l2);
        }
        this.d.clear();
    }

    @Override // tqc
    public final void o(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // tqc
    public final void p(long j, long j2) {
        try {
            this.c.a(j, j2);
        } catch (d94 e) {
            throw new sqc(e, this.g);
        }
    }

    @Override // tqc
    public final void q(boolean z) {
        this.a.c(z);
    }

    @Override // tqc
    public final boolean r(boolean z) {
        return this.a.b(z);
    }

    @Override // tqc
    public final void s(fpc fpcVar) {
        this.k = fpcVar;
    }

    @Override // tqc
    public final void t() {
        throw new UnsupportedOperationException();
    }

    @Override // tqc
    public final void u(pd3 pd3Var) {
        this.i = pd3Var;
        this.j = mr3.a;
    }

    @Override // tqc
    public final boolean v() {
        return true;
    }

    @Override // tqc
    public final void w() {
        hpc hpcVar = this.a;
        if (hpcVar.e == 0) {
            hpcVar.e = 1;
        }
    }

    @Override // tqc
    public final void release() {
    }
}
