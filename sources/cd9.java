// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.os.Looper;
import android.text.TextUtils;
import android.util.JsonReader;
import android.view.View;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class cd9 extends BitmapDrawable implements Animatable, ll0 {
    public static final AtomicInteger O0 = new AtomicInteger();
    public static final AtomicInteger P0 = new AtomicInteger();
    public static final ExecutorService Q0 = Executors.newFixedThreadPool(4, new g40((byte) 5));
    public static final ExecutorService R0 = Executors.newFixedThreadPool(2, new g40((byte) 6));
    public static volatile xr3 S0;
    public nl0 A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public boolean E;
    public final Runnable E0;
    public boolean F;
    public int F0;
    public float G;
    public WeakReference G0;
    public final boolean H;
    public final oj9 H0;
    public WeakReference I;
    public RLottieNative I0;
    public int J;
    public int J0;
    public byte K;
    public volatile boolean K0;
    public byte L;
    public final en L0;
    public int M;
    public boolean M0;
    public int N;
    public boolean N0;
    public volatile boolean O;
    public m05 P;
    public Runnable Q;
    public volatile Bitmap R;
    public volatile Bitmap S;
    public volatile Bitmap T;
    public boolean U;
    public CountDownLatch V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public boolean a;
    public boolean a0;
    public final int b;
    public int b0;
    public final int c;
    public boolean c0;
    public boolean d;
    public final boolean d0;
    public final int[] e;
    public float e0;
    public int f;
    public float f0;
    public boolean g0;
    public boolean h;
    public boolean h0;
    public final RectF i0;
    public volatile boolean j0;
    public volatile boolean k0;
    public volatile RLottieNative l0;
    public final boolean m0;
    public int[] n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public final File q0;
    public int[] r;
    public final boolean r0;
    public final HashMap s;
    public Runnable s0;
    public final on7 t0;
    public final Runnable u0;
    public final Runnable v0;
    public final HashMap w;
    public boolean w0;
    public final HashMap x;
    public final Runnable x0;
    public HashMap y;
    public final Runnable y0;
    public Runnable z0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public cd9(File file, String str, int i, int i2, kl0 kl0Var, boolean z, int i3, boolean z2) {
        char c;
        int i4;
        RLottieNative a;
        JsonReader jsonReader;
        Throwable th;
        int[] iArr = new int[3];
        this.e = iArr;
        this.f = -1;
        this.s = new HashMap();
        this.w = new HashMap();
        HashMap hashMap = new HashMap();
        this.x = hashMap;
        this.E = false;
        this.F = true;
        this.G = 1.0f;
        this.L = (byte) 1;
        this.M = -1;
        this.e0 = 1.0f;
        this.f0 = 1.0f;
        this.i0 = new RectF();
        this.u0 = new m05(this, (byte) 2);
        this.v0 = new m05(this, (byte) 3);
        this.x0 = new m05(this, (byte) 4);
        this.y0 = new m05(this, (byte) 5);
        this.E0 = new m05(this, (byte) 6);
        this.H0 = new oj9(0, true);
        this.L0 = new en(this, (byte) 2);
        this.b = i;
        this.c = i2;
        this.c0 = z;
        this.H = z2;
        boolean z3 = kl0Var != null;
        this.r0 = z3;
        this.m0 = str == null && kl0Var != null && kl0Var.b;
        boolean z4 = kl0Var != null && kl0Var.c;
        this.d0 = z4;
        on7 on7Var = new on7();
        this.t0 = on7Var;
        on7Var.e = file.getAbsoluteFile();
        on7Var.c = str;
        on7Var.d = null;
        on7Var.a = i3;
        getPaint().setFlags(2);
        if (str == null) {
            this.q0 = file;
        }
        if (z3 && S0 == null) {
            k();
        }
        if (!z3) {
            this.l0 = RLottieNative.a(file.getAbsolutePath(), str, iArr, (int[]) on7Var.d, i3, hashMap);
            if (this.l0 == null) {
                zf4.b("RLottieDrawable nativePtr == 0 " + file.getAbsolutePath() + " remove file");
                file.delete();
            }
            if (!this.c0 || iArr[1] >= 60) {
                return;
            }
            this.c0 = false;
            return;
        }
        if (z4) {
            return;
        }
        try {
            try {
                jsonReader = new JsonReader(new FileReader(file.getAbsoluteFile()));
            } catch (Exception e) {
                e = e;
                c = 1;
                zf4.g(e, false);
                String absolutePath = file.getAbsolutePath();
                on7 on7Var2 = this.t0;
                i4 = 60;
                a = RLottieNative.a(absolutePath, str, iArr, (int[]) on7Var2.d, on7Var2.a, this.x);
                if (a != null) {
                    a.d();
                }
                if (this.c0) {
                    this.c0 = false;
                }
                this.A0 = new nl0(file, this, kl0Var, i, i2, !z, i3);
            }
        } catch (Exception e2) {
            e = e2;
            zf4.g(e, false);
            String absolutePath2 = file.getAbsolutePath();
            on7 on7Var22 = this.t0;
            i4 = 60;
            a = RLottieNative.a(absolutePath2, str, iArr, (int[]) on7Var22.d, on7Var22.a, this.x);
            if (a != null) {
            }
            if (this.c0) {
            }
            this.A0 = new nl0(file, this, kl0Var, i, i2, !z, i3);
        }
        try {
            jsonReader.beginObject();
            double d = 0.0d;
            double d2 = 30.0d;
            double d3 = 0.0d;
            while (jsonReader.hasNext()) {
                try {
                    String nextName = jsonReader.nextName();
                    int hashCode = nextName.hashCode();
                    if (hashCode != 3276) {
                        if (hashCode != 3367) {
                            if (hashCode == 3553 && nextName.equals("op")) {
                                d = jsonReader.nextDouble();
                            }
                            jsonReader.skipValue();
                        } else if (nextName.equals("ip")) {
                            d3 = jsonReader.nextDouble();
                        } else {
                            jsonReader.skipValue();
                        }
                    } else if (nextName.equals("fr")) {
                        d2 = jsonReader.nextDouble();
                    } else {
                        jsonReader.skipValue();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    c = 1;
                    try {
                        jsonReader.close();
                        throw th;
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                        throw th;
                    }
                }
            }
            jsonReader.endObject();
            jsonReader.close();
            c = 1;
            iArr[0] = (int) (d - d3);
            iArr[1] = (int) d2;
            i4 = 60;
            if (this.c0 && this.e[c] < i4) {
                this.c0 = false;
            }
            this.A0 = new nl0(file, this, kl0Var, i, i2, !z, i3);
        } catch (Throwable th4) {
            c = 1;
            th = th4;
        }
    }

    public static void k() {
        if (S0 != null) {
            return;
        }
        synchronized (cd9.class) {
            if (S0 == null) {
                S0 = new xr3("cache generator queue", true);
            }
        }
    }

    public final void A() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.R);
        arrayList.add(this.T);
        arrayList.add(this.S);
        this.S = null;
        this.R = null;
        this.T = null;
        bm.B2(arrayList);
        if (this.s0 != null) {
            this.s0 = null;
        }
    }

    public final void B(ImageReceiver imageReceiver) {
        this.H0.remove(imageReceiver);
        if (this.A0 == null || S0 == null || this.P == null) {
            return;
        }
        WeakReference weakReference = this.G0;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (this.H0.isEmpty() && getCallback() == null) {
            if (view == null || !view.isAttachedToWindow()) {
                if (this.P != null) {
                    S0.cancelRunnable(this.P);
                    nl0.d();
                    this.P = null;
                }
                this.w0 = false;
                this.C0 = false;
            }
        }
    }

    public final void C() {
        if (!this.a0 && !this.j0 && this.X) {
            if (this.b0 <= 2) {
                this.b0 = 0;
            }
            this.O = false;
            this.Y = false;
            if (!E()) {
                this.Z = true;
            }
        }
        t();
    }

    public final boolean D(boolean z) {
        if (!z && ((this.L < 2 || this.N == 0) && this.M < 0)) {
            return false;
        }
        this.N = 0;
        this.L = (byte) 2;
        start();
        return true;
    }

    public final boolean E() {
        if (this.Q != null || this.S != null || !f() || s() || this.W || this.k0) {
            return false;
        }
        if (!this.j0 && (!this.X || this.Y)) {
            return false;
        }
        if (this.w0 && !this.D0) {
            return false;
        }
        if (!this.s.isEmpty()) {
            this.w.putAll(this.s);
            this.s.clear();
        }
        int[] iArr = this.n;
        if (iArr != null) {
            this.r = iArr;
            this.n = null;
        }
        Runnable runnable = this.E0;
        this.Q = runnable;
        (this.c0 ? R0 : Q0).execute(runnable);
        return true;
    }

    public final void F(boolean z) {
        this.X = true;
        E();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G(int i) {
        if (this.L == 2 && i == 3 && this.b0 != 0) {
            return;
        }
        this.L = i;
    }

    public final void H() {
        J(85, false, false);
    }

    public final void I(int i) {
        J(i, true, false);
    }

    public final void J(int i, boolean z, boolean z2) {
        if (i < 0 || i > this.e[0]) {
            return;
        }
        if (this.b0 != i || z2) {
            this.b0 = i;
            this.O = false;
            this.Y = false;
            if (this.n0) {
                this.o0 = true;
                if (this.Q != null) {
                    this.p0 = true;
                }
            }
            if ((!z || z2) && this.U && this.S != null) {
                this.T = this.S;
                this.S = null;
                this.Q = null;
                this.U = false;
            }
            if (!z && this.Q == null) {
                this.V = new CountDownLatch(1);
            }
            if (z2 && !this.j0) {
                this.j0 = true;
                g();
            }
            if (!E()) {
                this.Z = true;
            } else if (!z) {
                try {
                    this.V.await();
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                this.V = null;
            }
            invalidateSelf();
        }
    }

    public final void K(boolean z) {
        WeakReference weakReference;
        Runnable runnable;
        WeakReference weakReference2;
        this.T = this.R;
        this.R = this.S;
        this.S = null;
        this.M0 = false;
        if (this.K == 2 && (weakReference2 = this.I) != null && this.b0 - 1 >= this.J) {
            Runnable runnable2 = (Runnable) weakReference2.get();
            if (runnable2 != null) {
                runnable2.run();
            }
            this.I = null;
        }
        if (this.O || (this.M == 0 && this.L == 1)) {
            stop();
        }
        this.Q = null;
        if (this.p0) {
            this.p0 = false;
        } else if (this.o0) {
            this.o0 = false;
        }
        this.Y = true;
        this.U = false;
        if (z && this.Z) {
            this.Y = false;
            this.Z = false;
        }
        if (this.K == 0 && (weakReference = this.I) != null && this.b0 >= this.J && (runnable = (Runnable) weakReference.get()) != null) {
            runnable.run();
        }
        E();
    }

    public final boolean L(int i) {
        if (this.f == i || i > this.e[0]) {
            return false;
        }
        this.f = i;
        return true;
    }

    public final void M(int i, String str) {
        this.s.put(str, Integer.valueOf(i));
        C();
    }

    public final void N(View view) {
        this.G0 = new WeakReference(view);
    }

    public final void O(int i, Runnable runnable) {
        if (runnable != null) {
            this.I = new WeakReference(runnable);
            this.J = i;
        } else if (this.I != null) {
            this.I = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0009, code lost:
    
        if (r4 > 1.0f) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(boolean z, float f) {
        float f2 = f >= 0.0f ? 1.0f : 0.0f;
        f = f2;
        J((int) (this.e[0] * f), z, false);
    }

    public final void Q(long j) {
        int i;
        int[] iArr = this.e;
        if (iArr[0] == 0 || (i = iArr[1]) == 0) {
            return;
        }
        J(Math.round(Math.max(0L, j) / (1000.0f / i)) % iArr[0], true, true);
    }

    public final void R(long j) {
        Integer num;
        this.J0 = 0;
        if (this.K0) {
            this.K0 = false;
            g();
        }
        boolean z = this.M0 || (!this.j0 && this.X);
        if (!this.j0) {
            if ((this.Z || (this.X && z)) && this.S != null) {
                K(true);
                return;
            }
            return;
        }
        if (this.R == null && this.S == null) {
            E();
            return;
        }
        if (this.S != null) {
            if (this.R == null || (z && !this.a)) {
                HashMap hashMap = this.y;
                if (hashMap != null && this.F && (num = (Integer) hashMap.get(Integer.valueOf(this.b0 - 1))) != null) {
                    try {
                        Activity activity = LaunchActivity.L1;
                        if (activity == null) {
                            activity = BubbleActivity.b0;
                        }
                        activity.getWindow().getDecorView().performHapticFeedback(num.intValue() == 1 ? 0 : 3, 2);
                    } catch (Exception unused) {
                    }
                }
                K(false);
            }
        }
    }

    @Override // ll0
    public final int a(Bitmap bitmap) {
        RLottieNative rLottieNative = this.I0;
        if (rLottieNative == null) {
            return -1;
        }
        int i = this.B0;
        if (i >= rLottieNative.a[0]) {
            return 0;
        }
        int i2 = this.c0 ? 2 : 1;
        if (rLottieNative.c(i, bitmap, true) == -5) {
            return -1;
        }
        this.B0 += i2;
        return 1;
    }

    @Override // ll0
    public final void b() {
        File file;
        on7 on7Var = this.t0;
        File file2 = (File) on7Var.e;
        RLottieNative a = RLottieNative.a(file2 != null ? file2.toString() : null, on7Var.c, this.d0 ? this.e : null, (int[]) on7Var.d, on7Var.a, this.x);
        this.I0 = a;
        this.B0 = 0;
        if (a != null || (file = this.q0) == null) {
            return;
        }
        file.delete();
    }

    @Override // ll0
    public final void c() {
        RLottieNative rLottieNative = this.I0;
        if (rLottieNative != null) {
            rLottieNative.d();
            this.I0 = null;
        }
    }

    public void d() {
        int i = this.c0 ? 2 : 1;
        int i2 = this.f;
        if (i2 >= 0 && this.h) {
            int i3 = this.b0;
            if (i3 > i2) {
                int i4 = i3 - i;
                if (i4 >= i2) {
                    this.b0 = i4;
                    this.O = false;
                    return;
                }
                this.O = true;
                Runnable runnable = this.s0;
                if (runnable != null) {
                    runnable.run();
                    this.s0 = null;
                    return;
                }
                return;
            }
            int i5 = i3 + i;
            if (i5 < i2) {
                this.b0 = i5;
                this.O = false;
                return;
            }
            this.O = true;
            Runnable runnable2 = this.s0;
            if (runnable2 != null) {
                runnable2.run();
                this.s0 = null;
                return;
            }
            return;
        }
        int i6 = this.b0 + i;
        if (i2 < 0) {
            i2 = this.e[0];
        }
        byte b = this.L;
        if (i6 < i2) {
            if (b == 3) {
                this.O = true;
                this.N++;
                return;
            } else {
                this.b0 = i6;
                this.O = false;
                return;
            }
        }
        if (b == 1) {
            this.b0 = 0;
            this.O = false;
            if (this.E) {
                this.y = null;
                this.E = false;
            }
            int i7 = this.M;
            if (i7 > 0) {
                this.M = i7 - 1;
                return;
            }
            return;
        }
        if (b != 2) {
            this.O = true;
            Runnable runnable3 = this.s0;
            if (runnable3 != null) {
                runnable3.run();
                this.s0 = null;
                return;
            }
            return;
        }
        this.b0 = 0;
        this.O = true;
        this.N++;
        if (this.E) {
            this.y = null;
            this.E = false;
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        m(canvas, null, 0L);
    }

    public int e() {
        if (this.k0) {
            return 3;
        }
        if (!f()) {
            return 2;
        }
        if (this.l0 != null || !this.d) {
            return 1;
        }
        String z2 = bm.z2(null, this.t0.b);
        if (TextUtils.isEmpty(z2)) {
            return 2;
        }
        this.l0 = RLottieNative.b(z2, this.e, (int[]) this.t0.d, this.x);
        this.d = false;
        return 1;
    }

    public final boolean f() {
        return this.r0 ? this.A0 != null || this.m0 : this.l0 != null || this.d;
    }

    public final void finalize() {
        try {
            y(false);
        } finally {
            super.finalize();
        }
    }

    public final void g() {
        m05 m05Var = new m05(this, (byte) 7);
        Typeface typeface = bm.a;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            bm.g3(m05Var);
        } else {
            m05Var.run();
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.c;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        return this.c;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        return this.b;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    public final void h() {
        if (!this.j0 || this.K0) {
            if (this.N0) {
                this.N0 = false;
                this.J0 = 0;
                tj2.e().g(this.L0);
                return;
            }
            return;
        }
        if (this.N0) {
            return;
        }
        int round = Math.round((this.e[1] / (this.c0 ? 2.0f : 1.0f)) * this.G);
        if (round > 0) {
            if (this.e[0] == 1 && this.K == 0) {
                return;
            }
            this.N0 = true;
            this.J0 = 0;
            tj2.e().b(this.L0, round);
            t();
        }
    }

    public final void i() {
        if (this.P != null) {
            S0.cancelRunnable(this.P);
            nl0.d();
            this.P = null;
        }
        if (r() || this.S == null || this.Q == null) {
            return;
        }
        this.Q = null;
        this.S = null;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.j0;
    }

    public final void j() {
        if (this.a0) {
            this.a0 = false;
            if (!this.j0 && this.X) {
                if (this.b0 <= 2) {
                    this.b0 = 0;
                }
                this.O = false;
                this.Y = false;
                if (!E()) {
                    this.Z = true;
                }
            }
            t();
        }
    }

    public void l() {
        if (this.W) {
            i();
            if (this.Q == null && this.P == null && this.l0 != null) {
                z(true);
            }
        }
        if ((this.l0 == null || this.m0) && this.A0 == null) {
            A();
            return;
        }
        this.U = true;
        if (!r()) {
            stop();
        }
        if (this.j0) {
            E();
        }
    }

    public final void m(Canvas canvas, Paint paint, long j) {
        if (!f() || this.W) {
            return;
        }
        R(j);
        RectF rectF = this.i0;
        if (paint == null) {
            paint = getPaint();
        }
        if (paint.getAlpha() == 0 || this.o0 || this.R == null) {
            return;
        }
        rectF.set(getBounds());
        if (this.g0) {
            this.e0 = rectF.width() / this.b;
            this.f0 = rectF.height() / this.c;
            this.g0 = false;
            this.h0 = Math.abs(rectF.width() - ((float) this.b)) >= ((float) bm.M(1.0f)) || Math.abs(rectF.height() - ((float) this.c)) >= ((float) bm.M(1.0f));
        }
        if (!this.h0) {
            canvas.drawBitmap(this.R, rectF.left, rectF.top, paint);
            return;
        }
        canvas.save();
        canvas.translate(rectF.left, rectF.top);
        canvas.scale(this.e0, this.f0);
        canvas.drawBitmap(this.R, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    public final long n() {
        int[] iArr = this.e;
        return (long) ((iArr[0] / iArr[1]) * 1000.0f);
    }

    public final int o() {
        return this.e[0];
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.g0 = true;
    }

    public final float p() {
        return this.b0 / this.e[0];
    }

    public final boolean q() {
        if (this.k0) {
            return false;
        }
        return ((this.R == null && this.S == null) || this.o0) ? false : true;
    }

    public final boolean r() {
        if (!this.H0.isEmpty()) {
            return true;
        }
        WeakReference weakReference = this.G0;
        return ((weakReference == null || weakReference.get() == null) && getCallback() == null) ? false : true;
    }

    public boolean s() {
        return this.R != null && this.e[0] == 1;
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        if (this.j0) {
            return;
        }
        if ((this.L < 2 || this.N == 0) && this.f != this.b0) {
            this.j0 = true;
            this.K0 = false;
            if (this.n0) {
                this.o0 = true;
                if (this.Q != null) {
                    this.p0 = true;
                }
            }
            E();
            t();
            g();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.j0 = false;
        g();
    }

    public final void t() {
        if (this.k0) {
            return;
        }
        Iterator it = this.H0.iterator();
        while (it.hasNext()) {
            ((ImageReceiver) it.next()).invalidate();
        }
        WeakReference weakReference = this.G0;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null) {
            view.invalidate();
        }
        if (getCallback() != null) {
            invalidateSelf();
        }
    }

    public final boolean u() {
        return this.P != null;
    }

    public boolean v() {
        return true;
    }

    public final boolean w() {
        return this.b0 == this.e[0] - 1;
    }

    public int x(Bitmap bitmap, boolean z) {
        RLottieNative b;
        int c;
        nl0 nl0Var;
        RLottieNative rLottieNative = this.l0;
        if (rLottieNative != null) {
            try {
                if (!this.w.isEmpty() || this.r != null) {
                    this.x.putAll(this.w);
                    int[] iArr = this.r;
                    if (iArr != null) {
                        this.t0.d = (int[]) iArr.clone();
                    }
                    on7 on7Var = this.t0;
                    File file = (File) on7Var.e;
                    if (file != null) {
                        String absolutePath = file.getAbsolutePath();
                        on7 on7Var2 = this.t0;
                        b = RLottieNative.a(absolutePath, on7Var2.c, this.e, (int[]) on7Var2.d, on7Var2.a, this.x);
                    } else {
                        int i = on7Var.b;
                        if (i == 0 || on7Var.c != null) {
                            b = RLottieNative.b(on7Var.c, this.e, (int[]) on7Var.d, this.x);
                        } else {
                            String z2 = bm.z2(null, i);
                            if (!TextUtils.isEmpty(z2)) {
                                on7 on7Var3 = this.t0;
                                on7Var3.c = z2;
                                b = RLottieNative.b(z2, this.e, (int[]) on7Var3.d, this.x);
                            }
                        }
                    }
                    if (b != null) {
                        this.l0 = b;
                        rLottieNative.d();
                        this.w.clear();
                        this.r = null;
                    }
                }
            } catch (Exception unused) {
            }
        }
        RLottieNative rLottieNative2 = this.l0;
        int i2 = this.c0 ? 2 : 1;
        if (!this.r0 || (nl0Var = this.A0) == null) {
            c = rLottieNative2.c(this.b0, bitmap, z);
        } else {
            c = 0;
            try {
                c = nl0Var.g(this.b0 / i2, bitmap);
                if (!this.A0.h() && this.D0 && this.l0 != null) {
                    this.l0.d();
                    this.l0 = null;
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        nl0 nl0Var2 = this.A0;
        if (nl0Var2 != null && nl0Var2.h()) {
            if (!this.C0) {
                this.C0 = true;
                bm.g3(this.x0);
            }
            c = -1;
            if (this.D0) {
                if (this.l0 == null) {
                    String file2 = ((File) this.t0.e).toString();
                    on7 on7Var4 = this.t0;
                    this.l0 = RLottieNative.a(file2, on7Var4.c, null, (int[]) on7Var4.d, on7Var4.a, this.x);
                }
                if (this.l0 != null) {
                    c = this.l0.c(this.b0, bitmap, z);
                }
            }
        }
        return c < 0 ? 2 : 1;
    }

    public void y(boolean z) {
        this.j0 = false;
        this.k0 = true;
        g();
        i();
        if (this.Q != null || this.P != null || this.w0) {
            this.W = true;
            return;
        }
        z(z);
        nl0 nl0Var = this.A0;
        if (nl0Var != null) {
            RandomAccessFile randomAccessFile = nl0Var.s;
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                nl0Var.s = null;
            }
            nl0Var.r = true;
            this.A0 = null;
        }
        A();
    }

    public void z(boolean z) {
        RLottieNative rLottieNative = this.l0;
        this.l0 = null;
        if (rLottieNative != null) {
            j69 j69Var = new j69(rLottieNative, (byte) 6);
            if (z) {
                yr3.a(j69Var);
            } else {
                Utilities.e.b(j69Var);
            }
        }
    }

    public cd9(int i, int i2) {
        this.e = new int[3];
        this.f = -1;
        this.s = new HashMap();
        this.w = new HashMap();
        this.x = new HashMap();
        this.E = false;
        this.F = true;
        this.G = 1.0f;
        this.L = (byte) 1;
        this.M = -1;
        this.e0 = 1.0f;
        this.f0 = 1.0f;
        this.i0 = new RectF();
        this.u0 = new m05(this, (byte) 2);
        this.v0 = new m05(this, (byte) 3);
        this.x0 = new m05(this, (byte) 4);
        this.y0 = new m05(this, (byte) 5);
        this.E0 = new m05(this, (byte) 6);
        this.H0 = new oj9(0, true);
        this.L0 = new en(this, (byte) 2);
        this.b = i;
        this.c = i2;
        this.H = false;
    }

    public cd9(int i, int i2, int i3) {
        this(i, i2, i3, true, null);
    }

    public cd9(int i, int i2, int i3, boolean z, int[] iArr) {
        long j;
        this.e = new int[3];
        this.f = -1;
        this.s = new HashMap();
        this.w = new HashMap();
        this.x = new HashMap();
        boolean z2 = false;
        this.E = false;
        this.F = true;
        this.G = 1.0f;
        this.L = (byte) 1;
        this.M = -1;
        this.e0 = 1.0f;
        this.f0 = 1.0f;
        this.i0 = new RectF();
        this.u0 = new m05(this, (byte) 2);
        this.v0 = new m05(this, (byte) 3);
        this.x0 = new m05(this, (byte) 4);
        this.y0 = new m05(this, (byte) 5);
        this.E0 = new m05(this, (byte) 6);
        this.H0 = new oj9(0, true);
        this.L0 = new en(this, (byte) 2);
        this.b = i2;
        this.c = i3;
        this.L = (byte) 0;
        getPaint().setFlags(2);
        on7 on7Var = new on7();
        this.t0 = on7Var;
        on7Var.d = iArr == null ? null : (int[]) iArr.clone();
        long[] jArr = zm9.a;
        int length = jArr.length - 1;
        int i4 = 0;
        while (true) {
            if (i4 > length) {
                j = -1;
                break;
            }
            int i5 = (i4 + length) >>> 1;
            j = jArr[i5];
            int i6 = (int) (j >>> 32);
            if (i6 >= i) {
                if (i6 <= i) {
                    break;
                } else {
                    length = i5 - 1;
                }
            } else {
                i4 = i5 + 1;
            }
        }
        if (j != -1) {
            this.d = true;
            this.t0.b = i;
            boolean z3 = (8388608 & j) != 0;
            this.H = z3;
            int[] iArr2 = this.e;
            iArr2[0] = (int) (8388607 & j);
            iArr2[1] = (int) ((j >>> 24) & 255);
            z2 = z3;
        } else {
            this.H = false;
            String z22 = bm.z2(null, i);
            if (TextUtils.isEmpty(z22)) {
                this.t0 = null;
                return;
            } else {
                on7 on7Var2 = this.t0;
                on7Var2.c = z22;
                this.l0 = RLottieNative.b(z22, this.e, (int[]) on7Var2.d, this.x);
            }
        }
        if (z2) {
            setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        if (z) {
            F(true);
        }
    }
}
