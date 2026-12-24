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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class qd5 extends lg5 {
    public final OvershootInterpolator d;
    public int e;
    public final /* synthetic */ jg5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd5(jg5 jg5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = jg5Var;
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
        ig5 ig5Var;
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
        ig5 ig5Var2;
        Paint paint3;
        float f8;
        byte b;
        byte b2;
        boolean z2;
        boolean z3;
        ig5 ig5Var3;
        int i3;
        int i4;
        int i5;
        int i6;
        float f9;
        jg5 jg5Var = this.f;
        Paint paint4 = jg5Var.y3;
        f0d f0dVar = jg5Var.o1;
        f0d f0dVar2 = jg5Var.q1;
        Matrix matrix2 = jg5Var.I2;
        RadialProgressView radialProgressView4 = jg5Var.T1;
        pl0 pl0Var6 = jg5Var.D2;
        pl0 pl0Var7 = jg5Var.C2;
        RectF rectF2 = jg5Var.l2;
        Paint paint5 = jg5Var.J2;
        ue5 ue5Var = jg5Var.I1;
        int[] iArr = jg5Var.M3;
        f0d f0dVar3 = jg5Var.r1;
        Paint paint6 = jg5Var.x3;
        if (jg5Var.Z3 && jg5Var.V3) {
            return;
        }
        int measuredWidth2 = (getMeasuredWidth() - getMeasuredHeight()) / 2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - jg5Var.D3;
        jg5Var.D3 = elapsedRealtime;
        if (j > 20) {
            j = 17;
        }
        long j2 = j;
        ig5 ig5Var4 = jg5Var.C3;
        if (ig5Var4 != null) {
            ig5Var4.b(0, measuredWidth2, getMeasuredHeight(), j2, jg5Var.E2);
        }
        pl0Var7.a = bm.M(62.0f) * 0.46296296f;
        RectF rectF3 = rectF2;
        pl0Var7.b = m0c.z(bm.M(20.0f), 0.6f, bm.M(62.0f), 0.48076922f);
        pl0Var6.a = bm.M(65.0f) * 0.46296296f;
        pl0Var6.b = m0c.z(bm.M(20.0f), 0.6f, bm.M(65.0f), 0.48076922f);
        float f10 = jg5Var.F2;
        float f11 = jg5Var.E2;
        if (f10 != f11) {
            float f12 = jg5Var.G2;
            f = 0.0f;
            float f13 = (j2 * f12) + f11;
            jg5Var.E2 = f13;
            if (f12 > 0.0f) {
                if (f13 > f10) {
                    jg5Var.E2 = f10;
                }
            } else if (f13 < f10) {
                jg5Var.E2 = f10;
            }
        } else {
            f = 0.0f;
        }
        ig5 ig5Var5 = jg5Var.B3;
        if (ig5Var5 != null) {
            if (ig5Var5.i == 3) {
                radialProgressView4.I = true;
                if (Math.abs(radialProgressView4.n) < 360.0f) {
                    f3 = 1.0f;
                    z = false;
                    if (z) {
                        float f14 = jg5Var.A3;
                        if (f14 != f3) {
                            ig5 ig5Var6 = jg5Var.B3;
                            if (ig5Var6 == null || ig5Var6.i != 3) {
                                f9 = (j2 / 180.0f) + f14;
                                jg5Var.A3 = f9;
                            } else {
                                f9 = (j2 / 100.0f) + f14;
                                jg5Var.A3 = f9;
                            }
                            if (f9 >= 1.0f) {
                                jg5Var.A3 = 1.0f;
                                jg5Var.B3 = null;
                                ig5 ig5Var7 = jg5Var.C3;
                                if (ig5Var7 != null && ig5Var7.i == 3) {
                                    radialProgressView4.I = false;
                                }
                            }
                            jg5Var.L3 = true;
                        }
                        if (!jg5Var.L3 || (ig5Var3 = jg5Var.C3) == null) {
                            paint = paint4;
                            matrix = matrix2;
                            radialProgressView = radialProgressView4;
                            b = 3;
                        } else {
                            jg5Var.L3 = false;
                            ig5 ig5Var8 = jg5Var.B3;
                            if (ig5Var8 != null) {
                                jg5Var.Q0(iArr, ig5Var8.i);
                                int i7 = iArr[0];
                                b = 3;
                                int i8 = iArr[1];
                                int i9 = iArr[2];
                                radialProgressView = radialProgressView4;
                                int i10 = iArr[3];
                                matrix = matrix2;
                                jg5Var.Q0(iArr, jg5Var.C3.i);
                                paint = paint4;
                                i3 = fp2.f(jg5Var.A3, i7, iArr[0]);
                                i4 = fp2.f(jg5Var.A3, i8, iArr[1]);
                                i5 = fp2.f(jg5Var.A3, i9, iArr[2]);
                                i6 = fp2.f(jg5Var.A3, i10, iArr[3]);
                            } else {
                                paint = paint4;
                                matrix = matrix2;
                                radialProgressView = radialProgressView4;
                                b = 3;
                                jg5Var.Q0(iArr, ig5Var3.i);
                                i3 = iArr[0];
                                i4 = iArr[1];
                                i5 = iArr[2];
                                i6 = iArr[3];
                            }
                            if (this.e != i3) {
                                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, bm.M(45.454548f), new int[]{fp2.p(i3, 60), fp2.p(i3, 0)}, (float[]) null, Shader.TileMode.CLAMP);
                                jg5Var.H2 = radialGradient;
                                paint5.setShader(radialGradient);
                                this.e = i3;
                            }
                            f0dVar2.a(i5, i4);
                            f0dVar.a(i5, i4);
                            jg5Var.n1.a(i5, i4);
                            jg5Var.l1.a(i5, i4);
                            f0d f0dVar4 = jg5Var.p1;
                            int i11 = p0c.mh;
                            f0dVar4.a(p0c.v0(null, i11, false), p0c.v0(null, i11, false));
                            jg5Var.m1.a(i4, i6);
                        }
                        ig5 ig5Var9 = jg5Var.C3;
                        if (ig5Var9 != null) {
                            byte b3 = ig5Var9.i;
                            boolean z4 = b3 == 1 || b3 == 0 || jg5.d1(b3);
                            ig5 ig5Var10 = jg5Var.C3;
                            b2 = b;
                            z3 = ig5Var10.i != b2;
                            z2 = z4;
                            ig5Var9 = ig5Var10;
                        } else {
                            b2 = b;
                            z2 = false;
                            z3 = false;
                        }
                        if (jg5Var.B3 == null || ig5Var9 == null || ig5Var9.i != b2) {
                            float f15 = jg5Var.E3;
                            if (z2) {
                                if (f15 != 1.0f) {
                                    float f16 = (j2 / 350.0f) + f15;
                                    jg5Var.E3 = f16;
                                    if (f16 > 1.0f) {
                                        jg5Var.E3 = 1.0f;
                                    }
                                }
                            } else if (f15 != 0.0f) {
                                float f17 = f15 - (j2 / 350.0f);
                                jg5Var.E3 = f17;
                                if (f17 < 0.0f) {
                                    jg5Var.E3 = 0.0f;
                                }
                            }
                        } else {
                            float f18 = jg5Var.E3 - (j2 / 180.0f);
                            jg5Var.E3 = f18;
                            if (f18 < f) {
                                jg5Var.E3 = f;
                            }
                        }
                        float f19 = jg5Var.F3;
                        if (z3) {
                            if (f19 != 1.0f) {
                                float f20 = (j2 / 350.0f) + f19;
                                jg5Var.F3 = f20;
                                if (f20 > 1.0f) {
                                    jg5Var.F3 = 1.0f;
                                }
                            }
                        } else if (f19 != 0.0f) {
                            float f21 = f19 - (j2 / 350.0f);
                            jg5Var.F3 = f21;
                            if (f21 < 0.0f) {
                                jg5Var.F3 = 0.0f;
                            }
                        }
                    } else {
                        paint = paint4;
                        matrix = matrix2;
                        radialProgressView = radialProgressView4;
                    }
                    float interpolation = (this.d.getInterpolation(jg5Var.E3) * 0.6f) + 0.4f;
                    pl0Var6.e(jg5Var.E2, 1.0f);
                    pl0Var7.e(jg5Var.E2, 1.0f);
                    ig5Var = jg5Var.B3;
                    if (ig5Var == null && (ig5Var2 = jg5Var.C3) != null) {
                        if (ig5Var2.i == 3) {
                            paint3 = paint6;
                            float f22 = jg5Var.A3;
                            paint3.setShader(ig5Var.g);
                            f8 = f22;
                        } else if (ig5Var.i == 3) {
                            f8 = 1.0f - jg5Var.A3;
                            Shader shader = ig5Var2.g;
                            paint3 = paint6;
                            paint3.setShader(shader);
                        } else {
                            paint2 = paint6;
                            canvas2 = canvas;
                        }
                        Paint paint7 = paint;
                        paint7.setColor(bm.U0(jg5Var.J3, 1.0f, p0c.v0(null, p0c.Tg, false), p0c.v0(null, p0c.th, false)));
                        float measuredWidth3 = (int) ((f0dVar3.getMeasuredWidth() / 2.0f) + f0dVar3.getX());
                        float y2 = (int) (f0dVar3.getY() + bm.M(25.0f));
                        Matrix matrix3 = matrix;
                        matrix3.setTranslate(measuredWidth3, y2);
                        jg5Var.H2.setLocalMatrix(matrix3);
                        paint3.setAlpha(76);
                        canvas.save();
                        canvas.scale(f0dVar3.getScaleX() * 1.0f, f0dVar3.getScaleY() * 1.0f, measuredWidth3, y2);
                        canvas.save();
                        float y3 = o40.y(0.807f, jg5Var.E2, 0.5f, 0.878f) * jg5Var.F3;
                        canvas.scale(y3, y3, measuredWidth3, y2);
                        canvas.save();
                        canvas.scale(1.2f, 1.2f, measuredWidth3, y2);
                        canvas.drawCircle(measuredWidth3, y2, bm.M(160.0f), paint5);
                        canvas.restore();
                        canvas.restore();
                        if (jg5Var.P2 != null) {
                            canvas.save();
                            float z5 = m0c.z(0.807f, jg5Var.E2, 0.878f, interpolation);
                            canvas.scale(z5, z5, measuredWidth3, y2);
                            pl0Var6.a(measuredWidth3, y2, canvas, paint3);
                            canvas.restore();
                            canvas.save();
                            float z6 = m0c.z(0.704f, jg5Var.E2, 0.926f, interpolation);
                            canvas.scale(z6, z6, measuredWidth3, y2);
                            pl0Var7.a(measuredWidth3, y2, canvas, paint3);
                            canvas.restore();
                        }
                        paint3.setAlpha(xw7.d4);
                        if (z) {
                            canvas.drawCircle(measuredWidth3, y2, bm.M(25.909092f), paint3);
                            paint3.setColor(p0c.v0(null, p0c.xh, false));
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
                        if (jg5Var.P3.r == null) {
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
                        if (i2 == 0 && jg5Var.B3 != null) {
                            if (!jg5Var.e1()) {
                                paint2.setShader(jg5Var.B3.g);
                            }
                            f5 = 1.0f - jg5Var.A3;
                            if (jg5Var.B3.i == 3) {
                                M = bm.M(2.0f);
                                M2 -= M * f5;
                            }
                            if (paint2.getShader() == null) {
                            }
                            f6 = M2;
                            f7 = f5;
                            if (jg5Var.e1()) {
                            }
                            measuredWidth = (int) ((f0dVar3.getMeasuredWidth() / 2.0f) + f0dVar3.getX());
                            y = (int) (f0dVar3.getY() + bm.M(25.0f));
                            matrix4.setTranslate(measuredWidth, y);
                            jg5Var.H2.setLocalMatrix(matrix4);
                            paint2.setAlpha((int) (f7 * 76.0f * jg5Var.K2));
                            canvas2.save();
                            canvas2.scale(f0dVar3.getScaleX() * 1.0f, f0dVar3.getScaleX() * 1.0f, measuredWidth, y);
                            canvas2.save();
                            float y4 = o40.y(0.807f, jg5Var.E2, 0.5f, 0.878f) * jg5Var.F3;
                            canvas2.scale(y4, y4, measuredWidth, y);
                            if (i2 == 1) {
                                canvas2.save();
                                canvas2.scale(1.2f, 1.2f, measuredWidth, y);
                                int alpha = paint5.getAlpha();
                                paint5.setAlpha((int) ((1.0f - jg5Var.k5.e) * alpha * jg5Var.K2));
                                canvas2.drawCircle(measuredWidth, y, bm.M(160.0f), paint5);
                                paint5.setAlpha(alpha);
                                canvas2.restore();
                            }
                            canvas2.restore();
                            if (jg5Var.e1()) {
                            }
                            pl0Var2 = pl0Var4;
                            pl0Var5 = pl0Var3;
                            if (jg5.q5) {
                            }
                            float measuredWidth4 = (getMeasuredWidth() / 2.0f) - bm.M(21.0f);
                            float M3 = bm.M(24.0f);
                            float f23 = (f6 - measuredWidth4) + measuredWidth4;
                            float f24 = jg5Var.K2;
                            float f25 = f23 * f24;
                            float f26 = ((f6 - M3) + M3) * f24;
                            float f27 = measuredWidth + f25;
                            f4 = interpolation;
                            pl0Var = pl0Var5;
                            rectF = rectF3;
                            rectF.set(measuredWidth - f25, y - f26, f27, y + f26);
                            float M4 = (f6 - bm.M(4.0f)) + bm.M(4.0f);
                            paint2.setAlpha((int) (paint2.getAlpha() * jg5Var.K2));
                            canvas2.drawRoundRect(rectF, M4, M4, paint2);
                            if (i2 == 1) {
                            }
                            radialProgressView2 = radialProgressView3;
                            canvas2.restore();
                            if (ue5Var != null) {
                                paint2.setAlpha((int) (ue5Var.getAlpha() * 255.0f));
                                float x = ue5Var.getX() - getX();
                                float y5 = ue5Var.getY() - getY();
                                rectF.set(x, y5, ue5Var.getMeasuredWidth() + x, ue5Var.getMeasuredHeight() + y5);
                                canvas2.save();
                                canvas2.scale(ue5Var.getScaleX(), ue5Var.getScaleY(), rectF.centerX(), rectF.centerY());
                                canvas2.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint2);
                                canvas2.restore();
                            }
                        } else if (i2 != 1 || jg5Var.C3 == null) {
                            f4 = interpolation;
                            radialProgressView2 = radialProgressView5;
                            pl0Var = pl0Var6;
                            pl0Var2 = pl0Var7;
                            rectF = rectF3;
                        } else {
                            if (!jg5Var.e1()) {
                                paint2.setShader(jg5Var.C3.g);
                            }
                            f5 = jg5Var.A3;
                            if (jg5Var.C3.i == 3) {
                                M = bm.M(2.0f);
                                M2 -= M * f5;
                            }
                            if (paint2.getShader() == null || jg5Var.e1()) {
                                f6 = M2;
                                f7 = f5;
                            } else {
                                f6 = M2;
                                f7 = f5;
                                paint2.setColor(bm.U0(jg5Var.J3, 1.0f, p0c.v0(null, p0c.Tg, false), p0c.v0(null, p0c.th, false)));
                            }
                            if (jg5Var.e1()) {
                                radialProgressView3 = radialProgressView5;
                                pl0Var3 = pl0Var6;
                                pl0Var4 = pl0Var7;
                            } else {
                                int v0 = p0c.v0(null, p0c.uh, false);
                                int i12 = p0c.th;
                                radialProgressView3 = radialProgressView5;
                                int U0 = bm.U0(jg5Var.J3, 1.0f, v0, p0c.v0(null, i12, false));
                                paint2.setColor(U0);
                                paint2.setShader(null);
                                int i13 = p0c.Tg;
                                pl0Var4 = pl0Var7;
                                pl0Var3 = pl0Var6;
                                f0dVar.a(bm.U0(jg5Var.J3, 1.0f, p0c.v0(null, i13, false), p0c.v0(null, i12, false)), U0);
                                f0dVar2.a(bm.U0(jg5Var.J3, 1.0f, p0c.v0(null, i13, false), p0c.v0(null, i12, false)), U0);
                            }
                            measuredWidth = (int) ((f0dVar3.getMeasuredWidth() / 2.0f) + f0dVar3.getX());
                            y = (int) (f0dVar3.getY() + bm.M(25.0f));
                            matrix4.setTranslate(measuredWidth, y);
                            jg5Var.H2.setLocalMatrix(matrix4);
                            paint2.setAlpha((int) (f7 * 76.0f * jg5Var.K2));
                            canvas2.save();
                            canvas2.scale(f0dVar3.getScaleX() * 1.0f, f0dVar3.getScaleX() * 1.0f, measuredWidth, y);
                            canvas2.save();
                            float y42 = o40.y(0.807f, jg5Var.E2, 0.5f, 0.878f) * jg5Var.F3;
                            canvas2.scale(y42, y42, measuredWidth, y);
                            if (i2 == 1 && !jg5Var.e1() && nf6.e(512)) {
                                canvas2.save();
                                canvas2.scale(1.2f, 1.2f, measuredWidth, y);
                                int alpha2 = paint5.getAlpha();
                                paint5.setAlpha((int) ((1.0f - jg5Var.k5.e) * alpha2 * jg5Var.K2));
                                canvas2.drawCircle(measuredWidth, y, bm.M(160.0f), paint5);
                                paint5.setAlpha(alpha2);
                                canvas2.restore();
                            }
                            canvas2.restore();
                            if (!jg5Var.e1() || jg5Var.K2 <= 0.0f) {
                                pl0Var2 = pl0Var4;
                                pl0Var5 = pl0Var3;
                            } else {
                                canvas2.save();
                                float y6 = o40.y(0.807f, jg5Var.E2, interpolation, 0.878f);
                                canvas2.scale(y6, y6, measuredWidth, y);
                                pl0Var5 = pl0Var3;
                                pl0Var5.a(measuredWidth, y, canvas2, paint2);
                                canvas2.restore();
                                canvas2.save();
                                float y7 = o40.y(0.704f, jg5Var.E2, interpolation, 0.926f);
                                canvas2.scale(y7, y7, measuredWidth, y);
                                pl0Var2 = pl0Var4;
                                pl0Var2.a(measuredWidth, y, canvas2, paint2);
                                canvas2.restore();
                            }
                            if (jg5.q5) {
                                if (i2 == 0) {
                                    paint2.setAlpha(xw7.d4);
                                } else {
                                    paint2.setAlpha((int) (f7 * 255.0f));
                                }
                            } else if (i2 == 0) {
                                paint2.setAlpha((int) (jg5Var.L2 * 255.0f));
                            } else {
                                paint2.setAlpha((int) (f7 * 255.0f * jg5Var.L2));
                            }
                            float measuredWidth42 = (getMeasuredWidth() / 2.0f) - bm.M(21.0f);
                            float M32 = bm.M(24.0f);
                            float f232 = (f6 - measuredWidth42) + measuredWidth42;
                            float f242 = jg5Var.K2;
                            float f252 = f232 * f242;
                            float f262 = ((f6 - M32) + M32) * f242;
                            float f272 = measuredWidth + f252;
                            f4 = interpolation;
                            pl0Var = pl0Var5;
                            rectF = rectF3;
                            rectF.set(measuredWidth - f252, y - f262, f272, y + f262);
                            float M42 = (f6 - bm.M(4.0f)) + bm.M(4.0f);
                            paint2.setAlpha((int) (paint2.getAlpha() * jg5Var.K2));
                            canvas2.drawRoundRect(rectF, M42, M42, paint2);
                            if (i2 == 1 || jg5Var.C3.i != 3) {
                                radialProgressView2 = radialProgressView3;
                            } else {
                                radialProgressView2 = radialProgressView3;
                                radialProgressView2.a(canvas2, measuredWidth, y);
                            }
                            canvas2.restore();
                            if (ue5Var != null && ue5Var.getVisibility() == 0) {
                                paint2.setAlpha((int) (ue5Var.getAlpha() * 255.0f));
                                float x2 = ue5Var.getX() - getX();
                                float y52 = ue5Var.getY() - getY();
                                rectF.set(x2, y52, ue5Var.getMeasuredWidth() + x2, ue5Var.getMeasuredHeight() + y52);
                                canvas2.save();
                                canvas2.scale(ue5Var.getScaleX(), ue5Var.getScaleY(), rectF.centerX(), rectF.centerY());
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
                    if (jg5Var.P3.r == null) {
                    }
                }
            } else {
                ig5 ig5Var11 = jg5Var.C3;
                if (ig5Var11 != null && ig5Var11.i == 3) {
                    radialProgressView4.I = true;
                    f2 = 1.0f;
                    radialProgressView4.J = 1.0f;
                    f3 = f2;
                    z = true;
                    if (z) {
                    }
                    float interpolation2 = (this.d.getInterpolation(jg5Var.E3) * 0.6f) + 0.4f;
                    pl0Var6.e(jg5Var.E2, 1.0f);
                    pl0Var7.e(jg5Var.E2, 1.0f);
                    ig5Var = jg5Var.B3;
                    if (ig5Var == null) {
                    }
                    canvas2 = canvas;
                    paint2 = paint6;
                    RadialProgressView radialProgressView52 = radialProgressView;
                    Matrix matrix42 = matrix;
                    i2 = 0;
                    while (i2 < i) {
                    }
                    super.dispatchDraw(canvas);
                    if (jg5Var.P3.r == null) {
                    }
                }
            }
        }
        f2 = 1.0f;
        f3 = f2;
        z = true;
        if (z) {
        }
        float interpolation22 = (this.d.getInterpolation(jg5Var.E3) * 0.6f) + 0.4f;
        pl0Var6.e(jg5Var.E2, 1.0f);
        pl0Var7.e(jg5Var.E2, 1.0f);
        ig5Var = jg5Var.B3;
        if (ig5Var == null) {
        }
        canvas2 = canvas;
        paint2 = paint6;
        RadialProgressView radialProgressView522 = radialProgressView;
        Matrix matrix422 = matrix;
        i2 = 0;
        while (i2 < i) {
        }
        super.dispatchDraw(canvas);
        if (jg5Var.P3.r == null) {
        }
    }
}
