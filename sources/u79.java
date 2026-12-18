// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.view.View;
import java.util.Arrays;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class u79 extends View implements a99 {
    public final float[] H;
    public boolean I;
    public float J;
    public float K;
    public float[] L;
    public long M;
    public float N;
    public int O;
    public float P;
    public int Q;
    public float R;
    public int S;
    public final /* synthetic */ ProfileActivity T;
    public final int a;
    public final Rect b;
    public final Rect c;
    public final RectF d;
    public final GradientDrawable e;
    public final GradientDrawable f;
    public final ValueAnimator h;
    public final float[] n;
    public final Paint r;
    public final Paint s;
    public final Paint w;
    public final GradientDrawable[] x;
    public final boolean[] y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public u79(ProfileActivity profileActivity, Context context) {
        super(context);
        a aVar;
        int i;
        int i2;
        boolean z;
        this.T = profileActivity;
        aVar = ((e) profileActivity).actionBar;
        if (aVar.getOccupyStatusBar()) {
            z = ((e) profileActivity).inBubbleMode;
            if (!z) {
                i = cm.m;
                this.a = i;
                this.b = new Rect();
                this.c = new Rect();
                this.d = new RectF();
                this.n = new float[]{0.0f, 1.0f};
                this.x = new GradientDrawable[2];
                this.y = new boolean[2];
                this.H = new float[2];
                this.K = 0.0f;
                this.L = null;
                this.O = -1;
                this.S = 1;
                setVisibility(8);
                Paint paint = new Paint(1);
                this.s = paint;
                paint.setColor(1442840575);
                Paint paint2 = new Paint(1);
                this.w = paint2;
                paint2.setColor(-1);
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{1107296256, 0});
                this.e = gradientDrawable;
                gradientDrawable.setShape(0);
                GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1107296256, 0});
                this.f = gradientDrawable2;
                gradientDrawable2.setShape(0);
                i2 = 0;
                while (i2 < 2) {
                    this.x[i2] = new GradientDrawable(i2 == 0 ? GradientDrawable.Orientation.LEFT_RIGHT : GradientDrawable.Orientation.RIGHT_LEFT, new int[]{838860800, 0});
                    this.x[i2].setShape(0);
                    i2++;
                }
                Paint paint3 = new Paint(1);
                this.r = paint3;
                paint3.setColor(-16777216);
                paint3.setAlpha(66);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.h = ofFloat;
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(i83.j);
                ofFloat.addUpdateListener(new yk6(this, (byte) 29));
                ofFloat.addListener(new t79(this, (byte) 0));
            }
        }
        i = 0;
        this.a = i;
        this.b = new Rect();
        this.c = new Rect();
        this.d = new RectF();
        this.n = new float[]{0.0f, 1.0f};
        this.x = new GradientDrawable[2];
        this.y = new boolean[2];
        this.H = new float[2];
        this.K = 0.0f;
        this.L = null;
        this.O = -1;
        this.S = 1;
        setVisibility(8);
        Paint paint4 = new Paint(1);
        this.s = paint4;
        paint4.setColor(1442840575);
        Paint paint22 = new Paint(1);
        this.w = paint22;
        paint22.setColor(-1);
        GradientDrawable gradientDrawable3 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{1107296256, 0});
        this.e = gradientDrawable3;
        gradientDrawable3.setShape(0);
        GradientDrawable gradientDrawable22 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1107296256, 0});
        this.f = gradientDrawable22;
        gradientDrawable22.setShape(0);
        i2 = 0;
        while (i2 < 2) {
        }
        Paint paint32 = new Paint(1);
        this.r = paint32;
        paint32.setColor(-16777216);
        paint32.setAlpha(66);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat2;
        ofFloat2.setDuration(250L);
        ofFloat2.setInterpolator(i83.j);
        ofFloat2.addUpdateListener(new yk6(this, (byte) 29));
        ofFloat2.addListener(new t79(this, (byte) 0));
    }

    @Override // a99
    public final void a() {
        Arrays.fill(this.y, false);
        postInvalidateOnAnimation();
    }

    @Override // a99
    public final void b(boolean z) {
        this.y[!z ? 1 : 0] = true;
        postInvalidateOnAnimation();
    }

    @Override // a99
    public final void c() {
        RectF rectF = ProfileActivity.v7;
        this.T.w4(false);
    }

    @Override // a99
    public final void d() {
        invalidate();
    }

    public final void e(boolean z, float f) {
        int i = (int) (255.0f * f);
        this.e.setAlpha(i);
        this.f.setAlpha(i);
        this.r.setAlpha((int) (66.0f * f));
        this.s.setAlpha((int) (85.0f * f));
        this.w.setAlpha(i);
        this.K = f;
        if (!z) {
            this.J = f;
        }
        invalidate();
    }

    public final void f(boolean z, float f) {
        if (z != this.I) {
            this.I = z;
            ValueAnimator valueAnimator = this.h;
            valueAnimator.cancel();
            float f2 = this.J;
            float[] fArr = this.n;
            float V1 = cm.V1(f2, fArr);
            if (z) {
                valueAnimator.setDuration((long) (((1.0f - V1) * 250.0f) / f));
            } else {
                valueAnimator.setDuration((long) ((250.0f * V1) / f));
            }
            fArr[0] = V1;
            fArr[1] = z ? 1.0f : 0.0f;
            valueAnimator.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x020d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float[] fArr;
        float f;
        float[] fArr2;
        float f2;
        boolean z;
        boolean z2;
        Paint paint;
        float[] fArr3;
        int i;
        int i2;
        long j;
        float f3;
        int i3 = 0;
        while (true) {
            fArr = this.H;
            f = 0.0f;
            if (i3 >= 2) {
                break;
            }
            float f4 = fArr[i3];
            if (f4 > 0.0f) {
                GradientDrawable[] gradientDrawableArr = this.x;
                gradientDrawableArr[i3].setAlpha((int) (f4 * 255.0f));
                gradientDrawableArr[i3].draw(canvas);
            }
            i3++;
        }
        this.e.draw(canvas);
        this.f.draw(canvas);
        Rect rect = this.b;
        Paint paint2 = this.r;
        canvas.drawRect(rect, paint2);
        canvas.drawRect(this.c, paint2);
        ProfileActivity profileActivity = this.T;
        int realCount = profileActivity.r0.getRealCount();
        this.Q = profileActivity.r0.getRealPosition();
        float[] fArr4 = this.L;
        if (fArr4 == null || fArr4.length != realCount) {
            float[] fArr5 = new float[realCount];
            this.L = fArr5;
            Arrays.fill(fArr5, 0.0f);
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = elapsedRealtime - this.M;
        if (j2 < 0 || j2 > 20) {
            j2 = 17;
        }
        this.M = elapsedRealtime;
        float f5 = 1.0f;
        if (realCount <= 1 || realCount > 20) {
            fArr2 = fArr;
            f2 = 180.0f;
            z = false;
        } else {
            byte b = profileActivity.E0;
            if (b == 0) {
                this.K = 0.0f;
                profileActivity.E0 = (byte) 3;
                b = 3;
            } else if (b == 1) {
                this.K = 0.0f;
                profileActivity.E0 = (byte) 2;
                b = 2;
            }
            Paint paint3 = this.w;
            Paint paint4 = this.s;
            if (b == 2) {
                paint4.setAlpha((int) (this.K * 85.0f));
                paint3.setAlpha((int) (this.K * 255.0f));
            }
            f2 = 180.0f;
            int E = wz8.E((realCount - 1) << 1, getMeasuredWidth() - cm.M(10.0f), realCount);
            int M = cm.M(1.0f);
            z2 = ((e) profileActivity).inBubbleMode;
            int i4 = M + (!z2 ? cm.m : 0);
            int i5 = 0;
            z = false;
            while (i5 < realCount) {
                int M2 = (E * i5) + cm.M((i5 << 1) + 5);
                int i6 = this.O;
                float f6 = f;
                RectF rectF = this.d;
                if (i5 != i6 || Math.abs(this.N - f5) <= 1.0E-4f) {
                    paint = paint3;
                    fArr3 = fArr;
                    i = realCount;
                    float f7 = f5;
                    i2 = 85;
                    if (i5 != this.Q) {
                        j = j2;
                    } else if (profileActivity.r0.I()) {
                        f3 = profileActivity.r0.getCurrentItemProgress();
                        this.P = f3;
                        if ((f3 > f6 || !profileActivity.r0.J()) && this.R <= f6) {
                            j = j2;
                        } else {
                            float f8 = this.R;
                            int i7 = this.S;
                            j = j2;
                            float f9 = ((i7 * j) / 500.0f) + f8;
                            this.R = f9;
                            if (f9 > f7) {
                                this.R = f7;
                                this.S = i7 * (-1);
                            } else if (f9 <= f6) {
                                this.R = f6;
                                this.S = i7 * (-1);
                            }
                        }
                        rectF.set(M2, i4, M2 + E, cm.M(2.0f) + i4);
                        paint4.setAlpha((int) (((this.R * 48.0f) + 85.0f) * this.K));
                        canvas.drawRoundRect(rectF, cm.M(1.0f), cm.M(1.0f), paint4);
                    } else {
                        j = j2;
                        this.P = f7;
                    }
                    f3 = 1.0f;
                    float f10 = M2;
                    rectF.set(f10, i4, (E * f3) + f10, cm.M(2.0f) + i4);
                    if (i5 != this.Q) {
                        this.L[i5] = 0.75f;
                    } else if (profileActivity.E0 == 3) {
                        paint4.setAlpha((int) (cm.X1(i83.j.getInterpolation(this.L[i5]), i2, v18.d4) * this.K));
                    }
                    canvas.drawRoundRect(rectF, cm.M(1.0f), cm.M(1.0f), i5 != this.Q ? paint : paint4);
                    i5++;
                    paint3 = paint;
                    fArr = fArr3;
                    realCount = i;
                    j2 = j;
                    f = 0.0f;
                    f5 = 1.0f;
                } else {
                    float f11 = this.N;
                    canvas.save();
                    float f12 = f5;
                    float f13 = M2;
                    paint = paint3;
                    fArr3 = fArr;
                    float f14 = i4;
                    i = realCount;
                    float f15 = M2 + E;
                    canvas.clipRect((E * f11) + f13, f14, f15, cm.M(2.0f) + i4);
                    rectF.set(f13, f14, f15, cm.M(2.0f) + i4);
                    paint4.setAlpha((int) (this.K * 85.0f));
                    canvas.drawRoundRect(rectF, cm.M(f12), cm.M(f12), paint4);
                    canvas.restore();
                    j = j2;
                    f3 = f11;
                }
                i2 = 80;
                z = true;
                float f102 = M2;
                rectF.set(f102, i4, (E * f3) + f102, cm.M(2.0f) + i4);
                if (i5 != this.Q) {
                }
                canvas.drawRoundRect(rectF, cm.M(1.0f), cm.M(1.0f), i5 != this.Q ? paint : paint4);
                i5++;
                paint3 = paint;
                fArr = fArr3;
                realCount = i;
                j2 = j;
                f = 0.0f;
                f5 = 1.0f;
            }
            fArr2 = fArr;
            long j3 = j2;
            byte b2 = profileActivity.E0;
            if (b2 == 2) {
                float f16 = this.K;
                j2 = j3;
                if (f16 < 1.0f) {
                    float f17 = (j2 / 180.0f) + f16;
                    this.K = f17;
                    if (f17 > 1.0f) {
                        this.K = 1.0f;
                    }
                    z = true;
                } else {
                    profileActivity.E0 = (byte) 3;
                }
            } else {
                j2 = j3;
                if (b2 == 3) {
                    int i8 = 0;
                    while (true) {
                        float[] fArr6 = this.L;
                        if (i8 >= fArr6.length) {
                            break;
                        }
                        if (i8 != this.Q) {
                            float f18 = fArr6[i8];
                            if (f18 > 0.0f) {
                                float f19 = f18 - (j2 / 500.0f);
                                fArr6[i8] = f19;
                                if (f19 <= 0.0f) {
                                    fArr6[i8] = 0.0f;
                                    if (i8 == this.O) {
                                        this.O = -1;
                                    }
                                }
                                z = true;
                                i8++;
                            }
                        }
                        if (i8 == this.O) {
                            this.O = -1;
                        }
                        i8++;
                    }
                }
            }
        }
        for (int i9 = 0; i9 < 2; i9++) {
            if (this.y[i9]) {
                float f20 = fArr2[i9];
                if (f20 < 1.0f) {
                    float f21 = (j2 / f2) + f20;
                    fArr2[i9] = f21;
                    if (f21 > 1.0f) {
                        fArr2[i9] = 1.0f;
                    }
                    z = true;
                }
            } else {
                float f22 = fArr2[i9];
                if (f22 > 0.0f) {
                    float f23 = f22 - (j2 / f2);
                    fArr2[i9] = f23;
                    if (f23 < 0.0f) {
                        fArr2[i9] = 0.0f;
                    }
                    z = true;
                }
            }
        }
        if (z) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.a;
        Rect rect = this.b;
        rect.set(0, 0, i, (int) (currentActionBarHeight * 0.5f));
        Rect rect2 = this.c;
        rect2.set(0, (int) (i2 - (cm.M(72.0f) * 0.5f)), i, i2);
        this.e.setBounds(0, rect.bottom, i, cm.M(16.0f) + currentActionBarHeight);
        RectF rectF = ProfileActivity.v7;
        this.f.setBounds(0, ((i2 - this.T.l2()) - cm.M(72.0f)) - cm.M(24.0f), i, rect2.top);
        GradientDrawable[] gradientDrawableArr = this.x;
        int i5 = i / 5;
        gradientDrawableArr[0].setBounds(0, 0, i5, i2);
        gradientDrawableArr[1].setBounds(i - i5, 0, i, i2);
    }
}
