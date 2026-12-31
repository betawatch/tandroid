// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class md2 implements ss7 {
    public int H;
    public int I;
    public final ImageReceiver J;
    public iqb K;
    public fyb L;
    public long M;
    public AnimatorSet N;
    public float O;
    public float P;
    public boolean Q;
    public boolean R;
    public float S;
    public long T;
    public float U;
    public boolean V;
    public float W;
    public final View X;
    public long Y;
    public boolean Z;
    public int a;
    public boolean a0;
    public int b;
    public final boolean b0;
    public int c;
    public ro1 c0;
    public float d;
    public long d0;
    public final Paint e;
    public jr1 e0;
    public final TextPaint f;
    public boolean f0;
    public final ly2 g0;
    public final TextPaint h;
    public final int[] h0;
    public final int i0;
    public final int j0;
    public final int k0;
    public final long l0;
    public final long m0;
    public final Paint n;
    public final wue n0;
    public final qca o0;
    public en p0;
    public wq4 q0;
    Path r;
    public int r0;
    public StaticLayout s;
    public int s0;
    public float t0;
    public StaticLayout w;
    public StaticLayout x;
    public int y;

    public md2(int i, View view, long j, int i2, int i3, long j2, wue wueVar) {
        Paint paint = new Paint(1);
        this.e = paint;
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.h = textPaint2;
        Paint paint2 = new Paint(1);
        this.n = paint2;
        this.r = new Path();
        this.M = 0L;
        this.f0 = true;
        ly2 ly2Var = new ly2(null, null, true);
        this.g0 = ly2Var;
        this.h0 = new int[3];
        this.t0 = 1.0f;
        this.X = view;
        this.i0 = i;
        this.m0 = j;
        this.j0 = i2;
        this.k0 = i3;
        this.l0 = j2;
        this.b0 = gg7.w1(i).z2(j);
        this.n0 = wueVar;
        this.o0 = new qca(wueVar);
        this.J = new ImageReceiver(view);
        paint.setStrokeWidth(pm.O(2.8f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        ly2Var.y = 3;
        ly2Var.G = (byte) 1;
        ly2Var.e = textPaint;
        textPaint.setTextSize(pm.M(13.0f));
        textPaint.setTypeface(pm.o());
        textPaint2.setTextSize(pm.M(14.0f));
        paint2.setColor(-16777216);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public static qub c(long j, int i, int i2, boolean z, int[] iArr) {
        ArrayList Y0;
        qub c;
        qub c2;
        gg7 w1 = gg7.w1(l5.a(zhf.w0).a);
        SparseArray sparseArray = w1.w;
        iArr[0] = 0;
        iArr[1] = i;
        iArr[2] = i2;
        if (i2 != 0) {
            mf7 mf7Var = (mf7) w1.O0.get(i2);
            if (mf7Var == null) {
                return null;
            }
            Y0 = mf7Var.k;
        } else {
            Y0 = w1.Y0(i);
        }
        for (int i3 = 0; i3 < Y0.size(); i3++) {
            qub qubVar = (qub) Y0.get(i3);
            iqb O0 = w1.O0(Long.valueOf(-qubVar.id));
            if (O0 != null && qubVar.id != j && qubVar.unread_count > 0 && nth.x(qubVar) && !O0.megagroup && !w1.K2(qubVar.id, false) && w1.I1(O0.restriction_reason) == null) {
                return qubVar;
            }
        }
        if (!z) {
            return null;
        }
        if (i2 != 0) {
            for (int i4 = 0; i4 < w1.L0.size(); i4++) {
                int i5 = ((mf7) w1.L0.get(i4)).a;
                if (i2 != i5 && (c2 = c(j, i, i5, false, iArr)) != null) {
                    iArr[0] = 1;
                    return c2;
                }
            }
        }
        for (int i6 = 0; i6 < sparseArray.size(); i6++) {
            int keyAt = sparseArray.keyAt(i6);
            if (i != keyAt && (c = c(j, keyAt, 0, false, iArr)) != null) {
                iArr[0] = 1;
                return c;
            }
        }
        return null;
    }

    public final void a(Canvas canvas, jr1 jr1Var, float f, float f2) {
        float f3;
        float f4;
        TextPaint textPaint;
        RectF rectF;
        float f5;
        int i;
        float f6;
        ly2 ly2Var;
        float f7;
        int i2;
        int i3;
        float f8;
        Paint paint;
        int i4;
        float f9;
        float f10;
        TextPaint textPaint2;
        ImageReceiver imageReceiver;
        float f11;
        float f12;
        RectF rectF2;
        float A;
        int u0;
        fyb fybVar;
        int u02;
        Canvas canvas2 = canvas;
        wue wueVar = this.n0;
        ly2 ly2Var2 = this.g0;
        RectF rectF3 = ly2Var2.f;
        if (this.e0 != jr1Var) {
            this.e0 = jr1Var;
            en enVar = this.p0;
            if (enVar != null) {
                enVar.b(jr1Var);
            }
        }
        ly2Var2.F = jr1Var;
        float M = pm.M(110.0f) * f;
        if (M < pm.M(8.0f)) {
            return;
        }
        float f13 = f < 0.2f ? 5.0f * f * f2 : f2;
        try {
            if (this.q0 != null && (fybVar = this.L) != null && fybVar.id == 1 && (u02 = ave.u0(ave.ld, wueVar)) != this.r0) {
                this.r0 = u02;
                this.q0.a(u02);
            }
            if (this.p0 != null && (u0 = ave.u0(ave.Tc, wueVar)) != this.s0) {
                this.s0 = u0;
                this.p0.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        int u03 = ave.u0(ave.h1(wueVar) ? ave.Ca : ave.Tc, wueVar);
        TextPaint textPaint3 = this.f;
        textPaint3.setColor(u03);
        Paint paint2 = this.e;
        paint2.setColor(u03);
        this.h.setColor(ave.u0(ave.Ge, wueVar));
        int alpha = textPaint3.getAlpha();
        int alpha2 = paint2.getAlpha();
        this.t0 = f13;
        int i5 = (int) (alpha * f13);
        textPaint3.setAlpha(i5);
        if ((f < 1.0f || this.U >= 1.0f) && (f >= 1.0f || this.U != 1.0f)) {
            f3 = 1.0f;
            f4 = f13;
            textPaint = textPaint3;
        } else {
            f3 = 1.0f;
            f4 = f13;
            long currentTimeMillis = System.currentTimeMillis();
            textPaint = textPaint3;
            if (currentTimeMillis - this.T > 100) {
                try {
                    jr1Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                this.T = currentTimeMillis;
            }
            this.U = f;
        }
        boolean z = this.Q;
        if (f == 1.0f) {
            if (!z) {
                this.Q = true;
                this.R = true;
                d(true, jr1Var);
                this.Y = System.currentTimeMillis();
            }
        } else if (z) {
            this.Q = false;
            d(false, jr1Var);
        }
        float f14 = this.c / 2.0f;
        float f15 = this.P * (-pm.M(4.0f));
        if (this.V) {
            M -= f15;
        }
        float f16 = M;
        float f17 = f16 / 2.0f;
        float z2 = loa.z(f17 - (pm.M(16.0f) * f), pm.M(4.0f), this.d, 0.0f);
        float max = (f3 - this.O) * ((Math.max(0.0f, Math.min(this.d * f, f17 - (pm.M(8.0f) * f))) * 2.0f) - pm.N(16.0f));
        float M2 = pm.M(56.0f);
        float f18 = this.O;
        float f19 = (M2 * f18) + max;
        qca qcaVar = this.o0;
        if (f18 < f3 || this.V) {
            float f20 = -f16;
            float M3 = (this.O * (pm.M(56.0f) + f20)) + ((f3 - this.O) * (-pm.M(8.0f)));
            rectF = rectF3;
            RectF rectF4 = pm.P;
            rectF4.set(f14 - z2, f20, z2 + f14, M3);
            if (this.O <= 0.0f || this.V) {
                f5 = f3;
            } else {
                float M4 = pm.M(16.0f) * this.O;
                rectF4.inset(M4, M4);
                f5 = f3 - this.O;
            }
            if (this.a0) {
                this.r.reset();
                float width = rectF4.width() * 0.2f;
                float width2 = rectF4.width() * 0.1f;
                float width3 = rectF4.width() * 0.03f;
                i = i5;
                float f21 = width2 / 2.0f;
                float height = rectF4.height() - width2;
                f6 = f20;
                ly2Var = ly2Var2;
                this.r.moveTo(rectF4.right, rectF4.top + width + width2);
                float f22 = -width;
                this.r.rQuadTo(0.0f, f22, f22, f22);
                float f23 = width * 2.0f;
                float f24 = f21 * 2.0f;
                f7 = f19;
                this.r.rLineTo((((-(rectF4.width() - f23)) / 2.0f) + f24) - width3, 0.0f);
                float f25 = -f21;
                float f26 = f25 / 2.0f;
                float f27 = f25 * 2.0f;
                i2 = alpha2;
                float f28 = (-width2) / 2.0f;
                this.r.rQuadTo(f26, 0.0f, f27, f28);
                this.r.rQuadTo(f26, f28, f27, f28);
                this.r.rLineTo(((-(rectF4.width() - f23)) / 2.0f) + f24 + width3, 0.0f);
                this.r.rQuadTo(f22, 0.0f, f22, width);
                this.r.rLineTo(0.0f, (height + width2) - f23);
                this.r.rQuadTo(0.0f, width, width, width);
                this.r.rLineTo(rectF4.width() - f23, 0.0f);
                this.r.rQuadTo(width, 0.0f, width, f22);
                this.r.rLineTo(0.0f, -(height - f23));
                this.r.close();
                canvas2.drawPath(this.r, qcaVar.b(this.t0, 1));
            } else {
                i = i5;
                f6 = f20;
                ly2Var = ly2Var2;
                f7 = f19;
                i2 = alpha2;
                float f29 = this.d;
                canvas2.drawRoundRect(rectF4, f29, f29, qcaVar.b(this.t0 * f5, 1));
            }
            float f30 = f3;
            float A2 = of4.A(f30, f, pm.M(8.0f), f6 + pm.M(24.0f)) - (pm.M(36.0f) * this.O);
            canvas2.save();
            rectF4.inset(pm.M(f30), pm.M(f30));
            canvas2.clipRect(rectF4);
            float f31 = this.O;
            if (f31 > 0.0f) {
                paint2.setAlpha((int) ((f30 - f31) * 255.0f));
            }
            canvas2.save();
            float M5 = (pm.M(24.0f) * f) / pm.O(24.0f);
            canvas2.scale(M5, M5, f14, A2 - pm.M(20.0f));
            canvas2.translate(f14 - pm.N(12.0f), A2 - pm.M(12.0f));
            i3 = i;
            f8 = f16;
            canvas2.drawLine(pm.O(12.5f), pm.O(4.0f), pm.O(12.5f), pm.O(22.0f), paint2);
            canvas.drawLine(pm.O(3.5f), pm.O(12.0f), pm.O(12.5f), pm.O(3.5f), paint2);
            canvas2 = canvas;
            canvas2.drawLine(pm.O(21.5f), pm.O(12.0f), pm.O(12.5f), pm.O(3.5f), paint2);
            canvas2.restore();
            if (this.V) {
                float i6 = os2.i(f6 - pm.M(2.0f), this.O, (1.0f - this.O) * (((-pm.M(8.0f)) - (pm.N(8.0f) * f)) - f7), f15);
                i4 = i2;
                paint2.setAlpha(i4);
                canvas2.save();
                canvas2.scale(f, f, f14, pm.M(28.0f) + i6);
                float M6 = i6 + pm.M(28.0f);
                if (this.R) {
                    float f32 = this.S;
                    if (f32 < 1.0f) {
                        f32 += 0.07272727f;
                        this.S = f32;
                        if (f32 > 1.0f) {
                            this.S = 1.0f;
                            f32 = 1.0f;
                        }
                    }
                    float f33 = f32 > 0.5f ? 1.0f : f32 / 0.5f;
                    float f34 = f32 < 0.5f ? 0.0f : (f32 - 0.5f) / 0.5f;
                    canvas2.save();
                    canvas2.clipRect(rectF4);
                    canvas2.translate(f14 - pm.M(24.0f), M6 - pm.M(24.0f));
                    float M7 = pm.M(16.0f);
                    float M8 = pm.M(26.0f);
                    float M9 = pm.M(22.0f);
                    float M10 = pm.M(32.0f);
                    float M11 = pm.M(32.0f);
                    float M12 = pm.M(20.0f);
                    float f35 = 1.0f - f33;
                    canvas.drawLine(M7, M8, (M9 * f33) + (M7 * f35), (f33 * M10) + (f35 * M8), paint2);
                    if (f34 > 0.0f) {
                        float f36 = 1.0f - f34;
                        float f37 = (M11 * f34) + (M9 * f36);
                        float f38 = (M12 * f34) + (f36 * M10);
                        canvas2 = canvas;
                        canvas2.drawLine(M9, M10, f37, f38, paint2);
                    } else {
                        canvas2 = canvas;
                    }
                    paint = paint2;
                    canvas2.restore();
                } else {
                    paint = paint2;
                }
                canvas2.restore();
            } else {
                paint = paint2;
                i4 = i2;
            }
            canvas2.restore();
        } else {
            f8 = f16;
            ly2Var = ly2Var2;
            rectF = rectF3;
            f7 = f19;
            i4 = alpha2;
            i3 = i5;
            paint = paint2;
        }
        if (this.s == null || this.O <= 0.0f) {
            f9 = f4;
            f10 = f14;
            textPaint2 = textPaint;
        } else {
            textPaint2 = textPaint;
            textPaint2.setAlpha(i3);
            float M13 = (((1.0f - this.O) * pm.M(20.0f)) - (pm.M(36.0f) * this.O)) + f15;
            RectF rectF5 = pm.P;
            float f39 = (r5 - this.y) / 2.0f;
            rectF5.set(f39, M13, this.c - f39, this.s.getHeight() + M13);
            rectF5.inset(-pm.M(8.0f), -pm.M(4.0f));
            f9 = f4;
            f10 = f14;
            canvas2.drawRoundRect(rectF5, pm.M(15.0f), pm.M(15.0f), qcaVar.b(f9, 1));
            canvas2.save();
            canvas2.translate((this.c - this.y) / 2.0f, M13);
            this.s.draw(canvas2);
            canvas2.restore();
        }
        if (!this.V && f7 > 0.0f) {
            float i7 = os2.i((-f8) + pm.M(4.0f), this.O, (1.0f - this.O) * (((-pm.M(8.0f)) - (pm.N(8.0f) * f)) - f7), f15);
            en enVar2 = this.p0;
            if (enVar2 == null || (imageReceiver = enVar2.k) == null) {
                imageReceiver = this.J;
            }
            ImageReceiver imageReceiver2 = imageReceiver;
            imageReceiver2.setAlpha(f9);
            float f40 = f7 / 2.0f;
            imageReceiver2.o0((int) f40);
            float f41 = f7;
            imageReceiver2.g0(f10 - f40, i7, f41, f41);
            if (this.b0 && imageReceiver2.s() != null && (imageReceiver2.s() instanceof in2) && (((in2) imageReceiver2.s()).b instanceof g66)) {
                ((g66) ((in2) imageReceiver2.s()).b).i = f;
            }
            if (this.O <= 0.0f || !this.f0) {
                imageReceiver2.g(canvas2);
            } else {
                float f42 = imageReceiver2.O0;
                float f43 = imageReceiver2.P0;
                canvas2.saveLayerAlpha(f42, f43, imageReceiver2.Q0 + f42, imageReceiver2.R0 + f43, ws7.d4, 31);
                imageReceiver2.g(canvas2);
                float f44 = this.O;
                ly2 ly2Var3 = ly2Var;
                ly2Var3.e(ly2Var3.r);
                canvas2.scale(f44, f44, (ly2Var3.r / 2.0f) + ly2Var3.z + f10 + pm.M(12.0f), (i7 - pm.M(6.0f)) + pm.M(14.0f));
                canvas2.translate(f10 + pm.M(12.0f), i7 - pm.M(6.0f));
                float f45 = ly2Var3.k;
                if (f45 != 1.0f) {
                    int i8 = ly2Var3.c;
                    f11 = 6.0f;
                    if (i8 == 0 || i8 == 1) {
                        f12 = 14.0f;
                        rectF2 = rectF;
                        ly2Var3.e(ly2Var3.r);
                        float M14 = (ly2Var3.w - pm.M(23.0f)) / 2.0f;
                        float f46 = ly2Var3.A;
                        rectF2.set(f46, M14, ly2Var3.r + f46 + pm.M(11.0f), pm.M(23.0f) + M14);
                    } else {
                        float f47 = f45 * 2.0f;
                        if (f47 > 1.0f) {
                            f47 = 1.0f;
                        }
                        float M15 = (ly2Var3.w - pm.M(23.0f)) / 2.0f;
                        int i9 = ly2Var3.r;
                        int i10 = ly2Var3.q;
                        if (i9 == i10) {
                            A = i9;
                            f12 = 14.0f;
                        } else {
                            f12 = 14.0f;
                            A = of4.A(1.0f, f47, i10, i9 * f47);
                        }
                        ly2Var3.e(A);
                        float f48 = ly2Var3.A;
                        rectF2 = rectF;
                        rectF2.set(f48, M15, A + f48 + pm.M(11.0f), pm.M(23.0f) + M15);
                    }
                } else {
                    f11 = 6.0f;
                    f12 = 14.0f;
                    rectF2 = rectF;
                    ly2Var3.e(ly2Var3.r);
                    float M16 = (ly2Var3.w - pm.M(23.0f)) / 2.0f;
                    float f49 = ly2Var3.A;
                    rectF2.set(f49, M16, ly2Var3.r + f49 + pm.M(11.0f), pm.M(23.0f) + M16);
                }
                rectF2.inset(-pm.M(2.0f), -pm.M(2.0f));
                canvas2.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.n);
                canvas2.restore();
                canvas2.save();
                float f50 = this.O;
                ly2Var3.e(ly2Var3.r);
                canvas2.scale(f50, f50, (ly2Var3.r / 2.0f) + ly2Var3.z + f10 + pm.M(12.0f), (i7 - pm.M(f11)) + pm.M(f12));
                canvas2.translate(f10 + pm.M(12.0f), i7 - pm.M(f11));
                ly2Var3.d = qcaVar.b(f9, 1);
                ly2Var3.a(canvas2);
                canvas2.restore();
            }
            imageReceiver2.setAlpha(1.0f);
        }
        textPaint2.setAlpha(alpha);
        paint.setAlpha(i4);
    }

    public final void b(Canvas canvas, int i, int i2) {
        int i3 = ave.Gl;
        wue wueVar = this.n0;
        int u0 = ave.u0(i3, wueVar);
        TextPaint textPaint = this.h;
        textPaint.setColor(u0);
        Paint c = wueVar != null ? wueVar.c("paintChatComposeBackground") : null;
        if (c == null) {
            c = ave.W0("paintChatComposeBackground");
        }
        int alpha = c.getAlpha();
        int alpha2 = textPaint.getAlpha();
        c.setAlpha((int) (alpha * this.W));
        if (this.w != null) {
            float f = this.O;
            if (f < 1.0f) {
                textPaint.setAlpha((int) ((1.0f - f) * alpha2 * this.W));
                float height = ((((i2 - i) - this.w.getHeight()) / 2.0f) + i) - (pm.M(10.0f) * this.O);
                canvas.save();
                canvas.translate((this.c - this.H) / 2.0f, height);
                this.w.draw(canvas);
                canvas.restore();
            }
        }
        if (this.x != null) {
            float f2 = this.O;
            if (f2 > 0.0f) {
                textPaint.setAlpha((int) (alpha2 * f2 * this.W));
                float M = ((1.0f - this.O) * pm.M(10.0f)) + (((i2 - i) - this.x.getHeight()) / 2.0f) + i;
                canvas.save();
                canvas.translate((this.c - this.I) / 2.0f, M);
                this.x.draw(canvas);
                canvas.restore();
            }
        }
        textPaint.setAlpha(alpha2);
        c.setAlpha(alpha);
    }

    public final void d(boolean z, final jr1 jr1Var) {
        AnimatorSet animatorSet = this.N;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.N.cancel();
        }
        float f = this.O;
        final byte b = 1;
        final byte b2 = 0;
        final byte b3 = 2;
        if (!z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
            final byte b4 = 4;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ld2
                public final /* synthetic */ md2 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b5 = b4;
                    jr1 jr1Var2 = jr1Var;
                    md2 md2Var = this.b;
                    switch (b5) {
                        case 0:
                            md2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jr1Var2.invalidate();
                            md2Var.X.invalidate();
                            break;
                        case 1:
                            md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jr1Var2.invalidate();
                            break;
                        case 2:
                            md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jr1Var2.invalidate();
                            break;
                        case 3:
                            md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jr1Var2.invalidate();
                            break;
                        default:
                            md2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            md2Var.X.invalidate();
                            jr1Var2.invalidate();
                            break;
                    }
                }
            });
            ofFloat.setInterpolator(t43.f);
            ofFloat.setDuration(220L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.N = animatorSet2;
            animatorSet2.playTogether(ofFloat);
            this.N.start();
            return;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f, 1.0f);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ld2
            public final /* synthetic */ md2 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b5 = b2;
                jr1 jr1Var2 = jr1Var;
                md2 md2Var = this.b;
                switch (b5) {
                    case 0:
                        md2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        md2Var.X.invalidate();
                        break;
                    case 1:
                        md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        break;
                    case 2:
                        md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        break;
                    case 3:
                        md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        break;
                    default:
                        md2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        md2Var.X.invalidate();
                        jr1Var2.invalidate();
                        break;
                }
            }
        });
        ofFloat2.setInterpolator(t43.h);
        ofFloat2.setDuration(250L);
        this.P = 0.0f;
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ld2
            public final /* synthetic */ md2 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b5 = b;
                jr1 jr1Var2 = jr1Var;
                md2 md2Var = this.b;
                switch (b5) {
                    case 0:
                        md2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        md2Var.X.invalidate();
                        break;
                    case 1:
                        md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        break;
                    case 2:
                        md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        break;
                    case 3:
                        md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        break;
                    default:
                        md2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        md2Var.X.invalidate();
                        jr1Var2.invalidate();
                        break;
                }
            }
        });
        t43 t43Var = t43.j;
        ofFloat3.setInterpolator(t43Var);
        ofFloat3.setDuration(180L);
        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(1.0f, -0.5f);
        ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ld2
            public final /* synthetic */ md2 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b5 = b3;
                jr1 jr1Var2 = jr1Var;
                md2 md2Var = this.b;
                switch (b5) {
                    case 0:
                        md2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        md2Var.X.invalidate();
                        break;
                    case 1:
                        md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        break;
                    case 2:
                        md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        break;
                    case 3:
                        md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        break;
                    default:
                        md2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        md2Var.X.invalidate();
                        jr1Var2.invalidate();
                        break;
                }
            }
        });
        ofFloat4.setInterpolator(t43Var);
        ofFloat4.setDuration(120L);
        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(-0.5f, 0.0f);
        final byte b5 = 3;
        ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ld2
            public final /* synthetic */ md2 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b52 = b5;
                jr1 jr1Var2 = jr1Var;
                md2 md2Var = this.b;
                switch (b52) {
                    case 0:
                        md2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        md2Var.X.invalidate();
                        break;
                    case 1:
                        md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        break;
                    case 2:
                        md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        break;
                    case 3:
                        md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        break;
                    default:
                        md2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        md2Var.X.invalidate();
                        jr1Var2.invalidate();
                        break;
                }
            }
        });
        ofFloat5.setInterpolator(t43Var);
        ofFloat5.setDuration(100L);
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.N = animatorSet3;
        animatorSet3.addListener(new w5((Object) this, (Object) jr1Var, (byte) 17));
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.playSequentially(ofFloat3, ofFloat4, ofFloat5);
        this.N.playTogether(ofFloat2, animatorSet4);
        this.N.start();
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qub qubVar;
        if (this.d0 == 0 || (qubVar = (qub) gg7.w1(this.i0).W.f(this.d0)) == null) {
            return;
        }
        int i3 = qubVar.unread_count;
        this.g0.c(i3, true);
        this.f0 = i3 > 0;
        jr1 jr1Var = this.e0;
        if (jr1Var != null) {
            jr1Var.invalidate();
        }
    }

    public final void e() {
        this.Z = false;
        this.L = null;
        long j = this.m0;
        int i = this.j0;
        int i2 = this.k0;
        int[] iArr = this.h0;
        qub c = c(j, i, i2, true, iArr);
        if (c == null) {
            this.K = null;
            this.a0 = false;
            this.V = true;
            return;
        }
        this.d0 = c.id;
        this.a0 = iArr[0] == 1;
        this.a = iArr[1];
        this.b = iArr[2];
        this.V = false;
        int i3 = this.i0;
        iqb O0 = gg7.w1(i3).O0(Long.valueOf(-c.id));
        this.K = O0;
        if (O0 == null) {
            this.K = gg7.w1(i3).O0(Long.valueOf(c.id));
        }
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.o(this.K);
        this.J.b0(tq5.a(1, this.K), "50_50", nd0Var, null, zhf.h(0).f(), 0);
        gg7.w1(i3).s0(c.id, 0, null);
        int i4 = c.unread_count;
        this.g0.c(i4, false);
        this.f0 = i4 > 0;
    }

    public final void f(iqb iqbVar) {
        if (iqbVar == null) {
            e();
            return;
        }
        this.d0 = -iqbVar.id;
        int[] iArr = this.h0;
        this.a0 = iArr[0] == 1;
        this.a = iArr[1];
        this.b = iArr[2];
        this.V = false;
        this.K = iqbVar;
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.o(this.K);
        this.J.b0(tq5.a(1, this.K), "50_50", nd0Var, null, zhf.h(0).f(), 0);
        int i = this.i0;
        gg7.w1(i).s0(-iqbVar.id, 0, null);
        qub U0 = gg7.w1(i).U0(-iqbVar.id);
        int i2 = U0 == null ? 0 : U0.unread_count;
        this.g0.c(i2, false);
        this.f0 = i2 > 0;
        this.Z = true;
        this.L = null;
    }

    public final void g() {
        fyb fybVar;
        en enVar;
        jr1 jr1Var;
        jr1 jr1Var2;
        en enVar2;
        fac facVar;
        fac facVar2;
        this.Z = false;
        this.a0 = false;
        this.K = null;
        this.d0 = 0L;
        ImageReceiver imageReceiver = this.J;
        imageReceiver.f();
        long j = -this.m0;
        int i = this.i0;
        ArrayList m = gg7.w1(i).m4.m(j);
        if (m == null || m.size() <= 1) {
            fybVar = null;
        } else {
            fybVar = null;
            for (int i2 = 0; i2 < m.size(); i2++) {
                fyb fybVar2 = (fyb) m.get(i2);
                if (fybVar2.id != this.l0 && !fybVar2.hidden && fybVar2.unread_count > 0 && (fybVar == null || ((facVar = fybVar2.topMessage) != null && (facVar2 = fybVar.topMessage) != null && facVar.date > facVar2.date))) {
                    fybVar = fybVar2;
                }
            }
        }
        if (fybVar == null) {
            this.L = null;
            this.V = true;
            return;
        }
        this.V = false;
        this.L = fybVar;
        int i3 = fybVar.id;
        wue wueVar = this.n0;
        if (i3 == 1) {
            jr1 jr1Var3 = this.e0;
            if (jr1Var3 != null && (enVar2 = this.p0) != null) {
                enVar2.o(jr1Var3);
            }
            this.p0 = null;
            Context context = this.X.getContext();
            int i4 = ave.ld;
            wq4 c = xq4.c(context, 1.0f, ave.u0(i4, wueVar), true);
            this.q0 = c != null ? c : null;
            this.r0 = ave.u0(i4, wueVar);
            imageReceiver.e0(c);
        } else if (fybVar.icon_emoji_id != 0) {
            en enVar3 = this.p0;
            if (enVar3 == null || enVar3.h() != fybVar.icon_emoji_id) {
                en enVar4 = this.p0;
                if (enVar4 != null && (jr1Var = this.e0) != null) {
                    enVar4.o(jr1Var);
                }
                en enVar5 = new en(22, i, fybVar.icon_emoji_id);
                this.p0 = enVar5;
                int u0 = ave.u0(ave.Tc, wueVar);
                this.s0 = u0;
                enVar5.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            en enVar6 = this.p0;
            if (enVar6 != null && (jr1Var2 = this.e0) != null) {
                enVar6.b(jr1Var2);
            }
            imageReceiver.e0(null);
        } else {
            jr1 jr1Var4 = this.e0;
            if (jr1Var4 != null && (enVar = this.p0) != null) {
                enVar.o(jr1Var4);
            }
            this.p0 = null;
            imageReceiver.e0(xq4.e(fybVar));
        }
        int i5 = fybVar.unread_count;
        this.g0.c(i5, false);
        this.f0 = i5 > 0;
    }
}
