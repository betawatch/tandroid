// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class a59 extends y34 {
    public a69 A0;
    public un B0;
    public un C0;
    public boolean D0;
    public float E0;
    public ala v0;
    public l7b w0;
    public l7b x0;
    public x49 y0;
    public x49 z0;

    @Override // y34, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ala alaVar = this.v0;
        int padding = getPadding();
        float f = this.C0.f(false, 1.0f);
        if (f == 1.0f) {
            this.x0 = null;
        }
        canvas.save();
        float f2 = this.E0;
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        l7b l7bVar = this.x0;
        if (l7bVar != null) {
            l7bVar.e = (int) ((1.0f - f) * 255.0f);
            l7bVar.setBounds(padding, padding, ((int) alaVar.a) - padding, ((int) alaVar.b) - padding);
            this.x0.draw(canvas);
        }
        l7b l7bVar2 = this.w0;
        l7bVar2.e = (int) (f * 255.0f);
        l7bVar2.setBounds(padding, padding, ((int) alaVar.a) - padding, ((int) alaVar.b) - padding);
        this.w0.draw(canvas);
        Rect rect = pm.Q;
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
            x49 x49Var = this.z0;
            x49Var.h = f4;
            x49Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(f3, f3, rect.centerX(), rect.bottom);
            x49 x49Var2 = this.y0;
            x49Var2.h = f3;
            x49Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public a69 getCurrentReaction() {
        return this.A0;
    }

    @Override // y34
    public float getMaxScale() {
        return 1.8f;
    }

    @Override // y34
    public float getMinScale() {
        return 0.5f;
    }

    public int getPadding() {
        return (int) ((this.v0.b - pm.M(84.0f)) / 2.0f);
    }

    @Override // y34
    public z69 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new z69();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.4f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new z69((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    @Override // y34
    public final void k() {
        ala alaVar = this.v0;
        float f = alaVar.a / 2.0f;
        float f2 = alaVar.b / 2.0f;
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
        ala alaVar = this.v0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) alaVar.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) alaVar.b, TLObject.FLAG_30));
    }

    public final void q(boolean z) {
        l7b l7bVar = this.w0;
        if (z) {
            this.x0 = l7bVar;
            l7b l7bVar2 = new l7b(this);
            this.w0 = l7bVar2;
            if (this.x0.a != 1) {
                l7bVar2.a();
            }
            this.w0.b(this.D0, false);
            this.w0.c(getScaleX());
            this.C0.f(true, 0.0f);
        } else {
            l7bVar.a();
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
        ofFloat.addUpdateListener(new tl(this, zArr, (byte) 26));
        ofFloat.addListener(new t38((Object) this, (Object) zArr, (byte) 7));
        ofFloat.setInterpolator(q33.g);
        ofFloat.setDuration(350L);
        ofFloat.start();
    }

    public final void s(a69 a69Var, boolean z) {
        if (Objects.equals(this.A0, a69Var)) {
            return;
        }
        if (!z) {
            this.A0 = a69Var;
            this.y0.e(a69Var);
            invalidate();
            return;
        }
        this.A0 = a69Var;
        this.z0.e(a69Var);
        x49 x49Var = this.y0;
        this.y0 = this.z0;
        this.z0 = x49Var;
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
