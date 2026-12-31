// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dwf extends View {
    public ValueAnimator H;
    public final ksf I;
    public ValueAnimator J;
    public float K;
    public float L;
    public float M;
    public a79 a;
    public a79 b;
    public a79 c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    private final Path h;
    public final int n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public cwf y;

    public dwf(Context context, ksf ksfVar) {
        super(context);
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        this.e = paint2;
        Paint paint3 = new Paint(1);
        this.f = paint3;
        this.h = new Path();
        int M = pm.M(26.0f);
        this.n = M;
        this.r = M;
        this.s = 0;
        this.w = false;
        this.x = 0;
        this.K = 1.0f;
        this.I = ksfVar;
        ksfVar.a(this);
        setLayerType(1, null);
        paint2.setColor(-1);
        paint.setColor(-16777216);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint3.setColor(-16777216);
        paint3.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP));
        paint3.setAlpha(35);
    }

    private void setPressedBtn(boolean z) {
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.K, z ? 0.8f : 1.0f);
        this.J = ofFloat;
        ofFloat.addUpdateListener(new awf(this, (byte) 0));
        this.J.setDuration(150L);
        this.J.start();
    }

    public final void a(int i, boolean z, boolean z2) {
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.H.removeAllUpdateListeners();
            this.H.cancel();
            z2 = false;
        }
        int i2 = this.n;
        if (z2) {
            a79 a79Var = this.c;
            ValueAnimator valueAnimator2 = this.H;
            if (a79Var != null) {
                if (valueAnimator2 != null) {
                    valueAnimator2.removeAllUpdateListeners();
                    this.H.cancel();
                }
                ValueAnimator ofInt = z ? ValueAnimator.ofInt(20, 100) : ValueAnimator.ofInt(100, 20);
                this.H = ofInt;
                ofInt.addUpdateListener(new awf(this, (byte) 1));
                this.H.setDuration(200L);
                this.H.start();
                if (i == 2) {
                    this.c.J(0, false, false);
                    this.c.start();
                }
            } else {
                if (valueAnimator2 != null) {
                    valueAnimator2.removeAllUpdateListeners();
                    this.H.cancel();
                }
                ValueAnimator ofInt2 = ValueAnimator.ofInt(0, i2);
                this.H = ofInt2;
                if (z) {
                    this.r = i2;
                    ofInt2.addUpdateListener(new awf(this, (byte) 2));
                    this.H.addListener(new bwf(this, (byte) 0));
                    this.H.setDuration(200L);
                    this.H.start();
                    this.b.J(0, false, false);
                    this.b.start();
                } else {
                    this.s = i2;
                    ofInt2.addUpdateListener(new awf(this, (byte) 3));
                    this.H.setDuration(200L);
                    this.H.addListener(new bwf(this, (byte) 1));
                    this.H.start();
                }
            }
        } else if (z) {
            this.s = i2;
            this.r = 0;
            this.x = 100;
            if (i == 3 || i == 1) {
                a79 a79Var2 = this.b;
                a79Var2.J(a79Var2.e[0] - 1, false, false);
            }
        } else {
            this.s = 0;
            this.r = i2;
            this.x = 20;
        }
        this.w = z;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        float f = this.K;
        canvas.scale(f, f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) ((View) getParent()).getParent()).getY() + getY();
        ksf ksfVar = this.I;
        int i = ksfVar.g;
        Paint paint = ksfVar.j;
        sq sqVar = ksfVar.a;
        float f2 = ksfVar.g;
        float f3 = 1.12f * f2;
        float f4 = (f3 - ksfVar.f) / 2.0f;
        float f5 = (f3 - f2) / 2.0f;
        float f6 = -x;
        float f7 = f6 - f4;
        float f8 = -y;
        sqVar.o(f7, f8 - f5, (i * 1.12f) / ((Bitmap) sqVar.c).getHeight(), ksfVar.h);
        ksfVar.c.m(f6, f8, ksfVar.f - x, ksfVar.g - y);
        a79 a79Var = this.c;
        Paint paint2 = this.e;
        Paint paint3 = this.d;
        int i2 = this.n;
        if (a79Var != null) {
            if (this.x > 20) {
                Paint paint4 = this.f;
                paint4.setAlpha((int) ((r4 * 35) / 100.0f));
                paint2.setAlpha((int) ((this.x * ws7.d4) / 100.0f));
                canvas.drawCircle(width, height, i2, paint2);
                this.c.m(canvas, paint3, 0L);
                this.c.m(canvas, paint4, 0L);
                return;
            }
            float f9 = i2;
            if (!ksfVar.i) {
                paint = (Paint) sqVar.a;
            }
            canvas.drawCircle(width, height, f9, paint);
            if (ksfVar.e) {
                canvas.drawCircle(width, height, f9, (Paint) ksfVar.c.a);
            }
            this.c.draw(canvas);
            return;
        }
        if (this.b == null || this.a == null) {
            return;
        }
        int i3 = this.r;
        boolean z = i3 == i2 && this.s == 0;
        int i4 = this.s;
        boolean z2 = i4 == i2 && i3 == 0;
        if (i4 == i2 && i3 > 0 && i3 != i2) {
            canvas.drawCircle(width, height, i4, paint2);
            canvas.drawCircle(width, height, this.r, paint3);
            this.b.setAlpha(ws7.d4);
            this.b.m(canvas, paint3, 0L);
            this.b.setAlpha(35);
            this.b.draw(canvas);
            this.h.reset();
            this.h.addCircle(width, height, this.r, Path.Direction.CW);
            canvas.clipPath(this.h);
            canvas.drawCircle(width, height, this.r, paint3);
        }
        if (z || this.r > 0) {
            float f10 = this.r;
            if (!ksfVar.i) {
                paint = (Paint) sqVar.a;
            }
            canvas.drawCircle(width, height, f10, paint);
            if (ksfVar.e) {
                canvas.drawCircle(width, height, this.r, (Paint) ksfVar.c.a);
            }
            this.a.draw(canvas);
        }
        if (z2 || (this.s > 0 && this.r == i2)) {
            this.h.reset();
            this.h.addCircle(width, height, this.s, Path.Direction.CW);
            canvas.clipPath(this.h);
            canvas.drawCircle(width, height, this.s, paint2);
            this.b.setAlpha(ws7.d4);
            this.b.m(canvas, paint3, 0L);
            this.b.setAlpha(35);
            this.b.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        cwf cwfVar;
        int action = motionEvent.getAction();
        if (action == 0) {
            setPressedBtn(true);
            this.L = motionEvent.getX();
            this.M = motionEvent.getY();
            return true;
        }
        boolean z = false;
        if (action == 1) {
            setPressedBtn(false);
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float f = this.L;
            float f2 = this.M;
            float abs = Math.abs(f - x);
            float abs2 = Math.abs(f2 - y);
            if (abs <= pm.M(48.0f) && abs2 <= pm.M(48.0f)) {
                int i = this.r;
                int i2 = this.n;
                boolean z2 = i == i2 && this.s == 0;
                if (this.s == i2 && i == 0) {
                    z = true;
                }
                if ((z2 || z) && (cwfVar = this.y) != null) {
                    cwfVar.b(this);
                }
            }
        } else if (action == 3) {
            setPressedBtn(false);
            return true;
        }
        return true;
    }

    public void setOnBtnClickedListener(cwf cwfVar) {
        this.y = cwfVar;
    }
}
