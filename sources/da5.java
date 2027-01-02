// default package

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class da5 extends ViewGroup {
    public int a;
    public int b;
    public final LinkedHashMap c;
    public final OvershootInterpolator d;
    public int e;
    public final /* synthetic */ vb5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da5(vb5 vb5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = vb5Var;
        this.c = new LinkedHashMap(16);
        this.d = new OvershootInterpolator(1.5f);
    }

    public final void a(ivf ivfVar) {
        addView(ivfVar);
        this.c.put(ivfVar, new wb5(ivfVar, new c55(this, (byte) 9)));
    }

    public final void b(boolean z, boolean z2) {
        int min;
        int i;
        t84 t84Var;
        int measuredWidth;
        int i2;
        int measuredWidth2 = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        boolean z3 = measuredWidth2 <= measuredHeight;
        if (measuredWidth2 <= 0 || measuredHeight <= 0) {
            return;
        }
        LinkedHashMap linkedHashMap = this.c;
        Iterator it = linkedHashMap.values().iterator();
        int i3 = 0;
        while (it.hasNext()) {
            if (((wb5) it.next()).h) {
                i3++;
            }
        }
        if (i3 == 0) {
            i3 = 1;
        }
        if (z3) {
            min = Math.min(pm.M(50.0f) + Math.max((int) ((measuredHeight - (pm.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredHeight / i3);
            i = (measuredHeight - (i3 * min)) / 2;
        } else {
            int min2 = Math.min(pm.M(50.0f) + Math.max((int) ((measuredWidth2 - (pm.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredWidth2 / i3);
            min = pm.M(76.0f);
            i = (measuredWidth2 - (i3 * min2)) / 2;
            measuredWidth2 = min2;
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        int i4 = 0;
        while (it2.hasNext()) {
            wb5 wb5Var = (wb5) ((Map.Entry) it2.next()).getValue();
            boolean z4 = wb5Var.h;
            ivf ivfVar = wb5Var.e;
            t84 t84Var2 = wb5Var.b;
            wn0 wn0Var = wb5Var.c;
            t84 t84Var3 = wb5Var.a;
            if (z4) {
                if (z3) {
                    measuredWidth = ((measuredWidth2 - ivfVar.getMeasuredWidth()) / 2) + (getMeasuredWidth() - measuredWidth2);
                    i2 = (min * i4) + i;
                } else {
                    measuredWidth = ((measuredWidth2 - ivfVar.getMeasuredWidth()) / 2) + (measuredWidth2 * i4) + i;
                    i2 = getMeasuredHeight() - pm.M(76.0f);
                }
                if (z2 || !((z || t84Var3.h) && wn0Var.f)) {
                    t84Var3.c(measuredWidth);
                } else {
                    t84Var3.a(measuredWidth);
                }
                if (z2 || !((z || t84Var2.h) && wn0Var.f)) {
                    t84Var2.c(i2);
                } else {
                    t84Var2.a(i2);
                }
                i4++;
            }
            wn0Var.a(wb5Var.h, !z2 && (z || ((t84Var = wn0Var.h) != null && t84Var.h)));
        }
        invalidate();
    }

    public final void c(ivf ivfVar, boolean z, boolean z2) {
        wb5 wb5Var = (wb5) this.c.get(ivfVar);
        if (wb5Var == null || wb5Var.h == z) {
            return;
        }
        wb5Var.h = z;
        b(z2, false);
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
        ub5 ub5Var;
        Canvas canvas2;
        Paint paint2;
        int i;
        int i2;
        float f4;
        RadialProgressView radialProgressView2;
        yl0 yl0Var;
        yl0 yl0Var2;
        RectF rectF;
        float f5;
        int M;
        float f6;
        float f7;
        RadialProgressView radialProgressView3;
        yl0 yl0Var3;
        yl0 yl0Var4;
        float measuredWidth;
        float y;
        yl0 yl0Var5;
        ub5 ub5Var2;
        Paint paint3;
        float f8;
        byte b;
        byte b2;
        boolean z2;
        boolean z3;
        ub5 ub5Var3;
        int i3;
        int i4;
        int i5;
        int i6;
        float f9;
        vb5 vb5Var = this.f;
        Paint paint4 = vb5Var.B3;
        ivf ivfVar = vb5Var.r1;
        ivf ivfVar2 = vb5Var.t1;
        Matrix matrix2 = vb5Var.L2;
        RadialProgressView radialProgressView4 = vb5Var.W1;
        yl0 yl0Var6 = vb5Var.G2;
        yl0 yl0Var7 = vb5Var.F2;
        RectF rectF2 = vb5Var.o2;
        Paint paint5 = vb5Var.M2;
        w8 w8Var = vb5Var.L1;
        int[] iArr = vb5Var.P3;
        ivf ivfVar3 = vb5Var.u1;
        Paint paint6 = vb5Var.A3;
        if (vb5Var.c4 && vb5Var.Y3) {
            return;
        }
        int measuredWidth2 = (getMeasuredWidth() - getMeasuredHeight()) / 2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - vb5Var.G3;
        vb5Var.G3 = elapsedRealtime;
        if (j > 20) {
            j = 17;
        }
        long j2 = j;
        ub5 ub5Var4 = vb5Var.F3;
        if (ub5Var4 != null) {
            ub5Var4.b(0, measuredWidth2, getMeasuredHeight(), j2, vb5Var.H2);
        }
        yl0Var7.a = pm.M(62.0f) * 0.46296296f;
        RectF rectF3 = rectF2;
        yl0Var7.b = dja.z(pm.M(20.0f), 0.6f, pm.M(62.0f), 0.48076922f);
        yl0Var6.a = pm.M(65.0f) * 0.46296296f;
        yl0Var6.b = dja.z(pm.M(20.0f), 0.6f, pm.M(65.0f), 0.48076922f);
        float f10 = vb5Var.I2;
        float f11 = vb5Var.H2;
        if (f10 != f11) {
            float f12 = vb5Var.J2;
            f = 0.0f;
            float f13 = (j2 * f12) + f11;
            vb5Var.H2 = f13;
            if (f12 > 0.0f) {
                if (f13 > f10) {
                    vb5Var.H2 = f10;
                }
            } else if (f13 < f10) {
                vb5Var.H2 = f10;
            }
        } else {
            f = 0.0f;
        }
        ub5 ub5Var5 = vb5Var.E3;
        if (ub5Var5 != null) {
            if (ub5Var5.i == 3) {
                radialProgressView4.L = true;
                if (Math.abs(radialProgressView4.n) < 360.0f) {
                    f3 = 1.0f;
                    z = false;
                    if (z) {
                        float f14 = vb5Var.D3;
                        if (f14 != f3) {
                            ub5 ub5Var6 = vb5Var.E3;
                            if (ub5Var6 == null || ub5Var6.i != 3) {
                                f9 = (j2 / 180.0f) + f14;
                                vb5Var.D3 = f9;
                            } else {
                                f9 = (j2 / 100.0f) + f14;
                                vb5Var.D3 = f9;
                            }
                            if (f9 >= 1.0f) {
                                vb5Var.D3 = 1.0f;
                                vb5Var.E3 = null;
                                ub5 ub5Var7 = vb5Var.F3;
                                if (ub5Var7 != null && ub5Var7.i == 3) {
                                    radialProgressView4.L = false;
                                }
                            }
                            vb5Var.O3 = true;
                        }
                        if (!vb5Var.O3 || (ub5Var3 = vb5Var.F3) == null) {
                            paint = paint4;
                            matrix = matrix2;
                            radialProgressView = radialProgressView4;
                            b = 3;
                        } else {
                            vb5Var.O3 = false;
                            ub5 ub5Var8 = vb5Var.E3;
                            if (ub5Var8 != null) {
                                vb5Var.Q0(iArr, ub5Var8.i);
                                int i7 = iArr[0];
                                b = 3;
                                int i8 = iArr[1];
                                int i9 = iArr[2];
                                radialProgressView = radialProgressView4;
                                int i10 = iArr[3];
                                matrix = matrix2;
                                vb5Var.Q0(iArr, vb5Var.F3.i);
                                paint = paint4;
                                i3 = im2.f(vb5Var.D3, i7, iArr[0]);
                                i4 = im2.f(vb5Var.D3, i8, iArr[1]);
                                i5 = im2.f(vb5Var.D3, i9, iArr[2]);
                                i6 = im2.f(vb5Var.D3, i10, iArr[3]);
                            } else {
                                paint = paint4;
                                matrix = matrix2;
                                radialProgressView = radialProgressView4;
                                b = 3;
                                vb5Var.Q0(iArr, ub5Var3.i);
                                i3 = iArr[0];
                                i4 = iArr[1];
                                i5 = iArr[2];
                                i6 = iArr[3];
                            }
                            if (this.e != i3) {
                                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, pm.M(45.454548f), new int[]{im2.p(i3, 60), im2.p(i3, 0)}, (float[]) null, Shader.TileMode.CLAMP);
                                vb5Var.K2 = radialGradient;
                                paint5.setShader(radialGradient);
                                this.e = i3;
                            }
                            ivfVar2.a(i5, i4);
                            ivfVar.a(i5, i4);
                            vb5Var.q1.a(i5, i4);
                            vb5Var.o1.a(i5, i4);
                            ivf ivfVar4 = vb5Var.s1;
                            int i11 = eve.mh;
                            ivfVar4.a(eve.v0(null, i11, false), eve.v0(null, i11, false));
                            vb5Var.p1.a(i4, i6);
                        }
                        ub5 ub5Var9 = vb5Var.F3;
                        if (ub5Var9 != null) {
                            byte b3 = ub5Var9.i;
                            boolean z4 = b3 == 1 || b3 == 0 || vb5.d1(b3);
                            ub5 ub5Var10 = vb5Var.F3;
                            b2 = b;
                            z3 = ub5Var10.i != b2;
                            z2 = z4;
                            ub5Var9 = ub5Var10;
                        } else {
                            b2 = b;
                            z2 = false;
                            z3 = false;
                        }
                        if (vb5Var.E3 == null || ub5Var9 == null || ub5Var9.i != b2) {
                            float f15 = vb5Var.H3;
                            if (z2) {
                                if (f15 != 1.0f) {
                                    float f16 = (j2 / 350.0f) + f15;
                                    vb5Var.H3 = f16;
                                    if (f16 > 1.0f) {
                                        vb5Var.H3 = 1.0f;
                                    }
                                }
                            } else if (f15 != 0.0f) {
                                float f17 = f15 - (j2 / 350.0f);
                                vb5Var.H3 = f17;
                                if (f17 < 0.0f) {
                                    vb5Var.H3 = 0.0f;
                                }
                            }
                        } else {
                            float f18 = vb5Var.H3 - (j2 / 180.0f);
                            vb5Var.H3 = f18;
                            if (f18 < f) {
                                vb5Var.H3 = f;
                            }
                        }
                        float f19 = vb5Var.I3;
                        if (z3) {
                            if (f19 != 1.0f) {
                                float f20 = (j2 / 350.0f) + f19;
                                vb5Var.I3 = f20;
                                if (f20 > 1.0f) {
                                    vb5Var.I3 = 1.0f;
                                }
                            }
                        } else if (f19 != 0.0f) {
                            float f21 = f19 - (j2 / 350.0f);
                            vb5Var.I3 = f21;
                            if (f21 < 0.0f) {
                                vb5Var.I3 = 0.0f;
                            }
                        }
                    } else {
                        paint = paint4;
                        matrix = matrix2;
                        radialProgressView = radialProgressView4;
                    }
                    float interpolation = (this.d.getInterpolation(vb5Var.H3) * 0.6f) + 0.4f;
                    yl0Var6.e(vb5Var.H2, 1.0f);
                    yl0Var7.e(vb5Var.H2, 1.0f);
                    ub5Var = vb5Var.E3;
                    if (ub5Var == null && (ub5Var2 = vb5Var.F3) != null) {
                        if (ub5Var2.i == 3) {
                            paint3 = paint6;
                            float f22 = vb5Var.D3;
                            paint3.setShader(ub5Var.g);
                            f8 = f22;
                        } else if (ub5Var.i == 3) {
                            f8 = 1.0f - vb5Var.D3;
                            Shader shader = ub5Var2.g;
                            paint3 = paint6;
                            paint3.setShader(shader);
                        } else {
                            paint2 = paint6;
                            canvas2 = canvas;
                        }
                        Paint paint7 = paint;
                        paint7.setColor(pm.U0(vb5Var.M3, 1.0f, eve.v0(null, eve.Tg, false), eve.v0(null, eve.th, false)));
                        float measuredWidth3 = (int) ((ivfVar3.getMeasuredWidth() / 2.0f) + ivfVar3.getX());
                        float y2 = (int) (ivfVar3.getY() + pm.M(25.0f));
                        Matrix matrix3 = matrix;
                        matrix3.setTranslate(measuredWidth3, y2);
                        vb5Var.K2.setLocalMatrix(matrix3);
                        paint3.setAlpha(76);
                        canvas.save();
                        canvas.scale(ivfVar3.getScaleX() * 1.0f, ivfVar3.getScaleY() * 1.0f, measuredWidth3, y2);
                        canvas.save();
                        float y3 = b50.y(0.807f, vb5Var.H2, 0.5f, 0.878f) * vb5Var.I3;
                        canvas.scale(y3, y3, measuredWidth3, y2);
                        canvas.save();
                        canvas.scale(1.2f, 1.2f, measuredWidth3, y2);
                        canvas.drawCircle(measuredWidth3, y2, pm.M(160.0f), paint5);
                        canvas.restore();
                        canvas.restore();
                        if (vb5Var.S2 != null) {
                            canvas.save();
                            float z5 = dja.z(0.807f, vb5Var.H2, 0.878f, interpolation);
                            canvas.scale(z5, z5, measuredWidth3, y2);
                            yl0Var6.a(measuredWidth3, y2, canvas, paint3);
                            canvas.restore();
                            canvas.save();
                            float z6 = dja.z(0.704f, vb5Var.H2, 0.926f, interpolation);
                            canvas.scale(z6, z6, measuredWidth3, y2);
                            yl0Var7.a(measuredWidth3, y2, canvas, paint3);
                            canvas.restore();
                        }
                        paint3.setAlpha(jq7.d4);
                        if (z) {
                            canvas.drawCircle(measuredWidth3, y2, pm.M(25.909092f), paint3);
                            paint3.setColor(eve.v0(null, eve.xh, false));
                            if (f8 != 0.0f) {
                                paint3.setAlpha((int) (f8 * 255.0f));
                                paint3.setShader(null);
                                canvas.drawCircle(measuredWidth3, y2, pm.M(25.909092f), paint3);
                            }
                        }
                        canvas.drawCircle(measuredWidth3, y2, pm.M(25.0f) * f8, paint7);
                        if (!z) {
                            radialProgressView.a(canvas, measuredWidth3, y2);
                        }
                        canvas.restore();
                        super.dispatchDraw(canvas);
                        if (vb5Var.S3.r == null) {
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
                        float M2 = pm.M(25.909092f);
                        if (i2 == 0 && vb5Var.E3 != null) {
                            if (!vb5Var.e1()) {
                                paint2.setShader(vb5Var.E3.g);
                            }
                            f5 = 1.0f - vb5Var.D3;
                            if (vb5Var.E3.i == 3) {
                                M = pm.M(2.0f);
                                M2 -= M * f5;
                            }
                            if (paint2.getShader() == null) {
                            }
                            f6 = M2;
                            f7 = f5;
                            if (vb5Var.e1()) {
                            }
                            measuredWidth = (int) ((ivfVar3.getMeasuredWidth() / 2.0f) + ivfVar3.getX());
                            y = (int) (ivfVar3.getY() + pm.M(25.0f));
                            matrix4.setTranslate(measuredWidth, y);
                            vb5Var.K2.setLocalMatrix(matrix4);
                            paint2.setAlpha((int) (f7 * 76.0f * vb5Var.N2));
                            canvas2.save();
                            canvas2.scale(ivfVar3.getScaleX() * 1.0f, ivfVar3.getScaleX() * 1.0f, measuredWidth, y);
                            canvas2.save();
                            float y4 = b50.y(0.807f, vb5Var.H2, 0.5f, 0.878f) * vb5Var.I3;
                            canvas2.scale(y4, y4, measuredWidth, y);
                            if (i2 == 1) {
                                canvas2.save();
                                canvas2.scale(1.2f, 1.2f, measuredWidth, y);
                                int alpha = paint5.getAlpha();
                                paint5.setAlpha((int) ((1.0f - vb5Var.n5.e) * alpha * vb5Var.N2));
                                canvas2.drawCircle(measuredWidth, y, pm.M(160.0f), paint5);
                                paint5.setAlpha(alpha);
                                canvas2.restore();
                            }
                            canvas2.restore();
                            if (vb5Var.e1()) {
                            }
                            yl0Var2 = yl0Var4;
                            yl0Var5 = yl0Var3;
                            if (vb5.t5) {
                            }
                            float measuredWidth4 = (getMeasuredWidth() / 2.0f) - pm.M(21.0f);
                            float M3 = pm.M(24.0f);
                            float f23 = (f6 - measuredWidth4) + measuredWidth4;
                            float f24 = vb5Var.N2;
                            float f25 = f23 * f24;
                            float f26 = ((f6 - M3) + M3) * f24;
                            float f27 = measuredWidth + f25;
                            f4 = interpolation;
                            yl0Var = yl0Var5;
                            rectF = rectF3;
                            rectF.set(measuredWidth - f25, y - f26, f27, y + f26);
                            float M4 = (f6 - pm.M(4.0f)) + pm.M(4.0f);
                            paint2.setAlpha((int) (paint2.getAlpha() * vb5Var.N2));
                            canvas2.drawRoundRect(rectF, M4, M4, paint2);
                            if (i2 == 1) {
                            }
                            radialProgressView2 = radialProgressView3;
                            canvas2.restore();
                            if (w8Var != null) {
                                paint2.setAlpha((int) (w8Var.getAlpha() * 255.0f));
                                float x = w8Var.getX() - getX();
                                float y5 = w8Var.getY() - getY();
                                rectF.set(x, y5, w8Var.getMeasuredWidth() + x, w8Var.getMeasuredHeight() + y5);
                                canvas2.save();
                                canvas2.scale(w8Var.getScaleX(), w8Var.getScaleY(), rectF.centerX(), rectF.centerY());
                                canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint2);
                                canvas2.restore();
                            }
                        } else if (i2 != 1 || vb5Var.F3 == null) {
                            f4 = interpolation;
                            radialProgressView2 = radialProgressView5;
                            yl0Var = yl0Var6;
                            yl0Var2 = yl0Var7;
                            rectF = rectF3;
                        } else {
                            if (!vb5Var.e1()) {
                                paint2.setShader(vb5Var.F3.g);
                            }
                            f5 = vb5Var.D3;
                            if (vb5Var.F3.i == 3) {
                                M = pm.M(2.0f);
                                M2 -= M * f5;
                            }
                            if (paint2.getShader() == null || vb5Var.e1()) {
                                f6 = M2;
                                f7 = f5;
                            } else {
                                f6 = M2;
                                f7 = f5;
                                paint2.setColor(pm.U0(vb5Var.M3, 1.0f, eve.v0(null, eve.Tg, false), eve.v0(null, eve.th, false)));
                            }
                            if (vb5Var.e1()) {
                                radialProgressView3 = radialProgressView5;
                                yl0Var3 = yl0Var6;
                                yl0Var4 = yl0Var7;
                            } else {
                                int v0 = eve.v0(null, eve.uh, false);
                                int i12 = eve.th;
                                radialProgressView3 = radialProgressView5;
                                int U0 = pm.U0(vb5Var.M3, 1.0f, v0, eve.v0(null, i12, false));
                                paint2.setColor(U0);
                                paint2.setShader(null);
                                int i13 = eve.Tg;
                                yl0Var4 = yl0Var7;
                                yl0Var3 = yl0Var6;
                                ivfVar.a(pm.U0(vb5Var.M3, 1.0f, eve.v0(null, i13, false), eve.v0(null, i12, false)), U0);
                                ivfVar2.a(pm.U0(vb5Var.M3, 1.0f, eve.v0(null, i13, false), eve.v0(null, i12, false)), U0);
                            }
                            measuredWidth = (int) ((ivfVar3.getMeasuredWidth() / 2.0f) + ivfVar3.getX());
                            y = (int) (ivfVar3.getY() + pm.M(25.0f));
                            matrix4.setTranslate(measuredWidth, y);
                            vb5Var.K2.setLocalMatrix(matrix4);
                            paint2.setAlpha((int) (f7 * 76.0f * vb5Var.N2));
                            canvas2.save();
                            canvas2.scale(ivfVar3.getScaleX() * 1.0f, ivfVar3.getScaleX() * 1.0f, measuredWidth, y);
                            canvas2.save();
                            float y42 = b50.y(0.807f, vb5Var.H2, 0.5f, 0.878f) * vb5Var.I3;
                            canvas2.scale(y42, y42, measuredWidth, y);
                            if (i2 == 1 && !vb5Var.e1() && a3i.e(512)) {
                                canvas2.save();
                                canvas2.scale(1.2f, 1.2f, measuredWidth, y);
                                int alpha2 = paint5.getAlpha();
                                paint5.setAlpha((int) ((1.0f - vb5Var.n5.e) * alpha2 * vb5Var.N2));
                                canvas2.drawCircle(measuredWidth, y, pm.M(160.0f), paint5);
                                paint5.setAlpha(alpha2);
                                canvas2.restore();
                            }
                            canvas2.restore();
                            if (!vb5Var.e1() || vb5Var.N2 <= 0.0f) {
                                yl0Var2 = yl0Var4;
                                yl0Var5 = yl0Var3;
                            } else {
                                canvas2.save();
                                float y6 = b50.y(0.807f, vb5Var.H2, interpolation, 0.878f);
                                canvas2.scale(y6, y6, measuredWidth, y);
                                yl0Var5 = yl0Var3;
                                yl0Var5.a(measuredWidth, y, canvas2, paint2);
                                canvas2.restore();
                                canvas2.save();
                                float y7 = b50.y(0.704f, vb5Var.H2, interpolation, 0.926f);
                                canvas2.scale(y7, y7, measuredWidth, y);
                                yl0Var2 = yl0Var4;
                                yl0Var2.a(measuredWidth, y, canvas2, paint2);
                                canvas2.restore();
                            }
                            if (vb5.t5) {
                                if (i2 == 0) {
                                    paint2.setAlpha(jq7.d4);
                                } else {
                                    paint2.setAlpha((int) (f7 * 255.0f));
                                }
                            } else if (i2 == 0) {
                                paint2.setAlpha((int) (vb5Var.O2 * 255.0f));
                            } else {
                                paint2.setAlpha((int) (f7 * 255.0f * vb5Var.O2));
                            }
                            float measuredWidth42 = (getMeasuredWidth() / 2.0f) - pm.M(21.0f);
                            float M32 = pm.M(24.0f);
                            float f232 = (f6 - measuredWidth42) + measuredWidth42;
                            float f242 = vb5Var.N2;
                            float f252 = f232 * f242;
                            float f262 = ((f6 - M32) + M32) * f242;
                            float f272 = measuredWidth + f252;
                            f4 = interpolation;
                            yl0Var = yl0Var5;
                            rectF = rectF3;
                            rectF.set(measuredWidth - f252, y - f262, f272, y + f262);
                            float M42 = (f6 - pm.M(4.0f)) + pm.M(4.0f);
                            paint2.setAlpha((int) (paint2.getAlpha() * vb5Var.N2));
                            canvas2.drawRoundRect(rectF, M42, M42, paint2);
                            if (i2 == 1 || vb5Var.F3.i != 3) {
                                radialProgressView2 = radialProgressView3;
                            } else {
                                radialProgressView2 = radialProgressView3;
                                radialProgressView2.a(canvas2, measuredWidth, y);
                            }
                            canvas2.restore();
                            if (w8Var != null && w8Var.getVisibility() == 0) {
                                paint2.setAlpha((int) (w8Var.getAlpha() * 255.0f));
                                float x2 = w8Var.getX() - getX();
                                float y52 = w8Var.getY() - getY();
                                rectF.set(x2, y52, w8Var.getMeasuredWidth() + x2, w8Var.getMeasuredHeight() + y52);
                                canvas2.save();
                                canvas2.scale(w8Var.getScaleX(), w8Var.getScaleY(), rectF.centerX(), rectF.centerY());
                                canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint2);
                                canvas2.restore();
                            }
                        }
                        i2++;
                        rectF3 = rectF;
                        yl0Var7 = yl0Var2;
                        radialProgressView5 = radialProgressView2;
                        interpolation = f4;
                        yl0Var6 = yl0Var;
                    }
                    super.dispatchDraw(canvas);
                    if (vb5Var.S3.r == null) {
                    }
                }
            } else {
                ub5 ub5Var11 = vb5Var.F3;
                if (ub5Var11 != null && ub5Var11.i == 3) {
                    radialProgressView4.L = true;
                    f2 = 1.0f;
                    radialProgressView4.M = 1.0f;
                    f3 = f2;
                    z = true;
                    if (z) {
                    }
                    float interpolation2 = (this.d.getInterpolation(vb5Var.H3) * 0.6f) + 0.4f;
                    yl0Var6.e(vb5Var.H2, 1.0f);
                    yl0Var7.e(vb5Var.H2, 1.0f);
                    ub5Var = vb5Var.E3;
                    if (ub5Var == null) {
                    }
                    canvas2 = canvas;
                    paint2 = paint6;
                    RadialProgressView radialProgressView52 = radialProgressView;
                    Matrix matrix42 = matrix;
                    i2 = 0;
                    while (i2 < i) {
                    }
                    super.dispatchDraw(canvas);
                    if (vb5Var.S3.r == null) {
                    }
                }
            }
        }
        f2 = 1.0f;
        f3 = f2;
        z = true;
        if (z) {
        }
        float interpolation22 = (this.d.getInterpolation(vb5Var.H3) * 0.6f) + 0.4f;
        yl0Var6.e(vb5Var.H2, 1.0f);
        yl0Var7.e(vb5Var.H2, 1.0f);
        ub5Var = vb5Var.E3;
        if (ub5Var == null) {
        }
        canvas2 = canvas;
        paint2 = paint6;
        RadialProgressView radialProgressView522 = radialProgressView;
        Matrix matrix422 = matrix;
        i2 = 0;
        while (i2 < i) {
        }
        super.dispatchDraw(canvas);
        if (vb5Var.S3.r == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pm.M(76.0f), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(pm.M(76.0f), TLObject.FLAG_30);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            getChildAt(i3).measure(makeMeasureSpec, makeMeasureSpec2);
        }
        if (this.a == size && this.b == size2) {
            b(true, false);
            return;
        }
        b(false, true);
        this.a = size;
        this.b = size2;
    }
}
