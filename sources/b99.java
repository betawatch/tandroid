// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class b99 extends j64 {
    public boolean A0;
    public float B0;
    public fsa s0;
    public ufb t0;
    public ufb u0;
    public y89 v0;
    public y89 w0;
    public ea9 x0;
    public tm y0;
    public tm z0;

    @Override // j64, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        fsa fsaVar = this.s0;
        int padding = getPadding();
        float e = this.z0.e(false, 1.0f);
        if (e == 1.0f) {
            this.u0 = null;
        }
        canvas.save();
        float f = this.B0;
        canvas.scale(f, f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        ufb ufbVar = this.u0;
        if (ufbVar != null) {
            ufbVar.e = (int) ((1.0f - e) * 255.0f);
            ufbVar.setBounds(padding, padding, ((int) fsaVar.a) - padding, ((int) fsaVar.b) - padding);
            this.u0.draw(canvas);
        }
        ufb ufbVar2 = this.t0;
        ufbVar2.e = (int) (e * 255.0f);
        ufbVar2.setBounds(padding, padding, ((int) fsaVar.a) - padding, ((int) fsaVar.b) - padding);
        this.t0.draw(canvas);
        Rect rect = ol.Q;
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
            y89 y89Var = this.w0;
            y89Var.h = f2;
            y89Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e2, e2, rect.centerX(), rect.bottom);
            y89 y89Var2 = this.v0;
            y89Var2.h = e2;
            y89Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public ea9 getCurrentReaction() {
        return this.x0;
    }

    @Override // j64
    public float getMaxScale() {
        return 1.8f;
    }

    @Override // j64
    public float getMinScale() {
        return 0.5f;
    }

    public int getPadding() {
        return (int) ((this.s0.b - ol.M(84.0f)) / 2.0f);
    }

    @Override // j64
    public ib9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new ib9();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.4f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new ib9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    @Override // j64
    public final void k() {
        fsa fsaVar = this.s0;
        float f = fsaVar.a / 2.0f;
        float f2 = fsaVar.b / 2.0f;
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
        fsa fsaVar = this.s0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) fsaVar.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) fsaVar.b, TLObject.FLAG_30));
    }

    public final void q(boolean z) {
        ufb ufbVar = this.t0;
        if (z) {
            this.u0 = ufbVar;
            ufb ufbVar2 = new ufb(this);
            this.t0 = ufbVar2;
            if (this.u0.a != 1) {
                ufbVar2.a();
            }
            this.t0.b(this.A0, false);
            this.t0.c(getScaleX());
            this.z0.e(true, 0.0f);
        } else {
            ufbVar.a();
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
        ofFloat.addUpdateListener(new sk(this, zArr, (byte) 24));
        ofFloat.addListener(new zi8((Object) this, (Object) zArr, (byte) 5));
        ofFloat.setInterpolator(j63.g);
        ofFloat.setDuration(350L);
        ofFloat.start();
    }

    public final void s(ea9 ea9Var, boolean z) {
        if (Objects.equals(this.x0, ea9Var)) {
            return;
        }
        if (!z) {
            this.x0 = ea9Var;
            this.v0.e(ea9Var);
            invalidate();
            return;
        }
        this.x0 = ea9Var;
        this.w0.e(ea9Var);
        y89 y89Var = this.v0;
        this.v0 = this.w0;
        this.w0 = y89Var;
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
