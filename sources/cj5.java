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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class cj5 extends wl5 {
    public final OvershootInterpolator d;
    public int e;
    public final /* synthetic */ ul5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj5(ul5 ul5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = ul5Var;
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
        tl5 tl5Var;
        Canvas canvas2;
        Paint paint2;
        int i;
        int i2;
        float f4;
        RadialProgressView radialProgressView2;
        gn0 gn0Var;
        gn0 gn0Var2;
        RectF rectF;
        float f5;
        int M;
        float f6;
        float f7;
        RadialProgressView radialProgressView3;
        gn0 gn0Var3;
        gn0 gn0Var4;
        float measuredWidth;
        float y;
        gn0 gn0Var5;
        tl5 tl5Var2;
        Paint paint3;
        float f8;
        byte b;
        byte b2;
        boolean z2;
        boolean z3;
        tl5 tl5Var3;
        int i3;
        int i4;
        int i5;
        int i6;
        float f9;
        ul5 ul5Var = this.f;
        Paint paint4 = ul5Var.B3;
        i8d i8dVar = ul5Var.r1;
        i8d i8dVar2 = ul5Var.t1;
        Matrix matrix2 = ul5Var.L2;
        RadialProgressView radialProgressView4 = ul5Var.W1;
        gn0 gn0Var6 = ul5Var.G2;
        gn0 gn0Var7 = ul5Var.F2;
        RectF rectF2 = ul5Var.o2;
        Paint paint5 = ul5Var.M2;
        gk5 gk5Var = ul5Var.L1;
        int[] iArr = ul5Var.P3;
        i8d i8dVar3 = ul5Var.u1;
        Paint paint6 = ul5Var.A3;
        if (ul5Var.c4 && ul5Var.Y3) {
            return;
        }
        int measuredWidth2 = (getMeasuredWidth() - getMeasuredHeight()) / 2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - ul5Var.G3;
        ul5Var.G3 = elapsedRealtime;
        if (j > 20) {
            j = 17;
        }
        long j2 = j;
        tl5 tl5Var4 = ul5Var.F3;
        if (tl5Var4 != null) {
            tl5Var4.b(0, measuredWidth2, getMeasuredHeight(), j2, ul5Var.H2);
        }
        gn0Var7.a = cn.M(62.0f) * 0.46296296f;
        RectF rectF3 = rectF2;
        gn0Var7.b = bxb.A(cn.M(20.0f), 0.6f, cn.M(62.0f), 0.48076922f);
        gn0Var6.a = cn.M(65.0f) * 0.46296296f;
        gn0Var6.b = bxb.A(cn.M(20.0f), 0.6f, cn.M(65.0f), 0.48076922f);
        float f10 = ul5Var.I2;
        float f11 = ul5Var.H2;
        if (f10 != f11) {
            float f12 = ul5Var.J2;
            f = 0.0f;
            float f13 = (j2 * f12) + f11;
            ul5Var.H2 = f13;
            if (f12 > 0.0f) {
                if (f13 > f10) {
                    ul5Var.H2 = f10;
                }
            } else if (f13 < f10) {
                ul5Var.H2 = f10;
            }
        } else {
            f = 0.0f;
        }
        tl5 tl5Var5 = ul5Var.E3;
        if (tl5Var5 != null) {
            if (tl5Var5.i == 3) {
                radialProgressView4.L = true;
                if (Math.abs(radialProgressView4.n) < 360.0f) {
                    f3 = 1.0f;
                    z = false;
                    if (z) {
                        float f14 = ul5Var.D3;
                        if (f14 != f3) {
                            tl5 tl5Var6 = ul5Var.E3;
                            if (tl5Var6 == null || tl5Var6.i != 3) {
                                f9 = (j2 / 180.0f) + f14;
                                ul5Var.D3 = f9;
                            } else {
                                f9 = (j2 / 100.0f) + f14;
                                ul5Var.D3 = f9;
                            }
                            if (f9 >= 1.0f) {
                                ul5Var.D3 = 1.0f;
                                ul5Var.E3 = null;
                                tl5 tl5Var7 = ul5Var.F3;
                                if (tl5Var7 != null && tl5Var7.i == 3) {
                                    radialProgressView4.L = false;
                                }
                            }
                            ul5Var.O3 = true;
                        }
                        if (!ul5Var.O3 || (tl5Var3 = ul5Var.F3) == null) {
                            paint = paint4;
                            matrix = matrix2;
                            radialProgressView = radialProgressView4;
                            b = 3;
                        } else {
                            ul5Var.O3 = false;
                            tl5 tl5Var8 = ul5Var.E3;
                            if (tl5Var8 != null) {
                                ul5Var.Q0(iArr, tl5Var8.i);
                                int i7 = iArr[0];
                                b = 3;
                                int i8 = iArr[1];
                                int i9 = iArr[2];
                                radialProgressView = radialProgressView4;
                                int i10 = iArr[3];
                                matrix = matrix2;
                                ul5Var.Q0(iArr, ul5Var.F3.i);
                                paint = paint4;
                                i3 = mr2.f(ul5Var.D3, i7, iArr[0]);
                                i4 = mr2.f(ul5Var.D3, i8, iArr[1]);
                                i5 = mr2.f(ul5Var.D3, i9, iArr[2]);
                                i6 = mr2.f(ul5Var.D3, i10, iArr[3]);
                            } else {
                                paint = paint4;
                                matrix = matrix2;
                                radialProgressView = radialProgressView4;
                                b = 3;
                                ul5Var.Q0(iArr, tl5Var3.i);
                                i3 = iArr[0];
                                i4 = iArr[1];
                                i5 = iArr[2];
                                i6 = iArr[3];
                            }
                            if (this.e != i3) {
                                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, cn.M(45.454548f), new int[]{mr2.p(i3, 60), mr2.p(i3, 0)}, (float[]) null, Shader.TileMode.CLAMP);
                                ul5Var.K2 = radialGradient;
                                paint5.setShader(radialGradient);
                                this.e = i3;
                            }
                            i8dVar2.a(i5, i4);
                            i8dVar.a(i5, i4);
                            ul5Var.q1.a(i5, i4);
                            ul5Var.o1.a(i5, i4);
                            i8d i8dVar4 = ul5Var.s1;
                            int i11 = d7c.mh;
                            i8dVar4.a(d7c.v0(null, i11, false), d7c.v0(null, i11, false));
                            ul5Var.p1.a(i4, i6);
                        }
                        tl5 tl5Var9 = ul5Var.F3;
                        if (tl5Var9 != null) {
                            byte b3 = tl5Var9.i;
                            boolean z4 = b3 == 1 || b3 == 0 || ul5.d1(b3);
                            tl5 tl5Var10 = ul5Var.F3;
                            b2 = b;
                            z3 = tl5Var10.i != b2;
                            z2 = z4;
                            tl5Var9 = tl5Var10;
                        } else {
                            b2 = b;
                            z2 = false;
                            z3 = false;
                        }
                        if (ul5Var.E3 == null || tl5Var9 == null || tl5Var9.i != b2) {
                            float f15 = ul5Var.H3;
                            if (z2) {
                                if (f15 != 1.0f) {
                                    float f16 = (j2 / 350.0f) + f15;
                                    ul5Var.H3 = f16;
                                    if (f16 > 1.0f) {
                                        ul5Var.H3 = 1.0f;
                                    }
                                }
                            } else if (f15 != 0.0f) {
                                float f17 = f15 - (j2 / 350.0f);
                                ul5Var.H3 = f17;
                                if (f17 < 0.0f) {
                                    ul5Var.H3 = 0.0f;
                                }
                            }
                        } else {
                            float f18 = ul5Var.H3 - (j2 / 180.0f);
                            ul5Var.H3 = f18;
                            if (f18 < f) {
                                ul5Var.H3 = f;
                            }
                        }
                        float f19 = ul5Var.I3;
                        if (z3) {
                            if (f19 != 1.0f) {
                                float f20 = (j2 / 350.0f) + f19;
                                ul5Var.I3 = f20;
                                if (f20 > 1.0f) {
                                    ul5Var.I3 = 1.0f;
                                }
                            }
                        } else if (f19 != 0.0f) {
                            float f21 = f19 - (j2 / 350.0f);
                            ul5Var.I3 = f21;
                            if (f21 < 0.0f) {
                                ul5Var.I3 = 0.0f;
                            }
                        }
                    } else {
                        paint = paint4;
                        matrix = matrix2;
                        radialProgressView = radialProgressView4;
                    }
                    float interpolation = (this.d.getInterpolation(ul5Var.H3) * 0.6f) + 0.4f;
                    gn0Var6.e(ul5Var.H2, 1.0f);
                    gn0Var7.e(ul5Var.H2, 1.0f);
                    tl5Var = ul5Var.E3;
                    if (tl5Var == null && (tl5Var2 = ul5Var.F3) != null) {
                        if (tl5Var2.i == 3) {
                            paint3 = paint6;
                            float f22 = ul5Var.D3;
                            paint3.setShader(tl5Var.g);
                            f8 = f22;
                        } else if (tl5Var.i == 3) {
                            f8 = 1.0f - ul5Var.D3;
                            Shader shader = tl5Var2.g;
                            paint3 = paint6;
                            paint3.setShader(shader);
                        } else {
                            paint2 = paint6;
                            canvas2 = canvas;
                        }
                        Paint paint7 = paint;
                        paint7.setColor(cn.U0(ul5Var.M3, 1.0f, d7c.v0(null, d7c.Tg, false), d7c.v0(null, d7c.th, false)));
                        float measuredWidth3 = (int) ((i8dVar3.getMeasuredWidth() / 2.0f) + i8dVar3.getX());
                        float y2 = (int) (i8dVar3.getY() + cn.M(25.0f));
                        Matrix matrix3 = matrix;
                        matrix3.setTranslate(measuredWidth3, y2);
                        ul5Var.K2.setLocalMatrix(matrix3);
                        paint3.setAlpha(76);
                        canvas.save();
                        canvas.scale(i8dVar3.getScaleX() * 1.0f, i8dVar3.getScaleY() * 1.0f, measuredWidth3, y2);
                        canvas.save();
                        float y3 = y50.y(0.807f, ul5Var.H2, 0.5f, 0.878f) * ul5Var.I3;
                        canvas.scale(y3, y3, measuredWidth3, y2);
                        canvas.save();
                        canvas.scale(1.2f, 1.2f, measuredWidth3, y2);
                        canvas.drawCircle(measuredWidth3, y2, cn.M(160.0f), paint5);
                        canvas.restore();
                        canvas.restore();
                        if (ul5Var.S2 != null) {
                            canvas.save();
                            float A = bxb.A(0.807f, ul5Var.H2, 0.878f, interpolation);
                            canvas.scale(A, A, measuredWidth3, y2);
                            gn0Var6.a(measuredWidth3, y2, canvas, paint3);
                            canvas.restore();
                            canvas.save();
                            float A2 = bxb.A(0.704f, ul5Var.H2, 0.926f, interpolation);
                            canvas.scale(A2, A2, measuredWidth3, y2);
                            gn0Var7.a(measuredWidth3, y2, canvas, paint3);
                            canvas.restore();
                        }
                        paint3.setAlpha(v28.d4);
                        if (z) {
                            canvas.drawCircle(measuredWidth3, y2, cn.M(25.909092f), paint3);
                            paint3.setColor(d7c.v0(null, d7c.xh, false));
                            if (f8 != 0.0f) {
                                paint3.setAlpha((int) (f8 * 255.0f));
                                paint3.setShader(null);
                                canvas.drawCircle(measuredWidth3, y2, cn.M(25.909092f), paint3);
                            }
                        }
                        canvas.drawCircle(measuredWidth3, y2, cn.M(25.0f) * f8, paint7);
                        if (!z) {
                            radialProgressView.a(canvas, measuredWidth3, y2);
                        }
                        canvas.restore();
                        super.dispatchDraw(canvas);
                        if (ul5Var.S3.r == null) {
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
                        float M2 = cn.M(25.909092f);
                        if (i2 == 0 && ul5Var.E3 != null) {
                            if (!ul5Var.e1()) {
                                paint2.setShader(ul5Var.E3.g);
                            }
                            f5 = 1.0f - ul5Var.D3;
                            if (ul5Var.E3.i == 3) {
                                M = cn.M(2.0f);
                                M2 -= M * f5;
                            }
                            if (paint2.getShader() == null) {
                            }
                            f6 = M2;
                            f7 = f5;
                            if (ul5Var.e1()) {
                            }
                            measuredWidth = (int) ((i8dVar3.getMeasuredWidth() / 2.0f) + i8dVar3.getX());
                            y = (int) (i8dVar3.getY() + cn.M(25.0f));
                            matrix4.setTranslate(measuredWidth, y);
                            ul5Var.K2.setLocalMatrix(matrix4);
                            paint2.setAlpha((int) (f7 * 76.0f * ul5Var.N2));
                            canvas2.save();
                            canvas2.scale(i8dVar3.getScaleX() * 1.0f, i8dVar3.getScaleX() * 1.0f, measuredWidth, y);
                            canvas2.save();
                            float y4 = y50.y(0.807f, ul5Var.H2, 0.5f, 0.878f) * ul5Var.I3;
                            canvas2.scale(y4, y4, measuredWidth, y);
                            if (i2 == 1) {
                                canvas2.save();
                                canvas2.scale(1.2f, 1.2f, measuredWidth, y);
                                int alpha = paint5.getAlpha();
                                paint5.setAlpha((int) ((1.0f - ul5Var.n5.e) * alpha * ul5Var.N2));
                                canvas2.drawCircle(measuredWidth, y, cn.M(160.0f), paint5);
                                paint5.setAlpha(alpha);
                                canvas2.restore();
                            }
                            canvas2.restore();
                            if (ul5Var.e1()) {
                            }
                            gn0Var2 = gn0Var4;
                            gn0Var5 = gn0Var3;
                            if (ul5.t5) {
                            }
                            float measuredWidth4 = (getMeasuredWidth() / 2.0f) - cn.M(21.0f);
                            float M3 = cn.M(24.0f);
                            float f23 = (f6 - measuredWidth4) + measuredWidth4;
                            float f24 = ul5Var.N2;
                            float f25 = f23 * f24;
                            float f26 = ((f6 - M3) + M3) * f24;
                            float f27 = measuredWidth + f25;
                            f4 = interpolation;
                            gn0Var = gn0Var5;
                            rectF = rectF3;
                            rectF.set(measuredWidth - f25, y - f26, f27, y + f26);
                            float M4 = (f6 - cn.M(4.0f)) + cn.M(4.0f);
                            paint2.setAlpha((int) (paint2.getAlpha() * ul5Var.N2));
                            canvas2.drawRoundRect(rectF, M4, M4, paint2);
                            if (i2 == 1) {
                            }
                            radialProgressView2 = radialProgressView3;
                            canvas2.restore();
                            if (gk5Var != null) {
                                paint2.setAlpha((int) (gk5Var.getAlpha() * 255.0f));
                                float x = gk5Var.getX() - getX();
                                float y5 = gk5Var.getY() - getY();
                                rectF.set(x, y5, gk5Var.getMeasuredWidth() + x, gk5Var.getMeasuredHeight() + y5);
                                canvas2.save();
                                canvas2.scale(gk5Var.getScaleX(), gk5Var.getScaleY(), rectF.centerX(), rectF.centerY());
                                canvas2.drawRoundRect(rectF, cn.M(4.0f), cn.M(4.0f), paint2);
                                canvas2.restore();
                            }
                        } else if (i2 != 1 || ul5Var.F3 == null) {
                            f4 = interpolation;
                            radialProgressView2 = radialProgressView5;
                            gn0Var = gn0Var6;
                            gn0Var2 = gn0Var7;
                            rectF = rectF3;
                        } else {
                            if (!ul5Var.e1()) {
                                paint2.setShader(ul5Var.F3.g);
                            }
                            f5 = ul5Var.D3;
                            if (ul5Var.F3.i == 3) {
                                M = cn.M(2.0f);
                                M2 -= M * f5;
                            }
                            if (paint2.getShader() == null || ul5Var.e1()) {
                                f6 = M2;
                                f7 = f5;
                            } else {
                                f6 = M2;
                                f7 = f5;
                                paint2.setColor(cn.U0(ul5Var.M3, 1.0f, d7c.v0(null, d7c.Tg, false), d7c.v0(null, d7c.th, false)));
                            }
                            if (ul5Var.e1()) {
                                radialProgressView3 = radialProgressView5;
                                gn0Var3 = gn0Var6;
                                gn0Var4 = gn0Var7;
                            } else {
                                int v0 = d7c.v0(null, d7c.uh, false);
                                int i12 = d7c.th;
                                radialProgressView3 = radialProgressView5;
                                int U0 = cn.U0(ul5Var.M3, 1.0f, v0, d7c.v0(null, i12, false));
                                paint2.setColor(U0);
                                paint2.setShader(null);
                                int i13 = d7c.Tg;
                                gn0Var4 = gn0Var7;
                                gn0Var3 = gn0Var6;
                                i8dVar.a(cn.U0(ul5Var.M3, 1.0f, d7c.v0(null, i13, false), d7c.v0(null, i12, false)), U0);
                                i8dVar2.a(cn.U0(ul5Var.M3, 1.0f, d7c.v0(null, i13, false), d7c.v0(null, i12, false)), U0);
                            }
                            measuredWidth = (int) ((i8dVar3.getMeasuredWidth() / 2.0f) + i8dVar3.getX());
                            y = (int) (i8dVar3.getY() + cn.M(25.0f));
                            matrix4.setTranslate(measuredWidth, y);
                            ul5Var.K2.setLocalMatrix(matrix4);
                            paint2.setAlpha((int) (f7 * 76.0f * ul5Var.N2));
                            canvas2.save();
                            canvas2.scale(i8dVar3.getScaleX() * 1.0f, i8dVar3.getScaleX() * 1.0f, measuredWidth, y);
                            canvas2.save();
                            float y42 = y50.y(0.807f, ul5Var.H2, 0.5f, 0.878f) * ul5Var.I3;
                            canvas2.scale(y42, y42, measuredWidth, y);
                            if (i2 == 1 && !ul5Var.e1() && ml6.e(512)) {
                                canvas2.save();
                                canvas2.scale(1.2f, 1.2f, measuredWidth, y);
                                int alpha2 = paint5.getAlpha();
                                paint5.setAlpha((int) ((1.0f - ul5Var.n5.e) * alpha2 * ul5Var.N2));
                                canvas2.drawCircle(measuredWidth, y, cn.M(160.0f), paint5);
                                paint5.setAlpha(alpha2);
                                canvas2.restore();
                            }
                            canvas2.restore();
                            if (!ul5Var.e1() || ul5Var.N2 <= 0.0f) {
                                gn0Var2 = gn0Var4;
                                gn0Var5 = gn0Var3;
                            } else {
                                canvas2.save();
                                float y6 = y50.y(0.807f, ul5Var.H2, interpolation, 0.878f);
                                canvas2.scale(y6, y6, measuredWidth, y);
                                gn0Var5 = gn0Var3;
                                gn0Var5.a(measuredWidth, y, canvas2, paint2);
                                canvas2.restore();
                                canvas2.save();
                                float y7 = y50.y(0.704f, ul5Var.H2, interpolation, 0.926f);
                                canvas2.scale(y7, y7, measuredWidth, y);
                                gn0Var2 = gn0Var4;
                                gn0Var2.a(measuredWidth, y, canvas2, paint2);
                                canvas2.restore();
                            }
                            if (ul5.t5) {
                                if (i2 == 0) {
                                    paint2.setAlpha(v28.d4);
                                } else {
                                    paint2.setAlpha((int) (f7 * 255.0f));
                                }
                            } else if (i2 == 0) {
                                paint2.setAlpha((int) (ul5Var.O2 * 255.0f));
                            } else {
                                paint2.setAlpha((int) (f7 * 255.0f * ul5Var.O2));
                            }
                            float measuredWidth42 = (getMeasuredWidth() / 2.0f) - cn.M(21.0f);
                            float M32 = cn.M(24.0f);
                            float f232 = (f6 - measuredWidth42) + measuredWidth42;
                            float f242 = ul5Var.N2;
                            float f252 = f232 * f242;
                            float f262 = ((f6 - M32) + M32) * f242;
                            float f272 = measuredWidth + f252;
                            f4 = interpolation;
                            gn0Var = gn0Var5;
                            rectF = rectF3;
                            rectF.set(measuredWidth - f252, y - f262, f272, y + f262);
                            float M42 = (f6 - cn.M(4.0f)) + cn.M(4.0f);
                            paint2.setAlpha((int) (paint2.getAlpha() * ul5Var.N2));
                            canvas2.drawRoundRect(rectF, M42, M42, paint2);
                            if (i2 == 1 || ul5Var.F3.i != 3) {
                                radialProgressView2 = radialProgressView3;
                            } else {
                                radialProgressView2 = radialProgressView3;
                                radialProgressView2.a(canvas2, measuredWidth, y);
                            }
                            canvas2.restore();
                            if (gk5Var != null && gk5Var.getVisibility() == 0) {
                                paint2.setAlpha((int) (gk5Var.getAlpha() * 255.0f));
                                float x2 = gk5Var.getX() - getX();
                                float y52 = gk5Var.getY() - getY();
                                rectF.set(x2, y52, gk5Var.getMeasuredWidth() + x2, gk5Var.getMeasuredHeight() + y52);
                                canvas2.save();
                                canvas2.scale(gk5Var.getScaleX(), gk5Var.getScaleY(), rectF.centerX(), rectF.centerY());
                                canvas2.drawRoundRect(rectF, cn.M(4.0f), cn.M(4.0f), paint2);
                                canvas2.restore();
                            }
                        }
                        i2++;
                        rectF3 = rectF;
                        gn0Var7 = gn0Var2;
                        radialProgressView5 = radialProgressView2;
                        interpolation = f4;
                        gn0Var6 = gn0Var;
                    }
                    super.dispatchDraw(canvas);
                    if (ul5Var.S3.r == null) {
                    }
                }
            } else {
                tl5 tl5Var11 = ul5Var.F3;
                if (tl5Var11 != null && tl5Var11.i == 3) {
                    radialProgressView4.L = true;
                    f2 = 1.0f;
                    radialProgressView4.M = 1.0f;
                    f3 = f2;
                    z = true;
                    if (z) {
                    }
                    float interpolation2 = (this.d.getInterpolation(ul5Var.H3) * 0.6f) + 0.4f;
                    gn0Var6.e(ul5Var.H2, 1.0f);
                    gn0Var7.e(ul5Var.H2, 1.0f);
                    tl5Var = ul5Var.E3;
                    if (tl5Var == null) {
                    }
                    canvas2 = canvas;
                    paint2 = paint6;
                    RadialProgressView radialProgressView52 = radialProgressView;
                    Matrix matrix42 = matrix;
                    i2 = 0;
                    while (i2 < i) {
                    }
                    super.dispatchDraw(canvas);
                    if (ul5Var.S3.r == null) {
                    }
                }
            }
        }
        f2 = 1.0f;
        f3 = f2;
        z = true;
        if (z) {
        }
        float interpolation22 = (this.d.getInterpolation(ul5Var.H3) * 0.6f) + 0.4f;
        gn0Var6.e(ul5Var.H2, 1.0f);
        gn0Var7.e(ul5Var.H2, 1.0f);
        tl5Var = ul5Var.E3;
        if (tl5Var == null) {
        }
        canvas2 = canvas;
        paint2 = paint6;
        RadialProgressView radialProgressView522 = radialProgressView;
        Matrix matrix422 = matrix;
        i2 = 0;
        while (i2 < i) {
        }
        super.dispatchDraw(canvas);
        if (ul5Var.S3.r == null) {
        }
    }
}
