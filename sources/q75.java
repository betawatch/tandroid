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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class q75 extends ja5 {
    public final OvershootInterpolator d;
    public int e;
    public final /* synthetic */ ha5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q75(ha5 ha5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = ha5Var;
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
        ga5 ga5Var;
        Canvas canvas2;
        Paint paint2;
        int i;
        int i2;
        float f4;
        RadialProgressView radialProgressView2;
        gk0 gk0Var;
        gk0 gk0Var2;
        RectF rectF;
        float f5;
        int M;
        float f6;
        float f7;
        RadialProgressView radialProgressView3;
        gk0 gk0Var3;
        gk0 gk0Var4;
        float measuredWidth;
        float y;
        gk0 gk0Var5;
        ga5 ga5Var2;
        Paint paint3;
        float f8;
        byte b;
        byte b2;
        boolean z2;
        boolean z3;
        ga5 ga5Var3;
        int i3;
        int i4;
        int i5;
        int i6;
        float f9;
        ha5 ha5Var = this.f;
        Paint paint4 = ha5Var.C3;
        dpc dpcVar = ha5Var.s1;
        dpc dpcVar2 = ha5Var.u1;
        Matrix matrix2 = ha5Var.M2;
        RadialProgressView radialProgressView4 = ha5Var.X1;
        gk0 gk0Var6 = ha5Var.H2;
        gk0 gk0Var7 = ha5Var.G2;
        RectF rectF2 = ha5Var.p2;
        Paint paint5 = ha5Var.N2;
        u85 u85Var = ha5Var.M1;
        int[] iArr = ha5Var.Q3;
        dpc dpcVar3 = ha5Var.v1;
        Paint paint6 = ha5Var.B3;
        if (ha5Var.d4 && ha5Var.Z3) {
            return;
        }
        int measuredWidth2 = (getMeasuredWidth() - getMeasuredHeight()) / 2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - ha5Var.H3;
        ha5Var.H3 = elapsedRealtime;
        if (j > 20) {
            j = 17;
        }
        long j2 = j;
        ga5 ga5Var4 = ha5Var.G3;
        if (ga5Var4 != null) {
            ga5Var4.b(0, measuredWidth2, getMeasuredHeight(), j2, ha5Var.I2);
        }
        gk0Var7.a = gl.M(62.0f) * 0.46296296f;
        RectF rectF3 = rectF2;
        gk0Var7.b = mqb.z(gl.M(20.0f), 0.6f, gl.M(62.0f), 0.48076922f);
        gk0Var6.a = gl.M(65.0f) * 0.46296296f;
        gk0Var6.b = mqb.z(gl.M(20.0f), 0.6f, gl.M(65.0f), 0.48076922f);
        float f10 = ha5Var.J2;
        float f11 = ha5Var.I2;
        if (f10 != f11) {
            float f12 = ha5Var.K2;
            f = 0.0f;
            float f13 = (j2 * f12) + f11;
            ha5Var.I2 = f13;
            if (f12 > 0.0f) {
                if (f13 > f10) {
                    ha5Var.I2 = f10;
                }
            } else if (f13 < f10) {
                ha5Var.I2 = f10;
            }
        } else {
            f = 0.0f;
        }
        ga5 ga5Var5 = ha5Var.F3;
        if (ga5Var5 != null) {
            if (ga5Var5.i == 3) {
                radialProgressView4.I = true;
                if (Math.abs(radialProgressView4.n) < 360.0f) {
                    f3 = 1.0f;
                    z = false;
                    if (z) {
                        float f14 = ha5Var.E3;
                        if (f14 != f3) {
                            ga5 ga5Var6 = ha5Var.F3;
                            if (ga5Var6 == null || ga5Var6.i != 3) {
                                f9 = (j2 / 180.0f) + f14;
                                ha5Var.E3 = f9;
                            } else {
                                f9 = (j2 / 100.0f) + f14;
                                ha5Var.E3 = f9;
                            }
                            if (f9 >= 1.0f) {
                                ha5Var.E3 = 1.0f;
                                ha5Var.F3 = null;
                                ga5 ga5Var7 = ha5Var.G3;
                                if (ga5Var7 != null && ga5Var7.i == 3) {
                                    radialProgressView4.I = false;
                                }
                            }
                            ha5Var.P3 = true;
                        }
                        if (!ha5Var.P3 || (ga5Var3 = ha5Var.G3) == null) {
                            paint = paint4;
                            matrix = matrix2;
                            radialProgressView = radialProgressView4;
                            b = 3;
                        } else {
                            ha5Var.P3 = false;
                            ga5 ga5Var8 = ha5Var.F3;
                            if (ga5Var8 != null) {
                                ha5Var.V0(iArr, ga5Var8.i);
                                int i7 = iArr[0];
                                b = 3;
                                int i8 = iArr[1];
                                int i9 = iArr[2];
                                radialProgressView = radialProgressView4;
                                int i10 = iArr[3];
                                matrix = matrix2;
                                ha5Var.V0(iArr, ha5Var.G3.i);
                                paint = paint4;
                                i3 = en2.f(ha5Var.E3, i7, iArr[0]);
                                i4 = en2.f(ha5Var.E3, i8, iArr[1]);
                                i5 = en2.f(ha5Var.E3, i9, iArr[2]);
                                i6 = en2.f(ha5Var.E3, i10, iArr[3]);
                            } else {
                                paint = paint4;
                                matrix = matrix2;
                                radialProgressView = radialProgressView4;
                                b = 3;
                                ha5Var.V0(iArr, ga5Var3.i);
                                i3 = iArr[0];
                                i4 = iArr[1];
                                i5 = iArr[2];
                                i6 = iArr[3];
                            }
                            if (this.e != i3) {
                                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, gl.M(45.454548f), new int[]{en2.o(i3, 60), en2.o(i3, 0)}, (float[]) null, Shader.TileMode.CLAMP);
                                ha5Var.L2 = radialGradient;
                                paint5.setShader(radialGradient);
                                this.e = i3;
                            }
                            dpcVar2.a(i5, i4);
                            dpcVar.a(i5, i4);
                            ha5Var.r1.a(i5, i4);
                            ha5Var.p1.a(i5, i4);
                            dpc dpcVar4 = ha5Var.t1;
                            int i11 = pqb.uh;
                            dpcVar4.a(pqb.w0(null, i11, false), pqb.w0(null, i11, false));
                            ha5Var.q1.a(i4, i6);
                        }
                        ga5 ga5Var9 = ha5Var.G3;
                        if (ga5Var9 != null) {
                            byte b3 = ga5Var9.i;
                            boolean z4 = b3 == 1 || b3 == 0 || ha5.i1(b3);
                            ga5 ga5Var10 = ha5Var.G3;
                            b2 = b;
                            z3 = ga5Var10.i != b2;
                            z2 = z4;
                            ga5Var9 = ga5Var10;
                        } else {
                            b2 = b;
                            z2 = false;
                            z3 = false;
                        }
                        if (ha5Var.F3 == null || ga5Var9 == null || ga5Var9.i != b2) {
                            float f15 = ha5Var.I3;
                            if (z2) {
                                if (f15 != 1.0f) {
                                    float f16 = (j2 / 350.0f) + f15;
                                    ha5Var.I3 = f16;
                                    if (f16 > 1.0f) {
                                        ha5Var.I3 = 1.0f;
                                    }
                                }
                            } else if (f15 != 0.0f) {
                                float f17 = f15 - (j2 / 350.0f);
                                ha5Var.I3 = f17;
                                if (f17 < 0.0f) {
                                    ha5Var.I3 = 0.0f;
                                }
                            }
                        } else {
                            float f18 = ha5Var.I3 - (j2 / 180.0f);
                            ha5Var.I3 = f18;
                            if (f18 < f) {
                                ha5Var.I3 = f;
                            }
                        }
                        float f19 = ha5Var.J3;
                        if (z3) {
                            if (f19 != 1.0f) {
                                float f20 = (j2 / 350.0f) + f19;
                                ha5Var.J3 = f20;
                                if (f20 > 1.0f) {
                                    ha5Var.J3 = 1.0f;
                                }
                            }
                        } else if (f19 != 0.0f) {
                            float f21 = f19 - (j2 / 350.0f);
                            ha5Var.J3 = f21;
                            if (f21 < 0.0f) {
                                ha5Var.J3 = 0.0f;
                            }
                        }
                    } else {
                        paint = paint4;
                        matrix = matrix2;
                        radialProgressView = radialProgressView4;
                    }
                    float interpolation = (this.d.getInterpolation(ha5Var.I3) * 0.6f) + 0.4f;
                    gk0Var6.e(ha5Var.I2, 1.0f);
                    gk0Var7.e(ha5Var.I2, 1.0f);
                    ga5Var = ha5Var.F3;
                    if (ga5Var == null && (ga5Var2 = ha5Var.G3) != null) {
                        if (ga5Var2.i == 3) {
                            paint3 = paint6;
                            float f22 = ha5Var.E3;
                            paint3.setShader(ga5Var.g);
                            f8 = f22;
                        } else if (ga5Var.i == 3) {
                            f8 = 1.0f - ha5Var.E3;
                            Shader shader = ga5Var2.g;
                            paint3 = paint6;
                            paint3.setShader(shader);
                        } else {
                            paint2 = paint6;
                            canvas2 = canvas;
                        }
                        Paint paint7 = paint;
                        paint7.setColor(gl.S0(ha5Var.N3, 1.0f, pqb.w0(null, pqb.bh, false), pqb.w0(null, pqb.Bh, false)));
                        float measuredWidth3 = (int) ((dpcVar3.getMeasuredWidth() / 2.0f) + dpcVar3.getX());
                        float y2 = (int) (dpcVar3.getY() + gl.M(25.0f));
                        Matrix matrix3 = matrix;
                        matrix3.setTranslate(measuredWidth3, y2);
                        ha5Var.L2.setLocalMatrix(matrix3);
                        paint3.setAlpha(76);
                        canvas.save();
                        canvas.scale(dpcVar3.getScaleX() * 1.0f, dpcVar3.getScaleY() * 1.0f, measuredWidth3, y2);
                        canvas.save();
                        float x = b00.x(0.807f, ha5Var.I2, 0.5f, 0.878f) * ha5Var.J3;
                        canvas.scale(x, x, measuredWidth3, y2);
                        canvas.save();
                        canvas.scale(1.2f, 1.2f, measuredWidth3, y2);
                        canvas.drawCircle(measuredWidth3, y2, gl.M(160.0f), paint5);
                        canvas.restore();
                        canvas.restore();
                        if (ha5Var.T2 != null) {
                            canvas.save();
                            float z5 = mqb.z(0.807f, ha5Var.I2, 0.878f, interpolation);
                            canvas.scale(z5, z5, measuredWidth3, y2);
                            gk0Var6.a(measuredWidth3, y2, canvas, paint3);
                            canvas.restore();
                            canvas.save();
                            float z6 = mqb.z(0.704f, ha5Var.I2, 0.926f, interpolation);
                            canvas.scale(z6, z6, measuredWidth3, y2);
                            gk0Var7.a(measuredWidth3, y2, canvas, paint3);
                            canvas.restore();
                        }
                        paint3.setAlpha(ep7.d4);
                        if (z) {
                            canvas.drawCircle(measuredWidth3, y2, gl.M(25.909092f), paint3);
                            paint3.setColor(pqb.w0(null, pqb.Fh, false));
                            if (f8 != 0.0f) {
                                paint3.setAlpha((int) (f8 * 255.0f));
                                paint3.setShader(null);
                                canvas.drawCircle(measuredWidth3, y2, gl.M(25.909092f), paint3);
                            }
                        }
                        canvas.drawCircle(measuredWidth3, y2, gl.M(25.0f) * f8, paint7);
                        if (!z) {
                            radialProgressView.a(canvas, measuredWidth3, y2);
                        }
                        canvas.restore();
                        super.dispatchDraw(canvas);
                        if (ha5Var.T3.r == null) {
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
                        float M2 = gl.M(25.909092f);
                        if (i2 == 0 && ha5Var.F3 != null) {
                            if (!ha5Var.j1()) {
                                paint2.setShader(ha5Var.F3.g);
                            }
                            f5 = 1.0f - ha5Var.E3;
                            if (ha5Var.F3.i == 3) {
                                M = gl.M(2.0f);
                                M2 -= M * f5;
                            }
                            if (paint2.getShader() == null) {
                            }
                            f6 = M2;
                            f7 = f5;
                            if (ha5Var.j1()) {
                            }
                            measuredWidth = (int) ((dpcVar3.getMeasuredWidth() / 2.0f) + dpcVar3.getX());
                            y = (int) (dpcVar3.getY() + gl.M(25.0f));
                            matrix4.setTranslate(measuredWidth, y);
                            ha5Var.L2.setLocalMatrix(matrix4);
                            paint2.setAlpha((int) (f7 * 76.0f * ha5Var.O2));
                            canvas2.save();
                            canvas2.scale(dpcVar3.getScaleX() * 1.0f, dpcVar3.getScaleX() * 1.0f, measuredWidth, y);
                            canvas2.save();
                            float x2 = b00.x(0.807f, ha5Var.I2, 0.5f, 0.878f) * ha5Var.J3;
                            canvas2.scale(x2, x2, measuredWidth, y);
                            if (i2 == 1) {
                                canvas2.save();
                                canvas2.scale(1.2f, 1.2f, measuredWidth, y);
                                int alpha = paint5.getAlpha();
                                paint5.setAlpha((int) ((1.0f - ha5Var.o5.e) * alpha * ha5Var.O2));
                                canvas2.drawCircle(measuredWidth, y, gl.M(160.0f), paint5);
                                paint5.setAlpha(alpha);
                                canvas2.restore();
                            }
                            canvas2.restore();
                            if (ha5Var.j1()) {
                            }
                            gk0Var2 = gk0Var4;
                            gk0Var5 = gk0Var3;
                            if (ha5.u5) {
                            }
                            float measuredWidth4 = (getMeasuredWidth() / 2.0f) - gl.M(21.0f);
                            float M3 = gl.M(24.0f);
                            float f23 = (f6 - measuredWidth4) + measuredWidth4;
                            float f24 = ha5Var.O2;
                            float f25 = f23 * f24;
                            float f26 = ((f6 - M3) + M3) * f24;
                            float f27 = measuredWidth + f25;
                            f4 = interpolation;
                            gk0Var = gk0Var5;
                            rectF = rectF3;
                            rectF.set(measuredWidth - f25, y - f26, f27, y + f26);
                            float M4 = (f6 - gl.M(4.0f)) + gl.M(4.0f);
                            paint2.setAlpha((int) (paint2.getAlpha() * ha5Var.O2));
                            canvas2.drawRoundRect(rectF, M4, M4, paint2);
                            if (i2 == 1) {
                            }
                            radialProgressView2 = radialProgressView3;
                            canvas2.restore();
                            if (u85Var != null) {
                                paint2.setAlpha((int) (u85Var.getAlpha() * 255.0f));
                                float x3 = u85Var.getX() - getX();
                                float y3 = u85Var.getY() - getY();
                                rectF.set(x3, y3, u85Var.getMeasuredWidth() + x3, u85Var.getMeasuredHeight() + y3);
                                canvas2.save();
                                canvas2.scale(u85Var.getScaleX(), u85Var.getScaleY(), rectF.centerX(), rectF.centerY());
                                canvas2.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), paint2);
                                canvas2.restore();
                            }
                        } else if (i2 != 1 || ha5Var.G3 == null) {
                            f4 = interpolation;
                            radialProgressView2 = radialProgressView5;
                            gk0Var = gk0Var6;
                            gk0Var2 = gk0Var7;
                            rectF = rectF3;
                        } else {
                            if (!ha5Var.j1()) {
                                paint2.setShader(ha5Var.G3.g);
                            }
                            f5 = ha5Var.E3;
                            if (ha5Var.G3.i == 3) {
                                M = gl.M(2.0f);
                                M2 -= M * f5;
                            }
                            if (paint2.getShader() == null || ha5Var.j1()) {
                                f6 = M2;
                                f7 = f5;
                            } else {
                                f6 = M2;
                                f7 = f5;
                                paint2.setColor(gl.S0(ha5Var.N3, 1.0f, pqb.w0(null, pqb.bh, false), pqb.w0(null, pqb.Bh, false)));
                            }
                            if (ha5Var.j1()) {
                                radialProgressView3 = radialProgressView5;
                                gk0Var3 = gk0Var6;
                                gk0Var4 = gk0Var7;
                            } else {
                                int w0 = pqb.w0(null, pqb.Ch, false);
                                int i12 = pqb.Bh;
                                radialProgressView3 = radialProgressView5;
                                int S0 = gl.S0(ha5Var.N3, 1.0f, w0, pqb.w0(null, i12, false));
                                paint2.setColor(S0);
                                paint2.setShader(null);
                                int i13 = pqb.bh;
                                gk0Var4 = gk0Var7;
                                gk0Var3 = gk0Var6;
                                dpcVar.a(gl.S0(ha5Var.N3, 1.0f, pqb.w0(null, i13, false), pqb.w0(null, i12, false)), S0);
                                dpcVar2.a(gl.S0(ha5Var.N3, 1.0f, pqb.w0(null, i13, false), pqb.w0(null, i12, false)), S0);
                            }
                            measuredWidth = (int) ((dpcVar3.getMeasuredWidth() / 2.0f) + dpcVar3.getX());
                            y = (int) (dpcVar3.getY() + gl.M(25.0f));
                            matrix4.setTranslate(measuredWidth, y);
                            ha5Var.L2.setLocalMatrix(matrix4);
                            paint2.setAlpha((int) (f7 * 76.0f * ha5Var.O2));
                            canvas2.save();
                            canvas2.scale(dpcVar3.getScaleX() * 1.0f, dpcVar3.getScaleX() * 1.0f, measuredWidth, y);
                            canvas2.save();
                            float x22 = b00.x(0.807f, ha5Var.I2, 0.5f, 0.878f) * ha5Var.J3;
                            canvas2.scale(x22, x22, measuredWidth, y);
                            if (i2 == 1 && !ha5Var.j1() && l96.e(512)) {
                                canvas2.save();
                                canvas2.scale(1.2f, 1.2f, measuredWidth, y);
                                int alpha2 = paint5.getAlpha();
                                paint5.setAlpha((int) ((1.0f - ha5Var.o5.e) * alpha2 * ha5Var.O2));
                                canvas2.drawCircle(measuredWidth, y, gl.M(160.0f), paint5);
                                paint5.setAlpha(alpha2);
                                canvas2.restore();
                            }
                            canvas2.restore();
                            if (!ha5Var.j1() || ha5Var.O2 <= 0.0f) {
                                gk0Var2 = gk0Var4;
                                gk0Var5 = gk0Var3;
                            } else {
                                canvas2.save();
                                float x4 = b00.x(0.807f, ha5Var.I2, interpolation, 0.878f);
                                canvas2.scale(x4, x4, measuredWidth, y);
                                gk0Var5 = gk0Var3;
                                gk0Var5.a(measuredWidth, y, canvas2, paint2);
                                canvas2.restore();
                                canvas2.save();
                                float x5 = b00.x(0.704f, ha5Var.I2, interpolation, 0.926f);
                                canvas2.scale(x5, x5, measuredWidth, y);
                                gk0Var2 = gk0Var4;
                                gk0Var2.a(measuredWidth, y, canvas2, paint2);
                                canvas2.restore();
                            }
                            if (ha5.u5) {
                                if (i2 == 0) {
                                    paint2.setAlpha(ep7.d4);
                                } else {
                                    paint2.setAlpha((int) (f7 * 255.0f));
                                }
                            } else if (i2 == 0) {
                                paint2.setAlpha((int) (ha5Var.P2 * 255.0f));
                            } else {
                                paint2.setAlpha((int) (f7 * 255.0f * ha5Var.P2));
                            }
                            float measuredWidth42 = (getMeasuredWidth() / 2.0f) - gl.M(21.0f);
                            float M32 = gl.M(24.0f);
                            float f232 = (f6 - measuredWidth42) + measuredWidth42;
                            float f242 = ha5Var.O2;
                            float f252 = f232 * f242;
                            float f262 = ((f6 - M32) + M32) * f242;
                            float f272 = measuredWidth + f252;
                            f4 = interpolation;
                            gk0Var = gk0Var5;
                            rectF = rectF3;
                            rectF.set(measuredWidth - f252, y - f262, f272, y + f262);
                            float M42 = (f6 - gl.M(4.0f)) + gl.M(4.0f);
                            paint2.setAlpha((int) (paint2.getAlpha() * ha5Var.O2));
                            canvas2.drawRoundRect(rectF, M42, M42, paint2);
                            if (i2 == 1 || ha5Var.G3.i != 3) {
                                radialProgressView2 = radialProgressView3;
                            } else {
                                radialProgressView2 = radialProgressView3;
                                radialProgressView2.a(canvas2, measuredWidth, y);
                            }
                            canvas2.restore();
                            if (u85Var != null && u85Var.getVisibility() == 0) {
                                paint2.setAlpha((int) (u85Var.getAlpha() * 255.0f));
                                float x32 = u85Var.getX() - getX();
                                float y32 = u85Var.getY() - getY();
                                rectF.set(x32, y32, u85Var.getMeasuredWidth() + x32, u85Var.getMeasuredHeight() + y32);
                                canvas2.save();
                                canvas2.scale(u85Var.getScaleX(), u85Var.getScaleY(), rectF.centerX(), rectF.centerY());
                                canvas2.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), paint2);
                                canvas2.restore();
                            }
                        }
                        i2++;
                        rectF3 = rectF;
                        gk0Var7 = gk0Var2;
                        radialProgressView5 = radialProgressView2;
                        interpolation = f4;
                        gk0Var6 = gk0Var;
                    }
                    super.dispatchDraw(canvas);
                    if (ha5Var.T3.r == null) {
                    }
                }
            } else {
                ga5 ga5Var11 = ha5Var.G3;
                if (ga5Var11 != null && ga5Var11.i == 3) {
                    radialProgressView4.I = true;
                    f2 = 1.0f;
                    radialProgressView4.J = 1.0f;
                    f3 = f2;
                    z = true;
                    if (z) {
                    }
                    float interpolation2 = (this.d.getInterpolation(ha5Var.I3) * 0.6f) + 0.4f;
                    gk0Var6.e(ha5Var.I2, 1.0f);
                    gk0Var7.e(ha5Var.I2, 1.0f);
                    ga5Var = ha5Var.F3;
                    if (ga5Var == null) {
                    }
                    canvas2 = canvas;
                    paint2 = paint6;
                    RadialProgressView radialProgressView52 = radialProgressView;
                    Matrix matrix42 = matrix;
                    i2 = 0;
                    while (i2 < i) {
                    }
                    super.dispatchDraw(canvas);
                    if (ha5Var.T3.r == null) {
                    }
                }
            }
        }
        f2 = 1.0f;
        f3 = f2;
        z = true;
        if (z) {
        }
        float interpolation22 = (this.d.getInterpolation(ha5Var.I3) * 0.6f) + 0.4f;
        gk0Var6.e(ha5Var.I2, 1.0f);
        gk0Var7.e(ha5Var.I2, 1.0f);
        ga5Var = ha5Var.F3;
        if (ga5Var == null) {
        }
        canvas2 = canvas;
        paint2 = paint6;
        RadialProgressView radialProgressView522 = radialProgressView;
        Matrix matrix422 = matrix;
        i2 = 0;
        while (i2 < i) {
        }
        super.dispatchDraw(canvas);
        if (ha5Var.T3.r == null) {
        }
    }
}
