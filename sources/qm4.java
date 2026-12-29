// default package

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class qm4 implements m55, o55 {
    public EGLSurface B;
    public final Context a;
    public final EGLDisplay d;
    public final EGLContext e;
    public final EGLSurface f;
    public final xn2 g;
    public final mef h;
    public final Executor i;
    public final pef j;
    public final yke l;
    public final ny4 m;
    public final ny4 n;
    public final oi o;
    public final boolean p;
    public int q;
    public int r;
    public nf3 s;
    public boolean t;
    public pwa v;
    public vn2 w;
    public boolean x;
    public boolean y;
    public iqb z;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public k55 u = new wki((byte) 20);
    public final ConcurrentLinkedQueue k = new ConcurrentLinkedQueue();
    public long A = -9223372036854775807L;

    public qm4(Context context, EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, xn2 xn2Var, mef mefVar, Executor executor, pef pefVar, oi oiVar, int i, boolean z) {
        this.a = context;
        this.d = eGLDisplay;
        this.e = eGLContext;
        this.f = eGLSurface;
        this.g = xn2Var;
        this.h = mefVar;
        this.i = executor;
        this.j = pefVar;
        this.o = oiVar;
        this.p = z;
        this.l = new yke(i, xn2.h(xn2Var));
        this.m = new ny4(i);
        this.n = new ny4(i);
    }

    @Override // o55
    public final void a(long j) {
        this.h.f(new jg3(this, j, (byte) 2), true);
    }

    @Override // m55
    public final void b() {
        this.h.h();
        if (!this.k.isEmpty()) {
            wyh.q(!this.p);
            this.t = true;
        } else {
            vn2 vn2Var = this.w;
            vn2Var.getClass();
            vn2Var.B();
            this.t = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // m55
    public final void c(g55 g55Var, n55 n55Var, final long j) {
        this.h.h();
        long j2 = this.A;
        Object[] objArr = 0;
        Executor executor = this.i;
        if (j2 == -9223372036854775807L) {
            final Object[] objArr2 = objArr == true ? 1 : 0;
            executor.execute(new Runnable(this) { // from class: pm4
                public final /* synthetic */ qm4 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b = objArr2;
                    long j3 = j;
                    qm4 qm4Var = this.b;
                    switch (b) {
                        case 0:
                            qm4Var.j.h(j3, false);
                            break;
                        default:
                            qm4Var.j.h(j3, true);
                            break;
                    }
                }
            });
        }
        final byte b = 1;
        if (this.o != null) {
            wyh.q(this.l.d() > 0);
            i(g55Var, n55Var, j, j * 1000);
            return;
        }
        if (this.p) {
            i(g55Var, n55Var, j, j * 1000);
        } else {
            ype ypeVar = new ype(n55Var, j);
            ConcurrentLinkedQueue concurrentLinkedQueue = this.k;
            concurrentLinkedQueue.add(ypeVar);
            long j3 = this.A;
            if (j3 != -9223372036854775807L) {
                if (j == j3) {
                    this.A = -9223372036854775807L;
                    executor.execute(new Runnable(this) { // from class: pm4
                        public final /* synthetic */ qm4 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            long j32 = j;
                            qm4 qm4Var = this.b;
                            switch (b2) {
                                case 0:
                                    qm4Var.j.h(j32, false);
                                    break;
                                default:
                                    qm4Var.j.h(j32, true);
                                    break;
                            }
                        }
                    });
                    i(g55Var, n55Var, j, System.nanoTime());
                    concurrentLinkedQueue.clear();
                } else {
                    this.u.I(n55Var);
                }
            }
        }
        this.u.C();
    }

    @Override // m55
    public final void d(n55 n55Var) {
        throw new UnsupportedOperationException();
    }

    @Override // m55
    public final void e(Executor executor, pg3 pg3Var) {
        throw new UnsupportedOperationException();
    }

    @Override // m55
    public final void f(d57 d57Var) {
        throw new UnsupportedOperationException();
    }

    @Override // m55
    public final void flush() {
        this.h.h();
        this.k.clear();
        int i = 0;
        this.t = false;
        this.A = -9223372036854775807L;
        nf3 nf3Var = this.s;
        if (nf3Var != null) {
            nf3Var.flush();
        }
        this.u.F0();
        oi oiVar = this.o;
        if (oiVar != null) {
            return;
        }
        while (true) {
            if (i >= (oiVar == null ? 1 : this.l.d())) {
                return;
            }
            this.u.C();
            i++;
        }
    }

    @Override // m55
    public final void g(k55 k55Var) {
        this.h.h();
        this.u = k55Var;
        int i = 0;
        while (true) {
            if (i >= (this.o == null ? 1 : this.l.d())) {
                return;
            }
            k55Var.C();
            i++;
        }
    }

    public final boolean h(g55 g55Var, int i, int i2) {
        int i3;
        int i4;
        boolean z = (this.q == i && this.r == i2 && this.v != null) ? false : true;
        ArrayList arrayList = this.b;
        if (z) {
            this.q = i;
            this.r = i2;
            pwa b = zgg.b(arrayList, i, i2);
            if (!Objects.equals(this.v, b)) {
                this.v = b;
                this.i.execute(new nj4(this, b, (byte) 12));
            }
        }
        this.v.getClass();
        iqb iqbVar = this.z;
        nf3 nf3Var = null;
        oi oiVar = this.o;
        if (iqbVar != null) {
            i3 = iqbVar.b;
            i4 = iqbVar.c;
        } else {
            if (oiVar == null) {
                wyh.q(this.B == null);
                nf3 nf3Var2 = this.s;
                if (nf3Var2 != null) {
                    nf3Var2.release();
                    this.s = null;
                }
                tgg.g("FinalShaderWrapper", "Output surface and size not set, dropping frame.");
                return false;
            }
            pwa pwaVar = this.v;
            i3 = pwaVar.a;
            i4 = pwaVar.b;
        }
        xn2 xn2Var = this.g;
        if (iqbVar != null && this.B == null) {
            this.B = g55Var.h(this.d, iqbVar.a, xn2Var.c, iqbVar.e);
        }
        if (oiVar != null) {
            this.l.c(g55Var, i3, i4);
        }
        nf3 nf3Var3 = this.s;
        if (nf3Var3 == null || !(this.y || z || this.x)) {
            nf3Var = nf3Var3;
        } else {
            nf3Var3.release();
            this.s = null;
        }
        if (nf3Var == null) {
            iqb iqbVar2 = this.z;
            int i5 = iqbVar2 == null ? 0 : iqbVar2.d;
            dv5 dv5Var = new dv5(4);
            dv5Var.d(arrayList);
            if (i5 != 0) {
                float f = i5 % 360.0f;
                if (f < 0.0f) {
                    f += 360.0f;
                }
                dv5Var.c(new y3a(f));
            }
            dv5Var.c(mw8.h(i3, i4));
            nf3 j = nf3.j(this.a, dv5Var.g(), this.c, xn2Var, 0);
            pwa b2 = zgg.b(j.i, this.q, this.r);
            iqb iqbVar3 = this.z;
            if (iqbVar3 != null) {
                wyh.q(b2.a == iqbVar3.b);
                wyh.q(b2.b == iqbVar3.c);
            }
            this.s = j;
            this.y = false;
            this.x = false;
        }
        return true;
    }

    public final void i(g55 g55Var, n55 n55Var, long j, long j2) {
        long j3;
        qm4 qm4Var;
        n55 n55Var2;
        qm4 qm4Var2;
        try {
        } catch (hef e) {
            e = e;
        } catch (p55 e2) {
            e = e2;
        }
        if (j2 != -2) {
            try {
            } catch (hef e3) {
                e = e3;
                qm4Var = this;
                this = n55Var;
                j3 = j;
                qm4Var.i.execute(new og2(qm4Var, e, j3, (byte) 23));
                qm4Var2 = qm4Var;
                n55Var2 = this;
                qm4Var2.u.I(n55Var2);
                return;
            } catch (p55 e4) {
                e = e4;
                qm4Var = this;
                this = n55Var;
                j3 = j;
                qm4Var.i.execute(new og2(qm4Var, e, j3, (byte) 23));
                qm4Var2 = qm4Var;
                n55Var2 = this;
                qm4Var2.u.I(n55Var2);
                return;
            }
            if (h(g55Var, n55Var.c, n55Var.d)) {
                long j4 = this.A;
                if (!(j4 != -9223372036854775807L) || j == j4) {
                    if (this.z != null) {
                        qm4 qm4Var3 = this;
                        j3 = j;
                        try {
                            qm4Var3.j(n55Var, j3, j2);
                            n55Var2 = n55Var;
                            qm4Var2 = qm4Var3;
                        } catch (hef | p55 e5) {
                            e = e5;
                            this = n55Var;
                            qm4Var = qm4Var3;
                            qm4Var.i.execute(new og2(qm4Var, e, j3, (byte) 23));
                            qm4Var2 = qm4Var;
                            n55Var2 = this;
                            qm4Var2.u.I(n55Var2);
                            return;
                        }
                    } else {
                        qm4 qm4Var4 = this;
                        n55 n55Var3 = n55Var;
                        oi oiVar = qm4Var4.o;
                        qm4Var2 = qm4Var4;
                        n55Var2 = n55Var3;
                        if (oiVar != null) {
                            qm4Var4.k(n55Var3, j);
                            qm4Var2 = qm4Var4;
                            n55Var2 = n55Var3;
                        }
                    }
                    qm4Var2.u.I(n55Var2);
                    return;
                }
            }
        }
        this.u.I(n55Var);
        if (j2 == -2) {
            vn2 vn2Var = this.w;
            vn2Var.getClass();
            yk9 yk9Var = (yk9) vn2Var.e;
            if (yk9Var != null) {
                yk9Var.j(j);
            }
        }
    }

    public final void j(n55 n55Var, long j, long j2) {
        EGLSurface eGLSurface = this.B;
        eGLSurface.getClass();
        iqb iqbVar = this.z;
        iqbVar.getClass();
        nf3 nf3Var = this.s;
        nf3Var.getClass();
        int i = iqbVar.b;
        int i2 = iqbVar.c;
        EGLDisplay eGLDisplay = this.d;
        agg.m(eGLDisplay, this.e, eGLSurface, i, i2);
        agg.f();
        nf3Var.h(n55Var.a, j);
        if (j2 == -3) {
            wyh.q(j != -9223372036854775807L);
            j2 = 1000 * j;
        }
        EGLExt.eglPresentationTimeANDROID(eGLDisplay, eGLSurface, j2);
        EGL14.eglSwapBuffers(eGLDisplay, eGLSurface);
        vn2 vn2Var = this.w;
        vn2Var.getClass();
        yk9 yk9Var = (yk9) vn2Var.e;
        if (yk9Var != null) {
            yk9Var.j(j);
        }
        nb3.c();
    }

    public final void k(n55 n55Var, long j) {
        n55 f = this.l.f();
        this.m.b(j);
        agg.n(f.b, f.c, f.d);
        agg.f();
        nf3 nf3Var = this.s;
        nf3Var.getClass();
        nf3Var.h(n55Var.a, j);
        this.n.b(agg.j());
        oi oiVar = this.o;
        oiVar.getClass();
        cr7 cr7Var = (cr7) oiVar.c;
        int i = oiVar.b;
        nb3.c();
        og3 og3Var = cr7Var.o;
        og3Var.getClass();
        xn2 xn2Var = cr7Var.b;
        synchronized (og3Var) {
            wyh.q(lbf.l(og3Var.f, i));
            ng3 ng3Var = (ng3) og3Var.f.get(i);
            byte b = 1;
            wyh.q(!ng3Var.b);
            wyh.p("HDR input is not supported.", !xn2.h(xn2Var));
            xn2 xn2Var2 = og3Var.l;
            if (xn2Var2 == null) {
                og3Var.l = xn2Var;
                xn2Var2 = xn2Var;
            }
            wyh.p("Mixing different ColorInfos is not supported.", xn2Var2.equals(xn2Var));
            ype ypeVar = new ype(f, j);
            og3Var.k.getClass();
            ng3Var.a.add(new mg3(this, ypeVar, new rdf()));
            if (i == og3Var.o) {
                og3Var.d();
            } else {
                og3Var.e(ng3Var);
            }
            og3Var.e.f(new kg3(og3Var, b), true);
        }
    }

    @Override // m55
    public final void release() {
        this.h.h();
        nf3 nf3Var = this.s;
        if (nf3Var != null) {
            nf3Var.release();
            this.s = null;
        }
        try {
            try {
                this.l.b();
                agg.l(this.d, this.B);
                agg.d();
            } catch (p55 e) {
                throw new hef(e);
            }
        } finally {
            this.B = null;
        }
    }
}
