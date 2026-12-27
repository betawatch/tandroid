// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class lib extends View {
    public LinearGradient H;
    public final Matrix I;
    public boolean J;
    public final Drawable K;
    public final hp L;
    public final hp M;
    public final gr2[] N;
    public final Paint O;
    public final vmd P;
    public final go Q;
    public final go R;
    public boolean S;
    public long T;
    public final RectF U;
    public final RectF V;
    public final RectF W;
    public final bqd a;
    public final RectF a0;
    public final Paint b;
    private final Path b0;
    public final Paint c;
    private final Path c0;
    public final Paint d;
    private final Path d0;
    public final Paint e;
    public final RectF e0;
    public final Paint f;
    private final Path f0;
    public float g0;
    public final iib h;
    public float h0;
    public int[] i0;
    public final bp0 j0;
    public float k0;
    public float l0;
    public long m0;
    public final iib n;
    public int n0;
    public boolean o0;
    public ValueAnimator p0;
    public int r;
    public int s;
    public ValueAnimator w;
    public int x;
    public int y;

    public lib(Context context, bqd bqdVar) {
        super(context);
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new Paint(1);
        this.h = new iib(0, q28.W4);
        this.n = new iib(2, 30);
        this.r = -1135603;
        this.s = -404714;
        this.x = -1135603;
        this.y = -404714;
        this.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{this.r, this.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.I = new Matrix();
        this.J = true;
        hp hpVar = new hp(false, true, true);
        this.L = hpVar;
        hp hpVar2 = new hp(false, true, true);
        this.M = hpVar2;
        this.N = new gr2[1];
        Paint paint = new Paint(1);
        this.O = paint;
        this.P = new vmd(oo6.M0(2131744490, null), 14.0f, an.r1("fonts/rcondensedbold.ttf"));
        c93 c93Var = c93.h;
        this.Q = new go(this, 0L, 320L, c93Var);
        this.R = new go(this, 0L, 320L, c93Var);
        this.T = -1L;
        this.U = new RectF();
        this.V = new RectF();
        this.W = new RectF();
        this.a0 = new RectF();
        this.b0 = new Path();
        this.c0 = new Path();
        this.d0 = new Path();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = 0.0f;
        this.j0 = new bp0(320L, this, c93Var);
        this.a = bqdVar;
        Drawable e = w50.e(context, R.drawable.msg_premium_liststar);
        this.K = e;
        e.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        hpVar.u(-1);
        hpVar.x(an.r1("fonts/num.otf"));
        hpVar.w(an.M(21.0f));
        hpVar.setCallback(this);
        Point point = an.q;
        hpVar.N = point.x;
        hpVar.b = 17;
        hpVar2.u(-570425345);
        hpVar2.w(an.M(11.0f));
        hpVar2.setCallback(this);
        hpVar2.N = point.x;
        hpVar2.b = 17;
        paint.setColor(fqd.u0(fqd.b5, bqdVar));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.M(1.0f));
    }

    public final void a(float f) {
        ValueAnimator valueAnimator = this.p0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.g0, f);
        this.p0 = ofFloat;
        ofFloat.addUpdateListener(new gfa(this, (byte) 22));
        int value = getValue();
        this.p0.addListener(new oo4(this, f, value));
        this.p0.setDuration(320L);
        this.p0.setInterpolator(c93.h);
        this.p0.start();
        if (c(f) != value) {
            e(c(f));
        }
        hp hpVar = this.L;
        hpVar.a();
        hpVar.t(xhb.h1(false, oo6.E(c(f), ','), this.N), true, true);
    }

    public final float b(int i) {
        int i2 = 1;
        while (true) {
            int[] iArr = this.i0;
            if (i2 >= iArr.length) {
                return 1.0f;
            }
            if (i <= iArr[i2]) {
                int i3 = i2 - 1;
                int i4 = iArr[i3];
                return (i3 + ((i - i4) / (r3 - i4))) / (iArr.length - 1);
            }
            i2++;
        }
    }

    public final int c(float f) {
        if (f <= 0.0f) {
            return this.i0[0];
        }
        int[] iArr = this.i0;
        if (f >= 1.0f) {
            return iArr[iArr.length - 1];
        }
        float length = f * (iArr.length - 1);
        int i = (int) length;
        float f2 = length - i;
        float f3 = iArr[i];
        int i2 = i + 1;
        if (i2 < iArr.length) {
            i = i2;
        }
        return Math.round((f2 * (iArr[i] - r1)) + f3);
    }

    public boolean d(float f) {
        return false;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        int i;
        Path.Direction direction;
        RectF rectF;
        Paint paint2;
        float f;
        int i2;
        float f2;
        float f3;
        Canvas canvas2 = canvas;
        super.dispatchDraw(canvas);
        Matrix matrix = this.I;
        matrix.reset();
        RectF rectF2 = this.U;
        matrix.postTranslate(rectF2.left, 0.0f);
        matrix.postScale(rectF2.width() / 255.0f, 1.0f);
        this.H.setLocalMatrix(matrix);
        LinearGradient linearGradient = this.H;
        Paint paint3 = this.c;
        paint3.setShader(linearGradient);
        int f4 = fr2.f(this.g0, this.r, this.s);
        this.b0.rewind();
        Path path = this.b0;
        float M = an.M(12.0f);
        float M2 = an.M(12.0f);
        Path.Direction direction2 = Path.Direction.CW;
        path.addRoundRect(rectF2, M, M2, direction2);
        int q1 = fqd.q1(0.15f, this.r);
        Paint paint4 = this.b;
        paint4.setColor(q1);
        canvas2.drawPath(this.b0, paint4);
        RectF rectF3 = this.V;
        rectF3.set(rectF2);
        float b = b(getValue());
        rectF3.right = an.V1(rectF3.left + an.M(24.0f), rectF3.right, b);
        this.c0.rewind();
        this.c0.addRoundRect(rectF3, an.M(12.0f), an.M(12.0f), direction2);
        iib iibVar = this.h;
        iibVar.g(rectF2);
        float f5 = this.g0;
        iibVar.h = (f5 * 15.0f) + 1.0f;
        iibVar.j = (int) (iibVar.b.size() * ((f5 * 0.85f) + 0.15f));
        iibVar.d();
        canvas2.save();
        canvas2.clipPath(this.b0);
        iibVar.a(canvas2, f4);
        long j = this.T;
        go goVar = this.R;
        go goVar2 = this.Q;
        vmd vmdVar = this.P;
        Paint paint5 = this.O;
        if (j == -1 || b((int) j) >= 1.0f || b((int) this.T) <= 0.0f) {
            paint = paint4;
            i = f4;
            direction = direction2;
            rectF = rectF3;
            paint2 = paint5;
            f = b;
        } else {
            float l = (Utilities.l(b((int) this.T)) * (rectF2.width() - an.M(24.0f))) + rectF2.left + an.M(12.0f);
            float e = goVar2.e(Math.abs((rectF3.right - ((float) an.M(10.0f))) - l) < ((float) an.M(14.0f)));
            paint = paint4;
            float Y1 = an.Y1(goVar.e(Math.abs((rectF3.right - ((float) an.M(10.0f))) - l) < ((float) an.M(12.0f))), an.M(9.0f), an.M(16.0f));
            float f6 = (vmdVar.c + l) + ((float) (an.M(16.0f) << 1)) > rectF2.right ? (l - Y1) - vmdVar.c : Y1 + l;
            paint5.setStrokeWidth(an.M(1.0f));
            paint5.setColor(fqd.q1(0.6f, f4));
            f = b;
            i = f4;
            rectF = rectF3;
            canvas.drawLine(l, an.V1(rectF2.top, rectF2.centerY(), e), l, an.V1(rectF2.bottom, rectF2.centerY(), e), paint5);
            direction = direction2;
            paint2 = paint5;
            this.P.c(f6, rectF2.centerY(), 0.6f, i, canvas);
            canvas2 = canvas;
        }
        canvas2.drawPath(this.c0, paint3);
        canvas2.clipPath(this.c0);
        iibVar.a(canvas2, -1);
        long j2 = this.T;
        if (j2 == -1 || b((int) j2) >= 1.0f || b((int) this.T) <= 0.0f) {
            i2 = i;
        } else {
            float M3 = rectF2.left + an.M(12.0f) + (Utilities.l(b((int) this.T)) * (rectF2.width() - an.M(24.0f)));
            float e2 = goVar2.e(Math.abs((rectF.right - ((float) an.M(10.0f))) - M3) < ((float) an.M(14.0f)));
            float Y12 = an.Y1(goVar.e(Math.abs((rectF.right - ((float) an.M(10.0f))) - M3) < ((float) an.M(12.0f))), an.M(9.0f), an.M(16.0f));
            float f7 = (vmdVar.c + M3) + ((float) (an.M(16.0f) << 1)) > rectF2.right ? (M3 - Y12) - vmdVar.c : Y12 + M3;
            paint2.setStrokeWidth(an.M(1.0f));
            paint2.setColor(fqd.q1(0.4f, fqd.u0(fqd.b5, this.a)));
            i2 = i;
            canvas2.drawLine(M3, an.V1(rectF2.top, rectF2.centerY(), e2), M3, an.V1(rectF2.bottom, rectF2.centerY(), e2), paint2);
            this.P.c(f7, rectF2.centerY(), 0.75f, -1, canvas);
            canvas2 = canvas;
        }
        canvas2.restore();
        invalidate();
        if (this.S) {
            float height = rectF2.right - (rectF2.height() / 2.0f);
            float centerY = rectF2.centerY();
            int f8 = fr2.f(0.5f, paint.getColor(), this.s);
            Paint paint6 = this.d;
            paint6.setColor(f8);
            this.d0.rewind();
            f2 = 0.5f;
            Path.Direction direction3 = direction;
            f3 = 0.15f;
            this.d0.addRoundRect(height - an.M(1.0f), centerY - an.M(6.0f), height + an.M(1.0f), centerY + an.M(6.0f), an.M(1.0f), an.M(1.0f), direction3);
            this.d0.addRoundRect(height - an.M(6.0f), centerY - an.M(1.0f), height + an.M(6.0f), centerY + an.M(1.0f), an.M(1.0f), an.M(1.0f), direction3);
            canvas2.drawPath(this.d0, paint6);
        } else {
            f2 = 0.5f;
            f3 = 0.15f;
        }
        float M4 = (rectF.right - an.M(16.0f)) - an.M(4.0f);
        float centerY2 = rectF.centerY() - (an.M(16.0f) / 2.0f);
        float M5 = rectF.right - an.M(4.0f);
        float M6 = (an.M(16.0f) / 2.0f) + rectF.centerY();
        RectF rectF4 = this.W;
        rectF4.set(M4, centerY2, M5, M6);
        canvas2.drawRoundRect(rectF4, an.M(12.0f), an.M(12.0f), this.e);
        float M7 = an.M(9.0f) / rectF2.width();
        float V1 = an.V1(an.V1(rectF4.left, rectF4.right, f), an.V1(rectF4.left + an.M(9.0f), rectF4.right - an.M(9.0f), f), Math.min(Utilities.l(f / M7), Utilities.l((1.0f - f) / M7)));
        hp hpVar = this.M;
        float c = hpVar.c() + an.M(20.0f);
        hp hpVar2 = this.L;
        float max = Math.max(c, hpVar2.c() + an.M(50.0f));
        float M8 = an.M(44.0f);
        float i3 = Utilities.i(V1 - (max / 2.0f), (rectF2.right - max) - an.M(4.0f), rectF2.left + an.M(4.0f));
        float M9 = rectF2.top - an.M(21.0f);
        RectF rectF5 = this.e0;
        rectF5.set(i3, (rectF2.top - an.M(21.0f)) - M8, max + i3, M9);
        float height2 = rectF5.height();
        float f9 = height2 / 2.0f;
        float i4 = Utilities.i(V1, rectF5.right, rectF5.left);
        float i5 = Utilities.i(i4 - an.M(9.0f), rectF5.right, rectF5.left);
        float i6 = Utilities.i(an.M(9.0f) + i4, rectF5.right, rectF5.left);
        float f10 = f3;
        float i7 = Utilities.i(this.g0 - this.h0, 1.0f, -1.0f) * 60.0f;
        float M10 = rectF5.bottom + an.M(8.0f);
        this.f0.rewind();
        float f11 = rectF5.left;
        float f12 = rectF5.top;
        RectF rectF6 = this.a0;
        rectF6.set(f11, f12, f11 + height2, f12 + height2);
        this.f0.arcTo(rectF6, -180.0f, 90.0f);
        float f13 = rectF5.right;
        float f14 = rectF5.top;
        rectF6.set(f13 - height2, f14, f13, f14 + height2);
        this.f0.arcTo(rectF6, -90.0f, 90.0f);
        float f15 = rectF5.right;
        float f16 = rectF5.bottom;
        rectF6.set(f15 - height2, f16 - height2, f15, f16);
        this.f0.arcTo(rectF6, 0.0f, (float) Utilities.h(((Math.acos(Utilities.l((i6 - rectF6.centerX()) / f9)) * 0.8500000238418579d) / 3.141592653589793d) * 180.0d, 90.0d));
        float f17 = 0.7f * height2;
        if (i5 < rectF5.right - f17) {
            this.f0.lineTo(i6, rectF5.bottom);
            this.f0.lineTo(i4 + 2.0f, rectF5.bottom + an.M(8.0f));
        }
        this.f0.lineTo(i4, rectF5.bottom + an.M(8.0f) + 1.0f);
        if (i6 > rectF5.left + f17) {
            this.f0.lineTo(i4 - 2.0f, rectF5.bottom + an.M(8.0f));
            this.f0.lineTo(i5, rectF5.bottom);
        }
        float f18 = rectF5.left;
        float f19 = rectF5.bottom;
        rectF6.set(f18, f19 - height2, f18 + height2, f19);
        float h = ((float) Utilities.h(((Math.acos(Utilities.l((i5 - rectF6.left) / f9)) * 0.8500000238418579d) / 3.141592653589793d) * 180.0d, 90.0d)) + 90.0f;
        this.f0.arcTo(rectF6, h, 180.0f - h);
        this.f0.lineTo(rectF5.left, rectF5.bottom);
        this.f0.close();
        RectF rectF7 = an.P;
        rectF7.set(rectF5);
        rectF7.inset(-an.M(12.0f), -an.M(12.0f));
        iib iibVar2 = this.n;
        iibVar2.g(rectF7);
        iibVar2.h = (this.g0 * 15.0f) + 1.0f;
        iibVar2.d();
        canvas2.save();
        iibVar2.a(canvas2, i2);
        canvas2.restore();
        canvas2.save();
        canvas2.rotate(i7, i4, M10);
        if (Math.abs(this.g0 - this.h0) > 0.001f) {
            this.h0 = an.V1(this.h0, this.g0, 0.1f);
            invalidate();
        }
        LinearGradient linearGradient2 = this.H;
        Paint paint7 = this.f;
        paint7.setShader(linearGradient2);
        canvas2.drawPath(this.f0, paint7);
        canvas2.save();
        canvas2.clipPath(this.f0);
        canvas2.rotate(-i7, i4, M10);
        iibVar2.a(canvas2, -1);
        canvas2.restore();
        canvas2.save();
        bp0 bp0Var = this.j0;
        float f20 = 1.0f - (bp0Var.e * f10);
        canvas2.scale(f20, f20, rectF5.centerX(), rectF5.top - (rectF5.height() * f2));
        int centerX = (int) ((rectF5.centerX() - (hpVar2.c() / 2.0f)) + an.M(-12.0f));
        int centerY3 = (int) (rectF5.centerY() - an.M(10.0f));
        int centerX2 = (int) ((rectF5.centerX() - (hpVar2.c() / 2.0f)) + an.M(8.0f));
        int centerY4 = (int) (rectF5.centerY() + an.M(10.0f));
        Drawable drawable = this.K;
        drawable.setBounds(centerX, centerY3, centerX2, centerY4);
        if (this.J) {
            drawable.draw(canvas2);
        }
        hpVar2.o(rectF5.left + an.M(24.0f), rectF5.top, rectF5.right, rectF5.bottom);
        hpVar2.draw(canvas2);
        canvas2.restore();
        hpVar.o(rectF5.left, rectF5.top + an.M(10.0f), rectF5.right, rectF5.bottom + an.M(10.0f));
        hpVar.C = (int) (bp0Var.e * 255.0f);
        hpVar.draw(canvas2);
        canvas2.restore();
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.k0 = motionEvent.getX();
            this.l0 = motionEvent.getY();
            this.n0 = motionEvent.getPointerId(0);
            this.m0 = System.currentTimeMillis();
            this.o0 = false;
            return true;
        }
        if (motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.n0) {
            float x = motionEvent.getX() - this.k0;
            float y = motionEvent.getY() - this.l0;
            if (!this.o0 && Math.abs(x) > Math.abs(y * 1.5f) && Math.abs(x) > an.e) {
                getParent().requestDisallowInterceptTouchEvent(true);
                this.o0 = true;
                ValueAnimator valueAnimator = this.p0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
            }
            if (this.o0) {
                int value = getValue();
                this.g0 = Utilities.l((x / (getWidth() * 1.0f)) + this.g0);
                if (getValue() != value) {
                    e(getValue());
                    hp hpVar = this.L;
                    hpVar.a();
                    hpVar.t(xhb.h1(false, oo6.E(getValue(), ','), this.N), true, true);
                }
                this.k0 = motionEvent.getX();
                return true;
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (!this.o0 && motionEvent.getPointerId(0) == this.n0 && izg.a(this.k0, this.l0, motionEvent.getX(), motionEvent.getY()) < an.e && System.currentTimeMillis() - this.m0 <= ViewConfiguration.getTapTimeout() * 1.5f) {
                float x2 = motionEvent.getX();
                motionEvent.getY();
                if (!d(x2)) {
                    float x3 = motionEvent.getX();
                    RectF rectF = this.U;
                    float l = Utilities.l((x3 - rectF.left) / rectF.width());
                    long j = this.T;
                    if (j > 0 && Math.abs(b((int) j) - l) < 0.035f) {
                        l = Utilities.l(b((int) this.T));
                    }
                    a(l);
                }
            }
            this.o0 = false;
            return true;
        }
        return true;
    }

    public abstract void e(int i);

    public final void f(int i, int i2, boolean z) {
        if (this.x == i && this.y == i2) {
            return;
        }
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.w = null;
        }
        if (!z) {
            this.x = i;
            this.r = i;
            this.y = i2;
            this.s = i2;
            this.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{this.r, this.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
            invalidate();
            return;
        }
        int i3 = this.r;
        int i4 = this.s;
        this.x = i;
        this.y = i2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.w = ofFloat;
        ofFloat.addUpdateListener(new rl5(this, i3, i, i4, i2, (byte) 2));
        this.w.addListener(new kib(this, i3, i, i4, i2));
        this.w.setInterpolator(c93.h);
        this.w.setDuration(420L);
        this.w.start();
    }

    public final void g(String str) {
        this.j0.a(!TextUtils.isEmpty(str), true);
        hp hpVar = this.M;
        hpVar.a();
        hpVar.t(str, true, true);
    }

    public float getProgress() {
        return this.g0;
    }

    public int getValue() {
        return c(this.g0);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(220.0f));
        int measuredWidth = getMeasuredWidth();
        getMeasuredHeight();
        this.U.set(an.M(14.0f), an.M(135.0f), measuredWidth - r5, an.M(24.0f) + r0);
        this.c.setColor(-1069811);
        this.e.setColor(-1);
    }

    public void setStarsTop(long j) {
        this.T = j;
        invalidate();
    }

    public void setTopText(String str) {
        this.P.p(str);
    }

    public void setValue(int i) {
        float b = b(i);
        this.g0 = b;
        this.h0 = b;
        hp hpVar = this.L;
        hpVar.a();
        hpVar.t(xhb.h1(false, oo6.E(getValue(), ','), this.N), true, true);
    }

    public void setValueAnimated(int i) {
        if (i == getValue()) {
            return;
        }
        a(b(i));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.L || super.verifyDrawable(drawable);
    }
}
