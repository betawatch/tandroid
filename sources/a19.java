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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class a19 extends FrameLayout {
    public static final q33 D0 = new q33(0.05d, 0.7d, 0.1d, 1.0d);
    public static final q33 E0 = new q33(0.3d, 0.0d, 0.1d, 1.0d);
    public final Paint A0;
    public final RectF B0;
    public final ci6 C0;
    public final Paint H;
    public final Paint I;
    public final dm9 J;
    public final Drawable K;
    public final Drawable L;
    public final Drawable M;
    public final ye0 N;
    public final TextPaint O;
    public String P;
    public final TextPaint Q;
    public boolean R;
    public yjf S;
    public Runnable T;
    public StaticLayout U;
    public final float V;
    public float W;
    public final z09 a;
    public ValueAnimator a0;
    public CameraView b;
    public boolean b0;
    public Object c;
    public boolean c0;
    public final RectF d;
    public int d0;
    public final RectF e;
    public float e0;
    public final RectF f;
    public float f0;
    public float g0;
    public final RectF h;
    public boolean h0;
    public float i0;
    public final HandlerThread j0;
    public final Handler k0;
    public volatile boolean l0;
    public sg0 m0;
    public final RectF n;
    public i88 n0;
    public Bitmap o0;
    public boolean p0;
    public PointF[] q0;
    public final RectF r;
    public float r0;
    public final RectF s;
    public Bitmap s0;
    public Bitmap t0;
    public final RectF u0;
    public final Paint v0;
    private final Path w;
    public BitmapShader w0;
    private final Path x;
    public final Paint x0;
    public final Paint y;
    public final Matrix y0;
    public Bitmap z0;

    public a19(Activity activity, RectF rectF, RectF rectF2, z09 z09Var) {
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
        this.H = paint;
        Paint paint2 = new Paint(1);
        this.I = paint2;
        this.J = new dm9();
        ye0 ye0Var = new ye0(true);
        this.N = ye0Var;
        TextPaint textPaint = new TextPaint(1);
        this.O = textPaint;
        this.Q = new TextPaint(1);
        this.S = new vb((byte) 8);
        this.d0 = -1;
        this.e0 = 1.0f;
        this.f0 = 1.0f;
        this.g0 = 1.0f;
        HandlerThread handlerThread = new HandlerThread("QrScan");
        this.j0 = handlerThread;
        this.u0 = new RectF();
        byte b = 2;
        this.v0 = new Paint(2);
        byte b2 = 3;
        this.x0 = new Paint(3);
        this.y0 = new Matrix();
        this.A0 = new Paint(2);
        this.B0 = new RectF();
        this.C0 = new ci6(this, (byte) 19);
        this.a = z09Var;
        rectF3.set(rectF);
        rectF4.set(rectF2);
        setWillNotDraw(false);
        this.K = o(activity, R.drawable.msg_qr_scan);
        this.L = o(activity, R.drawable.qr_flashlight);
        this.M = o(activity, R.drawable.qr_gallery);
        ye0Var.a(-1);
        ye0Var.b(-1);
        textPaint.setColor(-1);
        s98.n(textPaint, pm.M(22.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        paint.setColor(-1);
        paint.setStrokeWidth(pm.M(4.0f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeJoin(join);
        paint2.setColor(-8697);
        paint2.setStrokeWidth(pm.M(6.0f));
        Activity X = pm.X(getContext());
        this.V = qz.t(X != null ? X.getWindow().getDecorView() : this);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.k0 = handler;
        handler.post(new x09(this, b));
        invalidate();
        a(1.0f, 390L, new x09(this, b2));
    }

    public static boolean c() {
        return qz.q() && a3i.e(256);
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

    /* JADX WARN: Removed duplicated region for block: B:15:0x0067 A[LOOP:0: B:6:0x0034->B:15:0x0067, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d2 A[Catch: all -> 0x00fa, Exception -> 0x00fd, TryCatch #4 {Exception -> 0x00fd, blocks: (B:38:0x009e, B:42:0x00d2, B:45:0x00db, B:47:0x00e0, B:49:0x00f4, B:57:0x00cc), top: B:37:0x009e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static u38 f(Bitmap bitmap, sg0 sg0Var, i88 i88Var, yjf yjfVar) {
        boolean equals;
        boolean equals2;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        byte b = 7;
        boolean z = false;
        if (sg0Var != null && sg0Var.b.k()) {
            qg2 qg2Var = new qg2((byte) 16);
            int width2 = bitmap.getWidth();
            int height2 = bitmap.getHeight();
            qg2Var.d = bitmap;
            ke0 ke0Var = (ke0) qg2Var.b;
            ke0Var.a = width2;
            ke0Var.b = height2;
            SparseArray q = sg0Var.q(qg2Var);
            for (int i = 0; i < q.size(); i++) {
                rg0 rg0Var = (rg0) q.valueAt(i);
                String str = rg0Var.b;
                Point[] pointArr = rg0Var.e;
                String trim = str != null ? str.trim() : null;
                if (!TextUtils.isEmpty(trim)) {
                    try {
                        equals2 = Boolean.TRUE.equals(yjfVar.a(trim));
                    } catch (Throwable th) {
                        xc4.g(th, true);
                    }
                    if (!equals2) {
                        int length = pointArr != null ? pointArr.length : 0;
                        PointF[] pointFArr = new PointF[length];
                        for (int i2 = 0; i2 < length; i2++) {
                            Point point = pointArr[i2];
                            pointFArr[i2] = new PointF(point.x / width, point.y / height);
                        }
                        return new u38(trim, pointFArr, z, b);
                    }
                }
                equals2 = false;
                if (!equals2) {
                }
            }
        } else if (i88Var != null) {
            int[] iArr = new int[width * height];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            try {
                lu6 R = i88Var.R(new xy6(new gk5(new j39(width, height, iArr))));
                String trim2 = ((String) R.c).trim();
                if (!TextUtils.isEmpty(trim2)) {
                    try {
                        equals = Boolean.TRUE.equals(yjfVar.a(trim2));
                    } catch (Throwable th2) {
                        xc4.g(th2, true);
                    }
                    if (equals) {
                        xe9[] xe9VarArr = (xe9[]) R.b;
                        int i3 = xe9VarArr.length != 4 ? 0 : 4;
                        PointF[] pointFArr2 = new PointF[i3];
                        for (int i4 = 0; i4 < i3; i4++) {
                            xe9 xe9Var = xe9VarArr[i4];
                            pointFArr2[i4] = new PointF(xe9Var.a / width, xe9Var.b / height);
                        }
                        return new u38(trim2, pointFArr2, z, b);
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
        return f >= rectF.left - ((float) pm.M(8.0f)) && f <= rectF.right + ((float) pm.M(8.0f)) && f2 >= rectF.top - ((float) pm.M(8.0f)) && f2 <= rectF.bottom + ((float) pm.M(8.0f));
    }

    public static a19 k(lgf lgfVar, View view, yjf yjfVar, xjf xjfVar, Runnable runnable) {
        hm5 parentLayout = lgfVar.getParentLayout();
        FrameLayout overlayContainerView = parentLayout != null ? parentLayout.getOverlayContainerView() : null;
        if (overlayContainerView == null || lgfVar.getParentActivity() == null) {
            return null;
        }
        overlayContainerView.getLocationInWindow(new int[2]);
        view.getLocationInWindow(new int[2]);
        float min = Math.min(view.getWidth(), view.getHeight());
        float width = (view.getWidth() / 2.0f) + (r1[0] - r2[0]);
        float height = (view.getHeight() / 2.0f) + (r1[1] - r2[1]);
        float f = min / 2.0f;
        a19 a19Var = new a19(lgfVar.getParentActivity(), new RectF(width - f, height - f, width + f, height + f), new RectF(), new lq8(xjfVar, runnable, (byte) 1));
        a19Var.setPlainButton(true);
        a19Var.setAccept(yjfVar);
        a19Var.setOnGallery(new mr8((Object) lgfVar, (Object) a19Var, (Object) yjfVar, (Object) xjfVar, (byte) 7));
        overlayContainerView.addView(a19Var, f2i.c(-1.0f, -1));
        return a19Var;
    }

    public static String l(Bitmap bitmap, yjf yjfVar) {
        sg0 sg0Var;
        try {
            Context context = a.b;
            b5i b5iVar = new b5i();
            b5iVar.a = 256;
            sg0Var = new sg0(new wog(context, b5iVar));
        } catch (Throwable th) {
            xc4.g(th, true);
            sg0Var = null;
        }
        try {
            u38 f = f(bitmap, sg0Var, new i88((byte) 10), yjfVar);
            return f != null ? (String) f.b : null;
        } finally {
            if (sg0Var != null) {
                sg0Var.l();
            }
        }
    }

    public static Drawable o(Activity activity, int i) {
        Drawable mutate = activity.getDrawable(i).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        return mutate;
    }

    public static void p(e eVar, int i, y09 y09Var) {
        if (eVar.isFinished) {
            return;
        }
        hm5 parentLayout = eVar.getParentLayout();
        if (parentLayout == null || ((parentLayout.getLastFragment() == eVar && !((ActionBarLayout) parentLayout).z()) || i >= 40)) {
            y09Var.run();
        } else {
            pm.i3(new ft8((Object) eVar, i, (Object) y09Var, (byte) 2), 50L);
        }
    }

    public final void a(float f, long j, Runnable runnable) {
        ValueAnimator valueAnimator = this.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.W, f);
        ofFloat.addUpdateListener(new ds8(this, (byte) 7));
        ofFloat.addListener(new ux(this, runnable, (byte) 8));
        ofFloat.setDuration((long) (Math.abs(f - this.W) * j));
        ofFloat.setInterpolator(new LinearInterpolator());
        this.a0 = ofFloat;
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
        float V1 = pm.V1(centerX - width, 0.0f, n);
        float V12 = pm.V1(centerY - height, 0.0f, n);
        float V13 = pm.V1(centerX + width, getWidth(), n);
        float V14 = pm.V1(centerY + height, getHeight(), n);
        RectF rectF3 = this.e;
        rectF3.set(V1, V12, V13, V14);
        float V15 = pm.V1(rectF2.height() / 2.0f, this.V, n());
        int save = canvas2.save();
        if (this.W < 1.0f) {
            this.w.rewind();
            this.w.addRoundRect(rectF3, V15, V15, Path.Direction.CW);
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
        if (this.W < 1.0f && width2 > 0 && height2 > 0) {
            float max = Math.max(rectF3.width() / width2, rectF3.height() / height2);
            canvas2.translate(rectF3.centerX(), rectF3.centerY());
            canvas2.scale(max, max);
            canvas2.translate((-width2) / 2.0f, (-height2) / 2.0f);
        }
        super.dispatchDraw(canvas);
        if (this.s0 != null) {
            int l3 = (int) (Utilities.l((n() - 0.15f) / 0.45f) * 255.0f);
            Paint paint2 = this.v0;
            paint2.setAlpha(l3);
            canvas2.drawBitmap(this.s0, (Rect) null, this.u0, paint2);
        }
        float l4 = Utilities.l((n() - 0.15f) / 0.45f);
        if (l4 > 0.0f) {
            float M = pm.M(14.0f);
            paint.setColor(TLObject.FLAG_30);
            paint.setAlpha((int) (64.0f * l4));
            int i = Build.VERSION.SDK_INT;
            RectF rectF4 = this.r;
            if (i >= 29) {
                float width3 = getWidth();
                float height3 = getHeight();
                RectF rectF5 = this.B0;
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
            float f4 = (1.0f - this.r0) * l4;
            int i2 = 1;
            if (f4 <= 0.004f) {
                f = 2.0f;
                f2 = 0.0f;
                f3 = 1.0f;
                rectF = rectF4;
            } else {
                float M2 = pm.M(28.0f);
                f2 = 0.0f;
                Paint paint3 = this.H;
                f3 = 1.0f;
                f = 2.0f;
                int ceil = ((int) Math.ceil(paint3.getStrokeWidth() / 2.0f)) + 1;
                if (this.z0 == null) {
                    rectF = rectF4;
                    int ceil2 = ((int) Math.ceil(M2)) + (ceil << 1);
                    this.z0 = Bitmap.createBitmap(ceil2, ceil2, Bitmap.Config.ARGB_8888);
                    Path path2 = new Path();
                    float f5 = ceil;
                    float f6 = M2 + f5;
                    path2.moveTo(f5, f6);
                    float f7 = M + f5;
                    path2.lineTo(f5, f7);
                    path2.quadTo(f5, f5, f7, f5);
                    path2.lineTo(f6, f5);
                    Paint paint4 = new Paint(paint3);
                    paint4.setAlpha(jq7.d4);
                    new Canvas(this.z0).drawPath(path2, paint4);
                    this.z0.prepareToDraw();
                } else {
                    rectF = rectF4;
                }
                Paint paint5 = this.A0;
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
                    canvas2.drawBitmap(this.z0, f10, f10, paint5);
                    canvas2.restore();
                    i3++;
                }
            }
            if (this.U != null) {
                canvas2.save();
                canvas2.translate((getWidth() / f) - (this.U.getWidth() / f), (rectF.top - pm.M(36.0f)) - this.U.getHeight());
                this.O.setAlpha((int) (l4 * 255.0f));
                this.U.draw(canvas2);
                canvas2.restore();
            }
            float b = b(this.r0, this.q0 != null ? f3 : f2);
            this.r0 = b;
            PointF[] pointFArr = this.q0;
            if (pointFArr != null && pointFArr.length >= 3 && (cameraView = this.b) != null && b > f2) {
                TextureView textureView = cameraView.getTextureView();
                float left = textureView.getLeft() + this.b.getLeft();
                float top = textureView.getTop() + this.b.getTop();
                float right = textureView.getRight() + this.b.getLeft();
                float bottom = textureView.getBottom() + this.b.getTop();
                RectF rectF6 = this.s;
                rectF6.set(left, top, right, bottom);
                int min = Math.min(4, this.q0.length);
                float f11 = f2;
                float f12 = f11;
                for (int i4 = 0; i4 < min; i4++) {
                    PointF pointF = this.q0[i4];
                    f11 += pointF.x;
                    f12 += pointF.y;
                }
                float f13 = min;
                float width5 = (rectF6.width() * (f11 / f13)) + rectF6.left;
                float height5 = (rectF6.height() * (f12 / f13)) + rectF6.top;
                this.x.rewind();
                int i5 = 0;
                while (i5 < min) {
                    PointF[] pointFArr2 = this.q0;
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
                    this.x.moveTo(vd4.A(width7, width6, 0.18f, width6), vd4.A(height7, height6, 0.18f, height6));
                    this.x.lineTo(width6, height6);
                    this.x.lineTo(vd4.A(width8, width6, 0.18f, width6), vd4.A(height8, height6, 0.18f, height6));
                    min = i7;
                    i5 = i6;
                    rectF6 = rectF6;
                    i2 = 1;
                }
                canvas2.save();
                float V16 = pm.V1(0.5f, 1.1f, this.r0);
                canvas2.scale(V16, V16, width5, height5);
                int i8 = (int) (this.r0 * 255.0f * l4);
                Paint paint6 = this.I;
                paint6.setAlpha(i8);
                canvas2.drawPath(this.x, paint6);
                canvas2.restore();
            }
            this.e0 = b(this.e0, this.d0 == 0 ? 0.88f : f3);
            this.f0 = b(this.f0, this.d0 == 1 ? 0.88f : f3);
            this.g0 = b(this.g0, this.d0 != 2 ? f3 : 0.88f);
            this.i0 = b(this.i0, this.h0 ? f3 : f2);
            h(canvas2, this.f, this.e0, l4, null);
            h(canvas, this.h, this.f0, l4, this.L);
            if (this.T != null) {
                canvas2 = canvas;
                h(canvas2, this.n, this.g0, l4, this.M);
            } else {
                canvas2 = canvas;
            }
        } else {
            f = 2.0f;
            f2 = 0.0f;
            f3 = 1.0f;
        }
        canvas2.restoreToCount(save);
        if (l <= f2 || this.R) {
            return;
        }
        Canvas canvas3 = canvas2;
        i(V15, l, canvas3, rectF3, false);
        String str = this.P;
        Drawable drawable = this.K;
        if (str == null) {
            float M3 = ((int) (pm.M(22.0f) * f3)) / f;
            drawable.setBounds((int) (rectF3.centerX() - M3), (int) (rectF3.centerY() - M3), (int) (rectF3.centerX() + M3), (int) (rectF3.centerY() + M3));
            drawable.setAlpha((int) (l * 255.0f));
            drawable.draw(canvas3);
            return;
        }
        float M4 = ((pm.M(10.0f) + pm.M(12.0f)) * f3) + rectF3.left;
        float M5 = ((int) (pm.M(20.0f) * f3)) / f;
        drawable.setBounds((int) (M4 - M5), (int) (rectF3.centerY() - M5), (int) (M4 + M5), (int) (rectF3.centerY() + M5));
        int i9 = (int) (l * 255.0f);
        drawable.setAlpha(i9);
        drawable.draw(canvas3);
        TextPaint textPaint = this.Q;
        textPaint.setTextSize(pm.M(14.0f) * f3);
        textPaint.setAlpha(i9);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        canvas3.drawText(this.P, ((pm.M(6.0f) + pm.M(20.0f) + pm.M(12.0f)) * f3) + rectF3.left, sr2.B(fontMetrics.ascent, fontMetrics.descent, f, rectF3.centerY()), textPaint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.W >= 1.0f && !this.b0) {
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
                } else if (this.T != null && j(x, y, rectF)) {
                    i = 2;
                }
                this.d0 = i;
                invalidate();
            } else {
                if (actionMasked == 1) {
                    int i2 = this.d0;
                    if (i2 == 0) {
                        performHapticFeedback(3);
                        e();
                    } else if (i2 == 1) {
                        performHapticFeedback(3);
                        CameraView cameraView = this.b;
                        CameraSessionWrapper cameraSession = cameraView != null ? cameraView.getCameraSession() : null;
                        if (cameraSession != null) {
                            boolean z = this.h0;
                            this.h0 = !z;
                            cameraSession.setCurrentFlashMode(!z ? "torch" : "off");
                            invalidate();
                        }
                    } else if (i2 != 2 || this.T == null) {
                        CameraView cameraView2 = this.b;
                        if (cameraView2 != null) {
                            cameraView2.focusToPoint((int) x, (int) y);
                        }
                    } else {
                        performHapticFeedback(3);
                        this.T.run();
                    }
                    this.d0 = -1;
                    invalidate();
                    return true;
                }
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        this.d0 = -1;
                        invalidate();
                        return true;
                    }
                } else if ((this.d0 == 0 && !j(x, y, rectF3)) || ((this.d0 == 1 && !j(x, y, rectF2)) || (this.d0 == 2 && !j(x, y, rectF)))) {
                    this.d0 = -1;
                    invalidate();
                    return true;
                }
            }
        }
        return true;
    }

    public final void e() {
        TextureView textureView;
        if (this.b0 || this.c0) {
            return;
        }
        this.b0 = true;
        byte b = 0;
        this.l0 = false;
        Matrix matrix = this.y0;
        RectF rectF = this.u0;
        CameraView cameraView = this.b;
        if (cameraView != null && cameraView.getAlpha() >= 0.5f && (textureView = cameraView.getTextureView()) != null && textureView.isAvailable() && textureView.getWidth() > 0 && textureView.getHeight() > 0) {
            try {
                this.s0 = textureView.getBitmap(Math.max(1, textureView.getWidth() / 2), Math.max(1, textureView.getHeight() / 2));
            } catch (Throwable th) {
                xc4.g(th, true);
                this.s0 = null;
            }
            if (this.s0 != null) {
                rectF.set(textureView.getLeft() + cameraView.getLeft(), textureView.getTop() + cameraView.getTop(), textureView.getRight() + cameraView.getLeft(), textureView.getBottom() + cameraView.getTop());
                if (c()) {
                    Bitmap bitmap = this.s0;
                    Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, Math.max(1, bitmap.getWidth() / 8), Math.max(1, this.s0.getHeight() / 8), true);
                    this.t0 = createScaledBitmap;
                    Utilities.stackBlurBitmap(createScaledBitmap, 6);
                    Bitmap bitmap2 = this.t0;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    this.w0 = new BitmapShader(bitmap2, tileMode, tileMode);
                    matrix.setScale(rectF.width() / this.t0.getWidth(), rectF.height() / this.t0.getHeight());
                    matrix.postTranslate(rectF.left, rectF.top);
                    this.w0.setLocalMatrix(matrix);
                    this.x0.setShader(this.w0);
                }
            }
        }
        m();
        a(0.0f, 330L, new x09(this, b));
    }

    public final void g() {
        if (this.c0) {
            return;
        }
        byte b = 1;
        this.c0 = true;
        this.l0 = false;
        ValueAnimator valueAnimator = this.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.a0 = null;
        }
        m();
        this.k0.removeCallbacksAndMessages(null);
        this.k0.post(new x09(this, b));
    }

    public final void h(Canvas canvas, RectF rectF, float f, float f2, Drawable drawable) {
        canvas.save();
        canvas.scale(f, f, rectF.centerX(), rectF.centerY());
        float height = rectF.height() / 2.0f;
        i(height, f2, canvas, rectF, true);
        if (drawable == this.L && this.i0 > 0.0f) {
            Paint paint = this.y;
            paint.setColor(-1);
            paint.setAlpha((int) (this.i0 * 102.0f * f2));
            canvas.drawRoundRect(rectF, height, height, paint);
        }
        if (drawable != null) {
            float M = pm.M(28.0f) / 2.0f;
            drawable.setBounds((int) (rectF.centerX() - M), (int) (rectF.centerY() - M), (int) (rectF.centerX() + M), (int) (rectF.centerY() + M));
            drawable.setAlpha((int) (f2 * 255.0f));
            drawable.draw(canvas);
        } else {
            ye0 ye0Var = this.N;
            ye0Var.setAlpha((int) (f2 * 255.0f));
            canvas.save();
            dja.q(pm.M(24.0f), 2.0f, rectF.centerY(), rectF.centerX() - (pm.M(24.0f) / 2.0f), canvas);
            ye0Var.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public final void i(float f, float f2, Canvas canvas, RectF rectF, boolean z) {
        boolean z2;
        if (f2 <= 0.0f) {
            return;
        }
        int l = (int) (Utilities.l(hqg.b[3] / 100.0f) * 255.0f);
        Paint paint = this.y;
        if (z) {
            if (this.b != null && canvas.isHardwareAccelerated() && c()) {
                if (this.c == null) {
                    this.c = this.b.getBlurRenderNode();
                    invalidate();
                }
                z2 = qz.p(this.c);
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
                qz.u(this.c, f2);
                qz.j(canvas, this.c);
                canvas.restore();
                paint.setColor((l << 24) | 16777215);
                paint.setAlpha((int) (l * f2));
                canvas.drawRect(rectF, paint);
                w09.b(canvas, rectF, f2);
                canvas.restore();
                this.J.a(f, f2, 0, canvas, rectF);
            }
        }
        if (!z || this.t0 == null) {
            paint.setColor(im2.l((l << 24) | 16777215, c() ? 687865856 : TLObject.FLAG_31));
            paint.setAlpha((int) (Color.alpha(paint.getColor()) * f2));
            canvas.drawRoundRect(rectF, f, f, paint);
            w09.c(canvas, rectF, f, f2);
        } else {
            Paint paint2 = this.x0;
            paint2.setAlpha((int) (255.0f * f2));
            canvas.drawRoundRect(rectF, f, f, paint2);
            paint.setColor((l << 24) | 16777215);
            paint.setAlpha((int) (l * f2));
            canvas.drawRoundRect(rectF, f, f, paint);
            w09.c(canvas, rectF, f, f2);
        }
        this.J.a(f, f2, 0, canvas, rectF);
    }

    public final void m() {
        CameraView cameraView = this.b;
        if (cameraView == null) {
            return;
        }
        this.b = null;
        this.c = null;
        CameraSessionWrapper cameraSession = cameraView.getCameraSession();
        if (this.h0 && cameraSession != null) {
            cameraSession.setCurrentFlashMode("off");
        }
        cameraView.animate().cancel();
        cameraView.destroy(true, null);
        removeView(cameraView);
    }

    public final float n() {
        if (this.b0) {
            return 1.0f - E0.getInterpolation(1.0f - this.W);
        }
        return D0.getInterpolation(Utilities.l(this.W));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        a19 a19Var = this;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        float min = Math.min(i5, r2) * 0.66f;
        float M = ((i4 - i2) / 2.0f) - pm.M(20.0f);
        float f2 = i5 / 2.0f;
        float f3 = min / 2.0f;
        float f4 = f2 - f3;
        float f5 = M - f3;
        float f6 = f2 + f3;
        float f7 = M + f3;
        RectF rectF = a19Var.r;
        rectF.set(f4, f5, f6, f7);
        float M2 = pm.M(56.0f);
        float M3 = rectF.bottom + pm.M(64.0f);
        if (a19Var.T != null) {
            f = (M2 / 2.0f) + pm.M(35.0f) + f2;
        } else {
            f = f2;
        }
        float f8 = M2 / 2.0f;
        float f9 = M2 + M3;
        a19Var.h.set(f - f8, M3, f + f8, f9);
        float M4 = (f2 - pm.M(35.0f)) - f8;
        a19Var.n.set(M4 - f8, M3, M4 + f8, f9);
        a19Var.U = new StaticLayout(md6.M0(2131745390, null), a19Var.O, b50.d(72.0f, i5, 1), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        RectF rectF2 = a19Var.f;
        if (!rectF2.isEmpty()) {
            return;
        }
        String[] strArr = v19.K9;
        int i6 = pm.m;
        int i7 = 0;
        View view = a19Var;
        while (true) {
            int top = view.getTop() + i7;
            if (!(view.getParent() instanceof View)) {
                float currentActionBarHeight = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + Math.max(0, i6 - top);
                rectF2.set(pm.M(9.0f), currentActionBarHeight - pm.M(20.0f), pm.M(49.0f), currentActionBarHeight + pm.M(20.0f));
                return;
            } else {
                View view2 = (View) view.getParent();
                i7 = top - view2.getScrollY();
                view = view2;
            }
        }
    }

    public void setAccept(yjf yjfVar) {
        this.S = yjfVar;
    }

    public void setButtonLabel(String str) {
        this.P = str;
        Typeface o = pm.o();
        TextPaint textPaint = this.Q;
        textPaint.setTypeface(o);
        textPaint.setColor(-1);
        invalidate();
    }

    public void setOnGallery(Runnable runnable) {
        this.T = runnable;
        requestLayout();
        invalidate();
    }

    public void setPlainButton(boolean z) {
        this.R = z;
        invalidate();
    }
}
