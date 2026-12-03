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
import org.telegram.ui.Components.d;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rp3 extends FrameLayout {
    public static TextPaint K0;
    public static Paint L0;
    public boolean A0;
    public float B0;
    public final tm C0;
    public final tm D0;
    public final Paint E;
    public final tm E0;
    public final Paint F;
    public String[] F0;
    public final Paint G;
    public final tm G0;
    private final Path H;
    public hz4 H0;
    public gm0 I;
    public final tm I0;
    public gm0 J;
    public gm0 K;
    public gm0 L;
    public final RectF M;
    public final RectF N;
    public final RectF O;
    public final RectF P;
    public final RectF Q;
    public final RectF R;
    public final int[] S;
    public boolean T;
    public boolean U;
    public boolean V;
    public final tm W;
    public final cp3 a;
    public final tm a0;
    public final rtb b;
    public final tm b0;
    public final View c;
    public final tm c0;
    public final View d;
    public final tm d0;
    public final oc e;
    public final tm e0;
    public final Drawable f;
    public final tm f0;
    public int g0;
    public final Drawable h;
    public boolean h0;
    public boolean i0;
    public int j0;
    public int k0;
    public float l0;
    public float m0;
    public final Drawable n;
    public boolean n0;
    public final RectF o0;
    public float p0;
    private final Path q0;
    public final Drawable r;
    public boolean r0;
    public final tn s;
    public final tm s0;
    public final Paint t0;
    public long u0;
    public final tm v0;
    public final Paint w;
    public final String w0;
    public final Paint x;
    public final tn x0;
    public final Paint y;
    public boolean y0;
    public boolean z0;
    public static final j63 J0 = new j63(0.34d, 1.32d, 0.5d, 1.0d);
    public static final RectF M0 = new RectF();
    public static final float N0 = ol.M(36.0f);
    public static final float O0 = ol.M(8.0f);

    public rp3(Context context, rtb rtbVar, cp3 cp3Var) {
        super(context);
        this.w = new Paint(1);
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Paint(1);
        this.E = new Paint(1);
        new Paint(1);
        this.F = new Paint(1);
        Paint paint2 = new Paint(1);
        this.G = paint2;
        Path path = new Path();
        this.H = path;
        this.M = new RectF();
        this.N = new RectF();
        this.O = new RectF();
        this.P = new RectF();
        this.Q = new RectF();
        this.R = new RectF();
        this.S = new int[2];
        this.W = new tm(this, 0L, 280L, new j63(0.0f, 0.0f, 1.0f, 1.0f));
        j63 j63Var = j63.h;
        this.a0 = new tm(this, 0L, 240L, j63Var);
        j63 j63Var2 = J0;
        this.b0 = new tm(this, 0L, 460L, j63Var2);
        j63 j63Var3 = j63.g;
        this.c0 = new tm(this, 0L, 260L, j63Var3);
        this.d0 = new tm(this, 0L, 160L, j63Var);
        this.e0 = new tm(this, 0L, 160L, j63Var);
        this.f0 = new tm(this, 0L, 160L, j63Var);
        this.g0 = -1;
        this.o0 = new RectF();
        this.p0 = -1.0f;
        this.q0 = new Path();
        this.s0 = new tm(this, 0L, 300L, j63Var);
        this.t0 = new Paint(1);
        this.v0 = new tm(this, 0L, 260L, j63Var3);
        String M02 = of6.M0(2131744973, null);
        this.w0 = M02;
        this.z0 = true;
        this.C0 = new tm(this, 0L, 380L, j63Var2);
        this.D0 = new tm(this, 0L, 260L, j63Var3);
        this.E0 = new tm(this, 0L, 260L, j63Var3);
        this.G0 = new tm(this, 0L, 160L, j63Var);
        this.I0 = new tm(this, 0L, 300L, j63Var);
        this.a = cp3Var;
        this.b = rtbVar;
        setWillNotDraw(false);
        setClipChildren(false);
        View view = new View(context);
        this.c = view;
        addView(view, new FrameLayout.LayoutParams(ol.M(10.0f), ol.M(10.0f)));
        View view2 = new View(context);
        this.d = view2;
        addView(view2, new FrameLayout.LayoutParams(ol.M(10.0f), ol.M(10.0f)));
        oc ocVar = new oc(context);
        this.e = ocVar;
        ocVar.setCallback(this);
        this.f = context.getResources().getDrawable(R.drawable.arrow_more).mutate();
        this.h = z00.e(context, R.drawable.chats_undo);
        this.n = z00.e(context, R.drawable.msg_settings);
        this.r = z00.e(context, R.drawable.msg_language);
        tn tnVar = new tn(false, false, false);
        this.s = tnVar;
        tnVar.n(0.33f, 260L, j63Var3);
        tnVar.A = true;
        tnVar.w(ol.M(15.0f));
        tnVar.x(ol.o());
        tnVar.setCallback(this);
        tnVar.t(of6.M0(2131744966, null), false, true);
        tn tnVar2 = new tn(false, false, false);
        this.x0 = tnVar2;
        tnVar2.n(0.33f, 260L, j63Var3);
        tnVar2.w(ol.M(15.0f));
        tnVar2.x(ol.o());
        tnVar2.setCallback(this);
        tnVar2.t(M02, false, true);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(ol.O(1.75f));
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        path.moveTo(-ol.O(3.8f), ol.O(3.8f));
        path.lineTo(0.0f, 0.0f);
        path.lineTo(ol.O(3.8f), ol.O(3.8f));
        paint.setStyle(style);
        paint.setStrokeWidth(ol.O(0.66f));
        f();
    }

    public static void b(Canvas canvas, String[] strArr, float f, float f2, int i, boolean z, float f3) {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        float f4 = 0.0f;
        if (f3 > 0.0f) {
            if (K0 == null) {
                TextPaint textPaint = new TextPaint(1);
                K0 = textPaint;
                textPaint.setTypeface(Typeface.MONOSPACE);
                L0 = new Paint(1);
            }
            K0.setTextSize(ol.M(12.0f));
            K0.setColor(i);
            K0.setAlpha((int) (255.0f * f3));
            for (String str : strArr) {
                f4 = Math.max(f4, K0.measureText(str));
            }
            float M = ol.M(16.0f);
            float M2 = ol.M(12.0f);
            float M3 = ol.M(8.0f);
            float M4 = ol.M(14.0f);
            float i2 = wt2.i(M2, 2.0f, f, f4);
            RectF rectF = M0;
            rectF.set(f, (f2 - (M3 * 2.0f)) - (strArr.length * M), i2, f2);
            L0.setStyle(Paint.Style.FILL);
            L0.setColor(z ? -265934287 : -167772161);
            L0.setAlpha((int) (r11.getAlpha() * f3));
            canvas.drawRoundRect(rectF, M4, M4, L0);
            L0.setStyle(Paint.Style.STROKE);
            L0.setStrokeWidth(ol.O(0.66f));
            L0.setColor(z ? 654311423 : 335544320);
            L0.setAlpha((int) (r11.getAlpha() * f3));
            canvas.drawRoundRect(rectF, M4, M4, L0);
            for (int i3 = 0; i3 < strArr.length; i3++) {
                canvas.drawText(strArr[i3], rectF.left + M2, (i3 * M) + rectF.top + M3 + ol.M(12.0f), K0);
            }
        }
    }

    public final void a() {
        hz4 hz4Var = this.H0;
        if (hz4Var == null || hz4Var.O) {
            return;
        }
        hz4Var.c(null);
        invalidate();
    }

    public final void c(Canvas canvas, gm0 gm0Var, RectF rectF, float f) {
        if (f <= 0.0f) {
            return;
        }
        float height = rectF.height() / 2.0f;
        if (gm0Var != null) {
            if (gm0Var == this.I && Math.abs(this.p0 - height) > 0.5f) {
                this.p0 = height;
                gm0Var.s(height);
            }
            gm0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            gm0Var.setAlpha((int) (f * 255.0f));
            gm0Var.draw(canvas);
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
        float M = ol.M(4.0f);
        if (this.y0 && this.C0.c > 0.7f) {
            RectF rectF = this.P;
            if (!rectF.isEmpty() && f2 >= rectF.top - M && f2 <= rectF.bottom + M) {
                RectF rectF2 = this.R;
                float f3 = rectF2.left - M;
                float f4 = O0;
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
        if (this.T && this.W.c >= 0.7f) {
            RectF rectF3 = this.O;
            if (!rectF3.isEmpty() && f >= rectF3.left - M && f <= rectF3.right + M && f2 >= rectF3.top - M && f2 <= rectF3.bottom + M) {
                return 2;
            }
            RectF rectF4 = this.N;
            if (!rectF4.isEmpty() && f2 >= rectF4.top - M && f2 <= rectF4.bottom + M && f >= rectF4.left - M && f <= rectF4.right + M) {
                RectF rectF5 = this.Q;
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
        tn tnVar;
        RectF rectF;
        boolean z2;
        boolean z3;
        float f2;
        float f3;
        Paint paint;
        tn tnVar2;
        float f4;
        float f5;
        float f6;
        float f7;
        RectF rectF2;
        float f8;
        float S1;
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
        boolean z4 = this.T;
        tm tmVar = this.W;
        float d = tmVar.d(z4);
        float d2 = this.a0.d(!this.T);
        if (!this.T) {
            d = Math.min(1.0f, d) * (1.0f - d2);
        }
        if (this.T || d2 < 1.0f) {
            f = d;
        } else {
            tmVar.e(true, 0.0f);
            f = 0.0f;
        }
        float d3 = this.C0.d(this.y0);
        float M2 = ol.M(6.0f) + ol.M(18.0f) + ol.M(12.0f);
        tn tnVar3 = this.x0;
        float M3 = M2 + tnVar3.d + ol.M(8.0f) + ol.M(8.0f) + ol.M(13.0f);
        boolean z5 = this.z0;
        tm tmVar2 = this.D0;
        if (z5) {
            this.z0 = false;
            tmVar2.e(true, M3);
        }
        this.B0 = tmVar2.e(false, M3);
        RectF rectF5 = this.M;
        if ((f > 0.0f || d3 > 0.0f) && this.a.p(rectF5)) {
            getLocationInWindow(this.S);
            rectF5.offset(-r5[0], -r5[1]);
            z = true;
        } else {
            z = false;
        }
        float f15 = O0;
        float f16 = N0;
        RectF rectF6 = this.N;
        RectF rectF7 = this.O;
        Paint paint2 = this.G;
        if (f <= 0.0f || !z) {
            tnVar = tnVar3;
            rectF = rectF5;
            z2 = false;
            z3 = true;
            f2 = d3;
            f3 = 2.0f;
            paint = paint2;
            rectF6.setEmpty();
            rectF7.setEmpty();
        } else {
            boolean z6 = this.T;
            float M4 = ol.M(36.0f);
            f3 = 2.0f;
            float d4 = this.v0.d(this.V);
            tn tnVar4 = this.s;
            float f17 = tnVar4.d;
            TextPaint textPaint = tnVar4.a;
            float M5 = (ol.M(16.0f) * (this.V ? 1.0f : 0.0f)) + f17;
            float d5 = this.s0.d(this.r0);
            float M6 = ((1.0f - (this.r0 ? 1.0f : 0.0f)) * (ol.M(10.0f) + ol.M(14.0f) + ol.M(8.0f) + ol.M(1.0f))) + ol.M(6.0f) + ol.M(24.0f) + ol.M(12.0f) + M5 + ol.M(12.0f) + (this.r0 ? ol.M(4.0f) : 0);
            boolean z7 = this.n0;
            tm tmVar3 = this.c0;
            if (z7) {
                tnVar2 = tnVar3;
                this.n0 = false;
                tmVar3.e(true, M6);
            } else {
                tnVar2 = tnVar3;
            }
            float e = tmVar3.e(false, M6);
            float M7 = rectF5.left + ol.M(2.0f);
            if (this.y0) {
                f4 = e;
                f5 = f16 + f15 + this.B0 + f15;
            } else {
                f4 = e;
                f5 = 0.0f;
            }
            float f18 = M7 + f5;
            float M8 = rectF5.top - ol.M(8.0f);
            rectF6.set(f18, M8 - M4, f18 + f4, M8);
            View view = this.c;
            if (Math.abs(view.getLeft() - rectF6.left) > 1.0f || Math.abs(view.getTop() - rectF6.top) > 1.0f || Math.abs(view.getWidth() - rectF6.width()) > 1.0f || view.getHeight() != ((int) M4)) {
                f6 = M4;
                view.layout((int) rectF6.left, (int) rectF6.top, (int) rectF6.right, (int) rectF6.bottom);
            } else {
                f6 = M4;
            }
            hz4 hz4Var = this.H0;
            float d6 = this.I0.d((hz4Var == null || hz4Var.O) ? false : true);
            int i = this.g0;
            float d7 = this.d0.d(i == 0 || i == 1);
            RectF rectF8 = this.o0;
            if (!z6 || f >= 1.0f) {
                f7 = d7;
                rectF2 = rectF8;
                f8 = 1.0f;
                rectF2.set(rectF6);
                S1 = z6 ? 1.0f : ol.S1(0.85f, 1.0f, f);
                min = Math.min(1.0f, f) * 1.0f;
                f9 = min;
            } else {
                float max = Math.max(0.0f, f);
                float f19 = 1.0f - max;
                float pow = 1.0f - ((float) Math.pow(f19, 3.0d));
                float min2 = 1.0f - Math.min(1.0f, max / 0.55f);
                float sin = ((((float) Math.sin(Math.min(1.0f, max / 0.8f) * 3.141592653589793d)) * 0.07f * f19) + ((1.0f - (min2 * min2)) * 0.38f) + 0.62f) * f6;
                float max2 = Math.max(sin, ol.S1(f6 * 0.62f, rectF6.width(), pow));
                float f20 = rectF6.left;
                float f21 = rectF6.bottom;
                f7 = d7;
                rectF2 = rectF8;
                rectF2.set(f20, f21 - sin, max2 + f20, f21);
                f8 = 1.0f;
                min = Math.min(1.0f, max * 3.0f) * 1.0f;
                S1 = 1.0f;
                f9 = Math.max(0.0f, Math.min(1.0f, (max - 0.62f) / 0.38f)) * 1.0f;
            }
            canvas2.save();
            float f22 = (f8 - (f7 * 0.04f)) * S1;
            float f23 = f8;
            canvas2.scale(f22, f22, rectF6.left + ol.M(18.0f), rectF6.bottom);
            if (!z6 || f >= f23 || rectF2.width() <= 0.0f) {
                float f24 = min;
                f10 = d4;
                f11 = f;
                tnVar = tnVar2;
                rectF = rectF5;
                z2 = false;
                z3 = true;
                rectF3 = rectF6;
                rectF4 = rectF7;
                f2 = d3;
                paint = paint2;
                c(canvas2, this.I, rectF3, f24);
                canvas2 = canvas;
                l25.a(canvas2, rectF3.left, rectF3.top, rectF3.right, rectF3.bottom, rectF3.height() / 2.0f, this.i0, this.m0 * f24, this.l0);
            } else {
                c(canvas2, this.I, rectF2, min);
                RectF rectF9 = rectF2;
                f10 = d4;
                tnVar = tnVar2;
                rectF = rectF5;
                rectF3 = rectF6;
                z2 = false;
                z3 = true;
                f2 = d3;
                paint = paint2;
                f11 = f;
                rectF4 = rectF7;
                l25.a(canvas, rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, rectF2.height() / 2.0f, this.i0, min * this.m0, this.l0);
                this.q0.rewind();
                this.q0.addRoundRect(rectF9, rectF9.height() / 2.0f, rectF9.height() / 2.0f, Path.Direction.CW);
                canvas.clipPath(this.q0);
                canvas2 = canvas;
            }
            if (f9 > 0.0f) {
                float M9 = rectF3.left + ol.M(12.0f);
                float centerY = rectF3.centerY();
                int i2 = (int) (f9 * 255.0f);
                if (d5 < 1.0f) {
                    f12 = 0.01f;
                    oc ocVar = this.e;
                    ocVar.setAlpha((int) (i2 * (1.0f - d5)));
                    canvas2.save();
                    float S12 = ol.S1(1.0f, 0.6f, d5);
                    canvas2.scale(S12, S12, ol.M(12.0f) + M9, centerY);
                    f13 = 0.4f;
                    ocVar.setBounds((int) M9, (int) (centerY - ol.M(12.0f)), (int) (ol.M(24.0f) + M9), (int) (ol.M(12.0f) + centerY));
                    ocVar.draw(canvas2);
                    canvas2.restore();
                } else {
                    f12 = 0.01f;
                    f13 = 0.4f;
                }
                if (d5 > 0.0f) {
                    int i3 = this.j0;
                    Paint paint3 = this.t0;
                    paint3.setColor(i3);
                    paint3.setAlpha((int) (i2 * d5));
                    float S13 = ol.S1(0.6f, 1.0f, d5) * ol.O(5.0f);
                    RectF rectF10 = ol.P;
                    f14 = M9;
                    rectF10.set((ol.M(12.0f) + M9) - S13, centerY - S13, f14 + ol.M(12.0f) + S13, S13 + centerY);
                    canvas2.drawRoundRect(rectF10, ol.O(2.2f), ol.O(2.2f), paint3);
                } else {
                    f14 = M9;
                }
                float M10 = f14 + ol.M(6.0f) + ol.M(24.0f);
                tnVar4.C = i2;
                tnVar4.setBounds((int) M10, (int) (centerY - ol.M(12.0f)), (int) (ol.M(240.0f) + M10), (int) (ol.M(12.0f) + centerY));
                if (textPaint.getShader() != null) {
                    textPaint.setShader(null);
                }
                canvas2.save();
                float M11 = M10 - ol.M(2.0f);
                float f25 = rectF3.top;
                boolean z8 = this.r0;
                float f26 = rectF3.right;
                if (z8) {
                    M = ol.M(6.0f);
                } else {
                    f26 = (((f26 - ol.M(10.0f)) - ol.M(14.0f)) - ol.M(8.0f)) - ol.M(1.0f);
                    M = ol.M(4.0f);
                }
                canvas2.clipRect(M11, f25, f26 - M, rectF3.bottom);
                tnVar4.draw(canvas2);
                if (f10 > f12) {
                    float c = tnVar4.c() + M10 + ol.M(3.0f);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    int i4 = this.j0;
                    Paint paint4 = this.F;
                    paint4.setColor(i4);
                    for (?? r2 = z2; r2 < 3; r2++) {
                        float f27 = c;
                        paint4.setAlpha((int) (i2 * f10 * ((Math.max(0.0f, (float) Math.sin((((r51 - this.u0) / 1200.0f) - (((float) r2) * 0.18f)) * 3.141592653589793d * 2.0d)) * 0.65f) + 0.35f)));
                        canvas2.drawCircle((ol.M(4.5f) * r2) + f27, ol.M(4.5f) + centerY, ol.O(1.4f), paint4);
                        c = f27;
                        uptimeMillis = uptimeMillis;
                    }
                    invalidate();
                }
                canvas2.restore();
                float M12 = (((rectF3.right - ol.M(10.0f)) - ol.M(14.0f)) - ol.M(8.0f)) - ol.M(1.0f);
                int p1 = (wtb.p1(0.14f, this.j0) >>> 24) & ds7.d4;
                Paint paint5 = this.E;
                paint5.setAlpha(p1);
                int alpha = paint5.getAlpha();
                float f28 = 1.0f - d5;
                paint5.setAlpha((int) (alpha * f9 * f28));
                canvas2.drawRect(M12, centerY - ol.M(9.0f), ol.O(1.0f) + M12, ol.M(9.0f) + centerY, paint5);
                paint5.setAlpha(alpha);
                boolean z9 = this.r0;
                RectF rectF11 = this.Q;
                if (z9) {
                    rectF11.setEmpty();
                } else {
                    rectF11.set(M12 - ol.M(4.0f), rectF3.top, rectF3.right, rectF3.bottom);
                }
                float M13 = (rectF3.right - ol.M(10.0f)) - ol.M(7.0f);
                paint.setAlpha((int) (i2 * f28));
                canvas2.save();
                canvas2.translate(M13, ((centerY - ol.O(1.9f)) - ol.O(f13)) - (ol.O(1.0f) * d6));
                canvas2.drawPath(this.H, paint);
                canvas2.restore();
            } else {
                f12 = 0.01f;
                f13 = 0.4f;
            }
            canvas2.restore();
            float d8 = this.b0.d(this.U) * f11;
            if (d8 > f12) {
                float d9 = this.e0.d(this.g0 == 2 ? z3 : z2);
                rectF4.set(rectF3.right + ol.M(6.0f), rectF3.top, rectF3.right + ol.M(6.0f) + f6, rectF3.bottom);
                float S14 = (1.0f - (d9 * 0.08f)) * ol.S1(f13, 1.0f, d8);
                canvas2.save();
                canvas2.scale(S14, S14, rectF4.centerX(), rectF4.centerY());
                float min3 = Math.min(1.0f, d8 * 1.5f) * 1.0f;
                c(canvas2, this.J, rectF4, min3);
                l25.a(canvas2, rectF4.left, rectF4.top, rectF4.right, rectF4.bottom, rectF4.height() / 2.0f, this.i0, this.m0 * min3, this.l0);
                int centerX = (int) rectF4.centerX();
                int centerY2 = (int) rectF4.centerY();
                int M14 = centerX - ol.M(12.0f);
                int M15 = centerY2 - ol.M(12.0f);
                int M16 = ol.M(12.0f) + centerX;
                int M17 = ol.M(12.0f) + centerY2;
                Drawable drawable = this.h;
                drawable.setBounds(M14, M15, M16, M17);
                drawable.setAlpha((int) (min3 * 255.0f));
                drawable.draw(canvas2);
                canvas2.restore();
            } else {
                rectF4.setEmpty();
            }
        }
        RectF rectF12 = this.P;
        if (f2 <= 0.0f || !z) {
            rectF12.setEmpty();
        } else {
            float M18 = ol.M(36.0f);
            RectF rectF13 = rectF;
            float M19 = rectF13.top - ol.M(8.0f);
            float f29 = M19 - M18;
            float M20 = rectF13.left + ol.M(f3);
            float M21 = rectF13.left + ol.M(f3) + f16;
            RectF rectF14 = this.R;
            rectF14.set(M20, f29, M21, M19);
            float f30 = rectF14.right + f15;
            rectF12.set(f30, f29, this.B0 + f30, M19);
            View view2 = this.d;
            if (Math.abs(view2.getLeft() - rectF12.left) > 1.0f || Math.abs(view2.getTop() - rectF12.top) > 1.0f || Math.abs(view2.getRight() - rectF12.right) > 1.0f || view2.getHeight() != ((int) M18)) {
                view2.layout((int) rectF12.left, (int) rectF12.top, (int) rectF12.right, (int) rectF12.bottom);
            }
            float f31 = f2;
            float max3 = Math.max(0.0f, Math.min(1.0f, f31));
            float B = ttb.B(max3, f3, 3.0f, max3 * max3);
            float f32 = f31 * 1.5f;
            float max4 = Math.max(0.0f, Math.min(1.0f, f32));
            float d10 = this.f0.d(this.g0 == 3 ? z3 : z2);
            canvas2.save();
            float f33 = 1.0f - B;
            canvas2.translate(0.0f, ol.M(6.0f) * f33);
            float f34 = (B * 0.1f) + 0.9f;
            float B2 = ttb.B(d10, 0.06f, 1.0f, f34);
            canvas2.scale(B2, B2, rectF14.centerX(), rectF14.centerY());
            c(canvas2, this.L, rectF14, max4);
            float f35 = M18 / 2.0f;
            l25.a(canvas2, rectF14.left, rectF14.top, rectF14.right, rectF14.bottom, f35, this.i0, this.m0 * max4, this.l0);
            int centerX2 = (int) rectF14.centerX();
            int centerY3 = (int) rectF14.centerY();
            int M22 = ol.M(18.5f);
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
            float d11 = this.G0.d(this.g0 == 4 ? z3 : z2);
            canvas2.save();
            canvas2.translate(0.0f, ol.M(6.0f) * f33);
            float f40 = (1.0f - (d11 * 0.04f)) * f34;
            canvas2.scale(f40, f40, rectF12.left + ol.M(18.0f), rectF12.bottom);
            c(canvas2, this.K, rectF12, max4);
            l25.a(canvas2, rectF12.left, rectF12.top, rectF12.right, rectF12.bottom, f35, this.i0, this.m0 * max4, this.l0);
            float centerY4 = rectF12.centerY();
            int M23 = (int) (rectF12.left + ol.M(12.0f));
            int M24 = (int) (centerY4 - ol.M(9.0f));
            int M25 = ol.M(18.0f) + M23;
            int M26 = ol.M(18.0f) + M24;
            Drawable drawable3 = this.r;
            drawable3.setBounds(M23, M24, M25, M26);
            drawable3.setAlpha(i5);
            drawable3.draw(canvas2);
            float M27 = (rectF12.right - ol.M(13.0f)) - ol.M(4.0f);
            float M28 = rectF12.left + ol.M(12.0f) + ol.M(18.0f) + ol.M(6.0f);
            tn tnVar5 = tnVar;
            tnVar5.C = (int) (ol.S1(0.5f, 1.0f, this.E0.d(this.A0)) * f39);
            float O = centerY4 - ol.O(1.0f);
            tnVar5.setBounds((int) M28, (int) (O - ol.M(12.0f)), (int) (M28 + ol.M(240.0f)), (int) (O + ol.M(12.0f)));
            canvas2.save();
            canvas2.clipRect(rectF12.left, rectF12.top, M27 - ol.M(8.0f), rectF12.bottom);
            tnVar5.draw(canvas2);
            canvas2.restore();
            int alpha2 = paint.getAlpha();
            paint.setAlpha((int) (alpha2 * max4));
            canvas2.save();
            canvas2.translate(M27, centerY4 - ol.O(1.9f));
            canvas2.drawPath(this.H, paint);
            canvas2.restore();
            paint.setAlpha(alpha2);
            canvas2.restore();
            b(canvas2, this.F0, rectF13.left + ol.M(2.0f), ((rectF13.top - ol.M(8.0f)) - ol.M(36.0f)) - ol.M(8.0f), this.j0, this.i0, Math.max(0.0f, Math.min(1.0f, f32)));
        }
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
    
        if (r22.g0 >= 0) goto L98;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b;
        String[] strArr;
        Runnable runnable;
        byte b2 = 3;
        boolean z = true;
        if (this.H0 != null) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                RectF rectF = this.N;
                if (!rectF.isEmpty()) {
                    RectF rectF2 = ol.P;
                    rectF2.set(rectF);
                    rectF2.inset(-ol.M(4.0f), -ol.M(4.0f));
                    this.h0 = rectF2.contains(motionEvent.getX(), motionEvent.getY());
                }
            }
            if (!this.h0) {
                return super.dispatchTouchEvent(motionEvent);
            }
            if (actionMasked == 1) {
                this.h0 = false;
                a();
                return true;
            }
            if (actionMasked == 3) {
                this.h0 = false;
                return true;
            }
        } else {
            int actionMasked2 = motionEvent.getActionMasked();
            if (actionMasked2 != 0) {
                int i = this.g0;
                if (i >= 0) {
                    if (actionMasked2 == 1) {
                        this.g0 = -1;
                        invalidate();
                        if (d(motionEvent.getX(), motionEvent.getY()) == i) {
                            try {
                                performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            cp3 cp3Var = this.a;
                            if (i == 0) {
                                byte b3 = cp3Var.r;
                                if (b3 == 1) {
                                    cp3Var.w();
                                } else if (b3 == 3) {
                                    cp3Var.c(cp3Var.K);
                                }
                            } else {
                                zn3 zn3Var = ao3.c;
                                byte b4 = 4;
                                Runnable runnable2 = null;
                                if (i == 1) {
                                    d dVar = cp3Var.f;
                                    Context context = cp3Var.h;
                                    rtb rtbVar = cp3Var.n;
                                    byte b5 = cp3Var.r;
                                    if (b5 == 3 || b5 == 4) {
                                        hz4 hz4Var = new hz4(context, this.c, rtbVar, new uo3(cp3Var, b4));
                                        hz4Var.c0 = true;
                                        hz4Var.n = ol.M(316.0f);
                                        hz4Var.M = ol.M(220.0f);
                                        hz4Var.b0 = true;
                                        hz4Var.L = 0;
                                        int v0 = wtb.v0(wtb.G6, rtbVar);
                                        hz4Var.a(new eu(context, v0, wtb.v0(wtb.F8, rtbVar)), 44, new vo3(cp3Var, b2));
                                        String str = cp3Var.L;
                                        if (str == null) {
                                            str = o9c.B0();
                                        }
                                        if (str == null) {
                                            str = yac.i();
                                        }
                                        zn3 zn3Var2 = new zn3(o9c.z0(o9c.E0(str, null, null)), 0L, null, false);
                                        zn3Var2.e = str;
                                        zn3Var2.f = R.drawable.outline_ai_translate2;
                                        bp3 bp3Var = new bp3(cp3Var.h, zn3Var2, v0, dVar.a.R, false);
                                        String M02 = of6.M0(2131754959, null);
                                        String a = zn3Var2.a();
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M02);
                                        boolean isEmpty = TextUtils.isEmpty(a);
                                        TextView textView = bp3Var.a;
                                        if (!isEmpty) {
                                            spannableStringBuilder.append((CharSequence) "  ");
                                            int length = spannableStringBuilder.length();
                                            spannableStringBuilder.append((CharSequence) a);
                                            spannableStringBuilder.setSpan(new ForegroundColorSpan(wtb.p1(0.5f, textView.getCurrentTextColor())), length, spannableStringBuilder.length(), 33);
                                        }
                                        textView.setText(spannableStringBuilder);
                                        hz4Var.a(bp3Var, 44, null);
                                        bp3Var.setOnClickListener(new ae2(cp3Var, str, zn3Var2, v0, hz4Var, (byte) 1));
                                        ArrayList c = cp3Var.H.c();
                                        c.add(zn3Var);
                                        int size = c.size();
                                        int i2 = 0;
                                        while (i2 < size) {
                                            Object obj = c.get(i2);
                                            i2++;
                                            zn3 zn3Var3 = (zn3) obj;
                                            hz4Var.a(new bp3(cp3Var.h, zn3Var3, v0, dVar.a.R, zn3Var3 == cp3Var.K && cp3Var.J != null), 44, new ui3(cp3Var, zn3Var3, (byte) 16));
                                        }
                                        rp3 rp3Var = cp3Var.w;
                                        rp3Var.H0 = hz4Var;
                                        rp3Var.addView(hz4Var, new FrameLayout.LayoutParams(-1, -1));
                                        rp3Var.invalidate();
                                        hz4Var.setFocusableInTouchMode(true);
                                        hz4Var.setOnKeyListener(new dz1(hz4Var, (byte) 2));
                                        hz4Var.requestFocus();
                                        hz4Var.R = new vo3(cp3Var, (byte) 4);
                                        hz4Var.g();
                                    }
                                } else {
                                    int i3 = 44;
                                    if (i == 3) {
                                        if (cp3Var.r == 1) {
                                            cp3Var.w();
                                        }
                                        d dVar2 = cp3Var.f;
                                        nua nuaVar = new nua();
                                        bw1 bw1Var = dVar2.a.E3;
                                        if (bw1Var != null) {
                                            bw1Var.presentFragment(nuaVar);
                                        }
                                    } else if (i == 4) {
                                        cp3Var.w.a();
                                        Context context2 = cp3Var.h;
                                        rtb rtbVar2 = cp3Var.n;
                                        hz4 hz4Var2 = new hz4(context2, this.d, rtbVar2, new uo3(cp3Var, b2));
                                        hz4Var2.c0 = true;
                                        hz4Var2.n = ol.M(316.0f);
                                        hz4Var2.M = ol.M(200.0f);
                                        hz4Var2.b0 = true;
                                        hz4Var2.L = 0;
                                        int v02 = wtb.v0(wtb.G6, rtbVar2);
                                        boolean y = DictationAsr.y();
                                        hz4Var2.a(new k7(cp3Var.h, of6.M0(2131744977, null), null, v02, y), 44, new go3((byte) 1));
                                        String[] L = DictationAsr.L();
                                        int length2 = L.length;
                                        int i4 = 0;
                                        while (i4 < length2) {
                                            String str2 = L[i4];
                                            boolean z2 = (y || !DictationAsr.C(str2)) ? false : z;
                                            lo3 R = DictationAsr.R(str2);
                                            if (R != null) {
                                                strArr = R.d(str2);
                                                b = 0;
                                            } else {
                                                b = 0;
                                                strArr = new String[0];
                                            }
                                            int length3 = strArr.length;
                                            Context context3 = cp3Var.h;
                                            if (length3 < 2) {
                                                hz4Var2.a(new k7(context3, cp3.t(str2), null, v02, z2), i3, new wo3(cp3Var, str2, b));
                                                runnable = runnable2;
                                            } else {
                                                k7 k7Var = new k7(context3, cp3.t(str2), cp3.S(DictationAsr.q0(R, str2)), v02, z2);
                                                hz4Var2.a(k7Var, 54, runnable2);
                                                runnable = runnable2;
                                                k7Var.setOnClickListener(new xo3(cp3Var, R, str2, strArr, v02, z2, hz4Var2));
                                            }
                                            i4++;
                                            runnable2 = runnable;
                                            i3 = 44;
                                            z = true;
                                        }
                                        rp3 rp3Var2 = cp3Var.w;
                                        rp3Var2.H0 = hz4Var2;
                                        rp3Var2.addView(hz4Var2, new FrameLayout.LayoutParams(-1, -1));
                                        rp3Var2.invalidate();
                                        hz4Var2.setFocusableInTouchMode(true);
                                        hz4Var2.setOnKeyListener(new dz1(hz4Var2, (byte) 1));
                                        hz4Var2.requestFocus();
                                        hz4Var2.R = new vo3(cp3Var, (byte) 1);
                                        hz4Var2.g();
                                    } else {
                                        String str3 = cp3Var.J;
                                        if (str3 != null && cp3Var.r == 3) {
                                            cp3Var.J = null;
                                            cp3Var.y(str3);
                                            cp3Var.K = zn3Var;
                                            cp3Var.w.setRevert(false);
                                            cp3Var.w.e(zn3Var.a(), false);
                                        }
                                    }
                                }
                            }
                        }
                    } else if (actionMasked2 == 3) {
                        this.g0 = -1;
                        invalidate();
                        return true;
                    }
                    return true;
                }
                return false;
            }
            this.g0 = d(motionEvent.getX(), motionEvent.getY());
            invalidate();
        }
        return true;
    }

    public final void e(String str, boolean z) {
        if (z && !this.V) {
            this.u0 = SystemClock.uptimeMillis();
        }
        this.V = z;
        String str2 = str == null ? "" : str.toString();
        if (str2.endsWith("…")) {
            str2 = wt2.n(1, 0, str2);
        } else if (str2.endsWith("...")) {
            str2 = wt2.n(3, 0, str2);
        }
        this.s.t(str2, true, true);
        invalidate();
    }

    public final void f() {
        int i = wtb.d6;
        rtb rtbVar = this.b;
        this.i0 = ol.B(wtb.v0(i, rtbVar)) < 0.5f;
        int v0 = wtb.v0(wtb.G6, rtbVar);
        this.j0 = v0;
        this.k0 = v0;
        this.s.u(v0);
        this.x0.u(this.j0);
        int i2 = this.k0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(new PorterDuffColorFilter(i2, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(this.k0, mode));
        this.G.setColor(this.k0);
        this.h.setColorFilter(new PorterDuffColorFilter(this.k0, mode));
        this.n.setColorFilter(new PorterDuffColorFilter(this.k0, mode));
        this.r.setColorFilter(new PorterDuffColorFilter(this.k0, mode));
        this.w.setColor(this.i0 ? -651810255 : -335544321);
        this.x.setColor(this.i0 ? 654311423 : 335544320);
        this.E.setColor(wtb.p1(0.14f, this.j0));
        Paint paint = this.y;
        paint.setColor(16777216);
        paint.setShadowLayer(ol.M(8.0f), 0.0f, ol.M(2.0f), this.i0 ? 1426063360 : 570425344);
        gm0 gm0Var = this.I;
        if (gm0Var != null) {
            gm0Var.updateColors();
        }
        gm0 gm0Var2 = this.J;
        if (gm0Var2 != null) {
            gm0Var2.updateColors();
        }
        gm0 gm0Var3 = this.K;
        if (gm0Var3 != null) {
            gm0Var3.updateColors();
        }
        gm0 gm0Var4 = this.L;
        if (gm0Var4 != null) {
            gm0Var4.updateColors();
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
        if (view == this.H0) {
            this.H0 = null;
            invalidate();
        }
    }

    public void setDetected(String[] strArr) {
        this.F0 = strArr;
        invalidate();
    }

    public void setGearGlass(gm0 gm0Var) {
        this.L = gm0Var;
        if (gm0Var != null) {
            gm0Var.s(ol.M(18.0f));
        }
    }

    public void setIsland(boolean z) {
        if (this.T == z) {
            return;
        }
        this.T = z;
        if (z) {
            this.a0.e(true, 0.0f);
            this.W.e(true, 0.0f);
            this.n0 = true;
            oc ocVar = this.e;
            Objects.requireNonNull(ocVar);
            ol.e3(new nc(ocVar, (byte) 1), 160L);
        }
        invalidate();
    }

    public void setLanguage(CharSequence charSequence) {
        boolean z = false;
        boolean z2 = charSequence != null;
        if (this.y0 && this.C0.c > 0.0f) {
            z = true;
        }
        if (!z) {
            this.E0.a(z2);
            this.z0 = true;
        }
        this.A0 = z2;
        if (!z2) {
            charSequence = this.w0;
        }
        this.x0.t(charSequence, z, true);
        invalidate();
    }

    public void setRevert(boolean z) {
        if (this.U == z) {
            return;
        }
        this.U = z;
        invalidate();
    }

    public void setSettings(boolean z) {
        if (this.y0 == z) {
            return;
        }
        this.y0 = z;
        if (z && this.C0.c <= 0.0f) {
            this.z0 = true;
        }
        invalidate();
    }

    public void setStopMode(boolean z) {
        if (this.r0 == z) {
            return;
        }
        this.r0 = z;
        if (!this.T) {
            this.s0.e(true, z ? 1.0f : 0.0f);
        }
        if (!z) {
            oc ocVar = this.e;
            Objects.requireNonNull(ocVar);
            ol.e3(new nc(ocVar, (byte) 1), 120L);
        }
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.e || drawable == this.s || drawable == this.x0 || super.verifyDrawable(drawable);
    }
}
