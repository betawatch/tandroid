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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class txe extends q85 {
    public TL_wallet.nftItem B0;
    public gye C0;
    public float D0;
    public boolean E0;
    public ValueAnimator F0;

    @Override // q85
    public final void b(s66 s66Var, Canvas canvas, float f, float f2, float f3) {
        if (this.D0 == 1.0f) {
            super.b(s66Var, canvas, f, f2, f3);
            return;
        }
        canvas.save();
        float f4 = this.D0;
        canvas.scale(f4, f4, f / 2.0f, f2 / 2.0f);
        super.b(s66Var, canvas, f, f2, f3);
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
        gye gyeVar;
        float f;
        float f2;
        int i;
        float f3;
        float f4;
        boolean drawChild = super.drawChild(canvas, view, j);
        FrameLayout frameLayout = this.d;
        if (view == frameLayout && (gyeVar = this.C0) != null) {
            RectF rectF = gyeVar.L;
            Paint paint = gyeVar.y;
            fye fyeVar = gyeVar.o1;
            if (this == gyeVar.p1 && fyeVar != null && fyeVar.v != null) {
                paint.setShader(null);
                paint.setColorFilter(null);
                float l = Utilities.l(gyeVar.t1.a);
                float[] E = gyeVar.E(gyeVar.r1 % 2.0f);
                float f5 = E[0] * l;
                float f6 = E[1] * l;
                float f7 = E[2] * l;
                int left = frameLayout.getLeft();
                vg0 vg0Var = this.H;
                float left2 = vg0Var.getLeft() + left + (vg0Var.getWidth() / 2.0f);
                float height = (vg0Var.getHeight() / 2.0f) + vg0Var.getTop() + frameLayout.getTop();
                float B = uwb.B(f7, 0.025f, (0.07f * f6) + 1.0f, (vg0Var.getWidth() * q28.K4) / 268.0f);
                if (f6 <= 0.01f || fyeVar.w == null) {
                    f = 0.01f;
                } else {
                    float f8 = ((176.0f * B) / 128.0f) / 2.0f;
                    float M = (an.M(2.0f) * f6) + height;
                    f = 0.01f;
                    rectF.set(left2 - f8, M - f8, left2 + f8, M + f8);
                    paint.setColor(-16777216);
                    paint.setAlpha((int) (60.0f * f6));
                    canvas.drawBitmap(fyeVar.w, (Rect) null, rectF, paint);
                    paint.setColor(-1);
                }
                float l2 = fyeVar.u == null ? 0.0f : Utilities.l(1.4f * f6);
                float M2 = height - (an.M(5.0f) * f6);
                float f9 = f6 * (-5.0f);
                if (l2 < 0.99f) {
                    paint.setAlpha(q28.d4);
                    f3 = M2;
                    f4 = f9;
                    f2 = B;
                    i = 255;
                    gyeVar.r(canvas, fyeVar.v, left2, f3, f2, f5, 1.0f, f4, 0.24f, 0.97f);
                } else {
                    f2 = B;
                    i = 255;
                    f3 = M2;
                    f4 = f9;
                }
                if (l2 > f) {
                    paint.setAlpha((int) (l2 * 255.0f));
                    gyeVar.r(canvas, fyeVar.u, left2, f3, f2, f5, 1.0f, f4, 0.24f, 0.97f);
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
        ofFloat.addUpdateListener(new rxe(this, (byte) 0));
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
        gye gyeVar = this.C0;
        if (gyeVar != null) {
            gyeVar.i(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        gye gyeVar = this.C0;
        if (gyeVar != null) {
            gyeVar.h.remove(this);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        zp2.c0 = getMeasuredHeight();
    }
}
