// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraSessionWrapper;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class a49 extends FrameLayout {
    public static final q53 A0 = new q53(0.05d, 0.7d, 0.1d, 1.0d);
    public static final q53 B0 = new q53(0.3d, 0.0d, 0.1d, 1.0d);
    public final Paint E;
    public final Paint F;
    public final lr9 G;
    public final Drawable H;
    public final Drawable I;
    public final Drawable J;
    public final qd0 K;
    public final TextPaint L;
    public String M;
    public final TextPaint N;
    public boolean O;
    public thc P;
    public Runnable Q;
    public StaticLayout R;
    public final float S;
    public float T;
    public ValueAnimator U;
    public boolean V;
    public boolean W;
    public final z39 a;
    public int a0;
    public CameraView b;
    public float b0;
    public Object c;
    public float c0;
    public final RectF d;
    public float d0;
    public final RectF e;
    public boolean e0;
    public final RectF f;
    public float f0;
    public final HandlerThread g0;
    public final RectF h;
    public final Handler h0;
    public volatile boolean i0;
    public kf0 j0;
    public fo3 k0;
    public Bitmap l0;
    public boolean m0;
    public final RectF n;
    public PointF[] n0;
    public float o0;
    public Bitmap p0;
    public Bitmap q0;
    public final RectF r;
    public final RectF r0;
    public final RectF s;
    public final Paint s0;
    public BitmapShader t0;
    public final Paint u0;
    public final Matrix v0;
    private final Path w;
    public Bitmap w0;
    private final Path x;
    public final Paint x0;
    public final Paint y;
    public final RectF y0;
    public final g87 z0;

    public a49(Activity activity, RectF rectF, RectF rectF2, z39 z39Var) {
        super(activity);
        RectF rectF3 = new RectF();
        this.d = rectF3;
        this.e = new RectF();
        RectF rectF4 = new RectF();
        this.f = rectF4;
        this.h = new RectF();
        this.n = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        this.w = new Path();
        this.x = new Path();
        this.y = new Paint(1);
        Paint paint = new Paint(1);
        this.E = paint;
        Paint paint2 = new Paint(1);
        this.F = paint2;
        this.G = new lr9();
        qd0 qd0Var = new qd0(true);
        this.K = qd0Var;
        TextPaint textPaint = new TextPaint(1);
        this.L = textPaint;
        this.N = new TextPaint(1);
        this.P = new rb((byte) 8);
        this.a0 = -1;
        this.b0 = 1.0f;
        this.c0 = 1.0f;
        this.d0 = 1.0f;
        HandlerThread handlerThread = new HandlerThread("QrScan");
        this.g0 = handlerThread;
        this.r0 = new RectF();
        byte b = 2;
        this.s0 = new Paint(2);
        byte b2 = 3;
        this.u0 = new Paint(3);
        this.v0 = new Matrix();
        this.x0 = new Paint(2);
        this.y0 = new RectF();
        this.z0 = new g87(this, (byte) 13);
        this.a = z39Var;
        rectF3.set(rectF);
        rectF4.set(rectF2);
        setWillNotDraw(false);
        this.H = o(activity, R.drawable.msg_qr_scan);
        this.I = o(activity, R.drawable.qr_flashlight);
        this.J = o(activity, R.drawable.qr_gallery);
        qd0Var.a(-1);
        qd0Var.b(-1);
        textPaint.setColor(-1);
        mm9.o(textPaint, gl.M(22.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        paint.setColor(-1);
        paint.setStrokeWidth(gl.M(4.0f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeJoin(join);
        paint2.setColor(-8697);
        paint2.setStrokeWidth(gl.M(6.0f));
        Activity X = gl.X(getContext());
        this.S = hy.t(X != null ? X.getWindow().getDecorView() : this);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.h0 = handler;
        handler.post(new x39(this, b));
        invalidate();
        a(1.0f, 390L, new x39(this, b2));
    }

    public static boolean c() {
        return hy.q() && mb6.e(256);
    }

    public static boolean d(Activity activity) {
        if (activity == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0) {
                return true;
            }
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 4);
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006f A[LOOP:0: B:6:0x003c->B:15:0x006f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00db A[Catch: all -> 0x0101, Exception -> 0x0103, TryCatch #4 {Exception -> 0x0103, blocks: (B:38:0x00a6, B:42:0x00db, B:45:0x00e3, B:47:0x00e7, B:49:0x00fb, B:56:0x00d5, B:53:0x00c9), top: B:37:0x00a6, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static jl4 f(Bitmap bitmap, kf0 kf0Var, fo3 fo3Var, thc thcVar) {
        boolean equals;
        boolean equals2;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        byte b = 19;
        int i = 0;
        if (kf0Var != null && kf0Var.b.k()) {
            vn3 vn3Var = new vn3((byte) 4);
            int width2 = bitmap.getWidth();
            int height2 = bitmap.getHeight();
            vn3Var.d = bitmap;
            bd0 bd0Var = (bd0) vn3Var.b;
            bd0Var.a = width2;
            bd0Var.b = height2;
            SparseArray h = kf0Var.h(vn3Var);
            for (int i2 = 0; i2 < h.size(); i2++) {
                jf0 jf0Var = (jf0) h.valueAt(i2);
                String str = jf0Var.b;
                Point[] pointArr = jf0Var.e;
                String trim = str != null ? str.trim() : null;
                if (!TextUtils.isEmpty(trim)) {
                    try {
                        equals2 = Boolean.TRUE.equals(thcVar.a(trim));
                    } catch (Throwable th) {
                        ae4.g(th, true);
                    }
                    if (!equals2) {
                        int length = pointArr != null ? pointArr.length : 0;
                        PointF[] pointFArr = new PointF[length];
                        while (i < length) {
                            Point point = pointArr[i];
                            pointFArr[i] = new PointF(point.x / width, point.y / height);
                            i++;
                        }
                        return new jl4(trim, pointFArr, b);
                    }
                }
                equals2 = false;
                if (!equals2) {
                }
            }
        } else if (fo3Var != null) {
            int[] iArr = new int[width * height];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            try {
                vn3 A = fo3Var.A(new ni2((Object) new wl5(new n69(width, height, iArr)), (byte) 9));
                String trim2 = ((String) A.c).trim();
                if (!TextUtils.isEmpty(trim2)) {
                    try {
                        equals = Boolean.TRUE.equals(thcVar.a(trim2));
                    } catch (Throwable th2) {
                        ae4.g(th2, true);
                    }
                    if (equals) {
                        fj9[] fj9VarArr = (fj9[]) A.b;
                        int i3 = fj9VarArr.length != 4 ? 0 : 4;
                        PointF[] pointFArr2 = new PointF[i3];
                        while (i < i3) {
                            fj9 fj9Var = fj9VarArr[i];
                            pointFArr2[i] = new PointF(fj9Var.a / width, fj9Var.b / height);
                            i++;
                        }
                        return new jl4(trim2, pointFArr2, b);
                    }
                }
                equals = false;
                if (equals) {
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static boolean j(float f, float f2, RectF rectF) {
        return f >= rectF.left - ((float) gl.M(8.0f)) && f <= rectF.right + ((float) gl.M(8.0f)) && f2 >= rectF.top - ((float) gl.M(8.0f)) && f2 <= rectF.bottom + ((float) gl.M(8.0f));
    }

    public static a49 k(qec qecVar, View view, thc thcVar, shc shcVar, Runnable runnable) {
        xn5 parentLayout = qecVar.getParentLayout();
        FrameLayout overlayContainerView = parentLayout != null ? parentLayout.getOverlayContainerView() : null;
        if (overlayContainerView == null || qecVar.getParentActivity() == null) {
            return null;
        }
        overlayContainerView.getLocationInWindow(new int[2]);
        view.getLocationInWindow(new int[2]);
        float min = Math.min(view.getWidth(), view.getHeight());
        float width = (view.getWidth() / 2.0f) + (r1[0] - r2[0]);
        float height = (view.getHeight() / 2.0f) + (r1[1] - r2[1]);
        float f = min / 2.0f;
        a49 a49Var = new a49(qecVar.getParentActivity(), new RectF(width - f, height - f, width + f, height + f), new RectF(), new ap4((Object) shcVar, (Object) runnable, (byte) 20));
        a49Var.setPlainButton(true);
        a49Var.setAccept(thcVar);
        a49Var.setOnGallery(new du8((Object) qecVar, (Object) a49Var, (Object) thcVar, (Object) shcVar, (byte) 6));
        overlayContainerView.addView(a49Var, uxe.c(-1.0f, -1));
        return a49Var;
    }

    public static String l(Bitmap bitmap, thc thcVar) {
        kf0 kf0Var;
        try {
            Context context = a.b;
            i2f i2fVar = new i2f();
            i2fVar.a = 256;
            kf0Var = new kf0(new uld(context, i2fVar));
        } catch (Throwable th) {
            ae4.g(th, true);
            kf0Var = null;
        }
        try {
            jl4 f = f(bitmap, kf0Var, new fo3((byte) 28), thcVar);
            return f != null ? (String) f.b : null;
        } finally {
            if (kf0Var != null) {
                kf0Var.d();
            }
        }
    }

    public static Drawable o(Activity activity, int i) {
        Drawable mutate = activity.getDrawable(i).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        return mutate;
    }

    public static void p(e eVar, int i, y39 y39Var) {
        if (eVar.isFinished) {
            return;
        }
        xn5 parentLayout = eVar.getParentLayout();
        if (parentLayout == null || ((parentLayout.getLastFragment() == eVar && !((ActionBarLayout) parentLayout).z()) || i >= 40)) {
            y39Var.run();
        } else {
            gl.e3(new k95((Object) eVar, i, (Object) y39Var, (byte) 29), 50L);
        }
    }

    public final void a(float f, long j, Runnable runnable) {
        ValueAnimator valueAnimator = this.U;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.T, f);
        ofFloat.addUpdateListener(new vs7(this, (byte) 27));
        ofFloat.addListener(new pw(this, runnable, (byte) 8));
        ofFloat.setDuration((long) (Math.abs(f - this.T) * j));
        ofFloat.setInterpolator(new LinearInterpolator());
        this.U = ofFloat;
        ofFloat.start();
    }

    public final float b(float f, float f2) {
        if (Math.abs(f - f2) < 0.005f) {
            return f2;
        }
        invalidate();
        return ((f2 - f) * 0.3f) + f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        RectF rectF;
        CameraView cameraView;
        Canvas canvas2 = canvas;
        float n = n();
        RectF rectF2 = this.d;
        float width = rectF2.width() / 2.0f;
        float height = rectF2.height() / 2.0f;
        float centerX = rectF2.centerX();
        float centerY = rectF2.centerY();
        float S1 = gl.S1(centerX - width, 0.0f, n);
        float S12 = gl.S1(centerY - height, 0.0f, n);
        float S13 = gl.S1(centerX + width, getWidth(), n);
        float S14 = gl.S1(centerY + height, getHeight(), n);
        RectF rectF3 = this.e;
        rectF3.set(S1, S12, S13, S14);
        float S15 = gl.S1(rectF2.height() / 2.0f, this.S, n());
        int save = canvas2.save();
        if (this.T < 1.0f) {
            this.w.rewind();
            this.w.addRoundRect(rectF3, S15, S15, Path.Direction.CW);
            canvas2.clipPath(this.w);
        }
        float l = 1.0f - Utilities.l(n() / 0.35f);
        float l2 = Utilities.l(n() / 0.3f);
        Paint paint = this.y;
        if (l2 > 0.0f) {
            paint.setColor(-16777216);
            paint.setAlpha((int) (l2 * 255.0f));
            canvas2.drawRect(rectF3, paint);
        }
        int width2 = getWidth();
        int height2 = getHeight();
        if (this.T < 1.0f && width2 > 0 && height2 > 0) {
            float max = Math.max(rectF3.width() / width2, rectF3.height() / height2);
            canvas2.translate(rectF3.centerX(), rectF3.centerY());
            canvas2.scale(max, max);
            canvas2.translate((-width2) / 2.0f, (-height2) / 2.0f);
        }
        super.dispatchDraw(canvas);
        if (this.p0 != null) {
            int l3 = (int) (Utilities.l((n() - 0.15f) / 0.45f) * 255.0f);
            Paint paint2 = this.s0;
            paint2.setAlpha(l3);
            canvas2.drawBitmap(this.p0, (Rect) null, this.r0, paint2);
        }
        float l4 = Utilities.l((n() - 0.15f) / 0.45f);
        if (l4 > 0.0f) {
            float M = gl.M(14.0f);
            paint.setColor(TLObject.FLAG_30);
            paint.setAlpha((int) (64.0f * l4));
            int i = Build.VERSION.SDK_INT;
            RectF rectF4 = this.r;
            if (i >= 29) {
                float width3 = getWidth();
                float height3 = getHeight();
                RectF rectF5 = this.y0;
                rectF5.set(0.0f, 0.0f, width3, height3);
                canvas2.drawDoubleRoundRect(rectF5, 0.0f, 0.0f, rectF4, M, M, paint);
            } else {
                this.x.rewind();
                this.x.setFillType(Path.FillType.EVEN_ODD);
                Path path = this.x;
                float width4 = getWidth();
                float height4 = getHeight();
                Path.Direction direction = Path.Direction.CW;
                path.addRect(0.0f, 0.0f, width4, height4, direction);
                this.x.addRoundRect(rectF4, M, M, direction);
                canvas2.drawPath(this.x, paint);
                this.x.setFillType(Path.FillType.WINDING);
            }
            float f4 = (1.0f - this.o0) * l4;
            int i2 = 1;
            if (f4 <= 0.004f) {
                f = 2.0f;
                f2 = 0.0f;
                f3 = 1.0f;
                rectF = rectF4;
            } else {
                float M2 = gl.M(28.0f);
                f2 = 0.0f;
                Paint paint3 = this.E;
                f3 = 1.0f;
                f = 2.0f;
                int ceil = ((int) Math.ceil(paint3.getStrokeWidth() / 2.0f)) + 1;
                if (this.w0 == null) {
                    rectF = rectF4;
                    int ceil2 = ((int) Math.ceil(M2)) + (ceil << 1);
                    this.w0 = Bitmap.createBitmap(ceil2, ceil2, Bitmap.Config.ARGB_8888);
                    Path path2 = new Path();
                    float f5 = ceil;
                    float f6 = M2 + f5;
                    path2.moveTo(f5, f6);
                    float f7 = M + f5;
                    path2.lineTo(f5, f7);
                    path2.quadTo(f5, f5, f7, f5);
                    path2.lineTo(f6, f5);
                    Paint paint4 = new Paint(paint3);
                    paint4.setAlpha(nr7.d4);
                    new Canvas(this.w0).drawPath(path2, paint4);
                    this.w0.prepareToDraw();
                } else {
                    rectF = rectF4;
                }
                Paint paint5 = this.x0;
                paint5.setAlpha((int) (f4 * 255.0f));
                int i3 = 0;
                while (i3 < 4) {
                    boolean z = i3 == 1 || i3 == 2;
                    boolean z2 = i3 >= 2;
                    canvas2.save();
                    canvas2.translate(z ? rectF.right : rectF.left, z2 ? rectF.bottom : rectF.top);
                    float f8 = -1.0f;
                    float f9 = z ? -1.0f : 1.0f;
                    if (!z2) {
                        f8 = 1.0f;
                    }
                    canvas2.scale(f9, f8);
                    float f10 = -ceil;
                    canvas2.drawBitmap(this.w0, f10, f10, paint5);
                    canvas2.restore();
                    i3++;
                }
            }
            if (this.R != null) {
                canvas2.save();
                canvas2.translate((getWidth() / f) - (this.R.getWidth() / f), (rectF.top - gl.M(36.0f)) - this.R.getHeight());
                this.L.setAlpha((int) (l4 * 255.0f));
                this.R.draw(canvas2);
                canvas2.restore();
            }
            float b = b(this.o0, this.n0 != null ? f3 : f2);
            this.o0 = b;
            PointF[] pointFArr = this.n0;
            if (pointFArr != null && pointFArr.length >= 3 && (cameraView = this.b) != null && b > f2) {
                TextureView textureView = cameraView.getTextureView();
                float left = textureView.getLeft() + this.b.getLeft();
                float top = textureView.getTop() + this.b.getTop();
                float right = textureView.getRight() + this.b.getLeft();
                float bottom = textureView.getBottom() + this.b.getTop();
                RectF rectF6 = this.s;
                rectF6.set(left, top, right, bottom);
                int min = Math.min(4, this.n0.length);
                float f11 = f2;
                float f12 = f11;
                for (int i4 = 0; i4 < min; i4++) {
                    PointF pointF = this.n0[i4];
                    f11 += pointF.x;
                    f12 += pointF.y;
                }
                float f13 = min;
                float width5 = (rectF6.width() * (f11 / f13)) + rectF6.left;
                float height5 = (rectF6.height() * (f12 / f13)) + rectF6.top;
                this.x.rewind();
                int i5 = 0;
                while (i5 < min) {
                    PointF[] pointFArr2 = this.n0;
                    PointF pointF2 = pointFArr2[((i5 + min) - i2) % min];
                    PointF pointF3 = pointFArr2[i5];
                    int i6 = i5 + 1;
                    PointF pointF4 = pointFArr2[i6 % min];
                    float width6 = (rectF6.width() * pointF3.x) + rectF6.left;
                    float height6 = (rectF6.height() * pointF3.y) + rectF6.top;
                    int i7 = min;
                    float width7 = (rectF6.width() * pointF2.x) + rectF6.left;
                    float height7 = (rectF6.height() * pointF2.y) + rectF6.top;
                    float width8 = (rectF6.width() * pointF4.x) + rectF6.left;
                    float height8 = (rectF6.height() * pointF4.y) + rectF6.top;
                    this.x.moveTo(of4.A(width7, width6, 0.18f, width6), of4.A(height7, height6, 0.18f, height6));
                    this.x.lineTo(width6, height6);
                    this.x.lineTo(of4.A(width8, width6, 0.18f, width6), of4.A(height8, height6, 0.18f, height6));
                    min = i7;
                    i5 = i6;
                    rectF6 = rectF6;
                    i2 = 1;
                }
                canvas2.save();
                float S16 = gl.S1(0.5f, 1.1f, this.o0);
                canvas2.scale(S16, S16, width5, height5);
                int i8 = (int) (this.o0 * 255.0f * l4);
                Paint paint6 = this.F;
                paint6.setAlpha(i8);
                canvas2.drawPath(this.x, paint6);
                canvas2.restore();
            }
            this.b0 = b(this.b0, this.a0 == 0 ? 0.88f : f3);
            this.c0 = b(this.c0, this.a0 == 1 ? 0.88f : f3);
            this.d0 = b(this.d0, this.a0 != 2 ? f3 : 0.88f);
            this.f0 = b(this.f0, this.e0 ? f3 : f2);
            h(canvas2, this.f, this.b0, l4, null);
            h(canvas, this.h, this.c0, l4, this.I);
            if (this.Q != null) {
                canvas2 = canvas;
                h(canvas2, this.n, this.d0, l4, this.J);
            } else {
                canvas2 = canvas;
            }
        } else {
            f = 2.0f;
            f2 = 0.0f;
            f3 = 1.0f;
        }
        canvas2.restoreToCount(save);
        if (l <= f2 || this.O) {
            return;
        }
        Canvas canvas3 = canvas2;
        i(S15, l, canvas3, rectF3, false);
        String str = this.M;
        Drawable drawable = this.H;
        if (str == null) {
            float M3 = ((int) (gl.M(22.0f) * f3)) / f;
            drawable.setBounds((int) (rectF3.centerX() - M3), (int) (rectF3.centerY() - M3), (int) (rectF3.centerX() + M3), (int) (rectF3.centerY() + M3));
            drawable.setAlpha((int) (l * 255.0f));
            drawable.draw(canvas3);
            return;
        }
        float M4 = ((gl.M(10.0f) + gl.M(12.0f)) * f3) + rectF3.left;
        float M5 = ((int) (gl.M(20.0f) * f3)) / f;
        drawable.setBounds((int) (M4 - M5), (int) (rectF3.centerY() - M5), (int) (M4 + M5), (int) (rectF3.centerY() + M5));
        int i9 = (int) (l * 255.0f);
        drawable.setAlpha(i9);
        drawable.draw(canvas3);
        TextPaint textPaint = this.N;
        textPaint.setTextSize(gl.M(14.0f) * f3);
        textPaint.setAlpha(i9);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        canvas3.drawText(this.M, ((gl.M(6.0f) + gl.M(20.0f) + gl.M(12.0f)) * f3) + rectF3.left, et2.B(fontMetrics.ascent, fontMetrics.descent, f, rectF3.centerY()), textPaint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.T >= 1.0f && !this.V) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int actionMasked = motionEvent.getActionMasked();
            RectF rectF = this.n;
            RectF rectF2 = this.h;
            RectF rectF3 = this.f;
            int i = -1;
            if (actionMasked == 0) {
                if (j(x, y, rectF3)) {
                    i = 0;
                } else if (j(x, y, rectF2)) {
                    i = 1;
                } else if (this.Q != null && j(x, y, rectF)) {
                    i = 2;
                }
                this.a0 = i;
                invalidate();
            } else {
                if (actionMasked == 1) {
                    int i2 = this.a0;
                    if (i2 == 0) {
                        performHapticFeedback(3);
                        e();
                    } else if (i2 == 1) {
                        performHapticFeedback(3);
                        CameraView cameraView = this.b;
                        CameraSessionWrapper cameraSession = cameraView != null ? cameraView.getCameraSession() : null;
                        if (cameraSession != null) {
                            boolean z = this.e0;
                            this.e0 = !z;
                            cameraSession.setCurrentFlashMode(!z ? "torch" : "off");
                            invalidate();
                        }
                    } else if (i2 != 2 || this.Q == null) {
                        CameraView cameraView2 = this.b;
                        if (cameraView2 != null) {
                            cameraView2.focusToPoint((int) x, (int) y);
                        }
                    } else {
                        performHapticFeedback(3);
                        this.Q.run();
                    }
                    this.a0 = -1;
                    invalidate();
                    return true;
                }
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        this.a0 = -1;
                        invalidate();
                        return true;
                    }
                } else if ((this.a0 == 0 && !j(x, y, rectF3)) || ((this.a0 == 1 && !j(x, y, rectF2)) || (this.a0 == 2 && !j(x, y, rectF)))) {
                    this.a0 = -1;
                    invalidate();
                    return true;
                }
            }
        }
        return true;
    }

    public final void e() {
        TextureView textureView;
        if (this.V || this.W) {
            return;
        }
        this.V = true;
        byte b = 0;
        this.i0 = false;
        Matrix matrix = this.v0;
        RectF rectF = this.r0;
        CameraView cameraView = this.b;
        if (cameraView != null && cameraView.getAlpha() >= 0.5f && (textureView = cameraView.getTextureView()) != null && textureView.isAvailable() && textureView.getWidth() > 0 && textureView.getHeight() > 0) {
            try {
                this.p0 = textureView.getBitmap(Math.max(1, textureView.getWidth() / 2), Math.max(1, textureView.getHeight() / 2));
            } catch (Throwable th) {
                ae4.g(th, true);
                this.p0 = null;
            }
            if (this.p0 != null) {
                rectF.set(textureView.getLeft() + cameraView.getLeft(), textureView.getTop() + cameraView.getTop(), textureView.getRight() + cameraView.getLeft(), textureView.getBottom() + cameraView.getTop());
                if (c()) {
                    Bitmap bitmap = this.p0;
                    Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, Math.max(1, bitmap.getWidth() / 8), Math.max(1, this.p0.getHeight() / 8), true);
                    this.q0 = createScaledBitmap;
                    Utilities.stackBlurBitmap(createScaledBitmap, 6);
                    Bitmap bitmap2 = this.q0;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    this.t0 = new BitmapShader(bitmap2, tileMode, tileMode);
                    matrix.setScale(rectF.width() / this.q0.getWidth(), rectF.height() / this.q0.getHeight());
                    matrix.postTranslate(rectF.left, rectF.top);
                    this.t0.setLocalMatrix(matrix);
                    this.u0.setShader(this.t0);
                }
            }
        }
        m();
        a(0.0f, 330L, new x39(this, b));
    }

    public final void g() {
        if (this.W) {
            return;
        }
        byte b = 1;
        this.W = true;
        this.i0 = false;
        ValueAnimator valueAnimator = this.U;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.U = null;
        }
        m();
        this.h0.removeCallbacksAndMessages(null);
        this.h0.post(new x39(this, b));
    }

    public final void h(Canvas canvas, RectF rectF, float f, float f2, Drawable drawable) {
        canvas.save();
        canvas.scale(f, f, rectF.centerX(), rectF.centerY());
        float height = rectF.height() / 2.0f;
        i(height, f2, canvas, rectF, true);
        if (drawable == this.I && this.f0 > 0.0f) {
            Paint paint = this.y;
            paint.setColor(-1);
            paint.setAlpha((int) (this.f0 * 102.0f * f2));
            canvas.drawRoundRect(rectF, height, height, paint);
        }
        if (drawable != null) {
            float M = gl.M(28.0f) / 2.0f;
            drawable.setBounds((int) (rectF.centerX() - M), (int) (rectF.centerY() - M), (int) (rectF.centerX() + M), (int) (rectF.centerY() + M));
            drawable.setAlpha((int) (f2 * 255.0f));
            drawable.draw(canvas);
        } else {
            qd0 qd0Var = this.K;
            qd0Var.setAlpha((int) (f2 * 255.0f));
            canvas.save();
            mm9.m(gl.M(24.0f), 2.0f, rectF.centerY(), rectF.centerX() - (gl.M(24.0f) / 2.0f), canvas);
            qd0Var.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public final void i(float f, float f2, Canvas canvas, RectF rectF, boolean z) {
        boolean z2;
        if (f2 <= 0.0f) {
            return;
        }
        int l = (int) (Utilities.l(dnd.b[3] / 100.0f) * 255.0f);
        Paint paint = this.y;
        if (z) {
            if (this.b != null && canvas.isHardwareAccelerated() && c()) {
                if (this.c == null) {
                    this.c = this.b.getBlurRenderNode();
                    invalidate();
                }
                z2 = hy.p(this.c);
            } else {
                z2 = false;
            }
            if (z2) {
                this.x.rewind();
                this.x.addRoundRect(rectF, f, f, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.x);
                canvas.save();
                canvas.translate(this.b.getLeft(), this.b.getTop());
                hy.u(this.c, f2);
                hy.j(canvas, this.c);
                canvas.restore();
                paint.setColor((l << 24) | 16777215);
                paint.setAlpha((int) (l * f2));
                canvas.drawRect(rectF, paint);
                w39.b(canvas, rectF, f2);
                canvas.restore();
                this.G.a(f, f2, 0, canvas, rectF);
            }
        }
        if (!z || this.q0 == null) {
            paint.setColor(yn2.k((l << 24) | 16777215, c() ? 687865856 : TLObject.FLAG_31));
            paint.setAlpha((int) (Color.alpha(paint.getColor()) * f2));
            canvas.drawRoundRect(rectF, f, f, paint);
            w39.c(canvas, rectF, f, f2);
        } else {
            Paint paint2 = this.u0;
            paint2.setAlpha((int) (255.0f * f2));
            canvas.drawRoundRect(rectF, f, f, paint2);
            paint.setColor((l << 24) | 16777215);
            paint.setAlpha((int) (l * f2));
            canvas.drawRoundRect(rectF, f, f, paint);
            w39.c(canvas, rectF, f, f2);
        }
        this.G.a(f, f2, 0, canvas, rectF);
    }

    public final void m() {
        CameraView cameraView = this.b;
        if (cameraView == null) {
            return;
        }
        this.b = null;
        this.c = null;
        CameraSessionWrapper cameraSession = cameraView.getCameraSession();
        if (this.e0 && cameraSession != null) {
            cameraSession.setCurrentFlashMode("off");
        }
        cameraView.animate().cancel();
        cameraView.destroy(true, null);
        removeView(cameraView);
    }

    public final float n() {
        if (this.V) {
            return 1.0f - B0.getInterpolation(1.0f - this.T);
        }
        return A0.getInterpolation(Utilities.l(this.T));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        a49 a49Var = this;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        float min = Math.min(i5, r2) * 0.66f;
        float M = ((i4 - i2) / 2.0f) - gl.M(20.0f);
        float f2 = i5 / 2.0f;
        float f3 = min / 2.0f;
        float f4 = f2 - f3;
        float f5 = M - f3;
        float f6 = f2 + f3;
        float f7 = M + f3;
        RectF rectF = a49Var.r;
        rectF.set(f4, f5, f6, f7);
        float M2 = gl.M(56.0f);
        float M3 = rectF.bottom + gl.M(64.0f);
        if (a49Var.Q != null) {
            f = (M2 / 2.0f) + gl.M(35.0f) + f2;
        } else {
            f = f2;
        }
        float f8 = M2 / 2.0f;
        float f9 = M2 + M3;
        a49Var.h.set(f - f8, M3, f + f8, f9);
        float M4 = (f2 - gl.M(35.0f)) - f8;
        a49Var.n.set(M4 - f8, M3, M4 + f8, f9);
        a49Var.R = new StaticLayout(ve6.M0(2131745581, null), a49Var.L, m00.d(72.0f, i5, 1), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        RectF rectF2 = a49Var.f;
        if (!rectF2.isEmpty()) {
            return;
        }
        String[] strArr = x49.C9;
        int i6 = gl.m;
        int i7 = 0;
        View view = a49Var;
        while (true) {
            int top = view.getTop() + i7;
            if (!(view.getParent() instanceof View)) {
                float currentActionBarHeight = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + Math.max(0, i6 - top);
                rectF2.set(gl.M(9.0f), currentActionBarHeight - gl.M(20.0f), gl.M(49.0f), currentActionBarHeight + gl.M(20.0f));
                return;
            } else {
                View view2 = (View) view.getParent();
                i7 = top - view2.getScrollY();
                view = view2;
            }
        }
    }

    public void setAccept(thc thcVar) {
        this.P = thcVar;
    }

    public void setButtonLabel(String str) {
        this.M = str;
        Typeface o = gl.o();
        TextPaint textPaint = this.N;
        textPaint.setTypeface(o);
        textPaint.setColor(-1);
        invalidate();
    }

    public void setOnGallery(Runnable runnable) {
        this.Q = runnable;
        requestLayout();
        invalidate();
    }

    public void setPlainButton(boolean z) {
        this.O = z;
        invalidate();
    }
}
