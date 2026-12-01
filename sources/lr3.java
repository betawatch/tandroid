// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class lr3 extends View {
    public float E;
    public boolean F;
    public final lm G;
    public boolean H;
    public float I;
    public final lm J;
    public final lm K;
    public final RectF L;
    public final RectF M;
    public final RectF N;
    public final RectF O;
    public boolean P;
    public kr3 Q;
    public Runnable R;
    public final Paint a;
    public final TextPaint b;
    public final TextPaint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final h51 h;
    public t69 n;
    public final StaticLayout r;
    public final float s;
    public final float w;
    public StaticLayout x;
    public float y;

    public lr3(Context context, String str) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.c = textPaint2;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        this.e = paint3;
        Paint paint4 = new Paint(1);
        this.f = paint4;
        this.h = new h51(this);
        this.F = false;
        this.G = new lm(0.0f, this, 0L, 350L, q53.h);
        this.H = true;
        this.I = 0.0f;
        this.J = new lm(this);
        this.K = new lm(this);
        this.L = new RectF();
        this.M = new RectF();
        this.N = new RectF();
        this.O = new RectF();
        paint.setColor(1509949440);
        textPaint.setColor(-1);
        textPaint2.setColor(-1);
        paint2.setColor(-869783512);
        paint3.setColor(-1);
        paint4.setColor(872415231);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        paint3.setStrokeWidth(gl.M(4.0f));
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        paint4.setStrokeWidth(gl.M(4.0f));
        textPaint.setTextSize(gl.M(14.0f));
        textPaint2.setTextSize(gl.O(14.66f));
        StaticLayout staticLayout = new StaticLayout(str, textPaint, gl.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.r = staticLayout;
        this.s = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
        this.w = staticLayout.getLineCount() > 0 ? staticLayout.getLineLeft(0) : 0.0f;
        this.F = true;
        invalidate();
    }

    public final void a() {
        kr3 kr3Var = this.Q;
        if (kr3Var != null) {
            gl.r(kr3Var);
            this.Q = null;
        }
        this.F = false;
        invalidate();
    }

    public final void b(int i, int i2, String str) {
        t69 t69Var = this.n;
        if (t69Var != null) {
            t69Var.setCallback(null);
            this.n.x(true);
        }
        t69 t69Var2 = new t69(i, gl.M(36.0f), gl.M(36.0f));
        this.n = t69Var2;
        t69Var2.setCallback(this);
        this.n.start();
        StaticLayout staticLayout = new StaticLayout(str, this.c, gl.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.x = staticLayout;
        this.y = staticLayout.getLineCount() > 0 ? this.x.getLineWidth(0) : 0.0f;
        this.E = this.x.getLineCount() > 0 ? this.x.getLineLeft(0) : 0.0f;
        this.H = false;
        invalidate();
        kr3 kr3Var = this.Q;
        if (kr3Var != null) {
            gl.r(kr3Var);
        }
        kr3 kr3Var2 = new kr3(this, (byte) 1);
        this.Q = kr3Var2;
        gl.e3(kr3Var2, i2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        RectF rectF;
        float f4;
        int saveCount = canvas.getSaveCount();
        float e = this.G.e(false, this.F ? 1.0f : 0.0f);
        float e2 = this.J.e(false, this.H ? 0.0f : 1.0f);
        float f5 = 1.0f - e2;
        Paint paint = this.a;
        paint.setAlpha((int) (90.0f * f5 * e));
        Canvas canvas2 = canvas;
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        float max = Math.max(this.s, gl.M(54.0f)) + gl.M(42.0f);
        int M = gl.M(111.0f);
        StaticLayout staticLayout = this.r;
        float height = staticLayout.getHeight() + M;
        float width = (getWidth() - max) / 2.0f;
        float height2 = (getHeight() - height) / 2.0f;
        float width2 = (getWidth() + max) / 2.0f;
        float height3 = (getHeight() + height) / 2.0f;
        RectF rectF2 = this.L;
        rectF2.set(width, height2, width2, height3);
        float M2 = gl.M(74.0f) + this.y;
        float M3 = gl.M(48.0f);
        float width3 = (getWidth() - M2) / 2.0f;
        float height4 = (getHeight() - M3) / 2.0f;
        float width4 = (getWidth() + M2) / 2.0f;
        float height5 = (getHeight() + M3) / 2.0f;
        RectF rectF3 = this.M;
        rectF3.set(width3, height4, width4, height5);
        RectF rectF4 = this.N;
        gl.W1(e2, rectF2, rectF3, rectF4);
        if (e >= 1.0f || !this.H) {
            f = 42.0f;
        } else {
            f = 42.0f;
            RectF rectF5 = this.O;
            rectF5.set(getWidth() / 2.0f, getHeight() / 2.0f, getWidth() / 2.0f, getHeight() / 2.0f);
            gl.W1(e, rectF5, rectF4, rectF4);
        }
        if (e < 1.0f && !this.H) {
            canvas2.scale(gl.S1(0.8f, 1.0f, e), gl.S1(0.8f, 1.0f, e), rectF4.centerX(), rectF4.centerY());
        }
        Paint paint2 = this.d;
        paint2.setAlpha((int) (204.0f * e));
        canvas2.drawRoundRect(rectF4, gl.M(10.0f), gl.M(10.0f), paint2);
        canvas2.save();
        canvas2.clipRect(rectF4);
        if (e2 < 1.0f) {
            float f6 = f5 * e;
            float e3 = this.K.e(false, this.I);
            float centerX = rectF2.centerX();
            float M4 = rectF2.top + gl.M(48.0f);
            float M5 = gl.M(25.0f);
            Paint paint3 = this.f;
            paint3.setAlpha((int) (51.0f * f6));
            canvas2.drawCircle(centerX, M4, M5, paint3);
            RectF rectF6 = gl.P;
            f4 = 255.0f;
            rectF6.set(centerX - M5, M4 - M5, centerX + M5, M5 + M4);
            int i = (int) (f6 * 255.0f);
            Paint paint4 = this.e;
            paint4.setAlpha(i);
            paint4.setStrokeWidth(gl.M(4.0f));
            f2 = e;
            f3 = 2.0f;
            rectF = rectF3;
            canvas.drawArc(rectF6, -90.0f, 360.0f * e3, false, paint4);
            float a = this.h.a(0.15f);
            canvas.save();
            canvas.scale(a, a, centerX, M4);
            paint4.setStrokeWidth(gl.M(3.4f));
            canvas.drawLine(centerX - gl.M(7.0f), M4 - gl.M(7.0f), gl.M(7.0f) + centerX, gl.M(7.0f) + M4, paint4);
            canvas2 = canvas;
            canvas2.drawLine(centerX - gl.M(7.0f), M4 + gl.M(7.0f), centerX + gl.M(7.0f), M4 - gl.M(7.0f), paint4);
            canvas2.restore();
            canvas2.save();
            canvas2.translate((rectF2.left + gl.M(21.0f)) - this.w, (rectF2.bottom - gl.M(18.0f)) - staticLayout.getHeight());
            this.b.setAlpha(i);
            staticLayout.draw(canvas2);
            canvas2.restore();
        } else {
            f2 = e;
            f3 = 2.0f;
            rectF = rectF3;
            f4 = 255.0f;
        }
        if (e2 > 0.0f) {
            float f7 = f2 * e2;
            t69 t69Var = this.n;
            if (t69Var != null) {
                t69Var.setAlpha((int) (f7 * f4));
                this.n.setBounds((int) (rectF.left + gl.M(9.0f)), (int) (rectF.top + gl.M(6.0f)), (int) (rectF.left + gl.M(45.0f)), (int) (rectF.top + gl.M(f)));
                this.n.draw(canvas2);
            }
            if (this.x != null) {
                canvas2.save();
                nm9.m(this.x.getHeight(), f3, rectF.centerY(), (rectF.left + gl.M(52.0f)) - this.E, canvas2);
                this.c.setAlpha((int) (f7 * f4));
                this.x.draw(canvas2);
                canvas2.restore();
            }
        }
        canvas2.restoreToCount(saveCount);
        if (f2 > 0.0f || this.F || this.P) {
            return;
        }
        this.P = true;
        post(new kr3(this, (byte) 0));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean contains = this.N.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        h51 h51Var = this.h;
        if (action == 0 && (this.H || contains)) {
            h51Var.c(contains);
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (h51Var.i) {
                if (contains) {
                    if (this.H) {
                        Runnable runnable = this.R;
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        a();
                    }
                }
                h51Var.c(false);
                return true;
            }
        } else if (motionEvent.getAction() == 3) {
            h51Var.c(false);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setOnCancelListener(Runnable runnable) {
        this.R = runnable;
    }

    public void setProgress(float f) {
        this.I = f;
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.n || super.verifyDrawable(drawable);
    }

    public lr3(Context context) {
        this(context, ue6.M0(2131746637, null));
    }
}
