// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ik9 extends cb4 {
    public kl9 A0;
    public go B0;
    public go C0;
    public boolean D0;
    public float E0;
    public w4b v0;
    public tsb w0;
    public tsb x0;
    public fk9 y0;
    public fk9 z0;

    @Override // cb4, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        w4b w4bVar = this.v0;
        int padding = getPadding();
        float f = this.C0.f(false, 1.0f);
        if (f == 1.0f) {
            this.x0 = null;
        }
        canvas.save();
        float f2 = this.E0;
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        tsb tsbVar = this.x0;
        if (tsbVar != null) {
            tsbVar.e = (int) ((1.0f - f) * 255.0f);
            tsbVar.setBounds(padding, padding, ((int) w4bVar.a) - padding, ((int) w4bVar.b) - padding);
            this.x0.draw(canvas);
        }
        tsb tsbVar2 = this.w0;
        tsbVar2.e = (int) (f * 255.0f);
        tsbVar2.setBounds(padding, padding, ((int) w4bVar.a) - padding, ((int) w4bVar.b) - padding);
        this.w0.draw(canvas);
        Rect rect = an.Q;
        float width = (this.w0.getBounds().width() * 0.61f) / 2.0f;
        rect.set((int) (this.w0.getBounds().centerX() - width), (int) (this.w0.getBounds().centerY() - width), (int) (this.w0.getBounds().centerX() + width), (int) (this.w0.getBounds().centerY() + width));
        float f3 = this.B0.f(false, 1.0f);
        this.y0.c(rect);
        this.z0.c(rect);
        this.y0.d(this.w0.a == 1 ? -1 : -16777216);
        if (f3 == 1.0f) {
            this.y0.a(canvas);
        } else {
            canvas.save();
            float f4 = 1.0f - f3;
            canvas.scale(f4, f4, rect.centerX(), rect.top);
            fk9 fk9Var = this.z0;
            fk9Var.h = f4;
            fk9Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(f3, f3, rect.centerX(), rect.bottom);
            fk9 fk9Var2 = this.y0;
            fk9Var2.h = f3;
            fk9Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public kl9 getCurrentReaction() {
        return this.A0;
    }

    @Override // cb4
    public float getMaxScale() {
        return 1.8f;
    }

    @Override // cb4
    public float getMinScale() {
        return 0.5f;
    }

    public int getPadding() {
        return (int) ((this.v0.b - an.M(84.0f)) / 2.0f);
    }

    @Override // cb4
    public nm9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new nm9();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.4f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new nm9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    @Override // cb4
    public final void k() {
        w4b w4bVar = this.v0;
        float f = w4bVar.a / 2.0f;
        float f2 = w4bVar.b / 2.0f;
        setX(getPositionX() - f);
        setY(getPositionY() - f2);
        m();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y0.b(true);
        this.z0.b(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y0.b(false);
        this.z0.b(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        w4b w4bVar = this.v0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) w4bVar.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) w4bVar.b, TLObject.FLAG_30));
    }

    public final void q(boolean z) {
        tsb tsbVar = this.w0;
        if (z) {
            this.x0 = tsbVar;
            tsb tsbVar2 = new tsb(this);
            this.w0 = tsbVar2;
            if (this.x0.a != 1) {
                tsbVar2.a();
            }
            this.w0.b(this.D0, false);
            this.w0.c(getScaleX());
            this.C0.f(true, 0.0f);
        } else {
            tsbVar.a();
        }
        invalidate();
    }

    public final void r(boolean z) {
        boolean z2 = !this.D0;
        this.D0 = z2;
        if (!z) {
            this.w0.b(z2, z);
            return;
        }
        boolean[] zArr = {false};
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new em(this, zArr, (byte) 26));
        ofFloat.addListener(new ag8((Object) this, (Object) zArr, (byte) 7));
        ofFloat.setInterpolator(c93.g);
        ofFloat.setDuration(350L);
        ofFloat.start();
    }

    public final void s(kl9 kl9Var, boolean z) {
        if (Objects.equals(this.A0, kl9Var)) {
            return;
        }
        if (!z) {
            this.A0 = kl9Var;
            this.y0.e(kl9Var);
            invalidate();
            return;
        }
        this.A0 = kl9Var;
        this.z0.e(kl9Var);
        fk9 fk9Var = this.y0;
        this.y0 = this.z0;
        this.z0 = fk9Var;
        this.B0.f(true, 0.0f);
        invalidate();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            super.setScaleX(f);
            this.w0.c(f);
            invalidate();
        }
    }
}
