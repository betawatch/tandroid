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
import org.telegram.utils.recorder.audio.d;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class p40 {
    public static final pl2 H = new pl2((byte) 14);
    public static final AtomicLong I = new AtomicLong(1);
    public b94 A;
    public byte[] B;
    public u30 C;
    public final h40 D;
    public final h40 E;
    public final j40 F;
    public final Context a;
    public final File b;
    public final short c;
    public final m40 d;
    public final boolean e;
    public final i37 f;
    public final jj2 g;
    public final y30 h;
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
    public volatile n40 z;
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new g40((byte) 0));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new g40((byte) 1));
    public final Object l = new Object();
    public final ArrayList m = new ArrayList();
    public int G = 1;
    public long t = 1;

    /* JADX WARN: Type inference failed for: r6v3, types: [h40] */
    /* JADX WARN: Type inference failed for: r6v4, types: [h40] */
    public p40(k40 k40Var) {
        final byte b = 0;
        final byte b2 = 1;
        this.F = new j40(this, b);
        q();
        Context context = (Context) k40Var.b;
        Context applicationContext = context.getApplicationContext();
        context = applicationContext != null ? applicationContext : context;
        this.a = context;
        File file = (File) k40Var.c;
        this.b = file == null ? context.getCacheDir() : file;
        this.c = (short) 700;
        m40 m40Var = (m40) k40Var.d;
        this.d = m40Var;
        this.e = k40Var.a;
        this.f = (i37) k40Var.e;
        this.g = (jj2) k40Var.f;
        y30 y30Var = new y30((l40) k40Var.g);
        this.h = y30Var;
        this.D = new Runnable(this) { // from class: h40
            public final /* synthetic */ p40 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                b94 b94Var;
                byte b3 = b;
                p40 p40Var = this.b;
                switch (b3) {
                    case 0:
                        if (p40Var.G == 3 && !p40Var.w) {
                            p40Var.w = true;
                            p40Var.h.b("maximum duration reached: durationMs=" + p40Var.j());
                            p40Var.f.getClass();
                            p40Var.n();
                            break;
                        }
                        break;
                    default:
                        if (p40Var.G == 5 && (b94Var = p40Var.A) != null && p40Var.u) {
                            long k = b94Var.k();
                            long j = p40Var.r;
                            if (k < j || k >= p40Var.s) {
                                p40Var.A.k1(j);
                            }
                            i37 i37Var = p40Var.f;
                            p40Var.j();
                            i37Var.getClass();
                            p40Var.i.postDelayed(p40Var.E, 32L);
                            break;
                        }
                        break;
                }
            }
        };
        this.E = new Runnable(this) { // from class: h40
            public final /* synthetic */ p40 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                b94 b94Var;
                byte b3 = b2;
                p40 p40Var = this.b;
                switch (b3) {
                    case 0:
                        if (p40Var.G == 3 && !p40Var.w) {
                            p40Var.w = true;
                            p40Var.h.b("maximum duration reached: durationMs=" + p40Var.j());
                            p40Var.f.getClass();
                            p40Var.n();
                            break;
                        }
                        break;
                    default:
                        if (p40Var.G == 5 && (b94Var = p40Var.A) != null && p40Var.u) {
                            long k = b94Var.k();
                            long j = p40Var.r;
                            if (k < j || k >= p40Var.s) {
                                p40Var.A.k1(j);
                            }
                            i37 i37Var = p40Var.f;
                            p40Var.j();
                            i37Var.getClass();
                            p40Var.i.postDelayed(p40Var.E, 32L);
                            break;
                        }
                        break;
                }
            }
        };
        y30Var.b("session created: device=" + Build.MANUFACTURER + " " + Build.MODEL + ", sdk=" + Build.VERSION.SDK_INT + ", sampleRate=48000, noiseSuppression=" + m40Var + ", minimumDurationMs=700, maximumDurationMs=0");
    }

    public static void q() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        bqb.d("AudioRecordingSession must be used on the main thread");
    }

    public static long r(long j) {
        return (j * 1000) / 48000;
    }

    public final void a(n40 n40Var, long j) {
        if (j <= 0) {
            return;
        }
        synchronized (this.l) {
            if (n40Var.d && !n40Var.e) {
                long j2 = n40Var.c;
                if (j > j2) {
                    n40Var.c = j;
                    this.k.execute(new d40(this, n40Var, j2, j - j2, (byte) 1));
                }
            }
        }
    }

    public final void b() {
        q();
        int i = this.G;
        if (i == 10 || i == 8) {
            return;
        }
        this.h.b("cancel requested: state=".concat(k10.C(this.G)));
        h40 h40Var = this.D;
        Handler handler = this.i;
        handler.removeCallbacks(h40Var);
        handler.removeCallbacks(this.E);
        p();
        k(2);
        s(10);
        d dVar = this.n;
        if (dVar != null) {
            dVar.e();
        } else {
            c();
            t();
        }
    }

    public final void c() {
        if (this.x) {
            return;
        }
        byte b = 1;
        this.x = true;
        u30 u30Var = this.C;
        f40 f40Var = new f40(this, u30Var == null ? null : (File) u30Var.b, b);
        try {
            this.j.execute(f40Var);
        } catch (RejectedExecutionException unused) {
            f40Var.run();
        }
    }

    public final n40 d() {
        File f = f();
        long j = this.t;
        this.t = 1 + j;
        n40 n40Var = new n40(j, f);
        synchronized (this.l) {
            this.z = n40Var;
            this.k.execute(new wx6((Object) this, (Object) n40Var, (Object) f, (byte) 12));
        }
        y30 y30Var = this.h;
        StringBuilder o = js8.o(j, "output generation started: id=", ", file=");
        o.append(f.getName());
        y30Var.b(o.toString());
        return n40Var;
    }

    public final o40 e() {
        return new o40(this.G);
    }

    public final File f() {
        File file = new File(this.b, "audio_recording_voice_" + System.currentTimeMillis() + "_" + I.getAndIncrement() + ".ogg");
        synchronized (this.m) {
            this.m.add(file);
        }
        return file;
    }

    public final void g(Exception exc) {
        int i = this.G;
        if (i == 9 || i == 10 || i == 8) {
            return;
        }
        this.h.a("fatal error in state=".concat(k10.C(this.G)), exc);
        Handler handler = this.i;
        handler.removeCallbacks(this.D);
        handler.removeCallbacks(this.E);
        p();
        k(3);
        s(9);
        n40 n40Var = this.z;
        if (n40Var != null) {
            this.k.execute(new d40(this, n40Var, exc));
        }
        MediaController mediaController = ((nt6) this.f.b).a;
        ConcurrentHashMap concurrentHashMap = MediaController.W1;
        mf4.e("AudioRecorderV2 failed", exc);
        dv7.f(mediaController.i1).k(dv7.o2, Integer.valueOf(mediaController.h1));
        mediaController.u(false);
        d dVar = this.n;
        if (dVar != null) {
            dVar.e();
        } else {
            c();
            t();
        }
        l("error");
    }

    public final void h() {
        q();
        int i = this.G;
        if (i == 3 || i == 5) {
            this.h.b("finish requested: state=" + k10.C(this.G) + ", durationMs=" + j() + ", trim=" + this.r + ".." + this.s);
            if (this.G == 3) {
                this.v = true;
                this.i.removeCallbacks(this.D);
                s(7);
                this.n.e();
                return;
            }
            p();
            s(7);
            final n40 n40Var = this.z;
            if (n40Var == null) {
                g(new IllegalStateException("Output generation is missing"));
                return;
            }
            long r = r(this.p);
            final long j = this.r;
            if (j == 0 && this.s == r) {
                i();
                return;
            }
            final long j2 = this.s;
            k(1);
            final n40 d = d();
            this.j.execute(new Runnable() { // from class: org.telegram.utils.recorder.audio.e
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    n40 n40Var2 = n40Var;
                    n40 n40Var3 = d;
                    long j3 = j;
                    long j4 = j2;
                    p40 p40Var = p40.this;
                    Handler handler = p40Var.i;
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        String absolutePath = n40Var2.b.getAbsolutePath();
                        File file = n40Var3.b;
                        str = file.getAbsolutePath();
                        try {
                            if (!AudioRecorderNative.b(absolutePath, str, j3, j4)) {
                                throw new IllegalStateException("Unable to trim final Opus output");
                            }
                            p40Var.h.b("final trim completed: source=" + n40Var2.b.getName() + ", output=" + file.getName() + ", trim=" + j3 + ".." + j4 + ", bytes=" + file.length() + ", elapsedMs=" + (SystemClock.elapsedRealtime() - elapsedRealtime));
                            p40Var.a(n40Var3, file.length());
                            handler.post(new e40(p40Var, j4, j3, (byte) 0));
                        } catch (Throwable th) {
                            th = th;
                            handler.post(new f40(str, th, (byte) 0));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        str = p40Var;
                    }
                }
            });
        }
    }

    public final void i() {
        if (this.G != 7) {
            return;
        }
        n40 n40Var = this.z;
        if (n40Var == null) {
            g(new IllegalStateException("Output generation is missing"));
            return;
        }
        long j = j();
        if (j >= this.c) {
            this.j.execute(new b(this, n40Var, j));
            return;
        }
        this.h.b("recording rejected as too short: durationMs=" + j);
        MediaController mediaController = ((nt6) this.f.b).a;
        dv7.f(mediaController.i1).k(dv7.u2, Integer.valueOf(mediaController.h1), Boolean.FALSE, Integer.valueOf((int) j));
        mediaController.u(false);
        k(2);
        s(10);
        c();
        t();
        l("too_short");
    }

    public final long j() {
        q();
        return r(this.p + this.q);
    }

    public final void k(int i) {
        synchronized (this.l) {
            n40 n40Var = this.z;
            if (n40Var == null || !n40Var.d || n40Var.e) {
                return;
            }
            n40Var.d = false;
            this.k.execute(new d40(this, n40Var, i));
            y30 y30Var = this.h;
            StringBuilder sb = new StringBuilder("output generation invalidated: id=");
            sb.append(n40Var.a);
            sb.append(", reason=");
            sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "ERROR" : "CANCELLED" : "REBUILT");
            y30Var.b(sb.toString());
        }
    }

    public final void l(String str) {
        if (this.y) {
            return;
        }
        this.y = true;
        StringBuilder p = js8.p("session summary: terminal=", str, ", durationMs=");
        p.append(r(this.p + this.q));
        p.append(", generations=");
        p.append(this.t - 1);
        this.h.b(p.toString());
    }

    public final void m() {
        o40 e = e();
        i37 i37Var = this.f;
        MediaController mediaController = ((nt6) i37Var.b).a;
        int i = e.a;
        c40 c40Var = (c40) i37Var.c;
        p40 p40Var = c40Var.b;
        int i2 = c40Var.f;
        c40Var.f = i;
        if (i == 3) {
            if (!c40Var.g) {
                if (i2 == 2) {
                    System.currentTimeMillis();
                    ConcurrentHashMap concurrentHashMap = MediaController.W1;
                    if (!mediaController.J1) {
                        dv7.f(mediaController.i1).k(dv7.n2, Integer.valueOf(mediaController.h1), Boolean.TRUE);
                    }
                } else if (i2 == 6) {
                    mediaController.b0(true);
                    dv7.f(mediaController.i1).k(dv7.r2, new Object[0]);
                }
            }
            if (c40Var.g && (i == 3 || i == 5)) {
                c40Var.g = false;
                p40Var.h();
            }
            if (!c40Var.i || c40Var.g) {
                return;
            }
            c40Var.i = false;
            p40Var.n();
        }
    }

    public final boolean n() {
        q();
        if (this.G != 3 || this.n == null) {
            return false;
        }
        this.h.b("pause requested: durationMs=" + j());
        this.i.removeCallbacks(this.D);
        s(4);
        this.n.e();
        return true;
    }

    public final void o() {
        q();
        int i = this.G;
        if (i == 10) {
            return;
        }
        if (i != 8) {
            b();
            return;
        }
        p();
        c();
        s(10);
        l("released");
    }

    public final void p() {
        this.i.removeCallbacks(this.E);
        this.u = false;
        b94 b94Var = this.A;
        if (b94Var != null) {
            b94Var.p0(this.F);
            this.A.g1();
            this.A = null;
        }
    }

    public final void s(int i) {
        int i2 = this.G;
        if (i2 == i) {
            return;
        }
        this.G = i;
        this.h.b("state: " + k10.C(i2) + " -> " + k10.C(i) + ", durationMs=" + r(this.p + this.q));
        m();
    }

    public final void t() {
        this.j.shutdown();
        this.k.shutdown();
    }

    public final void u(long j, long j2, File file) {
        long j3 = this.o + 1;
        this.o = j3;
        n40 n40Var = this.z;
        if (n40Var == null) {
            g(new IllegalStateException("Output generation is missing"));
            return;
        }
        File file2 = n40Var.b;
        m40 m40Var = this.d;
        y30 y30Var = this.h;
        u30 u30Var = new u30();
        u30Var.c = this;
        u30Var.a = j3;
        u30Var.b = n40Var;
        final d dVar = new d(file2, file, j, j2, m40Var, y30Var, u30Var);
        this.n = dVar;
        this.q = 0L;
        dVar.k.post(new Runnable() { // from class: org.telegram.utils.recorder.audio.a
            @Override // java.lang.Runnable
            public final void run() {
                String str;
                d dVar2 = d.this;
                File file3 = dVar2.b;
                y30 y30Var2 = dVar2.f;
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    AudioRecorderNative a = AudioRecorderNative.a(dVar2.c, dVar2.d, dVar2.a, dVar2.b);
                    dVar2.t = a;
                    if (a == null) {
                        throw new IllegalStateException("Unable to initialize native Opus recorder");
                    }
                    if (dVar2.e == m40.b) {
                        AudioNoiseSuppressor a2 = AudioNoiseSuppressor.a();
                        dVar2.u = a2;
                        if (a2 == null) {
                            y30Var2.b("RNNoise unavailable; recording unprocessed PCM");
                        } else {
                            y30Var2.b("RNNoise started: sampleRate=48000, captureFrameSamples=960");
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
                    y30Var2.b(sb.toString());
                    dVar2.x = SystemClock.elapsedRealtime();
                    if (d > 0) {
                        u30 u30Var2 = dVar2.g;
                        ((p40) u30Var2.c).a((n40) u30Var2.b, d);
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
        dVar.i.post(new f10(dVar, (byte) 0));
    }
}
