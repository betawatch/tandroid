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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class r5a {
    public static a15 m0;
    public boolean A;
    public k5a B;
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
    public final i26 b;
    public volatile n5a b0;
    public final File c;
    public volatile k4a c0;
    public final kn4 d;
    public volatile File d0;
    public final o5a e;
    public vc4 e0;
    public final c26 f;
    public final c5a f0;
    public final zi7 g0;
    public boolean h0;
    public boolean i0;
    public final t40 j0;
    public int k0;
    public final o3a l;
    public int l0;
    public final u3a m;
    public final t3a n;
    public final r3a o;
    public final p5a p;
    public final int q;
    public final m5a r;
    public final boolean s;
    public final char t;
    public k5a u;
    public k5a v;
    public l5a w;
    public m5a x;
    public float y;
    public boolean z;
    public final Object g = new Object();
    public final Matrix h = new Matrix();
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new q40((byte) 7));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new q40((byte) 8));

    public r5a(i5a i5aVar) {
        u3a u3aVar = new u3a();
        u3aVar.a = 0;
        u3aVar.c = (byte) 0;
        this.m = u3aVar;
        byte b = 1;
        this.k0 = 1;
        this.l0 = 1;
        this.y = 1.0f;
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.U = 1L;
        this.f0 = new c5a(this, b);
        this.g0 = new zi7(this, (byte) 22);
        pf9 pf9Var = new pf9((Object) this, (byte) 6);
        this.j0 = new t40(this, b);
        C();
        Context context = i5aVar.a;
        Context applicationContext = context.getApplicationContext();
        Context context2 = applicationContext == null ? context : applicationContext;
        this.a = context2;
        i26 i26Var = i5aVar.b;
        this.b = i26Var;
        File file = i5aVar.c;
        this.c = file == null ? context2.getCacheDir() : file;
        this.u = i5aVar.d;
        p5a p5aVar = i5aVar.e;
        this.p = p5aVar;
        int i = i5aVar.h;
        this.q = i;
        l5a l5aVar = i5aVar.f;
        m5a m5aVar = i5aVar.g;
        this.r = m5aVar;
        this.t = (char) 60000;
        boolean z = i5aVar.i;
        boolean z2 = i5aVar.j;
        this.s = z2;
        this.d = i5aVar.l;
        this.e = i5aVar.m;
        this.f = i5aVar.n;
        r3a r3aVar = new r3a();
        this.o = r3aVar;
        StringBuilder sb = new StringBuilder("session created: device=");
        sb.append(Build.MANUFACTURER);
        sb.append(" ");
        sb.append(Build.MODEL);
        sb.append(", sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", output=");
        sb.append((int) p5aVar.a);
        sb.append("x");
        xv2.w(sb, p5aVar.a, ", bitrate=", i, ", cameraMode=");
        sb.append(l5aVar);
        sb.append(", fps=");
        sb.append((int) m5aVar.a);
        sb.append(", composition=");
        sb.append(z);
        sb.append(", appendOnlyOutput=");
        sb.append(z2);
        sb.append(", facing=");
        sb.append(this.u);
        sb.append(", maxDurationMs=60000");
        r3aVar.b(sb.toString());
        o3a o3aVar = new o3a(context2, i26Var, p5aVar, i, l5aVar, m5aVar, z, r3aVar, pf9Var);
        this.l = o3aVar;
        t3a t3aVar = i5aVar.k ? new t3a() : null;
        this.n = t3aVar;
        if (t3aVar != null) {
            o3aVar.p1 = u3aVar;
            o3aVar.q1 = t3aVar;
        }
    }

    public static void C() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        wzb.b("RoundVideoSession must be used from the main thread");
    }

    public static long h(long j) {
        return (System.nanoTime() - j) / 1000000;
    }

    public final void A() {
        this.i.removeCallbacks(this.g0);
        this.E = false;
        vc4 vc4Var = this.e0;
        if (vc4Var == null) {
            return;
        }
        this.e0 = null;
        vc4Var.p0(this.j0);
        vc4Var.V(false);
        i26 i26Var = this.b;
        a15 a15Var = new a15((Object) i26Var, (Object) vc4Var, (byte) 11);
        a15 a15Var2 = m0;
        if (a15Var2 != null) {
            a15Var2.run();
        }
        m0 = a15Var;
        i26Var.postDelayed(a15Var, 1500L);
    }

    public final void B(File file, k4a k4aVar, long j, long j2, boolean z, int i) {
        long nanoTime = System.nanoTime();
        r3a r3aVar = this.o;
        StringBuilder o = wz8.o(j, "final range remux started: range=", "..");
        o.append(j2);
        o.append(", includeAudio=");
        o.append(z);
        o.append(", reason=");
        o.append(le9.A(i));
        r3aVar.b(o.toString());
        j();
        o(this.b0, i);
        e(z);
        j();
        le3 a = ckf.a(file, this.c0, j, j2, z, i(k4aVar));
        this.c0.g();
        t3a t3aVar = this.n;
        if (t3aVar != null) {
            t3aVar.b(a.a * 1000, 1000 * j2);
        }
        long h = this.c0.h();
        r3a r3aVar2 = this.o;
        StringBuilder o2 = wz8.o(h, "final range remux completed: durationMs=", ", requestedDurationMs=");
        o2.append(j2 - j);
        o2.append(", actualStartMs=");
        o2.append(a.a);
        o2.append(", mode=");
        o2.append((String) a.c);
        o2.append(", size=");
        o2.append(this.c0.a.length());
        o2.append(", elapsedMs=");
        o2.append(h(nanoTime));
        r3aVar2.b(o2.toString());
        j();
        d(this.b0, this.c0.a, h, z);
    }

    public final void D(int i) {
        int i2 = this.k0;
        this.k0 = i;
        this.o.b("state: " + le9.B(i2) + " -> " + le9.B(i) + ", durationMs=" + n());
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
        k5a k5aVar = this.B;
        if (k5aVar != null) {
            o3a o3aVar = this.l;
            if (o3aVar.n0) {
            }
        }
        k5aVar = this.v;
        if (k5aVar == k5a.a) {
            this.l0 = this.f != null ? 3 : 1;
        } else if (k5aVar == this.v) {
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
        zi7 zi7Var = this.g0;
        handler.removeCallbacks(zi7Var);
        if (z) {
            handler.post(zi7Var);
        }
        this.d.getClass();
        u();
    }

    public final void a() {
        k5a k5aVar = k5a.b;
        o3a o3aVar = this.l;
        k5a k5aVar2 = this.B;
        if (k5aVar2 == null || !o3aVar.n0 || o3aVar.m0) {
            k5aVar2 = this.v;
        }
        byte b = 0;
        char c = 1;
        boolean z = this.z && this.l0 != 1;
        this.o.b("flash applied: enabled=" + z + ", target=" + k5aVar2 + ", active=" + this.v + ", type=" + le9.z(this.l0));
        boolean z2 = z && k5aVar2 == k5a.a;
        if (this.C != z2) {
            this.C = z2;
            c26 c26Var = this.f;
            if (c26Var != null) {
                c26Var.a.setScreenFlashEnabled(z2);
            }
        }
        boolean z3 = z && k5aVar2 == k5aVar && k5aVar2 == this.v;
        Handler handler = o3aVar.n;
        if (o3aVar.V && handler != null) {
            handler.post(new d3a(o3aVar, z3, c == true ? 1 : 0));
        }
        boolean z4 = z && k5aVar2 == k5aVar && k5aVar2 != this.v;
        Handler handler2 = o3aVar.n;
        if (!o3aVar.V || handler2 == null) {
            return;
        }
        handler2.post(new d3a(o3aVar, z4, b));
    }

    public final boolean b() {
        C();
        int i = this.k0;
        if (i == 10 || i == 8) {
            return false;
        }
        this.o.b("cancel requested: state=".concat(le9.B(this.k0)));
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
            n5a n5aVar = this.b0;
            if (n5aVar != null && n5aVar.e && !z) {
                return false;
            }
            this.M = true;
            if (n5aVar != null && !n5aVar.d) {
                n5aVar.d = true;
                this.o.b("output generation invalidated: id=" + n5aVar.a + ", reason=" + le9.A(i) + ", availableSize=" + n5aVar.c);
                this.k.execute(new b5a(this, n5aVar, i, (byte) 0));
            }
            return true;
        }
    }

    public final void d(n5a n5aVar, File file, long j, boolean z) {
        int i = this.c0.i();
        t3a t3aVar = this.n;
        this.k.execute(new f5a(this, n5aVar, file, j, z, i, t3aVar == null ? null : t3aVar.a(i)));
    }

    public final void e(boolean z) {
        synchronized (this.g) {
            j();
            File f = f("round_video_");
            long j = this.U;
            this.U = 1 + j;
            n5a n5aVar = new n5a(j, f);
            this.b0 = n5aVar;
            this.c0 = new k4a(f, this.p.a, z, this.s, this.o, new kk8((Object) this, (Object) n5aVar, (byte) 28));
            t3a t3aVar = this.n;
            if (t3aVar != null) {
                t3aVar.f();
                this.c0.g = this.n;
            }
            this.o.b("output generation started: id=" + j + ", includeAudio=" + z + ", file=" + f.getName());
            this.k.execute(new es9(this, n5aVar, f, (byte) 9));
        }
    }

    public final File f(String str) {
        File file = this.c;
        if (file.exists()) {
            if (!file.isDirectory()) {
                wg.e(file, "Round-video output path is not a directory: ");
                return null;
            }
        } else if (!file.mkdirs() && !file.isDirectory()) {
            wg.e(file, "Cannot create round-video output directory: ");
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
        o3a o3aVar = this.l;
        o3aVar.V(0.0f);
        this.A = false;
        Handler handler = o3aVar.n;
        if (o3aVar.V && handler != null) {
            handler.post(new d3a(o3aVar, z, (byte) 1));
        }
        Handler handler2 = o3aVar.n;
        if (o3aVar.V && handler2 != null) {
            handler2.post(new d3a(o3aVar, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0));
        }
        if (this.C) {
            this.C = false;
            c26 c26Var = this.f;
            if (c26Var != null) {
                c26Var.a.setScreenFlashEnabled(false);
            }
        }
    }

    public final y4a i(k4a k4aVar) {
        byte b;
        synchronized (k4aVar) {
            b = k4aVar.u;
        }
        int i = k4aVar.i();
        short s = this.p.a;
        int i2 = this.q;
        if (i > s) {
            i2 = (i2 * 3) / 2;
        }
        if (b <= 0) {
            b = this.r.a;
        }
        return new y4a(i, i2, b);
    }

    public final void j() {
        if (this.M) {
            nn6.o("Round-video operation was cancelled");
        }
    }

    public final void k(Exception exc) {
        int i = this.k0;
        if (i == 9 || i == 10) {
            return;
        }
        this.o.a("fatal error in state=".concat(le9.B(this.k0)), exc);
        if (c(4, false)) {
            g();
            z();
            this.i.removeCallbacks(this.f0);
            n5a n5aVar = this.b0;
            if (n5aVar != null) {
                this.k.execute(new b5a(this, n5aVar, exc));
            }
            D(9);
            s("error");
            s sVar = (s) this.d.a;
            sVar.P();
            pj4.g(exc, true);
            o2c o2cVar = sVar.c0;
            if (o2cVar != null) {
                o2cVar.d(true);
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
                    v18.f(sVar.n).k(v18.o2, Integer.valueOf(sVar.r));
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
        this.j.execute(new c5a(this, (byte) 0));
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

    public final void o(n5a n5aVar, int i) {
        synchronized (this.g) {
            if (n5aVar.d || n5aVar.e) {
                return;
            }
            n5aVar.d = true;
            this.o.b("output generation invalidated: id=" + n5aVar.a + ", reason=" + le9.A(i) + ", availableSize=" + n5aVar.c);
            this.k.execute(new b5a(this, n5aVar, i, (byte) 1));
        }
    }

    public final boolean p() {
        g4a g4aVar = this.l.v;
        if (g4aVar != null) {
            return (((g4aVar.z0 != 0 && g4aVar.N0) || g4aVar.d0 != 0) && g4aVar.Z1 >= 2) || SystemClock.elapsedRealtimeNanos() < g4aVar.b0;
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
        n5a n5aVar = this.b0;
        r3a r3aVar = this.o;
        StringBuilder p = wz8.p("session summary: terminal=", str, ", state=");
        p.append(le9.B(this.k0));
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
        p.append(n5aVar == null ? 0L : n5aVar.a);
        p.append(", availableSize=");
        p.append(n5aVar != null ? n5aVar.c : 0L);
        r3aVar.b(p.toString());
    }

    public final void t() {
        k5a k5aVar = this.u;
        k5a k5aVar2 = this.v;
        int i = this.l0;
        float f = this.y;
        j5a j5aVar = new j5a(k5aVar, k5aVar2, i, f);
        s sVar = (s) this.d.a;
        sVar.b0 = j5aVar;
        sVar.Z1.setMaxRatio(Math.min(10.0f, f));
        if (k5aVar2 != null) {
            d3e.g.b(k5aVar2);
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
        kn4 kn4Var = this.d;
        int i2 = this.k0;
        long j = this.N;
        long j2 = this.O;
        long j3 = this.t;
        boolean z = this.E;
        q5a q5aVar = new q5a(i2, j, j2, j3, z, this.D, this.z);
        s sVar = (s) kn4Var.a;
        q5a q5aVar2 = sVar.a0;
        int i3 = q5aVar2 == null ? 0 : q5aVar2.a;
        sVar.a0 = q5aVar;
        if (i3 == 3 && i2 != 3 && sVar.I.isAvailable()) {
            int i4 = sVar.J0;
            if (i4 > 0) {
                int min = Math.min(i4, cm.M(240.0f));
                Bitmap bitmap2 = sVar.I.getBitmap(min, min);
                if (bitmap2 != null) {
                    Bitmap bitmap3 = sVar.l2;
                    if (bitmap3 != null && !bitmap3.isRecycled()) {
                        sVar.l2.recycle();
                    }
                    sVar.l2 = bitmap2;
                    sVar.m2 = SystemClock.uptimeMillis();
                    bitmap = Bitmap.createScaledBitmap(bitmap2, v18.J2, v18.J2, true);
                }
            } else {
                bitmap = sVar.I.getBitmap(v18.J2, v18.J2);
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
                            Utilities.e.b(new am0(copy, (byte) 1));
                        }
                    }
                } finally {
                    if (bitmap != sVar.y0) {
                        bitmap.recycle();
                    }
                }
            }
        }
        s sVar2 = (s) kn4Var.a;
        sVar2.z0 = Math.max(sVar2.z0, j);
        if (i2 == 6 || i2 == 2) {
            i = 3;
        } else {
            s sVar3 = (s) kn4Var.a;
            sVar3.O0 = false;
            i = 3;
            sVar3.x(i2 == 3);
        }
        s sVar4 = (s) kn4Var.a;
        if (i2 == i) {
            if (!sVar4.H0) {
                sVar4.H0 = true;
                v18.e().k(v18.l1, 512);
            }
            ((s) kn4Var.a).w();
            ((s) kn4Var.a).setRecordingUiFrameClockActive(true);
            ((s) kn4Var.a).a0();
            s sVar5 = (s) kn4Var.a;
            if (!sVar5.k0) {
                sVar5.k0 = true;
                v18.f(sVar5.n).k(v18.n2, Integer.valueOf(((s) kn4Var.a).r), Boolean.FALSE);
            }
        } else {
            sVar4.setRecordingUiFrameClockActive(false);
            s sVar6 = (s) kn4Var.a;
            if (!sVar6.O0) {
                sVar6.a(false);
            }
            ((s) kn4Var.a).y.setProgress(j / q5aVar.d);
        }
        if (i2 == 8 || i2 == 9 || i2 == 10) {
            ((s) kn4Var.a).m();
            ((s) kn4Var.a).P();
        }
        if (i3 == 3 && i2 == 4) {
            ((s) kn4Var.a).E(2);
        }
        ((s) kn4Var.a).X();
        ((s) kn4Var.a).b0(i2);
        if (i2 == 3) {
            ((s) kn4Var.a).Y();
            s sVar7 = (s) kn4Var.a;
            int i5 = sVar7.Q1;
            if (i5 != 0 && !sVar7.T1) {
                r5a r5aVar = sVar7.V;
                float[][] fArr = u5a.c;
                float[] fArr2 = (float[]) fArr[i5].clone();
                o3a o3aVar = r5aVar.l;
                o3aVar.s1 = fArr2;
                g4a g4aVar = o3aVar.v;
                if (g4aVar != null) {
                    g4aVar.j0 = fArr2;
                }
                s sVar8 = (s) kn4Var.a;
                int i6 = sVar8.Q1;
                sVar8.setShownShape(i6 == 0 ? null : (float[]) fArr[i6].clone());
            }
            s sVar9 = (s) kn4Var.a;
            sVar9.E1 = false;
            sVar9.F();
        }
        s sVar10 = (s) kn4Var.a;
        if (sVar10.e0 != null && !sVar10.f0) {
            cm.f3(new b26(sVar10, (byte) 3));
        }
        if (!z || ((s) kn4Var.a).getWindowVisibility() == 0) {
            return;
        }
        cm.f3(new b26((s) kn4Var.a, (byte) 4));
    }

    public final void v() {
        vc4 vc4Var;
        C();
        if (this.k0 != 5 || (vc4Var = this.e0) == null) {
            return;
        }
        vc4Var.V(false);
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
        vc4 vc4Var;
        C();
        if (this.k0 != 5 || (vc4Var = this.e0) == null) {
            return;
        }
        long k = vc4Var.k();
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
        vc4 vc4Var = this.e0;
        if (vc4Var == null) {
            return;
        }
        vc4Var.p0(this.j0);
        this.e0.T0(this.b);
        this.e0.h1();
        this.e0 = null;
    }
}
