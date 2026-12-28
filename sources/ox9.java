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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ox9 {
    public static zx4 n0;
    public boolean A;
    public ix9 B;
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
    public final rx5 b;
    public volatile lx9 b0;
    public final File c;
    public volatile iw9 c0;
    public final mk4 d;
    public volatile File d0;
    public final gfe e;
    public ea4 e0;
    public final lx5 f;
    public final ax9 f0;
    public final bv6 g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final c50 k0;
    public final ov9 l;
    public int l0;
    public final tv9 m;
    public int m0;
    public final n40 n;
    public final rv9 o;
    public final mx9 p;
    public final int q;
    public final kx9 r;
    public final boolean s;
    public final char t;
    public ix9 u;
    public ix9 v;
    public jx9 w;
    public kx9 x;
    public float y;
    public boolean z;
    public final Object g = new Object();
    public final Matrix h = new Matrix();
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new z40((byte) 7));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new z40((byte) 8));

    public ox9(gx9 gx9Var) {
        tv9 tv9Var = new tv9();
        tv9Var.a = 0;
        tv9Var.c = (byte) 0;
        this.m = tv9Var;
        byte b = 1;
        this.l0 = 1;
        this.m0 = 1;
        this.y = 1.0f;
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.U = 1L;
        this.f0 = new ax9(this, b);
        this.g0 = new bv6(this, (byte) 26);
        p77 p77Var = new p77((Object) this, (byte) 20);
        this.k0 = new c50(this, b);
        E();
        Context context = gx9Var.a;
        Context applicationContext = context.getApplicationContext();
        Context context2 = applicationContext == null ? context : applicationContext;
        this.a = context2;
        rx5 rx5Var = gx9Var.b;
        this.b = rx5Var;
        File file = gx9Var.c;
        this.c = file == null ? context2.getCacheDir() : file;
        this.u = gx9Var.d;
        mx9 mx9Var = gx9Var.e;
        this.p = mx9Var;
        int i = gx9Var.h;
        this.q = i;
        jx9 jx9Var = gx9Var.f;
        kx9 kx9Var = gx9Var.g;
        this.r = kx9Var;
        this.t = (char) 60000;
        boolean z = gx9Var.i;
        boolean z2 = gx9Var.j;
        this.s = z2;
        this.d = gx9Var.l;
        this.e = gx9Var.m;
        this.f = gx9Var.n;
        rv9 rv9Var = new rv9();
        this.o = rv9Var;
        StringBuilder sb = new StringBuilder("session created: device=");
        sb.append(Build.MANUFACTURER);
        sb.append(" ");
        sb.append(Build.MODEL);
        sb.append(", sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", output=");
        sb.append((int) mx9Var.a);
        sb.append("x");
        du2.w(sb, mx9Var.a, ", bitrate=", i, ", cameraMode=");
        sb.append(jx9Var);
        sb.append(", fps=");
        sb.append((int) kx9Var.a);
        sb.append(", composition=");
        sb.append(z);
        sb.append(", appendOnlyOutput=");
        sb.append(z2);
        sb.append(", facing=");
        sb.append(this.u);
        sb.append(", maxDurationMs=60000");
        rv9Var.b(sb.toString());
        ov9 ov9Var = new ov9(context2, rx5Var, mx9Var, i, jx9Var, kx9Var, z, rv9Var, p77Var);
        this.l = ov9Var;
        n40 n40Var = gx9Var.k ? new n40((byte) 3) : null;
        this.n = n40Var;
        if (n40Var != null) {
            ov9Var.q1 = tv9Var;
            ov9Var.r1 = n40Var;
        }
    }

    public static void E() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        vce.b("RoundVideoSession must be used from the main thread");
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
        ea4 ea4Var = this.e0;
        if (ea4Var == null) {
            return;
        }
        ea4Var.p0(this.k0);
        this.e0.T0(this.b);
        this.e0.h1();
        this.e0 = null;
    }

    public final void C() {
        this.i.removeCallbacks(this.g0);
        this.E = false;
        ea4 ea4Var = this.e0;
        if (ea4Var == null) {
            return;
        }
        this.e0 = null;
        ea4Var.p0(this.k0);
        ea4Var.V(false);
        rx5 rx5Var = this.b;
        zx4 zx4Var = new zx4((Object) rx5Var, (Object) ea4Var, (byte) 11);
        zx4 zx4Var2 = n0;
        if (zx4Var2 != null) {
            zx4Var2.run();
        }
        n0 = zx4Var;
        rx5Var.postDelayed(zx4Var, 1500L);
    }

    public final void D(File file, iw9 iw9Var, long j, long j2, boolean z, int i) {
        long nanoTime = System.nanoTime();
        rv9 rv9Var = this.o;
        StringBuilder o = vs8.o(j, "final range remux started: range=", "..");
        o.append(j2);
        o.append(", includeAudio=");
        o.append(z);
        o.append(", reason=");
        o.append(g59.A(i));
        rv9Var.b(o.toString());
        k();
        p(this.b0, i);
        e(z);
        k();
        kc3 a = owh.a(file, this.c0, j, j2, z, j(iw9Var));
        this.c0.g();
        n40 n40Var = this.n;
        if (n40Var != null) {
            n40Var.d(a.a * 1000, 1000 * j2);
        }
        long h = this.c0.h();
        rv9 rv9Var2 = this.o;
        StringBuilder o2 = vs8.o(h, "final range remux completed: durationMs=", ", requestedDurationMs=");
        o2.append(j2 - j);
        o2.append(", actualStartMs=");
        o2.append(a.a);
        o2.append(", mode=");
        o2.append((String) a.c);
        o2.append(", size=");
        o2.append(this.c0.a.length());
        o2.append(", elapsedMs=");
        o2.append(i(nanoTime));
        rv9Var2.b(o2.toString());
        k();
        d(this.b0, this.c0.a, h, z);
    }

    public final void F(int i) {
        int i2 = this.l0;
        this.l0 = i;
        this.o.b("state: " + g59.B(i2) + " -> " + g59.B(i) + ", durationMs=" + o());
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
        ix9 ix9Var;
        if (this.B != null) {
            ov9 ov9Var = this.l;
            if (ov9Var.n0 && !ov9Var.m0) {
                ix9Var = this.B;
                if (ix9Var != ix9.a) {
                    this.m0 = this.f != null ? 3 : 1;
                    return;
                } else if (ix9Var == this.v) {
                    this.m0 = this.h0 ? 2 : 1;
                    return;
                } else {
                    this.m0 = 2;
                    return;
                }
            }
        }
        ix9Var = this.v;
        if (ix9Var != ix9.a) {
        }
    }

    public final void J(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
        Handler handler = this.i;
        bv6 bv6Var = this.g0;
        handler.removeCallbacks(bv6Var);
        if (z) {
            handler.post(bv6Var);
        }
        this.d.getClass();
        v();
    }

    public final void a() {
        ix9 ix9Var = ix9.b;
        ov9 ov9Var = this.l;
        ix9 ix9Var2 = (this.B == null || !ov9Var.n0 || ov9Var.m0) ? this.v : this.B;
        byte b = 0;
        char c = 1;
        boolean z = this.z && this.m0 != 1;
        this.o.b("flash applied: enabled=" + z + ", target=" + ix9Var2 + ", active=" + this.v + ", type=" + g59.z(this.m0));
        boolean z2 = z && ix9Var2 == ix9.a;
        if (this.C != z2) {
            this.C = z2;
            lx5 lx5Var = this.f;
            if (lx5Var != null) {
                lx5Var.a.setScreenFlashEnabled(z2);
            }
        }
        boolean z3 = z && ix9Var2 == ix9Var && ix9Var2 == this.v;
        Handler handler = ov9Var.n;
        if (ov9Var.V && handler != null) {
            handler.post(new dv9(ov9Var, z3, c == true ? 1 : 0));
        }
        boolean z4 = z && ix9Var2 == ix9Var && ix9Var2 != this.v;
        Handler handler2 = ov9Var.n;
        if (!ov9Var.V || handler2 == null) {
            return;
        }
        handler2.post(new dv9(ov9Var, z4, b));
    }

    public final boolean b() {
        E();
        int i = this.l0;
        if (i == 10 || i == 8) {
            return false;
        }
        this.o.b("cancel requested: state=".concat(g59.B(this.l0)));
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
            lx9 lx9Var = this.b0;
            if (lx9Var != null && lx9Var.e && !z) {
                return false;
            }
            this.M = true;
            if (lx9Var != null && !lx9Var.d) {
                lx9Var.d = true;
                this.o.b("output generation invalidated: id=" + lx9Var.a + ", reason=" + g59.A(i) + ", availableSize=" + lx9Var.c);
                this.k.execute(new zw9(this, lx9Var, i, (byte) 0));
            }
            return true;
        }
    }

    public final void d(lx9 lx9Var, File file, long j, boolean z) {
        int j2 = this.c0.j();
        int i = this.c0.i();
        n40 n40Var = this.n;
        this.k.execute(new cx9(this, lx9Var, file, j, z, j2, i, n40Var == null ? null : n40Var.b(j2, i)));
    }

    public final void e(boolean z) {
        synchronized (this.g) {
            k();
            File g = g("round_video_");
            long j = this.U;
            this.U = 1 + j;
            lx9 lx9Var = new lx9(j, g);
            this.b0 = lx9Var;
            this.c0 = new iw9(g, this.p.a, z, this.s, this.o, new dx9((Object) this, (Object) lx9Var, (byte) 0));
            n40 n40Var = this.n;
            if (n40Var != null) {
                n40Var.i();
                this.c0.g = this.n;
            }
            this.o.b("output generation started: id=" + j + ", includeAudio=" + z + ", file=" + g.getName());
            this.k.execute(new d89((Object) this, (Object) lx9Var, (Object) g, (byte) 13));
        }
    }

    public final void f() {
        try {
            File g = g("round_video_preview_");
            this.d0 = g;
            this.V = System.nanoTime();
            this.o.b("preview snapshot started: file=" + g.getName());
            this.j.execute(new d89((Object) this, (Object) this.c0, (Object) g, (byte) 14));
        } catch (IOException e) {
            l(e);
        }
    }

    public final File g(String str) {
        File file = this.c;
        if (file.exists()) {
            if (!file.isDirectory()) {
                jz.c(file, "Round-video output path is not a directory: ");
                return null;
            }
        } else if (!file.mkdirs() && !file.isDirectory()) {
            jz.c(file, "Cannot create round-video output directory: ");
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
        ov9 ov9Var = this.l;
        ov9Var.X(0.0f);
        this.A = false;
        Handler handler = ov9Var.n;
        if (ov9Var.V && handler != null) {
            handler.post(new dv9(ov9Var, z, (byte) 1));
        }
        Handler handler2 = ov9Var.n;
        if (ov9Var.V && handler2 != null) {
            handler2.post(new dv9(ov9Var, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0));
        }
        if (this.C) {
            this.C = false;
            lx5 lx5Var = this.f;
            if (lx5Var != null) {
                lx5Var.a.setScreenFlashEnabled(false);
            }
        }
    }

    public final ww9 j(iw9 iw9Var) {
        byte b;
        synchronized (iw9Var) {
            b = iw9Var.u;
        }
        int j = iw9Var.j();
        int i = iw9Var.i();
        short s = this.p.a;
        int i2 = this.q;
        if (i > s) {
            i2 = (i2 * 3) / 2;
        }
        if (b <= 0) {
            b = this.r.a;
        }
        return new ww9(j, i, i2, b);
    }

    public final void k() {
        if (this.M) {
            as3.d("Round-video operation was cancelled");
        }
    }

    public final void l(Exception exc) {
        int i = this.l0;
        if (i == 9 || i == 10) {
            return;
        }
        this.o.a("fatal error in state=".concat(g59.B(this.l0)), exc);
        if (c(4, false)) {
            h();
            B();
            this.i.removeCallbacks(this.f0);
            lx9 lx9Var = this.b0;
            if (lx9Var != null) {
                this.k.execute(new zw9(this, lx9Var, exc));
            }
            F(9);
            t("error");
            s sVar = (s) this.d.a;
            sVar.S();
            tg4.g(exc, true);
            gfe gfeVar = sVar.c0;
            if (gfeVar != null) {
                gfeVar.d(true);
            }
            sVar.c0 = null;
            if (sVar.g0) {
                sVar.g0 = false;
                sVar.V = null;
            } else {
                MediaController.x().W(false);
                if (sVar.k0) {
                    sVar.H(6);
                } else {
                    yv7.f(sVar.n).k(yv7.o2, Integer.valueOf(sVar.r));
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
        this.j.execute(new ax9(this, (byte) 0));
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

    public final void p(lx9 lx9Var, int i) {
        synchronized (this.g) {
            if (lx9Var.d || lx9Var.e) {
                return;
            }
            lx9Var.d = true;
            this.o.b("output generation invalidated: id=" + lx9Var.a + ", reason=" + g59.A(i) + ", availableSize=" + lx9Var.c);
            this.k.execute(new zw9(this, lx9Var, i, (byte) 1));
        }
    }

    public final boolean q() {
        ew9 ew9Var = this.l.v;
        if (ew9Var != null) {
            return (((ew9Var.z0 != 0 && ew9Var.N0) || ew9Var.d0 != 0) && ew9Var.b2 >= 2) || SystemClock.elapsedRealtimeNanos() < ew9Var.b0;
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
        lx9 lx9Var = this.b0;
        rv9 rv9Var = this.o;
        StringBuilder p = vs8.p("session summary: terminal=", str, ", state=");
        p.append(g59.B(this.l0));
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
        p.append(lx9Var == null ? 0L : lx9Var.a);
        p.append(", availableSize=");
        p.append(lx9Var != null ? lx9Var.c : 0L);
        rv9Var.b(p.toString());
    }

    public final void u() {
        ix9 ix9Var = this.u;
        ix9 ix9Var2 = this.v;
        int i = this.m0;
        float f = this.y;
        hx9 hx9Var = new hx9(ix9Var, ix9Var2, i, f);
        s sVar = (s) this.d.a;
        sVar.b0 = hx9Var;
        sVar.c2.setMaxRatio(Math.min(10.0f, f));
        if (ix9Var2 != null) {
            kfg.g.b(ix9Var2);
        }
        if (sVar.y()) {
            sVar.b0();
        }
        sVar.a0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f8, code lost:
    
        if (r12 != r6.y0) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v() {
        int i;
        Bitmap bitmap;
        mk4 mk4Var = this.d;
        int i2 = this.l0;
        long j = this.N;
        long j2 = this.O;
        long j3 = this.t;
        boolean z = this.E;
        nx9 nx9Var = new nx9(i2, j, j2, j3, z, this.D, this.z);
        s sVar = (s) mk4Var.a;
        nx9 nx9Var2 = sVar.a0;
        int i3 = nx9Var2 == null ? 0 : nx9Var2.a;
        sVar.a0 = nx9Var;
        if (i3 == 3 && i2 != 3) {
            if (sVar.I.isAvailable()) {
                int i4 = sVar.J0;
                if (i4 > 0) {
                    int min = Math.min(i4, nm.M(240.0f));
                    Bitmap bitmap2 = sVar.I.getBitmap(min, min);
                    if (bitmap2 != null) {
                        Bitmap bitmap3 = sVar.o2;
                        if (bitmap3 != null && !bitmap3.isRecycled()) {
                            sVar.o2.recycle();
                        }
                        sVar.o2 = bitmap2;
                        sVar.p2 = SystemClock.uptimeMillis();
                        bitmap = Bitmap.createScaledBitmap(bitmap2, yv7.J2, yv7.J2, true);
                    }
                } else {
                    bitmap = sVar.I.getBitmap(yv7.J2, yv7.J2);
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
                            Bitmap bitmap4 = sVar.y0;
                            sVar.y0 = bitmap;
                            if (bitmap4 != null && bitmap4 != bitmap && !bitmap4.isRecycled()) {
                                bitmap4.recycle();
                            }
                            Bitmap copy = bitmap.copy(config, false);
                            if (copy != null) {
                                Utilities.e.b(new bm0(copy, (byte) 1));
                            }
                        }
                    } finally {
                        if (bitmap != sVar.y0) {
                            bitmap.recycle();
                        }
                    }
                }
            }
            ((s) mk4Var.a).m();
        }
        s sVar2 = (s) mk4Var.a;
        sVar2.z0 = Math.max(sVar2.z0, j);
        if (i2 == 6 || i2 == 2) {
            i = 3;
        } else {
            s sVar3 = (s) mk4Var.a;
            sVar3.O0 = false;
            i = 3;
            sVar3.x(i2 == 3);
        }
        s sVar4 = (s) mk4Var.a;
        if (i2 == i) {
            if (!sVar4.H0) {
                sVar4.H0 = true;
                yv7.e().k(yv7.l1, 512);
            }
            ((s) mk4Var.a).w();
            ((s) mk4Var.a).setRecordingUiFrameClockActive(true);
            ((s) mk4Var.a).d0();
            s sVar5 = (s) mk4Var.a;
            if (!sVar5.k0) {
                sVar5.k0 = true;
                yv7.f(sVar5.n).k(yv7.n2, Integer.valueOf(((s) mk4Var.a).r), Boolean.FALSE);
            }
        } else {
            sVar4.setRecordingUiFrameClockActive(false);
            s sVar6 = (s) mk4Var.a;
            if (!sVar6.O0) {
                sVar6.a(false);
            }
            ((s) mk4Var.a).y.setProgress(j / nx9Var.d);
        }
        if (i2 == 8 || i2 == 9 || i2 == 10) {
            ((s) mk4Var.a).m();
            ((s) mk4Var.a).S();
        }
        if ((i3 == 3 || i3 == 2) && i2 == 4) {
            ((s) mk4Var.a).H(2);
        }
        ((s) mk4Var.a).a0();
        ((s) mk4Var.a).e0(i2);
        if (i2 == 3) {
            ((s) mk4Var.a).b0();
            s sVar7 = (s) mk4Var.a;
            int i5 = sVar7.T1;
            if (i5 != 0 && !sVar7.W1) {
                ox9 ox9Var = sVar7.V;
                float[][] fArr = rx9.c;
                float[] fArr2 = (float[]) fArr[i5].clone();
                ov9 ov9Var = ox9Var.l;
                ov9Var.t1 = fArr2;
                ew9 ew9Var = ov9Var.v;
                if (ew9Var != null) {
                    ew9Var.j0 = fArr2;
                }
                s sVar8 = (s) mk4Var.a;
                int i6 = sVar8.T1;
                sVar8.setShownShape(i6 == 0 ? null : (float[]) fArr[i6].clone());
            }
            s sVar9 = (s) mk4Var.a;
            sVar9.H1 = false;
            sVar9.I();
        }
        s sVar10 = (s) mk4Var.a;
        if (sVar10.e0 != null && !sVar10.f0) {
            nm.h3(new kx5(sVar10, (byte) 3));
        }
        if (!z || ((s) mk4Var.a).getWindowVisibility() == 0) {
            return;
        }
        nm.h3(new kx5((s) mk4Var.a, (byte) 4));
    }

    public final void w() {
        ea4 ea4Var;
        E();
        if (this.l0 != 5 || (ea4Var = this.e0) == null) {
            return;
        }
        ea4Var.V(false);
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
        this.o.b("pause requested while starting: state=".concat(g59.B(this.l0)));
        this.I = true;
        return true;
    }

    public final void z() {
        ea4 ea4Var;
        E();
        if (this.l0 != 5 || (ea4Var = this.e0) == null) {
            return;
        }
        long k = ea4Var.k();
        long j = this.S;
        if (k < j || k >= this.T) {
            this.e0.l1(j);
        }
        this.e0.V(true);
        J(true);
    }
}
