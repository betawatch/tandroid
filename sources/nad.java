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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nad extends View {
    public ValueAnimator H;
    public final o6d I;
    public ValueAnimator J;
    public float K;
    public float L;
    public float M;
    public vj9 a;
    public vj9 b;
    public vj9 c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    private final Path h;
    public final int n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public mad y;

    public nad(Context context, o6d o6dVar) {
        super(context);
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        this.e = paint2;
        Paint paint3 = new Paint(1);
        this.f = paint3;
        this.h = new Path();
        int M = cn.M(26.0f);
        this.n = M;
        this.r = M;
        this.s = 0;
        this.w = false;
        this.x = 0;
        this.K = 1.0f;
        this.I = o6dVar;
        o6dVar.a(this);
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
        ofFloat.addUpdateListener(new kad(this, (byte) 0));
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
            vj9 vj9Var = this.c;
            ValueAnimator valueAnimator2 = this.H;
            if (vj9Var != null) {
                if (valueAnimator2 != null) {
                    valueAnimator2.removeAllUpdateListeners();
                    this.H.cancel();
                }
                ValueAnimator ofInt = z ? ValueAnimator.ofInt(20, 100) : ValueAnimator.ofInt(100, 20);
                this.H = ofInt;
                ofInt.addUpdateListener(new kad(this, (byte) 1));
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
                    ofInt2.addUpdateListener(new kad(this, (byte) 2));
                    this.H.addListener(new lad(this, (byte) 0));
                    this.H.setDuration(200L);
                    this.H.start();
                    this.b.J(0, false, false);
                    this.b.start();
                } else {
                    this.s = i2;
                    ofInt2.addUpdateListener(new kad(this, (byte) 3));
                    this.H.setDuration(200L);
                    this.H.addListener(new lad(this, (byte) 1));
                    this.H.start();
                }
            }
        } else if (z) {
            this.s = i2;
            this.r = 0;
            this.x = 100;
            if (i == 3 || i == 1) {
                vj9 vj9Var2 = this.b;
                vj9Var2.J(vj9Var2.e[0] - 1, false, false);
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
        o6d o6dVar = this.I;
        int i = o6dVar.g;
        Paint paint = o6dVar.j;
        fr frVar = o6dVar.a;
        float f2 = o6dVar.g;
        float f3 = 1.12f * f2;
        float f4 = (f3 - o6dVar.f) / 2.0f;
        float f5 = (f3 - f2) / 2.0f;
        float f6 = -x;
        float f7 = f6 - f4;
        float f8 = -y;
        frVar.l(f7, f8 - f5, (i * 1.12f) / ((Bitmap) frVar.c).getHeight(), o6dVar.h);
        o6dVar.c.j(f6, f8, o6dVar.f - x, o6dVar.g - y);
        vj9 vj9Var = this.c;
        Paint paint2 = this.e;
        Paint paint3 = this.d;
        int i2 = this.n;
        if (vj9Var != null) {
            if (this.x > 20) {
                Paint paint4 = this.f;
                paint4.setAlpha((int) ((r4 * 35) / 100.0f));
                paint2.setAlpha((int) ((this.x * j38.d4) / 100.0f));
                canvas.drawCircle(width, height, i2, paint2);
                this.c.m(canvas, paint3, 0L);
                this.c.m(canvas, paint4, 0L);
                return;
            }
            float f9 = i2;
            if (!o6dVar.i) {
                paint = (Paint) frVar.a;
            }
            canvas.drawCircle(width, height, f9, paint);
            if (o6dVar.e) {
                canvas.drawCircle(width, height, f9, (Paint) o6dVar.c.a);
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
            this.b.setAlpha(j38.d4);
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
            if (!o6dVar.i) {
                paint = (Paint) frVar.a;
            }
            canvas.drawCircle(width, height, f10, paint);
            if (o6dVar.e) {
                canvas.drawCircle(width, height, this.r, (Paint) o6dVar.c.a);
            }
            this.a.draw(canvas);
        }
        if (z2 || (this.s > 0 && this.r == i2)) {
            this.h.reset();
            this.h.addCircle(width, height, this.s, Path.Direction.CW);
            canvas.clipPath(this.h);
            canvas.drawCircle(width, height, this.s, paint2);
            this.b.setAlpha(j38.d4);
            this.b.m(canvas, paint3, 0L);
            this.b.setAlpha(35);
            this.b.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        mad madVar;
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
            if (abs <= cn.M(48.0f) && abs2 <= cn.M(48.0f)) {
                int i = this.r;
                int i2 = this.n;
                boolean z2 = i == i2 && this.s == 0;
                if (this.s == i2 && i == 0) {
                    z = true;
                }
                if ((z2 || z) && (madVar = this.y) != null) {
                    madVar.c(this);
                }
            }
        } else if (action == 3) {
            setPressedBtn(false);
            return true;
        }
        return true;
    }

    public void setOnBtnClickedListener(mad madVar) {
        this.y = madVar;
    }
}
