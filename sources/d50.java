// default package

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.MediaController;
import org.telegram.utils.recorder.audio.b;
import org.telegram.utils.recorder.audio.c;
import org.telegram.utils.recorder.audio.d;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class d50 {
    public static final qh7 H = new qh7((byte) 14);
    public static final AtomicLong I = new AtomicLong(1);
    public m64 A;
    public byte[] B;
    public h40 C;
    public final u40 D;
    public final u40 E;
    public final w40 F;
    public final Context a;
    public final File b;
    public final short c;
    public final z40 d;
    public final boolean e;
    public final yg2 f;
    public final xy6 g;
    public final l40 h;
    public d n;
    public long o;
    public long p;
    public long q;
    public long r;
    public long s;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public volatile a50 z;
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new t40((byte) 0));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new t40((byte) 1));
    public final Object l = new Object();
    public final ArrayList m = new ArrayList();
    public int G = 1;
    public long t = 1;

    /* JADX WARN: Type inference failed for: r6v3, types: [u40] */
    /* JADX WARN: Type inference failed for: r6v4, types: [u40] */
    public d50(x40 x40Var) {
        final byte b = 0;
        final byte b2 = 1;
        this.F = new w40(this, b);
        s();
        Context context = (Context) x40Var.b;
        Context applicationContext = context.getApplicationContext();
        context = applicationContext != null ? applicationContext : context;
        this.a = context;
        File file = (File) x40Var.c;
        this.b = file == null ? context.getCacheDir() : file;
        this.c = (short) 700;
        z40 z40Var = (z40) x40Var.d;
        this.d = z40Var;
        this.e = x40Var.a;
        this.f = (yg2) x40Var.e;
        this.g = (xy6) x40Var.f;
        l40 l40Var = new l40((y40) x40Var.g);
        this.h = l40Var;
        this.D = new Runnable(this) { // from class: u40
            public final /* synthetic */ d50 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                m64 m64Var;
                byte b3 = b;
                d50 d50Var = this.b;
                switch (b3) {
                    case 0:
                        if (d50Var.G == 3 && !d50Var.w) {
                            d50Var.w = true;
                            d50Var.h.b("maximum duration reached: durationMs=" + d50Var.k());
                            d50Var.f.getClass();
                            d50Var.o();
                            break;
                        }
                        break;
                    default:
                        if (d50Var.G == 5 && (m64Var = d50Var.A) != null && d50Var.u) {
                            long l = m64Var.l();
                            long j = d50Var.r;
                            if (l < j || l >= d50Var.s) {
                                d50Var.A.l1(j);
                            }
                            yg2 yg2Var = d50Var.f;
                            d50Var.k();
                            yg2Var.getClass();
                            d50Var.i.postDelayed(d50Var.E, 32L);
                            break;
                        }
                        break;
                }
            }
        };
        this.E = new Runnable(this) { // from class: u40
            public final /* synthetic */ d50 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                m64 m64Var;
                byte b3 = b2;
                d50 d50Var = this.b;
                switch (b3) {
                    case 0:
                        if (d50Var.G == 3 && !d50Var.w) {
                            d50Var.w = true;
                            d50Var.h.b("maximum duration reached: durationMs=" + d50Var.k());
                            d50Var.f.getClass();
                            d50Var.o();
                            break;
                        }
                        break;
                    default:
                        if (d50Var.G == 5 && (m64Var = d50Var.A) != null && d50Var.u) {
                            long l = m64Var.l();
                            long j = d50Var.r;
                            if (l < j || l >= d50Var.s) {
                                d50Var.A.l1(j);
                            }
                            yg2 yg2Var = d50Var.f;
                            d50Var.k();
                            yg2Var.getClass();
                            d50Var.i.postDelayed(d50Var.E, 32L);
                            break;
                        }
                        break;
                }
            }
        };
        l40Var.b("session created: device=" + Build.MANUFACTURER + " " + Build.MODEL + ", sdk=" + Build.VERSION.SDK_INT + ", sampleRate=48000, noiseSuppression=" + z40Var + ", minimumDurationMs=700, maximumDurationMs=0");
    }

    public static void s() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        fce.b("AudioRecordingSession must be used on the main thread");
    }

    public static long t(long j) {
        return (j * 1000) / 48000;
    }

    public final void a(a50 a50Var, long j) {
        if (j <= 0) {
            return;
        }
        synchronized (this.l) {
            if (a50Var.d && !a50Var.e) {
                long j2 = a50Var.c;
                if (j > j2) {
                    a50Var.c = j;
                    this.k.execute(new s40(this, a50Var, j2, j - j2, (byte) 0));
                }
            }
        }
    }

    public final void b() {
        s();
        int i = this.G;
        if (i == 10 || i == 8) {
            return;
        }
        this.h.b("cancel requested: state=".concat(b50.C(this.G)));
        u40 u40Var = this.D;
        Handler handler = this.i;
        handler.removeCallbacks(u40Var);
        handler.removeCallbacks(this.E);
        r();
        l(2);
        u(10);
        d dVar = this.n;
        if (dVar != null) {
            dVar.e();
        } else {
            c();
            v();
        }
    }

    public final void c() {
        if (this.x) {
            return;
        }
        byte b = 1;
        this.x = true;
        h40 h40Var = this.C;
        d20 d20Var = new d20(this, h40Var == null ? null : (File) h40Var.b, b);
        try {
            this.j.execute(d20Var);
        } catch (RejectedExecutionException unused) {
            d20Var.run();
        }
    }

    public final a50 d() {
        File f = f();
        long j = this.t;
        this.t = 1 + j;
        a50 a50Var = new a50(j, f);
        synchronized (this.l) {
            this.z = a50Var;
            this.k.execute(new q40(this, a50Var, f, (byte) 1));
        }
        l40 l40Var = this.h;
        StringBuilder o = qm8.o(j, "output generation started: id=", ", file=");
        o.append(f.getName());
        l40Var.b(o.toString());
        return a50Var;
    }

    public final c50 e() {
        return new c50(this.G);
    }

    public final File f() {
        File file = new File(this.b, "audio_recording_voice_" + System.currentTimeMillis() + "_" + I.getAndIncrement() + ".ogg");
        synchronized (this.m) {
            this.m.add(file);
        }
        return file;
    }

    public final boolean g() {
        File file = this.b;
        if ((file.isDirectory() || file.mkdirs()) && file.canWrite()) {
            return true;
        }
        h(new IllegalStateException("Output directory is not writable: " + file));
        return false;
    }

    public final void h(Exception exc) {
        int i = this.G;
        if (i == 9 || i == 10 || i == 8) {
            return;
        }
        this.h.a("fatal error in state=".concat(b50.C(this.G)), exc);
        Handler handler = this.i;
        handler.removeCallbacks(this.D);
        handler.removeCallbacks(this.E);
        r();
        l(3);
        u(9);
        a50 a50Var = this.z;
        if (a50Var != null) {
            this.k.execute(new s40(this, a50Var, exc));
        }
        MediaController mediaController = (MediaController) ((ya3) this.f.b).b;
        ConcurrentHashMap concurrentHashMap = MediaController.N1;
        xc4.e("AudioRecorderV2 failed", exc);
        jq7.f(mediaController.j1).k(jq7.o2, Integer.valueOf(mediaController.i1));
        mediaController.s(false);
        d dVar = this.n;
        if (dVar != null) {
            dVar.e();
        } else {
            c();
            v();
        }
        m("error");
    }

    public final void i() {
        s();
        int i = this.G;
        if (i == 3 || i == 5) {
            this.h.b("finish requested: state=" + b50.C(this.G) + ", durationMs=" + k() + ", trim=" + this.r + ".." + this.s);
            if (this.G == 3) {
                this.v = true;
                this.i.removeCallbacks(this.D);
                u(7);
                this.n.e();
                return;
            }
            r();
            u(7);
            final a50 a50Var = this.z;
            if (a50Var == null) {
                h(new IllegalStateException("Output generation is missing"));
                return;
            }
            long t = t(this.p);
            final long j = this.r;
            if (j == 0 && this.s == t) {
                j();
                return;
            }
            final long j2 = this.s;
            l(1);
            final a50 d = d();
            this.j.execute(new Runnable() { // from class: org.telegram.utils.recorder.audio.e
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    a50 a50Var2 = a50Var;
                    a50 a50Var3 = d;
                    long j3 = j;
                    long j4 = j2;
                    d50 d50Var = d50.this;
                    Handler handler = d50Var.i;
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        String absolutePath = a50Var2.b.getAbsolutePath();
                        File file = a50Var3.b;
                        str = file.getAbsolutePath();
                        try {
                            if (!AudioRecorderNative.b(absolutePath, str, j3, j4)) {
                                throw new IllegalStateException("Unable to trim final Opus output");
                            }
                            d50Var.h.b("final trim completed: source=" + a50Var2.b.getName() + ", output=" + file.getName() + ", trim=" + j3 + ".." + j4 + ", bytes=" + file.length() + ", elapsedMs=" + (SystemClock.elapsedRealtime() - elapsedRealtime));
                            d50Var.a(a50Var3, file.length());
                            handler.post(new r40(d50Var, j4, j3, (byte) 0));
                        } catch (Throwable th) {
                            th = th;
                            handler.post(new d20(str, th, (byte) 2));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        str = d50Var;
                    }
                }
            });
        }
    }

    public final void j() {
        if (this.G != 7) {
            return;
        }
        a50 a50Var = this.z;
        if (a50Var == null) {
            h(new IllegalStateException("Output generation is missing"));
            return;
        }
        long k = k();
        if (k >= this.c) {
            this.j.execute(new b(this, a50Var, k));
            return;
        }
        this.h.b("recording rejected as too short: durationMs=" + k);
        MediaController mediaController = (MediaController) ((ya3) this.f.b).b;
        jq7.f(mediaController.j1).k(jq7.u2, Integer.valueOf(mediaController.i1), Boolean.FALSE, Integer.valueOf((int) k));
        mediaController.s(false);
        l(2);
        u(10);
        c();
        v();
        m("too_short");
    }

    public final long k() {
        s();
        return t(this.p + this.q);
    }

    public final void l(int i) {
        synchronized (this.l) {
            a50 a50Var = this.z;
            if (a50Var == null || !a50Var.d || a50Var.e) {
                return;
            }
            a50Var.d = false;
            this.k.execute(new s40(this, a50Var, i));
            l40 l40Var = this.h;
            StringBuilder sb = new StringBuilder("output generation invalidated: id=");
            sb.append(a50Var.a);
            sb.append(", reason=");
            sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "ERROR" : "CANCELLED" : "REBUILT");
            l40Var.b(sb.toString());
        }
    }

    public final void m(String str) {
        if (this.y) {
            return;
        }
        this.y = true;
        StringBuilder p = qm8.p("session summary: terminal=", str, ", durationMs=");
        p.append(t(this.p + this.q));
        p.append(", generations=");
        p.append(this.t - 1);
        this.h.b(p.toString());
    }

    public final void n() {
        yg2 yg2Var = this.f;
        c50 e = e();
        yg2Var.getClass();
        int i = e.a;
        p40 p40Var = (p40) yg2Var.c;
        int i2 = p40Var.f;
        p40Var.f = i;
        p40Var.g = i == 2 || i == 3 || i == 6;
        if (i == 3) {
            if (!((p40) yg2Var.c).h) {
                if (i2 == 2) {
                    MediaController mediaController = (MediaController) ((ya3) yg2Var.b).b;
                    if (!mediaController.C1) {
                        jq7.f(mediaController.j1).k(jq7.n2, Integer.valueOf(mediaController.i1), Boolean.TRUE);
                    }
                } else if (i2 == 6) {
                    MediaController mediaController2 = (MediaController) ((ya3) yg2Var.b).b;
                    mediaController2.W(true);
                    jq7.f(mediaController2.j1).k(jq7.r2, new Object[0]);
                }
            }
            p40 p40Var2 = (p40) yg2Var.c;
            if (p40Var2.h && (i == 3 || i == 5)) {
                p40Var2.h = false;
                p40Var2.b.i();
            }
            p40 p40Var3 = (p40) yg2Var.c;
            if (!p40Var3.j || p40Var3.h) {
                return;
            }
            p40Var3.j = false;
            p40Var3.b.o();
        }
    }

    public final boolean o() {
        s();
        if (this.G != 3 || this.n == null) {
            return false;
        }
        this.h.b("pause requested: durationMs=" + k());
        this.i.removeCallbacks(this.D);
        u(4);
        this.n.e();
        return true;
    }

    public final void p() {
        a50 a50Var = this.z;
        if (a50Var == null) {
            h(new IllegalStateException("Output generation is missing"));
            return;
        }
        long k = k();
        this.r = 0L;
        this.s = k;
        this.j.execute(new c(this, a50Var, (byte) 1));
    }

    public final void q() {
        s();
        int i = this.G;
        if (i == 10) {
            return;
        }
        if (i != 8) {
            b();
            return;
        }
        r();
        c();
        u(10);
        m("released");
    }

    public final void r() {
        this.i.removeCallbacks(this.E);
        this.u = false;
        m64 m64Var = this.A;
        if (m64Var != null) {
            m64Var.p0(this.F);
            this.A.h1();
            this.A = null;
        }
    }

    public final void u(int i) {
        int i2 = this.G;
        if (i2 == i) {
            return;
        }
        this.G = i;
        this.h.b("state: " + b50.C(i2) + " -> " + b50.C(i) + ", durationMs=" + t(this.p + this.q));
        n();
    }

    public final void v() {
        this.j.shutdown();
        this.k.shutdown();
    }

    public final void w(long j, long j2, File file) {
        long j3 = this.o + 1;
        this.o = j3;
        a50 a50Var = this.z;
        if (a50Var == null) {
            h(new IllegalStateException("Output generation is missing"));
            return;
        }
        File file2 = a50Var.b;
        z40 z40Var = this.d;
        l40 l40Var = this.h;
        h40 h40Var = new h40();
        h40Var.c = this;
        h40Var.a = j3;
        h40Var.b = a50Var;
        final d dVar = new d(file2, file, j, j2, z40Var, l40Var, h40Var);
        this.n = dVar;
        this.q = 0L;
        dVar.k.post(new Runnable() { // from class: org.telegram.utils.recorder.audio.a
            @Override // java.lang.Runnable
            public final void run() {
                String str;
                d dVar2 = d.this;
                File file3 = dVar2.b;
                l40 l40Var2 = dVar2.f;
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    AudioRecorderNative a = AudioRecorderNative.a(dVar2.c, dVar2.d, dVar2.a, dVar2.b);
                    dVar2.t = a;
                    if (a == null) {
                        throw new IllegalStateException("Unable to initialize native Opus recorder");
                    }
                    if (dVar2.e == z40.b) {
                        AudioNoiseSuppressor a2 = AudioNoiseSuppressor.a();
                        dVar2.u = a2;
                        if (a2 == null) {
                            l40Var2.b("RNNoise unavailable; recording unprocessed PCM");
                        } else {
                            l40Var2.b("RNNoise started: sampleRate=48000, captureFrameSamples=960");
                        }
                    }
                    long d = dVar2.t.d();
                    StringBuilder sb = new StringBuilder("Opus encoder started: prefix=");
                    if (file3 == null) {
                        str = "none";
                    } else {
                        str = file3.getName() + " " + dVar2.c + ".." + dVar2.d;
                    }
                    sb.append(str);
                    sb.append(", initialBytes=");
                    sb.append(d);
                    sb.append(", queuedChunks=");
                    sb.append(dVar2.m.get());
                    sb.append(", elapsedMs=");
                    sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                    l40Var2.b(sb.toString());
                    dVar2.x = SystemClock.elapsedRealtime();
                    if (d > 0) {
                        h40 h40Var2 = dVar2.g;
                        ((d50) h40Var2.c).a((a50) h40Var2.b, d);
                    }
                } catch (Throwable th) {
                    if (dVar2.v == null) {
                        dVar2.f.a("encoding failed", th);
                        dVar2.v = d.a(th);
                        dVar2.n = true;
                    }
                }
            }
        });
        dVar.i.post(new o10(dVar, (byte) 0));
    }
}
