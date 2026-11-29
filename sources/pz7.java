// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pz7 extends View {
    public final mn E;
    public hd9 F;
    public float G;
    public float H;
    public ijb I;
    public Runnable J;
    public boolean K;
    public oz7 L;
    public final Paint a;
    public final Paint b;
    private Path c;
    public final dj4 d;
    public final RectF e;
    public boolean f;
    public boolean h;
    public float n;
    public float r;
    public long s;
    public boolean w;
    public final mn x;
    public final mn y;

    public pz7(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        this.c = new Path();
        this.e = new RectF();
        this.w = true;
        this.x = new mn(this);
        this.y = new mn(this);
        this.E = new mn(this);
        this.I = new ijb(1.0f, 0.016773745f, -1);
        this.K = true;
        this.d = new dj4(context, new nz7(this));
        paint2.setColor(-1);
        paint2.setShadowLayer(hm.L(4.0f), 0.0f, hm.L(2.0f), 1342177280);
        paint.setColor(1090519039);
        paint.setShadowLayer(hm.L(3.0f), 0.0f, hm.L(1.0f), 637534208);
    }

    public final void a(float f, float f2, float f3, Canvas canvas, boolean z) {
        if (z) {
            RectF rectF = hm.P;
            rectF.set((f - f3) - hm.L(6.0f), (f2 - f3) - hm.L(6.0f), f + f3 + hm.L(6.0f), f2 + f3 + hm.L(6.0f));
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
        oz7 oz7Var = this.L;
        float e = this.x.e(false, oz7Var != null ? oz7Var.get() : this.I.c);
        float e2 = this.y.e(false, this.G);
        float e3 = this.E.e(false, this.H);
        boolean z = this.h;
        float f = this.n;
        if (z) {
            if (f != 1.0f) {
                this.n = ow6.z(min, 200.0f, f, 1.0f);
                invalidate();
            }
        } else if (f != 0.0f) {
            this.n = bq1.x(min, 200.0f, f, 0.0f);
            invalidate();
        }
        boolean z2 = this.f;
        float f2 = this.r;
        if (z2) {
            if (f2 != 1.0f) {
                this.r = ow6.z(min, 200.0f, f2, 1.0f);
                invalidate();
            }
        } else if (f2 != 0.0f) {
            this.r = bq1.x(min, 200.0f, f2, 0.0f);
            invalidate();
        }
        RectF rectF = this.e;
        float height = rectF.height();
        int L = hm.L(16.0f);
        int L2 = hm.L(3.0f);
        int L3 = hm.L(3.0f);
        this.c.rewind();
        this.c.moveTo(0.0f, 0.0f);
        RectF rectF2 = hm.P;
        int i = -L3;
        int i2 = -L;
        rectF2.set(hm.U1(this.r, i, i2), 0.0f, hm.U1(this.r, L3, L), hm.U1(this.r, L3, L) << 1);
        this.c.arcTo(rectF2, -90.0f, 90.0f);
        this.c.lineTo(hm.U1(this.r, L3, L2), height);
        rectF2.set(hm.U1(this.r, i, -L2), height - (L2 << 1), hm.U1(this.r, L3, L2), height);
        this.c.arcTo(rectF2, 0.0f, 180.0f);
        float f3 = L;
        this.c.lineTo(hm.U1(this.r, i, i2), f3);
        rectF2.set(hm.U1(this.r, i, i2), 0.0f, hm.U1(this.r, L3, L), L << 1);
        this.c.arcTo(rectF2, -180.0f, 90.0f);
        this.c.close();
        if (this.n != 0.0f) {
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.saveLayerAlpha(rectF2, (int) ((1.0f - this.n) * 255.0f), 31);
        }
        canvas.save();
        float L4 = hm.L(32.0f);
        r53 r53Var = r53.f;
        canvas.translate(r53Var.getInterpolation(this.r) * L4, rectF.top);
        canvas.drawPath(this.c, this.a);
        canvas.restore();
        float f4 = (e - e2) / (e3 - e2);
        float f5 = L2 * 1.5f;
        a(r53Var.getInterpolation(this.r) * hm.L(32.0f), owe.a(te4.A(1.0f, f4, rectF.height(), rectF.top), rectF.top + f3, rectF.bottom - Math.min(f5, f3)), hm.R1(hm.L(12.0f), hm.R1(Math.min(f5, f3), f3, f4), this.r), canvas, false);
        if (this.K && this.r != 0.0f && this.w && this.F != null) {
            hd9 hd9Var = this.F;
            float f6 = hd9Var.c.g.a;
            a(getWidth() / 2.0f, getHeight() / 2.0f, hd9Var.getCurrentBrush().g() * b10.x(f6, 0.043945312f, e, 0.00390625f * f6) * this.F.getCurrentBrush().f(), canvas, true);
        }
        if (this.n != 0.0f) {
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int height = (int) (getHeight() * 0.3f);
        this.e.set(0.0f, (getHeight() - height) / 2.0f, hm.L(32.0f), (getHeight() + height) / 2.0f);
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

    public void setColorSwatch(ijb ijbVar) {
        this.I = ijbVar;
        invalidate();
    }

    public void setDrawCenter(boolean z) {
        this.K = z;
        invalidate();
    }

    public void setOnUpdate(Runnable runnable) {
        this.J = runnable;
    }

    public void setRenderView(hd9 hd9Var) {
        this.F = hd9Var;
    }

    public void setShowPreview(boolean z) {
        this.w = z;
        invalidate();
    }

    public void setValueOverride(oz7 oz7Var) {
        this.L = oz7Var;
        invalidate();
    }

    public void setViewHidden(boolean z) {
        this.h = z;
        invalidate();
    }
}
