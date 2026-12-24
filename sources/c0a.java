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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class c0a {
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
    public volatile yz9 U;
    public volatile xy9 V;
    public volatile File W;
    public o94 X;
    public final oz9 Y;
    public final Context a;
    public final j40 a0;
    public final rx5 b;
    public final File c;
    public final pr4 d;
    public final zz9 e;
    public final c45 f;
    public final ky9 l;
    public final oy9 m;
    public final a0a n;
    public final int o;
    public final xz9 p;
    public final boolean q;
    public final char r;
    public vz9 s;
    public vz9 t;
    public wz9 u;
    public xz9 v;
    public boolean x;
    public boolean y;
    public boolean z;
    public final Object g = new Object();
    public final Matrix h = new Matrix();
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new g40((byte) 7));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new g40((byte) 8));
    public int b0 = 1;
    public int c0 = 1;
    public float w = 1.0f;
    public long N = 1;
    public final ke7 Z = new ke7(this, 22);

    public c0a(tz9 tz9Var) {
        byte b = 1;
        this.Y = new oz9(this, b);
        k59 k59Var = new k59((Object) this, (byte) 7);
        this.a0 = new j40(this, b);
        v();
        Context context = tz9Var.a;
        Context applicationContext = context.getApplicationContext();
        Context context2 = applicationContext == null ? context : applicationContext;
        this.a = context2;
        rx5 rx5Var = tz9Var.b;
        this.b = rx5Var;
        File file = tz9Var.c;
        this.c = file == null ? context2.getCacheDir() : file;
        this.s = tz9Var.d;
        a0a a0aVar = tz9Var.e;
        this.n = a0aVar;
        int i = tz9Var.h;
        this.o = i;
        wz9 wz9Var = tz9Var.f;
        xz9 xz9Var = tz9Var.g;
        this.p = xz9Var;
        this.r = (char) 60000;
        boolean z = tz9Var.i;
        boolean z2 = tz9Var.j;
        this.q = z2;
        this.d = tz9Var.k;
        this.e = tz9Var.l;
        this.f = tz9Var.m;
        oy9 oy9Var = new oy9();
        this.m = oy9Var;
        StringBuilder sb = new StringBuilder("session created: device=");
        sb.append(Build.MANUFACTURER);
        sb.append(" ");
        sb.append(Build.MODEL);
        sb.append(", sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", output=");
        sb.append((int) a0aVar.a);
        sb.append("x");
        xu2.v(sb, a0aVar.a, ", bitrate=", i, ", cameraMode=");
        sb.append(wz9Var);
        sb.append(", fps=");
        sb.append((int) xz9Var.a);
        sb.append(", composition=");
        sb.append(z);
        sb.append(", appendOnlyOutput=");
        sb.append(z2);
        sb.append(", facing=");
        sb.append(this.s);
        sb.append(", maxDurationMs=60000");
        oy9Var.b(sb.toString());
        this.l = new ky9(context2, rx5Var, a0aVar, i, wz9Var, xz9Var, z, oy9Var, k59Var);
    }

    public static long f(long j) {
        return (System.nanoTime() - j) / 1000000;
    }

    public static void v() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        cub.b("RoundVideoSession must be used from the main thread");
    }

    public final boolean a() {
        v();
        int i = this.b0;
        if (i == 10 || i == 8) {
            return false;
        }
        this.m.b("cancel requested: state=".concat(nu9.A(this.b0)));
        b(3, true);
        e();
        t();
        x(10);
        if (!this.F && !this.l.Y()) {
            i();
            return true;
        }
        this.F = true;
        this.D = true;
        return true;
    }

    public final boolean b(int i, boolean z) {
        synchronized (this.g) {
            yz9 yz9Var = this.U;
            if (yz9Var != null && yz9Var.e && !z) {
                return false;
            }
            this.I = true;
            if (yz9Var != null && !yz9Var.d) {
                yz9Var.d = true;
                this.m.b("output generation invalidated: id=" + yz9Var.a + ", reason=" + nu9.z(i) + ", availableSize=" + yz9Var.c);
                this.k.execute(new nz9(this, yz9Var, i, (byte) 0));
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
            yz9 yz9Var = new yz9(j, d);
            this.U = yz9Var;
            this.V = new xy9(d, this.n.a, z, this.q, this.m, new if8((Object) this, (Object) yz9Var, (byte) 28));
            this.m.b("output generation started: id=" + j + ", includeAudio=" + z + ", file=" + d.getName());
            this.k.execute(new za9(this, yz9Var, d, (byte) 12));
        }
    }

    public final File d(String str) {
        File file = this.c;
        if (file.exists()) {
            if (!file.isDirectory()) {
                vg.f(file, "Round-video output path is not a directory: ");
                return null;
            }
        } else if (!file.mkdirs() && !file.isDirectory()) {
            vg.f(file, "Cannot create round-video output directory: ");
            return null;
        }
        return File.createTempFile(str, ".mp4", file);
    }

    public final void e() {
        this.x = false;
        ky9 ky9Var = this.l;
        ky9Var.U(0.0f);
        ky9Var.T(false);
        w(false);
    }

    public final void g() {
        if (this.I) {
            vi6.l("Round-video operation was cancelled");
        }
    }

    public final void h(Exception exc) {
        int i = this.b0;
        if (i == 9 || i == 10) {
            return;
        }
        this.m.a("fatal error in state=".concat(nu9.A(this.b0)), exc);
        if (b(4, false)) {
            e();
            t();
            this.i.removeCallbacks(this.Y);
            yz9 yz9Var = this.U;
            if (yz9Var != null) {
                this.k.execute(new nz9(this, yz9Var, exc));
            }
            x(9);
            m("error");
            r rVar = (r) this.d.b;
            rVar.x();
            zf4.g(exc, true);
            vwb vwbVar = rVar.U;
            if (vwbVar != null) {
                vwbVar.d(true);
            }
            rVar.U = null;
            if (rVar.b0) {
                rVar.b0 = false;
                rVar.Q = null;
            } else {
                MediaController.y().W(false);
                if (rVar.i0) {
                    rVar.s(6);
                } else {
                    xw7.f(rVar.h).k(xw7.o2, Integer.valueOf(rVar.n));
                }
                rVar.w(false);
            }
            if (!this.F && !this.l.Y()) {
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
        oz9 oz9Var = new oz9(this, (byte) 0);
        ExecutorService executorService = this.j;
        executorService.execute(oz9Var);
        this.l.L();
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

    public final void k(yz9 yz9Var, int i) {
        synchronized (this.g) {
            if (yz9Var.d || yz9Var.e) {
                return;
            }
            yz9Var.d = true;
            this.m.b("output generation invalidated: id=" + yz9Var.a + ", reason=" + nu9.z(i) + ", availableSize=" + yz9Var.c);
            this.k.execute(new nz9(this, yz9Var, i, (byte) 1));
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
        yz9 yz9Var = this.U;
        oy9 oy9Var = this.m;
        StringBuilder p = vu8.p("session summary: terminal=", str, ", state=");
        p.append(nu9.A(this.b0));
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
        p.append(yz9Var == null ? 0L : yz9Var.a);
        p.append(", availableSize=");
        p.append(yz9Var != null ? yz9Var.c : 0L);
        oy9Var.b(p.toString());
    }

    public final void n() {
        vz9 vz9Var = this.s;
        vz9 vz9Var2 = this.t;
        uz9 uz9Var = new uz9(vz9Var, vz9Var2, this.c0, this.w);
        r rVar = (r) this.d.b;
        rVar.T = uz9Var;
        if (vz9Var2 != null) {
            ewd.g.b(vz9Var2);
        }
        rVar.z();
    }

    public final void o() {
        int i = this.b0;
        long j = this.J;
        long j2 = this.K;
        long j3 = this.r;
        boolean z = this.A;
        b0a b0aVar = new b0a(i, j, j2, j3, z, this.z, this.x);
        r rVar = (r) this.d.b;
        b0a b0aVar2 = rVar.S;
        int i2 = rVar.h;
        int i3 = b0aVar2 == null ? 0 : b0aVar2.a;
        rVar.S = b0aVar;
        if (i3 == 3 && i != 3) {
            rVar.t(true);
        }
        rVar.x0 = Math.max(rVar.x0, j);
        if (i == 3) {
            if (!rVar.F0) {
                rVar.F0 = true;
                xw7.e().k(xw7.l1, 512);
            }
            rVar.o();
            rVar.setRecordingUiFrameClockActive(true);
            rVar.B();
            if (!rVar.i0) {
                rVar.i0 = true;
                xw7.f(i2).k(xw7.n2, Integer.valueOf(rVar.n), Boolean.FALSE);
            } else if (rVar.j0) {
                rVar.j0 = false;
                xw7.f(i2).k(xw7.r2, new Object[0]);
            }
        } else {
            rVar.setRecordingUiFrameClockActive(false);
            rVar.x.setProgress(j / b0aVar.d);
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
            bm.g3(new ox5(rVar, (byte) 1));
        }
        if (!z || rVar.getWindowVisibility() == 0) {
            return;
        }
        bm.g3(new ox5(rVar, (byte) 2));
    }

    public final void p() {
        o94 o94Var;
        v();
        if (this.b0 != 5 || (o94Var = this.X) == null) {
            return;
        }
        o94Var.V(false);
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
        boolean Y = this.l.Y();
        this.F = Y;
        if (Y) {
            return;
        }
        h(new IllegalStateException("Unable to stop the camera segment"));
    }

    public final void r() {
        o94 o94Var;
        v();
        if (this.b0 != 5 || (o94Var = this.X) == null) {
            return;
        }
        long k = o94Var.k();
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
        this.l.L();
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
        o94 o94Var = this.X;
        if (o94Var == null) {
            return;
        }
        o94Var.p0(this.a0);
        o94 o94Var2 = this.X;
        o94Var2.y1();
        rx5 rx5Var = this.b;
        if (rx5Var != null && rx5Var == o94Var2.X) {
            o94Var2.y1();
            o94Var2.i1();
            o94Var2.q1(null);
            o94Var2.f1(0, 0);
        }
        this.X.g1();
        this.X = null;
    }

    public final void u(File file, int i, long j, long j2, boolean z, int i2) {
        long nanoTime = System.nanoTime();
        oy9 oy9Var = this.m;
        StringBuilder o = vu8.o(j, "final range remux started: range=", "..");
        o.append(j2);
        o.append(", includeAudio=");
        o.append(z);
        o.append(", reason=");
        o.append(nu9.z(i2));
        oy9Var.b(o.toString());
        g();
        k(this.U, i2);
        c(z);
        g();
        xy9 xy9Var = this.V;
        int i3 = i;
        short s = this.n.a;
        int i4 = this.o;
        if (i3 <= 0) {
            i3 = this.p.a;
        }
        mz9 a = pcf.a(file, xy9Var, j, j2, z, new lz9(s, i4, i3));
        this.V.g();
        long h = this.V.h();
        oy9 oy9Var2 = this.m;
        StringBuilder o2 = vu8.o(h, "final range remux completed: durationMs=", ", requestedDurationMs=");
        o2.append(j2 - j);
        o2.append(", actualStartMs=");
        o2.append(a.a);
        o2.append(", mode=");
        o2.append(a.c);
        o2.append(", size=");
        o2.append(this.V.a.length());
        o2.append(", elapsedMs=");
        o2.append(f(nanoTime));
        oy9Var2.b(o2.toString());
        g();
        this.k.execute(new rz9(this, this.U, this.V.a, h, z));
    }

    public final void w(boolean z) {
        if (this.y != z) {
            this.y = z;
            c45 c45Var = this.f;
            if (c45Var != null) {
                ((r) c45Var.b).setScreenFlashEnabled(z);
            }
        }
    }

    public final void x(int i) {
        int i2 = this.b0;
        this.b0 = i;
        this.m.b("state: " + nu9.A(i2) + " -> " + nu9.A(i) + ", durationMs=" + j());
        o();
    }

    public final void y(float f) {
        v();
        if (this.b0 != 3 || this.z) {
            return;
        }
        this.l.U(Math.max(0.0f, Math.min(1.0f, f)));
    }

    public final void z(boolean z) {
        if (this.A == z) {
            return;
        }
        this.A = z;
        Handler handler = this.i;
        ke7 ke7Var = this.Z;
        handler.removeCallbacks(ke7Var);
        if (z) {
            handler.post(ke7Var);
        }
        this.d.getClass();
        o();
    }
}
