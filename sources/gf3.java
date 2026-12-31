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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gf3 implements tmf {
    public static final /* synthetic */ int z = 0;
    public final Context b;
    public final m25 c;
    public final boolean d;
    public final EGLDisplay e;
    public final id1 f;
    public final pmf g;
    public final smf h;
    public final Executor i;
    public final boolean j;
    public final dk4 k;
    public final bs2 m;
    public final bs2 n;
    public ff3 o;
    public ff3 p;
    public boolean q;
    public final jm2 t;
    public final nf9 v;
    public volatile ut4 w;
    public volatile boolean x;
    public volatile boolean y;
    public final ArrayList r = new ArrayList();
    public final Object s = new Object();
    public final aa3 u = aa3.b;
    public final ArrayList l = new ArrayList();

    static {
        xw6.a("media3.effect");
    }

    public gf3(Context context, m25 m25Var, boolean z2, EGLDisplay eGLDisplay, id1 id1Var, pmf pmfVar, smf smfVar, Executor executor, dk4 dk4Var, boolean z3, jm2 jm2Var, nf9 nf9Var) {
        this.b = context;
        this.c = m25Var;
        this.d = z2;
        this.e = eGLDisplay;
        this.f = id1Var;
        this.g = pmfVar;
        this.h = smfVar;
        this.i = executor;
        this.j = z3;
        this.t = jm2Var;
        this.v = nf9Var;
        this.k = dk4Var;
        bs2 bs2Var = new bs2();
        this.m = bs2Var;
        bs2Var.e();
        bs2 bs2Var2 = new bs2();
        this.n = bs2Var2;
        bs2Var2.e();
        hm2 hm2Var = new hm2((byte) 5, this, executor, smfVar, pmfVar, nf9Var, false);
        dk4Var.h.h();
        dk4Var.w = hm2Var;
    }

    public static void a(m25 m25Var, wd9 wd9Var, dk4 dk4Var, pmf pmfVar, smf smfVar, Executor executor) {
        ArrayList arrayList = new ArrayList(wd9Var);
        arrayList.add(dk4Var);
        int i = 0;
        while (i < arrayList.size() - 1) {
            s25 s25Var = (s25) arrayList.get(i);
            i++;
            s25 s25Var2 = (s25) arrayList.get(i);
            f17 f17Var = new f17(m25Var, s25Var, s25Var2, pmfVar);
            s25Var.f(f17Var);
            s25Var.e(executor, new ye3(smfVar, (byte) 0));
            s25Var2.g(f17Var);
        }
    }

    public static wd9 d(Context context, wd9 wd9Var, jm2 jm2Var, dk4 dk4Var) {
        tr5 tr5Var = new tr5(4);
        tr5 tr5Var2 = new tr5(4);
        tr5 tr5Var3 = new tr5(4);
        for (int i = 0; i < wd9Var.d; i++) {
            zw3 zw3Var = (zw3) wd9Var.get(i);
            a7i.e("DefaultVideoFrameProcessor only supports GlEffects", zw3Var instanceof l25);
            l25 l25Var = (l25) zw3Var;
            if (l25Var instanceof xp6) {
                tr5Var2.c((xp6) l25Var);
            } else {
                boolean h = jm2.h(jm2Var);
                wd9 g = tr5Var2.g();
                wd9 g2 = tr5Var3.g();
                if (!g.isEmpty() || !g2.isEmpty()) {
                    wd9 wd9Var2 = wd3.w;
                    tr5Var.c(new wd3(wd3.k(context, R.raw.vertex_shader_transformation_es2, g2.isEmpty() ? R.raw.fragment_shader_copy_es2 : R.raw.fragment_shader_transformation_es2), vr5.q(g), vr5.q(g2), h));
                    tr5Var2 = new tr5(4);
                    tr5Var3 = new tr5(4);
                }
                tr5Var.c(l25Var.f(context, h));
            }
        }
        wd9 g3 = tr5Var2.g();
        wd9 g4 = tr5Var3.g();
        dk4Var.h.h();
        ArrayList arrayList = dk4Var.b;
        arrayList.clear();
        arrayList.addAll(g3);
        ArrayList arrayList2 = dk4Var.c;
        arrayList2.clear();
        arrayList2.addAll(g4);
        dk4Var.x = true;
        return tr5Var.g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0096, code lost:
    
        if (r10.r.equals(r11.c) == false) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ff3 ff3Var, boolean z2) {
        ArrayList arrayList;
        jm2 jm2Var = ff3Var.b.L;
        jm2Var.getClass();
        jm2 jm2Var2 = this.t;
        int i = 0;
        boolean z3 = true;
        if (jm2.h(jm2Var)) {
            a7i.f(jm2Var.a == 6);
        }
        if (jm2.h(jm2Var) || jm2.h(jm2Var2)) {
            try {
                if (wng.o() != 3) {
                    throw new kmf("OpenGL ES 3.0 context support is required for HDR input or output.");
                }
            } catch (v25 e) {
                throw kmf.a(e, -9223372036854775807L);
            }
        }
        a7i.f(jm2Var.f());
        a7i.f(jm2Var.c != 1);
        boolean f = jm2Var2.f();
        int i2 = jm2Var2.a;
        int i3 = jm2Var2.c;
        a7i.f(f);
        a7i.f(i3 != 1);
        if (jm2.h(jm2Var) != jm2.h(jm2Var2)) {
            if ((jm2Var.a != 6 || i2 == 6 || !jm2.h(jm2Var) || (i3 != 10 && i3 != 3)) && (!jm2Var.equals(jm2.i) || i2 != 6 || !jm2.h(jm2Var2))) {
                z3 = false;
            }
            a7i.f(z3);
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
            ((s25) arrayList.get(i)).release();
            i++;
        }
        arrayList.clear();
        tr5 tr5Var = new tr5(4);
        tr5Var.d(ff3Var.c);
        aa3 aa3Var = this.u;
        if (aa3Var != aa3.b) {
            tr5Var.c(new z93(aa3Var, this.t));
        }
        this.l.addAll(d(this.b, tr5Var.g(), this.t, this.k));
        tr5 tr5Var2 = new tr5(4);
        nf9 nf9Var = this.v;
        id1 id1Var = this.f;
        if (nf9Var != null) {
            id1Var.i = nf9Var;
            tr5Var2.c(nf9Var);
        } else {
            id1Var.i = (s25) m1i.b(this.l, this.k);
        }
        tr5Var2.d(this.l);
        a(this.c, tr5Var2.g(), this.k, this.g, this.h, this.i);
        this.r.clear();
        this.r.addAll(ff3Var.c);
        nf9 nf9Var2 = this.v;
        if (nf9Var2 != null) {
            nf9Var2.k();
        }
        this.f.e(ff3Var.a, new ut4(ff3Var.b, ff3Var.d));
        this.m.e();
        synchronized (this.s) {
        }
        this.i.execute(new qb3(this, ff3Var));
        ff3 ff3Var2 = this.o;
        if (ff3Var2 == null || ff3Var.b.F != ff3Var2.b.F) {
            this.i.execute(new kv2(this, ff3Var, (byte) 29));
        }
        this.o = ff3Var;
    }

    public final void c() {
        ff3 ff3Var;
        this.g.h();
        synchronized (this.s) {
            ff3Var = this.p;
            if (ff3Var != null) {
                this.p = null;
            } else {
                ff3Var = null;
            }
        }
        if (ff3Var != null) {
            b(ff3Var, false);
        }
    }

    public final void e() {
        final byte b = 1;
        try {
            this.n.a();
            final byte b2 = 0;
            this.x = false;
            gr2 gr2Var = (gr2) this.f.j;
            if (gr2Var != null) {
                gr2Var.getClass();
                gr2Var.d();
                this.g.a();
                gr2Var.m();
                CountDownLatch countDownLatch = new CountDownLatch(1);
                bf3 bf3Var = new bf3(countDownLatch, (byte) 0);
                synchronized (gr2Var.b) {
                    gr2Var.c = bf3Var;
                }
                pmf pmfVar = this.g;
                final dk4 dk4Var = this.k;
                Objects.requireNonNull(dk4Var);
                pmfVar.f(new omf() { // from class: cf3
                    @Override // omf
                    public final void run() {
                        byte b3 = b2;
                        dk4 dk4Var2 = dk4Var;
                        switch (b3) {
                            case 0:
                                dk4Var2.flush();
                                break;
                            default:
                                qi qiVar = dk4Var2.o;
                                aue aueVar = dk4Var2.l;
                                if (qiVar != null) {
                                    ArrayDeque arrayDeque = aueVar.a;
                                    ArrayDeque arrayDeque2 = aueVar.b;
                                    arrayDeque.addAll(arrayDeque2);
                                    arrayDeque2.clear();
                                    xv4 xv4Var = dk4Var2.m;
                                    int i = 0;
                                    xv4Var.a = 0;
                                    xv4Var.b = -1;
                                    xv4Var.c = 0;
                                    xv4 xv4Var2 = dk4Var2.n;
                                    xv4Var2.a = 0;
                                    xv4Var2.b = -1;
                                    xv4Var2.c = 0;
                                    while (true) {
                                        if (i >= (dk4Var2.o == null ? 1 : aueVar.d())) {
                                            break;
                                        } else {
                                            dk4Var2.u.C();
                                            i++;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, true);
                countDownLatch.await();
                gr2Var.o(null);
                pmf pmfVar2 = this.g;
                final dk4 dk4Var2 = this.k;
                Objects.requireNonNull(dk4Var2);
                pmfVar2.c(new omf() { // from class: cf3
                    @Override // omf
                    public final void run() {
                        byte b3 = b;
                        dk4 dk4Var22 = dk4Var2;
                        switch (b3) {
                            case 0:
                                dk4Var22.flush();
                                break;
                            default:
                                qi qiVar = dk4Var22.o;
                                aue aueVar = dk4Var22.l;
                                if (qiVar != null) {
                                    ArrayDeque arrayDeque = aueVar.a;
                                    ArrayDeque arrayDeque2 = aueVar.b;
                                    arrayDeque.addAll(arrayDeque2);
                                    arrayDeque2.clear();
                                    xv4 xv4Var = dk4Var22.m;
                                    int i = 0;
                                    xv4Var.a = 0;
                                    xv4Var.b = -1;
                                    xv4Var.c = 0;
                                    xv4 xv4Var2 = dk4Var22.n;
                                    xv4Var2.a = 0;
                                    xv4Var2.b = -1;
                                    xv4Var2.c = 0;
                                    while (true) {
                                        if (i >= (dk4Var22.o == null ? 1 : aueVar.d())) {
                                            break;
                                        } else {
                                            dk4Var22.u.C();
                                            i++;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                this.g.c(new ze3(this, b));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.i.execute(new af3(this, e, (byte) 1));
        }
    }

    public final boolean f(Bitmap bitmap, vt2 vt2Var) {
        boolean z2;
        a7i.q(!this.x);
        bs2 bs2Var = this.m;
        synchronized (bs2Var) {
            z2 = bs2Var.b;
        }
        boolean z3 = false;
        if (!z2 || this.y) {
            return false;
        }
        if (jm2.h(this.t)) {
            if (Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                z3 = true;
            }
            a7i.e("VideoFrameProcessor configured for HDR output, but either received SDR input, or is on an API level that doesn't support gainmaps. SDR to HDR tonemapping is not supported.", z3);
        }
        ut4 ut4Var = this.w;
        ut4Var.getClass();
        gr2 gr2Var = (gr2) this.f.j;
        gr2Var.getClass();
        gr2Var.i(bitmap, ut4Var, vt2Var);
        return true;
    }

    public final boolean g() {
        boolean z2;
        a7i.q(!this.x);
        a7i.l(this.w, "registerInputStream must be called before registering input frames");
        bs2 bs2Var = this.m;
        synchronized (bs2Var) {
            z2 = bs2Var.b;
        }
        if (!z2 || this.y) {
            return false;
        }
        gr2 gr2Var = (gr2) this.f.j;
        gr2Var.getClass();
        gr2Var.k(this.w);
        return true;
    }

    public final void h(int i, long j, qq4 qq4Var, List list) {
        qq4 qq4Var2;
        if (this.y) {
            return;
        }
        byte b = 1;
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            qf6.j(String.valueOf(i));
            return;
        }
        int i2 = qq4Var.A;
        y93.b();
        float f = qq4Var.I;
        if (f > 1.0f) {
            pq4 a = qq4Var.a();
            a.z = (int) (qq4Var.A * f);
            a.H = 1.0f;
            qq4Var2 = new qq4(a);
        } else if (f < 1.0f) {
            pq4 a2 = qq4Var.a();
            a2.A = (int) (qq4Var.B / f);
            a2.H = 1.0f;
            qq4Var2 = new qq4(a2);
        } else {
            qq4Var2 = qq4Var;
        }
        this.w = new ut4(qq4Var2, j);
        try {
            this.m.a();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.i.execute(new af3(this, e, (byte) 0));
        }
        synchronized (this.s) {
            ff3 ff3Var = new ff3(i, j, qq4Var, list);
            if (this.q) {
                this.p = ff3Var;
                this.m.d();
                gr2 gr2Var = (gr2) this.f.j;
                gr2Var.getClass();
                gr2Var.s();
            } else {
                this.q = true;
                this.m.d();
                this.g.f(new hf1(this, ff3Var, b), true);
            }
        }
    }

    public final void i() {
        this.y = true;
        try {
            this.g.e(new ze3(this, (byte) 2));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            qba.p(e);
        }
    }

    public final void j(xib xibVar) {
        dk4 dk4Var = this.k;
        dk4Var.getClass();
        try {
            dk4Var.h.c(new hf1(dk4Var, xibVar, (byte) 3));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            dk4Var.i.execute(new hh4(dk4Var, e, (byte) 9));
        }
    }

    public final void k() {
        y93.c();
        a7i.q(!this.x);
        this.x = true;
        if (this.y) {
            return;
        }
        gr2 gr2Var = (gr2) this.f.j;
        gr2Var.getClass();
        gr2Var.s();
    }
}
