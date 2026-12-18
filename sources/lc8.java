// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class lc8 extends View {
    public final hn H;
    public nq9 I;
    public float J;
    public float K;
    public qyb L;
    public Runnable M;
    public boolean N;
    public kc8 O;
    public final Paint a;
    public final Paint b;
    private Path c;
    public final hn4 d;
    public final RectF e;
    public boolean f;
    public boolean h;
    public float n;
    public float r;
    public long s;
    public boolean w;
    public final hn x;
    public final hn y;

    public lc8(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        this.c = new Path();
        this.e = new RectF();
        this.w = true;
        this.x = new hn(this);
        this.y = new hn(this);
        this.H = new hn(this);
        this.L = new qyb(1.0f, 0.016773745f, -1);
        this.N = true;
        this.d = new hn4(context, new jc8(this));
        paint2.setColor(-1);
        paint2.setShadowLayer(cm.M(4.0f), 0.0f, cm.M(2.0f), 1342177280);
        paint.setColor(1090519039);
        paint.setShadowLayer(cm.M(3.0f), 0.0f, cm.M(1.0f), 637534208);
    }

    public final void a(float f, float f2, float f3, Canvas canvas, boolean z) {
        if (z) {
            RectF rectF = cm.P;
            rectF.set((f - f3) - cm.M(6.0f), (f2 - f3) - cm.M(6.0f), f + f3 + cm.M(6.0f), f2 + f3 + cm.M(6.0f));
            canvas.saveLayerAlpha(rectF, (int) (this.r * 255.0f), 31);
        }
        canvas.drawCircle(f, f2, f3, this.b);
        if (z) {
            canvas.restore();
        }
    }

    public final void b(float f, float f2) {
        this.J = f;
        this.K = f2;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        long min = Math.min(16L, System.currentTimeMillis() - this.s);
        this.s = System.currentTimeMillis();
        kc8 kc8Var = this.O;
        float e = this.x.e(false, kc8Var != null ? kc8Var.get() : this.L.c);
        float e2 = this.y.e(false, this.J);
        float e3 = this.H.e(false, this.K);
        boolean z = this.h;
        float f = this.n;
        if (z) {
            if (f != 1.0f) {
                this.n = ny6.A(min, 200.0f, f, 1.0f);
                invalidate();
            }
        } else if (f != 0.0f) {
            this.n = fr1.v(min, 200.0f, f, 0.0f);
            invalidate();
        }
        boolean z2 = this.f;
        float f2 = this.r;
        if (z2) {
            if (f2 != 1.0f) {
                this.r = ny6.A(min, 200.0f, f2, 1.0f);
                invalidate();
            }
        } else if (f2 != 0.0f) {
            this.r = fr1.v(min, 200.0f, f2, 0.0f);
            invalidate();
        }
        RectF rectF = this.e;
        float height = rectF.height();
        int M = cm.M(16.0f);
        int M2 = cm.M(3.0f);
        int M3 = cm.M(3.0f);
        this.c.rewind();
        this.c.moveTo(0.0f, 0.0f);
        RectF rectF2 = cm.P;
        int i = -M3;
        int i2 = -M;
        rectF2.set(cm.X1(this.r, i, i2), 0.0f, cm.X1(this.r, M3, M), cm.X1(this.r, M3, M) << 1);
        this.c.arcTo(rectF2, -90.0f, 90.0f);
        this.c.lineTo(cm.X1(this.r, M3, M2), height);
        rectF2.set(cm.X1(this.r, i, -M2), height - (M2 << 1), cm.X1(this.r, M3, M2), height);
        this.c.arcTo(rectF2, 0.0f, 180.0f);
        float f3 = M;
        this.c.lineTo(cm.X1(this.r, i, i2), f3);
        rectF2.set(cm.X1(this.r, i, i2), 0.0f, cm.X1(this.r, M3, M), M << 1);
        this.c.arcTo(rectF2, -180.0f, 90.0f);
        this.c.close();
        if (this.n != 0.0f) {
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.saveLayerAlpha(rectF2, (int) ((1.0f - this.n) * 255.0f), 31);
        }
        canvas.save();
        float M4 = cm.M(32.0f);
        i83 i83Var = i83.f;
        canvas.translate(i83Var.getInterpolation(this.r) * M4, rectF.top);
        canvas.drawPath(this.c, this.a);
        canvas.restore();
        float f4 = (e - e2) / (e3 - e2);
        float f5 = M2 * 1.5f;
        a(i83Var.getInterpolation(this.r) * cm.M(32.0f), dff.a(nk4.z(1.0f, f4, rectF.height(), rectF.top), rectF.top + f3, rectF.bottom - Math.min(f5, f3)), cm.U1(cm.M(12.0f), cm.U1(Math.min(f5, f3), f3, f4), this.r), canvas, false);
        if (this.N && this.r != 0.0f && this.w && this.I != null) {
            nq9 nq9Var = this.I;
            float f6 = nq9Var.c.g.a;
            a(getWidth() / 2.0f, getHeight() / 2.0f, nq9Var.getCurrentBrush().g() * y40.y(f6, 0.043945312f, e, 0.00390625f * f6) * this.I.getCurrentBrush().f(), canvas, true);
        }
        if (this.n != 0.0f) {
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int height = (int) (getHeight() * 0.3f);
        this.e.set(0.0f, (getHeight() - height) / 2.0f, cm.M(32.0f), (getHeight() + height) / 2.0f);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = ((GestureDetector) this.d.b).onTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
            return onTouchEvent;
        }
        this.f = false;
        invalidate();
        return onTouchEvent;
    }

    public void setBrushWeight(float f) {
        this.L.c = f;
        invalidate();
    }

    public void setColorSwatch(qyb qybVar) {
        this.L = qybVar;
        invalidate();
    }

    public void setDrawCenter(boolean z) {
        this.N = z;
        invalidate();
    }

    public void setOnUpdate(Runnable runnable) {
        this.M = runnable;
    }

    public void setRenderView(nq9 nq9Var) {
        this.I = nq9Var;
    }

    public void setShowPreview(boolean z) {
        this.w = z;
        invalidate();
    }

    public void setValueOverride(kc8 kc8Var) {
        this.O = kc8Var;
        invalidate();
    }

    public void setViewHidden(boolean z) {
        this.h = z;
        invalidate();
    }
}
