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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class nl7 extends Drawable {
    public float A;
    public boolean B;
    public final byte C;
    public final byte D;
    public Bitmap E;
    public List F;
    public int G;
    public ImageReceiver H;
    public View I;
    public boolean J;
    public isa K;
    public boolean L;
    public boolean M;
    public int N;
    public final Runnable O;
    public int P;
    public Paint Q;
    public BitmapShader R;
    public final Matrix S;
    public final RectF T;
    private Path U;
    public final t1d V;
    public final ia W;
    public final ld X;
    public final f2d[][] Y;
    public co4 Z;
    public final int[] a;
    public gj4 a0;
    public long b;
    public final Matrix b0;
    public WeakReference c;
    public final float[] c0;
    public boolean d;
    public final RectF d0;
    public final j63 e;
    public final RectF e0;
    public float f;
    public final int[] f0;
    public int g;
    public Bitmap h;
    public Bitmap i;
    public final Bitmap[] j;
    public final Paint k;
    public Canvas l;
    public Canvas m;
    public BitmapShader n;
    public int o;
    public Bitmap p;
    public boolean q;
    public int r;
    public float s;
    public int t;
    public boolean u;
    public boolean v;
    public aq6 w;
    public boolean x;
    public boolean y;
    public final Runnable z;

    public nl7(boolean z, int i, int i2, int i3, int i4) {
        this.a = new int[]{-12423849, -531317, -7888252, -133430};
        this.e = new j63(0.33d, 0.0d, 0.0d, 1.0d);
        this.f = 1.0f;
        this.j = new Bitmap[3];
        this.k = new Paint();
        this.o = 100;
        this.q = true;
        this.r = -16777216;
        this.s = 1.0f;
        this.t = es7.d4;
        this.z = new ll7(this, (byte) 0);
        this.A = 1.0f;
        this.C = (byte) 60;
        this.D = (byte) 80;
        this.G = -1;
        this.N = -1;
        this.O = new ll7(this, (byte) 1);
        this.S = new Matrix();
        this.T = new RectF();
        this.V = new t1d();
        this.W = new ia();
        this.X = new ld((byte) 20);
        this.Y = new f2d[4][];
        this.b0 = new Matrix();
        this.c0 = new float[9];
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new int[4];
        if (z) {
            this.C = (byte) 80;
            this.D = (byte) 80;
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
        int x0 = ol.x0(i, i2);
        if (i3 != 0) {
            x0 = ol.x0(i3, x0);
        }
        if (i4 != 0) {
            x0 = ol.x0(i4, x0);
        }
        return (ol.V0(x0, true) & 16777215) | 1677721600;
    }

    public static boolean i(int i, int i2, int i3, int i4) {
        if (i2 == 0) {
            i2 = i;
        }
        int x0 = ol.x0(i, i2);
        if (i3 != 0) {
            x0 = ol.x0(x0, i3);
        }
        if (i4 != 0) {
            x0 = ol.x0(x0, i4);
        }
        return ol.b(Color.red(x0), Color.green(x0), Color.blue(x0))[2] < 0.3f;
    }

    public final void a() {
        this.M = false;
        boolean k = k();
        if (k != this.L) {
            this.L = k;
            isa isaVar = this.K;
            if (isaVar != null) {
                isaVar.run();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0299  */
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
        Canvas canvas2;
        f2d f2dVar;
        canvas.save();
        canvas.clipRect(getBounds());
        Rect bounds = getBounds();
        float width = bounds.width();
        float height = bounds.height();
        int i4 = this.t;
        t1d t1dVar = this.V;
        t1dVar.a = i4;
        Matrix matrix3 = t1dVar.d;
        Matrix matrix4 = t1dVar.c;
        RectF rectF3 = t1dVar.b;
        RectF rectF4 = this.d0;
        rectF4.set(bounds);
        t1dVar.h = this.h;
        boolean j = j();
        t1dVar.i = j;
        if (j) {
            t1dVar.j = this.X.h0(this.h);
        }
        Bitmap bitmap2 = this.p;
        Runnable runnable = this.O;
        if (bitmap2 == null) {
            if (this.o < 0) {
                t1dVar.j = -16777216;
                rectF3.set(bounds);
                f2d f2dVar2 = this.Z;
                f2dVar = f2dVar2;
                if (f2dVar2 == null) {
                    co4 co4Var = new co4((byte) 28);
                    this.Z = co4Var;
                    f2dVar = co4Var;
                }
            } else {
                float max = Math.max(width / this.h.getWidth(), height / this.h.getHeight());
                float width2 = this.h.getWidth() * max;
                float height2 = this.h.getHeight() * max;
                float z = cq1.z(width, width2, 2.0f, bounds.left);
                float z2 = cq1.z(height, height2, 2.0f, bounds.top);
                rectF3.set(z, z2, width2 + z, height2 + z2);
                rectF3.intersect(rectF4);
                matrix4.setScale(max, max);
                matrix4.postTranslate(z, z2);
                if (t1dVar.i) {
                    f2d f2dVar3 = this.Z;
                    f2dVar = f2dVar3;
                    if (f2dVar3 == null) {
                        co4 co4Var2 = new co4((byte) 28);
                        this.Z = co4Var2;
                        f2dVar = co4Var2;
                    }
                } else {
                    f2d f2dVar4 = this.a0;
                    f2dVar = f2dVar4;
                    if (f2dVar4 == null) {
                        gj4 gj4Var = new gj4((byte) 25);
                        this.a0 = gj4Var;
                        f2dVar = gj4Var;
                    }
                }
            }
            if (canvas.isHardwareAccelerated()) {
                this.N = -1;
            }
            f2dVar.F(canvas, t1dVar);
            if (this.K != null && !this.M && k() != this.L) {
                this.M = true;
                ol.d3(runnable);
            }
            z();
            canvas2 = canvas;
        } else {
            Bitmap bitmap3 = this.E;
            List list = this.F;
            int i5 = this.G;
            ia iaVar = this.W;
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
                    float z4 = cq1.z(width, f, 2.0f, bounds.left);
                    float f2 = height3 * max2;
                    float z5 = cq1.z(height, f2, 2.0f, bounds.top);
                    int i6 = (int) (this.s * 255.0f);
                    if (canvas.isHardwareAccelerated()) {
                        int i7 = Build.VERSION.SDK_INT;
                        if (i7 >= 33) {
                            i2 = 1;
                        } else if (i7 < 28) {
                            i2 = 3;
                        }
                        if (canvas.isHardwareAccelerated()) {
                            this.N = i2;
                        }
                        i3 = this.o;
                        RectF rectF5 = this.e0;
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
                            int i8 = this.r;
                            t1dVar.l = lo2.o(i8, ((Color.alpha(i8) * i6) * this.o) / 25500);
                            canvas2 = canvas;
                            n(i2, t1dVar.i ? 2 : 0).F(canvas2, t1dVar);
                        } else {
                            canvas2 = canvas;
                            Matrix matrix6 = matrix2;
                            RectF rectF7 = rectF;
                            rectF7.set(bounds);
                            Bitmap bitmap5 = this.h;
                            rectF5.set(0.0f, 0.0f, bitmap5.getWidth(), bitmap5.getHeight());
                            matrix.setRectToRect(rectF5, rectF7, Matrix.ScaleToFit.FILL);
                            if (this.q && max2 <= 1.4f && max2 >= 0.8f) {
                                max2 = 1.0f;
                            }
                            float f3 = (int) z4;
                            float f4 = (int) z5;
                            t1dVar.e = max2;
                            t1dVar.f = f3;
                            t1dVar.g = f4;
                            matrix6.setScale(max2, max2);
                            matrix6.postTranslate(f3, f4);
                            t1dVar.m = zze.a((i6 * (-this.o)) / 25500.0f, 0.0f, 1.0f);
                            n(i2, t1dVar.i ? 3 : 1).F(canvas2, t1dVar);
                        }
                        if (this.K != null && !this.M && k() != this.L) {
                            this.M = true;
                            ol.d3(runnable);
                        }
                        z();
                    }
                    i2 = 2;
                    if (canvas.isHardwareAccelerated()) {
                    }
                    i3 = this.o;
                    RectF rectF52 = this.e0;
                    if (i3 < 0) {
                    }
                    if (this.K != null) {
                        this.M = true;
                        ol.d3(runnable);
                    }
                    z();
                }
            }
            if (((Bitmap) iaVar.f) != null && !djcVar2.c(bitmap2)) {
                if (!djcVar.c(z3 ? bitmap3 : null) && ((List) iaVar.e) == list && iaVar.b == i5) {
                    bitmap = (Bitmap) iaVar.f;
                    matrix2 = matrix3;
                    rectF = rectF3;
                    t1dVar.k = bitmap;
                    float width32 = bitmap2.getWidth();
                    float height32 = bitmap2.getHeight();
                    float max22 = Math.max(width / width32, height / height32);
                    float f5 = width32 * max22;
                    float z42 = cq1.z(width, f5, 2.0f, bounds.left);
                    float f22 = height32 * max22;
                    float z52 = cq1.z(height, f22, 2.0f, bounds.top);
                    int i62 = (int) (this.s * 255.0f);
                    if (canvas.isHardwareAccelerated()) {
                    }
                    i2 = 2;
                    if (canvas.isHardwareAccelerated()) {
                    }
                    i3 = this.o;
                    RectF rectF522 = this.e0;
                    if (i3 < 0) {
                    }
                    if (this.K != null) {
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
                int i9 = 0;
                while (i9 < list.size()) {
                    if (i9 == i5) {
                        i = i9;
                        rectF2 = rectF3;
                    } else {
                        v1d v1dVar = (v1d) list.get(i9);
                        ((Canvas) iaVar.g).save();
                        i = i9;
                        ((Canvas) iaVar.g).concat(v1dVar.b);
                        rectF2 = rectF3;
                        ((Canvas) iaVar.g).drawBitmap(bitmap3, (Rect) null, v1dVar.a, (Paint) iaVar.h);
                        ((Canvas) iaVar.g).restore();
                    }
                    i9 = i + 1;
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
            iaVar.b = i5;
            bitmap = (Bitmap) iaVar.f;
            t1dVar.k = bitmap;
            float width322 = bitmap2.getWidth();
            float height322 = bitmap2.getHeight();
            float max222 = Math.max(width / width322, height / height322);
            float f52 = width322 * max222;
            float z422 = cq1.z(width, f52, 2.0f, bounds.left);
            float f222 = height322 * max222;
            float z522 = cq1.z(height, f222, 2.0f, bounds.top);
            int i622 = (int) (this.s * 255.0f);
            if (canvas.isHardwareAccelerated()) {
            }
            i2 = 2;
            if (canvas.isHardwareAccelerated()) {
            }
            i3 = this.o;
            RectF rectF5222 = this.e0;
            if (i3 < 0) {
            }
            if (this.K != null) {
            }
            z();
        }
        canvas2.restore();
    }

    public final void c(Bitmap bitmap, int i, float f) {
        int[] iArr = this.a;
        if (iArr[2] != 0 || iArr[3] != 0) {
            Utilities.generateGradient(bitmap, i, f, iArr);
            return;
        }
        int i2 = iArr[1];
        if (i2 == 0) {
            i2 = iArr[0];
        }
        int i3 = iArr[0];
        int[] iArr2 = this.f0;
        iArr2[0] = i3;
        iArr2[1] = iArr[0];
        iArr2[2] = i2;
        iArr2[3] = i2;
        Utilities.generateGradient(bitmap, i, f, iArr2);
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
        if (this.P <= 0) {
            b(canvas);
            return;
        }
        Rect bounds = getBounds();
        RectF rectF = this.T;
        rectF.set(bounds);
        if (this.p != null || this.o < 0) {
            Path path = this.U;
            if (path == null) {
                path = new Path();
                this.U = path;
            }
            path.rewind();
            Path path2 = this.U;
            int i = this.P;
            path2.addRoundRect(rectF, i, i, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.U);
            b(canvas);
            canvas.restore();
            return;
        }
        Paint paint = this.Q;
        if (paint == null) {
            paint = new Paint(3);
            this.Q = paint;
        }
        paint.setAlpha(this.t);
        if (j()) {
            this.Q.setShader(null);
            this.Q.setColor(this.X.h0(this.h));
            this.Q.setAlpha(this.t);
        } else {
            if (this.R == null) {
                Bitmap bitmap = this.h;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                this.R = new BitmapShader(bitmap, tileMode, tileMode);
            }
            float width = bounds.width();
            float height = bounds.height();
            float max = Math.max(width / this.h.getWidth(), height / this.h.getHeight());
            float width2 = ((width - (this.h.getWidth() * max)) / 2.0f) + bounds.left;
            float height2 = ((height - (this.h.getHeight() * max)) / 2.0f) + bounds.top;
            Matrix matrix = this.S;
            matrix.setScale(max, max);
            matrix.postTranslate(width2, height2);
            this.R.setLocalMatrix(matrix);
            this.Q.setShader(this.R);
        }
        float f = this.P;
        canvas.drawRoundRect(rectF, f, f, this.Q);
        z();
    }

    public final int e() {
        int[] iArr = this.a;
        return i(iArr[0], iArr[1], iArr[2], iArr[3]) ? -1 : -16777216;
    }

    public final void g() {
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        byte b = this.C;
        byte b2 = this.D;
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
        return this.t;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Bitmap bitmap = this.p;
        return bitmap != null ? bitmap.getHeight() : super.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Bitmap bitmap = this.p;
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
        if (this.u) {
            es7.e().k(es7.m4, new Object[0]);
            z();
            Runnable runnable = this.z;
            ol.r(runnable);
            ol.e3(runnable, 16L);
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
        return this.N == 3 && this.f >= 1.0f && !this.B && this.s >= 1.0f;
    }

    public final void l() {
        this.J = true;
        ImageReceiver imageReceiver = this.H;
        if (imageReceiver != null) {
            imageReceiver.I();
        }
    }

    public final void m() {
        this.J = false;
        ImageReceiver imageReceiver = this.H;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
    }

    public final f2d n(int i, int i2) {
        f2d[][] f2dVarArr = this.Y;
        f2d[] f2dVarArr2 = f2dVarArr[i];
        if (f2dVarArr2 == null) {
            f2dVarArr2 = new f2d[4];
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
                    PorterDuffXfermode porterDuffXfermode = ts2.a;
                    f2dVar = new ss2();
                } else if (i2 == 1) {
                    PorterDuffXfermode porterDuffXfermode2 = ts2.a;
                    f2dVar = new qs2();
                } else if (i2 != 2) {
                    PorterDuffXfermode porterDuffXfermode3 = ts2.a;
                    f2dVar = new rs2(b2);
                } else {
                    PorterDuffXfermode porterDuffXfermode4 = ts2.a;
                    f2dVar = new rs2(b);
                }
            } else if (i2 == 0) {
                PorterDuffXfermode porterDuffXfermode5 = jc.a;
                f2dVar = new hc();
            } else if (i2 == 1) {
                PorterDuffXfermode porterDuffXfermode6 = jc.a;
                f2dVar = new fc();
            } else if (i2 != 2) {
                PorterDuffXfermode porterDuffXfermode7 = jc.a;
                f2dVar = new gc("uniform shader shaderPattern;\nlayout(color) uniform half4 color;\nhalf4 main(float2 p) {\n    return half4(color.rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
            } else {
                PorterDuffXfermode porterDuffXfermode8 = jc.a;
                f2dVar = new ic("uniform shader shaderPattern;\nlayout(color) uniform half4 colorGradient;\nlayout(color) uniform half4 colorSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    return half4(mix(colorGradient.rgb, colorSoftLight.rgb, a), 1.0);\n}\n");
            }
            f2dVarArr2[i2] = f2dVar;
        }
        return f2dVar;
    }

    public final void o(boolean z) {
        if (this.f < 1.0f) {
            return;
        }
        this.y = true;
        this.f = 0.0f;
        this.x = z;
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
        if (this.I == view) {
            return;
        }
        this.I = view;
        ImageReceiver imageReceiver = this.H;
        if (imageReceiver != null) {
            imageReceiver.p0(view);
        }
        h();
    }

    public final void r(isa isaVar) {
        this.K = isaVar;
        this.L = k();
    }

    public final void s(View view) {
        this.c = new WeakReference(view);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.t = i;
    }

    public final void t(float f) {
        this.s = f;
        a();
        h();
    }

    public final void u(int i, Bitmap bitmap) {
        this.o = i;
        this.p = bitmap;
        this.q = true;
        h();
    }

    public final void v(int i) {
        this.r = i;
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
        if (this.f < 1.0f || !gc6.e(32)) {
            h();
            return;
        }
        this.y = false;
        this.x = false;
        this.v = z;
        this.f = 0.0f;
        int i = this.g - 1;
        this.g = i;
        if (i < 0) {
            this.g = 7;
        }
        a();
        h();
        this.m.drawBitmap(this.h, 0.0f, 0.0f, (Paint) null);
        d();
    }

    public final void y() {
        if (this.f < 1.0f) {
            return;
        }
        this.y = false;
        this.v = true;
        this.x = true;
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
            boolean z = this.B;
            if (z && this.f == 1.0f) {
                this.f = 0.0f;
            }
            float f3 = this.f;
            if (f3 < 1.0f) {
                boolean z2 = true;
                boolean z3 = this.u || this.y;
                if (z) {
                    float f4 = ((j / 12000.0f) * this.A) + f3;
                    this.f = f4;
                    if (f4 >= 1.0f) {
                        this.f = 0.0f;
                        f4 = 0.0f;
                    }
                    int i = (int) (f4 / 0.125f);
                    this.g = i;
                    f = 1.0f - ((f4 - (i * 0.125f)) / 0.125f);
                } else {
                    boolean z4 = this.y;
                    j63 j63Var = this.e;
                    if (z4) {
                        float interpolation = j63Var.getInterpolation(f3);
                        char c = interpolation <= 0.25f ? (char) 0 : interpolation <= 0.5f ? (char) 1 : interpolation <= 0.75f ? (char) 2 : (char) 3;
                        aq6 aq6Var = this.w;
                        if (aq6Var != null) {
                            f2 = ((Float) aq6Var.j(this)).floatValue();
                            this.f = f2;
                        } else {
                            f2 = (j / (this.x ? 1000.0f : 2000.0f)) + this.f;
                            this.f = f2;
                        }
                        if (f2 > 1.0f) {
                            this.f = 1.0f;
                            f2 = 1.0f;
                        }
                        if (this.w == null && !this.d) {
                            f2 = j63Var.getInterpolation(f2);
                        }
                        if (this.d && (f2 == 0.0f || f2 == 1.0f)) {
                            this.d = false;
                        }
                        if ((c == 0 && f2 > 0.25f) || ((c == 1 && f2 > 0.5f) || (c == 2 && f2 > 0.75f))) {
                            boolean z5 = this.x;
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
                        if (this.x) {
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
                        aq6 aq6Var2 = this.w;
                        if (aq6Var2 != null) {
                            f = ((Float) aq6Var2.j(this)).floatValue();
                            this.f = f;
                        } else {
                            f = (j / (this.v ? 300.0f : 500.0f)) + f3;
                            this.f = f;
                        }
                        if (f > 1.0f) {
                            this.f = 1.0f;
                            f = 1.0f;
                        }
                        if (this.w == null && !this.d) {
                            f = j63Var.getInterpolation(f);
                        }
                        if (this.d && (f == 0.0f || f == 1.0f)) {
                            this.d = false;
                        }
                        if (this.x) {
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
        this.e = new j63(0.33d, 0.0d, 0.0d, 1.0d);
        this.f = 1.0f;
        this.j = new Bitmap[3];
        this.k = new Paint();
        this.o = 100;
        this.q = true;
        this.r = -16777216;
        this.s = 1.0f;
        this.t = es7.d4;
        this.z = new ll7(this, (byte) 0);
        this.A = 1.0f;
        this.C = (byte) 60;
        this.D = (byte) 80;
        this.G = -1;
        this.N = -1;
        this.O = new ll7(this, (byte) 1);
        this.S = new Matrix();
        this.T = new RectF();
        this.V = new t1d();
        this.W = new ia();
        this.X = new ld((byte) 20);
        this.Y = new f2d[4][];
        this.b0 = new Matrix();
        this.c0 = new float[9];
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new int[4];
        g();
    }
}
