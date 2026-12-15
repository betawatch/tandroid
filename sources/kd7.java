// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.f0;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class kd7 extends View {
    public static final f73 M = new f73(0.25d, 0.1d, 0.25d, 1.0d);
    public static final float[][] N = {new float[]{0.17f, 0.56f, 0.37f}, new float[]{0.14f, 0.52f, 0.36f}};
    public static final boolean[][] O = {new boolean[]{true, false}, new boolean[]{false, false}, new boolean[]{true, true}};
    public static final float[][] P = {new float[]{0.255f, 0.745f}, new float[]{0.3f, 0.7f}, new float[]{0.275f, 0.715f}};
    public final float[] E;
    public float F;
    public float G;
    public float H;
    public float I;
    public float J;
    public ValueAnimator K;
    public int L;
    public jd7 a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final TextPaint e;
    private final Path f;
    public final RectF h;
    public final RectF[] n;
    public final float[] r;
    public final String[] s;
    public final float[] w;
    public int x;
    public final float[] y;

    public kd7(Context context) {
        super(context);
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new TextPaint(1);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF[3];
        this.r = new float[8];
        this.s = new String[3];
        this.w = new float[3];
        this.y = new float[3];
        this.E = new float[3];
        this.J = 1.0f;
        this.L = -1;
        int i = 0;
        for (int i2 = 0; i2 < 3; i2++) {
            this.n[i2] = new RectF();
        }
        this.e.setTextSize(bm.M(14.0f));
        this.e.setTypeface(bm.o());
        Paint paint = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.c.setStrokeCap(Paint.Cap.ROUND);
        this.d.setStyle(style);
        this.d.setStrokeWidth(bm.M(2.0f));
        this.s[0] = fi6.M0(2131748188, null);
        this.s[1] = fi6.M0(2131748184, null);
        this.s[2] = fi6.M0(2131748186, null);
        if (doa.C0) {
            i = 1;
        } else if (doa.D0) {
            i = 2;
        }
        this.x = i;
        this.y[i] = 1.0f;
        this.F = -1.0f;
        setFocusable(true);
    }

    public static float b(float f, long j, long j2) {
        return a37.d(f - j, j2, 1.0f, 0.0f);
    }

    public final int a(float f) {
        for (int i = 0; i < 3; i++) {
            float M2 = bm.M(6.0f);
            RectF rectF = this.n[i];
            if (f >= rectF.left - M2 && f <= rectF.right + M2) {
                return i;
            }
        }
        return -1;
    }

    public final void c(int i) {
        if (i != this.x) {
            try {
                performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (i >= 0 && i < 3 && i != this.x) {
                ValueAnimator valueAnimator = this.K;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.K = null;
                }
                this.x = i;
                float f = this.F;
                float[] fArr = this.y;
                if (f < 0.0f) {
                    int i2 = 0;
                    while (true) {
                        float f2 = 1.0f;
                        if (i2 >= 3) {
                            break;
                        }
                        if (i2 != i) {
                            f2 = 0.0f;
                        }
                        fArr[i2] = f2;
                        i2++;
                    }
                    this.J = 1.0f;
                    this.F = -1.0f;
                    invalidate();
                } else {
                    System.arraycopy(fArr, 0, this.E, 0, 3);
                    this.H = this.F;
                    this.I = this.G;
                    this.J = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.K = ofFloat;
                    ofFloat.setDuration(500L);
                    this.K.setInterpolator(null);
                    this.K.addUpdateListener(new qf6(this, (byte) 5));
                    this.K.start();
                }
            }
            jd7 jd7Var = this.a;
            if (jd7Var != null) {
                float centerX = this.n[i].centerX();
                u0a u0aVar = (u0a) jd7Var;
                f0 f0Var = (f0) u0aVar.b;
                ((kd7) u0aVar.c).getLocationInWindow(new int[2]);
                f0Var.e.D0(r0[0] + centerX, i);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x048e A[LOOP:5: B:102:0x048c->B:103:0x048e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0447 A[LOOP:4: B:97:0x0444->B:99:0x0447, LOOP_END] */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r27v5 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        f73 f73Var;
        Paint paint;
        RectF rectF;
        RectF[] rectFArr;
        String[] strArr;
        float[] fArr;
        TextPaint textPaint;
        int i;
        int i2;
        int i3;
        float f;
        ?? r27;
        float f2;
        int f3;
        int f4;
        int f5;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean[] zArr;
        int i8;
        float[] fArr2;
        int i9;
        float f6;
        float f7;
        float f8;
        RectF rectF2;
        int i10;
        float f9;
        float f10;
        float f11;
        Paint paint2;
        float f12;
        float f13;
        float interpolation;
        float f14;
        Canvas canvas2 = canvas;
        boolean z = false;
        int v0 = vxb.v0(null, vxb.X5, false);
        int v02 = vxb.v0(null, vxb.xi, false);
        int v03 = vxb.v0(null, vxb.t6, false);
        boolean z2 = bm.B(v0) < 0.5f;
        int i11 = 0;
        while (true) {
            f73Var = M;
            paint = this.b;
            rectF = this.h;
            rectFArr = this.n;
            if (i11 >= 3) {
                break;
            }
            float f15 = i11 == this.x ? 1.0f : 0.0f;
            float f16 = this.J;
            if (f16 >= 1.0f) {
                i3 = 3;
            } else {
                i3 = 3;
                f15 = bm.U1(this.E[i11], f15, f73Var.getInterpolation(Math.min(1.0f, (f16 * 500.0f) / 420.0f)));
            }
            this.y[i11] = f15;
            if (i11 == this.x) {
                float f17 = this.J;
                if (f17 < 1.0f) {
                    f = f17 * 500.0f;
                    float f18 = f;
                    RectF rectF3 = rectFArr[i11];
                    float width = rectF3.width();
                    float height = rectF3.height();
                    float M2 = bm.M(12.0f);
                    float f19 = 1.0f;
                    if (z2) {
                        r27 = z;
                        f2 = f18;
                        f3 = hp2.f(f15, hp2.f(0.06f, v0, v03), hp2.f(0.08f, v0, v02));
                        f4 = hp2.f(f15, hp2.f(0.16f, v0, v03), hp2.f(0.22f, v0, v02));
                        f5 = hp2.f(f15, hp2.f(0.5f, v0, v03), hp2.f(0.62f, v0, v02));
                        i4 = v0;
                    } else {
                        int v04 = vxb.v0(null, vxb.G6, z);
                        r27 = z;
                        int f20 = hp2.f(f15, hp2.f(0.12f, v0, v04), hp2.f(0.14f, v0, v02));
                        f2 = f18;
                        int f21 = hp2.f(f15, hp2.f(0.2f, v0, v04), hp2.f(0.24f, v0, v02));
                        i4 = hp2.f(f15, hp2.f(0.32f, v0, v04), hp2.f(0.4f, v0, v02));
                        f5 = hp2.f(f15, hp2.f(0.62f, v0, v04), hp2.f(0.88f, v0, v02));
                        f4 = f21;
                        f3 = f20;
                    }
                    if (f15 <= 0.0f) {
                        float f22 = f15;
                        Paint paint3 = this.d;
                        paint3.setColor(v02);
                        i5 = v0;
                        paint3.setAlpha((int) (f22 * 255.0f));
                        rectF.set(rectF3);
                        i6 = v03;
                        rectF.inset(-bm.M(3.0f), -bm.M(3.0f));
                        canvas2.drawRoundRect(rectF, bm.M(3.0f) + M2, bm.M(3.0f) + M2, paint3);
                    } else {
                        i5 = v0;
                        i6 = v03;
                    }
                    if (i11 != 1) {
                        paint.setColor(f3);
                        canvas2.drawRoundRect(rectF3, M2, M2, paint);
                    } else if (i11 == 2) {
                        paint.setColor(f4);
                        canvas2.drawRoundRect(rectF3, M2, M2, paint);
                    } else {
                        paint.setColor(f3);
                        canvas2.drawRoundRect(rectF3, M2, M2, paint);
                        float[] fArr3 = this.r;
                        fArr3[i3] = M2;
                        fArr3[2] = M2;
                        fArr3[1] = M2;
                        fArr3[r27] = M2;
                        fArr3[7] = 0.0f;
                        fArr3[6] = 0.0f;
                        fArr3[5] = 0.0f;
                        fArr3[4] = 0.0f;
                        this.f.rewind();
                        float f23 = rectF3.left;
                        float f24 = rectF3.top;
                        rectF.set(f23, f24, rectF3.right, (height / 2.0f) + f24);
                        this.f.addRoundRect(rectF, fArr3, Path.Direction.CW);
                        paint.setColor(f4);
                        canvas2.drawPath(this.f, paint);
                    }
                    float max = Math.max(bm.O(2.2f), 0.026f * width);
                    Paint paint4 = this.c;
                    paint4.setStrokeWidth(max);
                    paint4.setColor(f5);
                    boolean[] zArr2 = O[i11];
                    float[] fArr4 = P[i11];
                    float strokeWidth = paint4.getStrokeWidth();
                    i7 = r27;
                    while (i7 < 2) {
                        Paint paint5 = paint4;
                        float f25 = f2 - (i7 * 85);
                        if (f2 >= 0.0f) {
                            f73 f73Var2 = f73.i;
                            zArr = zArr2;
                            i8 = f5;
                            fArr2 = fArr4;
                            i9 = v02;
                            f8 = f19 - f73Var2.getInterpolation(b(f25, 0L, 85L));
                            if (f25 < 150.0f) {
                                f6 = strokeWidth;
                                f7 = f19 - f73Var2.getInterpolation(b(f25, 45L, 105L));
                            } else {
                                f6 = strokeWidth;
                                f7 = f73.g.getInterpolation(b(f25, 150L, 130L));
                            }
                        } else {
                            zArr = zArr2;
                            i8 = f5;
                            fArr2 = fArr4;
                            i9 = v02;
                            f6 = strokeWidth;
                            f7 = f19;
                            f8 = f7;
                        }
                        float f26 = (fArr2[i7] * height) + rectF3.top;
                        float f27 = 0.052f * width;
                        float f28 = rectF3.left;
                        float f29 = (width * 0.15f) + f28;
                        float f30 = (0.29f * width) + f28;
                        float f31 = height * 0.08f;
                        float f32 = f8;
                        float f33 = rectF3.right - (width * 0.06f);
                        if (zArr[i7]) {
                            float f34 = (width * 0.24f) + f28;
                            f9 = f26;
                            float f35 = (((i7 == 1 && i11 == 2) ? 0.83f : 0.895f) * width) + f28;
                            float f36 = height * 0.15f;
                            float f37 = f9 - f36;
                            rectF2 = rectF3;
                            float f38 = f9 + f36;
                            i10 = i7;
                            float M3 = ((f35 - (0.032f * width)) - (f6 / 2.0f)) - bm.M(2.0f);
                            float f39 = (f38 - f27) - (0.01f * height);
                            float z3 = go4.z(f35, f34, f7, f34);
                            float f40 = z3 - f34;
                            if (f40 > bm.O(1.5f)) {
                                f14 = M3;
                                float min = Math.min(width * 0.045f, f40 / 2.0f);
                                paint.setColor(i4);
                                rectF.set(f34, f37, z3, f38);
                                canvas2.drawRoundRect(rectF, min, min, paint);
                                this.f.rewind();
                                this.f.moveTo(min + f34, f38);
                                this.f.lineTo(f34 - (Math.min(f19, f7 * 3.0f) * (0.03f * width)), f38);
                                this.f.quadTo(f34, f38 - (0.02f * height), f34, f38 - (0.09f * height));
                                this.f.close();
                                canvas2.drawPath(this.f, paint);
                            } else {
                                f14 = M3;
                            }
                            f10 = f39;
                            f33 = f14;
                        } else {
                            rectF2 = rectF3;
                            i10 = i7;
                            f9 = f26;
                            f10 = f9;
                        }
                        paint.setColor(zArr[i10] ? i4 : i8);
                        canvas2.drawCircle(f29, f10, f27, paint);
                        int i12 = r27;
                        for (int i13 = i3; i12 < i13; i13 = 3) {
                            float min2 = Math.min(N[i10][i12] * width, f33 - f30);
                            if (f2 >= 0.0f) {
                                if (f25 < 215.0f) {
                                    f13 = min2;
                                    interpolation = f32;
                                } else {
                                    f13 = min2;
                                    interpolation = f73.g.getInterpolation(b(f25, (i12 * 40) + 215, 120L));
                                }
                                min2 = f13 * interpolation;
                            }
                            if (min2 > f6 * 0.25f) {
                                float f41 = ((i12 - 1) * f31) + f9;
                                float f42 = f30 + min2;
                                canvas2 = canvas;
                                f11 = f25;
                                paint2 = paint;
                                f12 = f30;
                                canvas2.drawLine(f12, f41, f42, f41, paint5);
                            } else {
                                canvas2 = canvas;
                                f11 = f25;
                                paint2 = paint;
                                f12 = f30;
                            }
                            i12++;
                            f30 = f12;
                            f25 = f11;
                            paint = paint2;
                        }
                        i7 = i10 + 1;
                        paint4 = paint5;
                        f5 = i8;
                        strokeWidth = f6;
                        zArr2 = zArr;
                        v02 = i9;
                        fArr4 = fArr2;
                        rectF3 = rectF2;
                        i3 = 3;
                        f19 = 1.0f;
                    }
                    i11++;
                    v03 = i6;
                    z = r27;
                    v0 = i5;
                }
            }
            f = -1.0f;
            float f182 = f;
            RectF rectF32 = rectFArr[i11];
            float width2 = rectF32.width();
            float height2 = rectF32.height();
            float M22 = bm.M(12.0f);
            float f192 = 1.0f;
            if (z2) {
            }
            if (f15 <= 0.0f) {
            }
            if (i11 != 1) {
            }
            float max2 = Math.max(bm.O(2.2f), 0.026f * width2);
            Paint paint42 = this.c;
            paint42.setStrokeWidth(max2);
            paint42.setColor(f5);
            boolean[] zArr22 = O[i11];
            float[] fArr42 = P[i11];
            float strokeWidth2 = paint42.getStrokeWidth();
            i7 = r27;
            while (i7 < 2) {
            }
            i11++;
            v03 = i6;
            z = r27;
            v0 = i5;
        }
        boolean z4 = z;
        int i14 = v02;
        int i15 = z4 ? 1 : 0;
        while (true) {
            strArr = this.s;
            fArr = this.w;
            textPaint = this.e;
            if (i15 >= 3) {
                break;
            }
            fArr[i15] = textPaint.measureText(strArr[i15]);
            i15++;
        }
        float M4 = bm.M(28.0f);
        float M5 = rectFArr[z4 ? 1 : 0].bottom + bm.M(12.0f);
        float M6 = fArr[this.x] + bm.M(24.0f);
        float centerX = rectFArr[this.x].centerX() - (M6 / 2.0f);
        if (this.F >= 0.0f) {
            float f43 = this.J;
            if (f43 < 1.0f) {
                float interpolation2 = f73Var.getInterpolation(Math.min(1.0f, (f43 * 500.0f) / 420.0f));
                this.F = bm.U1(this.H, centerX, interpolation2);
                this.G = bm.U1(this.I, M6, interpolation2);
                float f44 = M4 / 2.0f;
                float ascent = (M5 + f44) - ((textPaint.ascent() + textPaint.descent()) / 2.0f);
                textPaint.setColor(vxb.v0(null, vxb.A6, z4));
                for (i = 0; i < 3; i++) {
                    canvas2.drawText(strArr[i], rectFArr[i].centerX() - (fArr[i] / 2.0f), ascent, textPaint);
                }
                float f45 = this.F;
                rectF.set(f45, M5, this.G + f45, M4 + M5);
                paint.setColor(i14);
                canvas2.drawRoundRect(rectF, f44, f44, paint);
                canvas2.save();
                this.f.rewind();
                this.f.addRoundRect(rectF, f44, f44, Path.Direction.CW);
                canvas2.clipPath(this.f);
                textPaint.setColor(vxb.v0(null, vxb.Bi, false));
                for (i2 = 0; i2 < 3; i2++) {
                    canvas2.drawText(strArr[i2], rectFArr[i2].centerX() - (fArr[i2] / 2.0f), ascent, textPaint);
                }
                canvas2.restore();
                if (this.J >= 1.0f) {
                    invalidate();
                    return;
                }
                return;
            }
        }
        this.F = centerX;
        this.G = M6;
        float f442 = M4 / 2.0f;
        float ascent2 = (M5 + f442) - ((textPaint.ascent() + textPaint.descent()) / 2.0f);
        textPaint.setColor(vxb.v0(null, vxb.A6, z4));
        while (i < 3) {
        }
        float f452 = this.F;
        rectF.set(f452, M5, this.G + f452, M4 + M5);
        paint.setColor(i14);
        canvas2.drawRoundRect(rectF, f442, f442, paint);
        canvas2.save();
        this.f.rewind();
        this.f.addRoundRect(rectF, f442, f442, Path.Direction.CW);
        canvas2.clipPath(this.f);
        textPaint.setColor(vxb.v0(null, vxb.Bi, false));
        while (i2 < 3) {
        }
        canvas2.restore();
        if (this.J >= 1.0f) {
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Button");
        accessibilityNodeInfo.setClickable(true);
        accessibilityNodeInfo.setText(fi6.M0(2131748189, null) + ", " + this.s[this.x]);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float width = ((getWidth() - (bm.M(14.0f) << 1)) - (bm.M(12.0f) << 1)) / 3.0f;
        float round = Math.round(0.66f * width);
        for (int i5 = 0; i5 < 3; i5++) {
            float u = ms9.u(width, bm.M(12.0f), i5, bm.M(14.0f));
            this.n[i5].set(u, bm.M(10.0f), u + width, bm.M(10.0f) + round);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        float M2 = ((r5 - (bm.M(14.0f) << 1)) - (bm.M(12.0f) << 1)) / 3.0f;
        setMeasuredDimension(View.MeasureSpec.getSize(i), (int) (Math.round(M2 * 0.66f) + bm.M(10.0f) + bm.M(12.0f) + bm.M(28.0f) + bm.M(14.0f)));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            int a = a(motionEvent.getX());
            this.L = a;
            return a >= 0;
        }
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.L = -1;
            }
            return this.L >= 0;
        }
        int a2 = a(motionEvent.getX());
        if (a2 >= 0 && a2 == this.L) {
            c(a2);
        }
        this.L = -1;
        return true;
    }

    @Override // android.view.View
    public final boolean performClick() {
        super.performClick();
        c((this.x + 1) % 3);
        return true;
    }

    public void setDelegate(jd7 jd7Var) {
        this.a = jd7Var;
    }
}
