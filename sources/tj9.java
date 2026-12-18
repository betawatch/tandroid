// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class tj9 extends ca4 {
    public vk9 A0;
    public hn B0;
    public hn C0;
    public boolean D0;
    public float E0;
    public g4b v0;
    public xrb w0;
    public xrb x0;
    public qj9 y0;
    public qj9 z0;

    @Override // ca4, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        g4b g4bVar = this.v0;
        int padding = getPadding();
        float e = this.C0.e(false, 1.0f);
        if (e == 1.0f) {
            this.x0 = null;
        }
        canvas.save();
        float f = this.E0;
        canvas.scale(f, f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        xrb xrbVar = this.x0;
        if (xrbVar != null) {
            xrbVar.e = (int) ((1.0f - e) * 255.0f);
            xrbVar.setBounds(padding, padding, ((int) g4bVar.a) - padding, ((int) g4bVar.b) - padding);
            this.x0.draw(canvas);
        }
        xrb xrbVar2 = this.w0;
        xrbVar2.e = (int) (e * 255.0f);
        xrbVar2.setBounds(padding, padding, ((int) g4bVar.a) - padding, ((int) g4bVar.b) - padding);
        this.w0.draw(canvas);
        Rect rect = cm.Q;
        float width = (this.w0.getBounds().width() * 0.61f) / 2.0f;
        rect.set((int) (this.w0.getBounds().centerX() - width), (int) (this.w0.getBounds().centerY() - width), (int) (this.w0.getBounds().centerX() + width), (int) (this.w0.getBounds().centerY() + width));
        float e2 = this.B0.e(false, 1.0f);
        this.y0.c(rect);
        this.z0.c(rect);
        this.y0.d(this.w0.a == 1 ? -1 : -16777216);
        if (e2 == 1.0f) {
            this.y0.a(canvas);
        } else {
            canvas.save();
            float f2 = 1.0f - e2;
            canvas.scale(f2, f2, rect.centerX(), rect.top);
            qj9 qj9Var = this.z0;
            qj9Var.h = f2;
            qj9Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e2, e2, rect.centerX(), rect.bottom);
            qj9 qj9Var2 = this.y0;
            qj9Var2.h = e2;
            qj9Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public vk9 getCurrentReaction() {
        return this.A0;
    }

    @Override // ca4
    public float getMaxScale() {
        return 1.8f;
    }

    @Override // ca4
    public float getMinScale() {
        return 0.5f;
    }

    public int getPadding() {
        return (int) ((this.v0.b - cm.M(84.0f)) / 2.0f);
    }

    @Override // ca4
    public yl9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new yl9();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.4f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new yl9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    @Override // ca4
    public final void k() {
        g4b g4bVar = this.v0;
        float f = g4bVar.a / 2.0f;
        float f2 = g4bVar.b / 2.0f;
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
        g4b g4bVar = this.v0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) g4bVar.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) g4bVar.b, TLObject.FLAG_30));
    }

    public final void q(boolean z) {
        xrb xrbVar = this.w0;
        if (z) {
            this.x0 = xrbVar;
            xrb xrbVar2 = new xrb(this);
            this.w0 = xrbVar2;
            if (this.x0.a != 1) {
                xrbVar2.a();
            }
            this.w0.b(this.D0, false);
            this.w0.c(getScaleX());
            this.C0.e(true, 0.0f);
        } else {
            xrbVar.a();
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
        ofFloat.addUpdateListener(new gl(this, zArr, (byte) 26));
        ofFloat.addListener(new sf8((Object) this, (Object) zArr, (byte) 7));
        ofFloat.setInterpolator(i83.g);
        ofFloat.setDuration(350L);
        ofFloat.start();
    }

    public final void s(vk9 vk9Var, boolean z) {
        if (Objects.equals(this.A0, vk9Var)) {
            return;
        }
        if (!z) {
            this.A0 = vk9Var;
            this.y0.e(vk9Var);
            invalidate();
            return;
        }
        this.A0 = vk9Var;
        this.z0.e(vk9Var);
        qj9 qj9Var = this.y0;
        this.y0 = this.z0;
        this.z0 = qj9Var;
        this.B0.e(true, 0.0f);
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
