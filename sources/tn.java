// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tn extends BitmapDrawable implements Animatable, xl0 {
    public static final float[] Y0 = new float[8];
    public static final ScheduledThreadPoolExecutor Z0 = new ScheduledThreadPoolExecutor(8, new ThreadPoolExecutor.DiscardPolicy());
    public static final PorterDuffXfermode a1 = new PorterDuffXfermode(PorterDuff.Mode.SRC);
    public int A0;
    public final zl0 B0;
    public d50 C0;
    public final rn D0;
    public boolean E0;
    public rn F0;
    public final rn G0;
    public boolean H;
    public final rn H0;
    public boolean I;
    public int I0;
    public boolean J;
    public final rn J0;
    public final File K;
    public final rn K0;
    public final long L;
    public rn L0;
    public final boolean M;
    public boolean M0;
    public final int N;
    public dz4 N0;
    public boolean O;
    public long O0;
    public volatile long P;
    public Bitmap P0;
    public volatile long Q;
    public AnimatedFileNative Q0;
    public boolean R;
    public int R0;
    public int S;
    public int S0;
    public boolean T;
    public int T0;
    public final Object U;
    public volatile boolean U0;
    public boolean V;
    public final sn V0;
    public final RectF W;
    public boolean W0;
    public final int[] X;
    public boolean X0;
    public int[] Y;
    public final Matrix Z;
    public boolean a;
    private final Path a0;
    public boolean b;
    public float b0;
    public int c;
    public float c0;
    public final int[] d;
    public boolean d0;
    public rn e;
    public final RectF e0;
    public boolean f;
    public volatile boolean f0;
    public volatile boolean g0;
    public final ArrayList h;
    public volatile AnimatedFileNative h0;
    public boolean i0;
    public uq3 j0;
    public float k0;
    public float l0;
    public int m0;
    public qn n;
    public int n0;
    public final boolean o0;
    public final boolean p0;
    public float q0;
    public qn r;
    public boolean r0;
    public qn s;
    public final TLRPC.Document s0;
    public WeakReference t0;
    public final ed9 u0;
    public final ed9 v0;
    public qn w;
    public AnimatedFileDrawableStream w0;
    public boolean x;
    public boolean x0;
    public boolean y;
    public boolean y0;
    public boolean z0;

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
    public tn(File file, boolean z, long j, int i, TLRPC.Document document, tq5 tq5Var, Object obj, long j2, int i2, boolean z2, int i3, int i4, wl0 wl0Var, int i5, boolean z3) {
        ?? r1;
        boolean z4;
        ?? r13;
        long j3;
        boolean z5;
        int[] iArr = new int[8];
        this.d = iArr;
        this.h = new ArrayList();
        this.P = -1L;
        this.Q = -1L;
        this.U = new Object();
        this.W = new RectF();
        this.X = new int[4];
        this.Z = new Matrix();
        this.a0 = new Path();
        this.b0 = 1.0f;
        this.c0 = 1.0f;
        this.e0 = new RectF();
        this.q0 = 1.0f;
        this.u0 = new ed9(0, true);
        this.v0 = new ed9(0, true);
        this.y0 = true;
        this.D0 = new rn(this, (byte) 4);
        this.G0 = new rn(this, (byte) 5);
        this.H0 = new rn(this, (byte) 6);
        this.I0 = 0;
        this.J0 = new rn(this, (byte) 7);
        this.K0 = new rn(this, (byte) 8);
        this.V0 = new sn(this, (byte) 0);
        this.K = file;
        this.b = oia.o() >= 1;
        this.L = j;
        this.M = i;
        this.N = i2;
        this.m0 = i4;
        this.n0 = i3;
        this.o0 = z3;
        boolean z6 = wl0Var != null && i3 > 0 && i4 > 0;
        this.p0 = z6;
        this.s0 = document;
        getPaint().setFlags(3);
        if (j == 0 || (document == null && tq5Var == null)) {
            r1 = 0;
            z4 = true;
        } else {
            r1 = 0;
            z4 = true;
            this.w0 = new AnimatedFileDrawableStream(document, tq5Var, obj, i2, z2, i, i5);
        }
        zl0 zl0Var = null;
        if (!z || z6) {
            r13 = z4;
        } else {
            boolean z7 = z4;
            this.h0 = AnimatedFileNative.a(file.getAbsolutePath(), iArr, i2, j, this.w0, z2);
            this.i0 = (this.h0 != null || (this.r0 && this.I0 <= 15)) ? r1 : z7 ? 1 : 0;
            if (this.h0 != null && (iArr[r1] > 3840 || iArr[z7 ? 1 : 0] > 3840)) {
                this.h0.f();
                this.h0 = null;
            }
            d();
            E();
            this.y = z7;
            r13 = z7;
        }
        if (z6) {
            this.h0 = AnimatedFileNative.a(file.getAbsolutePath(), iArr, i2, j, this.w0, z2);
            this.i0 = (this.h0 != null || (this.r0 && this.I0 <= 15)) ? r1 : r13;
            if (this.h0 == null || (iArr[r1] <= 3840 && iArr[r13] <= 3840)) {
                j3 = j2;
                z5 = r1;
                zl0Var = new zl0(file, this, wl0Var, this.n0, this.m0, !this.z0, 0);
                this.B0 = zl0Var;
                if (j3 == 0) {
                    y(j3, z5, z5);
                    return;
                }
                return;
            }
            this.h0.f();
            this.h0 = null;
        }
        j3 = j2;
        z5 = r1;
        this.B0 = zl0Var;
        if (j3 == 0) {
        }
    }

    public final void A(boolean z) {
        this.z0 = z;
        if (z) {
            this.b = false;
        }
    }

    public final void B(int[] iArr) {
        boolean isEmpty = this.u0.isEmpty();
        int[] iArr2 = this.X;
        if (!isEmpty) {
            int[] iArr3 = this.Y;
            if (iArr3 == null) {
                iArr3 = new int[4];
                this.Y = iArr3;
            }
            System.arraycopy(iArr2, 0, iArr3, 0, iArr3.length);
        }
        for (int i = 0; i < 4; i++) {
            if (!this.y0 && iArr[i] != iArr2[i]) {
                this.y0 = true;
            }
            iArr2[i] = iArr[i];
        }
    }

    public final void C(long j, long j2) {
        this.k0 = j / 1000.0f;
        this.l0 = j2 / 1000.0f;
        if (j < 0 || o() >= j) {
            return;
        }
        y(j, true, false);
    }

    public final void D(long j) {
        byte b = 0;
        this.T0 = 0;
        if (this.U0) {
            this.U0 = false;
            rn rnVar = new rn(this, b);
            Typeface typeface = pm.a;
            if (Looper.myLooper() != Looper.getMainLooper()) {
                pm.h3(rnVar);
            } else {
                rnVar.run();
            }
        }
        boolean z = this.W0 || (!this.f0 && this.H);
        if (!this.f0) {
            if (this.f0 || !this.H || !z || this.r == null) {
                return;
            }
            qn qnVar = this.n;
            if (qnVar != null) {
                this.h.add(qnVar);
            }
            this.n = this.r;
            this.r = this.s;
            this.s = null;
            this.W0 = false;
            x(false);
            return;
        }
        qn qnVar2 = this.n;
        if (qnVar2 == null && this.r == null) {
            x(false);
            return;
        }
        if (this.r != null) {
            if (qnVar2 == null || (z && !this.a && this.Q < 0)) {
                qn qnVar3 = this.n;
                if (qnVar3 != null) {
                    this.h.add(qnVar3);
                }
                this.n = this.r;
                this.r = this.s;
                this.s = null;
                this.W0 = false;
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
        if (this.r0 || (i = this.m0) <= 0 || (i2 = this.n0) <= 0 || (i3 = (iArr = this.d)[0]) <= 0 || (i4 = iArr[1]) <= 0) {
            this.q0 = 1.0f;
            return;
        }
        float max = Math.max(i2 / i3, i / i4);
        this.q0 = max;
        if (max <= 0.0f || max > 0.7d) {
            this.q0 = 1.0f;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
    
        if (r1 > 5) goto L19;
     */
    @Override // xl0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(Bitmap bitmap) {
        int i;
        if (this.Q0 == null) {
            return -1;
        }
        Canvas canvas = new Canvas(bitmap);
        Bitmap bitmap2 = this.P0;
        int[] iArr = this.d;
        if (bitmap2 == null) {
            bitmap2 = Bitmap.createBitmap(iArr[0], iArr[1], Bitmap.Config.ARGB_8888);
            this.P0 = bitmap2;
        }
        this.Q0.c(bitmap2, false, this.k0, this.l0, this.o0);
        long j = this.O0;
        if (j == 0 || ((i = iArr[3]) != 0 && j <= i)) {
            int i2 = this.S0;
            int i3 = iArr[3];
            if (i2 == i3) {
                int i4 = this.R0 + 1;
                this.R0 = i4;
            }
            this.S0 = i3;
            bitmap.eraseColor(0);
            canvas.save();
            float width = this.n0 / this.P0.getWidth();
            canvas.scale(width, width);
            canvas.drawBitmap(this.P0, 0.0f, 0.0f, (Paint) null);
            canvas.restore();
            this.O0 = iArr[3];
            return 1;
        }
        return 0;
    }

    @Override // xl0
    public final void b() {
        this.Q0 = AnimatedFileNative.a(this.K.getAbsolutePath(), this.d, this.N, this.L, this.w0, false);
    }

    @Override // xl0
    public final void c() {
        AnimatedFileNative animatedFileNative = this.Q0;
        if (animatedFileNative != null) {
            animatedFileNative.f();
            this.Q0 = null;
        }
    }

    public final void d() {
        int i;
        if (this.n0 == 0 && this.m0 == 0) {
            int[] iArr = this.d;
            int i2 = iArr[0];
            if (i2 > 3000 || (i = iArr[1]) > 3000) {
                this.n0 = i2 / 4;
                this.m0 = iArr[1] / 4;
            } else if (i2 > 2200 || i > 2200) {
                this.n0 = i2 / 2;
                this.m0 = i / 2;
            }
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        l(canvas, System.currentTimeMillis());
    }

    public final void e(ImageReceiver imageReceiver) {
        if (imageReceiver != null && this.v0.add(imageReceiver) && this.f0) {
            x(false);
        }
        h();
    }

    public final void f(View view) {
        if (view != null) {
            this.u0.add(view);
        }
    }

    public final void finalize() {
        try {
            this.u0.clear();
            u();
        } finally {
            super.finalize();
        }
    }

    public final boolean g() {
        return this.p0 ? this.B0 != null : (this.h0 == null && this.y) ? false : true;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        int i = 0;
        if (this.y) {
            int[] iArr = this.d;
            int i2 = iArr[2];
            i = (i2 == 90 || i2 == 270) ? iArr[0] : iArr[1];
        }
        return i == 0 ? pm.M(100.0f) : (int) (i * this.q0);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        int i = 0;
        if (this.y) {
            int[] iArr = this.d;
            int i2 = iArr[2];
            i = (i2 == 90 || i2 == 270) ? iArr[1] : iArr[0];
        }
        return i == 0 ? pm.M(100.0f) : (int) (i * this.q0);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        int i = 0;
        if (this.y) {
            int[] iArr = this.d;
            int i2 = iArr[2];
            i = (i2 == 90 || i2 == 270) ? iArr[0] : iArr[1];
        }
        return i == 0 ? pm.M(100.0f) : i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        int i = 0;
        if (this.y) {
            int[] iArr = this.d;
            int i2 = iArr[2];
            i = (i2 == 90 || i2 == 270) ? iArr[1] : iArr[0];
        }
        return i == 0 ? pm.M(100.0f) : i;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    public final void h() {
        if (this.B0 != null) {
            boolean isEmpty = this.v0.isEmpty();
            rn rnVar = this.L0;
            if (!isEmpty) {
                if (rnVar != null) {
                    pm.r(rnVar);
                    this.L0 = null;
                    return;
                }
                return;
            }
            if (rnVar == null) {
                rn rnVar2 = new rn(this, (byte) 3);
                this.L0 = rnVar2;
                pm.i3(rnVar2, 600L);
            }
        }
    }

    public final void i() {
        int i;
        if (!this.f0 || this.U0 || this.f) {
            if (this.X0) {
                this.X0 = false;
                this.T0 = 0;
                sh2.e().g(this.V0);
                return;
            }
            return;
        }
        if (this.X0 || (i = this.d[5]) <= 0) {
            return;
        }
        this.X0 = true;
        this.T0 = 0;
        sh2.e().b(this.V0, i);
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f0;
    }

    public final void j() {
        ed9 ed9Var = this.v0;
        Iterator it = ed9Var.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            ImageReceiver imageReceiver = (ImageReceiver) it.next();
            if (imageReceiver.A1) {
                i++;
            } else {
                ed9Var.remove(imageReceiver);
            }
            int i3 = imageReceiver.F1;
            if (i3 > 0 && this.A0 >= i3) {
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
        qn qnVar = this.n;
        if (qnVar != null) {
            qnVar.b.recycle();
            qnVar.a = null;
            this.n = null;
        }
        qn qnVar2 = this.w;
        if (qnVar2 != null) {
            qnVar2.b.recycle();
            qnVar2.a = null;
            this.w = null;
        }
        uq3 uq3Var = this.j0;
        if (uq3Var != null) {
            uq3Var.recycle();
            this.j0 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                arrayList.clear();
                t();
                return;
            } else {
                qn qnVar3 = (qn) arrayList.get(i);
                qnVar3.b.recycle();
                qnVar3.a = null;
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
        qn qnVar = this.n;
        if (qnVar != null) {
            dz4 dz4Var = this.N0;
            if (dz4Var != null) {
                Bitmap bitmap = qnVar.b;
                BitmapShader bitmapShader = qnVar.a;
                if (bitmapShader == null) {
                    Bitmap bitmap2 = qnVar.b;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                    qnVar.a = bitmapShader;
                }
                int i2 = this.n.e;
                ImageReceiver imageReceiver = (ImageReceiver) dz4Var.b;
                PorterDuffColorFilter porterDuffColorFilter = ImageReceiver.N1;
                BitmapShader bitmapShader2 = bitmapShader;
                wq5 wq5Var = imageReceiver.H1;
                if (wq5Var != null) {
                    wq5Var.g(canvas, bitmap, bitmapShader2, i2, imageReceiver.I1, imageReceiver.J1, 0);
                    return;
                }
                return;
            }
            int[] iArr = this.X;
            int length = iArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    z = false;
                    break;
                } else {
                    if (iArr[i3] != 0) {
                        z = true;
                        break;
                    }
                    i3++;
                }
            }
            Xfermode xfermode = (!z && this.n.f && paint.getAlpha() == 255) ? a1 : null;
            if (paint.getXfermode() != xfermode) {
                paint.setXfermode(xfermode);
            }
            float f = this.b0;
            float f2 = this.c0;
            boolean z2 = this.d0;
            int[] iArr2 = this.d;
            RectF rectF = this.e0;
            if (z2) {
                qn qnVar2 = this.n;
                int i4 = qnVar2.c;
                int i5 = qnVar2.d;
                int i6 = iArr2[2];
                if (i6 == 90 || i6 == 270) {
                    i4 = i5;
                    i5 = i4;
                }
                rectF.set(getBounds());
                float width = rectF.width() / i4;
                this.b0 = width;
                float height = rectF.height() / i5;
                this.c0 = height;
                this.d0 = false;
                f2 = height;
                f = width;
            }
            if (!z) {
                canvas.save();
                canvas.translate(rectF.left, rectF.top);
                int i7 = iArr2[2];
                if (i7 == 90) {
                    canvas.rotate(90.0f);
                    canvas.translate(0.0f, -rectF.width());
                } else if (i7 == 180) {
                    canvas.rotate(180.0f);
                    canvas.translate(-rectF.width(), -rectF.height());
                } else if (i7 == 270) {
                    canvas.rotate(270.0f);
                    canvas.translate(-rectF.height(), 0.0f);
                }
                canvas.scale(f, f2);
                canvas.drawBitmap(this.n.b, 0.0f, 0.0f, paint);
                canvas.restore();
                return;
            }
            qn qnVar3 = this.n;
            BitmapShader bitmapShader3 = qnVar3.a;
            if (bitmapShader3 == null) {
                Bitmap bitmap3 = qnVar3.b;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                bitmapShader3 = new BitmapShader(bitmap3, tileMode2, tileMode2);
                qnVar3.a = bitmapShader3;
            }
            paint.setShader(bitmapShader3);
            Matrix matrix = this.Z;
            matrix.reset();
            matrix.setTranslate(rectF.left, rectF.top);
            int i8 = iArr2[2];
            if (i8 == 90) {
                matrix.preRotate(90.0f);
                matrix.preTranslate(0.0f, -rectF.width());
            } else if (i8 == 180) {
                matrix.preRotate(180.0f);
                matrix.preTranslate(-rectF.width(), -rectF.height());
            } else if (i8 == 270) {
                matrix.preRotate(270.0f);
                matrix.preTranslate(-rectF.height(), 0.0f);
            }
            matrix.preScale(f, f2);
            bitmapShader3.setLocalMatrix(matrix);
            Path path = this.a0;
            boolean z3 = this.y0;
            RectF rectF2 = this.W;
            if (z3) {
                this.y0 = false;
                int i9 = 0;
                while (true) {
                    int length2 = iArr.length;
                    fArr = Y0;
                    if (i9 >= length2) {
                        break;
                    }
                    int i10 = i9 << 1;
                    float f3 = iArr[i9];
                    fArr[i10] = f3;
                    fArr[i10 + 1] = f3;
                    i9++;
                }
                path.rewind();
                path.addRoundRect(rectF2, fArr, Path.Direction.CW);
            }
            int i11 = iArr[0];
            int i12 = iArr[1];
            if (i11 != i12 || i12 != (i = iArr[2]) || i != iArr[3]) {
                canvas.drawPath(path, paint);
            } else {
                float f4 = i11;
                canvas.drawRoundRect(rectF2, f4, f4, paint);
            }
        }
    }

    public final Bitmap m() {
        qn qnVar = this.n;
        if (qnVar != null) {
            return qnVar.b;
        }
        qn qnVar2 = this.r;
        if (qnVar2 != null) {
            return qnVar2.b;
        }
        qn qnVar3 = this.s;
        if (qnVar3 != null) {
            return qnVar3.b;
        }
        return null;
    }

    public final float n() {
        float f;
        int i;
        if (this.d[4] == 0) {
            return 0.0f;
        }
        if (this.Q >= 0) {
            f = this.Q;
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
        if (this.Q >= 0) {
            return (int) this.Q;
        }
        qn qnVar = this.r;
        if (qnVar != null && (i = qnVar.e) != 0) {
            return i;
        }
        qn qnVar2 = this.n;
        if (qnVar2 != null) {
            return qnVar2.e;
        }
        return 0;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.d0 = true;
    }

    public final Bitmap p() {
        int i = this.n0;
        int i2 = this.m0;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, config);
        Canvas canvas = new Canvas(createBitmap);
        AnimatedFileNative a = AnimatedFileNative.a(this.K.getAbsolutePath(), this.d, this.N, this.L, this.w0, false);
        if (a == null) {
            return createBitmap;
        }
        Bitmap bitmap = this.P0;
        if (bitmap == null) {
            int[] iArr = this.d;
            bitmap = Bitmap.createBitmap(Math.max(1, iArr[0]), Math.max(1, iArr[1]), config);
            this.P0 = bitmap;
        }
        a.c(bitmap, false, this.k0, this.l0, true);
        a.f();
        createBitmap.eraseColor(0);
        canvas.save();
        float width = this.n0 / this.P0.getWidth();
        canvas.scale(width, width);
        canvas.drawBitmap(this.P0, 0.0f, 0.0f, (Paint) null);
        canvas.restore();
        return createBitmap;
    }

    public final Bitmap q(long j, boolean z) {
        if (this.y && this.h0 != null) {
            AnimatedFileDrawableStream animatedFileDrawableStream = this.w0;
            if (animatedFileDrawableStream != null) {
                animatedFileDrawableStream.b(false);
                this.w0.d();
            }
            if (!z) {
                this.h0.g(j, z);
            }
            int[] iArr = this.d;
            Bitmap createBitmap = Bitmap.createBitmap(iArr[0], iArr[1], Bitmap.Config.ARGB_8888);
            AnimatedFileNative animatedFileNative = this.h0;
            if ((z ? animatedFileNative.b(j, createBitmap) : animatedFileNative.c(createBitmap, true, 0.0f, 0.0f, true)) != 0) {
                return createBitmap;
            }
            createBitmap.recycle();
        }
        return null;
    }

    public final Bitmap r(boolean z) {
        AnimatedFileNative animatedFileNative = this.h0;
        qn qnVar = this.w;
        if (animatedFileNative == null) {
            if (qnVar != null) {
                return qnVar.b;
            }
            return null;
        }
        if (qnVar == null) {
            if (this.h.isEmpty()) {
                float f = this.d[0];
                float f2 = this.q0;
                this.w = new qn(Bitmap.createBitmap((int) (f * f2), (int) (r0[1] * f2), Bitmap.Config.ARGB_8888));
            } else {
                this.w = (qn) this.h.remove(0);
            }
        }
        this.h0.c(this.w.b, false, this.k0, this.l0, z);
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
        if (this.f0 || this.v0.isEmpty()) {
            return;
        }
        this.f0 = true;
        this.U0 = false;
        x(false);
        pm.h3(this.K0);
        rn rnVar = new rn(this, (byte) 0);
        if (Looper.myLooper() != Looper.getMainLooper()) {
            pm.h3(rnVar);
        } else {
            rnVar.run();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f0 = false;
        rn rnVar = new rn(this, (byte) 0);
        Typeface typeface = pm.a;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            pm.h3(rnVar);
        } else {
            rnVar.run();
        }
    }

    public final void t() {
        Iterator it = this.v0.iterator();
        while (it.hasNext()) {
            ((ImageReceiver) it.next()).invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u() {
        if (!this.u0.isEmpty()) {
            this.O = true;
            return;
        }
        int i = 0;
        this.f0 = false;
        this.g0 = true;
        rn rnVar = new rn(this, 0 == true ? 1 : 0);
        Typeface typeface = pm.a;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            pm.h3(rnVar);
        } else {
            rnVar.run();
        }
        if (this.F0 != null) {
            zl0.d();
            a79.V0.cancelRunnable(this.F0);
            this.F0 = null;
        }
        if (this.e == null) {
            if (this.h0 != null) {
                this.h0.f();
                this.h0 = null;
            }
            ArrayList arrayList = new ArrayList();
            qn qnVar = this.n;
            if (qnVar != null) {
                arrayList.add(qnVar.b);
            }
            qn qnVar2 = this.r;
            if (qnVar2 != null) {
                arrayList.add(qnVar2.b);
            }
            qn qnVar3 = this.s;
            if (qnVar3 != null) {
                arrayList.add(qnVar3.b);
            }
            qn qnVar4 = this.w;
            if (qnVar4 != null) {
                arrayList.add(qnVar4.b);
            }
            ArrayList arrayList2 = this.h;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                qn qnVar5 = (qn) obj;
                if (qnVar5 != null) {
                    arrayList.add(qnVar5.b);
                }
            }
            this.h.clear();
            this.n = null;
            this.r = null;
            this.s = null;
            this.w = null;
            uq3 uq3Var = this.j0;
            if (uq3Var != null) {
                uq3Var.recycle();
                this.j0 = null;
            }
            getPaint().setShader(null);
            pm.B2(arrayList);
        } else {
            this.x = true;
        }
        AnimatedFileDrawableStream animatedFileDrawableStream = this.w0;
        if (animatedFileDrawableStream != null) {
            animatedFileDrawableStream.b(true);
            this.w0 = null;
        }
        rn rnVar2 = new rn(this, (byte) 2);
        if (Looper.myLooper() != Looper.getMainLooper()) {
            pm.h3(rnVar2);
        } else {
            rnVar2.run();
        }
    }

    public final void v(ImageReceiver imageReceiver) {
        ed9 ed9Var = this.v0;
        ed9Var.remove(imageReceiver);
        if (ed9Var.isEmpty()) {
            this.A0 = 0;
        }
        h();
    }

    public final void w(View view) {
        ed9 ed9Var = this.u0;
        ed9Var.remove(view);
        if (ed9Var.isEmpty()) {
            if (this.O) {
                u();
                return;
            }
            int[] iArr = this.Y;
            if (iArr != null) {
                B(iArr);
            }
        }
    }

    public final void x(boolean z) {
        rn rnVar;
        rn rnVar2;
        if (this.e == null || z) {
            if ((!this.b || (this.s != null && (this.M0 || this.Q < 0))) && this.r != null) {
                return;
            }
            if ((this.n == null || !this.f) && g() && !this.x) {
                if ((!this.f0 && (!this.H || this.I)) || this.v0.isEmpty() || this.E0) {
                    return;
                }
                if (!this.x0) {
                    uq3 uq3Var = this.j0;
                    if (uq3Var == null) {
                        uq3Var = new uq3("decodeQueue" + this, true);
                        this.j0 = uq3Var;
                    }
                    if (z && (rnVar = this.e) != null) {
                        uq3Var.cancelRunnable(rnVar);
                    }
                    uq3 uq3Var2 = this.j0;
                    rn rnVar3 = this.J0;
                    this.e = rnVar3;
                    uq3Var2.postRunnable(rnVar3, 0L);
                } else if (this.z0) {
                    rn rnVar4 = this.J0;
                    this.e = rnVar4;
                    vq3.a(rnVar4);
                } else {
                    if (z && (rnVar2 = this.e) != null) {
                        Z0.remove(rnVar2);
                    }
                    ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = Z0;
                    rn rnVar5 = this.J0;
                    this.e = rnVar5;
                    scheduledThreadPoolExecutor.execute(rnVar5);
                }
                this.M0 = true;
            }
        }
    }

    public final void y(long j, boolean z, boolean z2) {
        AnimatedFileDrawableStream animatedFileDrawableStream;
        synchronized (this.U) {
            this.P = j;
            this.Q = j;
            this.M0 = false;
            if (this.h0 != null) {
                this.h0.e();
            }
            if (this.y && (animatedFileDrawableStream = this.w0) != null) {
                animatedFileDrawableStream.b(z);
                this.R = z;
                this.S = z ? 0 : 10;
            }
            if (z2 && this.H) {
                this.I = false;
                if (this.e == null) {
                    x(true);
                } else {
                    this.J = true;
                }
            }
        }
    }

    public final void z(float f, float f2, float f3, float f4) {
        float f5 = f4 + f2;
        float f6 = f3 + f;
        RectF rectF = this.W;
        if (rectF.left == f && rectF.top == f2 && rectF.right == f6 && rectF.bottom == f5) {
            return;
        }
        rectF.set(f, f2, f6, f5);
        this.y0 = true;
    }

    public tn(File file, boolean z, long j, int i, TLRPC.Document document, tq5 tq5Var, Object obj, long j2, int i2, boolean z2) {
        this(file, z, j, i, document, tq5Var, obj, j2, i2, z2, 0, 0, null, document != null ? 1 : 0, true);
    }
}
