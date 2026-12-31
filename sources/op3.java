// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class op3 extends FrameLayout {
    public static TextPaint N0;
    public static Paint O0;
    public final wo A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public float E0;
    public final un F0;
    public final un G0;
    public final Paint H;
    public final un H0;
    public final Paint I;
    public String[] I0;
    public final Paint J;
    public final un J0;
    private final Path K;
    public d05 K0;
    public cn0 L;
    public final un L0;
    public cn0 M;
    public cn0 N;
    public cn0 O;
    public final RectF P;
    public final RectF Q;
    public final RectF R;
    public final RectF S;
    public final RectF T;
    public final RectF U;
    public final int[] V;
    public boolean W;
    public final xo3 a;
    public boolean a0;
    public final wue b;
    public boolean b0;
    public final View c;
    public final un c0;
    public final View d;
    public final un d0;
    public final sd e;
    public final un e0;
    public final Drawable f;
    public final un f0;
    public final un g0;
    public final Drawable h;
    public final un h0;
    public final un i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public int m0;
    public final Drawable n;
    public int n0;
    public float o0;
    public float p0;
    public boolean q0;
    public final Drawable r;
    public final RectF r0;
    public final wo s;
    public float s0;
    private final Path t0;
    public boolean u0;
    public final un v0;
    public final Paint w;
    public final Paint w0;
    public final Paint x;
    public long x0;
    public final Paint y;
    public final un y0;
    public final String z0;
    public static final t43 M0 = new t43(0.34d, 1.32d, 0.5d, 1.0d);
    public static final RectF P0 = new RectF();
    public static final float Q0 = pm.M(36.0f);
    public static final float R0 = pm.M(8.0f);

    public op3(Context context, wue wueVar, xo3 xo3Var) {
        super(context);
        this.w = new Paint(1);
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Paint(1);
        this.H = new Paint(1);
        new Paint(1);
        this.I = new Paint(1);
        Paint paint2 = new Paint(1);
        this.J = paint2;
        Path path = new Path();
        this.K = path;
        this.P = new RectF();
        this.Q = new RectF();
        this.R = new RectF();
        this.S = new RectF();
        this.T = new RectF();
        this.U = new RectF();
        this.V = new int[2];
        this.c0 = new un(this, 0L, 280L, new t43(0.0f, 0.0f, 1.0f, 1.0f));
        t43 t43Var = t43.h;
        this.d0 = new un(this, 0L, 240L, t43Var);
        t43 t43Var2 = M0;
        this.e0 = new un(this, 0L, 460L, t43Var2);
        t43 t43Var3 = t43.g;
        this.f0 = new un(this, 0L, 260L, t43Var3);
        this.g0 = new un(this, 0L, 160L, t43Var);
        this.h0 = new un(this, 0L, 160L, t43Var);
        this.i0 = new un(this, 0L, 160L, t43Var);
        this.j0 = -1;
        this.r0 = new RectF();
        this.s0 = -1.0f;
        this.t0 = new Path();
        this.v0 = new un(this, 0L, 300L, t43Var);
        this.w0 = new Paint(1);
        this.y0 = new un(this, 0L, 260L, t43Var3);
        String M02 = rf6.M0(2131744750, null);
        this.z0 = M02;
        this.C0 = true;
        this.F0 = new un(this, 0L, 380L, t43Var2);
        this.G0 = new un(this, 0L, 260L, t43Var3);
        this.H0 = new un(this, 0L, 260L, t43Var3);
        this.J0 = new un(this, 0L, 160L, t43Var);
        this.L0 = new un(this, 0L, 300L, t43Var);
        this.a = xo3Var;
        this.b = wueVar;
        setWillNotDraw(false);
        setClipChildren(false);
        View view = new View(context);
        this.c = view;
        addView(view, new FrameLayout.LayoutParams(pm.M(10.0f), pm.M(10.0f)));
        View view2 = new View(context);
        this.d = view2;
        addView(view2, new FrameLayout.LayoutParams(pm.M(10.0f), pm.M(10.0f)));
        sd sdVar = new sd(context);
        this.e = sdVar;
        sdVar.setCallback(this);
        this.f = context.getResources().getDrawable(R.drawable.arrow_more).mutate();
        this.h = c50.e(context, R.drawable.chats_undo);
        this.n = c50.e(context, R.drawable.msg_settings);
        this.r = c50.e(context, R.drawable.msg_language);
        wo woVar = new wo(false, false, false);
        this.s = woVar;
        woVar.n(0.33f, 260L, t43Var3);
        woVar.A = true;
        woVar.w(pm.M(15.0f));
        woVar.x(pm.o());
        woVar.setCallback(this);
        woVar.t(rf6.M0(2131744743, null), false, true);
        wo woVar2 = new wo(false, false, false);
        this.A0 = woVar2;
        woVar2.n(0.33f, 260L, t43Var3);
        woVar2.w(pm.M(15.0f));
        woVar2.x(pm.o());
        woVar2.setCallback(this);
        woVar2.t(M02, false, true);
        Paint.Style style = Paint.Style.STROKE;
        vp1.r(paint2, style, 1.75f);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        path.moveTo(-pm.O(3.8f), pm.O(3.8f));
        path.lineTo(0.0f, 0.0f);
        path.lineTo(pm.O(3.8f), pm.O(3.8f));
        paint.setStyle(style);
        paint.setStrokeWidth(pm.O(0.66f));
        f();
    }

    public static void b(Canvas canvas, String[] strArr, float f, float f2, int i, boolean z, float f3) {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        float f4 = 0.0f;
        if (f3 > 0.0f) {
            if (N0 == null) {
                TextPaint textPaint = new TextPaint(1);
                N0 = textPaint;
                textPaint.setTypeface(Typeface.MONOSPACE);
                O0 = new Paint(1);
            }
            N0.setTextSize(pm.M(12.0f));
            N0.setColor(i);
            N0.setAlpha((int) (255.0f * f3));
            for (String str : strArr) {
                f4 = Math.max(f4, N0.measureText(str));
            }
            float M = pm.M(16.0f);
            float M2 = pm.M(12.0f);
            float M3 = pm.M(8.0f);
            float M4 = pm.M(14.0f);
            float i2 = os2.i(M2, 2.0f, f, f4);
            RectF rectF = P0;
            rectF.set(f, (f2 - (M3 * 2.0f)) - (strArr.length * M), i2, f2);
            O0.setStyle(Paint.Style.FILL);
            O0.setColor(z ? -265934287 : -167772161);
            O0.setAlpha((int) (r11.getAlpha() * f3));
            canvas.drawRoundRect(rectF, M4, M4, O0);
            O0.setStyle(Paint.Style.STROKE);
            O0.setStrokeWidth(pm.O(0.66f));
            O0.setColor(z ? 654311423 : 335544320);
            O0.setAlpha((int) (r11.getAlpha() * f3));
            canvas.drawRoundRect(rectF, M4, M4, O0);
            for (int i3 = 0; i3 < strArr.length; i3++) {
                canvas.drawText(strArr[i3], rectF.left + M2, (i3 * M) + rectF.top + M3 + pm.M(12.0f), N0);
            }
        }
    }

    public final void a() {
        d05 d05Var = this.K0;
        if (d05Var == null || d05Var.R) {
            return;
        }
        d05Var.c(null);
        invalidate();
    }

    public final void c(Canvas canvas, cn0 cn0Var, RectF rectF, float f) {
        if (f <= 0.0f) {
            return;
        }
        float height = rectF.height() / 2.0f;
        if (cn0Var != null) {
            if (cn0Var == this.L && Math.abs(this.s0 - height) > 0.5f) {
                this.s0 = height;
                cn0Var.s(height);
            }
            cn0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            cn0Var.setAlpha((int) (f * 255.0f));
            cn0Var.draw(canvas);
            return;
        }
        Paint paint = this.y;
        paint.setAlpha((int) (255.0f * f));
        canvas.drawRoundRect(rectF, height, height, paint);
        Paint paint2 = this.w;
        int alpha = paint2.getAlpha();
        paint2.setAlpha((int) (alpha * f));
        canvas.drawRoundRect(rectF, height, height, paint2);
        paint2.setAlpha(alpha);
        Paint paint3 = this.x;
        int alpha2 = paint3.getAlpha();
        paint3.setAlpha((int) (alpha2 * f));
        canvas.drawRoundRect(rectF, height, height, paint3);
        paint3.setAlpha(alpha2);
    }

    public final int d(float f, float f2) {
        float M = pm.M(4.0f);
        if (this.B0 && this.F0.c > 0.7f) {
            RectF rectF = this.S;
            if (!rectF.isEmpty() && f2 >= rectF.top - M && f2 <= rectF.bottom + M) {
                RectF rectF2 = this.U;
                float f3 = rectF2.left - M;
                float f4 = R0;
                if (f >= f3) {
                    if (f < (f4 / 2.0f) + rectF2.right) {
                        return 3;
                    }
                }
                if (f >= rectF.left - (f4 / 2.0f) && f <= rectF.right + M) {
                    return 4;
                }
            }
        }
        if (this.W && this.c0.c >= 0.7f) {
            RectF rectF3 = this.R;
            if (!rectF3.isEmpty() && f >= rectF3.left - M && f <= rectF3.right + M && f2 >= rectF3.top - M && f2 <= rectF3.bottom + M) {
                return 2;
            }
            RectF rectF4 = this.Q;
            if (!rectF4.isEmpty() && f2 >= rectF4.top - M && f2 <= rectF4.bottom + M && f >= rectF4.left - M && f <= rectF4.right + M) {
                RectF rectF5 = this.T;
                return (rectF5.isEmpty() || !rectF5.contains(f, Math.max(rectF4.top, Math.min(rectF4.bottom - 1.0f, f2)))) ? 0 : 1;
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v119 */
    /* JADX WARN: Type inference failed for: r2v97 */
    /* JADX WARN: Type inference failed for: r2v98, types: [int] */
    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        boolean z;
        wo woVar;
        RectF rectF;
        boolean z2;
        boolean z3;
        float f2;
        float f3;
        Paint paint;
        wo woVar2;
        float f4;
        float f5;
        float f6;
        float f7;
        RectF rectF2;
        float f8;
        float V1;
        float min;
        float f9;
        float f10;
        float f11;
        RectF rectF3;
        RectF rectF4;
        float f12;
        float f13;
        float f14;
        int M;
        Canvas canvas2 = canvas;
        boolean z4 = this.W;
        un unVar = this.c0;
        float e = unVar.e(z4);
        float e2 = this.d0.e(!this.W);
        if (!this.W) {
            e = Math.min(1.0f, e) * (1.0f - e2);
        }
        if (this.W || e2 < 1.0f) {
            f = e;
        } else {
            unVar.f(true, 0.0f);
            f = 0.0f;
        }
        float e3 = this.F0.e(this.B0);
        float M2 = pm.M(6.0f) + pm.M(18.0f) + pm.M(12.0f);
        wo woVar3 = this.A0;
        float M3 = M2 + woVar3.d + pm.M(8.0f) + pm.M(8.0f) + pm.M(13.0f);
        boolean z5 = this.C0;
        un unVar2 = this.G0;
        if (z5) {
            this.C0 = false;
            unVar2.f(true, M3);
        }
        this.E0 = unVar2.f(false, M3);
        RectF rectF5 = this.P;
        if ((f > 0.0f || e3 > 0.0f) && this.a.p(rectF5)) {
            getLocationInWindow(this.V);
            rectF5.offset(-r5[0], -r5[1]);
            z = true;
        } else {
            z = false;
        }
        float f15 = R0;
        float f16 = Q0;
        RectF rectF6 = this.Q;
        RectF rectF7 = this.R;
        Paint paint2 = this.J;
        if (f <= 0.0f || !z) {
            woVar = woVar3;
            rectF = rectF5;
            z2 = false;
            z3 = true;
            f2 = e3;
            f3 = 2.0f;
            paint = paint2;
            rectF6.setEmpty();
            rectF7.setEmpty();
        } else {
            boolean z6 = this.W;
            float M4 = pm.M(36.0f);
            f3 = 2.0f;
            float e4 = this.y0.e(this.b0);
            wo woVar4 = this.s;
            float f17 = woVar4.d;
            TextPaint textPaint = woVar4.a;
            float M5 = (pm.M(16.0f) * (this.b0 ? 1.0f : 0.0f)) + f17;
            float e5 = this.v0.e(this.u0);
            float M6 = ((1.0f - (this.u0 ? 1.0f : 0.0f)) * (pm.M(10.0f) + pm.M(14.0f) + pm.M(8.0f) + pm.M(1.0f))) + pm.M(6.0f) + pm.M(24.0f) + pm.M(12.0f) + M5 + pm.M(12.0f) + (this.u0 ? pm.M(4.0f) : 0);
            boolean z7 = this.q0;
            un unVar3 = this.f0;
            if (z7) {
                woVar2 = woVar3;
                this.q0 = false;
                unVar3.f(true, M6);
            } else {
                woVar2 = woVar3;
            }
            float f18 = unVar3.f(false, M6);
            float M7 = rectF5.left + pm.M(2.0f);
            if (this.B0) {
                f4 = f18;
                f5 = f16 + f15 + this.E0 + f15;
            } else {
                f4 = f18;
                f5 = 0.0f;
            }
            float f19 = M7 + f5;
            float M8 = rectF5.top - pm.M(8.0f);
            rectF6.set(f19, M8 - M4, f19 + f4, M8);
            View view = this.c;
            if (Math.abs(view.getLeft() - rectF6.left) > 1.0f || Math.abs(view.getTop() - rectF6.top) > 1.0f || Math.abs(view.getWidth() - rectF6.width()) > 1.0f || view.getHeight() != ((int) M4)) {
                f6 = M4;
                view.layout((int) rectF6.left, (int) rectF6.top, (int) rectF6.right, (int) rectF6.bottom);
            } else {
                f6 = M4;
            }
            d05 d05Var = this.K0;
            float e6 = this.L0.e((d05Var == null || d05Var.R) ? false : true);
            int i = this.j0;
            float e7 = this.g0.e(i == 0 || i == 1);
            RectF rectF8 = this.r0;
            if (!z6 || f >= 1.0f) {
                f7 = e7;
                rectF2 = rectF8;
                f8 = 1.0f;
                rectF2.set(rectF6);
                V1 = z6 ? 1.0f : pm.V1(0.85f, 1.0f, f);
                min = Math.min(1.0f, f) * 1.0f;
                f9 = min;
            } else {
                float max = Math.max(0.0f, f);
                float f20 = 1.0f - max;
                float pow = 1.0f - ((float) Math.pow(f20, 3.0d));
                float min2 = 1.0f - Math.min(1.0f, max / 0.55f);
                float sin = ((((float) Math.sin(Math.min(1.0f, max / 0.8f) * 3.141592653589793d)) * 0.07f * f20) + ((1.0f - (min2 * min2)) * 0.38f) + 0.62f) * f6;
                float max2 = Math.max(sin, pm.V1(f6 * 0.62f, rectF6.width(), pow));
                float f21 = rectF6.left;
                float f22 = rectF6.bottom;
                f7 = e7;
                rectF2 = rectF8;
                rectF2.set(f21, f22 - sin, max2 + f21, f22);
                f8 = 1.0f;
                min = Math.min(1.0f, max * 3.0f) * 1.0f;
                V1 = 1.0f;
                f9 = Math.max(0.0f, Math.min(1.0f, (max - 0.62f) / 0.38f)) * 1.0f;
            }
            canvas2.save();
            float f23 = (f8 - (f7 * 0.04f)) * V1;
            float f24 = f8;
            canvas2.scale(f23, f23, rectF6.left + pm.M(18.0f), rectF6.bottom);
            if (!z6 || f >= f24 || rectF2.width() <= 0.0f) {
                float f25 = min;
                f10 = e4;
                f11 = f;
                woVar = woVar2;
                rectF = rectF5;
                z2 = false;
                z3 = true;
                rectF3 = rectF6;
                rectF4 = rectF7;
                f2 = e3;
                paint = paint2;
                c(canvas2, this.L, rectF3, f25);
                canvas2 = canvas;
                r35.a(canvas2, rectF3.left, rectF3.top, rectF3.right, rectF3.bottom, rectF3.height() / 2.0f, this.l0, this.p0 * f25, this.o0);
            } else {
                c(canvas2, this.L, rectF2, min);
                RectF rectF9 = rectF2;
                f10 = e4;
                woVar = woVar2;
                rectF = rectF5;
                rectF3 = rectF6;
                z2 = false;
                z3 = true;
                f2 = e3;
                paint = paint2;
                f11 = f;
                rectF4 = rectF7;
                r35.a(canvas, rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, rectF2.height() / 2.0f, this.l0, min * this.p0, this.o0);
                this.t0.rewind();
                this.t0.addRoundRect(rectF9, rectF9.height() / 2.0f, rectF9.height() / 2.0f, Path.Direction.CW);
                canvas.clipPath(this.t0);
                canvas2 = canvas;
            }
            if (f9 > 0.0f) {
                float M9 = rectF3.left + pm.M(12.0f);
                float centerY = rectF3.centerY();
                int i2 = (int) (f9 * 255.0f);
                if (e5 < 1.0f) {
                    f12 = 0.01f;
                    sd sdVar = this.e;
                    sdVar.setAlpha((int) (i2 * (1.0f - e5)));
                    canvas2.save();
                    float V12 = pm.V1(1.0f, 0.6f, e5);
                    canvas2.scale(V12, V12, pm.M(12.0f) + M9, centerY);
                    f13 = 0.4f;
                    sdVar.setBounds((int) M9, (int) (centerY - pm.M(12.0f)), (int) (pm.M(24.0f) + M9), (int) (pm.M(12.0f) + centerY));
                    sdVar.draw(canvas2);
                    canvas2.restore();
                } else {
                    f12 = 0.01f;
                    f13 = 0.4f;
                }
                if (e5 > 0.0f) {
                    int i3 = this.m0;
                    Paint paint3 = this.w0;
                    paint3.setColor(i3);
                    paint3.setAlpha((int) (i2 * e5));
                    float V13 = pm.V1(0.6f, 1.0f, e5) * pm.O(5.0f);
                    RectF rectF10 = pm.P;
                    f14 = M9;
                    rectF10.set((pm.M(12.0f) + M9) - V13, centerY - V13, f14 + pm.M(12.0f) + V13, V13 + centerY);
                    canvas2.drawRoundRect(rectF10, pm.O(2.2f), pm.O(2.2f), paint3);
                } else {
                    f14 = M9;
                }
                float M10 = f14 + pm.M(6.0f) + pm.M(24.0f);
                woVar4.C = i2;
                woVar4.setBounds((int) M10, (int) (centerY - pm.M(12.0f)), (int) (pm.M(240.0f) + M10), (int) (pm.M(12.0f) + centerY));
                if (textPaint.getShader() != null) {
                    textPaint.setShader(null);
                }
                canvas2.save();
                float M11 = M10 - pm.M(2.0f);
                float f26 = rectF3.top;
                boolean z8 = this.u0;
                float f27 = rectF3.right;
                if (z8) {
                    M = pm.M(6.0f);
                } else {
                    f27 = (((f27 - pm.M(10.0f)) - pm.M(14.0f)) - pm.M(8.0f)) - pm.M(1.0f);
                    M = pm.M(4.0f);
                }
                canvas2.clipRect(M11, f26, f27 - M, rectF3.bottom);
                woVar4.draw(canvas2);
                if (f10 > f12) {
                    float c = woVar4.c() + M10 + pm.M(3.0f);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    int i4 = this.m0;
                    Paint paint4 = this.I;
                    paint4.setColor(i4);
                    for (?? r2 = z2; r2 < 3; r2++) {
                        float f28 = c;
                        paint4.setAlpha((int) (i2 * f10 * ((Math.max(0.0f, (float) Math.sin((((r51 - this.x0) / 1200.0f) - (((float) r2) * 0.18f)) * 3.141592653589793d * 2.0d)) * 0.65f) + 0.35f)));
                        canvas2.drawCircle((pm.M(4.5f) * r2) + f28, pm.M(4.5f) + centerY, pm.O(1.4f), paint4);
                        c = f28;
                        uptimeMillis = uptimeMillis;
                    }
                    invalidate();
                }
                canvas2.restore();
                float M12 = (((rectF3.right - pm.M(10.0f)) - pm.M(14.0f)) - pm.M(8.0f)) - pm.M(1.0f);
                int q1 = (ave.q1(0.14f, this.m0) >>> 24) & ws7.d4;
                Paint paint5 = this.H;
                paint5.setAlpha(q1);
                int alpha = paint5.getAlpha();
                float f29 = 1.0f - e5;
                paint5.setAlpha((int) (alpha * f9 * f29));
                canvas2.drawRect(M12, centerY - pm.M(9.0f), pm.O(1.0f) + M12, pm.M(9.0f) + centerY, paint5);
                paint5.setAlpha(alpha);
                boolean z9 = this.u0;
                RectF rectF11 = this.T;
                if (z9) {
                    rectF11.setEmpty();
                } else {
                    rectF11.set(M12 - pm.M(4.0f), rectF3.top, rectF3.right, rectF3.bottom);
                }
                float M13 = (rectF3.right - pm.M(10.0f)) - pm.M(7.0f);
                paint.setAlpha((int) (i2 * f29));
                canvas2.save();
                canvas2.translate(M13, ((centerY - pm.O(1.9f)) - pm.O(f13)) - (pm.O(1.0f) * e6));
                canvas2.drawPath(this.K, paint);
                canvas2.restore();
            } else {
                f12 = 0.01f;
                f13 = 0.4f;
            }
            canvas2.restore();
            float e8 = this.e0.e(this.a0) * f11;
            if (e8 > f12) {
                float e9 = this.h0.e(this.j0 == 2 ? z3 : z2);
                rectF4.set(rectF3.right + pm.M(6.0f), rectF3.top, rectF3.right + pm.M(6.0f) + f6, rectF3.bottom);
                float V14 = (1.0f - (e9 * 0.08f)) * pm.V1(f13, 1.0f, e8);
                canvas2.save();
                canvas2.scale(V14, V14, rectF4.centerX(), rectF4.centerY());
                float min3 = Math.min(1.0f, e8 * 1.5f) * 1.0f;
                c(canvas2, this.M, rectF4, min3);
                r35.a(canvas2, rectF4.left, rectF4.top, rectF4.right, rectF4.bottom, rectF4.height() / 2.0f, this.l0, this.p0 * min3, this.o0);
                int centerX = (int) rectF4.centerX();
                int centerY2 = (int) rectF4.centerY();
                int M14 = centerX - pm.M(12.0f);
                int M15 = centerY2 - pm.M(12.0f);
                int M16 = pm.M(12.0f) + centerX;
                int M17 = pm.M(12.0f) + centerY2;
                Drawable drawable = this.h;
                drawable.setBounds(M14, M15, M16, M17);
                drawable.setAlpha((int) (min3 * 255.0f));
                drawable.draw(canvas2);
                canvas2.restore();
            } else {
                rectF4.setEmpty();
            }
        }
        RectF rectF12 = this.S;
        if (f2 <= 0.0f || !z) {
            rectF12.setEmpty();
        } else {
            float M18 = pm.M(36.0f);
            RectF rectF13 = rectF;
            float M19 = rectF13.top - pm.M(8.0f);
            float f30 = M19 - M18;
            float M20 = rectF13.left + pm.M(f3);
            float M21 = rectF13.left + pm.M(f3) + f16;
            RectF rectF14 = this.U;
            rectF14.set(M20, f30, M21, M19);
            float f31 = rectF14.right + f15;
            rectF12.set(f31, f30, this.E0 + f31, M19);
            View view2 = this.d;
            if (Math.abs(view2.getLeft() - rectF12.left) > 1.0f || Math.abs(view2.getTop() - rectF12.top) > 1.0f || Math.abs(view2.getRight() - rectF12.right) > 1.0f || view2.getHeight() != ((int) M18)) {
                view2.layout((int) rectF12.left, (int) rectF12.top, (int) rectF12.right, (int) rectF12.bottom);
            }
            float f32 = f2;
            float max3 = Math.max(0.0f, Math.min(1.0f, f32));
            float B = loa.B(max3, f3, 3.0f, max3 * max3);
            float f33 = f32 * 1.5f;
            float max4 = Math.max(0.0f, Math.min(1.0f, f33));
            float e10 = this.i0.e(this.j0 == 3 ? z3 : z2);
            canvas2.save();
            float f34 = 1.0f - B;
            canvas2.translate(0.0f, pm.M(6.0f) * f34);
            float f35 = (B * 0.1f) + 0.9f;
            float B2 = loa.B(e10, 0.06f, 1.0f, f35);
            canvas2.scale(B2, B2, rectF14.centerX(), rectF14.centerY());
            c(canvas2, this.O, rectF14, max4);
            float f36 = M18 / 2.0f;
            r35.a(canvas2, rectF14.left, rectF14.top, rectF14.right, rectF14.bottom, f36, this.l0, this.p0 * max4, this.o0);
            int centerX2 = (int) rectF14.centerX();
            int centerY3 = (int) rectF14.centerY();
            int M22 = pm.M(18.5f);
            float f37 = M22 / 2.0f;
            float f38 = centerX2 - f37;
            int round = Math.round(f38);
            float f39 = centerY3 - f37;
            int round2 = Math.round(f39);
            int round3 = Math.round(f38) + M22;
            int round4 = Math.round(f39) + M22;
            Drawable drawable2 = this.n;
            drawable2.setBounds(round, round2, round3, round4);
            float f40 = max4 * 255.0f;
            int i5 = (int) f40;
            drawable2.setAlpha(i5);
            drawable2.draw(canvas2);
            canvas2.restore();
            float e11 = this.J0.e(this.j0 == 4 ? z3 : z2);
            canvas2.save();
            canvas2.translate(0.0f, pm.M(6.0f) * f34);
            float f41 = (1.0f - (e11 * 0.04f)) * f35;
            canvas2.scale(f41, f41, rectF12.left + pm.M(18.0f), rectF12.bottom);
            c(canvas2, this.N, rectF12, max4);
            r35.a(canvas2, rectF12.left, rectF12.top, rectF12.right, rectF12.bottom, f36, this.l0, this.p0 * max4, this.o0);
            float centerY4 = rectF12.centerY();
            int M23 = (int) (rectF12.left + pm.M(12.0f));
            int M24 = (int) (centerY4 - pm.M(9.0f));
            int M25 = pm.M(18.0f) + M23;
            int M26 = pm.M(18.0f) + M24;
            Drawable drawable3 = this.r;
            drawable3.setBounds(M23, M24, M25, M26);
            drawable3.setAlpha(i5);
            drawable3.draw(canvas2);
            float M27 = (rectF12.right - pm.M(13.0f)) - pm.M(4.0f);
            float M28 = rectF12.left + pm.M(12.0f) + pm.M(18.0f) + pm.M(6.0f);
            wo woVar5 = woVar;
            woVar5.C = (int) (pm.V1(0.5f, 1.0f, this.H0.e(this.D0)) * f40);
            float O = centerY4 - pm.O(1.0f);
            woVar5.setBounds((int) M28, (int) (O - pm.M(12.0f)), (int) (M28 + pm.M(240.0f)), (int) (O + pm.M(12.0f)));
            canvas2.save();
            canvas2.clipRect(rectF12.left, rectF12.top, M27 - pm.M(8.0f), rectF12.bottom);
            woVar5.draw(canvas2);
            canvas2.restore();
            int alpha2 = paint.getAlpha();
            paint.setAlpha((int) (alpha2 * max4));
            canvas2.save();
            canvas2.translate(M27, centerY4 - pm.O(1.9f));
            canvas2.drawPath(this.K, paint);
            canvas2.restore();
            paint.setAlpha(alpha2);
            canvas2.restore();
            b(canvas2, this.I0, rectF13.left + pm.M(2.0f), ((rectF13.top - pm.M(8.0f)) - pm.M(36.0f)) - pm.M(8.0f), this.m0, this.l0, Math.max(0.0f, Math.min(1.0f, f33)));
        }
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
    
        if (r23.j0 >= 0) goto L96;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b;
        String[] strArr;
        Runnable runnable;
        byte b2 = 3;
        byte b3 = 1;
        if (this.K0 != null) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                RectF rectF = this.Q;
                if (!rectF.isEmpty()) {
                    RectF rectF2 = pm.P;
                    rectF2.set(rectF);
                    rectF2.inset(-pm.M(4.0f), -pm.M(4.0f));
                    this.k0 = rectF2.contains(motionEvent.getX(), motionEvent.getY());
                }
            }
            if (!this.k0) {
                return super.dispatchTouchEvent(motionEvent);
            }
            if (actionMasked == 1) {
                this.k0 = false;
                a();
                return true;
            }
            if (actionMasked == 3) {
                this.k0 = false;
                return true;
            }
        } else {
            int actionMasked2 = motionEvent.getActionMasked();
            if (actionMasked2 != 0) {
                int i = this.j0;
                if (i >= 0) {
                    if (actionMasked2 == 1) {
                        this.j0 = -1;
                        invalidate();
                        if (d(motionEvent.getX(), motionEvent.getY()) == i) {
                            try {
                                performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            xo3 xo3Var = this.a;
                            if (i == 0) {
                                byte b4 = xo3Var.r;
                                if (b4 == 1) {
                                    xo3Var.x();
                                } else if (b4 == 3) {
                                    xo3Var.c(xo3Var.N);
                                }
                            } else {
                                rn3 rn3Var = sn3.c;
                                byte b5 = 4;
                                Runnable runnable2 = null;
                                if (i == 1) {
                                    e eVar = xo3Var.f;
                                    Context context = xo3Var.h;
                                    wue wueVar = xo3Var.n;
                                    byte b6 = xo3Var.r;
                                    if (b6 == 3 || b6 == 4) {
                                        d05 d05Var = new d05(context, this.c, wueVar, new qo3(xo3Var, b5));
                                        d05Var.f0 = true;
                                        d05Var.n = pm.M(316.0f);
                                        d05Var.i(ws7.w3);
                                        d05Var.e0 = true;
                                        d05Var.O = 0;
                                        int u0 = ave.u0(ave.A6, wueVar);
                                        d05Var.a(new o2a(context, u0, ave.u0(ave.z8, wueVar)), 44, new ro3(xo3Var, b5));
                                        String str = xo3Var.O;
                                        if (str == null) {
                                            str = paf.D0();
                                        }
                                        if (str == null) {
                                            str = ecf.l();
                                        }
                                        String str2 = str;
                                        rn3 rn3Var2 = new rn3(paf.A0(paf.H0(str2, null, null)), 0L, null, false);
                                        rn3Var2.e = str2;
                                        rn3Var2.f = R.drawable.outline_ai_translate2;
                                        wo3 wo3Var = new wo3(xo3Var.h, rn3Var2, u0, eVar.a.U, false);
                                        String M02 = rf6.M0(2131754959, null);
                                        String a = rn3Var2.a();
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M02);
                                        boolean isEmpty = TextUtils.isEmpty(a);
                                        TextView textView = wo3Var.a;
                                        if (!isEmpty) {
                                            spannableStringBuilder.append((CharSequence) "  ");
                                            int length = spannableStringBuilder.length();
                                            spannableStringBuilder.append((CharSequence) a);
                                            spannableStringBuilder.setSpan(new ForegroundColorSpan(ave.q1(0.5f, textView.getCurrentTextColor())), length, spannableStringBuilder.length(), 33);
                                        }
                                        textView.setText(spannableStringBuilder);
                                        d05Var.a(wo3Var, 44, null);
                                        wo3Var.setOnClickListener(new vc2(xo3Var, str2, rn3Var2, u0, d05Var, (byte) 1));
                                        ArrayList c = xo3Var.K.c();
                                        c.add(rn3Var);
                                        int size = c.size();
                                        int i2 = 0;
                                        while (i2 < size) {
                                            Object obj = c.get(i2);
                                            i2++;
                                            rn3 rn3Var3 = (rn3) obj;
                                            d05Var.a(new wo3(xo3Var.h, rn3Var3, u0, eVar.a.U, rn3Var3 == xo3Var.N && xo3Var.M != null), 44, new jf3(xo3Var, rn3Var3, (byte) 18));
                                        }
                                        op3 op3Var = xo3Var.w;
                                        op3Var.K0 = d05Var;
                                        op3Var.addView(d05Var, new FrameLayout.LayoutParams(-1, -1));
                                        op3Var.invalidate();
                                        d05Var.setFocusableInTouchMode(true);
                                        d05Var.setOnKeyListener(new cy1(d05Var, (byte) 2));
                                        d05Var.requestFocus();
                                        d05Var.U = new ro3(xo3Var, (byte) 5);
                                        d05Var.g();
                                    }
                                } else if (i == 3) {
                                    if (xo3Var.r == 1) {
                                        xo3Var.x();
                                    }
                                    e eVar2 = xo3Var.f;
                                    asa asaVar = new asa();
                                    wu1 wu1Var = eVar2.a.H3;
                                    if (wu1Var != null) {
                                        wu1Var.presentFragment(asaVar);
                                    }
                                } else if (i == 4) {
                                    xo3Var.w.a();
                                    Context context2 = xo3Var.h;
                                    wue wueVar2 = xo3Var.n;
                                    d05 d05Var2 = new d05(context2, this.d, wueVar2, new qo3(xo3Var, b2));
                                    d05Var2.f0 = true;
                                    d05Var2.n = pm.M(316.0f);
                                    d05Var2.i(ws7.d3);
                                    d05Var2.e0 = true;
                                    d05Var2.O = 0;
                                    int u02 = ave.u0(ave.A6, wueVar2);
                                    boolean M = DictationAsr.M();
                                    d05Var2.a(new m7(xo3Var.h, rf6.M0(2131744754, null), null, u02, M), 44, new ro3(xo3Var, b3));
                                    String[] c0 = DictationAsr.c0();
                                    int length2 = c0.length;
                                    int i3 = 0;
                                    while (i3 < length2) {
                                        String str3 = c0[i3];
                                        boolean z = (M || !DictationAsr.Q(str3)) ? 0 : b3;
                                        io3 j0 = DictationAsr.j0(str3);
                                        if (j0 != null) {
                                            strArr = j0.d(str3);
                                            b = 0;
                                        } else {
                                            b = 0;
                                            strArr = new String[0];
                                        }
                                        int length3 = strArr.length;
                                        Context context3 = xo3Var.h;
                                        if (length3 < 2) {
                                            d05Var2.a(new m7(context3, xo3.u(str3), null, u02, z), 44, new so3(xo3Var, str3, b));
                                            runnable = runnable2;
                                        } else {
                                            m7 m7Var = new m7(context3, xo3.u(str3), xo3.T(DictationAsr.M0(j0, str3)), u02, z);
                                            d05Var2.a(m7Var, 54, runnable2);
                                            runnable = runnable2;
                                            m7Var.setOnClickListener(new to3(xo3Var, j0, str3, strArr, u02, z, d05Var2));
                                        }
                                        i3++;
                                        runnable2 = runnable;
                                        b3 = 1;
                                    }
                                    op3 op3Var2 = xo3Var.w;
                                    op3Var2.K0 = d05Var2;
                                    op3Var2.addView(d05Var2, new FrameLayout.LayoutParams(-1, -1));
                                    op3Var2.invalidate();
                                    d05Var2.setFocusableInTouchMode(true);
                                    d05Var2.setOnKeyListener(new cy1(d05Var2, (byte) 1));
                                    d05Var2.requestFocus();
                                    d05Var2.U = new ro3(xo3Var, (byte) 2);
                                    d05Var2.g();
                                } else {
                                    String str4 = xo3Var.M;
                                    if (str4 != null && xo3Var.r == 3) {
                                        xo3Var.M = null;
                                        xo3Var.z(str4);
                                        xo3Var.N = rn3Var;
                                        xo3Var.w.setRevert(false);
                                        xo3Var.w.e(rn3Var.a(), false);
                                    }
                                }
                            }
                        }
                    } else if (actionMasked2 == 3) {
                        this.j0 = -1;
                        invalidate();
                        return true;
                    }
                    return true;
                }
                return false;
            }
            this.j0 = d(motionEvent.getX(), motionEvent.getY());
            invalidate();
        }
        return true;
    }

    public final void e(String str, boolean z) {
        if (z && !this.b0) {
            this.x0 = SystemClock.uptimeMillis();
        }
        this.b0 = z;
        String str2 = str == null ? "" : str.toString();
        if (str2.endsWith("…")) {
            str2 = os2.n(1, 0, str2);
        } else if (str2.endsWith("...")) {
            str2 = os2.n(3, 0, str2);
        }
        this.s.t(str2, true, true);
        invalidate();
    }

    public final void f() {
        int i = ave.X5;
        wue wueVar = this.b;
        this.l0 = pm.B(ave.u0(i, wueVar)) < 0.5f;
        int u0 = ave.u0(ave.A6, wueVar);
        this.m0 = u0;
        this.n0 = u0;
        this.s.u(u0);
        this.A0.u(this.m0);
        int i2 = this.n0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(new PorterDuffColorFilter(i2, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(this.n0, mode));
        this.J.setColor(this.n0);
        this.h.setColorFilter(new PorterDuffColorFilter(this.n0, mode));
        this.n.setColorFilter(new PorterDuffColorFilter(this.n0, mode));
        this.r.setColorFilter(new PorterDuffColorFilter(this.n0, mode));
        this.w.setColor(this.l0 ? -651810255 : -335544321);
        this.x.setColor(this.l0 ? 654311423 : 335544320);
        this.H.setColor(ave.q1(0.14f, this.m0));
        Paint paint = this.y;
        paint.setColor(16777216);
        paint.setShadowLayer(pm.M(8.0f), 0.0f, pm.M(2.0f), this.l0 ? 1426063360 : 570425344);
        cn0 cn0Var = this.L;
        if (cn0Var != null) {
            cn0Var.updateColors();
        }
        cn0 cn0Var2 = this.M;
        if (cn0Var2 != null) {
            cn0Var2.updateColors();
        }
        cn0 cn0Var3 = this.N;
        if (cn0Var3 != null) {
            cn0Var3.updateColors();
        }
        cn0 cn0Var4 = this.O;
        if (cn0Var4 != null) {
            cn0Var4.updateColors();
        }
        invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt != this.c && childAt != this.d) {
                childAt.layout(0, 0, i3 - i, i4 - i2);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view == this.K0) {
            this.K0 = null;
            invalidate();
        }
    }

    public void setDetected(String[] strArr) {
        this.I0 = strArr;
        invalidate();
    }

    public void setGearGlass(cn0 cn0Var) {
        this.O = cn0Var;
        if (cn0Var != null) {
            cn0Var.s(pm.M(18.0f));
        }
    }

    public void setIsland(boolean z) {
        if (this.W == z) {
            return;
        }
        this.W = z;
        if (z) {
            this.d0.f(true, 0.0f);
            this.c0.f(true, 0.0f);
            this.q0 = true;
            sd sdVar = this.e;
            Objects.requireNonNull(sdVar);
            pm.i3(new rd(sdVar, (byte) 1), 160L);
        }
        invalidate();
    }

    public void setLanguage(CharSequence charSequence) {
        boolean z = false;
        boolean z2 = charSequence != null;
        if (this.B0 && this.F0.c > 0.0f) {
            z = true;
        }
        if (!z) {
            this.H0.a(z2);
            this.C0 = true;
        }
        this.D0 = z2;
        if (!z2) {
            charSequence = this.z0;
        }
        this.A0.t(charSequence, z, true);
        invalidate();
    }

    public void setRevert(boolean z) {
        if (this.a0 == z) {
            return;
        }
        this.a0 = z;
        invalidate();
    }

    public void setSettings(boolean z) {
        if (this.B0 == z) {
            return;
        }
        this.B0 = z;
        if (z && this.F0.c <= 0.0f) {
            this.C0 = true;
        }
        invalidate();
    }

    public void setStopMode(boolean z) {
        if (this.u0 == z) {
            return;
        }
        this.u0 = z;
        if (!this.W) {
            this.v0.f(true, z ? 1.0f : 0.0f);
        }
        if (!z) {
            sd sdVar = this.e;
            Objects.requireNonNull(sdVar);
            pm.i3(new rd(sdVar, (byte) 1), 120L);
        }
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.e || drawable == this.s || drawable == this.A0 || super.verifyDrawable(drawable);
    }
}
