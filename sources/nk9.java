// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class nk9 extends hb4 {
    public pl9 A0;
    public io B0;
    public io C0;
    public boolean D0;
    public float E0;
    public d5b v0;
    public btb w0;
    public btb x0;
    public kk9 y0;
    public kk9 z0;

    @Override // hb4, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        d5b d5bVar = this.v0;
        int padding = getPadding();
        float f = this.C0.f(false, 1.0f);
        if (f == 1.0f) {
            this.x0 = null;
        }
        canvas.save();
        float f2 = this.E0;
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        btb btbVar = this.x0;
        if (btbVar != null) {
            btbVar.e = (int) ((1.0f - f) * 255.0f);
            btbVar.setBounds(padding, padding, ((int) d5bVar.a) - padding, ((int) d5bVar.b) - padding);
            this.x0.draw(canvas);
        }
        btb btbVar2 = this.w0;
        btbVar2.e = (int) (f * 255.0f);
        btbVar2.setBounds(padding, padding, ((int) d5bVar.a) - padding, ((int) d5bVar.b) - padding);
        this.w0.draw(canvas);
        Rect rect = cn.Q;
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
            kk9 kk9Var = this.z0;
            kk9Var.h = f4;
            kk9Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(f3, f3, rect.centerX(), rect.bottom);
            kk9 kk9Var2 = this.y0;
            kk9Var2.h = f3;
            kk9Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public pl9 getCurrentReaction() {
        return this.A0;
    }

    @Override // hb4
    public float getMaxScale() {
        return 1.8f;
    }

    @Override // hb4
    public float getMinScale() {
        return 0.5f;
    }

    public int getPadding() {
        return (int) ((this.v0.b - cn.M(84.0f)) / 2.0f);
    }

    @Override // hb4
    public sm9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new sm9();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.4f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new sm9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    @Override // hb4
    public final void k() {
        d5b d5bVar = this.v0;
        float f = d5bVar.a / 2.0f;
        float f2 = d5bVar.b / 2.0f;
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
        d5b d5bVar = this.v0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) d5bVar.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) d5bVar.b, TLObject.FLAG_30));
    }

    public final void q(boolean z) {
        btb btbVar = this.w0;
        if (z) {
            this.x0 = btbVar;
            btb btbVar2 = new btb(this);
            this.w0 = btbVar2;
            if (this.x0.a != 1) {
                btbVar2.a();
            }
            this.w0.b(this.D0, false);
            this.w0.c(getScaleX());
            this.C0.f(true, 0.0f);
        } else {
            btbVar.a();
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
        ofFloat.addUpdateListener(new gm(this, zArr, (byte) 26));
        ofFloat.addListener(new fg8((Object) this, (Object) zArr, (byte) 7));
        ofFloat.setInterpolator(k93.g);
        ofFloat.setDuration(350L);
        ofFloat.start();
    }

    public final void s(pl9 pl9Var, boolean z) {
        if (Objects.equals(this.A0, pl9Var)) {
            return;
        }
        if (!z) {
            this.A0 = pl9Var;
            this.y0.e(pl9Var);
            invalidate();
            return;
        }
        this.A0 = pl9Var;
        this.z0.e(pl9Var);
        kk9 kk9Var = this.y0;
        this.y0 = this.z0;
        this.z0 = kk9Var;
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
