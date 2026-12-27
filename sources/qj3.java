// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.EGLDisplay;
import android.os.Build;
import j$.util.Objects;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qj3 implements uie {
    public static final /* synthetic */ int z = 0;
    public final Context b;
    public final g95 c;
    public final boolean d;
    public final EGLDisplay e;
    public final q26 f;
    public final qie g;
    public final tie h;
    public final Executor i;
    public final boolean j;
    public final iq4 k;
    public final ew2 m;
    public final ew2 n;
    public pj3 o;
    public pj3 p;
    public boolean q;
    public final kq2 t;
    public final lr9 v;
    public volatile i05 w;
    public volatile boolean x;
    public volatile boolean y;
    public final ArrayList r = new ArrayList();
    public final Object s = new Object();
    public final ke3 u = ke3.b;
    public final ArrayList l = new ArrayList();

    static {
        y57.a("media3.effect");
    }

    public qj3(Context context, g95 g95Var, boolean z2, EGLDisplay eGLDisplay, q26 q26Var, qie qieVar, tie tieVar, Executor executor, iq4 iq4Var, boolean z3, kq2 kq2Var, lr9 lr9Var) {
        this.b = context;
        this.c = g95Var;
        this.d = z2;
        this.e = eGLDisplay;
        this.f = q26Var;
        this.g = qieVar;
        this.h = tieVar;
        this.i = executor;
        this.j = z3;
        this.t = kq2Var;
        this.v = lr9Var;
        this.k = iq4Var;
        ew2 ew2Var = new ew2();
        this.m = ew2Var;
        ew2Var.e();
        ew2 ew2Var2 = new ew2();
        this.n = ew2Var2;
        ew2Var2.e();
        iq2 iq2Var = new iq2((byte) 5, this, executor, tieVar, qieVar, lr9Var, false);
        iq4Var.h.h();
        iq4Var.w = iq2Var;
    }

    public static void a(g95 g95Var, up9 up9Var, iq4 iq4Var, qie qieVar, tie tieVar, Executor executor) {
        ArrayList arrayList = new ArrayList(up9Var);
        arrayList.add(iq4Var);
        int i = 0;
        while (i < arrayList.size() - 1) {
            m95 m95Var = (m95) arrayList.get(i);
            i++;
            m95 m95Var2 = (m95) arrayList.get(i);
            fa7 fa7Var = new fa7(g95Var, m95Var, m95Var2, qieVar);
            m95Var.f(fa7Var);
            m95Var.e(executor, new ij3(tieVar, (byte) 0));
            m95Var2.g(fa7Var);
        }
    }

    public static up9 d(Context context, up9 up9Var, kq2 kq2Var, iq4 iq4Var) {
        p06 p06Var = new p06(4);
        p06 p06Var2 = new p06(4);
        p06 p06Var3 = new p06(4);
        for (int i = 0; i < up9Var.d; i++) {
            q14 q14Var = (q14) up9Var.get(i);
            v2h.e("DefaultVideoFrameProcessor only supports GlEffects", q14Var instanceof f95);
            f95 f95Var = (f95) q14Var;
            if (f95Var instanceof vy6) {
                p06Var2.c((vy6) f95Var);
            } else {
                boolean h = kq2.h(kq2Var);
                up9 g = p06Var2.g();
                up9 g2 = p06Var3.g();
                if (!g.isEmpty() || !g2.isEmpty()) {
                    up9 up9Var2 = gi3.w;
                    p06Var.c(new gi3(gi3.k(context, R.raw.vertex_shader_transformation_es2, g2.isEmpty() ? R.raw.fragment_shader_copy_es2 : R.raw.fragment_shader_transformation_es2), r06.q(g), r06.q(g2), h));
                    p06Var2 = new p06(4);
                    p06Var3 = new p06(4);
                }
                p06Var.c(f95Var.f(context, h));
            }
        }
        up9 g3 = p06Var2.g();
        up9 g4 = p06Var3.g();
        iq4Var.h.h();
        ArrayList arrayList = iq4Var.b;
        arrayList.clear();
        arrayList.addAll(g3);
        ArrayList arrayList2 = iq4Var.c;
        arrayList2.clear();
        arrayList2.addAll(g4);
        iq4Var.x = true;
        return p06Var.g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0096, code lost:
    
        if (r10.r.equals(r11.c) == false) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(pj3 pj3Var, boolean z2) {
        ArrayList arrayList;
        kq2 kq2Var = pj3Var.b.L;
        kq2Var.getClass();
        kq2 kq2Var2 = this.t;
        int i = 0;
        boolean z3 = true;
        if (kq2.h(kq2Var)) {
            v2h.f(kq2Var.a == 6);
        }
        if (kq2.h(kq2Var) || kq2.h(kq2Var2)) {
            try {
                if (qkf.o() != 3) {
                    throw new lie("OpenGL ES 3.0 context support is required for HDR input or output.");
                }
            } catch (p95 e) {
                throw lie.a(e, -9223372036854775807L);
            }
        }
        v2h.f(kq2Var.f());
        v2h.f(kq2Var.c != 1);
        boolean f = kq2Var2.f();
        int i2 = kq2Var2.a;
        int i3 = kq2Var2.c;
        v2h.f(f);
        v2h.f(i3 != 1);
        if (kq2.h(kq2Var) != kq2.h(kq2Var2)) {
            if ((kq2Var.a != 6 || i2 == 6 || !kq2.h(kq2Var) || (i3 != 10 && i3 != 3)) && (!kq2Var.equals(kq2.i) || i2 != 6 || !kq2.h(kq2Var2))) {
                z3 = false;
            }
            v2h.f(z3);
        }
        this.n.d();
        if (!z2) {
            try {
            } finally {
                this.n.e();
            }
        }
        while (true) {
            int size = this.l.size();
            arrayList = this.l;
            if (i >= size) {
                break;
            }
            ((m95) arrayList.get(i)).release();
            i++;
        }
        arrayList.clear();
        p06 p06Var = new p06(4);
        p06Var.d(pj3Var.c);
        ke3 ke3Var = this.u;
        if (ke3Var != ke3.b) {
            p06Var.c(new je3(ke3Var, this.t));
        }
        this.l.addAll(d(this.b, p06Var.g(), this.t, this.k));
        p06 p06Var2 = new p06(4);
        lr9 lr9Var = this.v;
        q26 q26Var = this.f;
        if (lr9Var != null) {
            q26Var.i = lr9Var;
            p06Var2.c(lr9Var);
        } else {
            q26Var.i = (m95) hxg.b(this.l, this.k);
        }
        p06Var2.d(this.l);
        a(this.c, p06Var2.g(), this.k, this.g, this.h, this.i);
        this.r.clear();
        this.r.addAll(pj3Var.c);
        lr9 lr9Var2 = this.v;
        if (lr9Var2 != null) {
            lr9Var2.k();
        }
        this.f.d(pj3Var.a, new i05(pj3Var.b, pj3Var.d));
        this.m.e();
        synchronized (this.s) {
        }
        this.i.execute(new ag3(this, pj3Var));
        pj3 pj3Var2 = this.o;
        if (pj3Var2 == null || pj3Var.b.F != pj3Var2.b.F) {
            this.i.execute(new rz2(this, pj3Var, (byte) 29));
        }
        this.o = pj3Var;
    }

    public final void c() {
        pj3 pj3Var;
        this.g.h();
        synchronized (this.s) {
            pj3Var = this.p;
            if (pj3Var != null) {
                this.p = null;
            } else {
                pj3Var = null;
            }
        }
        if (pj3Var != null) {
            b(pj3Var, false);
        }
    }

    public final void e() {
        final byte b = 1;
        try {
            this.n.a();
            final byte b2 = 0;
            this.x = false;
            jv2 jv2Var = (jv2) this.f.j;
            if (jv2Var != null) {
                jv2Var.getClass();
                jv2Var.d();
                this.g.a();
                jv2Var.m();
                CountDownLatch countDownLatch = new CountDownLatch(1);
                lj3 lj3Var = new lj3(countDownLatch, (byte) 0);
                synchronized (jv2Var.b) {
                    jv2Var.c = lj3Var;
                }
                qie qieVar = this.g;
                final iq4 iq4Var = this.k;
                Objects.requireNonNull(iq4Var);
                qieVar.f(new pie() { // from class: mj3
                    @Override // pie
                    public final void run() {
                        byte b3 = b2;
                        iq4 iq4Var2 = iq4Var;
                        switch (b3) {
                            case 0:
                                iq4Var2.flush();
                                break;
                            default:
                                qi qiVar = iq4Var2.o;
                                fpd fpdVar = iq4Var2.l;
                                if (qiVar != null) {
                                    ArrayDeque arrayDeque = fpdVar.a;
                                    ArrayDeque arrayDeque2 = fpdVar.b;
                                    arrayDeque.addAll(arrayDeque2);
                                    arrayDeque2.clear();
                                    l25 l25Var = iq4Var2.m;
                                    int i = 0;
                                    l25Var.a = 0;
                                    l25Var.b = -1;
                                    l25Var.c = 0;
                                    l25 l25Var2 = iq4Var2.n;
                                    l25Var2.a = 0;
                                    l25Var2.b = -1;
                                    l25Var2.c = 0;
                                    while (true) {
                                        if (i >= (iq4Var2.o == null ? 1 : fpdVar.d())) {
                                            break;
                                        } else {
                                            iq4Var2.u.C();
                                            i++;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, true);
                countDownLatch.await();
                jv2Var.o(null);
                qie qieVar2 = this.g;
                final iq4 iq4Var2 = this.k;
                Objects.requireNonNull(iq4Var2);
                qieVar2.c(new pie() { // from class: mj3
                    @Override // pie
                    public final void run() {
                        byte b3 = b;
                        iq4 iq4Var22 = iq4Var2;
                        switch (b3) {
                            case 0:
                                iq4Var22.flush();
                                break;
                            default:
                                qi qiVar = iq4Var22.o;
                                fpd fpdVar = iq4Var22.l;
                                if (qiVar != null) {
                                    ArrayDeque arrayDeque = fpdVar.a;
                                    ArrayDeque arrayDeque2 = fpdVar.b;
                                    arrayDeque.addAll(arrayDeque2);
                                    arrayDeque2.clear();
                                    l25 l25Var = iq4Var22.m;
                                    int i = 0;
                                    l25Var.a = 0;
                                    l25Var.b = -1;
                                    l25Var.c = 0;
                                    l25 l25Var2 = iq4Var22.n;
                                    l25Var2.a = 0;
                                    l25Var2.b = -1;
                                    l25Var2.c = 0;
                                    while (true) {
                                        if (i >= (iq4Var22.o == null ? 1 : fpdVar.d())) {
                                            break;
                                        } else {
                                            iq4Var22.u.C();
                                            i++;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                this.g.c(new jj3(this, b));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.i.execute(new kj3(this, e, (byte) 1));
        }
    }

    public final boolean f(Bitmap bitmap, ay2 ay2Var) {
        boolean z2;
        v2h.q(!this.x);
        ew2 ew2Var = this.m;
        synchronized (ew2Var) {
            z2 = ew2Var.b;
        }
        boolean z3 = false;
        if (!z2 || this.y) {
            return false;
        }
        if (kq2.h(this.t)) {
            if (Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                z3 = true;
            }
            v2h.e("VideoFrameProcessor configured for HDR output, but either received SDR input, or is on an API level that doesn't support gainmaps. SDR to HDR tonemapping is not supported.", z3);
        }
        i05 i05Var = this.w;
        i05Var.getClass();
        jv2 jv2Var = (jv2) this.f.j;
        jv2Var.getClass();
        jv2Var.i(bitmap, i05Var, ay2Var);
        return true;
    }

    public final boolean g() {
        boolean z2;
        v2h.q(!this.x);
        v2h.l(this.w, "registerInputStream must be called before registering input frames");
        ew2 ew2Var = this.m;
        synchronized (ew2Var) {
            z2 = ew2Var.b;
        }
        if (!z2 || this.y) {
            return false;
        }
        jv2 jv2Var = (jv2) this.f.j;
        jv2Var.getClass();
        jv2Var.k(this.w);
        return true;
    }

    public final void h(int i, long j, bx4 bx4Var, List list) {
        bx4 bx4Var2;
        if (this.y) {
            return;
        }
        byte b = 1;
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            no6.j(String.valueOf(i));
            return;
        }
        int i2 = bx4Var.A;
        ie3.b();
        float f = bx4Var.I;
        if (f > 1.0f) {
            ax4 a = bx4Var.a();
            a.z = (int) (bx4Var.A * f);
            a.H = 1.0f;
            bx4Var2 = new bx4(a);
        } else if (f < 1.0f) {
            ax4 a2 = bx4Var.a();
            a2.A = (int) (bx4Var.B / f);
            a2.H = 1.0f;
            bx4Var2 = new bx4(a2);
        } else {
            bx4Var2 = bx4Var;
        }
        this.w = new i05(bx4Var2, j);
        try {
            this.m.a();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.i.execute(new kj3(this, e, (byte) 0));
        }
        synchronized (this.s) {
            pj3 pj3Var = new pj3(i, j, bx4Var, list);
            if (this.q) {
                this.p = pj3Var;
                this.m.d();
                jv2 jv2Var = (jv2) this.f.j;
                jv2Var.getClass();
                jv2Var.s();
            } else {
                this.q = true;
                this.m.d();
                this.g.f(new dh1(this, pj3Var, b), true);
            }
        }
    }

    public final void i() {
        this.y = true;
        try {
            this.g.e(new jj3(this, (byte) 2));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            pfa.r(e);
        }
    }

    public final void j(ryb rybVar) {
        iq4 iq4Var = this.k;
        iq4Var.getClass();
        try {
            iq4Var.h.c(new dh1(iq4Var, rybVar, (byte) 3));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            iq4Var.i.execute(new dn4(iq4Var, e, (byte) 9));
        }
    }

    public final void k() {
        ie3.c();
        v2h.q(!this.x);
        this.x = true;
        if (this.y) {
            return;
        }
        jv2 jv2Var = (jv2) this.f.j;
        jv2Var.getClass();
        jv2Var.s();
    }
}
