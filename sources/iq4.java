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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class iq4 implements m95, o95 {
    public EGLSurface B;
    public final Context a;
    public final EGLDisplay d;
    public final EGLContext e;
    public final EGLSurface f;
    public final kq2 g;
    public final qie h;
    public final Executor i;
    public final tie j;
    public final fpd l;
    public final l25 m;
    public final l25 n;
    public final qi o;
    public final boolean p;
    public int q;
    public int r;
    public gi3 s;
    public boolean t;
    public x4b v;
    public iq2 w;
    public boolean x;
    public boolean y;
    public ryb z;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public k95 u = new nch((byte) 20);
    public final ConcurrentLinkedQueue k = new ConcurrentLinkedQueue();
    public long A = -9223372036854775807L;

    public iq4(Context context, EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, kq2 kq2Var, qie qieVar, Executor executor, tie tieVar, qi qiVar, int i, boolean z) {
        this.a = context;
        this.d = eGLDisplay;
        this.e = eGLContext;
        this.f = eGLSurface;
        this.g = kq2Var;
        this.h = qieVar;
        this.i = executor;
        this.j = tieVar;
        this.o = qiVar;
        this.p = z;
        this.l = new fpd(i, kq2.h(kq2Var));
        this.m = new l25(i);
        this.n = new l25(i);
    }

    @Override // o95
    public final void a(long j) {
        this.h.f(new cj3(this, j, (byte) 2), true);
    }

    @Override // m95
    public final void b() {
        this.h.h();
        if (!this.k.isEmpty()) {
            v2h.q(!this.p);
            this.t = true;
        } else {
            iq2 iq2Var = this.w;
            iq2Var.getClass();
            iq2Var.w();
            this.t = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // m95
    public final void c(g95 g95Var, n95 n95Var, final long j) {
        this.h.h();
        long j2 = this.A;
        Object[] objArr = 0;
        Executor executor = this.i;
        if (j2 == -9223372036854775807L) {
            final Object[] objArr2 = objArr == true ? 1 : 0;
            executor.execute(new Runnable(this) { // from class: hq4
                public final /* synthetic */ iq4 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b = objArr2;
                    long j3 = j;
                    iq4 iq4Var = this.b;
                    switch (b) {
                        case 0:
                            iq4Var.j.j(j3, false);
                            break;
                        default:
                            iq4Var.j.j(j3, true);
                            break;
                    }
                }
            });
        }
        final byte b = 1;
        if (this.o != null) {
            v2h.q(this.l.d() > 0);
            i(g95Var, n95Var, j, j * 1000);
            return;
        }
        if (this.p) {
            i(g95Var, n95Var, j, j * 1000);
        } else {
            iud iudVar = new iud(n95Var, j);
            ConcurrentLinkedQueue concurrentLinkedQueue = this.k;
            concurrentLinkedQueue.add(iudVar);
            long j3 = this.A;
            if (j3 != -9223372036854775807L) {
                if (j == j3) {
                    this.A = -9223372036854775807L;
                    executor.execute(new Runnable(this) { // from class: hq4
                        public final /* synthetic */ iq4 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            long j32 = j;
                            iq4 iq4Var = this.b;
                            switch (b2) {
                                case 0:
                                    iq4Var.j.j(j32, false);
                                    break;
                                default:
                                    iq4Var.j.j(j32, true);
                                    break;
                            }
                        }
                    });
                    i(g95Var, n95Var, j, System.nanoTime());
                    concurrentLinkedQueue.clear();
                } else {
                    this.u.M(n95Var);
                }
            }
        }
        this.u.C();
    }

    @Override // m95
    public final void d(n95 n95Var) {
        throw new UnsupportedOperationException();
    }

    @Override // m95
    public final void e(Executor executor, ij3 ij3Var) {
        throw new UnsupportedOperationException();
    }

    @Override // m95
    public final void f(fa7 fa7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // m95
    public final void flush() {
        this.h.h();
        this.k.clear();
        int i = 0;
        this.t = false;
        this.A = -9223372036854775807L;
        gi3 gi3Var = this.s;
        if (gi3Var != null) {
            gi3Var.flush();
        }
        this.u.M0();
        qi qiVar = this.o;
        if (qiVar != null) {
            return;
        }
        while (true) {
            if (i >= (qiVar == null ? 1 : this.l.d())) {
                return;
            }
            this.u.C();
            i++;
        }
    }

    @Override // m95
    public final void g(k95 k95Var) {
        this.h.h();
        this.u = k95Var;
        int i = 0;
        while (true) {
            if (i >= (this.o == null ? 1 : this.l.d())) {
                return;
            }
            k95Var.C();
            i++;
        }
    }

    public final boolean h(g95 g95Var, int i, int i2) {
        int i3;
        int i4;
        boolean z = (this.q == i && this.r == i2 && this.v != null) ? false : true;
        ArrayList arrayList = this.b;
        if (z) {
            this.q = i;
            this.r = i2;
            x4b b = klf.b(arrayList, i, i2);
            if (!Objects.equals(this.v, b)) {
                this.v = b;
                this.i.execute(new dn4(this, b, (byte) 12));
            }
        }
        this.v.getClass();
        ryb rybVar = this.z;
        gi3 gi3Var = null;
        qi qiVar = this.o;
        if (rybVar != null) {
            i3 = rybVar.b;
            i4 = rybVar.c;
        } else {
            if (qiVar == null) {
                v2h.q(this.B == null);
                gi3 gi3Var2 = this.s;
                if (gi3Var2 != null) {
                    gi3Var2.release();
                    this.s = null;
                }
                flf.g("FinalShaderWrapper", "Output surface and size not set, dropping frame.");
                return false;
            }
            x4b x4bVar = this.v;
            i3 = x4bVar.a;
            i4 = x4bVar.b;
        }
        kq2 kq2Var = this.g;
        if (rybVar != null && this.B == null) {
            this.B = g95Var.j(this.d, rybVar.a, kq2Var.c, rybVar.e);
        }
        if (qiVar != null) {
            this.l.c(g95Var, i3, i4);
        }
        gi3 gi3Var3 = this.s;
        if (gi3Var3 == null || !(this.y || z || this.x)) {
            gi3Var = gi3Var3;
        } else {
            gi3Var3.release();
            this.s = null;
        }
        if (gi3Var == null) {
            ryb rybVar2 = this.z;
            int i5 = rybVar2 == null ? 0 : rybVar2.d;
            p06 p06Var = new p06(4);
            p06Var.d(arrayList);
            if (i5 != 0) {
                float f = i5 % 360.0f;
                if (f < 0.0f) {
                    f += 360.0f;
                }
                p06Var.c(new uaa(f));
            }
            p06Var.c(g29.h(i3, i4));
            gi3 j = gi3.j(this.a, p06Var.g(), this.c, kq2Var, 0);
            x4b b2 = klf.b(j.i, this.q, this.r);
            ryb rybVar3 = this.z;
            if (rybVar3 != null) {
                v2h.q(b2.a == rybVar3.b);
                v2h.q(b2.b == rybVar3.c);
            }
            this.s = j;
            this.y = false;
            this.x = false;
        }
        return true;
    }

    public final void i(g95 g95Var, n95 n95Var, long j, long j2) {
        long j3;
        iq4 iq4Var;
        n95 n95Var2;
        iq4 iq4Var2;
        try {
        } catch (lie e) {
            e = e;
        } catch (p95 e2) {
            e = e2;
        }
        if (j2 != -2) {
            try {
            } catch (lie e3) {
                e = e3;
                iq4Var = this;
                this = n95Var;
                j3 = j;
                iq4Var.i.execute(new yi2(iq4Var, e, j3, (byte) 23));
                iq4Var2 = iq4Var;
                n95Var2 = this;
                iq4Var2.u.M(n95Var2);
                return;
            } catch (p95 e4) {
                e = e4;
                iq4Var = this;
                this = n95Var;
                j3 = j;
                iq4Var.i.execute(new yi2(iq4Var, e, j3, (byte) 23));
                iq4Var2 = iq4Var;
                n95Var2 = this;
                iq4Var2.u.M(n95Var2);
                return;
            }
            if (h(g95Var, n95Var.c, n95Var.d)) {
                long j4 = this.A;
                if (!(j4 != -9223372036854775807L) || j == j4) {
                    if (this.z != null) {
                        iq4 iq4Var3 = this;
                        j3 = j;
                        try {
                            iq4Var3.j(n95Var, j3, j2);
                            n95Var2 = n95Var;
                            iq4Var2 = iq4Var3;
                        } catch (lie | p95 e5) {
                            e = e5;
                            this = n95Var;
                            iq4Var = iq4Var3;
                            iq4Var.i.execute(new yi2(iq4Var, e, j3, (byte) 23));
                            iq4Var2 = iq4Var;
                            n95Var2 = this;
                            iq4Var2.u.M(n95Var2);
                            return;
                        }
                    } else {
                        iq4 iq4Var4 = this;
                        n95 n95Var3 = n95Var;
                        qi qiVar = iq4Var4.o;
                        iq4Var2 = iq4Var4;
                        n95Var2 = n95Var3;
                        if (qiVar != null) {
                            iq4Var4.k(n95Var3, j);
                            iq4Var2 = iq4Var4;
                            n95Var2 = n95Var3;
                        }
                    }
                    iq4Var2.u.M(n95Var2);
                    return;
                }
            }
        }
        this.u.M(n95Var);
        if (j2 == -2) {
            iq2 iq2Var = this.w;
            iq2Var.getClass();
            lr9 lr9Var = (lr9) iq2Var.e;
            if (lr9Var != null) {
                lr9Var.j(j);
            }
        }
    }

    public final void j(n95 n95Var, long j, long j2) {
        EGLSurface eGLSurface = this.B;
        eGLSurface.getClass();
        ryb rybVar = this.z;
        rybVar.getClass();
        gi3 gi3Var = this.s;
        gi3Var.getClass();
        int i = rybVar.b;
        int i2 = rybVar.c;
        EGLDisplay eGLDisplay = this.d;
        qkf.m(eGLDisplay, this.e, eGLSurface, i, i2);
        qkf.f();
        gi3Var.h(n95Var.a, j);
        if (j2 == -3) {
            v2h.q(j != -9223372036854775807L);
            j2 = 1000 * j;
        }
        EGLExt.eglPresentationTimeANDROID(eGLDisplay, eGLSurface, j2);
        EGL14.eglSwapBuffers(eGLDisplay, eGLSurface);
        iq2 iq2Var = this.w;
        iq2Var.getClass();
        lr9 lr9Var = (lr9) iq2Var.e;
        if (lr9Var != null) {
            lr9Var.j(j);
        }
        ie3.c();
    }

    public final void k(n95 n95Var, long j) {
        n95 f = this.l.f();
        this.m.b(j);
        qkf.n(f.b, f.c, f.d);
        qkf.f();
        gi3 gi3Var = this.s;
        gi3Var.getClass();
        gi3Var.h(n95Var.a, j);
        this.n.b(qkf.j());
        qi qiVar = this.o;
        qiVar.getClass();
        nw7 nw7Var = (nw7) qiVar.c;
        int i = qiVar.b;
        ie3.c();
        hj3 hj3Var = nw7Var.o;
        hj3Var.getClass();
        kq2 kq2Var = nw7Var.b;
        synchronized (hj3Var) {
            v2h.q(ufe.l(hj3Var.f, i));
            gj3 gj3Var = (gj3) hj3Var.f.get(i);
            byte b = 1;
            v2h.q(!gj3Var.b);
            v2h.p("HDR input is not supported.", !kq2.h(kq2Var));
            kq2 kq2Var2 = hj3Var.l;
            if (kq2Var2 == null) {
                hj3Var.l = kq2Var;
                kq2Var2 = kq2Var;
            }
            v2h.p("Mixing different ColorInfos is not supported.", kq2Var2.equals(kq2Var));
            iud iudVar = new iud(f, j);
            hj3Var.k.getClass();
            gj3Var.a.add(new fj3(this, iudVar, new tfh((byte) 29)));
            if (i == hj3Var.o) {
                hj3Var.d();
            } else {
                hj3Var.e(gj3Var);
            }
            hj3Var.e.f(new dj3(hj3Var, b), true);
        }
    }

    @Override // m95
    public final void release() {
        this.h.h();
        gi3 gi3Var = this.s;
        if (gi3Var != null) {
            gi3Var.release();
            this.s = null;
        }
        try {
            try {
                this.l.b();
                qkf.l(this.d, this.B);
                qkf.d();
            } catch (p95 e) {
                throw new lie(e);
            }
        } finally {
            this.B = null;
        }
    }
}
