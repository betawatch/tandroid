// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ad8 extends View {
    public final io H;
    public fr9 I;
    public float J;
    public float K;
    public lzb L;
    public Runnable M;
    public boolean N;
    public zc8 O;
    public final Paint a;
    public final Paint b;
    private Path c;
    public final jo4 d;
    public final RectF e;
    public boolean f;
    public boolean h;
    public float n;
    public float r;
    public long s;
    public boolean w;
    public final io x;
    public final io y;

    public ad8(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        this.c = new Path();
        this.e = new RectF();
        this.w = true;
        this.x = new io(this);
        this.y = new io(this);
        this.H = new io(this);
        this.L = new lzb(1.0f, 0.016773745f, -1);
        this.N = true;
        this.d = new jo4(context, new yc8(this));
        paint2.setColor(-1);
        paint2.setShadowLayer(cn.M(4.0f), 0.0f, cn.M(2.0f), 1342177280);
        paint.setColor(1090519039);
        paint.setShadowLayer(cn.M(3.0f), 0.0f, cn.M(1.0f), 637534208);
    }

    public final void a(float f, float f2, float f3, Canvas canvas, boolean z) {
        if (z) {
            RectF rectF = cn.P;
            rectF.set((f - f3) - cn.M(6.0f), (f2 - f3) - cn.M(6.0f), f + f3 + cn.M(6.0f), f2 + f3 + cn.M(6.0f));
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
        zc8 zc8Var = this.O;
        float f = this.x.f(false, zc8Var != null ? zc8Var.get() : this.L.c);
        float f2 = this.y.f(false, this.J);
        float f3 = this.H.f(false, this.K);
        boolean z = this.h;
        float f4 = this.n;
        if (z) {
            if (f4 != 1.0f) {
                this.n = jz6.A(min, 200.0f, f4, 1.0f);
                invalidate();
            }
        } else if (f4 != 0.0f) {
            this.n = bs1.v(min, 200.0f, f4, 0.0f);
            invalidate();
        }
        boolean z2 = this.f;
        float f5 = this.r;
        if (z2) {
            if (f5 != 1.0f) {
                this.r = jz6.A(min, 200.0f, f5, 1.0f);
                invalidate();
            }
        } else if (f5 != 0.0f) {
            this.r = bs1.v(min, 200.0f, f5, 0.0f);
            invalidate();
        }
        RectF rectF = this.e;
        float height = rectF.height();
        int M = cn.M(16.0f);
        int M2 = cn.M(3.0f);
        int M3 = cn.M(3.0f);
        this.c.rewind();
        this.c.moveTo(0.0f, 0.0f);
        RectF rectF2 = cn.P;
        int i = -M3;
        int i2 = -M;
        rectF2.set(cn.Y1(this.r, i, i2), 0.0f, cn.Y1(this.r, M3, M), cn.Y1(this.r, M3, M) << 1);
        this.c.arcTo(rectF2, -90.0f, 90.0f);
        this.c.lineTo(cn.Y1(this.r, M3, M2), height);
        rectF2.set(cn.Y1(this.r, i, -M2), height - (M2 << 1), cn.Y1(this.r, M3, M2), height);
        this.c.arcTo(rectF2, 0.0f, 180.0f);
        float f6 = M;
        this.c.lineTo(cn.Y1(this.r, i, i2), f6);
        rectF2.set(cn.Y1(this.r, i, i2), 0.0f, cn.Y1(this.r, M3, M), M << 1);
        this.c.arcTo(rectF2, -180.0f, 90.0f);
        this.c.close();
        if (this.n != 0.0f) {
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.saveLayerAlpha(rectF2, (int) ((1.0f - this.n) * 255.0f), 31);
        }
        canvas.save();
        float M4 = cn.M(32.0f);
        k93 k93Var = k93.f;
        canvas.translate(k93Var.getInterpolation(this.r) * M4, rectF.top);
        canvas.drawPath(this.c, this.a);
        canvas.restore();
        float f7 = (f - f2) / (f3 - f2);
        float f8 = M2 * 1.5f;
        a(k93Var.getInterpolation(this.r) * cn.M(32.0f), igf.a(pl4.z(1.0f, f7, rectF.height(), rectF.top), rectF.top + f6, rectF.bottom - Math.min(f8, f6)), cn.V1(cn.M(12.0f), cn.V1(Math.min(f8, f6), f6, f7), this.r), canvas, false);
        if (this.N && this.r != 0.0f && this.w && this.I != null) {
            fr9 fr9Var = this.I;
            float f9 = fr9Var.c.g.a;
            a(getWidth() / 2.0f, getHeight() / 2.0f, fr9Var.getCurrentBrush().g() * y50.y(f9, 0.043945312f, f, 0.00390625f * f9) * this.I.getCurrentBrush().f(), canvas, true);
        }
        if (this.n != 0.0f) {
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int height = (int) (getHeight() * 0.3f);
        this.e.set(0.0f, (getHeight() - height) / 2.0f, cn.M(32.0f), (getHeight() + height) / 2.0f);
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

    public void setColorSwatch(lzb lzbVar) {
        this.L = lzbVar;
        invalidate();
    }

    public void setDrawCenter(boolean z) {
        this.N = z;
        invalidate();
    }

    public void setOnUpdate(Runnable runnable) {
        this.M = runnable;
    }

    public void setRenderView(fr9 fr9Var) {
        this.I = fr9Var;
    }

    public void setShowPreview(boolean z) {
        this.w = z;
        invalidate();
    }

    public void setValueOverride(zc8 zc8Var) {
        this.O = zc8Var;
        invalidate();
    }

    public void setViewHidden(boolean z) {
        this.h = z;
        invalidate();
    }
}
