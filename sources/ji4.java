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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ji4 implements w05, y05 {
    public EGLSurface B;
    public final Context a;
    public final EGLDisplay d;
    public final EGLContext e;
    public final EGLSurface f;
    public final nl2 g;
    public final pmf h;
    public final Executor i;
    public final smf j;
    public final eue l;
    public final du4 m;
    public final du4 n;
    public final ri o;
    public final boolean p;
    public int q;
    public int r;
    public sc3 s;
    public boolean t;
    public bla v;
    public ll2 w;
    public boolean x;
    public boolean y;
    public pdb z;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public u05 u = new asi((byte) 20);
    public final ConcurrentLinkedQueue k = new ConcurrentLinkedQueue();
    public long A = -9223372036854775807L;

    public ji4(Context context, EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, nl2 nl2Var, pmf pmfVar, Executor executor, smf smfVar, ri riVar, int i, boolean z) {
        this.a = context;
        this.d = eGLDisplay;
        this.e = eGLContext;
        this.f = eGLSurface;
        this.g = nl2Var;
        this.h = pmfVar;
        this.i = executor;
        this.j = smfVar;
        this.o = riVar;
        this.p = z;
        this.l = new eue(i, nl2.h(nl2Var));
        this.m = new du4(i);
        this.n = new du4(i);
    }

    @Override // y05
    public final void a(long j) {
        this.h.f(new od3(this, j, (byte) 2), true);
    }

    @Override // w05
    public final void b() {
        this.h.h();
        if (!this.k.isEmpty()) {
            d7i.q(!this.p);
            this.t = true;
        } else {
            ll2 ll2Var = this.w;
            ll2Var.getClass();
            ll2Var.C();
            this.t = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w05
    public final void c(q05 q05Var, x05 x05Var, final long j) {
        this.h.h();
        long j2 = this.A;
        Object[] objArr = 0;
        Executor executor = this.i;
        if (j2 == -9223372036854775807L) {
            final Object[] objArr2 = objArr == true ? 1 : 0;
            executor.execute(new Runnable(this) { // from class: ii4
                public final /* synthetic */ ji4 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b = objArr2;
                    long j3 = j;
                    ji4 ji4Var = this.b;
                    switch (b) {
                        case 0:
                            ji4Var.j.i(j3, false);
                            break;
                        default:
                            ji4Var.j.i(j3, true);
                            break;
                    }
                }
            });
        }
        final byte b = 1;
        if (this.o != null) {
            d7i.q(this.l.d() > 0);
            i(q05Var, x05Var, j, j * 1000);
            return;
        }
        if (this.p) {
            i(q05Var, x05Var, j, j * 1000);
        } else {
            yye yyeVar = new yye(x05Var, j);
            ConcurrentLinkedQueue concurrentLinkedQueue = this.k;
            concurrentLinkedQueue.add(yyeVar);
            long j3 = this.A;
            if (j3 != -9223372036854775807L) {
                if (j == j3) {
                    this.A = -9223372036854775807L;
                    executor.execute(new Runnable(this) { // from class: ii4
                        public final /* synthetic */ ji4 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            long j32 = j;
                            ji4 ji4Var = this.b;
                            switch (b2) {
                                case 0:
                                    ji4Var.j.i(j32, false);
                                    break;
                                default:
                                    ji4Var.j.i(j32, true);
                                    break;
                            }
                        }
                    });
                    i(q05Var, x05Var, j, System.nanoTime());
                    concurrentLinkedQueue.clear();
                } else {
                    this.u.y(x05Var);
                }
            }
        }
        this.u.j();
    }

    @Override // w05
    public final void d(x05 x05Var) {
        throw new UnsupportedOperationException();
    }

    @Override // w05
    public final void e(Executor executor, ud3 ud3Var) {
        throw new UnsupportedOperationException();
    }

    @Override // w05
    public final void f(yy6 yy6Var) {
        throw new UnsupportedOperationException();
    }

    @Override // w05
    public final void flush() {
        this.h.h();
        this.k.clear();
        int i = 0;
        this.t = false;
        this.A = -9223372036854775807L;
        sc3 sc3Var = this.s;
        if (sc3Var != null) {
            sc3Var.flush();
        }
        this.u.N();
        ri riVar = this.o;
        if (riVar != null) {
            return;
        }
        while (true) {
            if (i >= (riVar == null ? 1 : this.l.d())) {
                return;
            }
            this.u.j();
            i++;
        }
    }

    @Override // w05
    public final void g(u05 u05Var) {
        this.h.h();
        this.u = u05Var;
        int i = 0;
        while (true) {
            if (i >= (this.o == null ? 1 : this.l.d())) {
                return;
            }
            u05Var.j();
            i++;
        }
    }

    public final boolean h(q05 q05Var, int i, int i2) {
        int i3;
        int i4;
        boolean z = (this.q == i && this.r == i2 && this.v != null) ? false : true;
        ArrayList arrayList = this.b;
        if (z) {
            this.q = i;
            this.r = i2;
            bla b = jog.b(arrayList, i, i2);
            if (!Objects.equals(this.v, b)) {
                this.v = b;
                this.i.execute(new of4(this, b, (byte) 12));
            }
        }
        this.v.getClass();
        pdb pdbVar = this.z;
        sc3 sc3Var = null;
        ri riVar = this.o;
        if (pdbVar != null) {
            i3 = pdbVar.b;
            i4 = pdbVar.c;
        } else {
            if (riVar == null) {
                d7i.q(this.B == null);
                sc3 sc3Var2 = this.s;
                if (sc3Var2 != null) {
                    sc3Var2.release();
                    this.s = null;
                }
                dog.g("FinalShaderWrapper", "Output surface and size not set, dropping frame.");
                return false;
            }
            bla blaVar = this.v;
            i3 = blaVar.a;
            i4 = blaVar.b;
        }
        nl2 nl2Var = this.g;
        if (pdbVar != null && this.B == null) {
            this.B = q05Var.n(this.d, pdbVar.a, nl2Var.c, pdbVar.e);
        }
        if (riVar != null) {
            this.l.c(q05Var, i3, i4);
        }
        sc3 sc3Var3 = this.s;
        if (sc3Var3 == null || !(this.y || z || this.x)) {
            sc3Var = sc3Var3;
        } else {
            sc3Var3.release();
            this.s = null;
        }
        if (sc3Var == null) {
            pdb pdbVar2 = this.z;
            int i5 = pdbVar2 == null ? 0 : pdbVar2.d;
            vp5 vp5Var = new vp5(4);
            vp5Var.d(arrayList);
            if (i5 != 0) {
                float f = i5 % 360.0f;
                if (f < 0.0f) {
                    f += 360.0f;
                }
                vp5Var.c(new st9(f));
            }
            vp5Var.c(ko8.h(i3, i4));
            sc3 j = sc3.j(this.a, vp5Var.g(), this.c, nl2Var, 0);
            bla b2 = jog.b(j.i, this.q, this.r);
            pdb pdbVar3 = this.z;
            if (pdbVar3 != null) {
                d7i.q(b2.a == pdbVar3.b);
                d7i.q(b2.b == pdbVar3.c);
            }
            this.s = j;
            this.y = false;
            this.x = false;
        }
        return true;
    }

    public final void i(q05 q05Var, x05 x05Var, long j, long j2) {
        long j3;
        ji4 ji4Var;
        x05 x05Var2;
        ji4 ji4Var2;
        try {
        } catch (kmf e) {
            e = e;
        } catch (z05 e2) {
            e = e2;
        }
        if (j2 != -2) {
            try {
            } catch (kmf e3) {
                e = e3;
                ji4Var = this;
                this = x05Var;
                j3 = j;
                ji4Var.i.execute(new ge2(ji4Var, e, j3, (byte) 23));
                ji4Var2 = ji4Var;
                x05Var2 = this;
                ji4Var2.u.y(x05Var2);
                return;
            } catch (z05 e4) {
                e = e4;
                ji4Var = this;
                this = x05Var;
                j3 = j;
                ji4Var.i.execute(new ge2(ji4Var, e, j3, (byte) 23));
                ji4Var2 = ji4Var;
                x05Var2 = this;
                ji4Var2.u.y(x05Var2);
                return;
            }
            if (h(q05Var, x05Var.c, x05Var.d)) {
                long j4 = this.A;
                if (!(j4 != -9223372036854775807L) || j == j4) {
                    if (this.z != null) {
                        ji4 ji4Var3 = this;
                        j3 = j;
                        try {
                            ji4Var3.j(x05Var, j3, j2);
                            x05Var2 = x05Var;
                            ji4Var2 = ji4Var3;
                        } catch (kmf | z05 e5) {
                            e = e5;
                            this = x05Var;
                            ji4Var = ji4Var3;
                            ji4Var.i.execute(new ge2(ji4Var, e, j3, (byte) 23));
                            ji4Var2 = ji4Var;
                            x05Var2 = this;
                            ji4Var2.u.y(x05Var2);
                            return;
                        }
                    } else {
                        ji4 ji4Var4 = this;
                        x05 x05Var3 = x05Var;
                        ri riVar = ji4Var4.o;
                        ji4Var2 = ji4Var4;
                        x05Var2 = x05Var3;
                        if (riVar != null) {
                            ji4Var4.k(x05Var3, j);
                            ji4Var2 = ji4Var4;
                            x05Var2 = x05Var3;
                        }
                    }
                    ji4Var2.u.y(x05Var2);
                    return;
                }
            }
        }
        this.u.y(x05Var);
        if (j2 == -2) {
            ll2 ll2Var = this.w;
            ll2Var.getClass();
            ub9 ub9Var = (ub9) ll2Var.e;
            if (ub9Var != null) {
                ub9Var.j(j);
            }
        }
    }

    public final void j(x05 x05Var, long j, long j2) {
        EGLSurface eGLSurface = this.B;
        eGLSurface.getClass();
        pdb pdbVar = this.z;
        pdbVar.getClass();
        sc3 sc3Var = this.s;
        sc3Var.getClass();
        int i = pdbVar.b;
        int i2 = pdbVar.c;
        EGLDisplay eGLDisplay = this.d;
        kng.m(eGLDisplay, this.e, eGLSurface, i, i2);
        kng.f();
        sc3Var.h(x05Var.a, j);
        if (j2 == -3) {
            d7i.q(j != -9223372036854775807L);
            j2 = 1000 * j;
        }
        EGLExt.eglPresentationTimeANDROID(eGLDisplay, eGLSurface, j2);
        EGL14.eglSwapBuffers(eGLDisplay, eGLSurface);
        ll2 ll2Var = this.w;
        ll2Var.getClass();
        ub9 ub9Var = (ub9) ll2Var.e;
        if (ub9Var != null) {
            ub9Var.j(j);
        }
        t83.c();
    }

    public final void k(x05 x05Var, long j) {
        x05 f = this.l.f();
        this.m.b(j);
        kng.n(f.b, f.c, f.d);
        kng.f();
        sc3 sc3Var = this.s;
        sc3Var.getClass();
        sc3Var.h(x05Var.a, j);
        this.n.b(kng.j());
        ri riVar = this.o;
        riVar.getClass();
        ik7 ik7Var = (ik7) riVar.c;
        int i = riVar.b;
        t83.c();
        td3 td3Var = ik7Var.o;
        td3Var.getClass();
        nl2 nl2Var = ik7Var.b;
        synchronized (td3Var) {
            d7i.q(ojf.l(td3Var.f, i));
            sd3 sd3Var = (sd3) td3Var.f.get(i);
            byte b = 1;
            d7i.q(!sd3Var.b);
            d7i.p("HDR input is not supported.", !nl2.h(nl2Var));
            nl2 nl2Var2 = td3Var.l;
            if (nl2Var2 == null) {
                td3Var.l = nl2Var;
                nl2Var2 = nl2Var;
            }
            d7i.p("Mixing different ColorInfos is not supported.", nl2Var2.equals(nl2Var));
            yye yyeVar = new yye(f, j);
            td3Var.k.getClass();
            sd3Var.a.add(new rd3(this, yyeVar, new ulf()));
            if (i == td3Var.o) {
                td3Var.d();
            } else {
                td3Var.e(sd3Var);
            }
            td3Var.e.f(new pd3(td3Var, b), true);
        }
    }

    @Override // w05
    public final void release() {
        this.h.h();
        sc3 sc3Var = this.s;
        if (sc3Var != null) {
            sc3Var.release();
            this.s = null;
        }
        try {
            try {
                this.l.b();
                kng.l(this.d, this.B);
                kng.d();
            } catch (z05 e) {
                throw new kmf(e);
            }
        } finally {
            this.B = null;
        }
    }
}
