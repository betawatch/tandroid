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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ed5 extends xf5 {
    public final OvershootInterpolator d;
    public int e;
    public final /* synthetic */ vf5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed5(vf5 vf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = vf5Var;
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
        uf5 uf5Var;
        Canvas canvas2;
        Paint paint2;
        int i;
        int i2;
        float f4;
        RadialProgressView radialProgressView2;
        ql0 ql0Var;
        ql0 ql0Var2;
        RectF rectF;
        float f5;
        int M;
        float f6;
        float f7;
        RadialProgressView radialProgressView3;
        ql0 ql0Var3;
        ql0 ql0Var4;
        float measuredWidth;
        float y;
        ql0 ql0Var5;
        uf5 uf5Var2;
        Paint paint3;
        float f8;
        byte b;
        byte b2;
        boolean z2;
        boolean z3;
        uf5 uf5Var3;
        int i3;
        int i4;
        int i5;
        int i6;
        float f9;
        vf5 vf5Var = this.f;
        Paint paint4 = vf5Var.y3;
        wwc wwcVar = vf5Var.o1;
        wwc wwcVar2 = vf5Var.q1;
        Matrix matrix2 = vf5Var.I2;
        RadialProgressView radialProgressView4 = vf5Var.T1;
        ql0 ql0Var6 = vf5Var.D2;
        ql0 ql0Var7 = vf5Var.C2;
        RectF rectF2 = vf5Var.l2;
        Paint paint5 = vf5Var.J2;
        ie5 ie5Var = vf5Var.I1;
        int[] iArr = vf5Var.M3;
        wwc wwcVar3 = vf5Var.r1;
        Paint paint6 = vf5Var.x3;
        if (vf5Var.Z3 && vf5Var.V3) {
            return;
        }
        int measuredWidth2 = (getMeasuredWidth() - getMeasuredHeight()) / 2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - vf5Var.D3;
        vf5Var.D3 = elapsedRealtime;
        if (j > 20) {
            j = 17;
        }
        long j2 = j;
        uf5 uf5Var4 = vf5Var.C3;
        if (uf5Var4 != null) {
            uf5Var4.b(0, measuredWidth2, getMeasuredHeight(), j2, vf5Var.E2);
        }
        ql0Var7.a = bm.M(62.0f) * 0.46296296f;
        RectF rectF3 = rectF2;
        ql0Var7.b = l4c.f(bm.M(20.0f), 0.6f, bm.M(62.0f), 0.48076922f);
        ql0Var6.a = bm.M(65.0f) * 0.46296296f;
        ql0Var6.b = l4c.f(bm.M(20.0f), 0.6f, bm.M(65.0f), 0.48076922f);
        float f10 = vf5Var.F2;
        float f11 = vf5Var.E2;
        if (f10 != f11) {
            float f12 = vf5Var.G2;
            f = 0.0f;
            float f13 = (j2 * f12) + f11;
            vf5Var.E2 = f13;
            if (f12 > 0.0f) {
                if (f13 > f10) {
                    vf5Var.E2 = f10;
                }
            } else if (f13 < f10) {
                vf5Var.E2 = f10;
            }
        } else {
            f = 0.0f;
        }
        uf5 uf5Var5 = vf5Var.B3;
        if (uf5Var5 != null) {
            if (uf5Var5.i == 3) {
                radialProgressView4.I = true;
                if (Math.abs(radialProgressView4.n) < 360.0f) {
                    f3 = 1.0f;
                    z = false;
                    if (z) {
                        float f14 = vf5Var.A3;
                        if (f14 != f3) {
                            uf5 uf5Var6 = vf5Var.B3;
                            if (uf5Var6 == null || uf5Var6.i != 3) {
                                f9 = (j2 / 180.0f) + f14;
                                vf5Var.A3 = f9;
                            } else {
                                f9 = (j2 / 100.0f) + f14;
                                vf5Var.A3 = f9;
                            }
                            if (f9 >= 1.0f) {
                                vf5Var.A3 = 1.0f;
                                vf5Var.B3 = null;
                                uf5 uf5Var7 = vf5Var.C3;
                                if (uf5Var7 != null && uf5Var7.i == 3) {
                                    radialProgressView4.I = false;
                                }
                            }
                            vf5Var.L3 = true;
                        }
                        if (!vf5Var.L3 || (uf5Var3 = vf5Var.C3) == null) {
                            paint = paint4;
                            matrix = matrix2;
                            radialProgressView = radialProgressView4;
                            b = 3;
                        } else {
                            vf5Var.L3 = false;
                            uf5 uf5Var8 = vf5Var.B3;
                            if (uf5Var8 != null) {
                                vf5Var.P0(iArr, uf5Var8.i);
                                int i7 = iArr[0];
                                b = 3;
                                int i8 = iArr[1];
                                int i9 = iArr[2];
                                radialProgressView = radialProgressView4;
                                int i10 = iArr[3];
                                matrix = matrix2;
                                vf5Var.P0(iArr, vf5Var.C3.i);
                                paint = paint4;
                                i3 = hp2.f(vf5Var.A3, i7, iArr[0]);
                                i4 = hp2.f(vf5Var.A3, i8, iArr[1]);
                                i5 = hp2.f(vf5Var.A3, i9, iArr[2]);
                                i6 = hp2.f(vf5Var.A3, i10, iArr[3]);
                            } else {
                                paint = paint4;
                                matrix = matrix2;
                                radialProgressView = radialProgressView4;
                                b = 3;
                                vf5Var.P0(iArr, uf5Var3.i);
                                i3 = iArr[0];
                                i4 = iArr[1];
                                i5 = iArr[2];
                                i6 = iArr[3];
                            }
                            if (this.e != i3) {
                                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, bm.M(45.454548f), new int[]{hp2.o(i3, 60), hp2.o(i3, 0)}, (float[]) null, Shader.TileMode.CLAMP);
                                vf5Var.H2 = radialGradient;
                                paint5.setShader(radialGradient);
                                this.e = i3;
                            }
                            wwcVar2.a(i5, i4);
                            wwcVar.a(i5, i4);
                            vf5Var.n1.a(i5, i4);
                            vf5Var.l1.a(i5, i4);
                            wwc wwcVar4 = vf5Var.p1;
                            int i11 = eyb.mh;
                            wwcVar4.a(eyb.v0(null, i11, false), eyb.v0(null, i11, false));
                            vf5Var.m1.a(i4, i6);
                        }
                        uf5 uf5Var9 = vf5Var.C3;
                        if (uf5Var9 != null) {
                            byte b3 = uf5Var9.i;
                            boolean z4 = b3 == 1 || b3 == 0 || vf5.c1(b3);
                            uf5 uf5Var10 = vf5Var.C3;
                            b2 = b;
                            z3 = uf5Var10.i != b2;
                            z2 = z4;
                            uf5Var9 = uf5Var10;
                        } else {
                            b2 = b;
                            z2 = false;
                            z3 = false;
                        }
                        if (vf5Var.B3 == null || uf5Var9 == null || uf5Var9.i != b2) {
                            float f15 = vf5Var.E3;
                            if (z2) {
                                if (f15 != 1.0f) {
                                    float f16 = (j2 / 350.0f) + f15;
                                    vf5Var.E3 = f16;
                                    if (f16 > 1.0f) {
                                        vf5Var.E3 = 1.0f;
                                    }
                                }
                            } else if (f15 != 0.0f) {
                                float f17 = f15 - (j2 / 350.0f);
                                vf5Var.E3 = f17;
                                if (f17 < 0.0f) {
                                    vf5Var.E3 = 0.0f;
                                }
                            }
                        } else {
                            float f18 = vf5Var.E3 - (j2 / 180.0f);
                            vf5Var.E3 = f18;
                            if (f18 < f) {
                                vf5Var.E3 = f;
                            }
                        }
                        float f19 = vf5Var.F3;
                        if (z3) {
                            if (f19 != 1.0f) {
                                float f20 = (j2 / 350.0f) + f19;
                                vf5Var.F3 = f20;
                                if (f20 > 1.0f) {
                                    vf5Var.F3 = 1.0f;
                                }
                            }
                        } else if (f19 != 0.0f) {
                            float f21 = f19 - (j2 / 350.0f);
                            vf5Var.F3 = f21;
                            if (f21 < 0.0f) {
                                vf5Var.F3 = 0.0f;
                            }
                        }
                    } else {
                        paint = paint4;
                        matrix = matrix2;
                        radialProgressView = radialProgressView4;
                    }
                    float interpolation = (this.d.getInterpolation(vf5Var.E3) * 0.6f) + 0.4f;
                    ql0Var6.e(vf5Var.E2, 1.0f);
                    ql0Var7.e(vf5Var.E2, 1.0f);
                    uf5Var = vf5Var.B3;
                    if (uf5Var == null && (uf5Var2 = vf5Var.C3) != null) {
                        if (uf5Var2.i == 3) {
                            paint3 = paint6;
                            float f22 = vf5Var.A3;
                            paint3.setShader(uf5Var.g);
                            f8 = f22;
                        } else if (uf5Var.i == 3) {
                            f8 = 1.0f - vf5Var.A3;
                            Shader shader = uf5Var2.g;
                            paint3 = paint6;
                            paint3.setShader(shader);
                        } else {
                            paint2 = paint6;
                            canvas2 = canvas;
                        }
                        Paint paint7 = paint;
                        paint7.setColor(bm.T0(vf5Var.J3, 1.0f, eyb.v0(null, eyb.Tg, false), eyb.v0(null, eyb.th, false)));
                        float measuredWidth3 = (int) ((wwcVar3.getMeasuredWidth() / 2.0f) + wwcVar3.getX());
                        float y2 = (int) (wwcVar3.getY() + bm.M(25.0f));
                        Matrix matrix3 = matrix;
                        matrix3.setTranslate(measuredWidth3, y2);
                        vf5Var.H2.setLocalMatrix(matrix3);
                        paint3.setAlpha(76);
                        canvas.save();
                        canvas.scale(wwcVar3.getScaleX() * 1.0f, wwcVar3.getScaleY() * 1.0f, measuredWidth3, y2);
                        canvas.save();
                        float y3 = o40.y(0.807f, vf5Var.E2, 0.5f, 0.878f) * vf5Var.F3;
                        canvas.scale(y3, y3, measuredWidth3, y2);
                        canvas.save();
                        canvas.scale(1.2f, 1.2f, measuredWidth3, y2);
                        canvas.drawCircle(measuredWidth3, y2, bm.M(160.0f), paint5);
                        canvas.restore();
                        canvas.restore();
                        if (vf5Var.P2 != null) {
                            canvas.save();
                            float f23 = l4c.f(0.807f, vf5Var.E2, 0.878f, interpolation);
                            canvas.scale(f23, f23, measuredWidth3, y2);
                            ql0Var6.a(measuredWidth3, y2, canvas, paint3);
                            canvas.restore();
                            canvas.save();
                            float f24 = l4c.f(0.704f, vf5Var.E2, 0.926f, interpolation);
                            canvas.scale(f24, f24, measuredWidth3, y2);
                            ql0Var7.a(measuredWidth3, y2, canvas, paint3);
                            canvas.restore();
                        }
                        paint3.setAlpha(sv7.d4);
                        if (z) {
                            canvas.drawCircle(measuredWidth3, y2, bm.M(25.909092f), paint3);
                            paint3.setColor(eyb.v0(null, eyb.xh, false));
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
                        if (vf5Var.P3.r == null) {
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
                        if (i2 == 0 && vf5Var.B3 != null) {
                            if (!vf5Var.d1()) {
                                paint2.setShader(vf5Var.B3.g);
                            }
                            f5 = 1.0f - vf5Var.A3;
                            if (vf5Var.B3.i == 3) {
                                M = bm.M(2.0f);
                                M2 -= M * f5;
                            }
                            if (paint2.getShader() == null) {
                            }
                            f6 = M2;
                            f7 = f5;
                            if (vf5Var.d1()) {
                            }
                            measuredWidth = (int) ((wwcVar3.getMeasuredWidth() / 2.0f) + wwcVar3.getX());
                            y = (int) (wwcVar3.getY() + bm.M(25.0f));
                            matrix4.setTranslate(measuredWidth, y);
                            vf5Var.H2.setLocalMatrix(matrix4);
                            paint2.setAlpha((int) (f7 * 76.0f * vf5Var.K2));
                            canvas2.save();
                            canvas2.scale(wwcVar3.getScaleX() * 1.0f, wwcVar3.getScaleX() * 1.0f, measuredWidth, y);
                            canvas2.save();
                            float y4 = o40.y(0.807f, vf5Var.E2, 0.5f, 0.878f) * vf5Var.F3;
                            canvas2.scale(y4, y4, measuredWidth, y);
                            if (i2 == 1) {
                                canvas2.save();
                                canvas2.scale(1.2f, 1.2f, measuredWidth, y);
                                int alpha = paint5.getAlpha();
                                paint5.setAlpha((int) ((1.0f - vf5Var.k5.e) * alpha * vf5Var.K2));
                                canvas2.drawCircle(measuredWidth, y, bm.M(160.0f), paint5);
                                paint5.setAlpha(alpha);
                                canvas2.restore();
                            }
                            canvas2.restore();
                            if (vf5Var.d1()) {
                            }
                            ql0Var2 = ql0Var4;
                            ql0Var5 = ql0Var3;
                            if (vf5.q5) {
                            }
                            float measuredWidth4 = (getMeasuredWidth() / 2.0f) - bm.M(21.0f);
                            float M3 = bm.M(24.0f);
                            float f25 = (f6 - measuredWidth4) + measuredWidth4;
                            float f26 = vf5Var.K2;
                            float f27 = f25 * f26;
                            float f28 = ((f6 - M3) + M3) * f26;
                            float f29 = measuredWidth + f27;
                            f4 = interpolation;
                            ql0Var = ql0Var5;
                            rectF = rectF3;
                            rectF.set(measuredWidth - f27, y - f28, f29, y + f28);
                            float M4 = (f6 - bm.M(4.0f)) + bm.M(4.0f);
                            paint2.setAlpha((int) (paint2.getAlpha() * vf5Var.K2));
                            canvas2.drawRoundRect(rectF, M4, M4, paint2);
                            if (i2 == 1) {
                            }
                            radialProgressView2 = radialProgressView3;
                            canvas2.restore();
                            if (ie5Var != null) {
                                paint2.setAlpha((int) (ie5Var.getAlpha() * 255.0f));
                                float x = ie5Var.getX() - getX();
                                float y5 = ie5Var.getY() - getY();
                                rectF.set(x, y5, ie5Var.getMeasuredWidth() + x, ie5Var.getMeasuredHeight() + y5);
                                canvas2.save();
                                canvas2.scale(ie5Var.getScaleX(), ie5Var.getScaleY(), rectF.centerX(), rectF.centerY());
                                canvas2.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint2);
                                canvas2.restore();
                            }
                        } else if (i2 != 1 || vf5Var.C3 == null) {
                            f4 = interpolation;
                            radialProgressView2 = radialProgressView5;
                            ql0Var = ql0Var6;
                            ql0Var2 = ql0Var7;
                            rectF = rectF3;
                        } else {
                            if (!vf5Var.d1()) {
                                paint2.setShader(vf5Var.C3.g);
                            }
                            f5 = vf5Var.A3;
                            if (vf5Var.C3.i == 3) {
                                M = bm.M(2.0f);
                                M2 -= M * f5;
                            }
                            if (paint2.getShader() == null || vf5Var.d1()) {
                                f6 = M2;
                                f7 = f5;
                            } else {
                                f6 = M2;
                                f7 = f5;
                                paint2.setColor(bm.T0(vf5Var.J3, 1.0f, eyb.v0(null, eyb.Tg, false), eyb.v0(null, eyb.th, false)));
                            }
                            if (vf5Var.d1()) {
                                radialProgressView3 = radialProgressView5;
                                ql0Var3 = ql0Var6;
                                ql0Var4 = ql0Var7;
                            } else {
                                int v0 = eyb.v0(null, eyb.uh, false);
                                int i12 = eyb.th;
                                radialProgressView3 = radialProgressView5;
                                int T0 = bm.T0(vf5Var.J3, 1.0f, v0, eyb.v0(null, i12, false));
                                paint2.setColor(T0);
                                paint2.setShader(null);
                                int i13 = eyb.Tg;
                                ql0Var4 = ql0Var7;
                                ql0Var3 = ql0Var6;
                                wwcVar.a(bm.T0(vf5Var.J3, 1.0f, eyb.v0(null, i13, false), eyb.v0(null, i12, false)), T0);
                                wwcVar2.a(bm.T0(vf5Var.J3, 1.0f, eyb.v0(null, i13, false), eyb.v0(null, i12, false)), T0);
                            }
                            measuredWidth = (int) ((wwcVar3.getMeasuredWidth() / 2.0f) + wwcVar3.getX());
                            y = (int) (wwcVar3.getY() + bm.M(25.0f));
                            matrix4.setTranslate(measuredWidth, y);
                            vf5Var.H2.setLocalMatrix(matrix4);
                            paint2.setAlpha((int) (f7 * 76.0f * vf5Var.K2));
                            canvas2.save();
                            canvas2.scale(wwcVar3.getScaleX() * 1.0f, wwcVar3.getScaleX() * 1.0f, measuredWidth, y);
                            canvas2.save();
                            float y42 = o40.y(0.807f, vf5Var.E2, 0.5f, 0.878f) * vf5Var.F3;
                            canvas2.scale(y42, y42, measuredWidth, y);
                            if (i2 == 1 && !vf5Var.d1() && ze6.e(512)) {
                                canvas2.save();
                                canvas2.scale(1.2f, 1.2f, measuredWidth, y);
                                int alpha2 = paint5.getAlpha();
                                paint5.setAlpha((int) ((1.0f - vf5Var.k5.e) * alpha2 * vf5Var.K2));
                                canvas2.drawCircle(measuredWidth, y, bm.M(160.0f), paint5);
                                paint5.setAlpha(alpha2);
                                canvas2.restore();
                            }
                            canvas2.restore();
                            if (!vf5Var.d1() || vf5Var.K2 <= 0.0f) {
                                ql0Var2 = ql0Var4;
                                ql0Var5 = ql0Var3;
                            } else {
                                canvas2.save();
                                float y6 = o40.y(0.807f, vf5Var.E2, interpolation, 0.878f);
                                canvas2.scale(y6, y6, measuredWidth, y);
                                ql0Var5 = ql0Var3;
                                ql0Var5.a(measuredWidth, y, canvas2, paint2);
                                canvas2.restore();
                                canvas2.save();
                                float y7 = o40.y(0.704f, vf5Var.E2, interpolation, 0.926f);
                                canvas2.scale(y7, y7, measuredWidth, y);
                                ql0Var2 = ql0Var4;
                                ql0Var2.a(measuredWidth, y, canvas2, paint2);
                                canvas2.restore();
                            }
                            if (vf5.q5) {
                                if (i2 == 0) {
                                    paint2.setAlpha(sv7.d4);
                                } else {
                                    paint2.setAlpha((int) (f7 * 255.0f));
                                }
                            } else if (i2 == 0) {
                                paint2.setAlpha((int) (vf5Var.L2 * 255.0f));
                            } else {
                                paint2.setAlpha((int) (f7 * 255.0f * vf5Var.L2));
                            }
                            float measuredWidth42 = (getMeasuredWidth() / 2.0f) - bm.M(21.0f);
                            float M32 = bm.M(24.0f);
                            float f252 = (f6 - measuredWidth42) + measuredWidth42;
                            float f262 = vf5Var.K2;
                            float f272 = f252 * f262;
                            float f282 = ((f6 - M32) + M32) * f262;
                            float f292 = measuredWidth + f272;
                            f4 = interpolation;
                            ql0Var = ql0Var5;
                            rectF = rectF3;
                            rectF.set(measuredWidth - f272, y - f282, f292, y + f282);
                            float M42 = (f6 - bm.M(4.0f)) + bm.M(4.0f);
                            paint2.setAlpha((int) (paint2.getAlpha() * vf5Var.K2));
                            canvas2.drawRoundRect(rectF, M42, M42, paint2);
                            if (i2 == 1 || vf5Var.C3.i != 3) {
                                radialProgressView2 = radialProgressView3;
                            } else {
                                radialProgressView2 = radialProgressView3;
                                radialProgressView2.a(canvas2, measuredWidth, y);
                            }
                            canvas2.restore();
                            if (ie5Var != null && ie5Var.getVisibility() == 0) {
                                paint2.setAlpha((int) (ie5Var.getAlpha() * 255.0f));
                                float x2 = ie5Var.getX() - getX();
                                float y52 = ie5Var.getY() - getY();
                                rectF.set(x2, y52, ie5Var.getMeasuredWidth() + x2, ie5Var.getMeasuredHeight() + y52);
                                canvas2.save();
                                canvas2.scale(ie5Var.getScaleX(), ie5Var.getScaleY(), rectF.centerX(), rectF.centerY());
                                canvas2.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint2);
                                canvas2.restore();
                            }
                        }
                        i2++;
                        rectF3 = rectF;
                        ql0Var7 = ql0Var2;
                        radialProgressView5 = radialProgressView2;
                        interpolation = f4;
                        ql0Var6 = ql0Var;
                    }
                    super.dispatchDraw(canvas);
                    if (vf5Var.P3.r == null) {
                    }
                }
            } else {
                uf5 uf5Var11 = vf5Var.C3;
                if (uf5Var11 != null && uf5Var11.i == 3) {
                    radialProgressView4.I = true;
                    f2 = 1.0f;
                    radialProgressView4.J = 1.0f;
                    f3 = f2;
                    z = true;
                    if (z) {
                    }
                    float interpolation2 = (this.d.getInterpolation(vf5Var.E3) * 0.6f) + 0.4f;
                    ql0Var6.e(vf5Var.E2, 1.0f);
                    ql0Var7.e(vf5Var.E2, 1.0f);
                    uf5Var = vf5Var.B3;
                    if (uf5Var == null) {
                    }
                    canvas2 = canvas;
                    paint2 = paint6;
                    RadialProgressView radialProgressView52 = radialProgressView;
                    Matrix matrix42 = matrix;
                    i2 = 0;
                    while (i2 < i) {
                    }
                    super.dispatchDraw(canvas);
                    if (vf5Var.P3.r == null) {
                    }
                }
            }
        }
        f2 = 1.0f;
        f3 = f2;
        z = true;
        if (z) {
        }
        float interpolation22 = (this.d.getInterpolation(vf5Var.E3) * 0.6f) + 0.4f;
        ql0Var6.e(vf5Var.E2, 1.0f);
        ql0Var7.e(vf5Var.E2, 1.0f);
        uf5Var = vf5Var.B3;
        if (uf5Var == null) {
        }
        canvas2 = canvas;
        paint2 = paint6;
        RadialProgressView radialProgressView522 = radialProgressView;
        Matrix matrix422 = matrix;
        i2 = 0;
        while (i2 < i) {
        }
        super.dispatchDraw(canvas);
        if (vf5Var.P3.r == null) {
        }
    }
}
