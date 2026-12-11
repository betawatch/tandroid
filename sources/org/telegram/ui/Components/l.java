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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class l extends FrameLayout implements bwb {
    public int A0;
    public final int[] B0;
    public final int[] C0;
    public km0 D0;
    public final zc1 E;
    public boolean E0;
    public final Drawable F;
    public rm0 F0;
    public final Drawable G;
    public rm0 G0;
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
    public final fn P;
    public final rm0[] P0;
    public final RectF Q;
    public final hm7 Q0;
    public rm0 R;
    public int R0;
    public final Paint S;
    public int S0;
    public final Paint T;
    public boolean T0;
    public final Paint U;
    public boolean U0;
    public final fn V;
    public boolean V0;
    public final fn W;
    public final /* synthetic */ ChatActivityEnterView W0;
    public k02 a;
    public final fn a0;
    public k02 b;
    public final fn b0;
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
    public final fn h0;
    public final fn i0;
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
    public rm0 s0;
    public final RectF t0;
    public final Paint u0;
    private final Path v0;
    public final Paint w;
    private final Path w0;
    Path x;
    public final fn x0;
    public final Paint y;
    public final fn y0;
    public final fn z0;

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
        r63 r63Var = r63.h;
        this.P = new fn(this, 0L, 350L, r63Var);
        this.Q = new RectF();
        this.S = new Paint(1);
        this.T = new Paint(1);
        this.U = new Paint(1);
        this.V = new fn(this, 0L, 320L, r63Var);
        this.W = new fn(this, 0L, 260L, r63.k);
        this.a0 = new fn(this, 0L, 60L, r63Var);
        this.b0 = new fn(this, 0L, 180L, r63Var);
        this.d0 = new Path();
        this.e0 = new Path();
        this.f0 = new Path();
        this.g0 = new Paint(1);
        this.h0 = new fn(this, 0L, 220L, r63Var);
        this.i0 = new fn(this, 0L, 220L, r63Var);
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
        this.x0 = new fn(this, 0L, 380L, r63Var);
        this.y0 = new fn(this, 0L, 300L, r63Var);
        this.z0 = new fn(this, 0L, 180L, r63Var);
        this.A0 = -1;
        this.B0 = new int[2];
        this.C0 = new int[2];
        this.J0 = new Paint(1);
        this.K0 = new Paint(1);
        this.L0 = new Paint(1);
        this.M0 = new Path();
        this.N0 = new Matrix();
        this.O0 = new RectF();
        this.P0 = new rm0[3];
        this.Q0 = new hm7((byte) 15);
        k kVar = new k(this, this);
        this.H = kVar;
        qpc.l(this, kVar);
        zc1 zc1Var = new zc1(5);
        this.E = zc1Var;
        zc1Var.setCallback(this);
        zc1Var.p = true;
        zc1Var.f(1, chatActivityEnterView.P, false);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(am.O(1.7f));
        Drawable drawable = getResources().getDrawable(R.drawable.lock_round_shadow);
        chatActivityEnterView.J4 = drawable;
        hxb.x(this, drawable, jwb.Se, chatActivityEnterView.K4, PorterDuff.Mode.MULTIPLY);
        this.c = jwb.b0(am.M(5.0f), chatActivityEnterView.I0(jwb.hg));
        textPaint.setTextSize(am.M(14.0f));
        this.d = context.getDrawable(R.drawable.tooltip_arrow);
        this.e = jh6.M0(2131744962, "SlideUpToLock");
        float M = am.M(3.0f);
        float M2 = am.M(3.0f);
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
        paint.setStrokeWidth(am.O(1.6f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        int i = jwb.d6;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        paint.setColor(am.B(chatActivityEnterView.I0(i)) < 0.5f ? this.s.getColor() : chatActivityEnterView.I0(jwb.eg));
        paint.setAlpha((int) (Color.alpha(r4) * f));
    }

    public final void a() {
        if (this.d0.isEmpty()) {
            float O = am.O(0.3f);
            float O2 = am.O(3.9f) + O;
            float f = -am.O(6.2f);
            float O3 = am.O(6.2f);
            float O4 = am.O(4.6f);
            Path path = this.d0;
            path.moveTo(O2 - O4, O3);
            path.lineTo(O2, f);
            path.lineTo(O2 + O4, O3);
            float f2 = O4 * 0.6f;
            path.moveTo(O2 - f2, am.O(2.1f));
            path.lineTo(O2 + f2, am.O(2.1f));
            float f3 = -am.O(0.6f);
            float O5 = O - am.O(2.6f);
            Path path2 = this.e0;
            path2.moveTo(O - am.O(9.2f), f3);
            path2.lineTo(O5, f3);
            path2.moveTo(O5 - am.O(3.2f), f3 - am.O(4.0f));
            path2.lineTo(O5, f3);
            path2.lineTo(O5 - am.O(3.2f), am.O(4.0f) + f3);
            this.f0.moveTo(-am.O(5.0f), am.O(4.0f));
            this.f0.lineTo(0.0f, 0.0f);
            this.f0.lineTo(am.O(5.0f), am.O(4.0f));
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
        int F1;
        ChatActivityEnterView chatActivityEnterView;
        int i3;
        int i4;
        boolean z2;
        float i5;
        ChatActivityEnterView chatActivityEnterView2 = this.W0;
        float max = Math.max(0.0f, f3) * this.V.d(chatActivityEnterView2.t0() && !chatActivityEnterView2.i5 && chatActivityEnterView2.d5 == 0.0f && chatActivityEnterView2.u3 && !chatActivityEnterView2.j5);
        RectF rectF2 = this.Q;
        if (max <= 0.01f) {
            rectF2.setEmpty();
            return;
        }
        a();
        fn fnVar = this.W;
        fnVar.getClass();
        float max2 = Math.max(fnVar.e(false, 0.0f), this.b0.d(this.c0));
        float max3 = Math.max(this.a0.e(false, chatActivityEnterView2.w1), this.c0 ? 1.0f : 0.0f);
        float M = am.M(36.0f);
        float f18 = M / 2.0f;
        float U1 = am.U1(am.M(64.0f), M, max3);
        float M2 = am.M(79.0f);
        float M3 = ((am.M(64.0f) - U1) / 2.0f) * 0.70710677f;
        float round = Math.round(f - M2) - M3;
        float round2 = Math.round(((f2 + am.M(170.0f)) - M2) + f4) - M3;
        float f19 = U1 / 2.0f;
        float f20 = round2 - f19;
        float f21 = round2 + f19;
        rectF2.set(round - f19, f20, round + f19, f21);
        float max4 = ((Math.max(0.0f, max2) * 0.08f) + (0.04f * max3) + 1.0f) * ((0.4f * max) + 0.6f);
        canvas.save();
        float M4 = f2 + am.M(170.0f) + f4;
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
            i = canvas2.saveLayerAlpha(round - U1, round2 - U1, am.M(30.0f) + f, am.M(30.0f) + M4, (int) (max * 255.0f));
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
        canvas2.scale(f11, f11, am.U1(f9, f, f12), am.U1(f10, f5, f12));
        int I0 = chatActivityEnterView2.I0(jwb.Pe);
        if (max2 > f7) {
            float f22 = U1 * 0.95f;
            RadialGradient radialGradient = new RadialGradient(f9, f10, f22, new int[]{jwb.r1(0.5f, I0), jwb.r1(0.16f, I0), 0}, new float[]{0.3f, 0.62f, 1.0f}, Shader.TileMode.CLAMP);
            Paint paint = this.T;
            paint.setShader(radialGradient);
            paint.setAlpha((int) (Math.min(1.0f, max2) * 255.0f));
            canvas2.drawCircle(f9, f10, f22, paint);
        }
        boolean z3 = am.B(chatActivityEnterView2.I0(jwb.d6)) < 0.5f;
        RectF rectF3 = am.P;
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
            F1 = this.I0;
        } else {
            km0 km0Var = this.D0;
            F1 = km0Var != null ? km0Var.F1() : 0;
        }
        if (this.E0 || Color.alpha(F1) <= 0) {
            chatActivityEnterView = chatActivityEnterView2;
            i3 = I0;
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
            i3 = I0;
            paint2.setShadowLayer(am.O(1.0f), 0.0f, am.O(0.33333334f), F1);
            canvas3.drawPath(this.l0, paint2);
        }
        canvas3.save();
        canvas3.rotate(-45.0f, f14, f13);
        rectF.set(f23, f16, f15, f21);
        if (!this.E0) {
            rm0 rm0Var = this.R;
            if (rm0Var != null) {
                rm0Var.setBounds((int) (rectF.left - am.O(3.0f)), (int) (rectF.top - am.O(3.0f)), (int) (am.O(3.0f) + rectF.right), (int) (am.O(3.0f) + rectF.bottom));
                this.R.setAlpha(ru7.d4);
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
        paint4.setStrokeWidth(am.O(0.66f));
        paint4.setColor(z ? 654311423 : 436207616);
        paint4.setAlpha((int) ((1.0f - i6) * Color.alpha(paint4.getColor())));
        rectF.inset(am.O(0.33f), am.O(0.33f));
        canvas3.drawRoundRect(rectF, f17, f17, paint4);
        canvas3.restore();
        float f27 = f19 - f17;
        Paint paint5 = this.U;
        paint5.setStyle(style);
        paint5.setStrokeWidth(am.O(1.9f));
        paint5.setStrokeCap(Paint.Cap.ROUND);
        paint5.setStrokeJoin(Paint.Join.ROUND);
        paint5.setColor(vo2.f(i6, this.s.getColor(), -1));
        canvas3.save();
        canvas3.translate(((f27 - am.O(2.0f)) * (-0.70710677f)) + f14, ((f27 - am.O(2.0f)) * (-0.70710677f)) + f13);
        canvas3.drawPath(this.d0, paint5);
        fn fnVar2 = this.i0;
        float f28 = f8 * 1.4f;
        float O = am.O(1.5f) * (1.0f - Utilities.i(f28, 1.0f, 0.0f)) * fnVar2.c;
        float g = (g() + 1.0f) / 2.0f;
        canvas3.translate((3.0f - (g * 2.0f)) * g * g * O, 0.0f);
        paint5.setStrokeWidth(am.O(1.6f));
        canvas3.drawPath(this.e0, paint5);
        paint5.setStrokeWidth(am.O(1.9f));
        canvas3.restore();
        if (!this.c0) {
            ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView;
            if (chatActivityEnterView3.u3 && !chatActivityEnterView3.j5) {
                z2 = true;
                i5 = (1.0f - Utilities.i(f28, 1.0f, 0.0f)) * fnVar2.d(z2);
                if (i5 > f7) {
                    setupHintPaint(i5);
                    float g2 = (g() * am.O(2.5f)) + (-(f27 - am.O(3.0f)));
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
        i5 = (1.0f - Utilities.i(f28, 1.0f, 0.0f)) * fnVar2.d(z2);
        if (i5 > f7) {
        }
        if (i4 >= 0) {
        }
        canvas3.restore();
        invalidate();
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, rm0 rm0Var) {
        byte b;
        int i = jwb.d6;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        boolean z = am.B(chatActivityEnterView.I0(i)) < 0.5f;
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
        dwc dwcVar = chatActivityEnterView.r1;
        if (dwcVar == null || (!((b = dwcVar.c) == 2 || b == 3) || dwcVar.K)) {
            paint.setShadowLayer(am.O(8.0f), 0.0f, am.O(2.0f), jwb.r1((z ? 0.4f : 0.16f) * 1.0f, -16777216));
        } else {
            paint.setShadowLayer(am.O(1.2f), 0.0f, 0.0f, jwb.r1((z ? 0.36f : 0.12f) * 1.0f, -16777216));
        }
        canvas.drawPath(this.M0, paint);
        canvas.restore();
        canvas.save();
        canvas.clipPath(this.M0);
        if (rm0Var != null) {
            Path path2 = this.M0;
            RectF rectF2 = this.O0;
            path2.computeBounds(rectF2, true);
            rm0Var.setBounds(((int) rectF2.left) - am.M(3.0f), ((int) rectF2.top) - am.M(3.0f), am.M(3.0f) + ((int) rectF2.right), am.M(3.0f) + ((int) rectF2.bottom));
            rm0Var.setAlpha(ru7.d4);
            rm0Var.draw(canvas);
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
        paint3.setStrokeWidth(Math.max(1.0f, am.O(0.5f)));
        paint3.setColor(z ? 620756991 : 385875968);
        paint3.setAlpha((int) (Color.alpha(paint3.getColor()) * 1.0f));
        canvas.drawPath(this.M0, paint3);
    }

    public final void d(Canvas canvas) {
        ChatActivityEnterView chatActivityEnterView = this.W0;
        Paint paint = chatActivityEnterView.q7 ? chatActivityEnterView.o7 : null;
        Path path = this.f0;
        Paint paint2 = this.g0;
        if (paint == null) {
            canvas.drawPath(path, paint2);
            return;
        }
        RectF rectF = this.r0;
        path.computeBounds(rectF, true);
        rectF.inset(-am.M(3.0f), -am.M(3.0f));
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

    public final rm0 e(int i) {
        tm0 tm0Var = this.W0.K1;
        if (tm0Var == null) {
            return null;
        }
        rm0[] rm0VarArr = this.P0;
        if (rm0VarArr[i] == null) {
            rm0 c = tm0Var.c(this, this.Q0, false);
            rm0VarArr[i] = c;
            c.s(0.0f);
            rm0VarArr[i].Z = 0.0f;
        }
        return rm0VarArr[i];
    }

    public final void f() {
        k02 k02Var = this.a;
        if (k02Var != null) {
            k02Var.r0 = new f02(this, k02Var, (byte) 0);
            k02Var.f(true);
            this.a = null;
        }
        k02 k02Var2 = this.b;
        if (k02Var2 != null) {
            k02Var2.r0 = new f02(this, k02Var2, (byte) 1);
            k02Var2.f(true);
            this.b = null;
        }
    }

    public final int h(float f, float f2) {
        RectF rectF = this.t0;
        if (!rectF.isEmpty() && this.x0.c >= 0.8f) {
            RectF rectF2 = am.P;
            rectF2.set(rectF);
            rectF2.inset(-am.M(6.0f), -am.M(6.0f));
            if (rectF2.contains(f, f2)) {
                return 0;
            }
        }
        return -1;
    }

    public final void i() {
        f();
        k02 k02Var = new k02(getContext());
        this.b = k02Var;
        k02Var.o(1.0f, 0.0f);
        this.b.q(true);
        this.b.n(15.0f, 8.0f, 8.0f, 8.0f);
        ChatActivityEnterView chatActivityEnterView = this.W0;
        boolean z = chatActivityEnterView.d1;
        boolean z2 = chatActivityEnterView.P;
        this.b.u(am.V2(jh6.M0(z ? z2 ? 2131743153 : 2131743154 : z2 ? 2131743081 : 2131743082, null)));
        k02 k02Var2 = this.b;
        k02Var2.h = xl5.a(k02Var2.getText(), this.b.getTextPaint());
        if (chatActivityEnterView.P) {
            k02 k02Var3 = this.b;
            k02Var3.getClass();
            z99 z99Var = new z99(R.raw.fire_on, am.M(34.0f), am.M(34.0f));
            z99Var.start();
            k02Var3.m(z99Var);
        } else {
            li7.e1().edit().putInt("voiceoncehint", li7.e1().getInt("voiceoncehint", 0) + 1).apply();
        }
        addView(this.b, b1f.d(-1, -1.0f, ru7.D1, 0.0f, 0.0f, 54.0f, 58.0f));
        k02 k02Var4 = this.b;
        k02Var4.r0 = new f02(this, k02Var4, (byte) 3);
        k02Var4.w();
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
        float g;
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
        k02 k02Var;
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
        float e;
        RectF rectF5;
        RectF rectF6;
        float f27;
        zx1 zx1Var;
        float f28;
        float B;
        int i8;
        wb2 F0;
        rm0 rm0Var;
        jm0 jm0Var;
        boolean z5 = this.H0;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        if (!z5 && chatActivityEnterView.K1 != null && (F0 = chatActivityEnterView.F0()) != null && (rm0Var = F0.r) != null && (jm0Var = rm0Var.w) != null) {
            rm0 c2 = chatActivityEnterView.K1.c(this, jm0Var, false);
            this.F0 = c2;
            c2.s(am.M(18.0f));
            this.F0.r(am.M(3.0f));
            this.F0.Z = 0.0f;
            rm0 c3 = chatActivityEnterView.K1.c(this, jm0Var, false);
            this.G0 = c3;
            c3.s(am.M(18.0f));
            this.G0.r(am.M(3.0f));
            this.G0.Z = 0.0f;
            rm0 c4 = chatActivityEnterView.K1.c(this, jm0Var, false);
            this.R = c4;
            c4.s(0.0f);
            rm0 rm0Var2 = this.R;
            rm0Var2.Z = 0.0f;
            rm0Var2.r(am.M(3.0f));
            this.I0 = jm0Var.F1();
            this.H0 = true;
        }
        float f29 = chatActivityEnterView.V4;
        float f30 = f29 <= 0.5f ? f29 / 0.5f : f29 <= 0.75f ? 1.0f - (((f29 - 0.5f) / 0.25f) * 0.1f) : (((f29 - 0.75f) / 0.25f) * 0.1f) + 0.9f;
        long currentTimeMillis = System.currentTimeMillis() - this.L;
        this.L = System.currentTimeMillis();
        float f31 = chatActivityEnterView.Z4;
        if (f31 != 10000.0f) {
            float max = Math.max(0.0f, chatActivityEnterView.Y4 - f31);
            float M3 = am.M(5.0f);
            if (max <= M3) {
                f = 0.75f;
                f2 = 0.0f;
            } else {
                f = 0.75f;
                f2 = Math.round(((max - M3) * am.M(57.0f)) / (am.M(57.0f) - M3));
            }
            if (f2 > am.M(57.0f)) {
                f2 = am.M(57.0f);
            }
        } else {
            f = 0.75f;
            f2 = 0.0f;
        }
        int measuredWidth = getMeasuredWidth() - am.N(26.0f);
        float M4 = 1.0f - (f2 / am.M(57.0f));
        float measuredHeight = getMeasuredHeight() - am.M(194.0f);
        if (chatActivityEnterView.j5) {
            M = am.M(36.0f);
            M2 = kq1.g(14.0f, M4, (((1.0f - f30) * am.O(30.0f)) + (am.M(60.0f) + measuredHeight)) - f2);
            g = am.O(2.0f) + (((M / 2.0f) + M2) - am.O(8.0f));
            float f32 = M4 > 0.4f ? 1.0f : M4 / 0.4f;
            float f33 = chatActivityEnterView.b5;
            f3 = xz6.B(1.0f, f32, f33 * 15.0f, (1.0f - M4) * 9.0f * (1.0f - f33));
            f4 = M4;
        } else {
            M = am.M(36.0f) + ((int) (am.M(28.0f) * M4));
            M2 = (((am.M(60.0f) - (am.M(14.0f) * M4)) + measuredHeight) + ((int) ((1.0f - f30) * am.M(30.0f)))) - ((int) f2);
            g = kq1.g(2.0f, M4, am.O(2.0f) + (((M / 2.0f) + M2) - am.O(8.0f))) - (am.O(10.0f) * M4);
            f3 = (1.0f - M4) * 9.0f;
            chatActivityEnterView.b5 = 0.0f;
            f4 = 0.0f;
        }
        float f34 = g;
        float f35 = M2;
        float f36 = f3;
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
                float f37 = chatActivityEnterView.U4;
                if (z7) {
                    i8 = i;
                    if (f37 != 1.0f) {
                        float f38 = (j / 150.0f) + f37;
                        chatActivityEnterView.U4 = f38;
                        if (f38 >= 1.0f) {
                            chatActivityEnterView.U4 = 1.0f;
                            boolean z8 = uma.a;
                            SharedPreferences.Editor edit = li7.e1().edit();
                            int i9 = uma.N + 1;
                            uma.N = i9;
                            edit.putInt("lockRecordAudioVideoHint", i9);
                            edit.apply();
                        }
                    }
                } else {
                    i8 = i;
                    float f39 = f37 - (j / 150.0f);
                    chatActivityEnterView.U4 = f39;
                    if (f39 < 0.0f) {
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
                    canvas.translate((getMeasuredWidth() - this.h) - am.M(44.0f), am.O(16.0f) + measuredHeight);
                    f6 = measuredHeight;
                    f7 = M;
                    this.c.setBounds(-am.M(8.0f), -am.M(2.0f), (int) (this.h + am.M(36.0f)), (int) (am.O(4.0f) + this.f.getHeight()));
                    this.c.draw(canvas);
                    this.f.draw(canvas);
                    canvas.restore();
                    canvas.save();
                    canvas.translate(getMeasuredWidth() - am.M(26.0f), ((this.f.getHeight() / 2.0f) + (am.O(17.0f) + f6)) - (am.O(3.0f) * chatActivityEnterView.c5));
                    this.x.reset();
                    this.x.setLastPoint(-am.O(5.0f), am.O(4.0f));
                    this.x.lineTo(0.0f, 0.0f);
                    this.x.lineTo(am.O(5.0f), am.O(4.0f));
                    Paint paint6 = this.y;
                    paint6.setColor(-1);
                    paint6.setAlpha(i10);
                    paint6.setStyle(Paint.Style.STROKE);
                    paint6.setStrokeCap(Paint.Cap.ROUND);
                    paint6.setStrokeJoin(Paint.Join.ROUND);
                    paint6.setStrokeWidth(am.O(1.5f));
                    canvas.drawPath(this.x, paint6);
                    canvas.restore();
                    canvas.save();
                    drawable2.setBounds(measuredWidth - (drawable2.getIntrinsicWidth() / 2), (int) (am.O(20.0f) + this.f.getHeight() + f6), kq1.x(i8, measuredWidth, drawable2), drawable2.getIntrinsicHeight() + ((int) (am.O(20.0f) + this.f.getHeight() + f6)));
                    drawable2.draw(canvas);
                    canvas.restore();
                    float d = this.P.d(!chatActivityEnterView.d1 && chatActivityEnterView.X1 >= 59000);
                    f9 = chatActivityEnterView.d5;
                    if (f9 != 0.0f || chatActivityEnterView.i1 == null) {
                        f10 = chatActivityEnterView.a5;
                        if (f10 == 0.0f) {
                            float f40 = f10 > 0.6f ? f8 : f10 / 0.6f;
                            if (!chatActivityEnterView.h0) {
                                f10 = ku2.B(f10, 0.6f, 0.4f, 0.0f);
                            }
                            r63 r63Var = r63.j;
                            float interpolation2 = r63Var.getInterpolation(f40);
                            f11 = r63Var.getInterpolation(f10);
                            f12 = interpolation2;
                        } else {
                            f11 = 0.0f;
                            f12 = 0.0f;
                        }
                    } else {
                        float f41 = f9 > 0.38f ? f8 : f9 / 0.38f;
                        if (f9 > 0.63f) {
                            B = f8;
                            f28 = 0.0f;
                        } else {
                            f28 = 0.0f;
                            B = ku2.B(f9, 0.38f, 0.25f, 0.0f);
                        }
                        r63 r63Var2 = r63.j;
                        float interpolation3 = r63Var2.getInterpolation(f41);
                        r63Var2.getInterpolation(B);
                        f11 = f28;
                        f12 = interpolation3;
                    }
                    if (chatActivityEnterView.l1) {
                        post(new mx1(chatActivityEnterView, (byte) 27));
                    }
                    canvas.save();
                    float measuredWidth2 = getMeasuredWidth();
                    int measuredHeight2 = getMeasuredHeight() - chatActivityEnterView.o2.getMeasuredHeight();
                    if (chatActivityEnterView.J1 || !chatActivityEnterView.a6 || (zx1Var = chatActivityEnterView.f1) == null || zx1Var.getVisibility() != 0) {
                        f13 = f11;
                        i2 = 0;
                    } else {
                        f13 = f11;
                        i2 = j10.d(44.0f, chatActivityEnterView.n2.getMeasuredHeight(), 0);
                    }
                    canvas.clipRect(0.0f, 0.0f, measuredWidth2, (measuredHeight2 + i2) - chatActivityEnterView.P7);
                    float f42 = f8 - chatActivityEnterView.W4;
                    float f43 = f42 == 0.0f ? f42 : f13 != 0.0f ? f13 : 0.0f;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    float min = chatActivityEnterView.h5 != 0 ? Math.min(48.0f, uptimeMillis - r14) : 16.0f;
                    chatActivityEnterView.h5 = uptimeMillis;
                    if (!chatActivityEnterView.i5) {
                        float f44 = chatActivityEnterView.X4;
                        if (f44 >= 0.65f) {
                            if (f44 > f) {
                                chatActivityEnterView.g5 = true;
                            }
                            z = false;
                            z2 = chatActivityEnterView.g5;
                            if (!z2) {
                                chatActivityEnterView.S4 = z;
                            }
                            i3 = Utilities.i(xz6.d(z2 ? f8 : -1.0f, min, 240.0f, chatActivityEnterView.f5), f8, 0.0f);
                            chatActivityEnterView.f5 = i3;
                            chatActivityEnterView.e5 = gwb.B(i3, 2.0f, 3.0f, i3 * i3);
                            if (i3 > 0.0f && i3 < f8) {
                                invalidate();
                            }
                            float O = am.O(72.0f);
                            float A = ah4.A(1.0f, f43, am.O(24.0f) * f12, O * f43);
                            float f45 = chatActivityEnterView.e5;
                            float A2 = ah4.A(1.0f, f45, O, A);
                            float f46 = A2 > O ? O : A2;
                            float f47 = 1.0f - d;
                            float f48 = 1.0f - f13;
                            float f49 = chatActivityEnterView.W4 * f47 * f48 * f45;
                            float f50 = measuredWidth;
                            float f51 = f34 + f46;
                            canvas.scale(f49, f49, f50, f51);
                            float f52 = f35 + f46;
                            float f53 = f52 + f7;
                            rectF7.set(f50 - am.O(18.0f), f52, am.O(18.0f) + f50, f53);
                            z3 = this.E0;
                            Paint paint7 = this.r;
                            if (z3) {
                                i4 = measuredWidth;
                                f14 = f50;
                                f15 = f53;
                                f16 = 0.4f;
                                c = 2;
                                f17 = 2.0f;
                                c(canvas, rectF7, am.O(18.0f), 0.0f, 0.0f, 0.0f, e(0));
                                lVar = this;
                                canvas2 = canvas;
                                rectF = rectF7;
                            } else {
                                rectF = rectF7;
                                f14 = f50;
                                f15 = f53;
                                i4 = measuredWidth;
                                f16 = 0.4f;
                                c = 2;
                                f17 = 2.0f;
                                lVar = this;
                                canvas2 = canvas;
                                rm0 rm0Var3 = lVar.F0;
                                if (rm0Var3 != null) {
                                    rm0Var3.setBounds((int) (rectF.left - am.O(3.0f)), (int) (rectF.top - am.O(3.0f)), (int) (am.O(3.0f) + rectF.right), (int) (am.O(3.0f) + rectF.bottom));
                                    lVar.F0.draw(canvas2);
                                } else {
                                    chatActivityEnterView.J4.setBounds((int) (rectF.left - am.O(3.0f)), (int) (rectF.top - am.O(3.0f)), (int) (am.O(3.0f) + rectF.right), (int) (am.O(3.0f) + rectF.bottom));
                                    chatActivityEnterView.J4.draw(canvas2);
                                    canvas2.drawRoundRect(rectF, am.O(18.0f), am.O(18.0f), paint7);
                                }
                            }
                            chatActivityEnterView.G4.set(rectF);
                            RectF rectF8 = chatActivityEnterView.G4;
                            float centerX = rectF8.centerX();
                            float centerY = rectF8.centerY();
                            rectF8.left = am.U1(centerX, rectF8.left, f49);
                            rectF8.right = am.U1(centerX, rectF8.right, f49);
                            rectF8.top = am.U1(centerY, rectF8.top, f49);
                            rectF8.bottom = am.U1(centerY, rectF8.bottom, f49);
                            k02Var = lVar.a;
                            if (k02Var != null) {
                                k02Var.p(0.0f, rectF.centerY());
                                lVar.a.invalidate();
                            }
                            float f54 = 1.0f - f4;
                            float f55 = f17;
                            rectF.set((f14 - am.O(6.0f)) - (am.O(f17) * f54), f51 - (am.O(f17) * f54), kq1.g(f55, f54, am.M(6.0f) + i4), kq1.g(f55, f54, f51 + am.M(12.0f)));
                            float f56 = rectF.bottom;
                            float centerX2 = rectF.centerX();
                            float centerY2 = rectF.centerY();
                            canvas2.save();
                            float i11 = Utilities.i(Math.max(chatActivityEnterView.d5, chatActivityEnterView.T6) * f55, 1.0f, 0.0f);
                            Paint paint8 = lVar.s;
                            int alpha = paint8.getAlpha();
                            paint = chatActivityEnterView.q7 ? chatActivityEnterView.o7 : null;
                            if (paint != null) {
                                Paint paint9 = lVar.o0;
                                paint9.set(paint);
                                paint9.setAlpha((int) ((alpha / 255.0f) * paint.getAlpha() * (1.0f - i11)));
                                paint2 = paint;
                                f18 = f56;
                                paint3 = paint8;
                                f19 = 2.0f;
                                saveLayerAlpha = canvas.saveLayer(centerX2 - am.M(24.0f), centerY2 - am.M(24.0f), centerX2 + am.M(24.0f), am.M(24.0f) + centerY2, paint9);
                                f20 = f12;
                                f21 = centerY2;
                                canvas3 = canvas;
                                i5 = alpha;
                                f22 = f35;
                                f23 = centerX2;
                                rectF2 = rectF;
                                paint4 = paint7;
                                f24 = 1.0f;
                            } else {
                                paint2 = paint;
                                f18 = f56;
                                f19 = 2.0f;
                                paint3 = paint8;
                                f20 = f12;
                                f21 = centerY2;
                                i5 = alpha;
                                f22 = f35;
                                f23 = centerX2;
                                rectF2 = rectF;
                                canvas3 = canvas;
                                paint4 = paint7;
                                f24 = 1.0f;
                                saveLayerAlpha = canvas3.saveLayerAlpha(centerX2 - am.M(24.0f), centerY2 - am.M(24.0f), centerX2 + am.M(24.0f), centerY2 + am.M(24.0f), (int) ((1.0f - i11) * alpha), 31);
                            }
                            int i12 = saveLayerAlpha;
                            Paint paint10 = lVar.w;
                            paint10.setAlpha(ru7.d4);
                            paint3.setAlpha(ru7.d4);
                            float f57 = f24 - M4;
                            canvas3.translate(0.0f, am.O(f19) * f57);
                            canvas3.rotate(f36, f23, f21);
                            interpolation = r63.j.getInterpolation(Utilities.i(f4, f24, 0.0f));
                            i6 = Utilities.i(interpolation / f16, f24, 0.0f);
                            float interpolation4 = r63.g.getInterpolation(Utilities.i((interpolation - 0.3f) / 0.7f, f24, 0.0f));
                            float i13 = f24 - Utilities.i((interpolation - 0.15f) / 0.7f, f24, 0.0f);
                            if (interpolation < f24 || i13 <= 0.0f) {
                                f25 = M4;
                                rectF3 = rectF2;
                                f26 = 0.0f;
                            } else {
                                RectF rectF9 = am.P;
                                rectF9.set(0.0f, 0.0f, am.O(8.0f), am.O(8.0f));
                                canvas3.save();
                                float g2 = kq1.g(f19, f57, f46 + f18);
                                float measuredWidth3 = lVar.getMeasuredWidth();
                                RectF rectF10 = rectF2;
                                if (f4 > 0.0f) {
                                    g2 = Math.min(g2, am.O(0.5f) + rectF10.top);
                                }
                                canvas3.clipRect(0.0f, 0.0f, measuredWidth3, g2);
                                float O2 = am.O(1.75f) * lVar.n0;
                                float g3 = (g() + 1.0f) / f19;
                                float f58 = (3.0f - (g3 * f19)) * g3 * g3 * O2;
                                canvas3.translate(f14 - am.O(4.0f), ((am.O(f19) * chatActivityEnterView.b5) + kq1.g(11.0f, interpolation, (rectF10.top - am.M(6.0f)) - am.U1(am.O(f19), am.O(1.5f), M4))) - f58);
                                if (f36 > 0.0f) {
                                    canvas3.rotate(f36, am.M(8.0f), am.M(8.0f));
                                }
                                paint10.setAlpha((int) (i13 * 255.0f));
                                rectF3 = rectF10;
                                f25 = M4;
                                canvas3.drawLine(am.O(8.0f), am.O(4.0f), am.O(8.0f), ((1.0f - interpolation) * am.O(4.0f)) + am.O(6.0f) + f58, paint10);
                                canvas.drawArc(rectF9, 0.0f, -180.0f, false, paint10);
                                canvas3 = canvas;
                                canvas3.drawLine(0.0f, am.O(4.0f), 0.0f, j10.x(am.O(4.0f), chatActivityEnterView.b5, f57, am.O(4.0f)), paint10);
                                paint10.setAlpha(ru7.d4);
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
                                    canvas3.drawRoundRect(rectF4, am.O(3.0f), am.O(3.0f), paint5);
                                } else {
                                    paint5 = paint4;
                                    rectF4 = rectF3;
                                    f27 = 3.0f;
                                }
                                float O3 = am.O(1.66f) * interpolation4;
                                float U1 = am.U1(am.O(f27), am.O(1.5f), interpolation);
                                float O4 = am.O(1.5f) * interpolation4;
                                lVar.M.rewind();
                                RectF rectF11 = am.P;
                                rectF11.set(rectF4);
                                rectF11.right = rectF4.centerX() - O3;
                                float[] fArr = lVar.N;
                                fArr[7] = U1;
                                fArr[6] = U1;
                                fArr[1] = U1;
                                fArr[0] = U1;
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
                                fArr2[5] = U1;
                                fArr2[4] = U1;
                                fArr2[3] = U1;
                                fArr2[c] = U1;
                                fArr2[7] = O4;
                                fArr2[6] = O4;
                                fArr2[1] = O4;
                                fArr2[0] = O4;
                                lVar.M.addRoundRect(rectF11, fArr2, direction);
                                canvas3.drawPath(lVar.M, paint3);
                            } else {
                                paint5 = paint4;
                                rectF4 = rectF3;
                                canvas3.drawRoundRect(rectF4, am.O(3.0f), am.O(3.0f), paint3);
                            }
                            if (i6 < 1.0f) {
                                canvas3.drawCircle(rectF4.centerX(), rectF4.centerY(), (1.0f - i6) * am.O(f19), paint2 != null ? lVar.q0 : paint5);
                            }
                            int i14 = i5;
                            paint3.setAlpha(i14);
                            paint10.setAlpha(i14);
                            canvas3.restoreToCount(i12);
                            if (drawable != null) {
                                Rect rect = am.Q;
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
                                canvas3.translate(Math.round(f14), (f15 - am.M(17.0f)) - (g() * am.O(2.5f)));
                                d(canvas);
                                canvas3.restore();
                                lVar.invalidate();
                            }
                            canvas3.restore();
                            canvas3.restore();
                            Canvas canvas5 = canvas3;
                            l lVar3 = lVar;
                            float f59 = f46;
                            lVar3.b(f14, f6, f47 * chatActivityEnterView.W4 * f48 * chatActivityEnterView.e5, f59, canvas5);
                            float M5 = (am.M(38.0f) * d) + am.U1(f22, lVar3.getMeasuredHeight() - am.M(118.0f), Math.max(chatActivityEnterView.a5, Math.min(f20, chatActivityEnterView.e5))) + f59;
                            rectF4.set(f14 - am.O(18.0f), M5, am.O(18.0f) + f14, M5 + f7);
                            e02 e02Var = chatActivityEnterView.O3;
                            z4 = e02Var == null && e02Var.W0() && !chatActivityEnterView.k0();
                            chatActivityEnterView.Q = z4;
                            if (z4) {
                                float O5 = am.O(12.0f);
                                rectF4.set(rectF4.left, (rectF4.top - am.O(36.0f)) - O5, rectF4.right, rectF4.top - O5);
                                k02 k02Var2 = lVar3.b;
                                if (k02Var2 != null) {
                                    k02Var2.p(0.0f, rectF4.centerY());
                                    lVar3.b.invalidate();
                                }
                                lVar3.K.set(rectF4);
                                canvas5.save();
                                float f60 = (1.0f - chatActivityEnterView.a5) * chatActivityEnterView.W4 * chatActivityEnterView.e5 * chatActivityEnterView.b5;
                                canvas5.scale(f60, f60, rectF4.centerX(), rectF4.centerY());
                                if (lVar3.E0) {
                                    rectF6 = rectF4;
                                    lVar3.c(canvas5, rectF6, am.O(18.0f), 0.0f, 0.0f, 0.0f, lVar3.e(1));
                                    lVar2 = lVar3;
                                    canvas4 = canvas5;
                                } else {
                                    lVar2 = lVar3;
                                    canvas4 = canvas5;
                                    rectF6 = rectF4;
                                    rm0 rm0Var4 = lVar2.G0;
                                    if (rm0Var4 != null) {
                                        rm0Var4.setBounds((int) (rectF6.left - am.O(3.0f)), (int) (rectF6.top - am.O(3.0f)), (int) (am.O(3.0f) + rectF6.right), (int) (am.O(3.0f) + rectF6.bottom));
                                        lVar2.G0.draw(canvas4);
                                    } else {
                                        chatActivityEnterView.J4.setBounds((int) (rectF6.left - am.O(3.0f)), (int) (rectF6.top - am.O(3.0f)), (int) (am.O(3.0f) + rectF6.right), (int) (am.O(3.0f) + rectF6.bottom));
                                        chatActivityEnterView.J4.draw(canvas4);
                                        canvas4.drawRoundRect(rectF6, am.O(18.0f), am.O(18.0f), paint5);
                                    }
                                }
                                lVar2.E.setBounds((int) rectF6.left, (int) rectF6.top, (int) rectF6.right, (int) rectF6.bottom);
                                lVar2.E.draw(canvas4);
                                canvas4.restore();
                            } else {
                                lVar2 = lVar3;
                                canvas4 = canvas5;
                            }
                            fn fnVar = lVar2.x0;
                            fnVar.getClass();
                            e = fnVar.e(false, 0.0f);
                            ChatActivityEnterView chatActivityEnterView2 = lVar2.W0;
                            RectF rectF12 = chatActivityEnterView2.G4;
                            float d2 = lVar2.y0.d(chatActivityEnterView2.T1);
                            float d3 = lVar2.z0.d(lVar2.A0 >= 0);
                            rectF5 = lVar2.t0;
                            if (e > 0.0f || rectF12.isEmpty()) {
                                rectF5.setEmpty();
                            } else {
                                float width = rectF12.width();
                                float measuredWidth4 = lVar2.getMeasuredWidth() - rectF12.right;
                                rectF5.set(measuredWidth4, rectF12.top, width + measuredWidth4, rectF12.bottom);
                                float U12 = (1.0f - (d3 * 0.06f)) * am.U1(0.6f, 1.0f, e);
                                canvas4.save();
                                canvas4.scale(U12, U12, rectF5.centerX(), rectF5.centerY());
                                float f61 = e * 255.0f;
                                int i15 = (int) f61;
                                rm0 rm0Var5 = lVar2.s0;
                                if (rm0Var5 != null) {
                                    rm0Var5.setBounds((int) (rectF5.left - am.O(3.0f)), (int) (rectF5.top - am.O(3.0f)), (int) (am.O(3.0f) + rectF5.right), (int) (am.O(3.0f) + rectF5.bottom));
                                    lVar2.s0.setAlpha(i15);
                                    lVar2.s0.draw(canvas4);
                                } else {
                                    int alpha2 = paint5.getAlpha();
                                    paint5.setAlpha((int) (alpha2 * e));
                                    canvas4.drawRoundRect(rectF5, rectF5.width() / f19, rectF5.width() / f19, paint5);
                                    paint5.setAlpha(alpha2);
                                }
                                float centerX3 = rectF5.centerX();
                                float centerY3 = rectF5.centerY();
                                if (d2 < 1.0f) {
                                    Paint.Style style = Paint.Style.STROKE;
                                    Paint paint11 = lVar2.u0;
                                    paint11.setStyle(style);
                                    paint11.setStrokeWidth(am.O(1.66f));
                                    paint11.setStrokeCap(Paint.Cap.ROUND);
                                    paint11.setStrokeJoin(Paint.Join.ROUND);
                                    paint11.setColor(paint3.getColor());
                                    paint11.setAlpha((int) ((1.0f - d2) * Color.alpha(paint3.getColor()) * e));
                                    canvas4.save();
                                    float U13 = am.U1(1.0f, 0.6f, d2);
                                    canvas4.scale(U13, U13, centerX3, centerY3);
                                    float O6 = am.O(3.6f) + centerX3;
                                    float O7 = centerY3 - am.O(5.85f);
                                    float O8 = am.O(5.85f) + centerY3;
                                    float O9 = am.O(4.3f);
                                    canvas4.drawLine(O6 - O9, O8, O6, O7, paint11);
                                    canvas.drawLine(O6, O7, O6 + O9, O8, paint11);
                                    float f62 = O9 * 0.6f;
                                    canvas.drawLine(O6 - f62, am.O(1.9f) + centerY3, O6 + f62, am.O(1.9f) + centerY3, paint11);
                                    float O10 = centerY3 - am.O(0.6f);
                                    float O11 = centerX3 - am.O(2.6f);
                                    canvas.drawLine(centerX3 - am.O(9.4f), O10, O11, O10, paint11);
                                    canvas.drawLine(O11 - am.O(2.6f), O10 - am.O(2.6f), O11, O10, paint11);
                                    canvas4 = canvas;
                                    canvas4.drawLine(O11 - am.O(2.6f), am.O(2.6f) + O10, O11, O10, paint11);
                                    canvas4.restore();
                                }
                                if (d2 > 0.0f) {
                                    float U14 = am.U1(0.6f, 1.0f, d2) * 0.9285f;
                                    int intrinsicWidth = (int) ((drawable3.getIntrinsicWidth() / f19) * U14);
                                    int intrinsicHeight = (int) ((drawable3.getIntrinsicHeight() / f19) * U14);
                                    int i16 = (int) centerX3;
                                    int i17 = (int) centerY3;
                                    drawable3.setBounds(i16 - intrinsicWidth, i17 - intrinsicHeight, i16 + intrinsicWidth, i17 + intrinsicHeight);
                                    drawable3.setAlpha((int) (f61 * d2));
                                    drawable3.draw(canvas4);
                                    drawable3.setAlpha(ru7.d4);
                                }
                                canvas4.restore();
                            }
                            lVar2.getLocationInWindow(lVar2.C0);
                            chatActivityEnterView2.getLocationInWindow(lVar2.B0);
                            chatActivityEnterView2.y0(lVar2, canvas4, r1[0], r1[1], -100000.0f, r2[1]);
                            return;
                        }
                    }
                    z = false;
                    chatActivityEnterView.g5 = false;
                    z2 = chatActivityEnterView.g5;
                    if (!z2) {
                    }
                    i3 = Utilities.i(xz6.d(z2 ? f8 : -1.0f, min, 240.0f, chatActivityEnterView.f5), f8, 0.0f);
                    chatActivityEnterView.f5 = i3;
                    chatActivityEnterView.e5 = gwb.B(i3, 2.0f, 3.0f, i3 * i3);
                    if (i3 > 0.0f) {
                        invalidate();
                    }
                    float O12 = am.O(72.0f);
                    float A3 = ah4.A(1.0f, f43, am.O(24.0f) * f12, O12 * f43);
                    float f452 = chatActivityEnterView.e5;
                    float A22 = ah4.A(1.0f, f452, O12, A3);
                    if (A22 > O12) {
                    }
                    float f472 = 1.0f - d;
                    float f482 = 1.0f - f13;
                    float f492 = chatActivityEnterView.W4 * f472 * f482 * f452;
                    float f502 = measuredWidth;
                    float f512 = f34 + f46;
                    canvas.scale(f492, f492, f502, f512);
                    float f522 = f35 + f46;
                    float f532 = f522 + f7;
                    rectF7.set(f502 - am.O(18.0f), f522, am.O(18.0f) + f502, f532);
                    z3 = this.E0;
                    Paint paint72 = this.r;
                    if (z3) {
                    }
                    chatActivityEnterView.G4.set(rectF);
                    RectF rectF82 = chatActivityEnterView.G4;
                    float centerX4 = rectF82.centerX();
                    float centerY4 = rectF82.centerY();
                    rectF82.left = am.U1(centerX4, rectF82.left, f492);
                    rectF82.right = am.U1(centerX4, rectF82.right, f492);
                    rectF82.top = am.U1(centerY4, rectF82.top, f492);
                    rectF82.bottom = am.U1(centerY4, rectF82.bottom, f492);
                    k02Var = lVar.a;
                    if (k02Var != null) {
                    }
                    float f542 = 1.0f - f4;
                    float f552 = f17;
                    rectF.set((f14 - am.O(6.0f)) - (am.O(f17) * f542), f512 - (am.O(f17) * f542), kq1.g(f552, f542, am.M(6.0f) + i4), kq1.g(f552, f542, f512 + am.M(12.0f)));
                    float f562 = rectF.bottom;
                    float centerX22 = rectF.centerX();
                    float centerY22 = rectF.centerY();
                    canvas2.save();
                    float i112 = Utilities.i(Math.max(chatActivityEnterView.d5, chatActivityEnterView.T6) * f552, 1.0f, 0.0f);
                    Paint paint82 = lVar.s;
                    int alpha3 = paint82.getAlpha();
                    if (chatActivityEnterView.q7) {
                    }
                    if (paint != null) {
                    }
                    int i122 = saveLayerAlpha;
                    Paint paint102 = lVar.w;
                    paint102.setAlpha(ru7.d4);
                    paint3.setAlpha(ru7.d4);
                    float f572 = f24 - M4;
                    canvas3.translate(0.0f, am.O(f19) * f572);
                    canvas3.rotate(f36, f23, f21);
                    interpolation = r63.j.getInterpolation(Utilities.i(f4, f24, 0.0f));
                    i6 = Utilities.i(interpolation / f16, f24, 0.0f);
                    float interpolation42 = r63.g.getInterpolation(Utilities.i((interpolation - 0.3f) / 0.7f, f24, 0.0f));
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
                    float f592 = f46;
                    lVar32.b(f14, f6, f472 * chatActivityEnterView.W4 * f482 * chatActivityEnterView.e5, f592, canvas52);
                    float M52 = (am.M(38.0f) * d) + am.U1(f22, lVar32.getMeasuredHeight() - am.M(118.0f), Math.max(chatActivityEnterView.a5, Math.min(f20, chatActivityEnterView.e5))) + f592;
                    rectF4.set(f14 - am.O(18.0f), M52, am.O(18.0f) + f14, M52 + f7);
                    e02 e02Var2 = chatActivityEnterView.O3;
                    if (e02Var2 == null) {
                    }
                    chatActivityEnterView.Q = z4;
                    if (z4) {
                    }
                    fn fnVar2 = lVar2.x0;
                    fnVar2.getClass();
                    e = fnVar2.e(false, 0.0f);
                    ChatActivityEnterView chatActivityEnterView22 = lVar2.W0;
                    RectF rectF122 = chatActivityEnterView22.G4;
                    float d22 = lVar2.y0.d(chatActivityEnterView22.T1);
                    float d32 = lVar2.z0.d(lVar2.A0 >= 0);
                    rectF5 = lVar2.t0;
                    if (e > 0.0f) {
                    }
                    rectF5.setEmpty();
                    lVar2.getLocationInWindow(lVar2.C0);
                    chatActivityEnterView22.getLocationInWindow(lVar2.B0);
                    chatActivityEnterView22.y0(lVar2, canvas4, r1[0], r1[1], -100000.0f, r2[1]);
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
                canvas.clipRect(0.0f, 0.0f, measuredWidth22, (measuredHeight22 + i2) - chatActivityEnterView.P7);
                float f422 = f8 - chatActivityEnterView.W4;
                if (f422 == 0.0f) {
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
                i3 = Utilities.i(xz6.d(z2 ? f8 : -1.0f, min2, 240.0f, chatActivityEnterView.f5), f8, 0.0f);
                chatActivityEnterView.f5 = i3;
                chatActivityEnterView.e5 = gwb.B(i3, 2.0f, 3.0f, i3 * i3);
                if (i3 > 0.0f) {
                }
                float O122 = am.O(72.0f);
                float A32 = ah4.A(1.0f, f43, am.O(24.0f) * f12, O122 * f43);
                float f4522 = chatActivityEnterView.e5;
                float A222 = ah4.A(1.0f, f4522, O122, A32);
                if (A222 > O122) {
                }
                float f4722 = 1.0f - d4;
                float f4822 = 1.0f - f13;
                float f4922 = chatActivityEnterView.W4 * f4722 * f4822 * f4522;
                float f5022 = measuredWidth;
                float f5122 = f34 + f46;
                canvas.scale(f4922, f4922, f5022, f5122);
                float f5222 = f35 + f46;
                float f5322 = f5222 + f7;
                rectF7.set(f5022 - am.O(18.0f), f5222, am.O(18.0f) + f5022, f5322);
                z3 = this.E0;
                Paint paint722 = this.r;
                if (z3) {
                }
                chatActivityEnterView.G4.set(rectF);
                RectF rectF822 = chatActivityEnterView.G4;
                float centerX42 = rectF822.centerX();
                float centerY42 = rectF822.centerY();
                rectF822.left = am.U1(centerX42, rectF822.left, f4922);
                rectF822.right = am.U1(centerX42, rectF822.right, f4922);
                rectF822.top = am.U1(centerY42, rectF822.top, f4922);
                rectF822.bottom = am.U1(centerY42, rectF822.bottom, f4922);
                k02Var = lVar.a;
                if (k02Var != null) {
                }
                float f5422 = 1.0f - f4;
                float f5522 = f17;
                rectF.set((f14 - am.O(6.0f)) - (am.O(f17) * f5422), f5122 - (am.O(f17) * f5422), kq1.g(f5522, f5422, am.M(6.0f) + i4), kq1.g(f5522, f5422, f5122 + am.M(12.0f)));
                float f5622 = rectF.bottom;
                float centerX222 = rectF.centerX();
                float centerY222 = rectF.centerY();
                canvas2.save();
                float i1122 = Utilities.i(Math.max(chatActivityEnterView.d5, chatActivityEnterView.T6) * f5522, 1.0f, 0.0f);
                Paint paint822 = lVar.s;
                int alpha32 = paint822.getAlpha();
                if (chatActivityEnterView.q7) {
                }
                if (paint != null) {
                }
                int i1222 = saveLayerAlpha;
                Paint paint1022 = lVar.w;
                paint1022.setAlpha(ru7.d4);
                paint3.setAlpha(ru7.d4);
                float f5722 = f24 - M4;
                canvas3.translate(0.0f, am.O(f19) * f5722);
                canvas3.rotate(f36, f23, f21);
                interpolation = r63.j.getInterpolation(Utilities.i(f4, f24, 0.0f));
                i6 = Utilities.i(interpolation / f16, f24, 0.0f);
                float interpolation422 = r63.g.getInterpolation(Utilities.i((interpolation - 0.3f) / 0.7f, f24, 0.0f));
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
                float f5922 = f46;
                lVar322.b(f14, f6, f4722 * chatActivityEnterView.W4 * f4822 * chatActivityEnterView.e5, f5922, canvas522);
                float M522 = (am.M(38.0f) * d4) + am.U1(f22, lVar322.getMeasuredHeight() - am.M(118.0f), Math.max(chatActivityEnterView.a5, Math.min(f20, chatActivityEnterView.e5))) + f5922;
                rectF4.set(f14 - am.O(18.0f), M522, am.O(18.0f) + f14, M522 + f7);
                e02 e02Var22 = chatActivityEnterView.O3;
                if (e02Var22 == null) {
                }
                chatActivityEnterView.Q = z4;
                if (z4) {
                }
                fn fnVar22 = lVar2.x0;
                fnVar22.getClass();
                e = fnVar22.e(false, 0.0f);
                ChatActivityEnterView chatActivityEnterView222 = lVar2.W0;
                RectF rectF1222 = chatActivityEnterView222.G4;
                float d222 = lVar2.y0.d(chatActivityEnterView222.T1);
                float d322 = lVar2.z0.d(lVar2.A0 >= 0);
                rectF5 = lVar2.t0;
                if (e > 0.0f) {
                }
                rectF5.setEmpty();
                lVar2.getLocationInWindow(lVar2.C0);
                chatActivityEnterView222.getLocationInWindow(lVar2.B0);
                chatActivityEnterView222.y0(lVar2, canvas4, r1[0], r1[1], -100000.0f, r2[1]);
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
        int M = am.M(250.0f);
        if (this.I != size) {
            this.I = size;
            StaticLayout staticLayout = new StaticLayout(this.e, this.n, am.M(220.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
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
                    chatActivityEnterView.b2(!chatActivityEnterView.T1, true);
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
                RectF rectF3 = am.P;
                rectF3.set(rectF);
                rectF3.inset(-am.M(10.0f), -am.M(10.0f));
                this.V0 = !rectF.isEmpty() && rectF3.contains((float) x, (float) y);
            }
            if (chatActivityEnterView.Q && chatActivityEnterView.C2 != null && chatActivityEnterView.b5 > 0.1f) {
                this.U0 = rectF2.contains(x, y);
            }
        } else if (motionEvent.getAction() == 1) {
            RectF rectF4 = am.P;
            rectF4.set(rectF);
            rectF4.inset(-am.M(10.0f), -am.M(10.0f));
            if (this.V0 && rectF4.contains(x, y)) {
                if (chatActivityEnterView.l1 && !chatActivityEnterView.d1) {
                    this.U0 = false;
                    this.V0 = false;
                    if (chatActivityEnterView.u3) {
                        if (chatActivityEnterView.S6) {
                            chatActivityEnterView.q0(false, true);
                            chatActivityEnterView.C0().M(true);
                        } else {
                            az1 az1Var = chatActivityEnterView.F0;
                            if (az1Var == null || az1Var.length() == 0) {
                                chatActivityEnterView.o0();
                                return true;
                            }
                            chatActivityEnterView.q0(true, true);
                            kp3 kp3Var = chatActivityEnterView.j1;
                            if (kp3Var != null && kp3Var.p0 && kp3Var.r == 1) {
                                kp3Var.w();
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
                    chatActivityEnterView.O3.V0();
                } else {
                    jp1 jp1Var = new jp1(this, (byte) 18);
                    k02 k02Var = this.a;
                    if (k02Var != null && k02Var.W) {
                        f();
                    }
                    if (chatActivityEnterView.J1) {
                        chatActivityEnterView.b2(false, false);
                        am.r(chatActivityEnterView.W1);
                        chatActivityEnterView.U1(true);
                    }
                    sd9 sd9Var = chatActivityEnterView.i1;
                    if (sd9Var != null) {
                        sd9Var.setPlaying(false);
                    }
                    if (!MediaController.y().K() || (chatActivityEnterView.i1.getAudioLeft() <= 0.01f && chatActivityEnterView.i1.getAudioRight() >= 0.99f)) {
                        jp1Var.run();
                    } else {
                        gz1 gz1Var = new gz1(this, jp1Var, (byte) 4);
                        if (li7.e1().getBoolean("trimvoicehint", true)) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.K4, getContext());
                            String M0 = jh6.M0(2131746006, null);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.S = M0;
                            ceVar.U = jh6.M0(2131746007, null);
                            alertDialog$Builder.j(jh6.M0(2131747489, null), new bf1((Object) gz1Var, (byte) 15));
                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                        } else {
                            gz1Var.run();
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
                rx6 d0 = rx6.d0(chatActivityEnterView.R);
                long j = chatActivityEnterView.F3;
                hw1 hw1Var = chatActivityEnterView.E3;
                d0.h2(j, (hw1Var == null || !hw1Var.x4) ? 0L : hw1Var.c(), chatActivityEnterView.P);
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

    public void setBlurredBackgroundFactory(tm0 tm0Var) {
        this.E0 = true;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        chatActivityEnterView.K1 = tm0Var;
        km0 km0Var = this.D0;
        if (km0Var == null) {
            km0Var = new km0(jwb.Re, chatActivityEnterView.K4);
            this.D0 = km0Var;
        }
        rm0 c = tm0Var.c(this, km0Var, false);
        this.F0 = c;
        c.s(am.M(18.0f));
        this.F0.r(am.M(3.0f));
        rm0 c2 = tm0Var.c(this, this.D0, false);
        this.G0 = c2;
        c2.s(am.M(18.0f));
        this.G0.r(am.M(3.0f));
        rm0 c3 = tm0Var.c(this, this.D0, false);
        this.s0 = c3;
        c3.s(am.M(18.0f));
        this.s0.r(am.M(3.0f));
        rm0 c4 = tm0Var.c(this, this.D0, false);
        this.R = c4;
        c4.s(am.M(18.0f));
        rm0 rm0Var = this.R;
        rm0Var.Z = 0.0f;
        rm0Var.r(am.M(3.0f));
        this.H0 = false;
        updateColors();
    }

    @Override // bwb
    public final void updateColors() {
        TextPaint textPaint;
        Drawable drawable;
        Drawable drawable2;
        int i;
        zc1 zc1Var = this.E;
        if (zc1Var == null || (textPaint = this.n) == null || (drawable = this.F) == null || (drawable2 = this.G) == null) {
            return;
        }
        km0 km0Var = this.D0;
        if (km0Var != null) {
            km0Var.d();
        }
        rm0 rm0Var = this.F0;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
        rm0 rm0Var2 = this.G0;
        if (rm0Var2 != null) {
            rm0Var2.updateColors();
        }
        rm0 rm0Var3 = this.s0;
        if (rm0Var3 != null) {
            rm0Var3.updateColors();
        }
        rm0 rm0Var4 = this.R;
        if (rm0Var4 != null) {
            rm0Var4.updateColors();
        }
        int i2 = this.E0 ? jwb.Ll : jwb.Qe;
        ChatActivityEnterView chatActivityEnterView = this.W0;
        zc1Var.g(chatActivityEnterView.I0(i2), chatActivityEnterView.I0(jwb.Uf), -1);
        textPaint.setColor(chatActivityEnterView.I0(jwb.gg));
        ShapeDrawable shapeDrawable = this.c;
        if (shapeDrawable != null) {
            i = jwb.hg;
            jwb.C1(chatActivityEnterView.I0(i), shapeDrawable);
        } else {
            int M = am.M(5.0f);
            i = jwb.hg;
            this.c = jwb.b0(M, chatActivityEnterView.I0(i));
        }
        int I0 = chatActivityEnterView.I0(i);
        Drawable drawable3 = this.d;
        if (drawable3 != null && I0 != this.R0) {
            this.R0 = I0;
            drawable3.setColorFilter(new PorterDuffColorFilter(I0, PorterDuff.Mode.SRC_IN));
        }
        this.r.setColor(chatActivityEnterView.I0(jwb.Re));
        this.s.setColor(chatActivityEnterView.I0(this.E0 ? jwb.Ll : jwb.Qe));
        this.w.setColor(chatActivityEnterView.I0(this.E0 ? jwb.Ll : jwb.Qe));
        int I02 = chatActivityEnterView.I0(this.E0 ? jwb.Ll : jwb.Qe);
        if (this.T0 && I02 == this.S0) {
            return;
        }
        this.T0 = true;
        this.S0 = I02;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(I02, mode));
        drawable2.setColorFilter(new PorterDuffColorFilter(I02, mode));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.E || super.verifyDrawable(drawable);
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
