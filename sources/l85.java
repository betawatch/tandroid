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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l85 extends fb5 {
    public final OvershootInterpolator d;
    public int e;
    public final /* synthetic */ db5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l85(db5 db5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = db5Var;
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
        cb5 cb5Var;
        Canvas canvas2;
        Paint paint2;
        int i;
        int i2;
        float f4;
        RadialProgressView radialProgressView2;
        gl0 gl0Var;
        gl0 gl0Var2;
        RectF rectF;
        float f5;
        int L;
        float f6;
        float f7;
        RadialProgressView radialProgressView3;
        gl0 gl0Var3;
        gl0 gl0Var4;
        float measuredWidth;
        float y;
        gl0 gl0Var5;
        cb5 cb5Var2;
        Paint paint3;
        float f8;
        byte b;
        byte b2;
        boolean z2;
        boolean z3;
        cb5 cb5Var3;
        int i3;
        int i4;
        int i5;
        int i6;
        float f9;
        db5 db5Var = this.f;
        Paint paint4 = db5Var.C3;
        npc npcVar = db5Var.s1;
        npc npcVar2 = db5Var.u1;
        Matrix matrix2 = db5Var.M2;
        RadialProgressView radialProgressView4 = db5Var.X1;
        gl0 gl0Var6 = db5Var.H2;
        gl0 gl0Var7 = db5Var.G2;
        RectF rectF2 = db5Var.p2;
        Paint paint5 = db5Var.N2;
        p95 p95Var = db5Var.M1;
        int[] iArr = db5Var.Q3;
        npc npcVar3 = db5Var.v1;
        Paint paint6 = db5Var.B3;
        if (db5Var.d4 && db5Var.Z3) {
            return;
        }
        int measuredWidth2 = (getMeasuredWidth() - getMeasuredHeight()) / 2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - db5Var.H3;
        db5Var.H3 = elapsedRealtime;
        if (j > 20) {
            j = 17;
        }
        long j2 = j;
        cb5 cb5Var4 = db5Var.G3;
        if (cb5Var4 != null) {
            cb5Var4.b(0, measuredWidth2, getMeasuredHeight(), j2, db5Var.I2);
        }
        gl0Var7.a = hm.L(62.0f) * 0.46296296f;
        RectF rectF3 = rectF2;
        gl0Var7.b = yqb.z(hm.L(20.0f), 0.6f, hm.L(62.0f), 0.48076922f);
        gl0Var6.a = hm.L(65.0f) * 0.46296296f;
        gl0Var6.b = yqb.z(hm.L(20.0f), 0.6f, hm.L(65.0f), 0.48076922f);
        float f10 = db5Var.J2;
        float f11 = db5Var.I2;
        if (f10 != f11) {
            float f12 = db5Var.K2;
            f = 0.0f;
            float f13 = (j2 * f12) + f11;
            db5Var.I2 = f13;
            if (f12 > 0.0f) {
                if (f13 > f10) {
                    db5Var.I2 = f10;
                }
            } else if (f13 < f10) {
                db5Var.I2 = f10;
            }
        } else {
            f = 0.0f;
        }
        cb5 cb5Var5 = db5Var.F3;
        if (cb5Var5 != null) {
            if (cb5Var5.i == 3) {
                radialProgressView4.I = true;
                if (Math.abs(radialProgressView4.n) < 360.0f) {
                    f3 = 1.0f;
                    z = false;
                    if (z) {
                        float f14 = db5Var.E3;
                        if (f14 != f3) {
                            cb5 cb5Var6 = db5Var.F3;
                            if (cb5Var6 == null || cb5Var6.i != 3) {
                                f9 = (j2 / 180.0f) + f14;
                                db5Var.E3 = f9;
                            } else {
                                f9 = (j2 / 100.0f) + f14;
                                db5Var.E3 = f9;
                            }
                            if (f9 >= 1.0f) {
                                db5Var.E3 = 1.0f;
                                db5Var.F3 = null;
                                cb5 cb5Var7 = db5Var.G3;
                                if (cb5Var7 != null && cb5Var7.i == 3) {
                                    radialProgressView4.I = false;
                                }
                            }
                            db5Var.P3 = true;
                        }
                        if (!db5Var.P3 || (cb5Var3 = db5Var.G3) == null) {
                            paint = paint4;
                            matrix = matrix2;
                            radialProgressView = radialProgressView4;
                            b = 3;
                        } else {
                            db5Var.P3 = false;
                            cb5 cb5Var8 = db5Var.F3;
                            if (cb5Var8 != null) {
                                db5Var.V0(iArr, cb5Var8.i);
                                int i7 = iArr[0];
                                b = 3;
                                int i8 = iArr[1];
                                int i9 = iArr[2];
                                radialProgressView = radialProgressView4;
                                int i10 = iArr[3];
                                matrix = matrix2;
                                db5Var.V0(iArr, db5Var.G3.i);
                                paint = paint4;
                                i3 = co2.f(db5Var.E3, i7, iArr[0]);
                                i4 = co2.f(db5Var.E3, i8, iArr[1]);
                                i5 = co2.f(db5Var.E3, i9, iArr[2]);
                                i6 = co2.f(db5Var.E3, i10, iArr[3]);
                            } else {
                                paint = paint4;
                                matrix = matrix2;
                                radialProgressView = radialProgressView4;
                                b = 3;
                                db5Var.V0(iArr, cb5Var3.i);
                                i3 = iArr[0];
                                i4 = iArr[1];
                                i5 = iArr[2];
                                i6 = iArr[3];
                            }
                            if (this.e != i3) {
                                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, hm.L(45.454548f), new int[]{co2.p(i3, 60), co2.p(i3, 0)}, (float[]) null, Shader.TileMode.CLAMP);
                                db5Var.L2 = radialGradient;
                                paint5.setShader(radialGradient);
                                this.e = i3;
                            }
                            npcVar2.a(i5, i4);
                            npcVar.a(i5, i4);
                            db5Var.r1.a(i5, i4);
                            db5Var.p1.a(i5, i4);
                            npc npcVar4 = db5Var.t1;
                            int i11 = brb.uh;
                            npcVar4.a(brb.w0(null, i11, false), brb.w0(null, i11, false));
                            db5Var.q1.a(i4, i6);
                        }
                        cb5 cb5Var9 = db5Var.G3;
                        if (cb5Var9 != null) {
                            byte b3 = cb5Var9.i;
                            boolean z4 = b3 == 1 || b3 == 0 || db5.i1(b3);
                            cb5 cb5Var10 = db5Var.G3;
                            b2 = b;
                            z3 = cb5Var10.i != b2;
                            z2 = z4;
                            cb5Var9 = cb5Var10;
                        } else {
                            b2 = b;
                            z2 = false;
                            z3 = false;
                        }
                        if (db5Var.F3 == null || cb5Var9 == null || cb5Var9.i != b2) {
                            float f15 = db5Var.I3;
                            if (z2) {
                                if (f15 != 1.0f) {
                                    float f16 = (j2 / 350.0f) + f15;
                                    db5Var.I3 = f16;
                                    if (f16 > 1.0f) {
                                        db5Var.I3 = 1.0f;
                                    }
                                }
                            } else if (f15 != 0.0f) {
                                float f17 = f15 - (j2 / 350.0f);
                                db5Var.I3 = f17;
                                if (f17 < 0.0f) {
                                    db5Var.I3 = 0.0f;
                                }
                            }
                        } else {
                            float f18 = db5Var.I3 - (j2 / 180.0f);
                            db5Var.I3 = f18;
                            if (f18 < f) {
                                db5Var.I3 = f;
                            }
                        }
                        float f19 = db5Var.J3;
                        if (z3) {
                            if (f19 != 1.0f) {
                                float f20 = (j2 / 350.0f) + f19;
                                db5Var.J3 = f20;
                                if (f20 > 1.0f) {
                                    db5Var.J3 = 1.0f;
                                }
                            }
                        } else if (f19 != 0.0f) {
                            float f21 = f19 - (j2 / 350.0f);
                            db5Var.J3 = f21;
                            if (f21 < 0.0f) {
                                db5Var.J3 = 0.0f;
                            }
                        }
                    } else {
                        paint = paint4;
                        matrix = matrix2;
                        radialProgressView = radialProgressView4;
                    }
                    float interpolation = (this.d.getInterpolation(db5Var.I3) * 0.6f) + 0.4f;
                    gl0Var6.e(db5Var.I2, 1.0f);
                    gl0Var7.e(db5Var.I2, 1.0f);
                    cb5Var = db5Var.F3;
                    if (cb5Var == null && (cb5Var2 = db5Var.G3) != null) {
                        if (cb5Var2.i == 3) {
                            paint3 = paint6;
                            float f22 = db5Var.E3;
                            paint3.setShader(cb5Var.g);
                            f8 = f22;
                        } else if (cb5Var.i == 3) {
                            f8 = 1.0f - db5Var.E3;
                            Shader shader = cb5Var2.g;
                            paint3 = paint6;
                            paint3.setShader(shader);
                        } else {
                            paint2 = paint6;
                            canvas2 = canvas;
                        }
                        Paint paint7 = paint;
                        paint7.setColor(hm.R0(db5Var.N3, 1.0f, brb.w0(null, brb.bh, false), brb.w0(null, brb.Bh, false)));
                        float measuredWidth3 = (int) ((npcVar3.getMeasuredWidth() / 2.0f) + npcVar3.getX());
                        float y2 = (int) (npcVar3.getY() + hm.L(25.0f));
                        Matrix matrix3 = matrix;
                        matrix3.setTranslate(measuredWidth3, y2);
                        db5Var.L2.setLocalMatrix(matrix3);
                        paint3.setAlpha(76);
                        canvas.save();
                        canvas.scale(npcVar3.getScaleX() * 1.0f, npcVar3.getScaleY() * 1.0f, measuredWidth3, y2);
                        canvas.save();
                        float x = b10.x(0.807f, db5Var.I2, 0.5f, 0.878f) * db5Var.J3;
                        canvas.scale(x, x, measuredWidth3, y2);
                        canvas.save();
                        canvas.scale(1.2f, 1.2f, measuredWidth3, y2);
                        canvas.drawCircle(measuredWidth3, y2, hm.L(160.0f), paint5);
                        canvas.restore();
                        canvas.restore();
                        if (db5Var.T2 != null) {
                            canvas.save();
                            float z5 = yqb.z(0.807f, db5Var.I2, 0.878f, interpolation);
                            canvas.scale(z5, z5, measuredWidth3, y2);
                            gl0Var6.a(measuredWidth3, y2, canvas, paint3);
                            canvas.restore();
                            canvas.save();
                            float z6 = yqb.z(0.704f, db5Var.I2, 0.926f, interpolation);
                            canvas.scale(z6, z6, measuredWidth3, y2);
                            gl0Var7.a(measuredWidth3, y2, canvas, paint3);
                            canvas.restore();
                        }
                        paint3.setAlpha(op7.d4);
                        if (z) {
                            canvas.drawCircle(measuredWidth3, y2, hm.L(25.909092f), paint3);
                            paint3.setColor(brb.w0(null, brb.Fh, false));
                            if (f8 != 0.0f) {
                                paint3.setAlpha((int) (f8 * 255.0f));
                                paint3.setShader(null);
                                canvas.drawCircle(measuredWidth3, y2, hm.L(25.909092f), paint3);
                            }
                        }
                        canvas.drawCircle(measuredWidth3, y2, hm.L(25.0f) * f8, paint7);
                        if (!z) {
                            radialProgressView.a(canvas, measuredWidth3, y2);
                        }
                        canvas.restore();
                        super.dispatchDraw(canvas);
                        if (db5Var.T3.r == null) {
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
                        float L2 = hm.L(25.909092f);
                        if (i2 == 0 && db5Var.F3 != null) {
                            if (!db5Var.j1()) {
                                paint2.setShader(db5Var.F3.g);
                            }
                            f5 = 1.0f - db5Var.E3;
                            if (db5Var.F3.i == 3) {
                                L = hm.L(2.0f);
                                L2 -= L * f5;
                            }
                            if (paint2.getShader() == null) {
                            }
                            f6 = L2;
                            f7 = f5;
                            if (db5Var.j1()) {
                            }
                            measuredWidth = (int) ((npcVar3.getMeasuredWidth() / 2.0f) + npcVar3.getX());
                            y = (int) (npcVar3.getY() + hm.L(25.0f));
                            matrix4.setTranslate(measuredWidth, y);
                            db5Var.L2.setLocalMatrix(matrix4);
                            paint2.setAlpha((int) (f7 * 76.0f * db5Var.O2));
                            canvas2.save();
                            canvas2.scale(npcVar3.getScaleX() * 1.0f, npcVar3.getScaleX() * 1.0f, measuredWidth, y);
                            canvas2.save();
                            float x2 = b10.x(0.807f, db5Var.I2, 0.5f, 0.878f) * db5Var.J3;
                            canvas2.scale(x2, x2, measuredWidth, y);
                            if (i2 == 1) {
                                canvas2.save();
                                canvas2.scale(1.2f, 1.2f, measuredWidth, y);
                                int alpha = paint5.getAlpha();
                                paint5.setAlpha((int) ((1.0f - db5Var.o5.e) * alpha * db5Var.O2));
                                canvas2.drawCircle(measuredWidth, y, hm.L(160.0f), paint5);
                                paint5.setAlpha(alpha);
                                canvas2.restore();
                            }
                            canvas2.restore();
                            if (db5Var.j1()) {
                            }
                            gl0Var2 = gl0Var4;
                            gl0Var5 = gl0Var3;
                            if (db5.u5) {
                            }
                            float measuredWidth4 = (getMeasuredWidth() / 2.0f) - hm.L(21.0f);
                            float L3 = hm.L(24.0f);
                            float f23 = (f6 - measuredWidth4) + measuredWidth4;
                            float f24 = db5Var.O2;
                            float f25 = f23 * f24;
                            float f26 = ((f6 - L3) + L3) * f24;
                            float f27 = measuredWidth + f25;
                            f4 = interpolation;
                            gl0Var = gl0Var5;
                            rectF = rectF3;
                            rectF.set(measuredWidth - f25, y - f26, f27, y + f26);
                            float L4 = (f6 - hm.L(4.0f)) + hm.L(4.0f);
                            paint2.setAlpha((int) (paint2.getAlpha() * db5Var.O2));
                            canvas2.drawRoundRect(rectF, L4, L4, paint2);
                            if (i2 == 1) {
                            }
                            radialProgressView2 = radialProgressView3;
                            canvas2.restore();
                            if (p95Var != null) {
                                paint2.setAlpha((int) (p95Var.getAlpha() * 255.0f));
                                float x3 = p95Var.getX() - getX();
                                float y3 = p95Var.getY() - getY();
                                rectF.set(x3, y3, p95Var.getMeasuredWidth() + x3, p95Var.getMeasuredHeight() + y3);
                                canvas2.save();
                                canvas2.scale(p95Var.getScaleX(), p95Var.getScaleY(), rectF.centerX(), rectF.centerY());
                                canvas2.drawRoundRect(rectF, hm.L(4.0f), hm.L(4.0f), paint2);
                                canvas2.restore();
                            }
                        } else if (i2 != 1 || db5Var.G3 == null) {
                            f4 = interpolation;
                            radialProgressView2 = radialProgressView5;
                            gl0Var = gl0Var6;
                            gl0Var2 = gl0Var7;
                            rectF = rectF3;
                        } else {
                            if (!db5Var.j1()) {
                                paint2.setShader(db5Var.G3.g);
                            }
                            f5 = db5Var.E3;
                            if (db5Var.G3.i == 3) {
                                L = hm.L(2.0f);
                                L2 -= L * f5;
                            }
                            if (paint2.getShader() == null || db5Var.j1()) {
                                f6 = L2;
                                f7 = f5;
                            } else {
                                f6 = L2;
                                f7 = f5;
                                paint2.setColor(hm.R0(db5Var.N3, 1.0f, brb.w0(null, brb.bh, false), brb.w0(null, brb.Bh, false)));
                            }
                            if (db5Var.j1()) {
                                radialProgressView3 = radialProgressView5;
                                gl0Var3 = gl0Var6;
                                gl0Var4 = gl0Var7;
                            } else {
                                int w0 = brb.w0(null, brb.Ch, false);
                                int i12 = brb.Bh;
                                radialProgressView3 = radialProgressView5;
                                int R0 = hm.R0(db5Var.N3, 1.0f, w0, brb.w0(null, i12, false));
                                paint2.setColor(R0);
                                paint2.setShader(null);
                                int i13 = brb.bh;
                                gl0Var4 = gl0Var7;
                                gl0Var3 = gl0Var6;
                                npcVar.a(hm.R0(db5Var.N3, 1.0f, brb.w0(null, i13, false), brb.w0(null, i12, false)), R0);
                                npcVar2.a(hm.R0(db5Var.N3, 1.0f, brb.w0(null, i13, false), brb.w0(null, i12, false)), R0);
                            }
                            measuredWidth = (int) ((npcVar3.getMeasuredWidth() / 2.0f) + npcVar3.getX());
                            y = (int) (npcVar3.getY() + hm.L(25.0f));
                            matrix4.setTranslate(measuredWidth, y);
                            db5Var.L2.setLocalMatrix(matrix4);
                            paint2.setAlpha((int) (f7 * 76.0f * db5Var.O2));
                            canvas2.save();
                            canvas2.scale(npcVar3.getScaleX() * 1.0f, npcVar3.getScaleX() * 1.0f, measuredWidth, y);
                            canvas2.save();
                            float x22 = b10.x(0.807f, db5Var.I2, 0.5f, 0.878f) * db5Var.J3;
                            canvas2.scale(x22, x22, measuredWidth, y);
                            if (i2 == 1 && !db5Var.j1() && ga6.e(512)) {
                                canvas2.save();
                                canvas2.scale(1.2f, 1.2f, measuredWidth, y);
                                int alpha2 = paint5.getAlpha();
                                paint5.setAlpha((int) ((1.0f - db5Var.o5.e) * alpha2 * db5Var.O2));
                                canvas2.drawCircle(measuredWidth, y, hm.L(160.0f), paint5);
                                paint5.setAlpha(alpha2);
                                canvas2.restore();
                            }
                            canvas2.restore();
                            if (!db5Var.j1() || db5Var.O2 <= 0.0f) {
                                gl0Var2 = gl0Var4;
                                gl0Var5 = gl0Var3;
                            } else {
                                canvas2.save();
                                float x4 = b10.x(0.807f, db5Var.I2, interpolation, 0.878f);
                                canvas2.scale(x4, x4, measuredWidth, y);
                                gl0Var5 = gl0Var3;
                                gl0Var5.a(measuredWidth, y, canvas2, paint2);
                                canvas2.restore();
                                canvas2.save();
                                float x5 = b10.x(0.704f, db5Var.I2, interpolation, 0.926f);
                                canvas2.scale(x5, x5, measuredWidth, y);
                                gl0Var2 = gl0Var4;
                                gl0Var2.a(measuredWidth, y, canvas2, paint2);
                                canvas2.restore();
                            }
                            if (db5.u5) {
                                if (i2 == 0) {
                                    paint2.setAlpha(op7.d4);
                                } else {
                                    paint2.setAlpha((int) (f7 * 255.0f));
                                }
                            } else if (i2 == 0) {
                                paint2.setAlpha((int) (db5Var.P2 * 255.0f));
                            } else {
                                paint2.setAlpha((int) (f7 * 255.0f * db5Var.P2));
                            }
                            float measuredWidth42 = (getMeasuredWidth() / 2.0f) - hm.L(21.0f);
                            float L32 = hm.L(24.0f);
                            float f232 = (f6 - measuredWidth42) + measuredWidth42;
                            float f242 = db5Var.O2;
                            float f252 = f232 * f242;
                            float f262 = ((f6 - L32) + L32) * f242;
                            float f272 = measuredWidth + f252;
                            f4 = interpolation;
                            gl0Var = gl0Var5;
                            rectF = rectF3;
                            rectF.set(measuredWidth - f252, y - f262, f272, y + f262);
                            float L42 = (f6 - hm.L(4.0f)) + hm.L(4.0f);
                            paint2.setAlpha((int) (paint2.getAlpha() * db5Var.O2));
                            canvas2.drawRoundRect(rectF, L42, L42, paint2);
                            if (i2 == 1 || db5Var.G3.i != 3) {
                                radialProgressView2 = radialProgressView3;
                            } else {
                                radialProgressView2 = radialProgressView3;
                                radialProgressView2.a(canvas2, measuredWidth, y);
                            }
                            canvas2.restore();
                            if (p95Var != null && p95Var.getVisibility() == 0) {
                                paint2.setAlpha((int) (p95Var.getAlpha() * 255.0f));
                                float x32 = p95Var.getX() - getX();
                                float y32 = p95Var.getY() - getY();
                                rectF.set(x32, y32, p95Var.getMeasuredWidth() + x32, p95Var.getMeasuredHeight() + y32);
                                canvas2.save();
                                canvas2.scale(p95Var.getScaleX(), p95Var.getScaleY(), rectF.centerX(), rectF.centerY());
                                canvas2.drawRoundRect(rectF, hm.L(4.0f), hm.L(4.0f), paint2);
                                canvas2.restore();
                            }
                        }
                        i2++;
                        rectF3 = rectF;
                        gl0Var7 = gl0Var2;
                        radialProgressView5 = radialProgressView2;
                        interpolation = f4;
                        gl0Var6 = gl0Var;
                    }
                    super.dispatchDraw(canvas);
                    if (db5Var.T3.r == null) {
                    }
                }
            } else {
                cb5 cb5Var11 = db5Var.G3;
                if (cb5Var11 != null && cb5Var11.i == 3) {
                    radialProgressView4.I = true;
                    f2 = 1.0f;
                    radialProgressView4.J = 1.0f;
                    f3 = f2;
                    z = true;
                    if (z) {
                    }
                    float interpolation2 = (this.d.getInterpolation(db5Var.I3) * 0.6f) + 0.4f;
                    gl0Var6.e(db5Var.I2, 1.0f);
                    gl0Var7.e(db5Var.I2, 1.0f);
                    cb5Var = db5Var.F3;
                    if (cb5Var == null) {
                    }
                    canvas2 = canvas;
                    paint2 = paint6;
                    RadialProgressView radialProgressView52 = radialProgressView;
                    Matrix matrix42 = matrix;
                    i2 = 0;
                    while (i2 < i) {
                    }
                    super.dispatchDraw(canvas);
                    if (db5Var.T3.r == null) {
                    }
                }
            }
        }
        f2 = 1.0f;
        f3 = f2;
        z = true;
        if (z) {
        }
        float interpolation22 = (this.d.getInterpolation(db5Var.I3) * 0.6f) + 0.4f;
        gl0Var6.e(db5Var.I2, 1.0f);
        gl0Var7.e(db5Var.I2, 1.0f);
        cb5Var = db5Var.F3;
        if (cb5Var == null) {
        }
        canvas2 = canvas;
        paint2 = paint6;
        RadialProgressView radialProgressView522 = radialProgressView;
        Matrix matrix422 = matrix;
        i2 = 0;
        while (i2 < i) {
        }
        super.dispatchDraw(canvas);
        if (db5Var.T3.r == null) {
        }
    }
}
