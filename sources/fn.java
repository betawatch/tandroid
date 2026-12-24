// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.Xfermode;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.os.Looper;
import android.view.View;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import org.telegram.messenger.AnimatedFileDrawableStream;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.AnimatedFileNative;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fn extends BitmapDrawable implements Animatable, ll0 {
    public static final float[] U0 = new float[8];
    public static final ScheduledThreadPoolExecutor V0 = new ScheduledThreadPoolExecutor(8, new ThreadPoolExecutor.DiscardPolicy());
    public static final PorterDuffXfermode W0 = new PorterDuffXfermode(PorterDuff.Mode.SRC);
    public final dn A0;
    public boolean B0;
    public dn C0;
    public final dn D0;
    public boolean E;
    public final dn E0;
    public boolean F;
    public int F0;
    public boolean G;
    public final dn G0;
    public final File H;
    public final dn H0;
    public final long I;
    public dn I0;
    public final boolean J;
    public boolean J0;
    public final int K;
    public long K0;
    public boolean L;
    public Bitmap L0;
    public volatile long M;
    public AnimatedFileNative M0;
    public volatile long N;
    public int N0;
    public boolean O;
    public int O0;
    public int P;
    public int P0;
    public boolean Q;
    public volatile boolean Q0;
    public final Object R;
    public final en R0;
    public boolean S;
    public boolean S0;
    public final RectF T;
    public boolean T0;
    public final int[] U;
    public int[] V;
    public final Matrix W;
    private final Path X;
    public float Y;
    public float Z;
    public boolean a;
    public boolean a0;
    public boolean b;
    public final RectF b0;
    public int c;
    public volatile boolean c0;
    public final int[] d;
    public volatile boolean d0;
    public dn e;
    public volatile AnimatedFileNative e0;
    public boolean f;
    public boolean f0;
    public xr3 g0;
    public final ArrayList h;
    public float h0;
    public float i0;
    public int j0;
    public int k0;
    public final boolean l0;
    public final boolean m0;
    public cn n;
    public float n0;
    public boolean o0;
    public final TLRPC.Document p0;
    public WeakReference q0;
    public cn r;
    public final oj9 r0;
    public cn s;
    public final oj9 s0;
    public AnimatedFileDrawableStream t0;
    public boolean u0;
    public boolean v0;
    public cn w;
    public boolean w0;
    public boolean x;
    public int x0;
    public boolean y;
    public final nl0 y0;
    public p40 z0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r23v0, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fn(File file, boolean z, long j, int i, TLRPC.Document document, gu5 gu5Var, Object obj, long j2, int i2, boolean z2, int i3, int i4, kl0 kl0Var, int i5, boolean z3) {
        ?? r1;
        boolean z4;
        ?? r13;
        long j3;
        boolean z5;
        int[] iArr = new int[8];
        this.d = iArr;
        this.h = new ArrayList();
        this.M = -1L;
        this.N = -1L;
        this.R = new Object();
        this.T = new RectF();
        this.U = new int[4];
        this.W = new Matrix();
        this.X = new Path();
        this.Y = 1.0f;
        this.Z = 1.0f;
        this.b0 = new RectF();
        this.n0 = 1.0f;
        this.r0 = new oj9(0, true);
        this.s0 = new oj9(0, true);
        this.v0 = true;
        this.A0 = new dn(this, (byte) 4);
        this.D0 = new dn(this, (byte) 5);
        this.E0 = new dn(this, (byte) 6);
        this.F0 = 0;
        this.G0 = new dn(this, (byte) 7);
        this.H0 = new dn(this, (byte) 8);
        this.R0 = new en(this, (byte) 0);
        this.H = file;
        this.b = hqa.o() >= 1;
        this.I = j;
        this.J = i;
        this.K = i2;
        this.j0 = i4;
        this.k0 = i3;
        this.l0 = z3;
        boolean z6 = kl0Var != null && i3 > 0 && i4 > 0;
        this.m0 = z6;
        this.p0 = document;
        getPaint().setFlags(3);
        if (j == 0 || (document == null && gu5Var == null)) {
            r1 = 0;
            z4 = true;
        } else {
            r1 = 0;
            z4 = true;
            this.t0 = new AnimatedFileDrawableStream(document, gu5Var, obj, i2, z2, i, i5);
        }
        nl0 nl0Var = null;
        if (!z || z6) {
            r13 = z4;
        } else {
            boolean z7 = z4;
            this.e0 = AnimatedFileNative.a(file.getAbsolutePath(), iArr, i2, j, this.t0, z2);
            this.f0 = (this.e0 != null || (this.o0 && this.F0 <= 15)) ? r1 : z7 ? 1 : 0;
            if (this.e0 != null && (iArr[r1] > 3840 || iArr[z7 ? 1 : 0] > 3840)) {
                this.e0.f();
                this.e0 = null;
            }
            d();
            E();
            this.y = z7;
            r13 = z7;
        }
        if (z6) {
            this.e0 = AnimatedFileNative.a(file.getAbsolutePath(), iArr, i2, j, this.t0, z2);
            this.f0 = (this.e0 != null || (this.o0 && this.F0 <= 15)) ? r1 : r13;
            if (this.e0 == null || (iArr[r1] <= 3840 && iArr[r13] <= 3840)) {
                j3 = j2;
                z5 = r1;
                nl0Var = new nl0(file, this, kl0Var, this.k0, this.j0, !this.w0, 0);
                this.y0 = nl0Var;
                if (j3 == 0) {
                    y(j3, z5, z5);
                    return;
                }
                return;
            }
            this.e0.f();
            this.e0 = null;
        }
        j3 = j2;
        z5 = r1;
        this.y0 = nl0Var;
        if (j3 == 0) {
        }
    }

    public final void A(boolean z) {
        this.w0 = z;
        if (z) {
            this.b = false;
        }
    }

    public final void B(int[] iArr) {
        boolean isEmpty = this.r0.isEmpty();
        int[] iArr2 = this.U;
        if (!isEmpty) {
            int[] iArr3 = this.V;
            if (iArr3 == null) {
                iArr3 = new int[4];
                this.V = iArr3;
            }
            System.arraycopy(iArr2, 0, iArr3, 0, iArr3.length);
        }
        for (int i = 0; i < 4; i++) {
            if (!this.v0 && iArr[i] != iArr2[i]) {
                this.v0 = true;
            }
            iArr2[i] = iArr[i];
        }
    }

    public final void C(long j, long j2) {
        this.h0 = j / 1000.0f;
        this.i0 = j2 / 1000.0f;
        if (j < 0 || o() >= j) {
            return;
        }
        y(j, true, false);
    }

    public final void D(long j) {
        byte b = 0;
        this.P0 = 0;
        if (this.Q0) {
            this.Q0 = false;
            dn dnVar = new dn(this, b);
            Typeface typeface = bm.a;
            if (Looper.myLooper() != Looper.getMainLooper()) {
                bm.g3(dnVar);
            } else {
                dnVar.run();
            }
        }
        boolean z = this.S0 || (!this.c0 && this.E);
        if (!this.c0) {
            if (this.c0 || !this.E || !z || this.r == null) {
                return;
            }
            cn cnVar = this.n;
            if (cnVar != null) {
                this.h.add(cnVar);
            }
            this.n = this.r;
            this.r = this.s;
            this.s = null;
            this.S0 = false;
            x(false);
            return;
        }
        cn cnVar2 = this.n;
        if (cnVar2 == null && this.r == null) {
            x(false);
            return;
        }
        if (this.r != null) {
            if (cnVar2 == null || (z && !this.a && this.N < 0)) {
                cn cnVar3 = this.n;
                if (cnVar3 != null) {
                    this.h.add(cnVar3);
                }
                this.n = this.r;
                this.r = this.s;
                this.s = null;
                this.S0 = false;
                x(false);
            }
        }
    }

    public final void E() {
        int i;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        if (this.o0 || (i = this.j0) <= 0 || (i2 = this.k0) <= 0 || (i3 = (iArr = this.d)[0]) <= 0 || (i4 = iArr[1]) <= 0) {
            this.n0 = 1.0f;
            return;
        }
        float max = Math.max(i2 / i3, i / i4);
        this.n0 = max;
        if (max <= 0.0f || max > 0.7d) {
            this.n0 = 1.0f;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
    
        if (r1 > 5) goto L19;
     */
    @Override // ll0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(Bitmap bitmap) {
        int i;
        if (this.M0 == null) {
            return -1;
        }
        Canvas canvas = new Canvas(bitmap);
        Bitmap bitmap2 = this.L0;
        int[] iArr = this.d;
        if (bitmap2 == null) {
            bitmap2 = Bitmap.createBitmap(iArr[0], iArr[1], Bitmap.Config.ARGB_8888);
            this.L0 = bitmap2;
        }
        this.M0.c(bitmap2, false, this.h0, this.i0, this.l0);
        long j = this.K0;
        if (j == 0 || ((i = iArr[3]) != 0 && j <= i)) {
            int i2 = this.O0;
            int i3 = iArr[3];
            if (i2 == i3) {
                int i4 = this.N0 + 1;
                this.N0 = i4;
            }
            this.O0 = i3;
            bitmap.eraseColor(0);
            canvas.save();
            float width = this.k0 / this.L0.getWidth();
            canvas.scale(width, width);
            canvas.drawBitmap(this.L0, 0.0f, 0.0f, (Paint) null);
            canvas.restore();
            this.K0 = iArr[3];
            return 1;
        }
        return 0;
    }

    @Override // ll0
    public final void b() {
        this.M0 = AnimatedFileNative.a(this.H.getAbsolutePath(), this.d, this.K, this.I, this.t0, false);
    }

    @Override // ll0
    public final void c() {
        AnimatedFileNative animatedFileNative = this.M0;
        if (animatedFileNative != null) {
            animatedFileNative.f();
            this.M0 = null;
        }
    }

    public final void d() {
        int i;
        if (this.k0 == 0 && this.j0 == 0) {
            int[] iArr = this.d;
            int i2 = iArr[0];
            if (i2 > 3000 || (i = iArr[1]) > 3000) {
                this.k0 = i2 / 4;
                this.j0 = iArr[1] / 4;
            } else if (i2 > 2200 || i > 2200) {
                this.k0 = i2 / 2;
                this.j0 = i / 2;
            }
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        l(canvas, System.currentTimeMillis());
    }

    public final void e(ImageReceiver imageReceiver) {
        if (imageReceiver != null && this.s0.add(imageReceiver) && this.c0) {
            x(false);
        }
        h();
    }

    public final void f(View view) {
        if (view != null) {
            this.r0.add(view);
        }
    }

    public final void finalize() {
        try {
            this.r0.clear();
            u();
        } finally {
            super.finalize();
        }
    }

    public final boolean g() {
        return this.m0 ? this.y0 != null : (this.e0 == null && this.y) ? false : true;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        int i = 0;
        if (this.y) {
            int[] iArr = this.d;
            int i2 = iArr[2];
            i = (i2 == 90 || i2 == 270) ? iArr[0] : iArr[1];
        }
        return i == 0 ? bm.M(100.0f) : (int) (i * this.n0);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        int i = 0;
        if (this.y) {
            int[] iArr = this.d;
            int i2 = iArr[2];
            i = (i2 == 90 || i2 == 270) ? iArr[1] : iArr[0];
        }
        return i == 0 ? bm.M(100.0f) : (int) (i * this.n0);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        int i = 0;
        if (this.y) {
            int[] iArr = this.d;
            int i2 = iArr[2];
            i = (i2 == 90 || i2 == 270) ? iArr[0] : iArr[1];
        }
        return i == 0 ? bm.M(100.0f) : i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        int i = 0;
        if (this.y) {
            int[] iArr = this.d;
            int i2 = iArr[2];
            i = (i2 == 90 || i2 == 270) ? iArr[1] : iArr[0];
        }
        return i == 0 ? bm.M(100.0f) : i;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    public final void h() {
        if (this.y0 != null) {
            boolean isEmpty = this.s0.isEmpty();
            dn dnVar = this.I0;
            if (!isEmpty) {
                if (dnVar != null) {
                    bm.r(dnVar);
                    this.I0 = null;
                    return;
                }
                return;
            }
            if (dnVar == null) {
                dn dnVar2 = new dn(this, (byte) 3);
                this.I0 = dnVar2;
                bm.h3(dnVar2, 600L);
            }
        }
    }

    public final void i() {
        int i;
        if (!this.c0 || this.Q0 || this.f) {
            if (this.T0) {
                this.T0 = false;
                this.P0 = 0;
                tj2.e().g(this.R0);
                return;
            }
            return;
        }
        if (this.T0 || (i = this.d[5]) <= 0) {
            return;
        }
        this.T0 = true;
        this.P0 = 0;
        tj2.e().b(this.R0, i);
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.c0;
    }

    public final void j() {
        oj9 oj9Var = this.s0;
        Iterator it = oj9Var.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            ImageReceiver imageReceiver = (ImageReceiver) it.next();
            if (imageReceiver.x1) {
                i++;
            } else {
                oj9Var.remove(imageReceiver);
            }
            int i3 = imageReceiver.C1;
            if (i3 > 0 && this.x0 >= i3) {
                i2++;
            }
        }
        if (i == i2) {
            stop();
        } else {
            start();
        }
    }

    public final void k() {
        if (g()) {
            return;
        }
        cn cnVar = this.n;
        if (cnVar != null) {
            cnVar.b.recycle();
            cnVar.a = null;
            this.n = null;
        }
        cn cnVar2 = this.w;
        if (cnVar2 != null) {
            cnVar2.b.recycle();
            cnVar2.a = null;
            this.w = null;
        }
        xr3 xr3Var = this.g0;
        if (xr3Var != null) {
            xr3Var.recycle();
            this.g0 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                arrayList.clear();
                t();
                return;
            } else {
                cn cnVar3 = (cn) arrayList.get(i);
                cnVar3.b.recycle();
                cnVar3.a = null;
                i++;
            }
        }
    }

    public final void l(Canvas canvas, long j) {
        boolean z;
        int i;
        float[] fArr;
        if (!g() || this.x) {
            return;
        }
        long currentTimeMillis = j == 0 ? System.currentTimeMillis() : j;
        Paint paint = getPaint();
        D(currentTimeMillis);
        if (this.n != null) {
            int[] iArr = this.U;
            int length = iArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z = false;
                    break;
                } else {
                    if (iArr[i2] != 0) {
                        z = true;
                        break;
                    }
                    i2++;
                }
            }
            Xfermode xfermode = (!z && this.n.f && paint.getAlpha() == 255) ? W0 : null;
            if (paint.getXfermode() != xfermode) {
                paint.setXfermode(xfermode);
            }
            float f = this.Y;
            float f2 = this.Z;
            boolean z2 = this.a0;
            int[] iArr2 = this.d;
            RectF rectF = this.b0;
            if (z2) {
                cn cnVar = this.n;
                int i3 = cnVar.c;
                int i4 = cnVar.d;
                int i5 = iArr2[2];
                if (i5 == 90 || i5 == 270) {
                    i3 = i4;
                    i4 = i3;
                }
                rectF.set(getBounds());
                float width = rectF.width() / i3;
                this.Y = width;
                float height = rectF.height() / i4;
                this.Z = height;
                this.a0 = false;
                f2 = height;
                f = width;
            }
            if (!z) {
                canvas.save();
                canvas.translate(rectF.left, rectF.top);
                int i6 = iArr2[2];
                if (i6 == 90) {
                    canvas.rotate(90.0f);
                    canvas.translate(0.0f, -rectF.width());
                } else if (i6 == 180) {
                    canvas.rotate(180.0f);
                    canvas.translate(-rectF.width(), -rectF.height());
                } else if (i6 == 270) {
                    canvas.rotate(270.0f);
                    canvas.translate(-rectF.height(), 0.0f);
                }
                canvas.scale(f, f2);
                canvas.drawBitmap(this.n.b, 0.0f, 0.0f, paint);
                canvas.restore();
                return;
            }
            cn cnVar2 = this.n;
            BitmapShader bitmapShader = cnVar2.a;
            if (bitmapShader == null) {
                Bitmap bitmap = cnVar2.b;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                cnVar2.a = bitmapShader;
            }
            paint.setShader(bitmapShader);
            Matrix matrix = this.W;
            matrix.reset();
            matrix.setTranslate(rectF.left, rectF.top);
            int i7 = iArr2[2];
            if (i7 == 90) {
                matrix.preRotate(90.0f);
                matrix.preTranslate(0.0f, -rectF.width());
            } else if (i7 == 180) {
                matrix.preRotate(180.0f);
                matrix.preTranslate(-rectF.width(), -rectF.height());
            } else if (i7 == 270) {
                matrix.preRotate(270.0f);
                matrix.preTranslate(-rectF.height(), 0.0f);
            }
            matrix.preScale(f, f2);
            bitmapShader.setLocalMatrix(matrix);
            Path path = this.X;
            boolean z3 = this.v0;
            RectF rectF2 = this.T;
            if (z3) {
                this.v0 = false;
                int i8 = 0;
                while (true) {
                    int length2 = iArr.length;
                    fArr = U0;
                    if (i8 >= length2) {
                        break;
                    }
                    int i9 = i8 << 1;
                    float f3 = iArr[i8];
                    fArr[i9] = f3;
                    fArr[i9 + 1] = f3;
                    i8++;
                }
                path.rewind();
                path.addRoundRect(rectF2, fArr, Path.Direction.CW);
            }
            int i10 = iArr[0];
            int i11 = iArr[1];
            if (i10 != i11 || i11 != (i = iArr[2]) || i != iArr[3]) {
                canvas.drawPath(path, paint);
            } else {
                float f4 = i10;
                canvas.drawRoundRect(rectF2, f4, f4, paint);
            }
        }
    }

    public final Bitmap m() {
        cn cnVar = this.n;
        if (cnVar != null) {
            return cnVar.b;
        }
        cn cnVar2 = this.r;
        if (cnVar2 != null) {
            return cnVar2.b;
        }
        cn cnVar3 = this.s;
        if (cnVar3 != null) {
            return cnVar3.b;
        }
        return null;
    }

    public final float n() {
        float f;
        int i;
        if (this.d[4] == 0) {
            return 0.0f;
        }
        if (this.N >= 0) {
            f = this.N;
            i = this.d[4];
        } else {
            int[] iArr = this.d;
            f = iArr[3];
            i = iArr[4];
        }
        return f / i;
    }

    public final int o() {
        int i;
        if (this.N >= 0) {
            return (int) this.N;
        }
        cn cnVar = this.r;
        if (cnVar != null && (i = cnVar.e) != 0) {
            return i;
        }
        cn cnVar2 = this.n;
        if (cnVar2 != null) {
            return cnVar2.e;
        }
        return 0;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.a0 = true;
    }

    public final Bitmap p() {
        int i = this.k0;
        int i2 = this.j0;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, config);
        Canvas canvas = new Canvas(createBitmap);
        AnimatedFileNative a = AnimatedFileNative.a(this.H.getAbsolutePath(), this.d, this.K, this.I, this.t0, false);
        if (a == null) {
            return createBitmap;
        }
        Bitmap bitmap = this.L0;
        if (bitmap == null) {
            int[] iArr = this.d;
            bitmap = Bitmap.createBitmap(Math.max(1, iArr[0]), Math.max(1, iArr[1]), config);
            this.L0 = bitmap;
        }
        a.c(bitmap, false, this.h0, this.i0, true);
        a.f();
        createBitmap.eraseColor(0);
        canvas.save();
        float width = this.k0 / this.L0.getWidth();
        canvas.scale(width, width);
        canvas.drawBitmap(this.L0, 0.0f, 0.0f, (Paint) null);
        canvas.restore();
        return createBitmap;
    }

    public final Bitmap q(long j, boolean z) {
        if (this.y && this.e0 != null) {
            AnimatedFileDrawableStream animatedFileDrawableStream = this.t0;
            if (animatedFileDrawableStream != null) {
                animatedFileDrawableStream.b(false);
                this.t0.d();
            }
            if (!z) {
                this.e0.g(j, z);
            }
            int[] iArr = this.d;
            Bitmap createBitmap = Bitmap.createBitmap(iArr[0], iArr[1], Bitmap.Config.ARGB_8888);
            AnimatedFileNative animatedFileNative = this.e0;
            if ((z ? animatedFileNative.b(j, createBitmap) : animatedFileNative.c(createBitmap, true, 0.0f, 0.0f, true)) != 0) {
                return createBitmap;
            }
            createBitmap.recycle();
        }
        return null;
    }

    public final Bitmap r(boolean z) {
        AnimatedFileNative animatedFileNative = this.e0;
        cn cnVar = this.w;
        if (animatedFileNative == null) {
            if (cnVar != null) {
                return cnVar.b;
            }
            return null;
        }
        if (cnVar == null) {
            if (this.h.isEmpty()) {
                float f = this.d[0];
                float f2 = this.n0;
                this.w = new cn(Bitmap.createBitmap((int) (f * f2), (int) (r0[1] * f2), Bitmap.Config.ARGB_8888));
            } else {
                this.w = (cn) this.h.remove(0);
            }
        }
        this.e0.c(this.w.b, false, this.h0, this.i0, z);
        return this.w.b;
    }

    public final boolean s() {
        if (g()) {
            return (this.n == null && this.r == null) ? false : true;
        }
        return false;
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        if (this.c0 || this.s0.isEmpty()) {
            return;
        }
        this.c0 = true;
        this.Q0 = false;
        x(false);
        bm.g3(this.H0);
        dn dnVar = new dn(this, (byte) 0);
        if (Looper.myLooper() != Looper.getMainLooper()) {
            bm.g3(dnVar);
        } else {
            dnVar.run();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.c0 = false;
        dn dnVar = new dn(this, (byte) 0);
        Typeface typeface = bm.a;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            bm.g3(dnVar);
        } else {
            dnVar.run();
        }
    }

    public final void t() {
        Iterator it = this.s0.iterator();
        while (it.hasNext()) {
            ((ImageReceiver) it.next()).invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u() {
        if (!this.r0.isEmpty()) {
            this.L = true;
            return;
        }
        int i = 0;
        this.c0 = false;
        this.d0 = true;
        dn dnVar = new dn(this, 0 == true ? 1 : 0);
        Typeface typeface = bm.a;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            bm.g3(dnVar);
        } else {
            dnVar.run();
        }
        if (this.C0 != null) {
            nl0.d();
            cd9.S0.cancelRunnable(this.C0);
            this.C0 = null;
        }
        if (this.e == null) {
            if (this.e0 != null) {
                this.e0.f();
                this.e0 = null;
            }
            ArrayList arrayList = new ArrayList();
            cn cnVar = this.n;
            if (cnVar != null) {
                arrayList.add(cnVar.b);
            }
            cn cnVar2 = this.r;
            if (cnVar2 != null) {
                arrayList.add(cnVar2.b);
            }
            cn cnVar3 = this.s;
            if (cnVar3 != null) {
                arrayList.add(cnVar3.b);
            }
            cn cnVar4 = this.w;
            if (cnVar4 != null) {
                arrayList.add(cnVar4.b);
            }
            ArrayList arrayList2 = this.h;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                cn cnVar5 = (cn) obj;
                if (cnVar5 != null) {
                    arrayList.add(cnVar5.b);
                }
            }
            this.h.clear();
            this.n = null;
            this.r = null;
            this.s = null;
            this.w = null;
            xr3 xr3Var = this.g0;
            if (xr3Var != null) {
                xr3Var.recycle();
                this.g0 = null;
            }
            getPaint().setShader(null);
            bm.B2(arrayList);
        } else {
            this.x = true;
        }
        AnimatedFileDrawableStream animatedFileDrawableStream = this.t0;
        if (animatedFileDrawableStream != null) {
            animatedFileDrawableStream.b(true);
            this.t0 = null;
        }
        dn dnVar2 = new dn(this, (byte) 2);
        if (Looper.myLooper() != Looper.getMainLooper()) {
            bm.g3(dnVar2);
        } else {
            dnVar2.run();
        }
    }

    public final void v(ImageReceiver imageReceiver) {
        oj9 oj9Var = this.s0;
        oj9Var.remove(imageReceiver);
        if (oj9Var.isEmpty()) {
            this.x0 = 0;
        }
        h();
    }

    public final void w(View view) {
        oj9 oj9Var = this.r0;
        oj9Var.remove(view);
        if (oj9Var.isEmpty()) {
            if (this.L) {
                u();
                return;
            }
            int[] iArr = this.V;
            if (iArr != null) {
                B(iArr);
            }
        }
    }

    public final void x(boolean z) {
        dn dnVar;
        dn dnVar2;
        if (this.e == null || z) {
            if ((!this.b || (this.s != null && (this.J0 || this.N < 0))) && this.r != null) {
                return;
            }
            if ((this.n == null || !this.f) && g() && !this.x) {
                if ((!this.c0 && (!this.E || this.F)) || this.s0.isEmpty() || this.B0) {
                    return;
                }
                if (!this.u0) {
                    xr3 xr3Var = this.g0;
                    if (xr3Var == null) {
                        xr3Var = new xr3("decodeQueue" + this, true);
                        this.g0 = xr3Var;
                    }
                    if (z && (dnVar = this.e) != null) {
                        xr3Var.cancelRunnable(dnVar);
                    }
                    xr3 xr3Var2 = this.g0;
                    dn dnVar3 = this.G0;
                    this.e = dnVar3;
                    xr3Var2.postRunnable(dnVar3, 0L);
                } else if (this.w0) {
                    dn dnVar4 = this.G0;
                    this.e = dnVar4;
                    yr3.a(dnVar4);
                } else {
                    if (z && (dnVar2 = this.e) != null) {
                        V0.remove(dnVar2);
                    }
                    ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = V0;
                    dn dnVar5 = this.G0;
                    this.e = dnVar5;
                    scheduledThreadPoolExecutor.execute(dnVar5);
                }
                this.J0 = true;
            }
        }
    }

    public final void y(long j, boolean z, boolean z2) {
        AnimatedFileDrawableStream animatedFileDrawableStream;
        synchronized (this.R) {
            this.M = j;
            this.N = j;
            this.J0 = false;
            if (this.e0 != null) {
                this.e0.e();
            }
            if (this.y && (animatedFileDrawableStream = this.t0) != null) {
                animatedFileDrawableStream.b(z);
                this.O = z;
                this.P = z ? 0 : 10;
            }
            if (z2 && this.E) {
                this.F = false;
                if (this.e == null) {
                    x(true);
                } else {
                    this.G = true;
                }
            }
        }
    }

    public final void z(float f, float f2, float f3, float f4) {
        float f5 = f4 + f2;
        float f6 = f3 + f;
        RectF rectF = this.T;
        if (rectF.left == f && rectF.top == f2 && rectF.right == f6 && rectF.bottom == f5) {
            return;
        }
        rectF.set(f, f2, f6, f5);
        this.v0 = true;
    }

    public fn(File file, boolean z, long j, int i, TLRPC.Document document, gu5 gu5Var, Object obj, long j2, int i2, boolean z2) {
        this(file, z, j, i, document, gu5Var, obj, j2, i2, z2, 0, 0, null, document != null ? 1 : 0, true);
    }
}
