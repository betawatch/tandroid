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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class du9 {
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
    public volatile zt9 U;
    public volatile xs9 V;
    public volatile File W;
    public y74 X;
    public final ot9 Y;
    public final Context a;
    public final l30 a0;
    public final ut5 b;
    public final File c;
    public final th4 d;
    public final au9 e;
    public final t25 f;
    public final ks9 l;
    public final os9 m;
    public final bu9 n;
    public final int o;
    public final yt9 p;
    public final boolean q;
    public final char r;
    public wt9 s;
    public wt9 t;
    public xt9 u;
    public yt9 v;
    public boolean x;
    public boolean y;
    public boolean z;
    public final Object g = new Object();
    public final Matrix h = new Matrix();
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new h30((byte) 7));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new h30((byte) 8));
    public int b0 = 1;
    public int c0 = 1;
    public float w = 1.0f;
    public long N = 1;
    public final f87 Z = new f87(this, 23);

    public du9(ut9 ut9Var) {
        byte b = 1;
        this.Y = new ot9(this, b);
        xm8 xm8Var = new xm8((Object) this, (byte) 11);
        this.a0 = new l30(this, b);
        v();
        Context context = ut9Var.a;
        Context applicationContext = context.getApplicationContext();
        Context context2 = applicationContext == null ? context : applicationContext;
        this.a = context2;
        ut5 ut5Var = ut9Var.b;
        this.b = ut5Var;
        File file = ut9Var.c;
        this.c = file == null ? context2.getCacheDir() : file;
        this.s = ut9Var.d;
        bu9 bu9Var = ut9Var.e;
        this.n = bu9Var;
        int i = ut9Var.h;
        this.o = i;
        xt9 xt9Var = ut9Var.f;
        yt9 yt9Var = ut9Var.g;
        this.p = yt9Var;
        this.r = (char) 60000;
        boolean z = ut9Var.i;
        boolean z2 = ut9Var.j;
        this.q = z2;
        this.d = ut9Var.k;
        this.e = ut9Var.l;
        this.f = ut9Var.m;
        os9 os9Var = new os9();
        this.m = os9Var;
        StringBuilder sb = new StringBuilder("session created: device=");
        sb.append(Build.MANUFACTURER);
        sb.append(" ");
        sb.append(Build.MODEL);
        sb.append(", sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", output=");
        sb.append((int) bu9Var.a);
        sb.append("x");
        et2.v(sb, bu9Var.a, ", bitrate=", i, ", cameraMode=");
        sb.append(xt9Var);
        sb.append(", fps=");
        sb.append((int) yt9Var.a);
        sb.append(", composition=");
        sb.append(z);
        sb.append(", appendOnlyOutput=");
        sb.append(z2);
        sb.append(", facing=");
        sb.append(this.s);
        sb.append(", maxDurationMs=60000");
        os9Var.b(sb.toString());
        this.l = new ks9(context2, ut5Var, bu9Var, i, xt9Var, yt9Var, z, os9Var, xm8Var);
    }

    public static long f(long j) {
        return (System.nanoTime() - j) / 1000000;
    }

    public static void v() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        rmb.g("RoundVideoSession must be used from the main thread");
    }

    public final boolean a() {
        v();
        int i = this.b0;
        if (i == 10 || i == 8) {
            return false;
        }
        this.m.b("cancel requested: state=".concat(nm9.A(this.b0)));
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
            zt9 zt9Var = this.U;
            if (zt9Var != null && zt9Var.e && !z) {
                return false;
            }
            this.I = true;
            if (zt9Var != null && !zt9Var.d) {
                zt9Var.d = true;
                this.m.b("output generation invalidated: id=" + zt9Var.a + ", reason=" + nm9.z(i) + ", availableSize=" + zt9Var.c);
                this.k.execute(new nt9(this, zt9Var, i, (byte) 0));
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
            zt9 zt9Var = new zt9(j, d);
            this.U = zt9Var;
            this.V = new xs9(d, this.n.a, z, this.q, this.m, new wc8((Object) this, (Object) zt9Var, (byte) 26));
            this.m.b("output generation started: id=" + j + ", includeAudio=" + z + ", file=" + d.getName());
            this.k.execute(new sr9((Object) this, (Object) zt9Var, (Object) d, (byte) 2));
        }
    }

    public final File d(String str) {
        File file = this.c;
        if (file.exists()) {
            if (!file.isDirectory()) {
                ag.f(file, "Round-video output path is not a directory: ");
                return null;
            }
        } else if (!file.mkdirs() && !file.isDirectory()) {
            ag.f(file, "Cannot create round-video output directory: ");
            return null;
        }
        return File.createTempFile(str, ".mp4", file);
    }

    public final void e() {
        this.x = false;
        ks9 ks9Var = this.l;
        ks9Var.T(0.0f);
        ks9Var.S(false);
        w(false);
    }

    public final void g() {
        if (this.I) {
            dt3.e("Round-video operation was cancelled");
        }
    }

    public final void h(Exception exc) {
        int i = this.b0;
        if (i == 9 || i == 10) {
            return;
        }
        this.m.a("fatal error in state=".concat(nm9.A(this.b0)), exc);
        if (b(4, false)) {
            e();
            t();
            this.i.removeCallbacks(this.Y);
            zt9 zt9Var = this.U;
            if (zt9Var != null) {
                this.k.execute(new nt9(this, zt9Var, exc));
            }
            x(9);
            m("error");
            r rVar = (r) this.d.b;
            rVar.x();
            zd4.g(exc, true);
            mpb mpbVar = rVar.U;
            if (mpbVar != null) {
                mpbVar.d(true);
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
                    or7.f(rVar.h).k(or7.m2, Integer.valueOf(rVar.n));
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
        ot9 ot9Var = new ot9(this, (byte) 0);
        ExecutorService executorService = this.j;
        executorService.execute(ot9Var);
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

    public final void k(zt9 zt9Var, int i) {
        synchronized (this.g) {
            if (zt9Var.d || zt9Var.e) {
                return;
            }
            zt9Var.d = true;
            this.m.b("output generation invalidated: id=" + zt9Var.a + ", reason=" + nm9.z(i) + ", availableSize=" + zt9Var.c);
            this.k.execute(new nt9(this, zt9Var, i, (byte) 1));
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
        zt9 zt9Var = this.U;
        os9 os9Var = this.m;
        StringBuilder p = zo8.p("session summary: terminal=", str, ", state=");
        p.append(nm9.A(this.b0));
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
        p.append(zt9Var == null ? 0L : zt9Var.a);
        p.append(", availableSize=");
        p.append(zt9Var != null ? zt9Var.c : 0L);
        os9Var.b(p.toString());
    }

    public final void n() {
        wt9 wt9Var = this.s;
        wt9 wt9Var2 = this.t;
        vt9 vt9Var = new vt9(wt9Var, wt9Var2, this.c0, this.w);
        r rVar = (r) this.d.b;
        rVar.T = vt9Var;
        if (wt9Var2 != null) {
            lnd.i.b(wt9Var2);
        }
        rVar.z();
    }

    public final void o() {
        int i = this.b0;
        long j = this.J;
        long j2 = this.K;
        long j3 = this.r;
        boolean z = this.A;
        cu9 cu9Var = new cu9(i, j, j2, j3, z, this.z, this.x);
        r rVar = (r) this.d.b;
        cu9 cu9Var2 = rVar.S;
        int i2 = rVar.h;
        int i3 = cu9Var2 == null ? 0 : cu9Var2.a;
        rVar.S = cu9Var;
        if (i3 == 3 && i != 3) {
            rVar.t(true);
        }
        rVar.x0 = Math.max(rVar.x0, j);
        if (i == 3) {
            if (!rVar.F0) {
                rVar.F0 = true;
                or7.e().k(or7.j1, 512);
            }
            rVar.o();
            rVar.setRecordingUiFrameClockActive(true);
            rVar.B();
            if (!rVar.i0) {
                rVar.i0 = true;
                or7.f(i2).k(or7.l2, Integer.valueOf(rVar.n), Boolean.FALSE);
            } else if (rVar.j0) {
                rVar.j0 = false;
                or7.f(i2).k(or7.p2, new Object[0]);
            }
        } else {
            rVar.setRecordingUiFrameClockActive(false);
            rVar.x.setProgress(j / cu9Var.d);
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
            gl.d3(new rt5(rVar, (byte) 1));
        }
        if (!z || rVar.getWindowVisibility() == 0) {
            return;
        }
        gl.d3(new rt5(rVar, (byte) 2));
    }

    public final void p() {
        y74 y74Var;
        v();
        if (this.b0 != 5 || (y74Var = this.X) == null) {
            return;
        }
        y74Var.V(false);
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
        y74 y74Var;
        v();
        if (this.b0 != 5 || (y74Var = this.X) == null) {
            return;
        }
        long k = y74Var.k();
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
        y74 y74Var = this.X;
        if (y74Var == null) {
            return;
        }
        y74Var.p0(this.a0);
        y74 y74Var2 = this.X;
        y74Var2.y1();
        ut5 ut5Var = this.b;
        if (ut5Var != null && ut5Var == y74Var2.X) {
            y74Var2.y1();
            y74Var2.i1();
            y74Var2.q1(null);
            y74Var2.f1(0, 0);
        }
        this.X.g1();
        this.X = null;
    }

    public final void u(File file, int i, long j, long j2, boolean z, int i2) {
        long nanoTime = System.nanoTime();
        os9 os9Var = this.m;
        StringBuilder o = zo8.o(j, "final range remux started: range=", "..");
        o.append(j2);
        o.append(", includeAudio=");
        o.append(z);
        o.append(", reason=");
        o.append(nm9.z(i2));
        os9Var.b(o.toString());
        g();
        k(this.U, i2);
        c(z);
        g();
        xs9 xs9Var = this.V;
        int i3 = i;
        short s = this.n.a;
        int i4 = this.o;
        if (i3 <= 0) {
            i3 = this.p.a;
        }
        mt9 a = u3f.a(file, xs9Var, j, j2, z, new lt9(s, i4, i3));
        this.V.g();
        long h = this.V.h();
        os9 os9Var2 = this.m;
        StringBuilder o2 = zo8.o(h, "final range remux completed: durationMs=", ", requestedDurationMs=");
        o2.append(j2 - j);
        o2.append(", actualStartMs=");
        o2.append(a.a);
        o2.append(", mode=");
        o2.append(a.c);
        o2.append(", size=");
        o2.append(this.V.a.length());
        o2.append(", elapsedMs=");
        o2.append(f(nanoTime));
        os9Var2.b(o2.toString());
        g();
        this.k.execute(new st9(this, this.U, this.V.a, h, z));
    }

    public final void w(boolean z) {
        if (this.y != z) {
            this.y = z;
            t25 t25Var = this.f;
            if (t25Var != null) {
                ((r) t25Var.b).setScreenFlashEnabled(z);
            }
        }
    }

    public final void x(int i) {
        int i2 = this.b0;
        this.b0 = i;
        this.m.b("state: " + nm9.A(i2) + " -> " + nm9.A(i) + ", durationMs=" + j());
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
        f87 f87Var = this.Z;
        handler.removeCallbacks(f87Var);
        if (z) {
            handler.post(f87Var);
        }
        this.d.getClass();
        o();
    }
}
