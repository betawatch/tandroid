// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class kt9 {
    public static kv4 n0;
    public boolean A;
    public et9 B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public volatile boolean M;
    public long N;
    public long O;
    public final ArrayList P;
    public final ArrayList Q;
    public long R;
    public long S;
    public long T;
    public long U;
    public long V;
    public long W;
    public int X;
    public int Y;
    public int Z;
    public final Context a;
    public boolean a0;
    public final iu5 b;
    public volatile ht9 b0;
    public final File c;
    public volatile ds9 c0;
    public final lh3 d;
    public volatile File d0;
    public final ere e;
    public e84 e0;
    public final cu5 f;
    public final vs9 f0;
    public final js6 g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final x40 k0;
    public final jr9 l;
    public int l0;
    public final or9 m;
    public int m0;
    public final i40 n;
    public final mr9 o;
    public final it9 p;
    public final int q;
    public final gt9 r;
    public final boolean s;
    public final char t;
    public et9 u;
    public et9 v;
    public ft9 w;
    public gt9 x;
    public float y;
    public boolean z;
    public final Object g = new Object();
    public final Matrix h = new Matrix();
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new u40((byte) 8));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new u40((byte) 9));

    public kt9(ct9 ct9Var) {
        or9 or9Var = new or9();
        or9Var.a = 0;
        or9Var.c = (byte) 0;
        this.m = or9Var;
        byte b = 1;
        this.l0 = 1;
        this.m0 = 1;
        this.y = 1.0f;
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.U = 1L;
        this.f0 = new vs9(this, b);
        this.g0 = new js6(this, (byte) 26);
        g88 g88Var = new g88(this, (byte) 19);
        this.k0 = new x40(this, b);
        E();
        Context context = ct9Var.a;
        Context applicationContext = context.getApplicationContext();
        Context context2 = applicationContext == null ? context : applicationContext;
        this.a = context2;
        iu5 iu5Var = ct9Var.b;
        this.b = iu5Var;
        File file = ct9Var.c;
        this.c = file == null ? context2.getCacheDir() : file;
        this.u = ct9Var.d;
        it9 it9Var = ct9Var.e;
        this.p = it9Var;
        int i = ct9Var.h;
        this.q = i;
        ft9 ft9Var = ct9Var.f;
        gt9 gt9Var = ct9Var.g;
        this.r = gt9Var;
        this.t = (char) 60000;
        boolean z = ct9Var.i;
        boolean z2 = ct9Var.j;
        this.s = z2;
        this.d = ct9Var.l;
        this.e = ct9Var.m;
        this.f = ct9Var.n;
        mr9 mr9Var = new mr9();
        this.o = mr9Var;
        StringBuilder sb = new StringBuilder("session created: device=");
        sb.append(Build.MANUFACTURER);
        sb.append(" ");
        sb.append(Build.MODEL);
        sb.append(", sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", output=");
        sb.append((int) it9Var.a);
        sb.append("x");
        os2.w(sb, it9Var.a, ", bitrate=", i, ", cameraMode=");
        sb.append(ft9Var);
        sb.append(", fps=");
        sb.append((int) gt9Var.a);
        sb.append(", composition=");
        sb.append(z);
        sb.append(", appendOnlyOutput=");
        sb.append(z2);
        sb.append(", facing=");
        sb.append(this.u);
        sb.append(", maxDurationMs=60000");
        mr9Var.b(sb.toString());
        jr9 jr9Var = new jr9(context2, iu5Var, it9Var, i, ft9Var, gt9Var, z, mr9Var, g88Var);
        this.l = jr9Var;
        i40 i40Var = ct9Var.k ? new i40((byte) 3) : null;
        this.n = i40Var;
        if (i40Var != null) {
            jr9Var.q1 = or9Var;
            jr9Var.r1 = i40Var;
        }
    }

    public static void E() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        une.b("RoundVideoSession must be used from the main thread");
    }

    public static long i(long j) {
        return (System.nanoTime() - j) / 1000000;
    }

    public final void A() {
        E();
        int i = this.l0;
        if (i == 10) {
            if (this.K) {
                return;
            }
            m();
            return;
        }
        if (i == 7) {
            if (this.L) {
                return;
            }
            this.L = true;
            this.o.b("release deferred: output is still finishing");
            h();
            B();
            return;
        }
        if (i != 8) {
            b();
            return;
        }
        h();
        B();
        this.l.O();
        this.K = true;
        F(10);
        t("released");
        H();
    }

    public final void B() {
        this.i.removeCallbacks(this.g0);
        this.E = false;
        e84 e84Var = this.e0;
        if (e84Var == null) {
            return;
        }
        e84Var.p0(this.k0);
        this.e0.T0(this.b);
        this.e0.h1();
        this.e0 = null;
    }

    public final void C() {
        this.i.removeCallbacks(this.g0);
        this.E = false;
        e84 e84Var = this.e0;
        if (e84Var == null) {
            return;
        }
        this.e0 = null;
        e84Var.p0(this.k0);
        e84Var.V(false);
        iu5 iu5Var = this.b;
        kv4 kv4Var = new kv4((Object) iu5Var, (Object) e84Var, (byte) 11);
        kv4 kv4Var2 = n0;
        if (kv4Var2 != null) {
            kv4Var2.run();
        }
        n0 = kv4Var;
        iu5Var.postDelayed(kv4Var, 1500L);
    }

    public final void D(File file, ds9 ds9Var, long j, long j2, boolean z, int i) {
        long nanoTime = System.nanoTime();
        mr9 mr9Var = this.o;
        StringBuilder o = qp8.o(j, "final range remux started: range=", "..");
        o.append(j2);
        o.append(", includeAudio=");
        o.append(z);
        o.append(", reason=");
        o.append(dd8.A(i));
        mr9Var.b(o.toString());
        k();
        p(this.b0, i);
        e(z);
        k();
        wa3 a = i8i.a(file, this.c0, j, j2, z, j(ds9Var));
        this.c0.g();
        i40 i40Var = this.n;
        if (i40Var != null) {
            i40Var.d(a.a * 1000, 1000 * j2);
        }
        long h = this.c0.h();
        mr9 mr9Var2 = this.o;
        StringBuilder o2 = qp8.o(h, "final range remux completed: durationMs=", ", requestedDurationMs=");
        o2.append(j2 - j);
        o2.append(", actualStartMs=");
        o2.append(a.a);
        o2.append(", mode=");
        o2.append((String) a.c);
        o2.append(", size=");
        o2.append(this.c0.a.length());
        o2.append(", elapsedMs=");
        o2.append(i(nanoTime));
        mr9Var2.b(o2.toString());
        k();
        d(this.b0, this.c0.a, h, z);
    }

    public final void F(int i) {
        int i2 = this.l0;
        this.l0 = i;
        this.o.b("state: " + dd8.B(i2) + " -> " + dd8.B(i) + ", durationMs=" + o());
        v();
    }

    public final void G(float f) {
        E();
        if (this.l0 != 3 || this.D) {
            return;
        }
        this.l.X(Math.max(0.0f, Math.min(1.0f, f)));
    }

    public final void H() {
        this.i.removeCallbacksAndMessages(null);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Bitmap) obj).recycle();
        }
        arrayList.clear();
        this.Q.clear();
        this.R = 0L;
        this.j.shutdown();
        this.k.shutdown();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I() {
        et9 et9Var;
        if (this.B != null) {
            jr9 jr9Var = this.l;
            if (jr9Var.n0 && !jr9Var.m0) {
                et9Var = this.B;
                if (et9Var != et9.a) {
                    this.m0 = this.f != null ? 3 : 1;
                    return;
                } else if (et9Var == this.v) {
                    this.m0 = this.h0 ? 2 : 1;
                    return;
                } else {
                    this.m0 = 2;
                    return;
                }
            }
        }
        et9Var = this.v;
        if (et9Var != et9.a) {
        }
    }

    public final void J(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
        Handler handler = this.i;
        js6 js6Var = this.g0;
        handler.removeCallbacks(js6Var);
        if (z) {
            handler.post(js6Var);
        }
        this.d.getClass();
        v();
    }

    public final void a() {
        et9 et9Var = et9.b;
        jr9 jr9Var = this.l;
        et9 et9Var2 = (this.B == null || !jr9Var.n0 || jr9Var.m0) ? this.v : this.B;
        byte b = 0;
        char c = 1;
        boolean z = this.z && this.m0 != 1;
        this.o.b("flash applied: enabled=" + z + ", target=" + et9Var2 + ", active=" + this.v + ", type=" + dd8.z(this.m0));
        boolean z2 = z && et9Var2 == et9.a;
        if (this.C != z2) {
            this.C = z2;
            cu5 cu5Var = this.f;
            if (cu5Var != null) {
                cu5Var.a.setScreenFlashEnabled(z2);
            }
        }
        boolean z3 = z && et9Var2 == et9Var && et9Var2 == this.v;
        Handler handler = jr9Var.n;
        if (jr9Var.V && handler != null) {
            handler.post(new yq9(jr9Var, z3, c == true ? 1 : 0));
        }
        boolean z4 = z && et9Var2 == et9Var && et9Var2 != this.v;
        Handler handler2 = jr9Var.n;
        if (!jr9Var.V || handler2 == null) {
            return;
        }
        handler2.post(new yq9(jr9Var, z4, b));
    }

    public final boolean b() {
        E();
        int i = this.l0;
        if (i == 10 || i == 8) {
            return false;
        }
        this.o.b("cancel requested: state=".concat(dd8.B(this.l0)));
        c(3, true);
        h();
        C();
        F(10);
        if (!this.J && !this.l.b0()) {
            m();
            return true;
        }
        this.J = true;
        this.H = true;
        return true;
    }

    public final boolean c(int i, boolean z) {
        synchronized (this.g) {
            ht9 ht9Var = this.b0;
            if (ht9Var != null && ht9Var.e && !z) {
                return false;
            }
            this.M = true;
            if (ht9Var != null && !ht9Var.d) {
                ht9Var.d = true;
                this.o.b("output generation invalidated: id=" + ht9Var.a + ", reason=" + dd8.A(i) + ", availableSize=" + ht9Var.c);
                this.k.execute(new us9(this, ht9Var, i, (byte) 0));
            }
            return true;
        }
    }

    public final void d(ht9 ht9Var, File file, long j, boolean z) {
        int j2 = this.c0.j();
        int i = this.c0.i();
        i40 i40Var = this.n;
        this.k.execute(new xs9(this, ht9Var, file, j, z, j2, i, i40Var == null ? null : i40Var.b(j2, i)));
    }

    public final void e(boolean z) {
        synchronized (this.g) {
            k();
            File g = g("round_video_");
            long j = this.U;
            this.U = 1 + j;
            ht9 ht9Var = new ht9(j, g);
            this.b0 = ht9Var;
            this.c0 = new ds9(g, this.p.a, z, this.s, this.o, new zs9((Object) this, (Object) ht9Var, (byte) 0));
            i40 i40Var = this.n;
            if (i40Var != null) {
                i40Var.i();
                this.c0.g = this.n;
            }
            this.o.b("output generation started: id=" + j + ", includeAudio=" + z + ", file=" + g.getName());
            this.k.execute(new yy8(this, ht9Var, g, (byte) 15));
        }
    }

    public final void f() {
        try {
            File g = g("round_video_preview_");
            this.d0 = g;
            this.V = System.nanoTime();
            this.o.b("preview snapshot started: file=" + g.getName());
            this.j.execute(new yy8(this, this.c0, g, (byte) 16));
        } catch (IOException e) {
            l(e);
        }
    }

    public final File g(String str) {
        File file = this.c;
        if (file.exists()) {
            if (!file.isDirectory()) {
                fz.c(file, "Round-video output path is not a directory: ");
                return null;
            }
        } else if (!file.mkdirs() && !file.isDirectory()) {
            fz.c(file, "Cannot create round-video output directory: ");
            return null;
        }
        return File.createTempFile(str, ".mp4", file);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h() {
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        this.z = false;
        jr9 jr9Var = this.l;
        jr9Var.X(0.0f);
        this.A = false;
        Handler handler = jr9Var.n;
        if (jr9Var.V && handler != null) {
            handler.post(new yq9(jr9Var, z, (byte) 1));
        }
        Handler handler2 = jr9Var.n;
        if (jr9Var.V && handler2 != null) {
            handler2.post(new yq9(jr9Var, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0));
        }
        if (this.C) {
            this.C = false;
            cu5 cu5Var = this.f;
            if (cu5Var != null) {
                cu5Var.a.setScreenFlashEnabled(false);
            }
        }
    }

    public final rs9 j(ds9 ds9Var) {
        byte b;
        synchronized (ds9Var) {
            b = ds9Var.u;
        }
        int j = ds9Var.j();
        int i = ds9Var.i();
        short s = this.p.a;
        int i2 = this.q;
        if (i > s) {
            i2 = (i2 * 3) / 2;
        }
        if (b <= 0) {
            b = this.r.a;
        }
        return new rs9(j, i, i2, b);
    }

    public final void k() {
        if (this.M) {
            qf6.o("Round-video operation was cancelled");
        }
    }

    public final void l(Exception exc) {
        int i = this.l0;
        if (i == 9 || i == 10) {
            return;
        }
        this.o.a("fatal error in state=".concat(dd8.B(this.l0)), exc);
        if (c(4, false)) {
            h();
            B();
            this.i.removeCallbacks(this.f0);
            ht9 ht9Var = this.b0;
            if (ht9Var != null) {
                this.k.execute(new us9(this, ht9Var, exc));
            }
            F(9);
            t("error");
            s sVar = (s) this.d.b;
            sVar.S();
            qe4.g(exc, true);
            ere ereVar = sVar.d0;
            if (ereVar != null) {
                ereVar.d(true);
            }
            sVar.d0 = null;
            if (sVar.h0) {
                sVar.h0 = false;
                sVar.W = null;
            } else {
                MediaController.x().W(false);
                if (sVar.l0) {
                    sVar.H(6);
                } else {
                    ws7.f(sVar.n).k(ws7.o2, Integer.valueOf(sVar.r));
                }
                sVar.Q(false);
            }
            if (!this.J && !this.l.b0()) {
                m();
            } else {
                this.J = true;
                this.H = true;
            }
        }
    }

    public final void m() {
        if (this.K) {
            return;
        }
        this.K = true;
        t("cancelled");
        this.j.execute(new vs9(this, (byte) 0));
        this.l.O();
        H();
    }

    public final ArrayList n(long j) {
        E();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.P;
        int size = arrayList2.size();
        if (size != 0 && j > 0) {
            Bitmap[] bitmapArr = new Bitmap[size];
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                long j2 = ((1000 * j) * i2) / size;
                while (true) {
                    int i3 = i + 1;
                    if (i3 >= size) {
                        break;
                    }
                    ArrayList arrayList3 = this.Q;
                    if (Math.abs(((Long) arrayList3.get(i3)).longValue() - j2) > Math.abs(((Long) arrayList3.get(i)).longValue() - j2)) {
                        break;
                    }
                    i = i3;
                }
                if (bitmapArr[i] == null) {
                    Bitmap bitmap = (Bitmap) arrayList2.get(i);
                    Bitmap copy = bitmap.isRecycled() ? null : bitmap.copy(Bitmap.Config.ARGB_8888, false);
                    bitmapArr[i] = copy;
                    if (copy == null) {
                        for (int i4 = 0; i4 < size; i4++) {
                            Bitmap bitmap2 = bitmapArr[i4];
                            if (bitmap2 != null) {
                                bitmap2.recycle();
                            }
                        }
                        arrayList.clear();
                        return arrayList;
                    }
                    copy.setHasAlpha(false);
                }
                arrayList.add(bitmapArr[i]);
            }
        }
        return arrayList;
    }

    public final long o() {
        E();
        if (this.l0 != 3) {
            return this.N;
        }
        return Math.min(this.t, (SystemClock.elapsedRealtime() + this.N) - this.O);
    }

    public final void p(ht9 ht9Var, int i) {
        synchronized (this.g) {
            if (ht9Var.d || ht9Var.e) {
                return;
            }
            ht9Var.d = true;
            this.o.b("output generation invalidated: id=" + ht9Var.a + ", reason=" + dd8.A(i) + ", availableSize=" + ht9Var.c);
            this.k.execute(new us9(this, ht9Var, i, (byte) 1));
        }
    }

    public final boolean q() {
        zr9 zr9Var = this.l.v;
        if (zr9Var != null) {
            return (((zr9Var.z0 != 0 && zr9Var.N0) || zr9Var.d0 != 0) && zr9Var.b2 >= 2) || SystemClock.elapsedRealtimeNanos() < zr9Var.b0;
        }
        return false;
    }

    public final boolean r() {
        int i = this.l0;
        return i == 7 || i == 8 || i == 9 || i == 10;
    }

    public final boolean s() {
        long j = this.W;
        if (j <= 0) {
            j = this.N;
        }
        return j > ((long) this.t) || this.S > 0 || this.T + 10 < j;
    }

    public final void t(String str) {
        if (this.a0) {
            return;
        }
        this.a0 = true;
        ht9 ht9Var = this.b0;
        mr9 mr9Var = this.o;
        StringBuilder p = qp8.p("session summary: terminal=", str, ", state=");
        p.append(dd8.B(this.l0));
        p.append(", durationMs=");
        p.append(o());
        p.append(", pauses=");
        p.append(this.X);
        p.append(", resumes=");
        p.append(this.Y);
        p.append(", cameraSwitches=");
        p.append(this.Z);
        p.append(", facing=");
        p.append(this.v);
        p.append(", cameraMode=");
        p.append(this.w);
        p.append(", generation=");
        p.append(ht9Var == null ? 0L : ht9Var.a);
        p.append(", availableSize=");
        p.append(ht9Var != null ? ht9Var.c : 0L);
        mr9Var.b(p.toString());
    }

    public final void u() {
        et9 et9Var = this.u;
        et9 et9Var2 = this.v;
        int i = this.m0;
        float f = this.y;
        dt9 dt9Var = new dt9(et9Var, et9Var2, i, f);
        s sVar = (s) this.d.b;
        sVar.c0 = dt9Var;
        sVar.d2.setMaxRatio(Math.min(10.0f, f));
        if (et9Var2 != null) {
            vqg.g.b(et9Var2);
        }
        if (sVar.y()) {
            sVar.b0();
        }
        sVar.a0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f8, code lost:
    
        if (r12 != r6.z0) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v() {
        int i;
        Bitmap bitmap;
        lh3 lh3Var = this.d;
        int i2 = this.l0;
        long j = this.N;
        long j2 = this.O;
        long j3 = this.t;
        boolean z = this.E;
        jt9 jt9Var = new jt9(i2, j, j2, j3, z, this.D, this.z);
        s sVar = (s) lh3Var.b;
        jt9 jt9Var2 = sVar.b0;
        int i3 = jt9Var2 == null ? 0 : jt9Var2.a;
        sVar.b0 = jt9Var;
        if (i3 == 3 && i2 != 3) {
            if (sVar.J.isAvailable()) {
                int i4 = sVar.K0;
                if (i4 > 0) {
                    int min = Math.min(i4, pm.M(240.0f));
                    Bitmap bitmap2 = sVar.J.getBitmap(min, min);
                    if (bitmap2 != null) {
                        Bitmap bitmap3 = sVar.p2;
                        if (bitmap3 != null && !bitmap3.isRecycled()) {
                            sVar.p2.recycle();
                        }
                        sVar.p2 = bitmap2;
                        sVar.q2 = SystemClock.uptimeMillis();
                        bitmap = Bitmap.createScaledBitmap(bitmap2, ws7.J2, ws7.J2, true);
                    }
                } else {
                    bitmap = sVar.J.getBitmap(ws7.J2, ws7.J2);
                }
                if (bitmap != null) {
                    try {
                        if (bitmap.getWidth() != 0 && bitmap.getHeight() != 0 && bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2) != 0) {
                            bitmap = sVar.k(bitmap);
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            Bitmap.Config config = Bitmap.Config.ARGB_8888;
                            Bitmap createBitmap = Bitmap.createBitmap(width, height, config);
                            Canvas canvas = new Canvas(createBitmap);
                            Paint paint = new Paint(2);
                            canvas.drawColor(-16777216);
                            canvas.save();
                            canvas.scale(1.4f, 1.4f, width / 2.0f, height / 2.0f);
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                            canvas.restore();
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                            if (createBitmap != bitmap) {
                                bitmap.recycle();
                                bitmap = createBitmap;
                            }
                            Utilities.stackBlurBitmap(bitmap, 15);
                            Bitmap bitmap4 = sVar.z0;
                            sVar.z0 = bitmap;
                            if (bitmap4 != null && bitmap4 != bitmap && !bitmap4.isRecycled()) {
                                bitmap4.recycle();
                            }
                            Bitmap copy = bitmap.copy(config, false);
                            if (copy != null) {
                                Utilities.e.b(new vl0(copy, (byte) 1));
                            }
                        }
                    } finally {
                        if (bitmap != sVar.z0) {
                            bitmap.recycle();
                        }
                    }
                }
            }
            ((s) lh3Var.b).m();
        }
        s sVar2 = (s) lh3Var.b;
        sVar2.A0 = Math.max(sVar2.A0, j);
        if (i2 == 6 || i2 == 2) {
            i = 3;
        } else {
            s sVar3 = (s) lh3Var.b;
            sVar3.P0 = false;
            i = 3;
            sVar3.x(i2 == 3);
        }
        s sVar4 = (s) lh3Var.b;
        if (i2 == i) {
            if (!sVar4.I0) {
                sVar4.I0 = true;
                ws7.e().k(ws7.l1, 512);
            }
            ((s) lh3Var.b).w();
            ((s) lh3Var.b).setRecordingUiFrameClockActive(true);
            ((s) lh3Var.b).d0();
            s sVar5 = (s) lh3Var.b;
            if (!sVar5.l0) {
                sVar5.l0 = true;
                ws7.f(sVar5.n).k(ws7.n2, Integer.valueOf(((s) lh3Var.b).r), Boolean.FALSE);
            }
        } else {
            sVar4.setRecordingUiFrameClockActive(false);
            s sVar6 = (s) lh3Var.b;
            if (!sVar6.P0) {
                sVar6.a(false);
            }
            ((s) lh3Var.b).H.setProgress(j / jt9Var.d);
        }
        if (i2 == 8 || i2 == 9 || i2 == 10) {
            ((s) lh3Var.b).m();
            ((s) lh3Var.b).S();
        }
        if ((i3 == 3 || i3 == 2) && i2 == 4) {
            ((s) lh3Var.b).H(2);
        }
        ((s) lh3Var.b).a0();
        ((s) lh3Var.b).e0(i2);
        if (i2 == 3) {
            ((s) lh3Var.b).b0();
            s sVar7 = (s) lh3Var.b;
            int i5 = sVar7.U1;
            if (i5 != 0 && !sVar7.X1) {
                kt9 kt9Var = sVar7.W;
                float[][] fArr = nt9.c;
                float[] fArr2 = (float[]) fArr[i5].clone();
                jr9 jr9Var = kt9Var.l;
                jr9Var.t1 = fArr2;
                zr9 zr9Var = jr9Var.v;
                if (zr9Var != null) {
                    zr9Var.j0 = fArr2;
                }
                s sVar8 = (s) lh3Var.b;
                int i6 = sVar8.U1;
                sVar8.setShownShape(i6 == 0 ? null : (float[]) fArr[i6].clone());
            }
            s sVar9 = (s) lh3Var.b;
            sVar9.I1 = false;
            sVar9.I();
        }
        s sVar10 = (s) lh3Var.b;
        if (sVar10.f0 != null && !sVar10.g0) {
            pm.h3(new bu5(sVar10, (byte) 3));
        }
        if (!z || ((s) lh3Var.b).getWindowVisibility() == 0) {
            return;
        }
        pm.h3(new bu5((s) lh3Var.b, (byte) 4));
    }

    public final void w() {
        e84 e84Var;
        E();
        if (this.l0 != 5 || (e84Var = this.e0) == null) {
            return;
        }
        e84Var.V(false);
        J(false);
        this.e0.k();
        this.d.getClass();
    }

    public final void x() {
        E();
        if (this.l0 != 3) {
            return;
        }
        this.N = o();
        this.X++;
        this.o.b("pause requested: durationMs=" + this.N);
        h();
        this.i.removeCallbacks(this.f0);
        F(4);
        boolean b0 = this.l.b0();
        this.J = b0;
        if (b0) {
            return;
        }
        l(new IllegalStateException("Unable to stop the camera segment"));
    }

    public final boolean y() {
        E();
        int i = this.l0;
        if (i != 2 && i != 6) {
            return false;
        }
        this.o.b("pause requested while starting: state=".concat(dd8.B(this.l0)));
        this.I = true;
        return true;
    }

    public final void z() {
        e84 e84Var;
        E();
        if (this.l0 != 5 || (e84Var = this.e0) == null) {
            return;
        }
        long k = e84Var.k();
        long j = this.S;
        if (k < j || k >= this.T) {
            this.e0.l1(j);
        }
        this.e0.V(true);
        J(true);
    }
}
