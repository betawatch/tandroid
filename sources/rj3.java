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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rj3 implements jke {
    public static final /* synthetic */ int z = 0;
    public final Context b;
    public final h95 c;
    public final boolean d;
    public final EGLDisplay e;
    public final s26 f;
    public final fke g;
    public final ike h;
    public final Executor i;
    public final boolean j;
    public final jq4 k;
    public final fw2 m;
    public final fw2 n;
    public qj3 o;
    public qj3 p;
    public boolean q;
    public final lq2 t;
    public final ks9 v;
    public volatile j05 w;
    public volatile boolean x;
    public volatile boolean y;
    public final ArrayList r = new ArrayList();
    public final Object s = new Object();
    public final le3 u = le3.b;
    public final ArrayList l = new ArrayList();

    static {
        m67.a("media3.effect");
    }

    public rj3(Context context, h95 h95Var, boolean z2, EGLDisplay eGLDisplay, s26 s26Var, fke fkeVar, ike ikeVar, Executor executor, jq4 jq4Var, boolean z3, lq2 lq2Var, ks9 ks9Var) {
        this.b = context;
        this.c = h95Var;
        this.d = z2;
        this.e = eGLDisplay;
        this.f = s26Var;
        this.g = fkeVar;
        this.h = ikeVar;
        this.i = executor;
        this.j = z3;
        this.t = lq2Var;
        this.v = ks9Var;
        this.k = jq4Var;
        fw2 fw2Var = new fw2();
        this.m = fw2Var;
        fw2Var.e();
        fw2 fw2Var2 = new fw2();
        this.n = fw2Var2;
        fw2Var2.e();
        jq2 jq2Var = new jq2((byte) 5, this, executor, ikeVar, fkeVar, ks9Var, false);
        jq4Var.h.h();
        jq4Var.w = jq2Var;
    }

    public static void a(h95 h95Var, tq9 tq9Var, jq4 jq4Var, fke fkeVar, ike ikeVar, Executor executor) {
        ArrayList arrayList = new ArrayList(tq9Var);
        arrayList.add(jq4Var);
        int i = 0;
        while (i < arrayList.size() - 1) {
            n95 n95Var = (n95) arrayList.get(i);
            i++;
            n95 n95Var2 = (n95) arrayList.get(i);
            ta7 ta7Var = new ta7(h95Var, n95Var, n95Var2, fkeVar);
            n95Var.f(ta7Var);
            n95Var.e(executor, new jj3(ikeVar, (byte) 0));
            n95Var2.g(ta7Var);
        }
    }

    public static tq9 d(Context context, tq9 tq9Var, lq2 lq2Var, jq4 jq4Var) {
        r06 r06Var = new r06(4);
        r06 r06Var2 = new r06(4);
        r06 r06Var3 = new r06(4);
        for (int i = 0; i < tq9Var.d; i++) {
            r14 r14Var = (r14) tq9Var.get(i);
            i4h.e("DefaultVideoFrameProcessor only supports GlEffects", r14Var instanceof g95);
            g95 g95Var = (g95) r14Var;
            if (g95Var instanceof jz6) {
                r06Var2.c((jz6) g95Var);
            } else {
                boolean h = lq2.h(lq2Var);
                tq9 g = r06Var2.g();
                tq9 g2 = r06Var3.g();
                if (!g.isEmpty() || !g2.isEmpty()) {
                    tq9 tq9Var2 = hi3.w;
                    r06Var.c(new hi3(hi3.k(context, R.raw.vertex_shader_transformation_es2, g2.isEmpty() ? R.raw.fragment_shader_copy_es2 : R.raw.fragment_shader_transformation_es2), t06.q(g), t06.q(g2), h));
                    r06Var2 = new r06(4);
                    r06Var3 = new r06(4);
                }
                r06Var.c(g95Var.f(context, h));
            }
        }
        tq9 g3 = r06Var2.g();
        tq9 g4 = r06Var3.g();
        jq4Var.h.h();
        ArrayList arrayList = jq4Var.b;
        arrayList.clear();
        arrayList.addAll(g3);
        ArrayList arrayList2 = jq4Var.c;
        arrayList2.clear();
        arrayList2.addAll(g4);
        jq4Var.x = true;
        return r06Var.g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0096, code lost:
    
        if (r10.r.equals(r11.c) == false) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(qj3 qj3Var, boolean z2) {
        ArrayList arrayList;
        lq2 lq2Var = qj3Var.b.L;
        lq2Var.getClass();
        lq2 lq2Var2 = this.t;
        int i = 0;
        boolean z3 = true;
        if (lq2.h(lq2Var)) {
            i4h.f(lq2Var.a == 6);
        }
        if (lq2.h(lq2Var) || lq2.h(lq2Var2)) {
            try {
                if (ylf.o() != 3) {
                    throw new ake("OpenGL ES 3.0 context support is required for HDR input or output.");
                }
            } catch (q95 e) {
                throw ake.a(e, -9223372036854775807L);
            }
        }
        i4h.f(lq2Var.f());
        i4h.f(lq2Var.c != 1);
        boolean f = lq2Var2.f();
        int i2 = lq2Var2.a;
        int i3 = lq2Var2.c;
        i4h.f(f);
        i4h.f(i3 != 1);
        if (lq2.h(lq2Var) != lq2.h(lq2Var2)) {
            if ((lq2Var.a != 6 || i2 == 6 || !lq2.h(lq2Var) || (i3 != 10 && i3 != 3)) && (!lq2Var.equals(lq2.i) || i2 != 6 || !lq2.h(lq2Var2))) {
                z3 = false;
            }
            i4h.f(z3);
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
            ((n95) arrayList.get(i)).release();
            i++;
        }
        arrayList.clear();
        r06 r06Var = new r06(4);
        r06Var.d(qj3Var.c);
        le3 le3Var = this.u;
        if (le3Var != le3.b) {
            r06Var.c(new ke3(le3Var, this.t));
        }
        this.l.addAll(d(this.b, r06Var.g(), this.t, this.k));
        r06 r06Var2 = new r06(4);
        ks9 ks9Var = this.v;
        s26 s26Var = this.f;
        if (ks9Var != null) {
            s26Var.i = ks9Var;
            r06Var2.c(ks9Var);
        } else {
            s26Var.i = (n95) hyg.b(this.l, this.k);
        }
        r06Var2.d(this.l);
        a(this.c, r06Var2.g(), this.k, this.g, this.h, this.i);
        this.r.clear();
        this.r.addAll(qj3Var.c);
        ks9 ks9Var2 = this.v;
        if (ks9Var2 != null) {
            ks9Var2.k();
        }
        this.f.d(qj3Var.a, new j05(qj3Var.b, qj3Var.d));
        this.m.e();
        synchronized (this.s) {
        }
        this.i.execute(new bg3(this, qj3Var));
        qj3 qj3Var2 = this.o;
        if (qj3Var2 == null || qj3Var.b.F != qj3Var2.b.F) {
            this.i.execute(new sz2(this, qj3Var, (byte) 29));
        }
        this.o = qj3Var;
    }

    public final void c() {
        qj3 qj3Var;
        this.g.h();
        synchronized (this.s) {
            qj3Var = this.p;
            if (qj3Var != null) {
                this.p = null;
            } else {
                qj3Var = null;
            }
        }
        if (qj3Var != null) {
            b(qj3Var, false);
        }
    }

    public final void e() {
        final byte b = 1;
        try {
            this.n.a();
            final byte b2 = 0;
            this.x = false;
            kv2 kv2Var = (kv2) this.f.j;
            if (kv2Var != null) {
                kv2Var.getClass();
                kv2Var.d();
                this.g.a();
                kv2Var.m();
                CountDownLatch countDownLatch = new CountDownLatch(1);
                mj3 mj3Var = new mj3(countDownLatch, (byte) 0);
                synchronized (kv2Var.b) {
                    kv2Var.c = mj3Var;
                }
                fke fkeVar = this.g;
                final jq4 jq4Var = this.k;
                Objects.requireNonNull(jq4Var);
                fkeVar.f(new eke() { // from class: nj3
                    @Override // eke
                    public final void run() {
                        byte b3 = b2;
                        jq4 jq4Var2 = jq4Var;
                        switch (b3) {
                            case 0:
                                jq4Var2.flush();
                                break;
                            default:
                                qi qiVar = jq4Var2.o;
                                oqd oqdVar = jq4Var2.l;
                                if (qiVar != null) {
                                    ArrayDeque arrayDeque = oqdVar.a;
                                    ArrayDeque arrayDeque2 = oqdVar.b;
                                    arrayDeque.addAll(arrayDeque2);
                                    arrayDeque2.clear();
                                    m25 m25Var = jq4Var2.m;
                                    int i = 0;
                                    m25Var.a = 0;
                                    m25Var.b = -1;
                                    m25Var.c = 0;
                                    m25 m25Var2 = jq4Var2.n;
                                    m25Var2.a = 0;
                                    m25Var2.b = -1;
                                    m25Var2.c = 0;
                                    while (true) {
                                        if (i >= (jq4Var2.o == null ? 1 : oqdVar.d())) {
                                            break;
                                        } else {
                                            jq4Var2.u.C();
                                            i++;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, true);
                countDownLatch.await();
                kv2Var.o(null);
                fke fkeVar2 = this.g;
                final jq4 jq4Var2 = this.k;
                Objects.requireNonNull(jq4Var2);
                fkeVar2.c(new eke() { // from class: nj3
                    @Override // eke
                    public final void run() {
                        byte b3 = b;
                        jq4 jq4Var22 = jq4Var2;
                        switch (b3) {
                            case 0:
                                jq4Var22.flush();
                                break;
                            default:
                                qi qiVar = jq4Var22.o;
                                oqd oqdVar = jq4Var22.l;
                                if (qiVar != null) {
                                    ArrayDeque arrayDeque = oqdVar.a;
                                    ArrayDeque arrayDeque2 = oqdVar.b;
                                    arrayDeque.addAll(arrayDeque2);
                                    arrayDeque2.clear();
                                    m25 m25Var = jq4Var22.m;
                                    int i = 0;
                                    m25Var.a = 0;
                                    m25Var.b = -1;
                                    m25Var.c = 0;
                                    m25 m25Var2 = jq4Var22.n;
                                    m25Var2.a = 0;
                                    m25Var2.b = -1;
                                    m25Var2.c = 0;
                                    while (true) {
                                        if (i >= (jq4Var22.o == null ? 1 : oqdVar.d())) {
                                            break;
                                        } else {
                                            jq4Var22.u.C();
                                            i++;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                this.g.c(new kj3(this, b));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.i.execute(new lj3(this, e, (byte) 1));
        }
    }

    public final boolean f(Bitmap bitmap, by2 by2Var) {
        boolean z2;
        i4h.q(!this.x);
        fw2 fw2Var = this.m;
        synchronized (fw2Var) {
            z2 = fw2Var.b;
        }
        boolean z3 = false;
        if (!z2 || this.y) {
            return false;
        }
        if (lq2.h(this.t)) {
            if (Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                z3 = true;
            }
            i4h.e("VideoFrameProcessor configured for HDR output, but either received SDR input, or is on an API level that doesn't support gainmaps. SDR to HDR tonemapping is not supported.", z3);
        }
        j05 j05Var = this.w;
        j05Var.getClass();
        kv2 kv2Var = (kv2) this.f.j;
        kv2Var.getClass();
        kv2Var.i(bitmap, j05Var, by2Var);
        return true;
    }

    public final boolean g() {
        boolean z2;
        i4h.q(!this.x);
        i4h.l(this.w, "registerInputStream must be called before registering input frames");
        fw2 fw2Var = this.m;
        synchronized (fw2Var) {
            z2 = fw2Var.b;
        }
        if (!z2 || this.y) {
            return false;
        }
        kv2 kv2Var = (kv2) this.f.j;
        kv2Var.getClass();
        kv2Var.k(this.w);
        return true;
    }

    public final void h(int i, long j, cx4 cx4Var, List list) {
        cx4 cx4Var2;
        if (this.y) {
            return;
        }
        byte b = 1;
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            po6.j(String.valueOf(i));
            return;
        }
        int i2 = cx4Var.A;
        je3.b();
        float f = cx4Var.I;
        if (f > 1.0f) {
            bx4 a = cx4Var.a();
            a.z = (int) (cx4Var.A * f);
            a.H = 1.0f;
            cx4Var2 = new cx4(a);
        } else if (f < 1.0f) {
            bx4 a2 = cx4Var.a();
            a2.A = (int) (cx4Var.B / f);
            a2.H = 1.0f;
            cx4Var2 = new cx4(a2);
        } else {
            cx4Var2 = cx4Var;
        }
        this.w = new j05(cx4Var2, j);
        try {
            this.m.a();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.i.execute(new lj3(this, e, (byte) 0));
        }
        synchronized (this.s) {
            qj3 qj3Var = new qj3(i, j, cx4Var, list);
            if (this.q) {
                this.p = qj3Var;
                this.m.d();
                kv2 kv2Var = (kv2) this.f.j;
                kv2Var.getClass();
                kv2Var.s();
            } else {
                this.q = true;
                this.m.d();
                this.g.f(new eh1(this, qj3Var, b), true);
            }
        }
    }

    public final void i() {
        this.y = true;
        try {
            this.g.e(new kj3(this, (byte) 2));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            oga.r(e);
        }
    }

    public final void j(yzb yzbVar) {
        jq4 jq4Var = this.k;
        jq4Var.getClass();
        try {
            jq4Var.h.c(new eh1(jq4Var, yzbVar, (byte) 3));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            jq4Var.i.execute(new en4(jq4Var, e, (byte) 9));
        }
    }

    public final void k() {
        je3.c();
        i4h.q(!this.x);
        this.x = true;
        if (this.y) {
            return;
        }
        kv2 kv2Var = (kv2) this.f.j;
        kv2Var.getClass();
        kv2Var.s();
    }
}
