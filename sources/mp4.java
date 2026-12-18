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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class mp4 implements k85, m85 {
    public EGLSurface B;
    public final Context a;
    public final EGLDisplay d;
    public final EGLContext e;
    public final EGLSurface f;
    public final rp2 g;
    public final pyc h;
    public final Executor i;
    public final syc j;
    public final i5c l;
    public final o15 m;
    public final o15 n;
    public final rh o;
    public final boolean p;
    public int q;
    public int r;
    public lh3 s;
    public boolean t;
    public h4b v;
    public pp2 w;
    public boolean x;
    public boolean y;
    public dyb z;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public i85 u = new jsf((byte) 20);
    public final ConcurrentLinkedQueue k = new ConcurrentLinkedQueue();
    public long A = -9223372036854775807L;

    public mp4(Context context, EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, rp2 rp2Var, pyc pycVar, Executor executor, syc sycVar, rh rhVar, int i, boolean z) {
        this.a = context;
        this.d = eGLDisplay;
        this.e = eGLContext;
        this.f = eGLSurface;
        this.g = rp2Var;
        this.h = pycVar;
        this.i = executor;
        this.j = sycVar;
        this.o = rhVar;
        this.p = z;
        this.l = new i5c(i, rp2.h(rp2Var));
        this.m = new o15(i);
        this.n = new o15(i);
    }

    @Override // m85
    public final void a(long j) {
        this.h.f(new hi3(this, j, (byte) 2), true);
    }

    @Override // k85
    public final void b() {
        this.h.h();
        if (!this.k.isEmpty()) {
            nif.q(!this.p);
            this.t = true;
        } else {
            pp2 pp2Var = this.w;
            pp2Var.getClass();
            pp2Var.z();
            this.t = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // k85
    public final void c(e85 e85Var, l85 l85Var, final long j) {
        this.h.h();
        long j2 = this.A;
        Object[] objArr = 0;
        Executor executor = this.i;
        if (j2 == -9223372036854775807L) {
            final Object[] objArr2 = objArr == true ? 1 : 0;
            executor.execute(new Runnable(this) { // from class: lp4
                public final /* synthetic */ mp4 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b = objArr2;
                    long j3 = j;
                    mp4 mp4Var = this.b;
                    switch (b) {
                        case 0:
                            mp4Var.j.i(j3, false);
                            break;
                        default:
                            mp4Var.j.i(j3, true);
                            break;
                    }
                }
            });
        }
        final byte b = 1;
        if (this.o != null) {
            nif.q(this.l.d() > 0);
            i(e85Var, l85Var, j, j * 1000);
            return;
        }
        if (this.p) {
            i(e85Var, l85Var, j, j * 1000);
        } else {
            pac pacVar = new pac(l85Var, j);
            ConcurrentLinkedQueue concurrentLinkedQueue = this.k;
            concurrentLinkedQueue.add(pacVar);
            long j3 = this.A;
            if (j3 != -9223372036854775807L) {
                if (j == j3) {
                    this.A = -9223372036854775807L;
                    executor.execute(new Runnable(this) { // from class: lp4
                        public final /* synthetic */ mp4 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            long j32 = j;
                            mp4 mp4Var = this.b;
                            switch (b2) {
                                case 0:
                                    mp4Var.j.i(j32, false);
                                    break;
                                default:
                                    mp4Var.j.i(j32, true);
                                    break;
                            }
                        }
                    });
                    i(e85Var, l85Var, j, System.nanoTime());
                    concurrentLinkedQueue.clear();
                } else {
                    this.u.g0(l85Var);
                }
            }
        }
        this.u.G();
    }

    @Override // k85
    public final void d(l85 l85Var) {
        throw new UnsupportedOperationException();
    }

    @Override // k85
    public final void e(Executor executor, ni3 ni3Var) {
        throw new UnsupportedOperationException();
    }

    @Override // k85
    public final void f(p97 p97Var) {
        throw new UnsupportedOperationException();
    }

    @Override // k85
    public final void flush() {
        this.h.h();
        this.k.clear();
        int i = 0;
        this.t = false;
        this.A = -9223372036854775807L;
        lh3 lh3Var = this.s;
        if (lh3Var != null) {
            lh3Var.flush();
        }
        this.u.O0();
        rh rhVar = this.o;
        if (rhVar != null) {
            return;
        }
        while (true) {
            if (i >= (rhVar == null ? 1 : this.l.d())) {
                return;
            }
            this.u.G();
            i++;
        }
    }

    @Override // k85
    public final void g(i85 i85Var) {
        this.h.h();
        this.u = i85Var;
        int i = 0;
        while (true) {
            if (i >= (this.o == null ? 1 : this.l.d())) {
                return;
            }
            i85Var.G();
            i++;
        }
    }

    public final boolean h(e85 e85Var, int i, int i2) {
        int i3;
        int i4;
        boolean z = (this.q == i && this.r == i2 && this.v != null) ? false : true;
        ArrayList arrayList = this.b;
        if (z) {
            this.q = i;
            this.r = i2;
            h4b b = a1e.b(arrayList, i, i2);
            if (!Objects.equals(this.v, b)) {
                this.v = b;
                this.i.execute(new hm4(this, b, (byte) 11));
            }
        }
        this.v.getClass();
        dyb dybVar = this.z;
        lh3 lh3Var = null;
        rh rhVar = this.o;
        if (dybVar != null) {
            i3 = dybVar.b;
            i4 = dybVar.c;
        } else {
            if (rhVar == null) {
                nif.q(this.B == null);
                lh3 lh3Var2 = this.s;
                if (lh3Var2 != null) {
                    lh3Var2.release();
                    this.s = null;
                }
                v0e.g("FinalShaderWrapper", "Output surface and size not set, dropping frame.");
                return false;
            }
            h4b h4bVar = this.v;
            i3 = h4bVar.a;
            i4 = h4bVar.b;
        }
        rp2 rp2Var = this.g;
        if (dybVar != null && this.B == null) {
            this.B = e85Var.h(this.d, dybVar.a, rp2Var.c, dybVar.e);
        }
        if (rhVar != null) {
            this.l.c(e85Var, i3, i4);
        }
        lh3 lh3Var3 = this.s;
        if (lh3Var3 == null || !(this.y || z || this.x)) {
            lh3Var = lh3Var3;
        } else {
            lh3Var3.release();
            this.s = null;
        }
        if (lh3Var == null) {
            dyb dybVar2 = this.z;
            int i5 = dybVar2 == null ? 0 : dybVar2.d;
            sz5 sz5Var = new sz5(4);
            sz5Var.d(arrayList);
            if (i5 != 0) {
                float f = i5 % 360.0f;
                if (f < 0.0f) {
                    f += 360.0f;
                }
                sz5Var.c(new naa(f));
            }
            sz5Var.c(x19.h(i3, i4));
            lh3 j = lh3.j(this.a, sz5Var.g(), this.c, rp2Var, 0);
            h4b b2 = a1e.b(j.i, this.q, this.r);
            dyb dybVar3 = this.z;
            if (dybVar3 != null) {
                nif.q(b2.a == dybVar3.b);
                nif.q(b2.b == dybVar3.c);
            }
            this.s = j;
            this.y = false;
            this.x = false;
        }
        return true;
    }

    public final void i(e85 e85Var, l85 l85Var, long j, long j2) {
        long j3;
        mp4 mp4Var;
        l85 l85Var2;
        mp4 mp4Var2;
        try {
        } catch (kyc e) {
            e = e;
        } catch (n85 e2) {
            e = e2;
        }
        if (j2 != -2) {
            try {
            } catch (kyc e3) {
                e = e3;
                mp4Var = this;
                this = l85Var;
                j3 = j;
                mp4Var.i.execute(new ei2(mp4Var, e, j3, (byte) 23));
                mp4Var2 = mp4Var;
                l85Var2 = this;
                mp4Var2.u.g0(l85Var2);
                return;
            } catch (n85 e4) {
                e = e4;
                mp4Var = this;
                this = l85Var;
                j3 = j;
                mp4Var.i.execute(new ei2(mp4Var, e, j3, (byte) 23));
                mp4Var2 = mp4Var;
                l85Var2 = this;
                mp4Var2.u.g0(l85Var2);
                return;
            }
            if (h(e85Var, l85Var.c, l85Var.d)) {
                long j4 = this.A;
                if (!(j4 != -9223372036854775807L) || j == j4) {
                    if (this.z != null) {
                        mp4 mp4Var3 = this;
                        j3 = j;
                        try {
                            mp4Var3.j(l85Var, j3, j2);
                            l85Var2 = l85Var;
                            mp4Var2 = mp4Var3;
                        } catch (kyc | n85 e5) {
                            e = e5;
                            this = l85Var;
                            mp4Var = mp4Var3;
                            mp4Var.i.execute(new ei2(mp4Var, e, j3, (byte) 23));
                            mp4Var2 = mp4Var;
                            l85Var2 = this;
                            mp4Var2.u.g0(l85Var2);
                            return;
                        }
                    } else {
                        mp4 mp4Var4 = this;
                        l85 l85Var3 = l85Var;
                        rh rhVar = mp4Var4.o;
                        mp4Var2 = mp4Var4;
                        l85Var2 = l85Var3;
                        if (rhVar != null) {
                            mp4Var4.k(l85Var3, j);
                            mp4Var2 = mp4Var4;
                            l85Var2 = l85Var3;
                        }
                    }
                    mp4Var2.u.g0(l85Var2);
                    return;
                }
            }
        }
        this.u.g0(l85Var);
        if (j2 == -2) {
            pp2 pp2Var = this.w;
            pp2Var.getClass();
            yq9 yq9Var = (yq9) pp2Var.e;
            if (yq9Var != null) {
                yq9Var.j(j);
            }
        }
    }

    public final void j(l85 l85Var, long j, long j2) {
        EGLSurface eGLSurface = this.B;
        eGLSurface.getClass();
        dyb dybVar = this.z;
        dybVar.getClass();
        lh3 lh3Var = this.s;
        lh3Var.getClass();
        int i = dybVar.b;
        int i2 = dybVar.c;
        EGLDisplay eGLDisplay = this.d;
        c0e.m(eGLDisplay, this.e, eGLSurface, i, i2);
        c0e.f();
        lh3Var.h(l85Var.a, j);
        if (j2 == -3) {
            nif.q(j != -9223372036854775807L);
            j2 = 1000 * j;
        }
        EGLExt.eglPresentationTimeANDROID(eGLDisplay, eGLSurface, j2);
        EGL14.eglSwapBuffers(eGLDisplay, eGLSurface);
        pp2 pp2Var = this.w;
        pp2Var.getClass();
        yq9 yq9Var = (yq9) pp2Var.e;
        if (yq9Var != null) {
            yq9Var.j(j);
        }
        nd3.c();
    }

    public final void k(l85 l85Var, long j) {
        l85 f = this.l.f();
        this.m.b(j);
        c0e.n(f.b, f.c, f.d);
        c0e.f();
        lh3 lh3Var = this.s;
        lh3Var.getClass();
        lh3Var.h(l85Var.a, j);
        this.n.b(c0e.j());
        rh rhVar = this.o;
        rhVar.getClass();
        uv7 uv7Var = (uv7) rhVar.c;
        int i = rhVar.b;
        nd3.c();
        mi3 mi3Var = uv7Var.o;
        mi3Var.getClass();
        rp2 rp2Var = uv7Var.b;
        synchronized (mi3Var) {
            nif.q(ovc.l(mi3Var.f, i));
            li3 li3Var = (li3) mi3Var.f.get(i);
            byte b = 1;
            nif.q(!li3Var.b);
            nif.p("HDR input is not supported.", !rp2.h(rp2Var));
            rp2 rp2Var2 = mi3Var.l;
            if (rp2Var2 == null) {
                mi3Var.l = rp2Var;
                rp2Var2 = rp2Var;
            }
            nif.p("Mixing different ColorInfos is not supported.", rp2Var2.equals(rp2Var));
            pac pacVar = new pac(f, j);
            mi3Var.k.getClass();
            li3Var.a.add(new ki3(this, pacVar, new pvf((byte) 29)));
            if (i == mi3Var.o) {
                mi3Var.d();
            } else {
                mi3Var.e(li3Var);
            }
            mi3Var.e.f(new ii3(mi3Var, b), true);
        }
    }

    @Override // k85
    public final void release() {
        this.h.h();
        lh3 lh3Var = this.s;
        if (lh3Var != null) {
            lh3Var.release();
            this.s = null;
        }
        try {
            try {
                this.l.b();
                c0e.l(this.d, this.B);
                c0e.d();
            } catch (n85 e) {
                throw new kyc(e);
            }
        } finally {
            this.B = null;
        }
    }
}
