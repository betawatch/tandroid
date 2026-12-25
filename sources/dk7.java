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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dk7 extends View {
    public static final k93 O = new k93(0.25d, 0.1d, 0.25d, 1.0d);
    public static final float[][] P = {new float[]{0.17f, 0.56f, 0.37f}, new float[]{0.14f, 0.52f, 0.36f}};
    public static final boolean[][] Q = {new boolean[]{true, true}, new boolean[]{false, false}};
    public static final float[][] R = {new float[]{0.275f, 0.715f}, new float[]{0.3f, 0.7f}};
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public ValueAnimator M;
    public int N;
    public ck7 a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final TextPaint e;
    private final Path f;
    public final RectF h;
    public final RectF[] n;
    public final String[] r;
    public final float[] s;
    public int w;
    public final float[] x;
    public final float[] y;

    public dk7(Context context) {
        super(context);
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new TextPaint(1);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF[2];
        this.r = new String[2];
        this.s = new float[2];
        this.x = new float[2];
        this.y = new float[2];
        this.L = 1.0f;
        this.N = -1;
        for (int i = 0; i < 2; i++) {
            this.n[i] = new RectF();
        }
        this.e.setTextSize(cn.M(14.0f));
        this.e.setTypeface(cn.o());
        Paint paint = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.c.setStrokeCap(Paint.Cap.ROUND);
        this.d.setStyle(style);
        this.d.setStrokeWidth(cn.M(2.0f));
        this.r[0] = uo6.M0(2131748109, null);
        this.r[1] = uo6.M0(2131748107, null);
        boolean z = xwa.B0;
        this.w = z ? 1 : 0;
        this.x[z ? 1 : 0] = 1.0f;
        this.H = -1.0f;
        setFocusable(true);
    }

    public static float b(float f, long j, long j2) {
        return jz6.y(f - j, j2, 1.0f, 0.0f);
    }

    public final int a(float f) {
        for (int i = 0; i < 2; i++) {
            float M = cn.M(6.0f);
            RectF rectF = this.n[i];
            if (f >= rectF.left - M && f <= rectF.right + M) {
                return i;
            }
        }
        return -1;
    }

    public final void c(int i) {
        if (i != this.w) {
            try {
                performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (i >= 0 && i < 2 && i != this.w) {
                ValueAnimator valueAnimator = this.M;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.M = null;
                }
                this.w = i;
                float f = this.H;
                float[] fArr = this.x;
                if (f < 0.0f) {
                    int i2 = 0;
                    while (true) {
                        float f2 = 1.0f;
                        if (i2 >= 2) {
                            break;
                        }
                        if (i2 != i) {
                            f2 = 0.0f;
                        }
                        fArr[i2] = f2;
                        i2++;
                    }
                    this.L = 1.0f;
                    this.H = -1.0f;
                    invalidate();
                } else {
                    System.arraycopy(fArr, 0, this.y, 0, 2);
                    this.J = this.H;
                    this.K = this.I;
                    this.L = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.M = ofFloat;
                    ofFloat.setDuration(500L);
                    this.M.setInterpolator(null);
                    this.M.addUpdateListener(new qg6(this, (byte) 8));
                    this.M.start();
                }
            }
            ck7 ck7Var = this.a;
            if (ck7Var != null) {
                float centerX = this.n[i].centerX();
                l8a l8aVar = (l8a) ck7Var;
                f0 f0Var = (f0) l8aVar.b;
                ((dk7) l8aVar.c).getLocationInWindow(new int[2]);
                f0Var.e.K0(r1[0] + centerX, i);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x03ed A[LOOP:4: B:93:0x03ea->B:95:0x03ed, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0433 A[LOOP:5: B:98:0x0431->B:99:0x0433, LOOP_END] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24, types: [int] */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15, types: [int] */
    /* JADX WARN: Type inference failed for: r7v40 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        k93 k93Var;
        Paint paint;
        RectF rectF;
        RectF[] rectFArr;
        String[] strArr;
        float[] fArr;
        TextPaint textPaint;
        int i;
        int i2;
        float f;
        boolean z;
        float f2;
        int f3;
        int i3;
        int i4;
        int i5;
        int i6;
        ?? r3;
        boolean[] zArr;
        int i7;
        boolean z2;
        int i8;
        float f4;
        float f5;
        RectF rectF2;
        int i9;
        int i10;
        float f6;
        float f7;
        Paint paint2;
        float f8;
        float f9;
        float interpolation;
        float f10;
        Canvas canvas2 = canvas;
        boolean z3 = false;
        int v0 = d7c.v0(null, d7c.X5, false);
        int v02 = d7c.v0(null, d7c.xi, false);
        int v03 = d7c.v0(null, d7c.t6, false);
        boolean z4 = cn.B(v0) < 0.5f;
        int i11 = 0;
        while (true) {
            k93Var = O;
            paint = this.b;
            rectF = this.h;
            rectFArr = this.n;
            if (i11 >= 2) {
                break;
            }
            float f11 = i11 == this.w ? 1.0f : 0.0f;
            float f12 = this.L;
            if (f12 < 1.0f) {
                f11 = cn.V1(this.y[i11], f11, k93Var.getInterpolation(Math.min(1.0f, (f12 * 500.0f) / 420.0f)));
            }
            this.x[i11] = f11;
            if (i11 == this.w) {
                float f13 = this.L;
                if (f13 < 1.0f) {
                    f = f13 * 500.0f;
                    float f14 = f;
                    RectF rectF3 = rectFArr[i11];
                    float width = rectF3.width();
                    float height = rectF3.height();
                    float M = cn.M(12.0f);
                    float f15 = 1.0f;
                    if (z4) {
                        z = z3;
                        f2 = f14;
                        int f16 = mr2.f(f11, mr2.f(0.06f, v0, v03), mr2.f(0.08f, v0, v02));
                        int f17 = mr2.f(f11, mr2.f(0.16f, v0, v03), mr2.f(0.22f, v0, v02));
                        f3 = mr2.f(f11, mr2.f(0.5f, v0, v03), mr2.f(0.62f, v0, v02));
                        i3 = f16;
                        i4 = v0;
                        i5 = f17;
                    } else {
                        int v04 = d7c.v0(null, d7c.G6, z3);
                        z = z3;
                        i3 = mr2.f(f11, mr2.f(0.12f, v0, v04), mr2.f(0.14f, v0, v02));
                        f2 = f14;
                        i5 = mr2.f(f11, mr2.f(0.2f, v0, v04), mr2.f(0.24f, v0, v02));
                        i4 = mr2.f(f11, mr2.f(0.32f, v0, v04), mr2.f(0.4f, v0, v02));
                        f3 = mr2.f(f11, mr2.f(0.62f, v0, v04), mr2.f(0.88f, v0, v02));
                    }
                    if (f11 <= 0.0f) {
                        Paint paint3 = this.d;
                        paint3.setColor(v02);
                        paint3.setAlpha((int) (f11 * 255.0f));
                        rectF.set(rectF3);
                        i6 = i5;
                        rectF.inset(-cn.M(3.0f), -cn.M(3.0f));
                        canvas2.drawRoundRect(rectF, cn.M(3.0f) + M, cn.M(3.0f) + M, paint3);
                    } else {
                        i6 = i5;
                    }
                    paint.setColor(i11 != 1 ? i3 : i6);
                    canvas2.drawRoundRect(rectF3, M, M, paint);
                    float max = Math.max(cn.O(2.2f), 0.026f * width);
                    Paint paint4 = this.c;
                    paint4.setStrokeWidth(max);
                    paint4.setColor(f3);
                    boolean[] zArr2 = Q[i11];
                    float[] fArr2 = R[i11];
                    float strokeWidth = paint4.getStrokeWidth();
                    r3 = z;
                    while (r3 < 2) {
                        Paint paint5 = paint4;
                        float f18 = f2 - (((long) r3) * 85);
                        if (f2 >= 0.0f) {
                            k93 k93Var2 = k93.i;
                            zArr = zArr2;
                            i7 = f3;
                            z2 = z4;
                            i8 = i11;
                            float interpolation2 = f15 - k93Var2.getInterpolation(b(f18, 0L, 85L));
                            if (f18 < 150.0f) {
                                f5 = interpolation2;
                                f4 = f15 - k93Var2.getInterpolation(b(f18, 45L, 105L));
                            } else {
                                f5 = interpolation2;
                                f4 = k93.g.getInterpolation(b(f18, 150L, 130L));
                            }
                        } else {
                            zArr = zArr2;
                            i7 = f3;
                            z2 = z4;
                            i8 = i11;
                            f4 = f15;
                            f5 = f4;
                        }
                        float f19 = (fArr2[r3] * height) + rectF3.top;
                        float f20 = 0.052f * width;
                        float f21 = rectF3.left;
                        float f22 = (width * 0.15f) + f21;
                        float f23 = (0.29f * width) + f21;
                        float f24 = height * 0.08f;
                        float f25 = rectF3.right - (width * 0.06f);
                        if (zArr[r3]) {
                            float f26 = (width * 0.24f) + f21;
                            i10 = v0;
                            float f27 = ((r3 == 1 ? 0.83f : 0.895f) * width) + f21;
                            float f28 = height * 0.15f;
                            float f29 = f19 - f28;
                            rectF2 = rectF3;
                            float f30 = f19 + f28;
                            i9 = r3;
                            float M2 = ((f27 - (0.032f * width)) - (strokeWidth / 2.0f)) - cn.M(2.0f);
                            float f31 = (f30 - f20) - (0.01f * height);
                            float z5 = pl4.z(f27, f26, f4, f26);
                            float f32 = z5 - f26;
                            if (f32 > cn.O(1.5f)) {
                                f10 = M2;
                                float min = Math.min(width * 0.045f, f32 / 2.0f);
                                paint.setColor(i4);
                                rectF.set(f26, f29, z5, f30);
                                canvas2.drawRoundRect(rectF, min, min, paint);
                                this.f.rewind();
                                this.f.moveTo(min + f26, f30);
                                this.f.lineTo(f26 - (Math.min(f15, f4 * 3.0f) * (0.03f * width)), f30);
                                this.f.quadTo(f26, f30 - (0.02f * height), f26, f30 - (0.09f * height));
                                this.f.close();
                                canvas2.drawPath(this.f, paint);
                            } else {
                                f10 = M2;
                            }
                            f6 = f31;
                            f25 = f10;
                        } else {
                            rectF2 = rectF3;
                            i9 = r3;
                            i10 = v0;
                            f6 = f19;
                        }
                        paint.setColor(zArr[i9] ? i4 : i7);
                        canvas2.drawCircle(f22, f6, f20, paint);
                        for (?? r7 = z; r7 < 3; r7++) {
                            float min2 = Math.min(P[i9][r7] * width, f25 - f23);
                            if (f2 >= 0.0f) {
                                if (f18 < 215.0f) {
                                    f9 = min2;
                                    interpolation = f5;
                                } else {
                                    f9 = min2;
                                    interpolation = k93.g.getInterpolation(b(f18, (((long) r7) * 40) + 215, 120L));
                                }
                                min2 = f9 * interpolation;
                            }
                            if (min2 > 0.25f * strokeWidth) {
                                float f33 = ((r7 - 1) * f24) + f19;
                                float f34 = f23 + min2;
                                canvas2 = canvas;
                                f7 = f18;
                                paint2 = paint;
                                f8 = f23;
                                canvas2.drawLine(f8, f33, f34, f33, paint5);
                            } else {
                                canvas2 = canvas;
                                f7 = f18;
                                paint2 = paint;
                                f8 = f23;
                            }
                            f23 = f8;
                            f18 = f7;
                            paint = paint2;
                        }
                        paint4 = paint5;
                        f3 = i7;
                        zArr2 = zArr;
                        z4 = z2;
                        i11 = i8;
                        v0 = i10;
                        rectF3 = rectF2;
                        f15 = 1.0f;
                        r3 = i9 + 1;
                    }
                    i11++;
                    z3 = z;
                }
            }
            f = -1.0f;
            float f142 = f;
            RectF rectF32 = rectFArr[i11];
            float width2 = rectF32.width();
            float height2 = rectF32.height();
            float M3 = cn.M(12.0f);
            float f152 = 1.0f;
            if (z4) {
            }
            if (f11 <= 0.0f) {
            }
            paint.setColor(i11 != 1 ? i3 : i6);
            canvas2.drawRoundRect(rectF32, M3, M3, paint);
            float max2 = Math.max(cn.O(2.2f), 0.026f * width2);
            Paint paint42 = this.c;
            paint42.setStrokeWidth(max2);
            paint42.setColor(f3);
            boolean[] zArr22 = Q[i11];
            float[] fArr22 = R[i11];
            float strokeWidth2 = paint42.getStrokeWidth();
            r3 = z;
            while (r3 < 2) {
            }
            i11++;
            z3 = z;
        }
        boolean z6 = z3;
        int i12 = z6 ? 1 : 0;
        while (true) {
            strArr = this.r;
            fArr = this.s;
            textPaint = this.e;
            if (i12 >= 2) {
                break;
            }
            fArr[i12] = textPaint.measureText(strArr[i12]);
            i12++;
        }
        float M4 = cn.M(28.0f);
        float M5 = rectFArr[z6 ? 1 : 0].bottom + cn.M(12.0f);
        float M6 = fArr[this.w] + cn.M(24.0f);
        float centerX = rectFArr[this.w].centerX() - (M6 / 2.0f);
        if (this.H >= 0.0f) {
            float f35 = this.L;
            if (f35 < 1.0f) {
                float interpolation3 = k93Var.getInterpolation(Math.min(1.0f, (f35 * 500.0f) / 420.0f));
                this.H = cn.V1(this.J, centerX, interpolation3);
                this.I = cn.V1(this.K, M6, interpolation3);
                float f36 = M4 / 2.0f;
                float ascent = (M5 + f36) - ((textPaint.ascent() + textPaint.descent()) / 2.0f);
                textPaint.setColor(d7c.v0(null, d7c.A6, z6));
                for (i = 0; i < 2; i++) {
                    canvas2.drawText(strArr[i], rectFArr[i].centerX() - (fArr[i] / 2.0f), ascent, textPaint);
                }
                float f37 = this.H;
                rectF.set(f37, M5, this.I + f37, M4 + M5);
                paint.setColor(v02);
                canvas2.drawRoundRect(rectF, f36, f36, paint);
                canvas2.save();
                this.f.rewind();
                this.f.addRoundRect(rectF, f36, f36, Path.Direction.CW);
                canvas2.clipPath(this.f);
                textPaint.setColor(d7c.v0(null, d7c.Bi, false));
                for (i2 = 0; i2 < 2; i2++) {
                    canvas2.drawText(strArr[i2], rectFArr[i2].centerX() - (fArr[i2] / 2.0f), ascent, textPaint);
                }
                canvas2.restore();
                if (this.L >= 1.0f) {
                    invalidate();
                    return;
                }
                return;
            }
        }
        this.H = centerX;
        this.I = M6;
        float f362 = M4 / 2.0f;
        float ascent2 = (M5 + f362) - ((textPaint.ascent() + textPaint.descent()) / 2.0f);
        textPaint.setColor(d7c.v0(null, d7c.A6, z6));
        while (i < 2) {
        }
        float f372 = this.H;
        rectF.set(f372, M5, this.I + f372, M4 + M5);
        paint.setColor(v02);
        canvas2.drawRoundRect(rectF, f362, f362, paint);
        canvas2.save();
        this.f.rewind();
        this.f.addRoundRect(rectF, f362, f362, Path.Direction.CW);
        canvas2.clipPath(this.f);
        textPaint.setColor(d7c.v0(null, d7c.Bi, false));
        while (i2 < 2) {
        }
        canvas2.restore();
        if (this.L >= 1.0f) {
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Button");
        accessibilityNodeInfo.setClickable(true);
        accessibilityNodeInfo.setText(uo6.M0(2131748110, null) + ", " + this.r[this.w]);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float width = ((getWidth() - (cn.M(14.0f) << 1)) - cn.M(12.0f)) / 2.0f;
        float round = Math.round(0.5f * width);
        for (int i5 = 0; i5 < 2; i5++) {
            float f = bxb.f(width, cn.M(12.0f), i5, cn.M(14.0f));
            this.n[i5].set(f, cn.M(10.0f), f + width, cn.M(10.0f) + round);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        float M = ((r5 - (cn.M(14.0f) << 1)) - cn.M(12.0f)) / 2.0f;
        setMeasuredDimension(View.MeasureSpec.getSize(i), (int) (Math.round(M * 0.5f) + cn.M(10.0f) + cn.M(12.0f) + cn.M(28.0f) + cn.M(14.0f)));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            int a = a(motionEvent.getX());
            this.N = a;
            return a >= 0;
        }
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.N = -1;
            }
            return this.N >= 0;
        }
        int a2 = a(motionEvent.getX());
        if (a2 >= 0 && a2 == this.N) {
            c(a2);
        }
        this.N = -1;
        return true;
    }

    @Override // android.view.View
    public final boolean performClick() {
        super.performClick();
        c((this.w + 1) % 2);
        return true;
    }

    public void setDelegate(ck7 ck7Var) {
        this.a = ck7Var;
    }
}
