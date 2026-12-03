// default package

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class na5 extends hd5 {
    public final OvershootInterpolator d;
    public int e;
    public final /* synthetic */ fd5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na5(fd5 fd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = fd5Var;
        this.d = new OvershootInterpolator(1.5f);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x06c9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02d6  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        boolean z;
        Paint paint;
        Matrix matrix;
        RadialProgressView radialProgressView;
        ed5 ed5Var;
        Canvas canvas2;
        Paint paint2;
        int i;
        int i2;
        float f4;
        RadialProgressView radialProgressView2;
        el0 el0Var;
        el0 el0Var2;
        RectF rectF;
        float f5;
        int M;
        float f6;
        float f7;
        RadialProgressView radialProgressView3;
        el0 el0Var3;
        el0 el0Var4;
        float measuredWidth;
        float y;
        el0 el0Var5;
        ed5 ed5Var2;
        Paint paint3;
        float f8;
        byte b;
        byte b2;
        boolean z2;
        boolean z3;
        ed5 ed5Var3;
        int i3;
        int i4;
        int i5;
        int i6;
        float f9;
        fd5 fd5Var = this.f;
        Paint paint4 = fd5Var.y3;
        nsc nscVar = fd5Var.o1;
        nsc nscVar2 = fd5Var.q1;
        Matrix matrix2 = fd5Var.I2;
        RadialProgressView radialProgressView4 = fd5Var.T1;
        el0 el0Var6 = fd5Var.D2;
        el0 el0Var7 = fd5Var.C2;
        RectF rectF2 = fd5Var.l2;
        Paint paint5 = fd5Var.J2;
        rb5 rb5Var = fd5Var.I1;
        int[] iArr = fd5Var.M3;
        nsc nscVar3 = fd5Var.r1;
        Paint paint6 = fd5Var.x3;
        if (fd5Var.Z3 && fd5Var.V3) {
            return;
        }
        int measuredWidth2 = (getMeasuredWidth() - getMeasuredHeight()) / 2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - fd5Var.D3;
        fd5Var.D3 = elapsedRealtime;
        if (j > 20) {
            j = 17;
        }
        long j2 = j;
        ed5 ed5Var4 = fd5Var.C3;
        if (ed5Var4 != null) {
            ed5Var4.b(0, measuredWidth2, getMeasuredHeight(), j2, fd5Var.E2);
        }
        el0Var7.a = pl.M(62.0f) * 0.46296296f;
        RectF rectF3 = rectF2;
        el0Var7.b = zzb.f(pl.M(20.0f), 0.6f, pl.M(62.0f), 0.48076922f);
        el0Var6.a = pl.M(65.0f) * 0.46296296f;
        el0Var6.b = zzb.f(pl.M(20.0f), 0.6f, pl.M(65.0f), 0.48076922f);
        float f10 = fd5Var.F2;
        float f11 = fd5Var.E2;
        if (f10 != f11) {
            float f12 = fd5Var.G2;
            f = 0.0f;
            float f13 = (j2 * f12) + f11;
            fd5Var.E2 = f13;
            if (f12 > 0.0f) {
                if (f13 > f10) {
                    fd5Var.E2 = f10;
                }
            } else if (f13 < f10) {
                fd5Var.E2 = f10;
            }
        } else {
            f = 0.0f;
        }
        ed5 ed5Var5 = fd5Var.B3;
        if (ed5Var5 != null) {
            if (ed5Var5.i == 3) {
                radialProgressView4.I = true;
                if (Math.abs(radialProgressView4.n) < 360.0f) {
                    f3 = 1.0f;
                    z = false;
                    if (z) {
                        float f14 = fd5Var.A3;
                        if (f14 != f3) {
                            ed5 ed5Var6 = fd5Var.B3;
                            if (ed5Var6 == null || ed5Var6.i != 3) {
                                f9 = (j2 / 180.0f) + f14;
                                fd5Var.A3 = f9;
                            } else {
                                f9 = (j2 / 100.0f) + f14;
                                fd5Var.A3 = f9;
                            }
                            if (f9 >= 1.0f) {
                                fd5Var.A3 = 1.0f;
                                fd5Var.B3 = null;
                                ed5 ed5Var7 = fd5Var.C3;
                                if (ed5Var7 != null && ed5Var7.i == 3) {
                                    radialProgressView4.I = false;
                                }
                            }
                            fd5Var.L3 = true;
                        }
                        if (!fd5Var.L3 || (ed5Var3 = fd5Var.C3) == null) {
                            paint = paint4;
                            matrix = matrix2;
                            radialProgressView = radialProgressView4;
                            b = 3;
                        } else {
                            fd5Var.L3 = false;
                            ed5 ed5Var8 = fd5Var.B3;
                            if (ed5Var8 != null) {
                                fd5Var.P0(iArr, ed5Var8.i);
                                int i7 = iArr[0];
                                b = 3;
                                int i8 = iArr[1];
                                int i9 = iArr[2];
                                radialProgressView = radialProgressView4;
                                int i10 = iArr[3];
                                matrix = matrix2;
                                fd5Var.P0(iArr, fd5Var.C3.i);
                                paint = paint4;
                                i3 = mo2.f(fd5Var.A3, i7, iArr[0]);
                                i4 = mo2.f(fd5Var.A3, i8, iArr[1]);
                                i5 = mo2.f(fd5Var.A3, i9, iArr[2]);
                                i6 = mo2.f(fd5Var.A3, i10, iArr[3]);
                            } else {
                                paint = paint4;
                                matrix = matrix2;
                                radialProgressView = radialProgressView4;
                                b = 3;
                                fd5Var.P0(iArr, ed5Var3.i);
                                i3 = iArr[0];
                                i4 = iArr[1];
                                i5 = iArr[2];
                                i6 = iArr[3];
                            }
                            if (this.e != i3) {
                                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, pl.M(45.454548f), new int[]{mo2.o(i3, 60), mo2.o(i3, 0)}, (float[]) null, Shader.TileMode.CLAMP);
                                fd5Var.H2 = radialGradient;
                                paint5.setShader(radialGradient);
                                this.e = i3;
                            }
                            nscVar2.a(i5, i4);
                            nscVar.a(i5, i4);
                            fd5Var.n1.a(i5, i4);
                            fd5Var.l1.a(i5, i4);
                            nsc nscVar4 = fd5Var.p1;
                            int i11 = wtb.uh;
                            nscVar4.a(wtb.w0(null, i11, false), wtb.w0(null, i11, false));
                            fd5Var.m1.a(i4, i6);
                        }
                        ed5 ed5Var9 = fd5Var.C3;
                        if (ed5Var9 != null) {
                            byte b3 = ed5Var9.i;
                            boolean z4 = b3 == 1 || b3 == 0 || fd5.c1(b3);
                            ed5 ed5Var10 = fd5Var.C3;
                            b2 = b;
                            z3 = ed5Var10.i != b2;
                            z2 = z4;
                            ed5Var9 = ed5Var10;
                        } else {
                            b2 = b;
                            z2 = false;
                            z3 = false;
                        }
                        if (fd5Var.B3 == null || ed5Var9 == null || ed5Var9.i != b2) {
                            float f15 = fd5Var.E3;
                            if (z2) {
                                if (f15 != 1.0f) {
                                    float f16 = (j2 / 350.0f) + f15;
                                    fd5Var.E3 = f16;
                                    if (f16 > 1.0f) {
                                        fd5Var.E3 = 1.0f;
                                    }
                                }
                            } else if (f15 != 0.0f) {
                                float f17 = f15 - (j2 / 350.0f);
                                fd5Var.E3 = f17;
                                if (f17 < 0.0f) {
                                    fd5Var.E3 = 0.0f;
                                }
                            }
                        } else {
                            float f18 = fd5Var.E3 - (j2 / 180.0f);
                            fd5Var.E3 = f18;
                            if (f18 < f) {
                                fd5Var.E3 = f;
                            }
                        }
                        float f19 = fd5Var.F3;
                        if (z3) {
                            if (f19 != 1.0f) {
                                float f20 = (j2 / 350.0f) + f19;
                                fd5Var.F3 = f20;
                                if (f20 > 1.0f) {
                                    fd5Var.F3 = 1.0f;
                                }
                            }
                        } else if (f19 != 0.0f) {
                            float f21 = f19 - (j2 / 350.0f);
                            fd5Var.F3 = f21;
                            if (f21 < 0.0f) {
                                fd5Var.F3 = 0.0f;
                            }
                        }
                    } else {
                        paint = paint4;
                        matrix = matrix2;
                        radialProgressView = radialProgressView4;
                    }
                    float interpolation = (this.d.getInterpolation(fd5Var.E3) * 0.6f) + 0.4f;
                    el0Var6.e(fd5Var.E2, 1.0f);
                    el0Var7.e(fd5Var.E2, 1.0f);
                    ed5Var = fd5Var.B3;
                    if (ed5Var == null && (ed5Var2 = fd5Var.C3) != null) {
                        if (ed5Var2.i == 3) {
                            paint3 = paint6;
                            float f22 = fd5Var.A3;
                            paint3.setShader(ed5Var.g);
                            f8 = f22;
                        } else if (ed5Var.i == 3) {
                            f8 = 1.0f - fd5Var.A3;
                            Shader shader = ed5Var2.g;
                            paint3 = paint6;
                            paint3.setShader(shader);
                        } else {
                            paint2 = paint6;
                            canvas2 = canvas;
                        }
                        Paint paint7 = paint;
                        paint7.setColor(pl.S0(fd5Var.J3, 1.0f, wtb.w0(null, wtb.bh, false), wtb.w0(null, wtb.Bh, false)));
                        float measuredWidth3 = (int) ((nscVar3.getMeasuredWidth() / 2.0f) + nscVar3.getX());
                        float y2 = (int) (nscVar3.getY() + pl.M(25.0f));
                        Matrix matrix3 = matrix;
                        matrix3.setTranslate(measuredWidth3, y2);
                        fd5Var.H2.setLocalMatrix(matrix3);
                        paint3.setAlpha(76);
                        canvas.save();
                        canvas.scale(nscVar3.getScaleX() * 1.0f, nscVar3.getScaleY() * 1.0f, measuredWidth3, y2);
                        canvas.save();
                        float x = a10.x(0.807f, fd5Var.E2, 0.5f, 0.878f) * fd5Var.F3;
                        canvas.scale(x, x, measuredWidth3, y2);
                        canvas.save();
                        canvas.scale(1.2f, 1.2f, measuredWidth3, y2);
                        canvas.drawCircle(measuredWidth3, y2, pl.M(160.0f), paint5);
                        canvas.restore();
                        canvas.restore();
                        if (fd5Var.P2 != null) {
                            canvas.save();
                            float f23 = zzb.f(0.807f, fd5Var.E2, 0.878f, interpolation);
                            canvas.scale(f23, f23, measuredWidth3, y2);
                            el0Var6.a(measuredWidth3, y2, canvas, paint3);
                            canvas.restore();
                            canvas.save();
                            float f24 = zzb.f(0.704f, fd5Var.E2, 0.926f, interpolation);
                            canvas.scale(f24, f24, measuredWidth3, y2);
                            el0Var7.a(measuredWidth3, y2, canvas, paint3);
                            canvas.restore();
                        }
                        paint3.setAlpha(es7.d4);
                        if (z) {
                            canvas.drawCircle(measuredWidth3, y2, pl.M(25.909092f), paint3);
                            paint3.setColor(wtb.w0(null, wtb.Fh, false));
                            if (f8 != 0.0f) {
                                paint3.setAlpha((int) (f8 * 255.0f));
                                paint3.setShader(null);
                                canvas.drawCircle(measuredWidth3, y2, pl.M(25.909092f), paint3);
                            }
                        }
                        canvas.drawCircle(measuredWidth3, y2, pl.M(25.0f) * f8, paint7);
                        if (!z) {
                            radialProgressView.a(canvas, measuredWidth3, y2);
                        }
                        canvas.restore();
                        super.dispatchDraw(canvas);
                        if (fd5Var.P3.r == null) {
                            return;
                        }
                        invalidate();
                        return;
                    }
                    canvas2 = canvas;
                    paint2 = paint6;
                    RadialProgressView radialProgressView5 = radialProgressView;
                    Matrix matrix4 = matrix;
                    i2 = 0;
                    for (i = 2; i2 < i; i = 2) {
                        float M2 = pl.M(25.909092f);
                        if (i2 == 0 && fd5Var.B3 != null) {
                            if (!fd5Var.d1()) {
                                paint2.setShader(fd5Var.B3.g);
                            }
                            f5 = 1.0f - fd5Var.A3;
                            if (fd5Var.B3.i == 3) {
                                M = pl.M(2.0f);
                                M2 -= M * f5;
                            }
                            if (paint2.getShader() == null) {
                            }
                            f6 = M2;
                            f7 = f5;
                            if (fd5Var.d1()) {
                            }
                            measuredWidth = (int) ((nscVar3.getMeasuredWidth() / 2.0f) + nscVar3.getX());
                            y = (int) (nscVar3.getY() + pl.M(25.0f));
                            matrix4.setTranslate(measuredWidth, y);
                            fd5Var.H2.setLocalMatrix(matrix4);
                            paint2.setAlpha((int) (f7 * 76.0f * fd5Var.K2));
                            canvas2.save();
                            canvas2.scale(nscVar3.getScaleX() * 1.0f, nscVar3.getScaleX() * 1.0f, measuredWidth, y);
                            canvas2.save();
                            float x2 = a10.x(0.807f, fd5Var.E2, 0.5f, 0.878f) * fd5Var.F3;
                            canvas2.scale(x2, x2, measuredWidth, y);
                            if (i2 == 1) {
                                canvas2.save();
                                canvas2.scale(1.2f, 1.2f, measuredWidth, y);
                                int alpha = paint5.getAlpha();
                                paint5.setAlpha((int) ((1.0f - fd5Var.k5.e) * alpha * fd5Var.K2));
                                canvas2.drawCircle(measuredWidth, y, pl.M(160.0f), paint5);
                                paint5.setAlpha(alpha);
                                canvas2.restore();
                            }
                            canvas2.restore();
                            if (fd5Var.d1()) {
                            }
                            el0Var2 = el0Var4;
                            el0Var5 = el0Var3;
                            if (fd5.q5) {
                            }
                            float measuredWidth4 = (getMeasuredWidth() / 2.0f) - pl.M(21.0f);
                            float M3 = pl.M(24.0f);
                            float f25 = (f6 - measuredWidth4) + measuredWidth4;
                            float f26 = fd5Var.K2;
                            float f27 = f25 * f26;
                            float f28 = ((f6 - M3) + M3) * f26;
                            float f29 = measuredWidth + f27;
                            f4 = interpolation;
                            el0Var = el0Var5;
                            rectF = rectF3;
                            rectF.set(measuredWidth - f27, y - f28, f29, y + f28);
                            float M4 = (f6 - pl.M(4.0f)) + pl.M(4.0f);
                            paint2.setAlpha((int) (paint2.getAlpha() * fd5Var.K2));
                            canvas2.drawRoundRect(rectF, M4, M4, paint2);
                            if (i2 == 1) {
                            }
                            radialProgressView2 = radialProgressView3;
                            canvas2.restore();
                            if (rb5Var != null) {
                                paint2.setAlpha((int) (rb5Var.getAlpha() * 255.0f));
                                float x3 = rb5Var.getX() - getX();
                                float y3 = rb5Var.getY() - getY();
                                rectF.set(x3, y3, rb5Var.getMeasuredWidth() + x3, rb5Var.getMeasuredHeight() + y3);
                                canvas2.save();
                                canvas2.scale(rb5Var.getScaleX(), rb5Var.getScaleY(), rectF.centerX(), rectF.centerY());
                                canvas2.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), paint2);
                                canvas2.restore();
                            }
                        } else if (i2 != 1 || fd5Var.C3 == null) {
                            f4 = interpolation;
                            radialProgressView2 = radialProgressView5;
                            el0Var = el0Var6;
                            el0Var2 = el0Var7;
                            rectF = rectF3;
                        } else {
                            if (!fd5Var.d1()) {
                                paint2.setShader(fd5Var.C3.g);
                            }
                            f5 = fd5Var.A3;
                            if (fd5Var.C3.i == 3) {
                                M = pl.M(2.0f);
                                M2 -= M * f5;
                            }
                            if (paint2.getShader() == null || fd5Var.d1()) {
                                f6 = M2;
                                f7 = f5;
                            } else {
                                f6 = M2;
                                f7 = f5;
                                paint2.setColor(pl.S0(fd5Var.J3, 1.0f, wtb.w0(null, wtb.bh, false), wtb.w0(null, wtb.Bh, false)));
                            }
                            if (fd5Var.d1()) {
                                radialProgressView3 = radialProgressView5;
                                el0Var3 = el0Var6;
                                el0Var4 = el0Var7;
                            } else {
                                int w0 = wtb.w0(null, wtb.Ch, false);
                                int i12 = wtb.Bh;
                                radialProgressView3 = radialProgressView5;
                                int S0 = pl.S0(fd5Var.J3, 1.0f, w0, wtb.w0(null, i12, false));
                                paint2.setColor(S0);
                                paint2.setShader(null);
                                int i13 = wtb.bh;
                                el0Var4 = el0Var7;
                                el0Var3 = el0Var6;
                                nscVar.a(pl.S0(fd5Var.J3, 1.0f, wtb.w0(null, i13, false), wtb.w0(null, i12, false)), S0);
                                nscVar2.a(pl.S0(fd5Var.J3, 1.0f, wtb.w0(null, i13, false), wtb.w0(null, i12, false)), S0);
                            }
                            measuredWidth = (int) ((nscVar3.getMeasuredWidth() / 2.0f) + nscVar3.getX());
                            y = (int) (nscVar3.getY() + pl.M(25.0f));
                            matrix4.setTranslate(measuredWidth, y);
                            fd5Var.H2.setLocalMatrix(matrix4);
                            paint2.setAlpha((int) (f7 * 76.0f * fd5Var.K2));
                            canvas2.save();
                            canvas2.scale(nscVar3.getScaleX() * 1.0f, nscVar3.getScaleX() * 1.0f, measuredWidth, y);
                            canvas2.save();
                            float x22 = a10.x(0.807f, fd5Var.E2, 0.5f, 0.878f) * fd5Var.F3;
                            canvas2.scale(x22, x22, measuredWidth, y);
                            if (i2 == 1 && !fd5Var.d1() && hc6.e(512)) {
                                canvas2.save();
                                canvas2.scale(1.2f, 1.2f, measuredWidth, y);
                                int alpha2 = paint5.getAlpha();
                                paint5.setAlpha((int) ((1.0f - fd5Var.k5.e) * alpha2 * fd5Var.K2));
                                canvas2.drawCircle(measuredWidth, y, pl.M(160.0f), paint5);
                                paint5.setAlpha(alpha2);
                                canvas2.restore();
                            }
                            canvas2.restore();
                            if (!fd5Var.d1() || fd5Var.K2 <= 0.0f) {
                                el0Var2 = el0Var4;
                                el0Var5 = el0Var3;
                            } else {
                                canvas2.save();
                                float x4 = a10.x(0.807f, fd5Var.E2, interpolation, 0.878f);
                                canvas2.scale(x4, x4, measuredWidth, y);
                                el0Var5 = el0Var3;
                                el0Var5.a(measuredWidth, y, canvas2, paint2);
                                canvas2.restore();
                                canvas2.save();
                                float x5 = a10.x(0.704f, fd5Var.E2, interpolation, 0.926f);
                                canvas2.scale(x5, x5, measuredWidth, y);
                                el0Var2 = el0Var4;
                                el0Var2.a(measuredWidth, y, canvas2, paint2);
                                canvas2.restore();
                            }
                            if (fd5.q5) {
                                if (i2 == 0) {
                                    paint2.setAlpha(es7.d4);
                                } else {
                                    paint2.setAlpha((int) (f7 * 255.0f));
                                }
                            } else if (i2 == 0) {
                                paint2.setAlpha((int) (fd5Var.L2 * 255.0f));
                            } else {
                                paint2.setAlpha((int) (f7 * 255.0f * fd5Var.L2));
                            }
                            float measuredWidth42 = (getMeasuredWidth() / 2.0f) - pl.M(21.0f);
                            float M32 = pl.M(24.0f);
                            float f252 = (f6 - measuredWidth42) + measuredWidth42;
                            float f262 = fd5Var.K2;
                            float f272 = f252 * f262;
                            float f282 = ((f6 - M32) + M32) * f262;
                            float f292 = measuredWidth + f272;
                            f4 = interpolation;
                            el0Var = el0Var5;
                            rectF = rectF3;
                            rectF.set(measuredWidth - f272, y - f282, f292, y + f282);
                            float M42 = (f6 - pl.M(4.0f)) + pl.M(4.0f);
                            paint2.setAlpha((int) (paint2.getAlpha() * fd5Var.K2));
                            canvas2.drawRoundRect(rectF, M42, M42, paint2);
                            if (i2 == 1 || fd5Var.C3.i != 3) {
                                radialProgressView2 = radialProgressView3;
                            } else {
                                radialProgressView2 = radialProgressView3;
                                radialProgressView2.a(canvas2, measuredWidth, y);
                            }
                            canvas2.restore();
                            if (rb5Var != null && rb5Var.getVisibility() == 0) {
                                paint2.setAlpha((int) (rb5Var.getAlpha() * 255.0f));
                                float x32 = rb5Var.getX() - getX();
                                float y32 = rb5Var.getY() - getY();
                                rectF.set(x32, y32, rb5Var.getMeasuredWidth() + x32, rb5Var.getMeasuredHeight() + y32);
                                canvas2.save();
                                canvas2.scale(rb5Var.getScaleX(), rb5Var.getScaleY(), rectF.centerX(), rectF.centerY());
                                canvas2.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), paint2);
                                canvas2.restore();
                            }
                        }
                        i2++;
                        rectF3 = rectF;
                        el0Var7 = el0Var2;
                        radialProgressView5 = radialProgressView2;
                        interpolation = f4;
                        el0Var6 = el0Var;
                    }
                    super.dispatchDraw(canvas);
                    if (fd5Var.P3.r == null) {
                    }
                }
            } else {
                ed5 ed5Var11 = fd5Var.C3;
                if (ed5Var11 != null && ed5Var11.i == 3) {
                    radialProgressView4.I = true;
                    f2 = 1.0f;
                    radialProgressView4.J = 1.0f;
                    f3 = f2;
                    z = true;
                    if (z) {
                    }
                    float interpolation2 = (this.d.getInterpolation(fd5Var.E3) * 0.6f) + 0.4f;
                    el0Var6.e(fd5Var.E2, 1.0f);
                    el0Var7.e(fd5Var.E2, 1.0f);
                    ed5Var = fd5Var.B3;
                    if (ed5Var == null) {
                    }
                    canvas2 = canvas;
                    paint2 = paint6;
                    RadialProgressView radialProgressView52 = radialProgressView;
                    Matrix matrix42 = matrix;
                    i2 = 0;
                    while (i2 < i) {
                    }
                    super.dispatchDraw(canvas);
                    if (fd5Var.P3.r == null) {
                    }
                }
            }
        }
        f2 = 1.0f;
        f3 = f2;
        z = true;
        if (z) {
        }
        float interpolation22 = (this.d.getInterpolation(fd5Var.E3) * 0.6f) + 0.4f;
        el0Var6.e(fd5Var.E2, 1.0f);
        el0Var7.e(fd5Var.E2, 1.0f);
        ed5Var = fd5Var.B3;
        if (ed5Var == null) {
        }
        canvas2 = canvas;
        paint2 = paint6;
        RadialProgressView radialProgressView522 = radialProgressView;
        Matrix matrix422 = matrix;
        i2 = 0;
        while (i2 < i) {
        }
        super.dispatchDraw(canvas);
        if (fd5Var.P3.r == null) {
        }
    }
}
