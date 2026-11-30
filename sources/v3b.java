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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class v3b extends View {
    public LinearGradient E;
    public final Matrix F;
    public boolean G;
    public final Drawable H;
    public final hn I;
    public final hn J;
    public final gn2[] K;
    public final Paint L;
    public final mob M;
    public final mm N;
    public final mm O;
    public boolean P;
    public long Q;
    public final RectF R;
    public final RectF S;
    public final RectF T;
    public final RectF U;
    private final Path V;
    private final Path W;
    public final trb a;
    private final Path a0;
    public final Paint b;
    public final RectF b0;
    public final Paint c;
    private final Path c0;
    public final Paint d;
    public float d0;
    public final Paint e;
    public float e0;
    public final Paint f;
    public int[] f0;
    public final fm0 g0;
    public final s3b h;
    public float h0;
    public float i0;
    public long j0;
    public int k0;
    public boolean l0;
    public ValueAnimator m0;
    public final s3b n;
    public int r;
    public int s;
    public ValueAnimator w;
    public int x;
    public int y;

    public v3b(Context context, trb trbVar) {
        super(context);
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new Paint(1);
        this.h = new s3b(0, lq7.W4);
        this.n = new s3b(2, 30);
        this.r = -1135603;
        this.s = -404714;
        this.x = -1135603;
        this.y = -404714;
        this.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{this.r, this.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.F = new Matrix();
        this.G = true;
        hn hnVar = new hn(false, true, true);
        this.I = hnVar;
        hn hnVar2 = new hn(false, true, true);
        this.J = hnVar2;
        this.K = new gn2[1];
        Paint paint = new Paint(1);
        this.L = paint;
        this.M = new mob(xd6.M0(2131744686, null), 14.0f, hl.o1("fonts/rcondensedbold.ttf"));
        v43 v43Var = v43.h;
        this.N = new mm(this, 0L, 320L, v43Var);
        this.O = new mm(this, 0L, 320L, v43Var);
        this.Q = -1L;
        this.R = new RectF();
        this.S = new RectF();
        this.T = new RectF();
        this.U = new RectF();
        this.V = new Path();
        this.W = new Path();
        this.a0 = new Path();
        this.b0 = new RectF();
        this.c0 = new Path();
        this.d0 = 0.0f;
        this.g0 = new fm0(320L, this, v43Var);
        this.a = trbVar;
        Drawable e = b00.e(context, R.drawable.msg_premium_liststar);
        this.H = e;
        e.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        hnVar.u(-1);
        hnVar.x(hl.o1("fonts/num.otf"));
        hnVar.w(hl.M(21.0f));
        hnVar.setCallback(this);
        Point point = hl.q;
        hnVar.N = point.x;
        hnVar.b = 17;
        hnVar2.u(-570425345);
        hnVar2.w(hl.M(11.0f));
        hnVar2.setCallback(this);
        hnVar2.N = point.x;
        hnVar2.b = 17;
        paint.setColor(xrb.v0(xrb.h5, trbVar));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hl.M(1.0f));
    }

    public final void a(float f) {
        ValueAnimator valueAnimator = this.m0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d0, f);
        this.m0 = ofFloat;
        ofFloat.addUpdateListener(new opa(this, (byte) 8));
        int value = getValue();
        this.m0.addListener(new fh4(this, f, value));
        this.m0.setDuration(320L);
        this.m0.setInterpolator(v43.h);
        this.m0.start();
        if (c(f) != value) {
            e(c(f));
        }
        hn hnVar = this.I;
        hnVar.a();
        hnVar.t(h3b.Y0(false, xd6.E(c(f), ','), this.K), true, true);
    }

    public final float b(int i) {
        int i2 = 1;
        while (true) {
            int[] iArr = this.f0;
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
            return this.f0[0];
        }
        int[] iArr = this.f0;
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
        Matrix matrix = this.F;
        matrix.reset();
        RectF rectF2 = this.R;
        matrix.postTranslate(rectF2.left, 0.0f);
        matrix.postScale(rectF2.width() / 255.0f, 1.0f);
        this.E.setLocalMatrix(matrix);
        LinearGradient linearGradient = this.E;
        Paint paint3 = this.c;
        paint3.setShader(linearGradient);
        int f4 = fn2.f(this.d0, this.r, this.s);
        this.V.rewind();
        Path path = this.V;
        float M = hl.M(12.0f);
        float M2 = hl.M(12.0f);
        Path.Direction direction2 = Path.Direction.CW;
        path.addRoundRect(rectF2, M, M2, direction2);
        int p1 = xrb.p1(0.15f, this.r);
        Paint paint4 = this.b;
        paint4.setColor(p1);
        canvas2.drawPath(this.V, paint4);
        RectF rectF3 = this.S;
        rectF3.set(rectF2);
        float b = b(getValue());
        rectF3.right = hl.S1(rectF3.left + hl.M(24.0f), rectF3.right, b);
        this.W.rewind();
        this.W.addRoundRect(rectF3, hl.M(12.0f), hl.M(12.0f), direction2);
        s3b s3bVar = this.h;
        s3bVar.g(rectF2);
        float f5 = this.d0;
        s3bVar.h = (f5 * 15.0f) + 1.0f;
        s3bVar.j = (int) (s3bVar.b.size() * ((f5 * 0.85f) + 0.15f));
        s3bVar.d();
        canvas2.save();
        canvas2.clipPath(this.V);
        s3bVar.a(canvas2, f4);
        long j = this.Q;
        mm mmVar = this.O;
        mm mmVar2 = this.N;
        mob mobVar = this.M;
        Paint paint5 = this.L;
        if (j == -1 || b((int) j) >= 1.0f || b((int) this.Q) <= 0.0f) {
            paint = paint4;
            i = f4;
            direction = direction2;
            rectF = rectF3;
            paint2 = paint5;
            f = b;
        } else {
            float l = (Utilities.l(b((int) this.Q)) * (rectF2.width() - hl.M(24.0f))) + rectF2.left + hl.M(12.0f);
            float d = mmVar2.d(Math.abs((rectF3.right - ((float) hl.M(10.0f))) - l) < ((float) hl.M(14.0f)));
            paint = paint4;
            float V1 = hl.V1(mmVar.d(Math.abs((rectF3.right - ((float) hl.M(10.0f))) - l) < ((float) hl.M(12.0f))), hl.M(9.0f), hl.M(16.0f));
            float f6 = (mobVar.c + l) + ((float) (hl.M(16.0f) << 1)) > rectF2.right ? (l - V1) - mobVar.c : V1 + l;
            paint5.setStrokeWidth(hl.M(1.0f));
            paint5.setColor(xrb.p1(0.6f, f4));
            f = b;
            i = f4;
            rectF = rectF3;
            canvas.drawLine(l, hl.S1(rectF2.top, rectF2.centerY(), d), l, hl.S1(rectF2.bottom, rectF2.centerY(), d), paint5);
            direction = direction2;
            paint2 = paint5;
            this.M.c(f6, rectF2.centerY(), 0.6f, i, canvas);
            canvas2 = canvas;
        }
        canvas2.drawPath(this.W, paint3);
        canvas2.clipPath(this.W);
        s3bVar.a(canvas2, -1);
        long j2 = this.Q;
        if (j2 == -1 || b((int) j2) >= 1.0f || b((int) this.Q) <= 0.0f) {
            i2 = i;
        } else {
            float M3 = rectF2.left + hl.M(12.0f) + (Utilities.l(b((int) this.Q)) * (rectF2.width() - hl.M(24.0f)));
            float d2 = mmVar2.d(Math.abs((rectF.right - ((float) hl.M(10.0f))) - M3) < ((float) hl.M(14.0f)));
            float V12 = hl.V1(mmVar.d(Math.abs((rectF.right - ((float) hl.M(10.0f))) - M3) < ((float) hl.M(12.0f))), hl.M(9.0f), hl.M(16.0f));
            float f7 = (mobVar.c + M3) + ((float) (hl.M(16.0f) << 1)) > rectF2.right ? (M3 - V12) - mobVar.c : V12 + M3;
            paint2.setStrokeWidth(hl.M(1.0f));
            paint2.setColor(xrb.p1(0.4f, xrb.v0(xrb.h5, this.a)));
            i2 = i;
            canvas2.drawLine(M3, hl.S1(rectF2.top, rectF2.centerY(), d2), M3, hl.S1(rectF2.bottom, rectF2.centerY(), d2), paint2);
            this.M.c(f7, rectF2.centerY(), 0.75f, -1, canvas);
            canvas2 = canvas;
        }
        canvas2.restore();
        invalidate();
        if (this.P) {
            float height = rectF2.right - (rectF2.height() / 2.0f);
            float centerY = rectF2.centerY();
            int f8 = fn2.f(0.5f, paint.getColor(), this.s);
            Paint paint6 = this.d;
            paint6.setColor(f8);
            this.a0.rewind();
            f2 = 0.5f;
            Path.Direction direction3 = direction;
            f3 = 0.15f;
            this.a0.addRoundRect(height - hl.M(1.0f), centerY - hl.M(6.0f), height + hl.M(1.0f), centerY + hl.M(6.0f), hl.M(1.0f), hl.M(1.0f), direction3);
            this.a0.addRoundRect(height - hl.M(6.0f), centerY - hl.M(1.0f), height + hl.M(6.0f), centerY + hl.M(1.0f), hl.M(1.0f), hl.M(1.0f), direction3);
            canvas2.drawPath(this.a0, paint6);
        } else {
            f2 = 0.5f;
            f3 = 0.15f;
        }
        float M4 = (rectF.right - hl.M(16.0f)) - hl.M(4.0f);
        float centerY2 = rectF.centerY() - (hl.M(16.0f) / 2.0f);
        float M5 = rectF.right - hl.M(4.0f);
        float M6 = (hl.M(16.0f) / 2.0f) + rectF.centerY();
        RectF rectF4 = this.T;
        rectF4.set(M4, centerY2, M5, M6);
        canvas2.drawRoundRect(rectF4, hl.M(12.0f), hl.M(12.0f), this.e);
        float M7 = hl.M(9.0f) / rectF2.width();
        float S1 = hl.S1(hl.S1(rectF4.left, rectF4.right, f), hl.S1(rectF4.left + hl.M(9.0f), rectF4.right - hl.M(9.0f), f), Math.min(Utilities.l(f / M7), Utilities.l((1.0f - f) / M7)));
        hn hnVar = this.J;
        float c = hnVar.c() + hl.M(20.0f);
        hn hnVar2 = this.I;
        float max = Math.max(c, hnVar2.c() + hl.M(50.0f));
        float M8 = hl.M(44.0f);
        float i3 = Utilities.i(S1 - (max / 2.0f), (rectF2.right - max) - hl.M(4.0f), rectF2.left + hl.M(4.0f));
        float M9 = rectF2.top - hl.M(21.0f);
        RectF rectF5 = this.b0;
        rectF5.set(i3, (rectF2.top - hl.M(21.0f)) - M8, max + i3, M9);
        float height2 = rectF5.height();
        float f9 = height2 / 2.0f;
        float i4 = Utilities.i(S1, rectF5.right, rectF5.left);
        float i5 = Utilities.i(i4 - hl.M(9.0f), rectF5.right, rectF5.left);
        float i6 = Utilities.i(hl.M(9.0f) + i4, rectF5.right, rectF5.left);
        float f10 = f3;
        float i7 = Utilities.i(this.d0 - this.e0, 1.0f, -1.0f) * 60.0f;
        float M10 = rectF5.bottom + hl.M(8.0f);
        this.c0.rewind();
        float f11 = rectF5.left;
        float f12 = rectF5.top;
        RectF rectF6 = this.U;
        rectF6.set(f11, f12, f11 + height2, f12 + height2);
        this.c0.arcTo(rectF6, -180.0f, 90.0f);
        float f13 = rectF5.right;
        float f14 = rectF5.top;
        rectF6.set(f13 - height2, f14, f13, f14 + height2);
        this.c0.arcTo(rectF6, -90.0f, 90.0f);
        float f15 = rectF5.right;
        float f16 = rectF5.bottom;
        rectF6.set(f15 - height2, f16 - height2, f15, f16);
        this.c0.arcTo(rectF6, 0.0f, (float) Utilities.h(((Math.acos(Utilities.l((i6 - rectF6.centerX()) / f9)) * 0.8500000238418579d) / 3.141592653589793d) * 180.0d, 90.0d));
        float f17 = 0.7f * height2;
        if (i5 < rectF5.right - f17) {
            this.c0.lineTo(i6, rectF5.bottom);
            this.c0.lineTo(i4 + 2.0f, rectF5.bottom + hl.M(8.0f));
        }
        this.c0.lineTo(i4, rectF5.bottom + hl.M(8.0f) + 1.0f);
        if (i6 > rectF5.left + f17) {
            this.c0.lineTo(i4 - 2.0f, rectF5.bottom + hl.M(8.0f));
            this.c0.lineTo(i5, rectF5.bottom);
        }
        float f18 = rectF5.left;
        float f19 = rectF5.bottom;
        rectF6.set(f18, f19 - height2, f18 + height2, f19);
        float h = ((float) Utilities.h(((Math.acos(Utilities.l((i5 - rectF6.left) / f9)) * 0.8500000238418579d) / 3.141592653589793d) * 180.0d, 90.0d)) + 90.0f;
        this.c0.arcTo(rectF6, h, 180.0f - h);
        this.c0.lineTo(rectF5.left, rectF5.bottom);
        this.c0.close();
        RectF rectF7 = hl.P;
        rectF7.set(rectF5);
        rectF7.inset(-hl.M(12.0f), -hl.M(12.0f));
        s3b s3bVar2 = this.n;
        s3bVar2.g(rectF7);
        s3bVar2.h = (this.d0 * 15.0f) + 1.0f;
        s3bVar2.d();
        canvas2.save();
        s3bVar2.a(canvas2, i2);
        canvas2.restore();
        canvas2.save();
        canvas2.rotate(i7, i4, M10);
        if (Math.abs(this.d0 - this.e0) > 0.001f) {
            this.e0 = hl.S1(this.e0, this.d0, 0.1f);
            invalidate();
        }
        LinearGradient linearGradient2 = this.E;
        Paint paint7 = this.f;
        paint7.setShader(linearGradient2);
        canvas2.drawPath(this.c0, paint7);
        canvas2.save();
        canvas2.clipPath(this.c0);
        canvas2.rotate(-i7, i4, M10);
        s3bVar2.a(canvas2, -1);
        canvas2.restore();
        canvas2.save();
        fm0 fm0Var = this.g0;
        float f20 = 1.0f - (fm0Var.e * f10);
        canvas2.scale(f20, f20, rectF5.centerX(), rectF5.top - (rectF5.height() * f2));
        int centerX = (int) ((rectF5.centerX() - (hnVar2.c() / 2.0f)) + hl.M(-12.0f));
        int centerY3 = (int) (rectF5.centerY() - hl.M(10.0f));
        int centerX2 = (int) ((rectF5.centerX() - (hnVar2.c() / 2.0f)) + hl.M(8.0f));
        int centerY4 = (int) (rectF5.centerY() + hl.M(10.0f));
        Drawable drawable = this.H;
        drawable.setBounds(centerX, centerY3, centerX2, centerY4);
        if (this.G) {
            drawable.draw(canvas2);
        }
        hnVar2.o(rectF5.left + hl.M(24.0f), rectF5.top, rectF5.right, rectF5.bottom);
        hnVar2.draw(canvas2);
        canvas2.restore();
        hnVar.o(rectF5.left, rectF5.top + hl.M(10.0f), rectF5.right, rectF5.bottom + hl.M(10.0f));
        hnVar.C = (int) (fm0Var.e * 255.0f);
        hnVar.draw(canvas2);
        canvas2.restore();
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.h0 = motionEvent.getX();
            this.i0 = motionEvent.getY();
            this.k0 = motionEvent.getPointerId(0);
            this.j0 = System.currentTimeMillis();
            this.l0 = false;
            return true;
        }
        if (motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.k0) {
            float x = motionEvent.getX() - this.h0;
            float y = motionEvent.getY() - this.i0;
            if (!this.l0 && Math.abs(x) > Math.abs(y * 1.5f) && Math.abs(x) > hl.e) {
                getParent().requestDisallowInterceptTouchEvent(true);
                this.l0 = true;
                ValueAnimator valueAnimator = this.m0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
            }
            if (this.l0) {
                int value = getValue();
                this.d0 = Utilities.l((x / (getWidth() * 1.0f)) + this.d0);
                if (getValue() != value) {
                    e(getValue());
                    hn hnVar = this.I;
                    hnVar.a();
                    hnVar.t(h3b.Y0(false, xd6.E(getValue(), ','), this.K), true, true);
                }
                this.h0 = motionEvent.getX();
                return true;
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (!this.l0 && motionEvent.getPointerId(0) == this.k0 && vxe.a(this.h0, this.i0, motionEvent.getX(), motionEvent.getY()) < hl.e && System.currentTimeMillis() - this.j0 <= ViewConfiguration.getTapTimeout() * 1.5f) {
                float x2 = motionEvent.getX();
                motionEvent.getY();
                if (!d(x2)) {
                    float x3 = motionEvent.getX();
                    RectF rectF = this.R;
                    float l = Utilities.l((x3 - rectF.left) / rectF.width());
                    long j = this.Q;
                    if (j > 0 && Math.abs(b((int) j) - l) < 0.035f) {
                        l = Utilities.l(b((int) this.Q));
                    }
                    a(l);
                }
            }
            this.l0 = false;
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
            this.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{this.r, this.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
            invalidate();
            return;
        }
        int i3 = this.r;
        int i4 = this.s;
        this.x = i;
        this.y = i2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.w = ofFloat;
        ofFloat.addUpdateListener(new pb5(this, i3, i, i4, i2, (byte) 2));
        this.w.addListener(new u3b(this, i3, i, i4, i2));
        this.w.setInterpolator(v43.h);
        this.w.setDuration(420L);
        this.w.start();
    }

    public final void g(String str) {
        this.g0.a(!TextUtils.isEmpty(str), true);
        hn hnVar = this.J;
        hnVar.a();
        hnVar.t(str, true, true);
    }

    public float getProgress() {
        return this.d0;
    }

    public int getValue() {
        return c(this.d0);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), hl.M(220.0f));
        int measuredWidth = getMeasuredWidth();
        getMeasuredHeight();
        this.R.set(hl.M(14.0f), hl.M(135.0f), measuredWidth - r5, hl.M(24.0f) + r0);
        this.c.setColor(-1069811);
        this.e.setColor(-1);
    }

    public void setStarsTop(long j) {
        this.Q = j;
        invalidate();
    }

    public void setTopText(String str) {
        this.M.p(str);
    }

    public void setValue(int i) {
        float b = b(i);
        this.d0 = b;
        this.e0 = b;
        hn hnVar = this.I;
        hnVar.a();
        hnVar.t(h3b.Y0(false, xd6.E(getValue(), ','), this.K), true, true);
    }

    public void setValueAnimated(int i) {
        if (i == getValue()) {
            return;
        }
        a(b(i));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.I || super.verifyDrawable(drawable);
    }
}
