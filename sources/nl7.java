// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class nl7 extends Drawable {
    public bq6 A;
    public boolean B;
    public boolean C;
    public final Runnable D;
    public float E;
    public boolean F;
    public final byte G;
    public final byte H;
    public Bitmap I;
    public List J;
    public int K;
    public ImageReceiver L;
    public View M;
    public boolean N;
    public isa O;
    public boolean P;
    public boolean Q;
    public int R;
    public final Runnable S;
    public boolean T;
    public int U;
    public Paint V;
    public BitmapShader W;
    public final Matrix X;
    public final RectF Y;
    private Path Z;
    public final int[] a;
    public final t1d a0;
    public long b;
    public final ia b0;
    public WeakReference c;
    public final md c0;
    public boolean d;
    public final f2d[][] d0;
    public final k63 e;
    public do4 e0;
    public float f;
    public gj4 f0;
    public int g;
    public final Matrix g0;
    public Bitmap h;
    public final float[] h0;
    public Bitmap i;
    public final RectF i0;
    public final Bitmap[] j;
    public final RectF j0;
    public final Paint k;
    public final int[] k0;
    public Canvas l;
    public Canvas m;
    public int n;
    public int o;
    public int p;
    public int q;
    public BitmapShader r;
    public int s;
    public Bitmap t;
    public boolean u;
    public int v;
    public float w;
    public int x;
    public boolean y;
    public boolean z;

    public nl7(boolean z, int i, int i2, int i3, int i4) {
        this.a = new int[]{-12423849, -531317, -7888252, -133430};
        this.e = new k63(0.33d, 0.0d, 0.0d, 1.0d);
        this.f = 1.0f;
        this.j = new Bitmap[3];
        this.k = new Paint();
        this.o = es7.d4;
        this.q = es7.d4;
        this.s = 100;
        this.u = true;
        this.v = -16777216;
        this.w = 1.0f;
        this.x = es7.d4;
        this.D = new ll7(this, (byte) 0);
        this.E = 1.0f;
        this.G = (byte) 60;
        this.H = (byte) 80;
        this.K = -1;
        this.R = -1;
        this.S = new ll7(this, (byte) 1);
        this.X = new Matrix();
        this.Y = new RectF();
        this.a0 = new t1d();
        this.b0 = new ia();
        this.c0 = new md((byte) 20);
        this.d0 = new f2d[4][];
        this.g0 = new Matrix();
        this.h0 = new float[9];
        this.i0 = new RectF();
        this.j0 = new RectF();
        this.k0 = new int[4];
        if (z) {
            this.G = (byte) 80;
            this.H = (byte) 80;
        }
        p(false, i, i2, i3, i4);
        g();
    }

    public static int f(int i, int i2, int i3, int i4) {
        boolean z = Build.VERSION.SDK_INT >= 29;
        if (i(i, i2, i3, i4)) {
            if (z) {
                return -1;
            }
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        if (z) {
            return -16777216;
        }
        if (i2 == 0) {
            i2 = i;
        }
        int x0 = pl.x0(i, i2);
        if (i3 != 0) {
            x0 = pl.x0(i3, x0);
        }
        if (i4 != 0) {
            x0 = pl.x0(i4, x0);
        }
        return (pl.V0(x0, true) & 16777215) | 1677721600;
    }

    public static boolean i(int i, int i2, int i3, int i4) {
        if (i2 == 0) {
            i2 = i;
        }
        int x0 = pl.x0(i, i2);
        if (i3 != 0) {
            x0 = pl.x0(x0, i3);
        }
        if (i4 != 0) {
            x0 = pl.x0(x0, i4);
        }
        return pl.b(Color.red(x0), Color.green(x0), Color.blue(x0))[2] < 0.3f;
    }

    public final void a() {
        this.Q = false;
        boolean k = k();
        if (k != this.P) {
            this.P = k;
            isa isaVar = this.O;
            if (isaVar != null) {
                isaVar.run();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas) {
        Matrix matrix;
        Matrix matrix2;
        RectF rectF;
        Bitmap bitmap;
        int i;
        RectF rectF2;
        int i2;
        int i3;
        int i4;
        f2d f2dVar;
        Rect bounds = getBounds();
        float width = bounds.width();
        float height = bounds.height();
        int i5 = this.x;
        t1d t1dVar = this.a0;
        t1dVar.a = i5;
        Matrix matrix3 = t1dVar.d;
        Matrix matrix4 = t1dVar.c;
        RectF rectF3 = t1dVar.b;
        RectF rectF4 = this.i0;
        rectF4.set(bounds);
        t1dVar.h = this.h;
        boolean j = j();
        t1dVar.i = j;
        if (j) {
            t1dVar.j = this.c0.h0(this.h);
        }
        Bitmap bitmap2 = this.t;
        Runnable runnable = this.S;
        if (bitmap2 == null) {
            if (this.s < 0) {
                t1dVar.j = -16777216;
                rectF3.set(bounds);
                f2d f2dVar2 = this.e0;
                f2dVar = f2dVar2;
                if (f2dVar2 == null) {
                    do4 do4Var = new do4((byte) 28);
                    this.e0 = do4Var;
                    f2dVar = do4Var;
                }
            } else {
                float max = Math.max(width / this.h.getWidth(), height / this.h.getHeight());
                float width2 = this.h.getWidth() * max;
                float height2 = this.h.getHeight() * max;
                float z = dq1.z(width, width2, 2.0f, bounds.left);
                float z2 = dq1.z(height, height2, 2.0f, bounds.top);
                rectF3.set(z, z2, width2 + z, height2 + z2);
                if (!this.T) {
                    rectF3.intersect(rectF4);
                }
                matrix4.setScale(max, max);
                matrix4.postTranslate(z, z2);
                if (t1dVar.i) {
                    f2d f2dVar3 = this.e0;
                    f2dVar = f2dVar3;
                    if (f2dVar3 == null) {
                        do4 do4Var2 = new do4((byte) 28);
                        this.e0 = do4Var2;
                        f2dVar = do4Var2;
                    }
                } else {
                    f2d f2dVar4 = this.f0;
                    f2dVar = f2dVar4;
                    if (f2dVar4 == null) {
                        gj4 gj4Var = new gj4((byte) 25);
                        this.f0 = gj4Var;
                        f2dVar = gj4Var;
                    }
                }
            }
            if (canvas.isHardwareAccelerated()) {
                this.R = -1;
            }
            f2dVar.F(canvas, t1dVar);
            if (this.O != null && !this.Q && k() != this.P) {
                this.Q = true;
                pl.e3(runnable);
            }
            z();
            return;
        }
        Bitmap bitmap3 = this.I;
        List list = this.J;
        int i6 = this.K;
        ia iaVar = this.b0;
        djc djcVar = (djc) iaVar.d;
        djc djcVar2 = (djc) iaVar.c;
        boolean z3 = (bitmap3 == null || list == null) ? false : true;
        if (z3) {
            matrix = matrix4;
        } else {
            matrix = matrix4;
            if (bitmap2.getConfig() == Bitmap.Config.ALPHA_8) {
                matrix2 = matrix3;
                rectF = rectF3;
                bitmap = bitmap2;
                t1dVar.k = bitmap;
                float width3 = bitmap2.getWidth();
                float height3 = bitmap2.getHeight();
                float max2 = Math.max(width / width3, height / height3);
                float f = width3 * max2;
                float z4 = dq1.z(width, f, 2.0f, bounds.left);
                float f2 = height3 * max2;
                float z5 = dq1.z(height, f2, 2.0f, bounds.top);
                int i7 = (int) (this.w * 255.0f);
                int i8 = 2;
                if (canvas.isHardwareAccelerated()) {
                    int i9 = Build.VERSION.SDK_INT;
                    if (i9 >= 33) {
                        i2 = 1;
                    } else if (i9 < 28) {
                        i2 = 3;
                    }
                    if (canvas.isHardwareAccelerated()) {
                        this.R = i2;
                    }
                    i3 = this.s;
                    RectF rectF5 = this.j0;
                    if (i3 < 0) {
                        RectF rectF6 = rectF;
                        rectF6.set(z4, z5, f + z4, f2 + z5);
                        t1dVar.e = max2;
                        t1dVar.f = z4;
                        t1dVar.g = z5;
                        Matrix matrix5 = matrix2;
                        matrix5.setScale(max2, max2);
                        matrix5.postTranslate(z4, z5);
                        Bitmap bitmap4 = this.h;
                        rectF5.set(0.0f, 0.0f, bitmap4.getWidth(), bitmap4.getHeight());
                        matrix.setRectToRect(rectF5, rectF6, Matrix.ScaleToFit.FILL);
                        rectF6.intersect(rectF4);
                        int i10 = this.v;
                        t1dVar.l = mo2.o(i10, ((Color.alpha(i10) * i7) * this.s) / 25500);
                        if (!t1dVar.i) {
                            int i11 = this.v & 16777215;
                            if (i2 == 1) {
                                if (i11 == 0) {
                                    i4 = 4;
                                } else if (i11 == 16777215) {
                                    i4 = this.o <= 63 ? 5 : this.n > 63 ? 6 : 7;
                                }
                                i8 = i4;
                            }
                            i4 = 0;
                            i8 = i4;
                        }
                        n(i2, i8).F(canvas, t1dVar);
                    } else {
                        Matrix matrix6 = matrix2;
                        RectF rectF7 = rectF;
                        rectF7.set(bounds);
                        Bitmap bitmap5 = this.h;
                        rectF5.set(0.0f, 0.0f, bitmap5.getWidth(), bitmap5.getHeight());
                        matrix.setRectToRect(rectF5, rectF7, Matrix.ScaleToFit.FILL);
                        if (this.u && max2 <= 1.4f && max2 >= 0.8f) {
                            max2 = 1.0f;
                        }
                        float f3 = (int) z4;
                        float f4 = (int) z5;
                        t1dVar.e = max2;
                        t1dVar.f = f3;
                        t1dVar.g = f4;
                        matrix6.setScale(max2, max2);
                        matrix6.postTranslate(f3, f4);
                        t1dVar.m = yze.a((i7 * (-this.s)) / 25500.0f, 0.0f, 1.0f);
                        n(i2, t1dVar.i ? 3 : 1).F(canvas, t1dVar);
                    }
                    if (this.O != null && !this.Q && k() != this.P) {
                        this.Q = true;
                        pl.e3(runnable);
                    }
                    z();
                }
                i2 = 2;
                if (canvas.isHardwareAccelerated()) {
                }
                i3 = this.s;
                RectF rectF52 = this.j0;
                if (i3 < 0) {
                }
                if (this.O != null) {
                    this.Q = true;
                    pl.e3(runnable);
                }
                z();
            }
        }
        if (((Bitmap) iaVar.f) != null && !djcVar2.c(bitmap2)) {
            if (!djcVar.c(z3 ? bitmap3 : null) && ((List) iaVar.e) == list && iaVar.b == i6) {
                bitmap = (Bitmap) iaVar.f;
                matrix2 = matrix3;
                rectF = rectF3;
                t1dVar.k = bitmap;
                float width32 = bitmap2.getWidth();
                float height32 = bitmap2.getHeight();
                float max22 = Math.max(width / width32, height / height32);
                float f5 = width32 * max22;
                float z42 = dq1.z(width, f5, 2.0f, bounds.left);
                float f22 = height32 * max22;
                float z52 = dq1.z(height, f22, 2.0f, bounds.top);
                int i72 = (int) (this.w * 255.0f);
                int i82 = 2;
                if (canvas.isHardwareAccelerated()) {
                }
                i2 = 2;
                if (canvas.isHardwareAccelerated()) {
                }
                i3 = this.s;
                RectF rectF522 = this.j0;
                if (i3 < 0) {
                }
                if (this.O != null) {
                }
                z();
            }
        }
        int width4 = bitmap2.getWidth();
        int height4 = bitmap2.getHeight();
        matrix2 = matrix3;
        Bitmap bitmap6 = (Bitmap) iaVar.f;
        if (bitmap6 == null || bitmap6.getWidth() != width4 || ((Bitmap) iaVar.f).getHeight() != height4) {
            iaVar.f = Bitmap.createBitmap(width4, height4, Bitmap.Config.ALPHA_8);
            iaVar.g = new Canvas((Bitmap) iaVar.f);
        }
        ((Bitmap) iaVar.f).eraseColor(0);
        ((Canvas) iaVar.g).drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        if (z3) {
            if (((Paint) iaVar.h) == null) {
                Paint paint = new Paint(3);
                iaVar.h = paint;
                paint.setAlpha(es7.h3);
            }
            int i12 = 0;
            while (i12 < list.size()) {
                if (i12 == i6) {
                    i = i12;
                    rectF2 = rectF3;
                } else {
                    v1d v1dVar = (v1d) list.get(i12);
                    ((Canvas) iaVar.g).save();
                    i = i12;
                    ((Canvas) iaVar.g).concat(v1dVar.b);
                    rectF2 = rectF3;
                    ((Canvas) iaVar.g).drawBitmap(bitmap3, (Rect) null, v1dVar.a, (Paint) iaVar.h);
                    ((Canvas) iaVar.g).restore();
                }
                i12 = i + 1;
                rectF3 = rectF2;
            }
        }
        rectF = rectF3;
        djcVar2.f(bitmap2);
        if (!z3) {
            bitmap3 = null;
        }
        djcVar.f(bitmap3);
        iaVar.e = list;
        iaVar.b = i6;
        bitmap = (Bitmap) iaVar.f;
        t1dVar.k = bitmap;
        float width322 = bitmap2.getWidth();
        float height322 = bitmap2.getHeight();
        float max222 = Math.max(width / width322, height / height322);
        float f52 = width322 * max222;
        float z422 = dq1.z(width, f52, 2.0f, bounds.left);
        float f222 = height322 * max222;
        float z522 = dq1.z(height, f222, 2.0f, bounds.top);
        int i722 = (int) (this.w * 255.0f);
        int i822 = 2;
        if (canvas.isHardwareAccelerated()) {
        }
        i2 = 2;
        if (canvas.isHardwareAccelerated()) {
        }
        i3 = this.s;
        RectF rectF5222 = this.j0;
        if (i3 < 0) {
        }
        if (this.O != null) {
        }
        z();
    }

    public final void c(Bitmap bitmap, int i, float f) {
        int[] iArr = this.a;
        if (iArr[2] == 0 && iArr[3] == 0) {
            int i2 = iArr[1];
            if (i2 == 0) {
                i2 = iArr[0];
            }
            int i3 = iArr[0];
            int[] iArr2 = this.k0;
            iArr2[0] = i3;
            iArr2[1] = iArr[0];
            iArr2[2] = i2;
            iArr2[3] = i2;
            iArr = iArr2;
        }
        Utilities.generateGradient(bitmap, i, f, iArr);
        int i4 = iArr[3] != 0 ? 4 : 3;
        int i5 = es7.d4;
        int i6 = 0;
        for (int i7 = 0; i7 < i4; i7++) {
            int i8 = iArr[i7];
            i5 = Math.min(i5, Math.min(Color.red(i8), Math.min(Color.green(i8), Color.blue(i8))));
            i6 = Math.max(i6, Math.max(Color.red(i8), Math.max(Color.green(i8), Color.blue(i8))));
        }
        if (bitmap == this.h) {
            this.n = i5;
            this.o = i6;
            return;
        }
        if (bitmap == this.i) {
            this.p = i5;
            this.q = i6;
            return;
        }
        for (Bitmap bitmap2 : this.j) {
            if (bitmap2 == bitmap) {
                this.p = Math.min(this.p, i5);
                this.q = Math.max(this.q, i6);
                return;
            }
        }
    }

    public final void d() {
        int i = -1;
        while (i < 3) {
            int i2 = i + 1;
            c(i < 0 ? this.i : this.j[i], this.g, i2 / 3.0f);
            i = i2;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.U <= 0) {
            if (this.T) {
                b(canvas);
                return;
            }
            canvas.save();
            canvas.clipRect(getBounds());
            b(canvas);
            canvas.restore();
            return;
        }
        Rect bounds = getBounds();
        RectF rectF = this.Y;
        rectF.set(bounds);
        if (this.t != null || this.s < 0) {
            Path path = this.Z;
            if (path == null) {
                path = new Path();
                this.Z = path;
            }
            path.rewind();
            Path path2 = this.Z;
            float f = this.U;
            path2.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.Z);
            if (this.T) {
                b(canvas);
            } else {
                canvas.save();
                canvas.clipRect(getBounds());
                b(canvas);
                canvas.restore();
            }
            canvas.restore();
            return;
        }
        Paint paint = this.V;
        if (paint == null) {
            paint = new Paint(3);
            this.V = paint;
        }
        paint.setAlpha(this.x);
        if (j()) {
            this.V.setShader(null);
            this.V.setColor(this.c0.h0(this.h));
            this.V.setAlpha(this.x);
        } else {
            if (this.W == null) {
                Bitmap bitmap = this.h;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                this.W = new BitmapShader(bitmap, tileMode, tileMode);
            }
            float width = bounds.width();
            float height = bounds.height();
            float max = Math.max(width / this.h.getWidth(), height / this.h.getHeight());
            float width2 = ((width - (this.h.getWidth() * max)) / 2.0f) + bounds.left;
            float height2 = ((height - (this.h.getHeight() * max)) / 2.0f) + bounds.top;
            Matrix matrix = this.X;
            matrix.setScale(max, max);
            matrix.postTranslate(width2, height2);
            this.W.setLocalMatrix(matrix);
            this.V.setShader(this.W);
        }
        float f2 = this.U;
        canvas.drawRoundRect(rectF, f2, f2, this.V);
        z();
    }

    public final int e() {
        int[] iArr = this.a;
        return i(iArr[0], iArr[1], iArr[2], iArr[3]) ? -1 : -16777216;
    }

    public final void g() {
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        byte b = this.G;
        byte b2 = this.H;
        Bitmap createBitmap = Bitmap.createBitmap(b, b2, config);
        this.h = createBitmap;
        createBitmap.setHasAlpha(false);
        for (int i = 0; i < 3; i++) {
            Bitmap createBitmap2 = Bitmap.createBitmap(b, b2, Bitmap.Config.ARGB_8888);
            this.j[i] = createBitmap2;
            createBitmap2.setHasAlpha(false);
        }
        this.l = new Canvas(this.h);
        Bitmap createBitmap3 = Bitmap.createBitmap(b, b2, Bitmap.Config.ARGB_8888);
        this.i = createBitmap3;
        createBitmap3.setHasAlpha(false);
        this.m = new Canvas(this.i);
        c(this.h, this.g, this.e.getInterpolation(this.f));
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.x;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Bitmap bitmap = this.t;
        return bitmap != null ? bitmap.getHeight() : super.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Bitmap bitmap = this.t;
        return bitmap != null ? bitmap.getWidth() : super.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    public final void h() {
        invalidateSelf();
        WeakReference weakReference = this.c;
        if (weakReference != null && weakReference.get() != null) {
            ((View) this.c.get()).invalidate();
        }
        if (this.y) {
            es7.e().k(es7.m4, new Object[0]);
            z();
            Runnable runnable = this.D;
            pl.r(runnable);
            pl.f3(runnable, 16L);
        }
    }

    public final boolean j() {
        int[] iArr = this.a;
        int i = iArr[0];
        int i2 = iArr[2];
        if (i2 == 0 && iArr[3] == 0) {
            int i3 = iArr[1];
            return i3 == 0 || i3 == i;
        }
        int i4 = iArr[3];
        return i4 == 0 ? iArr[1] == i && i2 == i : iArr[1] == i && i2 == i && i4 == i;
    }

    public final boolean k() {
        return this.R == 3 && this.f >= 1.0f && !this.F && this.w >= 1.0f;
    }

    public final void l() {
        this.N = true;
        ImageReceiver imageReceiver = this.L;
        if (imageReceiver != null) {
            imageReceiver.I();
        }
    }

    public final void m() {
        this.N = false;
        ImageReceiver imageReceiver = this.L;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
    }

    public final f2d n(int i, int i2) {
        f2d[][] f2dVarArr = this.d0;
        f2d[] f2dVarArr2 = f2dVarArr[i];
        if (f2dVarArr2 == null) {
            f2dVarArr2 = new f2d[8];
            f2dVarArr[i] = f2dVarArr2;
        }
        f2d f2dVar = f2dVarArr2[i2];
        if (f2dVar == null) {
            byte b = 1;
            if (i != 1 || Build.VERSION.SDK_INT < 33) {
                byte b2 = 0;
                if (i == 3) {
                    f2dVar = i2 != 0 ? i2 != 1 ? i2 != 2 ? new rcc((byte) 1) : new rcc((byte) 2) : new rcc((byte) 0) : new scc();
                } else if (i2 == 0) {
                    PorterDuffXfermode porterDuffXfermode = us2.a;
                    f2dVar = new ts2();
                } else if (i2 == 1) {
                    PorterDuffXfermode porterDuffXfermode2 = us2.a;
                    f2dVar = new rs2();
                } else if (i2 != 2) {
                    PorterDuffXfermode porterDuffXfermode3 = us2.a;
                    f2dVar = new ss2(b2);
                } else {
                    PorterDuffXfermode porterDuffXfermode4 = us2.a;
                    f2dVar = new ss2(b);
                }
            } else if (i2 == 0) {
                PorterDuffXfermode porterDuffXfermode5 = kc.a;
                f2dVar = new hc();
            } else if (i2 == 1) {
                PorterDuffXfermode porterDuffXfermode6 = kc.a;
                f2dVar = new fc();
            } else if (i2 == 2) {
                PorterDuffXfermode porterDuffXfermode7 = kc.a;
                f2dVar = new jc("uniform shader shaderPattern;\nlayout(color) uniform half4 colorGradient;\nlayout(color) uniform half4 colorSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    return half4(mix(colorGradient.rgb, colorSoftLight.rgb, a), 1.0);\n}\n");
            } else if (i2 == 4) {
                PorterDuffXfermode porterDuffXfermode8 = kc.a;
                f2dVar = new ic("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform half strength;\nhalf4 main(float2 p) {\n    half3 g = shaderGradient.eval(p).rgb;\n    return half4(mix(g, g * g, strength * shaderPattern.eval(p).a), 1.0);\n}\n");
            } else if (i2 == 5) {
                PorterDuffXfermode porterDuffXfermode9 = kc.a;
                f2dVar = new ic("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform half strength;\nhalf4 main(float2 p) {\n    half3 g = shaderGradient.eval(p).rgb;\n    half3 s = ((16.0 * g - 12.0) * g + 4.0) * g;\n    return half4(mix(g, s, strength * shaderPattern.eval(p).a), 1.0);\n}\n");
            } else if (i2 == 6) {
                PorterDuffXfermode porterDuffXfermode10 = kc.a;
                f2dVar = new ic("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform half strength;\nhalf4 main(float2 p) {\n    half3 g = shaderGradient.eval(p).rgb;\n    return half4(mix(g, sqrt(g), strength * shaderPattern.eval(p).a), 1.0);\n}\n");
            } else if (i2 != 7) {
                PorterDuffXfermode porterDuffXfermode11 = kc.a;
                f2dVar = new gc("uniform shader shaderPattern;\nlayout(color) uniform half4 color;\nhalf4 main(float2 p) {\n    return half4(color.rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
            } else {
                PorterDuffXfermode porterDuffXfermode12 = kc.a;
                f2dVar = new ic("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform half strength;\nhalf4 main(float2 p) {\n    half3 g = shaderGradient.eval(p).rgb;\n    half3 s = min(((16.0 * g - 12.0) * g + 4.0) * g, sqrt(g));\n    return half4(mix(g, s, strength * shaderPattern.eval(p).a), 1.0);\n}\n");
            }
            f2dVarArr2[i2] = f2dVar;
        }
        return f2dVar;
    }

    public final void o(boolean z) {
        if (this.f < 1.0f) {
            return;
        }
        this.C = true;
        this.f = 0.0f;
        this.B = z;
        a();
        h();
    }

    public final void p(boolean z, int i, int i2, int i3, int i4) {
        int[] iArr = this.a;
        if (iArr[0] == i && iArr[1] == i2 && iArr[2] == i3 && iArr[3] == i4) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        iArr[2] = i3;
        iArr[3] = i4;
        Bitmap bitmap = this.h;
        if (bitmap != null) {
            c(bitmap, this.g, this.e.getInterpolation(this.f));
            if (z) {
                h();
            }
        }
    }

    public final void q(View view) {
        if (this.M == view) {
            return;
        }
        this.M = view;
        ImageReceiver imageReceiver = this.L;
        if (imageReceiver != null) {
            imageReceiver.p0(view);
        }
        h();
    }

    public final void r(isa isaVar) {
        this.O = isaVar;
        this.P = k();
    }

    public final void s(View view) {
        this.c = new WeakReference(view);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.x = i;
    }

    public final void t(float f) {
        this.w = f;
        a();
        h();
    }

    public final void u(int i, Bitmap bitmap) {
        this.s = i;
        this.t = bitmap;
        this.u = true;
        h();
    }

    public final void v(int i) {
        this.v = i;
        h();
    }

    public final void w(int i) {
        this.g = i;
        if (i < 0) {
            i = 0;
            this.g = 0;
        } else if (i > 7) {
            this.g = 7;
            i = 7;
        }
        c(this.h, i, this.e.getInterpolation(this.f));
    }

    public final void x(boolean z) {
        if (this.f < 1.0f || !hc6.e(32)) {
            h();
            return;
        }
        this.C = false;
        this.B = false;
        this.z = z;
        this.f = 0.0f;
        int i = this.g - 1;
        this.g = i;
        if (i < 0) {
            this.g = 7;
        }
        a();
        h();
        this.m.drawBitmap(this.h, 0.0f, 0.0f, (Paint) null);
        this.p = this.n;
        this.q = this.o;
        d();
    }

    public final void y() {
        if (this.f < 1.0f) {
            return;
        }
        this.C = false;
        this.z = true;
        this.B = true;
        this.f = 0.0f;
        a();
        h();
        c(this.i, this.g, 0.0f);
        d();
    }

    public final void z() {
        float f;
        float f2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.b;
        if (j > 20) {
            j = 17;
        }
        this.b = elapsedRealtime;
        if (j > 1) {
            boolean z = this.F;
            if (z && this.f == 1.0f) {
                this.f = 0.0f;
            }
            float f3 = this.f;
            if (f3 < 1.0f) {
                boolean z2 = true;
                boolean z3 = this.y || this.C;
                if (z) {
                    float f4 = ((j / 12000.0f) * this.E) + f3;
                    this.f = f4;
                    if (f4 >= 1.0f) {
                        this.f = 0.0f;
                        f4 = 0.0f;
                    }
                    int i = (int) (f4 / 0.125f);
                    this.g = i;
                    f = 1.0f - ((f4 - (i * 0.125f)) / 0.125f);
                } else {
                    boolean z4 = this.C;
                    k63 k63Var = this.e;
                    if (z4) {
                        float interpolation = k63Var.getInterpolation(f3);
                        char c = interpolation <= 0.25f ? (char) 0 : interpolation <= 0.5f ? (char) 1 : interpolation <= 0.75f ? (char) 2 : (char) 3;
                        bq6 bq6Var = this.A;
                        if (bq6Var != null) {
                            f2 = ((Float) bq6Var.j(this)).floatValue();
                            this.f = f2;
                        } else {
                            f2 = (j / (this.B ? 1000.0f : 2000.0f)) + this.f;
                            this.f = f2;
                        }
                        if (f2 > 1.0f) {
                            this.f = 1.0f;
                            f2 = 1.0f;
                        }
                        if (this.A == null && !this.d) {
                            f2 = k63Var.getInterpolation(f2);
                        }
                        if (this.d && (f2 == 0.0f || f2 == 1.0f)) {
                            this.d = false;
                        }
                        if ((c == 0 && f2 > 0.25f) || ((c == 1 && f2 > 0.5f) || (c == 2 && f2 > 0.75f))) {
                            boolean z5 = this.B;
                            int i2 = this.g;
                            if (z5) {
                                int i3 = i2 + 1;
                                this.g = i3;
                                if (i3 > 7) {
                                    this.g = 0;
                                }
                            } else {
                                int i4 = i2 - 1;
                                this.g = i4;
                                if (i4 < 0) {
                                    this.g = 7;
                                }
                            }
                        }
                        if (f2 > 0.25f) {
                            f2 = f2 <= 0.5f ? f2 - 0.25f : f2 <= 0.75f ? f2 - 0.5f : f2 - 0.75f;
                        }
                        float f5 = f2 / 0.25f;
                        if (this.B) {
                            f = 1.0f - f5;
                            if (this.f >= 1.0f) {
                                int i5 = this.g + 1;
                                this.g = i5;
                                if (i5 > 7) {
                                    this.g = 0;
                                }
                                f = 1.0f;
                            }
                        } else {
                            f = f5;
                        }
                        z2 = z3;
                    } else {
                        bq6 bq6Var2 = this.A;
                        if (bq6Var2 != null) {
                            f = ((Float) bq6Var2.j(this)).floatValue();
                            this.f = f;
                        } else {
                            f = (j / (this.z ? 300.0f : 500.0f)) + f3;
                            this.f = f;
                        }
                        if (f > 1.0f) {
                            this.f = 1.0f;
                            f = 1.0f;
                        }
                        if (this.A == null && !this.d) {
                            f = k63Var.getInterpolation(f);
                        }
                        if (this.d && (f == 0.0f || f == 1.0f)) {
                            this.d = false;
                        }
                        if (this.B) {
                            f = 1.0f - f;
                            if (this.f >= 1.0f) {
                                int i6 = this.g + 1;
                                this.g = i6;
                                if (i6 > 7) {
                                    this.g = 0;
                                }
                                f = 1.0f;
                            }
                        }
                        z2 = z3;
                    }
                }
                if (z2) {
                    c(this.h, this.g, f);
                } else {
                    this.n = this.p;
                    this.o = this.q;
                    Canvas canvas = this.l;
                    Paint paint = this.k;
                    Bitmap[] bitmapArr = this.j;
                    if (f != 1.0f) {
                        int i7 = (int) (f / 0.33333334f);
                        if (i7 == 0) {
                            canvas.drawBitmap(this.i, 0.0f, 0.0f, (Paint) null);
                        } else {
                            canvas.drawBitmap(bitmapArr[i7 - 1], 0.0f, 0.0f, (Paint) null);
                        }
                        paint.setAlpha((int) (((f - (i7 * 0.33333334f)) / 0.33333334f) * 255.0f));
                        this.l.drawBitmap(bitmapArr[i7], 0.0f, 0.0f, paint);
                    } else {
                        canvas.drawBitmap(bitmapArr[2], 0.0f, 0.0f, paint);
                    }
                }
                h();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    public nl7(int i, int i2, int i3, int i4) {
        this(false, i, i2, i3, i4);
    }

    public nl7() {
        this.a = new int[]{-12423849, -531317, -7888252, -133430};
        this.e = new k63(0.33d, 0.0d, 0.0d, 1.0d);
        this.f = 1.0f;
        this.j = new Bitmap[3];
        this.k = new Paint();
        this.o = es7.d4;
        this.q = es7.d4;
        this.s = 100;
        this.u = true;
        this.v = -16777216;
        this.w = 1.0f;
        this.x = es7.d4;
        this.D = new ll7(this, (byte) 0);
        this.E = 1.0f;
        this.G = (byte) 60;
        this.H = (byte) 80;
        this.K = -1;
        this.R = -1;
        this.S = new ll7(this, (byte) 1);
        this.X = new Matrix();
        this.Y = new RectF();
        this.a0 = new t1d();
        this.b0 = new ia();
        this.c0 = new md((byte) 20);
        this.d0 = new f2d[4][];
        this.g0 = new Matrix();
        this.h0 = new float[9];
        this.i0 = new RectF();
        this.j0 = new RectF();
        this.k0 = new int[4];
        g();
    }
}
