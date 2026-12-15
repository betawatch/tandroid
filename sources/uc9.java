// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class uc9 extends g74 {
    public boolean A0;
    public float B0;
    public hwa s0;
    public bkb t0;
    public bkb u0;
    public rc9 v0;
    public rc9 w0;
    public xd9 x0;
    public gn y0;
    public gn z0;

    @Override // g74, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        hwa hwaVar = this.s0;
        int padding = getPadding();
        float e = this.z0.e(false, 1.0f);
        if (e == 1.0f) {
            this.u0 = null;
        }
        canvas.save();
        float f = this.B0;
        canvas.scale(f, f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        bkb bkbVar = this.u0;
        if (bkbVar != null) {
            bkbVar.e = (int) ((1.0f - e) * 255.0f);
            bkbVar.setBounds(padding, padding, ((int) hwaVar.a) - padding, ((int) hwaVar.b) - padding);
            this.u0.draw(canvas);
        }
        bkb bkbVar2 = this.t0;
        bkbVar2.e = (int) (e * 255.0f);
        bkbVar2.setBounds(padding, padding, ((int) hwaVar.a) - padding, ((int) hwaVar.b) - padding);
        this.t0.draw(canvas);
        Rect rect = bm.Q;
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
            rc9 rc9Var = this.w0;
            rc9Var.h = f2;
            rc9Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e2, e2, rect.centerX(), rect.bottom);
            rc9 rc9Var2 = this.v0;
            rc9Var2.h = e2;
            rc9Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public xd9 getCurrentReaction() {
        return this.x0;
    }

    @Override // g74
    public float getMaxScale() {
        return 1.8f;
    }

    @Override // g74
    public float getMinScale() {
        return 0.5f;
    }

    public int getPadding() {
        return (int) ((this.s0.b - bm.M(84.0f)) / 2.0f);
    }

    @Override // g74
    public af9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new af9();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.4f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new af9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    @Override // g74
    public final void k() {
        hwa hwaVar = this.s0;
        float f = hwaVar.a / 2.0f;
        float f2 = hwaVar.b / 2.0f;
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
        hwa hwaVar = this.s0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) hwaVar.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) hwaVar.b, TLObject.FLAG_30));
    }

    public final void q(boolean z) {
        bkb bkbVar = this.t0;
        if (z) {
            this.u0 = bkbVar;
            bkb bkbVar2 = new bkb(this);
            this.t0 = bkbVar2;
            if (this.u0.a != 1) {
                bkbVar2.a();
            }
            this.t0.b(this.A0, false);
            this.t0.c(getScaleX());
            this.z0.e(true, 0.0f);
        } else {
            bkbVar.a();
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
        ofFloat.addUpdateListener(new fl(this, zArr, (byte) 26));
        ofFloat.addListener(new z88((Object) this, (Object) zArr, (byte) 7));
        ofFloat.setInterpolator(f73.g);
        ofFloat.setDuration(350L);
        ofFloat.start();
    }

    public final void s(xd9 xd9Var, boolean z) {
        if (Objects.equals(this.x0, xd9Var)) {
            return;
        }
        if (!z) {
            this.x0 = xd9Var;
            this.v0.e(xd9Var);
            invalidate();
            return;
        }
        this.x0 = xd9Var;
        this.w0.e(xd9Var);
        rc9 rc9Var = this.v0;
        this.v0 = this.w0;
        this.w0 = rc9Var;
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
