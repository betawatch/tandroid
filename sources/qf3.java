// default package

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class qf3 implements hmc {
    public final wkc a;
    public final xkc b;
    public final clc c;
    public final ArrayDeque d;
    public final sm4 e;
    public Surface f;
    public er4 g;
    public long h;
    public fmc i;
    public Executor j;
    public ukc k;

    public qf3(wkc wkcVar, xkc xkcVar, rmb rmbVar) {
        this.a = wkcVar;
        this.b = xkcVar;
        wkcVar.k = rmbVar;
        sm4 sm4Var = new sm4(new ev2(wkcVar, (byte) 21));
        this.e = sm4Var;
        this.c = new clc(new bj2(this), wkcVar, xkcVar, sm4Var);
        this.d = new ArrayDeque();
        this.g = new er4(new dr4());
        this.h = -9223372036854775807L;
        this.i = fmc.C;
        this.j = new qc((byte) 2);
        this.k = new of3();
    }

    @Override // hmc
    public final boolean a() {
        clc clcVar = this.c;
        long j = clcVar.k;
        return j != -9223372036854775807L && clcVar.j == j;
    }

    @Override // hmc
    public final Surface b() {
        Surface surface = this.f;
        surface.getClass();
        return surface;
    }

    @Override // hmc
    public final void c(Surface surface, hsa hsaVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override // hmc
    public final void d() {
        this.b.b();
        wkc wkcVar = this.a;
        wkcVar.d = false;
        wkcVar.h = -9223372036854775807L;
        blc blcVar = wkcVar.b;
        blcVar.d = false;
        ykc ykcVar = blcVar.c;
        if (ykcVar != null) {
            ykcVar.b();
        }
        blcVar.a();
    }

    @Override // hmc
    public final void e(float f) {
        this.a.g(f);
    }

    @Override // hmc
    public final void f() {
        this.b.b();
        this.a.d();
    }

    @Override // hmc
    public final void g(er4 er4Var, long j, int i, List list) {
        v2f.p(list.isEmpty());
        int i2 = er4Var.A;
        int i3 = er4Var.B;
        er4 er4Var2 = this.g;
        int i4 = er4Var2.A;
        clc clcVar = this.c;
        if (i2 != i4 || i3 != er4Var2.B) {
            vq vqVar = clcVar.d;
            long j2 = clcVar.i;
            vqVar.b(j2 == -9223372036854775807L ? 0L : j2 + 1, new imc(i2, i3));
        }
        float f = er4Var.F;
        if (f != this.g.F) {
            sm4 sm4Var = this.e;
            sm4Var.f = f;
            sm4Var.a.c();
            sm4Var.b.c();
            sm4Var.c = false;
            sm4Var.d = -9223372036854775807L;
            sm4Var.e = 0;
            sm4Var.c();
        }
        this.g = er4Var;
        if (j != this.h) {
            if (clcVar.f.c == 0) {
                clcVar.b.e(i);
                clcVar.m = j;
            } else {
                vq vqVar2 = clcVar.e;
                long j3 = clcVar.i;
                vqVar2.b(j3 == -9223372036854775807L ? -4611686018427387904L : j3 + 1, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override // hmc
    public final void h(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // hmc
    public final void i() {
        clc clcVar = this.c;
        long j = clcVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            clcVar.i = Long.MIN_VALUE;
            clcVar.j = Long.MIN_VALUE;
        }
        clcVar.k = j;
    }

    @Override // hmc
    public final void j(int i) {
        blc blcVar = this.a.b;
        if (blcVar.i == i) {
            return;
        }
        blcVar.i = i;
        blcVar.c(true);
    }

    @Override // hmc
    public final void k() {
        this.f = null;
        this.a.f(null);
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.Serializable, java.lang.Object, long[]] */
    @Override // hmc
    public final boolean l(long j, yq6 yq6Var) {
        this.d.add(yq6Var);
        clc clcVar = this.c;
        dw4 dw4Var = clcVar.f;
        int i = dw4Var.c;
        long[] jArr = (long[]) dw4Var.e;
        byte b = 1;
        if (i == jArr.length) {
            int length = jArr.length << 1;
            if (length < 0) {
                knb.c();
                return false;
            }
            ?? r5 = new long[length];
            int length2 = jArr.length;
            int i2 = dw4Var.a;
            int i3 = length2 - i2;
            System.arraycopy(jArr, i2, r5, 0, i3);
            System.arraycopy((long[]) dw4Var.e, 0, r5, i3, i2);
            dw4Var.a = 0;
            int i4 = dw4Var.c;
            dw4Var.b = i4 - 1;
            dw4Var.e = r5;
            dw4Var.d = length - 1;
            i = i4;
            jArr = r5;
        }
        int i5 = (dw4Var.b + 1) & dw4Var.d;
        dw4Var.b = i5;
        jArr[i5] = j;
        dw4Var.c = i + 1;
        clcVar.i = j;
        clcVar.k = -9223372036854775807L;
        this.j.execute(new cf3(this, b));
        return true;
    }

    @Override // hmc
    public final boolean m(er4 er4Var) {
        return true;
    }

    @Override // hmc
    public final void n(boolean z) {
        if (z) {
            wkc wkcVar = this.a;
            wkcVar.b.b();
            wkcVar.f = -9223372036854775807L;
            wkcVar.e = Math.min(wkcVar.e, 1);
            wkcVar.h = -9223372036854775807L;
            wkcVar.m = false;
        }
        this.b.b();
        clc clcVar = this.c;
        vq vqVar = clcVar.d;
        dw4 dw4Var = clcVar.f;
        dw4Var.a = 0;
        dw4Var.b = -1;
        dw4Var.c = 0;
        clcVar.i = -9223372036854775807L;
        clcVar.j = -9223372036854775807L;
        clcVar.k = -9223372036854775807L;
        vq vqVar2 = clcVar.e;
        if (vqVar2.s() > 0) {
            v2f.f(vqVar2.s() > 0);
            while (vqVar2.s() > 1) {
                vqVar2.l();
            }
            Object l = vqVar2.l();
            l.getClass();
            clcVar.m = ((Long) l).longValue();
        }
        if (vqVar.s() > 0) {
            v2f.f(vqVar.s() > 0);
            while (vqVar.s() > 1) {
                vqVar.l();
            }
            Object l2 = vqVar.l();
            l2.getClass();
            vqVar.b(0L, (imc) l2);
        }
        this.d.clear();
    }

    @Override // hmc
    public final void o(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // hmc
    public final void p(long j, long j2) {
        try {
            this.c.a(j, j2);
        } catch (g84 e) {
            throw new gmc(e, this.g);
        }
    }

    @Override // hmc
    public final void q(boolean z) {
        this.a.c(z);
    }

    @Override // hmc
    public final boolean r(boolean z) {
        return this.a.b(z);
    }

    @Override // hmc
    public final void s(ukc ukcVar) {
        this.k = ukcVar;
    }

    @Override // hmc
    public final void t() {
        throw new UnsupportedOperationException();
    }

    @Override // hmc
    public final void u(oz3 oz3Var) {
        this.i = oz3Var;
        this.j = oq3.a;
    }

    @Override // hmc
    public final boolean v() {
        return true;
    }

    @Override // hmc
    public final void w() {
        wkc wkcVar = this.a;
        if (wkcVar.e == 0) {
            wkcVar.e = 1;
        }
    }

    @Override // hmc
    public final void release() {
    }
}
