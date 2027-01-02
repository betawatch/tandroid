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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class uq3 extends View {
    public float H;
    public boolean I;
    public final un J;
    public boolean K;
    public float L;
    public final un M;
    public final un N;
    public final RectF O;
    public final RectF P;
    public final RectF Q;
    public final RectF R;
    public boolean S;
    public tq3 T;
    public Runnable U;
    public final Paint a;
    public final TextPaint b;
    public final TextPaint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final u51 h;
    public n39 n;
    public final StaticLayout r;
    public final float s;
    public final float w;
    public StaticLayout x;
    public float y;

    public uq3(Context context, String str) {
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
        this.h = new u51(this);
        this.I = false;
        this.J = new un(0.0f, this, 0L, 350L, q33.h);
        this.K = true;
        this.L = 0.0f;
        this.M = new un(this);
        this.N = new un(this);
        this.O = new RectF();
        this.P = new RectF();
        this.Q = new RectF();
        this.R = new RectF();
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
        paint3.setStrokeWidth(pm.M(4.0f));
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        paint4.setStrokeWidth(pm.M(4.0f));
        textPaint.setTextSize(pm.M(14.0f));
        textPaint2.setTextSize(pm.O(14.66f));
        StaticLayout staticLayout = new StaticLayout(str, textPaint, pm.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.r = staticLayout;
        this.s = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
        this.w = staticLayout.getLineCount() > 0 ? staticLayout.getLineLeft(0) : 0.0f;
        this.I = true;
        invalidate();
    }

    public final void a() {
        tq3 tq3Var = this.T;
        if (tq3Var != null) {
            pm.r(tq3Var);
            this.T = null;
        }
        this.I = false;
        invalidate();
    }

    public final void b(int i, int i2, String str) {
        n39 n39Var = this.n;
        if (n39Var != null) {
            n39Var.setCallback(null);
            this.n.y(true);
        }
        n39 n39Var2 = new n39(i, pm.M(36.0f), pm.M(36.0f));
        this.n = n39Var2;
        n39Var2.setCallback(this);
        this.n.start();
        StaticLayout staticLayout = new StaticLayout(str, this.c, pm.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.x = staticLayout;
        this.y = staticLayout.getLineCount() > 0 ? this.x.getLineWidth(0) : 0.0f;
        this.H = this.x.getLineCount() > 0 ? this.x.getLineLeft(0) : 0.0f;
        this.K = false;
        invalidate();
        tq3 tq3Var = this.T;
        if (tq3Var != null) {
            pm.r(tq3Var);
        }
        tq3 tq3Var2 = new tq3(this, (byte) 1);
        this.T = tq3Var2;
        pm.i3(tq3Var2, i2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        RectF rectF;
        float f4;
        int saveCount = canvas.getSaveCount();
        float f5 = this.J.f(false, this.I ? 1.0f : 0.0f);
        float f6 = this.M.f(false, this.K ? 0.0f : 1.0f);
        float f7 = 1.0f - f6;
        Paint paint = this.a;
        paint.setAlpha((int) (90.0f * f7 * f5));
        Canvas canvas2 = canvas;
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        float max = Math.max(this.s, pm.M(54.0f)) + pm.M(42.0f);
        int M = pm.M(111.0f);
        StaticLayout staticLayout = this.r;
        float height = staticLayout.getHeight() + M;
        float width = (getWidth() - max) / 2.0f;
        float height2 = (getHeight() - height) / 2.0f;
        float width2 = (getWidth() + max) / 2.0f;
        float height3 = (getHeight() + height) / 2.0f;
        RectF rectF2 = this.O;
        rectF2.set(width, height2, width2, height3);
        float M2 = pm.M(74.0f) + this.y;
        float M3 = pm.M(48.0f);
        float width3 = (getWidth() - M2) / 2.0f;
        float height4 = (getHeight() - M3) / 2.0f;
        float width4 = (getWidth() + M2) / 2.0f;
        float height5 = (getHeight() + M3) / 2.0f;
        RectF rectF3 = this.P;
        rectF3.set(width3, height4, width4, height5);
        RectF rectF4 = this.Q;
        pm.Z1(f6, rectF2, rectF3, rectF4);
        if (f5 >= 1.0f || !this.K) {
            f = 42.0f;
        } else {
            f = 42.0f;
            RectF rectF5 = this.R;
            rectF5.set(getWidth() / 2.0f, getHeight() / 2.0f, getWidth() / 2.0f, getHeight() / 2.0f);
            pm.Z1(f5, rectF5, rectF4, rectF4);
        }
        if (f5 < 1.0f && !this.K) {
            canvas2.scale(pm.V1(0.8f, 1.0f, f5), pm.V1(0.8f, 1.0f, f5), rectF4.centerX(), rectF4.centerY());
        }
        Paint paint2 = this.d;
        paint2.setAlpha((int) (204.0f * f5));
        canvas2.drawRoundRect(rectF4, pm.M(10.0f), pm.M(10.0f), paint2);
        canvas2.save();
        canvas2.clipRect(rectF4);
        if (f6 < 1.0f) {
            float f8 = f7 * f5;
            float f9 = this.N.f(false, this.L);
            float centerX = rectF2.centerX();
            float M4 = rectF2.top + pm.M(48.0f);
            float M5 = pm.M(25.0f);
            Paint paint3 = this.f;
            paint3.setAlpha((int) (51.0f * f8));
            canvas2.drawCircle(centerX, M4, M5, paint3);
            RectF rectF6 = pm.P;
            f4 = 255.0f;
            rectF6.set(centerX - M5, M4 - M5, centerX + M5, M5 + M4);
            int i = (int) (f8 * 255.0f);
            Paint paint4 = this.e;
            paint4.setAlpha(i);
            paint4.setStrokeWidth(pm.M(4.0f));
            f2 = f5;
            f3 = 2.0f;
            rectF = rectF3;
            canvas.drawArc(rectF6, -90.0f, 360.0f * f9, false, paint4);
            float a = this.h.a(0.15f);
            canvas.save();
            canvas.scale(a, a, centerX, M4);
            paint4.setStrokeWidth(pm.M(3.4f));
            canvas.drawLine(centerX - pm.M(7.0f), M4 - pm.M(7.0f), pm.M(7.0f) + centerX, pm.M(7.0f) + M4, paint4);
            canvas2 = canvas;
            canvas2.drawLine(centerX - pm.M(7.0f), M4 + pm.M(7.0f), centerX + pm.M(7.0f), M4 - pm.M(7.0f), paint4);
            canvas2.restore();
            canvas2.save();
            canvas2.translate((rectF2.left + pm.M(21.0f)) - this.w, (rectF2.bottom - pm.M(18.0f)) - staticLayout.getHeight());
            this.b.setAlpha(i);
            staticLayout.draw(canvas2);
            canvas2.restore();
        } else {
            f2 = f5;
            f3 = 2.0f;
            rectF = rectF3;
            f4 = 255.0f;
        }
        if (f6 > 0.0f) {
            float f10 = f2 * f6;
            n39 n39Var = this.n;
            if (n39Var != null) {
                n39Var.setAlpha((int) (f10 * f4));
                this.n.setBounds((int) (rectF.left + pm.M(9.0f)), (int) (rectF.top + pm.M(6.0f)), (int) (rectF.left + pm.M(45.0f)), (int) (rectF.top + pm.M(f)));
                this.n.draw(canvas2);
            }
            if (this.x != null) {
                canvas2.save();
                dja.q(this.x.getHeight(), f3, rectF.centerY(), (rectF.left + pm.M(52.0f)) - this.H, canvas2);
                this.c.setAlpha((int) (f10 * f4));
                this.x.draw(canvas2);
                canvas2.restore();
            }
        }
        canvas2.restoreToCount(saveCount);
        if (f2 > 0.0f || this.I || this.S) {
            return;
        }
        this.S = true;
        post(new tq3(this, (byte) 0));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean contains = this.Q.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        u51 u51Var = this.h;
        if (action == 0 && (this.K || contains)) {
            u51Var.c(contains);
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (u51Var.i) {
                if (contains) {
                    if (this.K) {
                        Runnable runnable = this.U;
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        a();
                    }
                }
                u51Var.c(false);
                return true;
            }
        } else if (motionEvent.getAction() == 3) {
            u51Var.c(false);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setOnCancelListener(Runnable runnable) {
        this.U = runnable;
    }

    public void setProgress(float f) {
        this.L = f;
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.n || super.verifyDrawable(drawable);
    }

    public uq3(Context context) {
        this(context, md6.M0(2131746451, null));
    }
}
