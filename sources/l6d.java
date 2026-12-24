// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class l6d extends u35 {
    public float A0;
    public boolean B0;
    public ValueAnimator C0;
    public TL_wallet.nftItem y0;
    public x6d z0;

    @Override // u35
    public final void b(c16 c16Var, Canvas canvas, float f, float f2, float f3) {
        if (this.A0 == 1.0f) {
            super.b(c16Var, canvas, f, f2, f3);
            return;
        }
        canvas.save();
        float f4 = this.A0;
        canvas.scale(f4, f4, f / 2.0f, f2 / 2.0f);
        super.b(c16Var, canvas, f, f2, f3);
        canvas.restore();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (this.A0 == 1.0f) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        float f = this.A0;
        canvas.scale(f, f, getWidth() / 2.0f, getHeight() / 2.0f);
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x6d x6dVar;
        float f;
        float f2;
        int i;
        float f3;
        float f4;
        boolean drawChild = super.drawChild(canvas, view, j);
        FrameLayout frameLayout = this.d;
        if (view == frameLayout && (x6dVar = this.z0) != null) {
            RectF rectF = x6dVar.I;
            Paint paint = x6dVar.y;
            w6d w6dVar = x6dVar.l1;
            if (this == x6dVar.m1 && w6dVar != null && w6dVar.v != null) {
                paint.setShader(null);
                paint.setColorFilter(null);
                float l = Utilities.l(x6dVar.q1.a);
                float[] E = x6dVar.E(x6dVar.o1 % 2.0f);
                float f5 = E[0] * l;
                float f6 = E[1] * l;
                float f7 = E[2] * l;
                int left = frameLayout.getLeft();
                mf0 mf0Var = this.E;
                float left2 = mf0Var.getLeft() + left + (mf0Var.getWidth() / 2.0f);
                float height = (mf0Var.getHeight() / 2.0f) + mf0Var.getTop() + frameLayout.getTop();
                float B = m0c.B(f7, 0.025f, (0.07f * f6) + 1.0f, (mf0Var.getWidth() * xw7.K4) / 268.0f);
                if (f6 <= 0.01f || w6dVar.w == null) {
                    f = 0.01f;
                } else {
                    float f8 = ((176.0f * B) / 128.0f) / 2.0f;
                    float M = (bm.M(2.0f) * f6) + height;
                    f = 0.01f;
                    rectF.set(left2 - f8, M - f8, left2 + f8, M + f8);
                    paint.setColor(-16777216);
                    paint.setAlpha((int) (60.0f * f6));
                    canvas.drawBitmap(w6dVar.w, (Rect) null, rectF, paint);
                    paint.setColor(-1);
                }
                float l2 = w6dVar.u == null ? 0.0f : Utilities.l(1.4f * f6);
                float M2 = height - (bm.M(5.0f) * f6);
                float f9 = f6 * (-5.0f);
                if (l2 < 0.99f) {
                    paint.setAlpha(xw7.d4);
                    f3 = M2;
                    f4 = f9;
                    f2 = B;
                    i = 255;
                    x6dVar.r(canvas, w6dVar.v, left2, f3, f2, f5, 1.0f, f4, 0.24f, 0.97f);
                } else {
                    f2 = B;
                    i = 255;
                    f3 = M2;
                    f4 = f9;
                }
                if (l2 > f) {
                    paint.setAlpha((int) (l2 * 255.0f));
                    x6dVar.r(canvas, w6dVar.u, left2, f3, f2, f5, 1.0f, f4, 0.24f, 0.97f);
                }
                paint.setAlpha(i);
            }
        }
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        OvershootInterpolator overshootInterpolator;
        float f;
        long j;
        super.drawableStateChanged();
        if (isPressed() == this.B0) {
            return;
        }
        boolean isPressed = isPressed();
        this.B0 = isPressed;
        if (isPressed) {
            f = 0.96f;
            j = 80;
            overshootInterpolator = null;
        } else {
            overshootInterpolator = new OvershootInterpolator(1.5f);
            f = 1.0f;
            j = 350;
        }
        m(f, j, overshootInterpolator);
    }

    public final void m(float f, long j, OvershootInterpolator overshootInterpolator) {
        ValueAnimator valueAnimator = this.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.A0, f);
        this.C0 = ofFloat;
        ofFloat.addUpdateListener(new wlb(this, (byte) 27));
        if (overshootInterpolator != null) {
            this.C0.setInterpolator(overshootInterpolator);
        }
        this.C0.setDuration(j);
        this.C0.start();
    }

    public final void n(float f) {
        this.A0 = f;
        invalidate();
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final void o() {
        ValueAnimator valueAnimator = this.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.A0 == 1.0f) {
            return;
        }
        setScaleX(getScaleX() * this.A0);
        setScaleY(getScaleY() * this.A0);
        n(1.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        x6d x6dVar = this.z0;
        if (x6dVar != null) {
            x6dVar.i(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        x6d x6dVar = this.z0;
        if (x6dVar != null) {
            x6dVar.h.remove(this);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        bo2.W = getMeasuredHeight();
    }
}
