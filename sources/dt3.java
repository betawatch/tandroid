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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class dt3 extends FrameLayout {
    public static TextPaint N0;
    public static Paint O0;
    public final jo A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public float E0;
    public final hn F0;
    public final hn G0;
    public final Paint H;
    public final hn H0;
    public final Paint I;
    public String[] I0;
    public final Paint J;
    public final hn J0;
    private final Path K;
    public s55 K0;
    public hn0 L;
    public final hn L0;
    public hn0 M;
    public hn0 N;
    public hn0 O;
    public final RectF P;
    public final RectF Q;
    public final RectF R;
    public final RectF S;
    public final RectF T;
    public final RectF U;
    public final int[] V;
    public boolean W;
    public final ns3 a;
    public boolean a0;
    public final f6c b;
    public boolean b0;
    public final View c;
    public final hn c0;
    public final View d;
    public final hn d0;
    public final sc e;
    public final hn e0;
    public final Drawable f;
    public final hn f0;
    public final hn g0;
    public final Drawable h;
    public final hn h0;
    public final hn i0;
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
    public final jo s;
    public float s0;
    private final Path t0;
    public boolean u0;
    public final hn v0;
    public final Paint w;
    public final Paint w0;
    public final Paint x;
    public long x0;
    public final Paint y;
    public final hn y0;
    public final String z0;
    public static final i83 M0 = new i83(0.34d, 1.32d, 0.5d, 1.0d);
    public static final RectF P0 = new RectF();
    public static final float Q0 = cm.M(36.0f);
    public static final float R0 = cm.M(8.0f);

    public dt3(Context context, f6c f6cVar, ns3 ns3Var) {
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
        this.c0 = new hn(this, 0L, 280L, new i83(0.0f, 0.0f, 1.0f, 1.0f));
        i83 i83Var = i83.h;
        this.d0 = new hn(this, 0L, 240L, i83Var);
        i83 i83Var2 = M0;
        this.e0 = new hn(this, 0L, 460L, i83Var2);
        i83 i83Var3 = i83.g;
        this.f0 = new hn(this, 0L, 260L, i83Var3);
        this.g0 = new hn(this, 0L, 160L, i83Var);
        this.h0 = new hn(this, 0L, 160L, i83Var);
        this.i0 = new hn(this, 0L, 160L, i83Var);
        this.j0 = -1;
        this.r0 = new RectF();
        this.s0 = -1.0f;
        this.t0 = new Path();
        this.v0 = new hn(this, 0L, 300L, i83Var);
        this.w0 = new Paint(1);
        this.y0 = new hn(this, 0L, 260L, i83Var3);
        String M02 = on6.M0(2131744856, null);
        this.z0 = M02;
        this.C0 = true;
        this.F0 = new hn(this, 0L, 380L, i83Var2);
        this.G0 = new hn(this, 0L, 260L, i83Var3);
        this.H0 = new hn(this, 0L, 260L, i83Var3);
        this.J0 = new hn(this, 0L, 160L, i83Var);
        this.L0 = new hn(this, 0L, 300L, i83Var);
        this.a = ns3Var;
        this.b = f6cVar;
        setWillNotDraw(false);
        setClipChildren(false);
        View view = new View(context);
        this.c = view;
        addView(view, new FrameLayout.LayoutParams(cm.M(10.0f), cm.M(10.0f)));
        View view2 = new View(context);
        this.d = view2;
        addView(view2, new FrameLayout.LayoutParams(cm.M(10.0f), cm.M(10.0f)));
        sc scVar = new sc(context);
        this.e = scVar;
        scVar.setCallback(this);
        this.f = context.getResources().getDrawable(R.drawable.arrow_more).mutate();
        this.h = y40.e(context, R.drawable.chats_undo);
        this.n = y40.e(context, R.drawable.msg_settings);
        this.r = y40.e(context, R.drawable.msg_language);
        jo joVar = new jo(false, false, false);
        this.s = joVar;
        joVar.n(0.33f, 260L, i83Var3);
        joVar.A = true;
        joVar.w(cm.M(15.0f));
        joVar.x(cm.o());
        joVar.setCallback(this);
        joVar.t(on6.M0(2131744849, null), false, true);
        jo joVar2 = new jo(false, false, false);
        this.A0 = joVar2;
        joVar2.n(0.33f, 260L, i83Var3);
        joVar2.w(cm.M(15.0f));
        joVar2.x(cm.o());
        joVar2.setCallback(this);
        joVar2.t(M02, false, true);
        Paint.Style style = Paint.Style.STROKE;
        fr1.r(paint2, style, 1.75f);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        path.moveTo(-cm.O(3.8f), cm.O(3.8f));
        path.lineTo(0.0f, 0.0f);
        path.lineTo(cm.O(3.8f), cm.O(3.8f));
        paint.setStyle(style);
        paint.setStrokeWidth(cm.O(0.66f));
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
            N0.setTextSize(cm.M(12.0f));
            N0.setColor(i);
            N0.setAlpha((int) (255.0f * f3));
            for (String str : strArr) {
                f4 = Math.max(f4, N0.measureText(str));
            }
            float M = cm.M(16.0f);
            float M2 = cm.M(12.0f);
            float M3 = cm.M(8.0f);
            float M4 = cm.M(14.0f);
            float i2 = xv2.i(M2, 2.0f, f, f4);
            RectF rectF = P0;
            rectF.set(f, (f2 - (M3 * 2.0f)) - (strArr.length * M), i2, f2);
            O0.setStyle(Paint.Style.FILL);
            O0.setColor(z ? -265934287 : -167772161);
            O0.setAlpha((int) (r11.getAlpha() * f3));
            canvas.drawRoundRect(rectF, M4, M4, O0);
            O0.setStyle(Paint.Style.STROKE);
            O0.setStrokeWidth(cm.O(0.66f));
            O0.setColor(z ? 654311423 : 335544320);
            O0.setAlpha((int) (r11.getAlpha() * f3));
            canvas.drawRoundRect(rectF, M4, M4, O0);
            for (int i3 = 0; i3 < strArr.length; i3++) {
                canvas.drawText(strArr[i3], rectF.left + M2, (i3 * M) + rectF.top + M3 + cm.M(12.0f), N0);
            }
        }
    }

    public final void a() {
        s55 s55Var = this.K0;
        if (s55Var == null || s55Var.R) {
            return;
        }
        s55Var.c(null);
        invalidate();
    }

    public final void c(Canvas canvas, hn0 hn0Var, RectF rectF, float f) {
        if (f <= 0.0f) {
            return;
        }
        float height = rectF.height() / 2.0f;
        if (hn0Var != null) {
            if (hn0Var == this.L && Math.abs(this.s0 - height) > 0.5f) {
                this.s0 = height;
                hn0Var.s(height);
            }
            hn0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            hn0Var.setAlpha((int) (f * 255.0f));
            hn0Var.draw(canvas);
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
        float M = cm.M(4.0f);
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
        jo joVar;
        RectF rectF;
        boolean z2;
        boolean z3;
        float f2;
        float f3;
        Paint paint;
        jo joVar2;
        float f4;
        float f5;
        float f6;
        float f7;
        RectF rectF2;
        float f8;
        float U1;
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
        hn hnVar = this.c0;
        float d = hnVar.d(z4);
        float d2 = this.d0.d(!this.W);
        if (!this.W) {
            d = Math.min(1.0f, d) * (1.0f - d2);
        }
        if (this.W || d2 < 1.0f) {
            f = d;
        } else {
            hnVar.e(true, 0.0f);
            f = 0.0f;
        }
        float d3 = this.F0.d(this.B0);
        float M2 = cm.M(6.0f) + cm.M(18.0f) + cm.M(12.0f);
        jo joVar3 = this.A0;
        float M3 = M2 + joVar3.d + cm.M(8.0f) + cm.M(8.0f) + cm.M(13.0f);
        boolean z5 = this.C0;
        hn hnVar2 = this.G0;
        if (z5) {
            this.C0 = false;
            hnVar2.e(true, M3);
        }
        this.E0 = hnVar2.e(false, M3);
        RectF rectF5 = this.P;
        if ((f > 0.0f || d3 > 0.0f) && this.a.p(rectF5)) {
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
            joVar = joVar3;
            rectF = rectF5;
            z2 = false;
            z3 = true;
            f2 = d3;
            f3 = 2.0f;
            paint = paint2;
            rectF6.setEmpty();
            rectF7.setEmpty();
        } else {
            boolean z6 = this.W;
            float M4 = cm.M(36.0f);
            f3 = 2.0f;
            float d4 = this.y0.d(this.b0);
            jo joVar4 = this.s;
            float f17 = joVar4.d;
            TextPaint textPaint = joVar4.a;
            float M5 = (cm.M(16.0f) * (this.b0 ? 1.0f : 0.0f)) + f17;
            float d5 = this.v0.d(this.u0);
            float M6 = ((1.0f - (this.u0 ? 1.0f : 0.0f)) * (cm.M(10.0f) + cm.M(14.0f) + cm.M(8.0f) + cm.M(1.0f))) + cm.M(6.0f) + cm.M(24.0f) + cm.M(12.0f) + M5 + cm.M(12.0f) + (this.u0 ? cm.M(4.0f) : 0);
            boolean z7 = this.q0;
            hn hnVar3 = this.f0;
            if (z7) {
                joVar2 = joVar3;
                this.q0 = false;
                hnVar3.e(true, M6);
            } else {
                joVar2 = joVar3;
            }
            float e = hnVar3.e(false, M6);
            float M7 = rectF5.left + cm.M(2.0f);
            if (this.B0) {
                f4 = e;
                f5 = f16 + f15 + this.E0 + f15;
            } else {
                f4 = e;
                f5 = 0.0f;
            }
            float f18 = M7 + f5;
            float M8 = rectF5.top - cm.M(8.0f);
            rectF6.set(f18, M8 - M4, f18 + f4, M8);
            View view = this.c;
            if (Math.abs(view.getLeft() - rectF6.left) > 1.0f || Math.abs(view.getTop() - rectF6.top) > 1.0f || Math.abs(view.getWidth() - rectF6.width()) > 1.0f || view.getHeight() != ((int) M4)) {
                f6 = M4;
                view.layout((int) rectF6.left, (int) rectF6.top, (int) rectF6.right, (int) rectF6.bottom);
            } else {
                f6 = M4;
            }
            s55 s55Var = this.K0;
            float d6 = this.L0.d((s55Var == null || s55Var.R) ? false : true);
            int i = this.j0;
            float d7 = this.g0.d(i == 0 || i == 1);
            RectF rectF8 = this.r0;
            if (!z6 || f >= 1.0f) {
                f7 = d7;
                rectF2 = rectF8;
                f8 = 1.0f;
                rectF2.set(rectF6);
                U1 = z6 ? 1.0f : cm.U1(0.85f, 1.0f, f);
                min = Math.min(1.0f, f) * 1.0f;
                f9 = min;
            } else {
                float max = Math.max(0.0f, f);
                float f19 = 1.0f - max;
                float pow = 1.0f - ((float) Math.pow(f19, 3.0d));
                float min2 = 1.0f - Math.min(1.0f, max / 0.55f);
                float sin = ((((float) Math.sin(Math.min(1.0f, max / 0.8f) * 3.141592653589793d)) * 0.07f * f19) + ((1.0f - (min2 * min2)) * 0.38f) + 0.62f) * f6;
                float max2 = Math.max(sin, cm.U1(f6 * 0.62f, rectF6.width(), pow));
                float f20 = rectF6.left;
                float f21 = rectF6.bottom;
                f7 = d7;
                rectF2 = rectF8;
                rectF2.set(f20, f21 - sin, max2 + f20, f21);
                f8 = 1.0f;
                min = Math.min(1.0f, max * 3.0f) * 1.0f;
                U1 = 1.0f;
                f9 = Math.max(0.0f, Math.min(1.0f, (max - 0.62f) / 0.38f)) * 1.0f;
            }
            canvas2.save();
            float f22 = (f8 - (f7 * 0.04f)) * U1;
            float f23 = f8;
            canvas2.scale(f22, f22, rectF6.left + cm.M(18.0f), rectF6.bottom);
            if (!z6 || f >= f23 || rectF2.width() <= 0.0f) {
                float f24 = min;
                f10 = d4;
                f11 = f;
                joVar = joVar2;
                rectF = rectF5;
                z2 = false;
                z3 = true;
                rectF3 = rectF6;
                rectF4 = rectF7;
                f2 = d3;
                paint = paint2;
                c(canvas2, this.L, rectF3, f24);
                canvas2 = canvas;
                j95.a(canvas2, rectF3.left, rectF3.top, rectF3.right, rectF3.bottom, rectF3.height() / 2.0f, this.l0, this.p0 * f24, this.o0);
            } else {
                c(canvas2, this.L, rectF2, min);
                RectF rectF9 = rectF2;
                f10 = d4;
                joVar = joVar2;
                rectF = rectF5;
                rectF3 = rectF6;
                z2 = false;
                z3 = true;
                f2 = d3;
                paint = paint2;
                f11 = f;
                rectF4 = rectF7;
                j95.a(canvas, rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, rectF2.height() / 2.0f, this.l0, min * this.p0, this.o0);
                this.t0.rewind();
                this.t0.addRoundRect(rectF9, rectF9.height() / 2.0f, rectF9.height() / 2.0f, Path.Direction.CW);
                canvas.clipPath(this.t0);
                canvas2 = canvas;
            }
            if (f9 > 0.0f) {
                float M9 = rectF3.left + cm.M(12.0f);
                float centerY = rectF3.centerY();
                int i2 = (int) (f9 * 255.0f);
                if (d5 < 1.0f) {
                    f12 = 0.01f;
                    sc scVar = this.e;
                    scVar.setAlpha((int) (i2 * (1.0f - d5)));
                    canvas2.save();
                    float U12 = cm.U1(1.0f, 0.6f, d5);
                    canvas2.scale(U12, U12, cm.M(12.0f) + M9, centerY);
                    f13 = 0.4f;
                    scVar.setBounds((int) M9, (int) (centerY - cm.M(12.0f)), (int) (cm.M(24.0f) + M9), (int) (cm.M(12.0f) + centerY));
                    scVar.draw(canvas2);
                    canvas2.restore();
                } else {
                    f12 = 0.01f;
                    f13 = 0.4f;
                }
                if (d5 > 0.0f) {
                    int i3 = this.m0;
                    Paint paint3 = this.w0;
                    paint3.setColor(i3);
                    paint3.setAlpha((int) (i2 * d5));
                    float U13 = cm.U1(0.6f, 1.0f, d5) * cm.O(5.0f);
                    RectF rectF10 = cm.P;
                    f14 = M9;
                    rectF10.set((cm.M(12.0f) + M9) - U13, centerY - U13, f14 + cm.M(12.0f) + U13, U13 + centerY);
                    canvas2.drawRoundRect(rectF10, cm.O(2.2f), cm.O(2.2f), paint3);
                } else {
                    f14 = M9;
                }
                float M10 = f14 + cm.M(6.0f) + cm.M(24.0f);
                joVar4.C = i2;
                joVar4.setBounds((int) M10, (int) (centerY - cm.M(12.0f)), (int) (cm.M(240.0f) + M10), (int) (cm.M(12.0f) + centerY));
                if (textPaint.getShader() != null) {
                    textPaint.setShader(null);
                }
                canvas2.save();
                float M11 = M10 - cm.M(2.0f);
                float f25 = rectF3.top;
                boolean z8 = this.u0;
                float f26 = rectF3.right;
                if (z8) {
                    M = cm.M(6.0f);
                } else {
                    f26 = (((f26 - cm.M(10.0f)) - cm.M(14.0f)) - cm.M(8.0f)) - cm.M(1.0f);
                    M = cm.M(4.0f);
                }
                canvas2.clipRect(M11, f25, f26 - M, rectF3.bottom);
                joVar4.draw(canvas2);
                if (f10 > f12) {
                    float c = joVar4.c() + M10 + cm.M(3.0f);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    int i4 = this.m0;
                    Paint paint4 = this.I;
                    paint4.setColor(i4);
                    for (?? r2 = z2; r2 < 3; r2++) {
                        float f27 = c;
                        paint4.setAlpha((int) (i2 * f10 * ((Math.max(0.0f, (float) Math.sin((((r51 - this.x0) / 1200.0f) - (((float) r2) * 0.18f)) * 3.141592653589793d * 2.0d)) * 0.65f) + 0.35f)));
                        canvas2.drawCircle((cm.M(4.5f) * r2) + f27, cm.M(4.5f) + centerY, cm.O(1.4f), paint4);
                        c = f27;
                        uptimeMillis = uptimeMillis;
                    }
                    invalidate();
                }
                canvas2.restore();
                float M12 = (((rectF3.right - cm.M(10.0f)) - cm.M(14.0f)) - cm.M(8.0f)) - cm.M(1.0f);
                int p1 = (j6c.p1(0.14f, this.m0) >>> 24) & v18.d4;
                Paint paint5 = this.H;
                paint5.setAlpha(p1);
                int alpha = paint5.getAlpha();
                float f28 = 1.0f - d5;
                paint5.setAlpha((int) (alpha * f9 * f28));
                canvas2.drawRect(M12, centerY - cm.M(9.0f), cm.O(1.0f) + M12, cm.M(9.0f) + centerY, paint5);
                paint5.setAlpha(alpha);
                boolean z9 = this.u0;
                RectF rectF11 = this.T;
                if (z9) {
                    rectF11.setEmpty();
                } else {
                    rectF11.set(M12 - cm.M(4.0f), rectF3.top, rectF3.right, rectF3.bottom);
                }
                float M13 = (rectF3.right - cm.M(10.0f)) - cm.M(7.0f);
                paint.setAlpha((int) (i2 * f28));
                canvas2.save();
                canvas2.translate(M13, ((centerY - cm.O(1.9f)) - cm.O(f13)) - (cm.O(1.0f) * d6));
                canvas2.drawPath(this.K, paint);
                canvas2.restore();
            } else {
                f12 = 0.01f;
                f13 = 0.4f;
            }
            canvas2.restore();
            float d8 = this.e0.d(this.a0) * f11;
            if (d8 > f12) {
                float d9 = this.h0.d(this.j0 == 2 ? z3 : z2);
                rectF4.set(rectF3.right + cm.M(6.0f), rectF3.top, rectF3.right + cm.M(6.0f) + f6, rectF3.bottom);
                float U14 = (1.0f - (d9 * 0.08f)) * cm.U1(f13, 1.0f, d8);
                canvas2.save();
                canvas2.scale(U14, U14, rectF4.centerX(), rectF4.centerY());
                float min3 = Math.min(1.0f, d8 * 1.5f) * 1.0f;
                c(canvas2, this.M, rectF4, min3);
                j95.a(canvas2, rectF4.left, rectF4.top, rectF4.right, rectF4.bottom, rectF4.height() / 2.0f, this.l0, this.p0 * min3, this.o0);
                int centerX = (int) rectF4.centerX();
                int centerY2 = (int) rectF4.centerY();
                int M14 = centerX - cm.M(12.0f);
                int M15 = centerY2 - cm.M(12.0f);
                int M16 = cm.M(12.0f) + centerX;
                int M17 = cm.M(12.0f) + centerY2;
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
            float M18 = cm.M(36.0f);
            RectF rectF13 = rectF;
            float M19 = rectF13.top - cm.M(8.0f);
            float f29 = M19 - M18;
            float M20 = rectF13.left + cm.M(f3);
            float M21 = rectF13.left + cm.M(f3) + f16;
            RectF rectF14 = this.U;
            rectF14.set(M20, f29, M21, M19);
            float f30 = rectF14.right + f15;
            rectF12.set(f30, f29, this.E0 + f30, M19);
            View view2 = this.d;
            if (Math.abs(view2.getLeft() - rectF12.left) > 1.0f || Math.abs(view2.getTop() - rectF12.top) > 1.0f || Math.abs(view2.getRight() - rectF12.right) > 1.0f || view2.getHeight() != ((int) M18)) {
                view2.layout((int) rectF12.left, (int) rectF12.top, (int) rectF12.right, (int) rectF12.bottom);
            }
            float f31 = f2;
            float max3 = Math.max(0.0f, Math.min(1.0f, f31));
            float B = cyb.B(max3, f3, 3.0f, max3 * max3);
            float f32 = f31 * 1.5f;
            float max4 = Math.max(0.0f, Math.min(1.0f, f32));
            float d10 = this.i0.d(this.j0 == 3 ? z3 : z2);
            canvas2.save();
            float f33 = 1.0f - B;
            canvas2.translate(0.0f, cm.M(6.0f) * f33);
            float f34 = (B * 0.1f) + 0.9f;
            float B2 = cyb.B(d10, 0.06f, 1.0f, f34);
            canvas2.scale(B2, B2, rectF14.centerX(), rectF14.centerY());
            c(canvas2, this.O, rectF14, max4);
            float f35 = M18 / 2.0f;
            j95.a(canvas2, rectF14.left, rectF14.top, rectF14.right, rectF14.bottom, f35, this.l0, this.p0 * max4, this.o0);
            int centerX2 = (int) rectF14.centerX();
            int centerY3 = (int) rectF14.centerY();
            int M22 = cm.M(18.5f);
            float f36 = M22 / 2.0f;
            float f37 = centerX2 - f36;
            int round = Math.round(f37);
            float f38 = centerY3 - f36;
            int round2 = Math.round(f38);
            int round3 = Math.round(f37) + M22;
            int round4 = Math.round(f38) + M22;
            Drawable drawable2 = this.n;
            drawable2.setBounds(round, round2, round3, round4);
            float f39 = max4 * 255.0f;
            int i5 = (int) f39;
            drawable2.setAlpha(i5);
            drawable2.draw(canvas2);
            canvas2.restore();
            float d11 = this.J0.d(this.j0 == 4 ? z3 : z2);
            canvas2.save();
            canvas2.translate(0.0f, cm.M(6.0f) * f33);
            float f40 = (1.0f - (d11 * 0.04f)) * f34;
            canvas2.scale(f40, f40, rectF12.left + cm.M(18.0f), rectF12.bottom);
            c(canvas2, this.N, rectF12, max4);
            j95.a(canvas2, rectF12.left, rectF12.top, rectF12.right, rectF12.bottom, f35, this.l0, this.p0 * max4, this.o0);
            float centerY4 = rectF12.centerY();
            int M23 = (int) (rectF12.left + cm.M(12.0f));
            int M24 = (int) (centerY4 - cm.M(9.0f));
            int M25 = cm.M(18.0f) + M23;
            int M26 = cm.M(18.0f) + M24;
            Drawable drawable3 = this.r;
            drawable3.setBounds(M23, M24, M25, M26);
            drawable3.setAlpha(i5);
            drawable3.draw(canvas2);
            float M27 = (rectF12.right - cm.M(13.0f)) - cm.M(4.0f);
            float M28 = rectF12.left + cm.M(12.0f) + cm.M(18.0f) + cm.M(6.0f);
            jo joVar5 = joVar;
            joVar5.C = (int) (cm.U1(0.5f, 1.0f, this.H0.d(this.D0)) * f39);
            float O = centerY4 - cm.O(1.0f);
            joVar5.setBounds((int) M28, (int) (O - cm.M(12.0f)), (int) (M28 + cm.M(240.0f)), (int) (O + cm.M(12.0f)));
            canvas2.save();
            canvas2.clipRect(rectF12.left, rectF12.top, M27 - cm.M(8.0f), rectF12.bottom);
            joVar5.draw(canvas2);
            canvas2.restore();
            int alpha2 = paint.getAlpha();
            paint.setAlpha((int) (alpha2 * max4));
            canvas2.save();
            canvas2.translate(M27, centerY4 - cm.O(1.9f));
            canvas2.drawPath(this.K, paint);
            canvas2.restore();
            paint.setAlpha(alpha2);
            canvas2.restore();
            b(canvas2, this.I0, rectF13.left + cm.M(2.0f), ((rectF13.top - cm.M(8.0f)) - cm.M(36.0f)) - cm.M(8.0f), this.m0, this.l0, Math.max(0.0f, Math.min(1.0f, f32)));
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
                    RectF rectF2 = cm.P;
                    rectF2.set(rectF);
                    rectF2.inset(-cm.M(4.0f), -cm.M(4.0f));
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
                            ns3 ns3Var = this.a;
                            if (i == 0) {
                                byte b4 = ns3Var.r;
                                if (b4 == 1) {
                                    ns3Var.w();
                                } else if (b4 == 3) {
                                    ns3Var.b(ns3Var.N);
                                }
                            } else {
                                jr3 jr3Var = kr3.c;
                                byte b5 = 4;
                                Runnable runnable2 = null;
                                if (i == 1) {
                                    e eVar = ns3Var.f;
                                    Context context = ns3Var.h;
                                    f6c f6cVar = ns3Var.n;
                                    byte b6 = ns3Var.r;
                                    if (b6 == 3 || b6 == 4) {
                                        s55 s55Var = new s55(context, this.c, f6cVar, new gs3(ns3Var, b5));
                                        s55Var.f0 = true;
                                        s55Var.n = cm.M(316.0f);
                                        s55Var.P = cm.M(220.0f);
                                        s55Var.e0 = true;
                                        s55Var.O = 0;
                                        int u0 = j6c.u0(j6c.A6, f6cVar);
                                        s55Var.a(new gfa(context, u0, j6c.u0(j6c.z8, f6cVar)), 44, new hs3(ns3Var, b5));
                                        String str = ns3Var.O;
                                        if (str == null) {
                                            str = rmc.C0();
                                        }
                                        if (str == null) {
                                            str = boc.j();
                                        }
                                        String str2 = str;
                                        jr3 jr3Var2 = new jr3(rmc.A0(rmc.F0(str2, null, null, false)), 0L, null, false);
                                        jr3Var2.e = str2;
                                        jr3Var2.f = R.drawable.outline_ai_translate2;
                                        ms3 ms3Var = new ms3(ns3Var.h, jr3Var2, u0, eVar.a.U, false);
                                        String M02 = on6.M0(2131754959, null);
                                        String a = jr3Var2.a();
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M02);
                                        boolean isEmpty = TextUtils.isEmpty(a);
                                        TextView textView = ms3Var.a;
                                        if (!isEmpty) {
                                            spannableStringBuilder.append((CharSequence) "  ");
                                            int length = spannableStringBuilder.length();
                                            spannableStringBuilder.append((CharSequence) a);
                                            spannableStringBuilder.setSpan(new ForegroundColorSpan(j6c.p1(0.5f, textView.getCurrentTextColor())), length, spannableStringBuilder.length(), 33);
                                        }
                                        textView.setText(spannableStringBuilder);
                                        s55Var.a(ms3Var, 44, null);
                                        ms3Var.setOnClickListener(new rf2(ns3Var, str2, jr3Var2, u0, s55Var, (byte) 1));
                                        ArrayList c = ns3Var.K.c();
                                        c.add(jr3Var);
                                        int size = c.size();
                                        int i2 = 0;
                                        while (i2 < size) {
                                            Object obj = c.get(i2);
                                            i2++;
                                            jr3 jr3Var3 = (jr3) obj;
                                            s55Var.a(new ms3(ns3Var.h, jr3Var3, u0, eVar.a.U, jr3Var3 == ns3Var.N && ns3Var.M != null), 44, new gj3(ns3Var, jr3Var3, (byte) 17));
                                        }
                                        dt3 dt3Var = ns3Var.w;
                                        dt3Var.K0 = s55Var;
                                        dt3Var.addView(s55Var, new FrameLayout.LayoutParams(-1, -1));
                                        dt3Var.invalidate();
                                        s55Var.setFocusableInTouchMode(true);
                                        s55Var.setOnKeyListener(new g02(s55Var, (byte) 2));
                                        s55Var.requestFocus();
                                        s55Var.U = new hs3(ns3Var, (byte) 5);
                                        s55Var.g();
                                    }
                                } else if (i == 3) {
                                    if (ns3Var.r == 1) {
                                        ns3Var.w();
                                    }
                                    e eVar2 = ns3Var.f;
                                    k6b k6bVar = new k6b();
                                    zw1 zw1Var = eVar2.a.H3;
                                    if (zw1Var != null) {
                                        zw1Var.presentFragment(k6bVar);
                                    }
                                } else if (i == 4) {
                                    ns3Var.w.a();
                                    Context context2 = ns3Var.h;
                                    f6c f6cVar2 = ns3Var.n;
                                    s55 s55Var2 = new s55(context2, this.d, f6cVar2, new gs3(ns3Var, b2));
                                    s55Var2.f0 = true;
                                    s55Var2.n = cm.M(316.0f);
                                    s55Var2.P = cm.M(200.0f);
                                    s55Var2.e0 = true;
                                    s55Var2.O = 0;
                                    int u02 = j6c.u0(j6c.A6, f6cVar2);
                                    boolean C = DictationAsr.C();
                                    s55Var2.a(new m7(ns3Var.h, on6.M0(2131744860, null), null, u02, C), 44, new hs3(ns3Var, b3));
                                    String[] S = DictationAsr.S();
                                    int length2 = S.length;
                                    int i3 = 0;
                                    while (i3 < length2) {
                                        String str3 = S[i3];
                                        boolean z = (C || !DictationAsr.G(str3)) ? 0 : b3;
                                        yr3 Z = DictationAsr.Z(str3);
                                        if (Z != null) {
                                            strArr = Z.d(str3);
                                            b = 0;
                                        } else {
                                            b = 0;
                                            strArr = new String[0];
                                        }
                                        int length3 = strArr.length;
                                        Context context3 = ns3Var.h;
                                        if (length3 < 2) {
                                            s55Var2.a(new m7(context3, ns3.t(str3), null, u02, z), 44, new is3(ns3Var, str3, b));
                                            runnable = runnable2;
                                        } else {
                                            m7 m7Var = new m7(context3, ns3.t(str3), ns3.S(DictationAsr.A0(Z, str3)), u02, z);
                                            s55Var2.a(m7Var, 54, runnable2);
                                            runnable = runnable2;
                                            m7Var.setOnClickListener(new js3(ns3Var, Z, str3, strArr, u02, z, s55Var2));
                                        }
                                        i3++;
                                        runnable2 = runnable;
                                        b3 = 1;
                                    }
                                    dt3 dt3Var2 = ns3Var.w;
                                    dt3Var2.K0 = s55Var2;
                                    dt3Var2.addView(s55Var2, new FrameLayout.LayoutParams(-1, -1));
                                    dt3Var2.invalidate();
                                    s55Var2.setFocusableInTouchMode(true);
                                    s55Var2.setOnKeyListener(new g02(s55Var2, (byte) 1));
                                    s55Var2.requestFocus();
                                    s55Var2.U = new hs3(ns3Var, (byte) 2);
                                    s55Var2.g();
                                } else {
                                    String str4 = ns3Var.M;
                                    if (str4 != null && ns3Var.r == 3) {
                                        ns3Var.M = null;
                                        ns3Var.y(str4);
                                        ns3Var.N = jr3Var;
                                        ns3Var.w.setRevert(false);
                                        ns3Var.w.e(jr3Var.a(), false);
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
            str2 = xv2.n(1, 0, str2);
        } else if (str2.endsWith("...")) {
            str2 = xv2.n(3, 0, str2);
        }
        this.s.t(str2, true, true);
        invalidate();
    }

    public final void f() {
        int i = j6c.X5;
        f6c f6cVar = this.b;
        this.l0 = cm.B(j6c.u0(i, f6cVar)) < 0.5f;
        int u0 = j6c.u0(j6c.A6, f6cVar);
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
        this.H.setColor(j6c.p1(0.14f, this.m0));
        Paint paint = this.y;
        paint.setColor(16777216);
        paint.setShadowLayer(cm.M(8.0f), 0.0f, cm.M(2.0f), this.l0 ? 1426063360 : 570425344);
        hn0 hn0Var = this.L;
        if (hn0Var != null) {
            hn0Var.updateColors();
        }
        hn0 hn0Var2 = this.M;
        if (hn0Var2 != null) {
            hn0Var2.updateColors();
        }
        hn0 hn0Var3 = this.N;
        if (hn0Var3 != null) {
            hn0Var3.updateColors();
        }
        hn0 hn0Var4 = this.O;
        if (hn0Var4 != null) {
            hn0Var4.updateColors();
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

    public void setGearGlass(hn0 hn0Var) {
        this.O = hn0Var;
        if (hn0Var != null) {
            hn0Var.s(cm.M(18.0f));
        }
    }

    public void setIsland(boolean z) {
        if (this.W == z) {
            return;
        }
        this.W = z;
        if (z) {
            this.d0.e(true, 0.0f);
            this.c0.e(true, 0.0f);
            this.q0 = true;
            sc scVar = this.e;
            Objects.requireNonNull(scVar);
            cm.g3(new rc(scVar, (byte) 1), 160L);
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
            this.v0.e(true, z ? 1.0f : 0.0f);
        }
        if (!z) {
            sc scVar = this.e;
            Objects.requireNonNull(scVar);
            cm.g3(new rc(scVar, (byte) 1), 120L);
        }
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.e || drawable == this.s || drawable == this.A0 || super.verifyDrawable(drawable);
    }
}
