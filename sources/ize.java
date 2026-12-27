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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ize extends r85 {
    public TL_wallet.nftItem B0;
    public uze C0;
    public float D0;
    public boolean E0;
    public ValueAnimator F0;

    @Override // r85
    public final void b(u66 u66Var, Canvas canvas, float f, float f2, float f3) {
        if (this.D0 == 1.0f) {
            super.b(u66Var, canvas, f, f2, f3);
            return;
        }
        canvas.save();
        float f4 = this.D0;
        canvas.scale(f4, f4, f / 2.0f, f2 / 2.0f);
        super.b(u66Var, canvas, f, f2, f3);
        canvas.restore();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (this.D0 == 1.0f) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        float f = this.D0;
        canvas.scale(f, f, getWidth() / 2.0f, getHeight() / 2.0f);
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        uze uzeVar;
        float f;
        float f2;
        int i;
        float f3;
        float f4;
        boolean drawChild = super.drawChild(canvas, view, j);
        FrameLayout frameLayout = this.d;
        if (view == frameLayout && (uzeVar = this.C0) != null) {
            RectF rectF = uzeVar.L;
            Paint paint = uzeVar.y;
            tze tzeVar = uzeVar.o1;
            if (this == uzeVar.p1 && tzeVar != null && tzeVar.v != null) {
                paint.setShader(null);
                paint.setColorFilter(null);
                float l = Utilities.l(uzeVar.t1.a);
                float[] E = uzeVar.E(uzeVar.r1 % 2.0f);
                float f5 = E[0] * l;
                float f6 = E[1] * l;
                float f7 = E[2] * l;
                int left = frameLayout.getLeft();
                vg0 vg0Var = this.H;
                float left2 = vg0Var.getLeft() + left + (vg0Var.getWidth() / 2.0f);
                float height = (vg0Var.getHeight() / 2.0f) + vg0Var.getTop() + frameLayout.getTop();
                float B = ayb.B(f7, 0.025f, (0.07f * f6) + 1.0f, (vg0Var.getWidth() * e38.K4) / 268.0f);
                if (f6 <= 0.01f || tzeVar.w == null) {
                    f = 0.01f;
                } else {
                    float f8 = ((176.0f * B) / 128.0f) / 2.0f;
                    float M = (an.M(2.0f) * f6) + height;
                    f = 0.01f;
                    rectF.set(left2 - f8, M - f8, left2 + f8, M + f8);
                    paint.setColor(-16777216);
                    paint.setAlpha((int) (60.0f * f6));
                    canvas.drawBitmap(tzeVar.w, (Rect) null, rectF, paint);
                    paint.setColor(-1);
                }
                float l2 = tzeVar.u == null ? 0.0f : Utilities.l(1.4f * f6);
                float M2 = height - (an.M(5.0f) * f6);
                float f9 = f6 * (-5.0f);
                if (l2 < 0.99f) {
                    paint.setAlpha(e38.d4);
                    f3 = M2;
                    f4 = f9;
                    f2 = B;
                    i = 255;
                    uzeVar.r(canvas, tzeVar.v, left2, f3, f2, f5, 1.0f, f4, 0.24f, 0.97f);
                } else {
                    f2 = B;
                    i = 255;
                    f3 = M2;
                    f4 = f9;
                }
                if (l2 > f) {
                    paint.setAlpha((int) (l2 * 255.0f));
                    uzeVar.r(canvas, tzeVar.u, left2, f3, f2, f5, 1.0f, f4, 0.24f, 0.97f);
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
        if (isPressed() == this.E0) {
            return;
        }
        boolean isPressed = isPressed();
        this.E0 = isPressed;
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
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.D0, f);
        this.F0 = ofFloat;
        ofFloat.addUpdateListener(new gze(this, (byte) 0));
        if (overshootInterpolator != null) {
            this.F0.setInterpolator(overshootInterpolator);
        }
        this.F0.setDuration(j);
        this.F0.start();
    }

    public final void n(float f) {
        this.D0 = f;
        invalidate();
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final void o() {
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.D0 == 1.0f) {
            return;
        }
        setScaleX(getScaleX() * this.D0);
        setScaleY(getScaleY() * this.D0);
        n(1.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uze uzeVar = this.C0;
        if (uzeVar != null) {
            uzeVar.i(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        uze uzeVar = this.C0;
        if (uzeVar != null) {
            uzeVar.h.remove(this);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        aq2.c0 = getMeasuredHeight();
    }
}
