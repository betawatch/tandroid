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
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lu7 extends Drawable {
    public static final WeakHashMap o0 = new WeakHashMap();
    public yb8 A;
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
    public xia O;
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
    public final x0f a0;
    public long b;
    public final la b0;
    public WeakReference c;
    public final re c0;
    public boolean d;
    public final j1f[][] d0;
    public final c93 e;
    public qr8 e0;
    public float f;
    public yo4 f0;
    public int g;
    public final RectF g0;
    public Bitmap h;
    public final RectF h0;
    public Bitmap i;
    public long i0;
    public final Bitmap[] j;
    public final Matrix j0;
    public final Paint k;
    public final float[] k0;
    public Canvas l;
    public final RectF l0;
    public Canvas m;
    public final RectF m0;
    public int n;
    public final int[] n0;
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

    public lu7(boolean z, int i, int i2, int i3, int i4) {
        this.a = new int[]{-12423849, -531317, -7888252, -133430};
        this.e = new c93(0.33d, 0.0d, 0.0d, 1.0d);
        this.f = 1.0f;
        this.j = new Bitmap[3];
        this.k = new Paint();
        this.o = q28.d4;
        this.q = q28.d4;
        this.s = 100;
        this.u = true;
        this.v = -16777216;
        this.w = 1.0f;
        this.x = q28.d4;
        this.D = new ju7(this, (byte) 0);
        this.E = 1.0f;
        this.G = (byte) 60;
        this.H = (byte) 80;
        this.K = -1;
        this.R = -1;
        this.S = new ju7(this, (byte) 1);
        this.X = new Matrix();
        this.Y = new RectF();
        this.a0 = new x0f();
        this.b0 = new la();
        this.c0 = new re((byte) 19);
        this.d0 = new j1f[4][];
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.j0 = new Matrix();
        this.k0 = new float[9];
        this.l0 = new RectF();
        this.m0 = new RectF();
        this.n0 = new int[4];
        if (z) {
            this.G = (byte) 80;
            this.H = (byte) 80;
        }
        q(false, i, i2, i3, i4);
        h();
    }

    public static int g(int i, int i2, int i3, int i4) {
        boolean z = Build.VERSION.SDK_INT >= 29;
        if (j(i, i2, i3, i4)) {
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
        int y0 = an.y0(i, i2);
        if (i3 != 0) {
            y0 = an.y0(i3, y0);
        }
        if (i4 != 0) {
            y0 = an.y0(i4, y0);
        }
        return (an.X0(y0, true) & 16777215) | 1677721600;
    }

    public static boolean j(int i, int i2, int i3, int i4) {
        if (i2 == 0) {
            i2 = i;
        }
        int y0 = an.y0(i, i2);
        if (i3 != 0) {
            y0 = an.y0(y0, i3);
        }
        if (i4 != 0) {
            y0 = an.y0(y0, i4);
        }
        return an.b(Color.red(y0), Color.green(y0), Color.blue(y0))[2] < 0.3f;
    }

    public final void A() {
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
                    c93 c93Var = this.e;
                    if (z4) {
                        float interpolation = c93Var.getInterpolation(f3);
                        char c = interpolation <= 0.25f ? (char) 0 : interpolation <= 0.5f ? (char) 1 : interpolation <= 0.75f ? (char) 2 : (char) 3;
                        yb8 yb8Var = this.A;
                        if (yb8Var != null) {
                            f2 = ((Float) yb8Var.k(this)).floatValue();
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
                            f2 = c93Var.getInterpolation(f2);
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
                        yb8 yb8Var2 = this.A;
                        if (yb8Var2 != null) {
                            f = ((Float) yb8Var2.k(this)).floatValue();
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
                            f = c93Var.getInterpolation(f);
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
                i();
            }
        }
    }

    public final void a() {
        this.Q = false;
        boolean l = l();
        if (l != this.P) {
            this.P = l;
            xia xiaVar = this.O;
            if (xiaVar != null) {
                xiaVar.run();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02af  */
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
        j1f j1fVar;
        Rect bounds = getBounds();
        float width = bounds.width();
        float height = bounds.height();
        int i5 = this.x;
        x0f x0fVar = this.a0;
        x0fVar.a = i5;
        Matrix matrix3 = x0fVar.d;
        Matrix matrix4 = x0fVar.c;
        RectF rectF3 = x0fVar.b;
        RectF rectF4 = this.l0;
        rectF4.set(bounds);
        x0fVar.h = this.h;
        boolean k = k();
        x0fVar.i = k;
        if (k) {
            x0fVar.j = this.c0.m0(this.h);
        }
        Bitmap bitmap2 = this.t;
        Runnable runnable = this.S;
        if (bitmap2 == null) {
            if (this.s < 0) {
                x0fVar.j = -16777216;
                rectF3.set(bounds);
                j1f j1fVar2 = this.e0;
                j1fVar = j1fVar2;
                if (j1fVar2 == null) {
                    qr8 qr8Var = new qr8();
                    this.e0 = qr8Var;
                    j1fVar = qr8Var;
                }
            } else {
                float max = Math.max(width / this.h.getWidth(), height / this.h.getHeight());
                float width2 = this.h.getWidth() * max;
                float height2 = this.h.getHeight() * max;
                float x = wr1.x(width, width2, 2.0f, bounds.left);
                float x2 = wr1.x(height, height2, 2.0f, bounds.top);
                rectF3.set(x, x2, width2 + x, height2 + x2);
                if (!this.T) {
                    rectF3.intersect(rectF4);
                }
                matrix4.setScale(max, max);
                matrix4.postTranslate(x, x2);
                if (x0fVar.i) {
                    j1f j1fVar3 = this.e0;
                    j1fVar = j1fVar3;
                    if (j1fVar3 == null) {
                        qr8 qr8Var2 = new qr8();
                        this.e0 = qr8Var2;
                        j1fVar = qr8Var2;
                    }
                } else {
                    j1f j1fVar4 = this.f0;
                    j1fVar = j1fVar4;
                    if (j1fVar4 == null) {
                        yo4 yo4Var = new yo4((byte) 28);
                        this.f0 = yo4Var;
                        j1fVar = yo4Var;
                    }
                }
            }
            if (canvas.isHardwareAccelerated()) {
                this.R = -1;
            }
            j1fVar.i0(canvas, x0fVar);
            if (this.O != null && !this.Q && l() != this.P) {
                this.Q = true;
                an.h3(runnable);
            }
            A();
            return;
        }
        Bitmap bitmap3 = this.I;
        List list = this.J;
        int i6 = this.K;
        la laVar = this.b0;
        rge rgeVar = (rge) laVar.d;
        rge rgeVar2 = (rge) laVar.c;
        boolean z = (bitmap3 == null || list == null) ? false : true;
        if (z) {
            matrix = matrix4;
        } else {
            matrix = matrix4;
            if (bitmap2.getConfig() == Bitmap.Config.ALPHA_8) {
                matrix2 = matrix3;
                rectF = rectF3;
                bitmap = bitmap2;
                x0fVar.k = bitmap;
                float width3 = bitmap2.getWidth();
                float height3 = bitmap2.getHeight();
                float max2 = Math.max(width / width3, height / height3);
                float f = width3 * max2;
                float x3 = wr1.x(width, f, 2.0f, bounds.left);
                float f2 = height3 * max2;
                float x4 = wr1.x(height, f2, 2.0f, bounds.top);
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
                    RectF rectF5 = this.m0;
                    if (i3 < 0) {
                        RectF rectF6 = rectF;
                        rectF6.set(x3, x4, f + x3, f2 + x4);
                        x0fVar.e = max2;
                        x0fVar.f = x3;
                        x0fVar.g = x4;
                        Matrix matrix5 = matrix2;
                        matrix5.setScale(max2, max2);
                        matrix5.postTranslate(x3, x4);
                        Bitmap bitmap4 = this.h;
                        rectF5.set(0.0f, 0.0f, bitmap4.getWidth(), bitmap4.getHeight());
                        matrix.setRectToRect(rectF5, rectF6, Matrix.ScaleToFit.FILL);
                        rectF6.intersect(rectF4);
                        int i10 = this.v;
                        x0fVar.l = fr2.p(i10, ((Color.alpha(i10) * i7) * this.s) / 25500);
                        if (!x0fVar.i) {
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
                        o(i2, i8).i0(canvas, x0fVar);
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
                        float f3 = (int) x3;
                        float f4 = (int) x4;
                        x0fVar.e = max2;
                        x0fVar.f = f3;
                        x0fVar.g = f4;
                        matrix6.setScale(max2, max2);
                        matrix6.postTranslate(f3, f4);
                        x0fVar.m = lzg.a((i7 * (-this.s)) / 25500.0f, 0.0f, 1.0f);
                        o(i2, x0fVar.i ? 3 : 1).i0(canvas, x0fVar);
                    }
                    if (this.O != null && !this.Q && l() != this.P) {
                        this.Q = true;
                        an.h3(runnable);
                    }
                    A();
                }
                i2 = 2;
                if (canvas.isHardwareAccelerated()) {
                }
                i3 = this.s;
                RectF rectF52 = this.m0;
                if (i3 < 0) {
                }
                if (this.O != null) {
                    this.Q = true;
                    an.h3(runnable);
                }
                A();
            }
        }
        if (((Bitmap) laVar.f) != null && !rgeVar2.c(bitmap2)) {
            if (!rgeVar.c(z ? bitmap3 : null) && ((List) laVar.e) == list && laVar.b == i6) {
                bitmap = (Bitmap) laVar.f;
                matrix2 = matrix3;
                rectF = rectF3;
                x0fVar.k = bitmap;
                float width32 = bitmap2.getWidth();
                float height32 = bitmap2.getHeight();
                float max22 = Math.max(width / width32, height / height32);
                float f5 = width32 * max22;
                float x32 = wr1.x(width, f5, 2.0f, bounds.left);
                float f22 = height32 * max22;
                float x42 = wr1.x(height, f22, 2.0f, bounds.top);
                int i72 = (int) (this.w * 255.0f);
                int i82 = 2;
                if (canvas.isHardwareAccelerated()) {
                }
                i2 = 2;
                if (canvas.isHardwareAccelerated()) {
                }
                i3 = this.s;
                RectF rectF522 = this.m0;
                if (i3 < 0) {
                }
                if (this.O != null) {
                }
                A();
            }
        }
        int width4 = bitmap2.getWidth();
        int height4 = bitmap2.getHeight();
        matrix2 = matrix3;
        Bitmap bitmap6 = (Bitmap) laVar.f;
        if (bitmap6 == null || bitmap6.getWidth() != width4 || ((Bitmap) laVar.f).getHeight() != height4) {
            laVar.f = Bitmap.createBitmap(width4, height4, Bitmap.Config.ALPHA_8);
            laVar.g = new Canvas((Bitmap) laVar.f);
        }
        ((Bitmap) laVar.f).eraseColor(0);
        ((Canvas) laVar.g).drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        if (z) {
            if (((Paint) laVar.h) == null) {
                Paint paint = new Paint(3);
                laVar.h = paint;
                paint.setAlpha(q28.h3);
            }
            int i12 = 0;
            while (i12 < list.size()) {
                if (i12 == i6) {
                    i = i12;
                    rectF2 = rectF3;
                } else {
                    z0f z0fVar = (z0f) list.get(i12);
                    ((Canvas) laVar.g).save();
                    i = i12;
                    ((Canvas) laVar.g).concat(z0fVar.b);
                    rectF2 = rectF3;
                    ((Canvas) laVar.g).drawBitmap(bitmap3, (Rect) null, z0fVar.a, (Paint) laVar.h);
                    ((Canvas) laVar.g).restore();
                }
                i12 = i + 1;
                rectF3 = rectF2;
            }
        }
        rectF = rectF3;
        rgeVar2.f(bitmap2);
        if (!z) {
            bitmap3 = null;
        }
        rgeVar.f(bitmap3);
        laVar.e = list;
        laVar.b = i6;
        bitmap = (Bitmap) laVar.f;
        x0fVar.k = bitmap;
        float width322 = bitmap2.getWidth();
        float height322 = bitmap2.getHeight();
        float max222 = Math.max(width / width322, height / height322);
        float f52 = width322 * max222;
        float x322 = wr1.x(width, f52, 2.0f, bounds.left);
        float f222 = height322 * max222;
        float x422 = wr1.x(height, f222, 2.0f, bounds.top);
        int i722 = (int) (this.w * 255.0f);
        int i822 = 2;
        if (canvas.isHardwareAccelerated()) {
        }
        i2 = 2;
        if (canvas.isHardwareAccelerated()) {
        }
        i3 = this.s;
        RectF rectF5222 = this.m0;
        if (i3 < 0) {
        }
        if (this.O != null) {
        }
        A();
    }

    public final void c(Bitmap bitmap, int i, float f) {
        int[] iArr = this.a;
        if (iArr[2] == 0 && iArr[3] == 0) {
            int i2 = iArr[1];
            if (i2 == 0) {
                i2 = iArr[0];
            }
            int i3 = iArr[0];
            int[] iArr2 = this.n0;
            iArr2[0] = i3;
            iArr2[1] = iArr[0];
            iArr2[2] = i2;
            iArr2[3] = i2;
            iArr = iArr2;
        }
        Utilities.generateGradient(bitmap, i, f, iArr);
        int i4 = iArr[3] != 0 ? 4 : 3;
        int i5 = q28.d4;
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
        if (k()) {
            this.V.setShader(null);
            this.V.setColor(this.c0.m0(this.h));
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
        A();
    }

    public final void e(int i, int i2, float f, float f2, float f3, Matrix matrix) {
        Bitmap bitmap = this.t;
        RectF rectF = this.g0;
        if (bitmap == null) {
            bitmap = this.h;
        } else if (this.s < 0) {
            rectF.set(0.0f, f, f2, f3);
            RectF rectF2 = this.h0;
            rectF2.set(0.0f, 0.0f, i, i2);
            matrix.setRectToRect(rectF2, rectF, Matrix.ScaleToFit.FILL);
        }
        float f4 = f2 - 0.0f;
        float f5 = f3 - f;
        float max = Math.max(f4 / bitmap.getWidth(), f5 / bitmap.getHeight());
        float width = bitmap.getWidth() * max;
        float height = bitmap.getHeight() * max;
        float x = wr1.x(f4, width, 2.0f, 0.0f);
        float x2 = wr1.x(f5, height, 2.0f, f);
        rectF.set(x, x2, width + x, height + x2);
        RectF rectF22 = this.h0;
        rectF22.set(0.0f, 0.0f, i, i2);
        matrix.setRectToRect(rectF22, rectF, Matrix.ScaleToFit.FILL);
    }

    public final int f() {
        int[] iArr = this.a;
        return j(iArr[0], iArr[1], iArr[2], iArr[3]) ? -1 : -16777216;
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

    public final void i() {
        if (this.h != null && Looper.myLooper() == Looper.getMainLooper()) {
            WeakHashMap weakHashMap = o0;
            if (!weakHashMap.isEmpty()) {
                for (dqa dqaVar : (dqa[]) weakHashMap.keySet().toArray(new dqa[0])) {
                    if (dqaVar != null) {
                        Bitmap bitmap = this.h;
                        fqa fqaVar = dqaVar.a;
                        for (eqa eqaVar : fqaVar.a) {
                            if (eqaVar.n != null && eqaVar.g == bitmap && fqa.d(eqaVar)) {
                                fqaVar.b(eqaVar);
                            }
                        }
                    }
                }
            }
        }
        invalidateSelf();
        WeakReference weakReference = this.c;
        if (weakReference != null && weakReference.get() != null) {
            ((View) this.c.get()).invalidate();
        }
        if (this.y) {
            q28.e().k(q28.s4, new Object[0]);
            A();
            Runnable runnable = this.D;
            an.r(runnable);
            an.i3(runnable, 16L);
        }
    }

    public final boolean k() {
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

    public final boolean l() {
        return this.R == 3 && this.f >= 1.0f && !this.F && this.w >= 1.0f;
    }

    public final void m() {
        this.N = true;
        ImageReceiver imageReceiver = this.L;
        if (imageReceiver != null) {
            imageReceiver.H();
        }
    }

    public final void n() {
        this.N = false;
        ImageReceiver imageReceiver = this.L;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
    }

    public final j1f o(int i, int i2) {
        j1f[][] j1fVarArr = this.d0;
        j1f[] j1fVarArr2 = j1fVarArr[i];
        if (j1fVarArr2 == null) {
            j1fVarArr2 = new j1f[8];
            j1fVarArr[i] = j1fVarArr2;
        }
        j1f j1fVar = j1fVarArr2[i2];
        if (j1fVar == null) {
            byte b = 2;
            byte b2 = 1;
            if (i != 1 || Build.VERSION.SDK_INT < 33) {
                byte b3 = 0;
                if (i == 3) {
                    j1fVar = i2 != 0 ? i2 != 1 ? i2 != 2 ? new r9e(b2) : new r9e(b) : new r9e(b3) : new s9e();
                } else if (i2 == 0) {
                    PorterDuffXfermode porterDuffXfermode = nv2.a;
                    j1fVar = new mv2();
                } else if (i2 == 1) {
                    PorterDuffXfermode porterDuffXfermode2 = nv2.a;
                    j1fVar = new kv2();
                } else if (i2 != 2) {
                    PorterDuffXfermode porterDuffXfermode3 = nv2.a;
                    j1fVar = new lv2(b3);
                } else {
                    PorterDuffXfermode porterDuffXfermode4 = nv2.a;
                    j1fVar = new lv2(b2);
                }
            } else if (i2 == 0) {
                PorterDuffXfermode porterDuffXfermode5 = pd.a;
                j1fVar = new md();
            } else if (i2 == 1) {
                PorterDuffXfermode porterDuffXfermode6 = pd.a;
                j1fVar = new kd();
            } else if (i2 == 2) {
                PorterDuffXfermode porterDuffXfermode7 = pd.a;
                j1fVar = new od("uniform shader shaderPattern;\nlayout(color) uniform half4 colorGradient;\nlayout(color) uniform half4 colorSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    return half4(mix(colorGradient.rgb, colorSoftLight.rgb, a), 1.0);\n}\n");
            } else if (i2 == 4) {
                PorterDuffXfermode porterDuffXfermode8 = pd.a;
                j1fVar = new nd("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform half strength;\nhalf4 main(float2 p) {\n    half3 g = shaderGradient.eval(p).rgb;\n    return half4(mix(g, g * g, strength * shaderPattern.eval(p).a), 1.0);\n}\n");
            } else if (i2 == 5) {
                PorterDuffXfermode porterDuffXfermode9 = pd.a;
                j1fVar = new nd("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform half strength;\nhalf4 main(float2 p) {\n    half3 g = shaderGradient.eval(p).rgb;\n    half3 s = ((16.0 * g - 12.0) * g + 4.0) * g;\n    return half4(mix(g, s, strength * shaderPattern.eval(p).a), 1.0);\n}\n");
            } else if (i2 == 6) {
                PorterDuffXfermode porterDuffXfermode10 = pd.a;
                j1fVar = new nd("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform half strength;\nhalf4 main(float2 p) {\n    half3 g = shaderGradient.eval(p).rgb;\n    return half4(mix(g, sqrt(g), strength * shaderPattern.eval(p).a), 1.0);\n}\n");
            } else if (i2 != 7) {
                PorterDuffXfermode porterDuffXfermode11 = pd.a;
                j1fVar = new ld("uniform shader shaderPattern;\nlayout(color) uniform half4 color;\nhalf4 main(float2 p) {\n    return half4(color.rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
            } else {
                PorterDuffXfermode porterDuffXfermode12 = pd.a;
                j1fVar = new nd("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform half strength;\nhalf4 main(float2 p) {\n    half3 g = shaderGradient.eval(p).rgb;\n    half3 s = min(((16.0 * g - 12.0) * g + 4.0) * g, sqrt(g));\n    return half4(mix(g, s, strength * shaderPattern.eval(p).a), 1.0);\n}\n");
            }
            j1fVarArr2[i2] = j1fVar;
        }
        return j1fVar;
    }

    public final void p(boolean z) {
        if (this.f < 1.0f) {
            return;
        }
        this.C = true;
        this.f = 0.0f;
        this.B = z;
        a();
        i();
    }

    public final void q(boolean z, int i, int i2, int i3, int i4) {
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
                i();
            }
        }
    }

    public final void r(View view) {
        if (this.M == view) {
            return;
        }
        this.M = view;
        ImageReceiver imageReceiver = this.L;
        if (imageReceiver != null) {
            imageReceiver.o0(view);
        }
        i();
    }

    public final void s(xia xiaVar) {
        this.O = xiaVar;
        this.P = l();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.x = i;
    }

    public final void t(View view) {
        this.c = new WeakReference(view);
    }

    public final void u(float f) {
        this.w = f;
        a();
        i();
    }

    public final void v(int i, Bitmap bitmap) {
        this.s = i;
        this.t = bitmap;
        this.u = true;
        this.i0++;
        i();
    }

    public final void w(int i) {
        this.v = i;
        i();
    }

    public final void x(int i) {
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

    public final void y(boolean z) {
        if (this.f < 1.0f || !gl6.e(32)) {
            i();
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
        i();
        this.m.drawBitmap(this.h, 0.0f, 0.0f, (Paint) null);
        this.p = this.n;
        this.q = this.o;
        d();
    }

    public final void z() {
        if (this.f < 1.0f) {
            return;
        }
        this.C = false;
        this.z = true;
        this.B = true;
        this.f = 0.0f;
        a();
        i();
        c(this.i, this.g, 0.0f);
        d();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    public lu7(int i, int i2, int i3, int i4) {
        this(false, i, i2, i3, i4);
    }

    public lu7() {
        this.a = new int[]{-12423849, -531317, -7888252, -133430};
        this.e = new c93(0.33d, 0.0d, 0.0d, 1.0d);
        this.f = 1.0f;
        this.j = new Bitmap[3];
        this.k = new Paint();
        this.o = q28.d4;
        this.q = q28.d4;
        this.s = 100;
        this.u = true;
        this.v = -16777216;
        this.w = 1.0f;
        this.x = q28.d4;
        this.D = new ju7(this, (byte) 0);
        this.E = 1.0f;
        this.G = (byte) 60;
        this.H = (byte) 80;
        this.K = -1;
        this.R = -1;
        this.S = new ju7(this, (byte) 1);
        this.X = new Matrix();
        this.Y = new RectF();
        this.a0 = new x0f();
        this.b0 = new la();
        this.c0 = new re((byte) 19);
        this.d0 = new j1f[4][];
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.j0 = new Matrix();
        this.k0 = new float[9];
        this.l0 = new RectF();
        this.m0 = new RectF();
        this.n0 = new int[4];
        h();
    }
}
