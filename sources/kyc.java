// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Random;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class kyc extends View {
    public static int a2;
    public static int b2;
    public static float c2;
    public static long e2;
    public float A0;
    public String A1;
    public float B0;
    public int B1;
    public float C0;
    public boolean C1;
    public boolean D0;
    public boolean D1;
    public final LinearGradient E;
    public float E0;
    public long E1;
    public final Matrix F;
    public float F0;
    public long F1;
    public final Drawable G;
    public float G0;
    public StaticLayout G1;
    public final Drawable H;
    public float H0;
    public final ArrayList H1;
    public final String I;
    public float I0;
    public final Paint I1;
    public final String J;
    public float J0;
    public final Paint J1;
    public Drawable K;
    public float K0;
    private final Path K1;
    public final String L;
    public float L0;
    public final Paint L1;
    public final String M;
    public float M0;
    public final RectF M1;
    public String N;
    public boolean N0;
    public final Paint N1;
    public oy O;
    public boolean O0;
    private final Path O1;
    public final String P;
    public boolean P0;
    public final Paint P1;
    public String Q;
    public float Q0;
    public final Paint Q1;
    public float R;
    public float R0;
    public float R1;
    public float S;
    public boolean S0;
    public boolean S1;
    public final RectF T;
    public float T0;
    public float T1;
    public final RectF U;
    public long U0;
    public Paint U1;
    public final RectF V;
    public long V0;
    public Paint V1;
    public Drawable W;
    public float W0;
    public float W1;
    public boolean X0;
    public float Y0;
    public float Z0;
    public final hyc a;
    public Drawable a0;
    public float a1;
    public final ayb b;
    public boolean b0;
    public float b1;
    public final TextPaint c;
    public String[] c0;
    public boolean c1;
    public final TextPaint d;
    public boolean d0;
    public float d1;
    public final TextPaint e;
    public Paint e0;
    public float e1;
    public final Paint f;
    public Object f0;
    public int f1;
    public Object g0;
    public final RectF g1;
    public final Paint h;
    public float h0;
    public final RectF h1;
    public long i0;
    public final RectF i1;
    public boolean j0;
    public final RectF j1;
    public int k0;
    public final RectF k1;
    public int l0;
    public final RectF l1;
    public boolean m0;
    public float m1;
    public final Paint n;
    public String n0;
    public float n1;
    public StaticLayout o0;
    public int o1;
    public StaticLayout p0;
    public final float[] p1;
    public int q0;
    public final RectF q1;
    public int r;
    public final ArrayList r0;
    public float r1;
    public final Paint s;
    public boolean s0;
    public Drawable s1;
    public boolean t0;
    public float t1;
    public long u0;
    public float u1;
    public long v0;
    public float v1;
    public final Paint w;
    public long w0;
    public boolean w1;
    public final Paint x;
    public float x0;
    public boolean x1;
    public final Paint y;
    public float y0;
    public VelocityTracker y1;
    public float z0;
    public final int z1;
    public static final f73 X1 = new f73(0.4d, 0.0d, 0.2d, 1.0d);
    public static final f73 Y1 = f73.h;
    public static final f73 Z1 = new f73(0.4d, 0.0d, 1.0d, 1.0d);
    public static final OvershootInterpolator d2 = new OvershootInterpolator(1.3f);

    static {
        new f73(0.3d, 0.0d, 0.1d, 1.0d);
    }

    public kyc(Context context, ayb aybVar, hyc hycVar) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.d = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.e = textPaint3;
        this.f = new Paint();
        this.h = new Paint(1);
        this.n = new Paint(1);
        Paint paint = new Paint(1);
        this.s = paint;
        this.w = new Paint(1);
        this.x = new Paint(1);
        Paint paint2 = new Paint(1);
        this.y = paint2;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{-603979776, -1073741824, TLObject.FLAG_31, 939524096, 201326592, 0}, new float[]{0.0f, 0.18f, 0.42f, 0.66f, 0.86f, 1.0f}, Shader.TileMode.CLAMP);
        this.E = linearGradient;
        this.F = new Matrix();
        String M0 = ii6.M0(2131744873, null);
        this.L = M0;
        this.M = M0;
        this.P = ii6.M0(2131744892, null);
        this.T = new RectF();
        this.U = new RectF();
        this.V = new RectF();
        this.h0 = -1.0f;
        this.l0 = -12939291;
        this.n0 = "";
        this.r0 = new ArrayList();
        this.D0 = true;
        this.J0 = -1.0f;
        this.K0 = -1.0f;
        this.M0 = -1.0f;
        this.T0 = -1.0f;
        this.X0 = true;
        this.c1 = true;
        this.d1 = 1.0f;
        this.f1 = -1;
        this.g1 = new RectF();
        this.h1 = new RectF();
        this.i1 = new RectF();
        this.j1 = new RectF();
        this.k1 = new RectF();
        this.l1 = new RectF();
        this.n1 = 1.0f;
        this.o1 = -1;
        this.p1 = new float[6];
        this.q1 = new RectF();
        this.B1 = -1;
        this.H1 = new ArrayList();
        this.I1 = new Paint(1);
        this.J1 = new Paint();
        this.K1 = new Path();
        this.L1 = new Paint(1);
        this.M1 = new RectF();
        this.N1 = new Paint(1);
        new Paint(1);
        this.O1 = new Path();
        this.P1 = new Paint(1);
        this.Q1 = new Paint(1);
        this.W1 = 1.0f;
        this.b = aybVar;
        this.a = hycVar;
        this.z1 = ViewConfiguration.get(context).getScaledTouchSlop();
        textPaint.setTextSize(bm.M(21.0f));
        textPaint2.setTextSize(bm.M(21.0f));
        qs9.o(textPaint3, bm.M(14.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.O(0.66f));
        paint2.setShader(linearGradient);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.G = context.getResources().getDrawable(R.drawable.msg_edit).mutate();
        this.H = o40.e(context, R.drawable.send_plane_24);
        this.I = ii6.M0(2131751294, null);
        this.J = ii6.M0(2131744844, null);
        setVisibility(8);
    }

    public static float b(float f) {
        if (f < 0.0f) {
            return 0.0f;
        }
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }

    public static float c(int i) {
        return Math.max(bm.M(28.0f), (i - bm.M(560.0f)) / 2.0f);
    }

    public static float k(float f, float f2, float f3, float f4) {
        return jo4.z(1.0f, (float) Math.exp((-f2) / f4), f3 - f, f);
    }

    public static String p(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (Character.isLetterOrDigit(charAt)) {
                sb.append(Character.toLowerCase(charAt));
            }
        }
        return sb.toString();
    }

    public final StaticLayout a(CharSequence charSequence, TextPaint textPaint) {
        return StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, this.q0).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(bm.M(4.0f), 1.0f).setIncludePad(false).build();
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) getParent();
            int indexOfChild = viewGroup.indexOfChild(this);
            canvas.save();
            canvas.translate(-getLeft(), -getTop());
            int i = 0;
            while (i < indexOfChild) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt == null || childAt.getVisibility() != 0 || childAt.getAlpha() <= 0.01f || childAt.getWidth() <= 0 || childAt.getHeight() <= 0 || (childAt instanceof SurfaceView)) {
                    canvas2 = canvas;
                } else {
                    int save = canvas.save();
                    canvas.translate(childAt.getLeft(), childAt.getTop());
                    Matrix matrix = childAt.getMatrix();
                    if (!matrix.isIdentity()) {
                        canvas.concat(matrix);
                    }
                    if (childAt.getAlpha() < 0.99f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, childAt.getWidth(), childAt.getHeight(), (int) (childAt.getAlpha() * 255.0f));
                    } else {
                        canvas2 = canvas;
                    }
                    try {
                        childAt.draw(canvas2);
                    } catch (Throwable th) {
                        cg4.g(th, true);
                    }
                    canvas2.restoreToCount(save);
                }
                i++;
                canvas = canvas2;
            }
            canvas.restore();
        }
    }

    public final void e(Canvas canvas, RectF rectF, int i, float f) {
        i(canvas, this.I, rectF.left + bm.M(14.0f), rectF.centerY(), i, f);
        float centerY = rectF.centerY();
        float M = rectF.right - (bm.M(10.0f) + (bm.M(14.0f) + (bm.M(8.0f) + bm.M(1.0f))));
        Paint paint = this.w;
        paint.setColor(i);
        paint.setAlpha((int) (35.7f * f));
        canvas.drawRect(M, centerY - bm.M(9.0f), bm.O(1.0f) + M, centerY + bm.M(9.0f), paint);
        if (this.K1.isEmpty()) {
            this.K1.moveTo(-bm.O(3.8f), bm.O(3.8f));
            this.K1.lineTo(0.0f, 0.0f);
            this.K1.lineTo(bm.O(3.8f), bm.O(3.8f));
        }
        Paint.Style style = Paint.Style.STROKE;
        Paint paint2 = this.L1;
        paint2.setStyle(style);
        paint2.setStrokeWidth(bm.O(1.75f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        paint2.setColor(i);
        float f2 = f * 255.0f;
        int i2 = (int) f2;
        paint2.setAlpha(i2);
        float M2 = M + bm.M(1.0f) + bm.M(8.0f) + bm.M(7.0f);
        if (this.C1) {
            float M3 = bm.M(6.5f);
            Paint paint3 = this.Q1;
            paint3.setStyle(style);
            paint3.setStrokeWidth(bm.O(1.75f));
            paint3.setStrokeCap(cap);
            paint3.setColor(i);
            paint3.setAlpha((int) (f2 * 0.9f));
            RectF rectF2 = bm.P;
            rectF2.set(M2 - M3, centerY - M3, M2 + M3, centerY + M3);
            canvas.drawArc(rectF2, ((SystemClock.uptimeMillis() % 900) / 900.0f) * 360.0f, 270.0f, false, paint3);
            return;
        }
        if (this.K == null) {
            canvas.save();
            canvas.translate(M2, (centerY - bm.O(1.9f)) - bm.O(0.4f));
            canvas.drawPath(this.K1, paint2);
            canvas.restore();
            return;
        }
        int M4 = bm.M(20.0f);
        Drawable drawable = this.K;
        float f3 = M4 / 2.0f;
        drawable.setBounds((int) (M2 - f3), (int) (centerY - f3), (int) (M2 + f3), (int) (centerY + f3));
        this.K.setAlpha(i2);
        this.K.draw(canvas);
    }

    public final void f(Canvas canvas, float f, float f2, float f3, float f4, boolean z, float f5) {
        Matrix matrix = this.F;
        matrix.reset();
        if (z) {
            matrix.setScale(1.0f, -(f4 - f2));
            matrix.postTranslate(0.0f, f4);
        } else {
            matrix.setScale(1.0f, f4 - f2);
            matrix.postTranslate(0.0f, f2);
        }
        this.E.setLocalMatrix(matrix);
        Paint paint = this.y;
        paint.setAlpha((int) (f5 * 255.0f));
        canvas.drawRect(f, f2, f3, f4, paint);
    }

    public final void g(float f, float f2, float f3, Canvas canvas, RectF rectF) {
        canvas.save();
        float height = rectF.height() / 2.0f;
        boolean z = this.j0;
        RectF rectF2 = this.h1;
        Paint paint = this.N1;
        Paint paint2 = this.n;
        if (z) {
            paint2.clearShadowLayer();
            if (this.g0 != null && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated()) {
                if (this.U1 == null) {
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(1.7f);
                    colorMatrix.postConcat(new ColorMatrix(new float[]{0.95f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.95f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.95f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
                    Paint paint3 = new Paint();
                    this.U1 = paint3;
                    paint3.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                }
                this.U1.setAlpha((int) (255.0f * f2));
                canvas.save();
                this.O1.rewind();
                this.O1.addRoundRect(rectF, height, height, Path.Direction.CW);
                canvas.clipPath(this.O1);
                float f4 = 1.0f / f3;
                canvas.scale(f4, f4, rectF.centerX(), rectF.centerY());
                float f5 = 1.0f / this.W1;
                canvas.scale(f5, f5, rectF2.left, rectF2.centerY());
                canvas.translate(0.0f, -this.m1);
                int saveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), this.U1);
                canvas.scale(4.0f, 4.0f);
                canvas.drawRenderNode(ao0.f(this.g0));
                canvas.restoreToCount(saveLayer);
                canvas.restore();
            }
            paint2.setColor(eyb.p1(f2 * 0.55f, -14276047));
            canvas.drawRoundRect(rectF, height, height, paint2);
            paint.setShader(null);
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            paint.setStrokeWidth(bm.O(0.66f));
            paint.setColor(eyb.p1(0.12f * f2, -1));
            RectF rectF3 = bm.P;
            rectF3.set(rectF);
            rectF3.inset(bm.O(0.33f), bm.O(0.33f));
            canvas.drawRoundRect(rectF3, height, height, paint);
            Paint paint4 = this.P1;
            paint4.setStyle(style);
            paint4.setStrokeWidth(bm.O(1.0f));
            int p1 = eyb.p1(0.19f * f2, -16777216);
            int i = 16777215 & p1;
            paint4.setShader(new LinearGradient(rectF.left, 0.0f, rectF.right, 0.0f, new int[]{p1, i, i, p1}, new float[]{0.0f, Math.min(0.45f, (height / rectF.width()) * 1.1f), Math.max(0.55f, 1.0f - ((height / rectF.width()) * 1.1f)), 1.0f}, Shader.TileMode.CLAMP));
            rectF3.set(rectF);
            rectF3.inset(-bm.O(0.5f), -bm.O(0.5f));
            canvas.drawRoundRect(rectF3, bm.O(0.5f) + height, bm.O(0.5f) + height, paint4);
        } else {
            paint2.clearShadowLayer();
            if (this.g0 != null && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated()) {
                if (this.V1 == null) {
                    ColorMatrix colorMatrix2 = new ColorMatrix();
                    colorMatrix2.setSaturation(1.3f);
                    colorMatrix2.postConcat(new ColorMatrix(new float[]{1.04f, 0.0f, 0.0f, 0.0f, 14.0f, 0.0f, 1.04f, 0.0f, 0.0f, 14.0f, 0.0f, 0.0f, 1.04f, 0.0f, 14.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
                    Paint paint5 = new Paint();
                    this.V1 = paint5;
                    paint5.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
                }
                this.V1.setAlpha((int) (255.0f * f2));
                canvas.save();
                this.O1.rewind();
                this.O1.addRoundRect(rectF, height, height, Path.Direction.CW);
                canvas.clipPath(this.O1);
                float f6 = 1.0f / f3;
                canvas.scale(f6, f6, rectF.centerX(), rectF.centerY());
                float f7 = 1.0f / this.W1;
                canvas.scale(f7, f7, rectF2.left, rectF2.centerY());
                canvas.translate(0.0f, -this.m1);
                int saveLayer2 = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), this.V1);
                canvas.scale(4.0f, 4.0f);
                canvas.drawRenderNode(ao0.f(this.g0));
                canvas.restoreToCount(saveLayer2);
                canvas.restore();
            }
            paint2.setColor(eyb.p1(0.62f * f2, -1));
            canvas.drawRoundRect(rectF, height, height, paint2);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(bm.O(1.0f));
            paint.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, new int[]{eyb.p1(0.95f * f2, -1), eyb.p1(0.25f * f2, -1), eyb.p1(f2 * 0.55f, -1)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
            RectF rectF4 = bm.P;
            rectF4.set(rectF);
            rectF4.inset(bm.O(0.5f), bm.O(0.5f));
            canvas.drawRoundRect(rectF4, height, height, paint);
            paint.setShader(null);
            paint.setStrokeWidth(bm.O(0.66f));
            paint.setColor(eyb.p1(0.07f * f2, -16777216));
            rectF4.set(rectF);
            rectF4.inset(-bm.O(0.33f), -bm.O(0.33f));
            canvas.drawRoundRect(rectF4, bm.O(0.33f) + height, bm.O(0.33f) + height, paint);
        }
        if (f > 0.01f) {
            int i2 = this.j0 ? -1 : -16777216;
            Paint paint6 = this.w;
            paint6.setColor(i2);
            paint6.setAlpha((int) (20.4f * f * f2));
            canvas.drawRoundRect(rectF, height, height, paint6);
        }
        canvas.restore();
    }

    public final void h(float f, float f2, float f3, int i, Canvas canvas, boolean z) {
        float[] fArr;
        char c;
        float b;
        float f4;
        float f5;
        float f6;
        int i2 = 0;
        while (true) {
            fArr = this.p1;
            float f7 = 1.0f;
            if (i2 >= fArr.length) {
                break;
            }
            float f8 = fArr[i2];
            if (this.o1 == i2) {
                f6 = 40.0f;
            } else {
                f7 = 0.0f;
                f6 = 70.0f;
            }
            fArr[i2] = k(f8, f3, f7, f6);
            i2++;
        }
        this.r1 = k(this.r1, f3, (this.K == null || this.C1) ? 0.0f : 1.0f, 90.0f);
        String str = this.I;
        TextPaint textPaint = this.e;
        float measureText = textPaint.measureText(str);
        float measureText2 = textPaint.measureText(this.J);
        float c3 = c(i) - bm.M(2.0f);
        float M = bm.M(10.0f) + bm.M(14.0f) + bm.M(8.0f) + bm.M(1.0f) + (this.K != null ? bm.M(4.0f) : 0);
        float M2 = bm.M(14.0f) + measureText + bm.M(12.0f);
        float f9 = this.R1;
        if (f9 > 0.0f) {
            M2 = k(f9, f3, M2, 110.0f);
        }
        this.R1 = M2;
        float f10 = f + f2;
        RectF rectF = this.k1;
        rectF.set(c3, f, M2 + c3, f10);
        float f11 = rectF.right;
        RectF rectF2 = this.l1;
        rectF2.set(f11, f, M + f11, f10);
        float f12 = rectF.left;
        float f13 = rectF2.right;
        RectF rectF3 = this.i1;
        rectF3.set(f12, f, f13, f10);
        float f14 = this.r1 * f2;
        float M3 = rectF3.right + bm.M(8.0f);
        float M4 = rectF3.right + bm.M(8.0f) + f2;
        RectF rectF4 = this.q1;
        rectF4.set(M3, f, M4, f10);
        float M5 = ((f14 + bm.M(8.0f)) * this.r1) + rectF3.right + bm.M(8.0f);
        RectF rectF5 = this.j1;
        rectF5.set(M5, f, measureText2 + M5 + bm.M(32.0f), f10);
        float f15 = rectF3.left;
        float f16 = rectF5.right;
        RectF rectF6 = this.h1;
        rectF6.set(f15, f, f16, f10);
        if (this.C0 > 0.001f) {
            if (z && this.V0 == 0) {
                this.V0 = SystemClock.uptimeMillis();
            }
            if (this.V0 == 0) {
                c = 0;
                b = 0.0f;
            } else {
                c = 0;
                b = b((SystemClock.uptimeMillis() - this.V0) / 460.0f);
            }
            float interpolation = !this.s0 ? this.W0 : d2.getInterpolation(b);
            this.W0 = interpolation;
            if (interpolation <= 0.001f) {
                return;
            }
            boolean z2 = this.s0;
            float f17 = this.C0;
            if (z2) {
                f17 = b(f17 * 1.6f);
            }
            float b3 = f17 * b(this.W0 * 1.8f);
            float U1 = bm.U1(0.6f, 1.0f, this.e1) * b3;
            canvas.save();
            canvas.translate(0.0f, this.m1);
            float U12 = bm.U1(0.6f, 1.0f, this.W0) * this.n1;
            canvas.scale(U12, U12, rectF6.left, rectF6.centerY());
            this.W1 = U12;
            int i3 = this.j0 ? -1 : this.k0;
            float max = Math.max(fArr[c], fArr[2]);
            if (this.S1) {
                float b4 = b(1.0f - (this.T1 / 0.35f));
                if (b4 > 0.01f) {
                    e(canvas, rectF3, i3, b4 * U1);
                }
                f4 = 2.0f;
                f5 = b3;
            } else {
                canvas.save();
                float f18 = 1.0f - (max * 0.05f);
                f4 = 2.0f;
                canvas.scale(f18, f18, rectF3.centerX(), rectF3.centerY());
                g(max, b3, f18, canvas, rectF3);
                f5 = b3;
                e(canvas, rectF3, i3, U1);
                canvas.restore();
            }
            if (this.r1 > 0.01f) {
                canvas.save();
                float U13 = bm.U1(0.6f, 1.0f, this.r1) * (1.0f - (fArr[3] * 0.05f));
                canvas.scale(U13, U13, rectF4.centerX(), rectF4.centerY());
                g(fArr[3], this.r1 * f5, U13, canvas, rectF4);
                Drawable drawable = this.s1;
                if (drawable == null) {
                    drawable = getContext().getResources().getDrawable(R.drawable.chats_undo).mutate();
                    this.s1 = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
                this.s1.setAlpha((int) (255.0f * U1 * this.r1));
                float M6 = bm.M(22.0f) / f4;
                this.s1.setBounds((int) (rectF4.centerX() - M6), (int) (rectF4.centerY() - M6), (int) (rectF4.centerX() + M6), (int) (rectF4.centerY() + M6));
                this.s1.draw(canvas);
                canvas.restore();
            }
            canvas.save();
            float f19 = 1.0f - (fArr[1] * 0.05f);
            canvas.scale(f19, f19, rectF5.centerX(), rectF5.centerY());
            g(fArr[1], f5 * 1.0f, f19, canvas, rectF5);
            i(canvas, this.J, rectF5.left + bm.M(16.0f), rectF5.centerY(), i3, U1 * 1.0f);
            canvas.restore();
            canvas.restore();
        }
    }

    public final void i(Canvas canvas, String str, float f, float f2, int i, float f3) {
        TextPaint textPaint = this.e;
        textPaint.setColor(i);
        textPaint.setAlpha((int) (f3 * 255.0f));
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        canvas.drawText(str, f, zu2.A(fontMetrics.ascent, fontMetrics.descent, 2.0f, f2), textPaint);
    }

    public final void j(Canvas canvas, RectF rectF, int i, float f) {
        if (this.W == null) {
            this.W = getContext().getResources().getDrawable(R.drawable.msg_language).mutate();
            this.a0 = getContext().getResources().getDrawable(R.drawable.msg_settings).mutate();
        }
        float centerY = rectF.centerY();
        Drawable drawable = this.W;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(i, mode));
        int i2 = (int) (255.0f * f);
        this.W.setAlpha(i2);
        int M = (int) (rectF.left + bm.M(10.0f));
        int M2 = (int) (centerY - bm.M(10.0f));
        this.W.setBounds(M, M2, bm.M(20.0f) + M, bm.M(20.0f) + M2);
        this.W.draw(canvas);
        float M3 = (((rectF.right - bm.M(9.0f)) - bm.M(20.0f)) - bm.M(8.0f)) - bm.M(1.0f);
        canvas.save();
        canvas.clipRect(rectF.left, rectF.top, M3 - bm.M(4.0f), rectF.bottom);
        String str = this.Q;
        if (str == null) {
            str = this.P;
        }
        i(canvas, str, rectF.left + bm.M(10.0f) + bm.M(20.0f) + bm.M(6.0f), centerY, i, bm.U1(0.5f, 1.0f, this.R) * f);
        canvas.restore();
        Paint paint = this.w;
        paint.setColor(i);
        paint.setAlpha((int) (35.7f * f));
        canvas.drawRect(M3, centerY - bm.M(9.0f), bm.O(1.0f) + M3, centerY + bm.M(9.0f), paint);
        this.a0.setColorFilter(new PorterDuffColorFilter(i, mode));
        this.a0.setAlpha(i2);
        int M4 = (int) ((rectF.right - bm.M(9.0f)) - bm.M(10.0f));
        int i3 = (int) centerY;
        this.a0.setBounds(M4 - bm.M(10.0f), i3 - bm.M(10.0f), bm.M(10.0f) + M4, bm.M(10.0f) + i3);
        this.a0.draw(canvas);
    }

    public final void l(RectF rectF) {
        float f = this.W1;
        RectF rectF2 = this.h1;
        float centerY = rectF2.centerY();
        float f2 = rectF2.left;
        RectF rectF3 = this.i1;
        float z = jo4.z(rectF3.left, f2, f, f2);
        float z2 = jo4.z(rectF3.top, centerY, f, centerY);
        float f3 = this.m1;
        rectF.set(z, z2 + f3, jo4.z(rectF3.right, f2, f, f2), ((rectF3.bottom - centerY) * f) + centerY + f3);
    }

    public final void m() {
        kyc kycVar;
        if (!this.s0) {
            if (getVisibility() == 0 || (kycVar = this.a.h) == null) {
                return;
            }
            bm.E2(kycVar);
            cg4.b("VoiceLive: overlay removed");
            return;
        }
        this.s0 = false;
        this.t0 = false;
        this.v0 = SystemClock.uptimeMillis();
        this.x0 = this.A0;
        this.y0 = this.B0;
        this.z0 = this.C0;
        this.o1 = -1;
        invalidate();
    }

    public final int n(float f, float f2) {
        float f3 = 0.7f;
        if (this.C0 >= 0.7f && this.W0 >= 0.7f) {
            float M = bm.M(4.0f);
            float f4 = f2 - this.m1;
            int i = 0;
            RectF[] rectFArr = {this.k1, this.j1, this.l1, this.q1};
            while (i < 4) {
                if (i != 3 || this.r1 >= f3) {
                    RectF rectF = rectFArr[i];
                    RectF rectF2 = this.h1;
                    float f5 = rectF2.left;
                    float f6 = rectF.left - f5;
                    float f7 = this.n1;
                    float f8 = (f6 * f7) + f5;
                    float z = jo4.z(rectF.right, f5, f7, f5);
                    float centerY = ((rectF.top - rectF2.centerY()) * this.n1) + rectF2.centerY();
                    float centerY2 = ((rectF.bottom - rectF2.centerY()) * this.n1) + rectF2.centerY();
                    if (f < f8 - (i == 2 ? 0.0f : M)) {
                        continue;
                    } else {
                        if (f <= z + (i != 0 ? M : 0.0f) && f4 >= centerY - M && f4 <= centerY2 + M) {
                            return i;
                        }
                    }
                }
                i++;
                f3 = 0.7f;
            }
        }
        return -1;
    }

    public final int o(float f, float f2) {
        if (this.B0 >= 0.7f) {
            RectF rectF = this.T;
            if (!rectF.isEmpty() && !this.b0) {
                float M = bm.M(4.0f);
                if (f2 >= rectF.top - M && f2 <= rectF.bottom + M && f >= rectF.left - M && f <= rectF.right + M) {
                    return f >= this.V.left - ((float) bm.M(4.0f)) ? 5 : 4;
                }
            }
        }
        return -1;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        s();
        VelocityTracker velocityTracker = this.y1;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.y1 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x050d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x05d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0bee  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0bf4  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0bfb  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0c0e  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0c51  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0c60  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0c6e  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0ccc  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0cd0  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0c54  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0bf6  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x06cb  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0459  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        boolean z;
        int i;
        boolean z2;
        float f4;
        int i2;
        long j;
        boolean z3;
        int i3;
        float f5;
        float f6;
        float f7;
        float min;
        float f8;
        TextPaint textPaint;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float max;
        float f14;
        float textSize;
        float max2;
        float f15;
        float f16;
        int i4;
        int i5;
        float f17;
        float f18;
        float f19;
        float f20;
        float f21;
        float f22;
        float min2;
        float f23;
        float f24;
        String str;
        float f25;
        float f26;
        kyc kycVar;
        ArrayList arrayList;
        float f27;
        int i6;
        int size;
        char c;
        int i7;
        float f28;
        float w;
        float f29;
        float M;
        int i8;
        RectF rectF;
        float f30;
        Shader shader;
        RectF rectF2;
        float f31;
        float f32;
        float f33;
        float f34;
        RecordingCanvas beginRecording;
        float f35;
        float f36;
        Canvas canvas2 = canvas;
        long uptimeMillis = SystemClock.uptimeMillis();
        float max3 = this.w0 == 0 ? 16.0f : Math.max(1L, Math.min(48L, uptimeMillis - r2));
        this.w0 = uptimeMillis;
        e2 = uptimeMillis;
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        boolean z4 = this.s0;
        f73 f73Var = X1;
        if (z4) {
            long j2 = uptimeMillis - this.u0;
            this.A0 = f73Var.getInterpolation(b(j2 / 360.0f));
            float b = b((j2 - 60) / 460.0f);
            f73 f73Var2 = Y1;
            this.B0 = f73Var2.getInterpolation(b);
            f2 = 200.0f;
            f = max3;
            this.C0 = f73Var2.getInterpolation(b((j2 - 120) / 520.0f));
            float M2 = (1.0f - this.B0) * bm.M(14.0f);
            this.m1 = (1.0f - this.C0) * bm.M(18.0f);
            z = j2 < 700;
            f3 = M2;
        } else {
            f = max3;
            f2 = 200.0f;
            long j3 = uptimeMillis - this.v0;
            float interpolation = Z1.getInterpolation(b(j3 / 200.0f));
            this.A0 = (1.0f - f73Var.getInterpolation(b((j3 - 40) / 300.0f))) * this.x0;
            float f37 = 1.0f - interpolation;
            this.B0 = this.y0 * f37;
            this.C0 = this.z0 * f37;
            float f38 = (-bm.M(6.0f)) * interpolation;
            this.m1 = bm.M(6.0f) * interpolation;
            if (j3 >= 340) {
                this.C0 = 0.0f;
                this.B0 = 0.0f;
                this.A0 = 0.0f;
                if (this.t0) {
                    return;
                }
                this.t0 = true;
                bm.f3(new toc(this, (byte) 24));
                return;
            }
            f3 = f38;
            z = true;
        }
        this.n1 = bm.U1(0.92f, 1.0f, this.C0);
        float f39 = this.A0;
        float f40 = 1.0f;
        if (f39 > 0.001f) {
            int width2 = getWidth();
            int height2 = getHeight();
            boolean z5 = this.m0 && canvas2.isHardwareAccelerated() && Build.VERSION.SDK_INT >= 31;
            i = 31;
            if (z5) {
                int width3 = getWidth();
                int height3 = getHeight();
                RenderNode f41 = ao0.f(this.g0);
                if (f41 == null) {
                    f41 = new RenderNode("VoiceLiveBackdrop");
                    this.g0 = f41;
                    this.h0 = -1.0f;
                    this.i0 = 0L;
                }
                int max4 = Math.max(1, (int) Math.ceil(width3 * 0.25f));
                i2 = width;
                int max5 = Math.max(1, (int) Math.ceil(height3 * 0.25f));
                try {
                    if (!z) {
                        long j4 = this.i0;
                        if (j4 != 0 && uptimeMillis - j4 < 100 && f41.getWidth() == max4 && f41.getHeight() == max5) {
                            j = uptimeMillis;
                            f35 = 0.25f;
                            f36 = l4c.f(f39, 0.65f, 0.35f, bm.M(30.0f) * f35);
                            if (Math.abs(f36 - this.h0) > f35) {
                                this.h0 = f36;
                                f41.setRenderEffect(RenderEffect.createBlurEffect(f36, f36, Shader.TileMode.CLAMP));
                            }
                            f41.setAlpha(f39);
                            canvas2.save();
                            canvas2.scale(4.0f, 4.0f);
                            canvas2.drawRenderNode(f41);
                            canvas2.restore();
                        }
                    }
                    beginRecording.scale(0.25f, 0.25f);
                    d(beginRecording);
                    f36 = l4c.f(f39, 0.65f, 0.35f, bm.M(30.0f) * f35);
                    if (Math.abs(f36 - this.h0) > f35) {
                    }
                    f41.setAlpha(f39);
                    canvas2.save();
                    canvas2.scale(4.0f, 4.0f);
                    canvas2.drawRenderNode(f41);
                    canvas2.restore();
                } finally {
                }
                j = uptimeMillis;
                this.i0 = j;
                f41.setPosition(0, 0, max4, max5);
                beginRecording = f41.beginRecording(max4, max5);
                f35 = 0.25f;
            } else {
                i2 = width;
                j = uptimeMillis;
            }
            int i9 = this.j0 ? z5 ? -1978658282 : -300936682 : z5 ? 1811413242 : -285738758;
            Paint paint = this.f;
            paint.setColor(i9);
            paint.setAlpha((int) (Color.alpha(i9) * f39));
            float f42 = width2;
            float f43 = height2;
            z2 = false;
            f4 = 2.0f;
            canvas2.drawRect(0.0f, 0.0f, f42, f43, paint);
            float f44 = f42 / 2.0f;
            float M3 = bm.M(80.0f) + bm.m;
            float max6 = Math.max(width2, bm.M(f2)) * 0.95f;
            int i10 = (((((int) (f39 * 64.0f)) * 31) + width2) * 31) + this.l0 + (this.j0 ? 1 : 0);
            int i11 = this.r;
            Paint paint2 = this.h;
            if (i10 != i11) {
                this.r = i10;
                f34 = M3;
                paint2.setShader(new RadialGradient(f44, f34, max6, eyb.p1((this.j0 ? 0.16f : 0.1f) * f39, this.l0), 0, Shader.TileMode.CLAMP));
            } else {
                f34 = M3;
            }
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, f42, Math.min(f43, f34 + max6), paint2);
        } else {
            i = 31;
            z2 = false;
            f4 = 2.0f;
            i2 = width;
            j = uptimeMillis;
        }
        if (this.f1 < 0) {
            int[] iArr = new int[2];
            getLocationInWindow(iArr);
            this.f1 = iArr[1];
        }
        float c3 = c(i2);
        float M4 = bm.M(36.0f);
        float M5 = bm.M(16.0f);
        float f45 = height;
        hyc hycVar = this.a;
        c cVar = hycVar.b;
        c cVar2 = hycVar.b;
        float f46 = f4;
        ChatActivityEnterView chatActivityEnterView = cVar.a;
        chatActivityEnterView.getLocationInWindow(new int[2]);
        chatActivityEnterView.b2.getLocationInWindow(new int[2]);
        float min3 = Math.min(f45, (r8[1] - r14[1]) - getTop()) - bm.M(18.0f);
        boolean z6 = (this.o0 == null || this.n0.trim().isEmpty()) ? z2 : true;
        float f47 = f;
        this.e1 = k(this.e1, f47, z6 ? 1.0f : 0.0f, 60.0f);
        StaticLayout staticLayout = z6 ? this.o0 : this.p0;
        float height4 = staticLayout != null ? staticLayout.getHeight() : bm.M(30.0f);
        float M6 = bm.M(8.0f) + Math.max(0, bm.m - this.f1);
        float M7 = bm.M(36.0f) + M6 + bm.M(12.0f);
        float f48 = (min3 - M4) - M5;
        StaticLayout staticLayout2 = staticLayout;
        float max7 = Math.max(M7, ((Math.max(0.0f, f48 - M7) * 0.3f) + M7) - bm.M(36.0f));
        ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
        l lVar = chatActivityEnterView2.D2;
        RectF rectF3 = chatActivityEnterView2.G4;
        if (lVar == null || rectF3.isEmpty() || chatActivityEnterView2.D2.getVisibility() != 0) {
            z3 = z6;
            i3 = i2;
            f5 = -1.0f;
        } else {
            z3 = z6;
            i3 = i2;
            chatActivityEnterView2.D2.getLocationInWindow(new int[2]);
            chatActivityEnterView2.b2.getLocationInWindow(new int[2]);
            f5 = (r14[1] - r15[1]) + rectF3.centerY();
        }
        float top = f5 - getTop();
        if (!this.P0 || top <= 0.0f) {
            ChatActivityEnterView chatActivityEnterView3 = cVar2.a;
            chatActivityEnterView3.getLocationInWindow(new int[2]);
            chatActivityEnterView3.b2.getLocationInWindow(new int[2]);
            top = Math.min(f45, (r7[1] - r14[1]) - getTop()) - bm.M(42.0f);
        }
        float f49 = top - (M4 / f46);
        if (!this.S0 || this.P0) {
            f6 = 0.0f;
        } else {
            float f50 = this.T0;
            f6 = 0.0f;
            if (f50 > 0.0f) {
                f7 = f50;
                this.T0 = f7;
                min = Math.min(f48, f7 - M5);
                f8 = this.Q0;
                textPaint = this.c;
                if (f8 <= f6 && this.q0 > 0) {
                    StaticLayout a = a("A\nA", textPaint);
                    StaticLayout a3 = a("A", textPaint);
                    this.Q0 = a.getLineTop(1) - a.getLineTop(0);
                    this.R0 = a3.getHeight();
                }
                f9 = this.Q0;
                if (f9 <= 0.0f) {
                    f9 = textPaint.getFontMetrics(null) + bm.M(4.0f);
                }
                f10 = this.R0;
                if (f10 <= 0.0f) {
                    f10 = textPaint.getFontMetrics(null);
                }
                if (f9 > 0.0f) {
                    float f51 = min - f10;
                    if (f51 > max7) {
                        f11 = height4;
                        f12 = f51 - (((int) Math.floor((f51 - max7) / f9)) * f9);
                        float max8 = this.O0 ? Math.max(M7, min - f11) : Math.max(M7, Math.min(f12, min - f11));
                        f13 = this.J0;
                        if (f13 >= 0.0f) {
                            max8 = Math.min(f13, max8);
                        }
                        this.J0 = max8;
                        if (!this.D0 && !this.N0) {
                            f33 = this.K0;
                            if (f33 >= 0.0f) {
                                max8 = k(f33, f47, max8, 160.0f);
                            }
                        }
                        float f52 = max8;
                        this.K0 = f52;
                        float f53 = f11;
                        max = Math.max(this.H0, Math.min(f53, Math.max(bm.M(64.0f), min - this.J0)));
                        this.H0 = max;
                        if (!this.D0 || this.N0) {
                            this.E0 = max;
                            f14 = max;
                        } else {
                            f14 = k(this.E0, f47, max, 140.0f);
                            this.E0 = f14;
                        }
                        float max9 = Math.max(0.0f, f53 - f14);
                        textSize = textPaint.getTextSize() * 1.35f;
                        max2 = Math.max(0.0f, f53 - max);
                        boolean z7 = j - this.U0 < 900;
                        if (this.X0 && z7) {
                            max2 = qs9.y(max2, textSize, this.I0, max2);
                        }
                        this.I0 = max2;
                        float max10 = Math.max(max9, max2);
                        if (this.X0) {
                            this.F0 = (this.D0 || this.N0) ? this.I0 : k(this.F0, f47, this.I0, 160.0f);
                        } else if (!this.x1) {
                            if (Math.abs(this.G0) > 0.01f) {
                                float f54 = this.F0;
                                float f55 = this.G0;
                                this.F0 = (f55 * f47) + f54;
                                f15 = max9;
                                float exp = f55 * ((float) Math.exp((-f47) / 325.0f));
                                this.G0 = exp;
                                if (Math.abs(exp) <= 0.01f) {
                                    f16 = 0.0f;
                                    this.G0 = 0.0f;
                                    if (this.F0 >= f15 - bm.M(6.0f) && this.G0 >= f16) {
                                        this.X0 = true;
                                        this.G0 = f16;
                                    }
                                    this.F0 = Math.max(f16, Math.min(max10, this.F0));
                                    float M8 = f52 - bm.M(8.0f);
                                    i4 = i3;
                                    float c4 = (i4 - (c(i4) * f46)) + c3 + bm.M(12.0f);
                                    float M9 = this.E0 + f52 + bm.M(8.0f);
                                    RectF rectF4 = this.g1;
                                    rectF4.set(c3 - bm.M(12.0f), M8, c4, M9);
                                    if (this.B0 > 0.001f || staticLayout2 == null) {
                                        i5 = i4;
                                        f17 = c3;
                                        f18 = f7;
                                        f19 = M6;
                                        f20 = 0.0f;
                                        f21 = 90.0f;
                                    } else {
                                        StaticLayout staticLayout3 = this.G1;
                                        float f56 = f15;
                                        ArrayList arrayList2 = this.H1;
                                        i5 = i4;
                                        if (staticLayout3 == null && arrayList2.isEmpty()) {
                                            f18 = f7;
                                            f19 = M6;
                                            c = 2;
                                            f21 = 90.0f;
                                            f27 = 140.0f;
                                            i6 = 3;
                                        } else {
                                            canvas2.save();
                                            canvas2.translate(c3, this.L0);
                                            if (this.G1 != null) {
                                                float b3 = b((j - this.F1) / 520.0f);
                                                if (b3 >= 1.0f) {
                                                    this.G1 = null;
                                                } else {
                                                    float M10 = bm.M(60.0f);
                                                    i6 = 3;
                                                    float j5 = ds1.j(M10, f46, this.q0, b3, -M10);
                                                    arrayList = arrayList2;
                                                    f19 = M6;
                                                    f21 = 90.0f;
                                                    f27 = 140.0f;
                                                    int saveLayer = canvas2.saveLayer(-bm.M(10.0f), -bm.M(10.0f), bm.M(30.0f) + this.q0, bm.M(10.0f) + this.G1.getHeight(), null);
                                                    this.G1.draw(canvas2);
                                                    PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
                                                    Paint paint3 = this.J1;
                                                    paint3.setXfermode(porterDuffXfermode);
                                                    paint3.setShader(new LinearGradient(j5 - M10, 0.0f, j5 + M10, 0.0f, -16777216, 0, Shader.TileMode.CLAMP));
                                                    canvas2.drawRect(-bm.M(10.0f), -bm.M(10.0f), bm.M(30.0f) + this.q0, bm.M(10.0f) + this.G1.getHeight(), paint3);
                                                    canvas2.restoreToCount(saveLayer);
                                                    size = arrayList.size() - 1;
                                                    while (size >= 0) {
                                                        ArrayList arrayList3 = arrayList;
                                                        float[] fArr = (float[]) arrayList3.get(size);
                                                        float f57 = j - fArr[4];
                                                        if (f57 >= 0.0f) {
                                                            float f58 = fArr[5];
                                                            if (f57 > f58) {
                                                                arrayList3.remove(size);
                                                            } else {
                                                                float f59 = f57 / f58;
                                                                if (f59 < 0.15f) {
                                                                    w = f59 / 0.15f;
                                                                    i7 = size;
                                                                    f28 = f7;
                                                                } else {
                                                                    i7 = size;
                                                                    f28 = f7;
                                                                    w = jo4.w(f59, 0.15f, 0.85f, f40);
                                                                }
                                                                int i12 = (int) fArr[6];
                                                                Paint paint4 = this.I1;
                                                                paint4.setColor(i12);
                                                                paint4.setAlpha((int) (b(w) * 255.0f));
                                                                arrayList = arrayList3;
                                                                canvas2.drawCircle((fArr[2] * f57) + fArr[0], (fArr[i6] * f57) + fArr[1], l4c.z(f59, 0.4f, 1.0f, fArr[7]), paint4);
                                                                size = i7 - 1;
                                                                f7 = f28;
                                                                f40 = 1.0f;
                                                            }
                                                        }
                                                        i7 = size;
                                                        arrayList = arrayList3;
                                                        f28 = f7;
                                                        size = i7 - 1;
                                                        f7 = f28;
                                                        f40 = 1.0f;
                                                    }
                                                    f18 = f7;
                                                    c = 2;
                                                    canvas2.restore();
                                                }
                                            }
                                            arrayList = arrayList2;
                                            f19 = M6;
                                            f21 = 90.0f;
                                            f27 = 140.0f;
                                            i6 = 3;
                                            size = arrayList.size() - 1;
                                            while (size >= 0) {
                                            }
                                            f18 = f7;
                                            c = 2;
                                            canvas2.restore();
                                        }
                                        if (this.F0 > 0.5f) {
                                            M = -getTop();
                                            f29 = 4.0f;
                                        } else {
                                            f29 = 4.0f;
                                            M = f52 - bm.M(4.0f);
                                        }
                                        float f60 = M;
                                        int saveLayerAlpha = canvas2.saveLayerAlpha(rectF4.left, Math.min(rectF4.top, f60) + f3, rectF4.right, rectF4.bottom + f3, (int) (this.B0 * 255.0f));
                                        canvas2.translate(0.0f, f3);
                                        canvas2.save();
                                        canvas2.clipRect(rectF4.left, f60, rectF4.right, Math.max(this.E0, this.H0) + f52 + bm.M(6.0f));
                                        canvas2.translate(c3, f52 - this.F0);
                                        float f61 = this.e1;
                                        if (f61 >= 0.999f || this.p0 == null) {
                                            i8 = saveLayerAlpha;
                                            rectF = rectF4;
                                            f30 = f60;
                                            f17 = c3;
                                            shader = null;
                                            f20 = 0.0f;
                                        } else {
                                            float f62 = (1.0f - f61) * (this.j0 ? 0.9f : 0.85f);
                                            oy oyVar = this.O;
                                            TextPaint textPaint2 = this.d;
                                            if (oyVar == null) {
                                                oy oyVar2 = new oy(this, textPaint2.getTextSize());
                                                this.O = oyVar2;
                                                String str2 = this.N;
                                                if (str2 == null) {
                                                    str2 = this.L;
                                                }
                                                oyVar2.i(str2, false);
                                            }
                                            oy oyVar3 = this.O;
                                            ((gn) oyVar3.d).d(oyVar3.b);
                                            if (this.g0 == null || Build.VERSION.SDK_INT < i || !canvas2.isHardwareAccelerated()) {
                                                i8 = saveLayerAlpha;
                                                rectF = rectF4;
                                                f30 = f60;
                                                f17 = c3;
                                                f20 = 0.0f;
                                                shader = null;
                                                textPaint2.setShader(null);
                                                this.O.d(canvas, 0.0f, this.q0, this.p0.getHeight() / 2.0f, textPaint2.getTextSize(), (-16777216) | this.k0, null, (int) ((1.0f - this.e1) * (this.j0 ? 0.42f : 0.36f) * 255.0f));
                                                canvas2 = canvas;
                                            } else {
                                                float f63 = -c3;
                                                int saveLayer2 = canvas.saveLayer(f63, (this.F0 - f52) - f3, getWidth() - c3, ((this.F0 - f52) - f3) + getHeight(), null);
                                                textPaint2.setShader(null);
                                                float textSize2 = textPaint2.getTextSize();
                                                int i13 = (int) (f62 * 255.0f);
                                                f17 = c3;
                                                f30 = f60;
                                                char c5 = c;
                                                i8 = saveLayerAlpha;
                                                float f64 = f29;
                                                float f65 = f3;
                                                rectF = rectF4;
                                                f20 = 0.0f;
                                                this.O.d(canvas, 0.0f, this.q0, this.p0.getHeight() / 2.0f, textSize2, -1, null, i13);
                                                if (this.e0 == null || this.d0 != this.j0) {
                                                    this.d0 = this.j0;
                                                    ColorMatrix colorMatrix = new ColorMatrix();
                                                    colorMatrix.setSaturation(2.2f);
                                                    if (this.j0) {
                                                        f32 = 1.45f;
                                                        f31 = 72.0f;
                                                    } else {
                                                        f31 = -4.0f;
                                                        f32 = 0.5f;
                                                    }
                                                    float[] fArr2 = new float[20];
                                                    fArr2[0] = f32;
                                                    fArr2[1] = 0.0f;
                                                    fArr2[c5] = 0.0f;
                                                    fArr2[i6] = 0.0f;
                                                    fArr2[4] = f31;
                                                    fArr2[5] = 0.0f;
                                                    fArr2[6] = f32;
                                                    fArr2[7] = 0.0f;
                                                    fArr2[8] = 0.0f;
                                                    fArr2[9] = f31;
                                                    fArr2[10] = 0.0f;
                                                    fArr2[11] = 0.0f;
                                                    fArr2[12] = f32;
                                                    fArr2[13] = 0.0f;
                                                    fArr2[14] = f31;
                                                    fArr2[15] = 0.0f;
                                                    fArr2[16] = 0.0f;
                                                    fArr2[17] = 0.0f;
                                                    fArr2[18] = 1.0f;
                                                    fArr2[19] = 0.0f;
                                                    colorMatrix.postConcat(new ColorMatrix(fArr2));
                                                    Paint paint5 = new Paint();
                                                    this.e0 = paint5;
                                                    paint5.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                                                    this.e0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                                                }
                                                canvas2 = canvas;
                                                int saveLayer3 = canvas2.saveLayer(f63, (this.F0 - f52) - f65, getWidth() - f17, ((this.F0 - f52) - f65) + getHeight(), this.e0);
                                                canvas2.save();
                                                canvas2.translate(f63, (this.F0 - f52) - f65);
                                                canvas2.scale(f64, f64);
                                                RenderNode f66 = ao0.f(this.g0);
                                                RenderNode f67 = ao0.f(this.f0);
                                                if (f67 == null) {
                                                    f67 = new RenderNode("VoiceLiveListen");
                                                    this.f0 = f67;
                                                    f67.setRenderEffect(RenderEffect.createBlurEffect(bm.M(f21) * 0.25f, bm.M(24.0f) * 0.25f, Shader.TileMode.CLAMP));
                                                }
                                                f67.setPosition(0, 0, f66.getWidth(), f66.getHeight());
                                                try {
                                                    f67.beginRecording(f66.getWidth(), f66.getHeight()).drawRenderNode(f66);
                                                    f67.endRecording();
                                                    canvas2.drawRenderNode(f67);
                                                    canvas2.restore();
                                                    canvas2.restoreToCount(saveLayer3);
                                                    canvas2.restoreToCount(saveLayer2);
                                                    shader = null;
                                                } finally {
                                                }
                                            }
                                        }
                                        if (this.C1) {
                                            float max11 = Math.max(bm.M(f27), this.q0 * 0.45f);
                                            float j6 = ds1.j(max11, 2.0f, this.q0, ((j - this.E1) % 1300) / 1300.0f, -max11);
                                            float[] fArr3 = new float[i6];
                                            // fill-array-data instruction
                                            fArr3[0] = 0.0f;
                                            fArr3[1] = 0.5f;
                                            fArr3[2] = 1.0f;
                                            textPaint.setShader(new LinearGradient(j6, 0.0f, j6 + max11, 0.0f, new int[]{this.k0, eyb.p1(1.0f, a2), this.k0}, fArr3, Shader.TileMode.CLAMP));
                                        }
                                        StaticLayout staticLayout4 = this.o0;
                                        if (staticLayout4 != null) {
                                            staticLayout4.draw(canvas2);
                                        }
                                        if (this.C1) {
                                            textPaint.setShader(shader);
                                        }
                                        if (z3) {
                                            StaticLayout staticLayout5 = this.o0;
                                            int i14 = a2;
                                            float k = k(this.d1, f47, this.c1 ? 1.0f : f20, 80.0f);
                                            this.d1 = k;
                                            if (staticLayout5 != null && k >= 0.01f) {
                                                float lineRight = staticLayout5.getLineRight(staticLayout5.getLineCount() - 1) + bm.M(10.0f);
                                                float lineBaseline = staticLayout5.getLineBaseline(r4) - (textPaint.getTextSize() * 0.34f);
                                                this.Y0 = lineRight;
                                                this.Z0 = lineBaseline;
                                                float f68 = this.b1;
                                                float f69 = this.a1;
                                                this.b1 = k(f68, f47, f69, f69 > f68 ? 60.0f : 220.0f);
                                                float O = bm.O(2.2f);
                                                float O2 = bm.O(2.0f);
                                                float f70 = j / 1000.0f;
                                                Paint paint6 = this.x;
                                                paint6.setColor(i14);
                                                paint6.setAlpha((int) (Color.alpha(i14) * this.d1 * 1.0f));
                                                for (int i15 = 0; i15 < 3; i15++) {
                                                    double d = f70 * 2.0f * 3.141592653589793d;
                                                    double d3 = i15;
                                                    float U1 = bm.U1(0.4f, 1.0f, this.d1) * bm.X1(b((((((((float) Math.sin((1.9d * d3) + (1.6d * d))) * 0.5f) + 0.5f) * 0.55f) + 0.45f) * this.b1) + (((float) Math.sin((d3 * 1.3d) + (0.7d * d))) * 0.1f) + 0.16f), bm.M(2.5f), bm.M(10.5f));
                                                    float u = qs9.u(O, O2, i15, this.Y0);
                                                    RectF rectF5 = bm.P;
                                                    float f71 = this.Z0;
                                                    float f72 = U1 / 2.0f;
                                                    rectF5.set(u, f71 - f72, u + O, f71 + f72);
                                                    float f73 = O / 2.0f;
                                                    canvas2.drawRoundRect(rectF5, f73, f73, paint6);
                                                }
                                            }
                                        }
                                        canvas2.restore();
                                        float f74 = this.F0;
                                        if (f74 > 0.5f) {
                                            rectF2 = rectF;
                                            f(canvas2, rectF2.left, f30, rectF2.right, f52 + bm.M(30.0f), false, Math.min(1.0f, f74 / bm.M(40.0f)));
                                        } else {
                                            rectF2 = rectF;
                                        }
                                        if (!this.X0) {
                                            float f75 = f56 - this.F0;
                                            if (f75 > 0.5f) {
                                                canvas2 = canvas;
                                                f(canvas2, rectF2.left, (f52 + this.E0) - bm.M(28.0f), rectF2.right, bm.M(6.0f) + f52 + this.E0, true, Math.min(1.0f, f75 / bm.M(28.0f)));
                                                canvas2.restoreToCount(i8);
                                            }
                                        }
                                        canvas2 = canvas;
                                        canvas2.restoreToCount(i8);
                                    }
                                    float f76 = f52 + this.E0 + M5;
                                    f22 = f18;
                                    min2 = Math.min(f76, f22);
                                    if (min2 >= f22 - bm.M(1.0f)) {
                                        this.O0 = true;
                                    }
                                    float f77 = this.O0 ? f22 : min2;
                                    boolean z8 = this.G1 == null || j - this.F1 < 600;
                                    f23 = this.M0;
                                    if (f23 >= f20 || this.D0 || !z8) {
                                        f24 = f21;
                                    } else {
                                        f24 = f21;
                                        f77 = k(f23, f47, f77, f24);
                                    }
                                    this.M0 = f77;
                                    this.N0 = false;
                                    h(f77, M4, f47, i5, canvas2, z3);
                                    float M11 = f17 - bm.M(2.0f);
                                    float max12 = Math.max(f19, (f52 - bm.M(12.0f)) - bm.M(36.0f));
                                    this.R = k(this.R, f47, this.Q != null ? 1.0f : f20, f24);
                                    str = this.Q;
                                    if (str == null) {
                                        str = this.P;
                                    }
                                    float measureText = this.e.measureText(str);
                                    f25 = this.S;
                                    if (f25 > f20) {
                                        measureText = k(f25, f47, measureText, 110.0f);
                                    }
                                    this.S = measureText;
                                    float M12 = bm.M(36.0f);
                                    float M13 = bm.M(10.0f) + M11 + bm.M(20.0f) + bm.M(6.0f) + this.S + bm.M(12.0f);
                                    float f78 = M12 + max12;
                                    RectF rectF6 = this.T;
                                    rectF6.set(M11, max12, bm.M(1.0f) + M13 + bm.M(8.0f) + bm.M(20.0f) + bm.M(9.0f), f78);
                                    this.U.set(M11, max12, M13, f78);
                                    this.V.set(M13, max12, rectF6.right, f78);
                                    f26 = this.B0;
                                    if (f26 <= 0.001f) {
                                        kycVar = this;
                                    } else {
                                        int i16 = this.j0 ? -1 : this.k0;
                                        pq3.b(canvas, this.c0, M11, max12 - bm.M(8.0f), i16, this.j0, f26);
                                        Canvas canvas3 = canvas;
                                        float[] fArr4 = this.p1;
                                        float max13 = Math.max(fArr4[4], fArr4[5]);
                                        canvas3.save();
                                        canvas3.translate(f20, (1.0f - this.B0) * (-bm.M(6.0f)));
                                        if (this.b0) {
                                            j(canvas3, rectF6, i16, f26);
                                            kycVar = this;
                                        } else {
                                            float f79 = 1.0f - (0.04f * max13);
                                            canvas3.scale(f79, f79, rectF6.centerX(), rectF6.centerY());
                                            float f80 = this.W1;
                                            float f81 = this.m1;
                                            RectF rectF7 = this.M1;
                                            RectF rectF8 = this.h1;
                                            rectF7.set(rectF8);
                                            this.W1 = 1.0f;
                                            this.m1 = 0.0f;
                                            rectF8.set(rectF6);
                                            kycVar = this;
                                            kycVar.g(max13, f26, f79, canvas3, rectF6);
                                            canvas3 = canvas3;
                                            kycVar.W1 = f80;
                                            kycVar.m1 = f81;
                                            rectF8.set(rectF7);
                                            kycVar.j(canvas3, rectF6, i16, f26);
                                        }
                                        canvas3.restore();
                                    }
                                    kycVar.D0 = false;
                                    kycVar.invalidate();
                                }
                            } else {
                                f15 = max9;
                            }
                            f16 = 0.0f;
                            if (this.F0 >= f15 - bm.M(6.0f)) {
                                this.X0 = true;
                                this.G0 = f16;
                            }
                            this.F0 = Math.max(f16, Math.min(max10, this.F0));
                            float M82 = f52 - bm.M(8.0f);
                            i4 = i3;
                            float c42 = (i4 - (c(i4) * f46)) + c3 + bm.M(12.0f);
                            float M92 = this.E0 + f52 + bm.M(8.0f);
                            RectF rectF42 = this.g1;
                            rectF42.set(c3 - bm.M(12.0f), M82, c42, M92);
                            if (this.B0 > 0.001f) {
                            }
                            i5 = i4;
                            f17 = c3;
                            f18 = f7;
                            f19 = M6;
                            f20 = 0.0f;
                            f21 = 90.0f;
                            float f762 = f52 + this.E0 + M5;
                            f22 = f18;
                            min2 = Math.min(f762, f22);
                            if (min2 >= f22 - bm.M(1.0f)) {
                            }
                            if (this.O0) {
                            }
                            if (this.G1 == null) {
                            }
                            f23 = this.M0;
                            if (f23 >= f20) {
                            }
                            f24 = f21;
                            this.M0 = f77;
                            this.N0 = false;
                            h(f77, M4, f47, i5, canvas2, z3);
                            float M112 = f17 - bm.M(2.0f);
                            float max122 = Math.max(f19, (f52 - bm.M(12.0f)) - bm.M(36.0f));
                            this.R = k(this.R, f47, this.Q != null ? 1.0f : f20, f24);
                            str = this.Q;
                            if (str == null) {
                            }
                            float measureText2 = this.e.measureText(str);
                            f25 = this.S;
                            if (f25 > f20) {
                            }
                            this.S = measureText2;
                            float M122 = bm.M(36.0f);
                            float M132 = bm.M(10.0f) + M112 + bm.M(20.0f) + bm.M(6.0f) + this.S + bm.M(12.0f);
                            float f782 = M122 + max122;
                            RectF rectF62 = this.T;
                            rectF62.set(M112, max122, bm.M(1.0f) + M132 + bm.M(8.0f) + bm.M(20.0f) + bm.M(9.0f), f782);
                            this.U.set(M112, max122, M132, f782);
                            this.V.set(M132, max122, rectF62.right, f782);
                            f26 = this.B0;
                            if (f26 <= 0.001f) {
                            }
                            kycVar.D0 = false;
                            kycVar.invalidate();
                        }
                        f15 = max9;
                        f16 = 0.0f;
                        this.F0 = Math.max(f16, Math.min(max10, this.F0));
                        float M822 = f52 - bm.M(8.0f);
                        i4 = i3;
                        float c422 = (i4 - (c(i4) * f46)) + c3 + bm.M(12.0f);
                        float M922 = this.E0 + f52 + bm.M(8.0f);
                        RectF rectF422 = this.g1;
                        rectF422.set(c3 - bm.M(12.0f), M822, c422, M922);
                        if (this.B0 > 0.001f) {
                        }
                        i5 = i4;
                        f17 = c3;
                        f18 = f7;
                        f19 = M6;
                        f20 = 0.0f;
                        f21 = 90.0f;
                        float f7622 = f52 + this.E0 + M5;
                        f22 = f18;
                        min2 = Math.min(f7622, f22);
                        if (min2 >= f22 - bm.M(1.0f)) {
                        }
                        if (this.O0) {
                        }
                        if (this.G1 == null) {
                        }
                        f23 = this.M0;
                        if (f23 >= f20) {
                        }
                        f24 = f21;
                        this.M0 = f77;
                        this.N0 = false;
                        h(f77, M4, f47, i5, canvas2, z3);
                        float M1122 = f17 - bm.M(2.0f);
                        float max1222 = Math.max(f19, (f52 - bm.M(12.0f)) - bm.M(36.0f));
                        this.R = k(this.R, f47, this.Q != null ? 1.0f : f20, f24);
                        str = this.Q;
                        if (str == null) {
                        }
                        float measureText22 = this.e.measureText(str);
                        f25 = this.S;
                        if (f25 > f20) {
                        }
                        this.S = measureText22;
                        float M1222 = bm.M(36.0f);
                        float M1322 = bm.M(10.0f) + M1122 + bm.M(20.0f) + bm.M(6.0f) + this.S + bm.M(12.0f);
                        float f7822 = M1222 + max1222;
                        RectF rectF622 = this.T;
                        rectF622.set(M1122, max1222, bm.M(1.0f) + M1322 + bm.M(8.0f) + bm.M(20.0f) + bm.M(9.0f), f7822);
                        this.U.set(M1122, max1222, M1322, f7822);
                        this.V.set(M1322, max1222, rectF622.right, f7822);
                        f26 = this.B0;
                        if (f26 <= 0.001f) {
                        }
                        kycVar.D0 = false;
                        kycVar.invalidate();
                    }
                }
                f11 = height4;
                f12 = max7;
                if (this.O0) {
                }
                f13 = this.J0;
                if (f13 >= 0.0f) {
                }
                this.J0 = max8;
                if (!this.D0) {
                    f33 = this.K0;
                    if (f33 >= 0.0f) {
                    }
                }
                float f522 = max8;
                this.K0 = f522;
                float f532 = f11;
                max = Math.max(this.H0, Math.min(f532, Math.max(bm.M(64.0f), min - this.J0)));
                this.H0 = max;
                if (this.D0) {
                }
                this.E0 = max;
                f14 = max;
                float max92 = Math.max(0.0f, f532 - f14);
                textSize = textPaint.getTextSize() * 1.35f;
                max2 = Math.max(0.0f, f532 - max);
                if (j - this.U0 < 900) {
                }
                if (this.X0) {
                    max2 = qs9.y(max2, textSize, this.I0, max2);
                }
                this.I0 = max2;
                float max102 = Math.max(max92, max2);
                if (this.X0) {
                }
                f15 = max92;
                f16 = 0.0f;
                this.F0 = Math.max(f16, Math.min(max102, this.F0));
                float M8222 = f522 - bm.M(8.0f);
                i4 = i3;
                float c4222 = (i4 - (c(i4) * f46)) + c3 + bm.M(12.0f);
                float M9222 = this.E0 + f522 + bm.M(8.0f);
                RectF rectF4222 = this.g1;
                rectF4222.set(c3 - bm.M(12.0f), M8222, c4222, M9222);
                if (this.B0 > 0.001f) {
                }
                i5 = i4;
                f17 = c3;
                f18 = f7;
                f19 = M6;
                f20 = 0.0f;
                f21 = 90.0f;
                float f76222 = f522 + this.E0 + M5;
                f22 = f18;
                min2 = Math.min(f76222, f22);
                if (min2 >= f22 - bm.M(1.0f)) {
                }
                if (this.O0) {
                }
                if (this.G1 == null) {
                }
                f23 = this.M0;
                if (f23 >= f20) {
                }
                f24 = f21;
                this.M0 = f77;
                this.N0 = false;
                h(f77, M4, f47, i5, canvas2, z3);
                float M11222 = f17 - bm.M(2.0f);
                float max12222 = Math.max(f19, (f522 - bm.M(12.0f)) - bm.M(36.0f));
                this.R = k(this.R, f47, this.Q != null ? 1.0f : f20, f24);
                str = this.Q;
                if (str == null) {
                }
                float measureText222 = this.e.measureText(str);
                f25 = this.S;
                if (f25 > f20) {
                }
                this.S = measureText222;
                float M12222 = bm.M(36.0f);
                float M13222 = bm.M(10.0f) + M11222 + bm.M(20.0f) + bm.M(6.0f) + this.S + bm.M(12.0f);
                float f78222 = M12222 + max12222;
                RectF rectF6222 = this.T;
                rectF6222.set(M11222, max12222, bm.M(1.0f) + M13222 + bm.M(8.0f) + bm.M(20.0f) + bm.M(9.0f), f78222);
                this.U.set(M11222, max12222, M13222, f78222);
                this.V.set(M13222, max12222, rectF6222.right, f78222);
                f26 = this.B0;
                if (f26 <= 0.001f) {
                }
                kycVar.D0 = false;
                kycVar.invalidate();
            }
        }
        f7 = f49;
        this.T0 = f7;
        min = Math.min(f48, f7 - M5);
        f8 = this.Q0;
        textPaint = this.c;
        if (f8 <= f6) {
            StaticLayout a4 = a("A\nA", textPaint);
            StaticLayout a32 = a("A", textPaint);
            this.Q0 = a4.getLineTop(1) - a4.getLineTop(0);
            this.R0 = a32.getHeight();
        }
        f9 = this.Q0;
        if (f9 <= 0.0f) {
        }
        f10 = this.R0;
        if (f10 <= 0.0f) {
        }
        if (f9 > 0.0f) {
        }
        f11 = height4;
        f12 = max7;
        if (this.O0) {
        }
        f13 = this.J0;
        if (f13 >= 0.0f) {
        }
        this.J0 = max8;
        if (!this.D0) {
        }
        float f5222 = max8;
        this.K0 = f5222;
        float f5322 = f11;
        max = Math.max(this.H0, Math.min(f5322, Math.max(bm.M(64.0f), min - this.J0)));
        this.H0 = max;
        if (this.D0) {
        }
        this.E0 = max;
        f14 = max;
        float max922 = Math.max(0.0f, f5322 - f14);
        textSize = textPaint.getTextSize() * 1.35f;
        max2 = Math.max(0.0f, f5322 - max);
        if (j - this.U0 < 900) {
        }
        if (this.X0) {
        }
        this.I0 = max2;
        float max1022 = Math.max(max922, max2);
        if (this.X0) {
        }
        f15 = max922;
        f16 = 0.0f;
        this.F0 = Math.max(f16, Math.min(max1022, this.F0));
        float M82222 = f5222 - bm.M(8.0f);
        i4 = i3;
        float c42222 = (i4 - (c(i4) * f46)) + c3 + bm.M(12.0f);
        float M92222 = this.E0 + f5222 + bm.M(8.0f);
        RectF rectF42222 = this.g1;
        rectF42222.set(c3 - bm.M(12.0f), M82222, c42222, M92222);
        if (this.B0 > 0.001f) {
        }
        i5 = i4;
        f17 = c3;
        f18 = f7;
        f19 = M6;
        f20 = 0.0f;
        f21 = 90.0f;
        float f762222 = f5222 + this.E0 + M5;
        f22 = f18;
        min2 = Math.min(f762222, f22);
        if (min2 >= f22 - bm.M(1.0f)) {
        }
        if (this.O0) {
        }
        if (this.G1 == null) {
        }
        f23 = this.M0;
        if (f23 >= f20) {
        }
        f24 = f21;
        this.M0 = f77;
        this.N0 = false;
        h(f77, M4, f47, i5, canvas2, z3);
        float M112222 = f17 - bm.M(2.0f);
        float max122222 = Math.max(f19, (f5222 - bm.M(12.0f)) - bm.M(36.0f));
        this.R = k(this.R, f47, this.Q != null ? 1.0f : f20, f24);
        str = this.Q;
        if (str == null) {
        }
        float measureText2222 = this.e.measureText(str);
        f25 = this.S;
        if (f25 > f20) {
        }
        this.S = measureText2222;
        float M122222 = bm.M(36.0f);
        float M132222 = bm.M(10.0f) + M112222 + bm.M(20.0f) + bm.M(6.0f) + this.S + bm.M(12.0f);
        float f782222 = M122222 + max122222;
        RectF rectF62222 = this.T;
        rectF62222.set(M112222, max122222, bm.M(1.0f) + M132222 + bm.M(8.0f) + bm.M(20.0f) + bm.M(9.0f), f782222);
        this.U.set(M112222, max122222, M132222, f782222);
        this.V.set(M132222, max122222, rectF62222.right, f782222);
        f26 = this.B0;
        if (f26 <= 0.001f) {
        }
        kycVar.D0 = false;
        kycVar.invalidate();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int c = (int) ((i - (c(i) * 2.0f)) - bm.M(28.0f));
        if (c != this.q0 && c > 0) {
            this.q0 = c;
            this.R0 = 0.0f;
            this.Q0 = 0.0f;
            this.p0 = a(this.M, this.d);
            q();
        }
        this.f1 = -1;
        if (getParent() instanceof View) {
            View view = (View) getParent();
            StringBuilder sb = new StringBuilder("VoiceLive: overlay bounds top=");
            sb.append(getTop());
            sb.append(" h=");
            sb.append(i2);
            sb.append(" parent h=");
            sb.append(view.getHeight());
            qs9.r((getTop() == 0 && i2 == view.getHeight()) ? " (full-screen ok)" : "  ← NOT full-screen: a strip stays unblurred", sb);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        boolean z = false;
        if (!this.s0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.t1 = x;
            this.v1 = y;
            this.u1 = y;
            this.x1 = false;
            boolean isEmpty = this.n0.trim().isEmpty();
            int o = o(x, y);
            this.o1 = o;
            if (o < 0) {
                int n = isEmpty ? -1 : n(x, y);
                this.o1 = n;
                o = n;
            }
            if (o < 0 && this.g1.contains(x, y)) {
                z = true;
            }
            this.w1 = z;
            if (z) {
                VelocityTracker velocityTracker2 = this.y1;
                if (velocityTracker2 == null) {
                    velocityTracker2 = VelocityTracker.obtain();
                    this.y1 = velocityTracker2;
                }
                velocityTracker2.clear();
                this.y1.addMovement(motionEvent);
                this.G0 = 0.0f;
            }
            invalidate();
            return true;
        }
        byte b = 3;
        if (actionMasked == 1) {
            int i = this.o1;
            this.o1 = -1;
            if (i >= 0) {
                int o2 = o(x, y);
                if (o2 < 0) {
                    o2 = n(x, y);
                }
                if (o2 == i) {
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    post(new qmc(this, i, b));
                }
            }
            if (this.w1 && this.x1 && (velocityTracker = this.y1) != null) {
                velocityTracker.addMovement(motionEvent);
                this.y1.computeCurrentVelocity(1);
                this.G0 = -this.y1.getYVelocity();
            }
            this.x1 = false;
            this.w1 = false;
            invalidate();
            return true;
        }
        if (actionMasked != 2) {
            if (actionMasked != 3) {
                return true;
            }
            this.o1 = -1;
            this.x1 = false;
            this.w1 = false;
            invalidate();
            return true;
        }
        int i2 = this.o1;
        int i3 = this.z1;
        if (i2 >= 0) {
            int o3 = o(x, y);
            if (o3 < 0) {
                o3 = n(x, y);
            }
            if (o3 != this.o1 && Math.hypot(x - this.t1, y - this.u1) > i3) {
                this.o1 = -1;
            }
        }
        if (this.w1) {
            this.y1.addMovement(motionEvent);
            if (!this.x1 && Math.abs(y - this.u1) > i3) {
                this.x1 = true;
                this.X0 = false;
                this.v1 = y;
            }
            if (this.x1) {
                this.F0 -= y - this.v1;
                this.v1 = y;
            }
        }
        invalidate();
        return true;
    }

    public final void q() {
        if (this.q0 <= 0) {
            return;
        }
        if (this.n0.isEmpty()) {
            this.o0 = null;
            return;
        }
        SpannableString spannableString = new SpannableString(this.n0);
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            jyc jycVar = (jyc) obj;
            int i2 = jycVar.b;
            if (i2 > jycVar.a && i2 <= spannableString.length()) {
                spannableString.setSpan(new gr3(jycVar, (byte) 2), jycVar.a, jycVar.b, 65569);
            }
        }
        int i3 = this.B1;
        if (i3 >= 0 && i3 < spannableString.length()) {
            spannableString.setSpan(new vxc((byte) 1), this.B1, spannableString.length(), 33);
        }
        this.o0 = a(spannableString, this.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(String str) {
        if (str == null) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        StaticLayout staticLayout = this.o0;
        this.G1 = staticLayout;
        this.F1 = uptimeMillis;
        int i = 1;
        if (this.S0) {
            this.P0 = true;
        }
        float f = this.K0;
        if (f < 0.0f) {
            f = 0.0f;
        }
        this.L0 = f - this.F0;
        this.K0 = -1.0f;
        this.J0 = -1.0f;
        this.H0 = 0.0f;
        this.I0 = 0.0f;
        this.X0 = true;
        this.G0 = 0.0f;
        this.N0 = true;
        if (staticLayout != null) {
            Random random = new Random();
            int i2 = a2;
            float f2 = 0.45f;
            float f3 = 0.5f;
            int[] iArr = {i2, hp2.f(0.45f, i2, -1), hp2.f(0.5f, a2, -10493697), -1};
            int i3 = 0;
            while (i3 < this.G1.getLineCount()) {
                float lineLeft = this.G1.getLineLeft(i3);
                float lineRight = this.G1.getLineRight(i3);
                float lineTop = this.G1.getLineTop(i3);
                float lineBottom = this.G1.getLineBottom(i3);
                float f4 = lineRight - lineLeft;
                float f5 = f2;
                float f6 = f3;
                int min = (int) Math.min(140.0f, f4 / bm.M(2.6f));
                int i4 = 0;
                while (i4 < min) {
                    float e = dt8.e(random, f4, lineLeft);
                    float nextFloat = (random.nextFloat() * 0.6f) + 0.2f;
                    int i5 = i;
                    float B = o40.B(e, Math.max(i, this.q0), 520.0f, uptimeMillis);
                    float nextFloat2 = ((random.nextFloat() - f6) * bm.M(36.0f)) / 1000.0f;
                    long j = uptimeMillis;
                    float f7 = (-((random.nextFloat() * bm.M(34.0f)) + bm.M(10.0f))) / 1000.0f;
                    float e3 = dt8.e(random, 380.0f, 480.0f);
                    float f8 = iArr[random.nextInt(4)];
                    float h = ds1.h(0.75f, random.nextFloat(), bm.O(f5));
                    float[] fArr = new float[8];
                    fArr[0] = e;
                    fArr[i5] = (nextFloat * (lineBottom - lineTop)) + lineTop;
                    fArr[2] = nextFloat2;
                    fArr[3] = f7;
                    fArr[4] = B;
                    fArr[5] = e3;
                    fArr[6] = f8;
                    fArr[7] = h;
                    this.H1.add(fArr);
                    i4++;
                    i = i5;
                    uptimeMillis = j;
                    random = random;
                }
                i3++;
                f3 = f6;
                f2 = f5;
            }
        }
        long j2 = uptimeMillis;
        this.n0 = "";
        ArrayList arrayList = this.r0;
        arrayList.clear();
        this.D1 = i;
        setText(str);
        this.D1 = false;
        if (this.o0 != null) {
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                jyc jycVar = (jyc) obj;
                if (jycVar.a < this.n0.length()) {
                    jycVar.c = j2 + ((long) (b((this.o0.getPrimaryHorizontal(Math.max(jycVar.a, Math.min(jycVar.b, this.n0.length()) - 1)) + bm.M(60.0f)) / e37.e(120.0f, this.q0, 1)) * 520.0f)) + 60;
                    jycVar.d = 0.0f;
                }
            }
        }
        invalidate();
    }

    public final void s() {
        Object obj;
        if (Build.VERSION.SDK_INT >= 29 && (obj = this.g0) != null) {
            ao0.f(obj).discardDisplayList();
        }
        this.g0 = null;
        this.h0 = -1.0f;
    }

    public void setAccent(int i) {
        this.l0 = i | (-16777216);
    }

    public void setBusy(boolean z) {
        if (this.C1 == z) {
            return;
        }
        this.C1 = z;
        this.E1 = SystemClock.uptimeMillis();
        if (!z) {
            this.c.setShader(null);
        }
        invalidate();
    }

    public void setDetected(String[] strArr) {
        this.c0 = strArr;
        invalidate();
    }

    public void setEditMenuProgress(float f) {
        this.T1 = f;
        invalidate();
    }

    public void setEditPillHidden(boolean z) {
        this.S1 = z;
        if (!z) {
            this.T1 = 0.0f;
            if (this.S0) {
                this.A1 = null;
            }
            String str = this.A1;
            if (str != null) {
                this.A1 = null;
                setText(str);
            }
        }
        invalidate();
    }

    public void setLanguage(CharSequence charSequence) {
        String charSequence2 = charSequence == null ? null : charSequence.toString();
        this.Q = charSequence2;
        if (this.B0 < 0.01f) {
            this.R = charSequence2 != null ? 1.0f : 0.0f;
            this.S = 0.0f;
        }
        invalidate();
    }

    public void setLanguagePillHidden(boolean z) {
        this.b0 = z;
        invalidate();
    }

    public void setLevel(float f) {
        this.a1 = Math.max(0.0f, Math.min(1.0f, f));
    }

    public void setListening(boolean z) {
        this.c1 = z;
        invalidate();
    }

    public void setPlaceholder(String str) {
        if (Objects.equals(str, this.N)) {
            return;
        }
        this.N = str;
        if (str == null) {
            str = this.L;
        }
        oy oyVar = this.O;
        if (oyVar == null) {
            oy oyVar2 = new oy(this, this.d.getTextSize());
            this.O = oyVar2;
            oyVar2.i(str, false);
        } else {
            oyVar.i(str, true);
        }
        invalidate();
    }

    public void setReview(boolean z) {
        this.S0 = z;
        invalidate();
    }

    public void setStyleIcon(Drawable drawable) {
        Drawable drawable2 = this.K;
        if (drawable2 instanceof qm) {
            ((qm) drawable2).o(this);
        }
        this.K = drawable;
        if (drawable instanceof qm) {
            ((qm) drawable).b(this);
        }
        invalidate();
    }

    public void setStyleLabel(String str) {
        invalidate();
    }

    public void setText(String str) {
        t(-1, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(int i, String str) {
        boolean z;
        long min;
        String str2;
        ArrayList arrayList;
        int i2;
        int i3 = i;
        String str3 = str == null ? "" : str;
        if (i3 < 0 || i3 >= str3.length()) {
            i3 = -1;
        }
        if (i3 != this.B1) {
            this.B1 = i3;
            if (str3.equals(this.n0) && !this.S1) {
                q();
                invalidate();
            }
        }
        if (this.S1) {
            this.A1 = str3;
            return;
        }
        if (str3.equals(this.n0)) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        String str4 = this.n0;
        int min2 = Math.min(str4.length(), str3.length());
        int i4 = 0;
        while (i4 < min2 && str4.charAt(i4) == str3.charAt(i4)) {
            i4++;
        }
        ArrayList arrayList2 = this.r0;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            jyc jycVar = (jyc) arrayList2.get(size);
            if (jycVar.a >= i4 || uptimeMillis - jycVar.c > 1950) {
                arrayList2.remove(size);
            } else if (jycVar.b > i4) {
                jycVar.b = i4;
            }
        }
        int i5 = 0;
        boolean z2 = false;
        while (i4 < str3.length()) {
            int i6 = i4;
            while (i6 < str3.length() && Character.isWhitespace(str3.charAt(i6))) {
                i6++;
            }
            while (i6 < str3.length() && !Character.isWhitespace(str3.charAt(i6))) {
                i6++;
            }
            jyc jycVar2 = new jyc();
            jycVar2.a = i4;
            jycVar2.b = i6;
            if (this.D1) {
                z = z2;
                min = (i5 * 28) + 200 + uptimeMillis;
            } else {
                z = z2;
                min = (Math.min(i5, 5) * 45) + uptimeMillis;
            }
            jycVar2.c = min;
            jycVar2.d = 0.0f;
            if (this.D1 || i4 >= str4.length()) {
                str2 = str4;
                arrayList = arrayList3;
                z2 = z;
            } else {
                jycVar2.d = 1.0f;
                if (!z) {
                    int i7 = i4;
                    while (i7 < str4.length() && Character.isWhitespace(str4.charAt(i7))) {
                        i7++;
                    }
                    while (i7 < str4.length() && !Character.isWhitespace(str4.charAt(i7))) {
                        i7++;
                    }
                    if (!p(str4.substring(i4, i7)).equals(p(str3.substring(i4, i6)))) {
                        z2 = true;
                        if (z2) {
                            long j = uptimeMillis - 2000;
                            int size2 = arrayList3.size();
                            int i8 = 0;
                            while (true) {
                                if (i8 >= size2) {
                                    str2 = str4;
                                    arrayList = arrayList3;
                                    break;
                                }
                                Object obj = arrayList3.get(i8);
                                int i9 = i8 + 1;
                                str2 = str4;
                                jyc jycVar3 = (jyc) obj;
                                arrayList = arrayList3;
                                int i10 = jycVar3.a;
                                if (i10 <= i4) {
                                    i2 = i9;
                                    if (i4 < Math.max(jycVar3.b, i10 + 1)) {
                                        j = jycVar3.c;
                                        break;
                                    }
                                } else {
                                    i2 = i9;
                                }
                                arrayList3 = arrayList;
                                str4 = str2;
                                i8 = i2;
                            }
                            jycVar2.c = j;
                        } else {
                            str2 = str4;
                            arrayList = arrayList3;
                            jycVar2.c = uptimeMillis;
                        }
                    }
                }
                z2 = z;
                if (z2) {
                }
            }
            arrayList2.add(jycVar2);
            i5++;
            i4 = i6;
            arrayList3 = arrayList;
            str4 = str2;
        }
        this.n0 = str3;
        this.U0 = uptimeMillis;
        q();
        invalidate();
    }
}
