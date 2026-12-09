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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gc5 extends ze5 {
    public final OvershootInterpolator d;
    public int e;
    public final /* synthetic */ xe5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc5(xe5 xe5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = xe5Var;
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
        we5 we5Var;
        Canvas canvas2;
        Paint paint2;
        int i;
        int i2;
        float f4;
        RadialProgressView radialProgressView2;
        pl0 pl0Var;
        pl0 pl0Var2;
        RectF rectF;
        float f5;
        int M;
        float f6;
        float f7;
        RadialProgressView radialProgressView3;
        pl0 pl0Var3;
        pl0 pl0Var4;
        float measuredWidth;
        float y;
        pl0 pl0Var5;
        we5 we5Var2;
        Paint paint3;
        float f8;
        byte b;
        byte b2;
        boolean z2;
        boolean z3;
        we5 we5Var3;
        int i3;
        int i4;
        int i5;
        int i6;
        float f9;
        xe5 xe5Var = this.f;
        Paint paint4 = xe5Var.y3;
        bvc bvcVar = xe5Var.o1;
        bvc bvcVar2 = xe5Var.q1;
        Matrix matrix2 = xe5Var.I2;
        RadialProgressView radialProgressView4 = xe5Var.T1;
        pl0 pl0Var6 = xe5Var.D2;
        pl0 pl0Var7 = xe5Var.C2;
        RectF rectF2 = xe5Var.l2;
        Paint paint5 = xe5Var.J2;
        kd5 kd5Var = xe5Var.I1;
        int[] iArr = xe5Var.M3;
        bvc bvcVar3 = xe5Var.r1;
        Paint paint6 = xe5Var.x3;
        if (xe5Var.Z3 && xe5Var.V3) {
            return;
        }
        int measuredWidth2 = (getMeasuredWidth() - getMeasuredHeight()) / 2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - xe5Var.D3;
        xe5Var.D3 = elapsedRealtime;
        if (j > 20) {
            j = 17;
        }
        long j2 = j;
        we5 we5Var4 = xe5Var.C3;
        if (we5Var4 != null) {
            we5Var4.b(0, measuredWidth2, getMeasuredHeight(), j2, xe5Var.E2);
        }
        pl0Var7.a = bm.M(62.0f) * 0.46296296f;
        RectF rectF3 = rectF2;
        pl0Var7.b = kwb.z(bm.M(20.0f), 0.6f, bm.M(62.0f), 0.48076922f);
        pl0Var6.a = bm.M(65.0f) * 0.46296296f;
        pl0Var6.b = kwb.z(bm.M(20.0f), 0.6f, bm.M(65.0f), 0.48076922f);
        float f10 = xe5Var.F2;
        float f11 = xe5Var.E2;
        if (f10 != f11) {
            float f12 = xe5Var.G2;
            f = 0.0f;
            float f13 = (j2 * f12) + f11;
            xe5Var.E2 = f13;
            if (f12 > 0.0f) {
                if (f13 > f10) {
                    xe5Var.E2 = f10;
                }
            } else if (f13 < f10) {
                xe5Var.E2 = f10;
            }
        } else {
            f = 0.0f;
        }
        we5 we5Var5 = xe5Var.B3;
        if (we5Var5 != null) {
            if (we5Var5.i == 3) {
                radialProgressView4.I = true;
                if (Math.abs(radialProgressView4.n) < 360.0f) {
                    f3 = 1.0f;
                    z = false;
                    if (z) {
                        float f14 = xe5Var.A3;
                        if (f14 != f3) {
                            we5 we5Var6 = xe5Var.B3;
                            if (we5Var6 == null || we5Var6.i != 3) {
                                f9 = (j2 / 180.0f) + f14;
                                xe5Var.A3 = f9;
                            } else {
                                f9 = (j2 / 100.0f) + f14;
                                xe5Var.A3 = f9;
                            }
                            if (f9 >= 1.0f) {
                                xe5Var.A3 = 1.0f;
                                xe5Var.B3 = null;
                                we5 we5Var7 = xe5Var.C3;
                                if (we5Var7 != null && we5Var7.i == 3) {
                                    radialProgressView4.I = false;
                                }
                            }
                            xe5Var.L3 = true;
                        }
                        if (!xe5Var.L3 || (we5Var3 = xe5Var.C3) == null) {
                            paint = paint4;
                            matrix = matrix2;
                            radialProgressView = radialProgressView4;
                            b = 3;
                        } else {
                            xe5Var.L3 = false;
                            we5 we5Var8 = xe5Var.B3;
                            if (we5Var8 != null) {
                                xe5Var.P0(iArr, we5Var8.i);
                                int i7 = iArr[0];
                                b = 3;
                                int i8 = iArr[1];
                                int i9 = iArr[2];
                                radialProgressView = radialProgressView4;
                                int i10 = iArr[3];
                                matrix = matrix2;
                                xe5Var.P0(iArr, xe5Var.C3.i);
                                paint = paint4;
                                i3 = vo2.f(xe5Var.A3, i7, iArr[0]);
                                i4 = vo2.f(xe5Var.A3, i8, iArr[1]);
                                i5 = vo2.f(xe5Var.A3, i9, iArr[2]);
                                i6 = vo2.f(xe5Var.A3, i10, iArr[3]);
                            } else {
                                paint = paint4;
                                matrix = matrix2;
                                radialProgressView = radialProgressView4;
                                b = 3;
                                xe5Var.P0(iArr, we5Var3.i);
                                i3 = iArr[0];
                                i4 = iArr[1];
                                i5 = iArr[2];
                                i6 = iArr[3];
                            }
                            if (this.e != i3) {
                                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, bm.M(45.454548f), new int[]{vo2.o(i3, 60), vo2.o(i3, 0)}, (float[]) null, Shader.TileMode.CLAMP);
                                xe5Var.H2 = radialGradient;
                                paint5.setShader(radialGradient);
                                this.e = i3;
                            }
                            bvcVar2.a(i5, i4);
                            bvcVar.a(i5, i4);
                            xe5Var.n1.a(i5, i4);
                            xe5Var.l1.a(i5, i4);
                            bvc bvcVar4 = xe5Var.p1;
                            int i11 = nwb.sh;
                            bvcVar4.a(nwb.x0(null, i11, false), nwb.x0(null, i11, false));
                            xe5Var.m1.a(i4, i6);
                        }
                        we5 we5Var9 = xe5Var.C3;
                        if (we5Var9 != null) {
                            byte b3 = we5Var9.i;
                            boolean z4 = b3 == 1 || b3 == 0 || xe5.c1(b3);
                            we5 we5Var10 = xe5Var.C3;
                            b2 = b;
                            z3 = we5Var10.i != b2;
                            z2 = z4;
                            we5Var9 = we5Var10;
                        } else {
                            b2 = b;
                            z2 = false;
                            z3 = false;
                        }
                        if (xe5Var.B3 == null || we5Var9 == null || we5Var9.i != b2) {
                            float f15 = xe5Var.E3;
                            if (z2) {
                                if (f15 != 1.0f) {
                                    float f16 = (j2 / 350.0f) + f15;
                                    xe5Var.E3 = f16;
                                    if (f16 > 1.0f) {
                                        xe5Var.E3 = 1.0f;
                                    }
                                }
                            } else if (f15 != 0.0f) {
                                float f17 = f15 - (j2 / 350.0f);
                                xe5Var.E3 = f17;
                                if (f17 < 0.0f) {
                                    xe5Var.E3 = 0.0f;
                                }
                            }
                        } else {
                            float f18 = xe5Var.E3 - (j2 / 180.0f);
                            xe5Var.E3 = f18;
                            if (f18 < f) {
                                xe5Var.E3 = f;
                            }
                        }
                        float f19 = xe5Var.F3;
                        if (z3) {
                            if (f19 != 1.0f) {
                                float f20 = (j2 / 350.0f) + f19;
                                xe5Var.F3 = f20;
                                if (f20 > 1.0f) {
                                    xe5Var.F3 = 1.0f;
                                }
                            }
                        } else if (f19 != 0.0f) {
                            float f21 = f19 - (j2 / 350.0f);
                            xe5Var.F3 = f21;
                            if (f21 < 0.0f) {
                                xe5Var.F3 = 0.0f;
                            }
                        }
                    } else {
                        paint = paint4;
                        matrix = matrix2;
                        radialProgressView = radialProgressView4;
                    }
                    float interpolation = (this.d.getInterpolation(xe5Var.E3) * 0.6f) + 0.4f;
                    pl0Var6.e(xe5Var.E2, 1.0f);
                    pl0Var7.e(xe5Var.E2, 1.0f);
                    we5Var = xe5Var.B3;
                    if (we5Var == null && (we5Var2 = xe5Var.C3) != null) {
                        if (we5Var2.i == 3) {
                            paint3 = paint6;
                            float f22 = xe5Var.A3;
                            paint3.setShader(we5Var.g);
                            f8 = f22;
                        } else if (we5Var.i == 3) {
                            f8 = 1.0f - xe5Var.A3;
                            Shader shader = we5Var2.g;
                            paint3 = paint6;
                            paint3.setShader(shader);
                        } else {
                            paint2 = paint6;
                            canvas2 = canvas;
                        }
                        Paint paint7 = paint;
                        paint7.setColor(bm.T0(xe5Var.J3, 1.0f, nwb.x0(null, nwb.Zg, false), nwb.x0(null, nwb.zh, false)));
                        float measuredWidth3 = (int) ((bvcVar3.getMeasuredWidth() / 2.0f) + bvcVar3.getX());
                        float y2 = (int) (bvcVar3.getY() + bm.M(25.0f));
                        Matrix matrix3 = matrix;
                        matrix3.setTranslate(measuredWidth3, y2);
                        xe5Var.H2.setLocalMatrix(matrix3);
                        paint3.setAlpha(76);
                        canvas.save();
                        canvas.scale(bvcVar3.getScaleX() * 1.0f, bvcVar3.getScaleY() * 1.0f, measuredWidth3, y2);
                        canvas.save();
                        float x = k10.x(0.807f, xe5Var.E2, 0.5f, 0.878f) * xe5Var.F3;
                        canvas.scale(x, x, measuredWidth3, y2);
                        canvas.save();
                        canvas.scale(1.2f, 1.2f, measuredWidth3, y2);
                        canvas.drawCircle(measuredWidth3, y2, bm.M(160.0f), paint5);
                        canvas.restore();
                        canvas.restore();
                        if (xe5Var.P2 != null) {
                            canvas.save();
                            float z5 = kwb.z(0.807f, xe5Var.E2, 0.878f, interpolation);
                            canvas.scale(z5, z5, measuredWidth3, y2);
                            pl0Var6.a(measuredWidth3, y2, canvas, paint3);
                            canvas.restore();
                            canvas.save();
                            float z6 = kwb.z(0.704f, xe5Var.E2, 0.926f, interpolation);
                            canvas.scale(z6, z6, measuredWidth3, y2);
                            pl0Var7.a(measuredWidth3, y2, canvas, paint3);
                            canvas.restore();
                        }
                        paint3.setAlpha(dv7.d4);
                        if (z) {
                            canvas.drawCircle(measuredWidth3, y2, bm.M(25.909092f), paint3);
                            paint3.setColor(nwb.x0(null, nwb.Dh, false));
                            if (f8 != 0.0f) {
                                paint3.setAlpha((int) (f8 * 255.0f));
                                paint3.setShader(null);
                                canvas.drawCircle(measuredWidth3, y2, bm.M(25.909092f), paint3);
                            }
                        }
                        canvas.drawCircle(measuredWidth3, y2, bm.M(25.0f) * f8, paint7);
                        if (!z) {
                            radialProgressView.a(canvas, measuredWidth3, y2);
                        }
                        canvas.restore();
                        super.dispatchDraw(canvas);
                        if (xe5Var.P3.r == null) {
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
                        float M2 = bm.M(25.909092f);
                        if (i2 == 0 && xe5Var.B3 != null) {
                            if (!xe5Var.d1()) {
                                paint2.setShader(xe5Var.B3.g);
                            }
                            f5 = 1.0f - xe5Var.A3;
                            if (xe5Var.B3.i == 3) {
                                M = bm.M(2.0f);
                                M2 -= M * f5;
                            }
                            if (paint2.getShader() == null) {
                            }
                            f6 = M2;
                            f7 = f5;
                            if (xe5Var.d1()) {
                            }
                            measuredWidth = (int) ((bvcVar3.getMeasuredWidth() / 2.0f) + bvcVar3.getX());
                            y = (int) (bvcVar3.getY() + bm.M(25.0f));
                            matrix4.setTranslate(measuredWidth, y);
                            xe5Var.H2.setLocalMatrix(matrix4);
                            paint2.setAlpha((int) (f7 * 76.0f * xe5Var.K2));
                            canvas2.save();
                            canvas2.scale(bvcVar3.getScaleX() * 1.0f, bvcVar3.getScaleX() * 1.0f, measuredWidth, y);
                            canvas2.save();
                            float x2 = k10.x(0.807f, xe5Var.E2, 0.5f, 0.878f) * xe5Var.F3;
                            canvas2.scale(x2, x2, measuredWidth, y);
                            if (i2 == 1) {
                                canvas2.save();
                                canvas2.scale(1.2f, 1.2f, measuredWidth, y);
                                int alpha = paint5.getAlpha();
                                paint5.setAlpha((int) ((1.0f - xe5Var.k5.e) * alpha * xe5Var.K2));
                                canvas2.drawCircle(measuredWidth, y, bm.M(160.0f), paint5);
                                paint5.setAlpha(alpha);
                                canvas2.restore();
                            }
                            canvas2.restore();
                            if (xe5Var.d1()) {
                            }
                            pl0Var2 = pl0Var4;
                            pl0Var5 = pl0Var3;
                            if (xe5.q5) {
                            }
                            float measuredWidth4 = (getMeasuredWidth() / 2.0f) - bm.M(21.0f);
                            float M3 = bm.M(24.0f);
                            float f23 = (f6 - measuredWidth4) + measuredWidth4;
                            float f24 = xe5Var.K2;
                            float f25 = f23 * f24;
                            float f26 = ((f6 - M3) + M3) * f24;
                            float f27 = measuredWidth + f25;
                            f4 = interpolation;
                            pl0Var = pl0Var5;
                            rectF = rectF3;
                            rectF.set(measuredWidth - f25, y - f26, f27, y + f26);
                            float M4 = (f6 - bm.M(4.0f)) + bm.M(4.0f);
                            paint2.setAlpha((int) (paint2.getAlpha() * xe5Var.K2));
                            canvas2.drawRoundRect(rectF, M4, M4, paint2);
                            if (i2 == 1) {
                            }
                            radialProgressView2 = radialProgressView3;
                            canvas2.restore();
                            if (kd5Var != null) {
                                paint2.setAlpha((int) (kd5Var.getAlpha() * 255.0f));
                                float x3 = kd5Var.getX() - getX();
                                float y3 = kd5Var.getY() - getY();
                                rectF.set(x3, y3, kd5Var.getMeasuredWidth() + x3, kd5Var.getMeasuredHeight() + y3);
                                canvas2.save();
                                canvas2.scale(kd5Var.getScaleX(), kd5Var.getScaleY(), rectF.centerX(), rectF.centerY());
                                canvas2.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint2);
                                canvas2.restore();
                            }
                        } else if (i2 != 1 || xe5Var.C3 == null) {
                            f4 = interpolation;
                            radialProgressView2 = radialProgressView5;
                            pl0Var = pl0Var6;
                            pl0Var2 = pl0Var7;
                            rectF = rectF3;
                        } else {
                            if (!xe5Var.d1()) {
                                paint2.setShader(xe5Var.C3.g);
                            }
                            f5 = xe5Var.A3;
                            if (xe5Var.C3.i == 3) {
                                M = bm.M(2.0f);
                                M2 -= M * f5;
                            }
                            if (paint2.getShader() == null || xe5Var.d1()) {
                                f6 = M2;
                                f7 = f5;
                            } else {
                                f6 = M2;
                                f7 = f5;
                                paint2.setColor(bm.T0(xe5Var.J3, 1.0f, nwb.x0(null, nwb.Zg, false), nwb.x0(null, nwb.zh, false)));
                            }
                            if (xe5Var.d1()) {
                                radialProgressView3 = radialProgressView5;
                                pl0Var3 = pl0Var6;
                                pl0Var4 = pl0Var7;
                            } else {
                                int x0 = nwb.x0(null, nwb.Ah, false);
                                int i12 = nwb.zh;
                                radialProgressView3 = radialProgressView5;
                                int T0 = bm.T0(xe5Var.J3, 1.0f, x0, nwb.x0(null, i12, false));
                                paint2.setColor(T0);
                                paint2.setShader(null);
                                int i13 = nwb.Zg;
                                pl0Var4 = pl0Var7;
                                pl0Var3 = pl0Var6;
                                bvcVar.a(bm.T0(xe5Var.J3, 1.0f, nwb.x0(null, i13, false), nwb.x0(null, i12, false)), T0);
                                bvcVar2.a(bm.T0(xe5Var.J3, 1.0f, nwb.x0(null, i13, false), nwb.x0(null, i12, false)), T0);
                            }
                            measuredWidth = (int) ((bvcVar3.getMeasuredWidth() / 2.0f) + bvcVar3.getX());
                            y = (int) (bvcVar3.getY() + bm.M(25.0f));
                            matrix4.setTranslate(measuredWidth, y);
                            xe5Var.H2.setLocalMatrix(matrix4);
                            paint2.setAlpha((int) (f7 * 76.0f * xe5Var.K2));
                            canvas2.save();
                            canvas2.scale(bvcVar3.getScaleX() * 1.0f, bvcVar3.getScaleX() * 1.0f, measuredWidth, y);
                            canvas2.save();
                            float x22 = k10.x(0.807f, xe5Var.E2, 0.5f, 0.878f) * xe5Var.F3;
                            canvas2.scale(x22, x22, measuredWidth, y);
                            if (i2 == 1 && !xe5Var.d1() && be6.e(512)) {
                                canvas2.save();
                                canvas2.scale(1.2f, 1.2f, measuredWidth, y);
                                int alpha2 = paint5.getAlpha();
                                paint5.setAlpha((int) ((1.0f - xe5Var.k5.e) * alpha2 * xe5Var.K2));
                                canvas2.drawCircle(measuredWidth, y, bm.M(160.0f), paint5);
                                paint5.setAlpha(alpha2);
                                canvas2.restore();
                            }
                            canvas2.restore();
                            if (!xe5Var.d1() || xe5Var.K2 <= 0.0f) {
                                pl0Var2 = pl0Var4;
                                pl0Var5 = pl0Var3;
                            } else {
                                canvas2.save();
                                float x4 = k10.x(0.807f, xe5Var.E2, interpolation, 0.878f);
                                canvas2.scale(x4, x4, measuredWidth, y);
                                pl0Var5 = pl0Var3;
                                pl0Var5.a(measuredWidth, y, canvas2, paint2);
                                canvas2.restore();
                                canvas2.save();
                                float x5 = k10.x(0.704f, xe5Var.E2, interpolation, 0.926f);
                                canvas2.scale(x5, x5, measuredWidth, y);
                                pl0Var2 = pl0Var4;
                                pl0Var2.a(measuredWidth, y, canvas2, paint2);
                                canvas2.restore();
                            }
                            if (xe5.q5) {
                                if (i2 == 0) {
                                    paint2.setAlpha(dv7.d4);
                                } else {
                                    paint2.setAlpha((int) (f7 * 255.0f));
                                }
                            } else if (i2 == 0) {
                                paint2.setAlpha((int) (xe5Var.L2 * 255.0f));
                            } else {
                                paint2.setAlpha((int) (f7 * 255.0f * xe5Var.L2));
                            }
                            float measuredWidth42 = (getMeasuredWidth() / 2.0f) - bm.M(21.0f);
                            float M32 = bm.M(24.0f);
                            float f232 = (f6 - measuredWidth42) + measuredWidth42;
                            float f242 = xe5Var.K2;
                            float f252 = f232 * f242;
                            float f262 = ((f6 - M32) + M32) * f242;
                            float f272 = measuredWidth + f252;
                            f4 = interpolation;
                            pl0Var = pl0Var5;
                            rectF = rectF3;
                            rectF.set(measuredWidth - f252, y - f262, f272, y + f262);
                            float M42 = (f6 - bm.M(4.0f)) + bm.M(4.0f);
                            paint2.setAlpha((int) (paint2.getAlpha() * xe5Var.K2));
                            canvas2.drawRoundRect(rectF, M42, M42, paint2);
                            if (i2 == 1 || xe5Var.C3.i != 3) {
                                radialProgressView2 = radialProgressView3;
                            } else {
                                radialProgressView2 = radialProgressView3;
                                radialProgressView2.a(canvas2, measuredWidth, y);
                            }
                            canvas2.restore();
                            if (kd5Var != null && kd5Var.getVisibility() == 0) {
                                paint2.setAlpha((int) (kd5Var.getAlpha() * 255.0f));
                                float x32 = kd5Var.getX() - getX();
                                float y32 = kd5Var.getY() - getY();
                                rectF.set(x32, y32, kd5Var.getMeasuredWidth() + x32, kd5Var.getMeasuredHeight() + y32);
                                canvas2.save();
                                canvas2.scale(kd5Var.getScaleX(), kd5Var.getScaleY(), rectF.centerX(), rectF.centerY());
                                canvas2.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint2);
                                canvas2.restore();
                            }
                        }
                        i2++;
                        rectF3 = rectF;
                        pl0Var7 = pl0Var2;
                        radialProgressView5 = radialProgressView2;
                        interpolation = f4;
                        pl0Var6 = pl0Var;
                    }
                    super.dispatchDraw(canvas);
                    if (xe5Var.P3.r == null) {
                    }
                }
            } else {
                we5 we5Var11 = xe5Var.C3;
                if (we5Var11 != null && we5Var11.i == 3) {
                    radialProgressView4.I = true;
                    f2 = 1.0f;
                    radialProgressView4.J = 1.0f;
                    f3 = f2;
                    z = true;
                    if (z) {
                    }
                    float interpolation2 = (this.d.getInterpolation(xe5Var.E3) * 0.6f) + 0.4f;
                    pl0Var6.e(xe5Var.E2, 1.0f);
                    pl0Var7.e(xe5Var.E2, 1.0f);
                    we5Var = xe5Var.B3;
                    if (we5Var == null) {
                    }
                    canvas2 = canvas;
                    paint2 = paint6;
                    RadialProgressView radialProgressView52 = radialProgressView;
                    Matrix matrix42 = matrix;
                    i2 = 0;
                    while (i2 < i) {
                    }
                    super.dispatchDraw(canvas);
                    if (xe5Var.P3.r == null) {
                    }
                }
            }
        }
        f2 = 1.0f;
        f3 = f2;
        z = true;
        if (z) {
        }
        float interpolation22 = (this.d.getInterpolation(xe5Var.E3) * 0.6f) + 0.4f;
        pl0Var6.e(xe5Var.E2, 1.0f);
        pl0Var7.e(xe5Var.E2, 1.0f);
        we5Var = xe5Var.B3;
        if (we5Var == null) {
        }
        canvas2 = canvas;
        paint2 = paint6;
        RadialProgressView radialProgressView522 = radialProgressView;
        Matrix matrix422 = matrix;
        i2 = 0;
        while (i2 < i) {
        }
        super.dispatchDraw(canvas);
        if (xe5Var.P3.r == null) {
        }
    }
}
