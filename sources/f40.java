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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class f40 {
    public static final hl2 H = new hl2((byte) 14);
    public static final AtomicLong I = new AtomicLong(1);
    public u84 A;
    public byte[] B;
    public k30 C;
    public final w30 D;
    public final w30 E;
    public final z30 F;
    public final Context a;
    public final File b;
    public final short c;
    public final c40 d;
    public final boolean e;
    public final o17 f;
    public final bj2 g;
    public final o30 h;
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
    public volatile d40 z;
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new v30((byte) 0));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new v30((byte) 1));
    public final Object l = new Object();
    public final ArrayList m = new ArrayList();
    public int G = 1;
    public long t = 1;

    /* JADX WARN: Type inference failed for: r6v3, types: [w30] */
    /* JADX WARN: Type inference failed for: r6v4, types: [w30] */
    public f40(a40 a40Var) {
        final byte b = 0;
        final byte b2 = 1;
        this.F = new z30(this, b);
        q();
        Context context = (Context) a40Var.b;
        Context applicationContext = context.getApplicationContext();
        context = applicationContext != null ? applicationContext : context;
        this.a = context;
        File file = (File) a40Var.c;
        this.b = file == null ? context.getCacheDir() : file;
        this.c = (short) 700;
        c40 c40Var = (c40) a40Var.d;
        this.d = c40Var;
        this.e = a40Var.a;
        this.f = (o17) a40Var.e;
        this.g = (bj2) a40Var.f;
        o30 o30Var = new o30((b40) a40Var.g);
        this.h = o30Var;
        this.D = new Runnable(this) { // from class: w30
            public final /* synthetic */ f40 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                u84 u84Var;
                byte b3 = b;
                f40 f40Var = this.b;
                switch (b3) {
                    case 0:
                        if (f40Var.G == 3 && !f40Var.w) {
                            f40Var.w = true;
                            f40Var.h.b("maximum duration reached: durationMs=" + f40Var.j());
                            f40Var.f.getClass();
                            f40Var.n();
                            break;
                        }
                        break;
                    default:
                        if (f40Var.G == 5 && (u84Var = f40Var.A) != null && f40Var.u) {
                            long k = u84Var.k();
                            long j = f40Var.r;
                            if (k < j || k >= f40Var.s) {
                                f40Var.A.k1(j);
                            }
                            o17 o17Var = f40Var.f;
                            f40Var.j();
                            o17Var.getClass();
                            f40Var.i.postDelayed(f40Var.E, 32L);
                            break;
                        }
                        break;
                }
            }
        };
        this.E = new Runnable(this) { // from class: w30
            public final /* synthetic */ f40 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                u84 u84Var;
                byte b3 = b2;
                f40 f40Var = this.b;
                switch (b3) {
                    case 0:
                        if (f40Var.G == 3 && !f40Var.w) {
                            f40Var.w = true;
                            f40Var.h.b("maximum duration reached: durationMs=" + f40Var.j());
                            f40Var.f.getClass();
                            f40Var.n();
                            break;
                        }
                        break;
                    default:
                        if (f40Var.G == 5 && (u84Var = f40Var.A) != null && f40Var.u) {
                            long k = u84Var.k();
                            long j = f40Var.r;
                            if (k < j || k >= f40Var.s) {
                                f40Var.A.k1(j);
                            }
                            o17 o17Var = f40Var.f;
                            f40Var.j();
                            o17Var.getClass();
                            f40Var.i.postDelayed(f40Var.E, 32L);
                            break;
                        }
                        break;
                }
            }
        };
        o30Var.b("session created: device=" + Build.MANUFACTURER + " " + Build.MODEL + ", sdk=" + Build.VERSION.SDK_INT + ", sampleRate=48000, noiseSuppression=" + c40Var + ", minimumDurationMs=700, maximumDurationMs=0");
    }

    public static void q() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        knb.g("AudioRecordingSession must be used on the main thread");
    }

    public static long r(long j) {
        return (j * 1000) / 48000;
    }

    public final void a(d40 d40Var, long j) {
        if (j <= 0) {
            return;
        }
        synchronized (this.l) {
            if (d40Var.d && !d40Var.e) {
                long j2 = d40Var.c;
                if (j > j2) {
                    d40Var.c = j;
                    this.k.execute(new t30(this, d40Var, j2, j - j2, (byte) 1));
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
        this.h.b("cancel requested: state=".concat(a10.C(this.G)));
        w30 w30Var = this.D;
        Handler handler = this.i;
        handler.removeCallbacks(w30Var);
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
        this.x = true;
        k30 k30Var = this.C;
        x30 x30Var = new x30(this, k30Var == null ? null : (File) k30Var.b, (byte) 0);
        try {
            this.j.execute(x30Var);
        } catch (RejectedExecutionException unused) {
            x30Var.run();
        }
    }

    public final d40 d() {
        File f = f();
        long j = this.t;
        this.t = 1 + j;
        d40 d40Var = new d40(j, f);
        synchronized (this.l) {
            this.z = d40Var;
            this.k.execute(new bw6((Object) this, (Object) d40Var, (Object) f, (byte) 12));
        }
        o30 o30Var = this.h;
        StringBuilder o = op8.o(j, "output generation started: id=", ", file=");
        o.append(f.getName());
        o30Var.b(o.toString());
        return d40Var;
    }

    public final e40 e() {
        return new e40(this.G);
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
        this.h.a("fatal error in state=".concat(a10.C(this.G)), exc);
        Handler handler = this.i;
        handler.removeCallbacks(this.D);
        handler.removeCallbacks(this.E);
        p();
        k(3);
        s(9);
        d40 d40Var = this.z;
        if (d40Var != null) {
            this.k.execute(new t30(this, d40Var, exc));
        }
        MediaController mediaController = ((sr6) this.f.b).a;
        ConcurrentHashMap concurrentHashMap = MediaController.W1;
        ve4.e("AudioRecorderV2 failed", exc);
        es7.f(mediaController.i1).k(es7.m2, Integer.valueOf(mediaController.h1));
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
            this.h.b("finish requested: state=" + a10.C(this.G) + ", durationMs=" + j() + ", trim=" + this.r + ".." + this.s);
            if (this.G == 3) {
                this.v = true;
                this.i.removeCallbacks(this.D);
                s(7);
                this.n.e();
                return;
            }
            p();
            s(7);
            final d40 d40Var = this.z;
            if (d40Var == null) {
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
            final d40 d = d();
            this.j.execute(new Runnable() { // from class: org.telegram.utils.recorder.audio.e
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    d40 d40Var2 = d40Var;
                    d40 d40Var3 = d;
                    long j3 = j;
                    long j4 = j2;
                    f40 f40Var = f40.this;
                    Handler handler = f40Var.i;
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        String absolutePath = d40Var2.b.getAbsolutePath();
                        File file = d40Var3.b;
                        str = file.getAbsolutePath();
                        try {
                            if (!AudioRecorderNative.b(absolutePath, str, j3, j4)) {
                                throw new IllegalStateException("Unable to trim final Opus output");
                            }
                            f40Var.h.b("final trim completed: source=" + d40Var2.b.getName() + ", output=" + file.getName() + ", trim=" + j3 + ".." + j4 + ", bytes=" + file.length() + ", elapsedMs=" + (SystemClock.elapsedRealtime() - elapsedRealtime));
                            f40Var.a(d40Var3, file.length());
                            handler.post(new u30(f40Var, j4, j3, (byte) 0));
                        } catch (Throwable th) {
                            th = th;
                            handler.post(new mg2(str, th, (byte) 29));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        str = f40Var;
                    }
                }
            });
        }
    }

    public final void i() {
        if (this.G != 7) {
            return;
        }
        d40 d40Var = this.z;
        if (d40Var == null) {
            g(new IllegalStateException("Output generation is missing"));
            return;
        }
        long j = j();
        if (j >= this.c) {
            this.j.execute(new b(this, d40Var, j));
            return;
        }
        this.h.b("recording rejected as too short: durationMs=" + j);
        MediaController mediaController = ((sr6) this.f.b).a;
        es7.f(mediaController.i1).k(es7.s2, Integer.valueOf(mediaController.h1), Boolean.FALSE, Integer.valueOf((int) j));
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
            d40 d40Var = this.z;
            if (d40Var == null || !d40Var.d || d40Var.e) {
                return;
            }
            d40Var.d = false;
            this.k.execute(new t30(this, d40Var, i));
            o30 o30Var = this.h;
            StringBuilder sb = new StringBuilder("output generation invalidated: id=");
            sb.append(d40Var.a);
            sb.append(", reason=");
            sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "ERROR" : "CANCELLED" : "REBUILT");
            o30Var.b(sb.toString());
        }
    }

    public final void l(String str) {
        if (this.y) {
            return;
        }
        this.y = true;
        StringBuilder p = op8.p("session summary: terminal=", str, ", durationMs=");
        p.append(r(this.p + this.q));
        p.append(", generations=");
        p.append(this.t - 1);
        this.h.b(p.toString());
    }

    public final void m() {
        e40 e = e();
        o17 o17Var = this.f;
        MediaController mediaController = ((sr6) o17Var.b).a;
        int i = e.a;
        s30 s30Var = (s30) o17Var.c;
        f40 f40Var = s30Var.b;
        int i2 = s30Var.f;
        s30Var.f = i;
        if (i == 3) {
            if (!s30Var.g) {
                if (i2 == 2) {
                    System.currentTimeMillis();
                    ConcurrentHashMap concurrentHashMap = MediaController.W1;
                    if (!mediaController.J1) {
                        es7.f(mediaController.i1).k(es7.l2, Integer.valueOf(mediaController.h1), Boolean.TRUE);
                    }
                } else if (i2 == 6) {
                    mediaController.b0(true);
                    es7.f(mediaController.i1).k(es7.p2, new Object[0]);
                }
            }
            if (s30Var.g && (i == 3 || i == 5)) {
                s30Var.g = false;
                f40Var.h();
            }
            if (!s30Var.i || s30Var.g) {
                return;
            }
            s30Var.i = false;
            f40Var.n();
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
        u84 u84Var = this.A;
        if (u84Var != null) {
            u84Var.p0(this.F);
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
        this.h.b("state: " + a10.C(i2) + " -> " + a10.C(i) + ", durationMs=" + r(this.p + this.q));
        m();
    }

    public final void t() {
        this.j.shutdown();
        this.k.shutdown();
    }

    public final void u(long j, long j2, File file) {
        long j3 = this.o + 1;
        this.o = j3;
        d40 d40Var = this.z;
        if (d40Var == null) {
            g(new IllegalStateException("Output generation is missing"));
            return;
        }
        File file2 = d40Var.b;
        c40 c40Var = this.d;
        o30 o30Var = this.h;
        k30 k30Var = new k30();
        k30Var.c = this;
        k30Var.a = j3;
        k30Var.b = d40Var;
        final d dVar = new d(file2, file, j, j2, c40Var, o30Var, k30Var);
        this.n = dVar;
        this.q = 0L;
        dVar.k.post(new Runnable() { // from class: org.telegram.utils.recorder.audio.a
            @Override // java.lang.Runnable
            public final void run() {
                String str;
                d dVar2 = d.this;
                File file3 = dVar2.b;
                o30 o30Var2 = dVar2.f;
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    AudioRecorderNative a = AudioRecorderNative.a(dVar2.c, dVar2.d, dVar2.a, dVar2.b);
                    dVar2.t = a;
                    if (a == null) {
                        throw new IllegalStateException("Unable to initialize native Opus recorder");
                    }
                    if (dVar2.e == c40.b) {
                        AudioNoiseSuppressor a2 = AudioNoiseSuppressor.a();
                        dVar2.u = a2;
                        if (a2 == null) {
                            o30Var2.b("RNNoise unavailable; recording unprocessed PCM");
                        } else {
                            o30Var2.b("RNNoise started: sampleRate=48000, captureFrameSamples=960");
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
                    o30Var2.b(sb.toString());
                    dVar2.x = SystemClock.elapsedRealtime();
                    if (d > 0) {
                        k30 k30Var2 = dVar2.g;
                        ((f40) k30Var2.c).a((d40) k30Var2.b, d);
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
        dVar.i.post(new v00(dVar, (byte) 0));
    }
}
