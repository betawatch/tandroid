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
import android.util.Log;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;
import java.util.Random;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class etc extends View {
    public static int Y1;
    public static int Z1;
    public static float a2;
    public static long c2;
    public float A0;
    public boolean A1;
    public boolean B0;
    public boolean B1;
    public float C0;
    public long C1;
    public float D0;
    public long D1;
    public final LinearGradient E;
    public float E0;
    public StaticLayout E1;
    public final Matrix F;
    public float F0;
    public final ArrayList F1;
    public final Drawable G;
    public float G0;
    public final Paint G1;
    public final Drawable H;
    public float H0;
    public final Paint H1;
    public final String I;
    public float I0;
    private final Path I1;
    public final String J;
    public float J0;
    public final Paint J1;
    public Drawable K;
    public float K0;
    public final RectF K1;
    public final String L;
    public boolean L0;
    public final Paint L1;
    public String M;
    public boolean M0;
    private final Path M1;
    public final String N;
    public boolean N0;
    public final Paint N1;
    public String O;
    public float O0;
    public final Paint O1;
    public float P;
    public float P0;
    public float P1;
    public float Q;
    public boolean Q0;
    public boolean Q1;
    public final RectF R;
    public float R0;
    public float R1;
    public final RectF S;
    public long S0;
    public Paint S1;
    public final RectF T;
    public long T0;
    public Paint T1;
    public Drawable U;
    public float U0;
    public float U1;
    public Drawable V;
    public boolean V0;
    public boolean W;
    public float W0;
    public float X0;
    public float Y0;
    public float Z0;
    public final btc a;
    public String[] a0;
    public boolean a1;
    public final atb b;
    public boolean b0;
    public float b1;
    public final TextPaint c;
    public Paint c0;
    public float c1;
    public final TextPaint d;
    public Object d0;
    public int d1;
    public final TextPaint e;
    public Object e0;
    public final RectF e1;
    public final Paint f;
    public float f0;
    public final RectF f1;
    public long g0;
    public final RectF g1;
    public final Paint h;
    public boolean h0;
    public final RectF h1;
    public int i0;
    public final RectF i1;
    public int j0;
    public final RectF j1;
    public boolean k0;
    public float k1;
    public String l0;
    public float l1;
    public StaticLayout m0;
    public int m1;
    public final Paint n;
    public StaticLayout n0;
    public final float[] n1;
    public int o0;
    public final RectF o1;
    public final ArrayList p0;
    public float p1;
    public boolean q0;
    public Drawable q1;
    public int r;
    public boolean r0;
    public float r1;
    public final Paint s;
    public long s0;
    public float s1;
    public long t0;
    public float t1;
    public long u0;
    public boolean u1;
    public float v0;
    public boolean v1;
    public final Paint w;
    public float w0;
    public VelocityTracker w1;
    public final Paint x;
    public float x0;
    public final int x1;
    public final Paint y;
    public float y0;
    public String y1;
    public float z0;
    public int z1;
    public static final q53 V1 = new q53(0.4d, 0.0d, 0.2d, 1.0d);
    public static final q53 W1 = q53.h;
    public static final q53 X1 = new q53(0.4d, 0.0d, 1.0d, 1.0d);
    public static final OvershootInterpolator b2 = new OvershootInterpolator(1.3f);

    static {
        new q53(0.3d, 0.0d, 0.1d, 1.0d);
    }

    public etc(Context context, atb atbVar, btc btcVar) {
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
        String M0 = ue6.M0(2131744957, null);
        this.L = M0;
        this.M = M0;
        this.N = ue6.M0(2131744976, null);
        this.R = new RectF();
        this.S = new RectF();
        this.T = new RectF();
        this.f0 = -1.0f;
        this.j0 = -12939291;
        this.l0 = "";
        this.p0 = new ArrayList();
        this.B0 = true;
        this.H0 = -1.0f;
        this.I0 = -1.0f;
        this.K0 = -1.0f;
        this.R0 = -1.0f;
        this.V0 = true;
        this.a1 = true;
        this.b1 = 1.0f;
        this.d1 = -1;
        this.e1 = new RectF();
        this.f1 = new RectF();
        this.g1 = new RectF();
        this.h1 = new RectF();
        this.i1 = new RectF();
        this.j1 = new RectF();
        this.l1 = 1.0f;
        this.m1 = -1;
        this.n1 = new float[6];
        this.o1 = new RectF();
        this.z1 = -1;
        this.F1 = new ArrayList();
        this.G1 = new Paint(1);
        this.H1 = new Paint();
        this.I1 = new Path();
        this.J1 = new Paint(1);
        this.K1 = new RectF();
        this.L1 = new Paint(1);
        new Paint(1);
        this.M1 = new Path();
        this.N1 = new Paint(1);
        this.O1 = new Paint(1);
        this.U1 = 1.0f;
        this.b = atbVar;
        this.a = btcVar;
        this.x1 = ViewConfiguration.get(context).getScaledTouchSlop();
        textPaint.setTextSize(gl.M(21.0f));
        textPaint2.setTextSize(gl.M(21.0f));
        nm9.o(textPaint3, gl.M(14.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.O(0.66f));
        paint2.setShader(linearGradient);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.G = context.getResources().getDrawable(R.drawable.msg_edit).mutate();
        this.H = m00.e(context, R.drawable.send_plane_24);
        this.I = ue6.M0(2131751292, null);
        this.J = ue6.M0(2131744931, null);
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
        return Math.max(gl.M(28.0f), (i - gl.M(560.0f)) / 2.0f);
    }

    public static float k(float f, float f2, float f3, float f4) {
        return nf4.A(1.0f, (float) Math.exp((-f2) / f4), f3 - f, f);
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
        return StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, this.o0).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(gl.M(4.0f), 1.0f).setIncludePad(false).build();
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
                        zd4.g(th, true);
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
        i(canvas, this.I, rectF.left + gl.M(14.0f), rectF.centerY(), i, f);
        float centerY = rectF.centerY();
        float M = rectF.right - (gl.M(10.0f) + (gl.M(14.0f) + (gl.M(8.0f) + gl.M(1.0f))));
        Paint paint = this.w;
        paint.setColor(i);
        paint.setAlpha((int) (35.7f * f));
        canvas.drawRect(M, centerY - gl.M(9.0f), gl.O(1.0f) + M, centerY + gl.M(9.0f), paint);
        if (this.I1.isEmpty()) {
            this.I1.moveTo(-gl.O(3.8f), gl.O(3.8f));
            this.I1.lineTo(0.0f, 0.0f);
            this.I1.lineTo(gl.O(3.8f), gl.O(3.8f));
        }
        Paint.Style style = Paint.Style.STROKE;
        Paint paint2 = this.J1;
        paint2.setStyle(style);
        paint2.setStrokeWidth(gl.O(1.75f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        paint2.setColor(i);
        float f2 = f * 255.0f;
        int i2 = (int) f2;
        paint2.setAlpha(i2);
        float M2 = M + gl.M(1.0f) + gl.M(8.0f) + gl.M(7.0f);
        if (this.A1) {
            float M3 = gl.M(6.5f);
            Paint paint3 = this.O1;
            paint3.setStyle(style);
            paint3.setStrokeWidth(gl.O(1.75f));
            paint3.setStrokeCap(cap);
            paint3.setColor(i);
            paint3.setAlpha((int) (f2 * 0.9f));
            RectF rectF2 = gl.P;
            rectF2.set(M2 - M3, centerY - M3, M2 + M3, centerY + M3);
            canvas.drawArc(rectF2, ((SystemClock.uptimeMillis() % 900) / 900.0f) * 360.0f, 270.0f, false, paint3);
            return;
        }
        if (this.K == null) {
            canvas.save();
            canvas.translate(M2, (centerY - gl.O(1.9f)) - gl.O(0.4f));
            canvas.drawPath(this.I1, paint2);
            canvas.restore();
            return;
        }
        int M4 = gl.M(20.0f);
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
        boolean z = this.h0;
        RectF rectF2 = this.f1;
        Paint paint = this.L1;
        Paint paint2 = this.n;
        if (z) {
            paint2.clearShadowLayer();
            if (this.e0 != null && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated()) {
                if (this.S1 == null) {
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(1.7f);
                    colorMatrix.postConcat(new ColorMatrix(new float[]{0.95f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.95f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.95f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
                    Paint paint3 = new Paint();
                    this.S1 = paint3;
                    paint3.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                }
                this.S1.setAlpha((int) (255.0f * f2));
                canvas.save();
                this.M1.rewind();
                this.M1.addRoundRect(rectF, height, height, Path.Direction.CW);
                canvas.clipPath(this.M1);
                float f4 = 1.0f / f3;
                canvas.scale(f4, f4, rectF.centerX(), rectF.centerY());
                float f5 = 1.0f / this.U1;
                canvas.scale(f5, f5, rectF2.left, rectF2.centerY());
                canvas.translate(0.0f, -this.k1);
                int saveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), this.S1);
                canvas.scale(4.0f, 4.0f);
                canvas.drawRenderNode(cn0.g(this.e0));
                canvas.restoreToCount(saveLayer);
                canvas.restore();
            }
            paint2.setColor(etb.p1(f2 * 0.55f, -14276047));
            canvas.drawRoundRect(rectF, height, height, paint2);
            paint.setShader(null);
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            paint.setStrokeWidth(gl.O(0.66f));
            paint.setColor(etb.p1(0.12f * f2, -1));
            RectF rectF3 = gl.P;
            rectF3.set(rectF);
            rectF3.inset(gl.O(0.33f), gl.O(0.33f));
            canvas.drawRoundRect(rectF3, height, height, paint);
            Paint paint4 = this.N1;
            paint4.setStyle(style);
            paint4.setStrokeWidth(gl.O(1.0f));
            int p1 = etb.p1(0.19f * f2, -16777216);
            int i = 16777215 & p1;
            paint4.setShader(new LinearGradient(rectF.left, 0.0f, rectF.right, 0.0f, new int[]{p1, i, i, p1}, new float[]{0.0f, Math.min(0.45f, (height / rectF.width()) * 1.1f), Math.max(0.55f, 1.0f - ((height / rectF.width()) * 1.1f)), 1.0f}, Shader.TileMode.CLAMP));
            rectF3.set(rectF);
            rectF3.inset(-gl.O(0.5f), -gl.O(0.5f));
            canvas.drawRoundRect(rectF3, gl.O(0.5f) + height, gl.O(0.5f) + height, paint4);
        } else {
            paint2.clearShadowLayer();
            if (this.e0 != null && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated()) {
                if (this.T1 == null) {
                    ColorMatrix colorMatrix2 = new ColorMatrix();
                    colorMatrix2.setSaturation(1.3f);
                    colorMatrix2.postConcat(new ColorMatrix(new float[]{1.04f, 0.0f, 0.0f, 0.0f, 14.0f, 0.0f, 1.04f, 0.0f, 0.0f, 14.0f, 0.0f, 0.0f, 1.04f, 0.0f, 14.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
                    Paint paint5 = new Paint();
                    this.T1 = paint5;
                    paint5.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
                }
                this.T1.setAlpha((int) (255.0f * f2));
                canvas.save();
                this.M1.rewind();
                this.M1.addRoundRect(rectF, height, height, Path.Direction.CW);
                canvas.clipPath(this.M1);
                float f6 = 1.0f / f3;
                canvas.scale(f6, f6, rectF.centerX(), rectF.centerY());
                float f7 = 1.0f / this.U1;
                canvas.scale(f7, f7, rectF2.left, rectF2.centerY());
                canvas.translate(0.0f, -this.k1);
                int saveLayer2 = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), this.T1);
                canvas.scale(4.0f, 4.0f);
                canvas.drawRenderNode(cn0.g(this.e0));
                canvas.restoreToCount(saveLayer2);
                canvas.restore();
            }
            paint2.setColor(etb.p1(0.62f * f2, -1));
            canvas.drawRoundRect(rectF, height, height, paint2);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(gl.O(1.0f));
            paint.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, new int[]{etb.p1(0.95f * f2, -1), etb.p1(0.25f * f2, -1), etb.p1(f2 * 0.55f, -1)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
            RectF rectF4 = gl.P;
            rectF4.set(rectF);
            rectF4.inset(gl.O(0.5f), gl.O(0.5f));
            canvas.drawRoundRect(rectF4, height, height, paint);
            paint.setShader(null);
            paint.setStrokeWidth(gl.O(0.66f));
            paint.setColor(etb.p1(0.07f * f2, -16777216));
            rectF4.set(rectF);
            rectF4.inset(-gl.O(0.33f), -gl.O(0.33f));
            canvas.drawRoundRect(rectF4, gl.O(0.33f) + height, gl.O(0.33f) + height, paint);
        }
        if (f > 0.01f) {
            int i2 = this.h0 ? -1 : -16777216;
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
            fArr = this.n1;
            float f7 = 1.0f;
            if (i2 >= fArr.length) {
                break;
            }
            float f8 = fArr[i2];
            if (this.m1 == i2) {
                f6 = 40.0f;
            } else {
                f7 = 0.0f;
                f6 = 70.0f;
            }
            fArr[i2] = k(f8, f3, f7, f6);
            i2++;
        }
        this.p1 = k(this.p1, f3, (this.K == null || this.A1) ? 0.0f : 1.0f, 90.0f);
        String str = this.I;
        TextPaint textPaint = this.e;
        float measureText = textPaint.measureText(str);
        float measureText2 = textPaint.measureText(this.J);
        float c3 = c(i) - gl.M(2.0f);
        float M = gl.M(10.0f) + gl.M(14.0f) + gl.M(8.0f) + gl.M(1.0f) + (this.K != null ? gl.M(4.0f) : 0);
        float M2 = gl.M(14.0f) + measureText + gl.M(12.0f);
        float f9 = this.P1;
        if (f9 > 0.0f) {
            M2 = k(f9, f3, M2, 110.0f);
        }
        this.P1 = M2;
        float f10 = f + f2;
        RectF rectF = this.i1;
        rectF.set(c3, f, M2 + c3, f10);
        float f11 = rectF.right;
        RectF rectF2 = this.j1;
        rectF2.set(f11, f, M + f11, f10);
        float f12 = rectF.left;
        float f13 = rectF2.right;
        RectF rectF3 = this.g1;
        rectF3.set(f12, f, f13, f10);
        float f14 = this.p1 * f2;
        float M3 = rectF3.right + gl.M(8.0f);
        float M4 = rectF3.right + gl.M(8.0f) + f2;
        RectF rectF4 = this.o1;
        rectF4.set(M3, f, M4, f10);
        float M5 = ((f14 + gl.M(8.0f)) * this.p1) + rectF3.right + gl.M(8.0f);
        RectF rectF5 = this.h1;
        rectF5.set(M5, f, measureText2 + M5 + gl.M(32.0f), f10);
        float f15 = rectF3.left;
        float f16 = rectF5.right;
        RectF rectF6 = this.f1;
        rectF6.set(f15, f, f16, f10);
        if (this.A0 > 0.001f) {
            if (z && this.T0 == 0) {
                this.T0 = SystemClock.uptimeMillis();
            }
            if (this.T0 == 0) {
                c = 0;
                b = 0.0f;
            } else {
                c = 0;
                b = b((SystemClock.uptimeMillis() - this.T0) / 460.0f);
            }
            float interpolation = !this.q0 ? this.U0 : b2.getInterpolation(b);
            this.U0 = interpolation;
            if (interpolation <= 0.001f) {
                return;
            }
            boolean z2 = this.q0;
            float f17 = this.A0;
            if (z2) {
                f17 = b(f17 * 1.6f);
            }
            float b3 = f17 * b(this.U0 * 1.8f);
            float S1 = gl.S1(0.6f, 1.0f, this.c1) * b3;
            canvas.save();
            canvas.translate(0.0f, this.k1);
            float S12 = gl.S1(0.6f, 1.0f, this.U0) * this.l1;
            canvas.scale(S12, S12, rectF6.left, rectF6.centerY());
            this.U1 = S12;
            int i3 = this.h0 ? -1 : this.i0;
            float max = Math.max(fArr[c], fArr[2]);
            if (this.Q1) {
                float b4 = b(1.0f - (this.R1 / 0.35f));
                if (b4 > 0.01f) {
                    e(canvas, rectF3, i3, b4 * S1);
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
                e(canvas, rectF3, i3, S1);
                canvas.restore();
            }
            if (this.p1 > 0.01f) {
                canvas.save();
                float S13 = gl.S1(0.6f, 1.0f, this.p1) * (1.0f - (fArr[3] * 0.05f));
                canvas.scale(S13, S13, rectF4.centerX(), rectF4.centerY());
                g(fArr[3], this.p1 * f5, S13, canvas, rectF4);
                Drawable drawable = this.q1;
                if (drawable == null) {
                    drawable = getContext().getResources().getDrawable(R.drawable.chats_undo).mutate();
                    this.q1 = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
                this.q1.setAlpha((int) (255.0f * S1 * this.p1));
                float M6 = gl.M(22.0f) / f4;
                this.q1.setBounds((int) (rectF4.centerX() - M6), (int) (rectF4.centerY() - M6), (int) (rectF4.centerX() + M6), (int) (rectF4.centerY() + M6));
                this.q1.draw(canvas);
                canvas.restore();
            }
            canvas.save();
            float f19 = 1.0f - (fArr[1] * 0.05f);
            canvas.scale(f19, f19, rectF5.centerX(), rectF5.centerY());
            g(fArr[1], f5 * 1.0f, f19, canvas, rectF5);
            i(canvas, this.J, rectF5.left + gl.M(16.0f), rectF5.centerY(), i3, S1 * 1.0f);
            canvas.restore();
            canvas.restore();
        }
    }

    public final void i(Canvas canvas, String str, float f, float f2, int i, float f3) {
        TextPaint textPaint = this.e;
        textPaint.setColor(i);
        textPaint.setAlpha((int) (f3 * 255.0f));
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        canvas.drawText(str, f, et2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, f2), textPaint);
    }

    public final void j(Canvas canvas, RectF rectF, int i, float f) {
        if (this.U == null) {
            this.U = getContext().getResources().getDrawable(R.drawable.msg_language).mutate();
            this.V = getContext().getResources().getDrawable(R.drawable.msg_settings).mutate();
        }
        float centerY = rectF.centerY();
        Drawable drawable = this.U;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(i, mode));
        int i2 = (int) (255.0f * f);
        this.U.setAlpha(i2);
        int M = (int) (rectF.left + gl.M(10.0f));
        int M2 = (int) (centerY - gl.M(10.0f));
        this.U.setBounds(M, M2, gl.M(20.0f) + M, gl.M(20.0f) + M2);
        this.U.draw(canvas);
        float M3 = (((rectF.right - gl.M(9.0f)) - gl.M(20.0f)) - gl.M(8.0f)) - gl.M(1.0f);
        canvas.save();
        canvas.clipRect(rectF.left, rectF.top, M3 - gl.M(4.0f), rectF.bottom);
        String str = this.O;
        if (str == null) {
            str = this.N;
        }
        i(canvas, str, rectF.left + gl.M(10.0f) + gl.M(20.0f) + gl.M(6.0f), centerY, i, gl.S1(0.5f, 1.0f, this.P) * f);
        canvas.restore();
        Paint paint = this.w;
        paint.setColor(i);
        paint.setAlpha((int) (35.7f * f));
        canvas.drawRect(M3, centerY - gl.M(9.0f), gl.O(1.0f) + M3, centerY + gl.M(9.0f), paint);
        this.V.setColorFilter(new PorterDuffColorFilter(i, mode));
        this.V.setAlpha(i2);
        int M4 = (int) ((rectF.right - gl.M(9.0f)) - gl.M(10.0f));
        int i3 = (int) centerY;
        this.V.setBounds(M4 - gl.M(10.0f), i3 - gl.M(10.0f), gl.M(10.0f) + M4, gl.M(10.0f) + i3);
        this.V.draw(canvas);
    }

    public final void l(RectF rectF) {
        float f = this.U1;
        RectF rectF2 = this.f1;
        float centerY = rectF2.centerY();
        float f2 = rectF2.left;
        RectF rectF3 = this.g1;
        float A = nf4.A(rectF3.left, f2, f, f2);
        float A2 = nf4.A(rectF3.top, centerY, f, centerY);
        float f3 = this.k1;
        rectF.set(A, A2 + f3, nf4.A(rectF3.right, f2, f, f2), ((rectF3.bottom - centerY) * f) + centerY + f3);
    }

    public final void m() {
        etc etcVar;
        if (!this.q0) {
            if (getVisibility() == 0 || (etcVar = this.a.h) == null) {
                return;
            }
            gl.C2(etcVar);
            Log.d("VoiceLive", "overlay removed");
            return;
        }
        this.q0 = false;
        this.r0 = false;
        this.t0 = SystemClock.uptimeMillis();
        this.v0 = this.y0;
        this.w0 = this.z0;
        this.x0 = this.A0;
        this.m1 = -1;
        invalidate();
    }

    public final int n(float f, float f2) {
        float f3 = 0.7f;
        if (this.A0 >= 0.7f && this.U0 >= 0.7f) {
            float M = gl.M(4.0f);
            float f4 = f2 - this.k1;
            int i = 0;
            RectF[] rectFArr = {this.i1, this.h1, this.j1, this.o1};
            while (i < 4) {
                if (i != 3 || this.p1 >= f3) {
                    RectF rectF = rectFArr[i];
                    RectF rectF2 = this.f1;
                    float f5 = rectF2.left;
                    float f6 = rectF.left - f5;
                    float f7 = this.l1;
                    float f8 = (f6 * f7) + f5;
                    float A = nf4.A(rectF.right, f5, f7, f5);
                    float centerY = ((rectF.top - rectF2.centerY()) * this.l1) + rectF2.centerY();
                    float centerY2 = ((rectF.bottom - rectF2.centerY()) * this.l1) + rectF2.centerY();
                    if (f < f8 - (i == 2 ? 0.0f : M)) {
                        continue;
                    } else {
                        if (f <= A + (i != 0 ? M : 0.0f) && f4 >= centerY - M && f4 <= centerY2 + M) {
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
        if (this.z0 >= 0.7f) {
            RectF rectF = this.R;
            if (!rectF.isEmpty() && !this.W) {
                float M = gl.M(4.0f);
                if (f2 >= rectF.top - M && f2 <= rectF.bottom + M && f >= rectF.left - M && f <= rectF.right + M) {
                    return f >= this.T.left - ((float) gl.M(4.0f)) ? 5 : 4;
                }
            }
        }
        return -1;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        s();
        VelocityTracker velocityTracker = this.w1;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.w1 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0511 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x05d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0b93  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0b99  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0b9e  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0bb3  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0bf6  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0c04  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0c14  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0c72  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0c76  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0bf9  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x045d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        boolean z;
        float f3;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        float f8;
        StaticLayout staticLayout;
        float height;
        float M;
        l lVar;
        float f9;
        StaticLayout staticLayout2;
        float f10;
        float top;
        float f11;
        float f12;
        float min;
        float f13;
        TextPaint textPaint;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float max;
        float f19;
        float textSize;
        float max2;
        float f20;
        float f21;
        long j;
        int i2;
        float f22;
        float f23;
        float f24;
        int i3;
        char c;
        float f25;
        float min2;
        float f26;
        float f27;
        String str;
        float f28;
        float f29;
        etc etcVar;
        float f30;
        int i4;
        float f31;
        int size;
        int i5;
        float y;
        ArrayList arrayList;
        float f32;
        int i6;
        float f33;
        float f34;
        float f35;
        boolean z2;
        int i7;
        float f36;
        float f37;
        RecordingCanvas beginRecording;
        float f38;
        float A;
        Canvas canvas2 = canvas;
        long uptimeMillis = SystemClock.uptimeMillis();
        float max3 = this.u0 == 0 ? 16.0f : Math.max(1L, Math.min(48L, uptimeMillis - r2));
        this.u0 = uptimeMillis;
        c2 = uptimeMillis;
        int width = getWidth();
        int height2 = getHeight();
        if (width <= 0 || height2 <= 0) {
            return;
        }
        boolean z3 = this.q0;
        q53 q53Var = V1;
        if (z3) {
            f = 16.0f;
            long j2 = uptimeMillis - this.s0;
            this.y0 = q53Var.getInterpolation(b(j2 / 360.0f));
            float b = b((j2 - 60) / 460.0f);
            q53 q53Var2 = W1;
            this.z0 = q53Var2.getInterpolation(b);
            this.A0 = q53Var2.getInterpolation(b((j2 - 120) / 520.0f));
            f2 = (1.0f - this.z0) * gl.M(14.0f);
            this.k1 = (1.0f - this.A0) * gl.M(18.0f);
            if (j2 >= 700) {
                z = false;
                f3 = f2;
                this.l1 = gl.S1(0.92f, 1.0f, this.A0);
                f4 = this.y0;
                float f39 = 1.0f;
                if (f4 <= 0.001f) {
                    int width2 = getWidth();
                    int height3 = getHeight();
                    boolean z4 = this.k0 && canvas2.isHardwareAccelerated() && Build.VERSION.SDK_INT >= 31;
                    if (z4) {
                        i = 31;
                        int width3 = getWidth();
                        int height4 = getHeight();
                        RenderNode g = cn0.g(this.e0);
                        if (g == null) {
                            z2 = z4;
                            g = new RenderNode("VoiceLiveBackdrop");
                            this.e0 = g;
                            this.f0 = -1.0f;
                            i7 = width2;
                            this.g0 = 0L;
                        } else {
                            z2 = z4;
                            i7 = width2;
                        }
                        int max4 = Math.max(1, (int) Math.ceil(width3 * 0.25f));
                        int max5 = Math.max(1, (int) Math.ceil(height4 * 0.25f));
                        try {
                            if (!z) {
                                long j3 = this.g0;
                                if (j3 != 0 && uptimeMillis - j3 < 100 && g.getWidth() == max4 && g.getHeight() == max5) {
                                    f38 = 0.25f;
                                    A = psb.A(f4, 0.65f, 0.35f, gl.M(30.0f) * f38);
                                    if (Math.abs(A - this.f0) > f38) {
                                        this.f0 = A;
                                        g.setRenderEffect(RenderEffect.createBlurEffect(A, A, Shader.TileMode.CLAMP));
                                    }
                                    g.setAlpha(f4);
                                    canvas2.save();
                                    f36 = 4.0f;
                                    canvas2.scale(4.0f, 4.0f);
                                    canvas2.drawRenderNode(g);
                                    canvas2.restore();
                                }
                            }
                            beginRecording.scale(0.25f, 0.25f);
                            d(beginRecording);
                            A = psb.A(f4, 0.65f, 0.35f, gl.M(30.0f) * f38);
                            if (Math.abs(A - this.f0) > f38) {
                            }
                            g.setAlpha(f4);
                            canvas2.save();
                            f36 = 4.0f;
                            canvas2.scale(4.0f, 4.0f);
                            canvas2.drawRenderNode(g);
                            canvas2.restore();
                        } finally {
                        }
                        this.g0 = uptimeMillis;
                        g.setPosition(0, 0, max4, max5);
                        beginRecording = g.beginRecording(max4, max5);
                        f38 = 0.25f;
                    } else {
                        z2 = z4;
                        i7 = width2;
                        i = 31;
                        f36 = 4.0f;
                    }
                    int i8 = this.h0 ? z2 ? -1978658282 : -300936682 : z2 ? 1811413242 : -285738758;
                    Paint paint = this.f;
                    paint.setColor(i8);
                    paint.setAlpha((int) (Color.alpha(i8) * f4));
                    int i9 = i7;
                    float f40 = i9;
                    float f41 = height3;
                    f7 = f36;
                    f5 = 2.0f;
                    f6 = 80.0f;
                    f8 = -1.0f;
                    canvas2.drawRect(0.0f, 0.0f, f40, f41, paint);
                    float f42 = f40 / 2.0f;
                    float M2 = gl.M(80.0f) + gl.m;
                    float max6 = Math.max(i9, gl.M(200.0f)) * 0.95f;
                    int i10 = (((((int) (f4 * 64.0f)) * 31) + i9) * 31) + this.j0 + (this.h0 ? 1 : 0);
                    int i11 = this.r;
                    Paint paint2 = this.h;
                    if (i10 != i11) {
                        this.r = i10;
                        f37 = M2;
                        paint2.setShader(new RadialGradient(f42, f37, max6, etb.p1((this.h0 ? 0.16f : 0.1f) * f4, this.j0), 0, Shader.TileMode.CLAMP));
                    } else {
                        f37 = M2;
                    }
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, f40, Math.min(f41, f37 + max6), paint2);
                } else {
                    i = 31;
                    f5 = 2.0f;
                    f6 = 80.0f;
                    f7 = 4.0f;
                    f8 = -1.0f;
                }
                if (this.d1 < 0) {
                    int[] iArr = new int[2];
                    getLocationInWindow(iArr);
                    this.d1 = iArr[1];
                }
                float c3 = c(width);
                float M3 = gl.M(36.0f);
                float M4 = gl.M(f);
                float f43 = height2;
                btc btcVar = this.a;
                float f44 = f5;
                ChatActivityEnterView chatActivityEnterView = btcVar.b.a;
                chatActivityEnterView.getLocationInWindow(new int[2]);
                chatActivityEnterView.b2.getLocationInWindow(new int[2]);
                float min3 = Math.min(f43, (r12[1] - r15[1]) - getTop()) - gl.M(18.0f);
                boolean z5 = this.m0 == null && !this.l0.trim().isEmpty();
                this.c1 = k(this.c1, max3, !z5 ? 1.0f : 0.0f, 60.0f);
                staticLayout = !z5 ? this.m0 : this.n0;
                height = staticLayout == null ? staticLayout.getHeight() : gl.M(30.0f);
                float M5 = gl.M(8.0f) + Math.max(0, gl.m - this.d1);
                M = gl.M(36.0f) + M5 + gl.M(12.0f);
                float f45 = (min3 - M3) - M4;
                boolean z6 = z5;
                float max7 = Math.max(M, ((Math.max(0.0f, f45 - M) * 0.3f) + M) - gl.M(36.0f));
                ChatActivityEnterView chatActivityEnterView2 = btcVar.b.a;
                lVar = chatActivityEnterView2.D2;
                RectF rectF = chatActivityEnterView2.G4;
                if (lVar == null && !rectF.isEmpty() && chatActivityEnterView2.D2.getVisibility() == 0) {
                    staticLayout2 = staticLayout;
                    f9 = f3;
                    chatActivityEnterView2.D2.getLocationInWindow(new int[2]);
                    chatActivityEnterView2.b2.getLocationInWindow(new int[2]);
                    f10 = (r13[1] - r7[1]) + rectF.centerY();
                } else {
                    f9 = f3;
                    staticLayout2 = staticLayout;
                    f10 = f8;
                }
                top = f10 - getTop();
                if (this.N0 || top <= 0.0f) {
                    ChatActivityEnterView chatActivityEnterView3 = btcVar.b.a;
                    chatActivityEnterView3.getLocationInWindow(new int[2]);
                    chatActivityEnterView3.b2.getLocationInWindow(new int[2]);
                    top = Math.min(f43, (r7[1] - r12[1]) - getTop()) - gl.M(42.0f);
                }
                float f46 = top - (M3 / f44);
                if (this.Q0 || this.N0) {
                    f11 = 0.0f;
                } else {
                    float f47 = this.R0;
                    f11 = 0.0f;
                    if (f47 > 0.0f) {
                        f12 = f47;
                        this.R0 = f12;
                        min = Math.min(f45, f12 - M4);
                        f13 = this.O0;
                        textPaint = this.c;
                        if (f13 <= f11 && this.o0 > 0) {
                            StaticLayout a = a("A\nA", textPaint);
                            StaticLayout a3 = a("A", textPaint);
                            this.O0 = a.getLineTop(1) - a.getLineTop(0);
                            this.P0 = a3.getHeight();
                        }
                        f14 = this.O0;
                        if (f14 <= 0.0f) {
                            f14 = textPaint.getFontMetrics(null) + gl.M(f7);
                        }
                        f15 = this.P0;
                        if (f15 <= 0.0f) {
                            f15 = textPaint.getFontMetrics(null);
                        }
                        if (f14 > 0.0f) {
                            float f48 = min - f15;
                            if (f48 > max7) {
                                f16 = c3;
                                f17 = f48 - (((int) Math.floor((f48 - max7) / f14)) * f14);
                                float max8 = !this.M0 ? Math.max(M, min - height) : Math.max(M, Math.min(f17, min - height));
                                f18 = this.H0;
                                if (f18 >= 0.0f) {
                                    max8 = Math.min(f18, max8);
                                }
                                this.H0 = max8;
                                if (!this.B0 && !this.L0) {
                                    f35 = this.I0;
                                    if (f35 >= 0.0f) {
                                        max8 = k(f35, max3, max8, 160.0f);
                                    }
                                }
                                float f49 = max8;
                                this.I0 = f49;
                                max = Math.max(this.F0, Math.min(height, Math.max(gl.M(64.0f), min - this.H0)));
                                this.F0 = max;
                                if (!this.B0 || this.L0) {
                                    this.C0 = max;
                                    f19 = max;
                                } else {
                                    f19 = k(this.C0, max3, max, 140.0f);
                                    this.C0 = f19;
                                }
                                float max9 = Math.max(0.0f, height - f19);
                                textSize = textPaint.getTextSize() * 1.35f;
                                max2 = Math.max(0.0f, height - max);
                                boolean z7 = uptimeMillis - this.S0 >= 900;
                                if (this.V0 && z7) {
                                    max2 = psb.f(max2, textSize, this.G0, max2);
                                }
                                this.G0 = max2;
                                float max10 = Math.max(max9, max2);
                                if (!this.V0) {
                                    this.D0 = (this.B0 || this.L0) ? this.G0 : k(this.D0, max3, this.G0, 160.0f);
                                } else if (!this.v1) {
                                    if (Math.abs(this.E0) > 0.01f) {
                                        float f50 = this.D0;
                                        float f51 = this.E0;
                                        this.D0 = (f51 * max3) + f50;
                                        f20 = 0.01f;
                                        float exp = f51 * ((float) Math.exp((-max3) / 325.0f));
                                        this.E0 = exp;
                                        if (Math.abs(exp) <= 0.01f) {
                                            f21 = 0.0f;
                                            this.E0 = 0.0f;
                                            if (this.D0 >= max9 - gl.M(6.0f) && this.E0 >= f21) {
                                                this.V0 = true;
                                                this.E0 = f21;
                                            }
                                            this.D0 = Math.max(f21, Math.min(max10, this.D0));
                                            float c4 = (width - (c(width) * f44)) + f16 + gl.M(12.0f);
                                            float M6 = this.C0 + f49 + gl.M(8.0f);
                                            RectF rectF2 = this.e1;
                                            rectF2.set(f16 - gl.M(12.0f), f49 - gl.M(8.0f), c4, M6);
                                            if (this.z0 > 0.001f || staticLayout2 == null) {
                                                j = uptimeMillis;
                                                i2 = width;
                                                f22 = f49;
                                                f23 = f16;
                                                f24 = M5;
                                                i3 = -1;
                                                c = 5;
                                                f25 = 90.0f;
                                            } else {
                                                StaticLayout staticLayout3 = this.E1;
                                                c = 5;
                                                ArrayList arrayList2 = this.F1;
                                                if (staticLayout3 == null && arrayList2.isEmpty()) {
                                                    f30 = max9;
                                                    i2 = width;
                                                    f22 = f49;
                                                    f31 = f16;
                                                    f24 = M5;
                                                    i4 = 3;
                                                    f25 = 90.0f;
                                                } else {
                                                    canvas2.save();
                                                    float f52 = f16;
                                                    canvas2.translate(f52, this.J0);
                                                    if (this.E1 != null) {
                                                        float b3 = b((uptimeMillis - this.D1) / 520.0f);
                                                        if (b3 >= 1.0f) {
                                                            this.E1 = null;
                                                        } else {
                                                            float M7 = gl.M(60.0f);
                                                            f30 = max9;
                                                            float g2 = pp1.g(M7, f44, this.o0, b3, -M7);
                                                            i2 = width;
                                                            f22 = f49;
                                                            f24 = M5;
                                                            f31 = f52;
                                                            f25 = 90.0f;
                                                            canvas2 = canvas;
                                                            int saveLayer = canvas2.saveLayer(-gl.M(10.0f), -gl.M(10.0f), gl.M(30.0f) + this.o0, gl.M(10.0f) + this.E1.getHeight(), null);
                                                            this.E1.draw(canvas2);
                                                            PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
                                                            Paint paint3 = this.H1;
                                                            paint3.setXfermode(porterDuffXfermode);
                                                            paint3.setShader(new LinearGradient(g2 - M7, 0.0f, g2 + M7, 0.0f, -16777216, 0, Shader.TileMode.CLAMP));
                                                            i4 = 3;
                                                            canvas2.drawRect(-gl.M(10.0f), -gl.M(10.0f), gl.M(30.0f) + this.o0, gl.M(10.0f) + this.E1.getHeight(), paint3);
                                                            canvas2.restoreToCount(saveLayer);
                                                            size = arrayList2.size() - 1;
                                                            while (size >= 0) {
                                                                float[] fArr = (float[]) arrayList2.get(size);
                                                                float f53 = uptimeMillis - fArr[4];
                                                                if (f53 >= 0.0f) {
                                                                    float f54 = fArr[5];
                                                                    if (f53 > f54) {
                                                                        arrayList2.remove(size);
                                                                    } else {
                                                                        float f55 = f53 / f54;
                                                                        if (f55 < 0.15f) {
                                                                            y = f55 / 0.15f;
                                                                            i5 = size;
                                                                        } else {
                                                                            i5 = size;
                                                                            y = nf4.y(f55, 0.15f, 0.85f, f39);
                                                                        }
                                                                        int i12 = (int) fArr[6];
                                                                        Paint paint4 = this.G1;
                                                                        paint4.setColor(i12);
                                                                        paint4.setAlpha((int) (b(y) * 255.0f));
                                                                        arrayList = arrayList2;
                                                                        canvas2.drawCircle((fArr[2] * f53) + fArr[0], (fArr[i4] * f53) + fArr[1], psb.B(f55, 0.4f, 1.0f, fArr[7]), paint4);
                                                                        size = i5 - 1;
                                                                        arrayList2 = arrayList;
                                                                        f39 = 1.0f;
                                                                    }
                                                                }
                                                                i5 = size;
                                                                arrayList = arrayList2;
                                                                size = i5 - 1;
                                                                arrayList2 = arrayList;
                                                                f39 = 1.0f;
                                                            }
                                                            canvas2.restore();
                                                        }
                                                    }
                                                    f30 = max9;
                                                    i2 = width;
                                                    f22 = f49;
                                                    f24 = M5;
                                                    i4 = 3;
                                                    f25 = 90.0f;
                                                    f31 = f52;
                                                    size = arrayList2.size() - 1;
                                                    while (size >= 0) {
                                                    }
                                                    canvas2.restore();
                                                }
                                                float M8 = this.D0 > 0.5f ? -getTop() : f22 - gl.M(f7);
                                                int saveLayerAlpha = canvas2.saveLayerAlpha(rectF2.left, Math.min(rectF2.top, M8) + f9, rectF2.right, rectF2.bottom + f9, (int) (this.z0 * 255.0f));
                                                float f56 = f9;
                                                canvas2.translate(0.0f, f56);
                                                canvas2.save();
                                                canvas2.clipRect(rectF2.left, M8, rectF2.right, Math.max(this.C0, this.F0) + f22 + gl.M(6.0f));
                                                canvas2.translate(f31, f22 - this.D0);
                                                float f57 = this.c1;
                                                if (f57 >= 0.999f || this.n0 == null) {
                                                    f23 = f31;
                                                    f32 = M8;
                                                    i3 = -1;
                                                    i6 = saveLayerAlpha;
                                                } else {
                                                    float f58 = (1.0f - f57) * (this.h0 ? 0.9f : 0.85f);
                                                    Object obj = this.e0;
                                                    TextPaint textPaint2 = this.d;
                                                    if (obj == null || Build.VERSION.SDK_INT < i || !canvas2.isHardwareAccelerated()) {
                                                        f23 = f31;
                                                        f32 = M8;
                                                        i3 = -1;
                                                        i6 = saveLayerAlpha;
                                                        textPaint2.setShader(null);
                                                        textPaint2.setColor(etb.p1((1.0f - this.c1) * (this.h0 ? 0.42f : 0.36f), this.i0));
                                                        this.n0.draw(canvas2);
                                                    } else {
                                                        float f59 = -f31;
                                                        float f60 = f31;
                                                        i6 = saveLayerAlpha;
                                                        f23 = f60;
                                                        int saveLayer2 = canvas.saveLayer(f59, (this.D0 - f22) - f56, getWidth() - f31, ((this.D0 - f22) - f56) + getHeight(), null);
                                                        textPaint2.setShader(null);
                                                        textPaint2.setColor(-1);
                                                        textPaint2.setAlpha((int) (f58 * 255.0f));
                                                        this.n0.draw(canvas);
                                                        if (this.c0 == null || this.b0 != this.h0) {
                                                            this.b0 = this.h0;
                                                            ColorMatrix colorMatrix = new ColorMatrix();
                                                            colorMatrix.setSaturation(2.2f);
                                                            if (this.h0) {
                                                                f34 = 1.45f;
                                                                f33 = 72.0f;
                                                            } else {
                                                                f33 = -4.0f;
                                                                f34 = 0.5f;
                                                            }
                                                            float[] fArr2 = new float[20];
                                                            fArr2[0] = f34;
                                                            fArr2[1] = 0.0f;
                                                            fArr2[2] = 0.0f;
                                                            fArr2[i4] = 0.0f;
                                                            fArr2[4] = f33;
                                                            fArr2[5] = 0.0f;
                                                            fArr2[6] = f34;
                                                            fArr2[7] = 0.0f;
                                                            fArr2[8] = 0.0f;
                                                            fArr2[9] = f33;
                                                            fArr2[10] = 0.0f;
                                                            fArr2[11] = 0.0f;
                                                            fArr2[12] = f34;
                                                            fArr2[13] = 0.0f;
                                                            fArr2[14] = f33;
                                                            fArr2[15] = 0.0f;
                                                            fArr2[16] = 0.0f;
                                                            fArr2[17] = 0.0f;
                                                            fArr2[18] = 1.0f;
                                                            fArr2[19] = 0.0f;
                                                            colorMatrix.postConcat(new ColorMatrix(fArr2));
                                                            Paint paint5 = new Paint();
                                                            this.c0 = paint5;
                                                            paint5.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                                                            this.c0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                                                        }
                                                        i3 = -1;
                                                        canvas2 = canvas;
                                                        int saveLayer3 = canvas2.saveLayer(f59, (this.D0 - f22) - f56, getWidth() - f23, ((this.D0 - f22) - f56) + getHeight(), this.c0);
                                                        canvas2.save();
                                                        canvas2.translate(f59, (this.D0 - f22) - f56);
                                                        float f61 = f7;
                                                        canvas2.scale(f61, f61);
                                                        RenderNode g3 = cn0.g(this.e0);
                                                        RenderNode g4 = cn0.g(this.d0);
                                                        if (g4 == null) {
                                                            g4 = new RenderNode("VoiceLiveListen");
                                                            this.d0 = g4;
                                                            f32 = M8;
                                                            g4.setRenderEffect(RenderEffect.createBlurEffect(gl.M(f25) * 0.25f, gl.M(24.0f) * 0.25f, Shader.TileMode.CLAMP));
                                                        } else {
                                                            f32 = M8;
                                                        }
                                                        g4.setPosition(0, 0, g3.getWidth(), g3.getHeight());
                                                        try {
                                                            g4.beginRecording(g3.getWidth(), g3.getHeight()).drawRenderNode(g3);
                                                            g4.endRecording();
                                                            canvas2.drawRenderNode(g4);
                                                            canvas2.restore();
                                                            canvas2.restoreToCount(saveLayer3);
                                                            canvas2.restoreToCount(saveLayer2);
                                                        } finally {
                                                        }
                                                    }
                                                }
                                                if (this.A1) {
                                                    float max11 = Math.max(gl.M(140.0f), this.o0 * 0.45f);
                                                    float g5 = pp1.g(max11, 2.0f, this.o0, ((uptimeMillis - this.C1) % 1300) / 1300.0f, -max11);
                                                    float[] fArr3 = new float[i4];
                                                    // fill-array-data instruction
                                                    fArr3[0] = 0.0f;
                                                    fArr3[1] = 0.5f;
                                                    fArr3[2] = 1.0f;
                                                    textPaint.setShader(new LinearGradient(g5, 0.0f, g5 + max11, 0.0f, new int[]{this.i0, etb.p1(1.0f, Y1), this.i0}, fArr3, Shader.TileMode.CLAMP));
                                                }
                                                StaticLayout staticLayout4 = this.m0;
                                                if (staticLayout4 != null) {
                                                    staticLayout4.draw(canvas2);
                                                }
                                                if (this.A1) {
                                                    textPaint.setShader(null);
                                                }
                                                if (z6) {
                                                    StaticLayout staticLayout5 = this.m0;
                                                    int i13 = Y1;
                                                    float k = k(this.b1, max3, this.a1 ? 1.0f : 0.0f, f6);
                                                    this.b1 = k;
                                                    if (staticLayout5 != null && k >= f20) {
                                                        float lineRight = staticLayout5.getLineRight(staticLayout5.getLineCount() - 1) + gl.M(10.0f);
                                                        float lineBaseline = staticLayout5.getLineBaseline(r4) - (textPaint.getTextSize() * 0.34f);
                                                        this.W0 = lineRight;
                                                        this.X0 = lineBaseline;
                                                        float f62 = this.Z0;
                                                        float f63 = this.Y0;
                                                        this.Z0 = k(f62, max3, f63, f63 > f62 ? 60.0f : 220.0f);
                                                        float O = gl.O(2.2f);
                                                        float O2 = gl.O(2.0f);
                                                        float f64 = uptimeMillis / 1000.0f;
                                                        Paint paint6 = this.x;
                                                        paint6.setColor(i13);
                                                        paint6.setAlpha((int) (Color.alpha(i13) * this.b1 * 1.0f));
                                                        int i14 = 0;
                                                        while (i14 < 3) {
                                                            double d = f64 * 2.0f * 3.141592653589793d;
                                                            long j4 = uptimeMillis;
                                                            double d2 = i14;
                                                            float S1 = gl.S1(0.4f, 1.0f, this.b1) * gl.V1(b((((((((float) Math.sin((1.9d * d2) + (1.6d * d))) * 0.5f) + 0.5f) * 0.55f) + 0.45f) * this.Z0) + (((float) Math.sin((1.3d * d2) + (d * 0.7d))) * 0.1f) + 0.16f), gl.M(2.5f), gl.M(10.5f));
                                                            float u = nm9.u(O, O2, i14, this.W0);
                                                            RectF rectF3 = gl.P;
                                                            float f65 = this.X0;
                                                            float f66 = S1 / 2.0f;
                                                            float f67 = O;
                                                            rectF3.set(u, f65 - f66, u + f67, f65 + f66);
                                                            float f68 = f67 / 2.0f;
                                                            canvas2.drawRoundRect(rectF3, f68, f68, paint6);
                                                            i14++;
                                                            O = f67;
                                                            uptimeMillis = j4;
                                                        }
                                                    }
                                                }
                                                j = uptimeMillis;
                                                canvas2.restore();
                                                float f69 = this.D0;
                                                if (f69 > 0.5f) {
                                                    f(canvas2, rectF2.left, f32, rectF2.right, f22 + gl.M(30.0f), false, Math.min(1.0f, f69 / gl.M(40.0f)));
                                                }
                                                if (!this.V0) {
                                                    float f70 = f30 - this.D0;
                                                    if (f70 > 0.5f) {
                                                        canvas2 = canvas;
                                                        f(canvas2, rectF2.left, (f22 + this.C0) - gl.M(28.0f), rectF2.right, f22 + this.C0 + gl.M(6.0f), true, Math.min(1.0f, f70 / gl.M(28.0f)));
                                                        canvas2.restoreToCount(i6);
                                                    }
                                                }
                                                canvas2 = canvas;
                                                canvas2.restoreToCount(i6);
                                            }
                                            min2 = Math.min(f22 + this.C0 + M4, f12);
                                            if (min2 >= f12 - gl.M(1.0f)) {
                                                this.M0 = true;
                                            }
                                            if (!this.M0) {
                                                f12 = min2;
                                            }
                                            boolean z8 = this.E1 == null || j - this.D1 < 600;
                                            f26 = this.K0;
                                            if (f26 >= 0.0f || this.B0 || !z8) {
                                                f27 = f25;
                                            } else {
                                                f27 = f25;
                                                f12 = k(f26, max3, f12, f27);
                                            }
                                            this.K0 = f12;
                                            this.L0 = false;
                                            float f71 = max3;
                                            h(f12, M3, f71, i2, canvas2, z6);
                                            float M9 = f23 - gl.M(2.0f);
                                            float max12 = Math.max(f24, (f22 - gl.M(12.0f)) - gl.M(36.0f));
                                            this.P = k(this.P, f71, this.O == null ? 1.0f : 0.0f, f27);
                                            str = this.O;
                                            if (str == null) {
                                                str = this.N;
                                            }
                                            float measureText = this.e.measureText(str);
                                            f28 = this.Q;
                                            if (f28 > 0.0f) {
                                                measureText = k(f28, f71, measureText, 110.0f);
                                            }
                                            this.Q = measureText;
                                            float M10 = gl.M(36.0f);
                                            float M11 = gl.M(10.0f) + M9 + gl.M(20.0f) + gl.M(6.0f) + this.Q + gl.M(12.0f);
                                            float f72 = M10 + max12;
                                            RectF rectF4 = this.R;
                                            rectF4.set(M9, max12, gl.M(1.0f) + M11 + gl.M(8.0f) + gl.M(20.0f) + gl.M(9.0f), f72);
                                            this.S.set(M9, max12, M11, f72);
                                            this.T.set(M11, max12, rectF4.right, f72);
                                            f29 = this.z0;
                                            if (f29 > 0.001f) {
                                                etcVar = this;
                                            } else {
                                                int i15 = this.h0 ? i3 : this.i0;
                                                xo3.b(canvas, this.a0, M9, max12 - gl.M(8.0f), i15, this.h0, f29);
                                                Canvas canvas3 = canvas;
                                                int i16 = i15;
                                                float[] fArr4 = this.n1;
                                                float max13 = Math.max(fArr4[4], fArr4[c]);
                                                canvas3.save();
                                                canvas3.translate(0.0f, (1.0f - this.z0) * (-gl.M(6.0f)));
                                                if (this.W) {
                                                    j(canvas3, rectF4, i16, f29);
                                                    etcVar = this;
                                                } else {
                                                    float f73 = 1.0f - (0.04f * max13);
                                                    canvas3.scale(f73, f73, rectF4.centerX(), rectF4.centerY());
                                                    float f74 = this.U1;
                                                    float f75 = this.k1;
                                                    RectF rectF5 = this.K1;
                                                    RectF rectF6 = this.f1;
                                                    rectF5.set(rectF6);
                                                    this.U1 = 1.0f;
                                                    this.k1 = 0.0f;
                                                    rectF6.set(rectF4);
                                                    etcVar = this;
                                                    etcVar.g(max13, f29, f73, canvas3, rectF4);
                                                    canvas3 = canvas3;
                                                    etcVar.U1 = f74;
                                                    etcVar.k1 = f75;
                                                    rectF6.set(rectF5);
                                                    etcVar.j(canvas3, rectF4, i16, f29);
                                                }
                                                canvas3.restore();
                                            }
                                            etcVar.B0 = false;
                                            etcVar.invalidate();
                                        }
                                    } else {
                                        f20 = 0.01f;
                                    }
                                    f21 = 0.0f;
                                    if (this.D0 >= max9 - gl.M(6.0f)) {
                                        this.V0 = true;
                                        this.E0 = f21;
                                    }
                                    this.D0 = Math.max(f21, Math.min(max10, this.D0));
                                    float c42 = (width - (c(width) * f44)) + f16 + gl.M(12.0f);
                                    float M62 = this.C0 + f49 + gl.M(8.0f);
                                    RectF rectF22 = this.e1;
                                    rectF22.set(f16 - gl.M(12.0f), f49 - gl.M(8.0f), c42, M62);
                                    if (this.z0 > 0.001f) {
                                    }
                                    j = uptimeMillis;
                                    i2 = width;
                                    f22 = f49;
                                    f23 = f16;
                                    f24 = M5;
                                    i3 = -1;
                                    c = 5;
                                    f25 = 90.0f;
                                    min2 = Math.min(f22 + this.C0 + M4, f12);
                                    if (min2 >= f12 - gl.M(1.0f)) {
                                    }
                                    if (!this.M0) {
                                    }
                                    if (this.E1 == null) {
                                    }
                                    f26 = this.K0;
                                    if (f26 >= 0.0f) {
                                    }
                                    f27 = f25;
                                    this.K0 = f12;
                                    this.L0 = false;
                                    float f712 = max3;
                                    h(f12, M3, f712, i2, canvas2, z6);
                                    float M92 = f23 - gl.M(2.0f);
                                    float max122 = Math.max(f24, (f22 - gl.M(12.0f)) - gl.M(36.0f));
                                    this.P = k(this.P, f712, this.O == null ? 1.0f : 0.0f, f27);
                                    str = this.O;
                                    if (str == null) {
                                    }
                                    float measureText2 = this.e.measureText(str);
                                    f28 = this.Q;
                                    if (f28 > 0.0f) {
                                    }
                                    this.Q = measureText2;
                                    float M102 = gl.M(36.0f);
                                    float M112 = gl.M(10.0f) + M92 + gl.M(20.0f) + gl.M(6.0f) + this.Q + gl.M(12.0f);
                                    float f722 = M102 + max122;
                                    RectF rectF42 = this.R;
                                    rectF42.set(M92, max122, gl.M(1.0f) + M112 + gl.M(8.0f) + gl.M(20.0f) + gl.M(9.0f), f722);
                                    this.S.set(M92, max122, M112, f722);
                                    this.T.set(M112, max122, rectF42.right, f722);
                                    f29 = this.z0;
                                    if (f29 > 0.001f) {
                                    }
                                    etcVar.B0 = false;
                                    etcVar.invalidate();
                                }
                                f20 = 0.01f;
                                f21 = 0.0f;
                                this.D0 = Math.max(f21, Math.min(max10, this.D0));
                                float c422 = (width - (c(width) * f44)) + f16 + gl.M(12.0f);
                                float M622 = this.C0 + f49 + gl.M(8.0f);
                                RectF rectF222 = this.e1;
                                rectF222.set(f16 - gl.M(12.0f), f49 - gl.M(8.0f), c422, M622);
                                if (this.z0 > 0.001f) {
                                }
                                j = uptimeMillis;
                                i2 = width;
                                f22 = f49;
                                f23 = f16;
                                f24 = M5;
                                i3 = -1;
                                c = 5;
                                f25 = 90.0f;
                                min2 = Math.min(f22 + this.C0 + M4, f12);
                                if (min2 >= f12 - gl.M(1.0f)) {
                                }
                                if (!this.M0) {
                                }
                                if (this.E1 == null) {
                                }
                                f26 = this.K0;
                                if (f26 >= 0.0f) {
                                }
                                f27 = f25;
                                this.K0 = f12;
                                this.L0 = false;
                                float f7122 = max3;
                                h(f12, M3, f7122, i2, canvas2, z6);
                                float M922 = f23 - gl.M(2.0f);
                                float max1222 = Math.max(f24, (f22 - gl.M(12.0f)) - gl.M(36.0f));
                                this.P = k(this.P, f7122, this.O == null ? 1.0f : 0.0f, f27);
                                str = this.O;
                                if (str == null) {
                                }
                                float measureText22 = this.e.measureText(str);
                                f28 = this.Q;
                                if (f28 > 0.0f) {
                                }
                                this.Q = measureText22;
                                float M1022 = gl.M(36.0f);
                                float M1122 = gl.M(10.0f) + M922 + gl.M(20.0f) + gl.M(6.0f) + this.Q + gl.M(12.0f);
                                float f7222 = M1022 + max1222;
                                RectF rectF422 = this.R;
                                rectF422.set(M922, max1222, gl.M(1.0f) + M1122 + gl.M(8.0f) + gl.M(20.0f) + gl.M(9.0f), f7222);
                                this.S.set(M922, max1222, M1122, f7222);
                                this.T.set(M1122, max1222, rectF422.right, f7222);
                                f29 = this.z0;
                                if (f29 > 0.001f) {
                                }
                                etcVar.B0 = false;
                                etcVar.invalidate();
                            }
                        }
                        f16 = c3;
                        f17 = max7;
                        if (!this.M0) {
                        }
                        f18 = this.H0;
                        if (f18 >= 0.0f) {
                        }
                        this.H0 = max8;
                        if (!this.B0) {
                            f35 = this.I0;
                            if (f35 >= 0.0f) {
                            }
                        }
                        float f492 = max8;
                        this.I0 = f492;
                        max = Math.max(this.F0, Math.min(height, Math.max(gl.M(64.0f), min - this.H0)));
                        this.F0 = max;
                        if (this.B0) {
                        }
                        this.C0 = max;
                        f19 = max;
                        float max92 = Math.max(0.0f, height - f19);
                        textSize = textPaint.getTextSize() * 1.35f;
                        max2 = Math.max(0.0f, height - max);
                        if (uptimeMillis - this.S0 >= 900) {
                        }
                        if (this.V0) {
                            max2 = psb.f(max2, textSize, this.G0, max2);
                        }
                        this.G0 = max2;
                        float max102 = Math.max(max92, max2);
                        if (!this.V0) {
                        }
                        f20 = 0.01f;
                        f21 = 0.0f;
                        this.D0 = Math.max(f21, Math.min(max102, this.D0));
                        float c4222 = (width - (c(width) * f44)) + f16 + gl.M(12.0f);
                        float M6222 = this.C0 + f492 + gl.M(8.0f);
                        RectF rectF2222 = this.e1;
                        rectF2222.set(f16 - gl.M(12.0f), f492 - gl.M(8.0f), c4222, M6222);
                        if (this.z0 > 0.001f) {
                        }
                        j = uptimeMillis;
                        i2 = width;
                        f22 = f492;
                        f23 = f16;
                        f24 = M5;
                        i3 = -1;
                        c = 5;
                        f25 = 90.0f;
                        min2 = Math.min(f22 + this.C0 + M4, f12);
                        if (min2 >= f12 - gl.M(1.0f)) {
                        }
                        if (!this.M0) {
                        }
                        if (this.E1 == null) {
                        }
                        f26 = this.K0;
                        if (f26 >= 0.0f) {
                        }
                        f27 = f25;
                        this.K0 = f12;
                        this.L0 = false;
                        float f71222 = max3;
                        h(f12, M3, f71222, i2, canvas2, z6);
                        float M9222 = f23 - gl.M(2.0f);
                        float max12222 = Math.max(f24, (f22 - gl.M(12.0f)) - gl.M(36.0f));
                        this.P = k(this.P, f71222, this.O == null ? 1.0f : 0.0f, f27);
                        str = this.O;
                        if (str == null) {
                        }
                        float measureText222 = this.e.measureText(str);
                        f28 = this.Q;
                        if (f28 > 0.0f) {
                        }
                        this.Q = measureText222;
                        float M10222 = gl.M(36.0f);
                        float M11222 = gl.M(10.0f) + M9222 + gl.M(20.0f) + gl.M(6.0f) + this.Q + gl.M(12.0f);
                        float f72222 = M10222 + max12222;
                        RectF rectF4222 = this.R;
                        rectF4222.set(M9222, max12222, gl.M(1.0f) + M11222 + gl.M(8.0f) + gl.M(20.0f) + gl.M(9.0f), f72222);
                        this.S.set(M9222, max12222, M11222, f72222);
                        this.T.set(M11222, max12222, rectF4222.right, f72222);
                        f29 = this.z0;
                        if (f29 > 0.001f) {
                        }
                        etcVar.B0 = false;
                        etcVar.invalidate();
                    }
                }
                f12 = f46;
                this.R0 = f12;
                min = Math.min(f45, f12 - M4);
                f13 = this.O0;
                textPaint = this.c;
                if (f13 <= f11) {
                    StaticLayout a4 = a("A\nA", textPaint);
                    StaticLayout a32 = a("A", textPaint);
                    this.O0 = a4.getLineTop(1) - a4.getLineTop(0);
                    this.P0 = a32.getHeight();
                }
                f14 = this.O0;
                if (f14 <= 0.0f) {
                }
                f15 = this.P0;
                if (f15 <= 0.0f) {
                }
                if (f14 > 0.0f) {
                }
                f16 = c3;
                f17 = max7;
                if (!this.M0) {
                }
                f18 = this.H0;
                if (f18 >= 0.0f) {
                }
                this.H0 = max8;
                if (!this.B0) {
                }
                float f4922 = max8;
                this.I0 = f4922;
                max = Math.max(this.F0, Math.min(height, Math.max(gl.M(64.0f), min - this.H0)));
                this.F0 = max;
                if (this.B0) {
                }
                this.C0 = max;
                f19 = max;
                float max922 = Math.max(0.0f, height - f19);
                textSize = textPaint.getTextSize() * 1.35f;
                max2 = Math.max(0.0f, height - max);
                if (uptimeMillis - this.S0 >= 900) {
                }
                if (this.V0) {
                }
                this.G0 = max2;
                float max1022 = Math.max(max922, max2);
                if (!this.V0) {
                }
                f20 = 0.01f;
                f21 = 0.0f;
                this.D0 = Math.max(f21, Math.min(max1022, this.D0));
                float c42222 = (width - (c(width) * f44)) + f16 + gl.M(12.0f);
                float M62222 = this.C0 + f4922 + gl.M(8.0f);
                RectF rectF22222 = this.e1;
                rectF22222.set(f16 - gl.M(12.0f), f4922 - gl.M(8.0f), c42222, M62222);
                if (this.z0 > 0.001f) {
                }
                j = uptimeMillis;
                i2 = width;
                f22 = f4922;
                f23 = f16;
                f24 = M5;
                i3 = -1;
                c = 5;
                f25 = 90.0f;
                min2 = Math.min(f22 + this.C0 + M4, f12);
                if (min2 >= f12 - gl.M(1.0f)) {
                }
                if (!this.M0) {
                }
                if (this.E1 == null) {
                }
                f26 = this.K0;
                if (f26 >= 0.0f) {
                }
                f27 = f25;
                this.K0 = f12;
                this.L0 = false;
                float f712222 = max3;
                h(f12, M3, f712222, i2, canvas2, z6);
                float M92222 = f23 - gl.M(2.0f);
                float max122222 = Math.max(f24, (f22 - gl.M(12.0f)) - gl.M(36.0f));
                this.P = k(this.P, f712222, this.O == null ? 1.0f : 0.0f, f27);
                str = this.O;
                if (str == null) {
                }
                float measureText2222 = this.e.measureText(str);
                f28 = this.Q;
                if (f28 > 0.0f) {
                }
                this.Q = measureText2222;
                float M102222 = gl.M(36.0f);
                float M112222 = gl.M(10.0f) + M92222 + gl.M(20.0f) + gl.M(6.0f) + this.Q + gl.M(12.0f);
                float f722222 = M102222 + max122222;
                RectF rectF42222 = this.R;
                rectF42222.set(M92222, max122222, gl.M(1.0f) + M112222 + gl.M(8.0f) + gl.M(20.0f) + gl.M(9.0f), f722222);
                this.S.set(M92222, max122222, M112222, f722222);
                this.T.set(M112222, max122222, rectF42222.right, f722222);
                f29 = this.z0;
                if (f29 > 0.001f) {
                }
                etcVar.B0 = false;
                etcVar.invalidate();
            }
        } else {
            f = 16.0f;
            long j5 = uptimeMillis - this.t0;
            float interpolation = X1.getInterpolation(b(j5 / 200.0f));
            this.y0 = (1.0f - q53Var.getInterpolation(b((j5 - 40) / 300.0f))) * this.v0;
            float f76 = 1.0f - interpolation;
            this.z0 = this.w0 * f76;
            this.A0 = this.x0 * f76;
            f2 = (-gl.M(6.0f)) * interpolation;
            this.k1 = gl.M(6.0f) * interpolation;
            if (j5 >= 340) {
                this.A0 = 0.0f;
                this.z0 = 0.0f;
                this.y0 = 0.0f;
                if (this.r0) {
                    return;
                }
                this.r0 = true;
                gl.d3(new lpc(this, (byte) 13));
                return;
            }
        }
        z = true;
        f3 = f2;
        this.l1 = gl.S1(0.92f, 1.0f, this.A0);
        f4 = this.y0;
        float f392 = 1.0f;
        if (f4 <= 0.001f) {
        }
        if (this.d1 < 0) {
        }
        float c32 = c(width);
        float M32 = gl.M(36.0f);
        float M42 = gl.M(f);
        float f432 = height2;
        btc btcVar2 = this.a;
        float f442 = f5;
        ChatActivityEnterView chatActivityEnterView4 = btcVar2.b.a;
        chatActivityEnterView4.getLocationInWindow(new int[2]);
        chatActivityEnterView4.b2.getLocationInWindow(new int[2]);
        float min32 = Math.min(f432, (r12[1] - r15[1]) - getTop()) - gl.M(18.0f);
        if (this.m0 == null) {
        }
        this.c1 = k(this.c1, max3, !z5 ? 1.0f : 0.0f, 60.0f);
        if (!z5) {
        }
        height = staticLayout == null ? staticLayout.getHeight() : gl.M(30.0f);
        float M52 = gl.M(8.0f) + Math.max(0, gl.m - this.d1);
        M = gl.M(36.0f) + M52 + gl.M(12.0f);
        float f452 = (min32 - M32) - M42;
        boolean z62 = z5;
        float max72 = Math.max(M, ((Math.max(0.0f, f452 - M) * 0.3f) + M) - gl.M(36.0f));
        ChatActivityEnterView chatActivityEnterView22 = btcVar2.b.a;
        lVar = chatActivityEnterView22.D2;
        RectF rectF7 = chatActivityEnterView22.G4;
        if (lVar == null) {
        }
        f9 = f3;
        staticLayout2 = staticLayout;
        f10 = f8;
        top = f10 - getTop();
        if (this.N0) {
        }
        ChatActivityEnterView chatActivityEnterView32 = btcVar2.b.a;
        chatActivityEnterView32.getLocationInWindow(new int[2]);
        chatActivityEnterView32.b2.getLocationInWindow(new int[2]);
        top = Math.min(f432, (r7[1] - r12[1]) - getTop()) - gl.M(42.0f);
        float f462 = top - (M32 / f442);
        if (this.Q0) {
        }
        f11 = 0.0f;
        f12 = f462;
        this.R0 = f12;
        min = Math.min(f452, f12 - M42);
        f13 = this.O0;
        textPaint = this.c;
        if (f13 <= f11) {
        }
        f14 = this.O0;
        if (f14 <= 0.0f) {
        }
        f15 = this.P0;
        if (f15 <= 0.0f) {
        }
        if (f14 > 0.0f) {
        }
        f16 = c32;
        f17 = max72;
        if (!this.M0) {
        }
        f18 = this.H0;
        if (f18 >= 0.0f) {
        }
        this.H0 = max8;
        if (!this.B0) {
        }
        float f49222 = max8;
        this.I0 = f49222;
        max = Math.max(this.F0, Math.min(height, Math.max(gl.M(64.0f), min - this.H0)));
        this.F0 = max;
        if (this.B0) {
        }
        this.C0 = max;
        f19 = max;
        float max9222 = Math.max(0.0f, height - f19);
        textSize = textPaint.getTextSize() * 1.35f;
        max2 = Math.max(0.0f, height - max);
        if (uptimeMillis - this.S0 >= 900) {
        }
        if (this.V0) {
        }
        this.G0 = max2;
        float max10222 = Math.max(max9222, max2);
        if (!this.V0) {
        }
        f20 = 0.01f;
        f21 = 0.0f;
        this.D0 = Math.max(f21, Math.min(max10222, this.D0));
        float c422222 = (width - (c(width) * f442)) + f16 + gl.M(12.0f);
        float M622222 = this.C0 + f49222 + gl.M(8.0f);
        RectF rectF222222 = this.e1;
        rectF222222.set(f16 - gl.M(12.0f), f49222 - gl.M(8.0f), c422222, M622222);
        if (this.z0 > 0.001f) {
        }
        j = uptimeMillis;
        i2 = width;
        f22 = f49222;
        f23 = f16;
        f24 = M52;
        i3 = -1;
        c = 5;
        f25 = 90.0f;
        min2 = Math.min(f22 + this.C0 + M42, f12);
        if (min2 >= f12 - gl.M(1.0f)) {
        }
        if (!this.M0) {
        }
        if (this.E1 == null) {
        }
        f26 = this.K0;
        if (f26 >= 0.0f) {
        }
        f27 = f25;
        this.K0 = f12;
        this.L0 = false;
        float f7122222 = max3;
        h(f12, M32, f7122222, i2, canvas2, z62);
        float M922222 = f23 - gl.M(2.0f);
        float max1222222 = Math.max(f24, (f22 - gl.M(12.0f)) - gl.M(36.0f));
        this.P = k(this.P, f7122222, this.O == null ? 1.0f : 0.0f, f27);
        str = this.O;
        if (str == null) {
        }
        float measureText22222 = this.e.measureText(str);
        f28 = this.Q;
        if (f28 > 0.0f) {
        }
        this.Q = measureText22222;
        float M1022222 = gl.M(36.0f);
        float M1122222 = gl.M(10.0f) + M922222 + gl.M(20.0f) + gl.M(6.0f) + this.Q + gl.M(12.0f);
        float f7222222 = M1022222 + max1222222;
        RectF rectF422222 = this.R;
        rectF422222.set(M922222, max1222222, gl.M(1.0f) + M1122222 + gl.M(8.0f) + gl.M(20.0f) + gl.M(9.0f), f7222222);
        this.S.set(M922222, max1222222, M1122222, f7222222);
        this.T.set(M1122222, max1222222, rectF422222.right, f7222222);
        f29 = this.z0;
        if (f29 > 0.001f) {
        }
        etcVar.B0 = false;
        etcVar.invalidate();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int c = (int) ((i - (c(i) * 2.0f)) - gl.M(28.0f));
        if (c != this.o0 && c > 0) {
            this.o0 = c;
            this.P0 = 0.0f;
            this.O0 = 0.0f;
            this.n0 = a(this.M, this.d);
            q();
        }
        this.d1 = -1;
        if (getParent() instanceof View) {
            View view = (View) getParent();
            StringBuilder sb = new StringBuilder("overlay bounds top=");
            sb.append(getTop());
            sb.append(" h=");
            sb.append(i2);
            sb.append(" parent h=");
            sb.append(view.getHeight());
            et2.w(sb, (getTop() == 0 && i2 == view.getHeight()) ? " (full-screen ok)" : "  ← NOT full-screen: a strip stays unblurred", "VoiceLive");
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        boolean z = false;
        if (!this.q0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.r1 = x;
            this.t1 = y;
            this.s1 = y;
            this.v1 = false;
            boolean isEmpty = this.l0.trim().isEmpty();
            int o = o(x, y);
            this.m1 = o;
            if (o < 0) {
                int n = isEmpty ? -1 : n(x, y);
                this.m1 = n;
                o = n;
            }
            if (o < 0 && this.e1.contains(x, y)) {
                z = true;
            }
            this.u1 = z;
            if (z) {
                VelocityTracker velocityTracker2 = this.w1;
                if (velocityTracker2 == null) {
                    velocityTracker2 = VelocityTracker.obtain();
                    this.w1 = velocityTracker2;
                }
                velocityTracker2.clear();
                this.w1.addMovement(motionEvent);
                this.E0 = 0.0f;
            }
            invalidate();
            return true;
        }
        if (actionMasked == 1) {
            int i = this.m1;
            this.m1 = -1;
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
                    post(new xh7((Object) this, i, (byte) 27));
                }
            }
            if (this.u1 && this.v1 && (velocityTracker = this.w1) != null) {
                velocityTracker.addMovement(motionEvent);
                this.w1.computeCurrentVelocity(1);
                this.E0 = -this.w1.getYVelocity();
            }
            this.v1 = false;
            this.u1 = false;
            invalidate();
            return true;
        }
        if (actionMasked != 2) {
            if (actionMasked != 3) {
                return true;
            }
            this.m1 = -1;
            this.v1 = false;
            this.u1 = false;
            invalidate();
            return true;
        }
        int i2 = this.m1;
        int i3 = this.x1;
        if (i2 >= 0) {
            int o3 = o(x, y);
            if (o3 < 0) {
                o3 = n(x, y);
            }
            if (o3 != this.m1 && Math.hypot(x - this.r1, y - this.s1) > i3) {
                this.m1 = -1;
            }
        }
        if (this.u1) {
            this.w1.addMovement(motionEvent);
            if (!this.v1 && Math.abs(y - this.s1) > i3) {
                this.v1 = true;
                this.V0 = false;
                this.t1 = y;
            }
            if (this.v1) {
                this.D0 -= y - this.t1;
                this.t1 = y;
            }
        }
        invalidate();
        return true;
    }

    public final void q() {
        if (this.o0 <= 0) {
            return;
        }
        if (this.l0.isEmpty()) {
            this.m0 = null;
            return;
        }
        SpannableString spannableString = new SpannableString(this.l0);
        ArrayList arrayList = this.p0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            dtc dtcVar = (dtc) obj;
            int i2 = dtcVar.b;
            if (i2 > dtcVar.a && i2 <= spannableString.length()) {
                spannableString.setSpan(new mp3(dtcVar, (byte) 2), dtcVar.a, dtcVar.b, 65569);
            }
        }
        int i3 = this.z1;
        if (i3 >= 0 && i3 < spannableString.length()) {
            spannableString.setSpan(new qsc((byte) 1), this.z1, spannableString.length(), 33);
        }
        this.m0 = a(spannableString, this.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(String str) {
        if (str == null) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        StaticLayout staticLayout = this.m0;
        this.E1 = staticLayout;
        this.D1 = uptimeMillis;
        int i = 1;
        if (this.Q0) {
            this.N0 = true;
        }
        float f = this.I0;
        if (f < 0.0f) {
            f = 0.0f;
        }
        this.J0 = f - this.D0;
        this.I0 = -1.0f;
        this.H0 = -1.0f;
        this.F0 = 0.0f;
        this.G0 = 0.0f;
        this.V0 = true;
        this.E0 = 0.0f;
        this.L0 = true;
        if (staticLayout != null) {
            Random random = new Random();
            int i2 = Y1;
            float f2 = 0.45f;
            float f3 = 0.5f;
            int[] iArr = {i2, yn2.f(0.45f, i2, -1), yn2.f(0.5f, Y1, -10493697), -1};
            int i3 = 0;
            while (i3 < this.E1.getLineCount()) {
                float lineLeft = this.E1.getLineLeft(i3);
                float lineRight = this.E1.getLineRight(i3);
                float lineTop = this.E1.getLineTop(i3);
                float lineBottom = this.E1.getLineBottom(i3);
                float f4 = lineRight - lineLeft;
                float f5 = f2;
                float f6 = f3;
                int min = (int) Math.min(140.0f, f4 / gl.M(2.6f));
                int i4 = 0;
                while (i4 < min) {
                    float e = zo8.e(random, f4, lineLeft);
                    float nextFloat = (random.nextFloat() * 0.6f) + 0.2f;
                    int i5 = i;
                    float B = m00.B(e, Math.max(i, this.o0), 520.0f, uptimeMillis);
                    float nextFloat2 = ((random.nextFloat() - f6) * gl.M(36.0f)) / 1000.0f;
                    long j = uptimeMillis;
                    float f7 = (-((random.nextFloat() * gl.M(34.0f)) + gl.M(10.0f))) / 1000.0f;
                    float e2 = zo8.e(random, 380.0f, 480.0f);
                    float f8 = iArr[random.nextInt(4)];
                    float e3 = pp1.e(0.75f, random.nextFloat(), gl.O(f5));
                    float[] fArr = new float[8];
                    fArr[0] = e;
                    fArr[i5] = (nextFloat * (lineBottom - lineTop)) + lineTop;
                    fArr[2] = nextFloat2;
                    fArr[3] = f7;
                    fArr[4] = B;
                    fArr[5] = e2;
                    fArr[6] = f8;
                    fArr[7] = e3;
                    this.F1.add(fArr);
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
        this.l0 = "";
        ArrayList arrayList = this.p0;
        arrayList.clear();
        this.B1 = i;
        setText(str);
        this.B1 = false;
        if (this.m0 != null) {
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                dtc dtcVar = (dtc) obj;
                if (dtcVar.a < this.l0.length()) {
                    dtcVar.c = j2 + ((long) (b((this.m0.getPrimaryHorizontal(Math.max(dtcVar.a, Math.min(dtcVar.b, this.l0.length()) - 1)) + gl.M(60.0f)) / rw6.e(120.0f, this.o0, 1)) * 520.0f)) + 60;
                    dtcVar.d = 0.0f;
                }
            }
        }
        invalidate();
    }

    public final void s() {
        Object obj;
        if (Build.VERSION.SDK_INT >= 29 && (obj = this.e0) != null) {
            cn0.g(obj).discardDisplayList();
        }
        this.e0 = null;
        this.f0 = -1.0f;
    }

    public void setAccent(int i) {
        this.j0 = i | (-16777216);
    }

    public void setBusy(boolean z) {
        if (this.A1 == z) {
            return;
        }
        this.A1 = z;
        this.C1 = SystemClock.uptimeMillis();
        if (!z) {
            this.c.setShader(null);
        }
        invalidate();
    }

    public void setDetected(String[] strArr) {
        this.a0 = strArr;
        invalidate();
    }

    public void setEditMenuProgress(float f) {
        this.R1 = f;
        invalidate();
    }

    public void setEditPillHidden(boolean z) {
        this.Q1 = z;
        if (!z) {
            this.R1 = 0.0f;
            if (this.Q0) {
                this.y1 = null;
            }
            String str = this.y1;
            if (str != null) {
                this.y1 = null;
                setText(str);
            }
        }
        invalidate();
    }

    public void setLanguage(CharSequence charSequence) {
        String charSequence2 = charSequence == null ? null : charSequence.toString();
        this.O = charSequence2;
        if (this.z0 < 0.01f) {
            this.P = charSequence2 != null ? 1.0f : 0.0f;
            this.Q = 0.0f;
        }
        invalidate();
    }

    public void setLanguagePillHidden(boolean z) {
        this.W = z;
        invalidate();
    }

    public void setLevel(float f) {
        this.Y0 = Math.max(0.0f, Math.min(1.0f, f));
    }

    public void setListening(boolean z) {
        this.a1 = z;
        invalidate();
    }

    public void setPlaceholder(String str) {
        if (str == null) {
            str = this.L;
        }
        if (str.equals(this.M)) {
            return;
        }
        this.M = str;
        if (this.o0 > 0) {
            this.n0 = a(str, this.d);
        }
        invalidate();
    }

    public void setReview(boolean z) {
        this.Q0 = z;
        invalidate();
    }

    public void setStyleIcon(Drawable drawable) {
        Drawable drawable2 = this.K;
        if (drawable2 instanceof vl) {
            ((vl) drawable2).o(this);
        }
        this.K = drawable;
        if (drawable instanceof vl) {
            ((vl) drawable).b(this);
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
        if (i3 != this.z1) {
            this.z1 = i3;
            if (str3.equals(this.l0) && !this.Q1) {
                q();
                invalidate();
            }
        }
        if (this.Q1) {
            this.y1 = str3;
            return;
        }
        if (str3.equals(this.l0)) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        String str4 = this.l0;
        int min2 = Math.min(str4.length(), str3.length());
        int i4 = 0;
        while (i4 < min2 && str4.charAt(i4) == str3.charAt(i4)) {
            i4++;
        }
        ArrayList arrayList2 = this.p0;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            dtc dtcVar = (dtc) arrayList2.get(size);
            if (dtcVar.a >= i4 || uptimeMillis - dtcVar.c > 1950) {
                arrayList2.remove(size);
            } else if (dtcVar.b > i4) {
                dtcVar.b = i4;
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
            dtc dtcVar2 = new dtc();
            dtcVar2.a = i4;
            dtcVar2.b = i6;
            if (this.B1) {
                z = z2;
                min = (i5 * 28) + 200 + uptimeMillis;
            } else {
                z = z2;
                min = (Math.min(i5, 5) * 45) + uptimeMillis;
            }
            dtcVar2.c = min;
            dtcVar2.d = 0.0f;
            if (this.B1 || i4 >= str4.length()) {
                str2 = str4;
                arrayList = arrayList3;
                z2 = z;
            } else {
                dtcVar2.d = 1.0f;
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
                                dtc dtcVar3 = (dtc) obj;
                                arrayList = arrayList3;
                                int i10 = dtcVar3.a;
                                if (i10 <= i4) {
                                    i2 = i9;
                                    if (i4 < Math.max(dtcVar3.b, i10 + 1)) {
                                        j = dtcVar3.c;
                                        break;
                                    }
                                } else {
                                    i2 = i9;
                                }
                                arrayList3 = arrayList;
                                str4 = str2;
                                i8 = i2;
                            }
                            dtcVar2.c = j;
                        } else {
                            str2 = str4;
                            arrayList = arrayList3;
                            dtcVar2.c = uptimeMillis;
                        }
                    }
                }
                z2 = z;
                if (z2) {
                }
            }
            arrayList2.add(dtcVar2);
            i5++;
            i4 = i6;
            arrayList3 = arrayList;
            str4 = str2;
        }
        this.l0 = str3;
        this.S0 = uptimeMillis;
        q();
        invalidate();
    }
}
