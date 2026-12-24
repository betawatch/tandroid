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
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class f7a {
    public static f25 m0;
    public boolean A;
    public y6a B;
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
    public final p36 b;
    public volatile b7a b0;
    public final File c;
    public volatile z5a c0;
    public final oo4 d;
    public volatile File d0;
    public final c7a e;
    public ae4 e0;
    public final j36 f;
    public final r6a f0;
    public final kk7 g0;
    public boolean h0;
    public boolean i0;
    public final t50 j0;
    public int k0;
    public final d5a l;
    public int l0;
    public final j5a m;
    public final i5a n;
    public final g5a o;
    public final d7a p;
    public final int q;
    public final a7a r;
    public final boolean s;
    public final char t;
    public y6a u;
    public y6a v;
    public z6a w;
    public a7a x;
    public float y;
    public boolean z;
    public final Object g = new Object();
    public final Matrix h = new Matrix();
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new q50((byte) 7));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new q50((byte) 8));

    public f7a(w6a w6aVar) {
        j5a j5aVar = new j5a();
        j5aVar.a = 0;
        j5aVar.c = (byte) 0;
        this.m = j5aVar;
        byte b = 1;
        this.k0 = 1;
        this.l0 = 1;
        this.y = 1.0f;
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.U = 1L;
        this.f0 = new r6a(this, b);
        this.g0 = new kk7(this, (byte) 22);
        zp8 zp8Var = new zp8(this, (byte) 14);
        this.j0 = new t50(this, b);
        C();
        Context context = w6aVar.a;
        Context applicationContext = context.getApplicationContext();
        Context context2 = applicationContext == null ? context : applicationContext;
        this.a = context2;
        p36 p36Var = w6aVar.b;
        this.b = p36Var;
        File file = w6aVar.c;
        this.c = file == null ? context2.getCacheDir() : file;
        this.u = w6aVar.d;
        d7a d7aVar = w6aVar.e;
        this.p = d7aVar;
        int i = w6aVar.h;
        this.q = i;
        z6a z6aVar = w6aVar.f;
        a7a a7aVar = w6aVar.g;
        this.r = a7aVar;
        this.t = (char) 60000;
        boolean z = w6aVar.i;
        boolean z2 = w6aVar.j;
        this.s = z2;
        this.d = w6aVar.l;
        this.e = w6aVar.m;
        this.f = w6aVar.n;
        g5a g5aVar = new g5a();
        this.o = g5aVar;
        StringBuilder sb = new StringBuilder("session created: device=");
        sb.append(Build.MANUFACTURER);
        sb.append(" ");
        sb.append(Build.MODEL);
        sb.append(", sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", output=");
        sb.append((int) d7aVar.a);
        sb.append("x");
        ax2.w(sb, d7aVar.a, ", bitrate=", i, ", cameraMode=");
        sb.append(z6aVar);
        sb.append(", fps=");
        sb.append((int) a7aVar.a);
        sb.append(", composition=");
        sb.append(z);
        sb.append(", appendOnlyOutput=");
        sb.append(z2);
        sb.append(", facing=");
        sb.append(this.u);
        sb.append(", maxDurationMs=60000");
        g5aVar.b(sb.toString());
        d5a d5aVar = new d5a(context2, p36Var, d7aVar, i, z6aVar, a7aVar, z, g5aVar, zp8Var);
        this.l = d5aVar;
        i5a i5aVar = w6aVar.k ? new i5a() : null;
        this.n = i5aVar;
        if (i5aVar != null) {
            d5aVar.p1 = j5aVar;
            d5aVar.q1 = i5aVar;
        }
    }

    public static void C() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        w5c.h("RoundVideoSession must be used from the main thread");
    }

    public static long h(long j) {
        return (System.nanoTime() - j) / 1000000;
    }

    public final void A() {
        this.i.removeCallbacks(this.g0);
        this.E = false;
        ae4 ae4Var = this.e0;
        if (ae4Var == null) {
            return;
        }
        this.e0 = null;
        ae4Var.p0(this.j0);
        ae4Var.V(false);
        p36 p36Var = this.b;
        f25 f25Var = new f25((Object) p36Var, (Object) ae4Var, (byte) 11);
        f25 f25Var2 = m0;
        if (f25Var2 != null) {
            f25Var2.run();
        }
        m0 = f25Var;
        p36Var.postDelayed(f25Var, 1500L);
    }

    public final void B(File file, z5a z5aVar, long j, long j2, boolean z, int i) {
        long nanoTime = System.nanoTime();
        g5a g5aVar = this.o;
        StringBuilder o = j19.o(j, "final range remux started: range=", "..");
        o.append(j2);
        o.append(", includeAudio=");
        o.append(z);
        o.append(", reason=");
        o.append(dg9.A(i));
        g5aVar.b(o.toString());
        j();
        o(this.b0, i);
        e(z);
        j();
        pf3 a = pmf.a(file, this.c0, j, j2, z, i(z5aVar));
        this.c0.g();
        i5a i5aVar = this.n;
        if (i5aVar != null) {
            i5aVar.b(a.a * 1000, 1000 * j2);
        }
        long h = this.c0.h();
        g5a g5aVar2 = this.o;
        StringBuilder o2 = j19.o(h, "final range remux completed: durationMs=", ", requestedDurationMs=");
        o2.append(j2 - j);
        o2.append(", actualStartMs=");
        o2.append(a.a);
        o2.append(", mode=");
        o2.append((String) a.c);
        o2.append(", size=");
        o2.append(this.c0.a.length());
        o2.append(", elapsedMs=");
        o2.append(h(nanoTime));
        g5aVar2.b(o2.toString());
        j();
        d(this.b0, this.c0.a, h, z);
    }

    public final void D(int i) {
        int i2 = this.k0;
        this.k0 = i;
        this.o.b("state: " + dg9.B(i2) + " -> " + dg9.B(i) + ", durationMs=" + n());
        u();
    }

    public final void E(float f) {
        C();
        if (this.k0 != 3 || this.D) {
            return;
        }
        this.l.V(Math.max(0.0f, Math.min(1.0f, f)));
    }

    public final void F() {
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

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000c, code lost:
    
        if (r1.m0 == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G() {
        y6a y6aVar = this.B;
        if (y6aVar != null) {
            d5a d5aVar = this.l;
            if (d5aVar.n0) {
            }
        }
        y6aVar = this.v;
        if (y6aVar == y6a.a) {
            this.l0 = this.f != null ? 3 : 1;
        } else if (y6aVar == this.v) {
            this.l0 = this.h0 ? 2 : 1;
        } else {
            this.l0 = 2;
        }
    }

    public final void H(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
        Handler handler = this.i;
        kk7 kk7Var = this.g0;
        handler.removeCallbacks(kk7Var);
        if (z) {
            handler.post(kk7Var);
        }
        this.d.getClass();
        u();
    }

    public final void a() {
        y6a y6aVar = y6a.b;
        d5a d5aVar = this.l;
        y6a y6aVar2 = this.B;
        if (y6aVar2 == null || !d5aVar.n0 || d5aVar.m0) {
            y6aVar2 = this.v;
        }
        byte b = 0;
        char c = 1;
        boolean z = this.z && this.l0 != 1;
        this.o.b("flash applied: enabled=" + z + ", target=" + y6aVar2 + ", active=" + this.v + ", type=" + dg9.z(this.l0));
        boolean z2 = z && y6aVar2 == y6a.a;
        if (this.C != z2) {
            this.C = z2;
            j36 j36Var = this.f;
            if (j36Var != null) {
                j36Var.a.setScreenFlashEnabled(z2);
            }
        }
        boolean z3 = z && y6aVar2 == y6aVar && y6aVar2 == this.v;
        Handler handler = d5aVar.n;
        if (d5aVar.V && handler != null) {
            handler.post(new s4a(d5aVar, z3, c == true ? 1 : 0));
        }
        boolean z4 = z && y6aVar2 == y6aVar && y6aVar2 != this.v;
        Handler handler2 = d5aVar.n;
        if (!d5aVar.V || handler2 == null) {
            return;
        }
        handler2.post(new s4a(d5aVar, z4, b));
    }

    public final boolean b() {
        C();
        int i = this.k0;
        if (i == 10 || i == 8) {
            return false;
        }
        this.o.b("cancel requested: state=".concat(dg9.B(this.k0)));
        c(3, true);
        g();
        A();
        D(10);
        if (!this.J && !this.l.Z()) {
            l();
            return true;
        }
        this.J = true;
        this.H = true;
        return true;
    }

    public final boolean c(int i, boolean z) {
        synchronized (this.g) {
            b7a b7aVar = this.b0;
            if (b7aVar != null && b7aVar.e && !z) {
                return false;
            }
            this.M = true;
            if (b7aVar != null && !b7aVar.d) {
                b7aVar.d = true;
                this.o.b("output generation invalidated: id=" + b7aVar.a + ", reason=" + dg9.A(i) + ", availableSize=" + b7aVar.c);
                this.k.execute(new q6a(this, b7aVar, i, (byte) 0));
            }
            return true;
        }
    }

    public final void d(b7a b7aVar, File file, long j, boolean z) {
        int j2 = this.c0.j();
        int i = this.c0.i();
        i5a i5aVar = this.n;
        this.k.execute(new t6a(this, b7aVar, file, j, z, j2, i, i5aVar == null ? null : i5aVar.a(j2, i)));
    }

    public final void e(boolean z) {
        synchronized (this.g) {
            j();
            File f = f("round_video_");
            long j = this.U;
            this.U = 1 + j;
            b7a b7aVar = new b7a(j, f);
            this.b0 = b7aVar;
            this.c0 = new z5a(f, this.p.a, z, this.s, this.o, new ol8((Object) this, (Object) b7aVar, (byte) 29));
            i5a i5aVar = this.n;
            if (i5aVar != null) {
                i5aVar.f();
                this.c0.g = this.n;
            }
            this.o.b("output generation started: id=" + j + ", includeAudio=" + z + ", file=" + f.getName());
            this.k.execute(new dd9(this, b7aVar, f, (byte) 14));
        }
    }

    public final File f(String str) {
        File file = this.c;
        if (file.exists()) {
            if (!file.isDirectory()) {
                a00.b(file, "Round-video output path is not a directory: ");
                return null;
            }
        } else if (!file.mkdirs() && !file.isDirectory()) {
            a00.b(file, "Cannot create round-video output directory: ");
            return null;
        }
        return File.createTempFile(str, ".mp4", file);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g() {
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        this.z = false;
        d5a d5aVar = this.l;
        d5aVar.V(0.0f);
        this.A = false;
        Handler handler = d5aVar.n;
        if (d5aVar.V && handler != null) {
            handler.post(new s4a(d5aVar, z, (byte) 1));
        }
        Handler handler2 = d5aVar.n;
        if (d5aVar.V && handler2 != null) {
            handler2.post(new s4a(d5aVar, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0));
        }
        if (this.C) {
            this.C = false;
            j36 j36Var = this.f;
            if (j36Var != null) {
                j36Var.a.setScreenFlashEnabled(false);
            }
        }
    }

    public final n6a i(z5a z5aVar) {
        byte b;
        synchronized (z5aVar) {
            b = z5aVar.u;
        }
        int j = z5aVar.j();
        int i = z5aVar.i();
        short s = this.p.a;
        int i2 = this.q;
        if (i > s) {
            i2 = (i2 * 3) / 2;
        }
        if (b <= 0) {
            b = this.r.a;
        }
        return new n6a(j, i, i2, b);
    }

    public final void j() {
        if (this.M) {
            wo6.o("Round-video operation was cancelled");
        }
    }

    public final void k(Exception exc) {
        int i = this.k0;
        if (i == 9 || i == 10) {
            return;
        }
        this.o.a("fatal error in state=".concat(dg9.B(this.k0)), exc);
        if (c(4, false)) {
            g();
            z();
            this.i.removeCallbacks(this.f0);
            b7a b7aVar = this.b0;
            if (b7aVar != null) {
                this.k.execute(new q6a(this, b7aVar, exc));
            }
            D(9);
            s("error");
            s sVar = (s) this.d.b;
            sVar.P();
            tk4.g(exc, true);
            p4c p4cVar = sVar.c0;
            if (p4cVar != null) {
                p4cVar.d(true);
            }
            sVar.c0 = null;
            if (sVar.g0) {
                sVar.g0 = false;
                sVar.V = null;
            } else {
                MediaController.x().W(false);
                if (sVar.k0) {
                    sVar.E(6);
                } else {
                    j38.f(sVar.n).k(j38.o2, Integer.valueOf(sVar.r));
                }
                sVar.N(false);
            }
            if (!this.J && !this.l.Z()) {
                l();
            } else {
                this.J = true;
                this.H = true;
            }
        }
    }

    public final void l() {
        if (this.K) {
            return;
        }
        this.K = true;
        s("cancelled");
        this.j.execute(new r6a(this, (byte) 0));
        this.l.M();
        F();
    }

    public final ArrayList m(long j) {
        C();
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

    public final long n() {
        C();
        if (this.k0 != 3) {
            return this.N;
        }
        return Math.min(this.t, (SystemClock.elapsedRealtime() + this.N) - this.O);
    }

    public final void o(b7a b7aVar, int i) {
        synchronized (this.g) {
            if (b7aVar.d || b7aVar.e) {
                return;
            }
            b7aVar.d = true;
            this.o.b("output generation invalidated: id=" + b7aVar.a + ", reason=" + dg9.A(i) + ", availableSize=" + b7aVar.c);
            this.k.execute(new q6a(this, b7aVar, i, (byte) 1));
        }
    }

    public final boolean p() {
        v5a v5aVar = this.l.v;
        if (v5aVar != null) {
            return (((v5aVar.z0 != 0 && v5aVar.N0) || v5aVar.d0 != 0) && v5aVar.a2 >= 2) || SystemClock.elapsedRealtimeNanos() < v5aVar.b0;
        }
        return false;
    }

    public final boolean q() {
        int i = this.k0;
        return i == 7 || i == 8 || i == 9 || i == 10;
    }

    public final boolean r() {
        long j = this.W;
        if (j <= 0) {
            j = this.N;
        }
        return j > ((long) this.t) || this.S > 0 || this.T + 10 < j;
    }

    public final void s(String str) {
        if (this.a0) {
            return;
        }
        this.a0 = true;
        b7a b7aVar = this.b0;
        g5a g5aVar = this.o;
        StringBuilder p = j19.p("session summary: terminal=", str, ", state=");
        p.append(dg9.B(this.k0));
        p.append(", durationMs=");
        p.append(n());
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
        p.append(b7aVar == null ? 0L : b7aVar.a);
        p.append(", availableSize=");
        p.append(b7aVar != null ? b7aVar.c : 0L);
        g5aVar.b(p.toString());
    }

    public final void t() {
        y6a y6aVar = this.u;
        y6a y6aVar2 = this.v;
        int i = this.l0;
        float f = this.y;
        x6a x6aVar = new x6a(y6aVar, y6aVar2, i, f);
        s sVar = (s) this.d.b;
        sVar.b0 = x6aVar;
        sVar.Z1.setMaxRatio(Math.min(10.0f, f));
        if (y6aVar2 != null) {
            s5e.g.b(y6aVar2);
        }
        sVar.X();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f8, code lost:
    
        if (r12 != r6.y0) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u() {
        int i;
        Bitmap bitmap;
        oo4 oo4Var = this.d;
        int i2 = this.k0;
        long j = this.N;
        long j2 = this.O;
        long j3 = this.t;
        boolean z = this.E;
        e7a e7aVar = new e7a(i2, j, j2, j3, z, this.D, this.z);
        s sVar = (s) oo4Var.b;
        e7a e7aVar2 = sVar.a0;
        int i3 = e7aVar2 == null ? 0 : e7aVar2.a;
        sVar.a0 = e7aVar;
        if (i3 == 3 && i2 != 3 && sVar.I.isAvailable()) {
            int i4 = sVar.J0;
            if (i4 > 0) {
                int min = Math.min(i4, cn.M(240.0f));
                Bitmap bitmap2 = sVar.I.getBitmap(min, min);
                if (bitmap2 != null) {
                    Bitmap bitmap3 = sVar.l2;
                    if (bitmap3 != null && !bitmap3.isRecycled()) {
                        sVar.l2.recycle();
                    }
                    sVar.l2 = bitmap2;
                    sVar.m2 = SystemClock.uptimeMillis();
                    bitmap = Bitmap.createScaledBitmap(bitmap2, j38.J2, j38.J2, true);
                }
            } else {
                bitmap = sVar.I.getBitmap(j38.J2, j38.J2);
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
                            Utilities.e.b(new bn0(copy, (byte) 1));
                        }
                    }
                } finally {
                    if (bitmap != sVar.y0) {
                        bitmap.recycle();
                    }
                }
            }
        }
        s sVar2 = (s) oo4Var.b;
        sVar2.z0 = Math.max(sVar2.z0, j);
        if (i2 == 6 || i2 == 2) {
            i = 3;
        } else {
            s sVar3 = (s) oo4Var.b;
            sVar3.O0 = false;
            i = 3;
            sVar3.x(i2 == 3);
        }
        s sVar4 = (s) oo4Var.b;
        if (i2 == i) {
            if (!sVar4.H0) {
                sVar4.H0 = true;
                j38.e().k(j38.l1, 512);
            }
            ((s) oo4Var.b).w();
            ((s) oo4Var.b).setRecordingUiFrameClockActive(true);
            ((s) oo4Var.b).a0();
            s sVar5 = (s) oo4Var.b;
            if (!sVar5.k0) {
                sVar5.k0 = true;
                j38.f(sVar5.n).k(j38.n2, Integer.valueOf(((s) oo4Var.b).r), Boolean.FALSE);
            }
        } else {
            sVar4.setRecordingUiFrameClockActive(false);
            s sVar6 = (s) oo4Var.b;
            if (!sVar6.O0) {
                sVar6.a(false);
            }
            ((s) oo4Var.b).y.setProgress(j / e7aVar.d);
        }
        if (i2 == 8 || i2 == 9 || i2 == 10) {
            ((s) oo4Var.b).m();
            ((s) oo4Var.b).P();
        }
        if (i3 == 3 && i2 == 4) {
            ((s) oo4Var.b).E(2);
        }
        ((s) oo4Var.b).X();
        ((s) oo4Var.b).b0(i2);
        if (i2 == 3) {
            ((s) oo4Var.b).Y();
            s sVar7 = (s) oo4Var.b;
            int i5 = sVar7.Q1;
            if (i5 != 0 && !sVar7.T1) {
                f7a f7aVar = sVar7.V;
                float[][] fArr = i7a.c;
                float[] fArr2 = (float[]) fArr[i5].clone();
                d5a d5aVar = f7aVar.l;
                d5aVar.s1 = fArr2;
                v5a v5aVar = d5aVar.v;
                if (v5aVar != null) {
                    v5aVar.j0 = fArr2;
                }
                s sVar8 = (s) oo4Var.b;
                int i6 = sVar8.Q1;
                sVar8.setShownShape(i6 == 0 ? null : (float[]) fArr[i6].clone());
            }
            s sVar9 = (s) oo4Var.b;
            sVar9.E1 = false;
            sVar9.F();
        }
        s sVar10 = (s) oo4Var.b;
        if (sVar10.e0 != null && !sVar10.f0) {
            cn.g3(new i36(sVar10, (byte) 3));
        }
        if (!z || ((s) oo4Var.b).getWindowVisibility() == 0) {
            return;
        }
        cn.g3(new i36((s) oo4Var.b, (byte) 4));
    }

    public final void v() {
        ae4 ae4Var;
        C();
        if (this.k0 != 5 || (ae4Var = this.e0) == null) {
            return;
        }
        ae4Var.V(false);
        H(false);
        this.e0.k();
        this.d.getClass();
    }

    public final void w() {
        C();
        if (this.k0 != 3) {
            return;
        }
        this.N = n();
        this.X++;
        this.o.b("pause requested: durationMs=" + this.N);
        g();
        this.i.removeCallbacks(this.f0);
        D(4);
        boolean Z = this.l.Z();
        this.J = Z;
        if (Z) {
            return;
        }
        k(new IllegalStateException("Unable to stop the camera segment"));
    }

    public final void x() {
        ae4 ae4Var;
        C();
        if (this.k0 != 5 || (ae4Var = this.e0) == null) {
            return;
        }
        long k = ae4Var.k();
        long j = this.S;
        if (k < j || k >= this.T) {
            this.e0.l1(j);
        }
        this.e0.V(true);
        H(true);
    }

    public final void y() {
        C();
        int i = this.k0;
        if (i == 10) {
            if (this.K) {
                return;
            }
            l();
            return;
        }
        if (i == 7) {
            if (this.L) {
                return;
            }
            this.L = true;
            this.o.b("release deferred: output is still finishing");
            g();
            z();
            return;
        }
        if (i != 8) {
            b();
            return;
        }
        g();
        z();
        this.l.M();
        this.K = true;
        D(10);
        s("released");
        F();
    }

    public final void z() {
        this.i.removeCallbacks(this.g0);
        this.E = false;
        ae4 ae4Var = this.e0;
        if (ae4Var == null) {
            return;
        }
        ae4Var.p0(this.j0);
        this.e0.T0(this.b);
        this.e0.h1();
        this.e0 = null;
    }
}
