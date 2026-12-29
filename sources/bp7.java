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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bp7 extends Drawable {
    public static final WeakHashMap o0 = new WeakHashMap();
    public c18 A;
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
    public qwa O;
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
    public final rwf a0;
    public long b;
    public final ja b0;
    public WeakReference c;
    public final ne c0;
    public boolean d;
    public final exf[][] d0;
    public final i63 e;
    public nk4 e0;
    public float f;
    public hj8 f0;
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

    public bp7(boolean z, int i, int i2, int i3, int i4) {
        this.a = new int[]{-12423849, -531317, -7888252, -133430};
        this.e = new i63(0.33d, 0.0d, 0.0d, 1.0d);
        this.f = 1.0f;
        this.j = new Bitmap[3];
        this.k = new Paint();
        this.o = ex7.d4;
        this.q = ex7.d4;
        this.s = 100;
        this.u = true;
        this.v = -16777216;
        this.w = 1.0f;
        this.x = ex7.d4;
        this.D = new zo7(this, (byte) 0);
        this.E = 1.0f;
        this.G = (byte) 60;
        this.H = (byte) 80;
        this.K = -1;
        this.R = -1;
        this.S = new zo7(this, (byte) 1);
        this.X = new Matrix();
        this.Y = new RectF();
        this.a0 = new rwf();
        this.b0 = new ja();
        this.c0 = new ne((byte) 19);
        this.d0 = new exf[4][];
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
        int y0 = nm.y0(i, i2);
        if (i3 != 0) {
            y0 = nm.y0(i3, y0);
        }
        if (i4 != 0) {
            y0 = nm.y0(i4, y0);
        }
        return (nm.X0(y0, true) & 16777215) | 1677721600;
    }

    public static boolean j(int i, int i2, int i3, int i4) {
        if (i2 == 0) {
            i2 = i;
        }
        int y0 = nm.y0(i, i2);
        if (i3 != 0) {
            y0 = nm.y0(y0, i3);
        }
        if (i4 != 0) {
            y0 = nm.y0(y0, i4);
        }
        return nm.b(Color.red(y0), Color.green(y0), Color.blue(y0))[2] < 0.3f;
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
                    i63 i63Var = this.e;
                    if (z4) {
                        float interpolation = i63Var.getInterpolation(f3);
                        char c = interpolation <= 0.25f ? (char) 0 : interpolation <= 0.5f ? (char) 1 : interpolation <= 0.75f ? (char) 2 : (char) 3;
                        c18 c18Var = this.A;
                        if (c18Var != null) {
                            f2 = ((Float) c18Var.k(this)).floatValue();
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
                            f2 = i63Var.getInterpolation(f2);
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
                        c18 c18Var2 = this.A;
                        if (c18Var2 != null) {
                            f = ((Float) c18Var2.k(this)).floatValue();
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
                            f = i63Var.getInterpolation(f);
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
            qwa qwaVar = this.O;
            if (qwaVar != null) {
                qwaVar.run();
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
        exf exfVar;
        Rect bounds = getBounds();
        float width = bounds.width();
        float height = bounds.height();
        int i5 = this.x;
        rwf rwfVar = this.a0;
        rwfVar.a = i5;
        Matrix matrix3 = rwfVar.d;
        Matrix matrix4 = rwfVar.c;
        RectF rectF3 = rwfVar.b;
        RectF rectF4 = this.l0;
        rectF4.set(bounds);
        rwfVar.h = this.h;
        boolean k = k();
        rwfVar.i = k;
        if (k) {
            rwfVar.j = this.c0.F(this.h);
        }
        Bitmap bitmap2 = this.t;
        Runnable runnable = this.S;
        if (bitmap2 == null) {
            if (this.s < 0) {
                rwfVar.j = -16777216;
                rectF3.set(bounds);
                exf exfVar2 = this.e0;
                exfVar = exfVar2;
                if (exfVar2 == null) {
                    nk4 nk4Var = new nk4((byte) 26);
                    this.e0 = nk4Var;
                    exfVar = nk4Var;
                }
            } else {
                float max = Math.max(width / this.h.getWidth(), height / this.h.getHeight());
                float width2 = this.h.getWidth() * max;
                float height2 = this.h.getHeight() * max;
                float x = oq1.x(width, width2, 2.0f, bounds.left);
                float x2 = oq1.x(height, height2, 2.0f, bounds.top);
                rectF3.set(x, x2, width2 + x, height2 + x2);
                if (!this.T) {
                    rectF3.intersect(rectF4);
                }
                matrix4.setScale(max, max);
                matrix4.postTranslate(x, x2);
                if (rwfVar.i) {
                    exf exfVar3 = this.e0;
                    exfVar = exfVar3;
                    if (exfVar3 == null) {
                        nk4 nk4Var2 = new nk4((byte) 26);
                        this.e0 = nk4Var2;
                        exfVar = nk4Var2;
                    }
                } else {
                    exf exfVar4 = this.f0;
                    exfVar = exfVar4;
                    if (exfVar4 == null) {
                        hj8 hj8Var = new hj8();
                        this.f0 = hj8Var;
                        exfVar = hj8Var;
                    }
                }
            }
            if (canvas.isHardwareAccelerated()) {
                this.R = -1;
            }
            exfVar.Z(canvas, rwfVar);
            if (this.O != null && !this.Q && l() != this.P) {
                this.Q = true;
                nm.h3(runnable);
            }
            A();
            return;
        }
        Bitmap bitmap3 = this.I;
        List list = this.J;
        int i6 = this.K;
        ja jaVar = this.b0;
        hcf hcfVar = (hcf) jaVar.d;
        hcf hcfVar2 = (hcf) jaVar.c;
        boolean z = (bitmap3 == null || list == null) ? false : true;
        if (z) {
            matrix = matrix4;
        } else {
            matrix = matrix4;
            if (bitmap2.getConfig() == Bitmap.Config.ALPHA_8) {
                matrix2 = matrix3;
                rectF = rectF3;
                bitmap = bitmap2;
                rwfVar.k = bitmap;
                float width3 = bitmap2.getWidth();
                float height3 = bitmap2.getHeight();
                float max2 = Math.max(width / width3, height / height3);
                float f = width3 * max2;
                float x3 = oq1.x(width, f, 2.0f, bounds.left);
                float f2 = height3 * max2;
                float x4 = oq1.x(height, f2, 2.0f, bounds.top);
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
                        rwfVar.e = max2;
                        rwfVar.f = x3;
                        rwfVar.g = x4;
                        Matrix matrix5 = matrix2;
                        matrix5.setScale(max2, max2);
                        matrix5.postTranslate(x3, x4);
                        Bitmap bitmap4 = this.h;
                        rectF5.set(0.0f, 0.0f, bitmap4.getWidth(), bitmap4.getHeight());
                        matrix.setRectToRect(rectF5, rectF6, Matrix.ScaleToFit.FILL);
                        rectF6.intersect(rectF4);
                        int i10 = this.v;
                        rwfVar.l = so2.p(i10, ((Color.alpha(i10) * i7) * this.s) / 25500);
                        if (!rwfVar.i) {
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
                        o(i2, i8).Z(canvas, rwfVar);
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
                        rwfVar.e = max2;
                        rwfVar.f = f3;
                        rwfVar.g = f4;
                        matrix6.setScale(max2, max2);
                        matrix6.postTranslate(f3, f4);
                        rwfVar.m = mvh.a((i7 * (-this.s)) / 25500.0f, 0.0f, 1.0f);
                        o(i2, rwfVar.i ? 3 : 1).Z(canvas, rwfVar);
                    }
                    if (this.O != null && !this.Q && l() != this.P) {
                        this.Q = true;
                        nm.h3(runnable);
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
                    nm.h3(runnable);
                }
                A();
            }
        }
        if (((Bitmap) jaVar.f) != null && !hcfVar2.c(bitmap2)) {
            if (!hcfVar.c(z ? bitmap3 : null) && ((List) jaVar.e) == list && jaVar.b == i6) {
                bitmap = (Bitmap) jaVar.f;
                matrix2 = matrix3;
                rectF = rectF3;
                rwfVar.k = bitmap;
                float width32 = bitmap2.getWidth();
                float height32 = bitmap2.getHeight();
                float max22 = Math.max(width / width32, height / height32);
                float f5 = width32 * max22;
                float x32 = oq1.x(width, f5, 2.0f, bounds.left);
                float f22 = height32 * max22;
                float x42 = oq1.x(height, f22, 2.0f, bounds.top);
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
        Bitmap bitmap6 = (Bitmap) jaVar.f;
        if (bitmap6 == null || bitmap6.getWidth() != width4 || ((Bitmap) jaVar.f).getHeight() != height4) {
            jaVar.f = Bitmap.createBitmap(width4, height4, Bitmap.Config.ALPHA_8);
            jaVar.g = new Canvas((Bitmap) jaVar.f);
        }
        ((Bitmap) jaVar.f).eraseColor(0);
        ((Canvas) jaVar.g).drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        if (z) {
            if (((Paint) jaVar.h) == null) {
                Paint paint = new Paint(3);
                jaVar.h = paint;
                paint.setAlpha(ex7.h3);
            }
            int i12 = 0;
            while (i12 < list.size()) {
                if (i12 == i6) {
                    i = i12;
                    rectF2 = rectF3;
                } else {
                    twf twfVar = (twf) list.get(i12);
                    ((Canvas) jaVar.g).save();
                    i = i12;
                    ((Canvas) jaVar.g).concat(twfVar.b);
                    rectF2 = rectF3;
                    ((Canvas) jaVar.g).drawBitmap(bitmap3, (Rect) null, twfVar.a, (Paint) jaVar.h);
                    ((Canvas) jaVar.g).restore();
                }
                i12 = i + 1;
                rectF3 = rectF2;
            }
        }
        rectF = rectF3;
        hcfVar2.f(bitmap2);
        if (!z) {
            bitmap3 = null;
        }
        hcfVar.f(bitmap3);
        jaVar.e = list;
        jaVar.b = i6;
        bitmap = (Bitmap) jaVar.f;
        rwfVar.k = bitmap;
        float width322 = bitmap2.getWidth();
        float height322 = bitmap2.getHeight();
        float max222 = Math.max(width / width322, height / height322);
        float f52 = width322 * max222;
        float x322 = oq1.x(width, f52, 2.0f, bounds.left);
        float f222 = height322 * max222;
        float x422 = oq1.x(height, f222, 2.0f, bounds.top);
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
        int i5 = ex7.d4;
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
            this.V.setColor(this.c0.F(this.h));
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
        float x = oq1.x(f4, width, 2.0f, 0.0f);
        float x2 = oq1.x(f5, height, 2.0f, f);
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
                for (tia tiaVar : (tia[]) weakHashMap.keySet().toArray(new tia[0])) {
                    if (tiaVar != null) {
                        Bitmap bitmap = this.h;
                        via viaVar = tiaVar.a;
                        for (uia uiaVar : viaVar.a) {
                            if (uiaVar.n != null && uiaVar.g == bitmap && via.d(uiaVar)) {
                                viaVar.b(uiaVar);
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
            ex7.e().k(ex7.s4, new Object[0]);
            A();
            Runnable runnable = this.D;
            nm.r(runnable);
            nm.i3(runnable, 16L);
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

    public final exf o(int i, int i2) {
        exf[][] exfVarArr = this.d0;
        exf[] exfVarArr2 = exfVarArr[i];
        if (exfVarArr2 == null) {
            exfVarArr2 = new exf[8];
            exfVarArr[i] = exfVarArr2;
        }
        exf exfVar = exfVarArr2[i2];
        if (exfVar == null) {
            byte b = 2;
            byte b2 = 1;
            if (i != 1 || Build.VERSION.SDK_INT < 33) {
                byte b3 = 0;
                if (i == 3) {
                    exfVar = i2 != 0 ? i2 != 1 ? i2 != 2 ? new o5f(b2) : new o5f(b) : new o5f(b3) : new p5f();
                } else if (i2 == 0) {
                    PorterDuffXfermode porterDuffXfermode = at2.a;
                    exfVar = new zs2();
                } else if (i2 == 1) {
                    PorterDuffXfermode porterDuffXfermode2 = at2.a;
                    exfVar = new xs2();
                } else if (i2 != 2) {
                    PorterDuffXfermode porterDuffXfermode3 = at2.a;
                    exfVar = new ys2(b3);
                } else {
                    PorterDuffXfermode porterDuffXfermode4 = at2.a;
                    exfVar = new ys2(b2);
                }
            } else if (i2 == 0) {
                PorterDuffXfermode porterDuffXfermode5 = ld.a;
                exfVar = new id();
            } else if (i2 == 1) {
                PorterDuffXfermode porterDuffXfermode6 = ld.a;
                exfVar = new gd();
            } else if (i2 == 2) {
                PorterDuffXfermode porterDuffXfermode7 = ld.a;
                exfVar = new kd("uniform shader shaderPattern;\nlayout(color) uniform half4 colorGradient;\nlayout(color) uniform half4 colorSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    return half4(mix(colorGradient.rgb, colorSoftLight.rgb, a), 1.0);\n}\n");
            } else if (i2 == 4) {
                PorterDuffXfermode porterDuffXfermode8 = ld.a;
                exfVar = new jd("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform half strength;\nhalf4 main(float2 p) {\n    half3 g = shaderGradient.eval(p).rgb;\n    return half4(mix(g, g * g, strength * shaderPattern.eval(p).a), 1.0);\n}\n");
            } else if (i2 == 5) {
                PorterDuffXfermode porterDuffXfermode9 = ld.a;
                exfVar = new jd("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform half strength;\nhalf4 main(float2 p) {\n    half3 g = shaderGradient.eval(p).rgb;\n    half3 s = ((16.0 * g - 12.0) * g + 4.0) * g;\n    return half4(mix(g, s, strength * shaderPattern.eval(p).a), 1.0);\n}\n");
            } else if (i2 == 6) {
                PorterDuffXfermode porterDuffXfermode10 = ld.a;
                exfVar = new jd("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform half strength;\nhalf4 main(float2 p) {\n    half3 g = shaderGradient.eval(p).rgb;\n    return half4(mix(g, sqrt(g), strength * shaderPattern.eval(p).a), 1.0);\n}\n");
            } else if (i2 != 7) {
                PorterDuffXfermode porterDuffXfermode11 = ld.a;
                exfVar = new hd("uniform shader shaderPattern;\nlayout(color) uniform half4 color;\nhalf4 main(float2 p) {\n    return half4(color.rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
            } else {
                PorterDuffXfermode porterDuffXfermode12 = ld.a;
                exfVar = new jd("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform half strength;\nhalf4 main(float2 p) {\n    half3 g = shaderGradient.eval(p).rgb;\n    half3 s = min(((16.0 * g - 12.0) * g + 4.0) * g, sqrt(g));\n    return half4(mix(g, s, strength * shaderPattern.eval(p).a), 1.0);\n}\n");
            }
            exfVarArr2[i2] = exfVar;
        }
        return exfVar;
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
            imageReceiver.n0(view);
        }
        i();
    }

    public final void s(qwa qwaVar) {
        this.O = qwaVar;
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
        this.s = mvh.b(i, -100, 100);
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
        if (this.f < 1.0f || !tuh.e(32)) {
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

    public bp7(int i, int i2, int i3, int i4) {
        this(false, i, i2, i3, i4);
    }

    public bp7() {
        this.a = new int[]{-12423849, -531317, -7888252, -133430};
        this.e = new i63(0.33d, 0.0d, 0.0d, 1.0d);
        this.f = 1.0f;
        this.j = new Bitmap[3];
        this.k = new Paint();
        this.o = ex7.d4;
        this.q = ex7.d4;
        this.s = 100;
        this.u = true;
        this.v = -16777216;
        this.w = 1.0f;
        this.x = ex7.d4;
        this.D = new zo7(this, (byte) 0);
        this.E = 1.0f;
        this.G = (byte) 60;
        this.H = (byte) 80;
        this.K = -1;
        this.R = -1;
        this.S = new zo7(this, (byte) 1);
        this.X = new Matrix();
        this.Y = new RectF();
        this.a0 = new rwf();
        this.b0 = new ja();
        this.c0 = new ne((byte) 19);
        this.d0 = new exf[4][];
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
