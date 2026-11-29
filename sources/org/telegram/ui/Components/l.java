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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l extends FrameLayout implements tqb {
    public int A0;
    public final int[] B0;
    public final int[] C0;
    public cm0 D0;
    public final qc1 E;
    public boolean E0;
    public final Drawable F;
    public jm0 F0;
    public final Drawable G;
    public jm0 G0;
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
    public final mn P;
    public final jm0[] P0;
    public final RectF Q;
    public final vi7 Q0;
    public jm0 R;
    public int R0;
    public final Paint S;
    public int S0;
    public final Paint T;
    public boolean T0;
    public final Paint U;
    public boolean U0;
    public final mn V;
    public boolean V0;
    public final mn W;
    public final /* synthetic */ ChatActivityEnterView W0;
    public c02 a;
    public final mn a0;
    public c02 b;
    public final mn b0;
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
    public final mn h0;
    public final mn i0;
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
    public jm0 s0;
    public final RectF t0;
    public final Paint u0;
    private final Path v0;
    public final Paint w;
    private final Path w0;
    Path x;
    public final mn x0;
    public final Paint y;
    public final mn y0;
    public final mn z0;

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
        r53 r53Var = r53.h;
        this.P = new mn(this, 0L, 350L, r53Var);
        this.Q = new RectF();
        this.S = new Paint(1);
        this.T = new Paint(1);
        this.U = new Paint(1);
        this.V = new mn(this, 0L, 320L, r53Var);
        this.W = new mn(this, 0L, 260L, r53.k);
        this.a0 = new mn(this, 0L, 60L, r53Var);
        this.b0 = new mn(this, 0L, 180L, r53Var);
        this.d0 = new Path();
        this.e0 = new Path();
        this.f0 = new Path();
        this.g0 = new Paint(1);
        this.h0 = new mn(this, 0L, 220L, r53Var);
        this.i0 = new mn(this, 0L, 220L, r53Var);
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
        this.x0 = new mn(this, 0L, 380L, r53Var);
        this.y0 = new mn(this, 0L, 300L, r53Var);
        this.z0 = new mn(this, 0L, 180L, r53Var);
        this.A0 = -1;
        this.B0 = new int[2];
        this.C0 = new int[2];
        this.J0 = new Paint(1);
        this.K0 = new Paint(1);
        this.L0 = new Paint(1);
        this.M0 = new Path();
        this.N0 = new Matrix();
        this.O0 = new RectF();
        this.P0 = new jm0[3];
        this.Q0 = new vi7((byte) 15);
        k kVar = new k(this, this);
        this.H = kVar;
        lkc.l(this, kVar);
        qc1 qc1Var = new qc1(5);
        this.E = qc1Var;
        qc1Var.setCallback(this);
        qc1Var.p = true;
        qc1Var.f(1, chatActivityEnterView.P, false);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(hm.N(1.7f));
        Drawable drawable = getResources().getDrawable(R.drawable.lock_round_shadow);
        chatActivityEnterView.J4 = drawable;
        asb.x(this, drawable, brb.Se, chatActivityEnterView.K4, PorterDuff.Mode.MULTIPLY);
        this.c = brb.b0(hm.L(5.0f), chatActivityEnterView.J0(brb.hg));
        textPaint.setTextSize(hm.L(14.0f));
        this.d = context.getDrawable(R.drawable.tooltip_arrow);
        this.e = nd6.M0(2131745008, "SlideUpToLock");
        float L = hm.L(3.0f);
        float L2 = hm.L(3.0f);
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
        paint.setStrokeWidth(hm.N(1.6f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        int i = brb.d6;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        paint.setColor(hm.B(chatActivityEnterView.J0(i)) < 0.5f ? this.s.getColor() : chatActivityEnterView.J0(brb.eg));
        paint.setAlpha((int) (Color.alpha(r4) * f));
    }

    public final void a() {
        if (this.d0.isEmpty()) {
            float N = hm.N(0.3f);
            float N2 = hm.N(3.9f) + N;
            float f = -hm.N(6.2f);
            float N3 = hm.N(6.2f);
            float N4 = hm.N(4.6f);
            Path path = this.d0;
            path.moveTo(N2 - N4, N3);
            path.lineTo(N2, f);
            path.lineTo(N2 + N4, N3);
            float f2 = N4 * 0.6f;
            path.moveTo(N2 - f2, hm.N(2.1f));
            path.lineTo(N2 + f2, hm.N(2.1f));
            float f3 = -hm.N(0.6f);
            float N5 = N - hm.N(2.6f);
            Path path2 = this.e0;
            path2.moveTo(N - hm.N(9.2f), f3);
            path2.lineTo(N5, f3);
            path2.moveTo(N5 - hm.N(3.2f), f3 - hm.N(4.0f));
            path2.lineTo(N5, f3);
            path2.lineTo(N5 - hm.N(3.2f), hm.N(4.0f) + f3);
            this.f0.moveTo(-hm.N(5.0f), hm.N(4.0f));
            this.f0.lineTo(0.0f, 0.0f);
            this.f0.lineTo(hm.N(5.0f), hm.N(4.0f));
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
        mn mnVar = this.W;
        mnVar.getClass();
        float max2 = Math.max(mnVar.e(false, 0.0f), this.b0.d(this.c0));
        float max3 = Math.max(this.a0.e(false, chatActivityEnterView2.w1), this.c0 ? 1.0f : 0.0f);
        float L = hm.L(36.0f);
        float f18 = L / 2.0f;
        float R1 = hm.R1(hm.L(64.0f), L, max3);
        float L2 = hm.L(79.0f);
        float L3 = ((hm.L(64.0f) - R1) / 2.0f) * 0.70710677f;
        float round = Math.round(f - L2) - L3;
        float round2 = Math.round(((f2 + hm.L(170.0f)) - L2) + f4) - L3;
        float f19 = R1 / 2.0f;
        float f20 = round2 - f19;
        float f21 = round2 + f19;
        rectF2.set(round - f19, f20, round + f19, f21);
        float max4 = ((Math.max(0.0f, max2) * 0.08f) + (0.04f * max3) + 1.0f) * ((0.4f * max) + 0.6f);
        canvas.save();
        float L4 = f2 + hm.L(170.0f) + f4;
        if (max < 0.999f) {
            f7 = 0.01f;
            f5 = L4;
            f6 = f20;
            f8 = max3;
            f12 = 0.6f;
            f10 = round2;
            f11 = max4;
            canvas2 = canvas;
            f9 = round;
            i = canvas2.saveLayerAlpha(round - R1, round2 - R1, hm.L(30.0f) + f, hm.L(30.0f) + L4, (int) (max * 255.0f));
        } else {
            f5 = L4;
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
        canvas2.scale(f11, f11, hm.R1(f9, f, f12), hm.R1(f10, f5, f12));
        int J0 = chatActivityEnterView2.J0(brb.Pe);
        if (max2 > f7) {
            float f22 = R1 * 0.95f;
            RadialGradient radialGradient = new RadialGradient(f9, f10, f22, new int[]{brb.p1(0.5f, J0), brb.p1(0.16f, J0), 0}, new float[]{0.3f, 0.62f, 1.0f}, Shader.TileMode.CLAMP);
            Paint paint = this.T;
            paint.setShader(radialGradient);
            paint.setAlpha((int) (Math.min(1.0f, max2) * 255.0f));
            canvas2.drawCircle(f9, f10, f22, paint);
        }
        boolean z3 = hm.B(chatActivityEnterView2.J0(brb.d6)) < 0.5f;
        RectF rectF3 = hm.P;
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
            cm0 cm0Var = this.D0;
            x1 = cm0Var != null ? cm0Var.x1() : 0;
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
            paint2.setShadowLayer(hm.N(1.0f), 0.0f, hm.N(0.33333334f), x1);
            canvas3.drawPath(this.l0, paint2);
        }
        canvas3.save();
        canvas3.rotate(-45.0f, f14, f13);
        rectF.set(f23, f16, f15, f21);
        if (!this.E0) {
            jm0 jm0Var = this.R;
            if (jm0Var != null) {
                jm0Var.setBounds((int) (rectF.left - hm.N(3.0f)), (int) (rectF.top - hm.N(3.0f)), (int) (hm.N(3.0f) + rectF.right), (int) (hm.N(3.0f) + rectF.bottom));
                this.R.setAlpha(op7.d4);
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
        paint4.setStrokeWidth(hm.N(0.66f));
        paint4.setColor(z ? 654311423 : 436207616);
        paint4.setAlpha((int) ((1.0f - i6) * Color.alpha(paint4.getColor())));
        rectF.inset(hm.N(0.33f), hm.N(0.33f));
        canvas3.drawRoundRect(rectF, f17, f17, paint4);
        canvas3.restore();
        float f27 = f19 - f17;
        Paint paint5 = this.U;
        paint5.setStyle(style);
        paint5.setStrokeWidth(hm.N(1.9f));
        paint5.setStrokeCap(Paint.Cap.ROUND);
        paint5.setStrokeJoin(Paint.Join.ROUND);
        paint5.setColor(co2.f(i6, this.s.getColor(), -1));
        canvas3.save();
        canvas3.translate(((f27 - hm.N(2.0f)) * (-0.70710677f)) + f14, ((f27 - hm.N(2.0f)) * (-0.70710677f)) + f13);
        canvas3.drawPath(this.d0, paint5);
        mn mnVar2 = this.i0;
        float f28 = f8 * 1.4f;
        float N = hm.N(1.5f) * (1.0f - Utilities.i(f28, 1.0f, 0.0f)) * mnVar2.c;
        float g = (g() + 1.0f) / 2.0f;
        canvas3.translate((3.0f - (g * 2.0f)) * g * g * N, 0.0f);
        paint5.setStrokeWidth(hm.N(1.6f));
        canvas3.drawPath(this.e0, paint5);
        paint5.setStrokeWidth(hm.N(1.9f));
        canvas3.restore();
        if (!this.c0) {
            ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView;
            if (chatActivityEnterView3.u3 && !chatActivityEnterView3.j5) {
                z2 = true;
                i5 = (1.0f - Utilities.i(f28, 1.0f, 0.0f)) * mnVar2.d(z2);
                if (i5 > f7) {
                    setupHintPaint(i5);
                    float g2 = (g() * hm.N(2.5f)) + (-(f27 - hm.N(3.0f)));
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
        i5 = (1.0f - Utilities.i(f28, 1.0f, 0.0f)) * mnVar2.d(z2);
        if (i5 > f7) {
        }
        if (i4 >= 0) {
        }
        canvas3.restore();
        invalidate();
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, jm0 jm0Var) {
        byte b;
        int i = brb.d6;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        boolean z = hm.B(chatActivityEnterView.J0(i)) < 0.5f;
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
        wqc wqcVar = chatActivityEnterView.r1;
        if (wqcVar == null || (!((b = wqcVar.c) == 2 || b == 3) || wqcVar.K)) {
            paint.setShadowLayer(hm.N(8.0f), 0.0f, hm.N(2.0f), brb.p1((z ? 0.4f : 0.16f) * 1.0f, -16777216));
        } else {
            paint.setShadowLayer(hm.N(1.2f), 0.0f, 0.0f, brb.p1((z ? 0.36f : 0.12f) * 1.0f, -16777216));
        }
        canvas.drawPath(this.M0, paint);
        canvas.restore();
        canvas.save();
        canvas.clipPath(this.M0);
        if (jm0Var != null) {
            Path path2 = this.M0;
            RectF rectF2 = this.O0;
            path2.computeBounds(rectF2, true);
            jm0Var.setBounds(((int) rectF2.left) - hm.L(3.0f), ((int) rectF2.top) - hm.L(3.0f), hm.L(3.0f) + ((int) rectF2.right), hm.L(3.0f) + ((int) rectF2.bottom));
            jm0Var.setAlpha(op7.d4);
            jm0Var.draw(canvas);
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
        paint3.setStrokeWidth(Math.max(1.0f, hm.N(0.5f)));
        paint3.setColor(z ? 620756991 : 385875968);
        paint3.setAlpha((int) (Color.alpha(paint3.getColor()) * 1.0f));
        canvas.drawPath(this.M0, paint3);
    }

    public final void d(Canvas canvas) {
        ChatActivityEnterView chatActivityEnterView = this.W0;
        Paint paint = chatActivityEnterView.z7 ? chatActivityEnterView.x7 : null;
        Path path = this.f0;
        Paint paint2 = this.g0;
        if (paint == null) {
            canvas.drawPath(path, paint2);
            return;
        }
        RectF rectF = this.r0;
        path.computeBounds(rectF, true);
        rectF.inset(-hm.L(3.0f), -hm.L(3.0f));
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

    public final jm0 e(int i) {
        lm0 lm0Var = this.W0.K1;
        if (lm0Var == null) {
            return null;
        }
        jm0[] jm0VarArr = this.P0;
        if (jm0VarArr[i] == null) {
            jm0 c = lm0Var.c(this, this.Q0, false);
            jm0VarArr[i] = c;
            c.s(0.0f);
            jm0VarArr[i].X = 0.0f;
        }
        return jm0VarArr[i];
    }

    public final void f() {
        c02 c02Var = this.a;
        if (c02Var != null) {
            c02Var.r0 = new yz1(this, c02Var, (byte) 0);
            c02Var.f(true);
            this.a = null;
        }
        c02 c02Var2 = this.b;
        if (c02Var2 != null) {
            c02Var2.r0 = new yz1(this, c02Var2, (byte) 1);
            c02Var2.f(true);
            this.b = null;
        }
    }

    public final int h(float f, float f2) {
        RectF rectF = this.t0;
        if (!rectF.isEmpty() && this.x0.c >= 0.8f) {
            RectF rectF2 = hm.P;
            rectF2.set(rectF);
            rectF2.inset(-hm.L(6.0f), -hm.L(6.0f));
            if (rectF2.contains(f, f2)) {
                return 0;
            }
        }
        return -1;
    }

    public final void i() {
        f();
        c02 c02Var = new c02(getContext());
        this.b = c02Var;
        c02Var.o(1.0f, 0.0f);
        this.b.q(true);
        this.b.n(15.0f, 8.0f, 8.0f, 8.0f);
        ChatActivityEnterView chatActivityEnterView = this.W0;
        boolean z = chatActivityEnterView.d1;
        boolean z2 = chatActivityEnterView.P;
        this.b.u(hm.S2(nd6.M0(z ? z2 ? 2131743202 : 2131743203 : z2 ? 2131743130 : 2131743131, null)));
        c02 c02Var2 = this.b;
        c02Var2.h = ei5.a(c02Var2.getText(), this.b.getTextPaint());
        if (chatActivityEnterView.P) {
            c02 c02Var3 = this.b;
            c02Var3.getClass();
            q49 q49Var = new q49(R.raw.fire_on, hm.L(34.0f), hm.L(34.0f));
            q49Var.start();
            c02Var3.m(q49Var);
        } else {
            ye7.f1().edit().putInt("voiceoncehint", ye7.f1().getInt("voiceoncehint", 0) + 1).apply();
        }
        addView(this.b, dve.d(-1, -1.0f, op7.D1, 0.0f, 0.0f, 54.0f, 58.0f));
        c02 c02Var4 = this.b;
        c02Var4.r0 = new yz1(this, c02Var4, (byte) 3);
        c02Var4.w();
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
        float L;
        float L2;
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
        c02 c02Var;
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
        sx1 sx1Var;
        float f28;
        float f29;
        int i8;
        db2 G0;
        jm0 jm0Var;
        bm0 bm0Var;
        boolean z5 = this.H0;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        if (!z5 && chatActivityEnterView.K1 != null && (G0 = chatActivityEnterView.G0()) != null && (jm0Var = G0.r) != null && (bm0Var = jm0Var.w) != null) {
            jm0 c2 = chatActivityEnterView.K1.c(this, bm0Var, false);
            this.F0 = c2;
            c2.s(hm.L(18.0f));
            this.F0.r(hm.L(3.0f));
            this.F0.X = 0.0f;
            jm0 c3 = chatActivityEnterView.K1.c(this, bm0Var, false);
            this.G0 = c3;
            c3.s(hm.L(18.0f));
            this.G0.r(hm.L(3.0f));
            this.G0.X = 0.0f;
            jm0 c4 = chatActivityEnterView.K1.c(this, bm0Var, false);
            this.R = c4;
            c4.s(0.0f);
            jm0 jm0Var2 = this.R;
            jm0Var2.X = 0.0f;
            jm0Var2.r(hm.L(3.0f));
            this.I0 = bm0Var.x1();
            this.H0 = true;
        }
        float f30 = chatActivityEnterView.V4;
        float f31 = f30 <= 0.5f ? f30 / 0.5f : f30 <= 0.75f ? 1.0f - (((f30 - 0.5f) / 0.25f) * 0.1f) : (((f30 - 0.75f) / 0.25f) * 0.1f) + 0.9f;
        long currentTimeMillis = System.currentTimeMillis() - this.L;
        this.L = System.currentTimeMillis();
        float f32 = chatActivityEnterView.Z4;
        if (f32 != 10000.0f) {
            float max = Math.max(0.0f, chatActivityEnterView.Y4 - f32);
            float L3 = hm.L(5.0f);
            if (max <= L3) {
                f = 0.75f;
                f2 = 0.0f;
            } else {
                f = 0.75f;
                f2 = Math.round(((max - L3) * hm.L(57.0f)) / (hm.L(57.0f) - L3));
            }
            if (f2 > hm.L(57.0f)) {
                f2 = hm.L(57.0f);
            }
        } else {
            f = 0.75f;
            f2 = 0.0f;
        }
        int measuredWidth = getMeasuredWidth() - hm.M(26.0f);
        float L4 = 1.0f - (f2 / hm.L(57.0f));
        float measuredHeight = getMeasuredHeight() - hm.L(194.0f);
        if (chatActivityEnterView.j5) {
            L = hm.L(36.0f);
            L2 = bq1.e(14.0f, L4, (((1.0f - f31) * hm.N(30.0f)) + (hm.L(60.0f) + measuredHeight)) - f2);
            e = hm.N(2.0f) + (((L / 2.0f) + L2) - hm.N(8.0f));
            float f33 = L4 > 0.4f ? 1.0f : L4 / 0.4f;
            float f34 = chatActivityEnterView.b5;
            f3 = ow6.B(1.0f, f33, f34 * 15.0f, (1.0f - L4) * 9.0f * (1.0f - f34));
            f4 = L4;
        } else {
            L = hm.L(36.0f) + ((int) (hm.L(28.0f) * L4));
            L2 = (((hm.L(60.0f) - (hm.L(14.0f) * L4)) + measuredHeight) + ((int) ((1.0f - f31) * hm.L(30.0f)))) - ((int) f2);
            e = bq1.e(2.0f, L4, hm.N(2.0f) + (((L / 2.0f) + L2) - hm.N(8.0f))) - (hm.N(10.0f) * L4);
            f3 = (1.0f - L4) * 9.0f;
            chatActivityEnterView.b5 = 0.0f;
            f4 = 0.0f;
        }
        float f35 = e;
        float f36 = L2;
        float f37 = f3;
        boolean z6 = chatActivityEnterView.S4;
        RectF rectF7 = this.J;
        if (z6) {
            j = currentTimeMillis;
            i = 2;
            if (System.currentTimeMillis() - chatActivityEnterView.T4 > 200) {
                f5 = 0.0f;
                if (L4 < 0.8f || chatActivityEnterView.j5 || chatActivityEnterView.a5 != f5 || chatActivityEnterView.d5 != f5) {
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
                            boolean z8 = rha.a;
                            SharedPreferences.Editor edit = ye7.f1().edit();
                            int i9 = rha.N + 1;
                            rha.N = i9;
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
                    canvas.translate((getMeasuredWidth() - this.h) - hm.L(44.0f), hm.N(16.0f) + measuredHeight);
                    f6 = measuredHeight;
                    f7 = L;
                    this.c.setBounds(-hm.L(8.0f), -hm.L(2.0f), (int) (this.h + hm.L(36.0f)), (int) (hm.N(4.0f) + this.f.getHeight()));
                    this.c.draw(canvas);
                    this.f.draw(canvas);
                    canvas.restore();
                    canvas.save();
                    canvas.translate(getMeasuredWidth() - hm.L(26.0f), ((this.f.getHeight() / 2.0f) + (hm.N(17.0f) + f6)) - (hm.N(3.0f) * chatActivityEnterView.c5));
                    this.x.reset();
                    this.x.setLastPoint(-hm.N(5.0f), hm.N(4.0f));
                    this.x.lineTo(0.0f, 0.0f);
                    this.x.lineTo(hm.N(5.0f), hm.N(4.0f));
                    Paint paint6 = this.y;
                    paint6.setColor(-1);
                    paint6.setAlpha(i10);
                    paint6.setStyle(Paint.Style.STROKE);
                    paint6.setStrokeCap(Paint.Cap.ROUND);
                    paint6.setStrokeJoin(Paint.Join.ROUND);
                    paint6.setStrokeWidth(hm.N(1.5f));
                    canvas.drawPath(this.x, paint6);
                    canvas.restore();
                    canvas.save();
                    drawable2.setBounds(measuredWidth - (drawable2.getIntrinsicWidth() / 2), (int) (hm.N(20.0f) + this.f.getHeight() + f6), bq1.w(i8, measuredWidth, drawable2), drawable2.getIntrinsicHeight() + ((int) (hm.N(20.0f) + this.f.getHeight() + f6)));
                    drawable2.draw(canvas);
                    canvas.restore();
                    float d = this.P.d(!chatActivityEnterView.d1 && chatActivityEnterView.X1 >= 59000);
                    f9 = chatActivityEnterView.d5;
                    if (f9 != 0.0f || chatActivityEnterView.i1 == null) {
                        f10 = chatActivityEnterView.a5;
                        if (f10 == 0.0f) {
                            float f41 = f10 > 0.6f ? f8 : f10 / 0.6f;
                            if (!chatActivityEnterView.h0) {
                                f10 = bq1.f(f10, 0.6f, 0.4f, 0.0f);
                            }
                            r53 r53Var = r53.j;
                            float interpolation2 = r53Var.getInterpolation(f41);
                            f11 = r53Var.getInterpolation(f10);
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
                            f29 = bq1.f(f9, 0.38f, 0.25f, 0.0f);
                        }
                        r53 r53Var2 = r53.j;
                        float interpolation3 = r53Var2.getInterpolation(f42);
                        r53Var2.getInterpolation(f29);
                        f11 = f28;
                        f12 = interpolation3;
                    }
                    if (chatActivityEnterView.l1) {
                        post(new ix1(chatActivityEnterView, (byte) 28));
                    }
                    canvas.save();
                    float measuredWidth2 = getMeasuredWidth();
                    int measuredHeight2 = getMeasuredHeight() - chatActivityEnterView.o2.getMeasuredHeight();
                    if (chatActivityEnterView.J1 || !chatActivityEnterView.Z5 || (sx1Var = chatActivityEnterView.f1) == null || sx1Var.getVisibility() != 0) {
                        f13 = f11;
                        i2 = 0;
                    } else {
                        f13 = f11;
                        i2 = b10.d(44.0f, chatActivityEnterView.n2.getMeasuredHeight(), 0);
                    }
                    canvas.clipRect(0.0f, 0.0f, measuredWidth2, (measuredHeight2 + i2) - chatActivityEnterView.Y7);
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
                            i3 = Utilities.i(ow6.d(z2 ? f8 : -1.0f, min, 240.0f, chatActivityEnterView.f5), f8, 0.0f);
                            chatActivityEnterView.f5 = i3;
                            chatActivityEnterView.e5 = yqb.B(i3, 2.0f, 3.0f, i3 * i3);
                            if (i3 > 0.0f && i3 < f8) {
                                invalidate();
                            }
                            float N = hm.N(72.0f);
                            float A = te4.A(1.0f, f44, hm.N(24.0f) * f12, N * f44);
                            float f46 = chatActivityEnterView.e5;
                            float A2 = te4.A(1.0f, f46, N, A);
                            float f47 = A2 > N ? N : A2;
                            float f48 = 1.0f - d;
                            float f49 = 1.0f - f13;
                            float f50 = chatActivityEnterView.W4 * f48 * f49 * f46;
                            float f51 = measuredWidth;
                            float f52 = f35 + f47;
                            canvas.scale(f50, f50, f51, f52);
                            float f53 = f36 + f47;
                            float f54 = f53 + f7;
                            rectF7.set(f51 - hm.N(18.0f), f53, hm.N(18.0f) + f51, f54);
                            z3 = this.E0;
                            Paint paint7 = this.r;
                            if (z3) {
                                i4 = measuredWidth;
                                f14 = f51;
                                f15 = f54;
                                f16 = 0.4f;
                                c = 2;
                                f17 = 2.0f;
                                c(canvas, rectF7, hm.N(18.0f), 0.0f, 0.0f, 0.0f, e(0));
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
                                jm0 jm0Var3 = lVar.F0;
                                if (jm0Var3 != null) {
                                    jm0Var3.setBounds((int) (rectF.left - hm.N(3.0f)), (int) (rectF.top - hm.N(3.0f)), (int) (hm.N(3.0f) + rectF.right), (int) (hm.N(3.0f) + rectF.bottom));
                                    lVar.F0.draw(canvas2);
                                } else {
                                    chatActivityEnterView.J4.setBounds((int) (rectF.left - hm.N(3.0f)), (int) (rectF.top - hm.N(3.0f)), (int) (hm.N(3.0f) + rectF.right), (int) (hm.N(3.0f) + rectF.bottom));
                                    chatActivityEnterView.J4.draw(canvas2);
                                    canvas2.drawRoundRect(rectF, hm.N(18.0f), hm.N(18.0f), paint7);
                                }
                            }
                            chatActivityEnterView.G4.set(rectF);
                            RectF rectF8 = chatActivityEnterView.G4;
                            float centerX = rectF8.centerX();
                            float centerY = rectF8.centerY();
                            rectF8.left = hm.R1(centerX, rectF8.left, f50);
                            rectF8.right = hm.R1(centerX, rectF8.right, f50);
                            rectF8.top = hm.R1(centerY, rectF8.top, f50);
                            rectF8.bottom = hm.R1(centerY, rectF8.bottom, f50);
                            c02Var = lVar.a;
                            if (c02Var != null) {
                                c02Var.p(0.0f, rectF.centerY());
                                lVar.a.invalidate();
                            }
                            float f55 = 1.0f - f4;
                            float f56 = f17;
                            rectF.set((f14 - hm.N(6.0f)) - (hm.N(f17) * f55), f52 - (hm.N(f17) * f55), bq1.e(f56, f55, hm.L(6.0f) + i4), bq1.e(f56, f55, f52 + hm.L(12.0f)));
                            float f57 = rectF.bottom;
                            float centerX2 = rectF.centerX();
                            float centerY2 = rectF.centerY();
                            canvas2.save();
                            float i11 = Utilities.i(Math.max(chatActivityEnterView.d5, chatActivityEnterView.U6) * f56, 1.0f, 0.0f);
                            Paint paint8 = lVar.s;
                            int alpha = paint8.getAlpha();
                            paint = chatActivityEnterView.z7 ? chatActivityEnterView.x7 : null;
                            if (paint != null) {
                                Paint paint9 = lVar.o0;
                                paint9.set(paint);
                                paint9.setAlpha((int) ((alpha / 255.0f) * paint.getAlpha() * (1.0f - i11)));
                                paint2 = paint;
                                f18 = f57;
                                paint3 = paint8;
                                f19 = 2.0f;
                                saveLayerAlpha = canvas.saveLayer(centerX2 - hm.L(24.0f), centerY2 - hm.L(24.0f), centerX2 + hm.L(24.0f), hm.L(24.0f) + centerY2, paint9);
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
                                saveLayerAlpha = canvas3.saveLayerAlpha(centerX2 - hm.L(24.0f), centerY2 - hm.L(24.0f), centerX2 + hm.L(24.0f), centerY2 + hm.L(24.0f), (int) ((1.0f - i11) * alpha), 31);
                            }
                            int i12 = saveLayerAlpha;
                            Paint paint10 = lVar.w;
                            paint10.setAlpha(op7.d4);
                            paint3.setAlpha(op7.d4);
                            float f58 = f24 - L4;
                            canvas3.translate(0.0f, hm.N(f19) * f58);
                            canvas3.rotate(f37, f23, f21);
                            interpolation = r53.j.getInterpolation(Utilities.i(f4, f24, 0.0f));
                            i6 = Utilities.i(interpolation / f16, f24, 0.0f);
                            float interpolation4 = r53.g.getInterpolation(Utilities.i((interpolation - 0.3f) / 0.7f, f24, 0.0f));
                            float i13 = f24 - Utilities.i((interpolation - 0.15f) / 0.7f, f24, 0.0f);
                            if (interpolation < f24 || i13 <= 0.0f) {
                                f25 = L4;
                                rectF3 = rectF2;
                                f26 = 0.0f;
                            } else {
                                RectF rectF9 = hm.P;
                                rectF9.set(0.0f, 0.0f, hm.N(8.0f), hm.N(8.0f));
                                canvas3.save();
                                float e3 = bq1.e(f19, f58, f47 + f18);
                                float measuredWidth3 = lVar.getMeasuredWidth();
                                RectF rectF10 = rectF2;
                                if (f4 > 0.0f) {
                                    e3 = Math.min(e3, hm.N(0.5f) + rectF10.top);
                                }
                                canvas3.clipRect(0.0f, 0.0f, measuredWidth3, e3);
                                float N2 = hm.N(1.75f) * lVar.n0;
                                float g = (g() + 1.0f) / f19;
                                float f59 = (3.0f - (g * f19)) * g * g * N2;
                                canvas3.translate(f14 - hm.N(4.0f), ((hm.N(f19) * chatActivityEnterView.b5) + bq1.e(11.0f, interpolation, (rectF10.top - hm.L(6.0f)) - hm.R1(hm.N(f19), hm.N(1.5f), L4))) - f59);
                                if (f37 > 0.0f) {
                                    canvas3.rotate(f37, hm.L(8.0f), hm.L(8.0f));
                                }
                                paint10.setAlpha((int) (i13 * 255.0f));
                                rectF3 = rectF10;
                                f25 = L4;
                                canvas3.drawLine(hm.N(8.0f), hm.N(4.0f), hm.N(8.0f), ((1.0f - interpolation) * hm.N(4.0f)) + hm.N(6.0f) + f59, paint10);
                                canvas.drawArc(rectF9, 0.0f, -180.0f, false, paint10);
                                canvas3 = canvas;
                                canvas3.drawLine(0.0f, hm.N(4.0f), 0.0f, b10.x(hm.N(4.0f), chatActivityEnterView.b5, f58, hm.N(4.0f)), paint10);
                                paint10.setAlpha(op7.d4);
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
                                    canvas3.drawRoundRect(rectF4, hm.N(3.0f), hm.N(3.0f), paint5);
                                } else {
                                    paint5 = paint4;
                                    rectF4 = rectF3;
                                    f27 = 3.0f;
                                }
                                float N3 = hm.N(1.66f) * interpolation4;
                                float R1 = hm.R1(hm.N(f27), hm.N(1.5f), interpolation);
                                float N4 = hm.N(1.5f) * interpolation4;
                                lVar.M.rewind();
                                RectF rectF11 = hm.P;
                                rectF11.set(rectF4);
                                rectF11.right = rectF4.centerX() - N3;
                                float[] fArr = lVar.N;
                                fArr[7] = R1;
                                fArr[6] = R1;
                                fArr[1] = R1;
                                fArr[0] = R1;
                                fArr[5] = N4;
                                fArr[4] = N4;
                                fArr[3] = N4;
                                fArr[c] = N4;
                                Path path = lVar.M;
                                Path.Direction direction = Path.Direction.CW;
                                path.addRoundRect(rectF11, fArr, direction);
                                rectF11.set(rectF4);
                                rectF11.left = rectF4.centerX() + N3;
                                float[] fArr2 = lVar.O;
                                fArr2[5] = R1;
                                fArr2[4] = R1;
                                fArr2[3] = R1;
                                fArr2[c] = R1;
                                fArr2[7] = N4;
                                fArr2[6] = N4;
                                fArr2[1] = N4;
                                fArr2[0] = N4;
                                lVar.M.addRoundRect(rectF11, fArr2, direction);
                                canvas3.drawPath(lVar.M, paint3);
                            } else {
                                paint5 = paint4;
                                rectF4 = rectF3;
                                canvas3.drawRoundRect(rectF4, hm.N(3.0f), hm.N(3.0f), paint3);
                            }
                            if (i6 < 1.0f) {
                                canvas3.drawCircle(rectF4.centerX(), rectF4.centerY(), (1.0f - i6) * hm.N(f19), paint2 != null ? lVar.q0 : paint5);
                            }
                            int i14 = i5;
                            paint3.setAlpha(i14);
                            paint10.setAlpha(i14);
                            canvas3.restoreToCount(i12);
                            if (drawable != null) {
                                Rect rect = hm.Q;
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
                                canvas3.translate(Math.round(f14), (f15 - hm.L(17.0f)) - (g() * hm.N(2.5f)));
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
                            float L5 = (hm.L(38.0f) * d) + hm.R1(f22, lVar3.getMeasuredHeight() - hm.L(118.0f), Math.max(chatActivityEnterView.a5, Math.min(f20, chatActivityEnterView.e5))) + f60;
                            rectF4.set(f14 - hm.N(18.0f), L5, hm.N(18.0f) + f14, L5 + f7);
                            xz1 xz1Var = chatActivityEnterView.O3;
                            z4 = xz1Var == null && xz1Var.S0() && !chatActivityEnterView.k0();
                            chatActivityEnterView.Q = z4;
                            if (z4) {
                                float N5 = hm.N(12.0f);
                                rectF4.set(rectF4.left, (rectF4.top - hm.N(36.0f)) - N5, rectF4.right, rectF4.top - N5);
                                c02 c02Var2 = lVar3.b;
                                if (c02Var2 != null) {
                                    c02Var2.p(0.0f, rectF4.centerY());
                                    lVar3.b.invalidate();
                                }
                                lVar3.K.set(rectF4);
                                canvas5.save();
                                float f61 = (1.0f - chatActivityEnterView.a5) * chatActivityEnterView.W4 * chatActivityEnterView.e5 * chatActivityEnterView.b5;
                                canvas5.scale(f61, f61, rectF4.centerX(), rectF4.centerY());
                                if (lVar3.E0) {
                                    rectF6 = rectF4;
                                    lVar3.c(canvas5, rectF6, hm.N(18.0f), 0.0f, 0.0f, 0.0f, lVar3.e(1));
                                    lVar2 = lVar3;
                                    canvas4 = canvas5;
                                } else {
                                    lVar2 = lVar3;
                                    canvas4 = canvas5;
                                    rectF6 = rectF4;
                                    jm0 jm0Var4 = lVar2.G0;
                                    if (jm0Var4 != null) {
                                        jm0Var4.setBounds((int) (rectF6.left - hm.N(3.0f)), (int) (rectF6.top - hm.N(3.0f)), (int) (hm.N(3.0f) + rectF6.right), (int) (hm.N(3.0f) + rectF6.bottom));
                                        lVar2.G0.draw(canvas4);
                                    } else {
                                        chatActivityEnterView.J4.setBounds((int) (rectF6.left - hm.N(3.0f)), (int) (rectF6.top - hm.N(3.0f)), (int) (hm.N(3.0f) + rectF6.right), (int) (hm.N(3.0f) + rectF6.bottom));
                                        chatActivityEnterView.J4.draw(canvas4);
                                        canvas4.drawRoundRect(rectF6, hm.N(18.0f), hm.N(18.0f), paint5);
                                    }
                                }
                                lVar2.E.setBounds((int) rectF6.left, (int) rectF6.top, (int) rectF6.right, (int) rectF6.bottom);
                                lVar2.E.draw(canvas4);
                                canvas4.restore();
                            } else {
                                lVar2 = lVar3;
                                canvas4 = canvas5;
                            }
                            mn mnVar = lVar2.x0;
                            mnVar.getClass();
                            e2 = mnVar.e(false, 0.0f);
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
                                float R12 = (1.0f - (d3 * 0.06f)) * hm.R1(0.6f, 1.0f, e2);
                                canvas4.save();
                                canvas4.scale(R12, R12, rectF5.centerX(), rectF5.centerY());
                                float f62 = e2 * 255.0f;
                                int i15 = (int) f62;
                                jm0 jm0Var5 = lVar2.s0;
                                if (jm0Var5 != null) {
                                    jm0Var5.setBounds((int) (rectF5.left - hm.N(3.0f)), (int) (rectF5.top - hm.N(3.0f)), (int) (hm.N(3.0f) + rectF5.right), (int) (hm.N(3.0f) + rectF5.bottom));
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
                                    paint11.setStrokeWidth(hm.N(1.66f));
                                    paint11.setStrokeCap(Paint.Cap.ROUND);
                                    paint11.setStrokeJoin(Paint.Join.ROUND);
                                    paint11.setColor(paint3.getColor());
                                    paint11.setAlpha((int) ((1.0f - d2) * Color.alpha(paint3.getColor()) * e2));
                                    canvas4.save();
                                    float R13 = hm.R1(1.0f, 0.6f, d2);
                                    canvas4.scale(R13, R13, centerX3, centerY3);
                                    float N6 = hm.N(3.6f) + centerX3;
                                    float N7 = centerY3 - hm.N(5.85f);
                                    float N8 = hm.N(5.85f) + centerY3;
                                    float N9 = hm.N(4.3f);
                                    canvas4.drawLine(N6 - N9, N8, N6, N7, paint11);
                                    canvas.drawLine(N6, N7, N6 + N9, N8, paint11);
                                    float f63 = N9 * 0.6f;
                                    canvas.drawLine(N6 - f63, hm.N(1.9f) + centerY3, N6 + f63, hm.N(1.9f) + centerY3, paint11);
                                    float N10 = centerY3 - hm.N(0.6f);
                                    float N11 = centerX3 - hm.N(2.6f);
                                    canvas.drawLine(centerX3 - hm.N(9.4f), N10, N11, N10, paint11);
                                    canvas.drawLine(N11 - hm.N(2.6f), N10 - hm.N(2.6f), N11, N10, paint11);
                                    canvas4 = canvas;
                                    canvas4.drawLine(N11 - hm.N(2.6f), hm.N(2.6f) + N10, N11, N10, paint11);
                                    canvas4.restore();
                                }
                                if (d2 > 0.0f) {
                                    float R14 = hm.R1(0.6f, 1.0f, d2) * 0.9285f;
                                    int intrinsicWidth = (int) ((drawable3.getIntrinsicWidth() / f19) * R14);
                                    int intrinsicHeight = (int) ((drawable3.getIntrinsicHeight() / f19) * R14);
                                    int i16 = (int) centerX3;
                                    int i17 = (int) centerY3;
                                    drawable3.setBounds(i16 - intrinsicWidth, i17 - intrinsicHeight, i16 + intrinsicWidth, i17 + intrinsicHeight);
                                    drawable3.setAlpha((int) (f62 * d2));
                                    drawable3.draw(canvas4);
                                    drawable3.setAlpha(op7.d4);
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
                    i3 = Utilities.i(ow6.d(z2 ? f8 : -1.0f, min, 240.0f, chatActivityEnterView.f5), f8, 0.0f);
                    chatActivityEnterView.f5 = i3;
                    chatActivityEnterView.e5 = yqb.B(i3, 2.0f, 3.0f, i3 * i3);
                    if (i3 > 0.0f) {
                        invalidate();
                    }
                    float N12 = hm.N(72.0f);
                    float A3 = te4.A(1.0f, f44, hm.N(24.0f) * f12, N12 * f44);
                    float f462 = chatActivityEnterView.e5;
                    float A22 = te4.A(1.0f, f462, N12, A3);
                    if (A22 > N12) {
                    }
                    float f482 = 1.0f - d;
                    float f492 = 1.0f - f13;
                    float f502 = chatActivityEnterView.W4 * f482 * f492 * f462;
                    float f512 = measuredWidth;
                    float f522 = f35 + f47;
                    canvas.scale(f502, f502, f512, f522);
                    float f532 = f36 + f47;
                    float f542 = f532 + f7;
                    rectF7.set(f512 - hm.N(18.0f), f532, hm.N(18.0f) + f512, f542);
                    z3 = this.E0;
                    Paint paint72 = this.r;
                    if (z3) {
                    }
                    chatActivityEnterView.G4.set(rectF);
                    RectF rectF82 = chatActivityEnterView.G4;
                    float centerX4 = rectF82.centerX();
                    float centerY4 = rectF82.centerY();
                    rectF82.left = hm.R1(centerX4, rectF82.left, f502);
                    rectF82.right = hm.R1(centerX4, rectF82.right, f502);
                    rectF82.top = hm.R1(centerY4, rectF82.top, f502);
                    rectF82.bottom = hm.R1(centerY4, rectF82.bottom, f502);
                    c02Var = lVar.a;
                    if (c02Var != null) {
                    }
                    float f552 = 1.0f - f4;
                    float f562 = f17;
                    rectF.set((f14 - hm.N(6.0f)) - (hm.N(f17) * f552), f522 - (hm.N(f17) * f552), bq1.e(f562, f552, hm.L(6.0f) + i4), bq1.e(f562, f552, f522 + hm.L(12.0f)));
                    float f572 = rectF.bottom;
                    float centerX22 = rectF.centerX();
                    float centerY22 = rectF.centerY();
                    canvas2.save();
                    float i112 = Utilities.i(Math.max(chatActivityEnterView.d5, chatActivityEnterView.U6) * f562, 1.0f, 0.0f);
                    Paint paint82 = lVar.s;
                    int alpha3 = paint82.getAlpha();
                    if (chatActivityEnterView.z7) {
                    }
                    if (paint != null) {
                    }
                    int i122 = saveLayerAlpha;
                    Paint paint102 = lVar.w;
                    paint102.setAlpha(op7.d4);
                    paint3.setAlpha(op7.d4);
                    float f582 = f24 - L4;
                    canvas3.translate(0.0f, hm.N(f19) * f582);
                    canvas3.rotate(f37, f23, f21);
                    interpolation = r53.j.getInterpolation(Utilities.i(f4, f24, 0.0f));
                    i6 = Utilities.i(interpolation / f16, f24, 0.0f);
                    float interpolation42 = r53.g.getInterpolation(Utilities.i((interpolation - 0.3f) / 0.7f, f24, 0.0f));
                    float i132 = f24 - Utilities.i((interpolation - 0.15f) / 0.7f, f24, 0.0f);
                    if (interpolation < f24) {
                    }
                    f25 = L4;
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
                    float L52 = (hm.L(38.0f) * d) + hm.R1(f22, lVar32.getMeasuredHeight() - hm.L(118.0f), Math.max(chatActivityEnterView.a5, Math.min(f20, chatActivityEnterView.e5))) + f602;
                    rectF4.set(f14 - hm.N(18.0f), L52, hm.N(18.0f) + f14, L52 + f7);
                    xz1 xz1Var2 = chatActivityEnterView.O3;
                    if (xz1Var2 == null) {
                    }
                    chatActivityEnterView.Q = z4;
                    if (z4) {
                    }
                    mn mnVar2 = lVar2.x0;
                    mnVar2.getClass();
                    e2 = mnVar2.e(false, 0.0f);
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
                f7 = L;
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
                canvas.clipRect(0.0f, 0.0f, measuredWidth22, (measuredHeight22 + i2) - chatActivityEnterView.Y7);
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
                i3 = Utilities.i(ow6.d(z2 ? f8 : -1.0f, min2, 240.0f, chatActivityEnterView.f5), f8, 0.0f);
                chatActivityEnterView.f5 = i3;
                chatActivityEnterView.e5 = yqb.B(i3, 2.0f, 3.0f, i3 * i3);
                if (i3 > 0.0f) {
                }
                float N122 = hm.N(72.0f);
                float A32 = te4.A(1.0f, f44, hm.N(24.0f) * f12, N122 * f44);
                float f4622 = chatActivityEnterView.e5;
                float A222 = te4.A(1.0f, f4622, N122, A32);
                if (A222 > N122) {
                }
                float f4822 = 1.0f - d4;
                float f4922 = 1.0f - f13;
                float f5022 = chatActivityEnterView.W4 * f4822 * f4922 * f4622;
                float f5122 = measuredWidth;
                float f5222 = f35 + f47;
                canvas.scale(f5022, f5022, f5122, f5222);
                float f5322 = f36 + f47;
                float f5422 = f5322 + f7;
                rectF7.set(f5122 - hm.N(18.0f), f5322, hm.N(18.0f) + f5122, f5422);
                z3 = this.E0;
                Paint paint722 = this.r;
                if (z3) {
                }
                chatActivityEnterView.G4.set(rectF);
                RectF rectF822 = chatActivityEnterView.G4;
                float centerX42 = rectF822.centerX();
                float centerY42 = rectF822.centerY();
                rectF822.left = hm.R1(centerX42, rectF822.left, f5022);
                rectF822.right = hm.R1(centerX42, rectF822.right, f5022);
                rectF822.top = hm.R1(centerY42, rectF822.top, f5022);
                rectF822.bottom = hm.R1(centerY42, rectF822.bottom, f5022);
                c02Var = lVar.a;
                if (c02Var != null) {
                }
                float f5522 = 1.0f - f4;
                float f5622 = f17;
                rectF.set((f14 - hm.N(6.0f)) - (hm.N(f17) * f5522), f5222 - (hm.N(f17) * f5522), bq1.e(f5622, f5522, hm.L(6.0f) + i4), bq1.e(f5622, f5522, f5222 + hm.L(12.0f)));
                float f5722 = rectF.bottom;
                float centerX222 = rectF.centerX();
                float centerY222 = rectF.centerY();
                canvas2.save();
                float i1122 = Utilities.i(Math.max(chatActivityEnterView.d5, chatActivityEnterView.U6) * f5622, 1.0f, 0.0f);
                Paint paint822 = lVar.s;
                int alpha32 = paint822.getAlpha();
                if (chatActivityEnterView.z7) {
                }
                if (paint != null) {
                }
                int i1222 = saveLayerAlpha;
                Paint paint1022 = lVar.w;
                paint1022.setAlpha(op7.d4);
                paint3.setAlpha(op7.d4);
                float f5822 = f24 - L4;
                canvas3.translate(0.0f, hm.N(f19) * f5822);
                canvas3.rotate(f37, f23, f21);
                interpolation = r53.j.getInterpolation(Utilities.i(f4, f24, 0.0f));
                i6 = Utilities.i(interpolation / f16, f24, 0.0f);
                float interpolation422 = r53.g.getInterpolation(Utilities.i((interpolation - 0.3f) / 0.7f, f24, 0.0f));
                float i1322 = f24 - Utilities.i((interpolation - 0.15f) / 0.7f, f24, 0.0f);
                if (interpolation < f24) {
                }
                f25 = L4;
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
                float L522 = (hm.L(38.0f) * d4) + hm.R1(f22, lVar322.getMeasuredHeight() - hm.L(118.0f), Math.max(chatActivityEnterView.a5, Math.min(f20, chatActivityEnterView.e5))) + f6022;
                rectF4.set(f14 - hm.N(18.0f), L522, hm.N(18.0f) + f14, L522 + f7);
                xz1 xz1Var22 = chatActivityEnterView.O3;
                if (xz1Var22 == null) {
                }
                chatActivityEnterView.Q = z4;
                if (z4) {
                }
                mn mnVar22 = lVar2.x0;
                mnVar22.getClass();
                e2 = mnVar22.e(false, 0.0f);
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
        int L = hm.L(250.0f);
        if (this.I != size) {
            this.I = size;
            StaticLayout staticLayout = new StaticLayout(this.e, this.n, hm.L(220.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(L, TLObject.FLAG_30));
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
                    chatActivityEnterView.e2(!chatActivityEnterView.T1, true);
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
                RectF rectF3 = hm.P;
                rectF3.set(rectF);
                rectF3.inset(-hm.L(10.0f), -hm.L(10.0f));
                this.V0 = !rectF.isEmpty() && rectF3.contains((float) x, (float) y);
            }
            if (chatActivityEnterView.Q && chatActivityEnterView.C2 != null && chatActivityEnterView.b5 > 0.1f) {
                this.U0 = rectF2.contains(x, y);
            }
        } else if (motionEvent.getAction() == 1) {
            RectF rectF4 = hm.P;
            rectF4.set(rectF);
            rectF4.inset(-hm.L(10.0f), -hm.L(10.0f));
            if (this.V0 && rectF4.contains(x, y)) {
                if (chatActivityEnterView.l1 && !chatActivityEnterView.d1) {
                    this.U0 = false;
                    this.V0 = false;
                    if (chatActivityEnterView.u3) {
                        if (chatActivityEnterView.T6) {
                            chatActivityEnterView.q0(false, true);
                            chatActivityEnterView.D0().M(true);
                        } else {
                            ty1 ty1Var = chatActivityEnterView.F0;
                            if (ty1Var == null || ty1Var.length() == 0) {
                                chatActivityEnterView.o0();
                                return true;
                            }
                            chatActivityEnterView.q0(true, true);
                            io3 io3Var = chatActivityEnterView.j1;
                            if (io3Var != null && io3Var.p0 && io3Var.r == 1) {
                                io3Var.w();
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
                    zo1 zo1Var = new zo1(this, (byte) 18);
                    c02 c02Var = this.a;
                    if (c02Var != null && c02Var.W) {
                        f();
                    }
                    if (chatActivityEnterView.J1) {
                        chatActivityEnterView.e2(false, false);
                        hm.r(chatActivityEnterView.W1);
                        chatActivityEnterView.X1(true);
                    }
                    m89 m89Var = chatActivityEnterView.i1;
                    if (m89Var != null) {
                        m89Var.setPlaying(false);
                    }
                    if (!MediaController.z().J() || (chatActivityEnterView.i1.getAudioLeft() <= 0.01f && chatActivityEnterView.i1.getAudioRight() >= 0.99f)) {
                        zo1Var.run();
                    } else {
                        zy1 zy1Var = new zy1(this, zo1Var, (byte) 4);
                        if (ye7.f1().getBoolean("trimvoicehint", true)) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.K4, getContext());
                            String M0 = nd6.M0(2131746043, null);
                            ie ieVar = alertDialog$Builder.a;
                            ieVar.S = M0;
                            ieVar.U = nd6.M0(2131746044, null);
                            alertDialog$Builder.j(nd6.M0(2131747526, null), new yc1((Object) zy1Var, (byte) 17));
                            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                            alertDialog$Builder.o();
                        } else {
                            zy1Var.run();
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
                iu6 d0 = iu6.d0(chatActivityEnterView.R);
                long j = chatActivityEnterView.F3;
                zv1 zv1Var = chatActivityEnterView.E3;
                d0.h2(j, (zv1Var == null || !zv1Var.x4) ? 0L : zv1Var.c(), chatActivityEnterView.P);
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

    public void setBlurredBackgroundFactory(lm0 lm0Var) {
        this.E0 = true;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        chatActivityEnterView.K1 = lm0Var;
        cm0 cm0Var = this.D0;
        if (cm0Var == null) {
            cm0Var = new cm0(brb.Re, chatActivityEnterView.K4);
            this.D0 = cm0Var;
        }
        jm0 c = lm0Var.c(this, cm0Var, false);
        this.F0 = c;
        c.s(hm.L(18.0f));
        this.F0.r(hm.L(3.0f));
        jm0 c2 = lm0Var.c(this, this.D0, false);
        this.G0 = c2;
        c2.s(hm.L(18.0f));
        this.G0.r(hm.L(3.0f));
        jm0 c3 = lm0Var.c(this, this.D0, false);
        this.s0 = c3;
        c3.s(hm.L(18.0f));
        this.s0.r(hm.L(3.0f));
        jm0 c4 = lm0Var.c(this, this.D0, false);
        this.R = c4;
        c4.s(hm.L(18.0f));
        jm0 jm0Var = this.R;
        jm0Var.X = 0.0f;
        jm0Var.r(hm.L(3.0f));
        this.H0 = false;
        updateColors();
    }

    @Override // tqb
    public final void updateColors() {
        TextPaint textPaint;
        Drawable drawable;
        Drawable drawable2;
        int i;
        qc1 qc1Var = this.E;
        if (qc1Var == null || (textPaint = this.n) == null || (drawable = this.F) == null || (drawable2 = this.G) == null) {
            return;
        }
        cm0 cm0Var = this.D0;
        if (cm0Var != null) {
            cm0Var.d();
        }
        jm0 jm0Var = this.F0;
        if (jm0Var != null) {
            jm0Var.updateColors();
        }
        jm0 jm0Var2 = this.G0;
        if (jm0Var2 != null) {
            jm0Var2.updateColors();
        }
        jm0 jm0Var3 = this.s0;
        if (jm0Var3 != null) {
            jm0Var3.updateColors();
        }
        jm0 jm0Var4 = this.R;
        if (jm0Var4 != null) {
            jm0Var4.updateColors();
        }
        int i2 = this.E0 ? brb.Nl : brb.Qe;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        qc1Var.g(chatActivityEnterView.J0(i2), chatActivityEnterView.J0(brb.Uf), -1);
        textPaint.setColor(chatActivityEnterView.J0(brb.gg));
        ShapeDrawable shapeDrawable = this.c;
        if (shapeDrawable != null) {
            i = brb.hg;
            brb.A1(chatActivityEnterView.J0(i), shapeDrawable);
        } else {
            int L = hm.L(5.0f);
            i = brb.hg;
            this.c = brb.b0(L, chatActivityEnterView.J0(i));
        }
        int J0 = chatActivityEnterView.J0(i);
        Drawable drawable3 = this.d;
        if (drawable3 != null && J0 != this.R0) {
            this.R0 = J0;
            drawable3.setColorFilter(new PorterDuffColorFilter(J0, PorterDuff.Mode.SRC_IN));
        }
        this.r.setColor(chatActivityEnterView.J0(brb.Re));
        this.s.setColor(chatActivityEnterView.J0(this.E0 ? brb.Nl : brb.Qe));
        this.w.setColor(chatActivityEnterView.J0(this.E0 ? brb.Nl : brb.Qe));
        int J02 = chatActivityEnterView.J0(this.E0 ? brb.Nl : brb.Qe);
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

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
