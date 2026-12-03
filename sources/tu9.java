// default package

import android.content.Context;
import android.graphics.Matrix;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class tu9 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public volatile boolean I;
    public long J;
    public long K;
    public long L;
    public long M;
    public long O;
    public long P;
    public int Q;
    public int R;
    public int S;
    public boolean T;
    public volatile pu9 U;
    public volatile nt9 V;
    public volatile File W;
    public u84 X;
    public final eu9 Y;
    public final Context a;
    public final z30 a0;
    public final qu5 b;
    public final File c;
    public final do4 d;
    public final qu9 e;
    public final p35 f;
    public final at9 l;
    public final et9 m;
    public final ru9 n;
    public final int o;
    public final ou9 p;
    public final boolean q;
    public final char r;
    public mu9 s;
    public mu9 t;
    public nu9 u;
    public ou9 v;
    public boolean x;
    public boolean y;
    public boolean z;
    public final Object g = new Object();
    public final Matrix h = new Matrix();
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new v30((byte) 7));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new v30((byte) 8));
    public int b0 = 1;
    public int c0 = 1;
    public float w = 1.0f;
    public long N = 1;
    public final a97 Z = new a97(this, 23);

    public tu9(ku9 ku9Var) {
        byte b = 1;
        this.Y = new eu9(this, b);
        yc9 yc9Var = new yc9((Object) this, (byte) 4);
        this.a0 = new z30(this, b);
        v();
        Context context = ku9Var.a;
        Context applicationContext = context.getApplicationContext();
        Context context2 = applicationContext == null ? context : applicationContext;
        this.a = context2;
        qu5 qu5Var = ku9Var.b;
        this.b = qu5Var;
        File file = ku9Var.c;
        this.c = file == null ? context2.getCacheDir() : file;
        this.s = ku9Var.d;
        ru9 ru9Var = ku9Var.e;
        this.n = ru9Var;
        int i = ku9Var.h;
        this.o = i;
        nu9 nu9Var = ku9Var.f;
        ou9 ou9Var = ku9Var.g;
        this.p = ou9Var;
        this.r = (char) 60000;
        boolean z = ku9Var.i;
        boolean z2 = ku9Var.j;
        this.q = z2;
        this.d = ku9Var.k;
        this.e = ku9Var.l;
        this.f = ku9Var.m;
        et9 et9Var = new et9();
        this.m = et9Var;
        StringBuilder sb = new StringBuilder("session created: device=");
        sb.append(Build.MANUFACTURER);
        sb.append(" ");
        sb.append(Build.MODEL);
        sb.append(", sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", output=");
        sb.append((int) ru9Var.a);
        sb.append("x");
        zt2.w(sb, ru9Var.a, ", bitrate=", i, ", cameraMode=");
        sb.append(nu9Var);
        sb.append(", fps=");
        sb.append((int) ou9Var.a);
        sb.append(", composition=");
        sb.append(z);
        sb.append(", appendOnlyOutput=");
        sb.append(z2);
        sb.append(", facing=");
        sb.append(this.s);
        sb.append(", maxDurationMs=60000");
        et9Var.b(sb.toString());
        this.l = new at9(context2, qu5Var, ru9Var, i, nu9Var, ou9Var, z, et9Var, yc9Var);
    }

    public static long f(long j) {
        return (System.nanoTime() - j) / 1000000;
    }

    public static void v() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        knb.g("RoundVideoSession must be used from the main thread");
    }

    public final boolean a() {
        v();
        int i = this.b0;
        if (i == 10 || i == 8) {
            return false;
        }
        this.m.b("cancel requested: state=".concat(ep9.A(this.b0)));
        b(3, true);
        e();
        t();
        x(10);
        if (!this.F && !this.l.W()) {
            i();
            return true;
        }
        this.F = true;
        this.D = true;
        return true;
    }

    public final boolean b(int i, boolean z) {
        synchronized (this.g) {
            pu9 pu9Var = this.U;
            if (pu9Var != null && pu9Var.e && !z) {
                return false;
            }
            this.I = true;
            if (pu9Var != null && !pu9Var.d) {
                pu9Var.d = true;
                this.m.b("output generation invalidated: id=" + pu9Var.a + ", reason=" + ep9.z(i) + ", availableSize=" + pu9Var.c);
                this.k.execute(new du9(this, pu9Var, i, (byte) 0));
            }
            return true;
        }
    }

    public final void c(boolean z) {
        synchronized (this.g) {
            g();
            File d = d("round_video_");
            long j = this.N;
            this.N = 1 + j;
            pu9 pu9Var = new pu9(j, d);
            this.U = pu9Var;
            this.V = new nt9(d, this.n.a, z, this.q, this.m, new md8((Object) this, (Object) pu9Var, (byte) 26));
            this.m.b("output generation started: id=" + j + ", includeAudio=" + z + ", file=" + d.getName());
            this.k.execute(new is9((Object) this, (Object) pu9Var, (Object) d, (byte) 2));
        }
    }

    public final File d(String str) {
        File file = this.c;
        if (file.exists()) {
            if (!file.isDirectory()) {
                jg.f(file, "Round-video output path is not a directory: ");
                return null;
            }
        } else if (!file.mkdirs() && !file.isDirectory()) {
            jg.f(file, "Cannot create round-video output directory: ");
            return null;
        }
        return File.createTempFile(str, ".mp4", file);
    }

    public final void e() {
        this.x = false;
        at9 at9Var = this.l;
        at9Var.T(0.0f);
        at9Var.S(false);
        w(false);
    }

    public final void g() {
        if (this.I) {
            yt3.e("Round-video operation was cancelled");
        }
    }

    public final void h(Exception exc) {
        int i = this.b0;
        if (i == 9 || i == 10) {
            return;
        }
        this.m.a("fatal error in state=".concat(ep9.A(this.b0)), exc);
        if (b(4, false)) {
            e();
            t();
            this.i.removeCallbacks(this.Y);
            pu9 pu9Var = this.U;
            if (pu9Var != null) {
                this.k.execute(new du9(this, pu9Var, exc));
            }
            x(9);
            m("error");
            r rVar = (r) this.d.b;
            rVar.x();
            ve4.g(exc, true);
            fqb fqbVar = rVar.U;
            if (fqbVar != null) {
                fqbVar.d(true);
            }
            rVar.U = null;
            if (rVar.b0) {
                rVar.b0 = false;
                rVar.Q = null;
            } else {
                MediaController.z().b0(false);
                if (rVar.i0) {
                    rVar.s(6);
                } else {
                    es7.f(rVar.h).k(es7.m2, Integer.valueOf(rVar.n));
                }
                rVar.w(false);
            }
            if (!this.F && !this.l.W()) {
                i();
            } else {
                this.F = true;
                this.D = true;
            }
        }
    }

    public final void i() {
        if (this.G) {
            return;
        }
        this.G = true;
        m("cancelled");
        eu9 eu9Var = new eu9(this, (byte) 0);
        ExecutorService executorService = this.j;
        executorService.execute(eu9Var);
        this.l.K();
        this.i.removeCallbacksAndMessages(null);
        executorService.shutdown();
        this.k.shutdown();
    }

    public final long j() {
        v();
        if (this.b0 != 3) {
            return this.J;
        }
        return Math.min(this.r, (SystemClock.elapsedRealtime() + this.J) - this.K);
    }

    public final void k(pu9 pu9Var, int i) {
        synchronized (this.g) {
            if (pu9Var.d || pu9Var.e) {
                return;
            }
            pu9Var.d = true;
            this.m.b("output generation invalidated: id=" + pu9Var.a + ", reason=" + ep9.z(i) + ", availableSize=" + pu9Var.c);
            this.k.execute(new du9(this, pu9Var, i, (byte) 1));
        }
    }

    public final boolean l() {
        long j = this.P;
        if (j <= 0) {
            j = this.J;
        }
        return j > ((long) this.r) || this.L > 0 || this.M + 10 < j;
    }

    public final void m(String str) {
        if (this.T) {
            return;
        }
        this.T = true;
        pu9 pu9Var = this.U;
        et9 et9Var = this.m;
        StringBuilder p = op8.p("session summary: terminal=", str, ", state=");
        p.append(ep9.A(this.b0));
        p.append(", durationMs=");
        p.append(j());
        p.append(", pauses=");
        p.append(this.Q);
        p.append(", resumes=");
        p.append(this.R);
        p.append(", cameraSwitches=");
        p.append(this.S);
        p.append(", facing=");
        p.append(this.t);
        p.append(", cameraMode=");
        p.append(this.u);
        p.append(", generation=");
        p.append(pu9Var == null ? 0L : pu9Var.a);
        p.append(", availableSize=");
        p.append(pu9Var != null ? pu9Var.c : 0L);
        et9Var.b(p.toString());
    }

    public final void n() {
        mu9 mu9Var = this.s;
        mu9 mu9Var2 = this.t;
        lu9 lu9Var = new lu9(mu9Var, mu9Var2, this.c0, this.w);
        r rVar = (r) this.d.b;
        rVar.T = lu9Var;
        if (mu9Var2 != null) {
            kod.i.b(mu9Var2);
        }
        rVar.z();
    }

    public final void o() {
        int i = this.b0;
        long j = this.J;
        long j2 = this.K;
        long j3 = this.r;
        boolean z = this.A;
        su9 su9Var = new su9(i, j, j2, j3, z, this.z, this.x);
        r rVar = (r) this.d.b;
        su9 su9Var2 = rVar.S;
        int i2 = rVar.h;
        int i3 = su9Var2 == null ? 0 : su9Var2.a;
        rVar.S = su9Var;
        if (i3 == 3 && i != 3) {
            rVar.t(true);
        }
        rVar.x0 = Math.max(rVar.x0, j);
        if (i == 3) {
            if (!rVar.F0) {
                rVar.F0 = true;
                es7.e().k(es7.j1, 512);
            }
            rVar.o();
            rVar.setRecordingUiFrameClockActive(true);
            rVar.B();
            if (!rVar.i0) {
                rVar.i0 = true;
                es7.f(i2).k(es7.l2, Integer.valueOf(rVar.n), Boolean.FALSE);
            } else if (rVar.j0) {
                rVar.j0 = false;
                es7.f(i2).k(es7.p2, new Object[0]);
            }
        } else {
            rVar.setRecordingUiFrameClockActive(false);
            rVar.x.setProgress(j / su9Var.d);
        }
        if (i == 8 || i == 9 || i == 10) {
            rVar.g();
            rVar.x();
        }
        if (i3 == 3 && i == 4) {
            rVar.s(2);
        }
        rVar.z();
        if (rVar.W != null && !rVar.a0) {
            pl.e3(new nu5(rVar, (byte) 1));
        }
        if (!z || rVar.getWindowVisibility() == 0) {
            return;
        }
        pl.e3(new nu5(rVar, (byte) 2));
    }

    public final void p() {
        u84 u84Var;
        v();
        if (this.b0 != 5 || (u84Var = this.X) == null) {
            return;
        }
        u84Var.V(false);
        z(false);
        this.X.k();
        this.d.getClass();
    }

    public final void q() {
        v();
        if (this.b0 != 3) {
            return;
        }
        this.J = j();
        this.Q++;
        this.m.b("pause requested: durationMs=" + this.J);
        e();
        this.i.removeCallbacks(this.Y);
        x(4);
        boolean W = this.l.W();
        this.F = W;
        if (W) {
            return;
        }
        h(new IllegalStateException("Unable to stop the camera segment"));
    }

    public final void r() {
        u84 u84Var;
        v();
        if (this.b0 != 5 || (u84Var = this.X) == null) {
            return;
        }
        long k = u84Var.k();
        long j = this.L;
        if (k < j || k >= this.M) {
            this.X.k1(j);
        }
        this.X.V(true);
        z(true);
    }

    public final void s() {
        v();
        int i = this.b0;
        if (i == 10) {
            if (this.G) {
                return;
            }
            i();
            return;
        }
        if (i == 7) {
            if (this.H) {
                return;
            }
            this.H = true;
            this.m.b("release deferred: output is still finishing");
            e();
            t();
            return;
        }
        if (i != 8) {
            a();
            return;
        }
        e();
        t();
        this.l.K();
        this.G = true;
        x(10);
        m("released");
        this.i.removeCallbacksAndMessages(null);
        this.j.shutdown();
        this.k.shutdown();
    }

    public final void t() {
        this.i.removeCallbacks(this.Z);
        this.A = false;
        u84 u84Var = this.X;
        if (u84Var == null) {
            return;
        }
        u84Var.p0(this.a0);
        u84 u84Var2 = this.X;
        u84Var2.y1();
        qu5 qu5Var = this.b;
        if (qu5Var != null && qu5Var == u84Var2.X) {
            u84Var2.y1();
            u84Var2.i1();
            u84Var2.q1(null);
            u84Var2.f1(0, 0);
        }
        this.X.g1();
        this.X = null;
    }

    public final void u(File file, int i, long j, long j2, boolean z, int i2) {
        long nanoTime = System.nanoTime();
        et9 et9Var = this.m;
        StringBuilder o = op8.o(j, "final range remux started: range=", "..");
        o.append(j2);
        o.append(", includeAudio=");
        o.append(z);
        o.append(", reason=");
        o.append(ep9.z(i2));
        et9Var.b(o.toString());
        g();
        k(this.U, i2);
        c(z);
        g();
        nt9 nt9Var = this.V;
        int i3 = i;
        short s = this.n.a;
        int i4 = this.o;
        if (i3 <= 0) {
            i3 = this.p.a;
        }
        cu9 a = r4f.a(file, nt9Var, j, j2, z, new bu9(s, i4, i3));
        this.V.g();
        long h = this.V.h();
        et9 et9Var2 = this.m;
        StringBuilder o2 = op8.o(h, "final range remux completed: durationMs=", ", requestedDurationMs=");
        o2.append(j2 - j);
        o2.append(", actualStartMs=");
        o2.append(a.a);
        o2.append(", mode=");
        o2.append(a.c);
        o2.append(", size=");
        o2.append(this.V.a.length());
        o2.append(", elapsedMs=");
        o2.append(f(nanoTime));
        et9Var2.b(o2.toString());
        g();
        this.k.execute(new iu9(this, this.U, this.V.a, h, z));
    }

    public final void w(boolean z) {
        if (this.y != z) {
            this.y = z;
            p35 p35Var = this.f;
            if (p35Var != null) {
                ((r) p35Var.b).setScreenFlashEnabled(z);
            }
        }
    }

    public final void x(int i) {
        int i2 = this.b0;
        this.b0 = i;
        this.m.b("state: " + ep9.A(i2) + " -> " + ep9.A(i) + ", durationMs=" + j());
        o();
    }

    public final void y(float f) {
        v();
        if (this.b0 != 3 || this.z) {
            return;
        }
        this.l.T(Math.max(0.0f, Math.min(1.0f, f)));
    }

    public final void z(boolean z) {
        if (this.A == z) {
            return;
        }
        this.A = z;
        Handler handler = this.i;
        a97 a97Var = this.Z;
        handler.removeCallbacks(a97Var);
        if (z) {
            handler.post(a97Var);
        }
        this.d.getClass();
        o();
    }
}
