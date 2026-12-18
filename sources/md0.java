// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.text.TextPaint;
import android.view.View;
import java.util.Arrays;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class md0 extends View implements a99 {
    public final GradientDrawable[] H;
    public final boolean[] I;
    public final float[] J;
    public float K;
    public float[] L;
    public long M;
    public float N;
    public int O;
    public float P;
    public int Q;
    public float R;
    public int S;
    public f99 T;
    public final TextPaint U;
    public float V;
    public int W;
    public final RectF a;
    public String a0;
    public byte b;
    public final Rect c;
    public final Rect d;
    public final RectF e;
    public final GradientDrawable f;
    public final GradientDrawable h;
    public final float[] n;
    public final Paint r;
    public final Paint s;
    public final Paint w;
    Path x;
    public final RectF y;

    public md0(Context context) {
        super(context);
        this.a = new RectF();
        this.b = (byte) 1;
        this.c = new Rect();
        this.d = new Rect();
        this.e = new RectF();
        this.n = new float[]{0.0f, 1.0f};
        this.x = new Path();
        this.y = new RectF();
        this.H = new GradientDrawable[2];
        this.I = new boolean[2];
        this.J = new float[2];
        this.K = 0.0f;
        this.L = null;
        this.O = -1;
        this.S = 1;
        this.W = -1;
        Paint paint = new Paint(1);
        this.s = paint;
        paint.setColor(1442840575);
        Paint paint2 = new Paint(1);
        this.w = paint2;
        paint2.setColor(-1);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{1107296256, 0});
        this.f = gradientDrawable;
        gradientDrawable.setShape(0);
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1107296256, 0});
        this.h = gradientDrawable2;
        gradientDrawable2.setShape(0);
        int i = 0;
        while (i < 2) {
            this.H[i] = new GradientDrawable(i == 0 ? GradientDrawable.Orientation.LEFT_RIGHT : GradientDrawable.Orientation.RIGHT_LEFT, new int[]{838860800, 0});
            this.H[i].setShape(0);
            i++;
        }
        Paint paint3 = new Paint(1);
        this.r = paint3;
        paint3.setColor(-16777216);
        paint3.setAlpha(66);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(i83.j);
        ofFloat.addUpdateListener(new f0(this, (byte) 12));
        ofFloat.addListener(new g0(this, (byte) 18));
        TextPaint textPaint = new TextPaint(1);
        this.U = textPaint;
        textPaint.setColor(-1);
        textPaint.setTypeface(Typeface.SANS_SERIF);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTextSize(cm.O(15.0f));
    }

    private String getCurrentTitle() {
        if (this.W != this.T.getCurrentItem()) {
            this.a0 = ((String) this.T.getAdapter().d(this.T.getCurrentItem())).toString();
            this.W = this.T.getCurrentItem();
        }
        return this.a0;
    }

    @Override // a99
    public final void a() {
        Arrays.fill(this.I, false);
        postInvalidateOnAnimation();
    }

    @Override // a99
    public final void b(boolean z) {
        this.I[!z ? 1 : 0] = true;
        postInvalidateOnAnimation();
    }

    @Override // a99
    public final void d() {
        invalidate();
    }

    public f99 getProfileGalleryView() {
        return this.T;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float[] fArr;
        float f;
        float[] fArr2;
        Paint paint;
        boolean z;
        float f2;
        float f3;
        int i;
        boolean z2;
        float[] fArr3;
        Paint paint2;
        Paint paint3;
        int i2;
        float f4;
        float f5;
        int i3 = 0;
        while (true) {
            fArr = this.J;
            f = 0.0f;
            if (i3 >= 2) {
                break;
            }
            float f6 = fArr[i3];
            if (f6 > 0.0f) {
                GradientDrawable[] gradientDrawableArr = this.H;
                gradientDrawableArr[i3].setAlpha((int) (f6 * 255.0f));
                gradientDrawableArr[i3].draw(canvas);
            }
            i3++;
        }
        this.f.draw(canvas);
        Rect rect = this.c;
        Paint paint4 = this.r;
        canvas.drawRect(rect, paint4);
        int realCount = this.T.getRealCount();
        this.Q = this.T.getRealPosition();
        float[] fArr4 = this.L;
        if (fArr4 == null || fArr4.length != realCount) {
            float[] fArr5 = new float[realCount];
            this.L = fArr5;
            Arrays.fill(fArr5, 0.0f);
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.M;
        if (j < 0 || j > 20) {
            j = 17;
        }
        this.M = elapsedRealtime;
        float f7 = 1.0f;
        if (realCount <= 1 || realCount > 20) {
            fArr2 = fArr;
            paint = paint4;
            z = true;
            f2 = 180.0f;
            f3 = 8.0f;
            i = 20;
            z2 = false;
        } else {
            byte b = this.b;
            if (b == 0) {
                this.K = 0.0f;
                this.b = (byte) 3;
                b = 3;
            } else if (b == 1) {
                this.K = 0.0f;
                this.b = (byte) 2;
                b = 2;
            }
            f2 = 180.0f;
            Paint paint5 = this.w;
            f3 = 8.0f;
            Paint paint6 = this.s;
            if (b == 2) {
                paint6.setAlpha((int) (this.K * 85.0f));
                paint5.setAlpha((int) (this.K * 255.0f));
            }
            z = true;
            int E = wz8.E((realCount - 1) << 1, getMeasuredWidth() - cm.M(10.0f), realCount);
            int M = cm.M(8.0f);
            int i4 = 0;
            z2 = false;
            while (i4 < realCount) {
                int M2 = (E * i4) + cm.M((i4 << 1) + 5);
                int i5 = this.O;
                float f8 = f;
                RectF rectF = this.e;
                if (i4 != i5 || Math.abs(this.N - f7) <= 1.0E-4f) {
                    fArr3 = fArr;
                    paint2 = paint4;
                    paint3 = paint5;
                    float f9 = f7;
                    i2 = 85;
                    if (i4 == this.Q) {
                        if (this.T.I()) {
                            float currentItemProgress = this.T.getCurrentItemProgress();
                            this.P = currentItemProgress;
                            if ((currentItemProgress > f8 || !this.T.J()) && this.R <= f8) {
                                f5 = currentItemProgress;
                            } else {
                                float f10 = this.R;
                                int i6 = this.S;
                                f5 = currentItemProgress;
                                float f11 = ((i6 * j) / 500.0f) + f10;
                                this.R = f11;
                                if (f11 > f9) {
                                    this.R = f9;
                                    this.S = i6 * (-1);
                                } else if (f11 <= f8) {
                                    this.R = f8;
                                    this.S = i6 * (-1);
                                }
                            }
                            rectF.set(M2, M, M2 + E, cm.M(2.0f) + M);
                            paint6.setAlpha((int) (((this.R * 48.0f) + 85.0f) * this.K));
                            canvas.drawRoundRect(rectF, cm.M(1.0f), cm.M(1.0f), paint6);
                            f4 = f5;
                            z2 = true;
                            i2 = 80;
                        } else {
                            this.P = f9;
                        }
                    }
                    f4 = 1.0f;
                } else {
                    float f12 = this.N;
                    canvas.save();
                    float f13 = f7;
                    float f14 = M2;
                    fArr3 = fArr;
                    float f15 = M;
                    paint3 = paint5;
                    float f16 = M2 + E;
                    paint2 = paint4;
                    canvas.clipRect((E * f12) + f14, f15, f16, cm.M(2.0f) + M);
                    rectF.set(f14, f15, f16, cm.M(2.0f) + M);
                    paint6.setAlpha((int) (this.K * 85.0f));
                    canvas.drawRoundRect(rectF, cm.M(f13), cm.M(f13), paint6);
                    canvas.restore();
                    f4 = f12;
                    i2 = 80;
                    z2 = true;
                }
                float f17 = M2;
                rectF.set(f17, M, (E * f4) + f17, cm.M(2.0f) + M);
                if (i4 == this.Q) {
                    this.L[i4] = 0.75f;
                } else if (this.b == 3) {
                    paint6.setAlpha((int) (cm.X1(i83.j.getInterpolation(this.L[i4]), i2, v18.d4) * this.K));
                }
                canvas.drawRoundRect(rectF, cm.M(1.0f), cm.M(1.0f), i4 == this.Q ? paint3 : paint6);
                i4++;
                fArr = fArr3;
                paint5 = paint3;
                paint4 = paint2;
                f = 0.0f;
                f7 = 1.0f;
            }
            fArr2 = fArr;
            paint = paint4;
            byte b2 = this.b;
            if (b2 == 2) {
                float f18 = this.K;
                if (f18 < 1.0f) {
                    float f19 = (j / 180.0f) + f18;
                    this.K = f19;
                    if (f19 > 1.0f) {
                        this.K = 1.0f;
                    }
                    z2 = true;
                } else {
                    this.b = (byte) 3;
                }
            } else if (b2 == 3) {
                int i7 = 0;
                while (true) {
                    float[] fArr6 = this.L;
                    if (i7 >= fArr6.length) {
                        break;
                    }
                    if (i7 != this.Q) {
                        float f20 = fArr6[i7];
                        if (f20 > 0.0f) {
                            float f21 = f20 - (j / 500.0f);
                            fArr6[i7] = f21;
                            if (f21 <= 0.0f) {
                                fArr6[i7] = 0.0f;
                                if (i7 == this.O) {
                                    this.O = -1;
                                }
                            }
                            z2 = true;
                            i7++;
                        }
                    }
                    if (i7 == this.O) {
                        this.O = -1;
                    }
                    i7++;
                }
            }
            i = 20;
        }
        if (realCount > i || this.V != 0.0f) {
            String currentTitle = getCurrentTitle();
            TextPaint textPaint = this.U;
            float measureText = textPaint.measureText(currentTitle);
            float measuredWidth = getMeasuredWidth() - cm.M(f3);
            RectF rectF2 = this.a;
            rectF2.right = measuredWidth;
            rectF2.left = measuredWidth - (cm.O(16.0f) + measureText);
            float M3 = cm.M(f3);
            rectF2.top = M3;
            rectF2.bottom = M3 + cm.M(26.0f);
            float O = cm.O(12.0f);
            canvas.save();
            boolean z3 = realCount > 20 ? z : false;
            float f22 = this.V;
            if (z3) {
                if (f22 != 1.0f) {
                    f22 += j / 150.0f;
                    this.V = f22;
                }
            } else if (f22 != 0.0f) {
                f22 -= j / 150.0f;
                this.V = f22;
            }
            if (f22 >= 1.0f) {
                this.V = 1.0f;
            } else if (f22 <= 0.0f) {
                this.V = 0.0f;
            } else {
                invalidate();
            }
            float f23 = this.V;
            canvas.scale(f23, f23, rectF2.centerX(), rectF2.centerY());
            canvas.drawRoundRect(rectF2, O, O, paint);
            canvas.drawText(getCurrentTitle(), rectF2.centerX(), cm.O(18.5f) + rectF2.top, textPaint);
            canvas.restore();
        }
        for (int i8 = 0; i8 < 2; i8++) {
            if (this.I[i8]) {
                float f24 = fArr2[i8];
                if (f24 < 1.0f) {
                    float f25 = (j / f2) + f24;
                    fArr2[i8] = f25;
                    if (f25 > 1.0f) {
                        fArr2[i8] = 1.0f;
                    }
                    z2 = z;
                }
            } else {
                float f26 = fArr2[i8];
                if (f26 > 0.0f) {
                    float f27 = f26 - (j / f2);
                    fArr2[i8] = f27;
                    if (f27 < 0.0f) {
                        fArr2[i8] = 0.0f;
                    }
                    z2 = z;
                }
            }
        }
        if (z2) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.x.reset();
        float measuredHeight = getMeasuredHeight();
        float measuredWidth = getMeasuredWidth();
        RectF rectF = this.y;
        rectF.set(0.0f, 0.0f, measuredHeight, measuredWidth);
        this.x.addRoundRect(rectF, new float[]{cm.M(13.0f), cm.M(13.0f), cm.M(13.0f), cm.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        Rect rect = this.c;
        rect.set(0, 0, i, (int) (currentActionBarHeight * 0.5f));
        Rect rect2 = this.d;
        rect2.set(0, (int) (i2 - (cm.M(72.0f) * 0.5f)), i, i2);
        this.f.setBounds(0, rect.bottom, i, cm.M(16.0f) + currentActionBarHeight);
        this.h.setBounds(0, (i2 - cm.M(72.0f)) - cm.M(24.0f), i, rect2.top);
        GradientDrawable[] gradientDrawableArr = this.H;
        int i5 = i / 5;
        gradientDrawableArr[0].setBounds(0, 0, i5, i2);
        gradientDrawableArr[1].setBounds(i - i5, 0, i, i2);
    }

    public void setProfileGalleryView(f99 f99Var) {
        this.T = f99Var;
    }

    @Override // a99
    public void c() {
    }
}
