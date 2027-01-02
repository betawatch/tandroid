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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ce3 implements tmf {
    public static final /* synthetic */ int z = 0;
    public final Context b;
    public final q05 c;
    public final boolean d;
    public final EGLDisplay e;
    public final cd1 f;
    public final pmf g;
    public final smf h;
    public final Executor i;
    public final boolean j;
    public final ji4 k;
    public final fr2 m;
    public final fr2 n;
    public be3 o;
    public be3 p;
    public boolean q;
    public final nl2 t;
    public final ub9 v;
    public volatile as4 w;
    public volatile boolean x;
    public volatile boolean y;
    public final ArrayList r = new ArrayList();
    public final Object s = new Object();
    public final v83 u = v83.b;
    public final ArrayList l = new ArrayList();

    static {
        qu6.a("media3.effect");
    }

    public ce3(Context context, q05 q05Var, boolean z2, EGLDisplay eGLDisplay, cd1 cd1Var, pmf pmfVar, smf smfVar, Executor executor, ji4 ji4Var, boolean z3, nl2 nl2Var, ub9 ub9Var) {
        this.b = context;
        this.c = q05Var;
        this.d = z2;
        this.e = eGLDisplay;
        this.f = cd1Var;
        this.g = pmfVar;
        this.h = smfVar;
        this.i = executor;
        this.j = z3;
        this.t = nl2Var;
        this.v = ub9Var;
        this.k = ji4Var;
        fr2 fr2Var = new fr2();
        this.m = fr2Var;
        fr2Var.e();
        fr2 fr2Var2 = new fr2();
        this.n = fr2Var2;
        fr2Var2.e();
        ll2 ll2Var = new ll2((byte) 5, this, executor, smfVar, pmfVar, ub9Var, false);
        ji4Var.h.h();
        ji4Var.w = ll2Var;
    }

    public static void a(q05 q05Var, da9 da9Var, ji4 ji4Var, pmf pmfVar, smf smfVar, Executor executor) {
        ArrayList arrayList = new ArrayList(da9Var);
        arrayList.add(ji4Var);
        int i = 0;
        while (i < arrayList.size() - 1) {
            w05 w05Var = (w05) arrayList.get(i);
            i++;
            w05 w05Var2 = (w05) arrayList.get(i);
            yy6 yy6Var = new yy6(q05Var, w05Var, w05Var2, pmfVar);
            w05Var.f(yy6Var);
            w05Var.e(executor, new ud3(smfVar, (byte) 0));
            w05Var2.g(yy6Var);
        }
    }

    public static da9 d(Context context, da9 da9Var, nl2 nl2Var, ji4 ji4Var) {
        vp5 vp5Var = new vp5(4);
        vp5 vp5Var2 = new vp5(4);
        vp5 vp5Var3 = new vp5(4);
        for (int i = 0; i < da9Var.d; i++) {
            ov3 ov3Var = (ov3) da9Var.get(i);
            d7i.e("DefaultVideoFrameProcessor only supports GlEffects", ov3Var instanceof p05);
            p05 p05Var = (p05) ov3Var;
            if (p05Var instanceof rn6) {
                vp5Var2.c((rn6) p05Var);
            } else {
                boolean h = nl2.h(nl2Var);
                da9 g = vp5Var2.g();
                da9 g2 = vp5Var3.g();
                if (!g.isEmpty() || !g2.isEmpty()) {
                    da9 da9Var2 = sc3.w;
                    vp5Var.c(new sc3(sc3.k(context, R.raw.vertex_shader_transformation_es2, g2.isEmpty() ? R.raw.fragment_shader_copy_es2 : R.raw.fragment_shader_transformation_es2), xp5.q(g), xp5.q(g2), h));
                    vp5Var2 = new vp5(4);
                    vp5Var3 = new vp5(4);
                }
                vp5Var.c(p05Var.f(context, h));
            }
        }
        da9 g3 = vp5Var2.g();
        da9 g4 = vp5Var3.g();
        ji4Var.h.h();
        ArrayList arrayList = ji4Var.b;
        arrayList.clear();
        arrayList.addAll(g3);
        ArrayList arrayList2 = ji4Var.c;
        arrayList2.clear();
        arrayList2.addAll(g4);
        ji4Var.x = true;
        return vp5Var.g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0096, code lost:
    
        if (r10.r.equals(r11.c) == false) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(be3 be3Var, boolean z2) {
        ArrayList arrayList;
        nl2 nl2Var = be3Var.b.L;
        nl2Var.getClass();
        nl2 nl2Var2 = this.t;
        int i = 0;
        boolean z3 = true;
        if (nl2.h(nl2Var)) {
            d7i.f(nl2Var.a == 6);
        }
        if (nl2.h(nl2Var) || nl2.h(nl2Var2)) {
            try {
                if (kng.o() != 3) {
                    throw new kmf("OpenGL ES 3.0 context support is required for HDR input or output.");
                }
            } catch (z05 e) {
                throw kmf.a(e, -9223372036854775807L);
            }
        }
        d7i.f(nl2Var.f());
        d7i.f(nl2Var.c != 1);
        boolean f = nl2Var2.f();
        int i2 = nl2Var2.a;
        int i3 = nl2Var2.c;
        d7i.f(f);
        d7i.f(i3 != 1);
        if (nl2.h(nl2Var) != nl2.h(nl2Var2)) {
            if ((nl2Var.a != 6 || i2 == 6 || !nl2.h(nl2Var) || (i3 != 10 && i3 != 3)) && (!nl2Var.equals(nl2.i) || i2 != 6 || !nl2.h(nl2Var2))) {
                z3 = false;
            }
            d7i.f(z3);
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
            ((w05) arrayList.get(i)).release();
            i++;
        }
        arrayList.clear();
        vp5 vp5Var = new vp5(4);
        vp5Var.d(be3Var.c);
        v83 v83Var = this.u;
        if (v83Var != v83.b) {
            vp5Var.c(new u83(v83Var, this.t));
        }
        this.l.addAll(d(this.b, vp5Var.g(), this.t, this.k));
        vp5 vp5Var2 = new vp5(4);
        ub9 ub9Var = this.v;
        cd1 cd1Var = this.f;
        if (ub9Var != null) {
            cd1Var.i = ub9Var;
            vp5Var2.c(ub9Var);
        } else {
            cd1Var.i = (w05) p1i.b(this.l, this.k);
        }
        vp5Var2.d(this.l);
        a(this.c, vp5Var2.g(), this.k, this.g, this.h, this.i);
        this.r.clear();
        this.r.addAll(be3Var.c);
        ub9 ub9Var2 = this.v;
        if (ub9Var2 != null) {
            ub9Var2.k();
        }
        this.f.e(be3Var.a, new as4(be3Var.b, be3Var.d));
        this.m.e();
        synchronized (this.s) {
        }
        this.i.execute(new la3(this, be3Var));
        be3 be3Var2 = this.o;
        if (be3Var2 == null || be3Var.b.F != be3Var2.b.F) {
            this.i.execute(new mu2((Object) this, (Object) be3Var, (byte) 29));
        }
        this.o = be3Var;
    }

    public final void c() {
        be3 be3Var;
        this.g.h();
        synchronized (this.s) {
            be3Var = this.p;
            if (be3Var != null) {
                this.p = null;
            } else {
                be3Var = null;
            }
        }
        if (be3Var != null) {
            b(be3Var, false);
        }
    }

    public final void e() {
        final byte b = 1;
        try {
            this.n.a();
            final byte b2 = 0;
            this.x = false;
            kq2 kq2Var = (kq2) this.f.j;
            if (kq2Var != null) {
                kq2Var.getClass();
                kq2Var.d();
                this.g.a();
                kq2Var.n();
                CountDownLatch countDownLatch = new CountDownLatch(1);
                xd3 xd3Var = new xd3(countDownLatch, (byte) 0);
                synchronized (kq2Var.b) {
                    kq2Var.c = xd3Var;
                }
                pmf pmfVar = this.g;
                final ji4 ji4Var = this.k;
                Objects.requireNonNull(ji4Var);
                pmfVar.f(new omf() { // from class: yd3
                    @Override // omf
                    public final void run() {
                        byte b3 = b2;
                        ji4 ji4Var2 = ji4Var;
                        switch (b3) {
                            case 0:
                                ji4Var2.flush();
                                break;
                            default:
                                ri riVar = ji4Var2.o;
                                eue eueVar = ji4Var2.l;
                                if (riVar != null) {
                                    ArrayDeque arrayDeque = eueVar.a;
                                    ArrayDeque arrayDeque2 = eueVar.b;
                                    arrayDeque.addAll(arrayDeque2);
                                    arrayDeque2.clear();
                                    du4 du4Var = ji4Var2.m;
                                    int i = 0;
                                    du4Var.a = 0;
                                    du4Var.b = -1;
                                    du4Var.c = 0;
                                    du4 du4Var2 = ji4Var2.n;
                                    du4Var2.a = 0;
                                    du4Var2.b = -1;
                                    du4Var2.c = 0;
                                    while (true) {
                                        if (i >= (ji4Var2.o == null ? 1 : eueVar.d())) {
                                            break;
                                        } else {
                                            ji4Var2.u.j();
                                            i++;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, true);
                countDownLatch.await();
                kq2Var.p(null);
                pmf pmfVar2 = this.g;
                final ji4 ji4Var2 = this.k;
                Objects.requireNonNull(ji4Var2);
                pmfVar2.c(new omf() { // from class: yd3
                    @Override // omf
                    public final void run() {
                        byte b3 = b;
                        ji4 ji4Var22 = ji4Var2;
                        switch (b3) {
                            case 0:
                                ji4Var22.flush();
                                break;
                            default:
                                ri riVar = ji4Var22.o;
                                eue eueVar = ji4Var22.l;
                                if (riVar != null) {
                                    ArrayDeque arrayDeque = eueVar.a;
                                    ArrayDeque arrayDeque2 = eueVar.b;
                                    arrayDeque.addAll(arrayDeque2);
                                    arrayDeque2.clear();
                                    du4 du4Var = ji4Var22.m;
                                    int i = 0;
                                    du4Var.a = 0;
                                    du4Var.b = -1;
                                    du4Var.c = 0;
                                    du4 du4Var2 = ji4Var22.n;
                                    du4Var2.a = 0;
                                    du4Var2.b = -1;
                                    du4Var2.c = 0;
                                    while (true) {
                                        if (i >= (ji4Var22.o == null ? 1 : eueVar.d())) {
                                            break;
                                        } else {
                                            ji4Var22.u.j();
                                            i++;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                this.g.c(new vd3(this, b));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.i.execute(new wd3(this, e, (byte) 1));
        }
    }

    public final boolean f(Bitmap bitmap, ys2 ys2Var) {
        boolean z2;
        d7i.q(!this.x);
        fr2 fr2Var = this.m;
        synchronized (fr2Var) {
            z2 = fr2Var.b;
        }
        boolean z3 = false;
        if (!z2 || this.y) {
            return false;
        }
        if (nl2.h(this.t)) {
            if (Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                z3 = true;
            }
            d7i.e("VideoFrameProcessor configured for HDR output, but either received SDR input, or is on an API level that doesn't support gainmaps. SDR to HDR tonemapping is not supported.", z3);
        }
        as4 as4Var = this.w;
        as4Var.getClass();
        kq2 kq2Var = (kq2) this.f.j;
        kq2Var.getClass();
        kq2Var.i(bitmap, as4Var, ys2Var);
        return true;
    }

    public final boolean g() {
        boolean z2;
        d7i.q(!this.x);
        d7i.l(this.w, "registerInputStream must be called before registering input frames");
        fr2 fr2Var = this.m;
        synchronized (fr2Var) {
            z2 = fr2Var.b;
        }
        if (!z2 || this.y) {
            return false;
        }
        kq2 kq2Var = (kq2) this.f.j;
        kq2Var.getClass();
        kq2Var.l(this.w);
        return true;
    }

    public final void h(int i, long j, wo4 wo4Var, List list) {
        wo4 wo4Var2;
        if (this.y) {
            return;
        }
        byte b = 1;
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            ld6.l(String.valueOf(i));
            return;
        }
        int i2 = wo4Var.A;
        t83.b();
        float f = wo4Var.I;
        if (f > 1.0f) {
            vo4 a = wo4Var.a();
            a.z = (int) (wo4Var.A * f);
            a.H = 1.0f;
            wo4Var2 = new wo4(a);
        } else if (f < 1.0f) {
            vo4 a2 = wo4Var.a();
            a2.A = (int) (wo4Var.B / f);
            a2.H = 1.0f;
            wo4Var2 = new wo4(a2);
        } else {
            wo4Var2 = wo4Var;
        }
        this.w = new as4(wo4Var2, j);
        try {
            this.m.a();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.i.execute(new wd3(this, e, (byte) 0));
        }
        synchronized (this.s) {
            be3 be3Var = new be3(i, j, wo4Var, list);
            if (this.q) {
                this.p = be3Var;
                this.m.d();
                kq2 kq2Var = (kq2) this.f.j;
                kq2Var.getClass();
                kq2Var.t();
            } else {
                this.q = true;
                this.m.d();
                this.g.f(new bf1(this, be3Var, b), true);
            }
        }
    }

    public final void i() {
        this.y = true;
        try {
            this.g.e(new vd3(this, (byte) 2));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            d7a.q(e);
        }
    }

    public final void j(pdb pdbVar) {
        ji4 ji4Var = this.k;
        ji4Var.getClass();
        try {
            ji4Var.h.c(new bf1(ji4Var, pdbVar, (byte) 3));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            ji4Var.i.execute(new of4(ji4Var, e, (byte) 9));
        }
    }

    public final void k() {
        t83.c();
        d7i.q(!this.x);
        this.x = true;
        if (this.y) {
            return;
        }
        kq2 kq2Var = (kq2) this.f.j;
        kq2Var.getClass();
        kq2Var.t();
    }
}
