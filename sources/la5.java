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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class la5 extends fd5 {
    public final OvershootInterpolator d;
    public int e;
    public final /* synthetic */ dd5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la5(dd5 dd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = dd5Var;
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
        cd5 cd5Var;
        Canvas canvas2;
        Paint paint2;
        int i;
        int i2;
        float f4;
        RadialProgressView radialProgressView2;
        dl0 dl0Var;
        dl0 dl0Var2;
        RectF rectF;
        float f5;
        int M;
        float f6;
        float f7;
        RadialProgressView radialProgressView3;
        dl0 dl0Var3;
        dl0 dl0Var4;
        float measuredWidth;
        float y;
        dl0 dl0Var5;
        cd5 cd5Var2;
        Paint paint3;
        float f8;
        byte b;
        byte b2;
        boolean z2;
        boolean z3;
        cd5 cd5Var3;
        int i3;
        int i4;
        int i5;
        int i6;
        float f9;
        dd5 dd5Var = this.f;
        Paint paint4 = dd5Var.y3;
        msc mscVar = dd5Var.o1;
        msc mscVar2 = dd5Var.q1;
        Matrix matrix2 = dd5Var.I2;
        RadialProgressView radialProgressView4 = dd5Var.T1;
        dl0 dl0Var6 = dd5Var.D2;
        dl0 dl0Var7 = dd5Var.C2;
        RectF rectF2 = dd5Var.l2;
        Paint paint5 = dd5Var.J2;
        pb5 pb5Var = dd5Var.I1;
        int[] iArr = dd5Var.M3;
        msc mscVar3 = dd5Var.r1;
        Paint paint6 = dd5Var.x3;
        if (dd5Var.Z3 && dd5Var.V3) {
            return;
        }
        int measuredWidth2 = (getMeasuredWidth() - getMeasuredHeight()) / 2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - dd5Var.D3;
        dd5Var.D3 = elapsedRealtime;
        if (j > 20) {
            j = 17;
        }
        long j2 = j;
        cd5 cd5Var4 = dd5Var.C3;
        if (cd5Var4 != null) {
            cd5Var4.b(0, measuredWidth2, getMeasuredHeight(), j2, dd5Var.E2);
        }
        dl0Var7.a = ol.M(62.0f) * 0.46296296f;
        RectF rectF3 = rectF2;
        dl0Var7.b = ttb.z(ol.M(20.0f), 0.6f, ol.M(62.0f), 0.48076922f);
        dl0Var6.a = ol.M(65.0f) * 0.46296296f;
        dl0Var6.b = ttb.z(ol.M(20.0f), 0.6f, ol.M(65.0f), 0.48076922f);
        float f10 = dd5Var.F2;
        float f11 = dd5Var.E2;
        if (f10 != f11) {
            float f12 = dd5Var.G2;
            f = 0.0f;
            float f13 = (j2 * f12) + f11;
            dd5Var.E2 = f13;
            if (f12 > 0.0f) {
                if (f13 > f10) {
                    dd5Var.E2 = f10;
                }
            } else if (f13 < f10) {
                dd5Var.E2 = f10;
            }
        } else {
            f = 0.0f;
        }
        cd5 cd5Var5 = dd5Var.B3;
        if (cd5Var5 != null) {
            if (cd5Var5.i == 3) {
                radialProgressView4.I = true;
                if (Math.abs(radialProgressView4.n) < 360.0f) {
                    f3 = 1.0f;
                    z = false;
                    if (z) {
                        float f14 = dd5Var.A3;
                        if (f14 != f3) {
                            cd5 cd5Var6 = dd5Var.B3;
                            if (cd5Var6 == null || cd5Var6.i != 3) {
                                f9 = (j2 / 180.0f) + f14;
                                dd5Var.A3 = f9;
                            } else {
                                f9 = (j2 / 100.0f) + f14;
                                dd5Var.A3 = f9;
                            }
                            if (f9 >= 1.0f) {
                                dd5Var.A3 = 1.0f;
                                dd5Var.B3 = null;
                                cd5 cd5Var7 = dd5Var.C3;
                                if (cd5Var7 != null && cd5Var7.i == 3) {
                                    radialProgressView4.I = false;
                                }
                            }
                            dd5Var.L3 = true;
                        }
                        if (!dd5Var.L3 || (cd5Var3 = dd5Var.C3) == null) {
                            paint = paint4;
                            matrix = matrix2;
                            radialProgressView = radialProgressView4;
                            b = 3;
                        } else {
                            dd5Var.L3 = false;
                            cd5 cd5Var8 = dd5Var.B3;
                            if (cd5Var8 != null) {
                                dd5Var.P0(iArr, cd5Var8.i);
                                int i7 = iArr[0];
                                b = 3;
                                int i8 = iArr[1];
                                int i9 = iArr[2];
                                radialProgressView = radialProgressView4;
                                int i10 = iArr[3];
                                matrix = matrix2;
                                dd5Var.P0(iArr, dd5Var.C3.i);
                                paint = paint4;
                                i3 = lo2.f(dd5Var.A3, i7, iArr[0]);
                                i4 = lo2.f(dd5Var.A3, i8, iArr[1]);
                                i5 = lo2.f(dd5Var.A3, i9, iArr[2]);
                                i6 = lo2.f(dd5Var.A3, i10, iArr[3]);
                            } else {
                                paint = paint4;
                                matrix = matrix2;
                                radialProgressView = radialProgressView4;
                                b = 3;
                                dd5Var.P0(iArr, cd5Var3.i);
                                i3 = iArr[0];
                                i4 = iArr[1];
                                i5 = iArr[2];
                                i6 = iArr[3];
                            }
                            if (this.e != i3) {
                                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, ol.M(45.454548f), new int[]{lo2.o(i3, 60), lo2.o(i3, 0)}, (float[]) null, Shader.TileMode.CLAMP);
                                dd5Var.H2 = radialGradient;
                                paint5.setShader(radialGradient);
                                this.e = i3;
                            }
                            mscVar2.a(i5, i4);
                            mscVar.a(i5, i4);
                            dd5Var.n1.a(i5, i4);
                            dd5Var.l1.a(i5, i4);
                            msc mscVar4 = dd5Var.p1;
                            int i11 = wtb.uh;
                            mscVar4.a(wtb.w0(null, i11, false), wtb.w0(null, i11, false));
                            dd5Var.m1.a(i4, i6);
                        }
                        cd5 cd5Var9 = dd5Var.C3;
                        if (cd5Var9 != null) {
                            byte b3 = cd5Var9.i;
                            boolean z4 = b3 == 1 || b3 == 0 || dd5.c1(b3);
                            cd5 cd5Var10 = dd5Var.C3;
                            b2 = b;
                            z3 = cd5Var10.i != b2;
                            z2 = z4;
                            cd5Var9 = cd5Var10;
                        } else {
                            b2 = b;
                            z2 = false;
                            z3 = false;
                        }
                        if (dd5Var.B3 == null || cd5Var9 == null || cd5Var9.i != b2) {
                            float f15 = dd5Var.E3;
                            if (z2) {
                                if (f15 != 1.0f) {
                                    float f16 = (j2 / 350.0f) + f15;
                                    dd5Var.E3 = f16;
                                    if (f16 > 1.0f) {
                                        dd5Var.E3 = 1.0f;
                                    }
                                }
                            } else if (f15 != 0.0f) {
                                float f17 = f15 - (j2 / 350.0f);
                                dd5Var.E3 = f17;
                                if (f17 < 0.0f) {
                                    dd5Var.E3 = 0.0f;
                                }
                            }
                        } else {
                            float f18 = dd5Var.E3 - (j2 / 180.0f);
                            dd5Var.E3 = f18;
                            if (f18 < f) {
                                dd5Var.E3 = f;
                            }
                        }
                        float f19 = dd5Var.F3;
                        if (z3) {
                            if (f19 != 1.0f) {
                                float f20 = (j2 / 350.0f) + f19;
                                dd5Var.F3 = f20;
                                if (f20 > 1.0f) {
                                    dd5Var.F3 = 1.0f;
                                }
                            }
                        } else if (f19 != 0.0f) {
                            float f21 = f19 - (j2 / 350.0f);
                            dd5Var.F3 = f21;
                            if (f21 < 0.0f) {
                                dd5Var.F3 = 0.0f;
                            }
                        }
                    } else {
                        paint = paint4;
                        matrix = matrix2;
                        radialProgressView = radialProgressView4;
                    }
                    float interpolation = (this.d.getInterpolation(dd5Var.E3) * 0.6f) + 0.4f;
                    dl0Var6.e(dd5Var.E2, 1.0f);
                    dl0Var7.e(dd5Var.E2, 1.0f);
                    cd5Var = dd5Var.B3;
                    if (cd5Var == null && (cd5Var2 = dd5Var.C3) != null) {
                        if (cd5Var2.i == 3) {
                            paint3 = paint6;
                            float f22 = dd5Var.A3;
                            paint3.setShader(cd5Var.g);
                            f8 = f22;
                        } else if (cd5Var.i == 3) {
                            f8 = 1.0f - dd5Var.A3;
                            Shader shader = cd5Var2.g;
                            paint3 = paint6;
                            paint3.setShader(shader);
                        } else {
                            paint2 = paint6;
                            canvas2 = canvas;
                        }
                        Paint paint7 = paint;
                        paint7.setColor(ol.S0(dd5Var.J3, 1.0f, wtb.w0(null, wtb.bh, false), wtb.w0(null, wtb.Bh, false)));
                        float measuredWidth3 = (int) ((mscVar3.getMeasuredWidth() / 2.0f) + mscVar3.getX());
                        float y2 = (int) (mscVar3.getY() + ol.M(25.0f));
                        Matrix matrix3 = matrix;
                        matrix3.setTranslate(measuredWidth3, y2);
                        dd5Var.H2.setLocalMatrix(matrix3);
                        paint3.setAlpha(76);
                        canvas.save();
                        canvas.scale(mscVar3.getScaleX() * 1.0f, mscVar3.getScaleY() * 1.0f, measuredWidth3, y2);
                        canvas.save();
                        float x = z00.x(0.807f, dd5Var.E2, 0.5f, 0.878f) * dd5Var.F3;
                        canvas.scale(x, x, measuredWidth3, y2);
                        canvas.save();
                        canvas.scale(1.2f, 1.2f, measuredWidth3, y2);
                        canvas.drawCircle(measuredWidth3, y2, ol.M(160.0f), paint5);
                        canvas.restore();
                        canvas.restore();
                        if (dd5Var.P2 != null) {
                            canvas.save();
                            float z5 = ttb.z(0.807f, dd5Var.E2, 0.878f, interpolation);
                            canvas.scale(z5, z5, measuredWidth3, y2);
                            dl0Var6.a(measuredWidth3, y2, canvas, paint3);
                            canvas.restore();
                            canvas.save();
                            float z6 = ttb.z(0.704f, dd5Var.E2, 0.926f, interpolation);
                            canvas.scale(z6, z6, measuredWidth3, y2);
                            dl0Var7.a(measuredWidth3, y2, canvas, paint3);
                            canvas.restore();
                        }
                        paint3.setAlpha(ds7.d4);
                        if (z) {
                            canvas.drawCircle(measuredWidth3, y2, ol.M(25.909092f), paint3);
                            paint3.setColor(wtb.w0(null, wtb.Fh, false));
                            if (f8 != 0.0f) {
                                paint3.setAlpha((int) (f8 * 255.0f));
                                paint3.setShader(null);
                                canvas.drawCircle(measuredWidth3, y2, ol.M(25.909092f), paint3);
                            }
                        }
                        canvas.drawCircle(measuredWidth3, y2, ol.M(25.0f) * f8, paint7);
                        if (!z) {
                            radialProgressView.a(canvas, measuredWidth3, y2);
                        }
                        canvas.restore();
                        super.dispatchDraw(canvas);
                        if (dd5Var.P3.r == null) {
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
                        float M2 = ol.M(25.909092f);
                        if (i2 == 0 && dd5Var.B3 != null) {
                            if (!dd5Var.d1()) {
                                paint2.setShader(dd5Var.B3.g);
                            }
                            f5 = 1.0f - dd5Var.A3;
                            if (dd5Var.B3.i == 3) {
                                M = ol.M(2.0f);
                                M2 -= M * f5;
                            }
                            if (paint2.getShader() == null) {
                            }
                            f6 = M2;
                            f7 = f5;
                            if (dd5Var.d1()) {
                            }
                            measuredWidth = (int) ((mscVar3.getMeasuredWidth() / 2.0f) + mscVar3.getX());
                            y = (int) (mscVar3.getY() + ol.M(25.0f));
                            matrix4.setTranslate(measuredWidth, y);
                            dd5Var.H2.setLocalMatrix(matrix4);
                            paint2.setAlpha((int) (f7 * 76.0f * dd5Var.K2));
                            canvas2.save();
                            canvas2.scale(mscVar3.getScaleX() * 1.0f, mscVar3.getScaleX() * 1.0f, measuredWidth, y);
                            canvas2.save();
                            float x2 = z00.x(0.807f, dd5Var.E2, 0.5f, 0.878f) * dd5Var.F3;
                            canvas2.scale(x2, x2, measuredWidth, y);
                            if (i2 == 1) {
                                canvas2.save();
                                canvas2.scale(1.2f, 1.2f, measuredWidth, y);
                                int alpha = paint5.getAlpha();
                                paint5.setAlpha((int) ((1.0f - dd5Var.k5.e) * alpha * dd5Var.K2));
                                canvas2.drawCircle(measuredWidth, y, ol.M(160.0f), paint5);
                                paint5.setAlpha(alpha);
                                canvas2.restore();
                            }
                            canvas2.restore();
                            if (dd5Var.d1()) {
                            }
                            dl0Var2 = dl0Var4;
                            dl0Var5 = dl0Var3;
                            if (dd5.q5) {
                            }
                            float measuredWidth4 = (getMeasuredWidth() / 2.0f) - ol.M(21.0f);
                            float M3 = ol.M(24.0f);
                            float f23 = (f6 - measuredWidth4) + measuredWidth4;
                            float f24 = dd5Var.K2;
                            float f25 = f23 * f24;
                            float f26 = ((f6 - M3) + M3) * f24;
                            float f27 = measuredWidth + f25;
                            f4 = interpolation;
                            dl0Var = dl0Var5;
                            rectF = rectF3;
                            rectF.set(measuredWidth - f25, y - f26, f27, y + f26);
                            float M4 = (f6 - ol.M(4.0f)) + ol.M(4.0f);
                            paint2.setAlpha((int) (paint2.getAlpha() * dd5Var.K2));
                            canvas2.drawRoundRect(rectF, M4, M4, paint2);
                            if (i2 == 1) {
                            }
                            radialProgressView2 = radialProgressView3;
                            canvas2.restore();
                            if (pb5Var != null) {
                                paint2.setAlpha((int) (pb5Var.getAlpha() * 255.0f));
                                float x3 = pb5Var.getX() - getX();
                                float y3 = pb5Var.getY() - getY();
                                rectF.set(x3, y3, pb5Var.getMeasuredWidth() + x3, pb5Var.getMeasuredHeight() + y3);
                                canvas2.save();
                                canvas2.scale(pb5Var.getScaleX(), pb5Var.getScaleY(), rectF.centerX(), rectF.centerY());
                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint2);
                                canvas2.restore();
                            }
                        } else if (i2 != 1 || dd5Var.C3 == null) {
                            f4 = interpolation;
                            radialProgressView2 = radialProgressView5;
                            dl0Var = dl0Var6;
                            dl0Var2 = dl0Var7;
                            rectF = rectF3;
                        } else {
                            if (!dd5Var.d1()) {
                                paint2.setShader(dd5Var.C3.g);
                            }
                            f5 = dd5Var.A3;
                            if (dd5Var.C3.i == 3) {
                                M = ol.M(2.0f);
                                M2 -= M * f5;
                            }
                            if (paint2.getShader() == null || dd5Var.d1()) {
                                f6 = M2;
                                f7 = f5;
                            } else {
                                f6 = M2;
                                f7 = f5;
                                paint2.setColor(ol.S0(dd5Var.J3, 1.0f, wtb.w0(null, wtb.bh, false), wtb.w0(null, wtb.Bh, false)));
                            }
                            if (dd5Var.d1()) {
                                radialProgressView3 = radialProgressView5;
                                dl0Var3 = dl0Var6;
                                dl0Var4 = dl0Var7;
                            } else {
                                int w0 = wtb.w0(null, wtb.Ch, false);
                                int i12 = wtb.Bh;
                                radialProgressView3 = radialProgressView5;
                                int S0 = ol.S0(dd5Var.J3, 1.0f, w0, wtb.w0(null, i12, false));
                                paint2.setColor(S0);
                                paint2.setShader(null);
                                int i13 = wtb.bh;
                                dl0Var4 = dl0Var7;
                                dl0Var3 = dl0Var6;
                                mscVar.a(ol.S0(dd5Var.J3, 1.0f, wtb.w0(null, i13, false), wtb.w0(null, i12, false)), S0);
                                mscVar2.a(ol.S0(dd5Var.J3, 1.0f, wtb.w0(null, i13, false), wtb.w0(null, i12, false)), S0);
                            }
                            measuredWidth = (int) ((mscVar3.getMeasuredWidth() / 2.0f) + mscVar3.getX());
                            y = (int) (mscVar3.getY() + ol.M(25.0f));
                            matrix4.setTranslate(measuredWidth, y);
                            dd5Var.H2.setLocalMatrix(matrix4);
                            paint2.setAlpha((int) (f7 * 76.0f * dd5Var.K2));
                            canvas2.save();
                            canvas2.scale(mscVar3.getScaleX() * 1.0f, mscVar3.getScaleX() * 1.0f, measuredWidth, y);
                            canvas2.save();
                            float x22 = z00.x(0.807f, dd5Var.E2, 0.5f, 0.878f) * dd5Var.F3;
                            canvas2.scale(x22, x22, measuredWidth, y);
                            if (i2 == 1 && !dd5Var.d1() && fc6.e(512)) {
                                canvas2.save();
                                canvas2.scale(1.2f, 1.2f, measuredWidth, y);
                                int alpha2 = paint5.getAlpha();
                                paint5.setAlpha((int) ((1.0f - dd5Var.k5.e) * alpha2 * dd5Var.K2));
                                canvas2.drawCircle(measuredWidth, y, ol.M(160.0f), paint5);
                                paint5.setAlpha(alpha2);
                                canvas2.restore();
                            }
                            canvas2.restore();
                            if (!dd5Var.d1() || dd5Var.K2 <= 0.0f) {
                                dl0Var2 = dl0Var4;
                                dl0Var5 = dl0Var3;
                            } else {
                                canvas2.save();
                                float x4 = z00.x(0.807f, dd5Var.E2, interpolation, 0.878f);
                                canvas2.scale(x4, x4, measuredWidth, y);
                                dl0Var5 = dl0Var3;
                                dl0Var5.a(measuredWidth, y, canvas2, paint2);
                                canvas2.restore();
                                canvas2.save();
                                float x5 = z00.x(0.704f, dd5Var.E2, interpolation, 0.926f);
                                canvas2.scale(x5, x5, measuredWidth, y);
                                dl0Var2 = dl0Var4;
                                dl0Var2.a(measuredWidth, y, canvas2, paint2);
                                canvas2.restore();
                            }
                            if (dd5.q5) {
                                if (i2 == 0) {
                                    paint2.setAlpha(ds7.d4);
                                } else {
                                    paint2.setAlpha((int) (f7 * 255.0f));
                                }
                            } else if (i2 == 0) {
                                paint2.setAlpha((int) (dd5Var.L2 * 255.0f));
                            } else {
                                paint2.setAlpha((int) (f7 * 255.0f * dd5Var.L2));
                            }
                            float measuredWidth42 = (getMeasuredWidth() / 2.0f) - ol.M(21.0f);
                            float M32 = ol.M(24.0f);
                            float f232 = (f6 - measuredWidth42) + measuredWidth42;
                            float f242 = dd5Var.K2;
                            float f252 = f232 * f242;
                            float f262 = ((f6 - M32) + M32) * f242;
                            float f272 = measuredWidth + f252;
                            f4 = interpolation;
                            dl0Var = dl0Var5;
                            rectF = rectF3;
                            rectF.set(measuredWidth - f252, y - f262, f272, y + f262);
                            float M42 = (f6 - ol.M(4.0f)) + ol.M(4.0f);
                            paint2.setAlpha((int) (paint2.getAlpha() * dd5Var.K2));
                            canvas2.drawRoundRect(rectF, M42, M42, paint2);
                            if (i2 == 1 || dd5Var.C3.i != 3) {
                                radialProgressView2 = radialProgressView3;
                            } else {
                                radialProgressView2 = radialProgressView3;
                                radialProgressView2.a(canvas2, measuredWidth, y);
                            }
                            canvas2.restore();
                            if (pb5Var != null && pb5Var.getVisibility() == 0) {
                                paint2.setAlpha((int) (pb5Var.getAlpha() * 255.0f));
                                float x32 = pb5Var.getX() - getX();
                                float y32 = pb5Var.getY() - getY();
                                rectF.set(x32, y32, pb5Var.getMeasuredWidth() + x32, pb5Var.getMeasuredHeight() + y32);
                                canvas2.save();
                                canvas2.scale(pb5Var.getScaleX(), pb5Var.getScaleY(), rectF.centerX(), rectF.centerY());
                                canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint2);
                                canvas2.restore();
                            }
                        }
                        i2++;
                        rectF3 = rectF;
                        dl0Var7 = dl0Var2;
                        radialProgressView5 = radialProgressView2;
                        interpolation = f4;
                        dl0Var6 = dl0Var;
                    }
                    super.dispatchDraw(canvas);
                    if (dd5Var.P3.r == null) {
                    }
                }
            } else {
                cd5 cd5Var11 = dd5Var.C3;
                if (cd5Var11 != null && cd5Var11.i == 3) {
                    radialProgressView4.I = true;
                    f2 = 1.0f;
                    radialProgressView4.J = 1.0f;
                    f3 = f2;
                    z = true;
                    if (z) {
                    }
                    float interpolation2 = (this.d.getInterpolation(dd5Var.E3) * 0.6f) + 0.4f;
                    dl0Var6.e(dd5Var.E2, 1.0f);
                    dl0Var7.e(dd5Var.E2, 1.0f);
                    cd5Var = dd5Var.B3;
                    if (cd5Var == null) {
                    }
                    canvas2 = canvas;
                    paint2 = paint6;
                    RadialProgressView radialProgressView52 = radialProgressView;
                    Matrix matrix42 = matrix;
                    i2 = 0;
                    while (i2 < i) {
                    }
                    super.dispatchDraw(canvas);
                    if (dd5Var.P3.r == null) {
                    }
                }
            }
        }
        f2 = 1.0f;
        f3 = f2;
        z = true;
        if (z) {
        }
        float interpolation22 = (this.d.getInterpolation(dd5Var.E3) * 0.6f) + 0.4f;
        dl0Var6.e(dd5Var.E2, 1.0f);
        dl0Var7.e(dd5Var.E2, 1.0f);
        cd5Var = dd5Var.B3;
        if (cd5Var == null) {
        }
        canvas2 = canvas;
        paint2 = paint6;
        RadialProgressView radialProgressView522 = radialProgressView;
        Matrix matrix422 = matrix;
        i2 = 0;
        while (i2 < i) {
        }
        super.dispatchDraw(canvas);
        if (dd5Var.P3.r == null) {
        }
    }
}
