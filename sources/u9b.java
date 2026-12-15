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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class u9b extends View {
    public LinearGradient E;
    public final Matrix F;
    public boolean G;
    public final Drawable H;
    public final io I;
    public final io J;
    public final ip2[] K;
    public final Paint L;
    public final mub M;
    public final gn N;
    public final gn O;
    public boolean P;
    public long Q;
    public final RectF R;
    public final RectF S;
    public final RectF T;
    public final RectF U;
    private final Path V;
    private final Path W;
    public final rxb a;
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
    public final on0 g0;
    public final r9b h;
    public float h0;
    public float i0;
    public long j0;
    public int k0;
    public boolean l0;
    public ValueAnimator m0;
    public final r9b n;
    public int r;
    public int s;
    public ValueAnimator w;
    public int x;
    public int y;

    public u9b(Context context, rxb rxbVar) {
        super(context);
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new Paint(1);
        this.h = new r9b(0, ov7.W4);
        this.n = new r9b(2, 30);
        this.r = -1135603;
        this.s = -404714;
        this.x = -1135603;
        this.y = -404714;
        this.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{this.r, this.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.F = new Matrix();
        this.G = true;
        io ioVar = new io(false, true, true);
        this.I = ioVar;
        io ioVar2 = new io(false, true, true);
        this.J = ioVar2;
        this.K = new ip2[1];
        Paint paint = new Paint(1);
        this.L = paint;
        this.M = new mub(fi6.M0(2131744597, null), 14.0f, bm.q1("fonts/rcondensedbold.ttf"));
        f73 f73Var = f73.h;
        this.N = new gn(this, 0L, 320L, f73Var);
        this.O = new gn(this, 0L, 320L, f73Var);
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
        this.g0 = new on0(320L, this, f73Var);
        this.a = rxbVar;
        Drawable e = o40.e(context, R.drawable.msg_premium_liststar);
        this.H = e;
        e.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ioVar.u(-1);
        ioVar.x(bm.q1("fonts/num.otf"));
        ioVar.w(bm.M(21.0f));
        ioVar.setCallback(this);
        Point point = bm.q;
        ioVar.N = point.x;
        ioVar.b = 17;
        ioVar2.u(-570425345);
        ioVar2.w(bm.M(11.0f));
        ioVar2.setCallback(this);
        ioVar2.N = point.x;
        ioVar2.b = 17;
        paint.setColor(vxb.u0(vxb.b5, rxbVar));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(1.0f));
    }

    public final void a(float f) {
        ValueAnimator valueAnimator = this.m0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d0, f);
        this.m0 = ofFloat;
        ofFloat.addUpdateListener(new aaa(this, (byte) 19));
        int value = getValue();
        this.m0.addListener(new ak4(this, f, value));
        this.m0.setDuration(320L);
        this.m0.setInterpolator(f73.h);
        this.m0.start();
        if (c(f) != value) {
            e(c(f));
        }
        io ioVar = this.I;
        ioVar.a();
        ioVar.t(g9b.a1(false, fi6.E(c(f), ','), this.K), true, true);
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
        int f4 = hp2.f(this.d0, this.r, this.s);
        this.V.rewind();
        Path path = this.V;
        float M = bm.M(12.0f);
        float M2 = bm.M(12.0f);
        Path.Direction direction2 = Path.Direction.CW;
        path.addRoundRect(rectF2, M, M2, direction2);
        int p1 = vxb.p1(0.15f, this.r);
        Paint paint4 = this.b;
        paint4.setColor(p1);
        canvas2.drawPath(this.V, paint4);
        RectF rectF3 = this.S;
        rectF3.set(rectF2);
        float b = b(getValue());
        rectF3.right = bm.U1(rectF3.left + bm.M(24.0f), rectF3.right, b);
        this.W.rewind();
        this.W.addRoundRect(rectF3, bm.M(12.0f), bm.M(12.0f), direction2);
        r9b r9bVar = this.h;
        r9bVar.g(rectF2);
        float f5 = this.d0;
        r9bVar.h = (f5 * 15.0f) + 1.0f;
        r9bVar.j = (int) (r9bVar.b.size() * ((f5 * 0.85f) + 0.15f));
        r9bVar.d();
        canvas2.save();
        canvas2.clipPath(this.V);
        r9bVar.a(canvas2, f4);
        long j = this.Q;
        gn gnVar = this.O;
        gn gnVar2 = this.N;
        mub mubVar = this.M;
        Paint paint5 = this.L;
        if (j == -1 || b((int) j) >= 1.0f || b((int) this.Q) <= 0.0f) {
            paint = paint4;
            i = f4;
            direction = direction2;
            rectF = rectF3;
            paint2 = paint5;
            f = b;
        } else {
            float l = (Utilities.l(b((int) this.Q)) * (rectF2.width() - bm.M(24.0f))) + rectF2.left + bm.M(12.0f);
            float d = gnVar2.d(Math.abs((rectF3.right - ((float) bm.M(10.0f))) - l) < ((float) bm.M(14.0f)));
            paint = paint4;
            float X1 = bm.X1(gnVar.d(Math.abs((rectF3.right - ((float) bm.M(10.0f))) - l) < ((float) bm.M(12.0f))), bm.M(9.0f), bm.M(16.0f));
            float f6 = (mubVar.c + l) + ((float) (bm.M(16.0f) << 1)) > rectF2.right ? (l - X1) - mubVar.c : X1 + l;
            paint5.setStrokeWidth(bm.M(1.0f));
            paint5.setColor(vxb.p1(0.6f, f4));
            f = b;
            i = f4;
            rectF = rectF3;
            canvas.drawLine(l, bm.U1(rectF2.top, rectF2.centerY(), d), l, bm.U1(rectF2.bottom, rectF2.centerY(), d), paint5);
            direction = direction2;
            paint2 = paint5;
            this.M.c(f6, rectF2.centerY(), 0.6f, i, canvas);
            canvas2 = canvas;
        }
        canvas2.drawPath(this.W, paint3);
        canvas2.clipPath(this.W);
        r9bVar.a(canvas2, -1);
        long j2 = this.Q;
        if (j2 == -1 || b((int) j2) >= 1.0f || b((int) this.Q) <= 0.0f) {
            i2 = i;
        } else {
            float M3 = rectF2.left + bm.M(12.0f) + (Utilities.l(b((int) this.Q)) * (rectF2.width() - bm.M(24.0f)));
            float d2 = gnVar2.d(Math.abs((rectF.right - ((float) bm.M(10.0f))) - M3) < ((float) bm.M(14.0f)));
            float X12 = bm.X1(gnVar.d(Math.abs((rectF.right - ((float) bm.M(10.0f))) - M3) < ((float) bm.M(12.0f))), bm.M(9.0f), bm.M(16.0f));
            float f7 = (mubVar.c + M3) + ((float) (bm.M(16.0f) << 1)) > rectF2.right ? (M3 - X12) - mubVar.c : X12 + M3;
            paint2.setStrokeWidth(bm.M(1.0f));
            paint2.setColor(vxb.p1(0.4f, vxb.u0(vxb.b5, this.a)));
            i2 = i;
            canvas2.drawLine(M3, bm.U1(rectF2.top, rectF2.centerY(), d2), M3, bm.U1(rectF2.bottom, rectF2.centerY(), d2), paint2);
            this.M.c(f7, rectF2.centerY(), 0.75f, -1, canvas);
            canvas2 = canvas;
        }
        canvas2.restore();
        invalidate();
        if (this.P) {
            float height = rectF2.right - (rectF2.height() / 2.0f);
            float centerY = rectF2.centerY();
            int f8 = hp2.f(0.5f, paint.getColor(), this.s);
            Paint paint6 = this.d;
            paint6.setColor(f8);
            this.a0.rewind();
            f2 = 0.5f;
            Path.Direction direction3 = direction;
            f3 = 0.15f;
            this.a0.addRoundRect(height - bm.M(1.0f), centerY - bm.M(6.0f), height + bm.M(1.0f), centerY + bm.M(6.0f), bm.M(1.0f), bm.M(1.0f), direction3);
            this.a0.addRoundRect(height - bm.M(6.0f), centerY - bm.M(1.0f), height + bm.M(6.0f), centerY + bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), direction3);
            canvas2.drawPath(this.a0, paint6);
        } else {
            f2 = 0.5f;
            f3 = 0.15f;
        }
        float M4 = (rectF.right - bm.M(16.0f)) - bm.M(4.0f);
        float centerY2 = rectF.centerY() - (bm.M(16.0f) / 2.0f);
        float M5 = rectF.right - bm.M(4.0f);
        float M6 = (bm.M(16.0f) / 2.0f) + rectF.centerY();
        RectF rectF4 = this.T;
        rectF4.set(M4, centerY2, M5, M6);
        canvas2.drawRoundRect(rectF4, bm.M(12.0f), bm.M(12.0f), this.e);
        float M7 = bm.M(9.0f) / rectF2.width();
        float U1 = bm.U1(bm.U1(rectF4.left, rectF4.right, f), bm.U1(rectF4.left + bm.M(9.0f), rectF4.right - bm.M(9.0f), f), Math.min(Utilities.l(f / M7), Utilities.l((1.0f - f) / M7)));
        io ioVar = this.J;
        float c = ioVar.c() + bm.M(20.0f);
        io ioVar2 = this.I;
        float max = Math.max(c, ioVar2.c() + bm.M(50.0f));
        float M8 = bm.M(44.0f);
        float i3 = Utilities.i(U1 - (max / 2.0f), (rectF2.right - max) - bm.M(4.0f), rectF2.left + bm.M(4.0f));
        float M9 = rectF2.top - bm.M(21.0f);
        RectF rectF5 = this.b0;
        rectF5.set(i3, (rectF2.top - bm.M(21.0f)) - M8, max + i3, M9);
        float height2 = rectF5.height();
        float f9 = height2 / 2.0f;
        float i4 = Utilities.i(U1, rectF5.right, rectF5.left);
        float i5 = Utilities.i(i4 - bm.M(9.0f), rectF5.right, rectF5.left);
        float i6 = Utilities.i(bm.M(9.0f) + i4, rectF5.right, rectF5.left);
        float f10 = f3;
        float i7 = Utilities.i(this.d0 - this.e0, 1.0f, -1.0f) * 60.0f;
        float M10 = rectF5.bottom + bm.M(8.0f);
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
            this.c0.lineTo(i4 + 2.0f, rectF5.bottom + bm.M(8.0f));
        }
        this.c0.lineTo(i4, rectF5.bottom + bm.M(8.0f) + 1.0f);
        if (i6 > rectF5.left + f17) {
            this.c0.lineTo(i4 - 2.0f, rectF5.bottom + bm.M(8.0f));
            this.c0.lineTo(i5, rectF5.bottom);
        }
        float f18 = rectF5.left;
        float f19 = rectF5.bottom;
        rectF6.set(f18, f19 - height2, f18 + height2, f19);
        float h = ((float) Utilities.h(((Math.acos(Utilities.l((i5 - rectF6.left) / f9)) * 0.8500000238418579d) / 3.141592653589793d) * 180.0d, 90.0d)) + 90.0f;
        this.c0.arcTo(rectF6, h, 180.0f - h);
        this.c0.lineTo(rectF5.left, rectF5.bottom);
        this.c0.close();
        RectF rectF7 = bm.P;
        rectF7.set(rectF5);
        rectF7.inset(-bm.M(12.0f), -bm.M(12.0f));
        r9b r9bVar2 = this.n;
        r9bVar2.g(rectF7);
        r9bVar2.h = (this.d0 * 15.0f) + 1.0f;
        r9bVar2.d();
        canvas2.save();
        r9bVar2.a(canvas2, i2);
        canvas2.restore();
        canvas2.save();
        canvas2.rotate(i7, i4, M10);
        if (Math.abs(this.d0 - this.e0) > 0.001f) {
            this.e0 = bm.U1(this.e0, this.d0, 0.1f);
            invalidate();
        }
        LinearGradient linearGradient2 = this.E;
        Paint paint7 = this.f;
        paint7.setShader(linearGradient2);
        canvas2.drawPath(this.c0, paint7);
        canvas2.save();
        canvas2.clipPath(this.c0);
        canvas2.rotate(-i7, i4, M10);
        r9bVar2.a(canvas2, -1);
        canvas2.restore();
        canvas2.save();
        on0 on0Var = this.g0;
        float f20 = 1.0f - (on0Var.e * f10);
        canvas2.scale(f20, f20, rectF5.centerX(), rectF5.top - (rectF5.height() * f2));
        int centerX = (int) ((rectF5.centerX() - (ioVar2.c() / 2.0f)) + bm.M(-12.0f));
        int centerY3 = (int) (rectF5.centerY() - bm.M(10.0f));
        int centerX2 = (int) ((rectF5.centerX() - (ioVar2.c() / 2.0f)) + bm.M(8.0f));
        int centerY4 = (int) (rectF5.centerY() + bm.M(10.0f));
        Drawable drawable = this.H;
        drawable.setBounds(centerX, centerY3, centerX2, centerY4);
        if (this.G) {
            drawable.draw(canvas2);
        }
        ioVar2.o(rectF5.left + bm.M(24.0f), rectF5.top, rectF5.right, rectF5.bottom);
        ioVar2.draw(canvas2);
        canvas2.restore();
        ioVar.o(rectF5.left, rectF5.top + bm.M(10.0f), rectF5.right, rectF5.bottom + bm.M(10.0f));
        ioVar.C = (int) (on0Var.e * 255.0f);
        ioVar.draw(canvas2);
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
            if (!this.l0 && Math.abs(x) > Math.abs(y * 1.5f) && Math.abs(x) > bm.e) {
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
                    io ioVar = this.I;
                    ioVar.a();
                    ioVar.t(g9b.a1(false, fi6.E(getValue(), ','), this.K), true, true);
                }
                this.h0 = motionEvent.getX();
                return true;
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (!this.l0 && motionEvent.getPointerId(0) == this.k0 && b4f.a(this.h0, this.i0, motionEvent.getX(), motionEvent.getY()) < bm.e && System.currentTimeMillis() - this.j0 <= ViewConfiguration.getTapTimeout() * 1.5f) {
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
        ofFloat.addUpdateListener(new wf5(this, i3, i, i4, i2, (byte) 2));
        this.w.addListener(new t9b(this, i3, i, i4, i2));
        this.w.setInterpolator(f73.h);
        this.w.setDuration(420L);
        this.w.start();
    }

    public final void g(String str) {
        this.g0.a(!TextUtils.isEmpty(str), true);
        io ioVar = this.J;
        ioVar.a();
        ioVar.t(str, true, true);
    }

    public float getProgress() {
        return this.d0;
    }

    public int getValue() {
        return c(this.d0);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(220.0f));
        int measuredWidth = getMeasuredWidth();
        getMeasuredHeight();
        this.R.set(bm.M(14.0f), bm.M(135.0f), measuredWidth - r5, bm.M(24.0f) + r0);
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
        io ioVar = this.I;
        ioVar.a();
        ioVar.t(g9b.a1(false, fi6.E(getValue(), ','), this.K), true, true);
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
