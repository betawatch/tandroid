// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class j89 extends p54 {
    public boolean A0;
    public float B0;
    public pra s0;
    public bfb t0;
    public bfb u0;
    public g89 v0;
    public g89 w0;
    public m99 x0;
    public lm y0;
    public lm z0;

    @Override // p54, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        pra praVar = this.s0;
        int padding = getPadding();
        float e = this.z0.e(false, 1.0f);
        if (e == 1.0f) {
            this.u0 = null;
        }
        canvas.save();
        float f = this.B0;
        canvas.scale(f, f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        bfb bfbVar = this.u0;
        if (bfbVar != null) {
            bfbVar.e = (int) ((1.0f - e) * 255.0f);
            bfbVar.setBounds(padding, padding, ((int) praVar.a) - padding, ((int) praVar.b) - padding);
            this.u0.draw(canvas);
        }
        bfb bfbVar2 = this.t0;
        bfbVar2.e = (int) (e * 255.0f);
        bfbVar2.setBounds(padding, padding, ((int) praVar.a) - padding, ((int) praVar.b) - padding);
        this.t0.draw(canvas);
        Rect rect = gl.Q;
        float width = (this.t0.getBounds().width() * 0.61f) / 2.0f;
        rect.set((int) (this.t0.getBounds().centerX() - width), (int) (this.t0.getBounds().centerY() - width), (int) (this.t0.getBounds().centerX() + width), (int) (this.t0.getBounds().centerY() + width));
        float e2 = this.y0.e(false, 1.0f);
        this.v0.c(rect);
        this.w0.c(rect);
        this.v0.d(this.t0.a == 1 ? -1 : -16777216);
        if (e2 == 1.0f) {
            this.v0.a(canvas);
        } else {
            canvas.save();
            float f2 = 1.0f - e2;
            canvas.scale(f2, f2, rect.centerX(), rect.top);
            g89 g89Var = this.w0;
            g89Var.h = f2;
            g89Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e2, e2, rect.centerX(), rect.bottom);
            g89 g89Var2 = this.v0;
            g89Var2.h = e2;
            g89Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public m99 getCurrentReaction() {
        return this.x0;
    }

    @Override // p54
    public float getMaxScale() {
        return 1.8f;
    }

    @Override // p54
    public float getMinScale() {
        return 0.5f;
    }

    public int getPadding() {
        return (int) ((this.s0.b - gl.M(84.0f)) / 2.0f);
    }

    @Override // p54
    public qa9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new qa9();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.4f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new qa9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    @Override // p54
    public final void k() {
        pra praVar = this.s0;
        float f = praVar.a / 2.0f;
        float f2 = praVar.b / 2.0f;
        setX(getPositionX() - f);
        setY(getPositionY() - f2);
        m();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.v0.b(true);
        this.w0.b(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.v0.b(false);
        this.w0.b(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        pra praVar = this.s0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) praVar.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) praVar.b, TLObject.FLAG_30));
    }

    public final void q(boolean z) {
        bfb bfbVar = this.t0;
        if (z) {
            this.u0 = bfbVar;
            bfb bfbVar2 = new bfb(this);
            this.t0 = bfbVar2;
            if (this.u0.a != 1) {
                bfbVar2.a();
            }
            this.t0.b(this.A0, false);
            this.t0.c(getScaleX());
            this.z0.e(true, 0.0f);
        } else {
            bfbVar.a();
        }
        invalidate();
    }

    public final void r(boolean z) {
        boolean z2 = !this.A0;
        this.A0 = z2;
        if (!z) {
            this.t0.b(z2, z);
            return;
        }
        boolean[] zArr = {false};
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new kk(this, zArr, (byte) 24));
        ofFloat.addListener(new ji8((Object) this, (Object) zArr, (byte) 5));
        ofFloat.setInterpolator(q53.g);
        ofFloat.setDuration(350L);
        ofFloat.start();
    }

    public final void s(m99 m99Var, boolean z) {
        if (Objects.equals(this.x0, m99Var)) {
            return;
        }
        if (!z) {
            this.x0 = m99Var;
            this.v0.e(m99Var);
            invalidate();
            return;
        }
        this.x0 = m99Var;
        this.w0.e(m99Var);
        g89 g89Var = this.v0;
        this.v0 = this.w0;
        this.w0 = g89Var;
        this.y0.e(true, 0.0f);
        invalidate();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            super.setScaleX(f);
            this.t0.c(f);
            invalidate();
        }
    }
}
