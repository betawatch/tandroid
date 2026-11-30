// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class a69 extends q44 {
    public boolean A0;
    public float B0;
    public cpa s0;
    public rcb t0;
    public rcb u0;
    public x59 v0;
    public x59 w0;
    public e79 x0;
    public lm y0;
    public lm z0;

    @Override // q44, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        cpa cpaVar = this.s0;
        int padding = getPadding();
        float e = this.z0.e(false, 1.0f);
        if (e == 1.0f) {
            this.u0 = null;
        }
        canvas.save();
        float f = this.B0;
        canvas.scale(f, f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        rcb rcbVar = this.u0;
        if (rcbVar != null) {
            rcbVar.e = (int) ((1.0f - e) * 255.0f);
            rcbVar.setBounds(padding, padding, ((int) cpaVar.a) - padding, ((int) cpaVar.b) - padding);
            this.u0.draw(canvas);
        }
        rcb rcbVar2 = this.t0;
        rcbVar2.e = (int) (e * 255.0f);
        rcbVar2.setBounds(padding, padding, ((int) cpaVar.a) - padding, ((int) cpaVar.b) - padding);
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
            x59 x59Var = this.w0;
            x59Var.h = f2;
            x59Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e2, e2, rect.centerX(), rect.bottom);
            x59 x59Var2 = this.v0;
            x59Var2.h = e2;
            x59Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public e79 getCurrentReaction() {
        return this.x0;
    }

    @Override // q44
    public float getMaxScale() {
        return 1.8f;
    }

    @Override // q44
    public float getMinScale() {
        return 0.5f;
    }

    public int getPadding() {
        return (int) ((this.s0.b - gl.M(84.0f)) / 2.0f);
    }

    @Override // q44
    public i89 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new i89();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.4f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new i89((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    @Override // q44
    public final void k() {
        cpa cpaVar = this.s0;
        float f = cpaVar.a / 2.0f;
        float f2 = cpaVar.b / 2.0f;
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
        cpa cpaVar = this.s0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) cpaVar.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) cpaVar.b, TLObject.FLAG_30));
    }

    public final void q(boolean z) {
        rcb rcbVar = this.t0;
        if (z) {
            this.u0 = rcbVar;
            rcb rcbVar2 = new rcb(this);
            this.t0 = rcbVar2;
            if (this.u0.a != 1) {
                rcbVar2.a();
            }
            this.t0.b(this.A0, false);
            this.t0.c(getScaleX());
            this.z0.e(true, 0.0f);
        } else {
            rcbVar.a();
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
        ofFloat.addUpdateListener(new kk(this, zArr, (byte) 23));
        ofFloat.addListener(new xf8((Object) this, (Object) zArr, (byte) 5));
        ofFloat.setInterpolator(t43.g);
        ofFloat.setDuration(350L);
        ofFloat.start();
    }

    public final void s(e79 e79Var, boolean z) {
        if (Objects.equals(this.x0, e79Var)) {
            return;
        }
        if (!z) {
            this.x0 = e79Var;
            this.v0.e(e79Var);
            invalidate();
            return;
        }
        this.x0 = e79Var;
        this.w0.e(e79Var);
        x59 x59Var = this.v0;
        this.v0 = this.w0;
        this.w0 = x59Var;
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
