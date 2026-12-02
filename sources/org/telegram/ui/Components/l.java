package org.telegram.ui.Components;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class l extends FrameLayout implements ptb {
    public int A0;
    public final int[] B0;
    public final int[] C0;
    public zl0 D0;
    public final oc1 E;
    public boolean E0;
    public final Drawable F;
    public gm0 F0;
    public final Drawable G;
    public gm0 G0;
    public final k H;
    public boolean H0;
    public int I;
    public int I0;
    public final RectF J;
    public final Paint J0;
    public final RectF K;
    public final Paint K0;
    public long L;
    public final Paint L0;
    private final Path M;
    private final Path M0;
    public final float[] N;
    public final Matrix N0;
    public final float[] O;
    public final RectF O0;
    public final tm P;
    public final gm0[] P0;
    public final RectF Q;
    public final xk7 Q0;
    public gm0 R;
    public int R0;
    public final Paint S;
    public int S0;
    public final Paint T;
    public boolean T0;
    public final Paint U;
    public boolean U0;
    public final tm V;
    public boolean V0;
    public final tm W;
    public final /* synthetic */ ChatActivityEnterView W0;
    public e02 a;
    public final tm a0;
    public e02 b;
    public final tm b0;
    public ShapeDrawable c;
    public boolean c0;
    public final Drawable d;
    private final Path d0;
    public final String e;
    private final Path e0;
    public StaticLayout f;
    private final Path f0;
    public final Paint g0;
    public float h;
    public final tm h0;
    public final tm i0;
    public final Paint j0;
    public final Paint k0;
    private final Path l0;
    public final Matrix m0;
    public final TextPaint n;
    public float n0;
    public final Paint o0;
    public final Paint p0;
    public final Paint q0;
    public final Paint r;
    public final RectF r0;
    public final Paint s;
    public gm0 s0;
    public final RectF t0;
    public final Paint u0;
    private final Path v0;
    public final Paint w;
    private final Path w0;
    Path x;
    public final tm x0;
    public final Paint y;
    public final tm y0;
    public final tm z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.W0 = chatActivityEnterView;
        TextPaint textPaint = new TextPaint(1);
        this.n = textPaint;
        this.r = new Paint(1);
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new Paint(1);
        this.J = new RectF();
        this.K = new RectF();
        this.M = new Path();
        this.N = new float[]{r5, r5, 0.0f, 0.0f, 0.0f, 0.0f, r5, r5};
        this.O = new float[]{0.0f, 0.0f, r3, r3, r3, r3, 0.0f, 0.0f};
        j63 j63Var = j63.h;
        this.P = new tm(this, 0L, 350L, j63Var);
        this.Q = new RectF();
        this.S = new Paint(1);
        this.T = new Paint(1);
        this.U = new Paint(1);
        this.V = new tm(this, 0L, 320L, j63Var);
        this.W = new tm(this, 0L, 260L, j63.k);
        this.a0 = new tm(this, 0L, 60L, j63Var);
        this.b0 = new tm(this, 0L, 180L, j63Var);
        this.d0 = new Path();
        this.e0 = new Path();
        this.f0 = new Path();
        this.g0 = new Paint(1);
        this.h0 = new tm(this, 0L, 220L, j63Var);
        this.i0 = new tm(this, 0L, 220L, j63Var);
        this.j0 = new Paint(1);
        this.k0 = new Paint(1);
        this.l0 = new Path();
        this.m0 = new Matrix();
        this.o0 = new Paint();
        this.p0 = new Paint();
        Paint paint2 = new Paint(1);
        this.q0 = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.r0 = new RectF();
        this.t0 = new RectF();
        new TextPaint(1);
        new Paint(1);
        new Paint(1);
        this.u0 = new Paint(1);
        this.v0 = new Path();
        this.w0 = new Path();
        this.x0 = new tm(this, 0L, 380L, j63Var);
        this.y0 = new tm(this, 0L, 300L, j63Var);
        this.z0 = new tm(this, 0L, 180L, j63Var);
        this.A0 = -1;
        this.B0 = new int[2];
        this.C0 = new int[2];
        this.J0 = new Paint(1);
        this.K0 = new Paint(1);
        this.L0 = new Paint(1);
        this.M0 = new Path();
        this.N0 = new Matrix();
        this.O0 = new RectF();
        this.P0 = new gm0[3];
        this.Q0 = new xk7((byte) 15);
        k kVar = new k(this, this);
        this.H = kVar;
        knc.l(this, kVar);
        oc1 oc1Var = new oc1(5);
        this.E = oc1Var;
        oc1Var.setCallback(this);
        oc1Var.p = true;
        oc1Var.f(1, chatActivityEnterView.P, false);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(ol.O(1.7f));
        Drawable drawable = getResources().getDrawable(R.drawable.lock_round_shadow);
        chatActivityEnterView.J4 = drawable;
        vub.x(this, drawable, xtb.Se, chatActivityEnterView.K4, PorterDuff.Mode.MULTIPLY);
        this.c = xtb.b0(ol.M(5.0f), chatActivityEnterView.J0(xtb.hg));
        textPaint.setTextSize(ol.M(14.0f));
        this.d = context.getDrawable(R.drawable.tooltip_arrow);
        this.e = pf6.M0(2131745027, "SlideUpToLock");
        float M = ol.M(3.0f);
        float M2 = ol.M(3.0f);
        this.F = getResources().getDrawable(R.drawable.input_mic).mutate();
        this.G = getResources().getDrawable(R.drawable.input_video).mutate();
        setWillNotDraw(false);
        updateColors();
    }

    public static float g() {
        float currentTimeMillis = (System.currentTimeMillis() % 2000) / 2000.0f;
        return currentTimeMillis < 0.5f ? (currentTimeMillis * 4.0f) - 1.0f : 3.0f - (currentTimeMillis * 4.0f);
    }

    private void setupHintPaint(float f) {
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.g0;
        paint.setStyle(style);
        paint.setStrokeWidth(ol.O(1.6f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        int i = xtb.d6;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        paint.setColor(ol.B(chatActivityEnterView.J0(i)) < 0.5f ? this.s.getColor() : chatActivityEnterView.J0(xtb.eg));
        paint.setAlpha((int) (Color.alpha(r4) * f));
    }

    public final void a() {
        if (this.d0.isEmpty()) {
            float O = ol.O(0.3f);
            float O2 = ol.O(3.9f) + O;
            float f = -ol.O(6.2f);
            float O3 = ol.O(6.2f);
            float O4 = ol.O(4.6f);
            Path path = this.d0;
            path.moveTo(O2 - O4, O3);
            path.lineTo(O2, f);
            path.lineTo(O2 + O4, O3);
            float f2 = O4 * 0.6f;
            path.moveTo(O2 - f2, ol.O(2.1f));
            path.lineTo(O2 + f2, ol.O(2.1f));
            float f3 = -ol.O(0.6f);
            float O5 = O - ol.O(2.6f);
            Path path2 = this.e0;
            path2.moveTo(O - ol.O(9.2f), f3);
            path2.lineTo(O5, f3);
            path2.moveTo(O5 - ol.O(3.2f), f3 - ol.O(4.0f));
            path2.lineTo(O5, f3);
            path2.lineTo(O5 - ol.O(3.2f), ol.O(4.0f) + f3);
            this.f0.moveTo(-ol.O(5.0f), ol.O(4.0f));
            this.f0.lineTo(0.0f, 0.0f);
            this.f0.lineTo(ol.O(5.0f), ol.O(4.0f));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x03bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        Canvas canvas2;
        float f12;
        int i;
        float f13;
        float f14;
        boolean z;
        float f15;
        RectF rectF;
        float f16;
        int i2;
        float f17;
        Canvas canvas3;
        int x1;
        ChatActivityEnterView chatActivityEnterView;
        int i3;
        int i4;
        boolean z2;
        float i5;
        ChatActivityEnterView chatActivityEnterView2 = this.W0;
        float max = Math.max(0.0f, f3) * this.V.d(chatActivityEnterView2.u0() && !chatActivityEnterView2.i5 && chatActivityEnterView2.d5 == 0.0f && chatActivityEnterView2.u3 && !chatActivityEnterView2.j5);
        RectF rectF2 = this.Q;
        if (max <= 0.01f) {
            rectF2.setEmpty();
            return;
        }
        a();
        tm tmVar = this.W;
        tmVar.getClass();
        float max2 = Math.max(tmVar.e(false, 0.0f), this.b0.d(this.c0));
        float max3 = Math.max(this.a0.e(false, chatActivityEnterView2.w1), this.c0 ? 1.0f : 0.0f);
        float M = ol.M(36.0f);
        float f18 = M / 2.0f;
        float S1 = ol.S1(ol.M(64.0f), M, max3);
        float M2 = ol.M(79.0f);
        float M3 = ((ol.M(64.0f) - S1) / 2.0f) * 0.70710677f;
        float round = Math.round(f - M2) - M3;
        float round2 = Math.round(((f2 + ol.M(170.0f)) - M2) + f4) - M3;
        float f19 = S1 / 2.0f;
        float f20 = round2 - f19;
        float f21 = round2 + f19;
        rectF2.set(round - f19, f20, round + f19, f21);
        float max4 = ((Math.max(0.0f, max2) * 0.08f) + (0.04f * max3) + 1.0f) * ((0.4f * max) + 0.6f);
        canvas.save();
        float M4 = f2 + ol.M(170.0f) + f4;
        if (max < 0.999f) {
            f7 = 0.01f;
            f5 = M4;
            f6 = f20;
            f8 = max3;
            f12 = 0.6f;
            f10 = round2;
            f11 = max4;
            canvas2 = canvas;
            f9 = round;
            i = canvas2.saveLayerAlpha(round - S1, round2 - S1, ol.M(30.0f) + f, ol.M(30.0f) + M4, (int) (max * 255.0f));
        } else {
            f5 = M4;
            f6 = f20;
            f7 = 0.01f;
            f8 = max3;
            f9 = round;
            f10 = round2;
            f11 = max4;
            canvas2 = canvas;
            f12 = 0.6f;
            i = -1;
        }
        canvas2.scale(f11, f11, ol.S1(f9, f, f12), ol.S1(f10, f5, f12));
        int J0 = chatActivityEnterView2.J0(xtb.Pe);
        if (max2 > f7) {
            float f22 = S1 * 0.95f;
            RadialGradient radialGradient = new RadialGradient(f9, f10, f22, new int[]{xtb.p1(0.5f, J0), xtb.p1(0.16f, J0), 0}, new float[]{0.3f, 0.62f, 1.0f}, Shader.TileMode.CLAMP);
            Paint paint = this.T;
            paint.setShader(radialGradient);
            paint.setAlpha((int) (Math.min(1.0f, max2) * 255.0f));
            canvas2.drawCircle(f9, f10, f22, paint);
        }
        boolean z3 = ol.B(chatActivityEnterView2.J0(xtb.d6)) < 0.5f;
        RectF rectF3 = ol.P;
        float f23 = f9 - f18;
        float f24 = f9 + f18;
        float f25 = f6;
        rectF3.set(f23, f25, f24, f21);
        if (this.E0) {
            float f26 = f9;
            i2 = i;
            f14 = f26;
            f13 = f10;
            z = z3;
            f15 = f24;
            f16 = f25;
            f17 = f18;
            c(canvas, rectF3, f17, -45.0f, f14, f13, e(2));
            canvas3 = canvas;
            rectF = rectF3;
        } else {
            f13 = f10;
            f14 = f9;
            z = z3;
            f15 = f24;
            rectF = rectF3;
            f16 = f25;
            i2 = i;
            f17 = f18;
            canvas3 = canvas;
        }
        if (this.H0) {
            x1 = this.I0;
        } else {
            zl0 zl0Var = this.D0;
            x1 = zl0Var != null ? zl0Var.x1() : 0;
        }
        if (this.E0 || Color.alpha(x1) <= 0) {
            chatActivityEnterView = chatActivityEnterView2;
            i3 = J0;
            i4 = i2;
        } else {
            this.l0.rewind();
            rectF.set(f23, f16, f15, f21);
            i4 = i2;
            this.l0.addRoundRect(rectF, f17, f17, Path.Direction.CW);
            Matrix matrix = this.m0;
            matrix.setRotate(-45.0f, f14, f13);
            this.l0.transform(matrix);
            Paint paint2 = this.k0;
            paint2.setColor(0);
            chatActivityEnterView = chatActivityEnterView2;
            i3 = J0;
            paint2.setShadowLayer(ol.O(1.0f), 0.0f, ol.O(0.33333334f), x1);
            canvas3.drawPath(this.l0, paint2);
        }
        canvas3.save();
        canvas3.rotate(-45.0f, f14, f13);
        rectF.set(f23, f16, f15, f21);
        if (!this.E0) {
            gm0 gm0Var = this.R;
            if (gm0Var != null) {
                gm0Var.setBounds((int) (rectF.left - ol.O(3.0f)), (int) (rectF.top - ol.O(3.0f)), (int) (ol.O(3.0f) + rectF.right), (int) (ol.O(3.0f) + rectF.bottom));
                this.R.setAlpha(es7.d4);
                this.R.draw(canvas3);
            } else {
                canvas3.drawRoundRect(rectF, f17, f17, this.r);
            }
        }
        float i6 = Utilities.i(max2, 1.0f, 0.0f);
        if (i6 > 0.0f) {
            Paint paint3 = this.S;
            paint3.setColor(i3);
            paint3.setAlpha((int) (Color.alpha(r9) * i6));
            canvas3.drawRoundRect(rectF, f17, f17, paint3);
        }
        Paint.Style style = Paint.Style.STROKE;
        Paint paint4 = this.j0;
        paint4.setStyle(style);
        paint4.setStrokeWidth(ol.O(0.66f));
        paint4.setColor(z ? 654311423 : 436207616);
        paint4.setAlpha((int) ((1.0f - i6) * Color.alpha(paint4.getColor())));
        rectF.inset(ol.O(0.33f), ol.O(0.33f));
        canvas3.drawRoundRect(rectF, f17, f17, paint4);
        canvas3.restore();
        float f27 = f19 - f17;
        Paint paint5 = this.U;
        paint5.setStyle(style);
        paint5.setStrokeWidth(ol.O(1.9f));
        paint5.setStrokeCap(Paint.Cap.ROUND);
        paint5.setStrokeJoin(Paint.Join.ROUND);
        paint5.setColor(lo2.f(i6, this.s.getColor(), -1));
        canvas3.save();
        canvas3.translate(((f27 - ol.O(2.0f)) * (-0.70710677f)) + f14, ((f27 - ol.O(2.0f)) * (-0.70710677f)) + f13);
        canvas3.drawPath(this.d0, paint5);
        tm tmVar2 = this.i0;
        float f28 = f8 * 1.4f;
        float O = ol.O(1.5f) * (1.0f - Utilities.i(f28, 1.0f, 0.0f)) * tmVar2.c;
        float g = (g() + 1.0f) / 2.0f;
        canvas3.translate((3.0f - (g * 2.0f)) * g * g * O, 0.0f);
        paint5.setStrokeWidth(ol.O(1.6f));
        canvas3.drawPath(this.e0, paint5);
        paint5.setStrokeWidth(ol.O(1.9f));
        canvas3.restore();
        if (!this.c0) {
            ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView;
            if (chatActivityEnterView3.u3 && !chatActivityEnterView3.j5) {
                z2 = true;
                i5 = (1.0f - Utilities.i(f28, 1.0f, 0.0f)) * tmVar2.d(z2);
                if (i5 > f7) {
                    setupHintPaint(i5);
                    float g2 = (g() * ol.O(2.5f)) + (-(f27 - ol.O(3.0f)));
                    canvas3.save();
                    float f29 = g2 * (-0.70710677f);
                    canvas3.translate(f14 + f29, f13 + f29);
                    canvas3.rotate(-45.0f);
                    d(canvas3);
                    canvas3.restore();
                }
                if (i4 >= 0) {
                    canvas3.restoreToCount(i4);
                }
                canvas3.restore();
                invalidate();
            }
        }
        z2 = false;
        i5 = (1.0f - Utilities.i(f28, 1.0f, 0.0f)) * tmVar2.d(z2);
        if (i5 > f7) {
        }
        if (i4 >= 0) {
        }
        canvas3.restore();
        invalidate();
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, gm0 gm0Var) {
        byte b;
        int i = xtb.d6;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        boolean z = ol.B(chatActivityEnterView.J0(i)) < 0.5f;
        this.M0.rewind();
        this.M0.addRoundRect(rectF, f, f, Path.Direction.CW);
        if (f2 != 0.0f) {
            Matrix matrix = this.N0;
            matrix.setRotate(f2, f3, f4);
            this.M0.transform(matrix);
        }
        canvas.save();
        int i2 = Build.VERSION.SDK_INT;
        Path path = this.M0;
        if (i2 >= 26) {
            canvas.clipOutPath(path);
        } else {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
        }
        Paint paint = this.L0;
        paint.setColor(-16777216);
        wtc wtcVar = chatActivityEnterView.r1;
        if (wtcVar == null || (!((b = wtcVar.c) == 2 || b == 3) || wtcVar.K)) {
            paint.setShadowLayer(ol.O(8.0f), 0.0f, ol.O(2.0f), xtb.p1((z ? 0.4f : 0.16f) * 1.0f, -16777216));
        } else {
            paint.setShadowLayer(ol.O(1.2f), 0.0f, 0.0f, xtb.p1((z ? 0.36f : 0.12f) * 1.0f, -16777216));
        }
        canvas.drawPath(this.M0, paint);
        canvas.restore();
        canvas.save();
        canvas.clipPath(this.M0);
        if (gm0Var != null) {
            Path path2 = this.M0;
            RectF rectF2 = this.O0;
            path2.computeBounds(rectF2, true);
            gm0Var.setBounds(((int) rectF2.left) - ol.M(3.0f), ((int) rectF2.top) - ol.M(3.0f), ol.M(3.0f) + ((int) rectF2.right), ol.M(3.0f) + ((int) rectF2.bottom));
            gm0Var.setAlpha(es7.d4);
            gm0Var.draw(canvas);
        }
        int i3 = z ? -1943655888 : -989855745;
        Paint paint2 = this.J0;
        paint2.setColor(i3);
        paint2.setAlpha((int) (Color.alpha(paint2.getColor()) * 1.0f));
        canvas.drawPaint(paint2);
        canvas.restore();
        Paint.Style style = Paint.Style.STROKE;
        Paint paint3 = this.K0;
        paint3.setStyle(style);
        paint3.setStrokeWidth(Math.max(1.0f, ol.O(0.5f)));
        paint3.setColor(z ? 620756991 : 385875968);
        paint3.setAlpha((int) (Color.alpha(paint3.getColor()) * 1.0f));
        canvas.drawPath(this.M0, paint3);
    }

    public final void d(Canvas canvas) {
        ChatActivityEnterView chatActivityEnterView = this.W0;
        Paint paint = chatActivityEnterView.s7 ? chatActivityEnterView.q7 : null;
        Path path = this.f0;
        Paint paint2 = this.g0;
        if (paint == null) {
            canvas.drawPath(path, paint2);
            return;
        }
        RectF rectF = this.r0;
        path.computeBounds(rectF, true);
        rectF.inset(-ol.M(3.0f), -ol.M(3.0f));
        Paint paint3 = this.p0;
        paint3.set(paint);
        int saveLayer = canvas.saveLayer(rectF, paint3);
        canvas.drawPath(this.f0, paint2);
        canvas.restoreToCount(saveLayer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent) || this.H.f(motionEvent);
    }

    public final gm0 e(int i) {
        im0 im0Var = this.W0.K1;
        if (im0Var == null) {
            return null;
        }
        gm0[] gm0VarArr = this.P0;
        if (gm0VarArr[i] == null) {
            gm0 c = im0Var.c(this, this.Q0, false);
            gm0VarArr[i] = c;
            c.s(0.0f);
            gm0VarArr[i].X = 0.0f;
        }
        return gm0VarArr[i];
    }

    public final void f() {
        e02 e02Var = this.a;
        if (e02Var != null) {
            e02Var.r0 = new a02(this, e02Var, (byte) 0);
            e02Var.f(true);
            this.a = null;
        }
        e02 e02Var2 = this.b;
        if (e02Var2 != null) {
            e02Var2.r0 = new a02(this, e02Var2, (byte) 1);
            e02Var2.f(true);
            this.b = null;
        }
    }

    public final int h(float f, float f2) {
        RectF rectF = this.t0;
        if (!rectF.isEmpty() && this.x0.c >= 0.8f) {
            RectF rectF2 = ol.P;
            rectF2.set(rectF);
            rectF2.inset(-ol.M(6.0f), -ol.M(6.0f));
            if (rectF2.contains(f, f2)) {
                return 0;
            }
        }
        return -1;
    }

    public final void i() {
        f();
        e02 e02Var = new e02(getContext());
        this.b = e02Var;
        e02Var.o(1.0f, 0.0f);
        this.b.q(true);
        this.b.n(15.0f, 8.0f, 8.0f, 8.0f);
        ChatActivityEnterView chatActivityEnterView = this.W0;
        boolean z = chatActivityEnterView.d1;
        boolean z2 = chatActivityEnterView.P;
        this.b.u(ol.T2(pf6.M0(z ? z2 ? 2131743220 : 2131743221 : z2 ? 2131743148 : 2131743149, null)));
        e02 e02Var2 = this.b;
        e02Var2.h = fk5.a(e02Var2.getText(), this.b.getTextPaint());
        if (chatActivityEnterView.P) {
            e02 e02Var3 = this.b;
            e02Var3.getClass();
            l79 l79Var = new l79(R.raw.fire_on, ol.M(34.0f), ol.M(34.0f));
            l79Var.start();
            e02Var3.m(l79Var);
        } else {
            zg7.e1().edit().putInt("voiceoncehint", zg7.e1().getInt("voiceoncehint", 0) + 1).apply();
        }
        addView(this.b, tye.d(-1, -1.0f, es7.D1, 0.0f, 0.0f, 54.0f, 58.0f));
        e02 e02Var4 = this.b;
        e02Var4.r0 = new a02(this, e02Var4, (byte) 3);
        e02Var4.w();
    }

    /* JADX WARN: Code restructure failed: missing block: B:263:0x0202, code lost:
    
        if (r13.U4 != 0.0f) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x077d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x088a  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x089b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0958  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0980  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x09cd  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0a18  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0aa1  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0ab4  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0bb4  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0bc5  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0bb6  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0b97  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0942  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x06e3  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0671  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x04ae  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float M;
        float M2;
        float e;
        float f3;
        float f4;
        long j;
        int i;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        int i2;
        boolean z;
        boolean z2;
        float i3;
        boolean z3;
        RectF rectF;
        float f14;
        float f15;
        int i4;
        float f16;
        char c;
        float f17;
        l lVar;
        Canvas canvas2;
        e02 e02Var;
        Paint paint;
        Paint paint2;
        float f18;
        float f19;
        Paint paint3;
        float f20;
        float f21;
        int i5;
        float f22;
        float f23;
        RectF rectF2;
        Canvas canvas3;
        Paint paint4;
        float f24;
        int saveLayerAlpha;
        float interpolation;
        float i6;
        float f25;
        RectF rectF3;
        float f26;
        Drawable drawable;
        Paint paint5;
        RectF rectF4;
        float i7;
        boolean z4;
        l lVar2;
        Canvas canvas4;
        float e2;
        RectF rectF5;
        RectF rectF6;
        float f27;
        tx1 tx1Var;
        float f28;
        float f29;
        int i8;
        ob2 G0;
        gm0 gm0Var;
        yl0 yl0Var;
        boolean z5 = this.H0;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        if (!z5 && chatActivityEnterView.K1 != null && (G0 = chatActivityEnterView.G0()) != null && (gm0Var = G0.r) != null && (yl0Var = gm0Var.w) != null) {
            gm0 c2 = chatActivityEnterView.K1.c(this, yl0Var, false);
            this.F0 = c2;
            c2.s(ol.M(18.0f));
            this.F0.r(ol.M(3.0f));
            this.F0.X = 0.0f;
            gm0 c3 = chatActivityEnterView.K1.c(this, yl0Var, false);
            this.G0 = c3;
            c3.s(ol.M(18.0f));
            this.G0.r(ol.M(3.0f));
            this.G0.X = 0.0f;
            gm0 c4 = chatActivityEnterView.K1.c(this, yl0Var, false);
            this.R = c4;
            c4.s(0.0f);
            gm0 gm0Var2 = this.R;
            gm0Var2.X = 0.0f;
            gm0Var2.r(ol.M(3.0f));
            this.I0 = yl0Var.x1();
            this.H0 = true;
        }
        float f30 = chatActivityEnterView.V4;
        float f31 = f30 <= 0.5f ? f30 / 0.5f : f30 <= 0.75f ? 1.0f - (((f30 - 0.5f) / 0.25f) * 0.1f) : (((f30 - 0.75f) / 0.25f) * 0.1f) + 0.9f;
        long currentTimeMillis = System.currentTimeMillis() - this.L;
        this.L = System.currentTimeMillis();
        float f32 = chatActivityEnterView.Z4;
        if (f32 != 10000.0f) {
            float max = Math.max(0.0f, chatActivityEnterView.Y4 - f32);
            float M3 = ol.M(5.0f);
            if (max <= M3) {
                f = 0.75f;
                f2 = 0.0f;
            } else {
                f = 0.75f;
                f2 = Math.round(((max - M3) * ol.M(57.0f)) / (ol.M(57.0f) - M3));
            }
            if (f2 > ol.M(57.0f)) {
                f2 = ol.M(57.0f);
            }
        } else {
            f = 0.75f;
            f2 = 0.0f;
        }
        int measuredWidth = getMeasuredWidth() - ol.N(26.0f);
        float M4 = 1.0f - (f2 / ol.M(57.0f));
        float measuredHeight = getMeasuredHeight() - ol.M(194.0f);
        if (chatActivityEnterView.j5) {
            M = ol.M(36.0f);
            M2 = cq1.e(14.0f, M4, (((1.0f - f31) * ol.O(30.0f)) + (ol.M(60.0f) + measuredHeight)) - f2);
            e = ol.O(2.0f) + (((M / 2.0f) + M2) - ol.O(8.0f));
            float f33 = M4 > 0.4f ? 1.0f : M4 / 0.4f;
            float f34 = chatActivityEnterView.b5;
            f3 = ny6.B(1.0f, f33, f34 * 15.0f, (1.0f - M4) * 9.0f * (1.0f - f34));
            f4 = M4;
        } else {
            M = ol.M(36.0f) + ((int) (ol.M(28.0f) * M4));
            M2 = (((ol.M(60.0f) - (ol.M(14.0f) * M4)) + measuredHeight) + ((int) ((1.0f - f31) * ol.M(30.0f)))) - ((int) f2);
            e = cq1.e(2.0f, M4, ol.O(2.0f) + (((M / 2.0f) + M2) - ol.O(8.0f))) - (ol.O(10.0f) * M4);
            f3 = (1.0f - M4) * 9.0f;
            chatActivityEnterView.b5 = 0.0f;
            f4 = 0.0f;
        }
        float f35 = e;
        float f36 = M2;
        float f37 = f3;
        boolean z6 = chatActivityEnterView.S4;
        RectF rectF7 = this.J;
        if (z6) {
            j = currentTimeMillis;
            i = 2;
            if (System.currentTimeMillis() - chatActivityEnterView.T4 > 200) {
                f5 = 0.0f;
                if (M4 < 0.8f || chatActivityEnterView.j5 || chatActivityEnterView.a5 != f5 || chatActivityEnterView.d5 != f5) {
                    chatActivityEnterView.S4 = false;
                }
                boolean z7 = chatActivityEnterView.S4;
                float f38 = chatActivityEnterView.U4;
                if (z7) {
                    i8 = i;
                    if (f38 != 1.0f) {
                        float f39 = (j / 150.0f) + f38;
                        chatActivityEnterView.U4 = f39;
                        if (f39 >= 1.0f) {
                            chatActivityEnterView.U4 = 1.0f;
                            boolean z8 = mka.a;
                            SharedPreferences.Editor edit = zg7.e1().edit();
                            int i9 = mka.M + 1;
                            mka.M = i9;
                            edit.putInt("lockRecordAudioVideoHint", i9);
                            edit.apply();
                        }
                    }
                } else {
                    i8 = i;
                    float f40 = f38 - (j / 150.0f);
                    chatActivityEnterView.U4 = f40;
                    if (f40 < 0.0f) {
                        chatActivityEnterView.U4 = 0.0f;
                    }
                }
                int i10 = (int) (chatActivityEnterView.U4 * 255.0f);
                this.c.setAlpha(i10);
                Drawable drawable2 = this.d;
                drawable2.setAlpha(i10);
                this.n.setAlpha(i10);
                if (this.f != null) {
                    canvas.save();
                    f8 = 1.0f;
                    rectF7.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    canvas.translate((getMeasuredWidth() - this.h) - ol.M(44.0f), ol.O(16.0f) + measuredHeight);
                    f6 = measuredHeight;
                    f7 = M;
                    this.c.setBounds(-ol.M(8.0f), -ol.M(2.0f), (int) (this.h + ol.M(36.0f)), (int) (ol.O(4.0f) + this.f.getHeight()));
                    this.c.draw(canvas);
                    this.f.draw(canvas);
                    canvas.restore();
                    canvas.save();
                    canvas.translate(getMeasuredWidth() - ol.M(26.0f), ((this.f.getHeight() / 2.0f) + (ol.O(17.0f) + f6)) - (ol.O(3.0f) * chatActivityEnterView.c5));
                    this.x.reset();
                    this.x.setLastPoint(-ol.O(5.0f), ol.O(4.0f));
                    this.x.lineTo(0.0f, 0.0f);
                    this.x.lineTo(ol.O(5.0f), ol.O(4.0f));
                    Paint paint6 = this.y;
                    paint6.setColor(-1);
                    paint6.setAlpha(i10);
                    paint6.setStyle(Paint.Style.STROKE);
                    paint6.setStrokeCap(Paint.Cap.ROUND);
                    paint6.setStrokeJoin(Paint.Join.ROUND);
                    paint6.setStrokeWidth(ol.O(1.5f));
                    canvas.drawPath(this.x, paint6);
                    canvas.restore();
                    canvas.save();
                    drawable2.setBounds(measuredWidth - (drawable2.getIntrinsicWidth() / 2), (int) (ol.O(20.0f) + this.f.getHeight() + f6), cq1.w(i8, measuredWidth, drawable2), drawable2.getIntrinsicHeight() + ((int) (ol.O(20.0f) + this.f.getHeight() + f6)));
                    drawable2.draw(canvas);
                    canvas.restore();
                    float d = this.P.d(!chatActivityEnterView.d1 && chatActivityEnterView.X1 >= 59000);
                    f9 = chatActivityEnterView.d5;
                    if (f9 != 0.0f || chatActivityEnterView.i1 == null) {
                        f10 = chatActivityEnterView.a5;
                        if (f10 == 0.0f) {
                            float f41 = f10 > 0.6f ? f8 : f10 / 0.6f;
                            if (!chatActivityEnterView.h0) {
                                f10 = cq1.f(f10, 0.6f, 0.4f, 0.0f);
                            }
                            j63 j63Var = j63.j;
                            float interpolation2 = j63Var.getInterpolation(f41);
                            f11 = j63Var.getInterpolation(f10);
                            f12 = interpolation2;
                        } else {
                            f11 = 0.0f;
                            f12 = 0.0f;
                        }
                    } else {
                        float f42 = f9 > 0.38f ? f8 : f9 / 0.38f;
                        if (f9 > 0.63f) {
                            f29 = f8;
                            f28 = 0.0f;
                        } else {
                            f28 = 0.0f;
                            f29 = cq1.f(f9, 0.38f, 0.25f, 0.0f);
                        }
                        j63 j63Var2 = j63.j;
                        float interpolation3 = j63Var2.getInterpolation(f42);
                        j63Var2.getInterpolation(f29);
                        f11 = f28;
                        f12 = interpolation3;
                    }
                    if (chatActivityEnterView.l1) {
                        post(new hx1(chatActivityEnterView, (byte) 27));
                    }
                    canvas.save();
                    float measuredWidth2 = getMeasuredWidth();
                    int measuredHeight2 = getMeasuredHeight() - chatActivityEnterView.o2.getMeasuredHeight();
                    if (chatActivityEnterView.J1 || !chatActivityEnterView.a6 || (tx1Var = chatActivityEnterView.f1) == null || tx1Var.getVisibility() != 0) {
                        f13 = f11;
                        i2 = 0;
                    } else {
                        f13 = f11;
                        i2 = z00.d(44.0f, chatActivityEnterView.n2.getMeasuredHeight(), 0);
                    }
                    canvas.clipRect(0.0f, 0.0f, measuredWidth2, (measuredHeight2 + i2) - chatActivityEnterView.R7);
                    float f43 = f8 - chatActivityEnterView.W4;
                    float f44 = f43 == 0.0f ? f43 : f13 != 0.0f ? f13 : 0.0f;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    float min = chatActivityEnterView.h5 != 0 ? Math.min(48.0f, uptimeMillis - r14) : 16.0f;
                    chatActivityEnterView.h5 = uptimeMillis;
                    if (!chatActivityEnterView.i5) {
                        float f45 = chatActivityEnterView.X4;
                        if (f45 >= 0.65f) {
                            if (f45 > f) {
                                chatActivityEnterView.g5 = true;
                            }
                            z = false;
                            z2 = chatActivityEnterView.g5;
                            if (!z2) {
                                chatActivityEnterView.S4 = z;
                            }
                            i3 = Utilities.i(ny6.d(z2 ? f8 : -1.0f, min, 240.0f, chatActivityEnterView.f5), f8, 0.0f);
                            chatActivityEnterView.f5 = i3;
                            chatActivityEnterView.e5 = utb.B(i3, 2.0f, 3.0f, i3 * i3);
                            if (i3 > 0.0f && i3 < f8) {
                                invalidate();
                            }
                            float O = ol.O(72.0f);
                            float A = jg4.A(1.0f, f44, ol.O(24.0f) * f12, O * f44);
                            float f46 = chatActivityEnterView.e5;
                            float A2 = jg4.A(1.0f, f46, O, A);
                            float f47 = A2 > O ? O : A2;
                            float f48 = 1.0f - d;
                            float f49 = 1.0f - f13;
                            float f50 = chatActivityEnterView.W4 * f48 * f49 * f46;
                            float f51 = measuredWidth;
                            float f52 = f35 + f47;
                            canvas.scale(f50, f50, f51, f52);
                            float f53 = f36 + f47;
                            float f54 = f53 + f7;
                            rectF7.set(f51 - ol.O(18.0f), f53, ol.O(18.0f) + f51, f54);
                            z3 = this.E0;
                            Paint paint7 = this.r;
                            if (z3) {
                                i4 = measuredWidth;
                                f14 = f51;
                                f15 = f54;
                                f16 = 0.4f;
                                c = 2;
                                f17 = 2.0f;
                                c(canvas, rectF7, ol.O(18.0f), 0.0f, 0.0f, 0.0f, e(0));
                                lVar = this;
                                canvas2 = canvas;
                                rectF = rectF7;
                            } else {
                                rectF = rectF7;
                                f14 = f51;
                                f15 = f54;
                                i4 = measuredWidth;
                                f16 = 0.4f;
                                c = 2;
                                f17 = 2.0f;
                                lVar = this;
                                canvas2 = canvas;
                                gm0 gm0Var3 = lVar.F0;
                                if (gm0Var3 != null) {
                                    gm0Var3.setBounds((int) (rectF.left - ol.O(3.0f)), (int) (rectF.top - ol.O(3.0f)), (int) (ol.O(3.0f) + rectF.right), (int) (ol.O(3.0f) + rectF.bottom));
                                    lVar.F0.draw(canvas2);
                                } else {
                                    chatActivityEnterView.J4.setBounds((int) (rectF.left - ol.O(3.0f)), (int) (rectF.top - ol.O(3.0f)), (int) (ol.O(3.0f) + rectF.right), (int) (ol.O(3.0f) + rectF.bottom));
                                    chatActivityEnterView.J4.draw(canvas2);
                                    canvas2.drawRoundRect(rectF, ol.O(18.0f), ol.O(18.0f), paint7);
                                }
                            }
                            chatActivityEnterView.G4.set(rectF);
                            RectF rectF8 = chatActivityEnterView.G4;
                            float centerX = rectF8.centerX();
                            float centerY = rectF8.centerY();
                            rectF8.left = ol.S1(centerX, rectF8.left, f50);
                            rectF8.right = ol.S1(centerX, rectF8.right, f50);
                            rectF8.top = ol.S1(centerY, rectF8.top, f50);
                            rectF8.bottom = ol.S1(centerY, rectF8.bottom, f50);
                            e02Var = lVar.a;
                            if (e02Var != null) {
                                e02Var.p(0.0f, rectF.centerY());
                                lVar.a.invalidate();
                            }
                            float f55 = 1.0f - f4;
                            float f56 = f17;
                            rectF.set((f14 - ol.O(6.0f)) - (ol.O(f17) * f55), f52 - (ol.O(f17) * f55), cq1.e(f56, f55, ol.M(6.0f) + i4), cq1.e(f56, f55, f52 + ol.M(12.0f)));
                            float f57 = rectF.bottom;
                            float centerX2 = rectF.centerX();
                            float centerY2 = rectF.centerY();
                            canvas2.save();
                            float i11 = Utilities.i(Math.max(chatActivityEnterView.d5, chatActivityEnterView.V6) * f56, 1.0f, 0.0f);
                            Paint paint8 = lVar.s;
                            int alpha = paint8.getAlpha();
                            paint = chatActivityEnterView.s7 ? chatActivityEnterView.q7 : null;
                            if (paint != null) {
                                Paint paint9 = lVar.o0;
                                paint9.set(paint);
                                paint9.setAlpha((int) ((alpha / 255.0f) * paint.getAlpha() * (1.0f - i11)));
                                paint2 = paint;
                                f18 = f57;
                                paint3 = paint8;
                                f19 = 2.0f;
                                saveLayerAlpha = canvas.saveLayer(centerX2 - ol.M(24.0f), centerY2 - ol.M(24.0f), centerX2 + ol.M(24.0f), ol.M(24.0f) + centerY2, paint9);
                                f20 = f12;
                                f21 = centerY2;
                                canvas3 = canvas;
                                i5 = alpha;
                                f22 = f36;
                                f23 = centerX2;
                                rectF2 = rectF;
                                paint4 = paint7;
                                f24 = 1.0f;
                            } else {
                                paint2 = paint;
                                f18 = f57;
                                f19 = 2.0f;
                                paint3 = paint8;
                                f20 = f12;
                                f21 = centerY2;
                                i5 = alpha;
                                f22 = f36;
                                f23 = centerX2;
                                rectF2 = rectF;
                                canvas3 = canvas;
                                paint4 = paint7;
                                f24 = 1.0f;
                                saveLayerAlpha = canvas3.saveLayerAlpha(centerX2 - ol.M(24.0f), centerY2 - ol.M(24.0f), centerX2 + ol.M(24.0f), centerY2 + ol.M(24.0f), (int) ((1.0f - i11) * alpha), 31);
                            }
                            int i12 = saveLayerAlpha;
                            Paint paint10 = lVar.w;
                            paint10.setAlpha(es7.d4);
                            paint3.setAlpha(es7.d4);
                            float f58 = f24 - M4;
                            canvas3.translate(0.0f, ol.O(f19) * f58);
                            canvas3.rotate(f37, f23, f21);
                            interpolation = j63.j.getInterpolation(Utilities.i(f4, f24, 0.0f));
                            i6 = Utilities.i(interpolation / f16, f24, 0.0f);
                            float interpolation4 = j63.g.getInterpolation(Utilities.i((interpolation - 0.3f) / 0.7f, f24, 0.0f));
                            float i13 = f24 - Utilities.i((interpolation - 0.15f) / 0.7f, f24, 0.0f);
                            if (interpolation < f24 || i13 <= 0.0f) {
                                f25 = M4;
                                rectF3 = rectF2;
                                f26 = 0.0f;
                            } else {
                                RectF rectF9 = ol.P;
                                rectF9.set(0.0f, 0.0f, ol.O(8.0f), ol.O(8.0f));
                                canvas3.save();
                                float e3 = cq1.e(f19, f58, f47 + f18);
                                float measuredWidth3 = lVar.getMeasuredWidth();
                                RectF rectF10 = rectF2;
                                if (f4 > 0.0f) {
                                    e3 = Math.min(e3, ol.O(0.5f) + rectF10.top);
                                }
                                canvas3.clipRect(0.0f, 0.0f, measuredWidth3, e3);
                                float O2 = ol.O(1.75f) * lVar.n0;
                                float g = (g() + 1.0f) / f19;
                                float f59 = (3.0f - (g * f19)) * g * g * O2;
                                canvas3.translate(f14 - ol.O(4.0f), ((ol.O(f19) * chatActivityEnterView.b5) + cq1.e(11.0f, interpolation, (rectF10.top - ol.M(6.0f)) - ol.S1(ol.O(f19), ol.O(1.5f), M4))) - f59);
                                if (f37 > 0.0f) {
                                    canvas3.rotate(f37, ol.M(8.0f), ol.M(8.0f));
                                }
                                paint10.setAlpha((int) (i13 * 255.0f));
                                rectF3 = rectF10;
                                f25 = M4;
                                canvas3.drawLine(ol.O(8.0f), ol.O(4.0f), ol.O(8.0f), ((1.0f - interpolation) * ol.O(4.0f)) + ol.O(6.0f) + f59, paint10);
                                canvas.drawArc(rectF9, 0.0f, -180.0f, false, paint10);
                                canvas3 = canvas;
                                canvas3.drawLine(0.0f, ol.O(4.0f), 0.0f, z00.x(ol.O(4.0f), chatActivityEnterView.b5, f58, ol.O(4.0f)), paint10);
                                paint10.setAlpha(es7.d4);
                                canvas3.restore();
                                f26 = 0.0f;
                            }
                            Drawable drawable3 = lVar.F;
                            drawable = i11 > f26 ? chatActivityEnterView.d1 ? lVar.G : drawable3 : null;
                            if (f4 > f26) {
                                if (lVar.G0 == null) {
                                    f27 = 3.0f;
                                    paint5 = paint4;
                                    rectF4 = rectF3;
                                    canvas3.drawRoundRect(rectF4, ol.O(3.0f), ol.O(3.0f), paint5);
                                } else {
                                    paint5 = paint4;
                                    rectF4 = rectF3;
                                    f27 = 3.0f;
                                }
                                float O3 = ol.O(1.66f) * interpolation4;
                                float S1 = ol.S1(ol.O(f27), ol.O(1.5f), interpolation);
                                float O4 = ol.O(1.5f) * interpolation4;
                                lVar.M.rewind();
                                RectF rectF11 = ol.P;
                                rectF11.set(rectF4);
                                rectF11.right = rectF4.centerX() - O3;
                                float[] fArr = lVar.N;
                                fArr[7] = S1;
                                fArr[6] = S1;
                                fArr[1] = S1;
                                fArr[0] = S1;
                                fArr[5] = O4;
                                fArr[4] = O4;
                                fArr[3] = O4;
                                fArr[c] = O4;
                                Path path = lVar.M;
                                Path.Direction direction = Path.Direction.CW;
                                path.addRoundRect(rectF11, fArr, direction);
                                rectF11.set(rectF4);
                                rectF11.left = rectF4.centerX() + O3;
                                float[] fArr2 = lVar.O;
                                fArr2[5] = S1;
                                fArr2[4] = S1;
                                fArr2[3] = S1;
                                fArr2[c] = S1;
                                fArr2[7] = O4;
                                fArr2[6] = O4;
                                fArr2[1] = O4;
                                fArr2[0] = O4;
                                lVar.M.addRoundRect(rectF11, fArr2, direction);
                                canvas3.drawPath(lVar.M, paint3);
                            } else {
                                paint5 = paint4;
                                rectF4 = rectF3;
                                canvas3.drawRoundRect(rectF4, ol.O(3.0f), ol.O(3.0f), paint3);
                            }
                            if (i6 < 1.0f) {
                                canvas3.drawCircle(rectF4.centerX(), rectF4.centerY(), (1.0f - i6) * ol.O(f19), paint2 != null ? lVar.q0 : paint5);
                            }
                            int i14 = i5;
                            paint3.setAlpha(i14);
                            paint10.setAlpha(i14);
                            canvas3.restoreToCount(i12);
                            if (drawable != null) {
                                Rect rect = ol.Q;
                                rect.set((int) (rectF4.centerX() - ((drawable.getIntrinsicWidth() / 2) * 0.9285f)), (int) (rectF4.centerY() - ((drawable.getIntrinsicHeight() / 2) * 0.9285f)), (int) (((drawable.getIntrinsicWidth() / 2) * 0.9285f) + rectF4.centerX()), (int) (((drawable.getIntrinsicHeight() / 2) * 0.9285f) + rectF4.centerY()));
                                drawable.setBounds(rect);
                                drawable.setAlpha((int) (i11 * 255.0f));
                                drawable.draw(canvas3);
                            }
                            i7 = Utilities.i((f25 - 0.55f) / 0.45f, 1.0f, 0.0f) * lVar.h0.d(((chatActivityEnterView.E3 == null && chatActivityEnterView.F0 != null && chatActivityEnterView.z0) || (chatActivityEnterView.T2 && chatActivityEnterView.d1)) && !chatActivityEnterView.j5 && !chatActivityEnterView.x1 && !chatActivityEnterView.i5 && chatActivityEnterView.d5 == 0.0f && chatActivityEnterView.u3);
                            lVar.n0 = i7;
                            if (i7 > 0.01f) {
                                lVar.a();
                                lVar.setupHintPaint(i7);
                                canvas3.save();
                                canvas3.translate(Math.round(f14), (f15 - ol.M(17.0f)) - (g() * ol.O(2.5f)));
                                d(canvas);
                                canvas3.restore();
                                lVar.invalidate();
                            }
                            canvas3.restore();
                            canvas3.restore();
                            Canvas canvas5 = canvas3;
                            l lVar3 = lVar;
                            float f60 = f47;
                            lVar3.b(f14, f6, f48 * chatActivityEnterView.W4 * f49 * chatActivityEnterView.e5, f60, canvas5);
                            float M5 = (ol.M(38.0f) * d) + ol.S1(f22, lVar3.getMeasuredHeight() - ol.M(118.0f), Math.max(chatActivityEnterView.a5, Math.min(f20, chatActivityEnterView.e5))) + f60;
                            rectF4.set(f14 - ol.O(18.0f), M5, ol.O(18.0f) + f14, M5 + f7);
                            zz1 zz1Var = chatActivityEnterView.O3;
                            z4 = zz1Var == null && zz1Var.S0() && !chatActivityEnterView.k0();
                            chatActivityEnterView.Q = z4;
                            if (z4) {
                                float O5 = ol.O(12.0f);
                                rectF4.set(rectF4.left, (rectF4.top - ol.O(36.0f)) - O5, rectF4.right, rectF4.top - O5);
                                e02 e02Var2 = lVar3.b;
                                if (e02Var2 != null) {
                                    e02Var2.p(0.0f, rectF4.centerY());
                                    lVar3.b.invalidate();
                                }
                                lVar3.K.set(rectF4);
                                canvas5.save();
                                float f61 = (1.0f - chatActivityEnterView.a5) * chatActivityEnterView.W4 * chatActivityEnterView.e5 * chatActivityEnterView.b5;
                                canvas5.scale(f61, f61, rectF4.centerX(), rectF4.centerY());
                                if (lVar3.E0) {
                                    rectF6 = rectF4;
                                    lVar3.c(canvas5, rectF6, ol.O(18.0f), 0.0f, 0.0f, 0.0f, lVar3.e(1));
                                    lVar2 = lVar3;
                                    canvas4 = canvas5;
                                } else {
                                    lVar2 = lVar3;
                                    canvas4 = canvas5;
                                    rectF6 = rectF4;
                                    gm0 gm0Var4 = lVar2.G0;
                                    if (gm0Var4 != null) {
                                        gm0Var4.setBounds((int) (rectF6.left - ol.O(3.0f)), (int) (rectF6.top - ol.O(3.0f)), (int) (ol.O(3.0f) + rectF6.right), (int) (ol.O(3.0f) + rectF6.bottom));
                                        lVar2.G0.draw(canvas4);
                                    } else {
                                        chatActivityEnterView.J4.setBounds((int) (rectF6.left - ol.O(3.0f)), (int) (rectF6.top - ol.O(3.0f)), (int) (ol.O(3.0f) + rectF6.right), (int) (ol.O(3.0f) + rectF6.bottom));
                                        chatActivityEnterView.J4.draw(canvas4);
                                        canvas4.drawRoundRect(rectF6, ol.O(18.0f), ol.O(18.0f), paint5);
                                    }
                                }
                                lVar2.E.setBounds((int) rectF6.left, (int) rectF6.top, (int) rectF6.right, (int) rectF6.bottom);
                                lVar2.E.draw(canvas4);
                                canvas4.restore();
                            } else {
                                lVar2 = lVar3;
                                canvas4 = canvas5;
                            }
                            tm tmVar = lVar2.x0;
                            tmVar.getClass();
                            e2 = tmVar.e(false, 0.0f);
                            ChatActivityEnterView chatActivityEnterView2 = lVar2.W0;
                            RectF rectF12 = chatActivityEnterView2.G4;
                            float d2 = lVar2.y0.d(chatActivityEnterView2.T1);
                            float d3 = lVar2.z0.d(lVar2.A0 >= 0);
                            rectF5 = lVar2.t0;
                            if (e2 > 0.0f || rectF12.isEmpty()) {
                                rectF5.setEmpty();
                            } else {
                                float width = rectF12.width();
                                float measuredWidth4 = lVar2.getMeasuredWidth() - rectF12.right;
                                rectF5.set(measuredWidth4, rectF12.top, width + measuredWidth4, rectF12.bottom);
                                float S12 = (1.0f - (d3 * 0.06f)) * ol.S1(0.6f, 1.0f, e2);
                                canvas4.save();
                                canvas4.scale(S12, S12, rectF5.centerX(), rectF5.centerY());
                                float f62 = e2 * 255.0f;
                                int i15 = (int) f62;
                                gm0 gm0Var5 = lVar2.s0;
                                if (gm0Var5 != null) {
                                    gm0Var5.setBounds((int) (rectF5.left - ol.O(3.0f)), (int) (rectF5.top - ol.O(3.0f)), (int) (ol.O(3.0f) + rectF5.right), (int) (ol.O(3.0f) + rectF5.bottom));
                                    lVar2.s0.setAlpha(i15);
                                    lVar2.s0.draw(canvas4);
                                } else {
                                    int alpha2 = paint5.getAlpha();
                                    paint5.setAlpha((int) (alpha2 * e2));
                                    canvas4.drawRoundRect(rectF5, rectF5.width() / f19, rectF5.width() / f19, paint5);
                                    paint5.setAlpha(alpha2);
                                }
                                float centerX3 = rectF5.centerX();
                                float centerY3 = rectF5.centerY();
                                if (d2 < 1.0f) {
                                    Paint.Style style = Paint.Style.STROKE;
                                    Paint paint11 = lVar2.u0;
                                    paint11.setStyle(style);
                                    paint11.setStrokeWidth(ol.O(1.66f));
                                    paint11.setStrokeCap(Paint.Cap.ROUND);
                                    paint11.setStrokeJoin(Paint.Join.ROUND);
                                    paint11.setColor(paint3.getColor());
                                    paint11.setAlpha((int) ((1.0f - d2) * Color.alpha(paint3.getColor()) * e2));
                                    canvas4.save();
                                    float S13 = ol.S1(1.0f, 0.6f, d2);
                                    canvas4.scale(S13, S13, centerX3, centerY3);
                                    float O6 = ol.O(3.6f) + centerX3;
                                    float O7 = centerY3 - ol.O(5.85f);
                                    float O8 = ol.O(5.85f) + centerY3;
                                    float O9 = ol.O(4.3f);
                                    canvas4.drawLine(O6 - O9, O8, O6, O7, paint11);
                                    canvas.drawLine(O6, O7, O6 + O9, O8, paint11);
                                    float f63 = O9 * 0.6f;
                                    canvas.drawLine(O6 - f63, ol.O(1.9f) + centerY3, O6 + f63, ol.O(1.9f) + centerY3, paint11);
                                    float O10 = centerY3 - ol.O(0.6f);
                                    float O11 = centerX3 - ol.O(2.6f);
                                    canvas.drawLine(centerX3 - ol.O(9.4f), O10, O11, O10, paint11);
                                    canvas.drawLine(O11 - ol.O(2.6f), O10 - ol.O(2.6f), O11, O10, paint11);
                                    canvas4 = canvas;
                                    canvas4.drawLine(O11 - ol.O(2.6f), ol.O(2.6f) + O10, O11, O10, paint11);
                                    canvas4.restore();
                                }
                                if (d2 > 0.0f) {
                                    float S14 = ol.S1(0.6f, 1.0f, d2) * 0.9285f;
                                    int intrinsicWidth = (int) ((drawable3.getIntrinsicWidth() / f19) * S14);
                                    int intrinsicHeight = (int) ((drawable3.getIntrinsicHeight() / f19) * S14);
                                    int i16 = (int) centerX3;
                                    int i17 = (int) centerY3;
                                    drawable3.setBounds(i16 - intrinsicWidth, i17 - intrinsicHeight, i16 + intrinsicWidth, i17 + intrinsicHeight);
                                    drawable3.setAlpha((int) (f62 * d2));
                                    drawable3.draw(canvas4);
                                    drawable3.setAlpha(es7.d4);
                                }
                                canvas4.restore();
                            }
                            lVar2.getLocationInWindow(lVar2.C0);
                            chatActivityEnterView2.getLocationInWindow(lVar2.B0);
                            chatActivityEnterView2.z0(lVar2, canvas4, r1[0], r1[1], -100000.0f, r2[1]);
                            return;
                        }
                    }
                    z = false;
                    chatActivityEnterView.g5 = false;
                    z2 = chatActivityEnterView.g5;
                    if (!z2) {
                    }
                    i3 = Utilities.i(ny6.d(z2 ? f8 : -1.0f, min, 240.0f, chatActivityEnterView.f5), f8, 0.0f);
                    chatActivityEnterView.f5 = i3;
                    chatActivityEnterView.e5 = utb.B(i3, 2.0f, 3.0f, i3 * i3);
                    if (i3 > 0.0f) {
                        invalidate();
                    }
                    float O12 = ol.O(72.0f);
                    float A3 = jg4.A(1.0f, f44, ol.O(24.0f) * f12, O12 * f44);
                    float f462 = chatActivityEnterView.e5;
                    float A22 = jg4.A(1.0f, f462, O12, A3);
                    if (A22 > O12) {
                    }
                    float f482 = 1.0f - d;
                    float f492 = 1.0f - f13;
                    float f502 = chatActivityEnterView.W4 * f482 * f492 * f462;
                    float f512 = measuredWidth;
                    float f522 = f35 + f47;
                    canvas.scale(f502, f502, f512, f522);
                    float f532 = f36 + f47;
                    float f542 = f532 + f7;
                    rectF7.set(f512 - ol.O(18.0f), f532, ol.O(18.0f) + f512, f542);
                    z3 = this.E0;
                    Paint paint72 = this.r;
                    if (z3) {
                    }
                    chatActivityEnterView.G4.set(rectF);
                    RectF rectF82 = chatActivityEnterView.G4;
                    float centerX4 = rectF82.centerX();
                    float centerY4 = rectF82.centerY();
                    rectF82.left = ol.S1(centerX4, rectF82.left, f502);
                    rectF82.right = ol.S1(centerX4, rectF82.right, f502);
                    rectF82.top = ol.S1(centerY4, rectF82.top, f502);
                    rectF82.bottom = ol.S1(centerY4, rectF82.bottom, f502);
                    e02Var = lVar.a;
                    if (e02Var != null) {
                    }
                    float f552 = 1.0f - f4;
                    float f562 = f17;
                    rectF.set((f14 - ol.O(6.0f)) - (ol.O(f17) * f552), f522 - (ol.O(f17) * f552), cq1.e(f562, f552, ol.M(6.0f) + i4), cq1.e(f562, f552, f522 + ol.M(12.0f)));
                    float f572 = rectF.bottom;
                    float centerX22 = rectF.centerX();
                    float centerY22 = rectF.centerY();
                    canvas2.save();
                    float i112 = Utilities.i(Math.max(chatActivityEnterView.d5, chatActivityEnterView.V6) * f562, 1.0f, 0.0f);
                    Paint paint82 = lVar.s;
                    int alpha3 = paint82.getAlpha();
                    if (chatActivityEnterView.s7) {
                    }
                    if (paint != null) {
                    }
                    int i122 = saveLayerAlpha;
                    Paint paint102 = lVar.w;
                    paint102.setAlpha(es7.d4);
                    paint3.setAlpha(es7.d4);
                    float f582 = f24 - M4;
                    canvas3.translate(0.0f, ol.O(f19) * f582);
                    canvas3.rotate(f37, f23, f21);
                    interpolation = j63.j.getInterpolation(Utilities.i(f4, f24, 0.0f));
                    i6 = Utilities.i(interpolation / f16, f24, 0.0f);
                    float interpolation42 = j63.g.getInterpolation(Utilities.i((interpolation - 0.3f) / 0.7f, f24, 0.0f));
                    float i132 = f24 - Utilities.i((interpolation - 0.15f) / 0.7f, f24, 0.0f);
                    if (interpolation < f24) {
                    }
                    f25 = M4;
                    rectF3 = rectF2;
                    f26 = 0.0f;
                    Drawable drawable32 = lVar.F;
                    drawable = i112 > f26 ? chatActivityEnterView.d1 ? lVar.G : drawable32 : null;
                    if (f4 > f26) {
                    }
                    if (i6 < 1.0f) {
                    }
                    int i142 = i5;
                    paint3.setAlpha(i142);
                    paint102.setAlpha(i142);
                    canvas3.restoreToCount(i122);
                    if (drawable != null) {
                    }
                    i7 = Utilities.i((f25 - 0.55f) / 0.45f, 1.0f, 0.0f) * lVar.h0.d(((chatActivityEnterView.E3 == null && chatActivityEnterView.F0 != null && chatActivityEnterView.z0) || (chatActivityEnterView.T2 && chatActivityEnterView.d1)) && !chatActivityEnterView.j5 && !chatActivityEnterView.x1 && !chatActivityEnterView.i5 && chatActivityEnterView.d5 == 0.0f && chatActivityEnterView.u3);
                    lVar.n0 = i7;
                    if (i7 > 0.01f) {
                    }
                    canvas3.restore();
                    canvas3.restore();
                    Canvas canvas52 = canvas3;
                    l lVar32 = lVar;
                    float f602 = f47;
                    lVar32.b(f14, f6, f482 * chatActivityEnterView.W4 * f492 * chatActivityEnterView.e5, f602, canvas52);
                    float M52 = (ol.M(38.0f) * d) + ol.S1(f22, lVar32.getMeasuredHeight() - ol.M(118.0f), Math.max(chatActivityEnterView.a5, Math.min(f20, chatActivityEnterView.e5))) + f602;
                    rectF4.set(f14 - ol.O(18.0f), M52, ol.O(18.0f) + f14, M52 + f7);
                    zz1 zz1Var2 = chatActivityEnterView.O3;
                    if (zz1Var2 == null) {
                    }
                    chatActivityEnterView.Q = z4;
                    if (z4) {
                    }
                    tm tmVar2 = lVar2.x0;
                    tmVar2.getClass();
                    e2 = tmVar2.e(false, 0.0f);
                    ChatActivityEnterView chatActivityEnterView22 = lVar2.W0;
                    RectF rectF122 = chatActivityEnterView22.G4;
                    float d22 = lVar2.y0.d(chatActivityEnterView22.T1);
                    float d32 = lVar2.z0.d(lVar2.A0 >= 0);
                    rectF5 = lVar2.t0;
                    if (e2 > 0.0f) {
                    }
                    rectF5.setEmpty();
                    lVar2.getLocationInWindow(lVar2.C0);
                    chatActivityEnterView22.getLocationInWindow(lVar2.B0);
                    chatActivityEnterView22.z0(lVar2, canvas4, r1[0], r1[1], -100000.0f, r2[1]);
                    return;
                }
                f6 = measuredHeight;
                f7 = M;
                f8 = 1.0f;
                float d4 = this.P.d(!chatActivityEnterView.d1 && chatActivityEnterView.X1 >= 59000);
                f9 = chatActivityEnterView.d5;
                if (f9 != 0.0f) {
                }
                f10 = chatActivityEnterView.a5;
                if (f10 == 0.0f) {
                }
                if (chatActivityEnterView.l1) {
                }
                canvas.save();
                float measuredWidth22 = getMeasuredWidth();
                int measuredHeight22 = getMeasuredHeight() - chatActivityEnterView.o2.getMeasuredHeight();
                if (chatActivityEnterView.J1) {
                }
                f13 = f11;
                i2 = 0;
                canvas.clipRect(0.0f, 0.0f, measuredWidth22, (measuredHeight22 + i2) - chatActivityEnterView.R7);
                float f432 = f8 - chatActivityEnterView.W4;
                if (f432 == 0.0f) {
                }
                long uptimeMillis2 = SystemClock.uptimeMillis();
                float min2 = chatActivityEnterView.h5 != 0 ? Math.min(48.0f, uptimeMillis2 - r14) : 16.0f;
                chatActivityEnterView.h5 = uptimeMillis2;
                if (!chatActivityEnterView.i5) {
                }
                z = false;
                chatActivityEnterView.g5 = false;
                z2 = chatActivityEnterView.g5;
                if (!z2) {
                }
                i3 = Utilities.i(ny6.d(z2 ? f8 : -1.0f, min2, 240.0f, chatActivityEnterView.f5), f8, 0.0f);
                chatActivityEnterView.f5 = i3;
                chatActivityEnterView.e5 = utb.B(i3, 2.0f, 3.0f, i3 * i3);
                if (i3 > 0.0f) {
                }
                float O122 = ol.O(72.0f);
                float A32 = jg4.A(1.0f, f44, ol.O(24.0f) * f12, O122 * f44);
                float f4622 = chatActivityEnterView.e5;
                float A222 = jg4.A(1.0f, f4622, O122, A32);
                if (A222 > O122) {
                }
                float f4822 = 1.0f - d4;
                float f4922 = 1.0f - f13;
                float f5022 = chatActivityEnterView.W4 * f4822 * f4922 * f4622;
                float f5122 = measuredWidth;
                float f5222 = f35 + f47;
                canvas.scale(f5022, f5022, f5122, f5222);
                float f5322 = f36 + f47;
                float f5422 = f5322 + f7;
                rectF7.set(f5122 - ol.O(18.0f), f5322, ol.O(18.0f) + f5122, f5422);
                z3 = this.E0;
                Paint paint722 = this.r;
                if (z3) {
                }
                chatActivityEnterView.G4.set(rectF);
                RectF rectF822 = chatActivityEnterView.G4;
                float centerX42 = rectF822.centerX();
                float centerY42 = rectF822.centerY();
                rectF822.left = ol.S1(centerX42, rectF822.left, f5022);
                rectF822.right = ol.S1(centerX42, rectF822.right, f5022);
                rectF822.top = ol.S1(centerY42, rectF822.top, f5022);
                rectF822.bottom = ol.S1(centerY42, rectF822.bottom, f5022);
                e02Var = lVar.a;
                if (e02Var != null) {
                }
                float f5522 = 1.0f - f4;
                float f5622 = f17;
                rectF.set((f14 - ol.O(6.0f)) - (ol.O(f17) * f5522), f5222 - (ol.O(f17) * f5522), cq1.e(f5622, f5522, ol.M(6.0f) + i4), cq1.e(f5622, f5522, f5222 + ol.M(12.0f)));
                float f5722 = rectF.bottom;
                float centerX222 = rectF.centerX();
                float centerY222 = rectF.centerY();
                canvas2.save();
                float i1122 = Utilities.i(Math.max(chatActivityEnterView.d5, chatActivityEnterView.V6) * f5622, 1.0f, 0.0f);
                Paint paint822 = lVar.s;
                int alpha32 = paint822.getAlpha();
                if (chatActivityEnterView.s7) {
                }
                if (paint != null) {
                }
                int i1222 = saveLayerAlpha;
                Paint paint1022 = lVar.w;
                paint1022.setAlpha(es7.d4);
                paint3.setAlpha(es7.d4);
                float f5822 = f24 - M4;
                canvas3.translate(0.0f, ol.O(f19) * f5822);
                canvas3.rotate(f37, f23, f21);
                interpolation = j63.j.getInterpolation(Utilities.i(f4, f24, 0.0f));
                i6 = Utilities.i(interpolation / f16, f24, 0.0f);
                float interpolation422 = j63.g.getInterpolation(Utilities.i((interpolation - 0.3f) / 0.7f, f24, 0.0f));
                float i1322 = f24 - Utilities.i((interpolation - 0.15f) / 0.7f, f24, 0.0f);
                if (interpolation < f24) {
                }
                f25 = M4;
                rectF3 = rectF2;
                f26 = 0.0f;
                Drawable drawable322 = lVar.F;
                drawable = i1122 > f26 ? chatActivityEnterView.d1 ? lVar.G : drawable322 : null;
                if (f4 > f26) {
                }
                if (i6 < 1.0f) {
                }
                int i1422 = i5;
                paint3.setAlpha(i1422);
                paint1022.setAlpha(i1422);
                canvas3.restoreToCount(i1222);
                if (drawable != null) {
                }
                i7 = Utilities.i((f25 - 0.55f) / 0.45f, 1.0f, 0.0f) * lVar.h0.d(((chatActivityEnterView.E3 == null && chatActivityEnterView.F0 != null && chatActivityEnterView.z0) || (chatActivityEnterView.T2 && chatActivityEnterView.d1)) && !chatActivityEnterView.j5 && !chatActivityEnterView.x1 && !chatActivityEnterView.i5 && chatActivityEnterView.d5 == 0.0f && chatActivityEnterView.u3);
                lVar.n0 = i7;
                if (i7 > 0.01f) {
                }
                canvas3.restore();
                canvas3.restore();
                Canvas canvas522 = canvas3;
                l lVar322 = lVar;
                float f6022 = f47;
                lVar322.b(f14, f6, f4822 * chatActivityEnterView.W4 * f4922 * chatActivityEnterView.e5, f6022, canvas522);
                float M522 = (ol.M(38.0f) * d4) + ol.S1(f22, lVar322.getMeasuredHeight() - ol.M(118.0f), Math.max(chatActivityEnterView.a5, Math.min(f20, chatActivityEnterView.e5))) + f6022;
                rectF4.set(f14 - ol.O(18.0f), M522, ol.O(18.0f) + f14, M522 + f7);
                zz1 zz1Var22 = chatActivityEnterView.O3;
                if (zz1Var22 == null) {
                }
                chatActivityEnterView.Q = z4;
                if (z4) {
                }
                tm tmVar22 = lVar2.x0;
                tmVar22.getClass();
                e2 = tmVar22.e(false, 0.0f);
                ChatActivityEnterView chatActivityEnterView222 = lVar2.W0;
                RectF rectF1222 = chatActivityEnterView222.G4;
                float d222 = lVar2.y0.d(chatActivityEnterView222.T1);
                float d322 = lVar2.z0.d(lVar2.A0 >= 0);
                rectF5 = lVar2.t0;
                if (e2 > 0.0f) {
                }
                rectF5.setEmpty();
                lVar2.getLocationInWindow(lVar2.C0);
                chatActivityEnterView222.getLocationInWindow(lVar2.B0);
                chatActivityEnterView222.z0(lVar2, canvas4, r1[0], r1[1], -100000.0f, r2[1]);
                return;
            }
        } else {
            j = currentTimeMillis;
            i = 2;
        }
        f5 = 0.0f;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = ol.M(250.0f);
        if (this.I != size) {
            this.I = size;
            StaticLayout staticLayout = new StaticLayout(this.e, this.n, ol.M(220.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            this.f = staticLayout;
            int lineCount = staticLayout.getLineCount();
            this.h = 0.0f;
            for (int i3 = 0; i3 < lineCount; i3++) {
                float lineWidth = this.f.getLineWidth(i3);
                if (lineWidth > this.h) {
                    this.h = lineWidth;
                }
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onSetAlpha(int i) {
        return super.onSetAlpha(i);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        ChatActivityEnterView chatActivityEnterView = this.W0;
        RectF rectF = chatActivityEnterView.G4;
        byte b = 3;
        if (chatActivityEnterView.J1) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                int h = h(x, y);
                this.A0 = h;
                if (h >= 0) {
                    invalidate();
                    return true;
                }
            } else if (this.A0 >= 0) {
                if (actionMasked != 1) {
                    if (actionMasked == 3) {
                        this.A0 = -1;
                        invalidate();
                        return true;
                    }
                }
                if (h(x, y) >= 0) {
                    chatActivityEnterView.c2(!chatActivityEnterView.T1, true);
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                this.A0 = -1;
                invalidate();
                return true;
            }
        }
        int action = motionEvent.getAction();
        RectF rectF2 = this.K;
        if (action == 0) {
            if (chatActivityEnterView.j5) {
                RectF rectF3 = ol.P;
                rectF3.set(rectF);
                rectF3.inset(-ol.M(10.0f), -ol.M(10.0f));
                this.V0 = !rectF.isEmpty() && rectF3.contains((float) x, (float) y);
            }
            if (chatActivityEnterView.Q && chatActivityEnterView.C2 != null && chatActivityEnterView.b5 > 0.1f) {
                this.U0 = rectF2.contains(x, y);
            }
        } else if (motionEvent.getAction() == 1) {
            RectF rectF4 = ol.P;
            rectF4.set(rectF);
            rectF4.inset(-ol.M(10.0f), -ol.M(10.0f));
            if (this.V0 && rectF4.contains(x, y)) {
                if (chatActivityEnterView.l1 && !chatActivityEnterView.d1) {
                    this.U0 = false;
                    this.V0 = false;
                    if (chatActivityEnterView.u3) {
                        if (chatActivityEnterView.U6) {
                            chatActivityEnterView.q0(false, true);
                            chatActivityEnterView.D0().M(true);
                        } else {
                            vy1 vy1Var = chatActivityEnterView.F0;
                            if (vy1Var == null || vy1Var.length() == 0) {
                                chatActivityEnterView.o0();
                                return true;
                            }
                            chatActivityEnterView.q0(true, true);
                            cp3 cp3Var = chatActivityEnterView.j1;
                            if (cp3Var != null && cp3Var.p0 && cp3Var.r == 1) {
                                cp3Var.w();
                            }
                        }
                        try {
                            chatActivityEnterView.performHapticFeedback(3, 2);
                        } catch (Exception unused2) {
                        }
                        return true;
                    }
                }
                if (chatActivityEnterView.d1) {
                    ChatActivityEnterView.SlideTextView slideTextView = chatActivityEnterView.Z1;
                    if (slideTextView != null) {
                        slideTextView.setEnabled(false);
                    }
                    chatActivityEnterView.O3.R0();
                } else {
                    ap1 ap1Var = new ap1(this, (byte) 18);
                    e02 e02Var = this.a;
                    if (e02Var != null && e02Var.W) {
                        f();
                    }
                    if (chatActivityEnterView.J1) {
                        chatActivityEnterView.c2(false, false);
                        ol.r(chatActivityEnterView.W1);
                        chatActivityEnterView.V1(true);
                    }
                    gb9 gb9Var = chatActivityEnterView.i1;
                    if (gb9Var != null) {
                        gb9Var.setPlaying(false);
                    }
                    if (!MediaController.y().I() || (chatActivityEnterView.i1.getAudioLeft() <= 0.01f && chatActivityEnterView.i1.getAudioRight() >= 0.99f)) {
                        ap1Var.run();
                    } else {
                        fz1 fz1Var = new fz1(this, ap1Var, b);
                        if (zg7.e1().getBoolean("trimvoicehint", true)) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.K4, getContext());
                            String M0 = pf6.M0(2131746062, null);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.S = M0;
                            pdVar.U = pf6.M0(2131746063, null);
                            alertDialog$Builder.j(pf6.M0(2131747545, null), new re1((Object) fz1Var, (byte) 15));
                            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                        } else {
                            fz1Var.run();
                        }
                    }
                }
                this.U0 = false;
                this.V0 = false;
                return true;
            }
            if (this.U0 && rectF2.contains(x, y)) {
                boolean z = !chatActivityEnterView.P;
                chatActivityEnterView.P = z;
                this.E.f(1, z, true);
                hw6 d0 = hw6.d0(chatActivityEnterView.R);
                long j = chatActivityEnterView.F3;
                bw1 bw1Var = chatActivityEnterView.E3;
                d0.h2(j, (bw1Var == null || !bw1Var.x4) ? 0L : bw1Var.c(), chatActivityEnterView.P);
                if (chatActivityEnterView.P) {
                    i();
                } else {
                    f();
                }
                invalidate();
                this.U0 = false;
                this.V0 = false;
                return true;
            }
            this.U0 = false;
            this.V0 = false;
        } else if (motionEvent.getAction() == 3) {
            this.U0 = false;
            this.V0 = false;
        }
        return this.V0 || this.U0;
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setBlurredBackgroundFactory(im0 im0Var) {
        this.E0 = true;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        chatActivityEnterView.K1 = im0Var;
        zl0 zl0Var = this.D0;
        if (zl0Var == null) {
            zl0Var = new zl0(xtb.Re, chatActivityEnterView.K4);
            this.D0 = zl0Var;
        }
        gm0 c = im0Var.c(this, zl0Var, false);
        this.F0 = c;
        c.s(ol.M(18.0f));
        this.F0.r(ol.M(3.0f));
        gm0 c2 = im0Var.c(this, this.D0, false);
        this.G0 = c2;
        c2.s(ol.M(18.0f));
        this.G0.r(ol.M(3.0f));
        gm0 c3 = im0Var.c(this, this.D0, false);
        this.s0 = c3;
        c3.s(ol.M(18.0f));
        this.s0.r(ol.M(3.0f));
        gm0 c4 = im0Var.c(this, this.D0, false);
        this.R = c4;
        c4.s(ol.M(18.0f));
        gm0 gm0Var = this.R;
        gm0Var.X = 0.0f;
        gm0Var.r(ol.M(3.0f));
        this.H0 = false;
        updateColors();
    }

    @Override // ptb
    public final void updateColors() {
        TextPaint textPaint;
        Drawable drawable;
        Drawable drawable2;
        int i;
        oc1 oc1Var = this.E;
        if (oc1Var == null || (textPaint = this.n) == null || (drawable = this.F) == null || (drawable2 = this.G) == null) {
            return;
        }
        zl0 zl0Var = this.D0;
        if (zl0Var != null) {
            zl0Var.d();
        }
        gm0 gm0Var = this.F0;
        if (gm0Var != null) {
            gm0Var.updateColors();
        }
        gm0 gm0Var2 = this.G0;
        if (gm0Var2 != null) {
            gm0Var2.updateColors();
        }
        gm0 gm0Var3 = this.s0;
        if (gm0Var3 != null) {
            gm0Var3.updateColors();
        }
        gm0 gm0Var4 = this.R;
        if (gm0Var4 != null) {
            gm0Var4.updateColors();
        }
        int i2 = this.E0 ? xtb.Nl : xtb.Qe;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        oc1Var.g(chatActivityEnterView.J0(i2), chatActivityEnterView.J0(xtb.Uf), -1);
        textPaint.setColor(chatActivityEnterView.J0(xtb.gg));
        ShapeDrawable shapeDrawable = this.c;
        if (shapeDrawable != null) {
            i = xtb.hg;
            xtb.A1(chatActivityEnterView.J0(i), shapeDrawable);
        } else {
            int M = ol.M(5.0f);
            i = xtb.hg;
            this.c = xtb.b0(M, chatActivityEnterView.J0(i));
        }
        int J0 = chatActivityEnterView.J0(i);
        Drawable drawable3 = this.d;
        if (drawable3 != null && J0 != this.R0) {
            this.R0 = J0;
            drawable3.setColorFilter(new PorterDuffColorFilter(J0, PorterDuff.Mode.SRC_IN));
        }
        this.r.setColor(chatActivityEnterView.J0(xtb.Re));
        this.s.setColor(chatActivityEnterView.J0(this.E0 ? xtb.Nl : xtb.Qe));
        this.w.setColor(chatActivityEnterView.J0(this.E0 ? xtb.Nl : xtb.Qe));
        int J02 = chatActivityEnterView.J0(this.E0 ? xtb.Nl : xtb.Qe);
        if (this.T0 && J02 == this.S0) {
            return;
        }
        this.T0 = true;
        this.S0 = J02;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(J02, mode));
        drawable2.setColorFilter(new PorterDuffColorFilter(J02, mode));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.E || super.verifyDrawable(drawable);
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
