// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dz7 extends View {
    public final lm E;
    public xc9 F;
    public float G;
    public float H;
    public yib I;
    public Runnable J;
    public boolean K;
    public cz7 L;
    public final Paint a;
    public final Paint b;
    private Path c;
    public final hk4 d;
    public final RectF e;
    public boolean f;
    public boolean h;
    public float n;
    public float r;
    public long s;
    public boolean w;
    public final lm x;
    public final lm y;

    public dz7(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        this.c = new Path();
        this.e = new RectF();
        this.w = true;
        this.x = new lm(this);
        this.y = new lm(this);
        this.E = new lm(this);
        this.I = new yib(1.0f, 0.016773745f, -1);
        this.K = true;
        this.d = new hk4(context, new bz7(this));
        paint2.setColor(-1);
        paint2.setShadowLayer(gl.M(4.0f), 0.0f, gl.M(2.0f), 1342177280);
        paint.setColor(1090519039);
        paint.setShadowLayer(gl.M(3.0f), 0.0f, gl.M(1.0f), 637534208);
    }

    public final void a(float f, float f2, float f3, Canvas canvas, boolean z) {
        if (z) {
            RectF rectF = gl.P;
            rectF.set((f - f3) - gl.M(6.0f), (f2 - f3) - gl.M(6.0f), f + f3 + gl.M(6.0f), f2 + f3 + gl.M(6.0f));
            canvas.saveLayerAlpha(rectF, (int) (this.r * 255.0f), 31);
        }
        canvas.drawCircle(f, f2, f3, this.b);
        if (z) {
            canvas.restore();
        }
    }

    public final void b(float f, float f2) {
        this.G = f;
        this.H = f2;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        long min = Math.min(16L, System.currentTimeMillis() - this.s);
        this.s = System.currentTimeMillis();
        cz7 cz7Var = this.L;
        float e = this.x.e(false, cz7Var != null ? cz7Var.get() : this.I.c);
        float e2 = this.y.e(false, this.G);
        float e3 = this.E.e(false, this.H);
        boolean z = this.h;
        float f = this.n;
        if (z) {
            if (f != 1.0f) {
                this.n = uv6.z(min, 200.0f, f, 1.0f);
                invalidate();
            }
        } else if (f != 0.0f) {
            this.n = dp1.x(min, 200.0f, f, 0.0f);
            invalidate();
        }
        boolean z2 = this.f;
        float f2 = this.r;
        if (z2) {
            if (f2 != 1.0f) {
                this.r = uv6.z(min, 200.0f, f2, 1.0f);
                invalidate();
            }
        } else if (f2 != 0.0f) {
            this.r = dp1.x(min, 200.0f, f2, 0.0f);
            invalidate();
        }
        RectF rectF = this.e;
        float height = rectF.height();
        int M = gl.M(16.0f);
        int M2 = gl.M(3.0f);
        int M3 = gl.M(3.0f);
        this.c.rewind();
        this.c.moveTo(0.0f, 0.0f);
        RectF rectF2 = gl.P;
        int i = -M3;
        int i2 = -M;
        rectF2.set(gl.V1(this.r, i, i2), 0.0f, gl.V1(this.r, M3, M), gl.V1(this.r, M3, M) << 1);
        this.c.arcTo(rectF2, -90.0f, 90.0f);
        this.c.lineTo(gl.V1(this.r, M3, M2), height);
        rectF2.set(gl.V1(this.r, i, -M2), height - (M2 << 1), gl.V1(this.r, M3, M2), height);
        this.c.arcTo(rectF2, 0.0f, 180.0f);
        float f3 = M;
        this.c.lineTo(gl.V1(this.r, i, i2), f3);
        rectF2.set(gl.V1(this.r, i, i2), 0.0f, gl.V1(this.r, M3, M), M << 1);
        this.c.arcTo(rectF2, -180.0f, 90.0f);
        this.c.close();
        if (this.n != 0.0f) {
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.saveLayerAlpha(rectF2, (int) ((1.0f - this.n) * 255.0f), 31);
        }
        canvas.save();
        float M4 = gl.M(32.0f);
        t43 t43Var = t43.f;
        canvas.translate(t43Var.getInterpolation(this.r) * M4, rectF.top);
        canvas.drawPath(this.c, this.a);
        canvas.restore();
        float f4 = (e - e2) / (e3 - e2);
        float f5 = M2 * 1.5f;
        a(t43Var.getInterpolation(this.r) * gl.M(32.0f), bwe.a(me4.A(1.0f, f4, rectF.height(), rectF.top), rectF.top + f3, rectF.bottom - Math.min(f5, f3)), gl.S1(gl.M(12.0f), gl.S1(Math.min(f5, f3), f3, f4), this.r), canvas, false);
        if (this.K && this.r != 0.0f && this.w && this.F != null) {
            xc9 xc9Var = this.F;
            float f6 = xc9Var.c.g.a;
            a(getWidth() / 2.0f, getHeight() / 2.0f, xc9Var.getCurrentBrush().g() * b00.x(f6, 0.043945312f, e, 0.00390625f * f6) * this.F.getCurrentBrush().f(), canvas, true);
        }
        if (this.n != 0.0f) {
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int height = (int) (getHeight() * 0.3f);
        this.e.set(0.0f, (getHeight() - height) / 2.0f, gl.M(32.0f), (getHeight() + height) / 2.0f);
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
        this.I.c = f;
        invalidate();
    }

    public void setColorSwatch(yib yibVar) {
        this.I = yibVar;
        invalidate();
    }

    public void setDrawCenter(boolean z) {
        this.K = z;
        invalidate();
    }

    public void setOnUpdate(Runnable runnable) {
        this.J = runnable;
    }

    public void setRenderView(xc9 xc9Var) {
        this.F = xc9Var;
    }

    public void setShowPreview(boolean z) {
        this.w = z;
        invalidate();
    }

    public void setValueOverride(cz7 cz7Var) {
        this.L = cz7Var;
        invalidate();
    }

    public void setViewHidden(boolean z) {
        this.h = z;
        invalidate();
    }
}
