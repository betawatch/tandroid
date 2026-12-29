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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class iz9 {
    public static ay4 n0;
    public boolean A;
    public cz9 B;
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
    public final sx5 b;
    public volatile fz9 b0;
    public final File c;
    public volatile cy9 c0;
    public final nk4 d;
    public volatile File d0;
    public final cie e;
    public fa4 e0;
    public final mx5 f;
    public final uy9 f0;
    public final hw6 g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final c50 k0;
    public final ix9 l;
    public int l0;
    public final nx9 m;
    public int m0;
    public final n40 n;
    public final lx9 o;
    public final gz9 p;
    public final int q;
    public final ez9 r;
    public final boolean s;
    public final char t;
    public cz9 u;
    public cz9 v;
    public dz9 w;
    public ez9 x;
    public float y;
    public boolean z;
    public final Object g = new Object();
    public final Matrix h = new Matrix();
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new z40((byte) 8));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new z40((byte) 9));

    public iz9(az9 az9Var) {
        nx9 nx9Var = new nx9();
        nx9Var.a = 0;
        nx9Var.c = (byte) 0;
        this.m = nx9Var;
        byte b = 1;
        this.l0 = 1;
        this.m0 = 1;
        this.y = 1.0f;
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.U = 1L;
        this.f0 = new uy9(this, b);
        this.g0 = new hw6(this, (byte) 26);
        v87 v87Var = new v87((Object) this, (byte) 20);
        this.k0 = new c50(this, b);
        E();
        Context context = az9Var.a;
        Context applicationContext = context.getApplicationContext();
        Context context2 = applicationContext == null ? context : applicationContext;
        this.a = context2;
        sx5 sx5Var = az9Var.b;
        this.b = sx5Var;
        File file = az9Var.c;
        this.c = file == null ? context2.getCacheDir() : file;
        this.u = az9Var.d;
        gz9 gz9Var = az9Var.e;
        this.p = gz9Var;
        int i = az9Var.h;
        this.q = i;
        dz9 dz9Var = az9Var.f;
        ez9 ez9Var = az9Var.g;
        this.r = ez9Var;
        this.t = (char) 60000;
        boolean z = az9Var.i;
        boolean z2 = az9Var.j;
        this.s = z2;
        this.d = az9Var.l;
        this.e = az9Var.m;
        this.f = az9Var.n;
        lx9 lx9Var = new lx9();
        this.o = lx9Var;
        StringBuilder sb = new StringBuilder("session created: device=");
        sb.append(Build.MANUFACTURER);
        sb.append(" ");
        sb.append(Build.MODEL);
        sb.append(", sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", output=");
        sb.append((int) gz9Var.a);
        sb.append("x");
        eu2.w(sb, gz9Var.a, ", bitrate=", i, ", cameraMode=");
        sb.append(dz9Var);
        sb.append(", fps=");
        sb.append((int) ez9Var.a);
        sb.append(", composition=");
        sb.append(z);
        sb.append(", appendOnlyOutput=");
        sb.append(z2);
        sb.append(", facing=");
        sb.append(this.u);
        sb.append(", maxDurationMs=60000");
        lx9Var.b(sb.toString());
        ix9 ix9Var = new ix9(context2, sx5Var, gz9Var, i, dz9Var, ez9Var, z, lx9Var, v87Var);
        this.l = ix9Var;
        n40 n40Var = az9Var.k ? new n40((byte) 3) : null;
        this.n = n40Var;
        if (n40Var != null) {
            ix9Var.q1 = nx9Var;
            ix9Var.r1 = n40Var;
        }
    }

    public static void E() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        rfe.b("RoundVideoSession must be used from the main thread");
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
        fa4 fa4Var = this.e0;
        if (fa4Var == null) {
            return;
        }
        fa4Var.p0(this.k0);
        this.e0.T0(this.b);
        this.e0.h1();
        this.e0 = null;
    }

    public final void C() {
        this.i.removeCallbacks(this.g0);
        this.E = false;
        fa4 fa4Var = this.e0;
        if (fa4Var == null) {
            return;
        }
        this.e0 = null;
        fa4Var.p0(this.k0);
        fa4Var.V(false);
        sx5 sx5Var = this.b;
        ay4 ay4Var = new ay4((Object) sx5Var, (Object) fa4Var, (byte) 11);
        ay4 ay4Var2 = n0;
        if (ay4Var2 != null) {
            ay4Var2.run();
        }
        n0 = ay4Var;
        sx5Var.postDelayed(ay4Var, 1500L);
    }

    public final void D(File file, cy9 cy9Var, long j, long j2, boolean z, int i) {
        long nanoTime = System.nanoTime();
        lx9 lx9Var = this.o;
        StringBuilder o = nu8.o(j, "final range remux started: range=", "..");
        o.append(j2);
        o.append(", includeAudio=");
        o.append(z);
        o.append(", reason=");
        o.append(y69.A(i));
        lx9Var.b(o.toString());
        k();
        p(this.b0, i);
        e(z);
        k();
        lc3 a = g0i.a(file, this.c0, j, j2, z, j(cy9Var));
        this.c0.g();
        n40 n40Var = this.n;
        if (n40Var != null) {
            n40Var.d(a.a * 1000, 1000 * j2);
        }
        long h = this.c0.h();
        lx9 lx9Var2 = this.o;
        StringBuilder o2 = nu8.o(h, "final range remux completed: durationMs=", ", requestedDurationMs=");
        o2.append(j2 - j);
        o2.append(", actualStartMs=");
        o2.append(a.a);
        o2.append(", mode=");
        o2.append((String) a.c);
        o2.append(", size=");
        o2.append(this.c0.a.length());
        o2.append(", elapsedMs=");
        o2.append(i(nanoTime));
        lx9Var2.b(o2.toString());
        k();
        d(this.b0, this.c0.a, h, z);
    }

    public final void F(int i) {
        int i2 = this.l0;
        this.l0 = i;
        this.o.b("state: " + y69.B(i2) + " -> " + y69.B(i) + ", durationMs=" + o());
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
        cz9 cz9Var;
        if (this.B != null) {
            ix9 ix9Var = this.l;
            if (ix9Var.n0 && !ix9Var.m0) {
                cz9Var = this.B;
                if (cz9Var != cz9.a) {
                    this.m0 = this.f != null ? 3 : 1;
                    return;
                } else if (cz9Var == this.v) {
                    this.m0 = this.h0 ? 2 : 1;
                    return;
                } else {
                    this.m0 = 2;
                    return;
                }
            }
        }
        cz9Var = this.v;
        if (cz9Var != cz9.a) {
        }
    }

    public final void J(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
        Handler handler = this.i;
        hw6 hw6Var = this.g0;
        handler.removeCallbacks(hw6Var);
        if (z) {
            handler.post(hw6Var);
        }
        this.d.getClass();
        v();
    }

    public final void a() {
        cz9 cz9Var = cz9.b;
        ix9 ix9Var = this.l;
        cz9 cz9Var2 = (this.B == null || !ix9Var.n0 || ix9Var.m0) ? this.v : this.B;
        byte b = 0;
        char c = 1;
        boolean z = this.z && this.m0 != 1;
        this.o.b("flash applied: enabled=" + z + ", target=" + cz9Var2 + ", active=" + this.v + ", type=" + y69.z(this.m0));
        boolean z2 = z && cz9Var2 == cz9.a;
        if (this.C != z2) {
            this.C = z2;
            mx5 mx5Var = this.f;
            if (mx5Var != null) {
                mx5Var.a.setScreenFlashEnabled(z2);
            }
        }
        boolean z3 = z && cz9Var2 == cz9Var && cz9Var2 == this.v;
        Handler handler = ix9Var.n;
        if (ix9Var.V && handler != null) {
            handler.post(new xw9(ix9Var, z3, c == true ? 1 : 0));
        }
        boolean z4 = z && cz9Var2 == cz9Var && cz9Var2 != this.v;
        Handler handler2 = ix9Var.n;
        if (!ix9Var.V || handler2 == null) {
            return;
        }
        handler2.post(new xw9(ix9Var, z4, b));
    }

    public final boolean b() {
        E();
        int i = this.l0;
        if (i == 10 || i == 8) {
            return false;
        }
        this.o.b("cancel requested: state=".concat(y69.B(this.l0)));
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
            fz9 fz9Var = this.b0;
            if (fz9Var != null && fz9Var.e && !z) {
                return false;
            }
            this.M = true;
            if (fz9Var != null && !fz9Var.d) {
                fz9Var.d = true;
                this.o.b("output generation invalidated: id=" + fz9Var.a + ", reason=" + y69.A(i) + ", availableSize=" + fz9Var.c);
                this.k.execute(new ty9(this, fz9Var, i, (byte) 0));
            }
            return true;
        }
    }

    public final void d(fz9 fz9Var, File file, long j, boolean z) {
        int j2 = this.c0.j();
        int i = this.c0.i();
        n40 n40Var = this.n;
        this.k.execute(new wy9(this, fz9Var, file, j, z, j2, i, n40Var == null ? null : n40Var.b(j2, i)));
    }

    public final void e(boolean z) {
        synchronized (this.g) {
            k();
            File g = g("round_video_");
            long j = this.U;
            this.U = 1 + j;
            fz9 fz9Var = new fz9(j, g);
            this.b0 = fz9Var;
            this.c0 = new cy9(g, this.p.a, z, this.s, this.o, new hv9((Object) this, (Object) fz9Var, (byte) 1));
            n40 n40Var = this.n;
            if (n40Var != null) {
                n40Var.i();
                this.c0.g = this.n;
            }
            this.o.b("output generation started: id=" + j + ", includeAudio=" + z + ", file=" + g.getName());
            this.k.execute(new e49(this, fz9Var, g, (byte) 15));
        }
    }

    public final void f() {
        try {
            File g = g("round_video_preview_");
            this.d0 = g;
            this.V = System.nanoTime();
            this.o.b("preview snapshot started: file=" + g.getName());
            this.j.execute(new e49(this, this.c0, g, (byte) 16));
        } catch (IOException e) {
            l(e);
        }
    }

    public final File g(String str) {
        File file = this.c;
        if (file.exists()) {
            if (!file.isDirectory()) {
                jz.f(file, "Round-video output path is not a directory: ");
                return null;
            }
        } else if (!file.mkdirs() && !file.isDirectory()) {
            jz.f(file, "Cannot create round-video output directory: ");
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
        ix9 ix9Var = this.l;
        ix9Var.X(0.0f);
        this.A = false;
        Handler handler = ix9Var.n;
        if (ix9Var.V && handler != null) {
            handler.post(new xw9(ix9Var, z, (byte) 1));
        }
        Handler handler2 = ix9Var.n;
        if (ix9Var.V && handler2 != null) {
            handler2.post(new xw9(ix9Var, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0));
        }
        if (this.C) {
            this.C = false;
            mx5 mx5Var = this.f;
            if (mx5Var != null) {
                mx5Var.a.setScreenFlashEnabled(false);
            }
        }
    }

    public final qy9 j(cy9 cy9Var) {
        byte b;
        synchronized (cy9Var) {
            b = cy9Var.u;
        }
        int j = cy9Var.j();
        int i = cy9Var.i();
        short s = this.p.a;
        int i2 = this.q;
        if (i > s) {
            i2 = (i2 * 3) / 2;
        }
        if (b <= 0) {
            b = this.r.a;
        }
        return new qy9(j, i, i2, b);
    }

    public final void k() {
        if (this.M) {
            ej6.n("Round-video operation was cancelled");
        }
    }

    public final void l(Exception exc) {
        int i = this.l0;
        if (i == 9 || i == 10) {
            return;
        }
        this.o.a("fatal error in state=".concat(y69.B(this.l0)), exc);
        if (c(4, false)) {
            h();
            B();
            this.i.removeCallbacks(this.f0);
            fz9 fz9Var = this.b0;
            if (fz9Var != null) {
                this.k.execute(new ty9(this, fz9Var, exc));
            }
            F(9);
            t("error");
            s sVar = (s) this.d.a;
            sVar.S();
            ug4.g(exc, true);
            cie cieVar = sVar.d0;
            if (cieVar != null) {
                cieVar.d(true);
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
                    ex7.f(sVar.n).k(ex7.o2, Integer.valueOf(sVar.r));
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
        this.j.execute(new uy9(this, (byte) 0));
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

    public final void p(fz9 fz9Var, int i) {
        synchronized (this.g) {
            if (fz9Var.d || fz9Var.e) {
                return;
            }
            fz9Var.d = true;
            this.o.b("output generation invalidated: id=" + fz9Var.a + ", reason=" + y69.A(i) + ", availableSize=" + fz9Var.c);
            this.k.execute(new ty9(this, fz9Var, i, (byte) 1));
        }
    }

    public final boolean q() {
        yx9 yx9Var = this.l.v;
        if (yx9Var != null) {
            return (((yx9Var.z0 != 0 && yx9Var.N0) || yx9Var.d0 != 0) && yx9Var.b2 >= 2) || SystemClock.elapsedRealtimeNanos() < yx9Var.b0;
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
        fz9 fz9Var = this.b0;
        lx9 lx9Var = this.o;
        StringBuilder p = nu8.p("session summary: terminal=", str, ", state=");
        p.append(y69.B(this.l0));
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
        p.append(fz9Var == null ? 0L : fz9Var.a);
        p.append(", availableSize=");
        p.append(fz9Var != null ? fz9Var.c : 0L);
        lx9Var.b(p.toString());
    }

    public final void u() {
        cz9 cz9Var = this.u;
        cz9 cz9Var2 = this.v;
        int i = this.m0;
        float f = this.y;
        bz9 bz9Var = new bz9(cz9Var, cz9Var2, i, f);
        s sVar = (s) this.d.a;
        sVar.c0 = bz9Var;
        sVar.d2.setMaxRatio(Math.min(10.0f, f));
        if (cz9Var2 != null) {
            djg.g.b(cz9Var2);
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
        nk4 nk4Var = this.d;
        int i2 = this.l0;
        long j = this.N;
        long j2 = this.O;
        long j3 = this.t;
        boolean z = this.E;
        hz9 hz9Var = new hz9(i2, j, j2, j3, z, this.D, this.z);
        s sVar = (s) nk4Var.a;
        hz9 hz9Var2 = sVar.b0;
        int i3 = hz9Var2 == null ? 0 : hz9Var2.a;
        sVar.b0 = hz9Var;
        if (i3 == 3 && i2 != 3) {
            if (sVar.J.isAvailable()) {
                int i4 = sVar.K0;
                if (i4 > 0) {
                    int min = Math.min(i4, nm.M(240.0f));
                    Bitmap bitmap2 = sVar.J.getBitmap(min, min);
                    if (bitmap2 != null) {
                        Bitmap bitmap3 = sVar.p2;
                        if (bitmap3 != null && !bitmap3.isRecycled()) {
                            sVar.p2.recycle();
                        }
                        sVar.p2 = bitmap2;
                        sVar.q2 = SystemClock.uptimeMillis();
                        bitmap = Bitmap.createScaledBitmap(bitmap2, ex7.J2, ex7.J2, true);
                    }
                } else {
                    bitmap = sVar.J.getBitmap(ex7.J2, ex7.J2);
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
                                Utilities.e.b(new bm0(copy, (byte) 1));
                            }
                        }
                    } finally {
                        if (bitmap != sVar.z0) {
                            bitmap.recycle();
                        }
                    }
                }
            }
            ((s) nk4Var.a).m();
        }
        s sVar2 = (s) nk4Var.a;
        sVar2.A0 = Math.max(sVar2.A0, j);
        if (i2 == 6 || i2 == 2) {
            i = 3;
        } else {
            s sVar3 = (s) nk4Var.a;
            sVar3.P0 = false;
            i = 3;
            sVar3.x(i2 == 3);
        }
        s sVar4 = (s) nk4Var.a;
        if (i2 == i) {
            if (!sVar4.I0) {
                sVar4.I0 = true;
                ex7.e().k(ex7.l1, 512);
            }
            ((s) nk4Var.a).w();
            ((s) nk4Var.a).setRecordingUiFrameClockActive(true);
            ((s) nk4Var.a).d0();
            s sVar5 = (s) nk4Var.a;
            if (!sVar5.l0) {
                sVar5.l0 = true;
                ex7.f(sVar5.n).k(ex7.n2, Integer.valueOf(((s) nk4Var.a).r), Boolean.FALSE);
            }
        } else {
            sVar4.setRecordingUiFrameClockActive(false);
            s sVar6 = (s) nk4Var.a;
            if (!sVar6.P0) {
                sVar6.a(false);
            }
            ((s) nk4Var.a).H.setProgress(j / hz9Var.d);
        }
        if (i2 == 8 || i2 == 9 || i2 == 10) {
            ((s) nk4Var.a).m();
            ((s) nk4Var.a).S();
        }
        if ((i3 == 3 || i3 == 2) && i2 == 4) {
            ((s) nk4Var.a).H(2);
        }
        ((s) nk4Var.a).a0();
        ((s) nk4Var.a).e0(i2);
        if (i2 == 3) {
            ((s) nk4Var.a).b0();
            s sVar7 = (s) nk4Var.a;
            int i5 = sVar7.U1;
            if (i5 != 0 && !sVar7.X1) {
                iz9 iz9Var = sVar7.W;
                float[][] fArr = lz9.c;
                float[] fArr2 = (float[]) fArr[i5].clone();
                ix9 ix9Var = iz9Var.l;
                ix9Var.t1 = fArr2;
                yx9 yx9Var = ix9Var.v;
                if (yx9Var != null) {
                    yx9Var.j0 = fArr2;
                }
                s sVar8 = (s) nk4Var.a;
                int i6 = sVar8.U1;
                sVar8.setShownShape(i6 == 0 ? null : (float[]) fArr[i6].clone());
            }
            s sVar9 = (s) nk4Var.a;
            sVar9.I1 = false;
            sVar9.I();
        }
        s sVar10 = (s) nk4Var.a;
        if (sVar10.f0 != null && !sVar10.g0) {
            nm.h3(new lx5(sVar10, (byte) 3));
        }
        if (!z || ((s) nk4Var.a).getWindowVisibility() == 0) {
            return;
        }
        nm.h3(new lx5((s) nk4Var.a, (byte) 4));
    }

    public final void w() {
        fa4 fa4Var;
        E();
        if (this.l0 != 5 || (fa4Var = this.e0) == null) {
            return;
        }
        fa4Var.V(false);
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
        this.o.b("pause requested while starting: state=".concat(y69.B(this.l0)));
        this.I = true;
        return true;
    }

    public final void z() {
        fa4 fa4Var;
        E();
        if (this.l0 != 5 || (fa4Var = this.e0) == null) {
            return;
        }
        long k = fa4Var.k();
        long j = this.S;
        if (k < j || k >= this.T) {
            this.e0.l1(j);
        }
        this.e0.V(true);
        J(true);
    }
}
